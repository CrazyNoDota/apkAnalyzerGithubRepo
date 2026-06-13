package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0139c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class f2454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f2455b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f2454a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f2455b = cls2 != null;
    }

    public static boolean a() {
        return (f2454a == null || f2455b) ? false : true;
    }
}
