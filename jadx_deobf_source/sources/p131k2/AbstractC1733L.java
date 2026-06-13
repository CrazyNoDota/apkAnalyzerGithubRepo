package p131k2;

import android.content.Context;
import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import p003A2.AbstractC0011i;
import p003A2.AbstractC0020r;
import p003A2.C0004b;
import p003A2.C0014l;
import p022F2.InterfaceC0192c;
import p034I2.AbstractC0316C;
import p034I2.C0333U;
import p034I2.C0352g0;
import p034I2.C0371t;
import p034I2.InterfaceC0372u;
import p035J.C0392O;
import p035J.C0409d;
import p040K1.C0448c;
import p042L.C0472e;
import p045M.C0500a;
import p045M.C0501b;
import p045M.C0502c;
import p046M0.AbstractC0511a;
import p049N.C0541d;
import p052N2.C0557e;
import p067R2.AbstractC0685f;
import p157r2.C2040b;
import p157r2.C2048j;
import p157r2.InterfaceC2047i;
import p180y1.C2169d;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: k2.L */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1733L {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ InterfaceC0192c[] f4792a;

    /* JADX INFO: renamed from: b */
    public static final C0502c f4793b;

    static {
        C0014l c0014l = new C0014l(C0004b.f2f, AbstractC1733L.class, "sharedPreferencesDataStore", "getSharedPreferencesDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;");
        AbstractC0020r.f23a.getClass();
        f4792a = new InterfaceC0192c[]{c0014l};
        C0500a c0500a = C0500a.f1179g;
        InterfaceC2047i interfaceC2047iMo830d = AbstractC0316C.f697b;
        C0352g0 c0352g0 = new C0352g0(null);
        interfaceC2047iMo830d.getClass();
        if (c0352g0 != C2048j.f5625f) {
            interfaceC2047iMo830d = (InterfaceC2047i) c0352g0.mo831e(interfaceC2047iMo830d, C2040b.f5620i);
        }
        if (interfaceC2047iMo830d.mo832n(C0371t.f767g) == null) {
            interfaceC2047iMo830d = interfaceC2047iMo830d.mo830d(new C0333U(null));
        }
        f4793b = new C0502c(c0500a, new C0557e(interfaceC2047iMo830d));
    }

    /* JADX INFO: renamed from: a */
    public static final C0448c m3647a(Context context) {
        C0448c c0448c;
        C0502c c0502c = f4793b;
        InterfaceC0192c interfaceC0192c = f4792a[0];
        c0502c.getClass();
        AbstractC0011i.m26e(context, "thisRef");
        AbstractC0011i.m26e(interfaceC0192c, "property");
        C0448c c0448c2 = c0502c.f1186d;
        if (c0448c2 != null) {
            return c0448c2;
        }
        synchronized (c0502c.f1185c) {
            try {
                if (c0502c.f1186d == null) {
                    Context applicationContext = context.getApplicationContext();
                    InterfaceC2199l interfaceC2199l = c0502c.f1183a;
                    AbstractC0011i.m25d(applicationContext, "applicationContext");
                    List list = (List) interfaceC2199l.mo32j(applicationContext);
                    InterfaceC0372u interfaceC0372u = c0502c.f1184b;
                    C0501b c0501b = new C0501b(applicationContext, 0, c0502c);
                    AbstractC0011i.m26e(list, "migrations");
                    C0392O c0392o = new C0392O(new C0472e(AbstractC0685f.f1653a, new C0541d(0, c0501b)), AbstractC0511a.m1037v(new C0409d(list, null)), new C2169d(2), interfaceC0372u);
                    c0502c.f1186d = new C0448c(9, new C0448c(9, c0392o));
                }
                c0448c = c0502c.f1186d;
                AbstractC0011i.m23b(c0448c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0448c;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m3648b(String str, Object obj, Set set) {
        AbstractC0011i.m26e(str, "key");
        return set == null ? (obj instanceof Boolean) || (obj instanceof Long) || (obj instanceof String) || (obj instanceof Double) : set.contains(str);
    }

    /* JADX INFO: renamed from: c */
    public static final Object m3649c(Object obj, C2169d c2169d) {
        if (!(obj instanceof String)) {
            return obj;
        }
        String str = (String) obj;
        AbstractC0011i.m26e(str, "<this>");
        if (!str.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu")) {
            if (!str.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu")) {
                return obj;
            }
            String strSubstring = str.substring(40);
            AbstractC0011i.m25d(strSubstring, "substring(...)");
            return Double.valueOf(Double.parseDouble(strSubstring));
        }
        if (str.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!")) {
            return obj;
        }
        String strSubstring2 = str.substring(40);
        AbstractC0011i.m25d(strSubstring2, "substring(...)");
        c2169d.getClass();
        AbstractC0011i.m26e(strSubstring2, "listString");
        Object object = new C1735N(new ByteArrayInputStream(Base64.decode(strSubstring2, 0))).readObject();
        AbstractC0011i.m24c(object, "null cannot be cast to non-null type kotlin.collections.List<*>");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (List) object) {
            if (obj2 instanceof String) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
