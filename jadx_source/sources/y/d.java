package y;

import b2.C0184a;
import java.util.ArrayList;
import o.C0618k;

/* JADX INFO: loaded from: classes.dex */
public final class d implements A.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5545b;

    public /* synthetic */ d(int i3, Object obj) {
        this.f5544a = i3;
        this.f5545b = obj;
    }

    @Override // A.a
    public final void accept(Object obj) {
        switch (this.f5544a) {
            case 0:
                e eVar = (e) obj;
                if (eVar == null) {
                    eVar = new e(-3);
                }
                ((C0184a) this.f5545b).w(eVar);
                return;
            default:
                e eVar2 = (e) obj;
                synchronized (f.f5550c) {
                    try {
                        C0618k c0618k = f.f5551d;
                        ArrayList arrayList = (ArrayList) c0618k.getOrDefault((String) this.f5545b, null);
                        if (arrayList == null) {
                            return;
                        }
                        c0618k.remove((String) this.f5545b);
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            ((A.a) arrayList.get(i3)).accept(eVar2);
                        }
                        return;
                    } finally {
                    }
                }
        }
    }
}
