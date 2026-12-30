package edu.upc.dsa.eetaclife.game;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.widget.Toast;
import edu.upc.dsa.eetaclife.session.SessionStore;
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
        String idUser = SessionStore.getUserId(activity);
        String token = SessionStore.getToken(activity);

        if (idUser == null || idUser.isEmpty() || token == null || token.isEmpty()) {
            Toast.makeText(
                    activity,
                    "User session not found",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        Intent intent = new Intent()
                .setClassName(UNITY_PACKAGE, UNITY_ACTIVITY);

        intent.putExtra("userId", idUser);
        intent.putExtra("token", token);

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