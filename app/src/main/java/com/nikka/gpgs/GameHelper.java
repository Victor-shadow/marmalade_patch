package com.nikka.gpgs;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.games.Games;
import com.google.android.gms.games.multiplayer.Invitation;
import com.google.android.gms.games.multiplayer.Multiplayer;
import com.google.android.gms.games.multiplayer.turnbased.TurnBasedMatch;
import com.google.android.gms.games.request.GameRequest;
import java.util.ArrayList;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/nikka/gpgs/GameHelper.smali */
public final class GameHelper implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {
    private static final String CANCELLATIONS = "KEY_SIGN_IN_CANCELLATIONS";
    private static final String PREFERENCES = "GAMEHELPER_SHARED_PREFS";
    private static final int RC_ACHIEVEMENTS = 11111;
    private static final int RC_RESOLVE = 9001;
    private boolean mAchievementsShowed;
    private Activity mActivity;
    private Context mAppContext;
    private boolean mConnectOnStart;
    private boolean mConnecting;
    private ConnectionResult mConnectionResult;
    private boolean mDebugLog;
    private boolean mExpectingResolution;
    private GoogleApiClient mGoogleApiClient;
    private GoogleApiClient.Builder mGoogleApiClientBuilder;
    private Invitation mInvitation;
    private GameHelperListener mListener;
    private final int mRequestedClients;
    private ArrayList<GameRequest> mRequests;
    private boolean mSetupDone;
    private boolean mSignInCancelled;
    private SignInFailureReason mSignInFailureReason;
    private TurnBasedMatch mTurnBasedMatch;
    private boolean mUserInitiatedSignIn;
    private final Handler mHandler = new Handler();
    private Games.GamesOptions mGamesApiOptions = Games.GamesOptions.builder().build();
    private int mMaxAutoSignInAttempts = 3;

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/nikka/gpgs/GameHelper$GameHelperListener.smali */
    public interface GameHelperListener {
        void onSignInFailed();

        void onSignInSucceeded();
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/nikka/gpgs/GameHelper$SignInFailureReason.smali */
    public static final class SignInFailureReason {
        public final int mActivityResultCode;
        public final int mServiceErrorCode;

        SignInFailureReason(int i) {
            this(i, 0);
        }

        SignInFailureReason(int i, int i2) {
            this.mServiceErrorCode = i;
            this.mActivityResultCode = i2;
        }
    }

    public GameHelper(Activity activity, int i) {
        this.mActivity = activity;
        this.mAppContext = activity.getApplicationContext();
        this.mRequestedClients = i;
    }

    public void enableDebugLog(boolean z) {
        this.mDebugLog = z;
    }

    private void debugLog(String str) {
        if (this.mDebugLog) {
            Log.d("GameHelper", str);
        }
    }

    public void setConnectOnStart(boolean z) {
        this.mConnectOnStart = z;
    }

    public void setMaxAutoSignInAttempts(int i) {
        this.mMaxAutoSignInAttempts = i;
    }

    public void setGamesApiOptions(Games.GamesOptions gamesOptions) {
        if (this.mGoogleApiClientBuilder != null) {
            throw new IllegalStateException("GameHelper builder already created");
        }
        this.mGamesApiOptions = gamesOptions;
    }

    public GoogleApiClient.Builder createApiClientBuilder() {
        if (this.mSetupDone) {
            throw new IllegalStateException("GameHelper already set up");
        }
        GoogleApiClient.Builder builder = new GoogleApiClient.Builder(this.mActivity, this, this);
        if ((this.mRequestedClients & 1) != 0) {
            builder.addApi(Games.API, this.mGamesApiOptions);
        }
        this.mGoogleApiClientBuilder = builder;
        return builder;
    }

    public void setup(GameHelperListener gameHelperListener) {
        if (this.mSetupDone) {
            throw new IllegalStateException("GameHelper.setup called twice");
        }
        this.mListener = gameHelperListener;
        if (this.mGoogleApiClientBuilder == null) {
            createApiClientBuilder();
        }
        this.mGoogleApiClient = this.mGoogleApiClientBuilder.build();
        this.mGoogleApiClientBuilder = null;
        this.mSetupDone = true;
    }

