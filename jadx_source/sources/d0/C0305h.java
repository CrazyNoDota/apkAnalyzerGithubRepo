package d0;

import z2.l;

/* JADX INFO: renamed from: d0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0305h extends AbstractC0304g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0298a f3315c;

    public C0305h(Object obj, int i3, C0298a c0298a) {
        A2.i.e(obj, "value");
        A2.h.p("verificationMode", i3);
        this.f3313a = obj;
        this.f3314b = i3;
        this.f3315c = c0298a;
    }

    @Override // d0.AbstractC0304g
    public final Object a() {
        return this.f3313a;
    }

    @Override // d0.AbstractC0304g
    public final AbstractC0304g d(String str, l lVar) {
        Object obj = this.f3313a;
        return ((Boolean) lVar.j(obj)).booleanValue() ? this : new C0303f(obj, str, this.f3315c, this.f3314b);
    }
}
