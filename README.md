# AppMoviles — Distribuidora de Alimentos con Despacho a Domicilio

## Descripción del Proyecto

Aplicación móvil Android desarrollada para una empresa de distribución de alimentos, que permite a los clientes realizar compras en línea con cálculo automático del costo de despacho según las reglas del negocio. Incluye autenticación SSO con Google, registro de ubicación GPS al iniciar sesión, catálogo de productos, carrito de compras y monitoreo de temperatura del camión de reparto en tiempo real con sistema de alarma.

---

## Caso de Negocio

La distribuidora ofrece servicio de despacho a domicilio con las siguientes reglas:

| Total de Compra | Costo de Despacho |
|---|---|
| $50.000 o más | Gratis |
| $25.000 – $49.999 | $150 por kilómetro |
| Menos de $25.000 | $300 por kilómetro |

Adicionalmente, los productos que requieren cadena de frío (carnes y mariscos congelados) son monitoreados mediante la temperatura del camión de reparto. Si la temperatura supera el límite de -18°C, se emite una alarma automática en el dispositivo móvil.

---

## Decisión Técnica — Compatibilidad Android

El enunciado del proyecto menciona que el administrador utiliza **Android Lollipop (API 21)**, mientras que la mayoría de los clientes utilizan **Android Oreo (API 26)**.

**Se tomó la decisión de establecer la versión mínima en API 26 (Android Oreo)** por las siguientes razones técnicas:

- Android Lollipop (API 21) fue lanzado en 2014 y representa menos del 1% de los dispositivos activos actualmente según las estadísticas de distribución de Android.
- Las dependencias utilizadas en este proyecto, especialmente **Firebase Authentication**, **Google Sign-In** y **FusedLocationProvider**, tienen comportamientos inconsistentes y limitados en API 21, lo que generaría una experiencia degradada para el administrador.
- El canal de notificaciones utilizado para la alarma de temperatura fue introducido en **API 26 (Android Oreo)** como requisito obligatorio. Soportar API 21 requeriría una implementación alternativa que añade complejidad innecesaria al proyecto.
- El segmento principal de usuarios (clientes) utiliza Android Oreo o superior, por lo que fijar el mínimo en API 26 cubre correctamente al público objetivo de la aplicación.

> **Conclusión:** No incluir soporte para API 21 no es un error de implementación sino una decisión técnica justificada, orientada a garantizar estabilidad, compatibilidad con las dependencias modernas utilizadas y una mejor experiencia de usuario para el segmento mayoritario. En un proyecto real, esta decisión se tomaría en conjunto con el cliente, informándole que su dispositivo requiere actualización.

---

## Tecnologías Utilizadas

| Tecnología | Uso |
|---|---|
| Android Studio | Entorno de desarrollo |
| Kotlin | Lenguaje de programación |
| Firebase Authentication | Login con email/contraseña y Google SSO |
| Firebase Realtime Database | Almacenamiento de GPS, productos, pedidos y temperatura |
| Google Play Services | Geolocalización y autenticación Google |
| RecyclerView | Lista de productos del catálogo |
| NotificationManager | Alarma de temperatura en tiempo real |
| GitHub Projects | Gestión de tareas e historias de usuario |

---

## Compatibilidad

| Usuario | Versión Android | API Level | Soporte |
|---|---|---|---|
| Clientes | Android 8.0 Oreo | API 26 | ✅ Soportado |
| Administrador | Android 5.0 Lollipop | API 21 | ⚠️ Ver decisión técnica arriba |

---

## Funcionalidades Implementadas

- ✅ Login con correo y contraseña via Firebase Authentication
- ✅ Login con cuenta Google (SSO)
- ✅ Registro automático de posición GPS al iniciar sesión en Firebase Realtime Database
- ✅ Catálogo de productos cargado desde Firebase Realtime Database
- ✅ Carrito de compras con contador en tiempo real
- ✅ Cálculo automático del costo de despacho según reglas de negocio
- ✅ Confirmación y registro de pedidos en Firebase Realtime Database
- ✅ Monitoreo de temperatura del camión en tiempo real
- ✅ Alarma automática cuando la temperatura supera -18°C

---

## Arquitectura del Proyecto

AppMoviles/  
├── app/  
│   ├── src/main/  
│   │   ├── java/com/tuapp/appsmoviles/  
│   │   │   ├── AppMoviles.kt            # Application class, canal notificaciones  
│   │   │   ├── LoginActivity.kt         # Pantalla login email y Google SSO  
│   │   │   ├── MenuActivity.kt          # Menu principal  
│   │   │   ├── CatalogoActivity.kt      # Lista de productos desde Firebase  
│   │   │   ├── CarritoActivity.kt       # Carrito y calculo de despacho  
│   │   │   ├── TemperaturaActivity.kt   # Monitor temperatura en tiempo real  
│   │   │   ├── Producto.kt              # Modelo de datos producto  
│   │   │   ├── ProductoAdapter.kt       # Adapter RecyclerView catalogo   
│   │   │   └── utils/  
│   │   │       ├── DespachoCalculator.kt  # Logica calculo costo despacho  
│   │   │       └── GpsHelper.kt           # Captura y guardado GPS  
│   │   ├── res/   
│   │   │   ├── layout/  
│   │   │   │   ├── activity_login.xml  
│   │   │   │   ├── activity_menu.xml  
│   │   │   │   ├── activity_catalogo.xml  
│   │   │   │   ├── activity_carrito.xml  
│   │   │   │   ├── activity_temperatura.xml  
│   │   │   │   └── item_producto.xml  
│   │   │   └── values/  
│   │   │       ├── strings.xml  
│   │   │       └── themes.xml  
│   │   └── AndroidManifest.xml  
│   └── google-services.json  
├── README.md  
└── .gitignore  


