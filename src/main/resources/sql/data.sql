-- Insert into bike_owner table
INSERT INTO public.bike_owner (id, email, first_name, last_name, password)
VALUES
    (1, 'owner1@example.com', 'John', 'Doe', '$2a$10$8Gvp/TpBPW9LZEuR6/FC7uwTy8Pb2ai4C3Gsl2sZxee3aoMI14n5u'), --pass1
    (2, 'owner2@example.com', 'Jane', 'Smith', '$2a$10$IGe5bqJUt6fhXbf5UMoAPuSoljDt56MYeugbW84zI8RIaLyatXpMm'), --pass2
    (3, 'owner3@example.com', 'Alice', 'Johnson', '$2a$10$YRZqdzigIUD4UIGHPxU8Y.yxVEoK7rGFb8JT1y/wCa5afHBUzV2xG'), --pass3
    (4, 'owner4@example.com', 'Bob', 'Brown', '$2a$10$k4SsLRuDO1Dw3XrPq4MegecmCOkXTmb/0z0ZywH6WZ/VKFNKExqK6'), --pass4
    (5, 'owner5@example.com', 'Charlie', 'Davis', '$2a$10$r6BoW7sqZ.UeSizHvbPtfetidcL3RHaDFuD5Ur0Cz2ktyODSoVTJ.'); --pass5

-- Insert into super_admin table
INSERT INTO public.super_admin (id, email, first_name, last_name, password)
VALUES
    (1, 'superadmin1@example.com', 'Super', 'Admin1', '$2a$10$BiyeOC51szuhSXC9IR5/m.vuh7FuoMGAioBZJnBs0BD7.u8OwaIZu'), --pass6
    (2, 'superadmin2@example.com', 'Super', 'Admin2', '$2a$10$66cqt6H1sebQzkL9a5LIheFDYjclD1vpFdr8HbPHiZWVDoEkLtHjy'), --pass7
    (3, 'superadmin3@example.com', 'Super', 'Admin3', '$2a$10$H5aCzQslj92bp5j00d3u5endIN.UQx/aCvjvOKyDsShLcAh1Essba'), --pass8
    (4, 'superadmin4@example.com', 'Super', 'Admin4', '$2a$10$LftKV7o26fjou2AwTuR2revglyNpS.MYErpFOxyjW7HZ2xIaDzjDG'), --pass9
    (5, 'superadmin5@example.com', 'Super', 'Admin5', '$2a$10$ABdqUF1HxsupxuDaIZnWJ.bmF8g5vgUNj94P4YZ//2BNIJiQu5kRi'); --pass10

-- Insert into bike_shop table (required for admin and technician)
INSERT INTO public.bike_shop (id, city, country, name)
VALUES
    (1, 'New York', 'USA', 'Bike Shop 1'),
    (2, 'London', 'UK', 'Bike Shop 2'),
    (3, 'Berlin', 'Germany', 'Bike Shop 3'),
    (4, 'Paris', 'France', 'Bike Shop 4'),
    (5, 'Tokyo', 'Japan', 'Bike Shop 5');

-- Insert into admin table
INSERT INTO public.admin (id, bike_shop_id, email, first_name, last_name, password)
VALUES
    (1, 1, 'admin1@example.com', 'Admin', 'One', '$2a$10$Bk7Z0gErXBwKX.qlZpVCfeg62NImRn9H807zs7M3U2imV9Y61SwVW'), --pass11
    (2, 2, 'admin2@example.com', 'Admin', 'Two', '$2a$10$blDWPVe3vENl50OQ2GTcBuwDOMiS2ToMdcVXOY7dL2KF4VtecE9da'), --pass12
    (3, 3, 'admin3@example.com', 'Admin', 'Three', '$2a$10$XwhEWz7/bTR1o.q6Fwi3ROlyLyAoUrLWP43rkyjWVRWrjWXsr3XFK'), --pass13
    (4, 4, 'admin4@example.com', 'Admin', 'Four', '$2a$10$VRT2tzoH.h6Za4QZyM7wSelChgZRxN4svyXQPw5IDrhY0YbQSm80a'), --pass14
    (5, 5, 'admin5@example.com', 'Admin', 'Five', '$2a$10$eV2TAsZpgOKF.JgZ1gypdeq.rpi651IMpIXXaW2nkhBInXG87wAbG'); --pass15

