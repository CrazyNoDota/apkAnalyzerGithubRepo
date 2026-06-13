package p178y;

import java.util.ArrayList;
import p000A.InterfaceC0000a;
import p098b2.C1024a;
import p143o.C1901k;

/* JADX INFO: renamed from: y.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2150d implements InterfaceC0000a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5805a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5806b;

    public /* synthetic */ C2150d(int i3, Object obj) {
        this.f5805a = i3;
        this.f5806b = obj;
    }

    @Override // p000A.InterfaceC0000a
    public final void accept(Object obj) {
        switch (this.f5805a) {
            case 0:
                C2151e c2151e = (C2151e) obj;
                if (c2151e == null) {
                    c2151e = new C2151e(-3);
                }
                ((C1024a) this.f5806b).m2233w(c2151e);
                return;
            default:
                C2151e c2151e2 = (C2151e) obj;
                synchronized (AbstractC2152f.f5811c) {
                    try {
                        C1901k c1901k = AbstractC2152f.f5812d;
                        ArrayList arrayList = (ArrayList) c1901k.getOrDefault((String) this.f5806b, null);
                        if (arrayList == null) {
                            return;
                        }
                        c1901k.remove((String) this.f5806b);
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            ((InterfaceC0000a) arrayList.get(i3)).accept(c2151e2);
                        }
                        return;
                    } finally {
                    }
                }
        }
    }
}
