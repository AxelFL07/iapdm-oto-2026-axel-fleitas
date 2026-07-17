# Registro de Empleados

Examen final de Introduccion a la Programacion para Dispositivos Moviles.

## Descripcion

Aplicacion Android desarrollada con Kotlin y Jetpack Compose para registrar empleados de una empresa.

La aplicacion permite:

- Registrar empleados con nombre completo, cargo, departamento, salario y fecha de contratacion.
- Mostrar los empleados registrados en una lista vertical con `LazyColumn`.
- Mostrar los datos secundarios de cada empleado en una fila horizontal con `LazyRow`.
- Eliminar empleados individuales desde cada item de la lista.
- Usar un tema personalizado con soporte para modo claro y modo oscuro.
- Registrar mensajes de ciclo de vida en `onStart`, `onStop` y `onDestroy` usando `Log.i`.

## Estructura principal

- `MainActivity.kt`: contiene la pantalla principal, formulario, lista, componentes visuales y logs de ciclo de vida.
- `Employee.kt`: modelo de datos de empleados.
- `EmployeeViewModel.kt`: administra el estado de la lista y las operaciones de agregar/eliminar.
- `ui/theme`: contiene colores, tipografia y tema Material claro/oscuro.

## Como ejecutar

1. Abrir el proyecto en Android Studio.
2. Esperar la sincronizacion de Gradle.
3. Seleccionar un emulador o dispositivo Android.
4. Presionar Run para ejecutar la aplicacion.
5. Para verificar los logs, abrir Logcat y filtrar por `MainActivity`.

## Tecnologias

- Kotlin
- Jetpack Compose
- Material 3
- Android ViewModel