-- Insert into technician table
INSERT INTO public.technician (id, bike_shop_id, email, first_name, last_name, password)
VALUES
    (1, 1, 'tech1@example.com', 'Tech', 'One', '$2a$10$4sZ3W6sszTuT5mAfIyHHmuK9J.XUTj0QGwGL0ZS4skfuQ6.3OogjO'), --pass16
    (2, 2, 'tech2@example.com', 'Tech', 'Two', '$2a$10$jf8zZASj7OleGZwguvvq6ucDLIy7iFDKa3Aak7M/GLAc.V2tDeGsS'), --pass17
    (3, 3, 'tech3@example.com', 'Tech', 'Three', '$2a$10$SzljteqrizxPPJemt9HV/uU1AqsAsnpFoK9ZkGDc5Gs0QgLLeHL92'), --pass18
    (4, 4, 'tech4@example.com', 'Tech', 'Four', '$2a$10$XeKpFBHCl247mIfnbrKct.39Z1xm8BhEhrfxJkzsmPOx1XdN8RYKa'), --pass19
    (5, 5, 'tech5@example.com', 'Tech', 'Five', '$2a$10$OCSaCWwFRDctC82Bpc0b1OIQahRldlq2IAxePQUXW7FaRixj13aYq'); --pass20

-- Insert into bike_model (add more models)
INSERT INTO public.bike_model (engine_power_max, engine_power_nominal, engine_torque, max_support, bike_size, brand, engine_type, gear_type, powertrain, type)
VALUES
    (600.0, 300.0, 60.0, 130.0, 'XL', 'BrandC', 'Hybrid', 'Automatic', 'FRONT_HUB', 'Road'),
    (550.0, 275.0, 55.0, 125.0, 'S', 'BrandD', 'Electric', 'Manual', 'REAR_HUB', 'Hybrid'),
    (480.0, 240.0, 48.0, 115.0, 'M', 'BrandE', 'Electric', 'Automatic', 'MID_DRIVE', 'City');

-- Insert into bike (10 bikes)
INSERT INTO public.bike (accu_capacity, mileage, production_date, bike_model_id, chassis_number, owner_id)
VALUES
    -- Shop 1 bikes (admin1, tech1)
    (500.0, 1000.0, '2022-01-01', 1, 'CH1000001', 1),  -- Bike 1
    (550.0, 1200.0, '2022-02-01', 2, 'CH1000002', 2),  -- Bike 2

    -- Shop 2 bikes (admin2, tech2)
    (600.0, 1500.0, '2021-03-01', 1, 'CH2000001', 3),  -- Bike 3
    (480.0, 1800.0, '2021-04-01', 2, 'CH2000002', 4),  -- Bike 4

    -- Shop 3 bikes (admin3, tech3)
    (520.0, 2000.0, '2020-05-01', 1, 'CH3000001', 5),  -- Bike 5
    (530.0, 2100.0, '2020-06-01', 2, 'CH3000002', 1),  -- Bike 6

    -- Shop 4 bikes (admin4, tech4)
    (540.0, 2200.0, '2019-07-01', 1, 'CH4000001', 2),  -- Bike 7
    (560.0, 2300.0, '2019-08-01', 2, 'CH4000002', 3),  -- Bike 8

    -- Shop 5 bikes (admin5, tech5)
    (580.0, 2400.0, '2018-09-01', 1, 'CH5000001', 4),  -- Bike 9
    (590.0, 2500.0, '2018-10-01', 2, 'CH5000002', 5);  -- Bike 10

-- Insert into test_bench (one per shop)
INSERT INTO public.test_bench (condition, production_date, sell_date, status, bike_shop_id, version)
VALUES
    (true, '2020-01-01', NULL, true, 1, 1),  -- Test Bench 1 (Shop 1)
    (true, '2020-02-01', NULL, true, 2, 1),  -- Test Bench 2 (Shop 2)
    (true, '2020-03-01', NULL, true, 3, 1),  -- Test Bench 3 (Shop 3)
    (true, '2020-04-01', NULL, true, 4, 1),  -- Test Bench 4 (Shop 4)
    (true, '2020-05-01', NULL, true, 5, 1);  -- Test Bench 5 (Shop 5)

