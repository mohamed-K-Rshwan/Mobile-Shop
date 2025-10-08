package com.example.mobileshop

import Product
import com.google.firebase.firestore.FirebaseFirestore

class FirebaseHelper {
    private val db = FirebaseFirestore.getInstance()

    // Products
    fun addProduct(p: Product, done: (Boolean) -> Unit) {
        db.collection("products").add(mapOf(
            "name" to p.name, "desc" to p.desc, "price" to p.price,
            "rate" to p.rate, "location" to p.location, "categoryId" to p.categoryId
        )).addOnSuccessListener { done(true) }.addOnFailureListener { done(false) }
    }

    fun getProducts(result: (List<Product>) -> Unit) {
        db.collection("products").get()
            .addOnSuccessListener { docs ->
                result(docs.map { d -> Product(d.id, d.getString("name")?:"",
                    d.getString("desc")?:"", d.getDouble("price")?:0.0,
                    d.getDouble("rate")?.toFloat()?:0f, d.getString("location")?:"",
                    d.getString("categoryId")?:"") })
            }.addOnFailureListener { result(emptyList()) }
    }

    fun getProductsByCategory(catId: String, result: (List<Product>) -> Unit) {
        db.collection("products").whereEqualTo("categoryId", catId).get()
            .addOnSuccessListener { docs ->
                result(docs.map { d -> Product(d.id, d.getString("name")?:"",
                    d.getString("desc")?:"", d.getDouble("price")?:0.0,
                    d.getDouble("rate")?.toFloat()?:0f, d.getString("location")?:"",
                    d.getString("categoryId")?:"") })
            }.addOnFailureListener { result(emptyList()) }
    }

    fun updateProduct(id: String, p: Product, done: (Boolean) -> Unit) {
        db.collection("products").document(id).update(mapOf(
            "name" to p.name, "desc" to p.desc, "price" to p.price,
            "rate" to p.rate, "location" to p.location, "categoryId" to p.categoryId
        ) as Map<String, Any>).addOnSuccessListener { done(true) }.addOnFailureListener { done(false) }
    }

    fun deleteProduct(id: String, done: (Boolean) -> Unit) {
        db.collection("products").document(id).delete()
            .addOnSuccessListener { done(true) }.addOnFailureListener { done(false) }
    }

    // Categories
    fun addCategory(c: Category, done: (Boolean) -> Unit) {
        db.collection("categories").add(mapOf("name" to c.name))
            .addOnSuccessListener { done(true) }.addOnFailureListener { done(false) }
    }

    fun getCategories(result: (List<Category>) -> Unit) {
        db.collection("categories").get()
            .addOnSuccessListener { docs ->
                result(docs.map { d -> Category(d.id, d.getString("name")?:"") })
            }.addOnFailureListener { result(emptyList()) }
    }

    // Purchases
    fun addPurchase(userId: String, p: Purchase, done: (Boolean) -> Unit) {
        db.collection("purchases").add(mapOf(
            "userId" to userId, "name" to p.name, "price" to p.price,
            "quantity" to p.quantity, "date" to p.date
        )).addOnSuccessListener { done(true) }.addOnFailureListener { done(false) }
    }

    fun getUserPurchases(userId: String, result: (List<Purchase>) -> Unit) {
        db.collection("purchases").whereEqualTo("userId", userId).get()
            .addOnSuccessListener { docs ->
                result(docs.map { d -> Purchase(d.getString("name")?:"",
                    d.getDouble("price")?:0.0, d.getLong("quantity")?.toInt()?:1,
                    d.getString("date")?:"") })
            }.addOnFailureListener { result(emptyList()) }
    }

    fun getAllPurchases(result: (List<Purchase>) -> Unit) {
        db.collection("purchases").get()
            .addOnSuccessListener { docs ->
                result(docs.map { d -> Purchase(d.getString("name")?:"",
                    d.getDouble("price")?:0.0, d.getLong("quantity")?.toInt()?:1,
                    d.getString("date")?:"") })
            }.addOnFailureListener { result(emptyList()) }
    }
}
