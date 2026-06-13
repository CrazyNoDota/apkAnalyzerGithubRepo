package p052N2;

import android.os.Looper;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import p003A2.AbstractC0011i;
import p026G2.AbstractC0238c;
import p026G2.C0236a;
import p026G2.C0240e;
import p038J2.AbstractC0441d;
import p038J2.C0438a;
import p038J2.C0440c;

/* JADX INFO: renamed from: N2.o */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0567o {

    /* JADX INFO: renamed from: a */
    public static final C0440c f1318a;

    static {
        String property;
        int i3 = AbstractC0576x.f1329a;
        Object next = null;
        try {
            property = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null) {
            Boolean.parseBoolean(property);
        }
        try {
            Iterator it = Arrays.asList(new C0438a()).iterator();
            AbstractC0011i.m26e(it, "<this>");
            Iterator it2 = AbstractC0238c.m658N(new C0236a(new C0240e(it))).iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    int iM908a = ((C0438a) next).m908a();
                    do {
                        Object next2 = it2.next();
                        int iM908a2 = ((C0438a) next2).m908a();
                        if (iM908a < iM908a2) {
                            next = next2;
                            iM908a = iM908a2;
                        }
                    } while (it2.hasNext());
                }
            }
            C0438a c0438a = (C0438a) next;
            if (c0438a == null) {
                throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
            }
            try {
                c0438a.getClass();
                Looper mainLooper = Looper.getMainLooper();
                if (mainLooper == null) {
                    throw new IllegalStateException("The main looper is not available");
                }
                f1318a = new C0440c(AbstractC0441d.m910a(mainLooper));
            } catch (Throwable th) {
                c0438a.getClass();
                throw th;
            }
        } catch (Throwable th2) {
            throw new ServiceConfigurationError(th2.getMessage(), th2);
        }
    }
}
