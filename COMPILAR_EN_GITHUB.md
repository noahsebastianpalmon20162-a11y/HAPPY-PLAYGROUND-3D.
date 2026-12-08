# Compilar HAPPY PLAYGROUND 3D desde la web

Este proyecto incluye un flujo de GitHub Actions para intentar compilar el mod en los servidores de GitHub.

## Pasos

1. Inicia sesión en GitHub y crea un repositorio nuevo llamado `HAPPY-PLAYGROUND-3D`.
2. Descomprime el ZIP del proyecto en tu computadora.
3. En el repositorio, pulsa **Add file > Upload files** y arrastra el CONTENIDO de la carpeta del proyecto (incluida la carpeta oculta `.github`).
4. Pulsa **Commit changes** para guardar los archivos.
5. Abre la pestaña **Actions** del repositorio.
6. Si no comenzó automáticamente, entra en **Build HAPPY PLAYGROUND 3D** y pulsa **Run workflow**.
7. Espera a que termine. Si aparece una marca verde, abre esa ejecución y busca **Artifacts**.
8. Descarga `happy-playground-3d-jar.zip` y extrae el `.jar` que contiene.

## Importante

- La compilación en la nube es un intento automatizado. El código de esta versión inicial todavía puede necesitar correcciones de compatibilidad.
- Si la ejecución falla, abre el paso rojo **Compilar el mod** y copia el mensaje de error para revisarlo.
- No se debe considerar que existe un JAR funcional hasta que GitHub termine la compilación correctamente.
- El archivo descargable se conserva como artefacto durante 14 días.
