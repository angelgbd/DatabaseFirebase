# AuthFirebase - Angel Beltran

App Android nativa (Kotlin + Jetpack Compose) con autenticación Firebase por email/contraseña.

**Autor:** Angel Beltran  
**Package:** `com.angelbeltran.authfirebase`

## Requisitos

- Android Studio (Ladybug o superior)
- JDK 17
- Android SDK 34
- Proyecto Firebase propio

## Configuración de Firebase

1. Entra a [Firebase Console](https://console.firebase.google.com) y abre tu proyecto.
2. Agrega una app Android con el package:
   ```
   com.angelbeltran.authfirebase
   ```
3. Descarga `google-services.json` y colócalo en:
   ```
   app/google-services.json
   ```
4. En **Authentication → Sign-in method**, activa **Email/Password**.
5. Crea **Firestore Database** y agrega la colección `artists` con documentos de ejemplo:
   ```json
   {
     "name": "Artista Demo",
     "description": "Descripción del artista",
     "image": "https://picsum.photos/200"
   }
   ```
6. Crea **Realtime Database** con el nodo `player`:
   ```json
   {
     "artist": {
       "name": "Artista Demo",
       "image": "https://picsum.photos/200"
     },
     "play": false
   }
   ```
7. En **Remote Config**, crea el parámetro `min_version` con valor `1.0.0`.
8. Configura reglas de seguridad (desarrollo):

   **Firestore:**
   ```
   rules_version = '2';
   service cloud.firestore {
     match /databases/{database}/documents {
       match /{document=**} {
         allow read, write: if request.auth != null;
       }
     }
   }
   ```

   **Realtime Database:**
   ```json
   {
     "rules": {
       ".read": "auth != null",
       ".write": "auth != null"
     }
   }
   ```

## Ejecutar el proyecto

1. Abre la carpeta raíz del proyecto en Android Studio (no solo la carpeta `app/`).
2. Verifica que `local.properties` tenga la ruta correcta de tu Android SDK.
3. Sincroniza Gradle.
4. Ejecuta en emulador o dispositivo (API 24+).

Compilar desde terminal:

```bash
./gradlew assembleDebug
```

## Flujo de la app

1. Pantalla inicial → Sign up o Log in
2. Registro/login con email y contraseña (Firebase Auth)
3. Home con artistas desde Firestore y reproductor desde Realtime Database

## Notas

- Los botones de Google y Facebook son solo decorativos; no tienen implementación.
- No subas `google-services.json` a repositorios públicos (contiene claves de API).
- Basado en el curso de Firebase de AristiDevs, personalizado por Angel Beltran.
