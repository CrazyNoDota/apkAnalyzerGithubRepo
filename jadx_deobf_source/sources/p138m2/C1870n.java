package p138m2;

import android.webkit.ValueCallback;
import p003A2.AbstractC0012j;
import p003A2.AbstractC0022t;
import p046M0.AbstractC0511a;
import p074T2.AbstractC0776a;
import p150p2.AbstractC1946e;
import p183z1.C2186g;

/* JADX INFO: renamed from: m2.n */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1870n implements ValueCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5232a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC0012j f5233b;

    public /* synthetic */ C1870n(AbstractC0012j abstractC0012j, int i3) {
        this.f5232a = i3;
        this.f5233b = abstractC0012j;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        switch (this.f5232a) {
            case 0:
                Boolean bool = (Boolean) obj;
                C1828B c1828b = (C1828B) this.f5233b;
                AbstractC0022t.m35a(1, c1828b);
                Throwable thM3807a = AbstractC1946e.m3807a(bool);
                C2186g c2186g = c1828b.f5112h;
                if (thM3807a == null) {
                    c2186g.mo747f(AbstractC0511a.m1037v(bool));
                } else {
                    c2186g.mo747f(AbstractC0776a.m1428X(thM3807a));
                }
                break;
            default:
                String str = (String) obj;
                C1828B c1828b2 = (C1828B) this.f5233b;
                AbstractC0022t.m35a(1, c1828b2);
                Throwable thM3807a2 = AbstractC1946e.m3807a(str);
                C2186g c2186g2 = c1828b2.f5112h;
                if (thM3807a2 == null) {
                    c2186g2.mo747f(AbstractC0511a.m1037v(str));
                } else {
                    c2186g2.mo747f(AbstractC0776a.m1428X(thM3807a2));
                }
                break;
        }
    }
}
