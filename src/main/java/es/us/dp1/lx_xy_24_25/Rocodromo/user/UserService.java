/*
 * Copyright 2002-2013 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package es.us.dp1.lx_xy_24_25.Rocodromo.user;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import es.us.dp1.lx_xy_24_25.Rocodromo.configuration.services.UserDetailsServiceImpl;
import es.us.dp1.lx_xy_24_25.Rocodromo.exceptions.ResourceNotFoundException;
import es.us.dp1.lx_xy_24_25.Rocodromo.matches.MatchRepository;
import es.us.dp1.lx_xy_24_25.Rocodromo.matches.Match;
import es.us.dp1.lx_xy_24_25.Rocodromo.players.PlayerRepository;
import jakarta.validation.Valid;

@Service
public class UserService {

	private UserRepository userRepository;
	private MatchRepository matchRepository;
	private PlayerRepository playerRepository;


	@Autowired
	public UserService(UserRepository userRepository, MatchRepository matchRepository, PlayerRepository playerRepository) {
		this.userRepository = userRepository;
		this.matchRepository = matchRepository;
		this.playerRepository = playerRepository;
	}

	@Autowired
    private UserDetailsServiceImpl userDetailsService;

	@Transactional
	public User saveUser(User user) throws DataAccessException {
		userRepository.save(user);
		return user;
	}

	@Transactional(readOnly = true)
	public User findUser(String username) {
		return userRepository.findByUsername(username)
				.orElseThrow(() -> new ResourceNotFoundException("User", "username", username));
	}

	@Transactional(readOnly = true)
	public User findUser(Integer id) {
		return userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
	}	

	@Transactional(readOnly = true)
	public User findCurrentUser() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		if (auth == null)
			throw new ResourceNotFoundException("Nobody authenticated!");
		else
			return userRepository.findByUsername(auth.getName())
					.orElseThrow(() -> new ResourceNotFoundException("User", "Username", auth.getName()));
	}

	public Boolean existsUser(String username) {
		return userRepository.existsByUsername(username);
	}

	@Transactional(readOnly = true)
	public Iterable<User> findAll() {
		return userRepository.findAll();
	}

	public Iterable<User> findAllByAuthority(String auth) {
		return userRepository.findAllByAuthority(auth);
	}

	@Transactional
    public User updateUser(@Valid User incoming, Integer idToUpdate) {
        User toUpdate = userRepository.findById(idToUpdate)
            .orElseThrow(() -> new IllegalArgumentException("User not found"));

        String oldUsername = toUpdate.getUsername();

        // Si vienen valores no nulos, aplicarlos (no reasignar colecciones)
        if (incoming.getUsername() != null && !incoming.getUsername().isBlank()) {
            // comprobar unicidad
            userRepository.findByUsername(incoming.getUsername()).ifPresent(existing -> {
                if (!existing.getId().equals(idToUpdate)) {
                    throw new IllegalArgumentException("Username ya existe");
                }
            });
            toUpdate.setUsername(incoming.getUsername());
        }

        if (incoming.getEmail() != null) toUpdate.setEmail(incoming.getEmail());
        if (incoming.getNumber() != null) toUpdate.setNumber(incoming.getNumber());
        if (incoming.getAuthority() != null) {
            toUpdate.setAuthority(incoming.getAuthority());
        }

        // no reasignar colecciones tipo players (si se necesita, actualizar manualmente)
        User saved = userRepository.save(toUpdate);

        // actualizar Authentication en el SecurityContext para la petición actual
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            if (auth != null && auth.getName().equals(oldUsername)) {
                UserDetails ud = userDetailsService.loadUserByUsername(saved.getUsername());
                UsernamePasswordAuthenticationToken newAuth =
                    new UsernamePasswordAuthenticationToken(ud, auth.getCredentials(), ud.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(newAuth);
            }
        } catch (Exception ex) {
            // no bloquear la actualización por un fallo al recargar auth
        }

        return saved;
    }

	@Transactional
    public void deleteUser(Integer id) {
        // carga la entidad gestionada (lanza si no existe)
        User toDelete = findUser(id);

        // 1) eliminar players asociados por query (más eficiente)
        if (playerRepository != null) {
            playerRepository.deleteByUserId(toDelete.getId());
        }

        // 2) eliminar matches creados por el usuario por query
        if (matchRepository != null) {
            matchRepository.deleteByCreatorId(toDelete.getId());
        }

        // 3) como medida de seguridad: si por algún motivo quedan matches con creator = id,
        //    desasociarlos antes de borrar (fallback)
        if (matchRepository != null) {
            List<Match> remaining = matchRepository.findByCreatorId(toDelete.getId());
            if (remaining != null && !remaining.isEmpty()) {
                for (Match m : remaining) {
                    m.setCreator(null);
                    matchRepository.save(m);
                }
            }
        }

        // 4) eliminar usuario
        userRepository.delete(toDelete);
    }
	

}
