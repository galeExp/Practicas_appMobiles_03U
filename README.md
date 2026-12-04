# Actividad Consultas

## Datos generales

| Campo | Dato |
|---|---|
| **Nombre** | Gael Uriel López García |
| **Matrícula** | 250954 |
| **Institución** | Universidad Tecnológica de Xicotepec de Juárez (UTXicotepec) |
| **Programa** | TSM Desarrollo de Software Multiplataforma |
| **Cuatrimestre** | 4° (cuarto cuatrimestre) |
| **Grupo** | C |
| **Materia** | Desarrollo de Aplicaiones Mobiles |
| **Docente** | Gonzalo Vargas Amador  |
| **Práctica** | Actividad Consultas |
| **Base de datos** | app_database (tabla `email`, SQLDemo) |

---

## Resumen

| # | Pregunta | Puntos | Resultado |
|---|---|---|---|
| 1 | ¿Cuántos correos hay en la carpeta spam? | 10 | 7 |
| 2 | ¿Cuántos correos están marcados con estrella? | 10 | 4 |
| 3 | ¿Cuántos correos mandó puck@example.com? | 10 | 3 |
| 4 | ¿Cuántos asuntos contienen la palabra "love"? | 10 | 2 |
| 5 | Muestra los 3 correos más recientes, con su asunto. | 15 | ids 4, 2 y 39 |
| 6 | ¿Cuántos correos hay en spam que además estén sin leer? | 15 | 2 |
| 7 | ¿Quién es el remitente que más correos mandó, y cuántos mandó? | 20 | hermia@example.com (6) |
| 8 | Inserta un correo tuyo, con tu matrícula en el asunto. | 10 | id 6 con asunto de matrícula |
| | **Total** | **100** | |

---

## Desarrollo

### Pregunta 1 — Correos en spam (10 pts)
¿Cuántos correos hay en la carpeta spam?

**Consulta:**
```sql
-- P1
SELECT folder, COUNT(*) FROM email
GROUP BY folder;
```

**Resultado:** spam = **7** (inbox = 36)

**Captura:**

![Pregunta 1](capturas/pregunta-01.png)

---

### Pregunta 2 — Correos con estrella (10 pts)
¿Cuántos correos están marcados con estrella?

**Consulta:**
```sql
SELECT COUNT(*) AS con_estrella FROM email
WHERE starred = 1;
```

**Resultado:** **4**

**Captura:**

![Pregunta 2](capturas/Pregunta-02.png)

---

### Pregunta 3 — Correos de puck@example.com (10 pts)
¿Cuántos correos mandó puck@example.com?

**Consulta:**
```sql
select count (*) from email where sender='puck@example.com';
```

**Resultado:** **3**

**Captura:**

![Pregunta 3](capturas/Pregunta-03.png)

---

### Pregunta 4 — Asuntos con la palabra "love" (10 pts)
¿Cuántos asuntos contienen la palabra "love"?

**Consulta:**
```sql
SELECT * FROM email
WHERE subject LIKE '%love%';
```

**Resultado:** **2** (ids 19 y 21)

**Captura:**

![Pregunta 4](capturas/Pregunta-04.png)

---

### Pregunta 5 — Los 3 correos más recientes (15 pts)
Muestra los 3 correos más recientes, con su asunto.

**Consulta:**
```sql
SELECT * FROM email
WHERE folder = 'inbox'
ORDER BY received DESC
LIMIT 3;
```

**Resultado:** ids 4, 2 y 39.

**Captura:**

![Pregunta 5](capturas/Pregunta-05.png)

---

### Pregunta 6 — Spam sin leer (15 pts)
¿Cuántos correos hay en spam que además estén sin leer?

**Consulta:**
```sql
SELECT COUNT(*) AS spam_sin_leer FROM email
WHERE folder = 'spam' AND read = 0;
```

**Resultado:** **2**

**Captura:**

![Pregunta 6](capturas/Pregunta-06.png)

---

### Pregunta 7 — Remitente con más correos (20 pts)
¿Quién es el remitente que más correos mandó, y cuántos mandó?

**Consulta:**
```sql
SELECT sender, COUNT(*) AS total_enviados FROM email
GROUP BY sender
ORDER BY total_enviados DESC
LIMIT 1;
```

**Resultado:** hermia@example.com, **6** correos

**Captura:**

![Pregunta 7](capturas/Pregunta-07.png)

---

### Pregunta 8 — Inserción de correo propio (10 pts)
Inserta un correo tuyo, con tu matrícula en el asunto. Déjalo en la base de datos y entrega la captura.

