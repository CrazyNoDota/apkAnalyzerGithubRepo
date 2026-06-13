package p155r;

import android.media.AudioAttributes;

/* JADX INFO: renamed from: r.l */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2011l {
    /* JADX INFO: renamed from: a */
    public static AudioAttributes m3841a(AudioAttributes.Builder builder) {
        return builder.build();
    }

    /* JADX INFO: renamed from: b */
    public static AudioAttributes.Builder m3842b() {
        return new AudioAttributes.Builder();
    }

    /* JADX INFO: renamed from: c */
    public static AudioAttributes.Builder m3843c(AudioAttributes.Builder builder, int i3) {
        return builder.setContentType(i3);
    }

    /* JADX INFO: renamed from: d */
    public static AudioAttributes.Builder m3844d(AudioAttributes.Builder builder, int i3) {
        return builder.setLegacyStreamType(i3);
    }

    /* JADX INFO: renamed from: e */
    public static AudioAttributes.Builder m3845e(AudioAttributes.Builder builder, int i3) {
        return builder.setUsage(i3);
    }
}
