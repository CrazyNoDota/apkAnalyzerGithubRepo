package P2;

import A2.q;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Thread {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f1347n = AtomicIntegerFieldUpdater.newUpdater(a.class, "workerCtl");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f1348f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q f1349g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1350h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f1351i;
    private volatile int indexInArray;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f1352j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1353k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1354l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ b f1355m;
    private volatile Object nextParkedWorker;
    private volatile int workerCtl;

    public a(b bVar, int i3) {
        this.f1355m = bVar;
        setDaemon(true);
        this.f1348f = new m();
        this.f1349g = new q();
        this.f1350h = 4;
        this.nextParkedWorker = b.f1359p;
        C2.e.f180f.getClass();
        this.f1353k = C2.e.f181g.a().nextInt();
        f(i3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0043, code lost:
    
        r12 = P2.m.f1386d.get(r3);
        r0 = P2.m.f1385c.get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
    
        if (r12 == r0) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0057, code lost:
    
        if (P2.m.e.get(r3) != 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        r0 = r0 - 1;
        r5 = r3.c(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
    
        if (r5 == null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0062, code lost:
    
        r2 = r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final P2.h a(boolean r12) {
        /*
            r11 = this;
            int r0 = r11.f1350h
            r1 = 1
            r2 = 0
            P2.m r3 = r11.f1348f
            P2.b r4 = r11.f1355m
            if (r0 != r1) goto Lc
            goto L86
        Lc:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = P2.b.f1357n
        Le:
            P2.b r6 = r11.f1355m
            long r7 = r0.get(r6)
            r9 = 9223367638808264704(0x7ffffc0000000000, double:NaN)
            long r9 = r9 & r7
            r5 = 42
            long r9 = r9 >> r5
            int r5 = (int) r9
            if (r5 != 0) goto L75
            r3.getClass()
        L23:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r12 = P2.m.f1384b
            java.lang.Object r0 = r12.get(r3)
            P2.h r0 = (P2.h) r0
            if (r0 != 0) goto L2e
            goto L43
        L2e:
            P2.i r5 = r0.f1373g
            int r5 = r5.f1374a
            if (r5 != r1) goto L43
        L34:
            boolean r5 = r12.compareAndSet(r3, r0, r2)
            if (r5 == 0) goto L3c
            r2 = r0
            goto L63
        L3c:
            java.lang.Object r5 = r12.get(r3)
            if (r5 == r0) goto L34
            goto L23
        L43:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r12 = P2.m.f1386d
            int r12 = r12.get(r3)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = P2.m.f1385c
            int r0 = r0.get(r3)
        L4f:
            if (r12 == r0) goto L63
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r5 = P2.m.e
            int r5 = r5.get(r3)
            if (r5 != 0) goto L5a
            goto L63
        L5a:
            int r0 = r0 + (-1)
            P2.h r5 = r3.c(r0, r1)
            if (r5 == 0) goto L4f
            r2 = r5
        L63:
            if (r2 != 0) goto L74
            P2.e r12 = r4.f1365k
            java.lang.Object r12 = r12.d()
            r2 = r12
            P2.h r2 = (P2.h) r2
            if (r2 != 0) goto L74
            P2.h r2 = r11.i(r1)
        L74:
            return r2
        L75:
            r9 = 4398046511104(0x40000000000, double:2.1729236899484E-311)
            long r9 = r7 - r9
            java.util.concurrent.atomic.AtomicLongFieldUpdater r5 = P2.b.f1357n
            boolean r5 = r5.compareAndSet(r6, r7, r9)
            if (r5 == 0) goto Le
            r11.f1350h = r1
        L86:
            if (r12 == 0) goto Lba
            int r12 = r4.f1360f
            int r12 = r12 * 2
            int r12 = r11.d(r12)
            if (r12 != 0) goto L93
            goto L94
        L93:
            r1 = 0
        L94:
            if (r1 == 0) goto L9d
            P2.h r12 = r11.e()
            if (r12 == 0) goto L9d
            goto Lc6
        L9d:
            r3.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r12 = P2.m.f1384b
            java.lang.Object r12 = r12.getAndSet(r3, r2)
            P2.h r12 = (P2.h) r12
            if (r12 != 0) goto Lae
            P2.h r12 = r3.b()
        Lae:
            if (r12 == 0) goto Lb1
            goto Lc6
        Lb1:
            if (r1 != 0) goto Lc1
            P2.h r12 = r11.e()
            if (r12 == 0) goto Lc1
            goto Lc6
        Lba:
            P2.h r12 = r11.e()
            if (r12 == 0) goto Lc1
            goto Lc6
        Lc1:
            r12 = 3
            P2.h r12 = r11.i(r12)
        Lc6:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: P2.a.a(boolean):P2.h");
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i3) {
        int i4 = this.f1353k;
        int i5 = i4 ^ (i4 << 13);
        int i6 = i5 ^ (i5 >> 17);
        int i7 = i6 ^ (i6 << 5);
        this.f1353k = i7;
        int i8 = i3 - 1;
        return (i8 & i3) == 0 ? i7 & i8 : (i7 & Integer.MAX_VALUE) % i3;
    }

    public final h e() {
        int iD = d(2);
        b bVar = this.f1355m;
        if (iD == 0) {
            h hVar = (h) bVar.f1364j.d();
            return hVar != null ? hVar : (h) bVar.f1365k.d();
        }
        h hVar2 = (h) bVar.f1365k.d();
        return hVar2 != null ? hVar2 : (h) bVar.f1364j.d();
    }

    public final void f(int i3) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1355m.f1363i);
        sb.append("-worker-");
        sb.append(i3 == 0 ? "TERMINATED" : String.valueOf(i3));
        setName(sb.toString());
        this.indexInArray = i3;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(int i3) {
        int i4 = this.f1350h;
        boolean z3 = i4 == 1;
        if (z3) {
            b.f1357n.addAndGet(this.f1355m, 4398046511104L);
        }
        if (i4 != i3) {
            this.f1350h = i3;
        }
        return z3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0082, code lost:
    
        r19 = r6;
        r6 = -2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final P2.h i(int r24) {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: P2.a.i(int):P2.h");
    }

    /* JADX WARN: Code restructure failed: missing block: B:121:0x0004, code lost:
    
        continue;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instruction units count: 401
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: P2.a.run():void");
    }
}
