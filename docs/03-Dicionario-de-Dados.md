# Sistema de Agendamento de Vacinas COVID-19
## Dicionário de Dados

---

## 1. VISÃO GERAL

Este dicionário descreve detalhadamente todas as tabelas, colunas, tipos de dados, restrições e relacionamentos do banco de dados `appointment_db`.

**Banco de Dados:** MySQL 8.0+  
**Charset:** UTF-8  
**Collation:** utf8mb4_general_ci  
**Engine:** InnoDB

---

## 2. TABELA: patient

### 2.1 Descrição
Armazena informações dos pacientes que serão vacinados.

### 2.2 Estrutura

| Coluna | Tipo | PK | FK | Nulo | Único | Default | Descrição |
|--------|------|----|----|------|-------|---------|-----------|
| id | INTEGER | ✅ | ❌ | NÃO | ✅ | AUTO | Identificador único do paciente |
| name | VARCHAR(255) | ❌ | ❌ | NÃO | ❌ | - | Nome completo do paciente |
| birth_date | DATE | ❌ | ❌ | NÃO | ❌ | - | Data de nascimento |
| creation_date | DATETIME(6) | ❌ | ❌ | NÃO | ❌ | NOW() | Data e hora de cadastro no sistema |

### 2.3 Constraints

**Chave Primária:**
```sql
PRIMARY KEY (id)
```

**Checks:**
```sql
CHECK (birth_date <= CURRENT_DATE)  -- Data de nascimento não pode ser futura
```

**Índices:**
```sql
INDEX idx_patient_name (name)  -- Para buscas por nome
```

### 2.4 Relacionamentos
- **1:N** com `appointment` (Um paciente pode ter vários agendamentos)

### 2.5 Regras de Negócio
- Nome é obrigatório e deve ter pelo menos 3 caracteres
- Data de nascimento não pode ser futura
- Data de criação é definida automaticamente pelo sistema
- Paciente não pode ser excluído se tiver agendamentos ativos

### 2.6 Exemplo de Dados
```sql
INSERT INTO patient (id, name, birth_date, creation_date) VALUES
(1, 'Ana Clara Silva', '1990-05-15', '2025-11-29 20:09:35'),
(2, 'Bruno Souza', '1985-10-20', '2025-11-29 20:09:35');
```

---

## 3. TABELA: vaccine

### 3.1 Descrição
Armazena informações sobre as vacinas disponíveis no sistema.

### 3.2 Estrutura

| Coluna | Tipo | PK | FK | Nulo | Único | Default | Descrição |
|--------|------|----|----|------|-------|---------|-----------|
| id | INTEGER | ✅ | ❌ | NÃO | ✅ | AUTO | Identificador único da vacina |
| name | VARCHAR(255) | ❌ | ❌ | NÃO | ❌ | - | Nome comercial da vacina |
| manufacturer | VARCHAR(255) | ❌ | ❌ | NÃO | ❌ | - | Fabricante da vacina |
| doses_required | INTEGER | ❌ | ❌ | NÃO | ❌ | - | Número de doses necessárias (1 ou 2) |

### 3.3 Constraints

**Chave Primária:**
```sql
PRIMARY KEY (id)
```

**Checks:**
```sql
CHECK (doses_required IN (1, 2))  -- Apenas 1 ou 2 doses permitidas
```

**Índices:**
```sql
INDEX idx_vaccine_manufacturer (manufacturer)  -- Para filtros por fabricante
INDEX idx_vaccine_doses (doses_required)        -- Para filtros por dose única
```

### 3.4 Relacionamentos
- **1:N** com `appointment` (Uma vacina pode ser usada em vários agendamentos)

### 3.5 Regras de Negócio
- Nome e fabricante são obrigatórios
- Doses permitidas: 1 (dose única) ou 2 (duas doses)
- Vacina não pode ser excluída se estiver sendo usada em agendamentos

### 3.6 Domínio de Valores

**doses_required:**
- `1` - Dose única (ex: Johnson & Johnson, vacinas bivalentes)
- `2` - Duas doses (ex: Pfizer, Moderna, AstraZeneca, CoronaVac)

### 3.7 Exemplo de Dados
```sql
INSERT INTO vaccine (id, name, manufacturer, doses_required) VALUES
(1, 'Comirnaty', 'Pfizer', 2),
(2, 'CoronaVac', 'Sinovac', 2),
(4, 'Janssen', 'Johnson & Johnson', 1);
```

---

## 4. TABELA: health_unit

### 4.1 Descrição
Armazena informações sobre as unidades de saúde onde as vacinações são realizadas.

### 4.2 Estrutura

| Coluna | Tipo | PK | FK | Nulo | Único | Default | Descrição |
|--------|------|----|----|------|-------|---------|-----------|
| id | INTEGER | ✅ | ❌ | NÃO | ✅ | AUTO | Identificador único da unidade |
| name | VARCHAR(255) | ❌ | ❌ | NÃO | ❌ | - | Nome da unidade de saúde |
| district | VARCHAR(255) | ❌ | ❌ | NÃO | ❌ | - | Bairro/distrito da unidade |

