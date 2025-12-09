# Sistema de Agendamento de Vacinas COVID-19
## Documento de Requisitos e Casos de Uso

---

## 1. BRIEFING DO PROJETO

### 1.1 Visão Geral
O Sistema de Agendamento de Vacinas COVID-19 é uma aplicação web desenvolvida para facilitar o processo de agendamento, gerenciamento e acompanhamento de vacinação contra COVID-19. O sistema permite que pacientes realizem agendamentos em unidades de saúde, selecionem vacinas disponíveis e acompanhem seu histórico de vacinação.

### 1.2 Objetivos
- Centralizar o gerenciamento de agendamentos de vacinas COVID-19
- Facilitar o acesso dos pacientes às unidades de saúde
- Permitir análises estatísticas sobre a campanha de vacinação
- Fornecer relatórios gerenciais para tomada de decisão

### 1.3 Escopo
O sistema contempla:
- Cadastro e gerenciamento de pacientes
- Cadastro de vacinas e suas especificações
- Cadastro de unidades de saúde
- Agendamento de vacinação
- Consultas e relatórios analíticos

---

## 2. REQUISITOS FUNCIONAIS

### RF01 - Gerenciamento de Pacientes
**Descrição:** O sistema deve permitir o cadastro, consulta, atualização e exclusão de pacientes.

**Campos obrigatórios:**
- Nome completo
- Data de nascimento
- Data de criação do cadastro (automática)

**Regras de negócio:**
- Todo paciente deve ter um identificador único
- A data de nascimento não pode ser futura
- A data de criação é definida automaticamente no momento do cadastro

---

### RF02 - Gerenciamento de Vacinas
**Descrição:** O sistema deve permitir o cadastro e consulta de vacinas disponíveis.

**Campos obrigatórios:**
- Nome da vacina
- Fabricante
- Número de doses necessárias

**Regras de negócio:**
- Cada vacina deve ter um identificador único
- O número de doses deve ser 1 ou 2
- Deve haver suporte para vacinas monovalentes e bivalentes

---

### RF03 - Gerenciamento de Unidades de Saúde
**Descrição:** O sistema deve permitir o cadastro e consulta de unidades de saúde.

**Campos obrigatórios:**
- Nome da unidade
- Bairro/Distrito

**Regras de negócio:**
- Cada unidade deve ter um identificador único
- O nome deve ser descritivo e único no sistema

---

### RF04 - Agendamento de Vacinação
**Descrição:** O sistema deve permitir o agendamento de vacinas para pacientes em unidades de saúde específicas.

**Campos obrigatórios:**
- Paciente
- Vacina
- Unidade de saúde
- Data do agendamento
- Horário do agendamento
- Status da descrição

**Regras de negócio:**
- A data do agendamento não pode ser anterior à data atual
- Um paciente pode ter múltiplos agendamentos
- A data de criação do agendamento é definida automaticamente
- Status possíveis: Pendente, Confirmado, Concluído, Cancelado, Agendado

---

### RF05 - Relatórios com Junção (JOIN)
**Descrição:** O sistema deve fornecer relatórios que correlacionam informações de múltiplas tabelas.

**Relatórios disponíveis:**
- **R01:** Listagem geral completa de agendamentos com paciente, vacina e unidade de saúde
- **R02:** Agendamentos filtrados por fabricante da vacina
- **R03:** Agendamentos de uma unidade de saúde específica

**Regras de negócio:**
- Os relatórios devem sempre trazer informações atualizadas
- Deve ser possível ordenar os resultados por data de agendamento

---

### RF06 - Relatórios Estatísticos (GROUP BY / HAVING)
**Descrição:** O sistema deve fornecer estatísticas agregadas sobre os agendamentos.

**Relatórios disponíveis:**
- **R04:** Total de agendamentos por bairro/distrito
- **R05:** Vacinas mais utilizadas (contagem por tipo de vacina)
- **R06:** Unidades com alta demanda (mais de 2 agendamentos)

**Regras de negócio:**
- As estatísticas devem ser calculadas em tempo real
- Deve haver suporte para diferentes critérios de agrupamento

---

### RF07 - Relatórios com Funções de Data
**Descrição:** O sistema deve fornecer relatórios filtrados por períodos de tempo.

**Relatórios disponíveis:**
- **R07:** Agendamentos do mês atual
- **R08:** Agendamentos futuros (mais de 30 dias à frente)
- **R09:** Agendamentos criados recentemente (últimos 7 dias)

