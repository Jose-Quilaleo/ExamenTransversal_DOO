# Sistema de Gestión de Bodega y Logística

Aplicación de escritorio en JavaFX desarrollada para el Examen Final Transversal de **Desarrollo Orientado a Objetos (DSY1102)**. Permite reemplazar el control manual en planillas (que generaba códigos repetidos y errores de cobro) por un sistema con persistencia en base de datos relacional, validación de formularios y cálculo automático de tarifas de almacenaje.

## Integrantes

- Hans Mandiola
- José Quilaleo
- Albert Pávez

---

## Tecnologías utilizadas

- **Lenguaje:** Java 17
- **Interfaz gráfica:** JavaFX 21.0.2 (`javafx-controls`, `javafx-fxml`) + CSS
- **Gestor de dependencias y compilación:** Maven (`javafx-maven-plugin` 0.0.8)
- **Base de datos:** MySQL (`mysql-connector-j` 8.4.0)

---

## Arquitectura del proyecto

El proyecto sigue el patrón **Modelo-Vista-Controlador (MVC)** con separación de acceso a datos mediante la capa **Repository**:

- `org.empresaduoc.app`: Punto de entrada (`MainApp`) y navegación entre vistas (`AppNavigator`).
- `org.empresaduoc.controller`: Controladores JavaFX (`ListaController`, `FormController`) para manejo de eventos, filtrado en tiempo real y validaciones.
- `org.empresaduoc.model`: Entidades del dominio (`Carga` y sus subclases, `Cliente`, interfaz `Manipulable`), conexión JDBC (`Conexion`) y acceso a datos (`CargaRepository`).
- `src/main/resources/view`: Vistas declarativas FXML (`lista-view.fxml`, `form-view.fxml`).
- `src/main/resources/css`: Hoja de estilos (`estilos.css`).

---

## Requisitos previos e instalación

1. **JDK 17** o superior y **Maven** instalados.
2. **MySQL** en ejecución en `localhost:3306`.
3. Crear la base de datos **`bodega_logistica`** ejecutando el script SQL del proyecto (con las tablas `clientes`, `cargas` y `almacenajes`).
4. Verificar las credenciales en `src/main/java/org/empresaduoc/model/Conexion.java` (por defecto: usuario `root` y contraseña vacía `""`).
5. Ejecutar la aplicación desde IntelliJ IDEA o mediante Maven:

```bash
mvn javafx:run
```

---

## Funcionalidades principales

- **Registro de cargas:** Alta de cargas asociando un cliente existente o registrando uno nuevo en la misma operación.
- **Listado y búsqueda en tiempo real:** Tabla principal con código, tipo, cliente, estado y costo calculado, con filtro dinámico por código, RUT o nombre del cliente.
- **Edición y eliminación:** Modificación de cargas existentes (manteniendo el código y el cliente inmutables) y eliminación con confirmación previa.
- **Formulario dinámico:** Habilitación automática solo de los campos propios según el tipo de carga seleccionado.
- **Validaciones:** Control de campos obligatorios, rangos numéricos, formato de código, RUT, teléfono de 9 dígitos y unicidad de identificador.

---

## Modelo de dominio y reglas de negocio

### Elemento principal y tipos (C1)

La entidad central es la clase abstracta **`Carga`**, con los siguientes datos comunes:

- **Código** único e inmutable
- **Descripción** (texto obligatorio)
- **Pallets:** `1` a `100`
- **Días de almacenaje:** `1` a `365`

| Tipo de carga | Prefijo | Atributos propios |
| :--- | :---: | :--- |
| **Carga general** | `CG-` | Peso por pallet (`1` a `5.000 kg`) y embalaje (`Caja`, `Saco` o `Pallet`) |
| **Carga refrigerada** | `CR-` | Temperatura (`-25` a `10 °C`) y producto (`Alimentos`, `Medicamentos` u `Otros`) |
| **Carga peligrosa** | `CP-` | Clase de riesgo (`1` a `9`) y ventilación (`Natural` o `Forzada`) |

### Cálculo del costo de almacenaje (C2)

$$\text{Costo de almacenaje} = \text{Tarifa por pallet} \times \text{Pallets} \times \text{Días}$$

| Tipo de carga | Tarifa base por pallet | Recargo condicional |
| :--- | :---: | :--- |
| **Carga general** | `$3.000` | `+$500` si el peso por pallet supera `1.000 kg` |
| **Carga refrigerada** | `$8.000` | `+$2.000` si la temperatura es bajo cero (`< 0 °C`) |
| **Carga peligrosa** | `$12.000` | `+$3.000` si la ventilación es `Forzada` |

### Comportamiento común (C3)

- Interfaz `Manipulable` con el método `requisitoManipulacion()`, implementado por los tres tipos de carga para indicar cómo debe manejarse la mercadería.

### Entidad relacionada (C4)

- **Cliente:** registrado con `RUT` (formato `12345678-9`), `nombre` y `teléfono` de `9` dígitos. Un cliente puede tener asociadas varias cargas.

### Identificador único (C5)

- Formato: `<PREFIJO>-<4 dígitos>` (`CG-` general, `CR-` refrigerada, `CP-` peligrosa).
- Ejemplos válidos: `CG-0001`, `CR-0015`.
- No se repite ni se puede modificar una vez creado.

### Ciclo de estados (C6)

Las cargas siguen este orden secuencial (iniciando siempre en el primero al registrarse):

1. `Recibida`
2. `Almacenada`
3. `En despacho`
4. `Entregada`

### Reglas adicionales / Variantes

- **Límite por cliente (R2):** máximo `3` cargas activas por cliente (aquellas que aún no están en estado `Entregada`).
- **Capacidad por tipo (R3):** capacidad máxima: 100 pallets por carga (igual para los tres tipos) y los topes de cada dato propio, como 5.000 kg en la carga general.


