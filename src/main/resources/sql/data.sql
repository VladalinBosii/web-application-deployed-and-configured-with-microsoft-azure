-- Insert into bike_shop
INSERT INTO bike_shop (city, country, name) VALUES
                                                ('New York', 'USA', 'Bike World'),
                                                ('London', 'UK', 'Cycle Hub'),
                                                ('Berlin', 'Germany', 'Rad Haus'),
                                                ('Paris', 'France', 'Vélo Ville'),
                                                ('Tokyo', 'Japan', '自転車ショップ');

-- Insert into bike_model
INSERT INTO bike_model (engine_power_max, engine_power_nominal, engine_torque, max_support, bike_size, brand, engine_type, gear_type, powertrain, type) VALUES
                                                                                                                                                            (500, 250, 50, 120, 'M', 'BrandA', 'Electric', 'Automatic', 'MID_DRIVE', 'Mountain'),
                                                                                                                                                            (450, 200, 45, 110, 'L', 'BrandB', 'Electric', 'Manual', 'REAR_HUB', 'City'),
                                                                                                                                                            (600, 300, 60, 130, 'XL', 'BrandC', 'Electric', 'Automatic', 'DUAL_HUB', 'Road'),
                                                                                                                                                            (400, 180, 40, 100, 'S', 'BrandD', 'Electric', 'Manual', 'FRONT_HUB', 'Hybrid');

-- Insert into profile (users)
INSERT INTO profile (bike_shop_id, role, email, first_name, last_name, password) VALUES
                                                                                     (1, 'superadmin', 'superadmin1@example.com', 'John', 'Doe', '$2a$10$8Gvp/TpBPW9LZEuR6/FC7uwTy8Pb2ai4C3Gsl2sZxee3aoMI14n5u'),
                                                                                     (1, 'admin', 'admin1@example.com', 'Jane', 'Smith', '$2a$10$IGe5bqJUt6fhXbf5UMoAPuSoljDt56MYeugbW84zI8RIaLyatXpMm'),
                                                                                     (2, 'technician', 'tech1@example.com', 'Mike', 'Johnson', '$2a$10$YRZqdzigIUD4UIGHPxU8Y.yxVEoK7rGFb8JT1y/wCa5afHBUzV2xG'),
                                                                                     (3, 'bikeowner', 'owner1@example.com', 'Alice', 'Brown', '$2a$10$k4SsLRuDO1Dw3XrPq4MegecmCOkXTmb/0z0ZywH6WZ/VKFNKExqQ6'),
                                                                                     (4, 'superadmin', 'superadmin2@example.com', 'Robert', 'Wilson', '$2a$10$r6BoW7sqZ.UeSizHvbPtfetidcL3RHaDFuD5Ur0Cz2ktyODSoVTJ.'),
                                                                                     (5, 'admin', 'admin2@example.com', 'Emily', 'Davis', '$2a$10$BiyeOC51szuhSXC9IR5/m.vuh7FuoMGAioBZJnBs0BD7.u8OwaIZu'),
                                                                                     (1, 'technician', 'tech2@example.com', 'David', 'Martinez', '$2a$10$66cqt6H1sebQzkL9a5LIheFDYjclD1vpFdr8HbPHiZWVDoEkLtHjy'),
                                                                                     (2, 'bikeowner', 'owner2@example.com', 'Sarah', 'Garcia', '$2a$10$H5aCzQslj92bp5j00d3u5endIN.UQx/aCvjvOKyDsShLcAh1Essba'),
                                                                                     (3, 'superadmin', 'superadmin3@example.com', 'Michael', 'Miller', '$2a$10$LftKV7o26fjou2AwTuR2revglyNpS.MYErpFOxyjW7HZ2xIaDzjDG'),
                                                                                     (4, 'admin', 'admin3@example.com', 'Laura', 'Rodriguez', '$2a$10$ABdqUF1HxsupxuDaIZnWJ.bmF8g5vgUNj94P4YZ//2BNIJiQu5kRi'),
                                                                                     (5, 'technician', 'tech3@example.com', 'James', 'Hernandez', '$2a$10$Bk7Z0gErXBwKX.qlZpVCfeg62NImRn9H807zs7M3U2imV9Y61SwVW'),
                                                                                     (1, 'bikeowner', 'owner3@example.com', 'Linda', 'Lopez', '$2a$10$blDWPVe3vENl50OQ2GTcBuwDOMiS2ToMdcVXOY7dL2KF4VtecE9da'),
                                                                                     (2, 'superadmin', 'superadmin4@example.com', 'William', 'Gonzalez', '$2a$10$XwhEWz7/bTR1o.q6Fwi3ROlyLyAoUrLWP43rkyjWVRWrjWXsr3XFK'),
                                                                                     (3, 'admin', 'admin4@example.com', 'Barbara', 'Perez', '$2a$10$VRT2tzoH.h6Za4QZyM7wSelChgZRxN4svyXQPw5IDrhY0YbQSm80a'),
                                                                                     (4, 'technician', 'tech4@example.com', 'Richard', 'Taylor', '$2a$10$eV2TAsZpgOKF.JgZ1gypdeq.rpi651IMpIXXaW2nkhBInXG87wAbG'),
                                                                                     (5, 'bikeowner', 'owner4@example.com', 'Susan', 'Anderson', '$2a$10$4sZ3W6sszTuT5mAfIyHHmuK9J.XUTj0QGwGL0ZS4skfuQ6.3OogjO'),
                                                                                     (1, 'superadmin', 'superadmin5@example.com', 'Joseph', 'Thomas', '$2a$10$jf8zZASj7OleGZwguvvq6ucDLIy7iFDKa3Aak7M/GLAc.V2tDeGsS'),
                                                                                     (2, 'admin', 'admin5@example.com', 'Jessica', 'Lee', '$2a$10$SzljteqrizxPPJemt9HV/uU1AqsAsnpFoK9ZkGDc5Gs0QgLLeHL92'),
                                                                                     (3, 'technician', 'tech5@example.com', 'Thomas', 'White', '$2a$10$XeKpFBHCl247mIfnbrKct.39Z1xm8BhEhrfxJkzsmPOx1XdN8RYKa'),
                                                                                     (4, 'bikeowner', 'owner5@example.com', 'Karen', 'Harris', '$2a$10$OCSaCWwFRDctC82Bpc0b1OIQahRldlq2IAxePQUXW7FaRixj13aYq');

