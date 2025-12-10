package com.example.recyclerviewdemo

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore

class FirebaseManager {

    private val db = Firebase.firestore

    private val _employees = MutableLiveData(mutableListOf<Employee>())

    val employees: LiveData<MutableList<Employee>> get() = _employees

    lateinit var currentUser: FirebaseUser


    init {
        addSnapshotListener()
    }

    fun addSnapshotListener(){

        currentUser = Firebase.auth.currentUser ?: return

        currentUser.email

        db.collection("users").document(currentUser.uid).collection("employees").addSnapshotListener { snapshot,  kanin ->


            if (snapshot != null){
                val tempList = mutableListOf<Employee>()


                // doc(age, name, salary) -> employee("",name,age,salary).copy -> employee(doc.id, name, age, salary)

                for (doc in snapshot.documents){
                    val employee = doc.toObject(Employee::class.java)!!.copy(id = doc.id)

                    tempList.add(employee)
                }

                _employees.value = tempList
            }

        }
    }

    fun addEmployee(name:String, age: Int, salary:Double){
        currentUser = Firebase.auth.currentUser ?: return

        val fields = mapOf(
            "name" to name,
            "age" to age,
            "salary" to salary
        )

        db.collection("users").document(currentUser.uid).collection("employees").add(fields).addOnSuccessListener { documentReference ->
            Log.i("SOUT","added employee to database with id: " + documentReference.id)
        }.addOnFailureListener {
            Log.e("SOUT","failed to add employee to database, error: " + it.message)
        }


    }

    fun getEmployee(id:String): Employee?{

        return employees.value?.find { it.id == id }
    }

    fun updateEmployee(id:String, name:String,age:Int,salary:Double){

        currentUser = Firebase.auth.currentUser ?: return

        val fields = mapOf(
            "name" to name,
            "age" to age,
            "salary" to salary
        )

        db.collection("users").document(currentUser.uid).collection("employees")
            .document(id)
            .update(fields).addOnSuccessListener { documentReference ->
            Log.i("SOUT","updated employee to database with id: $id")
        }.addOnFailureListener {
            Log.e("SOUT","failed to update employee to database, error: " + it.message)
        }
    }

    fun deleteEmployee(id:String){
        currentUser = Firebase.auth.currentUser ?: return
        db.collection("users").document(currentUser.uid).collection("employees").document(id).delete().addOnSuccessListener { documentReference ->
            Log.i("SOUT","deleted employee to database with id: $id")
        }.addOnFailureListener {
            Log.e("SOUT","failed to delete employee to database, error: " + it.message)
        }

    }


}