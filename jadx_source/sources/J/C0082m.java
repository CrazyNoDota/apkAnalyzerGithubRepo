package J;

import java.util.LinkedHashSet;

/* JADX INFO: renamed from: J.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0082m extends A2.j implements z2.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f885g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ O f886h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0082m(O o3, int i3) {
        super(0);
        this.f885g = i3;
        this.f886h = o3;
    }

    @Override // z2.a
    public final Object a() {
        switch (this.f885g) {
            case 0:
                return ((L.h) this.f886h.f809o.a()).f1049c;
            default:
                L.e eVar = this.f886h.f800f;
                String strN = ((R2.l) eVar.f1033d.a()).f1594f.n();
                synchronized (L.e.f1029f) {
                    LinkedHashSet linkedHashSet = L.e.e;
                    if (linkedHashSet.contains(strN)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + strN + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    linkedHashSet.add(strN);
                }
                return new L.h(eVar.f1030a, (R2.l) eVar.f1033d.a(), (Y) eVar.f1031b.i((R2.l) eVar.f1033d.a(), eVar.f1030a), new L.d(eVar, 1));
        }
    }
}
