package model

import com.example.nauraazuragrahytam_utptam.R

object ActivitySource {
    val dummyActivity = listOf(
        Activity(
            nama = "Yoga",
            deskripsi = "Latihan fleksibilitas dan relaksasi pikiran",
            durasi = 20,
            manfaat = "Meningkatkan stamina",
            imageRes = R.drawable.yoga
        ),
        Activity(
            nama = "Jogging",
            deskripsi = "Lari santai untuk meningkatkan stamina tubuh",
            durasi = 30,
            manfaat = "Menjaga kesehatan tubuh",
            imageRes = R.drawable.jogging
        )
    )
}