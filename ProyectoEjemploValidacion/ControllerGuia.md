# Guía Explicativa: Solución del Laboratorio de Veterinaria

Sí, la solución completa está en la rama `lab-personalizado`. Esta guía te explica detalladamente cómo se resolvieron cada una de las partes del examen, desde la base de datos hasta las vistas HTML.

---

## 1. Entidades (Entities)
Las entidades son el reflejo de las tablas de la base de datos en Java. Aquí también aprovechamos para colocar las validaciones que exige el examen.

### `Mascota.java` y `Especialidad.java`
Ambas son entidades sencillas. Solo usan `@Entity`, `@Table`, `@Id` (para la llave primaria) y `@Column` para mapear los campos. No tienen validaciones complejas porque en este laboratorio solo las leemos (las mostramos en listas desplegables).

### `Cita.java` (La Entidad Principal)
Esta es la tabla central. Guarda las relaciones y contiene las validaciones principales.
```java
@Entity
@Table(name = "citas")
public class Cita {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // RELACIÓN ManyToOne: Muchas citas pueden pertenecer a una sola mascota
    // @NotNull obliga a que el usuario haya seleccionado una mascota en el <select>
    @NotNull(message = "Debe seleccionar una mascota")
    @ManyToOne
    @JoinColumn(name = "mascota_id")
    private Mascota mascota;

    @NotNull(message = "Debe seleccionar una especialidad")
    @ManyToOne
    @JoinColumn(name = "especialidad_id")
    private Especialidad especialidad;

    // VALIDACIÓN: No permite fechas pasadas ni que esté vacío
    @NotNull(message = "La fecha no puede estar vacía")
    @FutureOrPresent(message = "La cita no puede estar en el pasado")
    private LocalDate fecha;

    // VALIDACIÓN: Asegura que haya texto y máximo 200 caracteres
    @NotBlank(message = "Debe ingresar un motivo para la cita")
    @Size(max = 200, message = "El motivo no puede exceder 200 caracteres")
    private String motivo;

    private String estado = "Pendiente";
}
```

---

## 2. Repositorios (Repositories)
Son interfaces vacías que extienden de `JpaRepository`. Esto le dice a Spring que automáticamente nos cree los métodos para hacer `findAll()`, `save()`, `findById()`, etc., sin que nosotros escribamos SQL.
* `CitaRepository`
* `MascotaRepository`
* `EspecialidadRepository`

---

## 3. Controlador (`CitaController.java`)
Este archivo es el puente entre el navegador del usuario y nuestra base de datos. 

### A) Listado de Citas (Ruta GET `/citas`)
```java
@GetMapping({"", "/"})
public String listarCitas(Model model) {
    model.addAttribute("citas", citaRepository.findAll());
    return "citas/lista";
}
```
* **¿Qué hace?**: Va a la base de datos, extrae todas las citas y las manda a la vista HTML bajo el nombre `"citas"`.

### B) Mostrar Formulario (Ruta GET `/citas/nuevo`)
```java
@GetMapping("/nuevo")
public String nuevaCita(Model model, @ModelAttribute("cita") Cita cita) {
    model.addAttribute("listaMascotas", mascotaRepository.findAll());
    model.addAttribute("listaEspecialidades", especialidadRepository.findAll());
    return "citas/formulario";
}
```
* **`@ModelAttribute("cita") Cita cita`**: Spring crea una "Cita" vacía y se la pasa al Thymeleaf para que el formulario no de error y tenga un molde donde escribir.
* **`listaMascotas` y `listaEspecialidades`**: Extraemos todos los registros de la BD y los enviamos al HTML para poblar las listas desplegables (`<select>`).

### C) Guardar Datos y Validar (Ruta POST `/citas/guardar`)
```java
@PostMapping("/guardar")
public String guardarCita(Model model, 
                          @ModelAttribute("cita") @Valid Cita cita, 
                          BindingResult bindingResult) {
    
    if (bindingResult.hasErrors()) {
        // Si hay error, regresamos las listas para que los <select> no desaparezcan
        model.addAttribute("listaMascotas", mascotaRepository.findAll());
        model.addAttribute("listaEspecialidades", especialidadRepository.findAll());
        return "citas/formulario";
    }

    citaRepository.save(cita);
    return "redirect:/citas";
}
```
* **`@Valid`**: Activa las anotaciones (`@NotBlank`, `@NotNull`) que pusimos en `Cita.java`.
* **`BindingResult`**: Atrapa cualquier error. Si `hasErrors()` es verdadero, regresamos al formulario para que el usuario se corrija.
* **`redirect:/citas`**: Si todo está bien, guardamos en base de datos y forzamos al navegador a volver a cargar la lista.

---

## 4. Vistas HTML (Thymeleaf)

### `lista.html`
Es una tabla sencilla. Usamos un bucle `th:each="cita : ${citas}"` para recorrer la lista enviada por el controlador.
Para mostrar el nombre de la mascota dentro del objeto Cita, usamos:
`th:text="${cita.mascota.nombre}"` (Spring automáticamente hace el JOIN con la base de datos).

### `formulario.html` (La parte más compleja)
* **El `<form>`**: Define `th:object="${cita}"` para decirle qué objeto va a llenar.
* **El `<select>` (Ejemplo con Mascotas)**:
  ```html
  <select th:field="*{mascota}">
      <option value="">-- Seleccione una mascota --</option>
      <option th:each="m : ${listaMascotas}" 
              th:value="${m.id}" 
              th:text="${m.nombre}"></option>
  </select>
  ```
  * `th:field="*{mascota}"`: Asigna el ID elegido a la variable `mascota` del objeto Cita.
  * `th:each="m : ${listaMascotas}"`: Crea un `<option>` en el HTML por cada mascota que mandamos desde el controlador.
  * `th:value="${m.id}"`: Lo que realmente se manda por detrás a Java es el ID.

* **Mostrar Errores en rojo**:
  ```html
  <div th:if="${#fields.hasErrors('motivo')}" th:errors="*{motivo}"></div>
  ```
  Si el campo "motivo" falló su validación, este div aparece mostrando el mensaje que configuraste en tu Entidad Java.

---
**¡Con esta guía deberías ser capaz de replicar la lógica paso a paso para el examen!**
