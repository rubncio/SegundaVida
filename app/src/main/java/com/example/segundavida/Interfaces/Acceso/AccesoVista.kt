package com.example.segundavida.Interfaces.Acceso

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.VerticalAlignmentLine
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@Preview(showBackground = true, widthDp = 425, heightDp = 800)
@Composable
fun AccesoVista(modifier:Modifier=Modifier) {
    Box(modifier.fillMaxWidth().fillMaxHeight().background(color = Color(0x55A69F00)).padding(horizontal = 50.dp), contentAlignment = Alignment.Center){
        Column(modifier.height(400.dp)){
            Row(modifier.weight(3f)) {//INPUTS
                Column(modifier) {
                    Row(modifier.fillMaxWidth().weight(6f)) {
                        editText("Usuario", modifier)
                    }
                    Row(modifier.fillMaxWidth().weight(6f)) {
                        editText("Contraseña", modifier)

                    }
                }
            }
            Row(modifier.weight(1f).fillMaxWidth()){ //Boton inicar
                Column(modifier.fillMaxWidth(), horizontalAlignment = Alignment.End) {
                    Button(onClick = {}) {
                        Text("Entrar")
                    }
                }
            }
        }
    }

}
@Composable
fun editText(label: String, modifier: Modifier){
    OutlinedTextField(
        modifier = modifier.fillMaxWidth(),
        value = "",
        onValueChange = { },
        label = {
            Text(label)
        }



    )
}

/*@Preview(showBackground = true, widthDp = 425, heightDp = 800)
@Composable
fun AccesoVistaPreview(){
    AccesoVista()
}*/