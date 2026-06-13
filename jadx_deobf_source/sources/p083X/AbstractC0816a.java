package p083X;

import android.os.Trace;

/* JADX INFO: renamed from: X.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0816a {
    /* JADX INFO: renamed from: a */
    public static void m1511a(String str, int i3) {
        Trace.beginAsyncSection(str, i3);
    }

    /* JADX INFO: renamed from: b */
    public static void m1512b(String str, int i3) {
        Trace.endAsyncSection(str, i3);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m1513c() {
        return Trace.isEnabled();
    }
}
