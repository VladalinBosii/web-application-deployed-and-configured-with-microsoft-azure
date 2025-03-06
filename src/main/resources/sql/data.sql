-- ==============================================
-- Populate public.bike_shop (10 rows)
-- ==============================================
INSERT INTO public.bike_shop (city, country, name) VALUES
                                                       ('New York', 'USA', 'NY Bike Shop'),
                                                       ('San Francisco', 'USA', 'SF Cycle Hub'),
                                                       ('London', 'UK', 'London Pedalers'),
                                                       ('Berlin', 'Germany', 'Berlin Bike Garage'),
                                                       ('Tokyo', 'Japan', 'Tokyo Wheels'),
                                                       ('Paris', 'France', 'Paris Cycle'),
                                                       ('Sydney', 'Australia', 'Sydney Spokes'),
                                                       ('Toronto', 'Canada', 'Toronto Bike Co.'),
                                                       ('Amsterdam', 'Netherlands', 'Amsterdam Bicycles'),
                                                       ('Barcelona', 'Spain', 'Barcelona Bike Hub');

-- ==============================================
-- Populate public.profile (20 rows)
-- ==============================================
INSERT INTO public.profile (bike_shop_id, role, email, first_name, last_name, password) VALUES
                                                                                            (1, 'ADMIN', 'admin1@nybikeshop.com', 'Alice', 'Johnson', '$2a$10$t97DalYHHvoybPCERmHsq.we8NgsDs3.D9SXWwyQKaL3/xBXFUq46'),
                                                                                            (1, 'TECHNICIAN', 'tech1@nybikeshop.com', 'Bob', 'Smith', '$2a$10$lObltpdWYXZa.NkaRjdy9u/95tqp3lRrVu9oD5AXdo.BPZcV4oxYm'),
                                                                                            (1, 'TECHNICIAN', 'tech8@nybikeshop.com', 'Donovan', 'Trowens', '$1$Q6aRb/EW$VVlfxQV24cQ8uxKYlE5R..'),
                                                                                            (1, 'TECHNICIAN', 'tech9@nybikeshop.com', 'Jada', 'Flyers', '$1$V92yFZmc$W3hWxdol0.RmbW5gfPUI/0'),
                                                                                            (2, 'ADMIN', 'admin2@sfcyclehub.com', 'Carol', 'Williams', '$2a$10$u6FdXOJRwiLoNJ.kmE5Ta.JnqDhKbeMXBHNQqR65.qltwWa9rgTBG'),
                                                                                            (2, 'TECHNICIAN', 'tech2@sfcyclehub.com', 'Dave', 'Brown', '$2a$10$M3TlaWJZhlyuyr.VPCIuyeHEMd3NiCT9pe44ePtQr2orJpot1laTe'),
                                                                                            (3, 'ADMIN', 'admin3@londonpedalers.co.uk', 'Eve', 'Davis', '$2a$10$H93/pdNdJqv0Z/8znYm6vOoFMs.L0tVCbzrNf4nb86YxnfubahvLa'),
                                                                                            (3, 'CUSTOMER', 'cust1@londonpedalers.co.uk', 'Frank', 'Miller', '$2a$10$zTxOHb4s0RVh84fgGJTwt.DJ2nHKUwE8eLQ.rLefWOthP2TN2PPSu'),
                                                                                            (4, 'ADMIN', 'admin4@berlinbikegarage.de', 'Grace', 'Wilson', '$2a$10$/q1nF0qxvUIdsa0yQ.anKu78I37HW2IZ9M.aqZNRGQAQ7OlqWqsrO'),
                                                                                            (4, 'TECHNICIAN', 'tech3@berlinbikegarage.de', 'Heidi', 'Moore', '$2a$10$x0jKkkauUXjkWAIj2N594efhrENQ3y.tm2cIUhSH90RpeUWAjhc2W'),
                                                                                            (5, 'ADMIN', 'admin5@tokyowheels.jp', 'Ivan', 'Taylor', '$2a$10$XiANJHhAhoa8aLLE8FDry.0ogKfCHN3uCz1FjhSlBNA.uBxoPMFPW'),
                                                                                            (5, 'TECHNICIAN', 'tech4@tokyowheels.jp', 'Judy', 'Anderson', '$2a$10$kIleLQlL8SE.p21MlIh0k.qME9XE/IXfcTh3tnrUtuSq1Bf6XKanO'),
                                                                                            (6, 'ADMIN', 'admin6@pariscycle.fr', 'Karl', 'Thomas', '$2a$10$o9E0ncYwKKrw7g76GhO38upN1kDecz5K/S1SvDoum51BvlnhHOR82'),
                                                                                            (6, 'TECHNICIAN', 'tech5@pariscycle.fr', 'Laura', 'Jackson', '$2a$10$sZu8o7WEqHcruUnRDfSg4OaWX.NhaIpv6WqtSvGSUbS4DDdvFetEm'),
                                                                                            (7, 'ADMIN', 'admin7@sydneysokes.au', 'Mallory', 'White', '$2a$10$SfSCjmcqCPKBfpbhhsIz6O8h.He8P8Ru38cnDe4YZ2DTqdXRfTSQW'),
                                                                                            (7, 'TECHNICIAN', 'tech6@sydneysokes.au', 'Niaj', 'Harris', '$2a$10$N0uWHY1i3FYCpFliDK1Od.TdkGtOIl60YqjVIFgIQUipEqvPJJJGu'),
                                                                                            (8, 'ADMIN', 'admin8@torontobike.ca', 'Olivia', 'Martin', '$2a$10$.q/VWAsUCa8CEVlpBt5A1.5C8TYtrju6z3j0ilOAr4ZqA/CGvBPPu'),
                                                                                            (8, 'CUSTOMER', 'cust2@torontobike.ca', 'Peggy', 'Thompson', '$2a$10$kZ/vPIrWiErcqKPSVf8rquTWJJ8kxNrRmca0wKWsT1hwviyCL6y9a'),
                                                                                            (9, 'ADMIN', 'admin9@amsterdambicycles.nl', 'Quentin', 'Garcia', '$2a$10$105u2lh2Wj6wb3y2wsaQOemWHAwHf0PW6ycQuGMX5p5AVMeFKz.i2'),
                                                                                            (9, 'TECHNICIAN', 'tech7@amsterdambicycles.nl', 'Rupert', 'Martinez', '$2a$10$6xhrexYkmOvnuZGTHytKh.G3AO4iyGbUBrsrV1x8//4eWcTigyjHS'),
                                                                                            (10, 'ADMIN', 'admin10@barcelonabike.es', 'Sybil', 'Robinson', '$2a$10$POC4sXgEKjtFMJZQW3W9heoKoEQnTCENPm/l0AnWCUDlhpCq5WiIS'),
                                                                                            (10, 'CUSTOMER', 'cust3@barcelonabike.es', 'Trent', 'Clark', '$2a$10$C4AMYe2HFAPejiLN4gD5DeJCBcgGYYxa4usNlBtUIO5kP/GXLsMJG');

