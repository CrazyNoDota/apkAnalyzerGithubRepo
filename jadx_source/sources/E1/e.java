package E1;

import C1.k;
import G0.f;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f243d = TimeUnit.HOURS.toMillis(24);
    public static final long e = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f246c;

    public e() {
        if (f.f378h == null) {
            Pattern pattern = k.f175c;
            f.f378h = new f(2);
        }
        f fVar = f.f378h;
        if (k.f176d == null) {
            k.f176d = new k(fVar);
        }
        this.f244a = k.f176d;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean a() {
        /*
            r4 = this;
            monitor-enter(r4)
            int r0 = r4.f246c     // Catch: java.lang.Throwable -> L19
            if (r0 == 0) goto L1b
            C1.k r0 = r4.f244a     // Catch: java.lang.Throwable -> L19
            G0.f r0 = r0.f177a     // Catch: java.lang.Throwable -> L19
            r0.getClass()     // Catch: java.lang.Throwable -> L19
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L19
            long r2 = r4.f245b     // Catch: java.lang.Throwable -> L19
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L17
            goto L1b
        L17:
            r0 = 0
            goto L1c
        L19:
            r0 = move-exception
            goto L1e
        L1b:
            r0 = 1
        L1c:
            monitor-exit(r4)
            return r0
        L1e:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: E1.e.a():boolean");
    }

    public final synchronized void b(int i3) {
        long jMin;
        if ((i3 >= 200 && i3 < 300) || i3 == 401 || i3 == 404) {
            synchronized (this) {
                this.f246c = 0;
            }
            return;
        }
        this.f246c++;
        synchronized (this) {
            if (i3 == 429 || (i3 >= 500 && i3 < 600)) {
                double dPow = Math.pow(2.0d, this.f246c);
                this.f244a.getClass();
                jMin = (long) Math.min(dPow + ((long) (Math.random() * 1000.0d)), e);
            } else {
                jMin = f243d;
            }
            this.f244a.f177a.getClass();
            this.f245b = System.currentTimeMillis() + jMin;
        }
        return;
    }
}
