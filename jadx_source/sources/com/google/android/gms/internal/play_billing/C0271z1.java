package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.z1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0271z1 implements F1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U0 f3126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0215g1 f3127b;

    public C0271z1(C0215g1 c0215g1, U0 u02) {
        C0215g1 c0215g12 = AbstractC0206d1.f2991a;
        this.f3127b = c0215g1;
        this.f3126a = u02;
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    public final boolean a(AbstractC0221i1 abstractC0221i1, Object obj) {
        return abstractC0221i1.zzc.equals(((AbstractC0221i1) obj).zzc);
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    public final void b(Object obj) {
        this.f3127b.getClass();
        C0215g1.d(obj);
        C0215g1 c0215g1 = AbstractC0206d1.f2991a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    public final void c(Object obj, byte[] bArr, int i3, int i4, X0 x02) {
        AbstractC0221i1 abstractC0221i1 = (AbstractC0221i1) obj;
        if (abstractC0221i1.zzc == J1.f2894f) {
            abstractC0221i1.zzc = J1.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    public final void d(Object obj, C0253t1 c0253t1) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    public final int e(AbstractC0221i1 abstractC0221i1) {
        J1 j12 = abstractC0221i1.zzc;
        int i3 = j12.f2898d;
        if (i3 != -1) {
            return i3;
        }
        int iG = 0;
        for (int i4 = 0; i4 < j12.f2895a; i4++) {
            int i5 = j12.f2896b[i4] >>> 3;
            C0197a1 c0197a1 = (C0197a1) j12.f2897c[i4];
            int iM0 = C0200b1.m0(8);
            int iM02 = C0200b1.m0(i5) + C0200b1.m0(16);
            int iM03 = C0200b1.m0(24);
            int i6 = c0197a1.i();
            iG += iM0 + iM0 + iM02 + A2.h.g(i6, i6, iM03);
        }
        j12.f2898d = iG;
        return iG;
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    public final void f(Object obj, Object obj2) {
        G1.s(obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    public final boolean g(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    public final int h(AbstractC0221i1 abstractC0221i1) {
        return abstractC0221i1.zzc.hashCode();
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    public final AbstractC0221i1 i() {
        U0 u02 = this.f3126a;
        return u02 instanceof AbstractC0221i1 ? (AbstractC0221i1) ((AbstractC0221i1) u02).d(4) : ((AbstractC0218h1) ((AbstractC0221i1) u02).d(5)).c();
    }
}