-- ==============================================
-- Populate public.bike (30 rows)
-- ==============================================
INSERT INTO public.bike (
    accu_capacity, engine_power_max, engine_power_nominal, engine_torque,
    max_support, mileage, production_date, owner_id, bike_size, brand,
    chassis_number, engine_type, gear_type, powertrain, type
) VALUES
      (500.0, 1500.0, 1200.0, 300.0, 1000.0, 10000.0, '2020-05-20', 2, 'M', 'Trek', 'CH1001', 'Electric', 'Automatic', 'MID_DRIVE', 'Mountain'),
      (450.0, 1400.0, 1100.0, 280.0, 950.0, 12000.0, '2019-03-15', 4, 'L', 'Giant', 'CH1002', 'Electric', 'Manual', 'BELT', 'Road'),
      (480.0, 1450.0, 1150.0, 290.0, 970.0, 11000.0, '2018-07-10', 3, 'S', 'Specialized', 'CH1003', 'Electric', 'Automatic', 'FRONT_HUB', 'Hybrid'),
      (520.0, 1550.0, 1250.0, 310.0, 1020.0, 9000.0, '2021-01-25', 5, 'XL', 'Cannondale', 'CH1004', 'Electric', 'Manual', 'REAR_HUB', 'Mountain'),
      (470.0, 1420.0, 1120.0, 285.0, 960.0, 11500.0, '2020-11-05', 6, 'M', 'Scott', 'CH1005', 'Electric', 'Automatic', 'DUAL_HUB', 'Road'),
      (510.0, 1520.0, 1220.0, 305.0, 1010.0, 9800.0, '2019-09-17', 7, 'L', 'BMC', 'CH1006', 'Electric', 'Manual', 'MID_DRIVE', 'Hybrid'),
      (495.0, 1480.0, 1180.0, 298.0, 995.0, 10500.0, '2018-04-22', 8, 'S', 'Santa Cruz', 'CH1007', 'Electric', 'Automatic', 'SHAFT', 'Mountain'),
      (530.0, 1580.0, 1280.0, 320.0, 1030.0, 8700.0, '2021-06-30', 9, 'XL', 'Merida', 'CH1008', 'Electric', 'Manual', 'MID_DRIVE', 'Road'),
      (460.0, 1380.0, 1080.0, 270.0, 940.0, 12500.0, '2017-12-12', 10, 'M', 'Cube', 'CH1009', 'Electric', 'Automatic', 'BELT', 'Hybrid'),
      (500.0, 1500.0, 1200.0, 300.0, 1000.0, 10000.0, '2020-05-20', 11, 'L', 'Trek', 'CH1010', 'Electric', 'Automatic', 'MID_DRIVE', 'Mountain'),
      (445.0, 1350.0, 1050.0, 265.0, 920.0, 13000.0, '2018-03-03', 12, 'S', 'Giant', 'CH1011', 'Electric', 'Manual', 'FRONT_HUB', 'Road'),
      (515.0, 1530.0, 1230.0, 307.0, 1015.0, 9700.0, '2021-08-18', 13, 'M', 'Specialized', 'CH1012', 'Electric', 'Automatic', 'REAR_HUB', 'Hybrid'),
      (480.0, 1450.0, 1150.0, 290.0, 970.0, 11000.0, '2019-05-05', 14, 'L', 'Cannondale', 'CH1013', 'Electric', 'Manual', 'DUAL_HUB', 'Mountain'),
      (490.0, 1490.0, 1190.0, 295.0, 985.0, 10800.0, '2020-02-14', 15, 'XL', 'Scott', 'CH1014', 'Electric', 'Automatic', 'MID_DRIVE', 'Road'),
      (505.0, 1510.0, 1210.0, 302.0, 1005.0, 10200.0, '2021-03-30', 16, 'M', 'BMC', 'CH1015', 'Electric', 'Manual', 'SHAFT', 'Hybrid'),
      (475.0, 1425.0, 1125.0, 287.0, 965.0, 11300.0, '2018-11-11', 17, 'S', 'Santa Cruz', 'CH1016', 'Electric', 'Automatic', 'BELT', 'Mountain'),
      (520.0, 1555.0, 1255.0, 312.0, 1025.0, 9500.0, '2021-07-07', 18, 'L', 'Merida', 'CH1017', 'Electric', 'Manual', 'MID_DRIVE', 'Road'),
      (465.0, 1390.0, 1090.0, 275.0, 950.0, 12600.0, '2017-10-10', 19, 'M', 'Cube', 'CH1018', 'Electric', 'Automatic', 'DUAL_HUB', 'Hybrid'),
      (500.0, 1500.0, 1200.0, 300.0, 1000.0, 10000.0, '2020-05-20', 20, 'XL', 'Trek', 'CH1019', 'Electric', 'Manual', 'MID_DRIVE', 'Mountain'),
      (510.0, 1520.0, 1220.0, 305.0, 1010.0, 9800.0, '2019-09-17', 1, 'S', 'Giant', 'CH1020', 'Electric', 'Automatic', 'BELT', 'Road'),
      (495.0, 1480.0, 1180.0, 298.0, 995.0, 10500.0, '2018-04-22', 2, 'M', 'Specialized', 'CH1021', 'Electric', 'Manual', 'FRONT_HUB', 'Hybrid'),
      (530.0, 1580.0, 1280.0, 320.0, 1030.0, 8700.0, '2021-06-30', 3, 'L', 'Cannondale', 'CH1022', 'Electric', 'Automatic', 'REAR_HUB', 'Mountain'),
      (460.0, 1380.0, 1080.0, 270.0, 940.0, 12500.0, '2017-12-12', 4, 'XL', 'Scott', 'CH1023', 'Electric', 'Manual', 'DUAL_HUB', 'Road'),
      (500.0, 1500.0, 1200.0, 300.0, 1000.0, 10000.0, '2020-05-20', 5, 'S', 'BMC', 'CH1024', 'Electric', 'Automatic', 'MID_DRIVE', 'Hybrid'),
      (445.0, 1350.0, 1050.0, 265.0, 920.0, 13000.0, '2018-03-03', 6, 'M', 'Santa Cruz', 'CH1025', 'Electric', 'Manual', 'SHAFT', 'Mountain'),
      (515.0, 1530.0, 1230.0, 307.0, 1015.0, 9700.0, '2021-08-18', 7, 'L', 'Merida', 'CH1026', 'Electric', 'Automatic', 'MID_DRIVE', 'Road'),
      (480.0, 1450.0, 1150.0, 290.0, 970.0, 11000.0, '2019-05-05', 8, 'XL', 'Cube', 'CH1027', 'Electric', 'Manual', 'BELT', 'Hybrid'),
      (490.0, 1490.0, 1190.0, 295.0, 985.0, 10800.0, '2020-02-14', 9, 'S', 'Trek', 'CH1028', 'Electric', 'Automatic', 'MID_DRIVE', 'Mountain'),
      (505.0, 1510.0, 1210.0, 302.0, 1005.0, 10200.0, '2021-03-30', 10, 'M', 'Giant', 'CH1029', 'Electric', 'Manual', 'FRONT_HUB', 'Road'),
      (475.0, 1425.0, 1125.0, 287.0, 965.0, 11300.0, '2018-11-11', 11, 'L', 'Specialized', 'CH1030', 'Electric', 'Automatic', 'REAR_HUB', 'Hybrid');

