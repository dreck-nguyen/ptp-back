INSERT INTO currency (id, name)
VALUES (1, 'VND');
INSERT INTO currency (id, name)
VALUES (2, 'USD');
INSERT INTO currency (id, name)
VALUES (3, 'EUR');

INSERT INTO country (id, name)
VALUES (1, 'Vietnam');
INSERT INTO country (id, name)
VALUES (2, 'South Korea');
INSERT INTO country (id, name)
VALUES (3, 'Japan');

INSERT INTO place (id, name, country_id)
VALUES (1, 'Hanoi', 1);
INSERT INTO place (id, name, country_id)
VALUES (2, 'Ho Chi Minh City', 1);
INSERT INTO place (id, name, country_id)
VALUES (3, 'Seoul', 2);
INSERT INTO place (id, name, country_id)
VALUES (4, 'Busan', 2);
INSERT INTO place (id, name, country_id)
VALUES (5, 'Tokyo', 3);
INSERT INTO place (id, name, country_id)
VALUES (6, 'Osaka', 3);
INSERT INTO place (id, name, country_id)
VALUES (7, 'Da Nang City', 1);

INSERT INTO journey (id, name, country_id, place_id, from_date, to_date, currency_id, duration_days, duration_nights,
                     amount, status, image_url)
VALUES (1, 'Hà Nội City Tour', 1, 1, '2025-01-10', '2025-01-14', 1, 5, 4, 15000000.00, 'COMPLETED', 'hanoi_image_url'),
       (2, 'Khám phá Seoul', 2, 3, '2025-05-20', '2025-05-27', 2, 8, 7, 1200.50, 'PLANNING', 'seoul_image_url');

ALTER TABLE journey ALTER COLUMN id RESTART WITH 3;

ALTER TABLE currency ALTER COLUMN id RESTART WITH 4;
ALTER TABLE country ALTER COLUMN id RESTART WITH 4;
ALTER TABLE place ALTER COLUMN id RESTART WITH 7;