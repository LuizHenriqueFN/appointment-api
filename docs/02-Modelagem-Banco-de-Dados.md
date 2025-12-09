# Sistema de Agendamento de Vacinas COVID-19
## Modelagem de Banco de Dados

---

## 1. MODELO CONCEITUAL (DER - Diagrama Entidade-Relacionamento)

```mermaid
erDiagram
    PATIENT ||--o{ APPOINTMENT : "faz"
    VACCINE ||--o{ APPOINTMENT : "é aplicada em"
    HEALTH_UNIT ||--o{ APPOINTMENT : "realiza"
    
    PATIENT {
        int id PK
        string name
        date birth_date
        datetime creation_date
    }
    
    VACCINE {
        int id PK
        string name
        string manufacturer
        int doses_required
    }
    
    HEALTH_UNIT {
        int id PK
        string name
        string district
    }
    
    APPOINTMENT {
        int id PK
        date appointment_date
        time appointment_time
        string status_description
        datetime creation_date
        int patient_id FK
        int vaccine_id FK
        int health_unit_id FK
    }
```

### 1.1 Descrição das Entidades

#### PATIENT (Paciente)
Representa uma pessoa que será vacinada no sistema.

**Atributos:**
- `id` (PK): Identificador único do paciente
- `name`: Nome completo do paciente
- `birth_date`: Data de nascimento
- `creation_date`: Data e hora de cadastro no sistema

**Relacionamentos:**
- Um paciente pode ter zero ou vários agendamentos (1:N)

---

#### VACCINE (Vacina)
Representa um tipo de vacina disponível para aplicação.

**Atributos:**
- `id` (PK): Identificador único da vacina
- `name`: Nome comercial da vacina
- `manufacturer`: Fabricante da vacina
- `doses_required`: Número de doses necessárias (1 ou 2)

**Relacionamentos:**
- Uma vacina pode estar em zero ou vários agendamentos (1:N)

---

#### HEALTH_UNIT (Unidade de Saúde)
Representa um local onde a vacinação é realizada.

**Atributos:**
- `id` (PK): Identificador único da unidade
- `name`: Nome da unidade de saúde
- `district`: Bairro/distrito onde está localizada

**Relacionamentos:**
- Uma unidade pode ter zero ou vários agendamentos (1:N)

---

#### APPOINTMENT (Agendamento)
Representa um agendamento de vacinação de um paciente.

**Atributos:**
- `id` (PK): Identificador único do agendamento
- `appointment_date`: Data do agendamento
- `appointment_time`: Horário do agendamento
- `status_description`: Status atual (Pendente, Confirmado, Concluído, Cancelado, Agendado)
- `creation_date`: Data e hora de criação do agendamento
- `patient_id` (FK): Referência ao paciente
- `vaccine_id` (FK): Referência à vacina
- `health_unit_id` (FK): Referência à unidade de saúde

**Relacionamentos:**
- Um agendamento pertence a exatamente um paciente (N:1)
- Um agendamento usa exatamente uma vacina (N:1)
- Um agendamento é realizado em exatamente uma unidade de saúde (N:1)

---

### 1.2 Cardinalidades

| Relacionamento | Cardinalidade | Descrição |
|----------------|---------------|-----------|
| PATIENT → APPOINTMENT | 1:N | Um paciente pode ter vários agendamentos |
| VACCINE → APPOINTMENT | 1:N | Uma vacina pode ser usada em vários agendamentos |
| HEALTH_UNIT → APPOINTMENT | 1:N | Uma unidade pode ter vários agendamentos |
| APPOINTMENT → PATIENT | N:1 | Cada agendamento pertence a um único paciente |
| APPOINTMENT → VACCINE | N:1 | Cada agendamento usa uma única vacina |
| APPOINTMENT → HEALTH_UNIT | N:1 | Cada agendamento é em uma única unidade |

---

## 2. MODELO LÓGICO (Relacional)

### 2.1 Esquema Relacional

