# Proyecto Semestral: SGLE (Sistema de Gestión Logística de Entregas)

## Integrantes
- Hanael Echeverría
- Alonso Salinas

### Estado del Sistema (Hito 1)

| Microservicio | Puerto | DB Name | Funcionalidad |
| :--- | :--- | :--- | :--- |
| Auth-Service | 8001 | universidad_backend | CRUD de usuarios (gestión básica de perfiles) |
| Drivers-Service | 8006 | universidad_backend | CRUD de conductores |
| Assignments-Service | 8007 | universidad_backend | CRUD de asignaciones de pedidos |

### Despliegue Técnico
- **Instancia:** AWS EC2 t3.large (Ubuntu 24.04)
- **Comando de inicio:** `docker compose up -d`
