package com.example.myapplication4.view

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication4.Adapter.employeeAdapter
import com.example.myapplication4.R
import com.example.myapplication4.databinding.ActivityMainBinding
import com.example.myapplication4.model.EmployeeDetails

class MainActivity : AppCompatActivity() {

    private lateinit var binding : ActivityMainBinding
    val employeeList = mutableListOf<EmployeeDetails>()

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        employeeList.add(EmployeeDetails("Arun","Android developer","Developer"))
        employeeList.add(EmployeeDetails("NIRAV","UI/UX designer","Designer"))
        employeeList.add(EmployeeDetails("AJAY","Product Manager","Manager"))
        employeeList.add(EmployeeDetails("VIKAS","Front end developer","developer"))
        employeeList.add(EmployeeDetails("VISHAL","Data scientist","Data scientist"))


        binding.employeeRv.layoutManager = LinearLayoutManager(applicationContext)
        binding.employeeRv.adapter = employeeAdapter(employeeList)
    }
}