```sql
patient(
    id INTEGER PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    birth_date DATE NOT NULL,
    creation_date DATETIME NOT NULL
)

vaccine(
    id INTEGER PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    manufacturer VARCHAR(255) NOT NULL,
    doses_required INTEGER NOT NULL CHECK (doses_required IN (1, 2))
)

health_unit(
    id INTEGER PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    district VARCHAR(255) NOT NULL
)

appointment(
    id INTEGER PRIMARY KEY,
    appointment_date DATE NOT NULL,
    appointment_time TIME NOT NULL,
    status_description VARCHAR(100) NOT NULL,
    creation_date DATETIME NOT NULL,
    patient_id INTEGER NOT NULL,
    vaccine_id INTEGER NOT NULL,
    health_unit_id INTEGER NOT NULL,
    
    FOREIGN KEY (patient_id) REFERENCES patient(id),
    FOREIGN KEY (vaccine_id) REFERENCES vaccine(id),
    FOREIGN KEY (health_unit_id) REFERENCES health_unit(id)
)
```

### 2.2 Diagrama Relacional

```mermaid
erDiagram
    patient ||--o{ appointment : "patient_id"
    vaccine ||--o{ appointment : "vaccine_id"
    health_unit ||--o{ appointment : "health_unit_id"
```

---

## 3. NORMALIZAÇÃO

### 3.1 Primeira Forma Normal (1FN)
✅ **Verificado**

Todos os atributos contêm apenas valores atômicos (indivisíveis):
- Não há grupos repetidos
- Não há atributos multivalorados
- Cada coluna contém um único valor
- Cada tabela possui chave primária

**Exemplo:**
- `name` armazena texto simples (não listas)
- `manufacturer` armazena um único fabricante
- `appointment_date` armazena uma única data

---

### 3.2 Segunda Forma Normal (2FN)
✅ **Verificado**

Todos os atributos não-chave dependem completamente da chave primária:

**patient:**
- Chave: `id`
- Todos os atributos (`name`, `birth_date`, `creation_date`) dependem completamente de `id`
- Não há dependências parciais

**vaccine:**
- Chave: `id`
- Todos os atributos (`name`, `manufacturer`, `doses_required`) dependem completamente de `id`

**health_unit:**
- Chave: `id`
- Todos os atributos (`name`, `district`) dependem completamente de `id`

**appointment:**
- Chave: `id`
- Todos os atributos dependem completamente de `id`
- Chaves estrangeiras (`patient_id`, `vaccine_id`, `health_unit_id`) fazem parte da identidade do agendamento

---

### 3.3 Terceira Forma Normal (3FN)
✅ **Verificado**

Não há dependências transitivas (atributos não-chave dependendo de outros atributos não-chave):

**Análise:**

**patient:**
- `name` → depende apenas de `id`
- `birth_date` → depende apenas de `id`
- `creation_date` → depende apenas de `id`
- ✅ Sem dependências transitivas

**vaccine:**
- `name`, `manufacturer`, `doses_required` → dependem apenas de `id`
- ✅ Sem dependências transitivas

**health_unit:**
- `name`, `district` → dependem apenas de `id`
- ✅ Sem dependências transitivas

**appointment:**
- Todos os atributos dependem diretamente de `id`
- As FKs estabelecem relacionamentos, não dependências transitivas
- ✅ Sem dependências transitivas

---

## 4. ÍNDICES E OTIMIZAÇÕES

### 4.1 Índices Primários
- `patient(id)` - PRIMARY KEY
- `vaccine(id)` - PRIMARY KEY
- `health_unit(id)` - PRIMARY KEY
- `appointment(id)` - PRIMARY KEY

### 4.2 Índices de Chaves Estrangeiras
```sql
CREATE INDEX idx_appointment_patient ON appointment(patient_id);
CREATE INDEX idx_appointment_vaccine ON appointment(vaccine_id);
CREATE INDEX idx_appointment_health_unit ON appointment(health_unit_id);
```

