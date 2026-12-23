# Sistema Barbearia em Java

Projeto em construção para unir front-end e back-end em Java: um sistema completo para barbearias, com site com todas as informações, agendamento online, painel do dono e robô que responde o cliente no WhatsApp.

Estou construindo em etapas, na ordem do meu roadmap de Java Back-End (300 dias), e postando cada avanço no LinkedIn.

## Etapas

- [x] Etapa 1 — Terminal: variáveis, Scanner e decisão com if/else (agenda só se o horário estiver entre 9h e 19h)
- [x] Etapa 2 — Salvar os agendamentos em arquivo
- [x] Etapa 3 — Banco de dados
- [ ] Etapa 4 — Back-end em Java com Spring Boot
- [ ] Etapa 5 — Front-end com agendamento online
- [ ] Etapa 6 — Painel do dono
- [ ] Etapa 7 — Robô respondendo o cliente no WhatsApp

## Como rodar a Etapa 3
Precisa do MySQL rodando, com o banco `barbearia` e a tabela `agendamentos`, e do MySQL Connector/J na pasta `lib`. Usuário e senha do banco vêm do terminal, nunca do código.

export BARBEARIA_DB_USUARIO='seu_usuario'
read -s -p "Senha do MySQL: " BARBEARIA_DB_SENHA; export BARBEARIA_DB_SENHA; echo
javac -cp ".:lib/*" Barbearia.java
java -cp ".:lib/*" Barbearia

O programa pergunta o nome do cliente, o serviço e o horário (número puro, ex.: 15). Se o horário estiver entre 9h e 19h, ele agenda e grava na tabela do MySQL; se o horário já estiver ocupado, o banco barra e o programa avisa. Fora do horário, avisa o horário de funcionamento e não grava nada.

Feito por Claudio Murilo, estudando Java Back-End todos os dias.