    private void assertConfigured() {
        if (!this.mSetupDone) {
            throw new IllegalStateException("GameHelper.setup must precede connection operations");
        }
    }

    public GoogleApiClient getApiClient() {
        GoogleApiClient googleApiClient = this.mGoogleApiClient;
        if (googleApiClient == null) {
            throw new IllegalStateException("No GoogleApiClient. Did you call setup()?");
        }
        return googleApiClient;
    }

    public boolean isSignedIn() {
        GoogleApiClient googleApiClient = this.mGoogleApiClient;
        return googleApiClient != null && googleApiClient.isConnected();
    }

    public boolean isConnecting() {
        return this.mConnecting;
    }

    public SignInFailureReason getSignInError() {
        return this.mSignInFailureReason;
    }

    public boolean hasSignInError() {
        return this.mSignInFailureReason != null;
    }

    public void onStart(Activity activity) {
        if (this.mAchievementsShowed) {
            return;
        }
        this.mActivity = activity;
        this.mAppContext = activity.getApplicationContext();
        assertConfigured();
        if (this.mConnectOnStart) {
            if (!this.mGoogleApiClient.isConnected()) {
                this.mConnecting = true;
                this.mGoogleApiClient.connect();
                return;
            }
            return;
        }
        this.mHandler.postDelayed(new Runnable() { // from class: com.nikka.gpgs.GameHelper.1
            @Override // java.lang.Runnable
            public void run() {
                GameHelper.this.notifyListener(false);
            }
        }, 1000L);
    }

    public void onStop() {
        if (this.mAchievementsShowed) {
            return;
        }
        assertConfigured();
        if (this.mGoogleApiClient.isConnected()) {
            this.mGoogleApiClient.disconnect();
        }
        this.mExpectingResolution = false;
        this.mConnecting = false;
        this.mActivity = null;
    }

    public void connect() {
        if (this.mGoogleApiClient.isConnected()) {
            return;
        }
        this.mConnecting = true;
        this.mInvitation = null;
        this.mTurnBasedMatch = null;
        this.mGoogleApiClient.connect();
    }

    public void disconnect() {
        if (this.mGoogleApiClient.isConnected()) {
            this.mGoogleApiClient.disconnect();
        }
    }

    public void disableAutoLogin() {
        this.mConnecting = false;
        this.mConnectOnStart = false;
        if (this.mGoogleApiClient.isConnected()) {
            this.mGoogleApiClient.disconnect();
        }
    }

    public void beginUserInitiatedSignIn() {
        resetSignInCancellations();
        this.mSignInCancelled = false;
        this.mConnectOnStart = true;
        if (this.mGoogleApiClient.isConnected()) {
            notifyListener(true);
            return;
        }
        if (this.mConnecting) {
            return;
        }
        this.mUserInitiatedSignIn = true;
        this.mConnecting = true;
        if (this.mConnectionResult == null) {
            connect();
        } else {
            resolveConnectionResult();
        }
    }

    public void reconnectClient() {
        if (!this.mGoogleApiClient.isConnected()) {
            connect();
        } else {
            this.mGoogleApiClient.reconnect();
        }
    }

