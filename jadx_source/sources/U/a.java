package U;

import A2.h;
import A2.i;
import android.os.Bundle;
import androidx.lifecycle.j;
import androidx.lifecycle.k;
import androidx.lifecycle.y;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;
import k.d0;

/* JADX INFO: loaded from: classes.dex */
public final class a implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1845b;

    public /* synthetic */ a(int i3, Object obj) {
        this.f1844a = i3;
        this.f1845b = obj;
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [U.f, java.lang.Object] */
    @Override // androidx.lifecycle.j
    public final void a(k kVar, androidx.lifecycle.e eVar) {
        switch (this.f1844a) {
            case 0:
                if (eVar != androidx.lifecycle.e.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                kVar.e().b(this);
                Bundle bundleA = this.f1845b.c().a("androidx.savedstate.Restarter");
                if (bundleA == null) {
                    return;
                }
                ArrayList<String> stringArrayList = bundleA.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                }
                Iterator<String> it = stringArrayList.iterator();
                if (it.hasNext()) {
                    String next = it.next();
                    try {
                        Class<? extends U> clsAsSubclass = Class.forName(next, false, a.class.getClassLoader()).asSubclass(c.class);
                        i.d(clsAsSubclass, "{\n                Class.…class.java)\n            }");
                        try {
                            Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                i.d(declaredConstructor.newInstance(null), "{\n                constr…wInstance()\n            }");
                                throw new ClassCastException();
                            } catch (Exception e) {
                                throw new RuntimeException(h.l("Failed to instantiate ", next), e);
                            }
                        } catch (NoSuchMethodException e3) {
                            throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e3);
                        }
                    } catch (ClassNotFoundException e4) {
                        throw new RuntimeException(d0.b("Class ", next, " wasn't found"), e4);
                    }
                }
                return;
            default:
                if (eVar != androidx.lifecycle.e.ON_CREATE) {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + eVar).toString());
                }
                kVar.e().b(this);
                y yVar = (y) this.f1845b;
                if (yVar.f2593b) {
                    return;
                }
                Bundle bundleA2 = yVar.f2592a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
                Bundle bundle = new Bundle();
                Bundle bundle2 = yVar.f2594c;
                if (bundle2 != null) {
                    bundle.putAll(bundle2);
                }
                if (bundleA2 != null) {
                    bundle.putAll(bundleA2);
                }
                yVar.f2594c = bundle;
                yVar.f2593b = true;
                return;
        }
    }
}
