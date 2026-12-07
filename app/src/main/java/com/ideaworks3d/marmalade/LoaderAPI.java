package com.ideaworks3d.marmalade;

import android.content.Intent;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/LoaderAPI.smali */
public class LoaderAPI {
    public static final int S3E_RESULT_ERROR = 1;
    public static final int S3E_RESULT_SUCCESS = 0;

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/LoaderAPI$ActivityResultListener.smali */
    public interface ActivityResultListener {
        void onActivityResultEvent(ActivityResultEvent activityResultEvent);
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/LoaderAPI$NewIntentListener.smali */
    public interface NewIntentListener {
        void onNewIntentEvent(NewIntentEvent newIntentEvent);
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/LoaderAPI$RequestPermissionsResultListener.smali */
    public interface RequestPermissionsResultListener {
        void onRequestPermissionsResultEvent(RequestPermissionsResultEvent requestPermissionsResultEvent);
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/LoaderAPI$SuspendResumeListener.smali */
    public interface SuspendResumeListener {
        void onSuspendResumeEvent(SuspendResumeEvent suspendResumeEvent);
    }

    public static native int s3eConfigGet(String str, int i);

    public static native int s3eConfigGetInt(String str, String str2, int[] iArr);

    public static native int s3eConfigGetString(String str, String str2, String[] strArr);

    public static native void s3eDebugTraceLine(String str);

    public static native void s3eDeviceYield(int i);

    public static void traceChan(String str, String str2) {
        trace(String.valueOf(str) + ": " + str2);
    }

    public static void trace(String str) {
        if (LoaderActivity.m_Activity != null) {
            s3eDebugTraceLine(str);
        } else {
            Log.i("MARMALADE", str);
        }
    }

