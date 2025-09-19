#  📱 Contenido

El proyecto incluye una MainActivity con 5 botones, cada uno abre una pantalla de ejemplo:

Pantalla de bienvenida

LinearLayout vertical

Logo centrado arriba, título y subtítulo en el centro, botón Comenzar fijado abajo con layout_weight.

Barra de acciones

LinearLayout horizontal con pesos (layout_weight).

Tres elementos distribuidos: botón atrás (izquierda), título centrado, botón guardar (derecha).

Formulario de acceso

ConstraintLayout básico con logo, campos de usuario y contraseña, y botón de acceder.

Uso de TextInputLayout, constraints correctos y guideline opcional al 50%.

Detalle de producto

ConstraintLayout avanzado.

Imagen cuadrada con dimensionRatio, título multilínea, precio y dos botones en Horizontal Chain.

Uso de barriers y bias para equilibrio visual.

Optimización de jerarquía (Mixto)

Versión A: LinearLayout anidado (3 filas).

Versión B: ConstraintLayout plano sin anidamientos, usando guidelines y groups.

Permite comparar profundidad de jerarquía en el Layout Inspector.

#  🛠️ Tecnologías

Kotlin

AndroidX

Material Components 3

Layouts en XML (no Compose).

#  🚀 Instalación

Clonar el repositorio

Abrir el proyecto en Android Studio.

Sincronizar dependencias con Gradle.

Ejecutar en emulador o dispositivo con API 21+.

#  📷 Capturas recomendadas

(Aquí puedes subir imágenes del emulador con cada Activity abierta)

Pantalla de bienvenida

Barra de acciones

Formulario de login

Detalle de producto

Lista (versión A y B)

#  📚 Aprendizajes

✔ Diferencias entre LinearLayout y ConstraintLayout
✔ Uso de layout_weight vs match_constraints
✔ Manejo de guidelines, chains y barriers
✔ Optimización de jerarquía para mejorar el rendimiento
