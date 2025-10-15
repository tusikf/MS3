package com.example.ms3

import android.content.SharedPreferences
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.ms3.databinding.FragmentFirstBlankBinding
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [FirstBlankFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class FirstBlankFragment : Fragment() {

    companion object {
        fun newInstance() = FirstBlankFragment()
    }
    private var _binding: FragmentFirstBlankBinding? = null
    private val binding get() = _binding!!
    private lateinit var sp: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // TODO: Use the ViewModel
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFirstBlankBinding.inflate(inflater, container, false)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val sp = getAppPreferences("msuser", 0)
        sp.edit().putString("EMAIL", "-9").apply()

        if (sp.getString("EMAIL", "-9") =="-9") {
            var email = binding.email.text.toString()
            var password = binding.password.text.toString()
            Toast.makeText(requireContext(), "vetka if -9 yes", Toast.LENGTH_LONG).show()

            binding.buttonvhod.setOnClickListener {
                if (binding.email.text?.isEmpty() == true || binding.email.text?.contains("@") == false) {
                    Toast.makeText(requireContext(), "Проверьте поле e-mail", Toast.LENGTH_LONG).show()
                } else if (binding.password.text?.isEmpty() == true || binding.password.length()<6 == true) {
                    Toast.makeText(requireContext(), "Пароль не может быть меньше 6 символов", Toast.LENGTH_LONG).show()
                } else {
                    val db = Firebase.firestore
                    db.collection("users")
                        .get()
                        .addOnSuccessListener { result ->

                            for (document in result) {

                                if (document.getString("email") == binding.email.text.toString()) {

                                    if (document.getString("password") == binding.password.text.toString()){
                                        sp.edit().putString("EMAIL", binding.email.text.toString()).apply()
                                        sp.edit().putString("PASSWORD", binding.password.text.toString()).apply()
                                        val roll = document.getString("roll").toString()
                                        sp.edit().putString("ROLL", roll).apply()
                                        Toast.makeText(requireContext(), "Вход выполнен, e-mail: $email  p: $password роль: $roll", Toast.LENGTH_LONG).show()

                                        requireActivity().supportFragmentManager.beginTransaction()
                                            .replace(R.id.container, SecondBlankFragment())
                                            .commit()

                                    }
                                } else {
                                    Toast.makeText(requireContext(), "Такого пользователя не существует в базе", Toast.LENGTH_LONG).show()
                                }
                            }

                        }
                        .addOnFailureListener { exception ->
                            Toast.makeText(requireContext(), "Нет связи с сервером, попробуйте позже", Toast.LENGTH_LONG).show()
                        }



                }

            }

        }

    }

    private fun getAppPreferences(string: String, int: Int): SharedPreferences {
        return requireActivity().getSharedPreferences(string, int)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}
