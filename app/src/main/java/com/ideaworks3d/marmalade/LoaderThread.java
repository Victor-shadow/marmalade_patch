package com.ideaworks3d.marmalade;

import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.WindowManager;
import com.google.android.gms.drive.DriveFile;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/LoaderThread.smali */
public class LoaderThread extends Thread implements SensorEventListener {
    static LoaderThread g_Singleton;
    private Sensor m_Accelerometer;
    private volatile int m_AppDoingInitTerm;
    private AssetManager m_Assets;
    private int m_BatteryLevel;
    private Boolean m_BatteryLevelReceiverRegistered;
    private boolean m_ChargerConnected;
    private Sensor m_Compass;
    private boolean m_DidSuspendForSurfaceChange;
    private File m_FileRoot;
    private int m_FixScreenOrientation;
    private boolean m_IgnoreResizeWhilePaused;
    private LoaderActivity m_Loader;
    private LoaderSMSReceiver m_LoaderSMSReceiver;
    private LoaderLocation m_Location;
    private Sensor m_Orientation;
    private SensorManager m_SensorManager;
    private boolean m_SkipNextChange;
    private volatile LoaderView m_View;
    private BroadcastReceiver m_BatteryLevelReceiver = new BroadcastReceiver() { // from class: com.ideaworks3d.marmalade.LoaderThread.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            LoaderThread.this.m_BatteryLevel = intent.getIntExtra("level", 0);
            boolean z = LoaderThread.this.m_ChargerConnected;
            LoaderThread.this.m_ChargerConnected = intent.getIntExtra("plugged", 0) != 0;
            if (z != LoaderThread.this.m_ChargerConnected) {
                LoaderThread loaderThread = LoaderThread.this;
                loaderThread.chargerStateChanged(loaderThread.m_ChargerConnected);
            }
        }
    };
    private BroadcastReceiver m_NetworkCheckReceiver = new BroadcastReceiver() { // from class: com.ideaworks3d.marmalade.LoaderThread.2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable() || !activeNetworkInfo.isConnected()) {
                LoaderThread.this.networkCheckChanged(false);
            } else {
                LoaderThread.this.networkCheckChanged(true);
            }
        }
    };
    private boolean m_NetworkCheckEnabled = false;
    private Handler m_Handler = new Handler();
    private SoundRecord m_SoundRecord = null;
    private boolean m_UseGL = false;
    private volatile Boolean m_Stopped = false;
    private volatile Boolean m_ResumeInProgress = false;
    private Boolean m_VideoIsPaused = false;
    private Boolean m_Started = false;
    private Boolean m_Terminating = false;
    private Integer m_OnTouchWait = new Integer(0);
    private boolean m_TouchMulti = false;
    private MulticastLockFacade m_MulticastLock = null;
    private final Runnable m_RunOnOSThread = new Runnable() { // from class: com.ideaworks3d.marmalade.LoaderThread.3
        @Override // java.lang.Runnable
        public void run() {
            LoaderThread.this.runOnOSTickNative();
        }
    };
    private final Runnable m_CreateView = new Runnable() { // from class: com.ideaworks3d.marmalade.LoaderThread.4
        @Override // java.lang.Runnable
        public void run() {
            LoaderThread.this.m_Loader.createView(LoaderThread.this.m_UseGL);
            synchronized (LoaderThread.this.m_CreateView) {
                LoaderThread.this.m_CreateView.notify();
            }
        }
    };
    private boolean m_splashFinished = false;
    private int m_StartScreenOrientation = 1;
    private SoundPlayer m_SoundPlayer = new SoundPlayer();
    private MediaPlayerManager m_MediaPlayerManager = new MediaPlayerManager();

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/LoaderThread$AudioState.smali */
    private enum AudioState {
        None,
        Idle,
        Initialized,
        Stopped,
        Prepared,
        Started,
        Paused,
        PlaybackCompleted,
        Error;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static AudioState[] valuesCustom() {
            AudioState[] audioStateArrValuesCustom = values();
            int length = audioStateArrValuesCustom.length;
            AudioState[] audioStateArr = new AudioState[length];
            System.arraycopy(audioStateArrValuesCustom, 0, audioStateArr, 0, length);
            return audioStateArr;
        }
    }

    private native void initNative();

    private native void lowMemoryWarning();

    private native void onAccelNative(float f, float f2, float f3);

    private native void onCompassNative(int i, float f, float f2, float f3);

    private native void resumeAppThreads();

    private native void runNative(String str, String str2, String str3);

    private native void runOnOSThreadNative(Runnable runnable);

    private native void setViewNative(LoaderView loaderView);

    /* JADX INFO: Access modifiers changed from: private */
    public native void shutdownNative();

    private native boolean signalResume(boolean z);

    private native boolean signalSuspend(boolean z);

    private native void suspendAppThreads();

    public native void audioStoppedNotify(int i);

    public native void chargerStateChanged(boolean z);

    public native void networkCheckChanged(boolean z);

    public native void onMotionEvent(int i, int i2, int i3, int i4);

    public native void runOnOSTickNative();

    public void suspendForSurfaceChange() {
        if (this.m_AppDoingInitTerm == 0 && !this.m_ResumeInProgress.booleanValue()) {
            suspendAppThreads();
            this.m_DidSuspendForSurfaceChange = true;
        }
    }

    public void resumeAfterSurfaceChange() {
        if (this.m_DidSuspendForSurfaceChange) {
            this.m_DidSuspendForSurfaceChange = false;
            resumeAppThreads();
        }
    }

    public boolean skipSurfaceChange() {
        if (this.m_IgnoreResizeWhilePaused) {
            if (this.m_Stopped.booleanValue() && this.m_FixScreenOrientation != 4) {
                this.m_SkipNextChange = true;
                return true;
            }
            if (!this.m_Stopped.booleanValue() && this.m_SkipNextChange) {
                this.m_SkipNextChange = false;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/LoaderThread$MediaPlayerManager.smali */
    private class MediaPlayerManager {
        private static volatile /* synthetic */ int[] $SWITCH_TABLE$com$ideaworks3d$marmalade$LoaderThread$AudioState;
        private S3EVideoView m_VideoSoundtrackOwner;
        private final int m_NumAudioChannels = 16;
        private MediaPlayer[] m_MediaPlayer = new MediaPlayer[16];
        private MediaPlayerListener[] m_MediaPlayerListener = new MediaPlayerListener[16];
        private AudioState[] m_AudioState = new AudioState[16];
        private Boolean[] m_AudioIsPaused = new Boolean[16];
        private int[] m_AudioPlayRepeats = new int[16];
        private int[] m_AudioVolume = new int[16];

        static /* synthetic */ int[] $SWITCH_TABLE$com$ideaworks3d$marmalade$LoaderThread$AudioState() {
            int[] iArr = $SWITCH_TABLE$com$ideaworks3d$marmalade$LoaderThread$AudioState;
            if (iArr != null) {
                return iArr;
            }
            int[] iArr2 = new int[AudioState.valuesCustom().length];
            try {
                iArr2[AudioState.Error.ordinal()] = 9;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr2[AudioState.Idle.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr2[AudioState.Initialized.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr2[AudioState.None.ordinal()] = 1;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr2[AudioState.Paused.ordinal()] = 7;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[AudioState.PlaybackCompleted.ordinal()] = 8;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr2[AudioState.Prepared.ordinal()] = 5;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr2[AudioState.Started.ordinal()] = 6;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr2[AudioState.Stopped.ordinal()] = 4;
            } catch (NoSuchFieldError e9) {
            }
            $SWITCH_TABLE$com$ideaworks3d$marmalade$LoaderThread$AudioState = iArr2;
            return iArr2;
        }

        public MediaPlayerManager() {
            for (int i = 0; i < 16; i++) {
                this.m_MediaPlayer[i] = null;
                this.m_MediaPlayerListener[i] = new MediaPlayerListener(i);
                this.m_AudioState[i] = AudioState.None;
                this.m_AudioIsPaused[i] = false;
                this.m_AudioPlayRepeats[i] = 0;
                this.m_AudioVolume[i] = 100;
            }
        }

        /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/LoaderThread$MediaPlayerManager$MediaPlayerListener.smali */
        private class MediaPlayerListener implements MediaPlayer.OnErrorListener, MediaPlayer.OnCompletionListener {
            int m_channel;

            MediaPlayerListener(int i) {
                this.m_channel = i;
            }

            @Override // android.media.MediaPlayer.OnErrorListener
            public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                MediaPlayerManager.this.audioChangeState(AudioState.Error, this.m_channel);
                MediaPlayerManager.this.m_MediaPlayer[this.m_channel].reset();
                MediaPlayerManager.this.audioChangeState(AudioState.Idle, this.m_channel);
                MediaPlayerManager.this.audioStopped(this.m_channel);
                return true;
            }

            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer) {
                int[] iArr = MediaPlayerManager.this.m_AudioPlayRepeats;
                int i = this.m_channel;
                int i2 = iArr[i];
                if (i2 > 0) {
                    iArr[i] = i2 - 1;
                }
                if (iArr[i] != 0 || mediaPlayer.isLooping()) {
                    try {
                        MediaPlayerManager.this.m_MediaPlayer[this.m_channel].start();
                        MediaPlayerManager.this.audioChangeState(AudioState.Started, this.m_channel);
                        return;
                    } catch (IllegalStateException e) {
                        e.printStackTrace();
                        return;
                    }
                }
                MediaPlayerManager.this.audioChangeState(AudioState.PlaybackCompleted, this.m_channel);
                MediaPlayerManager.this.audioStop(this.m_channel);
            }
        }

        public int audioGetNumChannels() {
            return 16;
        }

        public void audioStopped(int i) {
            LoaderThread.this.audioStoppedNotify(i);
        }

        public int audioPlay(String str, int i, long j, long j2, int i2, int i3) {
            audioStop(i2);
            MediaPlayer[] mediaPlayerArr = this.m_MediaPlayer;
            if (mediaPlayerArr[i2] == null) {
                mediaPlayerArr[i2] = new MediaPlayer();
                this.m_MediaPlayer[i2].setOnErrorListener(this.m_MediaPlayerListener[i2]);
                this.m_MediaPlayer[i2].setOnCompletionListener(this.m_MediaPlayerListener[i2]);
            }
            try {
                try {
                    this.m_MediaPlayer[i2].reset();
                    audioChangeState(AudioState.Idle, i2);
                    if (i3 >= 0) {
                        Throwable th = null;
                        try {
                            ParcelFileDescriptor parcelFileDescriptorFromFd = ParcelFileDescriptor.fromFd(i3);
                            try {
                                this.m_MediaPlayer[i2].setDataSource(parcelFileDescriptorFromFd.getFileDescriptor(), j, j2);
                                if (parcelFileDescriptorFromFd != null) {
                                    parcelFileDescriptorFromFd.close();
                                }
                            } catch (Throwable th2) {
                                if (parcelFileDescriptorFromFd == null) {
                                    throw th2;
                                }
                                parcelFileDescriptorFromFd.close();
                                throw th2;
                            }
                        } catch (Throwable th3) {
                            if (0 == 0) {
                                throw th3;
                            }
                            if (null != th3) {
                                th.addSuppressed(th3);
                                throw null;
                            }
                            throw null;
                        }
                    } else if (j2 > 0) {
                        ParcelFileDescriptor parcelFileDescriptorOpen = ParcelFileDescriptor.open(new File(str), DriveFile.MODE_READ_ONLY);
                        AssetFileDescriptor assetFileDescriptor = new AssetFileDescriptor(parcelFileDescriptorOpen, j, j2);
                        this.m_MediaPlayer[i2].setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
                        assetFileDescriptor.close();
                        parcelFileDescriptorOpen.close();
                    } else if (str.indexOf("http://") != -1 || str.indexOf("https://") != -1) {
                        this.m_MediaPlayer[i2].setDataSource(str);
                    } else {
                        try {
                            FileInputStream fileInputStream = new FileInputStream(str);
                            this.m_MediaPlayer[i2].setDataSource(fileInputStream.getFD());
                            fileInputStream.close();
                        } catch (FileNotFoundException e) {
                            AssetFileDescriptor assetFileDescriptorOpenFd = LoaderThread.this.m_Assets.openFd(str);
                            this.m_MediaPlayer[i2].setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
                            assetFileDescriptorOpenFd.close();
                        }
                    }
                    audioChangeState(AudioState.Initialized, i2);
                    this.m_MediaPlayer[i2].prepare();
                    audioChangeState(AudioState.Prepared, i2);
                    audioSetVolumeInternal(i2);
                    this.m_AudioPlayRepeats[i2] = i;
                    this.m_MediaPlayer[i2].setLooping(i == 0);
                    try {
                        this.m_MediaPlayer[i2].start();
                        audioChangeState(AudioState.Started, i2);
                        return 0;
                    } catch (IllegalStateException e2) {
                        e2.printStackTrace();
                        return -2;
                    }
                } catch (FileNotFoundException e3) {
                    audioChangeState(AudioState.Error, i2);
                    e3.printStackTrace();
                    return -1;
                }
            } catch (IOException e4) {
                audioChangeState(AudioState.Error, i2);
                e4.printStackTrace();
                return -2;
            }
        }

        public void doPause() {
            for (int i = 0; i < 16; i++) {
                this.m_AudioIsPaused[i] = Boolean.valueOf(this.m_AudioState[i] == AudioState.Paused);
                if (!this.m_AudioIsPaused[i].booleanValue()) {
                    audioPause(i);
                }
            }
        }

        public void doResume() {
            for (int i = 0; i < 16; i++) {
                if (!this.m_AudioIsPaused[i].booleanValue()) {
                    audioResume(i);
                }
            }
        }

        public int audioPause(int i) {
            MediaPlayer mediaPlayer;
            if (this.m_AudioState[i] != AudioState.Started || (mediaPlayer = this.m_MediaPlayer[i]) == null) {
                return -1;
            }
            try {
                mediaPlayer.pause();
                audioChangeState(AudioState.Paused, i);
                return 0;
            } catch (IllegalStateException e) {
                return -1;
            }
        }

        public int audioResume(int i) {
            MediaPlayer mediaPlayer;
            if (this.m_AudioState[i] != AudioState.Paused || (mediaPlayer = this.m_MediaPlayer[i]) == null) {
                return -1;
            }
            try {
                mediaPlayer.start();
                audioChangeState(AudioState.Started, i);
                return 0;
            } catch (IllegalStateException e) {
                return -1;
            }
        }

        public void audioStopAll() {
            for (int i = 0; i < 16; i++) {
                audioStop(i);
            }
        }

        public void audioStop(int i) {
            AudioState audioState = this.m_AudioState[i];
            if (this.m_MediaPlayer[i] != null) {
                if (audioState == AudioState.Started || audioState == AudioState.Paused || audioState == AudioState.PlaybackCompleted) {
                    try {
                        this.m_MediaPlayer[i].stop();
                        audioChangeState(AudioState.Stopped, i);
                    } catch (IllegalStateException e) {
                    }
                    this.m_MediaPlayer[i].reset();
                    audioChangeState(AudioState.Idle, i);
                    audioStopped(i);
                }
            }
        }

        public boolean audioIsPlaying(int i) {
            return this.m_MediaPlayer[i] != null && this.m_AudioState[i] == AudioState.Started;
        }

        public int audioGetStatus(int i) {
            switch ($SWITCH_TABLE$com$ideaworks3d$marmalade$LoaderThread$AudioState()[this.m_AudioState[i].ordinal()]) {
                case 6:
                    return 1;
                case 7:
                    return 2;
                case 8:
                default:
                    return 0;
                case 9:
                    return 3;
            }
        }

        public int audioGetPosition(int i) {
            if (this.m_AudioState[i] == AudioState.Started || this.m_AudioState[i] == AudioState.Paused) {
                return this.m_MediaPlayer[i].getCurrentPosition();
            }
            return 0;
        }

        public int audioGetDuration(int i) {
            if (this.m_MediaPlayer[i] == null || this.m_AudioState[i] == AudioState.Error || this.m_AudioState[i] == AudioState.Idle || this.m_AudioState[i] == AudioState.Initialized) {
                return 0;
            }
            return this.m_MediaPlayer[i].getDuration();
        }

        public void audioSetPosition(int i, int i2) {
            this.m_MediaPlayer[i2].seekTo(i);
        }

        public synchronized void audioSetVolume(int i, int i2) {
            this.m_AudioVolume[i2] = i;
            audioSetVolumeInternal(i2);
        }

        private synchronized void audioSetVolumeInternal(int i) {
            MediaPlayer mediaPlayer = this.m_MediaPlayer[i];
            if (mediaPlayer != null && this.m_AudioState[i] != AudioState.Error) {
                float f = this.m_VideoSoundtrackOwner == null ? this.m_AudioVolume[i] / 100.0f : 0.0f;
                try {
                    mediaPlayer.setVolume(f, f);
                } catch (IllegalStateException e) {
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:10:0x000e  */
        /* JADX WARN: Code duplicated, block: B:11:0x0010  */
        /* JADX WARN: Code duplicated, block: B:13:0x0013  */
        /* JADX WARN: Code duplicated, block: B:14:0x0014  */
        /* JADX WARN: Code duplicated, block: B:17:0x0019 A[DONT_GENERATE] */
        /* JADX WARN: Code duplicated, block: B:20:0x001c A[Catch: all -> 0x0029, LOOP:0: B:20:0x001c->B:25:0x0026, LOOP_START, PHI: r1
          0x001c: PHI (r1v1 int) = (r1v0 int), (r1v2 int) binds: [B:16:0x0017, B:25:0x0026] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:8:0x0009, B:15:0x0015, B:20:0x001c, B:24:0x0023), top: B:29:0x0003 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x0023 A[Catch: all -> 0x0029, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:8:0x0009, B:15:0x0015, B:20:0x001c, B:24:0x0023), top: B:29:0x0003 }] */
        /* JADX WARN: Instruction removed from duplicated block: B:17:0x0019, please report this as an issue */
        public synchronized void suppressSoundtrackForVideo(S3EVideoView s3EVideoView, boolean z) {
            int i;
            boolean z2;
            if (!z) {
                if (this.m_VideoSoundtrackOwner != s3EVideoView) {
                    return;
                }
                if (this.m_VideoSoundtrackOwner != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z) {
                    s3EVideoView = null;
                }
                this.m_VideoSoundtrackOwner = s3EVideoView;
                if (z2 == z) {
                    return;
                }
                for (i = 0; i < this.m_MediaPlayer.length; i++) {
                    audioSetVolumeInternal(i);
                }
                return;
            }
            if (this.m_VideoSoundtrackOwner != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                s3EVideoView = null;
            }
            this.m_VideoSoundtrackOwner = s3EVideoView;
            if (z2 == z) {
                return;
            }
            while (i < this.m_MediaPlayer.length) {
                audioSetVolumeInternal(i);
            }
            return;
            throw th;
        }

        public void audioChangeState(AudioState audioState, int i) {
            this.m_AudioState[i] = audioState;
        }
    }

    public void audioStopAll() {
        this.m_MediaPlayerManager.audioStopAll();
    }

    void suppressSoundtrackForVideo(S3EVideoView s3EVideoView, boolean z) {
        this.m_MediaPlayerManager.suppressSoundtrackForVideo(s3EVideoView, z);
    }

    public void soundSetVolume(int i) {
        this.m_SoundPlayer.setVolume(i);
    }

    public boolean getStarted() {
        return this.m_Started.booleanValue();
    }

    private LoaderThread(LoaderActivity loaderActivity, AssetManager assetManager, File file) {
        this.m_BatteryLevelReceiverRegistered = false;
        this.m_Assets = assetManager;
        this.m_Loader = loaderActivity;
        this.m_FixScreenOrientation = loaderActivity.getRequestedOrientation();
        this.m_FileRoot = file;
        this.m_Loader.registerReceiver(this.m_BatteryLevelReceiver, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        this.m_BatteryLevelReceiverRegistered = true;
        this.m_SensorManager = (SensorManager) this.m_Loader.getSystemService("sensor");
        try {
            File file2 = new File(this.m_FileRoot, "makeramdirectory.txt");
            file2.mkdirs();
            file2.delete();
        } catch (Exception e) {
        }
        initNative();
    }

    public void setView(LoaderView loaderView) {
        if (this.m_View != null) {
            synchronized (this.m_View) {
                if (this.m_View != null) {
                    this.m_View.notify();
                }
            }
        }
        this.m_View = loaderView;
        this.m_StartScreenOrientation = this.m_View.getCurrentOrientation();
        doFixOrientation();
        setViewNative(this.m_View);
    }

    public static LoaderThread getInstance(LoaderActivity loaderActivity, AssetManager assetManager, File file, LoaderView loaderView) {
        LoaderThread loaderThread = g_Singleton;
        if (loaderThread == null) {
            LoaderThread loaderThread2 = new LoaderThread(loaderActivity, assetManager, file);
            g_Singleton = loaderThread2;
            loaderThread2.setView(loaderView);
            g_Singleton.start();
        } else {
            synchronized (loaderThread.m_View) {
                LoaderThread loaderThread3 = g_Singleton;
                loaderThread3.m_Loader = loaderActivity;
                loaderThread3.setView(loaderView);
            }
        }
        return g_Singleton;
    }

    private int translateS3eOrientation(int i) {
        switch (i) {
            case 1:
                return 7;
            case 2:
                return 6;
            case 3:
                return 1;
            case 4:
                return 0;
            default:
                return -1;
        }
    }

    private void fixOrientation(int i) {
        this.m_FixScreenOrientation = translateS3eOrientation(i);
        if (LoaderAPI.s3eConfigGet("AndroidIgnoreResizeWhilePaused", 0) != 0) {
            this.m_IgnoreResizeWhilePaused = true;
        }
        doFixOrientation();
    }

    public int getOrientation() {
        return ((WindowManager) this.m_Loader.getSystemService("window")).getDefaultDisplay().getRotation();
    }

    public void onSplashFinished() {
        this.m_splashFinished = true;
        doFixOrientation();
    }

    private int extendSplashOrientation(int i) {
        switch (i) {
            case 0:
            case 8:
                return 6;
            case 1:
            case 9:
                return 7;
            default:
                return i;
        }
    }

    private int translateSplashOrientation(int i) {
        switch (i) {
            case 4:
            case 10:
                return !this.m_splashFinished ? extendSplashOrientation(this.m_StartScreenOrientation) : i;
            default:
                return i;
        }
    }

    public void doFixOrientation() {
        this.m_Loader.setRequestedOrientation(translateSplashOrientation(this.m_FixScreenOrientation));
    }

    private void touchSetWait(int i) {
        this.m_OnTouchWait = new Integer(i);
    }

    public void onResume() {
        this.m_Stopped = false;
        this.m_ResumeInProgress = true;
        if (!signalResume(false)) {
            this.m_ResumeInProgress = false;
        }
    }

    public void runRunnable(Runnable runnable) {
        runnable.run();
    }

    public void runOnOSThread(Runnable runnable) {
        runOnOSThreadNative(runnable);
    }

    public void runOnOSSignal() {
        this.m_Handler.post(this.m_RunOnOSThread);
    }

    public void onStop() {
        if (!this.m_Terminating.booleanValue() && this.m_Started.booleanValue() && !this.m_Stopped.booleanValue()) {
            this.m_Stopped = true;
            signalSuspend(true);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        int type = sensorEvent.sensor.getType();
        if (type == 1) {
            onAccelNative(sensorEvent.values[0], sensorEvent.values[1], sensorEvent.values[2]);
        } else if (type == 2) {
            onCompassNative(0, sensorEvent.values[0], sensorEvent.values[1], sensorEvent.values[2]);
        } else if (type == 3) {
            onCompassNative(1, sensorEvent.values[0], sensorEvent.values[1], sensorEvent.values[2]);
        }
    }

    public void accelStart() {
        if (this.m_Accelerometer == null) {
            Sensor defaultSensor = this.m_SensorManager.getDefaultSensor(1);
            this.m_Accelerometer = defaultSensor;
            this.m_SensorManager.registerListener(this, defaultSensor, 1);
        }
    }

    public void accelStop() {
        Sensor sensor = this.m_Accelerometer;
        if (sensor != null) {
            this.m_SensorManager.unregisterListener(this, sensor);
            this.m_Accelerometer = null;
        }
    }

    public boolean smsStart() {
        if (this.m_LoaderSMSReceiver != null) {
            return false;
        }
        LoaderSMSReceiver loaderSMSReceiver = new LoaderSMSReceiver();
        this.m_LoaderSMSReceiver = loaderSMSReceiver;
        this.m_Loader.registerReceiver(loaderSMSReceiver, new IntentFilter("android.provider.Telephony.SMS_RECEIVED"));
        return true;
    }

    public void smsStop() {
        LoaderSMSReceiver loaderSMSReceiver = this.m_LoaderSMSReceiver;
        if (loaderSMSReceiver != null) {
            this.m_Loader.unregisterReceiver(loaderSMSReceiver);
            this.m_LoaderSMSReceiver = null;
        }
    }

    public void compassStart() {
        if (this.m_Compass == null) {
            this.m_Compass = this.m_SensorManager.getDefaultSensor(2);
            Sensor defaultSensor = this.m_SensorManager.getDefaultSensor(3);
            this.m_Orientation = defaultSensor;
            this.m_SensorManager.registerListener(this, defaultSensor, 1);
            this.m_SensorManager.registerListener(this, this.m_Compass, 1);
        }
    }

    public void compassStop() {
        Sensor sensor = this.m_Compass;
        if (sensor != null) {
            this.m_SensorManager.unregisterListener(this, sensor);
            this.m_SensorManager.unregisterListener(this, this.m_Orientation);
            this.m_Compass = null;
        }
    }

    public int soundInit(int i, boolean z, int i2) {
        return this.m_SoundPlayer.init(i, z, i2);
    }

    public void soundStart() {
        this.m_SoundPlayer.start();
    }

    public void soundStop() {
        this.m_SoundPlayer.stop();
    }

    public int recordAvailable() {
        return SoundRecord.available();
    }

    public int recordStart(int i, int i2) {
        if (this.m_SoundRecord != null) {
            return 0;
        }
        SoundRecord soundRecord = new SoundRecord();
        this.m_SoundRecord = soundRecord;
        return soundRecord.start(i, i2);
    }

    public int recordStop() {
        SoundRecord soundRecord = this.m_SoundRecord;
        if (soundRecord == null) {
            return 1;
        }
        int iStop = soundRecord.stop();
        this.m_SoundRecord = null;
        return iStop;
    }

    public String clipboardGet() {
        CharSequence text;
        ClipboardManager clipboardManager = (ClipboardManager) this.m_Loader.getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip == null || primaryClip.getItemCount() == 0 || (text = primaryClip.getItemAt(0).getText()) == null) {
            return null;
        }
        return text.toString();
    }

    public void clipboardSet(String str) {
        ClipboardManager clipboardManager = (ClipboardManager) this.m_Loader.getSystemService("clipboard");
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(ClipData.newPlainText("", str));
        }
    }

    public boolean networkCheckStart() {
        if (!this.m_NetworkCheckEnabled) {
            this.m_NetworkCheckEnabled = true;
            this.m_Loader.registerReceiver(this.m_NetworkCheckReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
        return true;
    }

    public boolean networkCheckStop() {
        if (this.m_NetworkCheckEnabled) {
            this.m_NetworkCheckEnabled = false;
            BroadcastReceiver broadcastReceiver = this.m_NetworkCheckReceiver;
            if (broadcastReceiver != null) {
                this.m_Loader.unregisterReceiver(broadcastReceiver);
                return true;
            }
            return true;
        }
        return true;
    }

    public int getBatteryLevel() {
        return this.m_BatteryLevel;
    }

    public int getDeviceDpi(boolean z) {
        DisplayMetrics displayMetrics = this.m_Loader.getApplicationContext().getResources().getDisplayMetrics();
        if (z) {
            return displayMetrics.densityDpi;
        }
        float f = displayMetrics.widthPixels / displayMetrics.xdpi;
        float f2 = displayMetrics.heightPixels / displayMetrics.ydpi;
        return (int) (((float) Math.sqrt((displayMetrics.heightPixels * displayMetrics.heightPixels) + (displayMetrics.widthPixels * displayMetrics.widthPixels))) / ((float) Math.sqrt((f * f) + (f2 * f2))));
    }

    public boolean chargerIsConnected() {
        return this.m_ChargerConnected;
    }

    private void doSuspend() {
        BroadcastReceiver broadcastReceiver;
        LoaderAPI.notifySuspendResumeListeners(new LoaderAPI.SuspendResumeEvent(LoaderAPI.SuspendResumeEvent.EventType.SUSPEND));
        this.m_MediaPlayerManager.doPause();
        Boolean boolValueOf = Boolean.valueOf(this.m_View.videoGetStatus() == 2);
        this.m_VideoIsPaused = boolValueOf;
        if (!boolValueOf.booleanValue()) {
            this.m_View.videoPause();
        }
        this.m_SoundPlayer.pause();
        SoundRecord soundRecord = this.m_SoundRecord;
        if (soundRecord != null) {
            soundRecord.stop();
        }
        if (this.m_BatteryLevelReceiverRegistered.booleanValue()) {
            BroadcastReceiver broadcastReceiver2 = this.m_BatteryLevelReceiver;
            if (broadcastReceiver2 != null) {
                this.m_Loader.unregisterReceiver(broadcastReceiver2);
            }
            this.m_BatteryLevelReceiverRegistered = false;
        }
        if (this.m_NetworkCheckEnabled && (broadcastReceiver = this.m_NetworkCheckReceiver) != null) {
            this.m_Loader.unregisterReceiver(broadcastReceiver);
        }
        LoaderLocation loaderLocation = this.m_Location;
        if (loaderLocation != null) {
            loaderLocation.locationStop();
        }
        Sensor sensor = this.m_Accelerometer;
        if (sensor != null) {
            this.m_SensorManager.unregisterListener(this, sensor);
        }
        Sensor sensor2 = this.m_Compass;
        if (sensor2 != null) {
            this.m_SensorManager.unregisterListener(this, sensor2);
            this.m_SensorManager.unregisterListener(this, this.m_Orientation);
        }
        this.m_AppDoingInitTerm++;
        this.m_View.glPause();
        this.m_AppDoingInitTerm--;
    }

    private void doResume() {
        this.m_AppDoingInitTerm++;
        this.m_View.glResume();
        this.m_AppDoingInitTerm--;
        Sensor sensor = this.m_Accelerometer;
        if (sensor != null) {
            this.m_SensorManager.registerListener(this, sensor, 1);
        }
        if (this.m_Compass != null) {
            this.m_SensorManager.registerListener(this, this.m_Orientation, 1);
            this.m_SensorManager.registerListener(this, this.m_Compass, 1);
        }
        LoaderLocation loaderLocation = this.m_Location;
        if (loaderLocation != null) {
            loaderLocation.locationStart(this.m_Loader);
        }
        if (!this.m_BatteryLevelReceiverRegistered.booleanValue()) {
            this.m_Loader.registerReceiver(this.m_BatteryLevelReceiver, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            this.m_BatteryLevelReceiverRegistered = true;
        }
        if (this.m_NetworkCheckEnabled) {
            this.m_Loader.registerReceiver(this.m_NetworkCheckReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
        this.m_SoundPlayer.resume();
        this.m_MediaPlayerManager.doResume();
        if (!this.m_VideoIsPaused.booleanValue()) {
            this.m_View.videoResume();
        }
        SoundRecord soundRecord = this.m_SoundRecord;
        if (soundRecord != null) {
            soundRecord.start(-1, -1);
        }
        this.m_ResumeInProgress = false;
        LoaderAPI.notifySuspendResumeListeners(new LoaderAPI.SuspendResumeEvent(LoaderAPI.SuspendResumeEvent.EventType.RESUME));
    }

    private void waitForView() {
        while (true) {
            synchronized (this.m_View) {
                if (this.m_Terminating.booleanValue() || this.m_View.waitForSurface()) {
                    break;
                    break;
                }
            }
        }
        setViewNative(this.m_View);
    }

    private void glInit(int i) {
        if (!this.m_UseGL) {
            this.m_UseGL = true;
            this.m_AppDoingInitTerm++;
            if (!this.m_Stopped.booleanValue() && !this.m_Terminating.booleanValue()) {
                synchronized (this.m_CreateView) {
                    this.m_Handler.post(this.m_CreateView);
                    try {
                        this.m_CreateView.wait();
                    } catch (InterruptedException e) {
                    }
                }
                waitForView();
            }
            this.m_View.glInit(i);
            this.m_AppDoingInitTerm--;
        }
    }

    private void glTerm() {
        if (this.m_UseGL) {
            this.m_AppDoingInitTerm++;
            this.m_View.glTerm();
            this.m_UseGL = false;
            if (!this.m_Stopped.booleanValue() && !this.m_Terminating.booleanValue()) {
                synchronized (this.m_CreateView) {
                    this.m_Handler.post(this.m_CreateView);
                    try {
                        this.m_CreateView.wait();
                    } catch (InterruptedException e) {
                    }
                }
            }
            if (!this.m_Stopped.booleanValue()) {
                waitForView();
            }
            this.m_AppDoingInitTerm--;
        }
    }

    private void glReInit() {
        if (this.m_UseGL) {
            this.m_AppDoingInitTerm++;
            this.m_View.glReInit();
            this.m_AppDoingInitTerm--;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        waitForView();
        this.m_Started = true;
        runNative(this.m_FileRoot.getAbsolutePath(), this.m_Loader.getPackageResourcePath(), this.m_Loader.getApplicationInfo().nativeLibraryDir);
        this.m_Handler.post(new Runnable() { // from class: com.ideaworks3d.marmalade.LoaderThread.5
            @Override // java.lang.Runnable
            public void run() {
                LoaderThread.this.shutdownNative();
                LoaderThread.this.shuttingDown(false);
            }
        });
    }

    private String getPrivateExternalDir() {
        File externalFilesDir;
        if (!Environment.getExternalStorageState().equals("mounted") || (externalFilesDir = this.m_Loader.getExternalFilesDir(null)) == null) {
            return null;
        }
        return externalFilesDir.getAbsolutePath();
    }

    private String getRstDir() {
        File externalStorageDirectory;
        if (Environment.getExternalStorageState().equals("mounted") && (externalStorageDirectory = Environment.getExternalStorageDirectory()) != null) {
            return externalStorageDirectory.getAbsolutePath();
        }
        return null;
    }

    private String getCacheDir() {
        File cacheDir = this.m_Loader.getCacheDir();
        if (cacheDir != null) {
            return cacheDir.getAbsolutePath();
        }
        return null;
    }

    private String getTmpDir() {
        File externalCacheDir = this.m_Loader.getExternalCacheDir();
        if (externalCacheDir != null) {
            return externalCacheDir.getAbsolutePath();
        }
        return null;
    }

    public boolean hasMultitouch() {
        return this.m_Loader.getPackageManager().hasSystemFeature("android.hardware.touchscreen.multitouch");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void shuttingDown(boolean z) {
        if (!this.m_Terminating.booleanValue()) {
            this.m_Started = false;
            this.m_Terminating = true;
            g_Singleton = null;
            if (z) {
                shutdownNative();
            }
            smsStop();
            accelStop();
            LoaderAPI.notifySuspendResumeListeners(new LoaderAPI.SuspendResumeEvent(LoaderAPI.SuspendResumeEvent.EventType.SHUTDOWN));
            if (!this.m_Loader.isFinishing()) {
                if (this.m_BatteryLevelReceiverRegistered.booleanValue()) {
                    BroadcastReceiver broadcastReceiver = this.m_BatteryLevelReceiver;
                    if (broadcastReceiver != null) {
                        this.m_Loader.unregisterReceiver(broadcastReceiver);
                    }
                    this.m_BatteryLevelReceiverRegistered = false;
                }
                networkCheckStop();
                this.m_Loader.finish();
            }
        }
    }

    public void onDestroy() {
        shuttingDown(true);
        interrupt();
        try {
            join();
        } catch (InterruptedException e) {
        }
    }

    public void onLowMemory() {
        lowMemoryWarning();
    }

    public boolean locationStart() {
        if (this.m_Location != null) {
            return false;
        }
        LoaderLocation loaderLocation = new LoaderLocation();
        this.m_Location = loaderLocation;
        return loaderLocation.locationStart(this.m_Loader);
    }

    public boolean locationStop() {
        LoaderLocation loaderLocation = this.m_Location;
        if (loaderLocation == null) {
            return false;
        }
        boolean zLocationStop = loaderLocation.locationStop();
        this.m_Location = null;
        return zLocationStop;
    }

    public boolean locationGpsData() {
        LoaderLocation loaderLocation = this.m_Location;
        if (loaderLocation != null) {
            return loaderLocation.locationGpsData();
        }
        return false;
    }

    public String getDeviceModel() {
        return Build.MODEL;
    }

    public boolean telephonyManagerExists() {
        return this.m_Loader.getSystemService("phone") != null;
    }

    private String getTelephonyId() {
        if (telephonyManagerExists()) {
            try {
                String deviceId = new TelephonyManagerProxy(this.m_Loader).getDeviceId();
                if (deviceId != null && deviceId != "") {
                    return deviceId;
                }
                return null;
            } catch (SecurityException e) {
                return null;
            }
        }
        return null;
    }

    public String getDeviceId() {
        String telephonyId;
        String telephonyId2;
        boolean z = LoaderAPI.s3eConfigGet("AndroidTryAndroidIdFirst", 1) != 0;
        if (z || (telephonyId2 = getTelephonyId()) == null || telephonyId2 == "") {
            String string = Settings.Secure.getString(this.m_Loader.getContentResolver(), "android_id");
            if (string == null || string == "9774d56d682e549c") {
                try {
                    String str = Build.SERIAL;
                    if (str != null) {
                        return str;
                    }
                } catch (Exception e) {
                }
                if (!z || (telephonyId = getTelephonyId()) == null || telephonyId == "") {
                    return null;
                }
                return telephonyId;
            }
            return string;
        }
        return telephonyId2;
    }

    public String getDeviceIMSI() {
        if (telephonyManagerExists()) {
            try {
                return new TelephonyManagerProxy(this.m_Loader).getSubscriberId();
            } catch (SecurityException e) {
                return null;
            }
        }
        return null;
    }

    public String getDeviceNumber() {
        if (telephonyManagerExists()) {
            try {
                return new TelephonyManagerProxy(this.m_Loader).getLine1Number();
            } catch (SecurityException e) {
                return null;
            }
        }
        return null;
    }

    public boolean getSilentMode() {
        return ((AudioManager) this.m_Loader.getSystemService("audio")).getRingerMode() != 2;
    }

    public boolean launchBrowser(String str) {
        try {
            Uri uri = Uri.parse(str);
            Intent intent = new Intent();
            intent.setData(uri);
            if (!str.startsWith("vfstore")) {
                intent.setAction("android.intent.action.VIEW");
            }
            intent.addFlags(337641472);
            this.m_Loader.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException e) {
            return false;
        }
    }

    public boolean sendEmail(String str, String str2, String str3) {
        try {
            String[] strArrSplit = str.split(",\\s*?");
            Intent intent = new Intent();
            intent.setAction("android.intent.action.SEND");
            intent.setType("text/xml");
            intent.putExtra("android.intent.extra.EMAIL", strArrSplit);
            intent.putExtra("android.intent.extra.SUBJECT", str2);
            intent.putExtra("android.intent.extra.TEXT", str3);
            intent.addFlags(337641472);
            this.m_Loader.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException e) {
            return false;
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        MultiTouch.onTouchEvent(this, motionEvent);
        if (this.m_OnTouchWait.intValue() <= 0) {
            return true;
        }
        synchronized (this.m_OnTouchWait) {
            try {
                Integer num = this.m_OnTouchWait;
                num.wait(num.intValue());
            } catch (InterruptedException e) {
            }
        }
        return true;
    }

    public int getNetworkType() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.m_Loader.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return -1;
        }
        return activeNetworkInfo.getType();
    }

    public int getNetworkSubType() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.m_Loader.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return -1;
        }
        return activeNetworkInfo.getSubtype();
    }

    public boolean acquireMulticastLock() {
        if (this.m_MulticastLock == null) {
            try {
                this.m_MulticastLock = new MulticastLockFacade((WifiManager) this.m_Loader.getSystemService("wifi"));
            } catch (Exception e) {
                return false;
            }
        }
        MulticastLockFacade multicastLockFacade = this.m_MulticastLock;
        if (multicastLockFacade == null) {
            return false;
        }
        multicastLockFacade.acquire();
        return this.m_MulticastLock.isHeld();
    }

    public boolean releaseMulticastLock() {
        MulticastLockFacade multicastLockFacade = this.m_MulticastLock;
        if (multicastLockFacade == null) {
            return false;
        }
        multicastLockFacade.release();
        this.m_MulticastLock = null;
        return true;
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/LoaderThread$MulticastLockFacade.smali */
    class MulticastLockFacade {
        private WifiManager.MulticastLock m_multiCastLockReal;

        public MulticastLockFacade(WifiManager wifiManager) throws Exception {
            this.m_multiCastLockReal = null;
            this.m_multiCastLockReal = wifiManager.createMulticastLock("Marmalade");
        }

        public boolean isHeld() {
            WifiManager.MulticastLock multicastLock = this.m_multiCastLockReal;
            if (multicastLock != null) {
                return multicastLock.isHeld();
            }
            return false;
        }

        public void release() {
            WifiManager.MulticastLock multicastLock = this.m_multiCastLockReal;
            if (multicastLock != null) {
                multicastLock.release();
            }
        }

        public void acquire() {
            WifiManager.MulticastLock multicastLock = this.m_multiCastLockReal;
            if (multicastLock != null) {
                multicastLock.acquire();
            }
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/LoaderThread$MultiTouch.smali */
    private static class MultiTouch {
        private static final int POINTER_DOWN = 1;
        private static final int POINTER_MOVE = 3;
        private static final int POINTER_UP = 2;
        private static final int TOUCH_CANCEL = 7;
        private static final int TOUCH_DOWN = 4;
        private static final int TOUCH_MOVE = 6;
        private static final int TOUCH_UP = 5;

        MultiTouch() {
        }

        public static boolean onTouchEvent(LoaderThread loaderThread, MotionEvent motionEvent) {
            int action = motionEvent.getAction() & 255;
            int i = 0;
            if (action == 2) {
                int pointerCount = motionEvent.getPointerCount();
                while (i < pointerCount) {
                    loaderThread.onMotionEvent(motionEvent.getPointerId(i), 6, (int) motionEvent.getX(i), (int) motionEvent.getY(i));
                    i++;
                }
            } else {
                if (action == 0 || action == 5) {
                    i = 4;
                } else if (action == 1 || action == 6) {
                    i = 5;
                } else if (action == 3) {
                    i = 7;
                }
                if (i != 0) {
                    int actionIndex = motionEvent.getActionIndex();
                    loaderThread.onMotionEvent(motionEvent.getPointerId(actionIndex), i, (int) motionEvent.getX(actionIndex), (int) motionEvent.getY(actionIndex));
                }
            }
            return true;
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/LoaderThread$TelephonyManagerProxy.smali */
    private static final class TelephonyManagerProxy {
        private final TelephonyManager manager;

        TelephonyManagerProxy(LoaderActivity loaderActivity) {
            this.manager = (TelephonyManager) loaderActivity.getSystemService("phone");
        }

        String getDeviceId() {
            TelephonyManager telephonyManager = this.manager;
            if (telephonyManager == null) {
                return null;
            }
            return telephonyManager.getDeviceId();
        }

        String getSubscriberId() {
            TelephonyManager telephonyManager = this.manager;
            if (telephonyManager == null) {
                return null;
            }
            return telephonyManager.getSubscriberId();
        }

        String getLine1Number() {
            TelephonyManager telephonyManager = this.manager;
            if (telephonyManager == null) {
                return null;
            }
            return telephonyManager.getLine1Number();
        }
    }
}
