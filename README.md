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
- Completar los campos marcados con [COMPLETAR] antes de subir al repositorio.
