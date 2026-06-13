package m;

import java.util.Iterator;

/* JADX INFO: renamed from: m.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0535d extends AbstractC0536e implements Iterator {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0534c f4692f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4693g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0537f f4694h;

    public C0535d(C0537f c0537f) {
        this.f4694h = c0537f;
    }

    @Override // m.AbstractC0536e
    public final void a(C0534c c0534c) {
        C0534c c0534c2 = this.f4692f;
        if (c0534c == c0534c2) {
            C0534c c0534c3 = c0534c2.f4691i;
            this.f4692f = c0534c3;
            this.f4693g = c0534c3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f4693g) {
            return this.f4694h.f4695f != null;
        }
        C0534c c0534c = this.f4692f;
        return (c0534c == null || c0534c.f4690h == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f4693g) {
            this.f4693g = false;
            this.f4692f = this.f4694h.f4695f;
        } else {
            C0534c c0534c = this.f4692f;
            this.f4692f = c0534c != null ? c0534c.f4690h : null;
        }
        return this.f4692f;
    }
}
