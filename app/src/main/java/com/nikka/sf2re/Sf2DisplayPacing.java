package com.nikka.sf2re;

import android.content.SharedPreferences;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import com.ideaworks3d.marmalade.LoaderAPI;
import com.ideaworks3d.marmalade.LoaderActivity;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/nikka/sf2re/Sf2DisplayPacing.smali */
public final class Sf2DisplayPacing {
    private static final int CONTROL_OPACITY_FOLLOW_HUD = 6;

    public static native void noteInput(int i);

    private Sf2DisplayPacing() {
    }

    private static SharedPreferences settings(LoaderActivity loaderActivity) {
        return loaderActivity.getSharedPreferences("sf2_display", 0);
    }

    public static int[] configuration() {
        float[] supportedRefreshRates;
        LoaderActivity activity = LoaderAPI.getActivity();
        if (activity == null) {
            return new int[]{-1, 0};
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        SharedPreferences sharedPreferences = settings(activity);
        if (Build.VERSION.SDK_INT >= 23) {
            Display.Mode[] supportedModes = defaultDisplay.getSupportedModes();
            supportedRefreshRates = new float[supportedModes.length];
            for (int i = 0; i < supportedModes.length; i++) {
                supportedRefreshRates[i] = supportedModes[i].getRefreshRate();
            }
        } else {
            supportedRefreshRates = defaultDisplay.getSupportedRefreshRates();
        }
        int[] iArr = new int[supportedRefreshRates.length + 2];
        iArr[0] = sharedPreferences.getInt("frame_rate_millihz", -1);
        iArr[1] = sharedPreferences.getBoolean("idle_ltps", false) ? 1 : 0;
        for (int i2 = 0; i2 < supportedRefreshRates.length; i2++) {
            iArr[i2 + 2] = Math.round(supportedRefreshRates[i2] * 1000.0f);
        }
        return iArr;
    }

    public static void save(int i, boolean z) {
        LoaderActivity activity = LoaderAPI.getActivity();
        if (activity != null) {
            settings(activity).edit().putInt("frame_rate_millihz", i).putBoolean("idle_ltps", z).apply();
        }
    }

    public static boolean fullscreen() {
        LoaderActivity activity = LoaderAPI.getActivity();
        return activity != null && settings(activity).getBoolean("fullscreen", false);
    }

    public static boolean saveFullscreen(boolean z) {
        LoaderActivity activity = LoaderAPI.getActivity();
        return activity != null && settings(activity).edit().putBoolean("fullscreen", z).commit();
    }

    private static int readFightChoice(String str, int i, int i2) {
        int i3;
        LoaderActivity activity = LoaderAPI.getActivity();
        return (activity != null && (i3 = settings(activity).getInt(str, i2)) >= 0 && i3 < i) ? i3 : i2;
    }

    private static boolean saveFightChoice(String str, int i, int i2) {
        LoaderActivity activity = LoaderAPI.getActivity();
        return activity != null && i2 >= 0 && i2 < i && settings(activity).edit().putInt(str, i2).commit();
    }

    public static int battleHudMode() {
        return readFightChoice("battle_hud_mode", 3, 0);
    }

    public static boolean saveBattleHudMode(int i) {
        return saveFightChoice("battle_hud_mode", 3, i);
    }

    public static int battleTopHudSize() {
        return readFightChoice("battle_top_hud_size", 6, 0);
    }

    public static boolean saveBattleTopHudSize(int i) {
        return saveFightChoice("battle_top_hud_size", 6, i);
    }

    public static int battleControlOpacity() {
        return readFightChoice("battle_control_opacity", 7, 6);
    }

    public static boolean saveBattleControlOpacity(int i) {
        return saveFightChoice("battle_control_opacity", 7, i);
    }

    public static void requestRate(final int i) {
        final LoaderActivity activity = LoaderAPI.getActivity();
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: com.nikka.sf2re.Sf2DisplayPacing.1
            @Override // java.lang.Runnable
            public void run() {
                if (activity.isFinishing()) {
                    return;
                }
                LoaderActivity activity2 = LoaderAPI.getActivity();
                LoaderActivity loaderActivity = activity;
                if (activity2 != loaderActivity) {
                    return;
                }
                WindowManager.LayoutParams attributes = loaderActivity.getWindow().getAttributes();
                float f = i / 1000.0f;
                if (Build.VERSION.SDK_INT >= 23) {
                    Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
                    Display.Mode mode = defaultDisplay.getMode();
                    int modeId = 0;
                    for (Display.Mode mode2 : defaultDisplay.getSupportedModes()) {
                        if (mode2.getPhysicalWidth() == mode.getPhysicalWidth() && mode2.getPhysicalHeight() == mode.getPhysicalHeight() && Math.round(mode2.getRefreshRate() * 1000.0f) == i) {
                            modeId = mode2.getModeId();
                            break;
                        }
                    }
                    if (modeId != 0) {
                        f = 0.0f;
                    }
                    if (attributes.preferredDisplayModeId == modeId && attributes.preferredRefreshRate == f) {
                        return;
                    } else {
                        attributes.preferredDisplayModeId = modeId;
                    }
                } else if (attributes.preferredRefreshRate == f) {
                    return;
                }
                attributes.preferredRefreshRate = f;
                activity.getWindow().setAttributes(attributes);
            }
        });
    }
}
