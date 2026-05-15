package com.example.dk.data

data class GroveSpecies(
    val name: String,
    val location: String,
    val importance: String,
    val history: String
)

val groveSpeciesList = listOf(

    GroveSpecies(
        "Myristica Fatua",
        "Kathalekan Grove - Uttara Kannada",
        "Rare swamp forest species important for biodiversity.",
        "Protected by villagers for centuries as sacred forest heritage."
    ),

    GroveSpecies(
        "Red Sandalwood",
        "Devarayana Durga - Tumakuru",
        "Medicinal and economically important rare species.",
        "Believed to be protected by temple guardians."
    ),

    GroveSpecies(
        "Cycas Circinalis",
        "Kodagu Sacred Grove",
        "Ancient gymnosperm species important for conservation.",
        "Used in traditional ecological rituals."
    ),

    GroveSpecies(
        "Vateria Indica",
        "Brahmagiri Kaadu",
        "Endangered rainforest tree species.",
        "Sacred grove communities preserved these trees naturally."
    ),

    GroveSpecies(
        "Malabar Tree Toad Habitat",
        "Agumbe Kaavu",
        "Sensitive ecological amphibian habitat.",
        "Protected due to sacred beliefs about rainfall spirits."
    ),

    GroveSpecies(

        name = "Neem Tree",

        location =
            "Kathalekan Sacred Grove, Uttara Kannada",

        importance =
            "Medicinal tree used for immunity, skincare and natural pest control.",

        history =
            "Villagers believe Neem trees protect sacred groves from harmful energies."
    ),

    GroveSpecies(

        name = "Drosera Indica",

        location =
            "Agumbe Rainforest Grove, Shivamogga",

        importance =
            "Rare carnivorous medicinal plant found in wetland ecosystems.",

        history =
            "Locals associate this rare species with monsoon forest spirits."
    ),

    GroveSpecies(

        name = "Wild Medicinal Herb",

        location =
            "Kodagu Sacred Forest Region",

        importance =
            "Traditional medicinal herb used in ecological healing practices.",

        history =
            "Used in traditional healing rituals by sacred grove communities."
    ),

    GroveSpecies(

        name = "Sacred Forest Flower",

        location =
            "Brahmagiri Kaadu, Kodagu",

        importance =
            "Rare flowering species helping soil restoration and biodiversity.",

        history =
            "Believed to bloom during sacred seasonal festivals."
    ),

    GroveSpecies(

        name = "Ancient Forest Vine",

        location =
            "Western Ghats Sacred Canopy Zone",

        importance =
            "Rare aromatic forest vine with medicinal and ecological value.",

        history =
            "Protected inside sacred groves because of spiritual importance."
    )
)