-- ==============================================
-- Populate public.log (20 rows)
-- ==============================================
INSERT INTO public.log (profile_id, timestamp, message) VALUES
                                                            (1,  '2025-02-23 10:00:00', 'User logged in successfully.'),
                                                            (2,  '2025-02-23 10:05:00', 'Profile updated.'),
                                                            (3,  '2025-02-23 10:10:00', 'Password changed.'),
                                                            (4,  '2025-02-23 10:15:00', 'Failed login attempt.'),
                                                            (5,  '2025-02-23 10:20:00', 'User logged out.'),
                                                            (6,  '2025-02-23 10:25:00', 'Order placed.'),
                                                            (7,  '2025-02-23 10:30:00', 'Bike maintenance scheduled.'),
                                                            (8,  '2025-02-23 10:35:00', 'Profile picture updated.'),
                                                            (9,  '2025-02-23 10:40:00', 'New bike registered.'),
                                                            (10, '2025-02-23 10:45:00', 'Test bench activated.'),
                                                            (11, '2025-02-23 10:50:00', 'Software error logged.'),
                                                            (12, '2025-02-23 10:55:00', 'Technician assigned.'),
                                                            (13, '2025-02-23 11:00:00', 'Battery replaced.'),
                                                            (14, '2025-02-23 11:05:00', 'Log cleared.'),
                                                            (15, '2025-02-23 11:10:00', 'Data backup completed.'),
                                                            (16, '2025-02-23 11:15:00', 'User registered.'),
                                                            (17, '2025-02-23 11:20:00', 'Invoice generated.'),
                                                            (18, '2025-02-23 11:25:00', 'Customer support contacted.'),
                                                            (19, '2025-02-23 11:30:00', 'System rebooted.'),
                                                            (20, '2025-02-23 11:35:00', 'Test completed.');

