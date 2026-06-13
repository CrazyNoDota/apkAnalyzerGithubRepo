package androidx.lifecycle;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import k.d0;
import l.C0519a;
import m.C0532a;
import m.C0534c;

/* JADX INFO: loaded from: classes.dex */
public final class m extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0532a f2554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f2555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WeakReference f2556d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2557f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2558g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f2559h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final L2.q f2560i;

    public m(k kVar) {
        new AtomicReference();
        this.f2553a = true;
        this.f2554b = new C0532a();
        f fVar = f.f2545g;
        this.f2555c = fVar;
        this.f2559h = new ArrayList();
        this.f2556d = new WeakReference(kVar);
        this.f2560i = new L2.q(fVar);
    }

    @Override // androidx.lifecycle.g
    public final void a(j jVar) {
        Object obj;
        k kVar;
        ArrayList arrayList = this.f2559h;
        d("addObserver");
        f fVar = this.f2555c;
        f fVar2 = f.f2544f;
        if (fVar != fVar2) {
            fVar2 = f.f2545g;
        }
        l lVar = new l();
        int i3 = n.f2561a;
        lVar.f2552b = jVar;
        lVar.f2551a = fVar2;
        C0532a c0532a = this.f2554b;
        C0534c c0534cG = c0532a.g(jVar);
        if (c0534cG != null) {
            obj = c0534cG.f4689g;
        } else {
            HashMap map = c0532a.f4684j;
            C0534c c0534c = new C0534c(jVar, lVar);
            c0532a.f4698i++;
            C0534c c0534c2 = c0532a.f4696g;
            if (c0534c2 == null) {
                c0532a.f4695f = c0534c;
                c0532a.f4696g = c0534c;
            } else {
                c0534c2.f4690h = c0534c;
                c0534c.f4691i = c0534c2;
                c0532a.f4696g = c0534c;
            }
            map.put(jVar, c0534c);
            obj = null;
        }
        if (((l) obj) == null && (kVar = (k) this.f2556d.get()) != null) {
            boolean z3 = this.e != 0 || this.f2557f;
            f fVarC = c(jVar);
            this.e++;
            while (lVar.f2551a.compareTo(fVarC) < 0 && this.f2554b.f4684j.containsKey(jVar)) {
                arrayList.add(lVar.f2551a);
                c cVar = e.Companion;
                f fVar3 = lVar.f2551a;
                cVar.getClass();
                e eVarA = c.a(fVar3);
                if (eVarA == null) {
                    throw new IllegalStateException("no event up from " + lVar.f2551a);
                }
                lVar.a(kVar, eVarA);
                arrayList.remove(arrayList.size() - 1);
                fVarC = c(jVar);
            }
            if (!z3) {
                g();
            }
            this.e--;
        }
    }

    @Override // androidx.lifecycle.g
    public final void b(j jVar) {
        A2.i.e(jVar, "observer");
        d("removeObserver");
        this.f2554b.h(jVar);
    }

    public final f c(j jVar) {
        HashMap map = this.f2554b.f4684j;
        C0534c c0534c = map.containsKey(jVar) ? ((C0534c) map.get(jVar)).f4691i : null;
        f fVar = c0534c != null ? ((l) c0534c.f4689g).f2551a : null;
        ArrayList arrayList = this.f2559h;
        f fVar2 = arrayList.isEmpty() ? null : (f) arrayList.get(arrayList.size() - 1);
        f fVar3 = this.f2555c;
        A2.i.e(fVar3, "state1");
        if (fVar == null || fVar.compareTo(fVar3) >= 0) {
            fVar = fVar3;
        }
        return (fVar2 == null || fVar2.compareTo(fVar) >= 0) ? fVar : fVar2;
    }

    public final void d(String str) {
        if (this.f2553a) {
            C0519a.K0().f4668a.getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(d0.b("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    public final void e(e eVar) {
        A2.i.e(eVar, "event");
        d("handleLifecycleEvent");
        f(eVar.a());
    }

    public final void f(f fVar) {
        f fVar2 = this.f2555c;
        if (fVar2 == fVar) {
            return;
        }
        f fVar3 = f.f2545g;
        f fVar4 = f.f2544f;
        if (fVar2 == fVar3 && fVar == fVar4) {
            throw new IllegalStateException(("no event down from " + this.f2555c + " in component " + this.f2556d.get()).toString());
        }
        this.f2555c = fVar;
        if (this.f2557f || this.e != 0) {
            this.f2558g = true;
            return;
        }
        this.f2557f = true;
        g();
        this.f2557f = false;
        if (this.f2555c == fVar4) {
            this.f2554b = new C0532a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0031, code lost:
    
        r8.f2558g = false;
        r0 = r8.f2555c;
        r1 = r8.f2560i;
        r1.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
    
        if (r0 != null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003c, code lost:
    
        r0 = M2.l.f1192a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
    
        r1.a(null, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0041, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g() {
        /*
            Method dump skipped, instruction units count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.m.g():void");
    }
}