### 4.3 Constraints

**Chave Primária:**
```sql
PRIMARY KEY (id)
```

**Índices:**
```sql
INDEX idx_health_unit_district (district)  -- Para agrupamentos por distrito
INDEX idx_health_unit_name (name)          -- Para buscas por nome
```

### 4.4 Relacionamentos
- **1:N** com `appointment` (Uma unidade pode ter vários agendamentos)

### 4.5 Regras de Negócio
- Nome e distrito são obrigatórios
- Nome deve ser único no sistema
- Unidade não pode ser excluída se tiver agendamentos

### 4.6 Tipos de Unidades
- **UBS** - Unidade Básica de Saúde
- **USF** - Unidade de Saúde da Família
- **Posto** - Posto de Saúde

### 4.7 Exemplo de Dados
```sql
INSERT INTO health_unit (id, name, district) VALUES
(1, 'UBS Centro', 'Centro'),
(2, 'USF Jardim das Flores', 'Zona Sul'),
(3, 'Posto Vila Nova', 'Zona Norte');
```

---

## 5. TABELA: appointment

### 5.1 Descrição
Armazena os agendamentos de vacinação dos pacientes.

### 5.2 Estrutura

| Coluna | Tipo | PK | FK | Nulo | Único | Default | Descrição |
|--------|------|----|----|------|-------|---------|-----------|
| id | INTEGER | ✅ | ❌ | NÃO | ✅ | AUTO | Identificador único do agendamento |
| appointment_date | DATE | ❌ | ❌ | NÃO | ❌ | - | Data do agendamento |
| appointment_time | TIME | ❌ | ❌ | NÃO | ❌ | - | Horário do agendamento |
| status_description | VARCHAR(100) | ❌ | ❌ | NÃO | ❌ | 'Pendente' | Status atual do agendamento |
| creation_date | DATETIME(6) | ❌ | ❌ | NÃO | ❌ | NOW() | Data e hora de criação do registro |
| patient_id | INTEGER | ❌ | ✅ | NÃO | ❌ | - | Referência ao paciente |
| vaccine_id | INTEGER | ❌ | ✅ | NÃO | ❌ | - | Referência à vacina |
| health_unit_id | INTEGER | ❌ | ✅ | NÃO | ❌ | - | Referência à unidade de saúde |

### 5.3 Constraints

**Chave Primária:**
```sql
PRIMARY KEY (id)
```

**Chaves Estrangeiras:**
```sql
FOREIGN KEY (patient_id) REFERENCES patient(id) ON DELETE RESTRICT
FOREIGN KEY (vaccine_id) REFERENCES vaccine(id) ON DELETE RESTRICT
FOREIGN KEY (health_unit_id) REFERENCES health_unit(id) ON DELETE RESTRICT
```

**Checks:**
```sql
CHECK (status_description IN ('Pendente', 'Confirmado', 'Concluído', 'Cancelado', 'Agendado'))
CHECK (appointment_date >= CURRENT_DATE - INTERVAL 1 YEAR)
```

**Índices:**
```sql
INDEX idx_appointment_patient (patient_id)
INDEX idx_appointment_vaccine (vaccine_id)
INDEX idx_appointment_health_unit (health_unit_id)
INDEX idx_appointment_date (appointment_date)
INDEX idx_appointment_creation (creation_date)
INDEX idx_appointment_status (status_description)
INDEX idx_appointment_composite (appointment_date, health_unit_id) -- Para consultas otimizadas
```

### 5.4 Relacionamentos
- **N:1** com `patient` (Cada agendamento pertence a um paciente)
- **N:1** com `vaccine` (Cada agendamento usa uma vacina)
- **N:1** with `health_unit` (Cada agendamento é em uma unidade)

### 5.5 Regras de Negócio
- Data de agendamento deve ser futura ou atual
- Todos os relacionamentos (paciente, vacina, unidade) são obrigatórios
- Status padrão ao criar: "Pendente"
- Data de criação é definida automaticamente
- Um paciente pode ter múltiplos agendamentos
- Não é permitida exclusão em cascata (proteção dos dados)

### 5.6 Domínio de Valores

**status_description:**
- `Pendente` - Agendamento criado, aguardando confirmação
- `Confirmado` - Agendamento confirmado pela unidade de saúde
- `Agendado` - Agendamento em processamento
- `Concluído` - Vacinação realizada com sucesso
- `Cancelado` - Agendamento cancelado

### 5.7 Ciclo de Vida do Status
```
Pendente → Agendado → Confirmado → Concluído
    ↓                      ↓            ↓
    └────── Cancelado ─────┴────────────┘
```

