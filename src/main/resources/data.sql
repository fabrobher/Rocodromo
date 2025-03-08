-- One admin user, named admin1 with passwor 4dm1n and authority admin
INSERT INTO authorities(id,authority) VALUES (1,'ADMIN');
INSERT INTO appusers(id,username,password,authority) VALUES (1,'admin1','$2a$10$nMmTWAhPTqXqLDJTag3prumFrAJpsYtroxf0ojesFYq0k4PmcbWUS',1);

-- Ten player users, named player1 with passwor 0wn3r
INSERT INTO authorities(id,authority) VALUES (2,'PLAYER');
INSERT INTO appusers(id,username,password,authority) VALUES (4,'player1','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (5,'player2','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (6,'player3','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (7,'player4','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (8,'player5','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (9,'player6','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (10,'player7','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (11,'player8','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (12,'player9','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);
INSERT INTO appusers(id,username,password,authority) VALUES (13,'player10','$2a$10$DaS6KIEfF5CRTFrxIoGc7emY3BpZZ0.fVjwA3NiJ.BjpGNmocaS3e',2);

--  Eight carabiners 

INSERT INTO carabiners(id,name) VALUES(1,'Carabiner-1');
INSERT INTO carabiners(id,name) VALUES(2,'Carabiner-2');
INSERT INTO carabiners(id,name) VALUES(3,'Carabiner-3');
INSERT INTO carabiners(id,name) VALUES(4,'Carabiner-4');
INSERT INTO carabiners(id,name) VALUES(5,'Carabiner-5');
INSERT INTO carabiners(id,name) VALUES(6,'Carabiner-6');
INSERT INTO carabiners(id,name) VALUES(7,'Carabiner-7');
INSERT INTO carabiners(id,name) VALUES(8,'Carabiner-8');




-- ### Seven Holds Per Stage ###################################

-- STAGE 1 - 
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (1, 'Stage-1-Hold-1', 'RED',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (2, 'Stage-1-Hold-2', 'ORANGE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (3, 'Stage-1-Hold-3', 'GREEN',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (4, 'Stage-1-Hold-4', 'BLUE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (5, 'Stage-1-Hold-5', 'PURPLE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (6, 'Stage-1-Hold-6', 'PURPLE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (7, 'Stage-1-Hold-7', 'BLUE',  false);

-- STAGE 2 -
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (8, 'Stage-2-Hold-1', 'ORANGE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (9, 'Stage-2-Hold-2', 'ORANGE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (10, 'Stage-2-Hold-3', 'PURPLE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (11, 'Stage-2-Hold-4', 'BLUE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (12, 'Stage-2-Hold-5', 'PURPLE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (13, 'Stage-2-Hold-6', 'RED',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (14, 'Stage-2-Hold-7', 'BLUE',  false);

-- STAGE 3 -
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (15, 'Stage-3-Hold-1', 'GREEN',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (16, 'Stage-3-Hold-2', 'PURPLE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (17, 'Stage-3-Hold-3', 'GREEN',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (18, 'Stage-3-Hold-4', 'ORANGE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (19, 'Stage-3-Hold-5', 'RED',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (20, 'Stage-3-Hold-6', 'ORANGE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (21, 'Stage-3-Hold-7', 'BLUE',  false);

-- STAGE 4 -
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (22, 'Stage-4-Hold-1', 'RED',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (23, 'Stage-4-Hold-2', 'ORANGE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (24, 'Stage-4-Hold-3', 'BLUE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (25, 'Stage-4-Hold-4', 'GREEN',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (26, 'Stage-4-Hold-5', 'RED',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (27, 'Stage-4-Hold-6', 'BLUE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (28, 'Stage-4-Hold-7', 'GREEN',  false);

-- STAGE 5 -
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (29, 'Stage-5-Hold-1', 'RED',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (30, 'Stage-5-Hold-2', 'PURPLE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (31, 'Stage-5-Hold-3', 'ORANGE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (32, 'Stage-5-Hold-4', 'PURPLE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (33, 'Stage-5-Hold-5', 'RED',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (34, 'Stage-5-Hold-6', 'BLUE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (35, 'Stage-5-Hold-7', 'BLUE',  false);

-- STAGE 6 -
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (36, 'Stage-6-Hold-1', 'RED',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (37, 'Stage-6-Hold-2', 'ORANGE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (38, 'Stage-6-Hold-3', 'RED',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (39, 'Stage-6-Hold-4', 'ORANGE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (40, 'Stage-6-Hold-5', 'PURPLE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (41, 'Stage-6-Hold-6', 'GREEN',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (42, 'Stage-6-Hold-7', 'GREEN',  false);

-- STAGE 7 -
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (43, 'Stage-7-Hold-1', 'BLUE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (44, 'Stage-7-Hold-2', 'RED',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (45, 'Stage-7-Hold-3', 'BLUE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (46, 'Stage-7-Hold-4', 'RED',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (47, 'Stage-7-Hold-5', 'PURPLE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (48, 'Stage-7-Hold-6', 'GREEN',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (49, 'Stage-7-Hold-7', 'PURPLE',  false);

-- STAGE 8 -
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (50, 'Stage-8-Hold-1', 'GREEN',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (51, 'Stage-8-Hold-2', 'BLUE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (52, 'Stage-8-Hold-3', 'GREEN',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (53, 'Stage-8-Hold-4', 'ORANGE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (54, 'Stage-8-Hold-5', 'RED',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (55, 'Stage-8-Hold-6', 'RED',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (56, 'Stage-8-Hold-7', 'ORANGE',  false);

-- STAGE 9 -
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (57, 'Stage-9-Hold-1', 'PURPLE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (58, 'Stage-9-Hold-2', 'ORANGE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (59, 'Stage-9-Hold-3', 'GREEN',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (60, 'Stage-9-Hold-4', 'ORANGE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (61, 'Stage-9-Hold-5', 'BLUE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (62, 'Stage-9-Hold-6', 'BLUE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (63, 'Stage-9-Hold-7', 'GREEN',  false);

-- STAGE 10 -
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (64, 'Stage-10-Hold-1', 'BLUE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (65, 'Stage-10-Hold-2', 'RED',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (66, 'Stage-10-Hold-3', 'RED',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (67, 'Stage-10-Hold-4', 'BLUE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (68, 'Stage-10-Hold-5', 'ORANGE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (69, 'Stage-10-Hold-6', 'GREEN',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (70, 'Stage-10-Hold-7', 'ORANGE',  false);

-- STAGE 11 -
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (71, 'Stage-11-Hold-1', 'RED',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (72, 'Stage-11-Hold-2', 'PURPLE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (73, 'Stage-11-Hold-3', 'BLUE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (74, 'Stage-11-Hold-4', 'PURPLE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (75, 'Stage-11-Hold-5', 'GREEN',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (76, 'Stage-11-Hold-6', 'GREEN',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (77, 'Stage-11-Hold-7', 'GREEN',  false);

-- STAGE 12 -
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (78, 'Stage-12-Hold-1', 'ORANGE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (79, 'Stage-12-Hold-2', 'ORANGE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (80, 'Stage-12-Hold-3', 'RED',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (81, 'Stage-12-Hold-4', 'RED',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (82, 'Stage-12-Hold-5', 'PURPLE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (83, 'Stage-12-Hold-6', 'BLUE',  false);
INSERT INTO holds(id, name, hold_color, is_there_a_player) VALUES (84, 'Stage-12-Hold-7', 'PURPLE',  false);

-- #########################################################################


-- Twenty Ropes
INSERT INTO ropes(id, name,rope_color, length,is_Carabinered) VALUES (1, 'Rope-1', 'RED',  1, false);
INSERT INTO ropes(id, name,rope_color, length,is_Carabinered) VALUES (2, 'Rope-2', 'RED',  2, false);
INSERT INTO ropes(id, name,rope_color, length,is_Carabinered) VALUES (3, 'Rope-3', 'RED',  3, false);
INSERT INTO ropes(id, name,rope_color, length,is_Carabinered) VALUES (4, 'Rope-4', 'RED',  4, false);

INSERT INTO ropes(id, name,rope_color, length,is_carabinered) VALUES (5, 'Rope-5', 'ORANGE',  1, false);
INSERT INTO ropes(id, name,rope_color, length,is_carabinered) VALUES (6, 'Rope-6', 'ORANGE',  2, false);
INSERT INTO ropes(id, name,rope_color, length,is_carabinered) VALUES (7, 'Rope-7', 'ORANGE',  3, false);
INSERT INTO ropes(id, name,rope_color, length,is_carabinered) VALUES (8, 'Rope-8', 'ORANGE',  4, false);

INSERT INTO ropes(id, name,rope_color, length,is_carabinered) VALUES (9, 'Rope-9', 'GREEN',  1, false);
INSERT INTO ropes(id, name,rope_color, length,is_carabinered) VALUES (10, 'Rope-10', 'GREEN',  2, false);
INSERT INTO ropes(id, name,rope_color, length,is_carabinered) VALUES (11, 'Rope-11', 'GREEN',  3, false);
INSERT INTO ropes(id, name,rope_color, length,is_carabinered) VALUES (12, 'Rope-12', 'GREEN',  4, false);

INSERT INTO ropes(id, name,rope_color, length,is_carabinered) VALUES (13, 'Rope-13', 'BLUE',  1, false);
INSERT INTO ropes(id, name,rope_color, length,is_carabinered) VALUES (14, 'Rope-14', 'BLUE',  2, false);
INSERT INTO ropes(id, name,rope_color, length,is_carabinered) VALUES (15, 'Rope-15', 'BLUE',  3, false);
INSERT INTO ropes(id, name,rope_color, length,is_carabinered) VALUES (16, 'Rope-16', 'BLUE',  4, false);

INSERT INTO ropes(id, name,rope_color, length,is_carabinered) VALUES (17, 'Rope-17', 'PURPLE',  1, false);
INSERT INTO ropes(id, name,rope_color, length,is_carabinered) VALUES (18, 'Rope-18', 'PURPLE',  2, false);
INSERT INTO ropes(id, name,rope_color, length,is_carabinered) VALUES (19, 'Rope-19', 'PURPLE',  3, false);
INSERT INTO ropes(id, name,rope_color, length,is_carabinered) VALUES (20, 'Rope-20', 'PURPLE',  4, false);


-- Twelve Stages
INSERT INTO stages(id,name) VALUES (1,'Stage-1');
INSERT INTO stages(id,name) VALUES (2,'Stage-2');
INSERT INTO stages(id,name) VALUES (3,'Stage-3');
INSERT INTO stages(id,name) VALUES (4,'Stage-4');
INSERT INTO stages(id,name) VALUES (5,'Stage-5');
INSERT INTO stages(id,name) VALUES (6,'Stage-6');
INSERT INTO stages(id,name) VALUES (7,'Stage-7');
INSERT INTO stages(id,name) VALUES (8,'Stage-8');
INSERT INTO stages(id,name) VALUES (9,'Stage-9');
INSERT INTO stages(id,name) VALUES (10,'Stage-10');
INSERT INTO stages(id,name) VALUES (11,'Stage-11');
INSERT INTO stages(id,name) VALUES (12,'Stage-12');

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
















