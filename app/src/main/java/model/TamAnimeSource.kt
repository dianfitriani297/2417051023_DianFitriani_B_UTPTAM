package com.esqee.dianfitriani_2417051023_b_utptam

data class Anime(
    val id: Int,
    val title: String,
    val imageRes: Int,
    val rating: String,
    val description: String,
    val genre: String,
    val studio: String,
    val status: String,
    val resolution: String
)

val dummyAnimes = listOf(
    Anime(
        id = 1,
        title = "Attack on Titan",
        imageRes = R.drawable.card1,
        rating = "9.0",
        description = "Umat manusia yang tersisa berlindung di dalam tembok Maria dari serangan para Titan raksasa yang mengerikan. Eren dan teman-teman berjuang untuk bertahan hidup dan mencari rahasia di balik dunia mereka.",
        genre = "Action, Drama",
        studio = "MAPPA",
        status = "Ongoing",
        resolution = "Up to 4K"
    ),
    Anime(
        id = 2,
        title = "Frieren: Beyond Journey",
        imageRes = R.drawable.card2,
        rating = "9.5",
        description = "Perjalanan panjang seorang Mage peri abadi bernama Frieren setelah party pahlawannya mengalahkan raja iblis bertahun-tahun yang lalu. Ia mulai memahami apa arti kehidupan sebentar manusia.",
        genre = "Adventure, Fantasy",
        studio = "Madhouse",
        status = "Ongoing",
        resolution = "Up to 4K"
    ),
    Anime(
        id = 3,
        title = "Jujutsu Kaisen",
        imageRes = R.drawable.card3,
        rating = "8.8",
        description = "Seorang siswa SMA dengan kekuatan fisik luar biasa bergabung dengan sekolah teknik Jujutsu setelah memakan jari kutukan yang sangat kuat.",
        genre = "Action, Supernatural",
        studio = "MAPPA",
        status = "Ongoing",
        resolution = "Up to 4K"
    ),
    Anime(
        id = 4,
        title = "Kimi no Na wa",
        imageRes = R.drawable.card4,
        rating = "9.2",
        description = "Dua remaja yang tidak saling mengenal bertukar tubuh secara misterius dan berusaha mencari satu sama lain melintasi waktu dan ruang.",
        genre = "Romance, Drama",
        studio = "CoMix Wave",
        status = "Finished",
        resolution = "Up to 4K"
    ),
    Anime(
        id = 5,
        title = "Spy x Family",
        imageRes = R.drawable.card5,
        rating = "8.9",
        description = "Seorang mata-mata harus membangun keluarga palsu untuk menjalankan misinya, tanpa menyadari bahwa istrinya adalah pembunuh bayaran dan anaknya adalah esper.",
        genre = "Comedy, Action",
        studio = "Wit Studio",
        status = "Ongoing",
        resolution = "Up to 4K"
    )
)