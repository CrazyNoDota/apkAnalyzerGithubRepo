package m;

import java.util.Iterator;

/* JADX INFO: renamed from: m.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0533b extends AbstractC0536e implements Iterator {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0534c f4685f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0534c f4686g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f4687h;

    public C0533b(C0534c c0534c, C0534c c0534c2, int i3) {
        this.f4687h = i3;
        this.f4685f = c0534c2;
        this.f4686g = c0534c;
    }

    @Override // m.AbstractC0536e
    public final void a(C0534c c0534c) {
        C0534c c0534c2;
        C0534c c0534cB = null;
        if (this.f4685f == c0534c && c0534c == this.f4686g) {
            this.f4686g = null;
            this.f4685f = null;
        }
        C0534c c0534c3 = this.f4685f;
        if (c0534c3 == c0534c) {
            switch (this.f4687h) {
                case 0:
                    c0534c2 = c0534c3.f4691i;
                    break;
                default:
                    c0534c2 = c0534c3.f4690h;
                    break;
            }
            this.f4685f = c0534c2;
        }
        C0534c c0534c4 = this.f4686g;
        if (c0534c4 == c0534c) {
            C0534c c0534c5 = this.f4685f;
            if (c0534c4 != c0534c5 && c0534c5 != null) {
                c0534cB = b(c0534c4);
            }
            this.f4686g = c0534cB;
        }
    }

    public final C0534c b(C0534c c0534c) {
        switch (this.f4687h) {
            case 0:
                return c0534c.f4690h;
            default:
                return c0534c.f4691i;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f4686g != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        C0534c c0534c = this.f4686g;
        C0534c c0534c2 = this.f4685f;
        this.f4686g = (c0534c == c0534c2 || c0534c2 == null) ? null : b(c0534c);
        return c0534c;
    }
}
