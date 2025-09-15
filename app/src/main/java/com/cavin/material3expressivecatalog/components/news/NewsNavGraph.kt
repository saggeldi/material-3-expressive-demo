package com.cavin.material3expressivecatalog.components.news

import androidx.navigation3.runtime.EntryProviderBuilder
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entry
import com.cavin.material3expressivecatalog.navigation.NewsRoutes
import com.cavin.material3expressivecatalog.ui.composables.AdaptiveDemo

fun EntryProviderBuilder<NavKey>.newsNavGraph() {
    entry<NewsRoutes.NewsRoute> {
        AdaptiveDemo()
    }
}