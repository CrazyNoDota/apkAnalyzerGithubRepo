package o;

import e1.AbstractC0315d;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: o.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0614g implements Iterator {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5054f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5055g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5056h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f5057i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ AbstractC0315d f5058j;

    public C0614g(AbstractC0315d abstractC0315d, int i3) {
        this.f5058j = abstractC0315d;
        this.f5054f = i3;
        this.f5055g = abstractC0315d.d();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5056h < this.f5055g;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objB = this.f5058j.b(this.f5056h, this.f5054f);
        this.f5056h++;
        this.f5057i = true;
        return objB;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f5057i) {
            throw new IllegalStateException();
        }
        int i3 = this.f5056h - 1;
        this.f5056h = i3;
        this.f5055g--;
        this.f5057i = false;
        this.f5058j.h(i3);
    }
}
