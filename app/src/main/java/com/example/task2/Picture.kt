package com.example.task2
const val PICTURES_COUNT = 5 // Изначально выводится 5 рандомных картинок из списка
data class Picture (
    val id: Int,
    val author: String,
    val url: String
)

val pictures = listOf("https://i.pinimg.com/736x/93/cc/61/93cc611b40c7f780016c5746b45828e7.jpg" to "мда мда",
    "https://i.pinimg.com/736x/08/65/fe/0865fe232002f2bbf33555b77f37494a.jpg" to "Veronika",
    "https://i.pinimg.com/1200x/cf/c3/06/cfc306e9124df249405e1ec393429e3c.jpg" to "Adorable_ducks",
    "https://i.pinimg.com/736x/f9/62/1e/f9621e58d75b97fd3321810704b0d383.jpg" to "pasghettimi \uD83E\uDEB3",
    "https://i.pinimg.com/736x/c5/2e/8a/c52e8a05067e2043cd3a7527612f5747.jpg" to "Awe ;)",
    "https://i.pinimg.com/736x/ad/21/2d/ad212d77a846f0acea52797f0a1a3231.jpg" to "☆Mimy’s World☆",
    "https://i.pinimg.com/736x/a9/3d/04/a93d0432939fddd560ab04ba3ca04b7e.jpg" to "~\uD835\uDC50\uD835\uDC62\uD835\uDC61\uD835\uDC56\uD835\uDC52\uD835\uDC60",
    "https://i.pinimg.com/736x/06/c0/43/06c043ff2efa0132e67809abd9fcd6f8.jpg" to "Rocío Téllez.",
    "https://i.pinimg.com/736x/52/a6/b1/52a6b131ee90caaea0832c8a6cdaaaab.jpg" to "farhan Ali waris",
    "https://i.pinimg.com/736x/88/d4/53/88d4531b14ad4930f30125f1a481b9ca.jpg" to "Женя")
fun generateSamplePictures(): List<Picture> {
    val randUrls = pictures.shuffled().take(PICTURES_COUNT)
    return randUrls.mapIndexed { index, (url, author) ->
        Picture(
            id = index + 1,
            author,
            url
        )
    }
}

fun getNewImage(): Picture {
    val randomIndex = kotlin.random.Random.nextInt(0, pictures.size)
    val (url, author) = pictures[randomIndex]
    val id = randomIndex + 1
    val newImage = Picture(
        id,
        author,
        url
    )
    return newImage
}