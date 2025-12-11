package edu.itvo.fichero.domain.repository

import edu.itvo.fichero.domain.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    val userFlow: Flow<User>
    suspend fun saveUser(user: User)
    suspend fun updateName(name: String)
    suspend fun updateEmail(email: String)
    suspend fun updateAge(age: Int)
    suspend fun updateFavoriteTheme(theme: String)
}
