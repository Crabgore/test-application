package com.example.navigation.utils

interface ComposableRoute

abstract class ComposableFadeRoute : ComposableRoute {
    init {
        fadeRoutes.add(this::class.java.name)
    }
}

internal val fadeRoutes = mutableSetOf<String>()


abstract class ModalRoute : ComposableRoute {
    init {
        modalRoutes.add(this::class.java.name)
    }
}

internal val modalRoutes = mutableSetOf<String>()

interface BottomSheetRoute : ComposableRoute

interface DialogRoute : ComposableRoute