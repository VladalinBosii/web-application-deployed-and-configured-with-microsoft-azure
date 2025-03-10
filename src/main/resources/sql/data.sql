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