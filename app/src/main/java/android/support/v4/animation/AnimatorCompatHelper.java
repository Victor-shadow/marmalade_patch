package android.support.v4.animation;

import android.view.View;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/android/support/v4/animation/AnimatorCompatHelper.smali */
public abstract class AnimatorCompatHelper {
    static AnimatorProvider IMPL = new HoneycombMr1AnimatorCompatProvider();

    public static ValueAnimatorCompat emptyValueAnimator() {
        return IMPL.emptyValueAnimator();
    }

    AnimatorCompatHelper() {
    }

    public static void clearInterpolator(View view) {
        IMPL.clearInterpolator(view);
    }
}
