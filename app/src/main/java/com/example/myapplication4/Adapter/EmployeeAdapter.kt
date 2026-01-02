package com.example.myapplication4.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication4.model.EmployeeDetails
import com.example.myapplication4.databinding.EmployeeDetailsBinding

class employeeAdapter(val list : List<EmployeeDetails>) : RecyclerView.Adapter<employeeAdapter.ViewHolder>() {


    class ViewHolder(binding:EmployeeDetailsBinding) : RecyclerView.ViewHolder(binding.root){

        val name = binding.name
        val empPost = binding.post
        val empPostType = binding.postType
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        val binding = EmployeeDetailsBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return ViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val dataList = list[position]

        holder.name.setText(dataList.name)
        holder.empPost.setText(dataList.empPost)
        holder.empPostType.setText(dataList.empPostType)

    }

}