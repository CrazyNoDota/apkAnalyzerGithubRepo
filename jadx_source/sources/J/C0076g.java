package J;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p2.C0638h;
import r2.InterfaceC0670d;

/* JADX INFO: renamed from: J.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0076g extends t2.f implements z2.p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Iterator f854j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f855k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f856l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f857m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ List f858n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ ArrayList f859o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0076g(List list, ArrayList arrayList, InterfaceC0670d interfaceC0670d) {
        super(2, interfaceC0670d);
        this.f858n = list;
        this.f859o = arrayList;
    }

    @Override // t2.b
    public final InterfaceC0670d c(Object obj, InterfaceC0670d interfaceC0670d) {
        C0076g c0076g = new C0076g(this.f858n, this.f859o, interfaceC0670d);
        c0076g.f857m = obj;
        return c0076g;
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) {
        return ((C0076g) c(obj, (InterfaceC0670d) obj2)).l(C0638h.f5170a);
    }

    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        Iterator it;
        List list;
        int i3 = this.f856l;
        if (i3 == 0) {
            T2.a.R(obj);
            obj = this.f857m;
            it = this.f858n.iterator();
            list = this.f859o;
        } else if (i3 == 1) {
            Object obj2 = this.f855k;
            Iterator it2 = this.f854j;
            List list2 = (List) this.f857m;
            T2.a.R(obj);
            if (((Boolean) obj).booleanValue()) {
                list2.add(new C0075f(1, null));
                this.f857m = list2;
                this.f854j = it2;
                this.f855k = null;
                this.f856l = 2;
                throw null;
            }
            obj = obj2;
            it = it2;
            list = list2;
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = this.f854j;
            list = (List) this.f857m;
            T2.a.R(obj);
        }
        if (!it.hasNext()) {
            return obj;
        }
        if (it.next() != null) {
            throw new ClassCastException();
        }
        this.f857m = list;
        this.f854j = it;
        this.f855k = obj;
        this.f856l = 1;
        throw null;
    }
}
