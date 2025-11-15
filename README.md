# Minha Agenda Simples

Um aplicativo Android simples e intuitivo para gerenciar suas tarefas e compromissos do dia a dia.

## Descrição

**Minha Agenda Simples** é um aplicativo desenvolvido em Kotlin que permite aos usuários criar, visualizar e gerenciar suas tarefas de forma fácil e organizada. O aplicativo consome uma API remota para persistência de dados em tempo real.

## Funcionalidades Principais

- **Tela de Lista**: Visualize todas as suas tarefas em uma lista intuitiva
- **Tela de Detalhes**: Veja informações completas sobre cada tarefa
- **Consumo de API**: Integração com API remota para sincronização de dados

## Arquitetura

- **data/remote**: Camada de comunicação com APIs (RetrofitClient, ApiService)
- **ui**: Camadas de apresentação (Activities, Fragments, ViewModels)
- **model**: Modelos de dados

## Tecnologias Utilizadas

- **Kotlin**: Linguagem de programação
- **Android Studio**: IDE de desenvolvimento
- **Retrofit2**: Cliente HTTP para consumo de APIs
- **Gson**: Biblioteca para serialização/desserialização JSON
- **Material Design 3**: Design system moderno

## Como Executar o Projeto

### Pré-requisitos
- Android Studio instalado
- JDK 11 ou superior
- SDK Android 24 ou superior

### Passos

1. **Clone o repositório**
   ```bash
   git clone <seu-repositorio-aqui>
   cd Minhaagendasimples
   ```

2. **Abra o projeto no Android Studio**
    - File → Open → Selecione a pasta do projeto

3. **Sincronize as dependências Gradle**
    - O Android Studio pedirá para sincronizar automaticamente
    - Ou execute: `./gradlew build`

4. **Configure um emulador ou dispositivo físico**
    - Emulador: Abra o AVD Manager e crie um novo dispositivo
    - Dispositivo físico: Conecte via USB com modo desenvolvedor ativado

5. **Execute o aplicativo**
    - Clique no botão "Run" ou pressione `Shift + F10`

## API Utilizada

O aplicativo consome a seguinte API de mock:

- **URL Base**: `https://api-minhas-tarefas.vercel.app/`
- **Documentação**: [API Minhas Tarefas](https://api-minhas-tarefas.vercel.app/)

### Endpoint Principal
- `GET /tarefas` - Listar todas as tarefas

## Autores

Desenvolvido pelo **Grupo A**