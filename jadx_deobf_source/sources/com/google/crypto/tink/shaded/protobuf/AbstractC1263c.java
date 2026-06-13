package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1263c {

    /* JADX INFO: renamed from: a */
    public static final Class f3328a;

    /* JADX INFO: renamed from: b */
    public static final boolean f3329b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f3328a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f3329b = cls2 != null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m2747a() {
        return (f3328a == null || f3329b) ? false : true;
    }
}
