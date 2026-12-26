# Sistema de barbearia

Aplicação de terminal em Java 17 para cadastrar clientes, manter o catálogo de serviços e reservar horários. Os três menus permitem criar, listar, buscar por ID, editar e excluir registros. A aplicação roda na máquina local e o MySQL 8.4 roda no Docker.

Consulte o [roteiro de evolução](docs/documentation.md) para acompanhar as sete etapas do projeto, as atividades concluídas e os próximos passos.

## Primeira execução

Use um **banco novo e vazio**. O Flyway cria as tabelas automaticamente. Não é preciso executar SQL manualmente nem baixar o Connector/J.

1. Instale um JDK 17 ou superior, GNU Make e Docker com Compose que suporte `up --wait`. No Windows, use um terminal Linux com WSL. Verifique com `java -version`, `javac -version`, `make --version` e `docker compose version`.
2. Na raiz do projeto, crie a configuração local com `cp .env.example .env`.
3. Edite o `.env` e substitua as duas senhas por valores diferentes. Use um usuário de aplicação diferente de `root`. O Git ignora esse arquivo.
4. Com o Docker em execução, rode `make start`. O Compose aguarda uma consulta bem-sucedida ao MySQL. Em seguida, o Maven Wrapper compila a aplicação e o Flyway aplica as migrations antes de abrir o menu. Na primeira execução, é necessário acesso à internet para baixar a imagem, o Maven e as dependências.
5. Para sair, use `0` até fechar o menu principal. O MySQL continua ativo. Use `make run` para reabrir o terminal ou `make down` para encerrar o banco preservando os dados.

### Exemplo de uso

- Abra **1 Clientes**, escolha **1 Criar**, digite `Ana` e anote o ID retornado. Volte com **0**.
- Abra **2 Serviços**, crie `Corte` e anote o ID. Volte com **0**.
- Abra **3 Agendamentos**, escolha **1 Criar** e informe, em linhas separadas, o ID de Ana, o ID de Corte e `15`.
- Use **2 Listar** para conferir a reserva ou **3 Buscar** com o ID do agendamento. Em **4 Editar**, informe o ID e preencha novamente os campos. Em **5 Excluir**, confirme com `s`.

### Regras da agenda

A agenda é única, sem data ou distinção por barbeiro. Há 11 horários inteiros, das 9h às 19h inclusive. Um horário permanece ocupado até a reserva ser excluída ou movida. O MySQL garante a exclusividade mesmo com dois terminais em uso.

Clientes podem ter nomes iguais e são identificados pelo ID. Nomes de serviços são únicos. Os nomes devem ter de 1 a 120 caracteres. Um agendamento exige cliente e serviço existentes. Para excluir um cadastro vinculado, primeiro remova ou altere as reservas correspondentes.

## Comandos

| Comando | Resultado |
| --- | --- |
| `make help` | Lista os comandos disponíveis. |
| `make start` | Inicia o MySQL, migra o banco e abre o terminal. |
| `make up` / `make down` | Inicia ou encerra o MySQL sem apagar o volume. |
| `make migrate` | Valida o histórico e aplica migrations pendentes no banco ativo. |
| `make run` | Executa a aplicação com o banco já ativo, incluindo a migração. |
| `make test` | Executa os testes de domínio sem Docker. |
| `make integration` | Cria um MySQL isolado em porta livre, testa migrations e CRUD e remove o volume de teste ao final. |
| `make build` | Compila, roda os testes unitários e gera o JAR em `target/`. Para executar com as dependências, use `make run`. |
| `make clean` | Remove os arquivos de compilação. |

## Arquitetura

O código Java fica em [src/main/java/br/com/barbearia](src/main/java/br/com/barbearia). As dependências são passadas pelos construtores.

| Componente | Responsabilidade |
| --- | --- |
| `Main.java` | Configura o banco, aplica migrations, monta os objetos e inicia o terminal. |
| `config/Banco.java` | Lê a configuração, cria o DataSource e executa o Flyway. |
| `entrypoint/Terminal.java` | Lê entradas, exibe os menus e apresenta os resultados e erros. |
| `domain/` | Define os objetos imutáveis Cliente, Servico e Agendamento e valida seus valores. |
| `service/` | CadastroService compartilha o CRUD. AgendamentoService verifica as referências antes de gravar. |
| `repository/` | Define o contrato de persistência usado pelos serviços. |
| `repository/jdbc/` | Implementa SQL parametrizado e mapeamento por entidade. RepositorioJdbc centraliza conexões, consultas e tratamento de erros. |

## Banco e migrations

O Compose publica a porta apenas em `127.0.0.1`. A aplicação lê `BARBEARIA_DB_USUARIO`, `BARBEARIA_DB_SENHA` e `BARBEARIA_DB_PORTA` (padrão 3306). A senha `MYSQL_ROOT_PASSWORD` é usada apenas pelo contêiner. Variáveis exportadas no terminal têm precedência sobre o arquivo `.env`.

Se a porta estiver ocupada, altere `BARBEARIA_DB_PORTA` para uma porta livre, como `3307`, e rode `make start`. Para usar um MySQL externo, prepare um banco vazio chamado `barbearia`, conceda ao usuário permissões para criar e modificar tabelas e dados nesse banco, defina também `BARBEARIA_DB_HOST` e use `make run`.

Os arquivos em [db/migration](src/main/resources/db/migration) são aplicados em ordem.

| Versão | Tabela | Estrutura |
| --- | --- | --- |
| V1 | clientes | ID e nome |
| V2 | servicos | ID e nome único |
| V3 | agendamentos | ID, chaves estrangeiras de cliente e serviço, horário único com limite de funcionamento |

O Flyway registra versões e checksums em `flyway_schema_history`. Para evoluir o esquema, crie o próximo arquivo, por exemplo `V4__adicionar_telefone_clientes.sql`, sem editar versões aplicadas. Rode `make integration` e depois `make migrate` com o banco local ativo.

O projeto não importa a tabela do script antigo. Se o Flyway encontrar um esquema preenchido sem histórico, use outro banco vazio. As credenciais do contêiner são inicializadas na criação do volume. Alterar o `.env` não troca a senha de um usuário já criado. Para resolver uma falha de autenticação, confira os valores originais e as variáveis exportadas antes de reiniciar.

Projeto de Claudio Murilo.
