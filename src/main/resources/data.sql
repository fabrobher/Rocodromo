-- One admin user, named admin1 with passwor 4dm1n and authority admin
INSERT INTO authorities(id,authority) VALUES (1,'ADMIN');
INSERT INTO appusers(id, username, password, email, phone, authority) VALUES (1, 'admin1', '$2a$10$nMmTWAhPTqXqLDJTag3prumFrAJpsYtroxf0ojesFYq0k4PmcbWUS', 'admin1@email.com', 600000001, 1);

-- Ten player users, named player1 with passwor 0wn3r
INSERT INTO authorities(id,authority) VALUES (2,'PLAYER');
INSERT INTO appusers(id, username, password, email, phone, authority) VALUES (4, 'player1', '$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e', 'player1@email.com', 600000002, 2);
INSERT INTO appusers(id, username, password, email, phone, authority) VALUES (5, 'player2', '$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e', 'player2@email.com', 600000003, 2);
INSERT INTO appusers(id, username, password, email, phone, authority) VALUES (6, 'player3', '$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e', 'player3@email.com', 600000004, 2);
INSERT INTO appusers(id, username, password, email, phone, authority) VALUES (7, 'player4', '$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e', 'player4@email.com', 600000005, 2);
INSERT INTO appusers(id, username, password, email, phone, authority) VALUES (8, 'player5', '$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e', 'player5@email.com', 600000006, 2);
INSERT INTO appusers(id, username, password, email, phone, authority) VALUES (9, 'player6', '$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e', 'player6@email.com', 600000007, 2);
INSERT INTO appusers(id, username, password, email, phone, authority) VALUES (10, 'player7', '$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e', 'player7@email.com', 600000008, 2);
INSERT INTO appusers(id, username, password, email, phone, authority) VALUES (11, 'player8', '$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e', 'player8@email.com', 600000009, 2);
INSERT INTO appusers(id, username, password, email, phone, authority) VALUES (12, 'player9', '$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e', 'player9@email.com', 600000010, 2);
INSERT INTO appusers(id, username, password, email, phone, authority) VALUES (13, 'player10', '$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e', 'player10@email.com', 600000011, 2);


