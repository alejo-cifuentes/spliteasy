# Split Fácil — Java 17 + Spring Boot 3 + HTML/JS

![Build](https://img.shields.io/badge/build-passing-brightgreen) ![Java](https://img.shields.io/badge/Java-17-blue) ![SpringBoot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen)

> Divide gastos entre amigos/familia, calcula balances y genera enlaces de pago (mock). Patrones: **Strategy**, **Observer**, **Factory Method**, **Builder**.

## Demo rápida
```bash
mvn clean spring-boot:run
# App:        http://localhost:8080
# H2 console: http://localhost:8080/h2-console  (JDBC: jdbc:h2:mem:split, user: sa)
```
La app arranca con un grupo semilla **"Viaje Medellín"** y 3 miembros (Ana, Bob, Carlos).

## Patrones
- **Strategy**: `SplitStrategies` + (`EqualSplitStrategy`, `PercentageSplitStrategy`, `ItemsSplitStrategy`).
- **Observer**: eventos al registrar gasto y al gestionar pagos → `NotificationListener` persiste mensajes en `notification`.
- **Factory Method**: `PaymentProviderFactory` elige proveedor (`PayPalProvider`, `NequiProvider`, `StripeProvider`) para generar **link**.
- **Builder**: `ReportBuilder` compone **CSV** con resumen del grupo (miembros, gastos, balance).

## Endpoints principales
- `POST /api/groups` — crear grupo
- `POST /api/groups/{id}/members` — agregar miembros
- `GET /api/groups/{id}/members` — listar miembros
- `POST /api/groups/{groupId}/expenses` — registrar gasto (estrategia `equal|percentage|items` + `params`)
- `GET /api/groups/{groupId}/expenses` — listar gastos
- `GET /api/groups/{groupId}/expenses/balance` — balance por miembro
- `POST /api/groups/{groupId}/payments` — crear enlace de pago (provider `nequi|paypal|stripe`)
- `POST /api/groups/{groupId}/payments/{id}/complete` — completar pago
- `GET /api/groups/{groupId}/payments` — listar pagos
- `GET /api/groups/{groupId}/notifications` — notificaciones
- `GET /api/groups/{groupId}/report/csv` — descargar CSV

## Estructura
```
src/main/java/com/splitfacil
  domain/        # Entidades JPA (tablas: grp, member_tbl, expense, payment, notification)
  repository/    # Repos JPA
  patterns/      # strategy / observer / factory / builder
  service/       # Casos de uso: grupos, gastos, balance, pagos
  web/           # Controllers + DTOs + manejo de errores
src/main/resources
  static/        # Frontend HTML/JS/CSS
  application.yml
  data.sql       # Semillas
```

## Notas
- **Validación** de DTOs y **errores** consistentes.
- **UI** simple, responsive y sin frameworks.
- **Seguridad básica**: para POC local, sin auth; ideal añadir tokens/roles.
- Fácil de escalar: colas para notificaciones, proveedor de pagos real via **Adapter**.

---

## Docker (opcional)
Construye y ejecuta la app en un contenedor ligero de Java 17:

```bash
# Build (multi-stage: compila con Maven y empaqueta un runtime slim)
docker build -t split-facil:latest .

# Run (exponiendo el puerto 8080)
docker run --rm -p 8080:8080 split-facil:latest
# App:        http://localhost:8080
# H2 console: http://localhost:8080/h2-console  (JDBC: jdbc:h2:mem:split, user: sa)
```

or using docker-compose
```bash
docker compose up -d
# App:        http://localhost:8080
# H2 console: http://localhost:8080/h2-console
```

Puedes ajustar `JAVA_OPTS` para tuning de memoria, por ejemplo:
```bash
docker run --rm -e JAVA_OPTS="-Xms128m -Xmx512m" -p 8080:8080 split-facil:latest
```

## H2 Console (si se usa la opción B persistente)
- JDBC URL: jdbc:h2:file:/app/data/split
- User: sa
- Password: (vacío)

### **Nota:** con la opción A (en memoria), el JDBC por defecto es jdbc:h2:mem:split (ya configurado en application.yml).