**Consulta:**
```sql
UPDATE email
SET subject = '250954@utxicotepec.edu.mx'
WHERE id = 6
```

**Resultado:** el registro id 6 ahora tiene como asunto `250954@utxicotepec.edu.mx`.

**Captura:**

![Pregunta 8](capturas/Pregunta-08.png)

---

## Notas
- Las capturas están en la carpeta `capturas/` con nombres `pregunta-01.png` a `pregunta-08.png`.
- ---
---
---
# Alta Producto

Aplicación Android de formulario para dar de alta productos en una tienda, desarrollada con Jetpack Compose y Kotlin como práctica de la Semana 9 de Desarrollo de Aplicaciones Móviles (Unidad III).

## Datos del alumno

- **Nombre:** Gael Uriel López García
- **Matrícula:** 250954
- **Programa:** TSM Desarrollo de Software Multiplataforma, UTXicotepec
- **Grupo:** 4° "C"

## Contexto asignado

Dígito final de la matrícula: **4**, por lo tanto el contexto es **Alta de producto en una tienda**.

| Elemento | Valor |
|---|---|
| Título del formulario | Alta de producto |
| Campo de texto 1 | Nombre del producto |
| Campo de texto 2 | Marca |
| Campo numérico | Precio en pesos (mínimo: 1) |
| Campo de fecha | Fecha de caducidad |
| Grupo de opciones (RadioButton) | Categoría: Abarrotes y Limpieza |
| Campo de notas (opcional) | Descripción del producto |

## Funcionamiento

1. Captura nombre y marca (obligatorios, con contador de caracteres).
2. Ingresa el precio. Si es menor a 1 peso, muestra un mensaje de error.
3. Selecciona la fecha de caducidad desde un calendario.
4. Elige una categoría con los botones de opción.
5. Escribe una descripción opcional.
6. Marca la casilla de confirmación para habilitar el botón **Dar de alta**.
7. Al registrar, muestra un indicador de progreso y luego un diálogo con el resumen.
8. El botón **Limpiar** del diálogo vacía el formulario.

## Estructura principal

```
app/src/main/java/com/example/altaproducto/
├── MainActivity.kt     # Punto de entrada y conexión del diálogo
├── MainScreen.kt       # Pantalla del formulario
├── Producto.kt         # Clase de datos
├── FormUtils.kt        # Formato de fechas y resumen
├── FakeUtils.kt        # Simulación de espera para el indicador de progreso
└── ui/componentes/     # AntTextField, AntTfDate, DatePickerModal, AntDialogInfo
```

Los textos están en `res/values/strings.xml` y los valores numéricos en `integers.xml`, de modo que el código no contiene textos escritos a mano.

## Pruebas

Se ejecutó cada una de las ocho pruebas de la guía en un Nothing A015 (Android).

| # | Prueba | Resultado |
|---|---|---|
| 1 | La app muestra "Alta de producto" | ✔ |
| 2 | Contador de caracteres en campos de texto | ✔ |
| 3 | Campo obligatorio vacío muestra borde rojo y mensaje | ✔ |
| 4 | Precio menor al mínimo muestra "Precio mínimo: 1 peso" | ✔ |
| 5 | El calendario se abre y escribe la fecha | ✔ |
| 6 | El botón "Dar de alta" se activa al marcar la casilla | ✔ |
| 7 | Indicador de progreso y diálogo con el resumen | ✔ |
| 8 | "Limpiar" vacía el formulario | ✔ |

### Capturas

**1. Formulario inicial con datos capturados** (`capturas/01_formulario.png`)

![Formulario](capturas/01_formulario.png)

**2. Validación de campo obligatorio** (`capturas/02_validacion.png`)

![Validación](capturas/02_validacion.png)

**3. Precio menor al mínimo** (`capturas/03_precio_minimo.png`)

![Precio mínimo](capturas/03_precio_minimo.png)

**4. Indicador de progreso** (`capturas/04_progreso.png`)

![Progreso](capturas/04_progreso.png)

**5. Diálogo con el resumen** (`capturas/05_resumen.png`)

![Resumen](capturas/05_resumen.png)

**6. Formulario limpio tras "Limpiar"** (`capturas/06_limpiar.png`)

![Limpiar](capturas/06_limpiar.png)

## Cómo ejecutar

1. Descarga la carpeta con el nombre de la tarea AltaProducto
2. Ábrelo en Android Studio.
3. Espera a que termine la sincronización de Gradle.
4. Ejecuta la app en un emulador o dispositivo con Android 8.0 (API 26) o superior.

## Tecnologías

- Kotlin
- Jetpack Compose (Material 3)
- Android Studio

