package p149p1;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import p033I1.C0308u;
import p033I1.RunnableC0272D;
import p137m1.C1820b;
import p153q1.EnumC1984k;
import p177x1.C2144a;
import p177x1.InterfaceC2145b;
import p177x1.InterfaceC2146c;

/* JADX INFO: renamed from: p1.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1934j implements InterfaceC2146c, InterfaceC2145b {

    /* JADX INFO: renamed from: a */
    public final HashMap f5385a;

    /* JADX INFO: renamed from: b */
    public ArrayDeque f5386b;

    /* JADX INFO: renamed from: c */
    public final EnumC1984k f5387c;

    public C1934j() {
        EnumC1984k enumC1984k = EnumC1984k.f5523f;
        this.f5385a = new HashMap();
        this.f5386b = new ArrayDeque();
        this.f5387c = enumC1984k;
    }

    @Override // p177x1.InterfaceC2145b
    /* JADX INFO: renamed from: a */
    public final void mo3803a(C2144a c2144a) {
        Set<Map.Entry> setEmptySet;
        c2144a.getClass();
        synchronized (this) {
            try {
                ArrayDeque arrayDeque = this.f5386b;
                if (arrayDeque != null) {
                    arrayDeque.add(c2144a);
                    return;
                }
                synchronized (this) {
                    try {
                        Map map = (Map) this.f5385a.get(C1820b.class);
                        setEmptySet = map == null ? Collections.emptySet() : map.entrySet();
                    } finally {
                    }
                }
                for (Map.Entry entry : setEmptySet) {
                    ((Executor) entry.getValue()).execute(new RunnableC0272D(entry, c2144a));
                }
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3804b(C0308u c0308u) {
        EnumC1984k enumC1984k = this.f5387c;
        synchronized (this) {
            try {
                enumC1984k.getClass();
                if (!this.f5385a.containsKey(C1820b.class)) {
                    this.f5385a.put(C1820b.class, new ConcurrentHashMap());
                }
                ((ConcurrentHashMap) this.f5385a.get(C1820b.class)).put(c0308u, enumC1984k);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m3805c(C0308u c0308u) {
        c0308u.getClass();
        if (this.f5385a.containsKey(C1820b.class)) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f5385a.get(C1820b.class);
            concurrentHashMap.remove(c0308u);
            if (concurrentHashMap.isEmpty()) {
                this.f5385a.remove(C1820b.class);
            }
        }
    }
}
