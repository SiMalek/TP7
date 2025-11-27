package com.isetr.menufragapp.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.isetr.menufragapp.EtudiantApplication
import com.isetr.menufragapp.databinding.FragmentHomeBinding
import com.isetr.menufragapp.viewModel.EtudiantViewModel
import com.isetr.menufragapp.viewModel.EtudiantViewModelFactory

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    private val etudiantViewModel: EtudiantViewModel by activityViewModels {
        EtudiantViewModelFactory((requireActivity().application as EtudiantApplication).repository)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        val root: View = binding.root

        val textView: TextView = binding.textHome
        textView.text = "Bienvenue Home Fragment"
        
        return root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        // Rafraîchir la liste des étudiants chaque fois que l'on revient sur l'accueil
        etudiantViewModel.getAllEtudiants()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}