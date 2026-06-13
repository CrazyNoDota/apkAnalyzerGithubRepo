package o;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: o.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0609b extends C0618k implements Map {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C0608a f5032m;

    @Override // java.util.Map
    public final Set entrySet() {
        if (this.f5032m == null) {
            this.f5032m = new C0608a(0, this);
        }
        C0608a c0608a = this.f5032m;
        if (((C0615h) c0608a.f3335a) == null) {
            c0608a.f3335a = new C0615h(c0608a, 0);
        }
        return (C0615h) c0608a.f3335a;
    }

    @Override // java.util.Map
    public final Set keySet() {
        if (this.f5032m == null) {
            this.f5032m = new C0608a(0, this);
        }
        C0608a c0608a = this.f5032m;
        if (((C0615h) c0608a.f3336b) == null) {
            c0608a.f3336b = new C0615h(c0608a, 1);
        }
        return (C0615h) c0608a.f3336b;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        int size = map.size() + this.f5072h;
        int i3 = this.f5072h;
        int[] iArr = this.f5070f;
        if (iArr.length < size) {
            Object[] objArr = this.f5071g;
            a(size);
            if (this.f5072h > 0) {
                System.arraycopy(iArr, 0, this.f5070f, 0, i3);
                System.arraycopy(objArr, 0, this.f5071g, 0, i3 << 1);
            }
            C0618k.b(iArr, objArr, i3);
        }
        if (this.f5072h != i3) {
            throw new ConcurrentModificationException();
        }
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        if (this.f5032m == null) {
            this.f5032m = new C0608a(0, this);
        }
        C0608a c0608a = this.f5032m;
        if (((C0617j) c0608a.f3337c) == null) {
            c0608a.f3337c = new C0617j(c0608a);
        }
        return (C0617j) c0608a.f3337c;
    }
}
