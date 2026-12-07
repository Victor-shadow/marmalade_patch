package com.ideaworks3d.marmalade;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/MediaCodecService.smali */
public final class MediaCodecService {
    private MediaCodecService() {
    }

    private static boolean hasDecoder(String str) {
        int codecCount = MediaCodecList.getCodecCount();
        for (int i = 0; i < codecCount; i++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
            if (!codecInfoAt.isEncoder()) {
                for (String str2 : codecInfoAt.getSupportedTypes()) {
                    if (str.equalsIgnoreCase(str2)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static int supports(int i, int i2) {
        try {
            if (i == 0) {
                switch (i2) {
                    case 2:
                        return hasDecoder("audio/mpeg") ? 1 : 0;
                    case 3:
                    case 9:
                        return hasDecoder("audio/mp4a-latm") ? 1 : 0;
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    default:
                        return 0;
                    case 8:
                        if (!hasDecoder("audio/3gpp") && !hasDecoder("audio/amr-wb")) {
                            return 0;
                        }
                        return 1;
                    case 10:
                        return hasDecoder("audio/vorbis") ? 1 : 0;
                }
            }
            if (i != 1) {
                return -1;
            }
            switch (i2) {
                case 1:
                    return (hasDecoder("video/mp4v-es") || hasDecoder("video/avc")) ? 1 : 0;
                case 2:
                    if (!hasDecoder("video/3gpp") && !hasDecoder("video/avc")) {
                        return 0;
                    }
                    return 1;
                case 3:
                default:
                    return 0;
                case 4:
                    return hasDecoder("video/3gpp") ? 1 : 0;
                case 5:
                case 9:
                    return hasDecoder("video/avc") ? 1 : 0;
                case 6:
                    if (!hasDecoder("audio/3gpp") && !hasDecoder("audio/amr-wb")) {
                        return 0;
                    }
                    return 1;
                case 7:
                case 10:
                    return hasDecoder("audio/mp4a-latm") ? 1 : 0;
                case 8:
                    return hasDecoder("video/mp4v-es") ? 1 : 0;
            }
        } catch (LinkageError e) {
            return -1;
        } catch (RuntimeException e2) {
            return -1;
        }
    }
}
