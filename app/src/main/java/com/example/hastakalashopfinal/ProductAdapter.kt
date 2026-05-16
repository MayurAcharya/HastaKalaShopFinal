package com.example.hastakalashopfinal

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ProductAdapter(
    private val products: List<Product>
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    class ProductViewHolder(view: View)
        : RecyclerView.ViewHolder(view) {

        val tvName =
            view.findViewById<TextView>(R.id.tvName)

        val tvColor =
            view.findViewById<TextView>(R.id.tvColor)

        val tvQuantity =
            view.findViewById<TextView>(R.id.tvQuantity)

        val tvPrice =
            view.findViewById<TextView>(R.id.tvPrice)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ProductViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(
                R.layout.item_product,
                parent,
                false
            )

        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ProductViewHolder,
        position: Int
    ) {

        val product = products[position]

        holder.tvName.text =
            product.productName

        holder.tvColor.text =
            "Color: ${product.color}"

        holder.tvQuantity.text =
            "Stock: ${product.quantity}"

        holder.tvPrice.text =
            "Price: ₹${product.price}"
    }

    override fun getItemCount(): Int {

        return products.size
    }
}