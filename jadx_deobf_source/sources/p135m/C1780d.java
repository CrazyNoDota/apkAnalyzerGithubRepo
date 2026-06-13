package p135m;

import java.util.Iterator;

/* JADX INFO: renamed from: m.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1780d extends AbstractC1781e implements Iterator {

    /* JADX INFO: renamed from: f */
    public C1779c f4909f;

    /* JADX INFO: renamed from: g */
    public boolean f4910g = true;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C1782f f4911h;

    public C1780d(C1782f c1782f) {
        this.f4911h = c1782f;
    }

    @Override // p135m.AbstractC1781e
    /* JADX INFO: renamed from: a */
    public final void mo3671a(C1779c c1779c) {
        C1779c c1779c2 = this.f4909f;
        if (c1779c == c1779c2) {
            C1779c c1779c3 = c1779c2.f4908i;
            this.f4909f = c1779c3;
            this.f4910g = c1779c3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f4910g) {
            return this.f4911h.f4912f != null;
        }
        C1779c c1779c = this.f4909f;
        return (c1779c == null || c1779c.f4907h == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f4910g) {
            this.f4910g = false;
            this.f4909f = this.f4911h.f4912f;
        } else {
            C1779c c1779c = this.f4909f;
            this.f4909f = c1779c != null ? c1779c.f4907h : null;
        }
        return this.f4909f;
    }
}
