package edu.itvo.fichero.data.local.relation

import androidx.room.Embedded
import androidx.room.Relation
import edu.itvo.fichero.data.local.entity.ThemeEntity
import edu.itvo.fichero.data.local.entity.WordEntity
import edu.itvo.fichero.domain.model.Theme
import edu.itvo.fichero.domain.model.Word

data class ThemeWithWords(
    @Embedded val theme: ThemeEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "themeId"
    )
    val words: List<WordEntity>
) {
    fun toDomain(): Theme {
        return Theme(
            id = theme.id,
            name = theme.name,
            words = words.map { Word(it.id, it.term, it.description) }
        )
    }
}
