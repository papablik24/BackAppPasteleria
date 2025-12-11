# Configuración de Imágenes

## Problema
Las imágenes no se muestran en la aplicación Android.

## Solución

### 1. Agregar imágenes al proyecto

Copia tus imágenes de productos a la carpeta:
```
src/main/resources/static/images/
```

Nombres de archivos requeridos (según la base de datos):
- pastel1.png
- pastel2.png
- pastel3.png
- pastel4.png
- pastel5.png
- pastel6.png
- pastel7.png
- pastel8.png
- pastel9.png
- pastel10.png
- pastel11.png
- pastel12.png
- pastel13.png
- pastel15.png
- cheesecake.png

### 2. URLs de las imágenes

El backend ahora devuelve URLs completas en el campo `imageUrl`:
```json
{
  "id": "PG001",
  "nombre": "Brownie",
  "precio": 4000.0,
  "image": "pastel10.png",
  "imageUrl": "http://localhost:8011/images/pastel10.png"
}
```

### 3. Configuración en Android

**Para el emulador:**
```kotlin
// En tu modelo o donde cargues las imágenes
val imageUrl = producto.imageUrl?.replace("localhost", "10.0.2.2")
```

**Para dispositivo físico:**
```kotlin
// Reemplaza localhost con tu IP local
val imageUrl = producto.imageUrl?.replace("localhost", "192.168.0.56")
```

### 4. Verificar que funciona

Después de iniciar el backend, prueba en el navegador:
```
http://localhost:8011/images/pastel1.png
```

Deberías ver la imagen.

### 5. Si no tienes las imágenes

Puedes usar imágenes de placeholder temporalmente:
```
https://via.placeholder.com/300x200.png?text=Pastel
```

O descargar imágenes gratuitas de:
- https://unsplash.com (busca "cake", "pastry", "dessert")
- https://pixabay.com
- https://pexels.com
