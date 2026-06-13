package m1;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: m1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0554e implements F0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicReference f4858a = new AtomicReference();

    @Override // F0.b
    public final void a(boolean z3) {
        synchronized (g.f4861k) {
            try {
                for (g gVar : new ArrayList(g.f4862l.values())) {
                    if (gVar.e.get()) {
                        gVar.j(z3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
