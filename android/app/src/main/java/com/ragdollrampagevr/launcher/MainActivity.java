package com.ragdollrampagevr.launcher;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;

public final class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Uri gameUri = Uri.parse(BuildConfig.GAME_URL);

        Intent questBrowser = new Intent(Intent.ACTION_VIEW, gameUri);
        questBrowser.setPackage("com.oculus.browser");
        try {
            startActivity(questBrowser);
            finish();
            return;
        } catch (ActivityNotFoundException ignored) {
            Intent defaultBrowser = new Intent(Intent.ACTION_VIEW, gameUri);
            try {
                startActivity(defaultBrowser);
                finish();
            } catch (ActivityNotFoundException error) {
                Toast.makeText(this, R.string.browser_missing, Toast.LENGTH_LONG).show();
                finish();
            }
        }
    }
}
