INSERT INTO GRP(name, currency) VALUES ('Viaje Medellín', 'COP');
-- Members
INSERT INTO MEMBER_TBL(group_id, name, email) VALUES (1,'Ana','ana@example.com'), (1,'Bob','bob@example.com'), (1,'Carlos','carlos@example.com');
-- Expenses: Ana paga 150000 (equal), Bob paga 90000 (percentage)
INSERT INTO EXPENSE(group_id, paid_by_member_id, amount, description, strategy, details_json, at_time) VALUES
(1, 1, 150000, 'Alojamiento', 'equal', '{}', CURRENT_TIMESTAMP()),
(1, 2, 90000, 'Mercado', 'percentage', '{"percentages":{"1":40,"2":30,"3":30}}', CURRENT_TIMESTAMP());
-- Payments (mock requested)
INSERT INTO PAYMENT(group_id, from_member_id, to_member_id, amount, provider, link, status, at_time) VALUES
(1, 3, 1, 50000, 'nequi', 'https://nequi.example/link/1/1/50000', 'REQUESTED', CURRENT_TIMESTAMP());
