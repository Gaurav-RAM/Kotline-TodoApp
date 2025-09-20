package com.example.todoapp.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import com.example.todoapp.databinding.FragmentAddTodoPopupBinding
import com.example.todoapp.utils.TodoData
import com.google.android.material.textfield.TextInputEditText

class AddTodoPopupFragment : DialogFragment() {

    private lateinit var binding: FragmentAddTodoPopupBinding
    private lateinit var listener: OnDialogNextBtnClickListener

    private var toDoData : TodoData? = null

    fun setListener(listener: OnDialogNextBtnClickListener) {
        this.listener = listener
    }

    companion object{
        const val Tag = "AddTodoPopupFragment"

        @JvmStatic
        fun newInstance(taskId: String,  task: String) = AddTodoPopupFragment().apply {
            arguments = Bundle().apply {
                putString("taskId" , taskId)
                putString("task"  , task)
            }
        }
    }



    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentAddTodoPopupBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        if (arguments != null){
            toDoData = TodoData(
                arguments?.getString("taskId").toString(),
                arguments?.getString("task").toString())
        }

        binding.todoEt.setText(toDoData?.task)

        registerEvents()
    }

    private fun registerEvents() {
        binding.todoNextBtn.setOnClickListener {
            val todoTask = binding.todoEt.text.toString()
            if (todoTask.isNotEmpty()) {
                if(toDoData == null){
                listener.saveTask(todoTask, binding.todoEt)
                }else{
                    toDoData?.task = todoTask
                 listener.updateTask(toDoData!! , binding.todoEt)
                }

            } else {
                Toast.makeText(context, "Please type some task", Toast.LENGTH_SHORT).show()
            }
        }

        binding.todoClose.setOnClickListener {
            dismiss()
        }
    }

    interface OnDialogNextBtnClickListener {
        fun saveTask(todoTask: String, todoEdit: TextInputEditText)
         fun updateTask(toDoData: TodoData, todoEdit: TextInputEditText)

    }
}
