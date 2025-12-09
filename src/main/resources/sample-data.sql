-- ==================================================================
-- Script SQL para popular o banco de dados appointment_db
-- Sistema de Agendamento de Vacinas COVID-19
-- ==================================================================

-- Limpar dados existentes (opcional - descomente se quiser limpar antes)
-- DELETE FROM appointment;
-- DELETE FROM patient;
-- DELETE FROM vaccine;
-- DELETE FROM health_unit;

-- ==================================================================
-- 1. TABELA: patient
-- ==================================================================
-- Campos: id, name, birth_date, creation_date

INSERT INTO patient (id, name, birth_date, creation_date) VALUES
(1, 'Ana Silva Santos', '1985-03-15', '2025-11-01 08:30:00'),
(2, 'Carlos Eduardo Oliveira', '1978-07-22', '2025-11-02 09:15:00'),
(3, 'Maria Fernanda Costa', '1992-11-08', '2025-11-03 10:00:00'),
(4, 'João Pedro Almeida', '1965-01-30', '2025-11-04 11:20:00'),
(5, 'Beatriz Rodrigues Lima', '1988-05-18', '2025-11-05 13:45:00'),
(6, 'Ricardo Souza Pereira', '1973-09-25', '2025-11-06 14:30:00'),
(7, 'Juliana Cardoso Martins', '1995-12-10', '2025-11-07 15:00:00'),
(8, 'Fernando Henrique Dias', '1980-04-05', '2025-11-08 16:15:00'),
(9, 'Camila Aparecida Borges', '1990-08-14', '2025-11-09 08:00:00'),
(10, 'Lucas Vieira Mendes', '1998-02-28', '2025-11-10 09:30:00'),
(11, 'Patricia Gomes Santos', '1982-06-12', '2025-11-11 10:45:00'),
(12, 'Roberto Carlos Ferreira', '1970-10-20', '2025-11-12 12:00:00'),
(13, 'Mariana Sousa Ribeiro', '1987-03-07', '2025-11-13 13:30:00'),
(14, 'Gabriel Augusto Pires', '1993-07-19', '2025-11-14 14:15:00'),
(15, 'Amanda Cristina Araujo', '1996-11-25', '2025-11-15 15:45:00');

-- ==================================================================
-- 2. TABELA: vaccine
-- ==================================================================
-- Campos: id, name, manufacturer, doses_required

INSERT INTO vaccine (id, name, manufacturer, doses_required) VALUES
(1, 'Comirnaty', 'Pfizer/BioNTech', 2),
(2, 'Spikevax', 'Moderna', 2),
(3, 'Vaxzevria', 'AstraZeneca/Oxford', 2),
(4, 'COVID-19 Vaccine Janssen', 'Johnson & Johnson', 1),
(5, 'CoronaVac', 'Sinovac/Butantan', 2),
(6, 'Covishield', 'AstraZeneca/Fiocruz', 2),
(7, 'Sputnik V', 'Gamaleya', 2),
(8, 'Covaxin', 'Bharat Biotech', 2),
(9, 'Sinopharm', 'Sinopharm', 2),
(10, 'Novavax', 'Novavax', 2),
(11, 'Pfizer Bivalente', 'Pfizer/BioNTech', 1),
(12, 'Moderna Bivalente', 'Moderna', 1);

-- ==================================================================
-- 3. TABELA: health_unit
-- ==================================================================
-- Campos: id, name, district

INSERT INTO health_unit (id, name, district) VALUES
(1, 'UBS Centro de Saúde', 'Centro'),
(2, 'UBS Vila Nova', 'Zona Norte'),
(3, 'UBS Jardim Primavera', 'Zona Sul'),
(4, 'UBS Parque das Flores', 'Zona Leste'),
(5, 'UBS Bela Vista', 'Centro'),
(6, 'UBS Santa Rita', 'Zona Oeste'),
(7, 'UBS São João', 'Zona Norte'),
(8, 'UBS Esperança', 'Zona Sul'),
(9, 'UBS Nova Cidade', 'Zona Leste'),
(10, 'UBS Progresso', 'Centro'),
(11, 'UBS Harmonia', 'Zona Oeste'),
(12, 'UBS Vitória', 'Zona Norte');

