package fr.isen.barbaud.thegreatestcocktailapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class Category{
    ALCOHOLIC,
    NON_ALCOHOLIC,
    OTHER,
    HEAVY;

    companion object{
        fun toString(category: Category): String{
            return when(category){
                ALCOHOLIC -> "Alcoholic"
                NON_ALCOHOLIC -> "Non alcoholic"
                HEAVY -> "Lourd"
                OTHER -> "Other / Unknown"
            }
        }
        @Composable
        fun colors(category: Category): List<Color>{
            return when(category){
                ALCOHOLIC -> listOf(
                    colorResource(R.color.orange_700),
                    colorResource(R.color.orange_200),
                    colorResource(R.color.orange_700),
                )
                NON_ALCOHOLIC -> listOf(
                    colorResource(R.color.teal_200),
                    colorResource(R.color.orange_200),
                    colorResource(R.color.orange_200),
                    colorResource(R.color.orange_200),
                    colorResource(R.color.teal_200),
                )
                HEAVY -> listOf(
                    colorResource(R.color.holo_gray_light),
                    colorResource(R.color.darker_gray),
                    colorResource(R.color.holo_gray_light)
                )
                OTHER -> listOf(
                    colorResource(R.color.teal_700),
                    colorResource(R.color.teal_200),
                    colorResource(R.color.teal_200),
                    colorResource(R.color.teal_700),
                )
            }
        }
    }
}

/* Ici on crée la page pour aficher les détails des cocktails */
@Composable
fun DetailCocktailScreen(modifier: Modifier){
    Box(
        Modifier.background(
            brush = Brush.verticalGradient(
                colors = listOf(
                    colorResource(R.color.dim_gray),
                    colorResource(R.color.dim_gray),
                    colorResource(R.color.dim_gray),
                    colorResource(R.color.light_grey),
                    colorResource(R.color.light_grey),
                    colorResource(R.color.light_grey),
                    colorResource(R.color.dim_gray),
                )
            ))
                .fillMaxSize()) {
            Column(
                modifier = modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painterResource(R.drawable.fcm2c),
                    contentDescription = "Un cocktail français de poudre, plombs, explosifs et une consommation sans compter pour un résultat en longueur...",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .width(200.dp)
                        .height(200.dp)
                        .clip(CircleShape)
                        .border(
                            1.dp,
                            colorResource(R.color.teal_200),
                            CircleShape
                        )
                );
                Text(   // Ici c'est le texte qui sera contenu dans le titre.
                    text = "FMC2C",
                    fontSize = 40.sp,
                    color = colorResource(R.color.white)
                );
                Row(
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    modifier = Modifier.fillMaxWidth()
                ){
                    CategoryView(Category.OTHER)
                    CategoryView(Category.HEAVY)
                }
                Text(
                    text = "Char lourd",
                    color = colorResource(R.color.light_grey)
                )
                Card(modifier = Modifier.padding(16.dp, 8.dp)) {
                    Column(
                        Modifier.padding(16.dp)
                            .fillMaxWidth()) {
                        Text(stringResource(R.string.igrendient))
                        Text("Pétrol")
                        Text("Tôles d'acier boulonnées")
                    }
                }
                Card(modifier = Modifier.padding(16.dp, 8.dp)) {
                    Column(
                        Modifier.padding(16.dp)
                            .fillMaxWidth()) {
                        Text(stringResource(R.string.preparation))
                        Text("Prenez un équipage de 12 personnes ainsi qu'environ 70 munitions antichar de 75mm.")
                    }
                }
            }
    }
}

@Composable
fun CategoryView(category: Category){
    Box(Modifier
        .clip(CircleShape)
        .background(
            Brush.horizontalGradient(
                Category.colors(category)
            )
        )){
        Text(
            text = Category.toString(category),
            fontSize = 20.sp,
            color = colorResource(R.color.white),
            modifier = Modifier.padding(8.dp)
        )
    }
}