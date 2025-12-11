package edu.itvo.fichero.domain.repository

import edu.itvo.fichero.domain.model.Theme
import edu.itvo.fichero.domain.model.Word
import kotlinx.coroutines.flow.Flow

interface ContentRepository {
    val themes: Flow<List<Theme>>
    suspend fun addTheme(theme: Theme)
    suspend fun updateTheme(theme: Theme)
    suspend fun deleteTheme(themeId: String)
    suspend fun addWord(themeId: String, word: Word)
    suspend fun updateWord(themeId: String, word: Word)
    suspend fun deleteWord(themeId: String, wordId: String)
}
