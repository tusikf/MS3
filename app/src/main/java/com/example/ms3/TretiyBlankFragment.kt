package com.example.ms3

import androidx.fragment.app.viewModels
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import com.example.ms3.databinding.FragmentSecondBlankBinding
import com.example.ms3.databinding.FragmentTretiyBlankBinding

class TretiyBlankFragment : Fragment() {
//    companion object {
//        fun newInstance() = TretiyBlankFragment()
//    }

    private var _binding: FragmentTretiyBlankBinding? = null
    private val binding get() = _binding!!


    private val viewModel: TretiyBlankViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // TODO: Use the ViewModel
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding= FragmentTretiyBlankBinding.inflate(inflater,container,false)

        // Inflate the layout for this fragment
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val app = requireActivity().application as App
        val userDao = app.db1.userDao()

        binding.bdtext.text = userDao.getAll().toString()


        binding.buttonadd.setOnClickListener {
            viewModel.onAddBtn()
        }

        binding.buttonupdate.setOnClickListener {
            viewModel.onUpdateBtn()
        }

        binding.buttondelete.setOnClickListener {
            viewModel.onDeleteBtn()
        }

//        lifecycleScope.launchWhenCreated {
//            viewModel.allUsers
//                .collect { users: List<User> ->
//                    binding.bdtext.text = users.joinToString(separator = "\r\n")
//                }
//        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}