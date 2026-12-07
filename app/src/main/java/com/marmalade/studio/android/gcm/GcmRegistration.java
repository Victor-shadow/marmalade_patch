package com.marmalade.studio.android.gcm;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/marmalade/studio/android/gcm/GcmRegistration.smali */
public final class GcmRegistration {
    public static final long EXPIRY_MS = 604800000;
    private String token = "";

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/marmalade/studio/android/gcm/GcmRegistration$Cache.smali */
    public interface Cache {
        long expiration();

        void save(String str, int i, long j) throws Exception;

        String token();

        int version();
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/marmalade/studio/android/gcm/GcmRegistration$Clock.smali */
    public interface Clock {
        long now();
    }

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/marmalade/studio/android/gcm/GcmRegistration$Provider.smali */
    public interface Provider {
        String register(String str) throws Exception;
    }

    public synchronized String get(String str, int i, Clock clock, Cache cache, Provider provider) {
        long jNow = clock.now();
        String str2 = cache.token();
        if (str2 != null && str2.length() > 0 && cache.version() == i && jNow <= cache.expiration()) {
            this.token = str2;
        }
        if (this.token.length() == 0) {
            for (int i2 = 0; i2 < 3; i2++) {
                try {
                    String strRegister = provider.register(str);
                    if (strRegister == null) {
                        strRegister = "";
                    }
                    this.token = strRegister;
                    cache.save(strRegister, i, clock.now() + EXPIRY_MS);
                    break;
                } catch (Exception e) {
                }
            }
        }
        return this.token;
    }

    public synchronized void received(String str) {
        this.token = str;
    }

    public synchronized String current() {
        return this.token;
    }
}
