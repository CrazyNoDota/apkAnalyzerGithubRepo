package J;

import p2.C0638h;
import r2.InterfaceC0670d;

/* JADX INFO: renamed from: J.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0075f extends t2.f implements z2.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f853j;

    @Override // z2.l
    public final Object j(Object obj) throws Throwable {
        C0075f c0075f = new C0075f(1, (InterfaceC0670d) obj);
        C0638h c0638h = C0638h.f5170a;
        c0075f.l(c0638h);
        return c0638h;
    }

    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        int i3 = this.f853j;
        if (i3 == 0) {
            T2.a.R(obj);
            this.f853j = 1;
            throw null;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        T2.a.R(obj);
        return C0638h.f5170a;
    }
}
