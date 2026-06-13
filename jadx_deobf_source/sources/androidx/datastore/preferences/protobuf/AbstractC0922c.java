package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0922c {

    /* JADX INFO: renamed from: a */
    public static final Class f2573a;

    /* JADX INFO: renamed from: b */
    public static final boolean f2574b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f2573a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f2574b = cls2 != null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m1932a() {
        return (f2573a == null || f2574b) ? false : true;
    }
}
