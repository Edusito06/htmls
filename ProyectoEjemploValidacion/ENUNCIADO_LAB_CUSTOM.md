# LABORATORIO PERSONALIZADO: Gestión de Citas Veterinarias
**Temas:** Relaciones entre tablas, @ModelAttribute, Formularios, Validación con Hibernate Validator.
**Nivel:** Medio

## Contexto
La clínica veterinaria "Peluditos" ha decidido digitalizar su sistema de gestión de citas. Se te ha encargado construir una aplicación web con Spring Boot y Thymeleaf que permita a los recepcionistas listar y registrar nuevas citas para las mascotas.

El modelo de base de datos consta de 3 tablas:
* **Especialidades**: Representa las áreas de atención (ej. Cardiología, Medicina General).
* **Mascotas**: Representa a los pacientes registrados en la clínica (id, nombre, especie, edad).
* **Citas**: Representa las reservas de atención médica. Cada cita pertenece a una Mascota y corresponde a una Especialidad.

---

## Ejercicio 1: Configuración y Entidades (5 puntos)
1. Configure la conexión a la base de datos `lab_vet` en `application.properties`.
2. Cree las clases (Entidades) que representen las tres tablas del modelo de datos (`Especialidad`, `Mascota`, `Cita`).
3. Configure adecuadamente las relaciones (ManyToOne, OneToMany) según el script SQL proporcionado.

## Ejercicio 2: Listado de Citas (5 puntos)
1. Cree los repositorios necesarios.
2. Cree un controlador `CitaController` que maneje la ruta `/citas` (GET).
3. Implemente la vista `lista.html` en Thymeleaf para mostrar todas las citas registradas en una tabla (Mostrando: ID, Nombre de la Mascota, Especialidad, Fecha y Motivo).

## Ejercicio 3: Formulario de Creación con @ModelAttribute (5 puntos)
1. En `CitaController`, cree la ruta `/citas/nuevo` (GET) que envíe un objeto `Cita` vacío a la vista usando `@ModelAttribute`.
2. Envíe también a la vista la lista de todas las Mascotas y Especialidades disponibles para que puedan ser seleccionadas en el formulario.
3. Cree la vista `formulario.html` usando las etiquetas `th:object` y `th:field`. El formulario debe enviar los datos por POST a la ruta `/citas/guardar`.

## Ejercicio 4: Validaciones y Manejo de Errores (5 puntos)
1. Aplique las siguientes validaciones usando `Hibernate Validator` en su entidad `Cita`:
   * **Motivo**: No puede estar vacío ni ser solo espacios en blanco. Debe tener un máximo de 200 caracteres.
   * **Fecha**: No puede ser una fecha en el pasado.
   * **Mascota y Especialidad**: Deben ser seleccionadas obligatoriamente.
2. En la ruta `/citas/guardar` (POST), capture los errores de validación usando `@Valid` y `BindingResult`.
3. Si existen errores, el usuario debe ser redirigido de vuelta al formulario (`formulario.html`), mostrando los mensajes de error en color rojo debajo de cada campo usando `#fields.hasErrors()`.
4. Si el registro es exitoso, guarde la cita en la base de datos y redirija a la lista de citas (`/citas`).
