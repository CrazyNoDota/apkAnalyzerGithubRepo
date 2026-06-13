package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes.dex */
public final class C extends D {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient int f2856h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final transient int f2857i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ D f2858j;

    public C(D d3, int i3, int i4) {
        this.f2858j = d3;
        this.f2856h = i3;
        this.f2857i = i4;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        AbstractC0212f1.h(i3, this.f2857i);
        return this.f2858j.get(i3 + this.f2856h);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0266y
    public final int h() {
        return this.f2858j.i() + this.f2856h + this.f2857i;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0266y
    public final int i() {
        return this.f2858j.i() + this.f2856h;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0266y
    public final boolean k() {
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0266y
    public final Object[] l() {
        return this.f2858j.l();
    }

    @Override // com.google.android.gms.internal.play_billing.D, java.util.List
    /* JADX INFO: renamed from: n */
    public final D subList(int i3, int i4) {
        AbstractC0212f1.E(i3, i4, this.f2857i);
        int i5 = this.f2856h;
        return this.f2858j.subList(i3 + i5, i4 + i5);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2857i;
    }
}
