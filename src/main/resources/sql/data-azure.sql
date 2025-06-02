IF NOT EXISTS (
    SELECT 1 FROM profile WHERE email = 'superadmin1@example.com'
)
    INSERT INTO profile(email, first_name, last_name, password, profile_type)
    VALUES (
               'superadmin1@example.com',
               'Super',
               'Admin1',
               '$2a$10$BiyeOC51szuhSXC9IR5/m.vuh7FuoMGAioBZJnBs0BD7.u8OwaIZu',
               'SUPERADMIN'
           );