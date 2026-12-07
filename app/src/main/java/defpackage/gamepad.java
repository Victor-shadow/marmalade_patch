package defpackage;

import com.nikka.shadowfight.GamepadInput;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/gamepad.smali */
public final class gamepad {
    public int gamepadGetNumDevices() {
        return GamepadInput.count();
    }

    public int gamepadGetDeviceId(int i) {
        return GamepadInput.sources(i);
    }

    public int gamepadGetAndroidDeviceId(int i) {
        return GamepadInput.id(i);
    }

    public int gamepadGetNumAxes(int i) {
        return GamepadInput.axisCount(i);
    }

    public String gamepadGetDeviceName(int i) {
        return GamepadInput.name(i);
    }

    public int gamepadGetNumButtons(int i) {
        return GamepadInput.buttonCount(i);
    }

    public int gamepadGetButtons(int i) {
        return GamepadInput.buttonMask(i);
    }

    public int gamepadGetPointOfViewAngle(int i) {
        return GamepadInput.pov(i);
    }

    public float gamepadGetAxis(int i, int i2) {
        return GamepadInput.axis(i, i2);
    }

    public void gamepadUpdate() {
    }

    public void gamepadCalibrate() {
        GamepadInput.clear();
    }

    public void gamepadInit() {
        GamepadInput.clear();
    }

    public void gamepadTerminate() {
        GamepadInput.clear();
    }
}
