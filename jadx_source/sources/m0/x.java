package m0;

import I1.C0032g;
import I1.C0042q;
import g2.C0340g;
import java.util.ArrayList;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4842b;

    public /* synthetic */ x(int i3, Object obj) {
        this.f4841a = i3;
        this.f4842b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f4841a) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ((C0032g) this.f4842b).a((C0547h) obj, arrayList);
                break;
            case 1:
                C0042q c0042q = (C0042q) this.f4842b;
                ((C0340g) c0042q.f627g).a(M0.a.s((C0547h) obj));
                break;
            default:
                ((C0042q) this.f4842b).a((C0547h) obj);
                break;
        }
    }

    public /* synthetic */ x(C0042q c0042q, N2.w wVar) {
        this.f4841a = 1;
        this.f4842b = c0042q;
    }
}
