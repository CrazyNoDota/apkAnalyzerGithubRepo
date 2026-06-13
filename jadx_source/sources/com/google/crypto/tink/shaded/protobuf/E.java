package com.google.crypto.tink.shaded.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class E extends AbstractC0273b implements F, RandomAccess {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f3142g;

    static {
        new E(10).f3180f = false;
    }

    public E(int i3) {
        this(new ArrayList(i3));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.F
    public final F a() {
        return this.f3180f ? new j0(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i3, Object obj) {
        g();
        this.f3142g.add(i3, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0273b, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.f3142g.size(), collection);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.F
    public final Object c(int i3) {
        return this.f3142g.get(i3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0273b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        g();
        this.f3142g.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC0296z
    public final InterfaceC0296z d(int i3) {
        ArrayList arrayList = this.f3142g;
        if (i3 < arrayList.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList2 = new ArrayList(i3);
        arrayList2.addAll(arrayList);
        return new E(arrayList2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.F
    public final List e() {
        return Collections.unmodifiableList(this.f3142g);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.F
    public final void f(AbstractC0280i abstractC0280i) {
        g();
        this.f3142g.add(abstractC0280i);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        String str;
        ArrayList arrayList = this.f3142g;
        Object obj = arrayList.get(i3);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC0280i) {
            AbstractC0280i abstractC0280i = (AbstractC0280i) obj;
            abstractC0280i.getClass();
            Charset charset = A.f3128a;
            if (abstractC0280i.size() == 0) {
                str = "";
            } else {
                C0279h c0279h = (C0279h) abstractC0280i;
                str = new String(c0279h.f3202i, c0279h.l(), c0279h.size(), charset);
            }
            C0279h c0279h2 = (C0279h) abstractC0280i;
            int iL = c0279h2.l();
            if (r0.f3247a.y(c0279h2.f3202i, iL, c0279h2.size() + iL) == 0) {
                arrayList.set(i3, str);
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, A.f3128a);
            M0.a aVar = r0.f3247a;
            if (r0.f3247a.y(bArr, 0, bArr.length) == 0) {
                arrayList.set(i3, str);
            }
        }
        return str;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0273b, java.util.AbstractList, java.util.List
    public final Object remove(int i3) {
        g();
        Object objRemove = this.f3142g.remove(i3);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        if (!(objRemove instanceof AbstractC0280i)) {
            return new String((byte[]) objRemove, A.f3128a);
        }
        AbstractC0280i abstractC0280i = (AbstractC0280i) objRemove;
        abstractC0280i.getClass();
        Charset charset = A.f3128a;
        if (abstractC0280i.size() == 0) {
            return "";
        }
        C0279h c0279h = (C0279h) abstractC0280i;
        return new String(c0279h.f3202i, c0279h.l(), c0279h.size(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i3, Object obj) {
        g();
        Object obj2 = this.f3142g.set(i3, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof AbstractC0280i)) {
            return new String((byte[]) obj2, A.f3128a);
        }
        AbstractC0280i abstractC0280i = (AbstractC0280i) obj2;
        abstractC0280i.getClass();
        Charset charset = A.f3128a;
        if (abstractC0280i.size() == 0) {
            return "";
        }
        C0279h c0279h = (C0279h) abstractC0280i;
        return new String(c0279h.f3202i, c0279h.l(), c0279h.size(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3142g.size();
    }

    public E(ArrayList arrayList) {
        this.f3142g = arrayList;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0273b, java.util.AbstractList, java.util.List
    public final boolean addAll(int i3, Collection collection) {
        g();
        if (collection instanceof F) {
            collection = ((F) collection).e();
        }
        boolean zAddAll = this.f3142g.addAll(i3, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }
}
