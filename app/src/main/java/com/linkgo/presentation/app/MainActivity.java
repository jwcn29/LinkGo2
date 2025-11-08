package com.linkgo.presentation.app;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.linkgo.R;

import java.util.HashSet;
import java.util.Set;

public class MainActivity extends AppCompatActivity {

    private AppBarConfiguration appBarConfiguration;
    private NavController navController;
    private PermissionHelper permissionHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1) Toolbar como ActionBar
        MaterialToolbar toolbar = findViewById(R.id.topAppBar);
        setSupportActionBar(toolbar);

        // 2) NavController desde el NavHostFragment
        NavHostFragment navHostFragment =
                (NavHostFragment) getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment);
        if (navHostFragment == null) return;
        navController = navHostFragment.getNavController();

        // 3) Destinos top-level (sin botón "Up")
        appBarConfiguration = new AppBarConfiguration.Builder(
                R.id.homeFragment,
                R.id.profileFragment,
                R.id.settingsFragment
        ).build();

        // 4) Vincular ActionBar con NavController (título y botón Up)
        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);

        // 5) BottomNavigation ↔ NavController
        BottomNavigationView bottomNav = findViewById(R.id.bottom_nav);
        NavigationUI.setupWithNavController(bottomNav, navController);

        // 6) Ocultar BottomNav en pantallas específicas
        Set<Integer> hideBottomNavDestinations = new HashSet<>();
        hideBottomNavDestinations.add(R.id.loginFragment);
        hideBottomNavDestinations.add(R.id.requestRideFragment);
        hideBottomNavDestinations.add(R.id.rideDetailFragment);

        navController.addOnDestinationChangedListener((controller, destination, arguments) -> {
            if (hideBottomNavDestinations.contains(destination.getId())) {
                bottomNav.setVisibility(View.GONE);
            } else {
                bottomNav.setVisibility(View.VISIBLE);
            }
        });

        // 7) Permisos (micrófono, ubicación, notificaciones)
        permissionHelper = new PermissionHelper(this);
        permissionHelper.checkAndRequestPermissions();
    }

    @Override
    public boolean onSupportNavigateUp() {
        return NavigationUI.navigateUp(navController, appBarConfiguration)
                || super.onSupportNavigateUp();
    }
}