**Regras de negócio:**
- Os filtros de data devem considerar o timezone do servidor
- As consultas devem ser otimizadas para performance

---

### RF08 - Consultas Aninhadas (Subqueries)
**Descrição:** O sistema deve fornecer consultas complexas utilizando subqueries.

**Consultas disponíveis:**
- **R10:** Pacientes sem agendamentos
- **R11:** Agendamentos de vacinas de dose única
- **R12:** Unidades de saúde que nunca tiveram agendamentos

**Regras de negócio:**
- As consultas devem ser eficientes mesmo com grande volume de dados
- Resultados devem ser precisos e consistentes

---

## 3. REQUISITOS NÃO-FUNCIONAIS

### RNF01 - Tecnologia
- **Backend:** Java 17+ com Spring Boot 3.5.3
- **ORM:** Hibernate/JPA
- **Banco de Dados:** MySQL 8.0+
- **Mapeamento:** MapStruct 1.5.5
- **Documentação API:** SpringDoc OpenAPI 2.6.0

### RNF02 - Performance
- Consultas simples devem retornar em menos de 200ms
- Relatórios agregados devem retornar em menos de 1 segundo
- Suporte para pelo menos 10.000 agendamentos simultâneos

### RNF03 - Segurança
- Dados sensíveis devem ser protegidos
- Validação de dados de entrada
- Prevenção de SQL Injection através de queries parametrizadas

### RNF04 - Manutenibilidade
- Código deve seguir padrões de Clean Code
- Separação de responsabilidades (Controllers, Services, Repositories)
- Documentação inline quando necessário

### RNF05 - Disponibilidade
- Sistema deve estar disponível 99% do tempo
- Backup automático do banco de dados

---

## 4. CASOS DE USO

### UC01 - Cadastrar Paciente
**Ator Principal:** Atendente

**Pré-condições:** Usuário autenticado no sistema

**Fluxo Principal:**
1. Atendente acessa a funcionalidade de cadastro de pacientes
2. Sistema exibe formulário de cadastro
3. Atendente preenche nome completo e data de nascimento
4. Sistema valida os dados
5. Sistema registra o paciente e define data de criação automaticamente
6. Sistema confirma o cadastro e exibe o ID do paciente

**Fluxo Alternativo 4a - Dados Inválidos:**
1. Sistema identifica dados inválidos
2. Sistema exibe mensagens de erro
3. Retorna ao passo 3

**Pós-condições:** Paciente cadastrado no sistema

---

### UC02 - Criar Agendamento
**Ator Principal:** Atendente

**Pré-condições:** 
- Usuário autenticado no sistema
- Paciente já cadastrado
- Unidade de saúde e vacina disponíveis

**Fluxo Principal:**
1. Atendente acessa a funcionalidade de agendamento
2. Sistema exibe formulário de agendamento
3. Atendente seleciona paciente
4. Atendente seleciona vacina desejada
5. Atendente seleciona unidade de saúde
6. Atendente define data e horário do agendamento
7. Sistema valida disponibilidade
8. Sistema cria agendamento com status "Pendente"
9. Sistema define data de criação automaticamente
10. Sistema confirma o agendamento

**Fluxo Alternativo 7a - Data Passada:**
1. Sistema identifica data no passado
2. Sistema exibe erro
3. Retorna ao passo 6

**Pós-condições:** Agendamento criado no sistema

---

### UC03 - Consultar Agendamentos por Fabricante
**Ator Principal:** Gestor

**Pré-condições:** Usuário autenticado no sistema

**Fluxo Principal:**
1. Gestor acessa relatórios de agendamentos
2. Gestor seleciona filtro por fabricante
3. Gestor informa o nome do fabricante (ex: "Pfizer")
4. Sistema busca todos os agendamentos com vacinas daquele fabricante
5. Sistema exibe lista ordenada por data de agendamento

**Pós-condições:** Lista de agendamentos exibida

---

### UC04 - Gerar Estatísticas por Distrito
**Ator Principal:** Gestor

**Pré-condições:** Usuário autenticado no sistema

**Fluxo Principal:**
1. Gestor acessa relatórios estatísticos
2. Gestor seleciona "Estatísticas por Distrito"
3. Sistema agrupa agendamentos por bairro/distrito
4. Sistema conta total de agendamentos por distrito
5. Sistema exibe resultado ordenado por quantidade

**Pós-condições:** Estatísticas exibidas

---

