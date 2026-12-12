package com.elitestocks.tvplus.domain.repository

import com.elitestocks.tvplus.domain.model.Category
import com.elitestocks.tvplus.domain.model.VodCatalogItem
import com.elitestocks.tvplus.domain.model.VodCategoryHydration
import com.elitestocks.tvplus.domain.model.VodCategoryHydrationRequest
import com.elitestocks.tvplus.domain.model.Result
import kotlinx.coroutines.flow.Flow

interface VodRepository {
    fun getCategories(providerId: Long): Flow<List<Category>>
    fun getCategoryPreview(providerId: Long, categoryId: Long, limit: Int): Flow<List<VodCatalogItem>>
    fun getCategoryItems(providerId: Long, categoryId: Long): Flow<List<VodCatalogItem>>
    fun observeHydration(providerId: Long, categoryId: Long): Flow<VodCategoryHydration?>
    suspend fun ensurePreview(providerId: Long, categoryId: Long): Result<Unit>
    suspend fun requestCategoryHydration(providerId: Long, categoryId: Long, request: VodCategoryHydrationRequest): Result<Unit>
    suspend fun hydrateCompletely(providerId: Long, categoryId: Long): Result<Unit>
}