### 5.8 Exemplo de Dados
```sql
INSERT INTO appointment (id, appointment_date, appointment_time, status_description, 
                        creation_date, patient_id, vaccine_id, health_unit_id) VALUES
(1, '2025-12-15', '14:00:00', 'Pendente', '2025-11-29 20:09:35', 4, 3, 1),
(2, '2025-12-20', '15:30:00', 'Confirmado', '2025-11-29 20:09:35', 5, 2, 2);
```

---

## 6. RELACIONAMENTOS E INTEGRIDADE REFERENCIAL

### 6.1 Diagrama de Relacionamentos

```
┌─────────────┐
│   patient   │
│   (1)       │
└──────┬──────┘
       │
       │ 1:N
       ↓
┌──────────────┐      ┌─────────────┐
│ appointment  │ N:1  │   vaccine   │
│              ├──────┤   (1)       │
└──────┬───────┘      └─────────────┘
       │
       │ N:1
       ↓
┌─────────────┐
│ health_unit │
│   (1)       │
└─────────────┘
```

### 6.2 Políticas de Integridade

| Relacionamento | ON DELETE | ON UPDATE | Justificativa |
|----------------|-----------|-----------|---------------|
| appointment → patient | RESTRICT | CASCADE | Protege dados históricos |
| appointment → vaccine | RESTRICT | CASCADE | Mantém integridade dos registros |
| appointment → health_unit | RESTRICT | CASCADE | Preserva histórico de agendamentos |

---

## 7. CONVENÇÕES E PADRÕES

### 7.1 Nomenclatura
- **Tabelas:** Minúsculas, singular, snake_case (ex: `health_unit`)
- **Colunas:** Minúsculas, snake_case (ex: `appointment_date`)
- **PKs:** Sempre `id` do tipo INTEGER
- **FKs:** `<tabela>_id` (ex: `patient_id`)
- **Índices:** `idx_<tabela>_<coluna>` (ex: `idx_patient_name`)

### 7.2 Tipos de Dados Padrão
- **IDs:** INTEGER (AUTO_INCREMENT)
- **Textos curtos:** VARCHAR(100)
- **Textos médios:** VARCHAR(255)
- **Datas:** DATE
- **Horários:** TIME
- **Timestamps:** DATETIME(6) (com precisão de microsegundos)
- **Números inteiros:** INTEGER

### 7.3 Valores Default
- **creation_date:** CURRENT_TIMESTAMP(6)
- **status_description:** 'Pendente'
- **Demais campos:** Sem default, devem ser fornecidos

---

## 8. ESTATÍSTICAS E VOLUME DE DADOS

### 8.1 Volume Esperado

| Tabela | Registros Iniciais | Crescimento Anual Estimado |
|--------|-------------------|----------------------------|
| patient | 20 | +1000 |
| vaccine | 10 | +2-3 |
| health_unit | 10 | +1-2 |
| appointment | 32 | +5000 |

### 8.2 Tamanho Estimado por Registro

| Tabela | Bytes/Registro | Observações |
|--------|----------------|-------------|
| patient | ~280 bytes | Nome + datas |
| vaccine | ~270 bytes | Nome + fabricante |
| health_unit | ~260 bytes | Nome + distrito |
| appointment | ~180 bytes | Datas + FKs + status |

---

## 9. QUERIES DE MANUTENÇÃO

### 9.1 Análise de Tabelas
```sql
ANALYZE TABLE patient, vaccine, health_unit, appointment;
```

### 9.2 Otimização de Tabelas
```sql
OPTIMIZE TABLE appointment;
```

### 9.3 Estatísticas de Uso
```sql
-- Total de registros por tabela
SELECT 
    'patient' as tabela, COUNT(*) as total FROM patient
UNION ALL
SELECT 'vaccine', COUNT(*) FROM vaccine
UNION ALL
SELECT 'health_unit', COUNT(*) FROM health_unit
UNION ALL
SELECT 'appointment', COUNT(*) FROM appointment;
```

### 9.4 Verificação de Integridade
```sql
-- Verificar agendamentos órfãos (sem paciente válido)
SELECT a.* FROM appointment a
LEFT JOIN patient p ON a.patient_id = p.id
WHERE p.id IS NULL;

-- Verificar agendamentos com vacina inválida
SELECT a.* FROM appointment a
LEFT JOIN vaccine v ON a.vaccine_id = v.id
WHERE v.id IS NULL;

-- Verificar agendamentos com unidade inválida
SELECT a.* FROM appointment a
LEFT JOIN health_unit h ON a.health_unit_id = h.id
WHERE h.id IS NULL;
```

---

## 10. BACKUP E RECOVERY

### 10.1 Backup Diário
```bash
mysqldump -u root -p appointment_db > backup_$(date +%Y%m%d).sql
```

### 10.2 Restore
```bash
mysql -u root -p appointment_db < backup_20251209.sql
```

---

**Versão:** 1.0  
**Data:** 09/12/2025  
**Última Atualização:** 09/12/2025
