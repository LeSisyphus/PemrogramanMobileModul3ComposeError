package com.example.pemrogramanmobilemodul3compose

object DataSource {
    fun getGames(): List<Game> = listOf(
        Game(
            id = 1,
            title = "Elden Ring",
            year = 2022,
            genre = "Action RPG",
            platform = "PC / Xbox / PS5",
            developer = "FromSoftware",
            rating = "9.5/10",
            description = "An open world action RPG set in the Lands Between. Explore a vast world filled with dangerous enemies, ancient secrets, and powerful bosses crafted by Hidetaka Miyazaki and George R.R. Martin.",
            imageRes = R.drawable.img_elden_ring,
            officialUrl = "https://en.bandainamcoent.eu/elden-ring/elden-ring"
        ),
        Game(
            id = 2,
            title = "Valorant",
            year = 2020,
            genre = "FPS",
            platform = "PC",
            developer = "Riot Games",
            rating = "8.7/10",
            description = "A 5v5 character-based tactical shooter where precise gunplay meets unique agent abilities.",
            imageRes = R.drawable.img_valorant,
            officialUrl = "https://playvalorant.com"
        ),
        Game(
            id = 3,
            title = "Devil May Cry 5",
            year = 2019,
            genre = "Action",
            platform = "PC / PS4 / Xbox",
            developer = "Capcom",
            rating = "9.0/10",
            description = "The ultimate devil hunting showdown. Three playable characters battle demonic forces threatening the human world.",
            imageRes = R.drawable.img_devil_may_cry_5,
            officialUrl = "https://www.devilmaycry5.com"
        ),
        Game(
            id = 4,
            title = "Red Dead Redemption 2",
            year = 2018,
            genre = "Action RPG",
            platform = "PC / PS4 / Xbox",
            developer = "Rockstar Games",
            rating = "9.7/10",
            description = "An epic tale of life in America at the dawn of the modern age.",
            imageRes = R.drawable.img_red_dead_redemption_2,
            officialUrl = "https://www.rockstargames.com/reddeadredemption2"
        ),
        Game(
            id = 5,
            title = "Omori",
            year = 2020,
            genre = "RPG / Horror",
            platform = "PC / Switch / PS4",
            developer = "OMOCAT",
            rating = "9.2/10",
            description = "A surreal psychological horror RPG. Explore a strange world full of colorful friends and foes.",
            imageRes = R.drawable.img_omori,
            officialUrl = "https://www.omori-game.com"
        )
    )
}