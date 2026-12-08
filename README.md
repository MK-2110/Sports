<div align="center">

# 🏟️ Sports Ground & Turf Booking

**REST API for sports grounds and turfs, secured with JWT**

![Java 17](https://img.shields.io/badge/Java_17-ED8B00?logo=openjdk&logoColor=white) ![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?logo=springboot&logoColor=white) ![JWT](https://img.shields.io/badge/JWT-000000?logo=jsonwebtokens&logoColor=white)

</div>

## ✨ Features
- Register and log in
- Create, update and delete grounds
- Find grounds by location

## 🔄 How it works
```mermaid
flowchart LR
  A[Client] --> B[Spring Security + JWT] --> C[Controllers] --> D[JPA repositories] --> E[(Oracle)]
```

## 📁 Project layout
```
src/main/java/com/example/fetch/
  controller/   Auth, Ground, Health
  entity/       User, Ground
  repository/   data access
  security/     JWT and security config
  dto/          request and response types
```

## 🚀 Run it
```bash
# set your database details in src/main/resources/application.properties
./mvnw spring-boot:run
```

## 🔌 Main endpoints
| Method | Path |
|---|---|
| POST | `/api/auth/register`, `/api/auth/login` |
| GET, POST | `/grounds` |
| GET, PUT, DELETE | `/grounds/{id}` |
| GET | `/grounds/location/{location}` |

---
<div align="center"><sub>Made by <a href="https://github.com/MK-2110">Mithun Kumar N</a></sub></div>
