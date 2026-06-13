package p143o;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: o.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1892b extends C1901k implements Map {

    /* JADX INFO: renamed from: m */
    public C1891a f5266m;

    @Override // java.util.Map
    public final Set entrySet() {
        if (this.f5266m == null) {
            this.f5266m = new C1891a(0, this);
        }
        C1891a c1891a = this.f5266m;
        if (((C1898h) c1891a.f3484a) == null) {
            c1891a.f3484a = new C1898h(c1891a, 0);
        }
        return (C1898h) c1891a.f3484a;
    }

    @Override // java.util.Map
    public final Set keySet() {
        if (this.f5266m == null) {
            this.f5266m = new C1891a(0, this);
        }
        C1891a c1891a = this.f5266m;
        if (((C1898h) c1891a.f3485b) == null) {
            c1891a.f3485b = new C1898h(c1891a, 1);
        }
        return (C1898h) c1891a.f3485b;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        int size = map.size() + this.f5307h;
        int i3 = this.f5307h;
        int[] iArr = this.f5305f;
        if (iArr.length < size) {
            Object[] objArr = this.f5306g;
            m3777a(size);
            if (this.f5307h > 0) {
                System.arraycopy(iArr, 0, this.f5305f, 0, i3);
                System.arraycopy(objArr, 0, this.f5306g, 0, i3 << 1);
            }
            C1901k.m3776b(iArr, objArr, i3);
        }
        if (this.f5307h != i3) {
            throw new ConcurrentModificationException();
        }
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        if (this.f5266m == null) {
            this.f5266m = new C1891a(0, this);
        }
        C1891a c1891a = this.f5266m;
        if (((C1900j) c1891a.f3486c) == null) {
            c1891a.f3486c = new C1900j(c1891a);
        }
        return (C1900j) c1891a.f3486c;
    }
}
