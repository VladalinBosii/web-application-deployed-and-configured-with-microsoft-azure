-- Insert into bike_owner table
INSERT INTO public.profile(email, first_name, last_name, password,profile_type)
VALUES
    ( 'owner1@example.com', 'John', 'Doe', '$2a$10$8Gvp/TpBPW9LZEuR6/FC7uwTy8Pb2ai4C3Gsl2sZxee3aoMI14n5u','BIKEOWNER'), --pass1
    ( 'owner2@example.com', 'Jane', 'Smith', '$2a$10$IGe5bqJUt6fhXbf5UMoAPuSoljDt56MYeugbW84zI8RIaLyatXpMm','BIKEOWNER'), --pass2
    ( 'owner3@example.com', 'Alice', 'Johnson', '$2a$10$YRZqdzigIUD4UIGHPxU8Y.yxVEoK7rGFb8JT1y/wCa5afHBUzV2xG','BIKEOWNER'), --pass3
    ( 'owner4@example.com', 'Bob', 'Brown', '$2a$10$k4SsLRuDO1Dw3XrPq4MegecmCOkXTmb/0z0ZywH6WZ/VKFNKExqK6','BIKEOWNER'), --pass4
    ( 'owner5@example.com', 'Charlie', 'Davis', '$2a$10$r6BoW7sqZ.UeSizHvbPtfetidcL3RHaDFuD5Ur0Cz2ktyODSoVTJ.','BIKEOWNER'); --pass5

-- Insert into super_admin table
INSERT INTO public.profile (email, first_name, last_name, password,profile_type)
VALUES
    ('superadmin1@example.com', 'Super', 'Admin1', '$2a$10$BiyeOC51szuhSXC9IR5/m.vuh7FuoMGAioBZJnBs0BD7.u8OwaIZu','SUPERADMIN'), --pass6
    ('superadmin2@example.com', 'Super', 'Admin2', '$2a$10$66cqt6H1sebQzkL9a5LIheFDYjclD1vpFdr8HbPHiZWVDoEkLtHjy','SUPERADMIN'), --pass7
    ('superadmin3@example.com', 'Super', 'Admin3', '$2a$10$H5aCzQslj92bp5j00d3u5endIN.UQx/aCvjvOKyDsShLcAh1Essba','SUPERADMIN'), --pass8
    ('superadmin4@example.com', 'Super', 'Admin4', '$2a$10$LftKV7o26fjou2AwTuR2revglyNpS.MYErpFOxyjW7HZ2xIaDzjDG','SUPERADMIN'), --pass9
    ( 'superadmin5@example.com', 'Super', 'Admin5', '$2a$10$ABdqUF1HxsupxuDaIZnWJ.bmF8g5vgUNj94P4YZ//2BNIJiQu5kRi','SUPERADMIN'); --pass10

-- Insert into bike_shop table (required for admin and technician)
INSERT INTO public.bike_shop (city, country, name)
VALUES
    ('New York', 'USA', 'Bike Shop 1'),
    ('London', 'UK', 'Bike Shop 2'),
    ('Berlin', 'Germany', 'Bike Shop 3'),
    ( 'Paris', 'France', 'Bike Shop 4'),
    ('Tokyo', 'Japan', 'Bike Shop 5');

-- Insert into admin table
INSERT INTO public.profile (email, first_name, last_name, password,profile_type)
VALUES
    (  'admin1@example.com', 'Admin', 'One', '$2a$10$Bk7Z0gErXBwKX.qlZpVCfeg62NImRn9H807zs7M3U2imV9Y61SwVW','ADMIN'), --pass11
    (  'admin2@example.com', 'Admin', 'Two', '$2a$10$blDWPVe3vENl50OQ2GTcBuwDOMiS2ToMdcVXOY7dL2KF4VtecE9da','ADMIN'), --pass12
    ( 'admin3@example.com', 'Admin', 'Three', '$2a$10$XwhEWz7/bTR1o.q6Fwi3ROlyLyAoUrLWP43rkyjWVRWrjWXsr3XFK','ADMIN'), --pass13
    ( 'admin4@example.com', 'Admin', 'Four', '$2a$10$VRT2tzoH.h6Za4QZyM7wSelChgZRxN4svyXQPw5IDrhY0YbQSm80a','ADMIN'), --pass14
    (  'admin5@example.com', 'Admin', 'Five', '$2a$10$eV2TAsZpgOKF.JgZ1gypdeq.rpi651IMpIXXaW2nkhBInXG87wAbG','ADMIN'); --pass15

