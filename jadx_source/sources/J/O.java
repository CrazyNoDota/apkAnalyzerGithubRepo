package J;

import I2.AbstractC0066w;
import I2.C0056l;
import I2.C0063t;
import I2.InterfaceC0064u;
import I2.f0;
import java.util.List;
import p2.C0636f;
import q2.AbstractC0645d;
import r2.InterfaceC0670d;
import r2.InterfaceC0675i;

/* JADX INFO: loaded from: classes.dex */
public final class O implements InterfaceC0077h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final L.e f800f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final y1.d f801g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final InterfaceC0064u f802h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f805k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public f0 f806l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final I1.C f808n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0636f f809o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C0636f f810p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final I1.C f811q;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C.k f803i = new C.k(new C0088t(this, null));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Q2.d f804j = Q2.e.a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C.k f807m = new C.k(6);

    public O(L.e eVar, List list, y1.d dVar, InterfaceC0064u interfaceC0064u) {
        this.f800f = eVar;
        this.f801g = dVar;
        this.f802h = interfaceC0064u;
        I1.C c3 = new I1.C();
        c3.f515i = this;
        c3.f512f = Q2.e.a();
        C0056l c0056l = new C0056l(true);
        c0056l.H(null);
        c3.f513g = c0056l;
        c3.f514h = AbstractC0645d.S(list);
        this.f808n = c3;
        this.f809o = new C0636f(new C0082m(this, 1));
        this.f810p = new C0636f(new C0082m(this, 0));
        H2.k kVar = new H2.k(1, this);
        L l3 = new L(this, null);
        I1.C c4 = new I1.C();
        c4.f512f = interfaceC0064u;
        c4.f513g = l3;
        c4.f514h = K2.i.a(Integer.MAX_VALUE, 0, 6);
        c4.f515i = new C.k(5);
        I2.Q q3 = (I2.Q) interfaceC0064u.j().n(C0063t.f725g);
        if (q3 != null) {
            ((I2.a0) q3).I(false, true, new Q2.b(kVar, 2, c4));
        }
        this.f811q = c4;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(J.O r4, t2.b r5) throws java.lang.Throwable {
        /*
            r4.getClass()
            boolean r0 = r5 instanceof J.C0089u
            if (r0 == 0) goto L16
            r0 = r5
            J.u r0 = (J.C0089u) r0
            int r1 = r0.f908m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f908m = r1
            goto L1b
        L16:
            J.u r0 = new J.u
            r0.<init>(r4, r5)
        L1b:
            java.lang.Object r5 = r0.f906k
            s2.a r1 = s2.EnumC0678a.f5389f
            int r2 = r0.f908m
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            Q2.d r4 = r0.f905j
            J.O r0 = r0.f904i
            T2.a.R(r5)
            r5 = r4
            r4 = r0
            goto L4a
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            T2.a.R(r5)
            r0.f904i = r4
            Q2.d r5 = r4.f804j
            r0.f905j = r5
            r0.f908m = r3
            java.lang.Object r0 = r5.c(r0)
            if (r0 != r1) goto L4a
            goto L64
        L4a:
            r0 = 0
            int r1 = r4.f805k     // Catch: java.lang.Throwable -> L5d
            int r1 = r1 + (-1)
            r4.f805k = r1     // Catch: java.lang.Throwable -> L5d
            if (r1 != 0) goto L5f
            I2.f0 r1 = r4.f806l     // Catch: java.lang.Throwable -> L5d
            if (r1 == 0) goto L5a
            r1.a(r0)     // Catch: java.lang.Throwable -> L5d
        L5a:
            r4.f806l = r0     // Catch: java.lang.Throwable -> L5d
            goto L5f
        L5d:
            r4 = move-exception
            goto L65
        L5f:
            r5.e(r0)
            p2.h r1 = p2.C0638h.f5170a
        L64:
            return r1
        L65:
            r5.e(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: J.O.a(J.O, t2.b):java.lang.Object");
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(J.O r9, J.Q r10, t2.b r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: J.O.b(J.O, J.Q, t2.b):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(J.O r4, t2.b r5) throws java.lang.Throwable {
        /*
            r4.getClass()
            boolean r0 = r5 instanceof J.C0092x
            if (r0 == 0) goto L16
            r0 = r5
            J.x r0 = (J.C0092x) r0
            int r1 = r0.f921m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f921m = r1
            goto L1b
        L16:
            J.x r0 = new J.x
            r0.<init>(r4, r5)
        L1b:
            java.lang.Object r5 = r0.f919k
            s2.a r1 = s2.EnumC0678a.f5389f
            int r2 = r0.f921m
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            Q2.d r4 = r0.f918j
            J.O r0 = r0.f917i
            T2.a.R(r5)
            r5 = r4
            r4 = r0
            goto L4a
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            T2.a.R(r5)
            r0.f917i = r4
            Q2.d r5 = r4.f804j
            r0.f918j = r5
            r0.f921m = r3
            java.lang.Object r0 = r5.c(r0)
            if (r0 != r1) goto L4a
            goto L67
        L4a:
            r0 = 0
            int r1 = r4.f805k     // Catch: java.lang.Throwable -> L60
            int r1 = r1 + r3
            r4.f805k = r1     // Catch: java.lang.Throwable -> L60
            if (r1 != r3) goto L62
            I2.u r1 = r4.f802h     // Catch: java.lang.Throwable -> L60
            J.z r2 = new J.z     // Catch: java.lang.Throwable -> L60
            r2.<init>(r4, r0)     // Catch: java.lang.Throwable -> L60
            I2.f0 r1 = I2.AbstractC0066w.g(r1, r2)     // Catch: java.lang.Throwable -> L60
            r4.f806l = r1     // Catch: java.lang.Throwable -> L60
            goto L62
        L60:
            r4 = move-exception
            goto L68
        L62:
            r5.e(r0)
            p2.h r1 = p2.C0638h.f5170a
        L67:
            return r1
        L68:
            r5.e(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: J.O.c(J.O, t2.b):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(J.O r8, boolean r9, r2.InterfaceC0670d r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: J.O.d(J.O, boolean, r2.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ea A[Catch: b -> 0x00ab, TryCatch #2 {b -> 0x00ab, blocks: (B:35:0x00a6, B:69:0x0144, B:40:0x00b4, B:66:0x0127, B:48:0x00d1, B:56:0x00ea, B:57:0x00ee, B:52:0x00da, B:63:0x0115), top: B:77:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object e(J.O r8, boolean r9, t2.b r10) {
        /*
            Method dump skipped, instruction units count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: J.O.e(J.O, boolean, t2.b):java.lang.Object");
    }

    public final Y f() {
        return (Y) this.f810p.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(t2.b r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof J.A
            if (r0 == 0) goto L13
            r0 = r6
            J.A r0 = (J.A) r0
            int r1 = r0.f741m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f741m = r1
            goto L18
        L13:
            J.A r0 = new J.A
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f739k
            s2.a r1 = s2.EnumC0678a.f5389f
            int r2 = r0.f741m
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            int r1 = r0.f738j
            J.O r0 = r0.f737i
            T2.a.R(r6)     // Catch: java.lang.Throwable -> L2e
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
            J.O r2 = r0.f737i
            T2.a.R(r6)
            goto L51
        L3e:
            T2.a.R(r6)
            J.Y r6 = r5.f()
            r0.f737i = r5
            r0.f741m = r4
            java.lang.Integer r6 = r6.a()
            if (r6 != r1) goto L50
            return r1
        L50:
            r2 = r5
        L51:
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            I1.C r4 = r2.f808n     // Catch: java.lang.Throwable -> L6d
            r0.f737i = r2     // Catch: java.lang.Throwable -> L6d
            r0.f738j = r6     // Catch: java.lang.Throwable -> L6d
            r0.f741m = r3     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r6 = r4.n(r0)     // Catch: java.lang.Throwable -> L6d
            if (r6 != r1) goto L66
            return r1
        L66:
            p2.h r6 = p2.C0638h.f5170a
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
            C.k r0 = r0.f807m
            J.S r2 = new J.S
            r2.<init>(r6, r1)
            r0.D(r2)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: J.O.g(t2.b):java.lang.Object");
    }

    @Override // J.InterfaceC0077h
    public final L2.d getData() {
        return this.f803i;
    }

    public final Object h(t2.b bVar) {
        return ((L.h) this.f809o.a()).a(new C0086q(3, (InterfaceC0670d) null), bVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(java.lang.Object r12, boolean r13, t2.b r14) throws java.lang.Throwable {
        /*
            r11 = this;
            boolean r0 = r14 instanceof J.M
            if (r0 == 0) goto L13
            r0 = r14
            J.M r0 = (J.M) r0
            int r1 = r0.f792l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f792l = r1
            goto L18
        L13:
            J.M r0 = new J.M
            r0.<init>(r11, r14)
        L18:
            java.lang.Object r14 = r0.f790j
            s2.a r1 = s2.EnumC0678a.f5389f
            int r2 = r0.f792l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            A2.o r12 = r0.f789i
            T2.a.R(r14)
            goto L58
        L29:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L31:
            T2.a.R(r14)
            A2.o r14 = new A2.o
            r14.<init>()
            p2.f r2 = r11.f809o
            java.lang.Object r2 = r2.a()
            L.h r2 = (L.h) r2
            J.N r10 = new J.N
            r9 = 0
            r4 = r10
            r5 = r14
            r6 = r11
            r7 = r12
            r8 = r13
            r4.<init>(r5, r6, r7, r8, r9)
            r0.f789i = r14
            r0.f792l = r3
            java.lang.Object r12 = r2.b(r10, r0)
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
        throw new UnsupportedOperationException("Method not decompiled: J.O.i(java.lang.Object, boolean, t2.b):java.lang.Object");
    }

    @Override // J.InterfaceC0077h
    public final Object o(z2.p pVar, t2.f fVar) {
        InterfaceC0675i interfaceC0675i = fVar.f5409g;
        A2.i.b(interfaceC0675i);
        c0 c0Var = (c0) interfaceC0675i.n(b0.f841f);
        if (c0Var != null) {
            c0Var.f(this);
        }
        return AbstractC0066w.n(new c0(c0Var, this), new J(this, pVar, null), fVar);
    }
}
