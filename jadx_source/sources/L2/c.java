package L2;

import g0.C0328i;
import r2.InterfaceC0675i;

/* JADX INFO: loaded from: classes.dex */
public final class c extends M2.f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0328i f1071i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0328i f1072j;

    public c(C0328i c0328i, InterfaceC0675i interfaceC0675i, int i3, int i4) {
        super(interfaceC0675i, i3, i4);
        this.f1071i = c0328i;
        this.f1072j = c0328i;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // M2.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(K2.p r6, r2.InterfaceC0670d r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof L2.b
            if (r0 == 0) goto L13
            r0 = r7
            L2.b r0 = (L2.b) r0
            int r1 = r0.f1070l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1070l = r1
            goto L1a
        L13:
            L2.b r0 = new L2.b
            t2.b r7 = (t2.b) r7
            r0.<init>(r5, r7)
        L1a:
            java.lang.Object r7 = r0.f1068j
            s2.a r1 = s2.EnumC0678a.f5389f
            int r2 = r0.f1070l
            p2.h r3 = p2.C0638h.f5170a
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            K2.p r6 = r0.f1067i
            T2.a.R(r7)
            goto L49
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            T2.a.R(r7)
            r0.f1067i = r6
            r0.f1070l = r4
            g0.i r7 = r5.f1071i
            java.lang.Object r7 = r7.i(r6, r0)
            if (r7 != r1) goto L45
            goto L46
        L45:
            r7 = r3
        L46:
            if (r7 != r1) goto L49
            return r1
        L49:
            K2.o r6 = (K2.o) r6
            K2.b r6 = r6.f1016i
            boolean r6 = r6.s()
            if (r6 == 0) goto L54
            return r3
        L54:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: L2.c.a(K2.p, r2.d):java.lang.Object");
    }

    @Override // M2.f
    public final M2.f b(InterfaceC0675i interfaceC0675i, int i3, int i4) {
        return new c(this.f1072j, interfaceC0675i, i3, i4);
    }

    @Override // M2.f
    public final String toString() {
        return "block[" + this.f1071i + "] -> " + super.toString();
    }
}
