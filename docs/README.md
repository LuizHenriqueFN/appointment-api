# 📚 Documentação Técnica do Projeto

Este diretório contém toda a documentação técnica do Sistema de Agendamento de Vacinas COVID-19.

## 📄 Documentos Disponíveis

### 1. [Requisitos e Casos de Uso](./01-Requisitos-e-Casos-de-Uso.md)
Documento completo contendo:
- ✅ Briefing do projeto
- ✅ 8 Requisitos Funcionais (RF01-RF08)
- ✅ 5 Requisitos Não-Funcionais (RNF01-RNF05)
- ✅ 7 Casos de Uso detalhados com fluxos principais e alternativos
- ✅ Diagrama de Casos de Uso (Mermaid)
- ✅ Regras de Negócio consolidadas
- ✅ Glossário de termos

### 2. [Modelagem de Banco de Dados](./02-Modelagem-Banco-de-Dados.md)
Documento completo contendo:
- ✅ Modelo Conceitual (DER com Mermaid)
- ✅ Modelo Lógico (Esquema Relacional)
- ✅ Análise de Normalização (1FN, 2FN, 3FN verificadas)
- ✅ Definição de Índices e Otimizações
- ✅ Restrições de Integridade (Constraints)
- ✅ Diagramas de relacionamentos

### 3. [Dicionário de Dados](./03-Dicionario-de-Dados.md)
Documento completo contendo:
- ✅ Descrição detalhada de 4 tabelas (patient, vaccine, health_unit, appointment)
- ✅ Estrutura de colunas com tipos, constraints e descrições
- ✅ Relacionamentos e políticas de integridade
- ✅ Domínios de valores e regras de negócio por tabela
- ✅ Exemplos de dados
- ✅ Convenções e padrões adotados
- ✅ Queries de manutenção e verificação
- ✅ Procedimentos de backup e recovery

---

## 🎯 Estrutura do Banco de Dados

```
appointment_db
├── patient (Pacientes)
├── vaccine (Vacinas)
├── health_unit (Unidades de Saúde)
└── appointment (Agendamentos)
```

**Total de Tabelas:** 4  
**Normalização:** 3FN ✅  
**Engine:** InnoDB  
**Charset:** UTF-8

---

## 🔗 Links Rápidos

| Documento | Descrição | Seções |
|-----------|-----------|--------|
| [Requisitos](./01-Requisitos-e-Casos-de-Uso.md) | Funcionalidades e casos de uso | 7 seções |
| [Modelagem](./02-Modelagem-Banco-de-Dados.md) | Estrutura do banco de dados | 6 seções |
| [Dicionário](./03-Dicionario-de-Dados.md) | Detalhamento das tabelas | 10 seções |

---

## 📊 Principais Funcionalidades Documentadas

### Consultas com JOIN
- Listagem completa de agendamentos
- Filtros por fabricante de vacina
- Filtros por unidade de saúde

### Consultas com GROUP BY
- Total de agendamentos por distrito
- Vacinas mais utilizadas
- Unidades com alta demanda (>= 2 agendamentos)

### Consultas com Funções de Data
- Agendamentos do mês atual
- Agendamentos futuros (> 30 dias)
- Agendamentos criados recentemente (últimos 7 dias)

### Consultas Aninhadas (Subqueries)
- Pacientes sem agendamentos
- Agendamentos de vacinas de dose única
- Unidades sem agendamentos

---

## 🛠️ Tecnologias Documentadas

- **Backend:** Java 17+ com Spring Boot 3.5.3
- **ORM:** Hibernate/JPA
- **Banco de Dados:** MySQL 8.0+
- **Mapeamento:** MapStruct 1.5.5
- **Documentação API:** SpringDoc OpenAPI 2.6.0

---

## ✅ Status da Documentação

| Item | Status |
|------|--------|
| Briefing | ✅ Completo |
| Requisitos Funcionais | ✅ 8 requisitos |
| Requisitos Não-Funcionais | ✅ 5 requisitos |
| Casos de Uso | ✅ 7 casos detalhados |
| Modelo Conceitual | ✅ DER completo |
| Modelo Lógico | ✅ Esquema relacional |
| Normalização | ✅ 3FN verificada |
| Dicionário de Dados | ✅ 4 tabelas |

---

**Versão:** 1.0  
**Data:** 09/12/2025  
**Autores:** Danilo Silva e Luiz Henrique
