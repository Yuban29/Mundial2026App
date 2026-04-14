# Mundial 2026 - App Android

Aplicación Android nativa desarrollada en **Kotlin** que lista los 48 equipos clasificados al FIFA World Cup 2026 (Canadá · México · USA).

---

## 📱 Características

- **Lista de 48 equipos** con bandera y datos básicos
- **Filtro por confederación**: CONMEBOL, UEFA, CONCACAF, CAF, AFC
- **Búsqueda en tiempo real** por nombre o confederación
- **Pantalla de detalle** con:
  - Bandera en imagen grande con efecto parallax
  - Nombre, confederación, grupo, ranking FIFA
  - Entrenador, estadio, mejor resultado histórico
  - Jugadores estrella y descripción del equipo
- Tema oscuro con diseño moderno

---

## 🛠️ Requisitos

- Android Studio Hedgehog (2023.1.1) o superior
- JDK 8+
- Android SDK 34
- Gradle 8.2
- minSdk: 24 (Android 7.0)
- targetSdk: 34 (Android 14)

---

## 🚀 Cómo abrir el proyecto

1. Descomprimir el archivo `Mundial2026App.zip`
2. Abrir **Android Studio**
3. Seleccionar **File → Open**
4. Navegar a la carpeta `Mundial2026App` y abrirla
5. Esperar a que Gradle sincronice las dependencias
6. Conectar un dispositivo o iniciar un emulador (API 24+)
7. Ejecutar con **Run → Run 'app'** (Shift+F10)

> **Nota:** La app requiere conexión a internet para cargar las banderas desde `flagcdn.com`.

---

## 📁 Estructura del proyecto

```
Mundial2026App/
├── app/
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/mundial2026/app/
│       │   ├── activities/
│       │   │   ├── MainActivity.kt          ← Lista de equipos
│       │   │   └── TeamDetailActivity.kt    ← Detalle del equipo
│       │   ├── adapters/
│       │   │   └── TeamAdapter.kt           ← Adaptador RecyclerView
│       │   └── models/
│       │       ├── Team.kt                  ← Modelo de datos
│       │       └── TeamRepository.kt        ← 48 equipos del Mundial
│       └── res/
│           ├── layout/
│           │   ├── activity_main.xml        ← UI lista
│           │   ├── activity_team_detail.xml ← UI detalle
│           │   └── item_team.xml            ← Ítem de la lista
│           ├── drawable/                    ← Íconos e imágenes
│           ├── values/
│           │   ├── colors.xml
│           │   ├── strings.xml
│           │   └── themes.xml
│           └── mipmap-*/                    ← Íconos de la app
├── build.gradle
├── settings.gradle
└── gradle.properties
```

---

## 🏆 Equipos incluidos (48)

| Confederación | Equipos |
|---|---|
| CONMEBOL | Argentina, Brasil, Uruguay, Colombia, Ecuador, Chile, Venezuela, Bolivia, Perú |
| UEFA | Francia, España, Alemania, Inglaterra, Portugal, Países Bajos, Bélgica, Croacia, Suiza, Dinamarca, Serbia, Escocia, Austria, Turquía, República Checa, Rumanía, Eslovaquia, Hungría, Ucrania, Grecia, Albania, Polonia |
| CONCACAF | México, Estados Unidos, Canadá, Costa Rica, Jamaica |
| CAF | Marruecos, Senegal, Ghana, Nigeria, Argelia, Camerún |
| AFC | Japón, Corea del Sur, Irán, Arabia Saudita, Australia, Qatar |

---

## 📦 Dependencias principales

```gradle
implementation 'androidx.recyclerview:recyclerview:1.3.2'
implementation 'androidx.cardview:cardview:1.0.0'
implementation 'com.google.android.material:material:1.11.0'
implementation 'com.github.bumptech.glide:glide:4.16.0'  // Carga de imágenes
```
