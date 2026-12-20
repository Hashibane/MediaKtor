package database

import exceptions.DatabaseException
import models.UserModel

class UserDatabase(val connectionString: String) {
    private var items: MutableList<UserModel> = mutableListOf()

    fun addUser(item: UserModel) {
        if (items.map { it.username }.contains(item.username))
            throw DatabaseException("Username already registered")

        val newUser = UserModel(
            items.maxOf { it.id ?: 0 } + 1,
            item.username,
        )

        items.add(newUser)
    }

    fun getUser(id: Int): UserModel? {
        return items.find { it.id == id }
    }

    fun editUser(newData: UserModel) {
        items.find { it.id == newData.id }?.apply {
            username = newData.username
        }
    }

    fun deleteUser(id: Int) {
        items.removeIf { it.id == id }
    }

}