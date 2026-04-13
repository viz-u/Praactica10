package mx.edu.itesca.practica10

import User
import android.os.Bundle
import android.widget.Toast
import android.widget.Toast.makeText
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.google.firebase.database.FirebaseDatabase
import mx.edu.itesca.practica10.ui.theme.Practica10Theme
import androidx.compose.ui.platform.LocalContext

class MainActivity : ComponentActivity() {
    private val database = FirebaseDatabase.getInstance().getReference("Users")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // AQUÍ: Debes pasar la base de datos
            UserForm(database)
        }
    }
}

@Composable
fun UserForm(database: com.google.firebase.database.DatabaseReference) {
    // Obtenemos el contexto aquí
    val context = LocalContext.current
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }

    Surface(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Datos del Usuario", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(

                value = firstName,

                onValueChange = {firstName = it},

                label = {Text("First Name")},

                modifier = Modifier.fillMaxWidth()

            )



            Spacer(modifier = Modifier.height(10.dp))



            OutlinedTextField(

                value = lastName,

                onValueChange = {lastName = it},

                label = {Text("Last Name")},

                modifier = Modifier.fillMaxWidth()

            )



            Spacer(modifier = Modifier.height(10.dp))



            OutlinedTextField(

                value = age,

                onValueChange = {age = it},

                label = {Text("Age")},

                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),

                modifier = Modifier.fillMaxWidth()

            )



            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    if (firstName.isNotEmpty() && lastName.isNotEmpty() && age.isNotEmpty()){
                        val userId = database.push().key ?: return@Button
                        val user = User(firstName, lastName, age)

                        database.child(userId).setValue(user)
                            .addOnSuccessListener {
                                // USAMOS 'context' en lugar de 'this'
                                Toast.makeText(context, "Usuario Guardado", Toast.LENGTH_SHORT).show()
                                firstName = ""; lastName = ""; age = ""
                            }
                            .addOnFailureListener {
                                Toast.makeText(context, "Error al Guardar", Toast.LENGTH_SHORT).show()
                            }
                    } else {
                        Toast.makeText(context, "Completa todos los campos", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar")
            }
        }
    }
}

