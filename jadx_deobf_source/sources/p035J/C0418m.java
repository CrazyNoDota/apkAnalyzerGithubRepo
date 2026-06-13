package p035J;

import java.util.LinkedHashSet;
import p003A2.AbstractC0012j;
import p042L.C0471d;
import p042L.C0472e;
import p042L.C0475h;
import p067R2.C0691l;
import p184z2.InterfaceC2188a;

/* JADX INFO: renamed from: J.m */
/* JADX INFO: loaded from: classes.dex */
public final class C0418m extends AbstractC0012j implements InterfaceC2188a {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f928g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C0392O f929h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0418m(C0392O c0392o, int i3) {
        super(0);
        this.f928g = i3;
        this.f929h = c0392o;
    }

    @Override // p184z2.InterfaceC2188a
    /* JADX INFO: renamed from: a */
    public final Object mo901a() {
        switch (this.f928g) {
            case 0:
                return ((C0475h) this.f929h.f852o.m3808a()).f1096c;
            default:
                C0472e c0472e = this.f929h.f843f;
                String strM1288n = ((C0691l) c0472e.f1080d.m3808a()).f1662f.m1288n();
                synchronized (C0472e.f1076f) {
                    LinkedHashSet linkedHashSet = C0472e.f1075e;
                    if (linkedHashSet.contains(strM1288n)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + strM1288n + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    linkedHashSet.add(strM1288n);
                }
                return new C0475h(c0472e.f1077a, (C0691l) c0472e.f1080d.m3808a(), (C0401Y) c0472e.f1078b.mo664i((C0691l) c0472e.f1080d.m3808a(), c0472e.f1077a), new C0471d(c0472e, 1));
        }
    }
}
