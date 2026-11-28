# PS016 Task Mapping

| Registration task | Implementation |
|---|---|
| Implement JWT authentication for users/admins | `auth-service` issues JWTs; gateway and protected services validate them. |
| Room Service manages room details and availability | `room-service` owns hotels, rooms and date-overlap reservations. |
| Booking Service handles reservations | `booking-service` creates customer bookings and exposes admin reservation views. |
| Payment Service processes transactions | `payment-service` stores simulated successful/refunded transactions. |
| Booking → Payment → Room update | Booking service charges payment, then reserves the room; failure triggers refund attempt. |
| Register services with Eureka | All services register with `eureka-server`. |
| Use API Gateway for routing | `api-gateway` routes `/api/auth`, `/api/rooms`, `/api/bookings`, `/api/payments`. |
| Enable Load Balancing | Booking service uses `@LoadBalanced WebClient.Builder` with Eureka service names. |
| Unit & Integration Tests | Each core service contains a Spring/JUnit test source set. |
| Deploy using Docker/Cloud | Dockerfiles + root `docker-compose.yml` are included. |

## Hospitality UI scope

### Customer
- Customer login/signup
- Check-in/check-out and location search
- Date-aware available hotel list
- Hotel room availability
- Guest details
- ID proof type/number + optional document filename metadata
- Additional requirements
- Simulated payment
- Confirmed booking visible in customer and admin views

### Admin
- Admin login/signup with setup code
- Hotel and room inventory
- Add new hotels/rooms
- Rooms booked / confirmed reservations
- Check-in/check-out dates
- Housekeeping tasks
- Staff directory
- F&B catalogue
- Payment transactions and status
- Booking/reservation overview
