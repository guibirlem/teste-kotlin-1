package br.com.ulbra.products.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.ulbra.products.data.ProdutoRepository
import br.com.ulbra.products.data.local.AppDatabase
import br.com.ulbra.products.model.Product
import kotlinx.coroutines.launch

class ProductViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val database = AppDatabase.getDatabase(application)

    private val repository = ProdutoRepository(
        database.productDao()
    )

    val products: LiveData<List<Product>> = repository.products

    fun insertProduct(name: String, price: Double) {
        viewModelScope.launch {
            val product = Product(
                name = name,
                price = price
            )

            repository.insertProduct(product)
        }
    }

    fun deleteProduct(product: Product) {
        viewModelScope.launch {
            repository.deleteProductById(product.id)
        }
    }

    fun deleteAllProducts() {
        viewModelScope.launch {
            repository.deleteAllProducts()
        }
    }
}