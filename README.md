# TP 31 — RabbitMQ avec Spring Boot

## Mini-projet 1 — Messages JSON

RabbitMQ doit tourner sur `localhost:5672`.

Lancer `spring-rabbitmq-consumer`, puis `spring-rabbitmq-producer`.

Producer : `http://localhost:8123/publish`

Méthode : `POST`

```json
{
  "message": "je suis Hatim de 2ite"
}
```

Réponse attendue : `Message Published`.

Exchange : `2ite_micro_message_exchange` (topic)  
Queue : `2ite_micro_message_queue`  
Routing key : `message_routingKey`

| Capture | Image |
|---|---|
| Requête et réponse du Producer | ![Producer](image/1/1.png) |
| Échange RabbitMQ | ![Exchange RabbitMQ](image/1/2.png) |
| Queue et binding RabbitMQ | ![Queue et binding](image/1/3.png) |
| Message reçu par le Consumer | ![Consumer](image/1/4.png) |

## Mini-projet 2 — Messages JSON et MySQL

RabbitMQ et MySQL doivent tourner. Créer la base `testdb` dans MySQL.

Lancer `microservices-messaging-consumer`, puis `microservices-messaging-producer`.

Producer : `http://localhost:8081/api/produce`

Méthode : `POST`

```json
{
  "userId": "1",
  "userName": "Hatim"
}
```

Exchange : `user.exchange` (direct)  
Queue : `user.queue`  
Routing key : `user.routingkey`

Le Consumer enregistre les messages reçus dans la base `testdb`, table `user`.

| Capture | Image |
|---|---|
| Requête et réponse du Producer | ![Producer](image/2/1.png) |
| Logs du Producer | ![Logs Producer](image/2/2.png) |
| Message reçu et enregistré par le Consumer | ![Logs Consumer](image/2/3.png) |
| Données persistées dans MySQL | ![Table MySQL](image/2/4.png) |
| Exchange RabbitMQ | ![Exchange RabbitMQ](image/2/5.png) |
| Queue et binding RabbitMQ | ![Queue et binding](image/2/6.png) |
