package p075U;

import android.os.Bundle;
import androidx.lifecycle.C0988y;
import androidx.lifecycle.EnumC0968e;
import androidx.lifecycle.InterfaceC0973j;
import androidx.lifecycle.InterfaceC0974k;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;
import p003A2.AbstractC0010h;
import p003A2.AbstractC0011i;
import p128k.AbstractC1664d0;

/* JADX INFO: renamed from: U.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0777a implements InterfaceC0973j {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1930a;

    /* JADX INFO: renamed from: b */
    public final Object f1931b;

    public /* synthetic */ C0777a(int i3, Object obj) {
        this.f1930a = i3;
        this.f1931b = obj;
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [U.f, java.lang.Object] */
    @Override // androidx.lifecycle.InterfaceC0973j
    /* JADX INFO: renamed from: a */
    public final void mo1460a(InterfaceC0974k interfaceC0974k, EnumC0968e enumC0968e) {
        switch (this.f1930a) {
            case 0:
                if (enumC0968e != EnumC0968e.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                interfaceC0974k.mo1122e().mo2118b(this);
                Bundle bundleM1462a = this.f1931b.mo1120c().m1462a("androidx.savedstate.Restarter");
                if (bundleM1462a == null) {
                    return;
                }
                ArrayList<String> stringArrayList = bundleM1462a.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                }
                Iterator<String> it = stringArrayList.iterator();
                if (it.hasNext()) {
                    String next = it.next();
                    try {
                        Class<? extends U> clsAsSubclass = Class.forName(next, false, C0777a.class.getClassLoader()).asSubclass(InterfaceC0779c.class);
                        AbstractC0011i.m25d(clsAsSubclass, "{\n                Class.…class.java)\n            }");
                        try {
                            Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                AbstractC0011i.m25d(declaredConstructor.newInstance(null), "{\n                constr…wInstance()\n            }");
                                throw new ClassCastException();
                            } catch (Exception e) {
                                throw new RuntimeException(AbstractC0010h.m17l("Failed to instantiate ", next), e);
                            }
                        } catch (NoSuchMethodException e3) {
                            throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e3);
                        }
                    } catch (ClassNotFoundException e4) {
                        throw new RuntimeException(AbstractC1664d0.m3552b("Class ", next, " wasn't found"), e4);
                    }
                }
                return;
            default:
                if (enumC0968e != EnumC0968e.ON_CREATE) {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + enumC0968e).toString());
                }
                interfaceC0974k.mo1122e().mo2118b(this);
                C0988y c0988y = (C0988y) this.f1931b;
                if (c0988y.f2720b) {
                    return;
                }
                Bundle bundleM1462a2 = c0988y.f2719a.m1462a("androidx.lifecycle.internal.SavedStateHandlesProvider");
                Bundle bundle = new Bundle();
                Bundle bundle2 = c0988y.f2721c;
                if (bundle2 != null) {
                    bundle.putAll(bundle2);
                }
                if (bundleM1462a2 != null) {
                    bundle.putAll(bundleM1462a2);
                }
                c0988y.f2721c = bundle;
                c0988y.f2720b = true;
                return;
        }
    }
}
