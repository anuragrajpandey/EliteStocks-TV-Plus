package com.elitestocks.tvplus.data.local

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class EliteStocksDatabaseMigrationRegistryTest {
    @Test
    fun `production registry covers every adjacent version through current schema`() {
        val migrations = EliteStocksDatabaseMigrationRegistry.all

        assertThat(migrations).hasSize(EliteStocksDatabaseMigrationRegistry.CURRENT_VERSION - 1)
        assertThat(migrations.map { it.startVersion })
            .containsExactlyElementsIn(1 until ELITESTOCKS_DATABASE_VERSION)
            .inOrder()
        assertThat(migrations.map { it.endVersion })
            .containsExactlyElementsIn(2..ELITESTOCKS_DATABASE_VERSION)
            .inOrder()
    }

    @Test
    fun `version groups preserve order`() {
        assertThat(EliteStocksDatabaseMigrationRegistry.v1To24.last().endVersion).isEqualTo(24)
        assertThat(EliteStocksDatabaseMigrationRegistry.v24To49.first().startVersion).isEqualTo(24)
        assertThat(EliteStocksDatabaseMigrationRegistry.v24To49.last().endVersion).isEqualTo(49)
        assertThat(EliteStocksDatabaseMigrationRegistry.v49To75.first().startVersion).isEqualTo(49)
        assertThat(EliteStocksDatabaseMigrationRegistry.v49To75.last().endVersion).isEqualTo(75)
    }
}
