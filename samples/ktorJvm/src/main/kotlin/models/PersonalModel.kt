package models

import kotlinx.datetime.LocalDateTime

data class PersonalModel(val id: Int?, var age: Int, var mail: String,
                         val registrationDate: LocalDateTime, val isDeleted: Boolean, var userId: Int)