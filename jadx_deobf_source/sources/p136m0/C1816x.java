package p136m0;

import java.util.ArrayList;
import java.util.function.Consumer;
import p033I1.C0294g;
import p033I1.C0304q;
import p046M0.AbstractC0511a;
import p052N2.C0575w;
import p115g2.C1383g;

/* JADX INFO: renamed from: m0.x */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1816x implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5070a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5071b;

    public /* synthetic */ C1816x(int i3, Object obj) {
        this.f5070a = i3;
        this.f5071b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f5070a) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ((C0294g) this.f5071b).m744a((C1800h) obj, arrayList);
                break;
            case 1:
                C0304q c0304q = (C0304q) this.f5071b;
                ((C1383g) c0304q.f665g).m3049a(AbstractC0511a.m1034s((C1800h) obj));
                break;
            default:
                ((C0304q) this.f5071b).m753a((C1800h) obj);
                break;
        }
    }

    public /* synthetic */ C1816x(C0304q c0304q, C0575w c0575w) {
        this.f5070a = 1;
        this.f5071b = c0304q;
    }
}
