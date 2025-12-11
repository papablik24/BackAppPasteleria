@echo off
echo Creando imagenes de placeholder...

cd src\main\resources\static\images

:: Usar PowerShell para descargar placeholders
powershell -Command "& {Invoke-WebRequest -Uri 'https://via.placeholder.com/400x300.png?text=Torta+Chocolate' -OutFile 'pastel1.png'}"
powershell -Command "& {Invoke-WebRequest -Uri 'https://via.placeholder.com/400x300.png?text=Torta+Frutas' -OutFile 'pastel2.png'}"
powershell -Command "& {Invoke-WebRequest -Uri 'https://via.placeholder.com/400x300.png?text=Torta+Vainilla' -OutFile 'pastel3.png'}"
powershell -Command "& {Invoke-WebRequest -Uri 'https://via.placeholder.com/400x300.png?text=Torta+Manjar' -OutFile 'pastel4.png'}"
powershell -Command "& {Invoke-WebRequest -Uri 'https://via.placeholder.com/400x300.png?text=Mousse' -OutFile 'pastel5.png'}"
powershell -Command "& {Invoke-WebRequest -Uri 'https://via.placeholder.com/400x300.png?text=Tiramisu' -OutFile 'pastel6.png'}"
powershell -Command "& {Invoke-WebRequest -Uri 'https://via.placeholder.com/400x300.png?text=Torta+Naranja' -OutFile 'pastel7.png'}"
powershell -Command "& {Invoke-WebRequest -Uri 'https://via.placeholder.com/400x300.png?text=Empanada' -OutFile 'pastel8.png'}"
powershell -Command "& {Invoke-WebRequest -Uri 'https://via.placeholder.com/400x300.png?text=Tarta+Santiago' -OutFile 'pastel9.png'}"
powershell -Command "& {Invoke-WebRequest -Uri 'https://via.placeholder.com/400x300.png?text=Brownie' -OutFile 'pastel10.png'}"
powershell -Command "& {Invoke-WebRequest -Uri 'https://via.placeholder.com/400x300.png?text=Pan' -OutFile 'pastel11.png'}"
powershell -Command "& {Invoke-WebRequest -Uri 'https://via.placeholder.com/400x300.png?text=Torta+Vegana' -OutFile 'pastel12.png'}"
powershell -Command "& {Invoke-WebRequest -Uri 'https://via.placeholder.com/400x300.png?text=Galletas' -OutFile 'pastel13.png'}"
powershell -Command "& {Invoke-WebRequest -Uri 'https://via.placeholder.com/400x300.png?text=Torta+Boda' -OutFile 'pastel15.png'}"
powershell -Command "& {Invoke-WebRequest -Uri 'https://via.placeholder.com/400x300.png?text=Cheesecake' -OutFile 'cheesecake.png'}"

echo Imagenes creadas exitosamente!
pause
