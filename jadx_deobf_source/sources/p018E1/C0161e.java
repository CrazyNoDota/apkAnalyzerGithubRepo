package p018E1;

import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import p010C1.C0123k;
import p024G0.C0214f;

/* JADX INFO: renamed from: E1.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0161e {

    /* JADX INFO: renamed from: d */
    public static final long f261d = TimeUnit.HOURS.toMillis(24);

    /* JADX INFO: renamed from: e */
    public static final long f262e = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: a */
    public final C0123k f263a;

    /* JADX INFO: renamed from: b */
    public long f264b;

    /* JADX INFO: renamed from: c */
    public int f265c;

    public C0161e() {
        if (C0214f.f406h == null) {
            Pattern pattern = C0123k.f187c;
            C0214f.f406h = new C0214f(2);
        }
        C0214f c0214f = C0214f.f406h;
        if (C0123k.f188d == null) {
            C0123k.f188d = new C0123k(c0214f);
        }
        this.f263a = C0123k.f188d;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean m531a() {
        /*
            r4 = this;
            monitor-enter(r4)
            int r0 = r4.f265c     // Catch: java.lang.Throwable -> L19
            if (r0 == 0) goto L1b
            C1.k r0 = r4.f263a     // Catch: java.lang.Throwable -> L19
            G0.f r0 = r0.f189a     // Catch: java.lang.Throwable -> L19
            r0.getClass()     // Catch: java.lang.Throwable -> L19
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L19
            long r2 = r4.f264b     // Catch: java.lang.Throwable -> L19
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
        throw new UnsupportedOperationException("Method not decompiled: p018E1.C0161e.m531a():boolean");
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m532b(int i3) {
        long jMin;
        if ((i3 >= 200 && i3 < 300) || i3 == 401 || i3 == 404) {
            synchronized (this) {
                this.f265c = 0;
            }
            return;
        }
        this.f265c++;
        synchronized (this) {
            if (i3 == 429 || (i3 >= 500 && i3 < 600)) {
                double dPow = Math.pow(2.0d, this.f265c);
                this.f263a.getClass();
                jMin = (long) Math.min(dPow + ((long) (Math.random() * 1000.0d)), f262e);
            } else {
                jMin = f261d;
            }
            this.f263a.f189a.getClass();
            this.f264b = System.currentTimeMillis() + jMin;
        }
        return;
    }
}
