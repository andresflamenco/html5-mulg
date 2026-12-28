MULG ANDROID — PREVIEW 0.1

Qué contiene
- Proyecto Android nativo (Java + WebView).
- Pantalla vertical y controles táctiles en pantalla (flechas + reiniciar).
- Workflow de GitHub Actions para compilar un APK de prueba.

IMPORTANTE: esta primera preview carga el juego HTML5 publicado por spacetag
desde Internet. No incluye todavía los archivos del juego dentro del APK,
por lo que requiere conexión. Tampoco implementa aún guardado de progreso,
paquetes PDB ni niveles originales adicionales. Es una primera prueba del
envoltorio Android y de los controles táctiles, no el port completo.

Cómo incorporarlo al repositorio
1. Descomprimir este ZIP en la computadora.
2. Abrir https://github.com/andresflamenco/html5-mulg/tree/android-port
3. Confirmar que la rama seleccionada arriba sea android-port.
4. En GitHub, usar Add file > Upload files.
5. Arrastrar las carpetas android y .github y el archivo
   README-ANDROID-PREVIEW.txt desde la carpeta descomprimida.
6. Confirmar el commit directamente en android-port.

Cómo obtener el APK
1. Abrir la pestaña Actions del repositorio.
2. Entrar en "Build Mulg Android preview".
3. Esperar a que el workflow termine con tilde verde.
4. Abrir la ejecución y descargar el artefacto "mulg-android-preview".
5. Dentro del ZIP descargado estará app-debug.apk.

El APK de depuración puede requerir que Android permita instalar aplicaciones
desde el navegador o gestor de archivos usado para abrirlo.

Licencia y atribuciones
El proyecto HTML5 de base declara GPL-2.0. Este envoltorio no elimina ni
reemplaza sus créditos. Antes de distribuir públicamente una versión combinada,
hay que conservar los avisos y cumplir las condiciones de GPL-2.0.
