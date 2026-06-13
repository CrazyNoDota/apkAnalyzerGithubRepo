package k2;

import I2.C0063t;
import I2.InterfaceC0064u;
import I2.U;
import I2.g0;
import J.C0073d;
import android.content.Context;
import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import r2.C0668b;
import r2.C0676j;
import r2.InterfaceC0675i;

/* JADX INFO: renamed from: k2.L, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0496L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ F2.c[] f4578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final M.c f4579b;

    static {
        A2.l lVar = new A2.l(A2.b.f2f, AbstractC0496L.class, "sharedPreferencesDataStore", "getSharedPreferencesDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;");
        A2.r.f23a.getClass();
        f4578a = new F2.c[]{lVar};
        M.a aVar = M.a.f1131g;
        InterfaceC0675i interfaceC0675iD = I2.C.f657b;
        g0 g0Var = new g0(null);
        interfaceC0675iD.getClass();
        if (g0Var != C0676j.f5373f) {
            interfaceC0675iD = (InterfaceC0675i) g0Var.e(interfaceC0675iD, C0668b.f5368i);
        }
        if (interfaceC0675iD.n(C0063t.f725g) == null) {
            interfaceC0675iD = interfaceC0675iD.d(new U(null));
        }
        f4579b = new M.c(aVar, new N2.e(interfaceC0675iD));
    }

    public static final K1.c a(Context context) {
        K1.c cVar;
        M.c cVar2 = f4579b;
        F2.c cVar3 = f4578a[0];
        cVar2.getClass();
        A2.i.e(context, "thisRef");
        A2.i.e(cVar3, "property");
        K1.c cVar4 = cVar2.f1138d;
        if (cVar4 != null) {
            return cVar4;
        }
        synchronized (cVar2.f1137c) {
            try {
                if (cVar2.f1138d == null) {
                    Context applicationContext = context.getApplicationContext();
                    z2.l lVar = cVar2.f1135a;
                    A2.i.d(applicationContext, "applicationContext");
                    List list = (List) lVar.j(applicationContext);
                    InterfaceC0064u interfaceC0064u = cVar2.f1136b;
                    M.b bVar = new M.b(applicationContext, 0, cVar2);
                    A2.i.e(list, "migrations");
                    J.O o3 = new J.O(new L.e(R2.f.f1585a, new N.d(0, bVar)), M0.a.v(new C0073d(list, null)), new y1.d(2), interfaceC0064u);
                    cVar2.f1138d = new K1.c(9, new K1.c(9, o3));
                }
                cVar = cVar2.f1138d;
                A2.i.b(cVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    public static final boolean b(String str, Object obj, Set set) {
        A2.i.e(str, "key");
        return set == null ? (obj instanceof Boolean) || (obj instanceof Long) || (obj instanceof String) || (obj instanceof Double) : set.contains(str);
    }

    public static final Object c(Object obj, y1.d dVar) {
        if (!(obj instanceof String)) {
            return obj;
        }
        String str = (String) obj;
        A2.i.e(str, "<this>");
        if (!str.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu")) {
            if (!str.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu")) {
                return obj;
            }
            String strSubstring = str.substring(40);
            A2.i.d(strSubstring, "substring(...)");
            return Double.valueOf(Double.parseDouble(strSubstring));
        }
        if (str.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!")) {
            return obj;
        }
        String strSubstring2 = str.substring(40);
        A2.i.d(strSubstring2, "substring(...)");
        dVar.getClass();
        A2.i.e(strSubstring2, "listString");
        Object object = new C0498N(new ByteArrayInputStream(Base64.decode(strSubstring2, 0))).readObject();
        A2.i.c(object, "null cannot be cast to non-null type kotlin.collections.List<*>");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (List) object) {
            if (obj2 instanceof String) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
