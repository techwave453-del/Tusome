package com.example.tusome.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tusome.R
import com.example.tusome.data.repository.CbcRepository
import com.example.tusome.ui.StrandDetailActivity
import com.example.tusome.ui.adapters.StrandAdapter

class StrandsFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_strands, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rvStrandsList: RecyclerView = view.findViewById(R.id.rvStrandsList)
        val grade = CbcRepository.learnerProfile.currentGrade
        val strands = CbcRepository.getStrandsForArea(grade, LEARNING_AREA_ID)

        val adapter = StrandAdapter(strands) { strand ->
            startActivity(StrandDetailActivity.intent(requireContext(), grade, LEARNING_AREA_ID, strand.id))
        }

        rvStrandsList.layoutManager = LinearLayoutManager(requireContext())
        rvStrandsList.adapter = adapter
    }

    private companion object {
        const val LEARNING_AREA_ID = "agriculture"
    }
}
