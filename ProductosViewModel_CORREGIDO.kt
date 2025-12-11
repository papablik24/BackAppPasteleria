package com.example.appevalaucion.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.appevalaucion.model.Pastelitos
import com.example.appevalaucion.repository.PastelitosRepository
import com.example.appevalaucion.network.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProductosViewModel : ViewModel() {
    private val repository = PastelitosRepository()

    // ✅ StateFlow para la lista de pastelitos
    private val _pastelitos = MutableStateFlow<List<Pastelitos>>(emptyList())
    val pastelitos: StateFlow<List<Pastelitos>> = _pastelitos.asStateFlow()

    // ✅ StateFlow para estado de carga
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    // ✅ StateFlow para errores
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    // ✅ Método principal para recuperar pastelitos desde la API
    fun recuperarPastelitos() {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _error.value = null
                
                // Llamar a la API usando RetrofitClient
                val response = RetrofitClient.apiService.getPastelitos()
                
                // ✅ Transformar las URLs para el emulador Android
                val pastelitosConUrlsCorregidas = response.map { pastelito ->
                    pastelito.copy(
                        imageUrl = pastelito.imageUrl?.replace("localhost", "10.0.2.2")
                    )
                }
                
                // Actualizar el estado
                _pastelitos.value = pastelitosConUrlsCorregidas
                _isLoading.value = false
                
                Log.d("ProductosViewModel", "Pastelitos cargados: ${pastelitosConUrlsCorregidas.size}")
            } catch (e: Exception) {
                // Manejar error
                _error.value = "Error al cargar productos: ${e.message}"
                _isLoading.value = false
                Log.e("ProductosViewModel", "Error cargando productos", e)
            }
        }
    }

    // ✅ Alias del método para compatibilidad
    fun cargarPastelito() {
        recuperarPastelitos()
    }

    // ✅ Crear un nuevo pastelito
    fun crearPastelito(pastelito: Pastelitos, onDone: (Boolean) -> Unit = {}) {
        viewModelScope.launch {
            try {
                val success = repository.grabarPastelito(pastelito)
                onDone(success)
                if (success) {
                    Log.d("ProductosViewModel", "Pastelito creado exitosamente")
                    recuperarPastelitos() // Recargar la lista
                }
            } catch (e: Exception) {
                Log.e("ProductosViewModel", "Error creando pastelito", e)
                onDone(false)
            }
        }
    }

    // ✅ Eliminar un pastelito
    fun borrarPastelito(id: String, onDone: (Boolean) -> Unit = {}) {
        viewModelScope.launch {
            try {
                val success = repository.eliminarPastelito(id)
                onDone(success)
                if (success) {
                    Log.d("ProductosViewModel", "Pastelito eliminado exitosamente")
                    recuperarPastelitos() // Recargar la lista
                }
            } catch (e: Exception) {
                Log.e("ProductosViewModel", "Error eliminando pastelito", e)
                onDone(false)
            }
        }
    }

    // ✅ Actualizar un pastelito
    fun actualizarPastelito(pastelito: Pastelitos, onDone: (Boolean) -> Unit = {}) {
        viewModelScope.launch {
            try {
                val updated = repository.updatePastelito(pastelito)
                val success = updated != null
                onDone(success)
                if (success) {
                    Log.d("ProductosViewModel", "Pastelito actualizado exitosamente")
                    recuperarPastelitos() // Recargar la lista
                }
            } catch (e: Exception) {
                Log.e("ProductosViewModel", "Error actualizando pastelito", e)
                onDone(false)
            }
        }
    }
}
