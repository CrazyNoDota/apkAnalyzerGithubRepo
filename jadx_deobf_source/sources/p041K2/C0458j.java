package p041K2;

import java.util.concurrent.atomic.AtomicReferenceArray;
import p003A2.AbstractC0011i;
import p052N2.AbstractC0573u;
import p052N2.C0575w;

/* JADX INFO: renamed from: K2.j */
/* JADX INFO: loaded from: classes.dex */
public final class C0458j extends AbstractC0573u {

    /* JADX INFO: renamed from: j */
    public final C0450b f1055j;

    /* JADX INFO: renamed from: k */
    public final AtomicReferenceArray f1056k;

    public C0458j(long j3, C0458j c0458j, C0450b c0450b, int i3) {
        super(j3, c0458j, i3);
        this.f1055j = c0450b;
        this.f1056k = new AtomicReferenceArray(AbstractC0452d.f1032b * 2);
    }

    @Override // p052N2.AbstractC0573u
    /* JADX INFO: renamed from: f */
    public final int mo959f() {
        return AbstractC0452d.f1032b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x005b, code lost:
    
        m964m(r7, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x005e, code lost:
    
        if (r1 == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0060, code lost:
    
        p003A2.AbstractC0011i.m23b(r4);
        r7 = r4.f1029g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0065, code lost:
    
        if (r7 == null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0067, code lost:
    
        r7 = p052N2.AbstractC0553a.m1080a(r7, r0, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x006b, code lost:
    
        if (r7 == null) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x006d, code lost:
    
        p034I2.AbstractC0374w.m872d(r7, r8);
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
    @Override // p052N2.AbstractC0573u
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo960g(int r7, p157r2.InterfaceC2047i r8) {
        /*
            r6 = this;
            int r0 = p041K2.AbstractC0452d.f1032b
            if (r7 < r0) goto L6
            r1 = 1
            goto L7
        L6:
            r1 = 0
        L7:
            if (r1 == 0) goto La
            int r7 = r7 - r0
        La:
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r6.f1056k
            int r2 = r7 * 2
            java.lang.Object r0 = r0.get(r2)
        L12:
            java.lang.Object r2 = r6.m962k(r7)
            boolean r3 = r2 instanceof p034I2.InterfaceC0364m0
            K2.b r4 = r6.f1055j
            r5 = 0
            if (r3 != 0) goto L71
            boolean r3 = r2 instanceof p041K2.C0467s
            if (r3 == 0) goto L22
            goto L71
        L22:
            N2.w r3 = p041K2.AbstractC0452d.f1040j
            if (r2 == r3) goto L5b
            N2.w r3 = p041K2.AbstractC0452d.f1041k
            if (r2 != r3) goto L2b
            goto L5b
        L2b:
            N2.w r3 = p041K2.AbstractC0452d.f1037g
            if (r2 == r3) goto L12
            N2.w r3 = p041K2.AbstractC0452d.f1036f
            if (r2 != r3) goto L34
            goto L12
        L34:
            N2.w r7 = p041K2.AbstractC0452d.f1039i
            if (r2 == r7) goto L5a
            N2.w r7 = p041K2.AbstractC0452d.f1034d
            if (r2 != r7) goto L3d
            goto L5a
        L3d:
            N2.w r7 = p041K2.AbstractC0452d.f1042l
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
            r6.m964m(r7, r5)
            if (r1 == 0) goto L70
            p003A2.AbstractC0011i.m23b(r4)
            z2.l r7 = r4.f1029g
            if (r7 == 0) goto L70
            H0.b r7 = p052N2.AbstractC0553a.m1080a(r7, r0, r5)
            if (r7 == 0) goto L70
            p034I2.AbstractC0374w.m872d(r7, r8)
        L70:
            return
        L71:
            if (r1 == 0) goto L76
            N2.w r3 = p041K2.AbstractC0452d.f1040j
            goto L78
        L76:
            N2.w r3 = p041K2.AbstractC0452d.f1041k
        L78:
            boolean r2 = r6.m961j(r2, r7, r3)
            if (r2 == 0) goto L12
            r6.m964m(r7, r5)
            r2 = r1 ^ 1
            r6.m963l(r7, r2)
            if (r1 == 0) goto L98
            p003A2.AbstractC0011i.m23b(r4)
            z2.l r7 = r4.f1029g
            if (r7 == 0) goto L98
            H0.b r7 = p052N2.AbstractC0553a.m1080a(r7, r0, r5)
            if (r7 == 0) goto L98
            p034I2.AbstractC0374w.m872d(r7, r8)
        L98:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p041K2.C0458j.mo960g(int, r2.i):void");
    }

    /* JADX INFO: renamed from: j */
    public final boolean m961j(Object obj, int i3, Object obj2) {
        AtomicReferenceArray atomicReferenceArray = this.f1056k;
        int i4 = (i3 * 2) + 1;
        while (!atomicReferenceArray.compareAndSet(i4, obj, obj2)) {
            if (atomicReferenceArray.get(i4) != obj) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    public final Object m962k(int i3) {
        return this.f1056k.get((i3 * 2) + 1);
    }

    /* JADX INFO: renamed from: l */
    public final void m963l(int i3, boolean z3) {
        if (z3) {
            C0450b c0450b = this.f1055j;
            AbstractC0011i.m23b(c0450b);
            c0450b.m934C((this.f1325h * ((long) AbstractC0452d.f1032b)) + ((long) i3));
        }
        m1115h();
    }

    /* JADX INFO: renamed from: m */
    public final void m964m(int i3, Object obj) {
        this.f1056k.lazySet(i3 * 2, obj);
    }

    /* JADX INFO: renamed from: n */
    public final void m965n(int i3, C0575w c0575w) {
        this.f1056k.set((i3 * 2) + 1, c0575w);
    }
}
