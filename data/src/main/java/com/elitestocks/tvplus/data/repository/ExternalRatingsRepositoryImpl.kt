package com.elitestocks.tvplus.data.repository

import com.elitestocks.tvplus.domain.model.ExternalRatings
import com.elitestocks.tvplus.domain.model.ExternalRatingsLookup
import com.elitestocks.tvplus.domain.model.Result
import com.elitestocks.tvplus.domain.repository.ExternalRatingsRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ExternalRatingsRepositoryImpl @Inject constructor() : ExternalRatingsRepository {

    override suspend fun getRatings(lookup: ExternalRatingsLookup): Result<ExternalRatings> {
        return Result.success(ExternalRatings.unavailable())
    }
}