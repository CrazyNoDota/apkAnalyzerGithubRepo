package p035J;

import java.util.List;
import p003A2.AbstractC0011i;
import p008C.C0087k;
import p030H2.C0260k;
import p033I1.C0271C;
import p034I2.AbstractC0374w;
import p034I2.C0340a0;
import p034I2.C0350f0;
import p034I2.C0361l;
import p034I2.C0371t;
import p034I2.InterfaceC0330Q;
import p034I2.InterfaceC0372u;
import p041K2.AbstractC0457i;
import p042L.C0472e;
import p042L.C0475h;
import p044L2.InterfaceC0483d;
import p063Q2.AbstractC0627e;
import p063Q2.C0624b;
import p063Q2.C0626d;
import p150p2.C1947f;
import p154q2.AbstractC1988d;
import p157r2.InterfaceC2042d;
import p157r2.InterfaceC2047i;
import p164t2.AbstractC2081b;
import p164t2.AbstractC2085f;
import p180y1.C2169d;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: J.O */
/* JADX INFO: loaded from: classes.dex */
public final class C0392O implements InterfaceC0413h {

    /* JADX INFO: renamed from: f */
    public final C0472e f843f;

    /* JADX INFO: renamed from: g */
    public final C2169d f844g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC0372u f845h;

    /* JADX INFO: renamed from: k */
    public int f848k;

    /* JADX INFO: renamed from: l */
    public C0350f0 f849l;

    /* JADX INFO: renamed from: n */
    public final C0271C f851n;

    /* JADX INFO: renamed from: o */
    public final C1947f f852o;

    /* JADX INFO: renamed from: p */
    public final C1947f f853p;

    /* JADX INFO: renamed from: q */
    public final C0271C f854q;

    /* JADX INFO: renamed from: i */
    public final C0087k f846i = new C0087k(new C0425t(this, null));

    /* JADX INFO: renamed from: j */
    public final C0626d f847j = AbstractC0627e.m1180a();

    /* JADX INFO: renamed from: m */
    public final C0087k f850m = new C0087k(6);

