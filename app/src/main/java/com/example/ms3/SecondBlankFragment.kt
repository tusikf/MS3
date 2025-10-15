package com.example.ms3

import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.ms3.databinding.FragmentSecondBlankBinding
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.IOException



// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"
private const val BASE_URL = "https://api.thecatapi.com/v1/images/search"

/**
 * A simple [Fragment] subclass.
 * Use the [SecondBlankFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class SecondBlankFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    private var _binding: FragmentSecondBlankBinding? = null
    private val binding get() = _binding!!


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding= FragmentSecondBlankBinding.inflate(inflater,container,false)

        // Inflate the layout for this fragment
        return binding.root
    }

    //Создаем метод для выполнения запроса в фоновом потоке:

    suspend fun fetchApiResponse(myurl: String): String {
        return withContext(Dispatchers.IO) { // Выполняем запрос в фоновом потоке
            val client = OkHttpClient()
            val request = Request.Builder()
                .url(myurl) // Здесь подставь нужный адрес
                .build()

            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) throw IOException("Unexpected code ${response.code}")
                response.body?.string() ?: "" // Возвращаем содержимое тела ответа
            }
        }
    }

    // Функция для формировани запроса с параметрами
    fun createUrlWithParams(baseUrl: String, params: Map<String, String>): String {
        val uriBuilder = Uri.Builder()
            .encodedPath(baseUrl)

        for ((key, value) in params) {
            uriBuilder.appendQueryParameter(key, value)
        }

        return uriBuilder.build().toString()
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.buttonload.setOnClickListener {
            // Пример использования
            val baseUrl = BASE_URL
            val parameters = mapOf(
                // ЗДЕСЬ ПЕРЕЧИСЛЯЕМ ПАРАМЕТРЫ ЗАПРОСА
                "limit" to "1"
            )
            val fullUrl = createUrlWithParams(baseUrl, parameters)
            Log.d("URL_WITH_PARAMS", fullUrl)
            // Далее формируем запрос с новым URL
            lifecycleScope.launchWhenCreated { // Жизненный цикл активити
                try {
                    val result = fetchApiResponse(fullUrl)
                    Log.d("API_RESPONSE", result)

                    val gson = Gson()
                    // Десериализуем JSON-массив в список объектов Otvet
                    val type = object : TypeToken<List<Otvet>>() {}.type
                    val newResult: List<Otvet> = gson.fromJson(result, type)

                    if (newResult.isNotEmpty()) {
                        // Берем первый элемент списка и извлекаем нужные данные
                        val firstItem = newResult[0]
                        binding.secondtext.text = "ID: ${firstItem.id}, URL: ${firstItem.url}, Width: ${firstItem.width}, Height: ${firstItem.height}"
                    } else {
                        binding.secondtext.text = "Список пуст"
                    }
                    //binding.secondtext.text = result.toString()
                    //binding.secondtext.text = newresult[0].toString()
                    //Log.d("CONVERTER-RESULT", newresult[0].toString())
                } catch (e: Exception) {
                    Log.e("API_ERROR", e.localizedMessage)
                }
            }

        }

        binding.buttonnext.setOnClickListener {
            requireActivity().supportFragmentManager.beginTransaction()
                .replace(R.id.container, TretiyBlankFragment())
                .addToBackStack(null)
                .commit()
        }

    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment SecondBlankFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            SecondBlankFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}