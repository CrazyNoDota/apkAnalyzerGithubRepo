package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.Z */
/* JADX INFO: loaded from: classes.dex */
public final class C0917Z implements Iterator {

    /* JADX INFO: renamed from: f */
    public int f2567f = -1;

    /* JADX INFO: renamed from: g */
    public boolean f2568g;

    /* JADX INFO: renamed from: h */
    public Iterator f2569h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C0915X f2570i;

    public C0917Z(C0915X c0915x) {
        this.f2570i = c0915x;
    }

    /* JADX INFO: renamed from: a */
    public final Iterator m1928a() {
        if (this.f2569h == null) {
            this.f2569h = this.f2570i.f2560g.entrySet().iterator();
        }
        return this.f2569h;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i3 = this.f2567f + 1;
        C0915X c0915x = this.f2570i;
        if (i3 >= c0915x.f2559f.size()) {
            return !c0915x.f2560g.isEmpty() && m1928a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.f2568g = true;
        int i3 = this.f2567f + 1;
        this.f2567f = i3;
        C0915X c0915x = this.f2570i;
        return i3 < c0915x.f2559f.size() ? (Map.Entry) c0915x.f2559f.get(this.f2567f) : (Map.Entry) m1928a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f2568g) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f2568g = false;
        int i3 = C0915X.f2558k;
        C0915X c0915x = this.f2570i;
        c0915x.m1922b();
        if (this.f2567f >= c0915x.f2559f.size()) {
            m1928a().remove();
            return;
        }
        int i4 = this.f2567f;
        this.f2567f = i4 - 1;
        c0915x.m1927h(i4);
    }
}
