# MedLembrete API

![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.4.3-brightgreen?logo=springboot&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-build-blue?logo=apachemaven&logoColor=white)
![H2](https://img.shields.io/badge/H2-in--memory-lightgrey)
![Status](https://img.shields.io/badge/status-em%20evolu%C3%A7%C3%A3o-yellow)

> API REST para **gestão de medicamentos e tratamentos com lembretes automáticos**, desenvolvida em **Java 21 + Spring Boot 3**, com forte ênfase em **Clean Code**, **Domain-Driven Design** e **Padrões de Projeto (GoF)** aplicados a um problema real: ajudar pacientes a não esquecerem seus horários de medicação.

O sistema modela medicamentos, tratamentos e posologias, gera as doses do dia automaticamente, detecta conflitos de horário entre tratamentos e sincroniza lembretes com o **Google Calendar** — tudo orientado a eventos de domínio.

---

## 📑 Índice

- [Sobre o projeto](#-sobre-o-projeto)
- [Tecnologias](#-tecnologias)
- [Arquitetura](#-arquitetura)
- [Padrões de projeto aplicados](#-padrões-de-projeto-aplicados)
- [Modelo de domínio](#-modelo-de-domínio)
- [Ciclo de vida do tratamento](#-ciclo-de-vida-do-tratamento)
- [Endpoints da API](#-endpoints-da-api)
- [Como executar](#-como-executar)
- [Exemplos de requisição](#-exemplos-de-requisição)
- [Aprendizados e destaques técnicos](#-aprendizados-e-destaques-técnicos)
- [Autor](#-autor)

---

## 💡 Sobre o projeto

O **MedLembrete** resolve um problema do dia a dia: lembrar de tomar o remédio certo, na hora certa. A API permite:

- Cadastrar **medicamentos** (nome comercial, princípio ativo, dosagem e forma farmacêutica);
- Criar **tratamentos** vinculando um medicamento a uma **posologia** (regra de horários) e a um **período** (com data de fim ou contínuo);
- Controlar o **ciclo de vida do tratamento**: rascunho → ativo → pausado → encerrado, com validação de transições;
- **Gerar as doses do dia** automaticamente a partir da posologia configurada;
- **Detectar conflitos de horário** entre tratamentos ativos ao ativar um novo (exigindo confirmação explícita do usuário);
- **Sincronizar lembretes com o Google Calendar** de forma reativa, através de eventos de domínio.

---

## 🛠 Tecnologias

| Camada          | Tecnologia                              |
| --------------- | --------------------------------------- |
| Linguagem       | Java 21 (records, enums com comportamento) |
| Framework       | Spring Boot 3.4.3                       |
| Persistência    | Spring Data JPA / Hibernate             |
| Validação       | Bean Validation (Jakarta Validation)    |
| Eventos         | Spring Application Events (`@EventListener`) |
| Banco de dados  | H2 (em memória)                         |
| Integração      | Google Calendar (via Adapter)           |
| Build           | Maven (wrapper `./mvnw` incluso)        |

---

## 🏗 Arquitetura

O projeto adota uma arquitetura inspirada em **DDD (Domain-Driven Design)**, com o domínio isolado de frameworks e detalhes de infraestrutura:

```
api             →  Controllers REST, DTOs (records) e tratamento de erros
   ↓
aplicacao       →  Serviços de aplicação: orquestram casos de uso e publicam eventos
   ↓
dominio         →  Coração do sistema: entidades, regras de negócio, eventos e portas
   ↑
infraestrutura  →  Implementações concretas: persistência JPA e Google Calendar
```

Organização dos pacotes de domínio:

- **`dominio/medicamento`** — `Medicamento`, `Dosagem`, `PrincipioAtivo`, `FormaFarmaceutica` e o construtor fluente `ConstrutorDeMedicamento`;
- **`dominio/posologia`** — a interface `Posologia` e suas três estratégias (`IntervaloFixo`, `HorariosFixos`, `DiasDaSemana`), além da conversão para **RRULE** (padrão iCalendar) via `RegraDeRecorrencia`;
- **`dominio/tratamento`** — `Tratamento`, `StatusTratamento`, `GeradorDeDoses`, `DetectorDeConflitos` e `Periodo`;
- **`dominio/evento`** — eventos de domínio (`TratamentoAtivado`, `TratamentoPausado`, `TratamentoEncerrado`, `PosologiaAlterada`);
- **`dominio/agenda`** — a **porta** `ServicoDeAgenda`, que o domínio conhece sem saber qual agenda concreta será usada;
- **`infraestrutura/agenda`** — o `GoogleCalendarAdapter`, que traduz `Lembrete` do domínio para `EventoGoogle`.

> 💡 O domínio **não depende de Spring nem de JPA** nos seus conceitos centrais — a inversão de dependência é feita por interfaces (portas) implementadas na infraestrutura.

---

## 🧩 Padrões de projeto aplicados

Este projeto foi construído como exercício deliberado de **Design Patterns (GoF)** com justificativa de uso real:

| Padrão | Onde | Por quê |
| ------ | ---- | ------- |
| **Strategy** | `Posologia` + `PosologiaIntervaloFixo` / `PosologiaHorariosFixos` / `PosologiaDiasDaSemana` | Cada tipo de posologia calcula horários e recorrência de forma diferente, sem `if/else` espalhado |
| **Factory** | `FabricaDePosologia`, `FabricaDeLembrete` | Centralizam a criação de estratégias e lembretes a partir da configuração, usando `EnumMap` de construtores |
| **State** | `StatusTratamento` (enum com comportamento) | Cada estado define suas transições válidas; transições inválidas lançam `TransicaoInvalidaException` |
| **Builder** | `ConstrutorDeMedicamento`, `ConstrutorDeTratamento` | Construção fluente e legível de objetos com múltiplos atributos obrigatórios |
| **Observer** | Eventos de domínio + `SincronizadorDeAgenda` (`@EventListener`) | O tratamento não conhece a agenda: ao ativar/pausar/encerrar, publica eventos e o sincronizador reage |
| **Adapter** | `GoogleCalendarAdapter` implementa `ServicoDeAgenda` | Traduz o modelo do domínio (`Lembrete`) para o modelo externo (`EventoGoogle`), isolando a integração |

---

## 🗂 Modelo de domínio

```
Medicamento ───< Tratamento >─── Posologia (Strategy)
                    │
                    ├── Periodo (com fim ou contínuo)
                    ├── StatusTratamento (State)
                    └──< Dose (geradas por dia)

Tratamento ─(publica)→ Eventos de domínio ─→ SincronizadorDeAgenda ─→ ServicoDeAgenda ─→ Google Calendar
```

- **Medicamento** — nome comercial, `PrincipioAtivo`, `Dosagem` (valor + unidade) e `FormaFarmaceutica` (`COMPRIMIDO`, `CAPSULA`, `GOTAS`, `XAROPE`, `INJECAO`, `POMADA`);
- **Posologia** — três tipos: `INTERVALO_FIXO` (ex.: de 8 em 8 horas), `HORARIOS_FIXOS` (ex.: 08h, 14h e 22h) e `DIAS_DA_SEMANA` (ex.: seg/qua/sex às 09h);
- **Periodo** — data de início com duração em dias ou uso **contínuo** (sem data de fim);
- **Dose** — cada tomada individual do dia, calculada pelo `GeradorDeDoses`;
- **Conflito** — sobreposição de horários entre tratamentos ativos, identificada pelo `DetectorDeConflitos`.

---

## 🔄 Ciclo de vida do tratamento

```
             ativar                    pausar
RASCUNHO ──────────────→ ATIVO ⇄──────────────── PAUSADO
                           │        ativar          │
                           │ encerrar               │ encerrar
                           ▼                        ▼
                                  ENCERRADO
```

- Ao **ativar**, o sistema detecta conflitos de horário com outros tratamentos ativos. Havendo conflito, retorna erro `409 Conflict` até que o usuário confirme com `?confirmarConflito=true`;
- Transições inválidas (ex.: pausar um rascunho) retornam `422 Unprocessable Entity`;
- Cada transição dispara eventos que criam, atualizam ou removem os lembretes na agenda.

---

## 📡 Endpoints da API

### Medicamentos `/medicamentos`

| Método | Rota                 | Descrição                       |
| ------ | -------------------- | -------------------------------- |
| `POST` | `/medicamentos`      | Cadastra um medicamento          |
| `GET`  | `/medicamentos`      | Lista todos os medicamentos      |
| `GET`  | `/medicamentos/{id}` | Busca medicamento por ID         |

### Tratamentos `/tratamentos`

| Método | Rota                            | Descrição                                            |
| ------ | ------------------------------- | ----------------------------------------------------- |
| `POST` | `/tratamentos`                  | Cria um tratamento (nasce como `RASCUNHO`)            |
| `GET`  | `/tratamentos`                  | Lista todos os tratamentos                            |
| `GET`  | `/tratamentos/{id}`             | Busca tratamento por ID                               |
| `POST` | `/tratamentos/{id}/ativar`      | Ativa o tratamento (`?confirmarConflito=true` opcional) |
| `POST` | `/tratamentos/{id}/pausar`      | Pausa o tratamento                                    |
| `POST` | `/tratamentos/{id}/encerrar`    | Encerra o tratamento                                  |
| `PUT`  | `/tratamentos/{id}/posologia`   | Altera a posologia do tratamento                      |
| `GET`  | `/tratamentos/{id}/doses`       | Doses do dia (`?dia=YYYY-MM-DD` opcional; padrão: hoje) |

---

## ▶ Como executar

### Pré-requisitos

- Java 21+
- Maven (ou use o wrapper `./mvnw` incluso)

### Passos

```bash
# clonar o repositório
git clone https://github.com/marinsJava/MedLembrete-api.git
cd MedLembrete-api

# executar a aplicação
./mvnw spring-boot:run
```

A aplicação sobe em `http://localhost:8080` usando banco **H2 em memória**.

**Console do H2:** `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:medlembrete` · usuário: `sa` · sem senha)

---

## 🧪 Exemplos de requisição

### 1. Cadastrar um medicamento

```bash
curl -X POST http://localhost:8080/medicamentos \
  -H "Content-Type: application/json" \
  -d '{
        "nomeComercial": "Amoxil",
        "principioAtivo": "Amoxicilina",
        "dosagemValor": 500,
        "dosagemUnidade": "mg",
        "forma": "CAPSULA"
      }'
```

### 2. Criar um tratamento (intervalo fixo de 8 em 8 horas, por 7 dias)

```bash
curl -X POST http://localhost:8080/tratamentos \
  -H "Content-Type: application/json" \
  -d '{
        "medicamentoId": 1,
        "posologia": {
          "tipo": "INTERVALO_FIXO",
          "intervaloEmHoras": 8,
          "primeiraDose": "08:00"
        },
        "periodo": {
          "inicio": "2026-07-10",
          "duracaoEmDias": 7
        }
      }'
```

> Para uso **contínuo**, basta omitir `duracaoEmDias`. Para `HORARIOS_FIXOS`, envie `"horarios": ["08:00", "14:00", "22:00"]`; para `DIAS_DA_SEMANA`, envie `"dias": ["MONDAY", "WEDNESDAY", "FRIDAY"]` e `"horario": "09:00"`.

### 3. Ativar o tratamento

```bash
curl -X POST http://localhost:8080/tratamentos/1/ativar
```

Se houver conflito de horário com outro tratamento ativo, a API retorna `409` descrevendo o conflito. Para confirmar mesmo assim:

```bash
curl -X POST "http://localhost:8080/tratamentos/1/ativar?confirmarConflito=true"
```

### 4. Consultar as doses do dia

```bash
curl "http://localhost:8080/tratamentos/1/doses?dia=2026-07-12"
```

---

## 🎯 Aprendizados e destaques técnicos

Este projeto consolida conceitos de **Clean Code, DDD e Design Patterns** aplicados com Spring:

- ✅ **Seis padrões GoF** aplicados com justificativa real (Strategy, Factory, State, Builder, Observer, Adapter);
- ✅ **Domínio rico e isolado** — regras de negócio nas entidades, não nos services;
- ✅ **Enum com comportamento** como máquina de estados, eliminando `switch` de transição;
- ✅ **Arquitetura orientada a eventos** com `ApplicationEvent` do Spring, desacoplando o domínio da integração externa;
- ✅ **Ports & Adapters** — o domínio define `ServicoDeAgenda` e a infraestrutura fornece o `GoogleCalendarAdapter`;
- ✅ **Geração de recorrência em RRULE** (padrão iCalendar), compatível com agendas reais;
- ✅ **DTOs como records** com Bean Validation e fábrica de conversão;
- ✅ **Tratamento centralizado de erros** com `@RestControllerAdvice`, mapeando exceções de domínio para status HTTP semânticos (`404`, `409`, `422`);
- ✅ **Código 100% em português** — ubiquitous language alinhada ao domínio do problema.

---

## ✍ Autor

**Marins** · [GitHub @marinsJava](https://github.com/marinsJava)

---

⭐ Se este projeto te ajudou ou te interessou, deixe uma estrela!
