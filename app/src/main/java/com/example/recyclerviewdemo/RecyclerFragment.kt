package com.example.recyclerviewdemo

import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.recyclerviewdemo.databinding.FragmentRecyclerBinding


class RecyclerFragment : Fragment() {

    interface RecyclerFragListener{
        fun addButtonClick()
        fun itemClick(id:Int)
    }

    lateinit var binding: FragmentRecyclerBinding

    lateinit var adapter: EmployeeRecyclerAdapter
    var ownerActivity: RecyclerFragListener? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)
        try {
            ownerActivity = context as RecyclerFragListener
            Log.i("SOUT","RecyclerFragListener implemented successfully!")
        } catch (e: Exception){
            Log.e("SOUT","FAILED: RecyclerFragListener NOT implemented: ${e.message}")
        }
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        adapter = EmployeeRecyclerAdapter(DataManager.employees,{

            DataManager.deleteEmployee(it)
            adapter.notifyDataSetChanged()
        },{ employee ->
            ownerActivity?.itemClick(employee.id)
        })
    }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentRecyclerBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvEmployees.layoutManager = LinearLayoutManager(requireContext())
        binding.rvEmployees.addItemDecoration(SpaceItemDecoration(20))
        binding.rvEmployees.adapter = adapter

        binding.fabAdd.setOnClickListener {
            ownerActivity?.addButtonClick()

        }


    }

    override fun onResume() {
        super.onResume()
        adapter.notifyDataSetChanged()
    }

}