/*
-- ### Seven Holds Per Stage ###################################

-- STAGE 1 -
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (1, 'Stage-1-Hold-1', 'RED', false, false, 1.0, 1.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (2, 'Stage-1-Hold-2', 'ORANGE', false, false, 2.0, 1.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (3, 'Stage-1-Hold-3', 'GREEN', false, false, 3.0, 1.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (4, 'Stage-1-Hold-4', 'BLUE', false, false, 4.0, 1.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (5, 'Stage-1-Hold-5', 'PURPLE', false, false, 5.0, 1.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (6, 'Stage-1-Hold-6', 'PURPLE', false, false, 6.0, 1.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (7, 'Stage-1-Hold-7', 'BLUE', false, false, 7.0, 1.0);

-- STAGE 2 -
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (8, 'Stage-2-Hold-1', 'ORANGE', false, false, 1.0, 2.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (9, 'Stage-2-Hold-2', 'ORANGE', false, false, 2.0, 2.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (10, 'Stage-2-Hold-3', 'PURPLE', false, false, 3.0, 2.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (11, 'Stage-2-Hold-4', 'BLUE', false, false, 4.0, 2.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (12, 'Stage-2-Hold-5', 'PURPLE', false, false, 5.0, 2.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (13, 'Stage-2-Hold-6', 'RED', false, false, 6.0, 2.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (14, 'Stage-2-Hold-7', 'BLUE', false, false, 7.0, 2.0);

-- STAGE 3 -
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (15, 'Stage-3-Hold-1', 'GREEN', false, false, 1.0, 3.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (16, 'Stage-3-Hold-2', 'PURPLE', false, false, 2.0, 3.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (17, 'Stage-3-Hold-3', 'GREEN', false, false, 3.0, 3.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (18, 'Stage-3-Hold-4', 'ORANGE', false, false, 4.0, 3.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (19, 'Stage-3-Hold-5', 'RED', false, false, 5.0, 3.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (20, 'Stage-3-Hold-6', 'ORANGE', false, false, 6.0, 3.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (21, 'Stage-3-Hold-7', 'BLUE', false, false, 7.0, 3.0);

-- STAGE 4 -
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (22, 'Stage-4-Hold-1', 'RED', false, false, 1.0, 4.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (23, 'Stage-4-Hold-2', 'ORANGE', false, false, 2.0, 4.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (24, 'Stage-4-Hold-3', 'BLUE', false, false, 3.0, 4.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (25, 'Stage-4-Hold-4', 'GREEN', false, false, 4.0, 4.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (26, 'Stage-4-Hold-5', 'RED', false, false, 5.0, 4.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (27, 'Stage-4-Hold-6', 'BLUE', false, false, 6.0, 4.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (28, 'Stage-4-Hold-7', 'GREEN', false, false, 7.0, 4.0);

-- STAGE 5 -
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (29, 'Stage-5-Hold-1', 'RED', false, false, 1.0, 5.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (30, 'Stage-5-Hold-2', 'PURPLE', false, false, 2.0, 5.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (31, 'Stage-5-Hold-3', 'ORANGE', false, false, 3.0, 5.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (32, 'Stage-5-Hold-4', 'PURPLE', false, false, 4.0, 5.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (33, 'Stage-5-Hold-5', 'RED', false, false, 5.0, 5.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (34, 'Stage-5-Hold-6', 'BLUE', false, false, 6.0, 5.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (35, 'Stage-5-Hold-7', 'BLUE', false, false, 7.0, 5.0);

-- STAGE 6 -
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (36, 'Stage-6-Hold-1', 'RED', false, false, 1.0, 6.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (37, 'Stage-6-Hold-2', 'ORANGE', false, false, 2.0, 6.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (38, 'Stage-6-Hold-3', 'RED', false, false, 3.0, 6.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (39, 'Stage-6-Hold-4', 'ORANGE', false, false, 4.0, 6.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (40, 'Stage-6-Hold-5', 'PURPLE', false, false, 5.0, 6.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (41, 'Stage-6-Hold-6', 'GREEN', false, false, 6.0, 6.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (42, 'Stage-6-Hold-7', 'GREEN', false, false, 7.0, 6.0);

-- STAGE 7 -
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (43, 'Stage-7-Hold-1', 'BLUE', false, false, 1.0, 7.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (44, 'Stage-7-Hold-2', 'RED', false, false, 2.0, 7.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (45, 'Stage-7-Hold-3', 'BLUE', false, false, 3.0, 7.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (46, 'Stage-7-Hold-4', 'RED', false, false, 4.0, 7.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (47, 'Stage-7-Hold-5', 'PURPLE', false, false, 5.0, 7.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (48, 'Stage-7-Hold-6', 'GREEN', false, false, 6.0, 7.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (49, 'Stage-7-Hold-7', 'PURPLE', false, false, 7.0, 7.0);

-- STAGE 8 -
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (50, 'Stage-8-Hold-1', 'GREEN', false, false, 1.0, 8.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (51, 'Stage-8-Hold-2', 'BLUE', false, false, 2.0, 8.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (52, 'Stage-8-Hold-3', 'GREEN', false, false, 3.0, 8.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (53, 'Stage-8-Hold-4', 'ORANGE', false, false, 4.0, 8.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (54, 'Stage-8-Hold-5', 'RED', false, false, 5.0, 8.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (55, 'Stage-8-Hold-6', 'RED', false, false, 6.0, 8.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (56, 'Stage-8-Hold-7', 'ORANGE', false, false, 7.0, 8.0);

-- STAGE 9 -
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (57, 'Stage-9-Hold-1', 'PURPLE', false, false, 1.0, 9.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (58, 'Stage-9-Hold-2', 'ORANGE', false, false, 2.0, 9.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (59, 'Stage-9-Hold-3', 'GREEN', false, false, 3.0, 9.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (60, 'Stage-9-Hold-4', 'ORANGE', false, false, 4.0, 9.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (61, 'Stage-9-Hold-5', 'BLUE', false, false, 5.0, 9.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (62, 'Stage-9-Hold-6', 'BLUE', false, false, 6.0, 9.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (63, 'Stage-9-Hold-7', 'GREEN', false, false, 7.0, 9.0);

-- STAGE 10 -
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (64, 'Stage-10-Hold-1', 'BLUE', false, false, 1.0, 10.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (65, 'Stage-10-Hold-2', 'RED', false, false, 2.0, 10.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (66, 'Stage-10-Hold-3', 'RED', false, false, 3.0, 10.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (67, 'Stage-10-Hold-4', 'BLUE', false, false, 4.0, 10.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (68, 'Stage-10-Hold-5', 'ORANGE', false, false, 5.0, 10.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (69, 'Stage-10-Hold-6', 'GREEN', false, false, 6.0, 10.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (70, 'Stage-10-Hold-7', 'ORANGE', false, false, 7.0, 10.0);

-- STAGE 11 -
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (71, 'Stage-11-Hold-1', 'RED', false, false, 1.0, 11.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (72, 'Stage-11-Hold-2', 'PURPLE', false, false, 2.0, 11.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (73, 'Stage-11-Hold-3', 'BLUE', false, false, 3.0, 11.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (74, 'Stage-11-Hold-4', 'PURPLE', false, false, 4.0, 11.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (75, 'Stage-11-Hold-5', 'GREEN', false, false, 5.0, 11.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (76, 'Stage-11-Hold-6', 'GREEN', false, false, 6.0, 11.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (77, 'Stage-11-Hold-7', 'GREEN', false, false, 7.0, 11.0);

-- STAGE 12 -
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (78, 'Stage-12-Hold-1', 'ORANGE', false, false, 1.0, 12.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (79, 'Stage-12-Hold-2', 'ORANGE', false, false, 2.0, 12.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (80, 'Stage-12-Hold-3', 'RED', false, false, 3.0, 12.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (81, 'Stage-12-Hold-4', 'RED', false, false, 4.0, 12.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (82, 'Stage-12-Hold-5', 'PURPLE', false, false, 5.0, 12.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (83, 'Stage-12-Hold-6', 'BLUE', false, false, 6.0, 12.0);
INSERT INTO holds(id, name, hold_color, is_there_a_player, is_target_hold, position_x, position_y) VALUES (84, 'Stage-12-Hold-7', 'PURPLE', false, false, 7.0, 12.0);

-- #########################################################################


-- Twenty Ropes
-- Twenty Ropes (length incrementado en 0.25 por decision de diseño para que se pueda escalar siempre)
INSERT INTO ropes(id, name, rope_color, length, number_carabiners) VALUES (1, 'Rope-1', 'RED', 1.25, 0);
INSERT INTO ropes(id, name, rope_color, length, number_carabiners) VALUES (2, 'Rope-2', 'RED', 2.25, 0);
INSERT INTO ropes(id, name, rope_color, length, number_carabiners) VALUES (3, 'Rope-3', 'RED', 3.25, 0);
INSERT INTO ropes(id, name, rope_color, length, number_carabiners) VALUES (4, 'Rope-4', 'RED', 4.25, 0);

INSERT INTO ropes(id, name, rope_color, length, number_carabiners) VALUES (5, 'Rope-5', 'ORANGE', 1.25, 0);
INSERT INTO ropes(id, name, rope_color, length, number_carabiners) VALUES (6, 'Rope-6', 'ORANGE', 2.25, 0);
INSERT INTO ropes(id, name, rope_color, length, number_carabiners) VALUES (7, 'Rope-7', 'ORANGE', 3.25, 0);
INSERT INTO ropes(id, name, rope_color, length, number_carabiners) VALUES (8, 'Rope-8', 'ORANGE', 4.25, 0);

INSERT INTO ropes(id, name, rope_color, length, number_carabiners) VALUES (9, 'Rope-9', 'GREEN', 1.25, 0);
INSERT INTO ropes(id, name, rope_color, length, number_carabiners) VALUES (10, 'Rope-10', 'GREEN', 2.25, 0);
INSERT INTO ropes(id, name, rope_color, length, number_carabiners) VALUES (11, 'Rope-11', 'GREEN', 3.25, 0);
INSERT INTO ropes(id, name, rope_color, length, number_carabiners) VALUES (12, 'Rope-12', 'GREEN', 4.25, 0);

INSERT INTO ropes(id, name, rope_color, length, number_carabiners) VALUES (13, 'Rope-13', 'BLUE', 1.25, 0);
INSERT INTO ropes(id, name, rope_color, length, number_carabiners) VALUES (14, 'Rope-14', 'BLUE', 2.25, 0);
INSERT INTO ropes(id, name, rope_color, length, number_carabiners) VALUES (15, 'Rope-15', 'BLUE', 3.25, 0);
INSERT INTO ropes(id, name, rope_color, length, number_carabiners) VALUES (16, 'Rope-16', 'BLUE', 4.25, 0);

INSERT INTO ropes(id, name, rope_color, length, number_carabiners) VALUES (17, 'Rope-17', 'PURPLE', 1.25, 0);
INSERT INTO ropes(id, name, rope_color, length, number_carabiners) VALUES (18, 'Rope-18', 'PURPLE', 2.25, 0);
INSERT INTO ropes(id, name, rope_color, length, number_carabiners) VALUES (19, 'Rope-19', 'PURPLE', 3.25, 0);
INSERT INTO ropes(id, name, rope_color, length, number_carabiners) VALUES (20, 'Rope-20', 'PURPLE', 4.25, 0);

-- Twelve Stages
-- Insertar los 12 Stages (solo id, name y level)
INSERT INTO stages (id, name, level) VALUES (1, 'Stage-1', 1);
INSERT INTO stages (id, name, level) VALUES (2, 'Stage-2', 1);
INSERT INTO stages (id, name, level) VALUES (3, 'Stage-3', 1);
INSERT INTO stages (id, name, level) VALUES (4, 'Stage-4', 1);
INSERT INTO stages (id, name, level) VALUES (5, 'Stage-5', 2);
INSERT INTO stages (id, name, level) VALUES (6, 'Stage-6', 2);
INSERT INTO stages (id, name, level) VALUES (7, 'Stage-7', 2);
INSERT INTO stages (id, name, level) VALUES (8, 'Stage-8', 2);
INSERT INTO stages (id, name, level) VALUES (9, 'Stage-9', 3);
INSERT INTO stages (id, name, level) VALUES (10, 'Stage-10', 3);
INSERT INTO stages (id, name, level) VALUES (11, 'Stage-11', 3);
INSERT INTO stages (id, name, level) VALUES (12, 'Stage-12', 3);

-- Colores bottom
INSERT INTO stage_bottom_colors (stage_id, color) VALUES (1, 'RED'), (1, 'GREEN');
INSERT INTO stage_bottom_colors (stage_id, color) VALUES (2, 'ORANGE'), (2, 'PURPLE');
INSERT INTO stage_bottom_colors (stage_id, color) VALUES (3, 'GREEN'), (3, 'PURPLE');
INSERT INTO stage_bottom_colors (stage_id, color) VALUES (4, 'RED'), (4, 'ORANGE');
INSERT INTO stage_bottom_colors (stage_id, color) VALUES (5, 'ORANGE'), (5, 'RED'), (5, 'PURPLE');
INSERT INTO stage_bottom_colors (stage_id, color) VALUES (6, 'RED'), (6, 'ORANGE');
INSERT INTO stage_bottom_colors (stage_id, color) VALUES (7, 'RED'), (7, 'BLUE');
INSERT INTO stage_bottom_colors (stage_id, color) VALUES (8, 'BLUE'), (8, 'GREEN');
INSERT INTO stage_bottom_colors (stage_id, color) VALUES (9, 'PURPLE'), (9, 'ORANGE');
INSERT INTO stage_bottom_colors (stage_id, color) VALUES (10, 'RED'), (10, 'BLUE');
INSERT INTO stage_bottom_colors (stage_id, color) VALUES (11, 'PURPLE'), (11, 'RED');
INSERT INTO stage_bottom_colors (stage_id, color) VALUES (12, 'RED'), (12, 'ORANGE');

-- Colores top
INSERT INTO stage_top_colors (stage_id, color) VALUES (1, 'BLUE'), (1, 'PURPLE');
INSERT INTO stage_top_colors (stage_id, color) VALUES (2, 'BLUE'), (2, 'RED');
INSERT INTO stage_top_colors (stage_id, color) VALUES (3, 'ORANGE'), (3, 'RED'), (3, 'BLUE');
INSERT INTO stage_top_colors (stage_id, color) VALUES (4, 'BLUE'), (4, 'GREEN');
INSERT INTO stage_top_colors (stage_id, color) VALUES (5, 'BLUE'), (5, 'PURPLE');
INSERT INTO stage_top_colors (stage_id, color) VALUES (6, 'GREEN'), (6, 'ORANGE');
INSERT INTO stage_top_colors (stage_id, color) VALUES (7, 'PURPLE'), (7, 'GREEN');
INSERT INTO stage_top_colors (stage_id, color) VALUES (8, 'ORANGE'), (8, 'RED');
INSERT INTO stage_top_colors (stage_id, color) VALUES (9, 'GREEN'), (9, 'BLUE');
INSERT INTO stage_top_colors (stage_id, color) VALUES (10, 'GREEN'), (10, 'ORANGE');
INSERT INTO stage_top_colors (stage_id, color) VALUES (11, 'GREEN');
INSERT INTO stage_top_colors (stage_id, color) VALUES (12, 'PURPLE'), (12, 'BLUE');


-- Each stage has 7 holds
INSERT INTO stages_holds(stage_id,holds_id) VALUES (1,1);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (1,2);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (1,3);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (1,4);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (1,5);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (1,6);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (1,7);

INSERT INTO stages_holds(stage_id,holds_id) VALUES (2,8);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (2,9);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (2,10);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (2,11);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (2,12);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (2,13);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (2,14);

INSERT INTO stages_holds(stage_id,holds_id) VALUES (3,15);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (3,16);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (3,17);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (3,18);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (3,19);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (3,20);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (3,21);

INSERT INTO stages_holds(stage_id,holds_id) VALUES (4,22);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (4,23);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (4,24);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (4,25);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (4,26);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (4,27);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (4,28);

INSERT INTO stages_holds(stage_id,holds_id) VALUES (5,29);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (5,30);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (5,31);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (5,32);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (5,33);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (5,34);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (5,35);

INSERT INTO stages_holds(stage_id,holds_id) VALUES (6,36);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (6,37);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (6,38);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (6,39);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (6,40);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (6,41);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (6,42);

INSERT INTO stages_holds(stage_id,holds_id) VALUES (7,43);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (7,44);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (7,45);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (7,46);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (7,47);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (7,48);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (7,49);

INSERT INTO stages_holds(stage_id,holds_id) VALUES (8,50);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (8,51);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (8,52);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (8,53);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (8,54);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (8,55);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (8,56);

INSERT INTO stages_holds(stage_id,holds_id) VALUES (9,57);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (9,58);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (9,59);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (9,60);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (9,61);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (9,62);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (9,63);


INSERT INTO stages_holds(stage_id,holds_id) VALUES (10,64);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (10,65);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (10,66);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (10,67);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (10,68);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (10,69);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (10,70);

INSERT INTO stages_holds(stage_id,holds_id) VALUES (11,71);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (11,72);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (11,73);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (11,74);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (11,75);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (11,76);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (11,77);

INSERT INTO stages_holds(stage_id,holds_id) VALUES (12,78);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (12,79);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (12,80);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (12,81);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (12,82);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (12,83);
INSERT INTO stages_holds(stage_id,holds_id) VALUES (12,84);

*/














