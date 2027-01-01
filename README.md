# Festivos de Colombia

Aplicación web para consultar los días festivos de Colombia de cualquier año entre 1984 y 2100. Tiene un backend en Java con Spring Boot que calcula las fechas y un frontend en HTML, CSS y JavaScript que las muestra.

## Para qué sirve

En Colombia hay 18 festivos al año, pero muchos cambian de fecha: la Ley Emiliani los mueve al lunes siguiente y otros dependen de la Semana Santa. Esta aplicación hace ese cálculo por ti. Sirve para:

- Planear vacaciones, viajes y puentes.
- Calcular fechas de entrega o de pago que no caigan en festivo.
- Reutilizar la API en otros proyectos que necesiten saber si un día es festivo en Colombia.

## Qué hace

- Lista los 18 festivos del año con su nombre y fecha.
- Muestra el próximo festivo y cuántos días faltan.
- Dice si una fecha cualquiera es festivo.
- Marca en gris los festivos que ya pasaron.

## Tecnologías

| Parte | Tecnología |
| --- | --- |
| Backend | Java 21, Spring Boot 3, Spring Web |
| Frontend | HTML, CSS y JavaScript, sin librerías |
| Pruebas | JUnit 5 y MockMvc |
| Construcción | Maven |
| Integración continua | GitHub Actions con Java 21 y 23 |

## Cómo ejecutarlo

### Requisitos

- JDK 21 o superior. Compruébalo con `java -version`.
- Maven 3.9 o superior. Compruébalo con `mvn -version`.

### Pasos

1. Clona el repositorio y entra en la carpeta:

```
git clone https://github.com/Keviin010/festivos-Colombia.git
cd festivos-Colombia
```

2. Arranca la aplicación:

```
mvn spring-boot:run
```

3. Abre `localhost:8080` en el navegador. Ahí está el frontend, que usa la API del mismo servidor.

4. Para ejecutar las pruebas:

```
mvn verify
```

## Backend

El backend está organizado en capas, como se hace en Spring Boot:

| Archivo | Para qué sirve |
| --- | --- |
| `FestivosApplication.java` | Punto de entrada de la aplicación |
| `service/FestivosService.java` | Calcula los festivos; aquí está toda la lógica |
| `controller/FestivosController.java` | Expone las rutas de la API |
| `controller/ManejadorErrores.java` | Devuelve los errores en JSON con código 400 |
| `dto/Festivo.java` | Fecha y nombre de un festivo |
| `dto/ConsultaFecha.java` | Respuesta al consultar una fecha |

### Rutas de la API

| Método | Ruta | Descripción |
| --- | --- | --- |
| GET | `/api/festivos/{anio}` | Festivos del año, ordenados por fecha |
| GET | `/api/festivos/consultar?fecha=2027-01-11` | Indica si la fecha es festivo |
| GET | `/api/festivos/proximo` | Próximo festivo desde hoy, hora de Colombia |

Ejemplo de respuesta de `/api/festivos/consultar?fecha=2027-01-11`:

```json
{
  "fecha": "2027-01-11",
  "festivo": true,
  "nombre": "Día de los Reyes Magos"
}
```

Si el año está fuera de rango o la fecha no es válida, la API responde `400`:

```json
{
  "error": "El año debe estar entre 1984 y 2100"
}
```

### Cómo se calculan los festivos

- **Fijos:** 1 de enero, 1 de mayo, 20 de julio, 7 de agosto, 8 y 25 de diciembre.
- **Trasladables al lunes (Ley 51 de 1983):** 6 de enero, 19 de marzo, 29 de junio, 15 de agosto, 12 de octubre, 1 y 11 de noviembre.
- **Según la Pascua:** Jueves y Viernes Santo, Ascensión, Corpus Christi y Sagrado Corazón. Los tres últimos también pasan al lunes.

El domingo de Pascua se calcula con el algoritmo de Meeus, Jones y Butcher. En 2027 cae el 28 de marzo.

## Frontend

El frontend está en `src/main/resources/static` y Spring Boot lo sirve en la misma dirección que la API, así que no necesita configuración.

| Archivo | Para qué sirve |
| --- | --- |
| `index.html` | Estructura de la página: próximo festivo, consulta y lista del año |
| `app.js` | Llama a la API con `fetch` y muestra los datos |
| `styles.css` | Estilos con los colores de la bandera; se adapta a celular |

## Pruebas

- `FestivosServiceTest`: comprueba la Pascua de 2027, los 18 festivos de 2027, el traslado al lunes, el cambio de año y el rango permitido.
- `FestivosControllerTest`: prueba las rutas de la API con MockMvc, incluido el error 400.

## Estructura del proyecto

```
festivos-Colombia/
├── pom.xml
├── src/main/java/io/github/keviin010/festivos/
│   ├── FestivosApplication.java
│   ├── controller/
│   ├── dto/
│   └── service/
├── src/main/resources/static/
│   ├── index.html
│   ├── app.js
│   └── styles.css
└── src/test/java/io/github/keviin010/festivos/
```

## Autor

Kevin Royo (@Keviin010). Licencia MIT.