-- ==================================================================
-- 4. TABELA: appointment
-- ==================================================================
-- Campos: id, appointment_date, appointment_time, status_description, 
--         creation_date, patient_id, vaccine_id, health_unit_id

INSERT INTO appointment (id, appointment_date, appointment_time, status_description, creation_date, patient_id, vaccine_id, health_unit_id) VALUES
-- Agendamentos do mês atual (dezembro 2025)
(1, '2025-12-10', '08:00:00', 'Confirmado', '2025-12-01 10:00:00', 1, 1, 1),
(2, '2025-12-12', '09:30:00', 'Confirmado', '2025-12-02 11:30:00', 2, 2, 2),
(3, '2025-12-15', '10:00:00', 'Pendente', '2025-12-03 14:20:00', 3, 3, 3),
(4, '2025-12-18', '14:30:00', 'Confirmado', '2025-12-04 09:15:00', 4, 5, 1),
(5, '2025-12-20', '11:00:00', 'Confirmado', '2025-12-05 15:45:00', 5, 1, 4),

-- Agendamentos futuros (mais de 30 dias)
(6, '2026-02-15', '08:30:00', 'Pendente', '2025-12-06 08:00:00', 6, 4, 5),
(7, '2026-03-10', '09:00:00', 'Pendente', '2025-12-07 10:30:00', 7, 6, 6),
(8, '2026-04-20', '10:30:00', 'Pendente', '2025-12-08 12:00:00', 8, 7, 7),
(9, '2026-05-05', '13:00:00', 'Pendente', '2025-12-08 16:45:00', 9, 8, 8),

-- Agendamentos criados recentemente (últimos 7 dias)
(10, '2025-12-22', '15:00:00', 'Confirmado', '2025-12-08 09:00:00', 10, 9, 9),
(11, '2025-12-25', '16:00:00', 'Pendente', '2025-12-08 14:30:00', 11, 10, 10),
(12, '2026-02-28', '10:00:00', 'Pendente', '2025-12-09 01:15:38', 12, 11, 1),

-- Agendamentos para dose única (Johnson & Johnson, Pfizer Bivalente, Moderna Bivalente)
(13, '2025-12-14', '11:30:00', 'Confirmado', '2025-11-20 10:00:00', 13, 4, 2),
(14, '2025-12-16', '13:00:00', 'Confirmado', '2025-11-22 11:30:00', 14, 11, 3),
(15, '2025-12-19', '14:00:00', 'Pendente', '2025-11-25 13:00:00', 15, 12, 4),

-- Mais agendamentos para testar GROUP BY e estatísticas
(16, '2025-12-11', '08:00:00', 'Confirmado', '2025-11-28 09:00:00', 1, 2, 1),
(17, '2025-12-13', '09:00:00', 'Confirmado', '2025-11-29 10:00:00', 2, 1, 1),
(18, '2025-12-17', '10:00:00', 'Pendente', '2025-11-30 11:00:00', 3, 1, 2),
(19, '2025-12-21', '11:00:00', 'Confirmado', '2025-12-01 12:00:00', 4, 3, 2),
(20, '2025-12-23', '12:00:00', 'Confirmado', '2025-12-02 13:00:00', 5, 5, 3);

-- ==================================================================
-- Verificação dos dados inseridos
-- ==================================================================

-- Total de pacientes
SELECT COUNT(*) as total_pacientes FROM patient;

-- Total de vacinas
SELECT COUNT(*) as total_vacinas FROM vaccine;

-- Total de unidades de saúde
SELECT COUNT(*) as total_unidades FROM health_unit;

-- Total de agendamentos
SELECT COUNT(*) as total_agendamentos FROM appointment;

-- Agendamentos por fabricante (Pfizer)
SELECT v.manufacturer, COUNT(a.id) as total
FROM appointment a
JOIN vaccine v ON a.vaccine_id = v.id
WHERE v.manufacturer LIKE '%Pfizer%'
GROUP BY v.manufacturer;

-- Agendamentos por distrito
SELECT hu.district, COUNT(a.id) as total
FROM appointment a
JOIN health_unit hu ON a.health_unit_id = hu.id
GROUP BY hu.district
ORDER BY total DESC;
