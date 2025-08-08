
# Vehículo Terrestre Inteligente – Backend (Versión Beta)

Este proyecto corresponde al backend desarrollado en **Java + Spring Boot** para un vehículo terrestre inteligente con capacidad de navegación autónoma mediante GPS y control remoto por interfaz web. Esta versión permite recibir datos del GPS desde un módulo físico (por ejemplo, ESP32), almacenarlos, procesarlos y exponerlos a través de una API REST para su visualización y control desde el frontend.

---

## 🧠 Características principales

- Recepción de datos de ubicación GPS (latitud, longitud, altitud, velocidad).
- Promediado de datos en tiempo real para reducción de ruido.
- Almacenamiento persistente en base de datos H2 o compatible.
- Exposición de endpoints REST para consumo desde interfaz web o móvil.
- Registro de timestamp automático de cada dato recibido.
- Preparado para integración con sensores (ej. detección de obstáculos).

---

## ⚙️ Requisitos

- Java 17 o superior  
- Maven 3.8+  
- IDE como IntelliJ, Eclipse o VS Code  
- Conexión a ESP32 o hardware que envíe datos vía HTTP POST  
- (Opcional) Base de datos H2 embebida o externa  

---

## 🚀 Ejecución local

1. Clona el repositorio:

```bash
git clone https://github.com/tu-usuario/vehiculo-guia-backend.git
cd vehiculo-guia-backend
```

2. Ejecuta el proyecto con:

```bash
./mvnw spring-boot:run
```

El backend se iniciará por defecto en:

```
http://localhost:8080
```

---

## 🔌 Conexión con hardware (ESP32)

El ESP32 debe enviar los datos por `POST` a:

```
http://<IP_DEL_SERVIDOR>:8080/api/gps/guardar
```

Se recomienda enviar datos cada 1 segundo o a intervalos configurables.

El backend **promedia los últimos 5 valores** antes de guardarlos en la base de datos.

---

## 📍 Notas

Esta es una **versión beta**. Puede contener errores o funciones en desarrollo.

🔧 Se planea añadir:

- Autenticación
- Control de rutas
- Mejoras en el modelo de sensores

Compatible con frontend en **HTML/CSS/JS**, usando **Leaflet** para visualización de rutas.

---

## 📬 Contacto

Desarrollado como parte del proyecto de reclutamiento de **AeroDesign UNAM**.  
**Por:** Evelin Alexia Mondragón Beltrán
