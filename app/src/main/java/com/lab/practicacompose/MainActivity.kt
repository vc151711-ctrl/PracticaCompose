package com.lab.practicacompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.background
import androidx.compose.material3.Button
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.material3.OutlinedTextField
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    PantallaPerfil()
                }
                }
            }
        }
    }


@Composable
fun Saludo(nombre: String) {
    Text(text = "Hola, $nombre")
}

@Preview(showBackground = true)
@Composable
fun SaludoPreview() {
    MaterialTheme { Saludo("Android") }

    }
@Preview(showBackground = true)
@Composable
fun TextoEstilizadoPreview() {
    MaterialTheme { TextoEstilizado() }
}

@Composable
fun TextoEstilizado() {
    Text(
        text = "Mi primera app con Compose",
        fontSize = 28.sp,                 // antes 24.sp
        fontWeight = FontWeight.Bold,
        fontStyle = FontStyle.Italic,     // nuevo
        color = Color(0xFFE91E63)         // color distinto
    )
}

@Composable
fun Distribucion() {
    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Elemento 1")
        Text("Elemento 2")

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Text("A")
            Text("B")
            Text("C")
        }

        Box(contentAlignment = Alignment.Center) {
            Text("Fondo", fontSize = 40.sp)
            Text("Frente")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DistribucionPreview() {
    MaterialTheme { Distribucion() }
}

@Composable
fun ConModifier() {
    Text(
        text = "Texto con fondo",
        modifier = Modifier
            .background(Color.LightGray)
            .padding(16.dp)
            .padding(12.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun ConModifierPreview() {
    MaterialTheme { ConModifier() }
}

@Composable
fun Contador() {
    var cuenta by remember { mutableStateOf(0) }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Has pulsado $cuenta veces", fontSize = 20.sp)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { cuenta++ }) {
                Text("Pulsar")
            }
            Button(onClick = { cuenta = 0 }) {
                Text("Reiniciar")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ContadorPreview() {
    MaterialTheme { Contador() }
}

@Composable
fun FormularioNombre() {
    var nombre by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Escribe tu nombre") }
        )
        if (nombre.isNotBlank()) {
            Text("Hola, $nombre", modifier = Modifier.padding(top = 8.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FormularioNombrePreview() {
    MaterialTheme { FormularioNombre() }
}

@Composable
fun FotoPerfil() {
    Image(
        painter = painterResource(id = R.drawable.perfil),
        contentDescription = "Foto de perfil",
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .size(120.dp)
            .clip(CircleShape)
    )
}

@Preview(showBackground = true)
@Composable
fun FotoPerfilPreview() {
    MaterialTheme { FotoPerfil() }
}

@Composable
fun TarjetaInfo(titulo: String, descripcion: String) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(titulo, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text(descripcion)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TarjetaInfoPreview() {
    MaterialTheme { TarjetaInfo("Programación", "Materia del semestre") }
}
@Composable
fun ListaMaterias(modifier: Modifier = Modifier) {
    val materias = listOf(
        "Programación", "Bases de datos", "Redes", "Matemáticas", "Inglés",
        "Sistemas operativos", "Estadística", "Física", "Ingeniería de software",
        "Diseño web", "Ética profesional"
    )

    LazyColumn(modifier = modifier) {
        items(materias) { materia ->
            TarjetaInfo(titulo = materia, descripcion = "Materia del semestre")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ListaMateriasPreview() {
    MaterialTheme { ListaMaterias() }
}

@Composable
fun MeGusta() {
    var likes by remember { mutableStateOf(0) }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Button(onClick = { likes++ }) { Text("Me gusta 👍") }
        Text("$likes", fontSize = 20.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun PantallaPerfil() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        FotoPerfil()
        Text(
            "Valeria",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0D6EFD),
            modifier = Modifier.padding(top = 8.dp)
        )
        FormularioNombre()
        MeGusta()
        Spacer(Modifier.height(8.dp))
        ListaMaterias(modifier = Modifier.weight(1f))
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaPerfilPreview() {
    MaterialTheme { PantallaPerfil() }
}