package p059P2;

import java.util.concurrent.TimeUnit;
import p052N2.AbstractC0553a;
import p052N2.AbstractC0576x;

/* JADX INFO: renamed from: P2.k */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0616k {

    /* JADX INFO: renamed from: a */
    public static final String f1430a;

    /* JADX INFO: renamed from: b */
    public static final long f1431b;

    /* JADX INFO: renamed from: c */
    public static final int f1432c;

    /* JADX INFO: renamed from: d */
    public static final int f1433d;

    /* JADX INFO: renamed from: e */
    public static final long f1434e;

    /* JADX INFO: renamed from: f */
    public static final C0611f f1435f;

    /* JADX INFO: renamed from: g */
    public static final C0614i f1436g;

    /* JADX INFO: renamed from: h */
    public static final C0614i f1437h;

    static {
        String property;
        int i3 = AbstractC0576x.f1329a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        f1430a = property;
        f1431b = AbstractC0553a.m1089j("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i4 = AbstractC0576x.f1329a;
        if (i4 < 2) {
            i4 = 2;
        }
        f1432c = AbstractC0553a.m1090k("kotlinx.coroutines.scheduler.core.pool.size", i4, 1, 0, 8);
        f1433d = AbstractC0553a.m1090k("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4);
        f1434e = TimeUnit.SECONDS.toNanos(AbstractC0553a.m1089j("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f1435f = C0611f.f1424a;
        f1436g = new C0614i(0);
        f1437h = new C0614i(1);
    }
}
