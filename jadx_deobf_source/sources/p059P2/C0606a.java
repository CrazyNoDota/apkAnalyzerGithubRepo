package p059P2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p003A2.C0019q;
import p011C2.AbstractC0128e;

/* JADX INFO: renamed from: P2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0606a extends Thread {

    /* JADX INFO: renamed from: n */
    public static final AtomicIntegerFieldUpdater f1401n = AtomicIntegerFieldUpdater.newUpdater(C0606a.class, "workerCtl");

    /* JADX INFO: renamed from: f */
    public final C0618m f1402f;

    /* JADX INFO: renamed from: g */
    public final C0019q f1403g;

    /* JADX INFO: renamed from: h */
    public int f1404h;

    /* JADX INFO: renamed from: i */
    public long f1405i;
    private volatile int indexInArray;

    /* JADX INFO: renamed from: j */
    public long f1406j;

    /* JADX INFO: renamed from: k */
    public int f1407k;

    /* JADX INFO: renamed from: l */
    public boolean f1408l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ ExecutorC0607b f1409m;
    private volatile Object nextParkedWorker;
    private volatile int workerCtl;

    public C0606a(ExecutorC0607b executorC0607b, int i3) {
        this.f1409m = executorC0607b;
        setDaemon(true);
        this.f1402f = new C0618m();
        this.f1403g = new C0019q();
        this.f1404h = 4;
        this.nextParkedWorker = ExecutorC0607b.f1413p;
        AbstractC0128e.f192f.getClass();
        this.f1407k = AbstractC0128e.f193g.mo478a().nextInt();
        m1162f(i3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0043, code lost:
    
        r12 = p059P2.C0618m.f1441d.get(r3);
        r0 = p059P2.C0618m.f1440c.get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
    
        if (r12 == r0) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0057, code lost:
    
        if (p059P2.C0618m.f1442e.get(r3) != 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        r0 = r0 - 1;
        r5 = r3.m1174c(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
    
        if (r5 == null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0062, code lost:
    
        r2 = r5;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p059P2.AbstractRunnableC0613h m1157a(boolean r12) {
        /*
            r11 = this;
            int r0 = r11.f1404h
            r1 = 1
            r2 = 0
            P2.m r3 = r11.f1402f
            P2.b r4 = r11.f1409m
            if (r0 != r1) goto Lc
            goto L86
        Lc:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = p059P2.ExecutorC0607b.f1411n
        Le:
            P2.b r6 = r11.f1409m
            long r7 = r0.get(r6)
            r9 = 9223367638808264704(0x7ffffc0000000000, double:NaN)
            long r9 = r9 & r7
            r5 = 42
            long r9 = r9 >> r5
            int r5 = (int) r9
            if (r5 != 0) goto L75
            r3.getClass()
        L23:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r12 = p059P2.C0618m.f1439b
            java.lang.Object r0 = r12.get(r3)
            P2.h r0 = (p059P2.AbstractRunnableC0613h) r0
            if (r0 != 0) goto L2e
            goto L43
        L2e:
            P2.i r5 = r0.f1427g
            int r5 = r5.f1428a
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
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r12 = p059P2.C0618m.f1441d
            int r12 = r12.get(r3)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = p059P2.C0618m.f1440c
            int r0 = r0.get(r3)
        L4f:
            if (r12 == r0) goto L63
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r5 = p059P2.C0618m.f1442e
            int r5 = r5.get(r3)
            if (r5 != 0) goto L5a
            goto L63
        L5a:
            int r0 = r0 + (-1)
            P2.h r5 = r3.m1174c(r0, r1)
            if (r5 == 0) goto L4f
            r2 = r5
        L63:
            if (r2 != 0) goto L74
            P2.e r12 = r4.f1419k
            java.lang.Object r12 = r12.m1106d()
            r2 = r12
            P2.h r2 = (p059P2.AbstractRunnableC0613h) r2
            if (r2 != 0) goto L74
            P2.h r2 = r11.m1165i(r1)
        L74:
            return r2
        L75:
            r9 = 4398046511104(0x40000000000, double:2.1729236899484E-311)
            long r9 = r7 - r9
            java.util.concurrent.atomic.AtomicLongFieldUpdater r5 = p059P2.ExecutorC0607b.f1411n
            boolean r5 = r5.compareAndSet(r6, r7, r9)
            if (r5 == 0) goto Le
            r11.f1404h = r1
        L86:
            if (r12 == 0) goto Lba
            int r12 = r4.f1414f
            int r12 = r12 * 2
            int r12 = r11.m1160d(r12)
            if (r12 != 0) goto L93
            goto L94
        L93:
            r1 = 0
        L94:
            if (r1 == 0) goto L9d
            P2.h r12 = r11.m1161e()
            if (r12 == 0) goto L9d
            goto Lc6
        L9d:
            r3.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r12 = p059P2.C0618m.f1439b
            java.lang.Object r12 = r12.getAndSet(r3, r2)
            P2.h r12 = (p059P2.AbstractRunnableC0613h) r12
            if (r12 != 0) goto Lae
            P2.h r12 = r3.m1173b()
        Lae:
            if (r12 == 0) goto Lb1
            goto Lc6
        Lb1:
            if (r1 != 0) goto Lc1
            P2.h r12 = r11.m1161e()
            if (r12 == 0) goto Lc1
            goto Lc6
        Lba:
            P2.h r12 = r11.m1161e()
            if (r12 == 0) goto Lc1
            goto Lc6
        Lc1:
            r12 = 3
            P2.h r12 = r11.m1165i(r12)
        Lc6:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p059P2.C0606a.m1157a(boolean):P2.h");
    }

    /* JADX INFO: renamed from: b */
    public final int m1158b() {
        return this.indexInArray;
    }

    /* JADX INFO: renamed from: c */
    public final Object m1159c() {
        return this.nextParkedWorker;
    }

    /* JADX INFO: renamed from: d */
    public final int m1160d(int i3) {
        int i4 = this.f1407k;
        int i5 = i4 ^ (i4 << 13);
        int i6 = i5 ^ (i5 >> 17);
        int i7 = i6 ^ (i6 << 5);
        this.f1407k = i7;
        int i8 = i3 - 1;
        return (i8 & i3) == 0 ? i7 & i8 : (i7 & Integer.MAX_VALUE) % i3;
    }

    /* JADX INFO: renamed from: e */
    public final AbstractRunnableC0613h m1161e() {
        int iM1160d = m1160d(2);
        ExecutorC0607b executorC0607b = this.f1409m;
        if (iM1160d == 0) {
            AbstractRunnableC0613h abstractRunnableC0613h = (AbstractRunnableC0613h) executorC0607b.f1418j.m1106d();
            return abstractRunnableC0613h != null ? abstractRunnableC0613h : (AbstractRunnableC0613h) executorC0607b.f1419k.m1106d();
        }
        AbstractRunnableC0613h abstractRunnableC0613h2 = (AbstractRunnableC0613h) executorC0607b.f1419k.m1106d();
        return abstractRunnableC0613h2 != null ? abstractRunnableC0613h2 : (AbstractRunnableC0613h) executorC0607b.f1418j.m1106d();
    }

    /* JADX INFO: renamed from: f */
    public final void m1162f(int i3) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1409m.f1417i);
        sb.append("-worker-");
        sb.append(i3 == 0 ? "TERMINATED" : String.valueOf(i3));
        setName(sb.toString());
        this.indexInArray = i3;
    }

    /* JADX INFO: renamed from: g */
    public final void m1163g(Object obj) {
        this.nextParkedWorker = obj;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m1164h(int i3) {
        int i4 = this.f1404h;
        boolean z3 = i4 == 1;
        if (z3) {
            ExecutorC0607b.f1411n.addAndGet(this.f1409m, 4398046511104L);
        }
        if (i4 != i3) {
            this.f1404h = i3;
        }
        return z3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0082, code lost:
    
        r19 = r6;
        r6 = -2;
     */
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p059P2.AbstractRunnableC0613h m1165i(int r24) {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p059P2.C0606a.m1165i(int):P2.h");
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
        throw new UnsupportedOperationException("Method not decompiled: p059P2.C0606a.run():void");
    }
}
