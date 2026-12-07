package com.ideaworks3d.marmalade;

import android.media.AudioRecord;
import com.google.android.gms.auth.api.credentials.CredentialsApi;
import com.google.android.gms.games.GamesStatusCodes;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/SoundRecord.smali */
public class SoundRecord implements AudioRecord.OnRecordPositionUpdateListener {
    private static final int PERIODS_IN_BUFFER = 2;
    private AudioRecord m_AudioRecord = null;
    private int m_BufSize;
    private short[] m_Buffer;
    private int m_BufferSizeHintMs;
    private int m_Frequency;
    private int m_Period;

    private native void recordAudio(short[] sArr, int i, int i2);

    public static int available() {
        return LoaderActivity.m_Activity.getPackageManager().hasSystemFeature("android.hardware.microphone") ? 1 : 0;
    }

    public int start(int i, int i2) {
        if (this.m_AudioRecord != null || available() == 0) {
            return 0;
        }
        if (i != -1) {
            this.m_Frequency = i;
        }
        if (i2 != -1) {
            this.m_BufferSizeHintMs = i2;
        }
        int minBufferSize = AudioRecord.getMinBufferSize(this.m_Frequency, 16, 2);
        this.m_BufSize = minBufferSize;
        if (minBufferSize == -2) {
            this.m_Frequency = GamesStatusCodes.STATUS_MILESTONE_CLAIMED_PREVIOUSLY;
            int minBufferSize2 = AudioRecord.getMinBufferSize(GamesStatusCodes.STATUS_MILESTONE_CLAIMED_PREVIOUSLY, 16, 2);
            this.m_BufSize = minBufferSize2;
            if (minBufferSize2 == -2) {
                return 0;
            }
        }
        int i3 = this.m_BufferSizeHintMs;
        if (i3 > 0) {
            int i4 = ((this.m_Frequency * i3) + 999) / CredentialsApi.ACTIVITY_RESULT_ADD_ACCOUNT;
            if (i4 > this.m_BufSize) {
                this.m_BufSize = i4;
            }
        } else {
            int i5 = this.m_BufSize;
            if (i5 <= 4096) {
                this.m_BufSize = i5 * 2;
            }
        }
        int i6 = this.m_BufSize;
        this.m_Period = i6 / 2;
        this.m_Buffer = new short[i6];
        AudioRecord audioRecord = new AudioRecord(1, this.m_Frequency, 16, 2, this.m_BufSize);
        this.m_AudioRecord = audioRecord;
        audioRecord.setRecordPositionUpdateListener(this);
        this.m_AudioRecord.setPositionNotificationPeriod(this.m_Period);
        try {
            this.m_AudioRecord.startRecording();
            short[] sArr = this.m_Buffer;
            recordAudio(sArr, this.m_AudioRecord.read(sArr, 0, this.m_Period), this.m_Frequency);
            return this.m_Frequency;
        } catch (IllegalStateException e) {
            return 0;
        }
    }

    @Override // android.media.AudioRecord.OnRecordPositionUpdateListener
    public void onMarkerReached(AudioRecord audioRecord) {
    }

    @Override // android.media.AudioRecord.OnRecordPositionUpdateListener
    public void onPeriodicNotification(AudioRecord audioRecord) {
        short[] sArr = this.m_Buffer;
        recordAudio(sArr, audioRecord.read(sArr, 0, this.m_Period), this.m_Frequency);
    }

    public int stop() {
        AudioRecord audioRecord = this.m_AudioRecord;
        if (audioRecord == null) {
            return 1;
        }
        audioRecord.setRecordPositionUpdateListener(null);
        this.m_AudioRecord.stop();
        this.m_AudioRecord.release();
        this.m_AudioRecord = null;
        return 0;
    }
}
