package com.example.faithapp.data

import android.content.Context
import android.widget.Toast
import androidx.navigation.NavHostController
import com.example.faithapp.models.user
import com.example.faithapp.navigation.ROUTE_DASHBOARD
import com.example.faithapp.navigation.ROUTE_LOGIN
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class AuthViewModel(var navController: NavHostController, var context: Context) {
    var mAuth: FirebaseAuth = FirebaseAuth.getInstance()

    fun signup(username: String, email: String, confirm: String, pass: String) {
        if (username.isBlank() || email.isBlank() || confirm.isBlank() || pass.isBlank()) {
            Toast.makeText(context, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            return
        }
        if (pass != confirm) {
            Toast.makeText(context, "Passwords do not match", Toast.LENGTH_SHORT).show()
            return
        }
        if (pass.length < 6) {
            Toast.makeText(context, "Password should be at least 6 characters", Toast.LENGTH_SHORT)
                .show()
            return
        }

        mAuth.createUserWithEmailAndPassword(email, pass)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val userid = mAuth.currentUser?.uid ?: ""
                    val userdata = user(username, email, pass, confirm, userid)
                    val regRef =
                        FirebaseDatabase.getInstance().getReference().child("Users/$userid")

                    regRef.setValue(userdata).addOnCompleteListener { databaseTask ->
                        if (databaseTask.isSuccessful) {
                            Toast.makeText(
                                context,
                                "Account created successfully!",
                                Toast.LENGTH_SHORT
                            ).show()
                            navController.navigate(ROUTE_LOGIN)
                        } else {
                            val dbError =
                                databaseTask.exception?.message ?: "Unknown database error"
                            Toast.makeText(context, "Database Error: $dbError", Toast.LENGTH_LONG)
                                .show()
                        }
                    }
                } else {
                    val authError = task.exception?.message ?: "Unknown registration error"
                    Toast.makeText(context, "Registration Failed: $authError", Toast.LENGTH_LONG)
                        .show()
                }
            }
    }

    fun login(email: String, pass: String) {
        mAuth.signInWithEmailAndPassword(email, pass)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    Toast.makeText(context, "Login Successful", Toast.LENGTH_LONG).show()
                    navController.navigate(ROUTE_DASHBOARD)
                } else {
                    Toast.makeText(context, "${task.exception?.message}", Toast.LENGTH_LONG).show()
                    navController.navigate(ROUTE_LOGIN)
                }
            }
    }
}