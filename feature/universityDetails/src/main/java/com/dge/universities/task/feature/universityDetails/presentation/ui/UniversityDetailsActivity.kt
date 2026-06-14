package com.dge.universities.task.feature.universityDetails.presentation.ui

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.core.view.updatePadding
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.dge.universities.task.core.navigation.args.UniversityArgs
import com.dge.universities.task.core.navigation.extensions.parcelable
import com.dge.universities.task.feature.universityDetails.databinding.ActivityUniversityDetailsBinding
import com.dge.universities.task.feature.universityDetails.presentation.ui.manipulator.UniversityDetailsActions
import com.dge.universities.task.feature.universityDetails.presentation.ui.manipulator.UniversityDetailsEvents
import com.dge.universities.task.feature.universityDetails.presentation.ui.manipulator.UniversityDetailsViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class UniversityDetailsActivity : AppCompatActivity() {
    private val viewModel by viewModels<UniversityDetailsViewModel>()
    private lateinit var binding: ActivityUniversityDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUniversityDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applyStatusBarPadding()
        setupClickListeners()
        setupObservers()
        intent.parcelable<UniversityArgs>(ARG_UNIVERSITY)?.let { university ->
            bindData(university)
        } ?: run {
            viewModel.onEvent(event = UniversityDetailsEvents.MissingUniversityData)
        }
    }

    private fun setupObservers() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.actions.collect { action ->
                    when (action) {
                        UniversityDetailsActions.CloseScreen -> {
                            finish()
                        }
                    }
                }
            }
        }
    }

    private fun setupClickListeners() {
        binding.btnBack.setOnClickListener {
            viewModel.onEvent(event = UniversityDetailsEvents.BackButtonClicked)
        }
        binding.btnRefresh.setOnClickListener {
            viewModel.onEvent(event = UniversityDetailsEvents.RefreshButtonClicked)
        }
    }

    private fun bindData(university: UniversityArgs) =
        with(binding) {
            tvUniversityName.text = university.name
            tvCountry.text = university.country
            tvState.text = university.stateProvince.orEmpty()
            tvDomain.text = university.domains.joinToString(", ")
            tvWebsite.text = university.webPages.joinToString("\n")
            val hasStateProvince = university.stateProvince.isNullOrEmpty().not()
            tvStateLabel.isVisible = hasStateProvince
            tvState.isVisible = hasStateProvince
            tvStateSpace.isVisible = hasStateProvince
        }

    private fun applyStatusBarPadding() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.updatePadding(top = systemBars.top)
            insets
        }
    }

    companion object {
        const val ARG_UNIVERSITY = "university_arg"

        @JvmStatic
        fun newIntent(
            context: Context,
            university: UniversityArgs,
        ): Intent {
            val intent = Intent(context, UniversityDetailsActivity::class.java)
            intent.putExtra(ARG_UNIVERSITY, university)
            return intent
        }
    }
}
