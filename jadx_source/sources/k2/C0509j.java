package k2;

import java.util.List;
import p2.C0638h;
import r2.InterfaceC0670d;

/* JADX INFO: renamed from: k2.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0509j extends t2.f implements z2.p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f4604j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ List f4605k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0509j(List list, InterfaceC0670d interfaceC0670d) {
        super(2, interfaceC0670d);
        this.f4605k = list;
    }

    @Override // t2.b
    public final InterfaceC0670d c(Object obj, InterfaceC0670d interfaceC0670d) {
        C0509j c0509j = new C0509j(this.f4605k, interfaceC0670d);
        c0509j.f4604j = obj;
        return c0509j;
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) throws Throwable {
        C0509j c0509j = (C0509j) c((N.b) obj, (InterfaceC0670d) obj2);
        C0638h c0638h = C0638h.f5170a;
        c0509j.l(c0638h);
        return c0638h;
    }

    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        C0638h c0638h;
        T2.a.R(obj);
        N.b bVar = (N.b) this.f4604j;
        C0638h c0638h2 = C0638h.f5170a;
        List<String> list = this.f4605k;
        if (list != null) {
            for (String str : list) {
                A2.i.e(str, "name");
                N.e eVar = new N.e(str);
                bVar.b();
                bVar.f1209a.remove(eVar);
            }
            c0638h = c0638h2;
        } else {
            c0638h = null;
        }
        if (c0638h == null) {
            bVar.b();
            bVar.f1209a.clear();
        }
        return c0638h2;
    }
}
