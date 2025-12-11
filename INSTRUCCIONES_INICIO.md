# 🚀 Pasos para iniciar tu aplicación completa

## ⚠️ IMPORTANTE: Sigue estos pasos EN ORDEN

### 📊 Paso 1: Configurar la Base de Datos

1. **Abre MySQL Workbench**
2. **Conéctate a tu servidor MySQL** (localhost, usuario root)
3. **Abre el archivo**: `setup_database.sql`
4. **Ejecuta TODO el script** (Ctrl+Shift+Enter)
5. **Verifica que se ejecutó sin errores**

✅ Esto creará:
- Tablas: `usuarios`, `pastelitos`, `carrito`, `item_carrito`
- 2 usuarios de prueba
- 15 productos con datos completos

---

### 🖼️ Paso 2: Crear imágenes placeholder (OPCIONAL)

Si no tienes imágenes reales, ejecuta:

```cmd
.\crear_imagenes_placeholder.bat
```

Esto descargará 15 imágenes placeholder en `src/main/resources/static/images/`

**O** copia tus propias imágenes PNG a esa carpeta con estos nombres:
- pastel1.png hasta pastel13.png
- pastel15.png
- cheesecake.png

---

### 🏃 Paso 3: Iniciar el Backend

En PowerShell, ejecuta:

```powershell
.\mvnw.cmd spring-boot:run
```

✅ **Espera a ver este mensaje:**
```
Tomcat started on port 8011 (http)
Started AppPasteleriaApplication in X.XXX seconds
```

🔍 **Verifica que funciona:**
Abre en tu navegador: http://localhost:8011/api/pastelitos

Deberías ver un JSON con 15 productos.

---

### 📱 Paso 4: Configurar Android

#### 4.1. Actualiza tu modelo `Pastelitos.kt`:

```kotlin
package com.example.appevalaucion.model

import com.google.gson.annotations.SerializedName

data class Pastelitos(
    val id: String,
    val categoria: String?,
    val nombre: String,
    val descripcion: String?,
    val precio: Double,
    @SerializedName("precioOferta")
    val precioOferta: Double? = null,
    val image: String? = null,
    @SerializedName("imageUrl")
    val imageUrl: String? = null
) {
    fun getImageUrlForDevice(): String {
        val baseUrl = imageUrl ?: "http://localhost:8011/images/${image ?: "placeholder.png"}"
        return baseUrl.replace("localhost", "10.0.2.2")
    }
}
```

#### 4.2. Actualiza `ProductoCard` en `Productos.kt`:

Reemplaza la parte donde cargas la imagen:

```kotlin
import coil.compose.AsyncImage
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource

// Dentro de ProductoCard:
AsyncImage(
    model = producto.getImageUrlForDevice(),
    contentDescription = producto.nombre,
    modifier = Modifier
        .fillMaxWidth()
        .height(200.dp),
    contentScale = ContentScale.Crop,
    placeholder = painterResource(id = R.drawable.ic_launcher_foreground),
    error = painterResource(id = R.drawable.ic_launcher_foreground)
)
```

#### 4.3. Verifica `build.gradle.kts`:

```kotlin
dependencies {
    implementation("io.coil-kt:coil-compose:2.5.0")
    // ... resto de dependencias
}
```

#### 4.4. ELIMINA la lista hardcodeada

Borra o comenta `val listitaProductos` de tu código. Ahora los datos vienen del backend.

---

### ✅ Paso 5: Probar la aplicación

1. **Backend corriendo** en puerto 8011 ✓
2. **Ejecuta tu app Android**
3. **Navega a la pantalla de productos**
4. **Deberías ver:**
   - 15 productos con imágenes
   - Precios correctos
   - Ofertas tachadas en rojo
   - Imágenes cargando desde el servidor

---

## 🐛 Solución de problemas

### ❌ Error: "Connection refused" o "SocketTimeoutException"
**Solución:** El backend no está corriendo. Verifica paso 3.

### ❌ Error: "NullPointerException: name is null"
**Solución:** Todavía estás usando recursos drawable. Actualiza a AsyncImage (paso 4.2).

### ❌ Las imágenes no se ven (muestra placeholder)
**Solución:** 
1. Verifica que las imágenes existen en `src/main/resources/static/images/`
2. Reinicia el backend
3. Prueba en navegador: http://localhost:8011/images/pastel1.png

### ❌ Backend no inicia - "Table already exists"
**Solución:** Ejecuta el script SQL completo desde MySQL Workbench (paso 1).

---

## 🎯 Usuarios de prueba

Una vez que todo funcione, puedes hacer login con:

```
Email: test@pasteleria.com
Contraseña: 123456
```

O crear un nuevo usuario desde tu pantalla de registro.

---

## 📞 Siguiente paso

¿En qué paso estás? Dime y te ayudo específicamente con ese paso.
