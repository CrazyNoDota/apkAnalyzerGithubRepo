package p066R1;

import p000A.InterfaceC0000a;
import p041K2.C0463o;
import p041K2.InterfaceC0464p;
import p113g0.C1372j;

/* JADX INFO: renamed from: R1.m */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0666m implements InterfaceC0000a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1582a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1583b;

    public /* synthetic */ C0666m(int i3, Object obj) {
        this.f1582a = i3;
        this.f1583b = obj;
    }

    @Override // p000A.InterfaceC0000a
    public final void accept(Object obj) {
        switch (this.f1582a) {
            case 0:
                ((C0668o) this.f1583b).setWindowInfoListenerDisplayFeatures((C1372j) obj);
                break;
            default:
                ((C0463o) ((InterfaceC0464p) this.f1583b)).mo940i((C1372j) obj);
                break;
        }
    }
}
