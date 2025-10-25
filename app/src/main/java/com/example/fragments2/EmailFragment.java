package com.example.fragments2;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class EmailFragment extends Fragment {

    private EditText etText, etEmail;
    private Button btSendEmail;
    public EmailFragment() {
    }
    public static EmailFragment newInstance() {
        EmailFragment fragment = new EmailFragment();
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.emailfragment, container, false);


        etText = view.findViewById(R.id.etText);
        etEmail = view.findViewById(R.id.etEmail);
        btSendEmail = view.findViewById(R.id.btnSendEmail);
        btSendEmail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String msg = etText.getText().toString();
                String email = etEmail.getText().toString();
                Toast.makeText(getActivity(), email + "-" +msg, Toast.LENGTH_LONG ).show();
            }
        });
        return view;
    }
}