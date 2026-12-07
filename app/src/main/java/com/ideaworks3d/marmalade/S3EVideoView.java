package com.ideaworks3d.marmalade;

import android.media.MediaPlayer;
import android.net.Uri;
import android.support.v4.view.ViewCompat;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.VideoView;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/S3EVideoView.smali */
public class S3EVideoView extends VideoView implements MediaPlayer.OnPreparedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener {
    public static final int S3E_VIDEO_FAILED = 3;
    public static final int S3E_VIDEO_MAX_VOLUME = 256;
    public static final int S3E_VIDEO_PAUSED = 2;
    public static final int S3E_VIDEO_PLAYING = 1;
    public static final int S3E_VIDEO_STOPPED = 0;
    private FrameLayout m_FullScreenView;
    private boolean m_Fullscreen;
    private int m_Height;
    private final LoaderActivity m_LoaderActivity;
    private boolean m_LoopForever;
    private MediaPlayer m_MediaPlayer;
    private final LoaderView m_Owner;
    private String m_Path;
    private volatile boolean m_PauseRequested;
    private boolean m_Removed;
    private int m_Repeats;
    private volatile int m_StoredPos;
    private Uri m_Uri;
    private float m_Volume;
    private int m_Width;

    public S3EVideoView(LoaderView loaderView) {
        super(loaderView.m_LoaderActivity);
        this.m_Volume = 1.0f;
        this.m_Owner = loaderView;
        this.m_LoaderActivity = loaderView.m_LoaderActivity;
        setOnPreparedListener(this);
        setOnCompletionListener(this);
        setOnErrorListener(this);
        getHolder().addCallback(new SurfaceHolder.Callback() { // from class: com.ideaworks3d.marmalade.S3EVideoView.1
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder surfaceHolder) {
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                S3EVideoView.this.m_MediaPlayer = null;
            }
        });
    }

    public int videoGetPosition() {
        try {
            int currentPosition = getCurrentPosition();
            return currentPosition > 0 ? currentPosition : this.m_StoredPos;
        } catch (IllegalStateException e) {
            return this.m_StoredPos;
        }
    }

    void rememberPlaybackPosition() {
        if (this.m_MediaPlayer != null) {
            this.m_StoredPos = videoGetPosition();
        }
    }

    synchronized boolean requestPause(boolean z) {
        if (this.m_PauseRequested == z) {
            return false;
        }
        this.m_PauseRequested = z;
        return true;
    }

    boolean pauseRequested() {
        return this.m_PauseRequested;
    }

    public int videoPlay(String str, int i, long j, long j2) {
        this.m_Repeats = i;
        this.m_LoopForever = i == 0;
        if (j2 == 0) {
            this.m_Path = str;
            setVideoPath(str);
            return 0;
        }
        Uri uri = Uri.parse(VFSProvider.getAssetUri(this.m_LoaderActivity) + "/" + str + "/" + j + "/" + j2);
        this.m_Uri = uri;
        setVideoURI(uri);
        return 0;
    }

    public void videoPause() {
        rememberPlaybackPosition();
        pause();
    }

    public void videoResume() {
        start();
    }

    public void videoStop() {
        this.m_MediaPlayer = null;
        this.m_StoredPos = 0;
        stopPlayback();
    }

    public void videoAddView(boolean z, int i, int i2, int i3, int i4) {
        setZOrderOnTop(true);
        this.m_Fullscreen = z;
        this.m_Width = i3;
        this.m_Height = i4;
        if (z) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1, 17);
            this.m_Width = 0;
            this.m_Height = 0;
            FrameLayout frameLayout = new FrameLayout(this.m_LoaderActivity);
            this.m_FullScreenView = frameLayout;
            frameLayout.addView(this, layoutParams);
            this.m_FullScreenView.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            this.m_LoaderActivity.m_FrameLayout.addView(this.m_FullScreenView, layoutParams);
            return;
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i3, i4);
        layoutParams2.leftMargin = i;
        layoutParams2.topMargin = i2;
        this.m_LoaderActivity.m_TopLevel.addView(this, layoutParams2);
    }

    public void videoRemoveView() {
        if (this.m_Removed) {
            return;
        }
        this.m_Removed = true;
        if (this.m_Fullscreen) {
            this.m_LoaderActivity.m_FrameLayout.removeView(this.m_FullScreenView);
            this.m_FullScreenView = null;
        } else {
            this.m_LoaderActivity.m_TopLevel.removeView(this);
        }
    }

    public void videoSetVolume(int i) {
        float f = i / 256.0f;
        this.m_Volume = f;
        MediaPlayer mediaPlayer = this.m_MediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(f, f);
        }
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        if (this.m_Removed || !this.m_Owner.ownsVideo(this)) {
            return;
        }
        this.m_MediaPlayer = mediaPlayer;
        float f = this.m_Volume;
        mediaPlayer.setVolume(f, f);
        if (this.m_StoredPos != 0) {
            seekTo(this.m_StoredPos);
        }
        if (!pauseRequested()) {
            videoResume();
        } else {
            pause();
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        this.m_Owner.videoStopped(this);
        return true;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        if (this.m_Removed || !this.m_Owner.ownsVideo(this)) {
            return;
        }
        this.m_MediaPlayer = null;
        int i = this.m_Repeats;
        if (i > 0) {
            this.m_Repeats = i - 1;
        }
        if (this.m_Repeats == 0 && !this.m_LoopForever) {
            this.m_Owner.videoStopped(this);
            return;
        }
        stopPlayback();
        this.m_StoredPos = 0;
        Uri uri = this.m_Uri;
        if (uri != null) {
            setVideoURI(uri);
        } else {
            setVideoPath(this.m_Path);
        }
    }

    @Override // android.widget.VideoView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.m_LoaderActivity.LoaderThread() == null) {
            return false;
        }
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        motionEvent.offsetLocation(iArr[0], iArr[1]);
        return this.m_LoaderActivity.LoaderThread().onTouchEvent(motionEvent);
    }

    @Override // android.widget.VideoView, android.view.SurfaceView, android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        super.onMeasure(i, i2);
        int i4 = this.m_Width;
        if (i4 != 0 && (i3 = this.m_Height) != 0) {
            setMeasuredDimension(i4, i3);
        }
    }
}
