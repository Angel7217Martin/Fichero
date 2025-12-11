package edu.itvo.fichero.data.local.dao

import androidx.room.*
import edu.itvo.fichero.data.local.entity.ThemeEntity
import edu.itvo.fichero.data.local.relation.ThemeWithWords
import kotlinx.coroutines.flow.Flow

@Dao
interface ThemeDao {
    @Transaction
    @Query("SELECT * FROM themes")
    fun getAllThemes(): Flow<List<ThemeWithWords>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTheme(theme: ThemeEntity)

    @Query("DELETE FROM themes WHERE id = :themeId")
    suspend fun deleteTheme(themeId: String)
}
