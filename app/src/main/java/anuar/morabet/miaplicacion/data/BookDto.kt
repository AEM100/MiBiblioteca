package anuar.morabet.miaplicacion.data

data class BookDto(
    val title: String,
    val author_name: List<String>?,
    val cover_i: Int?,
    val first_publish_year: Int?,
    val language: List<String>?,
    val subject: List<String>?,
    val isbn: List<String>?,
    val publisher: List<String>?,
    val number_of_pages_median: Int?
)