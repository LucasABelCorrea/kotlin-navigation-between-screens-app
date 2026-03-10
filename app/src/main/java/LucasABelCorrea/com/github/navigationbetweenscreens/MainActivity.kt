package LucasABelCorrea.com.github.navigationbetweenscreens

import LucasABelCorrea.com.github.navigationbetweenscreens.screens.LoginScreen
import LucasABelCorrea.com.github.navigationbetweenscreens.screens.MenuScreen
import LucasABelCorrea.com.github.navigationbetweenscreens.screens.PedidosScreen
import LucasABelCorrea.com.github.navigationbetweenscreens.screens.PerfilScreen
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import LucasABelCorrea.com.github.navigationbetweenscreens.ui.theme.NavigationbetweenscreensTheme
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // Habilita todo o espaço do dispositivo
        setContent {
            NavigationbetweenscreensTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding -> //Scaffold é a estrutura base do projeto

                    val navController = rememberNavController() // Essa variável irá lembrar de tudo que eu clicar no NavController
                    // Essa variável está instanciando a classe rememberNavController, portanto terá todos os métodos/ações

                    NavHost(navController = navController, startDestination = "login") { //Colocamos que o app irá iniciar na tela de login (startDestination)
                        composable(route = "login") {
                            LoginScreen(modifier = Modifier.padding(innerPadding), navController)
                        }
                        composable(route = "menu") {
                            MenuScreen(modifier = Modifier.padding(innerPadding), navController)
                        }
                        composable(route = "perfil") {
                            PerfilScreen(modifier = Modifier.padding(innerPadding), navController)
                        }
                        composable(route = "pedidos") {
                            PedidosScreen(modifier = Modifier.padding(innerPadding), navController)
                        }
                    }
                }
            }
        }
    }
}