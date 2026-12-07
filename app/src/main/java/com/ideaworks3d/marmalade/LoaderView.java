package com.ideaworks3d.marmalade;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.os.PowerManager;
import android.os.Vibrator;
import android.provider.Settings;
import android.text.method.PasswordTransformationMethod;
import android.view.Display;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.WindowManager;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.google.android.gms.drive.DriveFile;
import java.util.List;
import java.util.Locale;
import javax.microedition.khronos.opengles.GL;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/LoaderView.smali */
public class LoaderView extends SurfaceView implements SurfaceHolder.Callback, DialogInterface.OnClickListener, DialogInterface.OnDismissListener {
    private static int[] g_PixelsLast;
    private final Runnable m_BacklightOn;
    private EditText m_EditText;
    private String m_ErrorBody;
    private Dialog m_ErrorDialog;
    private int m_ErrorRtn;
    public boolean m_ErrorRunning;
    private String m_ErrorTitle;
    private int m_ErrorType;
    private Bitmap m_FullScreenBitmap;
    public GL m_GL;
    Handler m_Handler;
    public int m_Height;
    private Dialog m_InputDialog;
    private String m_InputTextDefault;
    private int m_InputTextFlags;
    private String m_InputTextResult;
    public boolean m_InputTextRunning;
    private String m_InputTextTitle;
    public LoaderActivity m_LoaderActivity;
    public LoaderKeyboard m_LoaderKeyboard;
    public boolean m_NewlyCreated;
    private Paint m_Paint;
    private int[] m_Pixels;
    private final Runnable m_RunOnOSThread;
    private final Runnable m_ShowError;
    private final Runnable m_ShowInputText;
    private SurfaceHolder m_SurfaceHolder;
    private volatile boolean m_SurfaceReady;
    public boolean m_TerminateApplication;
    private Vibrator m_Vibrator;
    private boolean m_VideoOwnerRetired;
    private volatile S3EVideoView m_VideoView;
    public int m_Width;
    private static LoaderGL m_LoaderGL = new LoaderGL();
    private static boolean g_GLActive = false;

    private native void setInputText(String str);

    private native void setPixelsNative(int i, int i2, int[] iArr, boolean z);

    private native void videoStoppedNotify();

    public void runOnOSThreadNative() {
        this.m_LoaderActivity.LoaderThread().runOnOSTickNative();
    }

