package android.support.v4.speech.tts;

import android.content.Context;
import android.speech.tts.TextToSpeech;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/android/support/v4/speech/tts/TextToSpeechICS.smali */
class TextToSpeechICS {
    private static final String TAG = "android.support.v4.speech.tts";

    TextToSpeechICS() {
    }

    static TextToSpeech construct(Context context, TextToSpeech.OnInitListener onInitListener, String engineName) {
        return new TextToSpeech(context, onInitListener, engineName);
    }
}
