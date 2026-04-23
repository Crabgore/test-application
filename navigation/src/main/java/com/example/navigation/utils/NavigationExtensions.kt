package com.example.navigation.utils

import android.os.Bundle
import androidx.compose.animation.AnimatedContentScope
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.SizeTransform
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavController
import androidx.navigation.NavController.OnDestinationChangedListener
import androidx.navigation.NavDeepLink
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.savedstate.SavedState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.serialization.json.Json
import java.net.URLDecoder
import java.net.URLEncoder
import java.nio.charset.StandardCharsets
import kotlin.reflect.KClass
import kotlin.reflect.KType

fun <T : ComposableRoute> NavGraphBuilder.composable(
    route: KClass<T>,
    typeMap: Map<KType, @JvmSuppressWildcards NavType<*>> = emptyMap(),
    deepLinks: List<NavDeepLink> = emptyList(),
    enterTransition: (AnimatedContentTransitionScope<NavBackStackEntry>.() -> @JvmSuppressWildcards EnterTransition?)? = null,
    exitTransition: (AnimatedContentTransitionScope<NavBackStackEntry>.() -> @JvmSuppressWildcards ExitTransition?)? = null,
    popEnterTransition: (AnimatedContentTransitionScope<NavBackStackEntry>.() -> @JvmSuppressWildcards EnterTransition?)? = null,
    popExitTransition: (AnimatedContentTransitionScope<NavBackStackEntry>.() -> @JvmSuppressWildcards ExitTransition?)? = null,
    sizeTransform: (AnimatedContentTransitionScope<NavBackStackEntry>.() -> @JvmSuppressWildcards SizeTransform?)? = null,
    content: @Composable AnimatedContentScope.(NavBackStackEntry) -> Unit,
) {
    composable(
        route = route,
        typeMap = typeMap,
        deepLinks = deepLinks,
        enterTransition = enterTransition,
        exitTransition = exitTransition,
        popEnterTransition = popEnterTransition,
        popExitTransition = popExitTransition,
        sizeTransform = sizeTransform,
        content = {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
            ) {
                content(it)
            }
        }
    )
}

/**
Для прокидывания значений на педыдущий "экран":
 */
fun <T> NavController.goBackWithArgs(vararg pairs: Pair<String, T>) {
    previousBackStackEntry?.savedStateHandle?.apply {
        pairs.forEach { (key, value) ->
            set(key, value)
        }
    }
    popBackStack()
}

/**
Для прокидывания значений на педыдущий "экран" с боттомшита:
 */
fun <T> NavController.dismissWithArgs(
    vararg pairs: Pair<String, T>,
    dismissRequest: () -> Unit,
) {
    previousBackStackEntry?.savedStateHandle?.apply {
        pairs.forEach { (key, value) ->
            set(key, value)
        }
    }
    dismissRequest()
}

///**
//Для "прослушки" аргументов
// */
//context(scope: CoroutineScope)
//inline fun <T> NavController.observeNavArg(
//    key: String,
//    crossinline block: (T) -> Unit,
//) {
//    currentBackStackEntry
//        ?.savedStateHandle
//        ?.getMutableStateFlow<T?>(key, null)
//        ?.apply {
//            filterNotNull()
//                .onEach { result ->
//                    value = null
//                    block.invoke(result)
//                }
//                .launchIn(scope)
//        }
//}

inline fun <reified T : ComposableRoute> NavController.doAfterCloseScreen(
    crossinline action: () -> Unit,
) {
    val listener = object : OnDestinationChangedListener {
        override fun onDestinationChanged(
            controller: NavController,
            destination: NavDestination,
            arguments: SavedState?
        ) {
            if (!destination.hasRoute<T>()) {
                this@doAfterCloseScreen.removeOnDestinationChangedListener(this)
                action()
            }
        }
    }
    addOnDestinationChangedListener(listener)
}

/**
Для передачи кастомных объектов в навигации. Например:

typeMap = mapOf(
typeOf<CommonError>() to NavType.fromCustom<CommonError>()
)
 */

inline fun <reified T> NavType.Companion.fromCustom(isNullableAllowed: Boolean = false): NavType<T> {
    return object : NavType<T>(
        isNullableAllowed = isNullableAllowed,
    ) {
        override fun put(bundle: Bundle, key: String, value: T) {
            bundle.putString(key, serializeAsValue(value))
        }

        override fun get(bundle: Bundle, key: String): T? {
            return bundle.getString(key)
                ?.let { string -> parseValue(string) }
        }

        override fun parseValue(value: String): T {
            val decodedValue = decode(value)
            return Json.decodeFromString<T>(decodedValue)
        }

        override fun serializeAsValue(value: T): String {
            val serializedValue = Json.encodeToString(value)
            return encode(serializedValue)
        }

        override val name = T::class.java.name

        private fun encode(str: String): String {
            return URLEncoder.encode(str, StandardCharsets.UTF_8.toString())
        }

        private fun decode(str: String): String {
            return URLDecoder.decode(str, StandardCharsets.UTF_8.toString())
        }
    }
}
