package P2;

import N2.AbstractC0095a;
import N2.x;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f1376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f1377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f1378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f1379d;
    public static final long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f1380f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i f1381g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i f1382h;

    static {
        String property;
        int i3 = x.f1277a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        f1376a = property;
        f1377b = AbstractC0095a.j("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i4 = x.f1277a;
        if (i4 < 2) {
            i4 = 2;
        }
        f1378c = AbstractC0095a.k("kotlinx.coroutines.scheduler.core.pool.size", i4, 1, 0, 8);
        f1379d = AbstractC0095a.k("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4);
        e = TimeUnit.SECONDS.toNanos(AbstractC0095a.j("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f1380f = f.f1370a;
        f1381g = new i(0);
        f1382h = new i(1);
    }
}
