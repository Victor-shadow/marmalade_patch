package com.nikka.shadowfight;

import android.support.v4.view.InputDeviceCompat;
import android.support.v4.view.MotionEventCompat;
import android.util.SparseArray;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.google.android.gms.drive.MetadataChangeSet;
import com.google.android.gms.games.quest.Quests;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/nikka/shadowfight/GamepadInput.smali */
public final class GamepadInput {
    private static final SparseArray<float[]> axes = new SparseArray<>();
    private static final SparseArray<Integer> buttons = new SparseArray<>();
    private static final SparseArray<boolean[]> directions = new SparseArray<>();

    private GamepadInput() {
    }

    private static boolean controller(InputDevice inputDevice) {
        if (inputDevice == null) {
            return false;
        }
        int sources = inputDevice.getSources();
        if ((sources & InputDeviceCompat.SOURCE_GAMEPAD) != 1025 || (sources & InputDeviceCompat.SOURCE_JOYSTICK) != 16777232) {
            return false;
        }
        return true;
    }

    private static int[] devices() {
        int[] deviceIds = InputDevice.getDeviceIds();
        ArrayList arrayList = new ArrayList();
        for (int i : deviceIds) {
            if (controller(InputDevice.getDevice(i))) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        int[] iArr = new int[arrayList.size()];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
        return iArr;
    }

    public static int count() {
        return devices().length;
    }

    public static int id(int i) {
        int[] iArrDevices = devices();
        if (i < 0 || i >= iArrDevices.length) {
            return -1;
        }
        return iArrDevices[i];
    }

    public static int sources(int i) {
        InputDevice device = InputDevice.getDevice(id(i));
        if (controller(device)) {
            return device.getSources();
        }
        return 0;
    }

    public static int axisCount(int i) {
        InputDevice device = InputDevice.getDevice(i);
        if (controller(device)) {
            return axisRanges(device).size();
        }
        return 0;
    }

    private static List<InputDevice.MotionRange> axisRanges(InputDevice inputDevice) {
        ArrayList arrayList = new ArrayList();
        for (InputDevice.MotionRange motionRange : inputDevice.getMotionRanges()) {
            if ((motionRange.getSource() & 16) != 0) {
                arrayList.add(motionRange);
            }
        }
        return arrayList;
    }

    public static String name(int i) {
        InputDevice device = InputDevice.getDevice(i);
        return controller(device) ? device.getName() : "";
    }

    public static int buttonCount(int i) {
        return controller(InputDevice.getDevice(i)) ? 32 : 0;
    }

    public static synchronized int buttonMask(int i) {
        Integer num;
        num = buttons.get(i);
        return num == null ? 0 : num.intValue();
    }

    public static synchronized int pov(int i) {
        boolean[] zArr = directions.get(i);
        int i2 = 2560;
        int i3 = 3072;
        int i4 = 3584;
        if (zArr != null) {
            if (zArr[0]) {
                if (zArr[1]) {
                    i4 = 512;
                } else if (!zArr[3]) {
                    i4 = 0;
                }
                return i4;
            }
            if (zArr[1]) {
                return zArr[2] ? 1536 : 1024;
            }
            if (zArr[2]) {
                return zArr[3] ? 2560 : 2048;
            }
            if (zArr[3]) {
                return 3072;
            }
        }
        float[] fArr = axes.get(i);
        if (fArr == null) {
            return -1;
        }
        float f = fArr[15];
        float f2 = fArr[16];
        if (f2 < -0.5f) {
            if (f > 0.5f) {
                i4 = 512;
            } else if (f >= -0.5f) {
                i4 = 0;
            }
            return i4;
        }
        if (f2 > 0.5f) {
            if (f > 0.5f) {
                i2 = 1536;
            } else if (f >= -0.5f) {
                i2 = 2048;
            }
            return i2;
        }
        if (f > 0.5f) {
            i3 = 1024;
        } else if (f >= -0.5f) {
            i3 = -1;
        }
        return i3;
    }

    public static synchronized float axis(int i, int i2) {
        InputDevice device = InputDevice.getDevice(i);
        float f = 0.0f;
        if (!controller(device)) {
            return 0.0f;
        }
        List<InputDevice.MotionRange> listAxisRanges = axisRanges(device);
        if (i2 >= 0 && i2 < listAxisRanges.size()) {
            float[] fArr = axes.get(i);
            int axis = listAxisRanges.get(i2).getAxis();
            if (fArr != null && axis < fArr.length) {
                f = fArr[axis];
            }
            return f;
        }
        return 0.0f;
    }

    public static synchronized void motion(MotionEvent motionEvent) {
        InputDevice device = motionEvent.getDevice();
        if (controller(device)) {
            float[] fArr = axes.get(motionEvent.getDeviceId());
            if (fArr == null) {
                fArr = new float[64];
            }
            Iterator<InputDevice.MotionRange> it = axisRanges(device).iterator();
            while (it.hasNext()) {
                int axis = it.next().getAxis();
                if (axis >= 0 && axis < fArr.length) {
                    fArr[axis] = motionEvent.getAxisValue(axis);
                }
            }
            axes.put(motionEvent.getDeviceId(), fArr);
        }
    }

    public static synchronized void key(KeyEvent keyEvent) {
        byte b;
        if (controller(keyEvent.getDevice())) {
            int action = keyEvent.getAction();
            boolean z = true;
            if (action == 0 || action == 1) {
                int keyCode = keyEvent.getKeyCode();
                int i = 3;
                int iIntValue = 0;
                if (keyCode == 19) {
                    b = 0;
                } else if (keyCode == 22) {
                    b = 1;
                } else if (keyCode == 20) {
                    b = 2;
                } else {
                    b = keyCode == 21 ? (byte) 3 : (byte) -1;
                }
                if (b >= 0) {
                    SparseArray<boolean[]> sparseArray = directions;
                    boolean[] zArr = sparseArray.get(keyEvent.getDeviceId());
                    if (zArr == null) {
                        zArr = new boolean[4];
                    }
                    if (action != 0) {
                        z = false;
                    }
                    zArr[b] = z;
                    sparseArray.put(keyEvent.getDeviceId(), zArr);
                    return;
                }
                switch (keyEvent.getKeyCode()) {
                    case 4:
                        i = 6;
                        break;
                    case MotionEventCompat.AXIS_BRAKE /* 23 */:
                        i = 31;
                        break;
                    case 82:
                    case 108:
                        i = 7;
                        break;
                    case 96:
                    case 188:
                        i = 0;
                        break;
                    case 97:
                    case 189:
                        i = 1;
                        break;
                    case 98:
                        i = 18;
                        break;
                    case 99:
                    case 190:
                        i = 2;
                        break;
                    case MetadataChangeSet.MAX_TOTAL_PROPERTIES_PER_RESOURCE /* 100 */:
                    case 191:
                        break;
                    case Quests.SELECT_COMPLETED_UNCLAIMED /* 101 */:
                        i = 30;
                        break;
                    case Quests.SELECT_ENDING_SOON /* 102 */:
                        i = 4;
                        break;
                    case Quests.SELECT_RECENTLY_FAILED /* 103 */:
                        i = 5;
                        break;
                    case 104:
                        i = 20;
                        break;
                    case 105:
                        i = 23;
                        break;
                    case 106:
                        i = 8;
                        break;
                    case 107:
                        i = 9;
                        break;
                    case 109:
                        i = 21;
                        break;
                    default:
                        return;
                }
                int deviceId = keyEvent.getDeviceId();
                SparseArray<Integer> sparseArray2 = buttons;
                Integer num = sparseArray2.get(deviceId);
                if (num != null) {
                    iIntValue = num.intValue();
                }
                if (action == 0) {
                    iIntValue |= 1 << i;
                }
                if (action == 1) {
                    iIntValue &= ~(1 << i);
                }
                sparseArray2.put(deviceId, Integer.valueOf(iIntValue));
            }
        }
    }

    public static synchronized void clear() {
        axes.clear();
        buttons.clear();
        directions.clear();
    }
}
