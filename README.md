# Sistema Barbearia em Java

Projeto em construção para unir front-end e back-end em Java: um sistema completo para barbearias, com site com todas as informações, agendamento online, painel do dono e robô que responde o cliente no WhatsApp.

Estou construindo em etapas, na ordem do meu roadmap de Java Back-End (300 dias), e postando cada avanço no LinkedIn.

## Etapas

- [x] Etapa 1 — Terminal: variáveis, Scanner e decisão com if/else (agenda só se o horário estiver entre 9h e 19h)
- [x] Etapa 2 — Salvar os agendamentos em arquivo (`agendamentos.txt`, acrescentando sem apagar os anteriores; horário fora do funcionamento não salva)
- [ ] Etapa 3 — Banco de dados
- [ ] Etapa 4 — Back-end em Java com Spring Boot
- [ ] Etapa 5 — Front-end com agendamento online
- [ ] Etapa 6 — Painel do dono
- [ ] Etapa 7 — Robô respondendo o cliente no WhatsApp

## Como rodar

    javac Barbearia.java
    java Barbearia

O programa pergunta o nome do cliente, o serviço e o horário (número puro, ex.: 15). Se o horário estiver entre 9h e 19h, ele agenda e salva o agendamento no arquivo `agendamentos.txt`; senão, avisa o horário de funcionamento e não salva nada.

Feito por Claudio Murilo, estudando Java Back-End todos os dias.