-- Insert into bike
INSERT INTO bike (accu_capacity, mileage, production_date, bike_model_id, owner_id, chassis_number) VALUES
                                                                                                        (10.5, 1200, '2022-01-15', 1, 4, 'CH123456789'),
                                                                                                        (12.0, 800, '2021-11-20', 2, 8, 'CH987654321'),
                                                                                                        (11.0, 1500, '2020-05-10', 3, 12, 'CH456789123'),
                                                                                                        (9.5, 2000, '2019-08-25', 4, 16, 'CH321654987');

-- Insert into bike_model_bikes
INSERT INTO bike_model_bikes (bike_model_id, bikes_id) VALUES
                                                           (1, 1),
                                                           (2, 2),
                                                           (3, 3),
                                                           (4, 4);

-- Insert into log
INSERT INTO log (profile_id, timestamp, message) VALUES
                                                     (1, '2023-10-01 10:00:00', 'User logged in'),
                                                     (2, '2023-10-01 10:05:00', 'Admin updated settings'),
                                                     (3, '2023-10-01 10:10:00', 'Technician performed maintenance'),
                                                     (4, '2023-10-01 10:15:00', 'Bike owner reported an issue');

-- Insert into profile_logs
INSERT INTO profile_logs (logs_id, profile_id) VALUES
                                                   (1, 1),
                                                   (2, 2),
                                                   (3, 3),
                                                   (4, 4);

-- Insert into software_error
INSERT INTO software_error (id, profile_id, timestamp, error_code, message, page) VALUES
                                                                                      (1, 1, '2023-10-01 10:20:00', 'ERORR_1', 'Login failed', 'Login Page'),
                                                                                      (2, 2, '2023-10-01 10:25:00', 'ERORR_2', 'Settings save failed', 'Settings Page');

-- Insert into test_bench
INSERT INTO test_bench (condition, production_date, sell_date, status, bikeshop_id, version) VALUES
                                                                                                 (true, '2022-03-01', NULL, true, 1, 1),
                                                                                                 (false, '2021-07-15', '2022-01-10', false, 2, 2),
                                                                                                 (true, '2023-01-20', NULL, true, 3, 1);

-- Insert into test
INSERT INTO test (assistance_level, battery_capacity, battery_current, battery_temperature, battery_voltage, bike_wheel_speed, cadance, charge_status, engine, engine_power, horizontal_inclination_sensor, load_cell, load_power, rol, rol_torque, status_plug, torque_crank, vertical_inclination_sensor, wheel_power, bike_id, date_time, technician_id, test_bench_id) VALUES
                                                                                                                                                                                                                                                                                                                                                                               (5, 10.5, 2.5, 30.0, 48.0, 25.0, 80, true, 1, 250.0, 0.5, 50.0, 200, 0.2, 10.0, true, 15.0, 0.3, 200.0, 1, '2023-10-01 11:00:00', 3, 1),
                                                                                                                                                                                                                                                                                                                                                                               (3, 12.0, 3.0, 35.0, 52.0, 30.0, 90, false, 2, 200.0, 0.6, 60.0, 250, 0.3, 15.0, false, 20.0, 0.4, 250.0, 2, '2023-10-01 11:30:00', 7, 2);

-- Insert into bike_tests
INSERT INTO bike_tests (bike_id, tests_id) VALUES
                                               (1, 1),
                                               (2, 2);

-- Insert into test_bench_error
INSERT INTO test_bench_error (id, test_id, timestamp, error_code, message) VALUES
                                                                               (1, 1, '2023-10-01 11:05:00', 'ERORR_1', 'Battery overheating'),
                                                                               (2, 2, '2023-10-01 11:35:00', 'ERORR_2', 'Engine power fluctuation');

-- Insert into profile_test_bench_errors
INSERT INTO profile_test_bench_errors (profile_id, test_bench_errors_id) VALUES
                                                                             (3, 1),
                                                                             (7, 2);

-- Insert into test_errors
INSERT INTO test_errors (errors_id, test_id) VALUES
                                                 (1, 1),
                                                 (2, 2);