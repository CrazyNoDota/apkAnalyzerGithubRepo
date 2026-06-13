package p044L2;

import p048M2.AbstractC0523f;
import p113g0.C1371i;
import p157r2.InterfaceC2047i;

/* JADX INFO: renamed from: L2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0482c extends AbstractC0523f {

    /* JADX INFO: renamed from: i */
    public final C1371i f1119i;

    /* JADX INFO: renamed from: j */
    public final C1371i f1120j;

    public C0482c(C1371i c1371i, InterfaceC2047i interfaceC2047i, int i3, int i4) {
        super(interfaceC2047i, i3, i4);
        this.f1119i = c1371i;
        this.f1120j = c1371i;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // p048M2.AbstractC0523f
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo972a(p041K2.InterfaceC0464p r6, p157r2.InterfaceC2042d r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof p044L2.C0481b
            if (r0 == 0) goto L13
            r0 = r7
            L2.b r0 = (p044L2.C0481b) r0
            int r1 = r0.f1118l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1118l = r1
            goto L1a
        L13:
            L2.b r0 = new L2.b
            t2.b r7 = (p164t2.AbstractC2081b) r7
            r0.<init>(r5, r7)
        L1a:
            java.lang.Object r7 = r0.f1116j
            s2.a r1 = p160s2.EnumC2064a.f5641f
            int r2 = r0.f1118l
            p2.h r3 = p150p2.C1949h.f5410a
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            K2.p r6 = r0.f1115i
            p074T2.AbstractC0776a.m1422R(r7)
            goto L49
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            p074T2.AbstractC0776a.m1422R(r7)
            r0.f1115i = r6
            r0.f1118l = r4
            g0.i r7 = r5.f1119i
            java.lang.Object r7 = r7.mo664i(r6, r0)
            if (r7 != r1) goto L45
            goto L46
        L45:
            r7 = r3
        L46:
            if (r7 != r1) goto L49
            return r1
        L49:
            K2.o r6 = (p041K2.C0463o) r6
            K2.b r6 = r6.f1062i
            boolean r6 = r6.m949s()
            if (r6 == 0) goto L54
            return r3
        L54:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p044L2.C0482c.mo972a(K2.p, r2.d):java.lang.Object");
    }

    @Override // p048M2.AbstractC0523f
    /* JADX INFO: renamed from: b */
    public final AbstractC0523f mo973b(InterfaceC2047i interfaceC2047i, int i3, int i4) {
        return new C0482c(this.f1120j, interfaceC2047i, i3, i4);
    }

    @Override // p048M2.AbstractC0523f
    public final String toString() {
        return "block[" + this.f1119i + "] -> " + super.toString();
    }
}
