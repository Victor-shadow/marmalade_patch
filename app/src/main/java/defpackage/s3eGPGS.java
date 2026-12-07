package defpackage;

import android.os.AsyncTask;
import android.util.Log;
import com.google.android.gms.auth.GoogleAuthUtil;
import com.nikka.gpgs.BaseGameActivity;
import com.nikka.gpgs.GameHelper;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/s3eGPGS.smali */
public final class s3eGPGS {
    private final BaseGameActivity.BaseGameActivityListener mActivityListener;
    private final GameHelper.GameHelperListener mListener;
    private String mToken = "";
    private String mClientID = "";

    public native void onFailReceiveToken();

    public native void onReceivedToken(String str);

    public native void onSignInFailedCB();

    public native void onSignInSucceededCB();

    public s3eGPGS() {
        GameHelper.GameHelperListener gameHelperListener = new GameHelper.GameHelperListener() { // from class: s3eGPGS.1
            @Override // com.nikka.gpgs.GameHelper.GameHelperListener
            public void onSignInFailed() {
                s3eGPGS.this.onSignInFailedCB();
            }

            @Override // com.nikka.gpgs.GameHelper.GameHelperListener
            public void onSignInSucceeded() {
                s3eGPGS.this.onSignInSucceededCB();
                new ReceiveTokenTask(s3eGPGS.this, null).execute(new Void[0]);
            }
        };
        this.mListener = gameHelperListener;
        BaseGameActivity.BaseGameActivityListener baseGameActivityListener = new BaseGameActivity.BaseGameActivityListener() { // from class: s3eGPGS.2
            @Override // com.nikka.gpgs.BaseGameActivity.BaseGameActivityListener
            public void onPause() {
                Log.i("s3eGPGS", "ActivityListener onPause");
            }

            @Override // com.nikka.gpgs.BaseGameActivity.BaseGameActivityListener
            public void onResume() {
                Log.i("s3eGPGS", "ActivityListener onResume");
            }
        };
        this.mActivityListener = baseGameActivityListener;
        BaseGameActivity gameActivity = BaseGameActivity.getGameActivity();
        if (gameActivity != null) {
            gameActivity.setGameHelperListener(gameHelperListener);
            gameActivity.setBaseGameActivityListener(baseGameActivityListener);
        }
    }

    public void s3eGPGSSignIn() {
        BaseGameActivity gameActivity = BaseGameActivity.getGameActivity();
        if (gameActivity != null) {
            gameActivity.beginUserInitiatedSignIn();
        }
    }

    public void s3eGPGSSignOut() {
        BaseGameActivity gameActivity = BaseGameActivity.getGameActivity();
        if (gameActivity != null) {
            gameActivity.signOut();
        }
    }

    public boolean s3eGPGSIsSignIn() {
        BaseGameActivity gameActivity = BaseGameActivity.getGameActivity();
        return gameActivity != null && gameActivity.isSignedIn();
    }

    public void s3eGPGSUnlockAchievement(String str) {
        BaseGameActivity gameActivity = BaseGameActivity.getGameActivity();
        if (gameActivity != null) {
            gameActivity.unlockAchievement(str);
        }
    }

    public void s3eGPGSShowAchievementsUI() {
        BaseGameActivity gameActivity = BaseGameActivity.getGameActivity();
        if (gameActivity != null) {
            gameActivity.showAchievementsUI();
        }
    }

    public String s3eGPGSGetCurrentAccountName() {
        BaseGameActivity gameActivity = BaseGameActivity.getGameActivity();
        return gameActivity != null ? gameActivity.getCurrentAccountName() : "";
    }

    public void s3eGPGSSetClientID(String str) {
        this.mClientID = str;
    }

    public void s3eGPGSGetToken() {
        new ReceiveTokenTask(this, null).execute(new Void[0]);
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/s3eGPGS$ReceiveTokenTask.smali */
    private final class ReceiveTokenTask extends AsyncTask<Void, Void, String> {
        private ReceiveTokenTask() {
        }

        /* synthetic */ ReceiveTokenTask(s3eGPGS s3egpgs, ReceiveTokenTask receiveTokenTask) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public String doInBackground(Void... voidArr) {
            BaseGameActivity gameActivity = BaseGameActivity.getGameActivity();
            try {
                GoogleAuthUtil.clearToken(gameActivity, s3eGPGS.this.mToken);
            } catch (Exception e) {
                Log.i("s3eGPGS", e.toString());
            }
            try {
                return GoogleAuthUtil.getToken(gameActivity, s3eGPGS.this.s3eGPGSGetCurrentAccountName(), "audience:server:client_id:" + s3eGPGS.this.mClientID);
            } catch (Exception e2) {
                Log.i("s3eGPGS", e2.toString());
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(String str) {
            if (str != null) {
                s3eGPGS.this.mToken = str;
                s3eGPGS.this.onReceivedToken(str);
            } else {
                s3eGPGS.this.onFailReceiveToken();
            }
        }
    }
}
