# Locadora de Jogos (Arquitetura Hexagonal)

## Rodar
Java 21. Abra a pasta no IntelliJ (como projeto Maven) e execute `LocadoraApplication`.
Ou, com Maven instalado: `mvn spring-boot:run`

## Testar (Postman), em http://localhost:8080
1. POST /locacoes  ->  {"clienteId":1}
2. POST /locacoes/1/jogos  ->  {"jogoId":1,"plataformaId":1,"dias":2,"quantidade":1}
3. POST /locacoes/1/jogos  ->  {"jogoId":2,"plataformaId":2,"dias":5,"quantidade":1}
4. GET /locacoes/1/total  ->  45.00  (10x2 + 5x5)

## Estrutura
- domain: entidades e regras (Java puro)
- application: portas (in/out) e ServicoDeLocacao
- adapter/in/web: controller REST
- adapter/out/persistence: JPA + H2
- config: ligação das peças

## Padrões e princípios
- Hexagonal (portas e adaptadores): núcleo não depende de Spring/JPA
- Strategy (CalculoDePreco): nova regra de preço = nova classe + trocar o bean (aberto/fechado)
- Repository: interfaces de persistência no núcleo, implementação no adaptador
- Inversão de dependência: o serviço só conhece interfaces
- Responsabilidade única: controller, serviço e persistência separados

## Etapa 02
Catálogo, reservas, pagamento, avaliações, compartilhamento, lembretes, idiomas e moedas.
Pagamento, rede social e notificações são simulados.
Padrões adicionais: Observer (aviso de pagamento) e Decorator (bloqueia alteração de locação paga).