-- ==============================================
-- Populate public.profile_logs (20 rows)
-- ==============================================
INSERT INTO public.profile_logs (logs_id, profile_id) VALUES
                                                          (1, 1),
                                                          (2, 2),
                                                          (3, 3),
                                                          (4, 4),
                                                          (5, 5),
                                                          (6, 6),
                                                          (7, 7),
                                                          (8, 8),
                                                          (9, 9),
                                                          (10, 10),
                                                          (11, 11),
                                                          (12, 12),
                                                          (13, 13),
                                                          (14, 14),
                                                          (15, 15),
                                                          (16, 16),
                                                          (17, 17),
                                                          (18, 18),
                                                          (19, 19),
                                                          (20, 20);

-- ==============================================
-- Populate public.software_error (10 rows)
-- ==============================================
INSERT INTO public.software_error (id, profile_id, timestamp, error_code, message, page) VALUES
                                                                                             (1001, 1, '2025-02-22 09:00:00', 'ERORR_1', 'Null pointer exception in module A.', 'dashboard'),
                                                                                             (1002, 2, '2025-02-22 09:05:00', 'ERORR_2', 'Database connection timeout.', 'login'),
                                                                                             (1003, 3, '2025-02-22 09:10:00', 'ERORR_1', 'Array index out of bounds.', 'profile'),
                                                                                             (1004, 4, '2025-02-22 09:15:00', 'ERORR_2', 'Failed to load resource.', 'settings'),
                                                                                             (1005, 5, '2025-02-22 09:20:00', 'ERORR_1', 'Syntax error in SQL query.', 'reports'),
                                                                                             (1006, 6, '2025-02-22 09:25:00', 'ERORR_2', 'Unexpected token in JSON.', 'api'),
                                                                                             (1007, 7, '2025-02-22 09:30:00', 'ERORR_1', 'User authentication failed.', 'login'),
                                                                                             (1008, 8, '2025-02-22 09:35:00', 'ERORR_2', 'File not found error.', 'uploads'),
                                                                                             (1009, 9, '2025-02-22 09:40:00', 'ERORR_1', 'Timeout while processing request.', 'dashboard'),
                                                                                             (1010, 10, '2025-02-22 09:45:00', 'ERORR_2', 'Invalid credentials provided.', 'login');

