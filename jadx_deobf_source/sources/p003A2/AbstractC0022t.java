package p003A2;

import p150p2.InterfaceC1942a;
import p184z2.InterfaceC2188a;
import p184z2.InterfaceC2199l;
import p184z2.InterfaceC2203p;
import p184z2.InterfaceC2204q;

/* JADX INFO: renamed from: A2.t */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0022t {
    /* JADX INFO: renamed from: a */
    public static void m35a(int i3, Object obj) {
        if (obj == null || m36b(i3, obj)) {
            return;
        }
        m37c(obj, "kotlin.jvm.functions.Function" + i3);
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m36b(int i3, Object obj) {
        if (obj instanceof InterfaceC1942a) {
            return (obj instanceof InterfaceC0008f ? ((InterfaceC0008f) obj).mo5d() : obj instanceof InterfaceC2188a ? 0 : obj instanceof InterfaceC2199l ? 1 : obj instanceof InterfaceC2203p ? 2 : obj instanceof InterfaceC2204q ? 3 : -1) == i3;
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static void m37c(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
        AbstractC0011i.m27f(classCastException, AbstractC0022t.class.getName());
        throw classCastException;
    }
}
