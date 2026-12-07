package com.google.android.gms.games.internal;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.view.Display;
import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.gms.internal.zzne;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/games/internal/PopupManager.smali */
public class PopupManager {
    protected GamesClientImpl zzaFJ;
    protected PopupLocationInfo zzaFK;

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/games/internal/PopupManager$PopupLocationInfo.smali */
    public static final class PopupLocationInfo {
        public int bottom;
        public int gravity;
        public int left;
        public int right;
        public int top;
        public IBinder zzaFL;
        public int zzaFM;

        private PopupLocationInfo(int i, IBinder iBinder) {
            this.zzaFM = -1;
            this.left = 0;
            this.top = 0;
            this.right = 0;
            this.bottom = 0;
            this.gravity = i;
            this.zzaFL = iBinder;
        }

        public Bundle zzxg() {
            Bundle bundle = new Bundle();
            bundle.putInt("popupLocationInfo.gravity", this.gravity);
            bundle.putInt("popupLocationInfo.displayId", this.zzaFM);
            bundle.putInt("popupLocationInfo.left", this.left);
            bundle.putInt("popupLocationInfo.top", this.top);
            bundle.putInt("popupLocationInfo.right", this.right);
            bundle.putInt("popupLocationInfo.bottom", this.bottom);
            return bundle;
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/games/internal/PopupManager$PopupManagerHCMR1.smali */
    private static final class PopupManagerHCMR1 extends PopupManager implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener {
        private boolean zzaEe;
        private WeakReference<View> zzaFN;

        protected PopupManagerHCMR1(GamesClientImpl gamesClientImpl, int i) {
            super(gamesClientImpl, i);
            this.zzaEe = false;
        }

        private void zzq(View view) {
            Display display;
            int displayId = -1;
            if (zzne.zzsi() && (display = view.getDisplay()) != null) {
                displayId = display.getDisplayId();
            }
            IBinder windowToken = view.getWindowToken();
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            int width = view.getWidth();
            int height = view.getHeight();
            this.zzaFK.zzaFM = displayId;
            this.zzaFK.zzaFL = windowToken;
            this.zzaFK.left = iArr[0];
            this.zzaFK.top = iArr[1];
            this.zzaFK.right = iArr[0] + width;
            this.zzaFK.bottom = iArr[1] + height;
            if (this.zzaEe) {
                zzxh();
                this.zzaEe = false;
            }
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            View view;
            WeakReference<View> weakReference = this.zzaFN;
            if (weakReference == null || (view = weakReference.get()) == null) {
                return;
            }
            zzq(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            zzq(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            this.zzaFJ.zzwR();
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // com.google.android.gms.games.internal.PopupManager
        protected void zzgv(int i) {
            this.zzaFK = new PopupLocationInfo(i, null);
        }

        @Override // com.google.android.gms.games.internal.PopupManager
        public void zzp(View view) {
            this.zzaFJ.zzwR();
            WeakReference<View> weakReference = this.zzaFN;
            if (weakReference != null) {
                View decorView = weakReference.get();
                Context context = this.zzaFJ.getContext();
                if (decorView == null && (context instanceof Activity)) {
                    decorView = ((Activity) context).getWindow().getDecorView();
                }
                if (decorView != null) {
                    decorView.removeOnAttachStateChangeListener(this);
                    ViewTreeObserver viewTreeObserver = decorView.getViewTreeObserver();
                    if (zzne.zzsh()) {
                        viewTreeObserver.removeOnGlobalLayoutListener(this);
                    } else {
                        viewTreeObserver.removeGlobalOnLayoutListener(this);
                    }
                }
            }
            this.zzaFN = null;
            Context context2 = this.zzaFJ.getContext();
            if (view == null && (context2 instanceof Activity)) {
                Activity activity = (Activity) context2;
                view = activity.findViewById(R.id.content);
                if (view == null) {
                    view = activity.getWindow().getDecorView();
                }
                GamesLog.zzz("PopupManager", "You have not specified a View to use as content view for popups. Falling back to the Activity content view. Note that this may not work as expected in multi-screen environments");
            }
            if (view == null) {
                GamesLog.zzA("PopupManager", "No content view usable to display popups. Popups will not be displayed in response to this client's calls. Use setViewForPopups() to set your content view.");
                return;
            }
            zzq(view);
            this.zzaFN = new WeakReference<>(view);
            view.addOnAttachStateChangeListener(this);
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        @Override // com.google.android.gms.games.internal.PopupManager
        public void zzxh() {
            if (this.zzaFK.zzaFL != null) {
                super.zzxh();
            } else {
                this.zzaEe = this.zzaFN != null;
            }
        }
    }

    private PopupManager(GamesClientImpl gamesClientImpl, int i) {
        this.zzaFJ = gamesClientImpl;
        zzgv(i);
    }

    public static PopupManager zza(GamesClientImpl gamesClientImpl, int i) {
        return zzne.zzse() ? new PopupManagerHCMR1(gamesClientImpl, i) : new PopupManager(gamesClientImpl, i);
    }

    public void setGravity(int i) {
        this.zzaFK.gravity = i;
    }

    protected void zzgv(int i) {
        this.zzaFK = new PopupLocationInfo(i, new Binder());
    }

    public void zzp(View view) {
    }

    public void zzxh() {
        this.zzaFJ.zza(this.zzaFK.zzaFL, this.zzaFK.zzxg());
    }

    public Bundle zzxi() {
        return this.zzaFK.zzxg();
    }

    public IBinder zzxj() {
        return this.zzaFK.zzaFL;
    }

    public PopupLocationInfo zzxk() {
        return this.zzaFK;
    }
}
