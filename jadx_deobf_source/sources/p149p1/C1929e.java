package p149p1;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import p006B1.InterfaceC0075a;
import p024G0.C0214f;
import p033I1.RunnableC0300m;
import p074T2.AbstractC0776a;
import p137m1.C1821c;
import p138m2.C1840N;
import p153q1.EnumC1984k;
import p177x1.C2144a;
import p177x1.InterfaceC2145b;
import p177x1.InterfaceC2146c;

/* JADX INFO: renamed from: p1.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1929e implements InterfaceC1926b {

    /* JADX INFO: renamed from: h */
    public static final C1928d f5369h = new C1928d(0);

    /* JADX INFO: renamed from: a */
    public final HashMap f5370a;

    /* JADX INFO: renamed from: b */
    public final HashMap f5371b;

    /* JADX INFO: renamed from: c */
    public final HashMap f5372c;

    /* JADX INFO: renamed from: d */
    public final HashSet f5373d;

    /* JADX INFO: renamed from: e */
    public final C1934j f5374e;

    /* JADX INFO: renamed from: f */
    public final AtomicReference f5375f;

    /* JADX INFO: renamed from: g */
    public final C0214f f5376g;

    public C1929e(ArrayList arrayList, ArrayList arrayList2, C0214f c0214f) {
        EnumC1984k enumC1984k = EnumC1984k.f5523f;
        this.f5370a = new HashMap();
        this.f5371b = new HashMap();
        this.f5372c = new HashMap();
        this.f5373d = new HashSet();
        this.f5375f = new AtomicReference();
        C1934j c1934j = new C1934j();
        this.f5374e = c1934j;
        this.f5376g = c0214f;
        ArrayList<C1925a> arrayList3 = new ArrayList();
        arrayList3.add(C1925a.m3797c(c1934j, C1934j.class, InterfaceC2146c.class, InterfaceC2145b.class));
        arrayList3.add(C1925a.m3797c(this, C1929e.class, new Class[0]));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            C1925a c1925a = (C1925a) it.next();
            if (c1925a != null) {
                arrayList3.add(c1925a);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList4.add(it2.next());
        }
        ArrayList arrayList5 = new ArrayList();
        synchronized (this) {
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((InterfaceC0075a) it3.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(this.f5376g.m620n(componentRegistrar));
                        it3.remove();
                    }
                } catch (C1935k e) {
                    it3.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                Object[] array = ((C1925a) it4.next()).f5362b.toArray();
                int length = array.length;
                int i3 = 0;
                while (true) {
                    if (i3 < length) {
                        Object obj = array[i3];
                        if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                            if (this.f5373d.contains(obj.toString())) {
                                it4.remove();
                                break;
                            }
                            this.f5373d.add(obj.toString());
                        }
                        i3++;
                    }
                }
            }
            if (this.f5370a.isEmpty()) {
                AbstractC0776a.m1450q(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(this.f5370a.keySet());
                arrayList6.addAll(arrayList3);
                AbstractC0776a.m1450q(arrayList6);
            }
            for (C1925a c1925a2 : arrayList3) {
                this.f5370a.put(c1925a2, new C1936l(new C1821c(this, 1, c1925a2)));
            }
            arrayList5.addAll(m3800i(arrayList3));
            arrayList5.addAll(m3801j());
            m3799h();
        }
        Iterator it5 = arrayList5.iterator();
        while (it5.hasNext()) {
            ((Runnable) it5.next()).run();
        }
        Boolean bool = (Boolean) this.f5375f.get();
        if (bool != null) {
            m3798g(this.f5370a, bool.booleanValue());
        }
    }

    @Override // p149p1.InterfaceC1926b
    /* JADX INFO: renamed from: d */
    public final synchronized InterfaceC0075a mo3013d(C1940p c1940p) {
        return (InterfaceC0075a) this.f5371b.get(c1940p);
    }

    @Override // p149p1.InterfaceC1926b
    /* JADX INFO: renamed from: f */
    public final synchronized InterfaceC0075a mo3015f(C1940p c1940p) {
        C1937m c1937m = (C1937m) this.f5372c.get(c1940p);
        if (c1937m != null) {
            return c1937m;
        }
        return f5369h;
    }

    /* JADX INFO: renamed from: g */
    public final void m3798g(HashMap map, boolean z3) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : map.entrySet()) {
            C1925a c1925a = (C1925a) entry.getKey();
            InterfaceC0075a interfaceC0075a = (InterfaceC0075a) entry.getValue();
            int i3 = c1925a.f5364d;
            if (i3 == 1 || (i3 == 2 && z3)) {
                interfaceC0075a.get();
            }
        }
        C1934j c1934j = this.f5374e;
        synchronized (c1934j) {
            arrayDeque = c1934j.f5386b;
            if (arrayDeque != null) {
                c1934j.f5386b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                c1934j.mo3803a((C2144a) it.next());
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m3799h() {
        for (C1925a c1925a : this.f5370a.keySet()) {
            for (C1932h c1932h : c1925a.f5363c) {
                if (c1932h.f5383b == 2 && !this.f5372c.containsKey(c1932h.f5382a)) {
                    HashMap map = this.f5372c;
                    C1940p c1940p = c1932h.f5382a;
                    Set setEmptySet = Collections.emptySet();
                    C1937m c1937m = new C1937m();
                    c1937m.f5392b = null;
                    c1937m.f5391a = Collections.newSetFromMap(new ConcurrentHashMap());
                    c1937m.f5391a.addAll(setEmptySet);
                    map.put(c1940p, c1937m);
                } else if (this.f5371b.containsKey(c1932h.f5382a)) {
                    continue;
                } else {
                    int i3 = c1932h.f5383b;
                    if (i3 == 1) {
                        throw new C1933i("Unsatisfied dependency for component " + c1925a + ": " + c1932h.f5382a);
                    }
                    if (i3 != 2) {
                        HashMap map2 = this.f5371b;
                        C1940p c1940p2 = c1932h.f5382a;
                        C1840N c1840n = C1938n.f5393c;
                        C1928d c1928d = C1938n.f5394d;
                        C1938n c1938n = new C1938n();
                        c1938n.f5395a = c1840n;
                        c1938n.f5396b = c1928d;
                        map2.put(c1940p2, c1938n);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final ArrayList m3800i(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1925a c1925a = (C1925a) it.next();
            if (c1925a.f5365e == 0) {
                InterfaceC0075a interfaceC0075a = (InterfaceC0075a) this.f5370a.get(c1925a);
                for (C1940p c1940p : c1925a.f5362b) {
                    HashMap map = this.f5371b;
                    if (map.containsKey(c1940p)) {
                        arrayList2.add(new RunnableC0300m((C1938n) ((InterfaceC0075a) map.get(c1940p)), 7, interfaceC0075a));
                    } else {
                        map.put(c1940p, interfaceC0075a);
                    }
                }
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: j */
    public final ArrayList m3801j() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f5370a.entrySet()) {
            C1925a c1925a = (C1925a) entry.getKey();
            if (c1925a.f5365e != 0) {
                InterfaceC0075a interfaceC0075a = (InterfaceC0075a) entry.getValue();
                for (C1940p c1940p : c1925a.f5362b) {
                    if (!map.containsKey(c1940p)) {
                        map.put(c1940p, new HashSet());
                    }
                    ((Set) map.get(c1940p)).add(interfaceC0075a);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            Object key = entry2.getKey();
            HashMap map2 = this.f5372c;
            if (map2.containsKey(key)) {
                C1937m c1937m = (C1937m) map2.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new RunnableC0300m(c1937m, 8, (InterfaceC0075a) it.next()));
                }
            } else {
                C1940p c1940p2 = (C1940p) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                C1937m c1937m2 = new C1937m();
                c1937m2.f5392b = null;
                c1937m2.f5391a = Collections.newSetFromMap(new ConcurrentHashMap());
                c1937m2.f5391a.addAll(set);
                map2.put(c1940p2, c1937m2);
            }
        }
        return arrayList;
    }
}
