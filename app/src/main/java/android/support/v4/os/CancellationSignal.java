package android.support.v4.os;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/android/support/v4/os/CancellationSignal.smali */
public final class CancellationSignal {
    private boolean mCancelInProgress;
    private Object mCancellationSignalObj;
    private boolean mIsCanceled;
    private OnCancelListener mOnCancelListener;

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/android/support/v4/os/CancellationSignal$OnCancelListener.smali */
    public interface OnCancelListener {
        void onCancel();
    }

    public boolean isCanceled() {
        boolean z;
        synchronized (this) {
            z = this.mIsCanceled;
        }
        return z;
    }

    public void throwIfCanceled() {
        if (isCanceled()) {
            throw new OperationCanceledException();
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0048 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void cancel() throws java.lang.Throwable {
        /*
            r5 = this;
            monitor-enter(r5)
            r0 = 0
            boolean r1 = r5.mIsCanceled     // Catch: java.lang.Throwable -> L44
            if (r1 == 0) goto L8
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L44
            return
        L8:
            r1 = 1
            r5.mIsCanceled = r1     // Catch: java.lang.Throwable -> L44
            r5.mCancelInProgress = r1     // Catch: java.lang.Throwable -> L44
            android.support.v4.os.CancellationSignal$OnCancelListener r1 = r5.mOnCancelListener     // Catch: java.lang.Throwable -> L44
            java.lang.Object r0 = r5.mCancellationSignalObj     // Catch: java.lang.Throwable -> L3e
            r2 = r0
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L39
            r0 = 0
            if (r1 == 0) goto L1c
            r1.onCancel()     // Catch: java.lang.Throwable -> L1a
            goto L1c
        L1a:
            r3 = move-exception
            goto L22
        L1c:
            if (r2 == 0) goto L2d
            android.support.v4.os.CancellationSignalCompatJellybean.cancel(r2)     // Catch: java.lang.Throwable -> L1a
            goto L2d
        L22:
            monitor-enter(r5)
            r5.mCancelInProgress = r0     // Catch: java.lang.Throwable -> L2a
            r5.notifyAll()     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L2a
            throw r3
        L2a:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L2a
            throw r0
        L2d:
            monitor-enter(r5)
            r5.mCancelInProgress = r0     // Catch: java.lang.Throwable -> L36
            r5.notifyAll()     // Catch: java.lang.Throwable -> L36
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L36
            return
        L36:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L36
            throw r0
        L39:
            r0 = move-exception
            r4 = r1
            r1 = r0
            r0 = r4
            goto L46
        L3e:
            r2 = move-exception
            r4 = r2
            r2 = r0
            r0 = r1
            r1 = r4
            goto L46
        L44:
            r1 = move-exception
            r2 = r0
        L46:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L48
            throw r1
        L48:
            r1 = move-exception
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.os.CancellationSignal.cancel():void");
    }

    public void setOnCancelListener(OnCancelListener listener) {
        synchronized (this) {
            waitForCancelFinishedLocked();
            if (this.mOnCancelListener == listener) {
                return;
            }
            this.mOnCancelListener = listener;
            if (this.mIsCanceled && listener != null) {
                listener.onCancel();
            }
        }
    }

    public Object getCancellationSignalObject() {
        Object obj;
        synchronized (this) {
            if (this.mCancellationSignalObj == null) {
                Object objCreate = CancellationSignalCompatJellybean.create();
                this.mCancellationSignalObj = objCreate;
                if (this.mIsCanceled) {
                    CancellationSignalCompatJellybean.cancel(objCreate);
                }
            }
            obj = this.mCancellationSignalObj;
        }
        return obj;
    }

    private void waitForCancelFinishedLocked() {
        while (this.mCancelInProgress) {
            try {
                wait();
            } catch (InterruptedException e) {
            }
        }
    }
}
