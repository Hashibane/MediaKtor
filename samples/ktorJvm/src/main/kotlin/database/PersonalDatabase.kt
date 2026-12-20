package database

import exceptions.DatabaseException
import models.PersonalModel

class PersonalDatabase(val connectionString: String) {
    private var items: MutableList<PersonalModel> = mutableListOf()

    fun addPersonal(item: PersonalModel) {
        if (items.map { it.mail }.contains(item.mail)) {
            throw DatabaseException("Mail already registered")
        }

        val newUser = item.copy(id=items.maxOf { it.id ?: 0} + 1)

        items.add(newUser)
    }

    fun getPersonal(id: Int): PersonalModel? {
        return items.find { it.id == id }
    }

    fun editPersonal(newData: PersonalModel) {
        items.find { it.id == newData.id }?.apply {
            age = newData.age
            mail = newData.mail
            userId = newData.userId
        }
    }

    fun deletePersonal(id: Int) {
        items.removeIf { it.id == id }
    }
}