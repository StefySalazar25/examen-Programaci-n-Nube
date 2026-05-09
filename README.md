# 📦 ExamenPNube — Microservicios con Spring Boot + Eureka

Proyecto de examen que implementa dos microservicios independientes registrados en Netflix Eureka.

---

## 🏗️ Arquitectura General

```
ExamenPNube/
├── eureka/          → Servidor de descubrimiento (puerto 8761)
├── facturas/        → Microservicio 1: Generado con IA (puerto 8081)
└── pedidos/         → Microservicio 2: Desarrollado manualmente (puerto 8082)
```

---

## 🔹 Microservicio 1: Facturas (Generado con IA)

### Descripción
API REST completa para gestión de facturas, generada utilizando un skill estructurado con IA.

### Estructura
```
stefy.unibe.facturas/
├── controllers/     → FacturaController
├── dtos/            → FacturaDto
├── models/          → Facturas (entidad)
├── repository/      → FacturaRepository
└── services/
    ├── FacturaService (interfaz)
    └── implementation/
        └── FacturaServiceImpl
```

### Endpoints
| Método | URL | Descripción |
|--------|-----|-------------|
| GET | `/api/facturas` | Listar todas las facturas |
| GET | `/api/facturas/{id}` | Buscar factura por ID |
| GET | `/api/facturas/nombre/{nombre}` | Buscar por nombre de cliente |
| GET | `/api/facturas/paginado?page=0&size=5` | Listar con paginación |
| POST | `/api/facturas` | Crear nueva factura |
| PUT | `/api/facturas/{id}` | Actualizar factura completa |
| PATCH | `/api/facturas/{id}/estado?estado=PAGADA` | Actualizar solo el estado |
| DELETE | `/api/facturas/{id}` | Eliminar factura |

### Ejemplo JSON (POST)
```json
{
  "numeroFactura": "F-2024-00001",
  "fechaEmision": "2024-11-15",
  "clienteIdentificacion": "1234567890",
  "clienteNombre": "Juan Pérez",
  "subtotal": 100.00,
  "iva": 15.00,
  "total": 115.00,
  "estado": "PENDIENTE"
}
```

### Estados disponibles
`PENDIENTE` | `PAGADA` | `ANULADA`

---

## 🔹 Microservicio 2: Pedidos (Desarrollado Manualmente)

### Descripción
API REST para gestión de pedidos, desarrollada manualmente siguiendo arquitectura por capas.

### Estructura
```
stefy.unibe.pedidos/
├── controllers/     → PedidoController
├── dtos/            → PedidoDto
├── models/          → Pedido, EstadoPedido
├── Repository/      → PedidoRepository
└── services/
    ├── PedidoService (interfaz)
    └── implementation/
        └── PedidoServiceImpl (con validaciones)
```

### Endpoints
| Método | URL | Descripción |
|--------|-----|-------------|
| GET | `/api/pedidos` | Listar todos los pedidos |
| GET | `/api/pedidos/{id}` | Buscar pedido por ID |
| GET | `/api/pedidos/nombre/{nombre}` | Buscar por nombre de cliente |
| POST | `/api/pedidos` | Crear nuevo pedido |
| PUT | `/api/pedidos/{id}` | Actualizar pedido completo |
| PATCH | `/api/pedidos/{id}/estado?estado=ENTREGADO` | Actualizar solo el estado |
| DELETE | `/api/pedidos/{id}` | Eliminar pedido |

### Ejemplo JSON (POST)
```json
{
  "numeroPedido": "P-2024-00001",
  "fechaPedido": "2024-11-15",
  "clienteIdentificacion": "1234567890",
  "clienteNombre": "Juan Pérez",
  "productoCodigo": "PROD-001",
  "productoNombre": "Laptop Asus",
  "cantidad": 2,
  "precioUnitario": 850.00,
  "total": 1700.00,
  "estado": "PENDIENTE"
}
```

### Estados disponibles
`PENDIENTE` | `EN_PROCESO` | `ENTREGADO` | `CANCELADO`

### Validaciones implementadas
- `numeroPedido` no puede ser nulo o vacío
- `clienteNombre` no puede ser nulo o vacío
- `cantidad` debe ser mayor a 0
- `precioUnitario` debe ser mayor a 0

---

## ⚙️ Requisitos técnicos

- Java 17+
- Spring Boot 3.x
- Maven
- H2 / Base de datos en memoria (desarrollo)

---

## 🚀 Instrucciones de ejecución

### 1. Clonar el repositorio
```bash
git clone https://github.com/tu-usuario/ExamenPNube.git
cd ExamenPNube
```

### 2. Iniciar Eureka Server
```bash
cd eureka
./mvnw spring-boot:run
```
Verificar en: `http://localhost:8761`

### 3. Iniciar Microservicio Facturas
```bash
cd facturas
./mvnw spring-boot:run
```
Corre en: `http://localhost:8081`

### 4. Iniciar Microservicio Pedidos
```bash
cd pedidos
./mvnw spring-boot:run
```
Corre en: `http://localhost:8082`

---

## 🔗 Integración con Eureka

Ambos microservicios se registran automáticamente en Netflix Eureka al iniciar.

**Dashboard:** `http://localhost:8761`

Configuración en `application.properties`:
```properties
eureka.client.service-url.defaultZone=http://localhost:8761/eureka
```

---

## 🤖 Evidencia del uso del Skill (IA)

### Prompt estructurado utilizado para generar `facturas`:

```
Eres un experto en desarrollo de microservicios con Spring Boot.
Genera una API REST completa para una entidad llamada "Facturas" con las siguientes especificaciones:

ENTIDAD: Facturas
CAMPOS: numeroFactura, fechaEmision, clienteIdentificacion,
        clienteNombre, subtotal, iva, total, estado (enum: PENDIENTE, PAGADA, ANULADA)

REQUERIMIENTOS:
- Arquitectura por capas: models, repository, service (interfaz + impl), controller
- Usar: Spring Boot, JPA, Lombok (@Data, @Builder, @NoArgsConstructor, @AllArgsConstructor)
- Implementar estos endpoints:
  * GET /api/facturas              → listar todas
  * GET /api/facturas/{id}         → buscar por ID
  * GET /api/facturas/nombre/{nombre} → buscar por nombre cliente
  * GET /api/facturas/paginado     → con paginación (page, size)
  * POST /api/facturas             → crear
  * PUT /api/facturas/{id}         → actualizar completo
  * PATCH /api/facturas/{id}/estado → actualizar solo estado
  * DELETE /api/facturas/{id}      → eliminar
- Manejo de errores con RuntimeException
- Registrado en Eureka con spring.application.name=facturas
- Puerto: 8081
```

**Herramienta utilizada:** Claude AI

---

## 👩‍💻 Autora

**Stefy** — Universidad de la Bicoca (UNIBE)