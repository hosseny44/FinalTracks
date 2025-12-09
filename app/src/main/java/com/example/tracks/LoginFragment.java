package com.example.tracks;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;

public class LoginFragment extends Fragment {

    private EditText etUsername, etPassword;
    private TextView tvSignupLink, tvForgotpassword;
    private Button btnLogin, btnGoAdmin;
    private FirebaseServices fbs;

    public LoginFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_login, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // ربط الـ views بالـ XML
        etUsername = view.findViewById(R.id.etUsernameLogin);
        etPassword = view.findViewById(R.id.etPasswordLogin);
        btnLogin = view.findViewById(R.id.btnLoginLogin);
        tvSignupLink = view.findViewById(R.id.tvSignupLogin);
        tvForgotpassword = view.findViewById(R.id.tvForgotPasswordLogin);
        btnGoAdmin = view.findViewById(R.id.btnGoAdmin);

        // روابط TextViews
        tvForgotpassword.setOnClickListener(v -> gotoForgotPasswordFragment());
        tvSignupLink.setOnClickListener(v -> gotoSignupFragment());

        // زر تسجيل الدخول
        btnLogin.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(getActivity(), "Some fields are empty!", Toast.LENGTH_SHORT).show();
                return;
            }

            fbs = FirebaseServices.getInstance();
            fbs.getAuth().signInWithEmailAndPassword(username, password)
                    .addOnCompleteListener(getActivity(), task -> {
                        if (task.isSuccessful()) {
                            Toast.makeText(getActivity(), "You have successfully logged in!", Toast.LENGTH_SHORT).show();
                            getActivity().getSupportFragmentManager().beginTransaction()
                                    .replace(R.id.frameLayout, new AdminFragment())
                                    .commit();
                        } else {
                            Toast.makeText(getActivity(), "Failed to login! Check user or password!", Toast.LENGTH_SHORT).show();
                        }
                    });
        });

        // زر الانتقال مباشرة إلى Admin
        btnGoAdmin.setOnClickListener(v -> {
            getActivity().getSupportFragmentManager().beginTransaction()
                    .replace(R.id.frameLayout, new AdminFragment())
                    .commit();
        });
    }

    private void gotoSignupFragment() {
        FragmentTransaction ft = getActivity().getSupportFragmentManager().beginTransaction();
        ft.replace(R.id.frameLayout, new SignupFragment());
        ft.commit();
    }

    private void gotoForgotPasswordFragment() {
        FragmentTransaction ft = getActivity().getSupportFragmentManager().beginTransaction();
        ft.replace(R.id.frameLayout, new ForgotPasswordFragment());
        ft.commit();
    }
}
