package edu.itvo.fichero.data.repository

import edu.itvo.fichero.domain.model.Theme
import edu.itvo.fichero.domain.model.Word
import edu.itvo.fichero.domain.repository.ContentRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ContentRepositoryImpl : ContentRepository {

    // Initial Data in Spanish
    private val scienceWords = listOf(
        Word("1", "Átomo", "La unidad básica de un elemento químico."),
        Word("2", "Molécula", "Un grupo de átomos unidos entre sí."),
        Word("3", "Gravedad", "La fuerza que atrae a un cuerpo hacia el centro de la tierra."),
        Word("4", "Fotosíntesis", "El proceso por el cual las plantas verdes usan la luz solar para sintetizar alimentos.")
    )

    private val historyWords = listOf(
        Word("5", "Revolución", "Un derrocamiento forzoso de un gobierno u orden social."),
        Word("6", "Dinastía", "Una línea de gobernantes hereditarios de un país."),
        Word("7", "Imperio", "Un grupo extenso de estados o países bajo una sola autoridad suprema."),
        Word("8", "Colonia", "Un país o área bajo el control político total o parcial de otro país.")
    )

    private val technologyWords = listOf(
        Word("9", "Algoritmo", "Un proceso o conjunto de reglas a seguir en cálculos."),
        Word("10", "Base de Datos", "Un conjunto estructurado de datos almacenados en una computadora."),
        Word("11", "Red", "Un grupo de dos o más sistemas informáticos vinculados entre sí."),
        Word("12", "Inteligencia Artificial", "Simulación de procesos de inteligencia humana por máquinas.")
    )

    private val _themes = MutableStateFlow(
        listOf(
            Theme("t1", "Ciencia", scienceWords),
            Theme("t2", "Historia", historyWords),
            Theme("t3", "Tecnología", technologyWords)
        )
    )

    override val themes: Flow<List<Theme>> = _themes.asStateFlow()

    override suspend fun addTheme(theme: Theme) {
        _themes.update { currentList ->
            currentList + theme
        }
    }

    override suspend fun updateTheme(theme: Theme) {
        _themes.update { currentList ->
            currentList.map { if (it.id == theme.id) theme else it }
        }
    }

    override suspend fun deleteTheme(themeId: String) {
        _themes.update { currentList ->
            currentList.filter { it.id != themeId }
        }
    }

    override suspend fun addWord(themeId: String, word: Word) {
        _themes.update { currentList ->
            currentList.map { theme ->
                if (theme.id == themeId) {
                    theme.copy(words = theme.words + word)
                } else {
                    theme
                }
            }
        }
    }

    override suspend fun updateWord(themeId: String, word: Word) {
        _themes.update { currentList ->
            currentList.map { theme ->
                if (theme.id == themeId) {
                    theme.copy(words = theme.words.map { if (it.id == word.id) word else it })
                } else {
                    theme
                }
            }
        }
    }

    override suspend fun deleteWord(themeId: String, wordId: String) {
        _themes.update { currentList ->
            currentList.map { theme ->
                if (theme.id == themeId) {
                    theme.copy(words = theme.words.filter { it.id != wordId })
                } else {
                    theme
                }
            }
        }
    }
}