-- Insert into test (link bikes to technicians/shops)
INSERT INTO public.test (
    assistance_level, battery_capacity, battery_current, battery_temperature, battery_voltage,
    bike_wheel_speed, cadance, charge_status, engine, engine_power, horizontal_inclination_sensor,
    load_cell, load_power, rol, rol_torque, status_plug, torque_crank, vertical_inclination_sensor,
    wheel_power, bike_id, date_time, test_bench_id, technician_id
)
VALUES
    -- Shop 1 tests (tech1)
    (3, 500.0, 10.0, 25.0, 48.0, 30.0, 80, true, 1, 250.0, 5.0, 100.0, 200, 2.0, 10.0, true, 15.0, 3.0, 200.0, 1, '2023-10-01 10:00:00', 1, 1),  -- Bike 1
    (2, 550.0, 11.0, 26.0, 49.0, 31.0, 81, true, 1, 260.0, 5.1, 101.0, 201, 2.1, 10.1, true, 15.1, 3.1, 201.0, 2, '2023-10-02 10:00:00', 1, 1),  -- Bike 2

    -- Shop 2 tests (tech2)
    (3, 600.0, 12.0, 27.0, 50.0, 32.0, 82, true, 1, 270.0, 5.2, 102.0, 202, 2.2, 10.2, true, 15.2, 3.2, 202.0, 3, '2023-10-03 10:00:00', 2, 2),  -- Bike 3
    (2, 480.0, 13.0, 28.0, 51.0, 33.0, 83, true, 1, 280.0, 5.3, 103.0, 203, 2.3, 10.3, true, 15.3, 3.3, 203.0, 4, '2023-10-04 10:00:00', 2, 2),  -- Bike 4

    -- Shop 3 tests (tech3)
    (3, 520.0, 14.0, 29.0, 52.0, 34.0, 84, true, 1, 290.0, 5.4, 104.0, 204, 2.4, 10.4, true, 15.4, 3.4, 204.0, 5, '2023-10-05 10:00:00', 3, 3),  -- Bike 5
    (2, 530.0, 15.0, 30.0, 53.0, 35.0, 85, true, 1, 300.0, 5.5, 105.0, 205, 2.5, 10.5, true, 15.5, 3.5, 205.0, 6, '2023-10-06 10:00:00', 3, 3),  -- Bike 6

    -- Shop 4 tests (tech4)
    (3, 540.0, 16.0, 31.0, 54.0, 36.0, 86, true, 1, 310.0, 5.6, 106.0, 206, 2.6, 10.6, true, 15.6, 3.6, 206.0, 7, '2023-10-07 10:00:00', 4, 4),  -- Bike 7
    (2, 560.0, 17.0, 32.0, 55.0, 37.0, 87, true, 1, 320.0, 5.7, 107.0, 207, 2.7, 10.7, true, 15.7, 3.7, 207.0, 8, '2023-10-08 10:00:00', 4, 4),  -- Bike 8

    -- Shop 5 tests (tech5)
    (3, 580.0, 18.0, 33.0, 56.0, 38.0, 88, true, 1, 330.0, 5.8, 108.0, 208, 2.8, 10.8, true, 15.8, 3.8, 208.0, 9, '2023-10-09 10:00:00', 5, 5),  -- Bike 9
    (2, 590.0, 19.0, 34.0, 57.0, 39.0, 89, true, 1, 340.0, 5.9, 109.0, 209, 2.9, 10.9, true, 15.9, 3.9, 209.0, 10, '2023-10-10 10:00:00', 5, 5);  -- Bike 10
-- Insert into test_bench_error
INSERT INTO public.test_bench_error (id,test_id, timestamp, error_code, message)
VALUES
    (1,1, '2023-10-01 10:05:00', 'ERORR_1', 'Battery voltage low'),
    (2,2, '2023-10-02 11:10:00', 'ERORR_2', 'Engine power fluctuation');

-- Insert into software_error
INSERT INTO public.software_error (id, profile_id, timestamp, error_code, message, page)
VALUES
    (1, 1, '2023-10-01 09:00:00', 'ERORR_1', 'Login failed', 'LoginPage'),
    (2, 2, '2023-10-02 10:00:00', 'ERORR_2', 'Data not found', 'Dashboard');

-- Insert into log
INSERT INTO public.log (profile_id, timestamp, message)
VALUES
    (1, '2023-10-01 09:30:00', 'User logged in'),
    (2, '2023-10-02 10:30:00', 'Data fetched successfully');