    public LoaderView(LoaderActivity loaderActivity, boolean z) {
        super(loaderActivity);
        this.m_Paint = new Paint();
        this.m_Handler = new Handler();
        this.m_ErrorDialog = null;
        this.m_ErrorRunning = false;
        this.m_InputDialog = null;
        this.m_InputTextResult = null;
        this.m_InputTextRunning = false;
        this.m_VideoView = null;
        this.m_TerminateApplication = false;
        this.m_ShowError = new Runnable() { // from class: com.ideaworks3d.marmalade.LoaderView.1
            @Override // java.lang.Runnable
            public void run() {
                LoaderView.this.showErrorReal();
            }
        };
        this.m_ShowInputText = new Runnable() { // from class: com.ideaworks3d.marmalade.LoaderView.2
            @Override // java.lang.Runnable
            public void run() {
                LoaderView.this.showInputTextReal();
            }
        };
        this.m_BacklightOn = new Runnable() { // from class: com.ideaworks3d.marmalade.LoaderView.3
            @Override // java.lang.Runnable
            public void run() {
                ((PowerManager) LoaderView.this.m_LoaderActivity.getSystemService("power")).newWakeLock(26, getClass().getName()).acquire(3000L);
            }
        };
        this.m_RunOnOSThread = new Runnable() { // from class: com.ideaworks3d.marmalade.LoaderView.4
            @Override // java.lang.Runnable
            public void run() {
                synchronized (LoaderView.this.m_RunOnOSThread) {
                    LoaderView.this.runOnOSThreadNative();
                    LoaderView.this.m_RunOnOSThread.notify();
                }
            }
        };
        g_GLActive = g_GLActive || z;
        this.m_LoaderActivity = loaderActivity;
        this.m_Vibrator = (Vibrator) loaderActivity.getSystemService("vibrator");
        SurfaceHolder holder = getHolder();
        this.m_SurfaceHolder = holder;
        holder.addCallback(this);
        this.m_LoaderKeyboard = new LoaderKeyboard(this);
        if (g_GLActive) {
            int[] iArr = new int[1];
            if (LoaderAPI.s3eConfigGetInt("GL", "AndroidSurfaceHolder", iArr) == 0) {
                this.m_SurfaceHolder.setFormat(iArr[0]);
            }
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
        setId(1983274);
    }

    public int getCurrentOrientation() {
        Display defaultDisplay = ((WindowManager) this.m_LoaderActivity.getSystemService("window")).getDefaultDisplay();
        int i = defaultDisplay.getWidth() >= defaultDisplay.getHeight() ? 1 : 0;
        switch (defaultDisplay.getRotation()) {
            case 0:
                return i ^ 1;
            case 1:
                return i == 0 ? 9 : 0;
            case 2:
                return i != 0 ? 8 : 9;
            case 3:
                return i != 0 ? 8 : 1;
            default:
                return -1;
        }
    }

    private String getCurrentKeyboardId() {
        List<InputMethodInfo> enabledInputMethodList = ((InputMethodManager) this.m_LoaderActivity.getSystemService("input_method")).getEnabledInputMethodList();
        int size = enabledInputMethodList.size();
        String id = "";
        int i = 0;
        while (i < size) {
            InputMethodInfo inputMethodInfo = enabledInputMethodList.get(i);
            i++;
            if (inputMethodInfo.getId().equals(Settings.Secure.getString(this.m_LoaderActivity.getContentResolver(), "default_input_method"))) {
                id = inputMethodInfo.getId();
            }
        }
        return id;
    }

    @Override // android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        if (editorInfo != null) {
            if (getCurrentKeyboardId().contains("SamsungKeypad")) {
                editorInfo.inputType = 0;
            } else {
                editorInfo.imeOptions |= DriveFile.MODE_READ_ONLY;
                editorInfo.inputType = this.m_LoaderKeyboard.getKeyboardInputType();
            }
        }
        return new LoaderInputConnection(this, this.m_LoaderKeyboard);
    }

    private void backlightOn() {
        this.m_Handler.post(this.m_BacklightOn);
    }

    private void terminateApplication() {
        this.m_TerminateApplication = true;
    }

    @Override // android.view.View
    public boolean onKeyPreIme(int i, KeyEvent keyEvent) {
        return this.m_LoaderKeyboard.onKeyPreIme(i, keyEvent);
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (dialogInterface == this.m_InputDialog) {
            setInputText(this.m_InputTextResult);
            this.m_InputTextRunning = false;
            this.m_InputDialog = null;
        } else if (dialogInterface == this.m_ErrorDialog) {
            this.m_ErrorDialog = null;
            this.m_ErrorRunning = false;
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        if (dialogInterface == this.m_InputDialog) {
            if (i == -1) {
                this.m_InputTextResult = this.m_EditText.getText().toString();
            }
            dialogInterface.dismiss();
        } else if (dialogInterface == this.m_ErrorDialog) {
            switch (i) {
                case -3:
                    this.m_ErrorRtn = 2;
                    break;
                case -2:
                    this.m_ErrorRtn = 1;
                    break;
                case -1:
                    this.m_ErrorRtn = 0;
                    break;
            }
            dialogInterface.dismiss();
        }
    }

    public boolean onKeyEvent(int i, int i2, KeyEvent keyEvent) {
        if (this.m_InputTextRunning && i == 4) {
            this.m_InputTextRunning = false;
            return true;
        }
        if (dispatchKeyEvent(keyEvent)) {
            return true;
        }
        return this.m_LoaderKeyboard.onKeyEvent(i, i2, keyEvent);
    }

    public void runOnOSThread() {
        synchronized (this.m_RunOnOSThread) {
            this.m_Handler.post(this.m_RunOnOSThread);
            try {
                this.m_RunOnOSThread.wait();
            } catch (InterruptedException e) {
            }
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/LoaderView$VideoRunner.smali */
    private class VideoRunner implements Runnable {
        public static final int PAUSE = 2;
        public static final int PLAY = 1;
        public static final int RESUME = 3;
        public static final int STOP = 4;
        public static final int VOLUME = 5;
        private int m_Action;
        private String m_File;
        private boolean m_Finished;
        private boolean m_Fullscreen;
        private int m_Height;
        private long m_Offset;
        private int m_Repeats;
        private int m_Return;
        private long m_Size;
        private S3EVideoView m_Source;
        private int m_Volume;
        private int m_Width;
        private int m_X;
        private int m_Y;

        private VideoRunner() {
            this.m_Return = -1;
        }

        /* synthetic */ VideoRunner(LoaderView loaderView, VideoRunner videoRunner) {
            this();
        }

        void play(String str, int i, int i2, int i3, int i4, int i5, int i6, boolean z, long j, long j2) {
            this.m_Action = 1;
            this.m_File = str;
            this.m_Volume = i;
            this.m_Repeats = i2;
            this.m_X = i3;
            this.m_Y = i4;
            this.m_Width = i5;
            this.m_Height = i6;
            this.m_Fullscreen = z;
            this.m_Offset = j;
            this.m_Size = j2;
        }

        void setAction(int i, S3EVideoView s3EVideoView) {
            this.m_Action = i;
            this.m_Source = s3EVideoView;
        }

        void setVolume(int i, S3EVideoView s3EVideoView) {
            setAction(5, s3EVideoView);
            this.m_Volume = i;
        }

        public synchronized int runOnUiThread(boolean z) {
            try {
                if (Thread.currentThread() == LoaderView.this.m_LoaderActivity.getMainLooper().getThread()) {
                    run();
                } else {
                    if (!LoaderView.this.m_Handler.post(this)) {
                        return -1;
                    }
                    while (z && !this.m_Finished) {
                        wait();
                    }
                }
                return z ? this.m_Return : 0;
            } catch (InterruptedException e) {
                return -1;
            }
        }

        @Override // java.lang.Runnable
        public synchronized void run() {
            try {
                if (!LoaderView.this.m_VideoOwnerRetired) {
                    if (this.m_Action == 1) {
                        S3EVideoView s3EVideoView = new S3EVideoView(LoaderView.this);
                        LoaderView.this.suppressSoundtrackForVideo(s3EVideoView, true);
                        try {
                            LoaderView loaderView = LoaderView.this;
                            loaderView.retireVideo(loaderView.m_VideoView, false);
                            LoaderView.this.m_VideoView = s3EVideoView;
                            s3EVideoView.videoAddView(this.m_Fullscreen, this.m_X, this.m_Y, this.m_Width, this.m_Height);
                            s3EVideoView.videoSetVolume(this.m_Volume);
                            int iVideoPlay = s3EVideoView.videoPlay(this.m_File, this.m_Repeats, this.m_Offset, this.m_Size);
                            this.m_Return = iVideoPlay;
                            if (iVideoPlay != 0) {
                                if (!LoaderView.this.ownsVideo(s3EVideoView)) {
                                    LoaderView.this.suppressSoundtrackForVideo(s3EVideoView, false);
                                } else {
                                    LoaderView.this.retireVideo(s3EVideoView, false);
                                }
                            }
                        } catch (Throwable th) {
                            if (this.m_Return != 0) {
                                if (!LoaderView.this.ownsVideo(s3EVideoView)) {
                                    LoaderView.this.suppressSoundtrackForVideo(s3EVideoView, false);
                                } else {
                                    LoaderView.this.retireVideo(s3EVideoView, false);
                                }
                            }
                            throw th;
                        }
                    } else if (LoaderView.this.ownsVideo(this.m_Source)) {
                        switch (this.m_Action) {
                            case 2:
                                if (this.m_Source.pauseRequested()) {
                                    this.m_Source.videoPause();
                                }
                                break;
                            case 3:
                                if (!this.m_Source.pauseRequested()) {
                                    this.m_Source.videoResume();
                                }
                                break;
                            case 4:
                                LoaderView loaderView2 = LoaderView.this;
                                S3EVideoView s3EVideoView2 = this.m_Source;
                                loaderView2.retireVideo(s3EVideoView2, !s3EVideoView2.pauseRequested());
                                break;
                            case 5:
                                this.m_Source.videoSetVolume(this.m_Volume);
                                break;
                        }
                        this.m_Return = 0;
                    }
                    this.m_Finished = true;
                    notifyAll();
                    return;
                }
                this.m_Finished = true;
                notifyAll();
            } catch (Throwable th2) {
                this.m_Finished = true;
                notifyAll();
                throw th2;
            }
        }
    }

    public void enableRespondingToRotation() {
        this.m_LoaderActivity.LoaderThread().onSplashFinished();
    }

    public int videoPlay(String str, int i, int i2, int i3, int i4, int i5, int i6, boolean z, long j, long j2) {
        VideoRunner videoRunner = new VideoRunner(this, null);
        videoRunner.play(str, i, i2, i3, i4, i5, i6, z, j, j2);
        return videoRunner.runOnUiThread(true);
    }

    public int videoPause() {
        return requestVideoPause(true);
    }

    public int videoResume() {
        return requestVideoPause(false);
    }

    private int requestVideoPause(boolean z) {
        S3EVideoView s3EVideoView = this.m_VideoView;
        if (s3EVideoView == null || !s3EVideoView.requestPause(z)) {
            return -1;
        }
        VideoRunner videoRunner = new VideoRunner(this, null);
        videoRunner.setAction(z ? 2 : 3, s3EVideoView);
        if (videoRunner.runOnUiThread(false) == 0) {
            return 0;
        }
        s3EVideoView.requestPause(!z);
        return -1;
    }

    public void videoStop() {
        S3EVideoView s3EVideoView = this.m_VideoView;
        if (s3EVideoView != null) {
            VideoRunner videoRunner = new VideoRunner(this, null);
            videoRunner.setAction(4, s3EVideoView);
            videoRunner.runOnUiThread(true);
        }
    }

    public void videoSetVolume(int i) {
        S3EVideoView s3EVideoView = this.m_VideoView;
        if (s3EVideoView == null) {
            return;
        }
        VideoRunner videoRunner = new VideoRunner(this, null);
        videoRunner.setVolume(i, s3EVideoView);
        videoRunner.runOnUiThread(false);
    }

    public int videoGetStatus() {
        S3EVideoView s3EVideoView = this.m_VideoView;
        if (s3EVideoView == null) {
            return 0;
        }
        return s3EVideoView.pauseRequested() ? 2 : 1;
    }

    public int videoGetPosition() {
        S3EVideoView s3EVideoView = this.m_VideoView;
        if (s3EVideoView != null) {
            return s3EVideoView.videoGetPosition();
        }
        return 0;
    }

    void videoStopped(S3EVideoView s3EVideoView) {
        retireVideo(s3EVideoView, true);
    }

    boolean ownsVideo(S3EVideoView s3EVideoView) {
        return s3EVideoView != null && s3EVideoView == this.m_VideoView;
    }

    void rememberVideoPosition() {
        S3EVideoView s3EVideoView = this.m_VideoView;
        if (s3EVideoView != null) {
            s3EVideoView.rememberPlaybackPosition();
        }
    }

    void videoViewReplaced() {
        this.m_VideoOwnerRetired = true;
        retireVideo(this.m_VideoView, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void suppressSoundtrackForVideo(S3EVideoView s3EVideoView, boolean z) {
        LoaderThread LoaderThread = this.m_LoaderActivity.LoaderThread();
        if (LoaderThread != null) {
            LoaderThread.suppressSoundtrackForVideo(s3EVideoView, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void retireVideo(S3EVideoView s3EVideoView, boolean z) {
        if (ownsVideo(s3EVideoView)) {
            this.m_VideoView = null;
            try {
                s3EVideoView.videoStop();
                s3EVideoView.videoRemoveView();
                suppressSoundtrackForVideo(s3EVideoView, false);
                if (z) {
                    videoStoppedNotify();
                }
            } catch (Throwable th) {
                suppressSoundtrackForVideo(s3EVideoView, false);
                throw th;
            }
        }
    }

    public void showErrorReal() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.m_LoaderActivity);
        this.m_ErrorRtn = 0;
        builder.setTitle(this.m_ErrorTitle);
        builder.setMessage(this.m_ErrorBody);
        builder.setPositiveButton("Continue", this);
        if (this.m_ErrorType > 0) {
            builder.setNegativeButton("Stop", this);
        }
        if (this.m_ErrorType > 1) {
            builder.setNeutralButton("Ignore", this);
        }
        AlertDialog alertDialogCreate = builder.create();
        this.m_ErrorDialog = alertDialogCreate;
        alertDialogCreate.setOnDismissListener(this);
        this.m_ErrorDialog.show();
    }

    public int showError(String str, String str2, int i) {
        int i2 = 0;
        if (!this.m_LoaderActivity.isFinishing()) {
            synchronized (this.m_ShowError) {
                this.m_ErrorTitle = str;
                this.m_ErrorBody = str2;
                this.m_ErrorType = i;
                this.m_ErrorRtn = 0;
                this.m_ErrorRunning = true;
                this.m_Handler.post(this.m_ShowError);
                while (this.m_ErrorRunning) {
                    LoaderAPI.s3eDeviceYield(20);
                }
                i2 = this.m_ErrorRtn;
            }
        }
        return i2;
    }

    public void doneInputText(DialogInterface dialogInterface, int i) {
    }

    public void showInputTextReal() {
        EditText editText = new EditText(this.m_LoaderActivity);
        this.m_EditText = editText;
        editText.setText(this.m_InputTextDefault);
        int i = this.m_InputTextFlags;
        if ((i & 1) != 0) {
            this.m_EditText.setInputType(128);
            this.m_EditText.setTransformationMethod(new PasswordTransformationMethod());
        } else if ((i & 2) != 0) {
            this.m_EditText.setInputType(33);
        } else if ((i & 4) != 0) {
            this.m_EditText.setInputType(17);
        } else if ((i & 8) != 0) {
            this.m_EditText.setInputType(8194);
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this.m_LoaderActivity);
        builder.setTitle(this.m_InputTextTitle);
        builder.setView(this.m_EditText);
        builder.setPositiveButton("OK", this);
        builder.setNegativeButton("Cancel", this);
        AlertDialog alertDialogCreate = builder.create();
        this.m_InputDialog = alertDialogCreate;
        this.m_InputTextRunning = true;
        this.m_InputTextResult = null;
        alertDialogCreate.setOnDismissListener(this);
        this.m_InputDialog.show();
    }

    public void getInputString(String str, String str2, int i) {
        this.m_InputTextTitle = str;
        this.m_InputTextDefault = str2;
        this.m_InputTextFlags = i;
        this.m_Handler.post(this.m_ShowInputText);
    }

    public void vibrateStart(long j) {
        this.m_Vibrator.vibrate(j);
    }

    public void vibrateStop() {
        this.m_Vibrator.cancel();
    }

    public boolean vibrateAvailable() {
        try {
            return ((Boolean) this.m_Vibrator.getClass().getMethod("hasVibrator", new Class[0]).invoke(this.m_Vibrator, new Object[0])).booleanValue();
        } catch (Exception e) {
            return true;
        }
    }

    public String getLocale() {
        return Locale.getDefault().toString();
    }

    public boolean glInit(int i) {
        if (g_GLActive && !m_LoaderGL.started()) {
            this.m_GL = m_LoaderGL.startGL(this.m_SurfaceHolder, i);
        }
        return g_GLActive;
    }

    public void glReInit() {
        if (g_GLActive && m_LoaderGL.started()) {
            this.m_GL = m_LoaderGL.restartGL(this.m_SurfaceHolder);
        }
    }

    public void glPause() {
        if (g_GLActive && m_LoaderGL.started()) {
            int[] iArr = new int[1];
            if (LoaderAPI.s3eConfigGetInt("GL", "AndroidTerminateGLOnPause", iArr) == 0 && iArr[0] != 0) {
                m_LoaderGL.stopGL();
            } else {
                m_LoaderGL.pauseGL();
            }
            this.m_GL = null;
        }
    }

    public void glResume() {
        if (g_GLActive && !m_LoaderGL.started()) {
            int[] iArr = new int[1];
            if (LoaderAPI.s3eConfigGetInt("GL", "AndroidTerminateGLOnPause", iArr) == 0 && iArr[0] != 0) {
                this.m_GL = m_LoaderGL.restartGL(this.m_SurfaceHolder);
            } else {
                this.m_GL = m_LoaderGL.resumeGL(this.m_SurfaceHolder);
            }
        }
    }

    public void glTerm() {
        if (g_GLActive) {
            if (m_LoaderGL.started()) {
                m_LoaderGL.stopGL();
                this.m_GL = null;
            }
            g_GLActive = false;
        }
    }

    public void glSwapBuffers() {
        if (m_LoaderGL.started()) {
            m_LoaderGL.swap();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.m_LoaderActivity.LoaderThread() != null) {
            return this.m_LoaderActivity.LoaderThread().onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (LoaderAPI.s3eConfigGet("AndroidIgnoreBackKeyFromPointerDevice", 0) != 0 && keyEvent.getKeyCode() == 4) {
            if ((keyEvent.getDevice().getId() & 255 & 2) == 2) {
                return true;
            }
            return super.dispatchKeyEvent(keyEvent);
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.SurfaceHolder.Callback
    public synchronized void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.m_NewlyCreated = true;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0044 */
    @Override // android.view.SurfaceHolder.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void surfaceDestroyed(android.view.SurfaceHolder r5) {
        /*
            r4 = this;
            r4.rememberVideoPosition()
            r5 = 0
            r4.m_SurfaceReady = r5
            com.ideaworks3d.marmalade.LoaderActivity r0 = r4.m_LoaderActivity
            com.ideaworks3d.marmalade.LoaderThread r0 = r0.LoaderThread()
            if (r0 == 0) goto L11
            r0.suspendForSurfaceChange()
        L11:
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L44
            r4.m_Width = r5     // Catch: java.lang.Throwable -> L41
            r4.m_Height = r5     // Catch: java.lang.Throwable -> L41
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L41
            r2 = 24
            r3 = 0
            if (r1 < r2) goto L21
            r4.glPause()     // Catch: java.lang.Throwable -> L41
        L20:
            goto L30
        L21:
            com.ideaworks3d.marmalade.LoaderGL r1 = com.ideaworks3d.marmalade.LoaderView.m_LoaderGL     // Catch: java.lang.Throwable -> L41
            boolean r1 = r1.started()     // Catch: java.lang.Throwable -> L41
            if (r1 == 0) goto L20
            com.ideaworks3d.marmalade.LoaderGL r1 = com.ideaworks3d.marmalade.LoaderView.m_LoaderGL     // Catch: java.lang.Throwable -> L41
            r1.stopGL()     // Catch: java.lang.Throwable -> L41
            r4.m_GL = r3     // Catch: java.lang.Throwable -> L41
        L30:
            r4.m_FullScreenBitmap = r3     // Catch: java.lang.Throwable -> L41
            r4.setPixelsNative(r5, r5, r3, r5)     // Catch: java.lang.Throwable -> L41
            r4.m_Pixels = r3     // Catch: java.lang.Throwable -> L41
            r4.notifyAll()     // Catch: java.lang.Throwable -> L41
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L41
            if (r0 == 0) goto L40
            r0.resumeAfterSurfaceChange()
        L40:
            return
        L41:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L41
            throw r5     // Catch: java.lang.Throwable -> L44
        L44:
            r5 = move-exception
            if (r0 == 0) goto L4a
            r0.resumeAfterSurfaceChange()
        L4a:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ideaworks3d.marmalade.LoaderView.surfaceDestroyed(android.view.SurfaceHolder):void");
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0069 */
    @Override // android.view.SurfaceHolder.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void surfaceChanged(android.view.SurfaceHolder r2, int r3, int r4, int r5) {
        /*
            r1 = this;
            if (r4 <= 0) goto L73
            if (r5 > 0) goto L5
            goto L73
        L5:
            com.ideaworks3d.marmalade.LoaderActivity r2 = r1.m_LoaderActivity
            com.ideaworks3d.marmalade.LoaderThread r2 = r2.LoaderThread()
            monitor-enter(r1)
            int[] r3 = r1.m_Pixels     // Catch: java.lang.Throwable -> L70
            if (r3 == 0) goto L1d
            if (r2 == 0) goto L1d
            boolean r3 = r2.skipSurfaceChange()     // Catch: java.lang.Throwable -> L70
            if (r3 == 0) goto L1d
            r1.notifyAll()     // Catch: java.lang.Throwable -> L70
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L70
            return
        L1d:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L70
            if (r2 == 0) goto L23
            r2.suspendForSurfaceChange()
        L23:
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L69
            r1.m_Width = r4     // Catch: java.lang.Throwable -> L66
            r1.m_Height = r5     // Catch: java.lang.Throwable -> L66
            android.graphics.Bitmap r3 = r1.m_FullScreenBitmap     // Catch: java.lang.Throwable -> L66
            if (r3 == 0) goto L2f
            r3.recycle()     // Catch: java.lang.Throwable -> L66
        L2f:
            android.graphics.Bitmap$Config r3 = android.graphics.Bitmap.Config.RGB_565     // Catch: java.lang.Throwable -> L66
            android.graphics.Bitmap r3 = android.graphics.Bitmap.createBitmap(r4, r5, r3)     // Catch: java.lang.Throwable -> L66
            r1.m_FullScreenBitmap = r3     // Catch: java.lang.Throwable -> L66
            int r3 = r4 * r5
            int[] r0 = r1.m_Pixels     // Catch: java.lang.Throwable -> L66
            if (r0 == 0) goto L40
            int r0 = r0.length     // Catch: java.lang.Throwable -> L66
            if (r0 == r3) goto L4f
        L40:
            int[] r0 = com.ideaworks3d.marmalade.LoaderView.g_PixelsLast     // Catch: java.lang.Throwable -> L66
            if (r0 == 0) goto L47
            int r0 = r0.length     // Catch: java.lang.Throwable -> L66
            if (r0 >= r3) goto L4b
        L47:
            int[] r3 = new int[r3]     // Catch: java.lang.Throwable -> L66
            com.ideaworks3d.marmalade.LoaderView.g_PixelsLast = r3     // Catch: java.lang.Throwable -> L66
        L4b:
            int[] r3 = com.ideaworks3d.marmalade.LoaderView.g_PixelsLast     // Catch: java.lang.Throwable -> L66
            r1.m_Pixels = r3     // Catch: java.lang.Throwable -> L66
        L4f:
            int[] r3 = r1.m_Pixels     // Catch: java.lang.Throwable -> L66
            boolean r0 = r1.m_NewlyCreated     // Catch: java.lang.Throwable -> L66
            r1.setPixelsNative(r4, r5, r3, r0)     // Catch: java.lang.Throwable -> L66
            r3 = 0
            r1.m_NewlyCreated = r3     // Catch: java.lang.Throwable -> L66
            r3 = 1
            r1.m_SurfaceReady = r3     // Catch: java.lang.Throwable -> L66
            r1.notifyAll()     // Catch: java.lang.Throwable -> L66
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L66
            if (r2 == 0) goto L65
            r2.resumeAfterSurfaceChange()
        L65:
            return
        L66:
            r3 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L66
            throw r3     // Catch: java.lang.Throwable -> L69
        L69:
            r3 = move-exception
            if (r2 == 0) goto L6f
            r2.resumeAfterSurfaceChange()
        L6f:
            throw r3
        L70:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L70
            throw r2
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ideaworks3d.marmalade.LoaderView.surfaceChanged(android.view.SurfaceHolder, int, int, int):void");
    }

    public boolean hasSurfaceForRendering() {
        return this.m_SurfaceReady;
    }

    public boolean waitForSurface() {
        boolean z;
        synchronized (this) {
            if (this.m_Pixels == null) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    return false;
                }
            }
            z = this.m_Pixels != null;
        }
        return z;
    }

    public void doDraw() {
        Bitmap bitmap = this.m_FullScreenBitmap;
        if (bitmap == null || g_GLActive) {
            return;
        }
        int[] iArr = this.m_Pixels;
        int i = this.m_Width;
        bitmap.setPixels(iArr, 0, i, 0, 0, i, this.m_Height);
        Canvas canvasLockCanvas = this.m_SurfaceHolder.lockCanvas();
        if (canvasLockCanvas == null) {
            return;
        }
        try {
            canvasLockCanvas.drawBitmap(this.m_FullScreenBitmap, 0.0f, 0.0f, this.m_Paint);
        } finally {
            this.m_SurfaceHolder.unlockCanvasAndPost(canvasLockCanvas);
        }
    }
}
