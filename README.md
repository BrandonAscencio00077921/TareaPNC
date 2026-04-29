# TareaPNC

# 🎮 Proyecto: Game Store - Tarea 1


## 🏗️ 1. Enumeraciones
Se deben refactorizar las propiedades de la clase `Game` para utilizar tipos enumerados en lugar de cadenas de texto:

### **Clasificación (Classification)**
*Un juego puede tener **una sola** clasificación.*
- `E` (Everyone)
- `E10` (Everyone 10+)
- `T` (Teen)
- `M` (Mature)

### **Género (Genre)**
*Un juego puede tener **múltiples** géneros.*
- `Shooter`
- `Adventure`
- `Racing`
- `Puzzle`

---

## 🛠️ 2. Componentes del Sistema
Se requiere la implementación de una arquitectura en capas para todas las entidades (Videojuegos, Plataformas, Reviews, Usuarios):

1.  **Repositorios:** Interfaces para el acceso a datos.
2.  **Servicios:** Capa donde se procesará toda la lógica de negocio.
3.  **Controladores:** Endpoints para permitir un **CRUD completo** de todas las entidades.

---

## 🧠 3. Lógica de Negocio y Validaciones
El sistema debe garantizar el cumplimiento de las siguientes reglas. En caso de fallo, la API debe retornar **HTTP 400** con el **body vacío**.

| Regla | Descripción |
| :--- | :--- |
| **Nombre Único** | No pueden existir 2 videojuegos con el mismo nombre. |
| **Plataforma Única** | No puede existir el mismo videojuego en la misma plataforma. |
| **Review Única** | Un usuario solo puede dejar una review por cada videojuego. |
| **Restricción Nintendo** | No se permiten juegos con clasificación `M` en plataformas de la compañía **Nintendo**. |
| **No Nulidad** | Al crear entidades, ninguna propiedad puede ser nula (ej: nombre, usuario en review, rating). |
| **Plataforma Obligatoria** | Los videojuegos deben tener mínimo una plataforma al ser creados. |
| **Rango de Fechas** | Los juegos no pueden publicarse antes de **1975** ni después del año actual. |
| **Excepción de Fecha** | La regla de fechas no aplica si el videojuego no tiene detalles registrados. |

---

## 🚀 4. Requerimiento Extra (Seed Data)
Implementar un mecanismo automático que, al iniciar la aplicación, inserte **5 plataformas** predefinidas en la base de datos para facilitar las pruebas iniciales.

---

### 📝 Resumen de Respuesta API
Si una validación de negocio falla:
- **Status Code:** `400 Bad Request`
- **Body:** `{ }` (Vacío)