    public static String getStackTrace(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public static String getStackTrace() {
        try {
            throw new Exception("Tracer");
        } catch (Exception e) {
            StringWriter stringWriter = new StringWriter();
            e.printStackTrace(new PrintWriter(stringWriter));
            return stringWriter.toString();
        }
    }

    public static LoaderActivity getActivity() {
        return LoaderActivity.m_Activity;
    }

    public static View getMainView() {
        return LoaderActivity.m_Activity.m_View;
    }

    public static FrameLayout getFrameLayout() {
        return LoaderActivity.m_Activity.m_FrameLayout;
    }

    public static ListenerManager getListenerManager() {
        if (LoaderActivity.m_Activity.m_ListenerManager == null) {
            LoaderActivity.m_Activity.m_ListenerManager = new ListenerManager();
        }
        return LoaderActivity.m_Activity.m_ListenerManager;
    }

    public static void addActivityResultListener(ActivityResultListener activityResultListener) {
        getListenerManager().addActivityResultListener(activityResultListener);
    }

    public static boolean removeActivityResultListener(ActivityResultListener activityResultListener) {
        return getListenerManager().removeActivityResultListener(activityResultListener);
    }

    public static void notifyActivityResultListeners(ActivityResultEvent activityResultEvent) {
        getListenerManager().notifyActivityResultListeners(activityResultEvent);
    }

    public static void addRequestPermissionsResultListener(RequestPermissionsResultListener requestPermissionsResultListener) {
        getListenerManager().addRequestPermissionsResultListener(requestPermissionsResultListener);
    }

    public static boolean removeRequestPermissionsResultListener(RequestPermissionsResultListener requestPermissionsResultListener) {
        return getListenerManager().removeRequestPermissionsResultListener(requestPermissionsResultListener);
    }

    public static void notifyRequestPermissionsResultListeners(RequestPermissionsResultEvent requestPermissionsResultEvent) {
        getListenerManager().notifyRequestPermissionsResultListeners(requestPermissionsResultEvent);
    }

    public static void addSuspendResumeListener(SuspendResumeListener suspendResumeListener) {
        getListenerManager().addSuspendResumeListener(suspendResumeListener);
    }

    public static boolean removeSuspendResumeListener(SuspendResumeListener suspendResumeListener) {
        return getListenerManager().removeSuspendResumeListener(suspendResumeListener);
    }

    public static void notifySuspendResumeListeners(SuspendResumeEvent suspendResumeEvent) {
        getListenerManager().notifySuspendResumeListeners(suspendResumeEvent);
    }

    public static void addNewIntentListener(NewIntentListener newIntentListener) {
        getListenerManager().addNewIntentListener(newIntentListener);
    }

    public static boolean removeNewIntentListener(NewIntentListener newIntentListener) {
        return getListenerManager().removeNewIntentListener(newIntentListener);
    }

    public static void notifyNewIntentListeners(NewIntentEvent newIntentEvent) {
        getListenerManager().notifyNewIntentListeners(newIntentEvent);
    }

    public static void pushKeyListener(View.OnKeyListener onKeyListener) {
        getListenerManager().pushKeyListener(onKeyListener);
    }

    public static View.OnKeyListener popKeyListener() {
        return getListenerManager().popKeyListener();
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/LoaderAPI$ActivityResultEvent.smali */
    public static final class ActivityResultEvent {
        public Intent m_intent;
        public int m_requestCode;
        public int m_resultCode;

        public ActivityResultEvent(Intent intent, int i, int i2) {
            this.m_intent = intent;
            this.m_requestCode = i;
            this.m_resultCode = i2;
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/LoaderAPI$RequestPermissionsResultEvent.smali */
    public static final class RequestPermissionsResultEvent {
        public int[] m_grantResults;
        public String[] m_permissions;
        public int m_requestCode;

        public RequestPermissionsResultEvent(int i, String[] strArr, int[] iArr) {
            this.m_requestCode = i;
            this.m_permissions = strArr;
            this.m_grantResults = iArr;
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/LoaderAPI$NewIntentEvent.smali */
    public static final class NewIntentEvent {
        public final EventType eventType;
        public final Intent intent;

        /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/LoaderAPI$NewIntentEvent$EventType.smali */
        public enum EventType {
            NEWINTENT;

            /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
            public static EventType[] valuesCustom() {
                EventType[] eventTypeArrValuesCustom = values();
                int length = eventTypeArrValuesCustom.length;
                EventType[] eventTypeArr = new EventType[length];
                System.arraycopy(eventTypeArrValuesCustom, 0, eventTypeArr, 0, length);
                return eventTypeArr;
            }
        }

        public NewIntentEvent(EventType eventType, Intent intent) {
            this.eventType = eventType;
            this.intent = intent;
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/LoaderAPI$SuspendResumeEvent.smali */
    public static final class SuspendResumeEvent {
        public final EventType eventType;

        /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/LoaderAPI$SuspendResumeEvent$EventType.smali */
        public enum EventType {
            SUSPEND,
            RESUME,
            SHUTDOWN;

            /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
            public static EventType[] valuesCustom() {
                EventType[] eventTypeArrValuesCustom = values();
                int length = eventTypeArrValuesCustom.length;
                EventType[] eventTypeArr = new EventType[length];
                System.arraycopy(eventTypeArrValuesCustom, 0, eventTypeArr, 0, length);
                return eventTypeArr;
            }
        }

        public SuspendResumeEvent(EventType eventType) {
            this.eventType = eventType;
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/LoaderAPI$ListenerManager.smali */
    public static final class ListenerManager {
        private final WeakListeners<ActivityResultListener> activityResult;
        private final Stack<View.OnKeyListener> keys = new Stack<>();
        private final WeakListeners<NewIntentListener> newIntent;
        private final WeakListeners<RequestPermissionsResultListener> requestPermissionsResult;
        private final WeakListeners<SuspendResumeListener> suspendResume;

        public ListenerManager() {
            WeakListeners weakListeners = null;
            this.activityResult = new WeakListeners<>(weakListeners);
            this.requestPermissionsResult = new WeakListeners<>(weakListeners);
            this.suspendResume = new WeakListeners<>(weakListeners);
            this.newIntent = new WeakListeners<>(weakListeners);
        }

        public void addActivityResultListener(ActivityResultListener activityResultListener) {
            this.activityResult.add(activityResultListener);
        }

        public boolean removeActivityResultListener(ActivityResultListener activityResultListener) {
            return this.activityResult.remove(activityResultListener);
        }

        public void notifyActivityResultListeners(ActivityResultEvent activityResultEvent) {
            Iterator<ActivityResultListener> it = this.activityResult.snapshot().iterator();
            while (it.hasNext()) {
                it.next().onActivityResultEvent(activityResultEvent);
            }
        }

        public void addRequestPermissionsResultListener(RequestPermissionsResultListener requestPermissionsResultListener) {
            this.requestPermissionsResult.add(requestPermissionsResultListener);
        }

        public boolean removeRequestPermissionsResultListener(RequestPermissionsResultListener requestPermissionsResultListener) {
            return this.requestPermissionsResult.remove(requestPermissionsResultListener);
        }

        public void notifyRequestPermissionsResultListeners(RequestPermissionsResultEvent requestPermissionsResultEvent) {
            Iterator<RequestPermissionsResultListener> it = this.requestPermissionsResult.snapshot().iterator();
            while (it.hasNext()) {
                it.next().onRequestPermissionsResultEvent(requestPermissionsResultEvent);
            }
        }

        public void addSuspendResumeListener(SuspendResumeListener suspendResumeListener) {
            this.suspendResume.add(suspendResumeListener);
        }

        public boolean removeSuspendResumeListener(SuspendResumeListener suspendResumeListener) {
            return this.suspendResume.remove(suspendResumeListener);
        }

        public void notifySuspendResumeListeners(SuspendResumeEvent suspendResumeEvent) {
            Iterator<SuspendResumeListener> it = this.suspendResume.snapshot().iterator();
            while (it.hasNext()) {
                it.next().onSuspendResumeEvent(suspendResumeEvent);
            }
        }

        public void addNewIntentListener(NewIntentListener newIntentListener) {
            this.newIntent.add(newIntentListener);
        }

        public boolean removeNewIntentListener(NewIntentListener newIntentListener) {
            return this.newIntent.remove(newIntentListener);
        }

        public void notifyNewIntentListeners(NewIntentEvent newIntentEvent) {
            Iterator<NewIntentListener> it = this.newIntent.snapshot().iterator();
            while (it.hasNext()) {
                it.next().onNewIntentEvent(newIntentEvent);
            }
        }

        public void pushKeyListener(View.OnKeyListener onKeyListener) {
            this.keys.push(onKeyListener);
            LoaderAPI.getMainView().setOnKeyListener(onKeyListener);
        }

        public View.OnKeyListener popKeyListener() {
            View.OnKeyListener onKeyListenerPop = this.keys.empty() ? null : this.keys.pop();
            LoaderAPI.getMainView().setOnKeyListener(this.keys.empty() ? null : this.keys.peek());
            return onKeyListenerPop;
        }
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/LoaderAPI$WeakListeners.smali */
    private static final class WeakListeners<T> {
        private final ArrayList<WeakReference<T>> listeners;

        private WeakListeners() {
            this.listeners = new ArrayList<>();
        }

        /* synthetic */ WeakListeners(WeakListeners weakListeners) {
            this();
        }

        synchronized void add(T t) {
            if (t != null) {
                if (!snapshot().contains(t)) {
                    this.listeners.add(new WeakReference<>(t));
                }
            }
        }

        synchronized boolean remove(T t) {
            boolean z;
            z = false;
            for (int size = this.listeners.size() - 1; size >= 0; size--) {
                T t2 = this.listeners.get(size).get();
                if (t2 == null || t2 == t) {
                    this.listeners.remove(size);
                    z |= t2 == t;
                }
            }
            return z;
        }

        synchronized ArrayList<T> snapshot() {
            ArrayList<T> arrayList;
            arrayList = new ArrayList<>();
            for (int size = this.listeners.size() - 1; size >= 0; size--) {
                T t = this.listeners.get(size).get();
                if (t == null) {
                    this.listeners.remove(size);
                } else {
                    arrayList.add(0, t);
                }
            }
            return arrayList;
        }
    }
}
