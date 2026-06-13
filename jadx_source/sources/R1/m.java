package R1;

import g0.C0329j;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements A.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1518b;

    public /* synthetic */ m(int i3, Object obj) {
        this.f1517a = i3;
        this.f1518b = obj;
    }

    @Override // A.a
    public final void accept(Object obj) {
        switch (this.f1517a) {
            case 0:
                ((o) this.f1518b).setWindowInfoListenerDisplayFeatures((C0329j) obj);
                break;
            default:
                ((K2.o) ((K2.p) this.f1518b)).i((C0329j) obj);
                break;
        }
    }
}
