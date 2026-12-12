package com.elitestocks.tvplus.domain.repository

import com.elitestocks.tvplus.domain.model.Category
import com.elitestocks.tvplus.domain.model.ContentType
import com.elitestocks.tvplus.domain.model.Result
import kotlinx.coroutines.flow.Flow

interface CategoryRepository {
    fun getCategories(providerId: Long): Flow<List<Category>>
    suspend fun setCategoryProtection(
        providerId: Long,
        categoryId: Long,
        type: ContentType,
        isProtected: Boolean
    ): Result<Unit>
}
