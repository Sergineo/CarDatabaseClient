package com.example.mydatabaseclientproject.presenter.ui.utils

private val REGISTER_NUMBER_REGEX =
    Regex("^[АВЕКМНОРСТУХ]\\d{3}[АВЕКМНОРСТУХ]{2}\\d{2,3}$")

private val CLASS_CAR_REGEX =
    Regex("ABCDEFSMJ")

fun validateField(value: String?): Boolean{
    return value!!.isEmpty() || !Regex(" ").matches(value)
}
fun validateFabricReleaseCar(value: String?): Boolean{
    return value!!.all{ it.isDigit() } && value.length == 4
}
fun validateClassCar(value: String?): Boolean{
    return value?.let { CLASS_CAR_REGEX.matches(it) } ?: false
}
fun validatePowerCar(value: String?): Boolean{
    return value!!.all{ it.isDigit() }
}
fun validateRegisterNumber(value: String?): Boolean {
    return value?.let{ REGISTER_NUMBER_REGEX.matches(it) } ?: false
}