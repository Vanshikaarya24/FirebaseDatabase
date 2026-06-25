package com.example.firebasedatabase

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.*

class MainActivity : AppCompatActivity() {

    lateinit var database: DatabaseReference

    lateinit var etUid: EditText
    lateinit var etName: EditText
    lateinit var etEmail: EditText

    lateinit var btnInsert: Button
    lateinit var btnUpdate: Button
    lateinit var btnDelete: Button
    lateinit var btnView: Button
    lateinit var btnClear: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        database = FirebaseDatabase.getInstance().getReference("Students")

        etUid = findViewById(R.id.etUid)
        etName = findViewById(R.id.etName)
        etEmail = findViewById(R.id.etEmail)

        btnInsert = findViewById(R.id.btnInsert)
        btnUpdate = findViewById(R.id.btnUpdate)
        btnDelete = findViewById(R.id.btnDelete)
        btnView = findViewById(R.id.btnView)
        btnClear = findViewById(R.id.btnClear)

        btnInsert.setOnClickListener {

            val uid = etUid.text.toString()
            val name = etName.text.toString()
            val email = etEmail.text.toString()

            if (uid.isEmpty() || name.isEmpty() || email.isEmpty()) {

                Toast.makeText(
                    this,
                    "Please fill all fields",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val student = Student(uid, name, email)

                database.child(uid).setValue(student)
                    .addOnSuccessListener {

                        Toast.makeText(
                            this,
                            "Data Inserted Successfully",
                            Toast.LENGTH_SHORT
                        ).show()

                    }
                    .addOnFailureListener {

                        Toast.makeText(
                            this,
                            "Failed",
                            Toast.LENGTH_SHORT
                        ).show()

                    }
            }
        }
        btnUpdate.setOnClickListener {

            val uid = etUid.text.toString()
            val name = etName.text.toString()
            val email = etEmail.text.toString()

            if (uid.isEmpty()) {

                Toast.makeText(
                    this,
                    "Enter UID",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val student = Student(uid, name, email)

                database.child(uid).setValue(student)
                    .addOnSuccessListener {

                        Toast.makeText(
                            this,
                            "Data Updated Successfully",
                            Toast.LENGTH_SHORT
                        ).show()

                    }
                    .addOnFailureListener {

                        Toast.makeText(
                            this,
                            "Update Failed",
                            Toast.LENGTH_SHORT
                        ).show()

                    }
            }
        }
        btnDelete.setOnClickListener {

            val uid = etUid.text.toString()

            if (uid.isEmpty()) {

                Toast.makeText(
                    this,
                    "Enter UID",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                database.child(uid).removeValue()
                    .addOnSuccessListener {

                        Toast.makeText(
                            this,
                            "Data Deleted Successfully",
                            Toast.LENGTH_SHORT
                        ).show()

                    }
                    .addOnFailureListener {

                        Toast.makeText(
                            this,
                            "Delete Failed",
                            Toast.LENGTH_SHORT
                        ).show()

                    }
            }
        }

        btnClear.setOnClickListener {

            etUid.setText("")
            etName.setText("")
            etEmail.setText("")

            Toast.makeText(
                this,
                "Fields Cleared",
                Toast.LENGTH_SHORT
            ).show()
        }
        btnView.setOnClickListener {

            val uid = etUid.text.toString()

            if (uid.isEmpty()) {

                Toast.makeText(
                    this,
                    "Enter UID",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                database.child(uid).get()
                    .addOnSuccessListener {

                        if (it.exists()) {

                            etName.setText(it.child("name").value.toString())
                            etEmail.setText(it.child("email").value.toString())

                            Toast.makeText(
                                this,
                                "Data Found",
                                Toast.LENGTH_SHORT
                            ).show()

                        } else {

                            Toast.makeText(
                                this,
                                "No Data Found",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                    }
                    .addOnFailureListener {

                        Toast.makeText(
                            this,
                            "Failed",
                            Toast.LENGTH_SHORT
                        ).show()

                    }
            }
        }
    }
}