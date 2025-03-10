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
                                                                                            (1, 'ADMIN', 'admin1@nybikeshop.com', 'Alice', 'Johnson', 'pass1'),
                                                                                            (1, 'TECHNICIAN', 'tech1@nybikeshop.com', 'Bob', 'Smith', 'pass2'),
                                                                                            (2, 'ADMIN', 'admin2@sfcyclehub.com', 'Carol', 'Williams', 'pass3'),
                                                                                            (2, 'TECHNICIAN', 'tech2@sfcyclehub.com', 'Dave', 'Brown', 'pass4'),
                                                                                            (3, 'ADMIN', 'admin3@londonpedalers.co.uk', 'Eve', 'Davis', 'pass5'),
                                                                                            (3, 'CUSTOMER', 'cust1@londonpedalers.co.uk', 'Frank', 'Miller', 'pass6'),
                                                                                            (4, 'ADMIN', 'admin4@berlinbikegarage.de', 'Grace', 'Wilson', 'pass7'),
                                                                                            (4, 'TECHNICIAN', 'tech3@berlinbikegarage.de', 'Heidi', 'Moore', 'pass8'),
                                                                                            (5, 'ADMIN', 'admin5@tokyowheels.jp', 'Ivan', 'Taylor', 'pass9'),
                                                                                            (5, 'TECHNICIAN', 'tech4@tokyowheels.jp', 'Judy', 'Anderson', 'pass10'),
                                                                                            (6, 'ADMIN', 'admin6@pariscycle.fr', 'Karl', 'Thomas', 'pass11'),
                                                                                            (6, 'TECHNICIAN', 'tech5@pariscycle.fr', 'Laura', 'Jackson', 'pass12'),
                                                                                            (7, 'ADMIN', 'admin7@sydneysokes.au', 'Mallory', 'White', 'pass13'),
                                                                                            (7, 'TECHNICIAN', 'tech6@sydneysokes.au', 'Niaj', 'Harris', 'pass14'),
                                                                                            (8, 'ADMIN', 'admin8@torontobike.ca', 'Olivia', 'Martin', 'pass15'),
                                                                                            (8, 'CUSTOMER', 'cust2@torontobike.ca', 'Peggy', 'Thompson', 'pass16'),
                                                                                            (9, 'ADMIN', 'admin9@amsterdambicycles.nl', 'Quentin', 'Garcia', 'pass17'),
                                                                                            (9, 'TECHNICIAN', 'tech7@amsterdambicycles.nl', 'Rupert', 'Martinez', 'pass18'),
                                                                                            (10, 'ADMIN', 'admin10@barcelonabike.es', 'Sybil', 'Robinson', 'pass19'),
                                                                                            (10, 'CUSTOMER', 'cust3@barcelonabike.es', 'Trent', 'Clark', 'pass20');
