package com.example.androidsenderforgithub;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends Activity {
    private TextView resultBox;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        resultBox = findViewById(R.id.resultBox);

        bind(R.id.accountInfo, "Account Info", "Account information will appear here.");
        bind(R.id.signIn, "Sign in", "GitHub sign-in will be connected in the authentication step.");
        bind(R.id.signUp, "Sign up", "GitHub account creation will open in the authentication step.");

        bind(R.id.config, "Config", "Repository configuration.");
        bind(R.id.addRemote, "Add Remote", "Add a GitHub remote repository.");
        bind(R.id.deleteRemote, "Delete Remote", "Delete a configured remote repository.");
        bind(R.id.pull, "Pull", "Receive the latest repository changes.");
        bind(R.id.push, "Push", "Send local project changes to GitHub.");
        bind(R.id.commit, "Commit", "Create a commit for staged changes.");
        bind(R.id.allToStage, "All To Stage", "Add all project changes to the staging area.");
    }

    private void bind(int id, String title, String detail) {
        Button button = findViewById(id);
        button.setOnClickListener(v -> {
            resultBox.setText(title + "\n" + detail + "\n" +
                    "این عملیات در این نسخه هنوز به سرویس GitHub متصل نشده است.");
            new AlertDialog.Builder(this)
                    .setTitle(title)
                    .setMessage(detail + "\n\nThis first UI version does not execute the GitHub operation yet.")
                    .setPositiveButton("OK", null)
                    .show();
        });
    }
}
