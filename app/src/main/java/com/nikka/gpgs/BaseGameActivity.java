package com.nikka.gpgs;

import android.content.Intent;
import android.os.Bundle;
import com.ideaworks3d.marmalade.LoaderActivity;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/nikka/gpgs/BaseGameActivity.smali */
public class BaseGameActivity extends LoaderActivity implements GameHelper.GameHelperListener {
    private static BaseGameActivity mGameActivity;
    private BaseGameActivityListener mActivityListener;
    private GameHelper mHelper;
    private GameHelper.GameHelperListener mListener;

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/nikka/gpgs/BaseGameActivity$BaseGameActivityListener.smali */
    public interface BaseGameActivityListener {
        void onPause();

        void onResume();
    }

    protected BaseGameActivity() {
        mGameActivity = this;
    }

    public static BaseGameActivity getGameActivity() {
        return mGameActivity;
    }

    public GameHelper getGameHelper() {
        if (this.mHelper == null) {
            GameHelper gameHelper = new GameHelper(this, 1);
            this.mHelper = gameHelper;
            gameHelper.enableDebugLog(true);
        }
        return this.mHelper;
    }

    @Override // com.ideaworks3d.marmalade.LoaderActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getGameHelper().setup(this);
    }

    @Override // com.ideaworks3d.marmalade.LoaderActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        this.mHelper.onStart(this);
    }

    @Override // com.ideaworks3d.marmalade.LoaderActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        this.mHelper.onStop();
    }

    @Override // com.ideaworks3d.marmalade.LoaderActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        BaseGameActivityListener baseGameActivityListener = this.mActivityListener;
        if (baseGameActivityListener != null) {
            baseGameActivityListener.onPause();
        }
    }

    @Override // com.ideaworks3d.marmalade.LoaderActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        BaseGameActivityListener baseGameActivityListener = this.mActivityListener;
        if (baseGameActivityListener != null) {
            baseGameActivityListener.onResume();
        }
    }

    @Override // com.ideaworks3d.marmalade.LoaderActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        this.mHelper.onActivityResult(i, i2, intent);
    }

    public void setGameHelperListener(GameHelper.GameHelperListener gameHelperListener) {
        this.mListener = gameHelperListener;
    }

    public void setBaseGameActivityListener(BaseGameActivityListener baseGameActivityListener) {
        this.mActivityListener = baseGameActivityListener;
    }

    public boolean isSignedIn() {
        return this.mHelper.isSignedIn();
    }

    public String getCurrentAccountName() {
        return this.mHelper.getCurrentAccountName();
    }

    public void beginUserInitiatedSignIn() {
        this.mHelper.beginUserInitiatedSignIn();
    }

    public void signOut() {
        this.mHelper.signOut();
    }

    public void unlockAchievement(String str) {
        this.mHelper.unlockAchievement(str);
    }

    public void showAchievementsUI() {
        this.mHelper.showAchievementsUI();
    }

    @Override // com.nikka.gpgs.GameHelper.GameHelperListener
    public void onSignInFailed() {
        GameHelper.GameHelperListener gameHelperListener = this.mListener;
        if (gameHelperListener != null) {
            gameHelperListener.onSignInFailed();
        }
    }

    @Override // com.nikka.gpgs.GameHelper.GameHelperListener
    public void onSignInSucceeded() {
        GameHelper.GameHelperListener gameHelperListener = this.mListener;
        if (gameHelperListener != null) {
            gameHelperListener.onSignInSucceeded();
        }
    }
}