### 4.3 Índices para Consultas Frequentes
```sql
-- Para buscas por fabricante
CREATE INDEX idx_vaccine_manufacturer ON vaccine(manufacturer);

-- Para buscas por distrito
CREATE INDEX idx_health_unit_district ON health_unit(district);

-- Para consultas de data
CREATE INDEX idx_appointment_date ON appointment(appointment_date);

-- Para consultas de criação recente
CREATE INDEX idx_appointment_creation_date ON appointment(creation_date);

-- Para filtros por status
CREATE INDEX idx_appointment_status ON appointment(status_description);
```

---

## 5. RESTRIÇÕES DE INTEGRIDADE

### 5.1 Integridade de Domínio
```sql
-- Doses devem ser 1 ou 2
ALTER TABLE vaccine ADD CONSTRAINT chk_doses 
    CHECK (doses_required IN (1, 2));

-- Data de nascimento não pode ser futura
ALTER TABLE patient ADD CONSTRAINT chk_birth_date 
    CHECK (birth_date <= CURRENT_DATE);

-- Data de agendamento não pode ser muito antiga
ALTER TABLE appointment ADD CONSTRAINT chk_appointment_date 
    CHECK (appointment_date >= DATE_SUB(CURRENT_DATE, INTERVAL 1 YEAR));

-- Status válidos
ALTER TABLE appointment ADD CONSTRAINT chk_status 
    CHECK (status_description IN ('Pendente', 'Confirmado', 'Concluído', 'Cancelado', 'Agendado'));
```

### 5.2 Integridade Referencial
```sql
-- Chaves estrangeiras com ação ON DELETE
ALTER TABLE appointment 
    ADD CONSTRAINT fk_appointment_patient 
    FOREIGN KEY (patient_id) REFERENCES patient(id) 
    ON DELETE RESTRICT;  -- Não permite excluir paciente com agendamentos

ALTER TABLE appointment 
    ADD CONSTRAINT fk_appointment_vaccine 
    FOREIGN KEY (vaccine_id) REFERENCES vaccine(id) 
    ON DELETE RESTRICT;  -- Não permite excluir vacina em uso

ALTER TABLE appointment 
    ADD CONSTRAINT fk_appointment_health_unit 
    FOREIGN KEY (health_unit_id) REFERENCES health_unit(id) 
    ON DELETE RESTRICT;  -- Não permite excluir unidade com agendamentos
```

---

## 6. DIAGRAMA COMPLETO COM RELACIONAMENTOS

```mermaid
graph TB
    subgraph "Tabela: patient"
        P1["🔑 id INTEGER PK"]
        P2["📝 name VARCHAR255"]
        P3["📅 birth_date DATE"]
        P4["🕐 creation_date DATETIME"]
    end
    
    subgraph "Tabela: vaccine"
        V1["🔑 id INTEGER PK"]
        V2["💉 name VARCHAR255"]
        V3["🏭 manufacturer VARCHAR255"]
        V4["💊 doses_required INTEGER"]
    end
    
    subgraph "Tabela: health_unit"
        H1["🔑 id INTEGER PK"]
        H2["🏥 name VARCHAR255"]
        H3["📍 district VARCHAR255"]
    end
    
    subgraph "Tabela: appointment"
        A1["🔑 id INTEGER PK"]
        A2["📅 appointment_date DATE"]
        A3["🕐 appointment_time TIME"]
        A4["📊 status_description VARCHAR100"]
        A5["🕐 creation_date DATETIME"]
        A6["🔗 patient_id INTEGER FK"]
        A7["🔗 vaccine_id INTEGER FK"]
        A8["🔗 health_unit_id INTEGER FK"]
    end
    
    P1 -.->|1:N| A6
    V1 -.->|1:N| A7
    H1 -.->|1:N| A8
```

---

**Versão:** 1.0  
**Data:** 09/12/2025  
**Status de Normalização:** 3FN ✅
