package com.example.pokedex.domain

import com.example.pokedex.api.model.PokemonTypeSlot

data class Pokemon(
    val number: Int?,
    val name: String,
   // val url: String,
    val types: List<PokemonType>
) {
    val formattedNumber= number.toString().padStart(3,'0')
    val imageUrl= "https://assets.pokemon.com/assets/cms2/img/pokedex/full/$formattedNumber.png"

}

