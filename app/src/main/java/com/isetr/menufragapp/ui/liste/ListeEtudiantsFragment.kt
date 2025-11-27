package com.isetr.menufragapp.ui.liste

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Observer
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.isetr.menufragapp.EtudiantApplication
import com.isetr.menufragapp.R
import com.isetr.menufragapp.data.Etudiant
import com.isetr.menufragapp.databinding.FragmentListeEtudiantsBinding
import com.isetr.menufragapp.ui.UiState
import com.isetr.menufragapp.viewModel.EtudiantViewModel
import com.isetr.menufragapp.viewModel.EtudiantViewModelFactory

class ListeEtudiantsFragment : Fragment() {
    private var _binding: FragmentListeEtudiantsBinding? = null
    private val binding get() = _binding!!
    private lateinit var etudiantAdapter: EtudiantAdapter
    private val etudiantViewModel: EtudiantViewModel by activityViewModels {
        EtudiantViewModelFactory((requireActivity().application as EtudiantApplication).repository)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentListeEtudiantsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        etudiantAdapter = EtudiantAdapter(mutableListOf()) { etudiant ->
            etudiantViewModel.etudiantSelectionne.value = etudiant
            findNavController().navigate(R.id.action_nav_liste_etudiants_to_nav_detail_etudiant)
        }
        binding.recyclerViewEtudiants.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = etudiantAdapter
        }
    }

    private fun observeViewModel() {
        etudiantViewModel.etudiantListState.observe(viewLifecycleOwner, Observer { state ->
            when (state) {
                is UiState.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                    binding.recyclerViewEtudiants.visibility = View.GONE
                    binding.textError.visibility = View.GONE
                }
                is UiState.Success -> {
                    binding.progressBar.visibility = View.GONE
                    if (state.data.isNotEmpty()) {
                        binding.recyclerViewEtudiants.visibility = View.VISIBLE
                        binding.textError.visibility = View.GONE
                        etudiantAdapter.updateList(state.data.toMutableList())
                    } else {
                        binding.recyclerViewEtudiants.visibility = View.GONE
                        binding.textError.visibility = View.VISIBLE
                        binding.textError.text = "Aucun étudiant trouvé."
                    }
                }
                is UiState.Error -> {
                    binding.progressBar.visibility = View.GONE
                    binding.recyclerViewEtudiants.visibility = View.GONE
                    binding.textError.visibility = View.VISIBLE
                    binding.textError.text = state.message
                }
            }
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}



