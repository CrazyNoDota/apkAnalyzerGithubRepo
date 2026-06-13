package b2;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f2772a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0.d f2773b;

    public h(C0.d dVar) {
        this.f2773b = dVar;
    }

    public final void a(Object obj) {
        if (this.f2772a.get()) {
            return;
        }
        C0.d dVar = this.f2773b;
        if (((AtomicReference) dVar.f115g).get() != this) {
            return;
        }
        C0.d dVar2 = (C0.d) dVar.f117i;
        ((g) dVar2.f116h).e((String) dVar2.f115g, ((s) dVar2.f117i).a(obj));
    }
}
