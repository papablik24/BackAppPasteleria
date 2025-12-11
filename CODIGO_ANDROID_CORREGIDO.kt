// CÓDIGO ANDROID CORREGIDO
// ProductoCard.kt o donde uses AsyncImage

// Opción 1: Modificar en el componente ProductoCard
@Composable
fun ProductoCard(
    producto: Producto,
    onAddToCarrito: (Producto) -> Unit,
    modifier: Modifier = Modifier
) {
    // Convertir localhost a 10.0.2.2 para el emulador Android
    val imageUrlEmulador = producto.imageUrl?.replace("localhost", "10.0.2.2")
    
    Card(
        modifier = modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column {
            // Imagen del producto
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(imageUrlEmulador)
                    .crossfade(true)
                    .placeholder(R.drawable.ic_placeholder) // opcional
                    .error(R.drawable.ic_error) // opcional
                    .build(),
                contentDescription = producto.nombre,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            )
            
            // Resto del contenido de la card...
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = producto.nombre,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                
                Text(
                    text = producto.descripcion ?: "",
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        if (producto.precioOferta != null && producto.precioOferta > 0) {
                            Text(
                                text = "$${"%.2f".format(producto.precio)}",
                                style = MaterialTheme.typography.bodySmall,
                                textDecoration = TextDecoration.LineThrough,
                                color = Color.Gray
                            )
                            Text(
                                text = "$${"%.2f".format(producto.precioOferta)}",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        } else {
                            Text(
                                text = "$${"%.2f".format(producto.precio)}",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    
                    Button(onClick = { onAddToCarrito(producto) }) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Agregar al carrito"
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Agregar")
                    }
                }
            }
        }
    }
}

// ====================================================================
// Opción 2: Crear una función de utilidad global
// ====================================================================

// En un archivo Utils.kt o Constants.kt
object AppConstants {
    const val BASE_URL = "http://10.0.2.2:8011"
    
    fun convertImageUrlForEmulator(url: String?): String {
        return url?.replace("localhost", "10.0.2.2") ?: ""
    }
}

// Uso en cualquier composable:
@Composable
fun ProductoCard(producto: Producto) {
    AsyncImage(
        model = AppConstants.convertImageUrlForEmulator(producto.imageUrl),
        contentDescription = producto.nombre
    )
}

// ====================================================================
// Opción 3: Modificar en el ViewModel (RECOMENDADO)
// ====================================================================

// En tu ProductoViewModel.kt
class ProductoViewModel : ViewModel() {
    private val _productos = MutableStateFlow<List<Producto>>(emptyList())
    val productos: StateFlow<List<Producto>> = _productos
    
    fun cargarProductos() {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.getProductos()
                // Transformar las URLs para el emulador
                val productosConUrlsCorregidas = response.map { producto ->
                    producto.copy(
                        imageUrl = producto.imageUrl?.replace("localhost", "10.0.2.2")
                    )
                }
                _productos.value = productosConUrlsCorregidas
            } catch (e: Exception) {
                // Manejar error
                Log.e("ProductoViewModel", "Error cargando productos", e)
            }
        }
    }
}

// En tu composable:
@Composable
fun ProductoCard(producto: Producto) {
    AsyncImage(
        model = producto.imageUrl, // Ya viene con 10.0.2.2
        contentDescription = producto.nombre
    )
}

// ====================================================================
// IMPORTANTE: Dependencias necesarias en build.gradle
// ====================================================================

dependencies {
    // Coil para carga de imágenes
    implementation("io.coil-kt:coil-compose:2.4.0")
    
    // Retrofit para API
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    
    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
}

// ====================================================================
// ProductosScreen.kt COMPLETO CORREGIDO
// ====================================================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductosScreen(
    navController: NavHostController,
    productosViewModel: ProductosViewModel = viewModel(),
    carritoViewModel: CarritoViewModel = viewModel(),
    usuarioId: Long = 1L // ✅ Usuario por defecto para testing
) {
    val productos by productosViewModel.productos.collectAsState()
    val carrito by carritoViewModel.carrito.collectAsState()
    val isLoading by productosViewModel.isLoading.collectAsState()
    val error by productosViewModel.error.collectAsState()
    
    val categoriaSeleccionada = remember { mutableStateOf("Todos") }
    val categorias = listOf("Todos", "Tortas", "Postres", "Sin Azúcar", "Tradicional", "Sin Gluten", "Vegano", "Especial")
    
    // ✅ Cargar productos y carrito al iniciar
    LaunchedEffect(Unit) {
        productosViewModel.cargarProductos()
        if (usuarioId > 0) {
            carritoViewModel.cargarCarrito(usuarioId)
        }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Productos") },
                actions = {
                    // Badge del carrito
                    IconButton(onClick = { navController.navigate("carrito") }) {
                        BadgedBox(
                            badge = {
                                if (carrito.itemsCarrito.isNotEmpty()) {
                                    Badge { Text(carrito.itemsCarrito.size.toString()) }
                                }
                            }
                        ) {
                            Icon(Icons.Default.ShoppingCart, "Carrito")
                        }
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Filtros de categoría
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(categorias) { categoria ->
                    FilterChip(
                        selected = categoriaSeleccionada.value == categoria,
                        onClick = { categoriaSeleccionada.value = categoria },
                        label = { Text(categoria) }
                    )
                }
            }
            
            // Contenido principal
            when {
                isLoading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            CircularProgressIndicator()
                            Spacer(modifier = Modifier.height(16.dp))
                            Text("Cargando productos...")
                        }
                    }
                }
                
                error != null -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Warning,
                                contentDescription = "Error",
                                tint = Color.Red,
                                modifier = Modifier.size(48.dp)
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = "Error al cargar productos",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = error ?: "Error desconocido",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.Gray,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Button(onClick = { productosViewModel.cargarProductos() }) {
                                Text("Reintentar")
                            }
                        }
                    }
                }
                
                else -> {
                    val productosFiltrados = if (categoriaSeleccionada.value == "Todos") {
                        productos
                    } else {
                        productos.filter { it.categoria == categoriaSeleccionada.value }
                    }
                    
                    if (productosFiltrados.isEmpty()) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("No hay productos en esta categoría")
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            items(productosFiltrados) { producto ->
                                ProductoCard(
                                    producto = producto,
                                    onAddToCarrito = { prod ->
                                        // ✅ Validar usuarioId antes de agregar
                                        if (usuarioId > 0) {
                                            carritoViewModel.agregarProducto(usuarioId, prod.id, 1)
                                        } else {
                                            // Mostrar mensaje de error o navegar a login
                                            Log.e("ProductosScreen", "Usuario no válido")
                                        }
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
