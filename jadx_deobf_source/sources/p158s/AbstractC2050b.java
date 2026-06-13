package p158s;

import android.content.Context;

/* JADX INFO: renamed from: s.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2050b {
    /* JADX INFO: renamed from: a */
    public static int m3902a(Context context, int i3) {
        return context.getColor(i3);
    }

    /* JADX INFO: renamed from: b */
    public static <T> T m3903b(Context context, Class<T> cls) {
        return (T) context.getSystemService(cls);
    }

    /* JADX INFO: renamed from: c */
    public static String m3904c(Context context, Class<?> cls) {
        return context.getSystemServiceName(cls);
    }
}
