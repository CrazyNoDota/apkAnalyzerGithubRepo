package m2;

import android.webkit.ValueCallback;
import p2.AbstractC0635e;

/* JADX INFO: renamed from: m2.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0587n implements ValueCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A2.j f5000b;

    public /* synthetic */ C0587n(A2.j jVar, int i3) {
        this.f4999a = i3;
        this.f5000b = jVar;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        switch (this.f4999a) {
            case 0:
                Boolean bool = (Boolean) obj;
                C0556B c0556b = (C0556B) this.f5000b;
                A2.t.a(1, c0556b);
                Throwable thA = AbstractC0635e.a(bool);
                z1.g gVar = c0556b.f4881h;
                if (thA == null) {
                    gVar.f(M0.a.v(bool));
                } else {
                    gVar.f(T2.a.X(thA));
                }
                break;
            default:
                String str = (String) obj;
                C0556B c0556b2 = (C0556B) this.f5000b;
                A2.t.a(1, c0556b2);
                Throwable thA2 = AbstractC0635e.a(str);
                z1.g gVar2 = c0556b2.f4881h;
                if (thA2 == null) {
                    gVar2.f(M0.a.v(str));
                } else {
                    gVar2.f(T2.a.X(thA2));
                }
                break;
        }
    }
}
