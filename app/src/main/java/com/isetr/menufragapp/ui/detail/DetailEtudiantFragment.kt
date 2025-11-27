package com.isetr.menufragapp.ui.detail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Observer
import androidx.navigation.fragment.findNavController
import com.isetr.menufragapp.EtudiantApplication
import com.isetr.menufragapp.data.Etudiant
import com.isetr.menufragapp.databinding.FragmentDetailEtudiantBinding
import com.isetr.menufragapp.ui.UiState
import com.isetr.menufragapp.viewModel.EtudiantViewModel
import com.isetr.menufragapp.viewModel.EtudiantViewModelFactory

/**
 * Fragment pour afficher, modifier et supprimer les détails d'un étudiant.
 */
class DetailEtudiantFragment : Fragment() {

    private var _binding: FragmentDetailEtudiantBinding? = null
    private val binding get() = _binding!!

    private val etudiantViewModel: EtudiantViewModel by activityViewModels {
        EtudiantViewModelFactory((requireActivity().application as EtudiantApplication).repository)
    }

    private var currentEtudiant: Etudiant? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailEtudiantBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        observeSelectedEtudiant()
        setupButtons()
        observeUpdateResult()
        observeDeleteResult()
    }

    private fun observeSelectedEtudiant() {
        etudiantViewModel.etudiantSelectionne.observe(viewLifecycleOwner, Observer { etudiant ->
            etudiant?.let {
                currentEtudiant = it
                binding.editTextCin.setText(it.cin)
                binding.editTextNom.setText(it.nom)
                binding.editTextPrenom.setText(it.prenom)
                binding.editTextClasse.setText(it.classe)
                binding.editTextMail.setText(it.email)
            }
        })
    }

    private fun setupButtons() {
        binding.boutonModifier.setOnClickListener {
            updateEtudiant()
        }

        binding.boutonSupprimer.setOnClickListener {
            showDeleteConfirmationDialog()
        }
    }

    private fun updateEtudiant() {
        val cin = binding.editTextCin.text.toString().trim()
        val nom = binding.editTextNom.text.toString().trim()
        val prenom = binding.editTextPrenom.text.toString().trim()
        val classe = binding.editTextClasse.text.toString().trim()
        val email = binding.editTextMail.text.toString().trim()

        if (currentEtudiant != null && cin.isNotBlank() && nom.isNotBlank() && prenom.isNotBlank() && classe.isNotBlank() && email.isNotBlank()) {
            val updatedEtudiant = Etudiant(cin, nom, prenom, classe, email)
            etudiantViewModel.updateEtudiant(currentEtudiant!!.cin, updatedEtudiant)
        } else {
            Toast.makeText(requireContext(), "Tous les champs sont requis", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showDeleteConfirmationDialog() {
        AlertDialog.Builder(requireContext())
            .setTitle("Confirmer la suppression")
            .setMessage("Êtes-vous sûr de vouloir supprimer cet étudiant ?")
            .setPositiveButton("Supprimer") { _, _ ->
                currentEtudiant?.let { etudiantViewModel.deleteEtudiant(it.cin) }
            }
            .setNegativeButton("Annuler", null)
            .show()
    }

    private fun observeUpdateResult() {
        etudiantViewModel.updateResult.observe(viewLifecycleOwner, Observer { state ->
            when (state) {
                is UiState.Loading -> setLoadingState(true)
                is UiState.Success -> {
                    setLoadingState(false)
                    Toast.makeText(requireContext(), "Étudiant mis à jour!", Toast.LENGTH_SHORT).show()
                    etudiantViewModel.resetUpdateResult()
                    findNavController().navigateUp()
                }
                is UiState.Error -> {
                    setLoadingState(false)
                    Toast.makeText(requireContext(), state.message, Toast.LENGTH_LONG).show()
                    etudiantViewModel.resetUpdateResult()
                }
                else -> setLoadingState(false)
            }
        })
    }

    private fun observeDeleteResult() {
        etudiantViewModel.deleteResult.observe(viewLifecycleOwner, Observer { state ->
            when (state) {
                is UiState.Loading -> setLoadingState(true)
                is UiState.Success -> {
                    setLoadingState(false)
                    Toast.makeText(requireContext(), state.data, Toast.LENGTH_SHORT).show()
                    etudiantViewModel.resetDeleteResult()
                    findNavController().navigateUp()
                }
                is UiState.Error -> {
                    setLoadingState(false)
                    Toast.makeText(requireContext(), state.message, Toast.LENGTH_LONG).show()
                    etudiantViewModel.resetDeleteResult()
                }
                else -> setLoadingState(false)
            }
        })
    }

    private fun setLoadingState(isLoading: Boolean) {
        binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        binding.boutonModifier.isEnabled = !isLoading
        binding.boutonSupprimer.isEnabled = !isLoading
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
        etudiantViewModel.etudiantSelectionne.value = null
    }
}
