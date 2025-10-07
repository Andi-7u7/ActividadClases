package com.example.actividad2

import android.app.Application
import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.actividad2.ui.theme.Actividad2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MessageCard(
                msg = Message( "Lexi" ,  "Hey, take a look at Jetpack Compose,  it's great!")
            )
        }
    }
}

data class Message(val author: String, val body: String)
@Composable
fun MessageCard (msg: Message) {
    Row (modifier = Modifier.padding(all = 30.dp)){
        Image(
            painter = painterResource(R.drawable.rata),
            contentDescription = "Contact profile picture",
            modifier = Modifier
                .size(30.dp)
                .clip(CircleShape)
                .border(2.5.dp, MaterialTheme.colorScheme.primary, CircleShape)
        )
        Spacer(modifier = Modifier.width(8.dp))

        // Realizamos un seguimiento si el mensaje se expande o no en esta variable
        var isExpanded by remember { mutableStateOf(false) }
        // surfaceColor se actualizará gradualmente de un color a otro
        val surfaceColor by animateColorAsState(
            targetValue = if (isExpanded) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
        )
        // Alternamos la variable isExpanded cuando hacemos click en esta columna
        Column(modifier = Modifier.clickable { isExpanded = !isExpanded}) {
            Text(text = msg.author,
                color = MaterialTheme.colorScheme.secondary,
                style = MaterialTheme.typography.displayMedium)
            Spacer(modifier = Modifier.width(8.dp))
            Surface(shape = MaterialTheme.shapes.medium, shadowElevation = 1.dp,
                // El color de la surface cambiara gradualmente del color primary al color del surface
                color = surfaceColor,
                // animatedContentSize cambiara el tamaño de la surface gradualmente
                modifier = Modifier.animateContentSize().padding(1.dp),
                ) {
                Text(
                    text = msg.body,
                    modifier = Modifier.padding(4.dp),
                    // Si el mensaje esta expandido mostramos todo su contenido
                    // de lo contrario solo mostramos la primera linea
                    maxLines = if (isExpanded) Int.MAX_VALUE else 1,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}
@Composable
fun Conversation(messages: List<Message>){
    LazyColumn{
        items(messages){
            message ->
            MessageCard(message)
        }
    }
}
@Preview
@Composable
fun PreviewConversation(){
    Actividad2Theme {
        Conversation(messages = SampleData.conversationSample)
    }
}

@Composable
fun  PreviewMessageCard() {
    Actividad2Theme {
        Surface {
            MessageCard(
                msg = Message("Lexi", "Hey, take a look at Jetpack Compose,  it's great!")
            )
        }
    }
}