package edu.itvo.fichero.data.repository

import edu.itvo.fichero.data.local.DataStoreManager
import edu.itvo.fichero.domain.model.User
import edu.itvo.fichero.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

class UserRepositoryImpl(private val dataStoreManager: DataStoreManager) : UserRepository {

    override val userFlow: Flow<User> = combine(
        dataStoreManager.name,
        dataStoreManager.email,
        dataStoreManager.age,
        dataStoreManager.theme
    ) { name, email, age, theme ->
        User(
            name = name ?: "",
            email = email ?: "",
            age = age ?: 0,
            favoriteTheme = theme ?: ""
        )
    }

    override suspend fun saveUser(user: User) {
        dataStoreManager.saveName(user.name)
        dataStoreManager.saveEmail(user.email)
        dataStoreManager.saveAge(user.age)
        dataStoreManager.saveTheme(user.favoriteTheme)
    }

    override suspend fun updateName(name: String) {
        dataStoreManager.saveName(name)
    }

    override suspend fun updateEmail(email: String) {
        dataStoreManager.saveEmail(email)
    }

    override suspend fun updateAge(age: Int) {
        dataStoreManager.saveAge(age)
    }

    override suspend fun updateFavoriteTheme(theme: String) {
        dataStoreManager.saveTheme(theme)
    }
}
