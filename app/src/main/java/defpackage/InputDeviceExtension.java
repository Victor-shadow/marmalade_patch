package defpackage;

import android.hardware.input.InputManager;
import com.ideaworks3d.marmalade.LoaderAPI;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/InputDeviceExtension.smali */
public final class InputDeviceExtension implements InputManager.InputDeviceListener {
    private static final int CONNECTED = 0;
    private static final int DISCONNECTED = -1;
    private InputManager manager;

    public native void onDeviceResult(int i, int i2);

    public void startInputDeviceListener() {
        if (this.manager != null) {
            return;
        }
        if (LoaderAPI.getActivity() == null) {
            throw new IllegalStateException("InputDeviceExtension activity unavailable");
        }
        InputManager inputManager = (InputManager) LoaderAPI.getActivity().getSystemService("input");
        this.manager = inputManager;
        if (inputManager == null) {
            throw new IllegalStateException("InputDeviceExtension input manager unavailable");
        }
        try {
            inputManager.registerInputDeviceListener(this, null);
        } catch (RuntimeException e) {
            this.manager = null;
            throw e;
        }
    }

    public void stopInputDeviceListener() {
        InputManager inputManager = this.manager;
        if (inputManager == null) {
            return;
        }
        inputManager.unregisterInputDeviceListener(this);
        this.manager = null;
    }

    public void getInputDeviceInfo(int i) {
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public void onInputDeviceAdded(int i) {
        onDeviceResult(i, 0);
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public void onInputDeviceRemoved(int i) {
        onDeviceResult(i, -1);
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public void onInputDeviceChanged(int i) {
    }
}