### UC05 - Listar Pacientes sem Agendamento
**Ator Principal:** Atendente

**Pré-condições:** Usuário autenticado no sistema

**Fluxo Principal:**
1. Atendente acessa análises de pacientes
2. Atendente seleciona "Pacientes sem Agendamento"
3. Sistema busca pacientes que não possuem nenhum agendamento
4. Sistema exibe lista de pacientes
5. Atendente pode iniciar agendamento para esses pacientes

**Pós-condições:** Lista de pacientes exibida

---

### UC06 - Consultar Agendamentos do Mês Atual
**Ator Principal:** Gestor

**Pré-condições:** Usuário autenticado no sistema

**Fluxo Principal:**
1. Gestor acessa relatórios de datas
2. Gestor seleciona "Agendamentos do Mês Atual"
3. Sistema filtra agendamentos do mês e ano corrente
4. Sistema exibe lista ordenada por data
5. Gestor pode exportar ou visualizar detalhes

**Pós-condições:** Lista de agendamentos do mês exibida

---

### UC07 - Identificar Unidades com Alta Demanda
**Ator Principal:** Gestor

**Pré-condições:** Usuário autenticado no sistema

**Fluxo Principal:**
1. Gestor acessa relatórios estatísticos
2. Gestor seleciona "Unidades com Alta Demanda"
3. Sistema busca unidades com mais de 2 agendamentos
4. Sistema conta total de agendamentos por unidade
5. Sistema exibe resultado ordenado por quantidade

**Pós-condições:** Lista de unidades com alta demanda exibida

---

## 5. DIAGRAMA DE CASOS DE USO

```mermaid
graph TB
    subgraph "Sistema de Agendamento de Vacinas"
        UC01[UC01: Cadastrar Paciente]
        UC02[UC02: Criar Agendamento]
        UC03[UC03: Consultar por Fabricante]
        UC04[UC04: Estatísticas por Distrito]
        UC05[UC05: Pacientes sem Agendamento]
        UC06[UC06: Agendamentos do Mês]
        UC07[UC07: Unidades com Alta Demanda]
        UC08[UC08: Cadastrar Vacina]
        UC09[UC09: Cadastrar Unidade de Saúde]
    end
    
    Atendente([Atendente])
    Gestor([Gestor])
    
    Atendente --> UC01
    Atendente --> UC02
    Atendente --> UC05
    Atendente --> UC08
    Atendente --> UC09
    
    Gestor --> UC03
    Gestor --> UC04
    Gestor --> UC06
    Gestor --> UC07
```

---

## 6. REGRAS DE NEGÓCIO CONSOLIDADAS

### RN01 - Validação de Datas
- Datas de nascimento não podem ser futuras
- Datas de agendamento devem ser futuras ou no dia atual
- Datas de criação são sempre definidas automaticamente pelo sistema

### RN02 - Doses de Vacinas
- Vacinas podem requerer 1 ou 2 doses
- O sistema deve distinguir entre vacinas monovalentes e multidoses

### RN03 - Status de Agendamentos
- Status válidos: Pendente, Confirmado, Concluído, Cancelado, Agendado
- Status padrão ao criar: "Pendente"

### RN04 - Integridade Referencial
- Um agendamento deve sempre referenciar um paciente existente
- Um agendamento deve sempre referenciar uma vacina existente
- Um agendamento deve sempre referenciar uma unidade de saúde existente
- A exclusão de paciente deve considerar agendamentos existentes

### RN05 - Consultas e Filtros
- Buscas por fabricante devem ser case-insensitive e aceitar busca parcial
- Buscas por nome de unidade devem ser case-insensitive e aceitar busca parcial
- Resultados devem ser ordenados por data de agendamento quando aplicável

---

## 7. GLOSSÁRIO

| Termo | Definição |
|-------|-----------|
| **Agendamento** | Solicitação de vacinação de um paciente em data/hora específica |
| **Dose Única** | Vacina que requer apenas 1 aplicação para imunização completa |
| **Fabricante** | Empresa responsável pela produção da vacina |
| **Paciente** | Pessoa que será vacinada |
| **Unidade de Saúde** | Local onde a vacinação será realizada (UBS, USF, Postos) |
| **Vacina Bivalente** | Vacina que protege contra duas variantes do vírus |
| **Status** | Estado atual do agendamento no sistema |

---

**Versão:** 1.0  
**Data:** 09/12/2025  
**Autores:** Danilo Silva e Luiz Henrique
