-- ==================================================================
-- Script SQL COMPLEMENTAR para o banco de dados appointment_db
-- Sistema de Agendamento de Vacinas COVID-19
-- ==================================================================
-- IMPORTANTE: Este script ADICIONA dados aos já existentes
-- Garantindo MÍNIMO de 10 registros por tabela:
--   - patient: 11 existentes + 9 novos = 20 total ✅
--   - health_unit: 4 existentes + 6 novos = 10 total ✅
--   - vaccine: 4 existentes + 6 novos = 10 total ✅
--   - appointment: 12 existentes + 20+ novos = 32+ total ✅
-- ==================================================================

-- ==================================================================
-- 1. ADICIONAR MAIS UNIDADES DE SAÚDE (mínimo 10 total)
-- ==================================================================

INSERT INTO health_unit (id, name, district) VALUES
(5, 'UBS São Pedro', 'Centro'),
(6, 'UBS Boa Esperança', 'Zona Sul'),
(7, 'UBS Jardim América', 'Zona Leste'),
(8, 'UBS Parque Industrial', 'Zona Oeste'),
(9, 'UBS Vila Mariana', 'Zona Norte'),
(10, 'UBS Santa Luzia', 'Centro');

-- ==================================================================
-- 2. ADICIONAR MAIS VACINAS (mínimo 10 total)
-- ==================================================================

INSERT INTO vaccine (id, name, manufacturer, doses_required) VALUES
(5, 'Pfizer Bivalente', 'Pfizer', 1),
(6, 'Moderna Bivalente', 'Moderna', 1),
(7, 'Sputnik V', 'Gamaleya', 2),
(8, 'Novavax', 'Novavax', 2),
(9, 'Sinopharm', 'Sinopharm', 2),
(10, 'Covaxin', 'Bharat Biotech', 2);

-- ==================================================================
-- 3. ADICIONAR MAIS PACIENTES (mínimo 10 total)
-- ==================================================================

INSERT INTO patient (id, name, birth_date, creation_date) VALUES
(12, 'Mariana Alves', '1987-08-15', '2025-12-01 10:00:00'),
(13, 'Pedro Henrique', '1993-03-22', '2025-12-02 11:30:00'),
(14, 'Camila Santos', '1991-07-09', '2025-12-03 14:20:00'),
(15, 'Roberto Silva', '1980-12-30', '2025-12-04 09:15:00'),
(16, 'Tatiana Costa', '1996-05-18', '2025-12-05 16:45:00'),
(17, 'Marcos Paulo', '1989-11-25', '2025-12-06 08:30:00'),
(18, 'Beatriz Ferreira', '1994-02-14', '2025-12-07 12:00:00'),
(19, 'André Luiz', '2001-09-07', '2025-12-08 15:20:00'),
(20, 'Patricia Rodrigues', '1986-04-03', '2025-12-08 17:30:00');

-- ==================================================================
-- 3. ADICIONAR MAIS AGENDAMENTOS
-- ==================================================================
-- Garantindo que todas as consultas retornem resultados:

-- Agendamentos do MÊS ATUAL (Dezembro 2025) - para findCurrentMonthAppointments()
INSERT INTO appointment (id, appointment_date, appointment_time, status_description, creation_date, patient_id, vaccine_id, health_unit_id) VALUES
(13, '2025-12-11', '08:30:00', 'Confirmado', '2025-12-05 10:00:00', 12, 1, 1),
(14, '2025-12-13', '09:00:00', 'Confirmado', '2025-12-06 11:00:00', 13, 2, 2),
(15, '2025-12-16', '10:30:00', 'Pendente', '2025-12-06 14:30:00', 14, 3, 3),
(16, '2025-12-18', '14:00:00', 'Confirmado', '2025-12-07 09:00:00', 15, 1, 1),
(17, '2025-12-22', '15:30:00', 'Confirmado', '2025-12-07 15:00:00', 16, 2, 2);

-- Agendamentos FUTUROS (mais de 30 dias) - para findFutureAppointments()
-- Data atual: 2025-12-09, então > 2026-01-08
INSERT INTO appointment (id, appointment_date, appointment_time, status_description, creation_date, patient_id, vaccine_id, health_unit_id) VALUES
(18, '2026-02-15', '08:00:00', 'Pendente', '2025-12-07 10:00:00', 17, 4, 2),
(19, '2026-03-20', '09:30:00', 'Pendente', '2025-12-08 11:30:00', 18, 5, 3),
(20, '2026-04-10', '11:00:00', 'Pendente', '2025-12-08 13:00:00', 19, 6, 1);

-- Agendamentos CRIADOS RECENTEMENTE (últimos 7 dias) - para findRecentCreations()
-- Data atual: 2025-12-09, então >= 2025-12-02
INSERT INTO appointment (id, appointment_date, appointment_time, status_description, creation_date, patient_id, vaccine_id, health_unit_id) VALUES
(21, '2025-12-25', '10:00:00', 'Pendente', '2025-12-08 08:00:00', 1, 1, 1),
(22, '2025-12-28', '11:30:00', 'Confirmado', '2025-12-08 14:00:00', 3, 2, 2),
(23, '2025-12-30', '13:00:00', 'Pendente', '2025-12-09 09:00:00', 5, 3, 3),
(24, '2026-01-05', '14:30:00', 'Pendente', '2025-12-09 10:30:00', 7, 1, 1);