-- ==============================================
-- Populate public.test_bench (15 rows)
-- ==============================================
INSERT INTO public.test_bench (condition, production_date, sell_date, status, bikeshop_id, version) VALUES
                                                                                                        (true,  '2020-01-01', '2021-01-01', true,  1,  1),
                                                                                                        (false, '2019-02-15', NULL,         false, 2,  2),
                                                                                                        (true,  '2020-03-20', '2021-03-20', true,  3,  3),
                                                                                                        (true,  '2021-04-10', '2022-04-10', false, 4,  4),
                                                                                                        (false, '2018-05-05', NULL,         true,  5,  5),
                                                                                                        (true,  '2019-06-15', '2020-06-15', true,  6,  6),
                                                                                                        (false, '2020-07-20', NULL,         false, 7,  7),
                                                                                                        (true,  '2021-08-25', '2022-08-25', true,  8,  8),
                                                                                                        (true,  '2018-09-30', '2019-09-30', false, 9,  9),
                                                                                                        (false, '2019-10-05', NULL,         true,  10, 10),
                                                                                                        (true,  '2020-11-11', '2021-11-11', true,  1,  11),
                                                                                                        (false, '2018-12-12', NULL,         false, 2,  12),
                                                                                                        (true,  '2019-01-01', '2020-01-01', true,  3,  13),
                                                                                                        (true,  '2020-02-02', '2021-02-02', true,  4,  14),
                                                                                                        (false, '2021-03-03', NULL,         false, 5,  15);

