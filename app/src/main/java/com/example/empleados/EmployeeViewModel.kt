package com.example.empleados

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.empleados.data.Employee

class EmployeeViewModel : ViewModel() {
    private var nextId = 1L

    private val _employees = mutableStateListOf<Employee>()
    val employees: List<Employee> = _employees

    fun addEmployee(
        fullName: String,
        position: String,
        department: String,
        salary: String,
        hireDate: String
    ): Boolean {
        if (
            fullName.isBlank() ||
            position.isBlank() ||
            department.isBlank() ||
            salary.isBlank() ||
            hireDate.isBlank()
        ) {
            return false
        }

        _employees.add(
            Employee(
                id = nextId++,
                fullName = fullName.trim(),
                position = position.trim(),
                department = department.trim(),
                salary = salary.trim(),
                hireDate = hireDate.trim()
            )
        )
        return true
    }

    fun deleteEmployee(employeeId: Long) {
        _employees.removeAll { it.id == employeeId }
    }
}
