package p108e1;

import com.google.crypto.tink.shaded.protobuf.AbstractC1259a;
import com.google.crypto.tink.shaded.protobuf.AbstractC1275i;
import java.lang.reflect.Array;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import p056P.AbstractC0602b;
import p087Y0.C0843g;
import p126j1.EnumC1577X;

/* JADX INFO: renamed from: e1.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1328d {

    /* JADX INFO: renamed from: a */
    public Object f3484a;

    /* JADX INFO: renamed from: b */
    public Object f3485b;

    /* JADX INFO: renamed from: c */
    public Object f3486c;

    public AbstractC1328d(Class cls, C0843g... c0843gArr) {
        this.f3484a = cls;
        HashMap map = new HashMap();
        for (C0843g c0843g : c0843gArr) {
            boolean zContainsKey = map.containsKey(c0843g.f2058a);
            Class cls2 = c0843g.f2058a;
            if (zContainsKey) {
                throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls2.getCanonicalName());
            }
            map.put(cls2, c0843g);
        }
        if (c0843gArr.length > 0) {
            this.f3485b = c0843gArr[0].f2058a;
        } else {
            this.f3485b = Void.class;
        }
        this.f3486c = Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: j */
    public static boolean m2987j(Set set, Object obj) {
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

    /* JADX INFO: renamed from: a */
    public abstract void mo2988a();

    /* JADX INFO: renamed from: b */
    public abstract Object mo2989b(int i3, int i4);

    /* JADX INFO: renamed from: c */
    public abstract Map mo2990c();

    /* JADX INFO: renamed from: d */
    public abstract int mo2991d();

    /* JADX INFO: renamed from: e */
    public abstract int mo2992e(Object obj);

    /* JADX INFO: renamed from: f */
    public abstract int mo2993f(Object obj);

    /* JADX INFO: renamed from: g */
    public abstract void mo2994g(Object obj, Object obj2);

    /* JADX INFO: renamed from: h */
    public abstract void mo2995h(int i3);

    /* JADX INFO: renamed from: i */
    public abstract Object mo2996i(int i3, Object obj);

    /* JADX INFO: renamed from: k */
    public int mo1548k() {
        return 1;
    }

    /* JADX INFO: renamed from: l */
    public abstract String mo1549l();

    /* JADX INFO: renamed from: m */
    public Object m2997m(AbstractC1259a abstractC1259a, Class cls) {
        C0843g c0843g = (C0843g) ((Map) this.f3486c).get(cls);
        if (c0843g != null) {
            return c0843g.m1543a(abstractC1259a);
        }
        throw new IllegalArgumentException("Requested primitive class " + cls.getCanonicalName() + " not supported.");
    }

    /* JADX INFO: renamed from: n */
    public abstract AbstractC0602b mo1550n();

    /* JADX INFO: renamed from: o */
    public abstract EnumC1577X mo1551o();

    /* JADX INFO: renamed from: p */
    public abstract AbstractC1259a mo1552p(AbstractC1275i abstractC1275i);

    /* JADX INFO: renamed from: q */
    public Object[] m2998q(int i3, Object[] objArr) {
        int iMo2991d = mo2991d();
        if (objArr.length < iMo2991d) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), iMo2991d);
        }
        for (int i4 = 0; i4 < iMo2991d; i4++) {
            objArr[i4] = mo2989b(i4, i3);
        }
        if (objArr.length > iMo2991d) {
            objArr[iMo2991d] = null;
        }
        return objArr;
    }

    /* JADX INFO: renamed from: r */
    public abstract void mo1553r(AbstractC1259a abstractC1259a);
}
