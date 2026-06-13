package p143o;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p108e1.AbstractC1328d;

/* JADX INFO: renamed from: o.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1897g implements Iterator {

    /* JADX INFO: renamed from: f */
    public final int f5289f;

    /* JADX INFO: renamed from: g */
    public int f5290g;

    /* JADX INFO: renamed from: h */
    public int f5291h;

    /* JADX INFO: renamed from: i */
    public boolean f5292i = false;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ AbstractC1328d f5293j;

    public C1897g(AbstractC1328d abstractC1328d, int i3) {
        this.f5293j = abstractC1328d;
        this.f5289f = i3;
        this.f5290g = abstractC1328d.mo2991d();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5291h < this.f5290g;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objMo2989b = this.f5293j.mo2989b(this.f5291h, this.f5289f);
        this.f5291h++;
        this.f5292i = true;
        return objMo2989b;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f5292i) {
            throw new IllegalStateException();
        }
        int i3 = this.f5291h - 1;
        this.f5291h = i3;
        this.f5290g--;
        this.f5292i = false;
        this.f5293j.mo2995h(i3);
    }
}
