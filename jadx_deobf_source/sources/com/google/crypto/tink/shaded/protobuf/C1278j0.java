package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1278j0 extends AbstractList implements InterfaceC1239F, RandomAccess {

    /* JADX INFO: renamed from: f */
    public final C1238E f3359f;

    public C1278j0(C1238E c1238e) {
        this.f3359f = c1238e;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1239F
    /* JADX INFO: renamed from: a */
    public final InterfaceC1239F mo2639a() {
        return this;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1239F
    /* JADX INFO: renamed from: c */
    public final Object mo2640c(int i3) {
        return this.f3359f.f3284g.get(i3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1239F
    /* JADX INFO: renamed from: e */
    public final List mo2642e() {
        return Collections.unmodifiableList(this.f3359f.f3284g);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1239F
    /* JADX INFO: renamed from: f */
    public final void mo2643f(AbstractC1275i abstractC1275i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        return (String) this.f3359f.get(i3);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        C1276i0 c1276i0 = new C1276i0();
        c1276i0.f3351f = this.f3359f.iterator();
        return c1276i0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i3) {
        C1274h0 c1274h0 = new C1274h0();
        c1274h0.f3347f = this.f3359f.listIterator(i3);
        return c1274h0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3359f.size();
    }
}
