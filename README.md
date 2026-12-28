# RoomReserver
## Project description
The project is divided into application, domain and infrastructure layers. By assumption, services layer should orchestrates domain and infrastructure layers. Domain should by responsible for business logic and infrastructure layer is responsible for communication with external sources like database or another kind of servers, in practice, because of time limit I needed make some compromises. You can read about it at "Issues to correct", there I described every disadvantages of this implementation.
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
## Issues to correct
First thing that I could correct in my project are tests, for example I should do more end-to-end/integration tests (About edge cases like creating reservation in the past). I assumed that name and surname isn't unique key, because of it I allowed to register more than one room to people with the same name and surname. Another issue of my project is not perfect division of layers. For example I decided to checking if reservation don't collide with others at ReservationRepository rather than services, because if I split it into ReservationService#validation(Reservation) and save valided reservation later, it's could increase a risk of race condition although my way isn't excluded race condition too. 

## AI Usage
I decided to use AI mainly to search information and detect or solve potentials problems. While writing this project I didn't use AI agents because of my purpose is to show my understanding.
