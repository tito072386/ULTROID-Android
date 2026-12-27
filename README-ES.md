# ULTROID para Android

Este proyecto crea una aplicación Android separada que solicita a Termux ejecutar el acceso `~/.shortcuts/Ultroid`.

## Requisitos
- Termux instalado con paquete `com.termux`.
- El script `~/.shortcuts/Ultroid` ya configurado y ejecutable.
- Termux debe permitir comandos de aplicaciones externas.

## Activar el permiso en Termux
En Termux, edita `~/.termux/termux.properties` y añade esta línea:

```properties
allow-external-apps=true
```

Después cierra y vuelve a abrir Termux para que lea la configuración. No borres otras opciones que ya tengas en ese archivo.

## Crear el APK
1. Sube todo el contenido de este proyecto a un repositorio NUEVO de GitHub, por ejemplo `ULTROID-Android`. No lo mezcles con el repositorio del bot.
2. Abre la pestaña **Actions** del repositorio.
3. Ejecuta **Build ULTROID APK** con **Run workflow**, o espera a que termine el flujo automático.
4. Abre la ejecución terminada y descarga el artefacto `ULTROID-debug-apk`.
5. Dentro del ZIP del artefacto está `app-debug.apk`.

## Importante
- Este APK no contiene Python ni el bot: funciona como panel/launcher y necesita Termux.
- No reemplaza Termux ni modifica la sesión de Telegram.
- La app envía el comando al servicio RUN_COMMAND de Termux; Android puede pedir autorización.
- El APK generado por `assembleDebug` es de prueba. No compartas el APK ni concedas permisos a aplicaciones desconocidas.
