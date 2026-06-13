package p142n2;

import android.os.Trace;
import p074T2.AbstractC0776a;

/* JADX INFO: renamed from: n2.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1888a implements AutoCloseable {
    /* JADX INFO: renamed from: a */
    public static String m3763a(String str) {
        if (str.length() < 124) {
            return str;
        }
        return str.substring(0, 124) + "...";
    }

    /* JADX INFO: renamed from: b */
    public static void m3764b(String str) {
        Trace.beginSection(AbstractC0776a.m1424T(m3763a(str)));
    }
}
