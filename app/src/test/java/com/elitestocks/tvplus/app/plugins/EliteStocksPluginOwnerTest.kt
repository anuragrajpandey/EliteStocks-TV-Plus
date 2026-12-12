package com.elitestocks.tvplus.app.plugins

import com.google.common.truth.Truth.assertThat
import com.elitestocks.tvplus.data.local.entity.PluginProviderOwnershipEntity
import org.junit.Test

class EliteStocksPluginOwnerTest {

    @Test
    fun `plugin owner remains distinct when packages reuse a manifest ID`() {
        val first = EliteStocksPluginOwner("com.example.first", "FirstService", "shared-id")
        val second = EliteStocksPluginOwner("com.example.second", "SecondService", "shared-id")

        assertThat(first).isNotEqualTo(second)
    }

    @Test
    fun `plugin owner remains distinct for two services in one package`() {
        val first = EliteStocksPluginOwner("com.example.plugin", "FirstService", "shared-id")
        val second = EliteStocksPluginOwner("com.example.plugin", "SecondService", "shared-id")

        assertThat(first).isNotEqualTo(second)
    }

    @Test
    fun `plugin owner lazy list key is a bundle safe string`() {
        val owner = EliteStocksPluginOwner(
            "com.elitestocks.tvplus.plugin.adaptivebridge",
            "com.elitestocks.tvplus.plugin.adaptivebridge.EliteStocksAdaptiveBridgePluginService",
            "com.elitestocks.tvplus.plugins.adaptivebridge"
        )

        val key: String = owner.toBundleSafeKey()

        assertThat(key).isNotEmpty()
        assertThat(key).isNotEqualTo(owner.copy(manifestId = "com.elitestocks.tvplus.plugins.other").toBundleSafeKey())
    }

    @Test
    fun `manifest rename retains sole provider owned by the same component`() {
        val ownership = ownership(
            packageName = "com.example.plugin",
            serviceClassName = "PluginService",
            manifestId = "old-id",
            providerId = 42L
        )

        val selected = selectPluginOwnership(
            EliteStocksPluginOwner("com.example.plugin", "PluginService", "new-id"),
            listOf(ownership)
        )

        assertThat(selected).isEqualTo(ownership)
    }

    @Test
    fun `manifest rename never adopts an ambiguous component mapping`() {
        val owner = EliteStocksPluginOwner("com.example.plugin", "PluginService", "new-id")
        val ownerships = listOf(
            ownership(owner.packageName, owner.serviceClassName, "old-a", 41L),
            ownership(owner.packageName, owner.serviceClassName, "old-b", 42L)
        )

        assertThat(selectPluginOwnership(owner, ownerships)).isNull()
    }

    @Test
    fun `reconciliation ignores manifest IDs while installed component remains`() {
        val ownership = ownership(
            packageName = "com.example.plugin",
            serviceClassName = "PluginService",
            manifestId = "manifest-unavailable-or-renamed",
            providerId = 42L
        )

        val orphaned = orphanedPluginOwnerships(
            listOf(ownership),
            setOf(EliteStocksPluginComponent(ownership.packageName, ownership.serviceClassName))
        )

        assertThat(orphaned).isEmpty()
    }

    @Test
    fun `reconciliation removes only ownership for an absent component`() {
        val installed = ownership("com.example.installed", "PluginService", "shared-id", 41L)
        val removed = ownership("com.example.removed", "PluginService", "shared-id", 42L)

        val orphaned = orphanedPluginOwnerships(
            listOf(installed, removed),
            setOf(EliteStocksPluginComponent(installed.packageName, installed.serviceClassName))
        )

        assertThat(orphaned).containsExactly(removed)
    }

    private fun ownership(
        packageName: String,
        serviceClassName: String,
        manifestId: String,
        providerId: Long
    ) = PluginProviderOwnershipEntity(
        packageName = packageName,
        serviceClassName = serviceClassName,
        manifestId = manifestId,
        providerId = providerId,
        createdAt = 1L
    )
}
