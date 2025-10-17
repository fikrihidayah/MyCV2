package com.filkom.mycv2.viewmodel

import androidx.lifecycle.ViewModel
import com.filkom.mycv2.data.UserData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class UserViewModel : ViewModel() {
    private val _userList = MutableStateFlow<List<UserData>>(emptyList())
    val userList = _userList.asStateFlow()

    fun addUser(user: UserData) {
        val existingUser = _userList.value.find {
            it.nim == user.nim && it.email.equals(user.email, ignoreCase = true)
        }
        if (existingUser == null) {
            _userList.value = _userList.value + user
        }
    }

    fun findUser(nim: String, nama: String, email: String, password: String): UserData? {
        return _userList.value.find {
            it.nim == nim &&
                    it.nama.equals(nama, ignoreCase = true) &&
                    it.email.equals(email, ignoreCase = true) &&
                    it.password == password
        }
    }

    fun getUser(index: Int): UserData? = _userList.value.getOrNull(index)
}