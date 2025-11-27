package com.isetr.menufragapp.ui.ajout

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Observer
import com.isetr.menufragapp.EtudiantApplication
import com.isetr.menufragapp.data.Etudiant
import com.isetr.menufragapp.databinding.FragmentAjoutEtudiantBinding
import com.isetr.menufragapp.ui.UiState
import com.isetr.menufragapp.viewModel.EtudiantViewModel
import com.isetr.menufragapp.viewModel.EtudiantViewModelFactory

class AjoutEtudiantFragment : Fragment() {

    private var _binding: FragmentAjoutEtudiantBinding? = null
    private val binding get() = _binding!!

    private val etudiantViewModel: EtudiantViewModel by activityViewModels {
        EtudiantViewModelFactory((requireActivity().application as EtudiantApplication).repository)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAjoutEtudiantBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.boutonAjouter.setOnClickListener {
            ajouterEtudiant()
        }

        observeAddResult()
    }

    private fun observeAddResult() {
        etudiantViewModel.addResult.observe(viewLifecycleOwner, Observer { state ->
            when (state) {
                is UiState.Loading -> {
                    binding.boutonAjouter.isEnabled = false
                    binding.progressBar.visibility = View.VISIBLE
                }
                is UiState.Success -> {
                    binding.boutonAjouter.isEnabled = true
                    binding.progressBar.visibility = View.GONE
                    Toast.makeText(requireContext(), "Étudiant ajouté avec succès!", Toast.LENGTH_SHORT).show()
                    clearFields()
                    etudiantViewModel.resetAddResult() // Reset state
                }
                is UiState.Error -> {
                    binding.boutonAjouter.isEnabled = true
                    binding.progressBar.visibility = View.GONE
                    Toast.makeText(requireContext(), state.message, Toast.LENGTH_LONG).show()
                    etudiantViewModel.resetAddResult() // Reset state
                }
                else -> {
                    binding.boutonAjouter.isEnabled = true
                    binding.progressBar.visibility = View.GONE
                }
            }
        })
    }

    private fun ajouterEtudiant() {
        val cin = binding.editTextCin.text.toString().trim()
        val nom = binding.editTextNom.text.toString().trim()
        val prenom = binding.editTextPrenom.text.toString().trim()
        val classe = binding.editTextClasse.text.toString().trim()
        val email = binding.editTextMail.text.toString().trim()

        var hasError = false
        if (cin.isBlank()) {
            binding.inputLayoutCin.error = "CIN obligatoire"
            hasError = true
        } else {
            binding.inputLayoutCin.error = null
        }

        if (nom.isBlank()) {
            binding.inputLayoutNom.error = "Nom obligatoire"
            hasError = true
        } else {
            binding.inputLayoutNom.error = null
        }

        if (prenom.isBlank()) {
            binding.inputLayoutPrenom.error = "Prénom obligatoire"
            hasError = true
        } else {
            binding.inputLayoutPrenom.error = null
        }

        if (classe.isBlank()) {
            binding.inputLayoutClasse.error = "Classe obligatoire"
            hasError = true
        } else {
            binding.inputLayoutClasse.error = null
        }

        if (email.isBlank() || !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.inputLayoutMail.error = "Email invalide"
            hasError = true
        } else {
            binding.inputLayoutMail.error = null
        }

        if (hasError) return

        val nouvelEtudiant = Etudiant(cin = cin, nom = nom, prenom = prenom, classe = classe, email = email)
        etudiantViewModel.addNewEtudiant(nouvelEtudiant)
    }

    private fun clearFields() {
        binding.editTextCin.text?.clear()
        binding.editTextNom.text?.clear()
        binding.editTextPrenom.text?.clear()
        binding.editTextClasse.text?.clear()
        binding.editTextMail.text?.clear()
        binding.inputLayoutCin.error = null
        binding.inputLayoutNom.error = null
        binding.inputLayoutPrenom.error = null
        binding.inputLayoutClasse.error = null
        binding.inputLayoutMail.error = null
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