-- Insert into technician table
INSERT INTO public.profile (email, first_name, last_name, password,profile_type)
VALUES
    (  'tech1@example.com', 'Tech', 'One', '$2a$10$4sZ3W6sszTuT5mAfIyHHmuK9J.XUTj0QGwGL0ZS4skfuQ6.3OogjO','TECHNICIAN'), --pass16
    (  'tech2@example.com', 'Tech', 'Two', '$2a$10$jf8zZASj7OleGZwguvvq6ucDLIy7iFDKa3Aak7M/GLAc.V2tDeGsS','TECHNICIAN'), --pass17
    (  'tech3@example.com', 'Tech', 'Three', '$2a$10$SzljteqrizxPPJemt9HV/uU1AqsAsnpFoK9ZkGDc5Gs0QgLLeHL92','TECHNICIAN'), --pass18
    ('tech4@example.com', 'Tech', 'Four', '$2a$10$XeKpFBHCl247mIfnbrKct.39Z1xm8BhEhrfxJkzsmPOx1XdN8RYKa','TECHNICIAN'), --pass19
    ( 'tech5@example.com', 'Tech', 'Five', '$2a$10$OCSaCWwFRDctC82Bpc0b1OIQahRldlq2IAxePQUXW7FaRixj13aYq','TECHNICIAN'); --pass20

--Insert into profile_bike_shop
INSERT INTO public.profile_bike_shop (bike_shop_id,profile_id)
VALUES
(1,1),
(2,2),
(3,3),
(4,4),
(5,5),
(1,11),
(2,12),
(3,13),
(4,14),
(5,15),
(1,16),
(2,17),
(3,18),
(4,19),
(5,20);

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
    (550.0, 1200.0, '2022-02-01', 2, 'CH1000002', 1),  -- Bike 2

    -- Shop 2 bikes (admin2, tech2)
    (600.0, 1500.0, '2021-03-01', 1, 'CH2000001', 2),  -- Bike 3
    (480.0, 1800.0, '2021-04-01', 2, 'CH2000002', 2),  -- Bike 4

    -- Shop 3 bikes (admin3, tech3)
    (520.0, 2000.0, '2020-05-01', 1, 'CH3000001', 3),  -- Bike 5
    (530.0, 2100.0, '2020-06-01', 2, 'CH3000002', 3),  -- Bike 6

    -- Shop 4 bikes (admin4, tech4)
    (540.0, 2200.0, '2019-07-01', 1, 'CH4000001', 4),  -- Bike 7
    (560.0, 2300.0, '2019-08-01', 2, 'CH4000002', 4),  -- Bike 8

    -- Shop 5 bikes (admin5, tech5)
    (580.0, 2400.0, '2018-09-01', 1, 'CH5000001', 5),  -- Bike 9
    (590.0, 2500.0, '2018-10-01', 2, 'CH5000002', 5);  -- Bike 10

-- Insert into test_bench (one per shop)
INSERT INTO public.test_bench (production_date, bike_shop_id, version)
VALUES
    ( '2020-01-01',  1, 1),  -- Test Bench 1 (Shop 1)
    ( '2020-02-01',  2, 1),  -- Test Bench 2 (Shop 2)
    ( '2020-03-01', 3, 1),  -- Test Bench 3 (Shop 3)
    ( '2020-04-01',  4, 1),  -- Test Bench 4 (Shop 4)
    ( '2020-05-01', 5, 1);  -- Test Bench 5 (Shop 5)

