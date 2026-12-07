package com.ideaworks3d.marmalade;

import android.app.Activity;
import android.app.KeyguardManager;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.CursorLoader;
import android.content.Intent;
import android.content.Loader;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.os.Process;
import android.support.v4.view.InputDeviceCompat;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.OrientationEventListener;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.nikka.sf2re.Sf2DisplayPacing;
import com.nikka.shadowfight.GamepadInput;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/LoaderActivity.smali */
public class LoaderActivity extends Activity {
    private static final int INTENT_CODE = 123456;
    private static final String SNXC_LOADER = "com.nikka.sf2re.SNXC_LOADER";
    public static LoaderActivity m_Activity;
    private boolean m_ActivityResumed;
    private Intent m_Data;
    public FrameLayout m_FrameLayout;
    private boolean m_GameResumed;
    private volatile boolean m_IntentBlocking;
    private LoaderThread m_LoaderThread;
    private Handler m_ProgressDialogHandler;
    public RelativeLayout m_TopLevel;
    public LoaderView m_View;
    public LoaderAPI.ListenerManager m_ListenerManager = null;
    public boolean m_IgnoreFocusLoss = false;
    private boolean m_ExecuteIntentActivityNotFoundException = false;
    private OrientationEventListener m_orientationEventListener = null;
    private boolean m_LegacySuspendMode = false;
    private final Handler m_ResumeHandler = new Handler(Looper.getMainLooper());
    private final Runnable m_ResumeGame = new Runnable() { // from class: com.ideaworks3d.marmalade.LoaderActivity.1
        @Override // java.lang.Runnable
        public void run() {
            LoaderActivity.this.resumeGameWhenUnlocked();
        }
    };

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/LoaderActivity$CursorCompleteListener.smali */
    interface CursorCompleteListener {
        void cursorLoadComplete(Cursor cursor);
    }

    private native void setART(boolean z);

    public native void onOrientationChangedNative();

    public LoaderThread LoaderThread() {
        return this.m_LoaderThread;
    }

