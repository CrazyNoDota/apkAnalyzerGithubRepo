package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import p003A2.AbstractC0010h;
import p128k.AbstractC1664d0;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1137b0 extends AbstractC1079I {

    /* JADX INFO: renamed from: h */
    public final transient Object f3123h;

    public C1137b0(Object obj) {
        this.f3123h = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f3123h.equals(obj);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1228y
    /* JADX INFO: renamed from: g */
    public final int mo2285g(Object[] objArr) {
        objArr[0] = this.f3123h;
        return 1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1079I, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f3123h.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new C1088L(this.f3123h);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1079I, com.google.android.gms.internal.play_billing.AbstractC1228y
    /* JADX INFO: renamed from: j */
    public final AbstractC1064D mo2286j() {
        Object[] objArr = {this.f3123h};
        for (int i3 = 0; i3 < 1; i3++) {
            C1055A c1055a = AbstractC1064D.f3000g;
            if (objArr[i3] == null) {
                throw new NullPointerException(AbstractC0010h.m15j("at index ", i3));
            }
        }
        return AbstractC1064D.m2283o(1, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return AbstractC1664d0.m3552b("[", this.f3123h.toString(), "]");
    }
}
