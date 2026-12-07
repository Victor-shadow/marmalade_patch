package com.google.android.gms.gcm;

import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import java.util.Iterator;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/gcm/GcmListenerService.smali */
public abstract class GcmListenerService extends Service {
    private int zzaLy;
    private final Object zzpV = new Object();
    private int zzaLz = 0;

    /* JADX INFO: renamed from: com.google.android.gms.gcm.GcmListenerService$2, reason: invalid class name */
    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/google/android/gms/gcm/GcmListenerService$2.smali */
    class AnonymousClass2 extends AsyncTask<Void, Void, Void> {
        final /* synthetic */ Intent val$intent;

        AnonymousClass2(Intent intent) {
            this.val$intent = intent;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            GcmListenerService.this.zzo(this.val$intent);
            return null;
        }
    }

    private void zzm(Intent intent) {
        PendingIntent pendingIntent = (PendingIntent) intent.getParcelableExtra("com.google.android.gms.gcm.PENDING_INTENT");
        if (pendingIntent != null) {
            try {
                pendingIntent.send();
            } catch (PendingIntent.CanceledException e) {
                Log.e("GcmListenerService", "Notification pending intent canceled");
            }
        }
        if (zzx(intent.getExtras())) {
            zza.zzf(this, intent);
        }
    }

    private void zzn(final Intent intent) {
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: com.google.android.gms.gcm.GcmListenerService.1
            @Override // java.lang.Runnable
            public void run() {
                GcmListenerService.this.zzo(intent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:11:0x0020  */
    public void zzo(Intent intent) {
        try {
            switch (intent.getAction()) {
                case "com.google.android.c2dm.intent.RECEIVE":
                    zzp(intent);
                    break;
                case "com.google.android.gms.gcm.NOTIFICATION_DISMISS":
                    if (zzx(intent.getExtras())) {
                        zza.zzg(this, intent);
                        break;
                    }
                    break;
                default:
                    Log.d("GcmListenerService", "Unknown intent action: " + intent.getAction());
                    break;
            }
            zzyh();
        } finally {
            GcmReceiver.completeWakefulIntent(intent);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0039  */
    private void zzp(Intent intent) {
        String stringExtra = intent.getStringExtra("message_type");
        if (stringExtra == null) {
            stringExtra = GoogleCloudMessaging.MESSAGE_TYPE_MESSAGE;
        }
        switch (stringExtra) {
            case "gcm":
                if (zzx(intent.getExtras())) {
                    zza.zze(this, intent);
                }
                zzq(intent);
                break;
            case "deleted_messages":
                onDeletedMessages();
                break;
            case "send_event":
                onMessageSent(intent.getStringExtra("google.message_id"));
                break;
            case "send_error":
                onSendError(intent.getStringExtra("google.message_id"), intent.getStringExtra("error"));
                break;
            default:
                Log.w("GcmListenerService", "Received message with unknown type: " + stringExtra);
                break;
        }
    }

    private void zzq(Intent intent) {
        Bundle extras = intent.getExtras();
        extras.remove("message_type");
        extras.remove("android.support.content.wakelockid");
        if (zzb.zzy(extras)) {
            if (!zzb.zzaI(this)) {
                zzb.zzc(this, getClass()).zzA(extras);
                return;
            } else {
                if (zzx(intent.getExtras())) {
                    zza.zzh(this, intent);
                }
                zzb.zzz(extras);
            }
        }
        String string = extras.getString("from");
        extras.remove("from");
        zzw(extras);
        onMessageReceived(string, extras);
    }

    static void zzw(Bundle bundle) {
        Iterator<String> it = bundle.keySet().iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (next != null && next.startsWith("google.c.")) {
                it.remove();
            }
        }
    }

    static boolean zzx(Bundle bundle) {
        return "1".equals(bundle.getString("google.c.a.e"));
    }

    private void zzyh() {
        synchronized (this.zzpV) {
            int i = this.zzaLz - 1;
            this.zzaLz = i;
            if (i == 0) {
                zzhd(this.zzaLy);
            }
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    public void onDeletedMessages() {
    }

    public void onMessageReceived(String str, Bundle bundle) {
    }

    public void onMessageSent(String str) {
    }

    public void onSendError(String str, String str2) {
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        synchronized (this.zzpV) {
            this.zzaLy = i2;
            this.zzaLz++;
        }
        if (intent == null) {
            zzyh();
            return 2;
        }
        if (!"com.google.android.gms.gcm.NOTIFICATION_OPEN".equals(intent.getAction())) {
            zzn(intent);
            return 3;
        }
        zzm(intent);
        zzyh();
        GcmReceiver.completeWakefulIntent(intent);
        return 3;
    }

    boolean zzhd(int i) {
        return stopSelfResult(i);
    }
}
