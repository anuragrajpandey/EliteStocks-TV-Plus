package com.elitestocks.tvplus.domain.repository

import com.elitestocks.tvplus.domain.model.ExternalRatings
import com.elitestocks.tvplus.domain.model.ExternalRatingsLookup
import com.elitestocks.tvplus.domain.model.Result

interface ExternalRatingsRepository {
    suspend fun getRatings(lookup: ExternalRatingsLookup): Result<ExternalRatings>
}