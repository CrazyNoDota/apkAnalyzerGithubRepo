package p034I2;

import p038J2.C0440c;
import p052N2.AbstractC0567o;
import p052N2.AbstractC0576x;
import p059P2.C0609d;

/* JADX INFO: renamed from: I2.y */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0376y {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f779a = 0;

    static {
        String property;
        int i3 = AbstractC0576x.f1329a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (!(property != null ? Boolean.parseBoolean(property) : false)) {
            RunnableC0375x runnableC0375x = RunnableC0375x.f777o;
            return;
        }
        C0609d c0609d = AbstractC0316C.f696a;
        C0440c c0440c = AbstractC0567o.f1318a;
        C0440c c0440c2 = c0440c.f996k;
        if (c0440c instanceof InterfaceC0377z) {
            return;
        }
        RunnableC0375x runnableC0375x2 = RunnableC0375x.f777o;
    }
}