    public void signOut() {
        if (this.mGoogleApiClient.isConnected()) {
            if ((this.mRequestedClients & 1) != 0) {
                Games.signOut(this.mGoogleApiClient);
            }
            this.mConnecting = false;
            this.mConnectOnStart = false;
            this.mGoogleApiClient.disconnect();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    public void onConnected(Bundle bundle) {
        if (bundle != null) {
            Invitation invitation = (Invitation) bundle.getParcelable(Multiplayer.EXTRA_INVITATION);
            if (invitation != null && invitation.getInvitationId() != null) {
                this.mInvitation = invitation;
            }
            this.mRequests = Games.Requests.getGameRequestsFromBundle(bundle);
            this.mTurnBasedMatch = (TurnBasedMatch) bundle.getParcelable(Multiplayer.EXTRA_TURN_BASED_MATCH);
        }
        this.mSignInFailureReason = null;
        this.mConnectOnStart = true;
        this.mConnecting = false;
        this.mUserInitiatedSignIn = false;
        notifyListener(true);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
    public void onConnectionFailed(ConnectionResult connectionResult) {
        this.mConnectionResult = connectionResult;
        if (!(this.mUserInitiatedSignIn || (!this.mSignInCancelled && getSignInCancellations() < this.mMaxAutoSignInAttempts))) {
            this.mConnecting = false;
            notifyListener(false);
        } else {
            resolveConnectionResult();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    public void onConnectionSuspended(int i) {
        debugLog("onConnectionSuspended, cause=" + i);
        disconnect();
        this.mSignInFailureReason = null;
        this.mConnecting = false;
        notifyListener(false);
    }

    private void resolveConnectionResult() {
        Activity activity;
        if (this.mExpectingResolution) {
            return;
        }
        if (this.mConnectionResult.hasResolution() && (activity = this.mActivity) != null) {
            try {
                this.mExpectingResolution = true;
                this.mConnectionResult.startResolutionForResult(activity, RC_RESOLVE);
                return;
            } catch (IntentSender.SendIntentException e) {
                connect();
                return;
            }
        }
        giveUp(new SignInFailureReason(this.mConnectionResult.getErrorCode()));
    }

    private void giveUp(SignInFailureReason signInFailureReason) {
        this.mConnectOnStart = false;
        disconnect();
        this.mSignInFailureReason = signInFailureReason;
        debugLog("Sign-in service error=" + signInFailureReason.mServiceErrorCode + ", activity result=" + signInFailureReason.mActivityResultCode);
        this.mConnecting = false;
        notifyListener(false);
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == RC_ACHIEVEMENTS) {
            this.mAchievementsShowed = false;
            if (i2 == 10001) {
                disableAutoLogin();
                return;
            }
        }
        if (i != RC_RESOLVE) {
            return;
        }
        this.mExpectingResolution = false;
        if (this.mConnecting) {
            if (i2 == -1 || i2 == 10001) {
                connect();
                return;
            }
            if (i2 == 0) {
                this.mSignInCancelled = true;
                this.mConnecting = false;
                this.mUserInitiatedSignIn = false;
                this.mConnectOnStart = false;
                this.mSignInFailureReason = null;
                this.mGoogleApiClient.disconnect();
                incrementSignInCancellations();
                notifyListener(false);
                return;
            }
            giveUp(new SignInFailureReason(this.mConnectionResult.getErrorCode(), i2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyListener(boolean z) {
        GameHelperListener gameHelperListener = this.mListener;
        if (gameHelperListener == null) {
            return;
        }
        if (!z) {
            gameHelperListener.onSignInFailed();
        } else {
            gameHelperListener.onSignInSucceeded();
        }
    }

    private int getSignInCancellations() {
        return this.mAppContext.getSharedPreferences(PREFERENCES, 0).getInt(CANCELLATIONS, 0);
    }

    private void incrementSignInCancellations() {
        this.mAppContext.getSharedPreferences(PREFERENCES, 0).edit().putInt(CANCELLATIONS, getSignInCancellations() + 1).commit();
    }

    private void resetSignInCancellations() {
        this.mAppContext.getSharedPreferences(PREFERENCES, 0).edit().putInt(CANCELLATIONS, 0).commit();
    }

    public String getCurrentAccountName() {
        try {
            return Games.getCurrentAccountName(getApiClient());
        } catch (IllegalStateException e) {
            return "";
        }
    }

    public void unlockAchievement(String str) {
        try {
            Games.Achievements.unlock(getApiClient(), str);
        } catch (IllegalStateException e) {
            debugLog(e.toString());
        }
    }

    public void showAchievementsUI() {
        try {
            Intent achievementsIntent = Games.Achievements.getAchievementsIntent(getApiClient());
            BaseGameActivity gameActivity = BaseGameActivity.getGameActivity();
            if (gameActivity != null) {
                this.mAchievementsShowed = true;
                gameActivity.startActivityForResult(achievementsIntent, RC_ACHIEVEMENTS);
            }
        } catch (IllegalStateException e) {
            this.mAchievementsShowed = false;
        }
    }
}
