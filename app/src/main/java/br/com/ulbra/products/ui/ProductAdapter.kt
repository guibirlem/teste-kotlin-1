package br.com.ulbra.products.ui

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import br.com.ulbra.products.R
import br.com.ulbra.products.model.Product

class ProductAdapter(
    private val onDeleteClick: (Product) -> Unit,
) : ListAdapter<Product, ProductAdapter.ProductViewHolder>(ProductDiffCallback()) {

    class ProductViewHolder(
        itemView: View,
        private val onDeleteClick: (Product) -> Unit
    ) : RecyclerView.ViewHolder(itemView) {

        private val textProductName: TextView =
            itemView.findViewById(R.id.textProductName)

        private val textProductPrice: TextView =
            itemView.findViewById(R.id.textProductPrice)

        private val buttonDeleteProduct: Button =
            itemView.findViewById(R.id.buttonDeleteProduct)

        fun bind(product: Product) {
            textProductName.text = product.name
            textProductPrice.text = "R$ %.2f".format(product.price)

            buttonDeleteProduct.setOnClickListener {
                onDeleteClick(product)
            }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ProductViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.product_item, parent, false)

        return ProductViewHolder(view, onDeleteClick)
    }

    override fun onBindViewHolder(
        holder: ProductViewHolder,
        position: Int
    ) {
        holder.bind(getItem(position))
    }
}

class ProductDiffCallback : DiffUtil.ItemCallback<Product>() {

    override fun areItemsTheSame(
        oldItem: Product,
        newItem: Product
    ): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(
        oldItem: Product,
        newItem: Product
    ): Boolean {
        return oldItem == newItem
    }
}