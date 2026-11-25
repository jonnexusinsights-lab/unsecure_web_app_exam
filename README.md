# InsecureShop - Aplicación Web Vulnerable para Auditoría Forense y Examen II

Esta aplicación ha sido diseñada exclusivamente con propósitos académicos para el curso **IF0009 Desarrollo de Software IV** (Universidad de Costa Rica - Sede del Atlántico). Simula una plataforma de comercio electrónico de suministros tecnológicos que contiene deliberadamente brechas de seguridad del **OWASP Top 10:2021** para demostración, explotación controlada (DAST/SAST) y análisis pericial.

---

## 🛠️ Arquitectura y Tecnologías

- **Backend:** Spring Boot 3.3.4, Java 21, Spring Data JPA, Spring Security Crypto, JJWT 0.12.5.
- **Base de Datos:** H2 Database Engine en memoria (`jdbc:h2:mem:insecureshop_db`).
- **Frontend:** Angular 19 (Standalone Components, Signals, Router, HttpClient).

---

## 🚀 Instrucciones de Ejecución

### 1. Iniciar el Backend (Spring Boot)

Abra una terminal en la carpeta `backend`:

```powershell
cd backend
.\mvnw.cmd spring-boot:run
```

- Endpoint de verificación: `http://localhost:8080/`
- Consola H2: `http://localhost:8080/h2-console`
  - **JDBC URL:** `jdbc:h2:mem:insecureshop_db`
  - **User Name:** `sa`
  - **Password:** *(dejar en blanco)*

---

### 2. Iniciar el Frontend (Angular)

Abra una segunda terminal en la carpeta `frontend`:

```powershell
cd frontend
npm start
```

- Interfaz web disponible en: `http://localhost:4200/`

---

## 👥 Credenciales de Prueba Pre-sembradas

| Usuario | Contraseña (Texto Plano) | Nombre Completo | Rol | ID |
| :--- | :--- | :--- | :--- | :--- |
| `carlos.mora` | `ClaveSegura2026!` | Carlos Mora Brenes | `CLIENTE` | 1 |
| `maria.solano` | `MariaPass2026*` | María Solano Vargas | `CLIENTE` | 2 |
| `alejandro.vega`| `Alejandro2026#` | Alejandro Vega Soto | `CLIENTE` | 3 |
| `lucia.ramirez` | `LuciaKey2026$` | Lucía Ramírez Castro | `CLIENTE` | 4 |
| `admin.tienda` | `AdminRoot2026#` | Administrador General | `ADMIN` | 5 |

---

## 🎯 Brechas OWASP Implementadas

1. **A01:2021 - Broken Object Level Authorization (IDOR):**
   - Endpoint: `GET /api/ordenes/{id}`
   - Permite consultar y exfiltrar órdenes confidenciales de cualquier cliente modificando el parámetro numérico de la ruta sin validar pertenencia.
2. **A03:2021 - SQL Injection (SQLi):**
   - Endpoint: `GET /api/productos/buscar?termino=...`
   - Búsqueda con concatenación directa de cadenas SQL en `EntityManager.createNativeQuery`. Vector de prueba: `' OR '1'='1` o `' UNION SELECT id, username, password, correo, 1, 1, rol, null FROM USUARIOS --`.
3. **A03:2021 - Stored Cross-Site Scripting (XSS):**
   - Endpoint de registro: `POST /api/ordenes`
   - Sink en Frontend: `bypassSecurityTrustHtml` en `orden-detalle.component.ts`. Las notas de entrega inyectadas con código HTML/JS se ejecutan en el navegador.
4. **A02 / A07:2021 - Identificación y Autenticación Criptográfica Deficiente:**
   - Passwords de usuarios almacenadas en texto plano en la base de datos y validadas mediante `equals()` directo sin BCrypt.
5. **A05:2021 - Security Misconfiguration:**
   - `server.error.include-stacktrace=always` y `server.error.include-exception=true` activados, revelando componentes internos y clases de la JVM ante cualquier excepción no controlada.
