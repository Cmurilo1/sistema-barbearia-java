# Roteiro de evolução da barbearia

O projeto faz parte de uma jornada de 300 dias de estudo de Java Back-End. A meta é permitir que o cliente agende pelo site ou pelo WhatsApp e que o dono gerencie a agenda em um painel.

Hoje, o sistema funciona pelo terminal com persistência em MySQL. Para configurar o ambiente e experimentar o CRUD, siga o [guia de execução](../README.md#primeira-execução).

## Progresso

- [x] Etapa 1 — Terminal e regras de horário
- [x] Etapa 2 — Gravação de agendamentos em arquivo
- [x] Etapa 3 — Banco de dados e organização em camadas
- [ ] Etapa 4 — Back-end em Java com Spring Boot
- [ ] Etapa 5 — Front-end com agendamento online
- [ ] Etapa 6 — Painel do dono
- [ ] Etapa 7 — Atendimento pelo WhatsApp

As três primeiras etapas registram a evolução do projeto. As atividades das etapas 4 a 7 são propostas para orientar as próximas entregas.

## Etapa 1 — Terminal e regras de horário

- [x] Ler o nome do cliente, o serviço e a hora com `Scanner`.
- [x] Usar variáveis e condicionais para aceitar horas inteiras entre 9h e 19h, inclusive.
- [x] Avisar quando o horário estiver fora do expediente e impedir a reserva.

**Como conferir hoje** — Tente agendar às 8h e às 20h. O sistema deve rejeitar os dois horários. Às 9h e às 19h, a reserva deve ser aceita se a vaga estiver livre.

## Etapa 2 — Gravação em arquivo

- [x] Gravar os dados dos agendamentos em arquivo de texto.
- [x] Manter o registro depois de encerrar o programa.

Essa etapa introduziu a persistência de dados. Na versão atual, o MySQL substituiu o arquivo de texto. Não é preciso criar um arquivo nem importar dados antigos.

## Etapa 3 — Banco de dados e organização em camadas

- [x] Modelar clientes, serviços e agendamentos como objetos de domínio.
- [x] Separar a inicialização, a interação pelo terminal, as regras de negócio e o acesso ao banco.
- [x] Criar, listar, buscar por ID, editar e excluir registros nos três menus.
- [x] Relacionar agendamentos a clientes e serviços por chaves estrangeiras.
- [x] Impedir reservas duplicadas e a exclusão de cadastros vinculados.
- [x] Criar o esquema do zero com uma [migration SQL por entidade](../src/main/resources/db/migration).
- [x] Padronizar a execução com Docker Compose, Maven Wrapper, Makefile e variáveis de ambiente.
- [x] Testar as regras de domínio e o CRUD em um MySQL isolado.

**Como conferir hoje** — Rode `make test` e `make integration`. O teste de integração aplica as migrations, grava uma reserva e executa o Flyway novamente para verificar que os dados permanecem disponíveis.

**Limite atual** — A agenda tem 11 vagas no total. Como a reserva guarda apenas a hora, uma vaga permanece ocupada até o agendamento ser movido ou excluído.

## Etapa 4 — Back-end em Java com Spring Boot

- [ ] Expor os casos de uso por uma API HTTP, reaproveitando o domínio e os serviços.
- [ ] Definir os dados de entrada e saída e documentar exemplos de requisições e respostas.
- [ ] Adicionar a data do atendimento em uma nova migration e definir como tratar reservas já existentes.
- [ ] Trocar a restrição de horário único por uma restrição de data e horário e disponibilizar uma consulta de vagas por dia.
- [ ] Diferenciar dados inválidos, registros ausentes e conflitos de reserva nas respostas da API.
- [ ] Testar pedidos simultâneos para a mesma vaga e proteger operações administrativas.

**Critério de conclusão** — A API permite reservar às 15h em dois dias diferentes. Se duas pessoas pedirem a mesma vaga no mesmo dia, apenas uma recebe a confirmação.

## Etapa 5 — Front-end com agendamento online

- [ ] Apresentar os serviços, o horário de funcionamento e as informações de contato da barbearia.
- [ ] Permitir que o cliente escolha um serviço e uma data e consulte os horários disponíveis.
- [ ] Exibir um resumo antes do envio e confirmar o agendamento após a gravação pela API.
- [ ] Atualizar as vagas se outra pessoa reservar o horário durante o preenchimento.
- [ ] Verificar o fluxo completo em telas de celular e computador.

**Critério de conclusão** — O cliente consegue reservar pelo site e recebe a confirmação com serviço, data e hora. A vaga deixa de aparecer na consulta de disponibilidade.

## Etapa 6 — Painel do dono

- [ ] Restringir o acesso ao responsável pela barbearia.
- [ ] Exibir a agenda por data, em ordem de horário, com cliente e serviço.
- [ ] Permitir criar, remarcar e cancelar reservas pelo painel.
- [ ] Permitir consultar e atualizar os cadastros de clientes e serviços.
- [ ] Testar se alterações feitas no painel aparecem na agenda pública sem expor dados dos clientes.

**Critério de conclusão** — Ao remarcar uma reserva das 10h para as 11h, o dono vê a mudança no painel e o site volta a oferecer a vaga das 10h.

## Etapa 7 — Atendimento pelo WhatsApp

- [ ] Integrar o recebimento e o envio de mensagens em ambiente de teste.
- [ ] Consultar serviços e horários pela mesma API usada pelo site e pelo painel.
- [ ] Conduzir a escolha de serviço, data e hora e pedir confirmação antes de reservar.
- [ ] Tratar mensagens repetidas sem criar agendamentos duplicados.
- [ ] Oferecer alternativas quando a vaga estiver ocupada e encaminhar dúvidas para atendimento humano.

**Critério de conclusão** — Uma reserva confirmada pelo WhatsApp aparece uma única vez no painel e ocupa a mesma vaga no site.
