package br.com.ulbra.products

import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import br.com.ulbra.products.model.Product
import br.com.ulbra.products.ui.ProductAdapter
import br.com.ulbra.products.ui.viewmodel.ProductViewModel

class MainActivity : AppCompatActivity() {

    private val viewModel: ProductViewModel by viewModels()
    private lateinit var adapter: ProductAdapter

    @RequiresApi(Build.VERSION_CODES.VANILLA_ICE_CREAM)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        adapter = ProductAdapter { product ->
            viewModel.deleteProduct(product)
        }

        val btn = findViewById<Button>(R.id.buttonAddProduct)
        val editPrice = findViewById<EditText>(R.id.editProductPrice)
        val editName = findViewById<EditText>(R.id.editProductName)

        btn.setOnClickListener {

            val price = editPrice.text.toString().toDouble()
            val name = editName.text.toString()

            viewModel.insertProduct(
                price = price,
                name = name
            )
        }

        setupRecyclerView()
        initViewModel()
    }

    private fun setupRecyclerView() {
        val recycler = findViewById<RecyclerView>(R.id.recycler)

        recycler.adapter = adapter
    }

    private fun initViewModel() {
        viewModel.products.observe(this) { products ->
            adapter.submitList(products)
        }
    }
}