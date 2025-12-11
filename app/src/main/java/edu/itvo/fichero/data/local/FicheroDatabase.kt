package edu.itvo.fichero.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import edu.itvo.fichero.data.local.dao.ThemeDao
import edu.itvo.fichero.data.local.dao.WordDao
import edu.itvo.fichero.data.local.entity.ThemeEntity
import edu.itvo.fichero.data.local.entity.WordEntity

@Database(
    entities = [ThemeEntity::class, WordEntity::class],
    version = 1,
    exportSchema = false
)
abstract class FicheroDatabase : RoomDatabase() {
    abstract fun themeDao(): ThemeDao
    abstract fun wordDao(): WordDao
}