    private String gameLibraryName() {
        try {
            Bundle bundle = getPackageManager().getApplicationInfo(getPackageName(), 128).metaData;
            return (bundle == null || !bundle.getBoolean(SNXC_LOADER)) ? "s3e_android" : "snxc";
        } catch (PackageManager.NameNotFoundException e) {
            throw new IllegalStateException("Unable to read ShadowPvP's application metadata", e);
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        LoaderView loaderView;
        super.onCreate(bundle);
        System.loadLibrary(gameLibraryName());
        LoaderActivity loaderActivity = m_Activity;
        if (loaderActivity != null && loaderActivity != this && (loaderView = loaderActivity.m_View) != null) {
            loaderView.videoViewReplaced();
        }
        m_Activity = this;
        this.m_ListenerManager = LoaderAPI.getListenerManager();
        setART(IsRunningART());
        this.m_ProgressDialogHandler = new ProgressDialogHandler();
        this.m_TopLevel = new RelativeLayout(this);
        FrameLayout frameLayout = new FrameLayout(this);
        this.m_FrameLayout = frameLayout;
        this.m_TopLevel.addView(frameLayout);
        createView(false);
        setContentView(this.m_TopLevel);
        OrientationEventListener orientationEventListener = new OrientationEventListener(this, 3) { // from class: com.ideaworks3d.marmalade.LoaderActivity.2
            @Override // android.view.OrientationEventListener
            public void onOrientationChanged(int i) {
                LoaderActivity.this.onOrientationChangedNative();
            }
        };
        this.m_orientationEventListener = orientationEventListener;
        orientationEventListener.enable();
    }

    public void createView(boolean z) {
        LoaderView loaderView = this.m_View;
        if (loaderView != null) {
            loaderView.videoViewReplaced();
            this.m_FrameLayout.removeView(this.m_View);
            this.m_View = null;
            System.gc();
        }
        LoaderView loaderView2 = new LoaderView(this, z);
        this.m_View = loaderView2;
        this.m_FrameLayout.addView(loaderView2, 0);
        LoaderThread loaderThread = this.m_LoaderThread;
        if (loaderThread != null) {
            loaderThread.setView(this.m_View);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            resumeGameWhenUnlocked();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (configuration.hardKeyboardHidden == 1) {
            this.m_View.m_LoaderKeyboard.hardKeyboardConfigurationChanged(true);
        } else if (configuration.hardKeyboardHidden == 2) {
            this.m_View.m_LoaderKeyboard.hardKeyboardConfigurationChanged(false);
        }
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        startLoader();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.m_ActivityResumed = true;
        resumeGameWhenUnlocked();
    }

    @Override // android.app.Activity
    protected void onPause() {
        this.m_ActivityResumed = false;
        this.m_ResumeHandler.removeCallbacks(this.m_ResumeGame);
        if (isReadyForSuspend(true)) {
            LoaderView loaderView = this.m_View;
            if (loaderView != null) {
                loaderView.rememberVideoPosition();
            }
            this.m_GameResumed = false;
            LoaderThread loaderThread = this.m_LoaderThread;
            if (loaderThread != null) {
                loaderThread.onStop();
            }
            this.m_orientationEventListener.disable();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    protected void onStop() {
        if (isReadyForSuspend(false)) {
            LoaderView loaderView = this.m_View;
            if (loaderView != null) {
                loaderView.rememberVideoPosition();
            }
            this.m_GameResumed = false;
            LoaderThread loaderThread = this.m_LoaderThread;
            if (loaderThread != null) {
                loaderThread.onStop();
            }
            this.m_orientationEventListener.disable();
        }
        super.onStop();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        LoaderThread loaderThread;
        boolean z = false;
        this.m_ActivityResumed = false;
        this.m_ResumeHandler.removeCallbacks(this.m_ResumeGame);
        if (m_Activity != this) {
            super.onDestroy();
            return;
        }
        if (isFinishing() && (loaderThread = this.m_LoaderThread) != null) {
            loaderThread.soundStop();
            this.m_LoaderThread.audioStopAll();
            this.m_LoaderThread.onDestroy();
            this.m_LoaderThread = null;
            m_Activity = null;
            z = this.m_View.m_TerminateApplication;
        }
        this.m_orientationEventListener.disable();
        super.onDestroy();
        if (z) {
            Process.killProcess(Process.myPid());
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        LoaderThread loaderThread = this.m_LoaderThread;
        if (loaderThread != null) {
            loaderThread.onLowMemory();
        }
    }

    public boolean isScreenLocked() {
        return ((KeyguardManager) getSystemService("keyguard")).inKeyguardRestrictedInputMode();
    }

    public boolean isScreenOn() {
        return ((PowerManager) getSystemService("power")).isInteractive();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resumeGameWhenUnlocked() {
        this.m_ResumeHandler.removeCallbacks(this.m_ResumeGame);
        if (m_Activity != this || !this.m_ActivityResumed || this.m_GameResumed || isFinishing()) {
            return;
        }
        if (!isScreenOn() || isScreenLocked()) {
            this.m_ResumeHandler.postDelayed(this.m_ResumeGame, 100L);
        } else {
            if (this.m_LoaderThread == null) {
                return;
            }
            this.m_GameResumed = true;
            Sf2DisplayPacing.noteInput(0);
            this.m_orientationEventListener.enable();
            this.m_LoaderThread.onResume();
        }
    }

    private void startLoader() {
        this.m_LoaderThread = LoaderThread.getInstance(this, getAssets(), getFilesDir(), this.m_View);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        Sf2DisplayPacing.noteInput((actionMasked == 1 || actionMasked == 3) ? 0 : 1);
        return super.dispatchTouchEvent(motionEvent);
    }

    private boolean onKeyEvent(int i, int i2, KeyEvent keyEvent) {
        LoaderView loaderView = this.m_View;
        if (loaderView == null) {
            return false;
        }
        return loaderView.onKeyEvent(i, i2, keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if (!motionEvent.isFromSource(InputDeviceCompat.SOURCE_JOYSTICK) || Math.abs(motionEvent.getX()) > 0.2f || Math.abs(motionEvent.getY()) > 0.2f || Math.abs(motionEvent.getAxisValue(11)) > 0.2f || Math.abs(motionEvent.getAxisValue(14)) > 0.2f || motionEvent.getAxisValue(15) != 0.0f || motionEvent.getAxisValue(16) != 0.0f) {
            Sf2DisplayPacing.noteInput(-1);
        }
        GamepadInput.motion(motionEvent);
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (onKeyEvent(i, 1, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (onKeyEvent(i, 0, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Sf2DisplayPacing.noteInput(-1);
        GamepadInput.key(keyEvent);
        if (keyEvent.getCharacters() != null && !keyEvent.getCharacters().isEmpty() && keyEvent.getKeyCode() == 0) {
            switch (keyEvent.getAction()) {
                case 0:
                    onKeyEvent(0, 1, keyEvent);
                    break;
                case 1:
                    onKeyEvent(0, 0, keyEvent);
                    break;
                case 2:
                    if (onKeyEvent(0, 1, keyEvent)) {
                        return true;
                    }
                    break;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean getIgnoreFocusLoss() {
        return this.m_IgnoreFocusLoss;
    }

    public void setIgnoreFocusLoss(boolean z) {
        this.m_IgnoreFocusLoss = z;
    }

    public Intent ExecuteIntent(final Intent intent) {
        this.m_Data = null;
        this.m_IntentBlocking = true;
        this.m_ExecuteIntentActivityNotFoundException = false;
        if (this.m_LoaderThread == null) {
            return null;
        }
        LoaderThread().runOnOSThread(new Runnable() { // from class: com.ideaworks3d.marmalade.LoaderActivity.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    LoaderActivity.this.startActivityForResult(intent, LoaderActivity.INTENT_CODE);
                } catch (ActivityNotFoundException e) {
                    LoaderActivity.this.m_ExecuteIntentActivityNotFoundException = true;
                    LoaderAPI.trace("Could not start activity: " + e.getMessage());
                } catch (Exception e2) {
                    LoaderAPI.trace("Could not start activity: " + e2.getMessage());
                }
            }
        });
        while (this.m_IntentBlocking) {
            LoaderAPI.s3eDeviceYield(20);
        }
        return this.m_Data;
    }

    public boolean executeIntentActivityNotFoundException() {
        return this.m_ExecuteIntentActivityNotFoundException;
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == INTENT_CODE) {
            if (i2 != -1) {
                LoaderAPI.trace("Intent cancelled");
                this.m_Data = null;
            } else {
                if (intent == null) {
                    intent = new Intent();
                }
                this.m_Data = intent;
            }
            this.m_IntentBlocking = false;
        }
        LoaderAPI.notifyActivityResultListeners(new LoaderAPI.ActivityResultEvent(intent, i, i2));
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        LoaderAPI.notifyRequestPermissionsResultListeners(new LoaderAPI.RequestPermissionsResultEvent(i, strArr, iArr));
    }

    public void getCursor(final Uri uri, final String[] strArr, final CursorCompleteListener cursorCompleteListener) {
        LoaderThread().runOnOSThread(new Runnable() { // from class: com.ideaworks3d.marmalade.LoaderActivity.4
            @Override // java.lang.Runnable
            public void run() {
                CursorLoader cursorLoader = new CursorLoader(LoaderActivity.this, uri, strArr, null, null, null);
                final CursorCompleteListener cursorCompleteListener2 = cursorCompleteListener;
                cursorLoader.registerListener(0, new Loader.OnLoadCompleteListener<Cursor>() { // from class: com.ideaworks3d.marmalade.LoaderActivity.4.1
                    @Override // android.content.Loader.OnLoadCompleteListener
                    public void onLoadComplete(Loader<Cursor> loader, Cursor cursor) {
                        cursorCompleteListener2.cursorLoadComplete(cursor);
                    }
                });
                cursorLoader.startLoading();
            }
        });
    }

    public void ShowProgressDialog() {
        if (this.m_ProgressDialogHandler != null) {
            Message message = new Message();
            message.what = 0;
            this.m_ProgressDialogHandler.sendMessage(message);
        }
    }

    public void HideProgressDialog() {
        if (this.m_ProgressDialogHandler != null) {
            Message message = new Message();
            message.what = 1;
            this.m_ProgressDialogHandler.sendMessage(message);
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        LoaderAPI.notifyNewIntentListeners(new LoaderAPI.NewIntentEvent(LoaderAPI.NewIntentEvent.EventType.NEWINTENT, intent));
    }

    private boolean IsRunningART() {
        String property = System.getProperty("java.vm.version");
        return !(property != null && property.startsWith("1."));
    }

    public boolean isReadyForSuspend(boolean z) {
        boolean zIsInMultiWindowMode = Build.VERSION.SDK_INT >= 24 ? isInMultiWindowMode() : false;
        if (z) {
            boolean z2 = !zIsInMultiWindowMode;
            this.m_LegacySuspendMode = z2;
            return z2;
        }
        boolean z3 = !this.m_LegacySuspendMode;
        this.m_LegacySuspendMode = false;
        return z3;
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/LoaderActivity$ProgressDialogHandler.smali */
    private static class ProgressDialogHandler extends Handler {
        public static final int PROGRESS_FINISH = 1;
        public static final int PROGRESS_START = 0;
        private ProgressDialog progressDialog;

        ProgressDialogHandler() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 0:
                    this.progressDialog = ProgressDialog.show(LoaderActivity.m_Activity, "", "", true, false);
                    break;
                case 1:
                    ProgressDialog progressDialog = this.progressDialog;
                    if (progressDialog != null && progressDialog.isShowing()) {
                        this.progressDialog.dismiss();
                        this.progressDialog = null;
                        break;
                    }
                    break;
            }
        }
    }
}
