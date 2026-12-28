# RoomReserver
## Running the project
To run this project please clone it by command:
``git clone https://github.com/adammenkiel/RoomReserver.git``
Navigate to directory of this project, and run the application by this command:
``./gradlew bootRun``
## Used technologies
I used the following technologies in this project:
- Java 17
- Spring Boot
- REST API (with JSON)
- PostgreSQL
- Gradle
- JUnit
## Example requests and responses
Request:
```GET http://localhost:8080/app/reservation/get/321b569c-8eb3-4f84-9863-e12a492fbcb4```

Response:
```json
{
    "uuid": "321b569c-8eb3-4f84-9863-e12a492fbcb4",
    "roomName": "Room A",
    "reserverName": "Jan",
    "reserverSurname": "Kowalski",
    "startTime": "2026-12-29T08:00:00",
    "endTime": "2026-12-29T10:00:00",
    "reservationStatus": "ACTIVE"
}
```

Request: 
```POST http://localhost:8080/app/reservation/create```
```json
{
    "roomName": "Room B",
    "reserverName": "Jan",
    "reserverSurname": "Kowalski",
    "startTime": "2026-12-29T08:00:00",
    "endTime": "2026-12-29T10:00:00",
    "reservationStatus": "ACTIVE"
}
```
Response:
```json
{
    "uuid": "c6d55fbd-5fd3-4df9-accd-b74b16e633ca",
    "roomName": "Room B",
    "reserverName": "Jan",
    "reserverSurname": "Kowalski",
    "startTime": "2026-12-29T08:00:00",
    "endTime": "2026-12-29T10:00:00",
    "reservationStatus": "ACTIVE"
}
```
