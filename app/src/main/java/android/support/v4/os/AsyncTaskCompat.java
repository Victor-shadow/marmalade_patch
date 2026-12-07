package android.support.v4.os;

import android.os.AsyncTask;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/android/support/v4/os/AsyncTaskCompat.smali */
public class AsyncTaskCompat {
    public static <Params, Progress, Result> AsyncTask<Params, Progress, Result> executeParallel(AsyncTask<Params, Progress, Result> task, Params... params) {
        if (task == null) {
            throw new IllegalArgumentException("task can not be null");
        }
        AsyncTaskCompatHoneycomb.executeParallel(task, params);
        return task;
    }
}
