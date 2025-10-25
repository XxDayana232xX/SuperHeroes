package com.example.superheroes

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.superheroes.ui.theme.SuperHeroesTheme
import com.example.superheroes.Data.HeroesRepository
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.superheroes.model.Hero



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SuperHeroesTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    init()


                }


                }
            }
        }
    }

@Composable
fun init(){
   LazyColumn{
       items(HeroesRepository.heroes) { hero ->
           SuperItem(hero)
       }

   }
}

@Composable
fun SuperItem(heroe: Hero,
              modifier: Modifier = Modifier){

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape= RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ){
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)


        ){
            Column(
                modifier = Modifier.weight(1f)

            ){
    Text(
        text = stringResource(heroe.nameRes),
        style = MaterialTheme.typography.displaySmall
    )
    Text(
        text = stringResource(heroe.descriptionRes),
        style = MaterialTheme.typography.bodyLarge
    )

            }
            Spacer(modifier= Modifier.size(16.dp))
Image(
    painter = painterResource(heroe.imageRes),
    contentDescription = stringResource(heroe.nameRes),
    modifier = Modifier
        .size(72.dp)

)
        }

    }
}

@Preview
@Composable
private fun vista(){
    SuperHeroesTheme (darkTheme= false){
      init()

    }
    }
