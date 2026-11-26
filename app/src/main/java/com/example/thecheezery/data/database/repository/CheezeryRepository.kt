package com.example.thecheezery.data.database.repository

import com.example.thecheezery.data.database.AppDatabase
import com.example.thecheezery.data.database.entity.ComboEntity
import com.example.thecheezery.data.database.entity.ProductComboEntity
import com.example.thecheezery.data.database.entity.ProductEntity
import com.example.thecheezery.data.database.relation.ComboWithProducts
import kotlinx.coroutines.flow.Flow

class CheezeryRepository(private val database: AppDatabase) {
    private val productDao = database.productoDao()
    private val comboDao = database.comboDao()
    private val productoComboDao = database.productoComboDao()


    //producto
    suspend fun insertProduct(product: ProductEntity): Long{
        return productDao.insertProduct(product)
    }
    fun getAllProducts(): Flow<List<ProductEntity>>{
        return productDao.getAllProducts()
    }

    suspend fun getProductById(id: Int): ProductEntity?{
        return productDao.getProductById(id)
    }

    suspend fun insertProduct(product: List<ProductEntity>){
        return productDao.insertProducts(product)
    }

    suspend fun updateProduct(product: ProductEntity){
        return productDao.updateProduct(product)
    }

    fun searchProduct(name: String): Flow<List<ProductEntity>>{
        return productDao.searchProducts(name)
    }

    //combo
    suspend fun insertCombo(combo: ComboEntity): Long{
        return comboDao.insertCombo(combo)
    }

    suspend fun updateCombo(combo: ComboEntity){
        return comboDao.updateCombo(combo)
    }

    suspend fun deleteCombo(combo: ComboEntity){
        return comboDao.deleteCombo(combo)
    }

    fun getAllCombos(): Flow<List<ComboEntity>>{
        return  comboDao.getAllCombos()
    }

    fun getComboWitProducts(): Flow<List<ComboWithProducts>>{
        return comboDao.getCombosWithProducts()
    }

    //producto con combo
    suspend fun insertProductCombo(productComboEntity: ProductComboEntity): Long{
        return productoComboDao.insertProductCombo(productComboEntity)
    }

    suspend fun insertProductCombos(productCombo: List<ProductComboEntity>){
        return productoComboDao.insertProductCombos(productCombo)
    }

    suspend fun deleteProductCombo(productCombo: ProductComboEntity){
        return productoComboDao.deleteProductCombo(productCombo)
    }

    fun getAllProductCombos(): Flow<List<ProductComboEntity>> {
        return productoComboDao.getAllProductCombos()
    }

}