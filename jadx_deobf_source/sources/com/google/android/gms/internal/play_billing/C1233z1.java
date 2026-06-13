package com.google.android.gms.internal.play_billing;

import p003A2.AbstractC0010h;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.z1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1233z1 implements InterfaceC1072F1 {

    /* JADX INFO: renamed from: a */
    public final AbstractC1115U0 f3268a;

    /* JADX INFO: renamed from: b */
    public final C1158g1 f3269b;

    public C1233z1(C1158g1 c1158g1, AbstractC1115U0 abstractC1115U0) {
        C1158g1 c1158g12 = AbstractC1146d1.f3132a;
        this.f3269b = c1158g1;
        this.f3268a = abstractC1115U0;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1072F1
    /* JADX INFO: renamed from: a */
    public final boolean mo2296a(AbstractC1166i1 abstractC1166i1, Object obj) {
        return abstractC1166i1.zzc.equals(((AbstractC1166i1) obj).zzc);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1072F1
    /* JADX INFO: renamed from: b */
    public final void mo2297b(Object obj) {
        this.f3269b.getClass();
        C1158g1.m2507d(obj);
        C1158g1 c1158g1 = AbstractC1146d1.f3132a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1072F1
    /* JADX INFO: renamed from: c */
    public final void mo2298c(Object obj, byte[] bArr, int i3, int i4, C1124X0 c1124x0) {
        AbstractC1166i1 abstractC1166i1 = (AbstractC1166i1) obj;
        if (abstractC1166i1.zzc == C1084J1.f3032f) {
            abstractC1166i1.zzc = C1084J1.m2339b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1072F1
    /* JADX INFO: renamed from: d */
    public final void mo2299d(Object obj, C1210t1 c1210t1) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1072F1
    /* JADX INFO: renamed from: e */
    public final int mo2300e(AbstractC1166i1 abstractC1166i1) {
        C1084J1 c1084j1 = abstractC1166i1.zzc;
        int i3 = c1084j1.f3036d;
        if (i3 != -1) {
            return i3;
        }
        int iM12g = 0;
        for (int i4 = 0; i4 < c1084j1.f3033a; i4++) {
            int i5 = c1084j1.f3034b[i4] >>> 3;
            C1134a1 c1134a1 = (C1134a1) c1084j1.f3035c[i4];
            int iM2435m0 = C1138b1.m2435m0(8);
            int iM2435m02 = C1138b1.m2435m0(i5) + C1138b1.m2435m0(16);
            int iM2435m03 = C1138b1.m2435m0(24);
            int iMo2412i = c1134a1.mo2412i();
            iM12g += iM2435m0 + iM2435m0 + iM2435m02 + AbstractC0010h.m12g(iMo2412i, iMo2412i, iM2435m03);
        }
        c1084j1.f3036d = iM12g;
        return iM12g;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1072F1
    /* JADX INFO: renamed from: f */
    public final void mo2301f(Object obj, Object obj2) {
        AbstractC1075G1.m2327s(obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1072F1
    /* JADX INFO: renamed from: g */
    public final boolean mo2302g(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1072F1
    /* JADX INFO: renamed from: h */
    public final int mo2303h(AbstractC1166i1 abstractC1166i1) {
        return abstractC1166i1.zzc.hashCode();
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1072F1
    /* JADX INFO: renamed from: i */
    public final AbstractC1166i1 mo2304i() {
        AbstractC1115U0 abstractC1115U0 = this.f3268a;
        return abstractC1115U0 instanceof AbstractC1166i1 ? (AbstractC1166i1) ((AbstractC1166i1) abstractC1115U0).mo2354d(4) : ((AbstractC1162h1) ((AbstractC1166i1) abstractC1115U0).mo2354d(5)).m2514c();
    }
}
