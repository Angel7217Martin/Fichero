package edu.itvo.fichero.domain.model

data class Theme(
    val id: String,
    val name: String,
    val words: List<Word>
)

data class Word(
    val id: String,
    val term: String,
    val description: String
)
