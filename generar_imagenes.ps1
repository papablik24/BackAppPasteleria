# Script PowerShell para generar imágenes placeholder para la aplicación de pastelería
# Este script crea 15 imágenes PNG con colores diferentes

Write-Host "Generando imagenes placeholder para los pastelitos..." -ForegroundColor Cyan

# Crear directorio si no existe
$imageDir = "src\main\resources\static\images"
if (-not (Test-Path $imageDir)) {
    New-Item -ItemType Directory -Path $imageDir -Force | Out-Null
    Write-Host "✅ Directorio creado: $imageDir" -ForegroundColor Green
}

# Colores para las imágenes (en formato RGB)
$colores = @(
    @{R=255; G=182; B=193; Nombre="Rosa Pastel"},      # pastel1.png - Torta de Chocolate
    @{R=255; G=228; B=196; Nombre="Durazno"},          # pastel2.png - Cheesecake
    @{R=221; G=160; B=221; Nombre="Ciruela"},          # pastel3.png - Torta Red Velvet
    @{R=175; G=238; B=238; Nombre="Turquesa Claro"},   # pastel4.png - Brownie
    @{R=255; G=255; B=224; Nombre="Amarillo Claro"},   # pastel5.png - Torta de Limón
    @{R=230; G=230; B=250; Nombre="Lavanda"},          # pastel6.png - Torta de Vainilla
    @{R=255; G=218; B=185; Nombre="Melocotón"},        # pastel7.png - Tiramisú
    @{R=240; G=255; B=240; Nombre="Verde Menta"},      # pastel8.png - Postre de Fresas
    @{R=255; G=240; B=245; Nombre="Rosa Lavanda"},     # pastel9.png - Muffin
    @{R=255; G=250; B=205; Nombre="Amarillo Limón"},   # pastel10.png - Cupcake
    @{R=255; G=239; B=213; Nombre="Papaya"},           # pastel11.png - Torta sin Azúcar
    @{R=250; G=235; B=215; Nombre="Beige"},            # pastel12.png - Alfajor
    @{R=245; G=245; B=220; Nombre="Beige Claro"},      # pastel13.png - Empanada Dulce
    @{R=255; G=228; B=225; Nombre="Rosa Claro"},       # pastel14.png - Torta sin Gluten
    @{R=240; G=248; B=255; Nombre="Azul Alice"}        # pastel15.png - Brownie Vegano
)

# Categorías de los productos
$categorias = @(
    "Tortas",
    "Postres", 
    "Tortas",
    "Postres",
    "Tortas",
    "Tortas",
    "Postres",
    "Postres",
    "Tradicional",
    "Especial",
    "Sin Azucar",
    "Tradicional",
    "Tradicional",
    "Sin Gluten",
    "Vegano"
)

# Función para crear imagen PNG usando .NET
function Create-PlaceholderImage {
    param(
        [int]$Width = 400,
        [int]$Height = 400,
        [int]$R,
        [int]$G,
        [int]$B,
        [string]$OutputPath,
        [string]$Text,
        [string]$Categoria
    )

    Add-Type -AssemblyName System.Drawing

    # Crear bitmap
    $bitmap = New-Object System.Drawing.Bitmap($Width, $Height)
    $graphics = [System.Drawing.Graphics]::FromImage($bitmap)
    
    # Fondo de color
    $backgroundColor = [System.Drawing.Color]::FromArgb($R, $G, $B)
    $brush = New-Object System.Drawing.SolidBrush($backgroundColor)
    $graphics.FillRectangle($brush, 0, 0, $Width, $Height)
    
    # Agregar borde
    $borderPen = New-Object System.Drawing.Pen([System.Drawing.Color]::White, 8)
    $graphics.DrawRectangle($borderPen, 4, 4, $Width - 8, $Height - 8)
    
    # Agregar texto
    $font = New-Object System.Drawing.Font("Arial", 24, [System.Drawing.FontStyle]::Bold)
    $fontSmall = New-Object System.Drawing.Font("Arial", 16, [System.Drawing.FontStyle]::Regular)
    $textBrush = New-Object System.Drawing.SolidBrush([System.Drawing.Color]::FromArgb(60, 60, 60))
    
    # Formato centrado
    $format = New-Object System.Drawing.StringFormat
    $format.Alignment = [System.Drawing.StringAlignment]::Center
    $format.LineAlignment = [System.Drawing.StringAlignment]::Center
    
    # Dibujar categoría arriba
    $rectCat = New-Object System.Drawing.RectangleF(0, 80, $Width, 40)
    $graphics.DrawString($Categoria, $fontSmall, $textBrush, $rectCat, $format)
    
    # Dibujar número en el centro
    $rect = New-Object System.Drawing.RectangleF(0, $Height / 2 - 30, $Width, 60)
    $graphics.DrawString($Text, $font, $textBrush, $rect, $format)
    
    # Dibujar "Placeholder" abajo
    $rectPlaceholder = New-Object System.Drawing.RectangleF(0, 280, $Width, 40)
    $graphics.DrawString("Placeholder", $fontSmall, $textBrush, $rectPlaceholder, $format)
    
    # Guardar imagen
    $bitmap.Save($OutputPath, [System.Drawing.Imaging.ImageFormat]::Png)
    
    # Limpiar recursos
    $graphics.Dispose()
    $bitmap.Dispose()
    $brush.Dispose()
    $borderPen.Dispose()
    $font.Dispose()
    $fontSmall.Dispose()
    $textBrush.Dispose()
}

# Generar las 15 imágenes
for ($i = 1; $i -le 15; $i++) {
    $colorIndex = $i - 1
    $fileName = "pastel$i.png"
    $filePath = Join-Path $imageDir $fileName
    
    $color = $colores[$colorIndex]
    $categoria = $categorias[$colorIndex]
    
    Write-Host "  Generando $fileName - $($color.Nombre) - $categoria" -ForegroundColor Yellow
    
    Create-PlaceholderImage `
        -Width 400 `
        -Height 400 `
        -R $color.R `
        -G $color.G `
        -B $color.B `
        -OutputPath $filePath `
        -Text "Pastel $i" `
        -Categoria $categoria
    
    Write-Host "    ✅ Creado: $filePath" -ForegroundColor Green
}

Write-Host ""
Write-Host "Completado! Se generaron 15 imagenes placeholder" -ForegroundColor Green
Write-Host "Ubicacion: $imageDir" -ForegroundColor Cyan
Write-Host ""
Write-Host "Nota: Estas son imagenes placeholder. Reemplazalas con imagenes reales de tus productos." -ForegroundColor Yellow
