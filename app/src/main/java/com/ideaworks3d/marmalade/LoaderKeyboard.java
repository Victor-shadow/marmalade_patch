package com.ideaworks3d.marmalade;

import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import android.view.KeyEvent;
import android.view.inputmethod.InputMethodManager;
import java.util.HashMap;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/LoaderKeyboard.smali */
public class LoaderKeyboard implements LoaderAPI.SuspendResumeListener, LoaderInputConnection.TextTarget {
    public static final int S3E_KEYBOARD_INPUT_TYPE_DEFAULT = 0;
    public static final int S3E_KEYBOARD_INPUT_TYPE_EMAIL = 2;
    public static final int S3E_KEYBOARD_INPUT_TYPE_NUMBER = 3;
    public static final int S3E_KEYBOARD_INPUT_TYPE_PHONE = 4;
    public static final int S3E_KEYBOARD_INPUT_TYPE_URL = 1;
    private static final HashMap<Integer, Integer> m_InputTypeTransform;
    private SoftInputReceiver m_Receiver;
    private LoaderView m_View;
    private int m_keyboardInputType;
    private boolean m_onScreenKeyboard = false;
    private boolean m_pausing = false;

    private native boolean onKeyEventNative(int i, int i2, int i3);

    private native boolean onTextInputNative(String str);

    private native void setCharInputEnabledNative(boolean z);

    static {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 0);
        map.put(1, 17);
        map.put(2, 209);
        map.put(3, 2);
        map.put(4, 3);
        m_InputTypeTransform = map;
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/LoaderKeyboard$SoftInputReceiver.smali */
    private class SoftInputReceiver extends ResultReceiver {
        public SoftInputReceiver(Handler handler) {
            super(handler);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x002b  */
        @Override // android.os.ResultReceiver
        protected void onReceiveResult(int i, Bundle bundle) {
            boolean z;
            switch (i) {
                case 0:
                case 2:
                    if (LoaderKeyboard.this.m_onScreenKeyboard || LoaderKeyboard.this.m_pausing) {
                        z = false;
                    } else {
                        z = true;
                    }
                    break;
                case 1:
                case 3:
                    if (!LoaderKeyboard.this.m_onScreenKeyboard || LoaderKeyboard.this.m_pausing) {
                        z = false;
                    } else {
                        z = true;
                    }
                    break;
                default:
                    z = false;
                    break;
            }
            if (z) {
                ((InputMethodManager) LoaderActivity.m_Activity.getSystemService("input_method")).toggleSoftInput(0, 0);
            }
        }
    }

    public LoaderKeyboard(LoaderView loaderView) {
        this.m_View = loaderView;
        this.m_Receiver = new SoftInputReceiver(this.m_View.m_Handler);
        LoaderAPI.addSuspendResumeListener(this);
        this.m_keyboardInputType = m_InputTypeTransform.get(0).intValue();
    }

    @Override // com.ideaworks3d.marmalade.LoaderAPI.SuspendResumeListener
    public void onSuspendResumeEvent(LoaderAPI.SuspendResumeEvent suspendResumeEvent) {
        if (suspendResumeEvent.eventType == LoaderAPI.SuspendResumeEvent.EventType.SUSPEND && this.m_onScreenKeyboard) {
            this.m_pausing = true;
            setShowOnScreenKeyboard(false);
            this.m_onScreenKeyboard = true;
        }
        if (suspendResumeEvent.eventType == LoaderAPI.SuspendResumeEvent.EventType.RESUME) {
            this.m_pausing = false;
            boolean z = this.m_onScreenKeyboard;
            if (z) {
                setShowOnScreenKeyboard(z);
            }
        }
    }

    public boolean onKeyEvent(int i, int i2, KeyEvent keyEvent) {
        String characters = keyEvent.getCharacters();
        if (i2 != 0 && i == 0 && characters != null && !characters.isEmpty()) {
            return onTextInput(characters);
        }
        return onKeyEventNative(i, keyEvent.getUnicodeChar(), i2);
    }

    @Override // com.ideaworks3d.marmalade.LoaderInputConnection.TextTarget
    public boolean onTextInput(String str) {
        return onTextInputNative(str);
    }

    public boolean onKeyPreIme(int i, KeyEvent keyEvent) {
        if (i != 4 || !this.m_onScreenKeyboard) {
            return false;
        }
        setCharInputEnabledNative(false);
        setShowOnScreenKeyboard(false);
        return true;
    }

    public void hardKeyboardConfigurationChanged(boolean z) {
        if (!z && this.m_onScreenKeyboard) {
            setShowOnScreenKeyboard(true);
        }
    }

    public int getKeyboardInputType() {
        return this.m_keyboardInputType;
    }

    public void setKeyboardInputType(int i) {
        HashMap<Integer, Integer> map = m_InputTypeTransform;
        int iIntValue = map.get(0).intValue();
        if (map.containsKey(Integer.valueOf(i))) {
            iIntValue = map.get(Integer.valueOf(i)).intValue();
        }
        if (iIntValue != this.m_keyboardInputType) {
            this.m_keyboardInputType = iIntValue;
            InputMethodManager inputMethodManager = (InputMethodManager) LoaderActivity.m_Activity.getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.restartInput(this.m_View);
            }
        }
    }

    public void setShowOnScreenKeyboard(final boolean z) {
        this.m_onScreenKeyboard = z;
        final InputMethodManager inputMethodManager = (InputMethodManager) LoaderActivity.m_Activity.getSystemService("input_method");
        LoaderActivity.m_Activity.LoaderThread().runOnOSThread(new Runnable() { // from class: com.ideaworks3d.marmalade.LoaderKeyboard.1
            @Override // java.lang.Runnable
            public void run() {
                if (!z) {
                    if (!inputMethodManager.hideSoftInputFromWindow(LoaderKeyboard.this.m_View.getWindowToken(), 0, LoaderKeyboard.this.m_Receiver)) {
                        inputMethodManager.toggleSoftInput(0, 0);
                    }
                } else {
                    LoaderKeyboard.this.m_View.requestFocus();
                    if (!inputMethodManager.showSoftInput(LoaderKeyboard.this.m_View, 2, LoaderKeyboard.this.m_Receiver) && LoaderKeyboard.this.m_View.hasWindowFocus()) {
                        LoaderKeyboard.this.m_View.onWindowFocusChanged(true);
                        inputMethodManager.showSoftInput(LoaderKeyboard.this.m_View, 2, LoaderKeyboard.this.m_Receiver);
                    }
                }
            }
        });
    }

    public boolean getShowOnScreenKeyboard() {
        return this.m_onScreenKeyboard;
    }

    public int getKeyboardInfo() {
        int i;
        Configuration configuration = this.m_View.getResources().getConfiguration();
        if (configuration.keyboard == 2 && configuration.hardKeyboardHidden != 2) {
            i = 1;
        } else {
            i = 0;
        }
        if (configuration.keyboard == 3 && configuration.hardKeyboardHidden != 2) {
            i |= 2;
        }
        if (configuration.navigation >= 2) {
            try {
                if (((Integer) configuration.getClass().getField("navigationHidden").get(configuration)).intValue() == 2) {
                    return i;
                }
            } catch (Exception e) {
            }
            if (!Build.MODEL.equals("Zeus") || configuration.hardKeyboardHidden != 2) {
                return i | 4;
            }
            return i;
        }
        return i;
    }
}
