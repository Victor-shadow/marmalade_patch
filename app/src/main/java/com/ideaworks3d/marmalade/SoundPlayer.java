package com.ideaworks3d.marmalade;

import android.media.AudioTrack;
import android.os.SystemClock;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/SoundPlayer.smali */
public class SoundPlayer implements AudioTrack.OnPlaybackPositionUpdateListener {
    private static final int INITIAL_BUFFER_SIZE_MULTIPLIER = 2;
    private static final int PERIODS_IN_BUFFER = 2;
    private int m_BufSize;
    private int m_FrameSize;
    private int m_Period;
    private short[] m_SampleData;
    private AudioTrack m_Track;
    private int m_Volume;
    private boolean m_Stereo = false;
    private boolean m_NeedsPrime = false;
    private int m_SampleRate = 0;

    private native void generateAudio(short[] sArr, int i);

    int init(int i, boolean z, int i2) {
        this.m_SampleRate = i2;
        this.m_Stereo = z;
        this.m_Volume = i;
        if (i2 == 0) {
            this.m_SampleRate = AudioTrack.getNativeOutputSampleRate(3);
        }
        boolean z2 = this.m_Stereo;
        int i3 = z2 ? 12 : 4;
        this.m_FrameSize = 2;
        if (z2) {
            this.m_FrameSize = 2 * 2;
        }
        int minBufferSize = AudioTrack.getMinBufferSize(this.m_SampleRate, i3, 2);
        this.m_BufSize = minBufferSize;
        this.m_Period = (minBufferSize / this.m_FrameSize) / 2;
        try {
            this.m_Track = new AudioTrack(3, this.m_SampleRate, i3, 2, this.m_BufSize * 2, 1);
            applyVolume();
            if (this.m_Track.getState() != 1) {
                return 0;
            }
            this.m_SampleData = new short[this.m_BufSize * 2];
            this.m_Track.setPlaybackPositionUpdateListener(this);
            this.m_Track.setPositionNotificationPeriod(this.m_Period);
            this.m_NeedsPrime = true;
            return this.m_SampleRate;
        } catch (IllegalArgumentException e) {
            return 0;
        }
    }

    void start() {
        if (this.m_Track == null) {
            init(this.m_Volume, this.m_Stereo, this.m_SampleRate);
        }
        this.m_Track.play();
        if (this.m_NeedsPrime) {
            this.m_NeedsPrime = false;
            writeSamples(this.m_Period * 2 * 2);
        }
    }

    @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
    public void onMarkerReached(AudioTrack audioTrack) {
    }

    private boolean writeSamples(int i) {
        short[] sArr;
        if (this.m_Track == null || (sArr = this.m_SampleData) == null) {
            return false;
        }
        generateAudio(sArr, i);
        if (this.m_Stereo) {
            i *= 2;
        }
        if (this.m_Track == null || this.m_SampleData == null) {
            return false;
        }
        SystemClock.uptimeMillis();
        this.m_Track.write(this.m_SampleData, 0, i);
        return true;
    }

    @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
    public synchronized void onPeriodicNotification(AudioTrack audioTrack) {
    }

    synchronized void stop() {
        AudioTrack audioTrack = this.m_Track;
        if (audioTrack != null) {
            audioTrack.setPlaybackPositionUpdateListener(null);
            this.m_Track.stop();
            this.m_Track.flush();
            this.m_Track.release();
            this.m_Track = null;
        }
    }

    synchronized void pause() {
        AudioTrack audioTrack = this.m_Track;
        if (audioTrack != null && audioTrack.getPlayState() == 3) {
            this.m_Track.pause();
        }
    }

    synchronized void resume() {
        AudioTrack audioTrack = this.m_Track;
        if (audioTrack != null && audioTrack.getPlayState() == 2) {
            start();
            writeSamples(this.m_Period * 2 * 2);
        }
    }

    synchronized void setVolume(int i) {
        this.m_Volume = i;
        if (this.m_Track != null) {
            applyVolume();
        }
    }

    private synchronized void applyVolume() {
        float maxVolume = (this.m_Volume * AudioTrack.getMaxVolume()) / 100.0f;
        this.m_Track.setStereoVolume(maxVolume, maxVolume);
    }
}