-- Agendamentos de DOSE ÚNICA - para findSingleDoseAppointments()
-- (vacinas com doses_required = 1: Janssen=4, Pfizer Bivalente=5, Moderna Bivalente=6)
INSERT INTO appointment (id, appointment_date, appointment_time, status_description, creation_date, patient_id, vaccine_id, health_unit_id) VALUES
(25, '2025-12-12', '08:00:00', 'Confirmado', '2025-12-03 10:00:00', 20, 5, 2),
(26, '2025-12-14', '09:00:00', 'Confirmado', '2025-12-04 11:00:00', 12, 6, 3),
(27, '2025-12-17', '10:00:00', 'Pendente', '2025-12-05 12:00:00', 13, 4, 1);

-- Mais agendamentos para ESTATÍSTICAS (GROUP BY)
-- Distribuir melhor por fabricantes e bairros
INSERT INTO appointment (id, appointment_date, appointment_time, status_description, creation_date, patient_id, vaccine_id, health_unit_id) VALUES
(28, '2025-12-19', '11:00:00', 'Confirmado', '2025-12-03 13:00:00', 14, 1, 1), -- Pfizer, Centro
(29, '2025-12-21', '12:00:00', 'Confirmado', '2025-12-04 14:00:00', 15, 1, 2), -- Pfizer, Zona Sul
(30, '2025-12-23', '13:00:00', 'Pendente', '2025-12-05 15:00:00', 16, 2, 2),   -- Sinovac, Zona Sul
(31, '2025-12-24', '14:00:00', 'Pendente', '2025-12-06 16:00:00', 17, 2, 3),   -- Sinovac, Zona Norte
(32, '2025-12-26', '15:00:00', 'Confirmado', '2025-12-07 17:00:00', 18, 3, 3); -- AstraZeneca, Zona Norte

-- ==================================================================
-- QUERIES DE VERIFICAÇÃO
-- ==================================================================

-- 1. Listagem completa (deve retornar todos os agendamentos)
SELECT COUNT(*) as total_agendamentos FROM appointment;

-- 2. Agendamentos por fabricante Pfizer
SELECT COUNT(*) as pfizer_appointments 
FROM appointment a 
JOIN vaccine v ON a.vaccine_id = v.id 
WHERE v.manufacturer LIKE '%Pfizer%';

-- 3. Agendamentos por fabricante Sinovac
SELECT COUNT(*) as sinovac_appointments 
FROM appointment a 
JOIN vaccine v ON a.vaccine_id = v.id 
WHERE v.manufacturer LIKE '%Sinovac%';

-- 4. Estatísticas por distrito
SELECT hu.district, COUNT(a.id) as total
FROM appointment a
JOIN health_unit hu ON a.health_unit_id = hu.id
GROUP BY hu.district
ORDER BY total DESC;

-- 5. Estatísticas por vacina
SELECT v.name, COUNT(a.id) as total
FROM appointment a
JOIN vaccine v ON a.vaccine_id = v.id
GROUP BY v.name
ORDER BY total DESC;

-- 6. Unidades com mais de 2 agendamentos (HAVING)
SELECT hu.name, COUNT(a.id) as total
FROM appointment a
JOIN health_unit hu ON a.health_unit_id = hu.id
GROUP BY hu.name
HAVING COUNT(a.id) >= 2
ORDER BY total DESC;

-- 7. Agendamentos do mês atual (Dezembro 2025)
SELECT COUNT(*) as dezembro_2025 
FROM appointment 
WHERE MONTH(appointment_date) = 12 AND YEAR(appointment_date) = 2025;

-- 8. Agendamentos futuros (mais de 30 dias a partir de 2025-12-09)
SELECT COUNT(*) as futuros 
FROM appointment 
WHERE appointment_date > DATE_ADD('2025-12-09', INTERVAL 30 DAY);

-- 9. Agendamentos criados recentemente (últimos 7 dias a partir de 2025-12-09)
SELECT COUNT(*) as recentes 
FROM appointment 
WHERE creation_date >= DATE_SUB('2025-12-09', INTERVAL 7 DAY);

-- 10. Pacientes SEM agendamentos
SELECT p.id, p.name
FROM patient p
WHERE p.id NOT IN (SELECT DISTINCT patient_id FROM appointment);

-- 11. Agendamentos de dose única
SELECT COUNT(*) as dose_unica 
FROM appointment a
JOIN vaccine v ON a.vaccine_id = v.id
WHERE v.doses_required = 1;

-- 12. Unidades SEM agendamentos
SELECT hu.id, hu.name
FROM health_unit hu
WHERE hu.id NOT IN (SELECT DISTINCT health_unit_id FROM appointment);

-- ==================================================================
-- RESUMO FINAL DOS DADOS
-- ==================================================================

SELECT 
    (SELECT COUNT(*) FROM patient) as total_pacientes,
    (SELECT COUNT(*) FROM vaccine) as total_vacinas,
    (SELECT COUNT(*) FROM health_unit) as total_unidades,
    (SELECT COUNT(*) FROM appointment) as total_agendamentos;
