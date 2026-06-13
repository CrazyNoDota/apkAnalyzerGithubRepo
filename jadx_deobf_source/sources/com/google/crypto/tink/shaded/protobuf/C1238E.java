package com.google.crypto.tink.shaded.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import p046M0.AbstractC0511a;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.E */
/* JADX INFO: loaded from: classes.dex */
public final class C1238E extends AbstractC1261b implements InterfaceC1239F, RandomAccess {

    /* JADX INFO: renamed from: g */
    public final ArrayList f3284g;

    static {
        new C1238E(10).f3323f = false;
    }

    public C1238E(int i3) {
        this(new ArrayList(i3));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1239F
    /* JADX INFO: renamed from: a */
    public final InterfaceC1239F mo2639a() {
        return this.f3323f ? new C1278j0(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i3, Object obj) {
        m2741g();
        this.f3284g.add(i3, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1261b, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.f3284g.size(), collection);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1239F
    /* JADX INFO: renamed from: c */
    public final Object mo2640c(int i3) {
        return this.f3284g.get(i3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1261b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m2741g();
        this.f3284g.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1302z
    /* JADX INFO: renamed from: d */
    public final InterfaceC1302z mo2641d(int i3) {
        ArrayList arrayList = this.f3284g;
        if (i3 < arrayList.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList2 = new ArrayList(i3);
        arrayList2.addAll(arrayList);
        return new C1238E(arrayList2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1239F
    /* JADX INFO: renamed from: e */
    public final List mo2642e() {
        return Collections.unmodifiableList(this.f3284g);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC1239F
    /* JADX INFO: renamed from: f */
    public final void mo2643f(AbstractC1275i abstractC1275i) {
        m2741g();
        this.f3284g.add(abstractC1275i);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        String str;
        ArrayList arrayList = this.f3284g;
        Object obj = arrayList.get(i3);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC1275i) {
            AbstractC1275i abstractC1275i = (AbstractC1275i) obj;
            abstractC1275i.getClass();
            Charset charset = AbstractC1234A.f3270a;
            if (abstractC1275i.size() == 0) {
                str = "";
            } else {
                C1273h c1273h = (C1273h) abstractC1275i;
                str = new String(c1273h.f3346i, c1273h.mo2803l(), c1273h.size(), charset);
            }
            C1273h c1273h2 = (C1273h) abstractC1275i;
            int iMo2803l = c1273h2.mo2803l();
            if (AbstractC1294r0.f3394a.mo1048y(c1273h2.f3346i, iMo2803l, c1273h2.size() + iMo2803l) == 0) {
                arrayList.set(i3, str);
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, AbstractC1234A.f3270a);
            AbstractC0511a abstractC0511a = AbstractC1294r0.f3394a;
            if (AbstractC1294r0.f3394a.mo1048y(bArr, 0, bArr.length) == 0) {
                arrayList.set(i3, str);
            }
        }
        return str;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1261b, java.util.AbstractList, java.util.List
    public final Object remove(int i3) {
        m2741g();
        Object objRemove = this.f3284g.remove(i3);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        if (!(objRemove instanceof AbstractC1275i)) {
            return new String((byte[]) objRemove, AbstractC1234A.f3270a);
        }
        AbstractC1275i abstractC1275i = (AbstractC1275i) objRemove;
        abstractC1275i.getClass();
        Charset charset = AbstractC1234A.f3270a;
        if (abstractC1275i.size() == 0) {
            return "";
        }
        C1273h c1273h = (C1273h) abstractC1275i;
        return new String(c1273h.f3346i, c1273h.mo2803l(), c1273h.size(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i3, Object obj) {
        m2741g();
        Object obj2 = this.f3284g.set(i3, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof AbstractC1275i)) {
            return new String((byte[]) obj2, AbstractC1234A.f3270a);
        }
        AbstractC1275i abstractC1275i = (AbstractC1275i) obj2;
        abstractC1275i.getClass();
        Charset charset = AbstractC1234A.f3270a;
        if (abstractC1275i.size() == 0) {
            return "";
        }
        C1273h c1273h = (C1273h) abstractC1275i;
        return new String(c1273h.f3346i, c1273h.mo2803l(), c1273h.size(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3284g.size();
    }

    public C1238E(ArrayList arrayList) {
        this.f3284g = arrayList;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1261b, java.util.AbstractList, java.util.List
    public final boolean addAll(int i3, Collection collection) {
        m2741g();
        if (collection instanceof InterfaceC1239F) {
            collection = ((InterfaceC1239F) collection).mo2642e();
        }
        boolean zAddAll = this.f3284g.addAll(i3, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }
}
