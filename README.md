# Taller de aplicaciones moviles AIEP — Distribuidora de Alimentos con Despacho a Domicilio

## Descripción del Proyecto

Aplicación móvil Android desarrollada para una empresa de distribución de alimentos, que permite a los clientes realizar compras en línea con cálculo automático del costo de despacho según las reglas del negocio. Incluye autenticación SSO con Google, registro de ubicación GPS y monitoreo de temperatura del camión de reparto en tiempo real.

---

## Reglas de Negocio — Costo de Despacho

| Total de Compra | Costo de Despacho |
|---|---|
| $50.000 o más | Gratis |
| $25.000 – $49.999 | $150 por kilómetro |
| Menos de $25.000 | $300 por kilómetro |

---

## Tecnologías Utilizadas

- **Android Studio** — Entorno de desarrollo
- **Kotlin** — Lenguaje de programación
- **Firebase Authentication** — Login con email/contraseña y Google SSO
- **Firebase Realtime Database** — Almacenamiento de pedidos, GPS y temperatura
- **Google Play Services** — Geolocalización y autenticación Google
- **GitHub Projects** — Gestión de tareas e historias de usuario

---

## Compatibilidad

| Usuario | Versión Android | API Level |
|---|---|---|
| Administrador | Android 5.0 Lollipop | API 21 |
| Clientes | Android 8.0 Oreo | API 26 |

---

## Funcionalidades

- Login con correo/contraseña y Google (SSO)
- Registro automático de posición GPS al iniciar sesión
- Catálogo de productos de la distribuidora
- Carrito de compras con cálculo automático de despacho
- Confirmación y registro de pedidos en Firebase
- Monitoreo de temperatura del camión en tiempo real
- Alarma en caso de quiebre de cadena de frío (límite: -18°C)

---

## Arquitectura del Proyecto

```
appsmoviles/
├── app/
│   ├── src/main/
│   │   ├── java/com/tuapp/appsmoviles/
│   │   │   ├── LoginActivity.kt
│   │   │   ├── MenuActivity.kt
│   │   │   ├── CatalogoActivity.kt
│   │   │   ├── CarritoActivity.kt
│   │   │   ├── TemperaturaActivity.kt
│   │   │   └── utils/
│   │   │       └── DespachoCalculator.kt
│   │   └── res/layout/
│   └── google-services.json
├── README.md
└── .gitignore
```

---

## Estructura en Firebase Realtime Database

```json
{
  "usuarios": {
    "{uid}": {
      "email": "cliente@gmail.com",
      "gps": {
        "latitud": -33.4489,
        "longitud": -70.6693,
        "timestamp": 1700000000000
      }
    }
  },
  "pedidos": {
    "{uid}": {
      "{pedidoId}": {
        "productos": [...],
        "total": 35000,
        "distancia_km": 8,
        "costo_despacho": 1200,
        "fecha": "2024-01-15"
      }
    }
  },
  "temperatura": {
    "camion1": {
      "valor": -20,
      "timestamp": 1700000000000
    }
  }
}
```

---

## Instalación y Configuración

1. Clonar el repositorio
```bash
git clone https://github.com/tuusuario/appsmoviles.git
```
2. Abrir el proyecto en Android Studio
3. Agregar el archivo `google-services.json` en la carpeta `/app` (obtenido desde Firebase Console)
4. Sincronizar Gradle
5. Ejecutar en emulador o dispositivo físico (mínimo API 21)

---

## Gestión del Proyecto

Las historias de usuario, tareas y avances se gestionan en el [Project Board de GitHub] https://github.com/users/santini84cl/projects/3

Cada funcionalidad se desarrolla en su propio branch siguiendo la convención:
- `feature/login`
- `feature/gps`
- `feature/catalogo`
- `feature/despacho`
- `feature/temperatura`

---

## Capturas de Pantalla

*Se agregarán al completar cada módulo.*

---

## Equipo de Desarrollo

| Integrantes | Rol |
|---|---|
| Cristian Santos | Desarrollador principal |
| Luciano Quezada | Desarrollador principal |
---

## Licencia

Proyecto educativo realizado por estudiantes de cuarto semestre de la carrera de programacion y analisis de sistemas AIEP 2026
