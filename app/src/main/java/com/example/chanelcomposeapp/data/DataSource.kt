package com.example.chanelcomposeapp.data

import com.example.chanelcomposeapp.R

object DataSource {
    val allProducts = listOf(
        Product(1, "BLEU DE CHANEL", "$137", R.drawable.blue_de),
        Product(2, "Coco Noir", "$150", R.drawable.coco_noir),
        Product(3, "Chance Eau", "$176", R.drawable.chance_eau_tendre),
        Product(4, "CHANCE", "$175", R.drawable.chance),
        Product(5, "N°5", "$157", R.drawable.n_zero_five),
        Product(6, "Coco Mademoiselle", "$180", R.drawable.coco_manem),
        Product(7, "Gabrielle Chanel", "$980", R.drawable.gabrielle_chanel)
    )

    // --- NEW CATEGORIZED LISTS FOR THE EXCLUSIVES PAGE ---

    val exclusiveFragrances = listOf(
        Product(8, "BLUE DE CHANEL L'EXCLUSIF", "$250", R.drawable.new_two),
        Product(9, "COCO MADEMOISELLE", "$250", R.drawable.new_three),
        Product(10, "GABRIELLE CHANEL", "$250", R.drawable.new_four),
        Product(11, "GABRIELLE CHANCEL", "$250", R.drawable.new_five),
        Product(12, "CHANCE EAU FRAICHE", "$250", R.drawable.new_six),
        Product(13, "CHANCE", "$250", R.drawable.chance)
    )

    val exclusiveMakeup = listOf(
        Product(14, "LLES 4 OMBRES BOUTONS (209 - BOUTONS MADEMOISELLE)", "$45", R.drawable.neww_one),
        Product(15, "LLES 4 OMBRES BOUTONS (229 - BOUTONS MADEMOISELLE)", "$30", R.drawable.neww_two),
        Product(16, "LLES 4 OMBRES BOUTONS (239 - BOUTONS MADEMOISELLE)", "$68", R.drawable.neww_three),
        Product(17, "LLES 4 OMBRES BOUTONS (219 - BOUTONS MADEMOISELLE)", "$35", R.drawable.neww_four)
    )

    val exclusiveSkincare = listOf(
        Product(18, "SUBLIMAGE LE MASQUE", "$425", R.drawable.sub),
        Product(19, "L'HUILE VANILLA", "$55", R.drawable.rose),
        Product(20, "HUILE DE JASMIN", "$175", R.drawable.vani),
        Product(21, "N°1 LE BLANC", "$120", R.drawable.ori)
    )
}