package e1;

import com.google.crypto.tink.shaded.protobuf.AbstractC0272a;
import com.google.crypto.tink.shaded.protobuf.AbstractC0280i;
import j1.X;
import java.lang.reflect.Array;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: e1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0315d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f3335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f3336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f3337c;

    public AbstractC0315d(Class cls, Y0.g... gVarArr) {
        this.f3335a = cls;
        HashMap map = new HashMap();
        for (Y0.g gVar : gVarArr) {
            boolean zContainsKey = map.containsKey(gVar.f1965a);
            Class cls2 = gVar.f1965a;
            if (zContainsKey) {
                throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls2.getCanonicalName());
            }
            map.put(cls2, gVar);
        }
        if (gVarArr.length > 0) {
            this.f3336b = gVarArr[0].f1965a;
        } else {
            this.f3336b = Void.class;
        }
        this.f3337c = Collections.unmodifiableMap(map);
    }

    public static boolean j(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public abstract void a();

    public abstract Object b(int i3, int i4);

    public abstract Map c();

    public abstract int d();

    public abstract int e(Object obj);

    public abstract int f(Object obj);

    public abstract void g(Object obj, Object obj2);

    public abstract void h(int i3);

    public abstract Object i(int i3, Object obj);

    public int k() {
        return 1;
    }

    public abstract String l();

    public Object m(AbstractC0272a abstractC0272a, Class cls) {
        Y0.g gVar = (Y0.g) ((Map) this.f3337c).get(cls);
        if (gVar != null) {
            return gVar.a(abstractC0272a);
        }
        throw new IllegalArgumentException("Requested primitive class " + cls.getCanonicalName() + " not supported.");
    }

    public abstract P.b n();

    public abstract X o();

    public abstract AbstractC0272a p(AbstractC0280i abstractC0280i);

    public Object[] q(int i3, Object[] objArr) {
        int iD = d();
        if (objArr.length < iD) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), iD);
        }
        for (int i4 = 0; i4 < iD; i4++) {
            objArr[i4] = b(i4, i3);
        }
        if (objArr.length > iD) {
            objArr[iD] = null;
        }
        return objArr;
    }

    public abstract void r(AbstractC0272a abstractC0272a);
}
