package androidx.lifecycle;

import java.util.Iterator;
import java.util.Map;
import p003A2.AbstractC0011i;
import p075U.C0777a;
import p075U.C0781e;
import p075U.InterfaceC0780d;
import p075U.InterfaceC0782f;
import p135m.C1778b;
import p135m.C1779c;
import p135m.C1782f;

/* JADX INFO: renamed from: androidx.lifecycle.x */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0987x {

    /* JADX INFO: renamed from: a */
    public static final C0962A f2716a = new C0962A();

    /* JADX INFO: renamed from: b */
    public static final C0962A f2717b = new C0962A();

    /* JADX INFO: renamed from: c */
    public static final C0962A f2718c = new C0962A();

    /* JADX INFO: renamed from: a */
    public static final void m2136a(InterfaceC0782f interfaceC0782f) {
        Object obj;
        InterfaceC0780d interfaceC0780d;
        EnumC0969f enumC0969f = interfaceC0782f.mo1122e().f2680c;
        if (enumC0969f != EnumC0969f.f2670g && enumC0969f != EnumC0969f.f2671h) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        C0781e c0781eMo1120c = interfaceC0782f.mo1120c();
        c0781eMo1120c.getClass();
        Iterator it = ((C1782f) c0781eMo1120c.f1935c).iterator();
        while (true) {
            C1778b c1778b = (C1778b) it;
            obj = null;
            if (!c1778b.hasNext()) {
                interfaceC0780d = null;
                break;
            }
            Map.Entry entry = (Map.Entry) c1778b.next();
            AbstractC0011i.m25d(entry, "components");
            String str = (String) entry.getKey();
            interfaceC0780d = (InterfaceC0780d) entry.getValue();
            if (AbstractC0011i.m22a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider")) {
                break;
            }
        }
        if (interfaceC0780d == null) {
            C0988y c0988y = new C0988y(interfaceC0782f.mo1120c(), (InterfaceC0963B) interfaceC0782f);
            C1782f c1782f = (C1782f) interfaceC0782f.mo1120c().f1935c;
            C1779c c1779cMo3669g = c1782f.mo3669g("androidx.lifecycle.internal.SavedStateHandlesProvider");
            if (c1779cMo3669g != null) {
                obj = c1779cMo3669g.f4906g;
            } else {
                C1779c c1779c = new C1779c("androidx.lifecycle.internal.SavedStateHandlesProvider", c0988y);
                c1782f.f4915i++;
                C1779c c1779c2 = c1782f.f4913g;
                if (c1779c2 == null) {
                    c1782f.f4912f = c1779c;
                    c1782f.f4913g = c1779c;
                } else {
                    c1779c2.f4907h = c1779c;
                    c1779c.f4908i = c1779c2;
                    c1782f.f4913g = c1779c;
                }
            }
            if (((InterfaceC0780d) obj) != null) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            interfaceC0782f.mo1122e().mo2117a(new C0777a(1, c0988y));
        }
    }
}
