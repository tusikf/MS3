package com.example.ms3

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


//@HiltViewModel
class TretiyBlankViewModel @Inject constructor(private val userDao: UserDao) : ViewModel() {
    // TODO: Implement the ViewModel


    val allUsers: StateFlow<List<User>> = this.userDao.getAll() as StateFlow<List<User>>

    fun onAddBtn(){
        val size: Int = allUsers.value.size
        viewModelScope.launch {
            userDao.insert(
                user = User(
                    id = 1,
                    firstName = "Name $size",
                    lastName = "Lastname $size",
                    age = size
                )
            )
        }
    }

    fun onUpdateBtn(){

    }

    fun onDeleteBtn(){

    }
}