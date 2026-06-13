package p1;

import I1.D;
import I1.u;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import m1.C0551b;
import x1.C0727a;

/* JADX INFO: loaded from: classes.dex */
public final class j implements x1.c, x1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f5145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayDeque f5146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q1.k f5147c;

    public j() {
        q1.k kVar = q1.k.f5276f;
        this.f5145a = new HashMap();
        this.f5146b = new ArrayDeque();
        this.f5147c = kVar;
    }

    @Override // x1.b
    public final void a(C0727a c0727a) {
        Set<Map.Entry> setEmptySet;
        c0727a.getClass();
        synchronized (this) {
            try {
                ArrayDeque arrayDeque = this.f5146b;
                if (arrayDeque != null) {
                    arrayDeque.add(c0727a);
                    return;
                }
                synchronized (this) {
                    try {
                        Map map = (Map) this.f5145a.get(C0551b.class);
                        setEmptySet = map == null ? Collections.emptySet() : map.entrySet();
                    } finally {
                    }
                }
                for (Map.Entry entry : setEmptySet) {
                    ((Executor) entry.getValue()).execute(new D(entry, c0727a));
                }
            } finally {
            }
        }
    }

    public final void b(u uVar) {
        q1.k kVar = this.f5147c;
        synchronized (this) {
            try {
                kVar.getClass();
                if (!this.f5145a.containsKey(C0551b.class)) {
                    this.f5145a.put(C0551b.class, new ConcurrentHashMap());
                }
                ((ConcurrentHashMap) this.f5145a.get(C0551b.class)).put(uVar, kVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void c(u uVar) {
        uVar.getClass();
        if (this.f5145a.containsKey(C0551b.class)) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f5145a.get(C0551b.class);
            concurrentHashMap.remove(uVar);
            if (concurrentHashMap.isEmpty()) {
                this.f5145a.remove(C0551b.class);
            }
        }
    }
}
