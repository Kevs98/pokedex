package com.example.pokedexapp.ui.pokemondetail

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.pokedexapp.ui.theme.NavyBlue
import com.example.pokedexapp.ui.theme.PokemonType
import com.example.pokedexapp.ui.theme.TypeColors
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.LaunchedEffect

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PokemonDetailScreen(
    navController: NavController,
    pokemonId: Int,
    viewModel: PokemonDetailViewModel = hiltViewModel()
){
    val pokemonDetails by viewModel.pokemonDetails.collectAsState()
    val pokemonDescription by viewModel.pokemonSpecies.collectAsState()
    val statsTranslations = mapOf(
        "hp" to "HP",
        "attack" to "Ataque",
        "defense" to "Defensa",
        "special-attack" to "Ataque especial",
        "special-defense" to "Defensa especial",
        "speed" to "Velocidad"
    )

    LaunchedEffect(key1 = pokemonId) {
        viewModel.LookPokemonDetails(pokemonId)
    }

    val pokemonTypeColor = pokemonDetails?.types?.firstOrNull()?.type?.name?.let {
        TypeColors.getPokemonColor(PokemonType.valueOf(it.uppercase()))
    } ?: Color.White

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = pokemonDetails?.name?.replaceFirstChar { it.uppercase() } ?: "", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Volver", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = pokemonTypeColor)
            )
        },
        content = { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(paddingValues),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(32.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)
                        .padding(horizontal = 16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                            .align(Alignment.BottomCenter),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = pokemonTypeColor)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(bottom = 16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Bottom
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                pokemonDetails?.types?.forEach { typeInfo ->
                                    val typeColor = TypeColors.getPokemonColor(PokemonType.valueOf(typeInfo.type.name.uppercase()))
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier
                                            .padding(horizontal = 4.dp)
                                            .clip(RoundedCornerShape(20.dp))
                                            .background(Color.White)
                                            .border(1.dp, typeColor, RoundedCornerShape(20.dp))
                                            .padding(horizontal = 16.dp, vertical = 4.dp)
                                    ) {
                                        Text(
                                            text = typeInfo.type.name.replaceFirstChar { it.uppercase() },
                                            color = typeColor,
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }
                    AsyncImage(
                        model = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/${pokemonDetails?.id}.png",
                        contentDescription = pokemonDetails?.name,
                        modifier = Modifier
                            .fillMaxWidth(0.8f)
                            .height(250.dp)
                            .align(Alignment.TopCenter)
                    )
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceAround,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(Icons.Filled.Scale, contentDescription = "Peso", tint = NavyBlue)
                                Text(text = "${pokemonDetails?.weight?.div(10.0)} kg", fontWeight = FontWeight.Bold)
                                Text(text = "Peso", fontSize = 12.sp, color = Color.Gray)
                            }
                            Divider(
                                modifier = Modifier
                                    .height(40.dp)
                                    .width(1.dp),
                                color = Color.LightGray
                            )
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(Icons.Filled.Height, contentDescription = "Altura", tint = NavyBlue)
                                Text(text = "${pokemonDetails?.height?.div(10.0)} m", fontWeight = FontWeight.Bold)
                                Text(text = "Altura", fontSize = 12.sp, color = Color.Gray)
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "Estadísticas",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.align(Alignment.Start)
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        pokemonDetails?.stats?.forEach { stat ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = statsTranslations[stat.stat.name] ?: stat.stat.name.replaceFirstChar { it.uppercase() },
                                    modifier = Modifier.width(100.dp),
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Medium
                                )
                                Box(
                                    modifier = Modifier
                                        .height(8.dp)
                                        .weight(1f)
                                        .clip(RoundedCornerShape(4.dp))
                                        .background(Color.LightGray)
                                ) {
                                    LinearProgressIndicator(
                                        progress = stat.baseStat / 255f,
                                        color = pokemonTypeColor,
                                        trackColor = Color.Transparent,
                                        modifier = Modifier.fillMaxHeight()
                                    )
                                }

                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = String.format("%03d", stat.baseStat),
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = NavyBlue,
                                    modifier = Modifier.width(40.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                        }
                    }
                }
            }
        }
    )
}