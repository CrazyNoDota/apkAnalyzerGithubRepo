package o;

import e1.AbstractC0315d;
import java.util.Map;

/* JADX INFO: renamed from: o.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0608a extends AbstractC0315d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5031d;
    public final /* synthetic */ Object e;

    public /* synthetic */ C0608a(int i3, Object obj) {
        this.f5031d = i3;
        this.e = obj;
    }

    @Override // e1.AbstractC0315d
    public final void a() {
        switch (this.f5031d) {
            case 0:
                ((C0609b) this.e).clear();
                break;
            default:
                ((C0610c) this.e).clear();
                break;
        }
    }

    @Override // e1.AbstractC0315d
    public final Object b(int i3, int i4) {
        switch (this.f5031d) {
            case 0:
                return ((C0609b) this.e).f5071g[(i3 << 1) + i4];
            default:
                return ((C0610c) this.e).f5040g[i3];
        }
    }

    @Override // e1.AbstractC0315d
    public final Map c() {
        switch (this.f5031d) {
            case 0:
                return (C0609b) this.e;
            default:
                throw new UnsupportedOperationException("not a map");
        }
    }

    @Override // e1.AbstractC0315d
    public final int d() {
        switch (this.f5031d) {
            case 0:
                return ((C0609b) this.e).f5072h;
            default:
                return ((C0610c) this.e).f5041h;
        }
    }

    @Override // e1.AbstractC0315d
    public final int e(Object obj) {
        switch (this.f5031d) {
            case 0:
                return ((C0609b) this.e).d(obj);
            default:
                return ((C0610c) this.e).indexOf(obj);
        }
    }

    @Override // e1.AbstractC0315d
    public final int f(Object obj) {
        switch (this.f5031d) {
            case 0:
                return ((C0609b) this.e).f(obj);
            default:
                return ((C0610c) this.e).indexOf(obj);
        }
    }

    @Override // e1.AbstractC0315d
    public final void g(Object obj, Object obj2) {
        switch (this.f5031d) {
            case 0:
                ((C0609b) this.e).put(obj, obj2);
                break;
            default:
                ((C0610c) this.e).add(obj);
                break;
        }
    }

    @Override // e1.AbstractC0315d
    public final void h(int i3) {
        switch (this.f5031d) {
            case 0:
                ((C0609b) this.e).h(i3);
                break;
            default:
                ((C0610c) this.e).k(i3);
                break;
        }
    }

    @Override // e1.AbstractC0315d
    public final Object i(int i3, Object obj) {
        switch (this.f5031d) {
            case 0:
                int i4 = (i3 << 1) + 1;
                Object[] objArr = ((C0609b) this.e).f5071g;
                Object obj2 = objArr[i4];
                objArr[i4] = obj;
                return obj2;
            default:
                throw new UnsupportedOperationException("not a map");
        }
    }
}
