package p1;

import I1.RunnableC0038m;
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
import m1.C0552c;
import m2.C0568N;
import x1.C0727a;

/* JADX INFO: loaded from: classes.dex */
public final class e implements b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f5130h = new d(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f5131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f5132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f5133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f5134d;
    public final j e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicReference f5135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final G0.f f5136g;

    public e(ArrayList arrayList, ArrayList arrayList2, G0.f fVar) {
        q1.k kVar = q1.k.f5276f;
        this.f5131a = new HashMap();
        this.f5132b = new HashMap();
        this.f5133c = new HashMap();
        this.f5134d = new HashSet();
        this.f5135f = new AtomicReference();
        j jVar = new j();
        this.e = jVar;
        this.f5136g = fVar;
        ArrayList<C0630a> arrayList3 = new ArrayList();
        arrayList3.add(C0630a.c(jVar, j.class, x1.c.class, x1.b.class));
        arrayList3.add(C0630a.c(this, e.class, new Class[0]));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            C0630a c0630a = (C0630a) it.next();
            if (c0630a != null) {
                arrayList3.add(c0630a);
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
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((B1.a) it3.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(this.f5136g.n(componentRegistrar));
                        it3.remove();
                    }
                } catch (k e) {
                    it3.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                Object[] array = ((C0630a) it4.next()).f5124b.toArray();
                int length = array.length;
                int i3 = 0;
                while (true) {
                    if (i3 < length) {
                        Object obj = array[i3];
                        if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                            if (this.f5134d.contains(obj.toString())) {
                                it4.remove();
                                break;
                            }
                            this.f5134d.add(obj.toString());
                        }
                        i3++;
                    }
                }
            }
            if (this.f5131a.isEmpty()) {
                T2.a.q(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(this.f5131a.keySet());
                arrayList6.addAll(arrayList3);
                T2.a.q(arrayList6);
            }
            for (C0630a c0630a2 : arrayList3) {
                this.f5131a.put(c0630a2, new l(new C0552c(this, 1, c0630a2)));
            }
            arrayList5.addAll(i(arrayList3));
            arrayList5.addAll(j());
            h();
        }
        Iterator it5 = arrayList5.iterator();
        while (it5.hasNext()) {
            ((Runnable) it5.next()).run();
        }
        Boolean bool = (Boolean) this.f5135f.get();
        if (bool != null) {
            g(this.f5131a, bool.booleanValue());
        }
    }

    @Override // p1.b
    public final synchronized B1.a d(p pVar) {
        return (B1.a) this.f5132b.get(pVar);
    }

    @Override // p1.b
    public final synchronized B1.a f(p pVar) {
        m mVar = (m) this.f5133c.get(pVar);
        if (mVar != null) {
            return mVar;
        }
        return f5130h;
    }

    public final void g(HashMap map, boolean z3) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : map.entrySet()) {
            C0630a c0630a = (C0630a) entry.getKey();
            B1.a aVar = (B1.a) entry.getValue();
            int i3 = c0630a.f5126d;
            if (i3 == 1 || (i3 == 2 && z3)) {
                aVar.get();
            }
        }
        j jVar = this.e;
        synchronized (jVar) {
            arrayDeque = jVar.f5146b;
            if (arrayDeque != null) {
                jVar.f5146b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                jVar.a((C0727a) it.next());
            }
        }
    }

    public final void h() {
        for (C0630a c0630a : this.f5131a.keySet()) {
            for (h hVar : c0630a.f5125c) {
                if (hVar.f5143b == 2 && !this.f5133c.containsKey(hVar.f5142a)) {
                    HashMap map = this.f5133c;
                    p pVar = hVar.f5142a;
                    Set setEmptySet = Collections.emptySet();
                    m mVar = new m();
                    mVar.f5152b = null;
                    mVar.f5151a = Collections.newSetFromMap(new ConcurrentHashMap());
                    mVar.f5151a.addAll(setEmptySet);
                    map.put(pVar, mVar);
                } else if (this.f5132b.containsKey(hVar.f5142a)) {
                    continue;
                } else {
                    int i3 = hVar.f5143b;
                    if (i3 == 1) {
                        throw new i("Unsatisfied dependency for component " + c0630a + ": " + hVar.f5142a);
                    }
                    if (i3 != 2) {
                        HashMap map2 = this.f5132b;
                        p pVar2 = hVar.f5142a;
                        C0568N c0568n = n.f5153c;
                        d dVar = n.f5154d;
                        n nVar = new n();
                        nVar.f5155a = c0568n;
                        nVar.f5156b = dVar;
                        map2.put(pVar2, nVar);
                    }
                }
            }
        }
    }

    public final ArrayList i(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0630a c0630a = (C0630a) it.next();
            if (c0630a.e == 0) {
                B1.a aVar = (B1.a) this.f5131a.get(c0630a);
                for (p pVar : c0630a.f5124b) {
                    HashMap map = this.f5132b;
                    if (map.containsKey(pVar)) {
                        arrayList2.add(new RunnableC0038m((n) ((B1.a) map.get(pVar)), 7, aVar));
                    } else {
                        map.put(pVar, aVar);
                    }
                }
            }
        }
        return arrayList2;
    }

    public final ArrayList j() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f5131a.entrySet()) {
            C0630a c0630a = (C0630a) entry.getKey();
            if (c0630a.e != 0) {
                B1.a aVar = (B1.a) entry.getValue();
                for (p pVar : c0630a.f5124b) {
                    if (!map.containsKey(pVar)) {
                        map.put(pVar, new HashSet());
                    }
                    ((Set) map.get(pVar)).add(aVar);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            Object key = entry2.getKey();
            HashMap map2 = this.f5133c;
            if (map2.containsKey(key)) {
                m mVar = (m) map2.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new RunnableC0038m(mVar, 8, (B1.a) it.next()));
                }
            } else {
                p pVar2 = (p) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                m mVar2 = new m();
                mVar2.f5152b = null;
                mVar2.f5151a = Collections.newSetFromMap(new ConcurrentHashMap());
                mVar2.f5151a.addAll(set);
                map2.put(pVar2, mVar2);
            }
        }
        return arrayList;
    }
}
