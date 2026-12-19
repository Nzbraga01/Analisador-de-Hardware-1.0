# Analisador de Hardware

Aplicação desktop em Java gerenciada com Apache Maven, estruturada com camada de acesso a banco de dados relacional, autenticação de usuário, interface gráfica e serviços dedicados à leitura e avaliação de regras de hardware.

## Visão Geral da Arquitetura

O projeto separa a interface gráfica, o acesso a dados e a lógica de análise em pacotes distintos:

- **Interface gráfica (`View`):** telas desktop (`Login` e `Tela`) acompanhadas de arquivos `.form`, formato utilizado por editores visuais de GUI em Java (como o NetBeans GUI Builder).
- **Persistência (`Database` e `Model`):** conexão com banco de dados centralizada em `Conexoes.java` e operações de usuário encapsuladas via padrão DAO em `UsuarioDAO.java`, apoiadas pelo script `BancoDeDadosA3.sql`.
- **Núcleo da aplicação (`org.example`):** ponto de entrada (`Main.java`), serviço de análise de hardware (`HardwareService.java`) e regras de validação/avaliação (`Rules.java`).

## Estrutura do Projeto

```text
Analisador-de-Hardware-1.0-main/
└── AnalizadorHardware-master/
    ├── BancoDeDadosA3.sql
    ├── pom.xml
    └── src/
        └── main/
            └── java/
                ├── Database/
                │   └── Conexoes.java
                ├── Model/
                │   └── UsuarioDAO.java
                ├── View/
                │   ├── Login.form
                │   ├── Login.java
                │   ├── Tela.form
                │   └── Tela.java
                └── org/
                    └── example/
                        ├── HardwareService.java
                        ├── Main.java
                        └── Rules.java
```

## Descrição dos Arquivos

| Arquivo | Função |
| --- | --- |
| `pom.xml` | Configuração do projeto Maven, build e dependências externas |
| `BancoDeDadosA3.sql` | Script SQL para criação/estruturação do banco de dados da aplicação |
| `Database/Conexoes.java` | Gerenciamento da conexão com o banco de dados |
| `Model/UsuarioDAO.java` | Camada DAO para persistência e consulta de usuários |
| `View/Login.java` / `Login.form` | Interface gráfica da tela de login |
| `View/Tela.java` / `Tela.form` | Interface gráfica da tela principal |
| `org/example/Main.java` | Classe principal de inicialização da aplicação |
| `org/example/HardwareService.java` | Serviço responsável pela coleta e/ou processamento dos dados de hardware |
| `org/example/Rules.java` | Regras de verificação, classificação ou diagnóstico de hardware |

## Tecnologias Utilizadas

- **Java**
- **Apache Maven** (gerenciamento de build e dependências)
- **SQL** (banco de dados relacional configurado via `BancoDeDadosA3.sql`)
- **Interface gráfica desktop** (arquivos `.java` e `.form`)

## Pré-requisitos

- **JDK** compatível com a versão definida no `pom.xml`
- **Apache Maven** instalado e configurado no `PATH` (ou integrado à IDE)
- **SGBD relacional** compatível com o script `BancoDeDadosA3.sql` e com o driver configurado no `pom.xml`

## Como Configurar e Executar

1. **Baixe ou clone o repositório** e acesse a pasta onde está o `pom.xml`:

   ```bash
   cd Analisador-de-Hardware-1.0-main/AnalizadorHardware-master
   ```

2. **Configure o banco de dados:**
   - Execute o script `BancoDeDadosA3.sql` no seu SGBD.
   - Revise a URL de conexão, o nome do banco e as credenciais em `src/main/java/Database/Conexoes.java` para corresponder ao seu ambiente local.

3. **Compile o projeto com Maven:**

   ```bash
   mvn clean compile
   ```

4. **Execute a aplicação:**
   - Abra o projeto Maven (`pom.xml`) na sua IDE (NetBeans é recomendado caso utilize os arquivos `.form` para editar as telas).
   - Execute a classe principal `org.example.Main` (ou a tela inicial correspondente, conforme o fluxo configurado em `Main.java`).

## Contexto

Projeto desenvolvido no contexto acadêmico (**A3**), conforme indicado pelo script `BancoDeDadosA3.sql`.
