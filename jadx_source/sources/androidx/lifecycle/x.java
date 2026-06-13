package androidx.lifecycle;

import java.util.Iterator;
import java.util.Map;
import m.C0533b;
import m.C0534c;
import m.C0537f;

/* JADX INFO: loaded from: classes.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final A f2589a = new A();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final A f2590b = new A();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final A f2591c = new A();

    public static final void a(U.f fVar) {
        Object obj;
        U.d dVar;
        f fVar2 = fVar.e().f2555c;
        if (fVar2 != f.f2545g && fVar2 != f.f2546h) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        U.e eVarC = fVar.c();
        eVarC.getClass();
        Iterator it = ((C0537f) eVarC.f1849c).iterator();
        while (true) {
            C0533b c0533b = (C0533b) it;
            obj = null;
            if (!c0533b.hasNext()) {
                dVar = null;
                break;
            }
            Map.Entry entry = (Map.Entry) c0533b.next();
            A2.i.d(entry, "components");
            String str = (String) entry.getKey();
            dVar = (U.d) entry.getValue();
            if (A2.i.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider")) {
                break;
            }
        }
        if (dVar == null) {
            y yVar = new y(fVar.c(), (B) fVar);
            C0537f c0537f = (C0537f) fVar.c().f1849c;
            C0534c c0534cG = c0537f.g("androidx.lifecycle.internal.SavedStateHandlesProvider");
            if (c0534cG != null) {
                obj = c0534cG.f4689g;
            } else {
                C0534c c0534c = new C0534c("androidx.lifecycle.internal.SavedStateHandlesProvider", yVar);
                c0537f.f4698i++;
                C0534c c0534c2 = c0537f.f4696g;
                if (c0534c2 == null) {
                    c0537f.f4695f = c0534c;
                    c0537f.f4696g = c0534c;
                } else {
                    c0534c2.f4690h = c0534c;
                    c0534c.f4691i = c0534c2;
                    c0537f.f4696g = c0534c;
                }
            }
            if (((U.d) obj) != null) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            fVar.e().a(new U.a(1, yVar));
        }
    }
}
