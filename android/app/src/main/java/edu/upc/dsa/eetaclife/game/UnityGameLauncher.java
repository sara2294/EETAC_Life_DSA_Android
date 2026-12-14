package edu.upc.dsa.eetaclife.game;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.widget.Toast;

import edu.upc.dsa.eetaclife.R;

/**
 * Opens the standalone Unity application
 * through an explicit Android Intent.
 */
public final class UnityGameLauncher {

    private static final String UNITY_PACKAGE =
            "edu.upc.dsa.eetaclife.game";

    private static final String UNITY_ACTIVITY =
            "com.unity3d.player.UnityPlayerActivity";

    private UnityGameLauncher() {
    }

    public static void open(Activity activity) {
        Intent intent = new Intent()
                .setClassName(UNITY_PACKAGE, UNITY_ACTIVITY);

        try {
            activity.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(
                    activity,
                    R.string.game_unavailable,
                    Toast.LENGTH_SHORT
            ).show();
        }
    }
}