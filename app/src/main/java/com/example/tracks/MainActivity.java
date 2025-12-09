package com.example.tracks;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNavigationView;


    private void gotoLoginFragment()
    {
        FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
        ft . replace(R.id.frameLayout,new LoginFragment()) ;
        ft . commit();
    }

    private void gotoAdminFragment()
    {
        FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
        ft . replace(R.id.frameLayout,new AdminFragment()) ;
        ft.addToBackStack(null);
        ft . commit();
    }

    //  دالة تنقل عامة لأي Fragment + BackStack
    public void pushFragment(Fragment fragment) {
        bottomNavigationView.setVisibility(View.VISIBLE);

        FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
        ft.replace(R.id.frameLayout, fragment);
        ft.addToBackStack(null);
        ft.commit();
    }

    // 🔹 Getter للـ BottomNavigation
    public BottomNavigationView getBottomNavigationView() {
        return bottomNavigationView;
    }
}
