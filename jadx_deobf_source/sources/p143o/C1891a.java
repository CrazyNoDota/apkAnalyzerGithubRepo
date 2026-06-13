package p143o;

import java.util.Map;
import p108e1.AbstractC1328d;

/* JADX INFO: renamed from: o.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1891a extends AbstractC1328d {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f5264d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f5265e;

    public /* synthetic */ C1891a(int i3, Object obj) {
        this.f5264d = i3;
        this.f5265e = obj;
    }

    @Override // p108e1.AbstractC1328d
    /* JADX INFO: renamed from: a */
    public final void mo2988a() {
        switch (this.f5264d) {
            case 0:
                ((C1892b) this.f5265e).clear();
                break;
            default:
                ((C1893c) this.f5265e).clear();
                break;
        }
    }

    @Override // p108e1.AbstractC1328d
    /* JADX INFO: renamed from: b */
    public final Object mo2989b(int i3, int i4) {
        switch (this.f5264d) {
            case 0:
                return ((C1892b) this.f5265e).f5306g[(i3 << 1) + i4];
            default:
                return ((C1893c) this.f5265e).f5274g[i3];
        }
    }

    @Override // p108e1.AbstractC1328d
    /* JADX INFO: renamed from: c */
    public final Map mo2990c() {
        switch (this.f5264d) {
            case 0:
                return (C1892b) this.f5265e;
            default:
                throw new UnsupportedOperationException("not a map");
        }
    }

    @Override // p108e1.AbstractC1328d
    /* JADX INFO: renamed from: d */
    public final int mo2991d() {
        switch (this.f5264d) {
            case 0:
                return ((C1892b) this.f5265e).f5307h;
            default:
                return ((C1893c) this.f5265e).f5275h;
        }
    }

    @Override // p108e1.AbstractC1328d
    /* JADX INFO: renamed from: e */
    public final int mo2992e(Object obj) {
        switch (this.f5264d) {
            case 0:
                return ((C1892b) this.f5265e).m3779d(obj);
            default:
                return ((C1893c) this.f5265e).indexOf(obj);
        }
    }

    @Override // p108e1.AbstractC1328d
    /* JADX INFO: renamed from: f */
    public final int mo2993f(Object obj) {
        switch (this.f5264d) {
            case 0:
                return ((C1892b) this.f5265e).m3781f(obj);
            default:
                return ((C1893c) this.f5265e).indexOf(obj);
        }
    }

    @Override // p108e1.AbstractC1328d
    /* JADX INFO: renamed from: g */
    public final void mo2994g(Object obj, Object obj2) {
        switch (this.f5264d) {
            case 0:
                ((C1892b) this.f5265e).put(obj, obj2);
                break;
            default:
                ((C1893c) this.f5265e).add(obj);
                break;
        }
    }

    @Override // p108e1.AbstractC1328d
    /* JADX INFO: renamed from: h */
    public final void mo2995h(int i3) {
        switch (this.f5264d) {
            case 0:
                ((C1892b) this.f5265e).m3783h(i3);
                break;
            default:
                ((C1893c) this.f5265e).m3769k(i3);
                break;
        }
    }

    @Override // p108e1.AbstractC1328d
    /* JADX INFO: renamed from: i */
    public final Object mo2996i(int i3, Object obj) {
        switch (this.f5264d) {
            case 0:
                int i4 = (i3 << 1) + 1;
                Object[] objArr = ((C1892b) this.f5265e).f5306g;
                Object obj2 = objArr[i4];
                objArr[i4] = obj;
                return obj2;
            default:
                throw new UnsupportedOperationException("not a map");
        }
    }
}
