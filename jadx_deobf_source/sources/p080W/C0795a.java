package p080W;

import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kz.oigroup.sapar.R;
import p028H0.C0248b;
import p074T2.AbstractC0776a;

/* JADX INFO: renamed from: W.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0795a {

    /* JADX INFO: renamed from: d */
    public static volatile C0795a f1985d;

    /* JADX INFO: renamed from: e */
    public static final Object f1986e = new Object();

    /* JADX INFO: renamed from: c */
    public final Context f1989c;

    /* JADX INFO: renamed from: b */
    public final HashSet f1988b = new HashSet();

    /* JADX INFO: renamed from: a */
    public final HashMap f1987a = new HashMap();

    public C0795a(Context context) {
        this.f1989c = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: c */
    public static C0795a m1481c(Context context) {
        if (f1985d == null) {
            synchronized (f1986e) {
                try {
                    if (f1985d == null) {
                        f1985d = new C0795a(context);
                    }
                } finally {
                }
            }
        }
        return f1985d;
    }

    /* JADX INFO: renamed from: a */
    public final void m1482a(Bundle bundle) {
        HashSet hashSet;
        String string = this.f1989c.getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    hashSet = this.f1988b;
                    if (!zHasNext) {
                        break;
                    }
                    String next = it.next();
                    if (string.equals(bundle.getString(next, null))) {
                        Class<?> cls = Class.forName(next);
                        if (InterfaceC0796b.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    m1483b((Class) it2.next(), hashSet2);
                }
            } catch (ClassNotFoundException e) {
                throw new C0248b(e);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1483b(Class cls, HashSet hashSet) {
        if (AbstractC0776a.m1458y()) {
            try {
                Trace.beginSection(AbstractC0776a.m1424T(cls.getSimpleName()));
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        HashMap map = this.f1987a;
        if (map.containsKey(cls)) {
            map.get(cls);
        } else {
            hashSet.add(cls);
            try {
                InterfaceC0796b interfaceC0796b = (InterfaceC0796b) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listMo1484a = interfaceC0796b.mo1484a();
                if (!listMo1484a.isEmpty()) {
                    for (Class cls2 : listMo1484a) {
                        if (!map.containsKey(cls2)) {
                            m1483b(cls2, hashSet);
                        }
                    }
                }
                Object objMo1485b = interfaceC0796b.mo1485b(this.f1989c);
                hashSet.remove(cls);
                map.put(cls, objMo1485b);
            } catch (Throwable th2) {
                throw new C0248b(th2);
            }
        }
        Trace.endSection();
    }
}
