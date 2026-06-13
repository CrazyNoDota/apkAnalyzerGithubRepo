package p135m;

import java.util.Iterator;

/* JADX INFO: renamed from: m.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1778b extends AbstractC1781e implements Iterator {

    /* JADX INFO: renamed from: f */
    public C1779c f4902f;

    /* JADX INFO: renamed from: g */
    public C1779c f4903g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ int f4904h;

    public C1778b(C1779c c1779c, C1779c c1779c2, int i3) {
        this.f4904h = i3;
        this.f4902f = c1779c2;
        this.f4903g = c1779c;
    }

    @Override // p135m.AbstractC1781e
    /* JADX INFO: renamed from: a */
    public final void mo3671a(C1779c c1779c) {
        C1779c c1779c2;
        C1779c c1779cM3672b = null;
        if (this.f4902f == c1779c && c1779c == this.f4903g) {
            this.f4903g = null;
            this.f4902f = null;
        }
        C1779c c1779c3 = this.f4902f;
        if (c1779c3 == c1779c) {
            switch (this.f4904h) {
                case 0:
                    c1779c2 = c1779c3.f4908i;
                    break;
                default:
                    c1779c2 = c1779c3.f4907h;
                    break;
            }
            this.f4902f = c1779c2;
        }
        C1779c c1779c4 = this.f4903g;
        if (c1779c4 == c1779c) {
            C1779c c1779c5 = this.f4902f;
            if (c1779c4 != c1779c5 && c1779c5 != null) {
                c1779cM3672b = m3672b(c1779c4);
            }
            this.f4903g = c1779cM3672b;
        }
    }

    /* JADX INFO: renamed from: b */
    public final C1779c m3672b(C1779c c1779c) {
        switch (this.f4904h) {
            case 0:
                return c1779c.f4907h;
            default:
                return c1779c.f4908i;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f4903g != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        C1779c c1779c = this.f4903g;
        C1779c c1779c2 = this.f4902f;
        this.f4903g = (c1779c == c1779c2 || c1779c2 == null) ? null : m3672b(c1779c);
        return c1779c;
    }
}
