package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.C */
/* JADX INFO: loaded from: classes.dex */
public final class C1061C extends AbstractC1064D {

    /* JADX INFO: renamed from: h */
    public final transient int f2994h;

    /* JADX INFO: renamed from: i */
    public final transient int f2995i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ AbstractC1064D f2996j;

    public C1061C(AbstractC1064D abstractC1064D, int i3, int i4) {
        this.f2996j = abstractC1064D;
        this.f2994h = i3;
        this.f2995i = i4;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        AbstractC1154f1.m2480h(i3, this.f2995i);
        return this.f2996j.get(i3 + this.f2994h);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1228y
    /* JADX INFO: renamed from: h */
    public final int mo2279h() {
        return this.f2996j.mo2280i() + this.f2994h + this.f2995i;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1228y
    /* JADX INFO: renamed from: i */
    public final int mo2280i() {
        return this.f2996j.mo2280i() + this.f2994h;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1228y
    /* JADX INFO: renamed from: k */
    public final boolean mo2276k() {
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1228y
    /* JADX INFO: renamed from: l */
    public final Object[] mo2281l() {
        return this.f2996j.mo2281l();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1064D, java.util.List
    /* JADX INFO: renamed from: n */
    public final AbstractC1064D subList(int i3, int i4) {
        AbstractC1154f1.m2463E(i3, i4, this.f2995i);
        int i5 = this.f2994h;
        return this.f2996j.subList(i3 + i5, i4 + i5);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2995i;
    }
}
