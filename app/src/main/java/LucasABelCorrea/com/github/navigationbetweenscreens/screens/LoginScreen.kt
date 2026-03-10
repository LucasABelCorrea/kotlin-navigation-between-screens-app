package LucasABelCorrea.com.github.navigationbetweenscreens.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

// O Composable é um "pacote" de componentes, portanto, ao anotar a classe com ele,
//eu tenho acesso a todos os componentes que ele possui, como botões e labels
@Composable
fun LoginScreen(modifier: Modifier = Modifier, navController: NavController) { //Estou explicando que terá um parâmetro modifier, que herda da classe Modifier.
    // O "= Modifier" indica que caso eu não passe um parâmetro na função, ele assumirá o padrão Modifier
    Box( //O que está dentro dos parênteses são os parâmetros e o que está dentro das chaves são o escopo
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFED145B))
            .padding(32.dp) // O dp é um plug-in para tamanho de componentes, ele recalcula constantemente os pixels para diferentes tamanhos de tela
    ) {
        Text(
            text = "LOGIN",
            fontSize = 24.sp, //O sp é um plug-in para tamanho de fonte, faz a mesma coisa que o dp só que para texto
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Button(
            onClick = {navController.navigate("menu")},
            colors = ButtonDefaults.buttonColors(Color.White), // Eu crio o parâmetro colors que recebe o objeto ButtonDefaults e chama o método buttonColors
            modifier = Modifier.align(Alignment.Center)
        ) {
            Text(
                text = "ENTRAR",
                fontSize = 20.sp,
                color = Color.Blue
            )
        }
    }
}