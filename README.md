# AlumnosPractica

Aplicación nativa Android que consume datos desde una tabla `alumnos` en Supabase mediante su API RESTful en formato JSON.

La app consulta la información de los alumnos con Volley, recorre el arreglo JSON recibido y muestra los registros en un `TextView` junto al logo institucional.

## Tecnologías

- Java
- Android nativo
- Volley
- Supabase REST API

## Configuración

El código fuente solo incluye la URL base de Supabase. La API Key debe configurarse localmente para mantener las credenciales fuera del repositorio.

Crear o editar el archivo `local.properties` en la raíz del proyecto y agregar:

```properties
SUPABASE_API_KEY=tu_api_key_de_supabase
```

El archivo `local.properties` está excluido del control de versiones.

## Ejecución

1. Abrir el proyecto en Android Studio.
2. Sincronizar Gradle.
3. Configurar `SUPABASE_API_KEY` en `local.properties`.
4. Ejecutar la aplicación en un emulador o dispositivo físico.

## Funcionamiento

La aplicación realiza una petición `GET` al endpoint de Supabase, obtiene un arreglo JSON con los alumnos y muestra campos como nombres, cédula, correo institucional y correo Microsoft.
