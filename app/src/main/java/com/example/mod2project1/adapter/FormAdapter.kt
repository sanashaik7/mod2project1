package com.example.mod2project1.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.TextView
import androidx.core.widget.doAfterTextChanged
import androidx.recyclerview.widget.RecyclerView
import com.example.mod2project1.R
import com.example.mod2project1.model.FormField

class FormAdapter(
    private val fields: List<FormField>,
    private val listener: FormSubmitListener
) : RecyclerView.Adapter<FormAdapter.FormViewHolder>() {

    private val fieldValues = mutableMapOf<FormField, String>()

    interface FormSubmitListener {
        fun onFormFieldChanged(field: FormField, value: String)
    }

    inner class FormViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val label: TextView = view.findViewById(R.id.fieldLabel)
        val editText: EditText = view.findViewById(R.id.fieldEditText)

        fun bind(field: FormField) {
            label.text = if (field.isRequired) "${field.label} *" else field.label
            editText.hint = field.hint ?: ""
            editText.setText(fieldValues[field] ?: "")

            editText.doAfterTextChanged {
                val value = it.toString()
                fieldValues[field] = value
                listener.onFormFieldChanged(field, value)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FormViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_form_field, parent, false)
        return FormViewHolder(view)
    }

    override fun onBindViewHolder(holder: FormViewHolder, position: Int) {
        holder.bind(fields[position])
    }

    override fun getItemCount() = fields.size

    fun getFormData(): Map<FormField, String> = fieldValues
}