    public C0392O(C0472e c0472e, List list, C2169d c2169d, InterfaceC0372u interfaceC0372u) {
        this.f843f = c0472e;
        this.f844g = c2169d;
        this.f845h = interfaceC0372u;
        C0271C c0271c = new C0271C();
        c0271c.f549i = this;
        c0271c.f546f = AbstractC0627e.m1180a();
        C0361l c0361l = new C0361l(true);
        c0361l.m819H(null);
        c0271c.f547g = c0361l;
        c0271c.f548h = AbstractC1988d.m3820S(list);
        this.f851n = c0271c;
        this.f852o = new C1947f(new C0418m(this, 1));
        this.f853p = new C1947f(new C0418m(this, 0));
        C0260k c0260k = new C0260k(1, this);
        C0389L c0389l = new C0389L(this, null);
        C0271C c0271c2 = new C0271C();
        c0271c2.f546f = interfaceC0372u;
        c0271c2.f547g = c0389l;
        c0271c2.f548h = AbstractC0457i.m957a(Integer.MAX_VALUE, 0, 6);
        c0271c2.f549i = new C0087k(5);
        InterfaceC0330Q interfaceC0330Q = (InterfaceC0330Q) interfaceC0372u.mo810j().mo832n(C0371t.f767g);
        if (interfaceC0330Q != null) {
            ((C0340a0) interfaceC0330Q).m820I(false, true, new C0624b(c0260k, 2, c0271c2));
        }
        this.f854q = c0271c2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m886a(p035J.C0392O r4, p164t2.AbstractC2081b r5) throws java.lang.Throwable {
        /*
            r4.getClass()
            boolean r0 = r5 instanceof p035J.C0426u
            if (r0 == 0) goto L16
            r0 = r5
            J.u r0 = (p035J.C0426u) r0
            int r1 = r0.f951m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f951m = r1
            goto L1b
        L16:
            J.u r0 = new J.u
            r0.<init>(r4, r5)
        L1b:
            java.lang.Object r5 = r0.f949k
            s2.a r1 = p160s2.EnumC2064a.f5641f
            int r2 = r0.f951m
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            Q2.d r4 = r0.f948j
            J.O r0 = r0.f947i
            p074T2.AbstractC0776a.m1422R(r5)
            r5 = r4
            r4 = r0
            goto L4a
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            p074T2.AbstractC0776a.m1422R(r5)
            r0.f947i = r4
            Q2.d r5 = r4.f847j
            r0.f948j = r5
            r0.f951m = r3
            java.lang.Object r0 = r5.m1177c(r0)
            if (r0 != r1) goto L4a
            goto L64
        L4a:
            r0 = 0
            int r1 = r4.f848k     // Catch: java.lang.Throwable -> L5d
            int r1 = r1 + (-1)
            r4.f848k = r1     // Catch: java.lang.Throwable -> L5d
            if (r1 != 0) goto L5f
            I2.f0 r1 = r4.f849l     // Catch: java.lang.Throwable -> L5d
            if (r1 == 0) goto L5a
            r1.mo790a(r0)     // Catch: java.lang.Throwable -> L5d
        L5a:
            r4.f849l = r0     // Catch: java.lang.Throwable -> L5d
            goto L5f
        L5d:
            r4 = move-exception
            goto L65
        L5f:
            r5.m1179e(r0)
            p2.h r1 = p150p2.C1949h.f5410a
        L64:
            return r1
        L65:
            r5.m1179e(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p035J.C0392O.m886a(J.O, t2.b):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|2|(2:4|(1:6)(1:7))(0)|8|(7:73|(1:(1:(1:13)(2:18|19))(3:20|21|22))(1:23)|14|63|(1:65)(1:66)|67|68)(4:24|74|25|(9:27|71|28|(1:76)|31|63|(0)(0)|67|68)(3:38|(1:40)(1:41)|(2:43|(2:45|(2:47|75))(2:54|55))(2:56|(2:58|59)(2:60|61))))|48|69|49|(1:77)|31|63|(0)(0)|67|68) */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00c1, code lost:
    
        r9 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Type inference failed for: r2v3, types: [t2.f, z2.p] */
    /* JADX WARN: Type inference failed for: r2v9, types: [t2.f, z2.p] */
    /* JADX WARN: Type inference failed for: r9v0, types: [J.O, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v9, types: [J.O] */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m887b(p035J.C0392O r9, p035J.C0394Q r10, p164t2.AbstractC2081b r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p035J.C0392O.m887b(J.O, J.Q, t2.b):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m888c(p035J.C0392O r4, p164t2.AbstractC2081b r5) throws java.lang.Throwable {
        /*
            r4.getClass()
            boolean r0 = r5 instanceof p035J.C0429x
            if (r0 == 0) goto L16
            r0 = r5
            J.x r0 = (p035J.C0429x) r0
            int r1 = r0.f964m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f964m = r1
            goto L1b
        L16:
            J.x r0 = new J.x
            r0.<init>(r4, r5)
        L1b:
            java.lang.Object r5 = r0.f962k
            s2.a r1 = p160s2.EnumC2064a.f5641f
            int r2 = r0.f964m
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            Q2.d r4 = r0.f961j
            J.O r0 = r0.f960i
            p074T2.AbstractC0776a.m1422R(r5)
            r5 = r4
            r4 = r0
            goto L4a
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            p074T2.AbstractC0776a.m1422R(r5)
            r0.f960i = r4
            Q2.d r5 = r4.f847j
            r0.f961j = r5
            r0.f964m = r3
            java.lang.Object r0 = r5.m1177c(r0)
            if (r0 != r1) goto L4a
            goto L67
        L4a:
            r0 = 0
            int r1 = r4.f848k     // Catch: java.lang.Throwable -> L60
            int r1 = r1 + r3
            r4.f848k = r1     // Catch: java.lang.Throwable -> L60
            if (r1 != r3) goto L62
            I2.u r1 = r4.f845h     // Catch: java.lang.Throwable -> L60
            J.z r2 = new J.z     // Catch: java.lang.Throwable -> L60
            r2.<init>(r4, r0)     // Catch: java.lang.Throwable -> L60
            I2.f0 r1 = p034I2.AbstractC0374w.m875g(r1, r2)     // Catch: java.lang.Throwable -> L60
            r4.f849l = r1     // Catch: java.lang.Throwable -> L60
            goto L62
        L60:
            r4 = move-exception
            goto L68
        L62:
            r5.m1179e(r0)
            p2.h r1 = p150p2.C1949h.f5410a
        L67:
            return r1
        L68:
            r5.m1179e(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p035J.C0392O.m888c(J.O, t2.b):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m889d(p035J.C0392O r8, boolean r9, p157r2.InterfaceC2042d r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p035J.C0392O.m889d(J.O, boolean, r2.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ea A[Catch: b -> 0x00ab, TryCatch #2 {b -> 0x00ab, blocks: (B:35:0x00a6, B:69:0x0144, B:40:0x00b4, B:66:0x0127, B:48:0x00d1, B:56:0x00ea, B:57:0x00ee, B:52:0x00da, B:63:0x0115), top: B:77:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m890e(p035J.C0392O r8, boolean r9, p164t2.AbstractC2081b r10) {
        /*
            Method dump skipped, instruction units count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p035J.C0392O.m890e(J.O, boolean, t2.b):java.lang.Object");
    }

    /* JADX INFO: renamed from: f */
    public final C0401Y m891f() {
        return (C0401Y) this.f853p.m3808a();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m892g(p164t2.AbstractC2081b r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof p035J.C0378A
            if (r0 == 0) goto L13
            r0 = r6
            J.A r0 = (p035J.C0378A) r0
            int r1 = r0.f784m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f784m = r1
            goto L18
        L13:
            J.A r0 = new J.A
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f782k
            s2.a r1 = p160s2.EnumC2064a.f5641f
            int r2 = r0.f784m
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            int r1 = r0.f781j
            J.O r0 = r0.f780i
            p074T2.AbstractC0776a.m1422R(r6)     // Catch: java.lang.Throwable -> L2e
            goto L66
        L2e:
            r6 = move-exception
            goto L6f
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L38:
            J.O r2 = r0.f780i
            p074T2.AbstractC0776a.m1422R(r6)
            goto L51
        L3e:
            p074T2.AbstractC0776a.m1422R(r6)
            J.Y r6 = r5.m891f()
            r0.f780i = r5
            r0.f784m = r4
            java.lang.Integer r6 = r6.m896a()
            if (r6 != r1) goto L50
            return r1
        L50:
            r2 = r5
        L51:
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            I1.C r4 = r2.f851n     // Catch: java.lang.Throwable -> L6d
            r0.f780i = r2     // Catch: java.lang.Throwable -> L6d
            r0.f781j = r6     // Catch: java.lang.Throwable -> L6d
            r0.f784m = r3     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r6 = r4.m698n(r0)     // Catch: java.lang.Throwable -> L6d
            if (r6 != r1) goto L66
            return r1
        L66:
            p2.h r6 = p150p2.C1949h.f5410a
            return r6
        L69:
            r1 = r6
            r6 = r0
            r0 = r2
            goto L6f
        L6d:
            r0 = move-exception
            goto L69
        L6f:
            C.k r0 = r0.f850m
            J.S r2 = new J.S
            r2.<init>(r6, r1)
            r0.m380D(r2)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p035J.C0392O.m892g(t2.b):java.lang.Object");
    }

    @Override // p035J.InterfaceC0413h
    public final InterfaceC0483d getData() {
        return this.f846i;
    }

    /* JADX INFO: renamed from: h */
    public final Object m893h(AbstractC2081b abstractC2081b) {
        return ((C0475h) this.f852o.m3808a()).m969a(new C0422q(3, (InterfaceC2042d) null), abstractC2081b);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m894i(java.lang.Object r12, boolean r13, p164t2.AbstractC2081b r14) throws java.lang.Throwable {
        /*
            r11 = this;
            boolean r0 = r14 instanceof p035J.C0390M
            if (r0 == 0) goto L13
            r0 = r14
            J.M r0 = (p035J.C0390M) r0
            int r1 = r0.f835l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f835l = r1
            goto L18
        L13:
            J.M r0 = new J.M
            r0.<init>(r11, r14)
        L18:
            java.lang.Object r14 = r0.f833j
            s2.a r1 = p160s2.EnumC2064a.f5641f
            int r2 = r0.f835l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            A2.o r12 = r0.f832i
            p074T2.AbstractC0776a.m1422R(r14)
            goto L58
        L29:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L31:
            p074T2.AbstractC0776a.m1422R(r14)
            A2.o r14 = new A2.o
            r14.<init>()
            p2.f r2 = r11.f852o
            java.lang.Object r2 = r2.m3808a()
            L.h r2 = (p042L.C0475h) r2
            J.N r10 = new J.N
            r9 = 0
            r4 = r10
            r5 = r14
            r6 = r11
            r7 = r12
            r8 = r13
            r4.<init>(r5, r6, r7, r8, r9)
            r0.f832i = r14
            r0.f835l = r3
            java.lang.Object r12 = r2.m970b(r10, r0)
            if (r12 != r1) goto L57
            return r1
        L57:
            r12 = r14
        L58:
            int r12 = r12.f20f
            java.lang.Integer r13 = new java.lang.Integer
            r13.<init>(r12)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: p035J.C0392O.m894i(java.lang.Object, boolean, t2.b):java.lang.Object");
    }

    @Override // p035J.InterfaceC0413h
    /* JADX INFO: renamed from: o */
    public final Object mo895o(InterfaceC2203p interfaceC2203p, AbstractC2085f abstractC2085f) {
        InterfaceC2047i interfaceC2047i = abstractC2085f.f5662g;
        AbstractC0011i.m23b(interfaceC2047i);
        C0408c0 c0408c0 = (C0408c0) interfaceC2047i.mo832n(C0406b0.f884f);
        if (c0408c0 != null) {
            c0408c0.m899f(this);
        }
        return AbstractC0374w.m882n(new C0408c0(c0408c0, this), new C0387J(this, interfaceC2203p, null), abstractC2085f);
    }
}
