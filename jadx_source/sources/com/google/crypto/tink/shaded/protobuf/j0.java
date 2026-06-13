package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends AbstractList implements F, RandomAccess {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final E f3214f;

    public j0(E e) {
        this.f3214f = e;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.F
    public final F a() {
        return this;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.F
    public final Object c(int i3) {
        return this.f3214f.f3142g.get(i3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.F
    public final List e() {
        return Collections.unmodifiableList(this.f3214f.f3142g);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.F
    public final void f(AbstractC0280i abstractC0280i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        return (String) this.f3214f.get(i3);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        i0 i0Var = new i0();
        i0Var.f3207f = this.f3214f.iterator();
        return i0Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i3) {
        h0 h0Var = new h0();
        h0Var.f3203f = this.f3214f.listIterator(i3);
        return h0Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3214f.size();
    }
}