-- ==============================================
-- Populate public.test (20 rows)
-- ==============================================
INSERT INTO public.test (
    assistance_level, battery_capacity, battery_current, battery_temperature, battery_voltage,
    bike_wheel_speed, cadance, charge_status, engine, engine_power, horizontal_inclination_sensor,
    load_cell, load_power, rol, rol_torque, status_plug, torque_crank, vertical_inclination_sensor,
    wheel_power, bike_id, date_time, technician_id, test_bench_id
) VALUES
      (1, 50.0, 10.0, 25.0, 400.0, 20.0, 90,  true, 1, 150.0, 0.5, 100.0, 200, 0.2, 15.0,  true, 12.0, 1.5, 80.0,  1, '2025-02-20 08:00:00',  2,  1),
      (2, 55.0, 11.0, 26.0, 405.0, 21.0, 85,  false, 2, 155.0, 0.6, 105.0, 210, 0.3, 16.0,  false, 13.0, 1.6, 82.0,  2, '2025-02-20 08:05:00',  3,  2),
      (1, 60.0, 12.0, 27.0, 410.0, 22.0, 88,  true, 1, 160.0, 0.7, 110.0, 220, 0.4, 17.0,  true, 14.0, 1.7, 84.0,  3, '2025-02-20 08:10:00',  4,  3),
      (3, 65.0, 13.0, 28.0, 415.0, 23.0, 92,  false, 3, 165.0, 0.8, 115.0, 230, 0.5, 18.0,  false, 15.0, 1.8, 86.0,  4, '2025-02-20 08:15:00',  5,  4),
      (2, 70.0, 14.0, 29.0, 420.0, 24.0, 95,  true, 2, 170.0, 0.9, 120.0, 240, 0.6, 19.0,  true, 16.0, 1.9, 88.0,  5, '2025-02-20 08:20:00',  6,  5),
      (1, 75.0, 15.0, 30.0, 425.0, 25.0, 100, false, 1, 175.0, 1.0, 125.0, 250, 0.7, 20.0, false, 17.0, 2.0, 90.0,  6, '2025-02-20 08:25:00',  7,  6),
      (2, 80.0, 16.0, 31.0, 430.0, 26.0, 105, true, 2, 180.0, 1.1, 130.0, 260, 0.8, 21.0, true, 18.0, 2.1, 92.0,  7, '2025-02-20 08:30:00',  8,  7),
      (3, 85.0, 17.0, 32.0, 435.0, 27.0, 110, false, 3, 185.0, 1.2, 135.0, 270, 0.9, 22.0, false, 19.0, 2.2, 94.0,  8, '2025-02-20 08:35:00',  9,  8),
      (1, 90.0, 18.0, 33.0, 440.0, 28.0, 115, true, 1, 190.0, 1.3, 140.0, 280, 1.0, 23.0, true, 20.0, 2.3, 96.0,  9, '2025-02-20 08:40:00', 10,  9),
      (2, 95.0, 19.0, 34.0, 445.0, 29.0, 120, false, 2, 195.0, 1.4, 145.0, 290, 1.1, 24.0, false, 21.0, 2.4, 98.0, 10, '2025-02-20 08:45:00', 11, 10),
      (1, 50.0, 10.0, 25.0, 400.0, 20.0, 90,  true, 1, 150.0, 0.5, 100.0, 200, 0.2, 15.0, true, 12.0, 1.5, 80.0, 11, '2025-02-20 08:50:00', 12, 11),
      (2, 55.0, 11.0, 26.0, 405.0, 21.0, 85,  false, 2, 155.0, 0.6, 105.0, 210, 0.3, 16.0, false, 13.0, 1.6, 82.0, 12, '2025-02-20 08:55:00', 13, 12),
      (1, 60.0, 12.0, 27.0, 410.0, 22.0, 88,  true, 1, 160.0, 0.7, 110.0, 220, 0.4, 17.0, true, 14.0, 1.7, 84.0, 13, '2025-02-20 09:00:00', 14, 13),
      (3, 65.0, 13.0, 28.0, 415.0, 23.0, 92,  false, 3, 165.0, 0.8, 115.0, 230, 0.5, 18.0, false, 15.0, 1.8, 86.0, 14, '2025-02-20 09:05:00', 15, 14),
      (2, 70.0, 14.0, 29.0, 420.0, 24.0, 95,  true, 2, 170.0, 0.9, 120.0, 240, 0.6, 19.0, true, 16.0, 1.9, 88.0, 15, '2025-02-20 09:10:00', 16, 15),
      (1, 75.0, 15.0, 30.0, 425.0, 25.0, 100, false, 1, 175.0, 1.0, 125.0, 250, 0.7, 20.0, false, 17.0, 2.0, 90.0, 16, '2025-02-20 09:15:00', 17,  1),
      (2, 80.0, 16.0, 31.0, 430.0, 26.0, 105, true, 2, 180.0, 1.1, 130.0, 260, 0.8, 21.0, true, 18.0, 2.1, 92.0, 17, '2025-02-20 09:20:00', 18,  2),
      (3, 85.0, 17.0, 32.0, 435.0, 27.0, 110, false, 3, 185.0, 1.2, 135.0, 270, 0.9, 22.0, false, 19.0, 2.2, 94.0, 18, '2025-02-20 09:25:00', 19,  3),
      (1, 90.0, 18.0, 33.0, 440.0, 28.0, 115, true, 1, 190.0, 1.3, 140.0, 280, 1.0, 23.0, true, 20.0, 2.3, 96.0, 19, '2025-02-20 09:30:00', 20,  4),
      (2, 95.0, 19.0, 34.0, 445.0, 29.0, 120, false, 2, 195.0, 1.4, 145.0, 290, 1.1, 24.0, false, 21.0, 2.4, 98.0, 20, '2025-02-20 09:35:00',  1,  5);

