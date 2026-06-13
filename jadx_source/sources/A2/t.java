package A2;

import p2.InterfaceC0631a;

/* JADX INFO: loaded from: classes.dex */
public abstract class t {
    public static void a(int i3, Object obj) {
        if (obj == null || b(i3, obj)) {
            return;
        }
        c(obj, "kotlin.jvm.functions.Function" + i3);
        throw null;
    }

    public static boolean b(int i3, Object obj) {
        if (obj instanceof InterfaceC0631a) {
            return (obj instanceof f ? ((f) obj).d() : obj instanceof z2.a ? 0 : obj instanceof z2.l ? 1 : obj instanceof z2.p ? 2 : obj instanceof z2.q ? 3 : -1) == i3;
        }
        return false;
    }

    public static void c(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
        i.f(classCastException, t.class.getName());
        throw classCastException;
    }
}
