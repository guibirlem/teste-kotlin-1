package br.com.ulbra.products.data

import androidx.lifecycle.LiveData
import br.com.ulbra.products.data.local.ProductDao
import br.com.ulbra.products.model.Product

class ProdutoRepository(
    private val productDao: ProductDao
) {

    val products: LiveData<List<Product>> = productDao.getProducts()

    suspend fun insertProduct(product: Product) {
        productDao.insertProduct(product)
    }

    suspend fun deleteProductById(id: Int) {
        productDao.deleteProductById(id)
    }

    suspend fun deleteAllProducts() {
        productDao.deleteAllProducts()
    }
}