-- ==============================================
-- Populate public.bike_tests (15 rows)
-- ==============================================
INSERT INTO public.bike_tests (bike_id, tests_id) VALUES
                                                      (1,  1),
                                                      (2,  2),
                                                      (3,  3),
                                                      (4,  4),
                                                      (5,  5),
                                                      (6,  6),
                                                      (7,  7),
                                                      (8,  8),
                                                      (9,  9),
                                                      (10, 10),
                                                      (11, 11),
                                                      (12, 12),
                                                      (13, 13),
                                                      (14, 14),
                                                      (15, 15);

-- ==============================================
-- Populate public.test_bench_error (10 rows)
-- ==============================================
INSERT INTO public.test_bench_error (id, test_id, timestamp, error_code, message) VALUES
                                                                                      (2001, 1, '2025-02-19 07:00:00', 'ERORR_1', 'Test bench overload error.'),
                                                                                      (2002, 2, '2025-02-19 07:05:00', 'ERORR_2', 'Sensor malfunction detected.'),
                                                                                      (2003, 3, '2025-02-19 07:10:00', 'ERORR_1', 'Temperature threshold exceeded.'),
                                                                                      (2004, 4, '2025-02-19 07:15:00', 'ERORR_2', 'Voltage drop error.'),
                                                                                      (2005, 5, '2025-02-19 07:20:00', 'ERORR_1', 'Unexpected shutdown.'),
                                                                                      (2006, 6, '2025-02-19 07:25:00', 'ERORR_2', 'Communication failure.'),
                                                                                      (2007, 7, '2025-02-19 07:30:00', 'ERORR_1', 'Calibration error.'),
                                                                                      (2008, 8, '2025-02-19 07:35:00', 'ERORR_2', 'Data inconsistency found.'),
                                                                                      (2009, 9, '2025-02-19 07:40:00', 'ERORR_1', 'Hardware interface error.'),
                                                                                      (2010, 10,'2025-02-19 07:45:00', 'ERORR_2', 'Overcurrent detected.');

-- ==============================================
-- Populate public.profile_test_bench_errors (10 rows)
-- ==============================================
INSERT INTO public.profile_test_bench_errors (profile_id, test_bench_errors_id) VALUES
                                                                                    (1, 2001),
                                                                                    (2, 2002),
                                                                                    (3, 2003),
                                                                                    (4, 2004),
                                                                                    (5, 2005),
                                                                                    (6, 2006),
                                                                                    (7, 2007),
                                                                                    (8, 2008),
                                                                                    (9, 2009),
                                                                                    (10, 2010);

-- ==============================================
-- Populate public.test_errors (10 rows)
-- ==============================================
INSERT INTO public.test_errors (errors_id, test_id) VALUES
                                                        (2001, 1),
                                                        (2002, 2),
                                                        (2003, 3),
                                                        (2004, 4),
                                                        (2005, 5),
                                                        (2006, 6),
                                                        (2007, 7),
                                                        (2008, 8),
                                                        (2009, 9),
                                                        (2010, 10);