# HAPPY PLAYGROUND 3D

Proyecto inicial de mod para Minecraft Java 1.21.1 + NeoForge 21.1.172.

## Estado de esta entrega
Esta es la **base de desarrollo 0.1.0**, no la versión final prometida en la especificación.
Incluye:
- Registro de bloques y pestaña creativa propia.
- Piezas iniciales: panel acolchado, tubo acolchado, red modular, plataforma, tres clases de tobogán y piscina de pelotas.
- Geometría de modelos de recursos con volumen 3D.
- Primeras formas de colisión y mecánica de deslizamiento en rampas rectas.
- Estructura de recursos y documentación para ampliación.

Todavía no incluye la física avanzada de cientos de pelotas, redes deformables, toboganes espirales animados ni el sistema universal de conectores. Esas funciones requieren etapas posteriores y pruebas dentro del juego.

## Requisitos
- JDK 21 de 64 bits.
- Minecraft Java 1.21.1.
- NeoForge 21.1.172.

## Compilar
En Windows, abre una terminal en esta carpeta y ejecuta:
`gradle build`
Si tienes Gradle Wrapper, también puedes ejecutar `gradlew.bat build`.
El JAR aparecerá en `build/libs/`.

## Instalar
Copia el JAR compilado a `.minecraft/mods` y ejecuta Minecraft 1.21.1 con NeoForge 21.1.172.

## Nota importante
El entorno donde se generó este paquete no dispone de Gradle ni de las dependencias de NeoForge, así que este ZIP contiene código fuente y recursos, **no un JAR compilado ni probado**.