INSERT INTO public.test (test_id, saved_at, bike_id, test_bench_id, technician_id, horizontal_range, vertical_range)
VALUES
    (1, '2023-10-01 10:00:00', 1, 1, 16,3.0,3.0),
    (2, '2023-10-02 10:00:00', 2, 1, 16,3.0,3.0),
    (3, '2023-10-03 10:00:00', 3, 2, 17,3.0,3.0),
    (4, '2023-10-04 10:00:00', 4, 2, 17,3.0,3.0),
    (5, '2023-10-05 10:00:00', 5, 3, 18,3.0,3.0),
    (6, '2023-10-06 10:00:00', 6, 3, 18,3.0,3.0),
    (7, '2023-10-07 10:00:00', 7, 4, 19,3.0,3.0),
    (8, '2023-10-08 10:00:00', 8, 4, 19,3.0,3.0),
    (9, '2023-10-09 10:00:00', 9, 5, 20,3.0,3.0),
    (10, '2023-10-10 10:00:00', 10, 5, 20,3.0,3.0);


INSERT INTO public.test_result (
    test_id, timestamp, battery_voltage, battery_current, battery_capacity,
    battery_temperature_celsius, charge_status, assistance_level, torque_crank_nm,
    bike_wheel_speed_kmh, cadance_rpm, engine_rpm, engine_power_watt, wheel_power_watt,
    roll_torque, loadcell_n, rol_hz, horizontal_inclination, vertical_inclination,
    load_power, status_plug
) VALUES
-- Test ID 1
(1, '2023-10-01 10:00:00', 48.0, 10.0, 500.0, 25.0, true, 3, 15.0, 30.0, 80, 1, 250.0, 200.0, 10.0, 100.0, 2.0, 5.0, 3.0, 200, true),
(1, '2023-10-01 10:00:05', 48.1, 10.1, 500.0, 25.1, true, 3, 15.2, 30.5, 81, 1, 252.0, 202.0, 10.1, 101.0, 2.1, 5.1, 3.1, 201, true),
(1, '2023-10-01 10:00:10', 48.2, 10.2, 500.0, 25.2, true, 3, 15.3, 31.0, 82, 1, 254.0, 204.0, 10.2, 102.0, 2.2, 5.2, 3.2, 202, true),

-- Test ID 2
(2, '2023-10-02 11:00:00', 49.0, 11.0, 550.0, 26.0, true, 2, 15.4, 32.0, 83, 1, 260.0, 210.0, 10.3, 103.0, 2.3, 5.3, 3.3, 203, true),
(2, '2023-10-02 11:00:05', 49.1, 11.1, 550.0, 26.1, true, 2, 15.5, 32.5, 84, 1, 262.0, 212.0, 10.4, 104.0, 2.4, 5.4, 3.4, 204, true),
(2, '2023-10-02 11:00:10', 49.2, 11.2, 550.0, 26.2, true, 2, 15.6, 33.0, 85, 1, 264.0, 214.0, 10.5, 105.0, 2.5, 5.5, 3.5, 205, true),

-- Test ID 3
(3, '2023-10-03 12:00:00', 50.0, 12.0, 600.0, 27.0, true, 3, 15.7, 34.0, 86, 1, 270.0, 220.0, 10.6, 106.0, 2.6, 5.6, 3.6, 206, true),
(3, '2023-10-03 12:00:05', 50.1, 12.1, 600.0, 27.1, true, 3, 15.8, 34.5, 87, 1, 272.0, 222.0, 10.7, 107.0, 2.7, 5.7, 3.7, 207, true),
(3, '2023-10-03 12:00:10', 50.2, 12.2, 600.0, 27.2, true, 3, 15.9, 35.0, 88, 1, 274.0, 224.0, 10.8, 108.0, 2.8, 5.8, 3.8, 208, true);
