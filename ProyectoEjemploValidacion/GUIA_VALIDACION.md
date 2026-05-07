# Guía: Implementación de @ModelAttribute y Validaciones

Esta guía acompaña al código de ejemplo generado en tu proyecto (`com.restaurant.lab1.ejemplo`).

## 1. Dependencias (`pom.xml`)
Para usar las validaciones de Hibernate Validator (`@NotBlank`, `@Min`, etc.), siempre debes asegurarte de que en tu archivo `pom.xml` exista la dependencia:
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-validation</artifactId>
</dependency>
```

## 2. El Modelo con Validaciones
Revisa el archivo `ProductoEjemplo.java`. Aquí es donde defines las **reglas**.
- **`@NotBlank`**: Asegura que un String no sea nulo ni esté vacío (ideal para nombres o apellidos).
- **`@Min(0)`**: Asegura que el número ingresado no sea negativo.
- El parámetro `message` permite personalizar qué texto se le mostrará al usuario si falla.

## 3. El Controlador (`EjemploController.java`)
Este es el cerebro del proceso:

### GET (Mostrar el formulario vacío)
Usamos `@ModelAttribute("producto")` en los argumentos del método `@GetMapping`. Esto le pasa un objeto "en blanco" a Thymeleaf para que no dé error al cargar la página.
```java
@GetMapping("/nuevo")
public String mostrarFormulario(@ModelAttribute("producto") ProductoEjemplo producto) {
    return "ejemplo/formulario";
}
```

### POST (Recibir los datos y Validarlos)
Cuando el usuario envía el formulario HTML, la información llega aquí.
1. **`@Valid`**: Obliga a Spring a revisar las reglas que pusimos en `ProductoEjemplo.java` (`@NotBlank`, etc).
2. **`BindingResult`**: DEBE ir inmediatamente después de la entidad. Este objeto "atrapa" todos los errores de validación.
3. Si `bindingResult.hasErrors()` es verdadero, regresamos la vista HTML del formulario para que el usuario corrija los datos.

## 4. La Vista Thymeleaf (`formulario.html`)
Para que Spring conecte los datos con Java (DataBinding), el formulario no usa `name="precio"` ni `id="precio"`, usa las directivas de Thymeleaf:
- **`<form th:object="${producto}">`**: Le decimos qué objeto está manipulando.
- **`<input th:field="*{nombre}">`**: Vincula el campo de texto con el atributo `nombre` de Java.
- **Validaciones en pantalla**:
  ```html
  <div th:if="${#fields.hasErrors('nombre')}" th:errors="*{nombre}"></div>
  ```
  Esto imprime automáticamente el mensaje que configuraste en tu modelo de Java (ej. "El nombre del producto no puede estar vacío").

## 5. El archivo `messages.properties`
¿Qué pasa si el usuario pone el texto "Hola" en el campo de *Precio* (que es un BigDecimal en Java)?
El `@Valid` no entra en acción porque la aplicación explota antes, al intentar convertir "Hola" a un Número (*DataBinding Exception*).
Para evitar un error feo, usamos el archivo `src/main/resources/messages.properties`.
```properties
typeMismatch.producto.precioUnitario=Por favor, ingresa un número válido...
```
* **typeMismatch**: Es el código de error que lanza Spring cuando falla la conversión de texto a número.
* **producto**: Es el nombre de tu `@ModelAttribute`.
* **precioUnitario**: Es el nombre exacto de la variable en tu clase Java.

> [!TIP]
> **Importante:** Asegúrate en IntelliJ (o VSCode) que el archivo `messages.properties` esté configurado en codificación **UTF-8** para que las tildes y caracteres especiales se muestren correctamente, tal como se mencionó en la diapositiva 23.

---
### ¿Cómo Probarlo?
1. Ejecuta la aplicación (`Lab1Application.java`).
2. Entra en tu navegador a: [http://localhost:8080/ejemplo/nuevo](http://localhost:8080/ejemplo/nuevo)
3. Prueba guardar el formulario vacío. Verás los mensajes de error de tus validaciones rojas en pantalla.
4. Prueba escribir "letras" en el campo de *Stock*. Verás el mensaje personalizado de `messages.properties`.
