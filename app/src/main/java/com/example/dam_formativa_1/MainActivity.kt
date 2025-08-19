package com.example.dam_formativa_1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.dam_formativa_1.ui.theme.DAM_formativa_1Theme
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.style.TextAlign
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation

import data.UserPreferences


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val userPrefs = UserPreferences(this)
        setContent {

            DAM_formativa_1Theme {
                val navController = rememberNavController()
                Scaffold { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "login",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("login") {LoginScreen(onNavigate = { navController.navigate(it) },userPrefs = userPrefs)}
                        composable("register") { RegisterScreen(onNavigate = { navController.navigate(it) }, userPrefs = userPrefs) }
                        composable("recover") { RecoverPasswordScreen(onNavigate = { navController.navigate(it) }) }
                        composable("minuta") { MinutaScreen(onNavigate = { navController.navigate(it) })

                        }
                }
            }
        }
    }
}

    @Composable
    fun LoginScreen(onNavigate: (String) -> Unit, userPrefs: UserPreferences) {
        var usuario by remember { mutableStateOf("") }
        var contrasena by remember { mutableStateOf("") }
        var error by remember { mutableStateOf(false) }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            val composition by rememberLottieComposition(
                LottieCompositionSpec.Url("https://assets9.lottiefiles.com/packages/lf20_totrpclr.json")
            )
            val progress by animateLottieCompositionAsState(composition, iterations = LottieConstants.IterateForever)

            LottieAnimation(composition = composition, progress = { progress }, modifier = Modifier.size(200.dp))

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = usuario,
                onValueChange = { usuario = it; error = false },
                label = { Text("Usuario") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = contrasena,
                onValueChange = { contrasena = it; error = false },
                label = { Text("Contraseña") },
                modifier = Modifier.fillMaxWidth(),
                visualTransformation = PasswordVisualTransformation()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    val storedUsername = userPrefs.getUsername()
                    val storedPassword = userPrefs.getPassword()
                    if (usuario == storedUsername && contrasena == storedPassword) {
                        onNavigate("minuta")
                    } else {
                        error = true
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Ingresar")
            }

            if (error) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Credenciales incorrectas",
                    color = MaterialTheme.colorScheme.error,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Spacer(modifier = Modifier.height(8.dp))
            TextButton(onClick = { onNavigate("register") }) {
                Text("¿No tienes cuenta? Regístrate")
            }
            TextButton(onClick = { onNavigate("recover") }) {
                Text("¿Olvidaste tu contraseña?")
            }
        }
    }

    @Composable
    fun RegisterScreen(
        onNavigate: (String) -> Unit,
        userPrefs: UserPreferences
    ) {
        var usuario by remember { mutableStateOf("") }
        var correo by remember { mutableStateOf("") }
        var contrasena by remember { mutableStateOf("") }

        Column(modifier = Modifier.padding(16.dp)) {
            Text("Registro", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = usuario,
                onValueChange = { usuario = it },
                label = { Text("Usuario") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = correo,
                onValueChange = { correo = it },
                label = { Text("Correo electrónico") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = contrasena,
                onValueChange = { contrasena = it },
                label = { Text("Contraseña") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    userPrefs.saveUsername(usuario) // ← Guarda el usuario
                    userPrefs.savePassword(contrasena)
                    onNavigate("login")
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Registrar")
            }
        }
    }


@Composable
fun RecoverPasswordScreen(onNavigate: (String) -> Unit) {
    var correo by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Recuperar contraseña", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(value = correo, onValueChange = { correo = it }, label = { Text("Correo electrónico") })
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { onNavigate("login") }, modifier = Modifier.fillMaxWidth()) {
            Text("Enviar enlace de recuperación")
        }
    }
}

@Composable
fun MinutaScreen(onNavigate: (String) -> Unit) {
    val recetas = listOf(
        "Lunes: Ensalada de pollo con quinoa - Alto en proteínas y fibra",
        "Martes: Pescado al horno con verduras - Rico en omega 3",
        "Miércoles: Lentejas guisadas - Fuente de hierro y proteínas vegetales",
        "Jueves: Tortilla de espinacas - Aporta vitaminas y minerales",
        "Viernes: Pasta integral con salsa de tomate natural - Energía balanceada"
    )

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Minuta semanal", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))
        recetas.forEach { receta ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Text(
                    receta,
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
        Button(onClick = { onNavigate("login") }, modifier = Modifier.fillMaxWidth()) {
            Text("Cerrar Sesion")
        }
    }

}


    @Preview(showBackground = true)
    @Composable
    fun LoginPreview() {
        val context = LocalContext.current
        val dummyPrefs = UserPreferences(context)

        DAM_formativa_1Theme {
            LoginScreen(
                onNavigate = {},
                userPrefs = dummyPrefs
            )
        }
    }


    @Preview(showBackground = true)
    @Composable
    fun RegisterPreview() {
        val context = LocalContext.current
        val dummyPrefs = UserPreferences(context)

        DAM_formativa_1Theme {
            RegisterScreen(onNavigate = {}, userPrefs = dummyPrefs)
        }
    }


@Preview(showBackground = true)
@Composable
fun RecoverPreview() {
    DAM_formativa_1Theme {
        RecoverPasswordScreen(onNavigate = {})
    }
}

@Preview(showBackground = true)
@Composable
fun MinutaPreview() {
    DAM_formativa_1Theme {
        MinutaScreen(onNavigate = {})
    }
}}
