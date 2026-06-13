package K2;

import N2.u;
import N2.w;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes.dex */
public final class j extends u {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f1009j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicReferenceArray f1010k;

    public j(long j3, j jVar, b bVar, int i3) {
        super(j3, jVar, i3);
        this.f1009j = bVar;
        this.f1010k = new AtomicReferenceArray(d.f987b * 2);
    }

    @Override // N2.u
    public final int f() {
        return d.f987b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x005b, code lost:
    
        m(r7, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x005e, code lost:
    
        if (r1 == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0060, code lost:
    
        A2.i.b(r4);
        r7 = r4.f984g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0065, code lost:
    
        if (r7 == null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0067, code lost:
    
        r7 = N2.AbstractC0095a.a(r7, r0, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x006b, code lost:
    
        if (r7 == null) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x006d, code lost:
    
        I2.AbstractC0066w.d(r7, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0070, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:?, code lost:
    
        return;
     */
    @Override // N2.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(int r7, r2.InterfaceC0675i r8) {
        /*
            r6 = this;
            int r0 = K2.d.f987b
            if (r7 < r0) goto L6
            r1 = 1
            goto L7
        L6:
            r1 = 0
        L7:
            if (r1 == 0) goto La
            int r7 = r7 - r0
        La:
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r6.f1010k
            int r2 = r7 * 2
            java.lang.Object r0 = r0.get(r2)
        L12:
            java.lang.Object r2 = r6.k(r7)
            boolean r3 = r2 instanceof I2.m0
            K2.b r4 = r6.f1009j
            r5 = 0
            if (r3 != 0) goto L71
            boolean r3 = r2 instanceof K2.s
            if (r3 == 0) goto L22
            goto L71
        L22:
            N2.w r3 = K2.d.f994j
            if (r2 == r3) goto L5b
            N2.w r3 = K2.d.f995k
            if (r2 != r3) goto L2b
            goto L5b
        L2b:
            N2.w r3 = K2.d.f991g
            if (r2 == r3) goto L12
            N2.w r3 = K2.d.f990f
            if (r2 != r3) goto L34
            goto L12
        L34:
            N2.w r7 = K2.d.f993i
            if (r2 == r7) goto L5a
            N2.w r7 = K2.d.f989d
            if (r2 != r7) goto L3d
            goto L5a
        L3d:
            N2.w r7 = K2.d.f996l
            if (r2 != r7) goto L42
            return
        L42:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "unexpected state: "
            r8.<init>(r0)
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L5a:
            return
        L5b:
            r6.m(r7, r5)
            if (r1 == 0) goto L70
            A2.i.b(r4)
            z2.l r7 = r4.f984g
            if (r7 == 0) goto L70
            H0.b r7 = N2.AbstractC0095a.a(r7, r0, r5)
            if (r7 == 0) goto L70
            I2.AbstractC0066w.d(r7, r8)
        L70:
            return
        L71:
            if (r1 == 0) goto L76
            N2.w r3 = K2.d.f994j
            goto L78
        L76:
            N2.w r3 = K2.d.f995k
        L78:
            boolean r2 = r6.j(r2, r7, r3)
            if (r2 == 0) goto L12
            r6.m(r7, r5)
            r2 = r1 ^ 1
            r6.l(r7, r2)
            if (r1 == 0) goto L98
            A2.i.b(r4)
            z2.l r7 = r4.f984g
            if (r7 == 0) goto L98
            H0.b r7 = N2.AbstractC0095a.a(r7, r0, r5)
            if (r7 == 0) goto L98
            I2.AbstractC0066w.d(r7, r8)
        L98:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: K2.j.g(int, r2.i):void");
    }

    public final boolean j(Object obj, int i3, Object obj2) {
        AtomicReferenceArray atomicReferenceArray = this.f1010k;
        int i4 = (i3 * 2) + 1;
        while (!atomicReferenceArray.compareAndSet(i4, obj, obj2)) {
            if (atomicReferenceArray.get(i4) != obj) {
                return false;
            }
        }
        return true;
    }

    public final Object k(int i3) {
        return this.f1010k.get((i3 * 2) + 1);
    }

    public final void l(int i3, boolean z3) {
        if (z3) {
            b bVar = this.f1009j;
            A2.i.b(bVar);
            bVar.C((this.f1273h * ((long) d.f987b)) + ((long) i3));
        }
        h();
    }

    public final void m(int i3, Object obj) {
        this.f1010k.lazySet(i3 * 2, obj);
    }

    public final void n(int i3, w wVar) {
        this.f1010k.set((i3 * 2) + 1, wVar);
    }
}
