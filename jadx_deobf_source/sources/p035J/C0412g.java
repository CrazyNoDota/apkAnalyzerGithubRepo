package p035J;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: J.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0412g extends AbstractC2085f implements InterfaceC2203p {

    /* JADX INFO: renamed from: j */
    public Iterator f897j;

    /* JADX INFO: renamed from: k */
    public Object f898k;

    /* JADX INFO: renamed from: l */
    public int f899l;

    /* JADX INFO: renamed from: m */
    public /* synthetic */ Object f900m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ List f901n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ArrayList f902o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0412g(List list, ArrayList arrayList, InterfaceC2042d interfaceC2042d) {
        super(2, interfaceC2042d);
        this.f901n = list;
        this.f902o = arrayList;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo885c(Object obj, InterfaceC2042d interfaceC2042d) {
        C0412g c0412g = new C0412g(this.f901n, this.f902o, interfaceC2042d);
        c0412g.f900m = obj;
        return c0412g;
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        return ((C0412g) mo885c(obj, (InterfaceC2042d) obj2)).mo884l(C1949h.f5410a);
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        Iterator it;
        List list;
        int i3 = this.f899l;
        if (i3 == 0) {
            AbstractC0776a.m1422R(obj);
            obj = this.f900m;
            it = this.f901n.iterator();
            list = this.f902o;
        } else if (i3 == 1) {
            Object obj2 = this.f898k;
            Iterator it2 = this.f897j;
            List list2 = (List) this.f900m;
            AbstractC0776a.m1422R(obj);
            if (((Boolean) obj).booleanValue()) {
                list2.add(new C0411f(1, null));
                this.f900m = list2;
                this.f897j = it2;
                this.f898k = null;
                this.f899l = 2;
                throw null;
            }
            obj = obj2;
            it = it2;
            list = list2;
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = this.f897j;
            list = (List) this.f900m;
            AbstractC0776a.m1422R(obj);
        }
        if (!it.hasNext()) {
            return obj;
        }
        if (it.next() != null) {
            throw new ClassCastException();
        }
        this.f900m = list;
        this.f897j = it;
        this.f898k = obj;
        this.f899l = 1;
        throw null;
    }
}
