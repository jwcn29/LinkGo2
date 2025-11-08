package com.linkgo.presentation.feature.driver_inbox;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.linkgo.R;

import java.util.ArrayList;
import java.util.List;

public class DriverInboxFragment extends Fragment {

    private DriverInboxViewModel vm;
    private RecyclerView rvInbox;
    private ProgressBar progress;
    private LinearLayout layoutEmpty;
    private SwipeRefreshLayout swipeRefresh;
    private FloatingActionButton fabRefresh;
    private DriverInboxAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_driver_inbox, container, false);
        initViews(v);
        setupToolbar(v);
        setupRecycler();
        setupViewModel();
        setupListeners();
        loadInbox();
        return v;
    }

    private void initViews(@NonNull View v) {
        rvInbox = v.findViewById(R.id.rvDriverInbox);
        progress = v.findViewById(R.id.progressDriverInbox);
        layoutEmpty = v.findViewById(R.id.layoutEmpty);
        swipeRefresh = v.findViewById(R.id.swipeRefresh);
        fabRefresh = v.findViewById(R.id.fabRefresh);
    }

    private void setupToolbar(@NonNull View v) {
        MaterialToolbar toolbar = v.findViewById(R.id.toolbar_driver);
        if (toolbar != null) {
            toolbar.setNavigationOnClickListener(view ->
                    NavHostFragment.findNavController(this).popBackStack());
        }
    }

    private void setupRecycler() {
        rvInbox.setLayoutManager(new LinearLayoutManager(requireContext()));
        adapter = new DriverInboxAdapter(new ArrayList<>());
        rvInbox.setAdapter(adapter);
    }

    private void setupViewModel() {
        vm = new ViewModelProvider(this).get(DriverInboxViewModel.class);
        vm.getRides().observe(getViewLifecycleOwner(), this::applyData);
    }

    private void setupListeners() {
        swipeRefresh.setOnRefreshListener(this::loadInbox);
        fabRefresh.setOnClickListener(v -> loadInbox());
    }

    private void loadInbox() {
        toggleLoading(true);
        vm.loadRides();
    }

    private void applyData(@Nullable List<DriverRide> rides) {
        swipeRefresh.setRefreshing(false);
        toggleLoading(false);

        boolean empty = (rides == null || rides.isEmpty());
        if (empty) {
            showEmptyState(true);
            adapter.submitList(new ArrayList<>());
        } else {
            showEmptyState(false);
            adapter.submitList(rides);
        }
    }

    private void toggleLoading(boolean loading) {
        progress.setVisibility(loading ? View.VISIBLE : View.GONE);
        if (loading) {
            layoutEmpty.setVisibility(View.GONE);
            rvInbox.setVisibility(View.GONE);
        }
    }

    private void showEmptyState(boolean show) {
        layoutEmpty.setVisibility(show ? View.VISIBLE : View.GONE);
        rvInbox.setVisibility(show ? View.GONE : View.VISIBLE);
    }
}
