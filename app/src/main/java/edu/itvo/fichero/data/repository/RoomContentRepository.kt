package edu.itvo.fichero.data.repository

import edu.itvo.fichero.data.local.dao.ThemeDao
import edu.itvo.fichero.data.local.dao.WordDao
import edu.itvo.fichero.data.local.entity.ThemeEntity
import edu.itvo.fichero.data.local.entity.WordEntity
import edu.itvo.fichero.domain.model.Theme
import edu.itvo.fichero.domain.model.Word
import edu.itvo.fichero.domain.repository.ContentRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RoomContentRepository(
    private val themeDao: ThemeDao,
    private val wordDao: WordDao
) : ContentRepository {

    override val themes: Flow<List<Theme>> = themeDao.getAllThemes().map { list ->
        list.map { it.toDomain() }
    }

    override suspend fun addTheme(theme: Theme) {
        themeDao.insertTheme(
            ThemeEntity(id = theme.id, name = theme.name)
        )
    }

    override suspend fun updateTheme(theme: Theme) {
        themeDao.insertTheme(
            ThemeEntity(id = theme.id, name = theme.name)
        )
    }

    override suspend fun deleteTheme(themeId: String) {
        themeDao.deleteTheme(themeId)
    }

    override suspend fun addWord(themeId: String, word: Word) {
        wordDao.insertWord(
            WordEntity(
                id = word.id,
                themeId = themeId,
                term = word.term,
                description = word.description
            )
        )
    }

    override suspend fun updateWord(themeId: String, word: Word) {
        wordDao.updateWord(
            WordEntity(
                id = word.id,
                themeId = themeId,
                term = word.term,
                description = word.description
            )
        )
    }

    override suspend fun deleteWord(themeId: String, wordId: String) {
        wordDao.deleteWord(wordId)
    }
}
