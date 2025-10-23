package com.roman.semana09.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.roman.semana09.data.model.Instructor
import kotlinx.coroutines.flow.Flow

@Dao
interface InstructorDao {

    @Insert
    suspend fun insert(instructor: Instructor): Long

    @Delete
    suspend fun delete(instructor: Instructor)

    @Query("SELECT * FROM instructor ORDER BY apellido ASC")
    fun getAllInstructors(): Flow<List<Instructor>>
}