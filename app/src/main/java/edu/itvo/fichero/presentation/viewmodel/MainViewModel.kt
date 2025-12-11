package edu.itvo.fichero.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import edu.itvo.fichero.domain.model.Theme
import edu.itvo.fichero.domain.model.User
import edu.itvo.fichero.domain.model.Word
import edu.itvo.fichero.domain.repository.ContentRepository
import edu.itvo.fichero.domain.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(
    private val userRepository: UserRepository,
    private val contentRepository: ContentRepository
) : ViewModel() {

    val user: StateFlow<User> = userRepository.userFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = User("", "", 0, "")
        )

    val themes: StateFlow<List<Theme>> = contentRepository.themes
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _selectedTheme = MutableStateFlow<Theme?>(null)
    val selectedTheme: StateFlow<Theme?> = _selectedTheme

    private val _selectedWord = MutableStateFlow<Word?>(null)
    val selectedWord: StateFlow<Word?> = _selectedWord

    fun selectTheme(theme: Theme) {
        _selectedTheme.value = theme
    }

    fun selectWord(word: Word) {
        _selectedWord.value = word
    }

    fun clearSelection() {
        _selectedTheme.value = null
        _selectedWord.value = null
    }

    fun updateUser(name: String, email: String, age: Int, theme: String) {
        viewModelScope.launch {
            userRepository.saveUser(User(name, email, age, theme))
        }
    }

    // Theme CRUD
    fun addTheme(name: String) {
        viewModelScope.launch {
            val newTheme = Theme(id = System.currentTimeMillis().toString(), name = name, words = emptyList())
            contentRepository.addTheme(newTheme)
        }
    }

    fun updateTheme(theme: Theme, newName: String) {
        viewModelScope.launch {
            contentRepository.updateTheme(theme.copy(name = newName))
        }
    }

    fun deleteTheme(themeId: String) {
        viewModelScope.launch {
            contentRepository.deleteTheme(themeId)
            if (_selectedTheme.value?.id == themeId) {
                _selectedTheme.value = null
            }
        }
    }

    // Word CRUD
    fun addWord(themeId: String, term: String, description: String) {
        viewModelScope.launch {
            val newWord = Word(id = System.currentTimeMillis().toString(), term = term, description = description)
            contentRepository.addWord(themeId, newWord)
        }
    }

    fun updateWord(themeId: String, word: Word, newTerm: String, newDescription: String) {
        viewModelScope.launch {
            contentRepository.updateWord(themeId, word.copy(term = newTerm, description = newDescription))
        }
    }

    fun deleteWord(themeId: String, wordId: String) {
        viewModelScope.launch {
            contentRepository.deleteWord(themeId, wordId)
            if (_selectedWord.value?.id == wordId) {
                _selectedWord.value = null
            }
        }
    }
}

class MainViewModelFactory(
    private val userRepository: UserRepository,
    private val contentRepository: ContentRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MainViewModel(userRepository, contentRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
