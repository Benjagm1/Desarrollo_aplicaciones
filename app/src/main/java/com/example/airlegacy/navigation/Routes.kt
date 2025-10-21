package com.example.airlegacy.navigation

/**
 * Clase sellada que define todas las rutas de navegación en la aplicación.
 * El archivo se llama Routes.kt pero la clase se llama Route (singular).
 */
sealed class Route(val path: String) {

    // Rutas sin Argumentos (objetos de datos simples)
    data object Home      : Route("home_screen")
    data object Login     : Route("login_screen")
    data object Register  : Route("register_screen")
    data object Feed      : Route("feed_screen")
    data object Profile   : Route("profile_screen")
    data object CreatePost: Route("create_post_screen")

    // Rutas con Argumentos (clases de datos)
    // Definimos el argumento como parte del path.
    // Usamos 'data class' solo para esta ruta porque permite crear una instancia con el ID real.
    data class PostDetail(val postId: String = "{postId}") : Route("post_detail_screen/{postId}") {

        // Función para obtener la ruta real para navegar
        // Se llama para construir la ruta cuando el usuario hace clic en un post.
        fun createRoute(id: Int): String {
            // Reemplaza el marcador de posición {postId} por el ID real
            return path.replace(oldValue = "{postId}", newValue = id.toString())
        }

        // La clave del argumento que se usa en el NavGraph.kt
        companion object {
            const val KEY_POST_ID = "postId"
        }
    }
}