---

## Estructura Firebase Realtime Database

```json
{
  "usuarios": {
    "{uid}": {
      "gps": {
        "latitud": -33.4489,
        "longitud": -70.6693,
        "timestamp": 1700000000000
      }
    }
  },
  "productos": {
    "p001": {
      "nombre": "Pechuga de Pollo 1kg",
      "precio": 4990,
      "categoria": "carnes",
      "requiere_frio": true
    }
  },
  "pedidos": {
    "{uid}": {
      "{pedidoId}": {
        "total_compra": 35000,
        "costo_despacho": 1200,
        "total_final": 36200,
        "regla_aplicada": "Compra entre $25.000 y $49.999 — Tarifa: $150/km",
        "fecha": 1700000000000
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

## Reglas de Seguridad Firebase

```json
{
  "rules": {
    "productos": {
      ".read": "auth != null",
      ".write": false
    },
    "usuarios": {
      "$uid": {
        ".read": "$uid === auth.uid",
        ".write": "$uid === auth.uid"
      }
    },
    "pedidos": {
      "$uid": {
        ".read": "$uid === auth.uid",
        ".write": "$uid === auth.uid"
      }
    },
    "temperatura": {
      ".read": "auth != null",
      ".write": false
    }
  }
}
```

---

## Instalación y Configuración

1. Clonar el repositorio
```bash
git clone https://github.com/santini84cl/AppMoviles
```
2. Abrir el proyecto en Android Studio
3. Agregar el archivo `google-services.json` en la carpeta `/app`
4. Sincronizar Gradle
5. Ejecutar en emulador o dispositivo físico con mínimo API 26

---

## Simulación de Datos en Tiempo Real

Como no se dispone de sensores físicos, la temperatura del camión se simula directamente desde Firebase Console:

1. Ir a Firebase Console → Realtime Database
2. Navegar a `temperatura → camion1 → valor`
3. Editar el valor manualmente
4. La app refleja el cambio en tiempo real
5. Si el valor supera **-18°C** se dispara la alarma automáticamente

---

## Gestión del Proyecto

Las historias de usuario, tareas y avances se gestionan en el [Project Board de GitHub](../../projects).

### Historias de Usuario

| ID | Historia | Estado |
|---|---|---|
| HU-01 | Login con email y contraseña | ✅ Completado |
| HU-02 | Login con Google SSO | ✅ Completado |
| HU-03 | Registro GPS al iniciar sesión | ✅ Completado |
| HU-04 | Catálogo de productos | ✅ Completado |
| HU-05 | Cálculo automático de despacho | ✅ Completado |
| HU-06 | Confirmación y registro de pedido | ✅ Completado |
| HU-07 | Monitor de temperatura con alarma | ✅ Completado |
| HU-08 | Documentación en GitHub | ✅ Completado |

### Branches utilizados

main  
├── feature/login  
├── feature/gps  
├── feature/catalogo  
├── feature/despacho  
└── feature/temperatura  

---

## Capturas de Pantalla

| App en menu | Pantalla principal | Login admin user/pass | Logueado con admin user/pass |
| :---: | :---: | :---: | :---: |
| ![Alt1](https://github.com/user-attachments/assets/3d8dd1d5-85d6-448f-b791-f1daaebb44cf) | ![Alt2](https://github.com/user-attachments/assets/e83af5e3-778c-485a-9a91-573bb600b520) | ![Alt3](https://github.com/user-attachments/assets/4fc7a922-3532-4468-818b-796432cec9c6) | ![Alt3](https://github.com/user-attachments/assets/e60367b0-8279-4f20-acec-cd4e6af81de4) |  
| Logueado con GMAIL | Monitoreo de T° | Cambio de T° | Notificación cambio de T° |
| ![Alt1](https://github.com/user-attachments/assets/68e91a12-fe4d-426f-b31e-6b9bdda481c1) | ![Alt2](https://github.com/user-attachments/assets/021c67cf-51b3-44cd-a837-82c6c8eb833a) | ![Alt3](https://github.com/user-attachments/assets/4bf7c5c2-162a-40e1-ab00-10144a501a57) | ![Alt3](https://github.com/user-attachments/assets/aedbc1ca-744d-4ab8-8e85-36942722e6b4) |  
| Catalogo de productos | Resumen con pago | Resumen con despacho gratis|
| ![Alt1](https://github.com/user-attachments/assets/5db4a755-9769-448f-9ec2-98871aef15f3) | ![Alt2](https://github.com/user-attachments/assets/9ceaffe4-93b8-41b7-8750-7ffeaab0d074) | ![Alt2](https://github.com/user-attachments/assets/e8263bbc-237e-42d8-8f4a-e1aa4798df7e) |    





---

## Equipo de Desarrollo

| Integrante | Rol |
|---|---|
| Cristian Santos | Desarrollador principal |
| Luciano Quezada | Desarrollador principal |

---

## Licencia

Proyecto educativo realizado por estudiantes de cuarto semestre de la carrera de programacion y analisis de sistemas AIEP 2026
