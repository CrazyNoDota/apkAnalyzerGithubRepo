package androidx.lifecycle;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import p003A2.AbstractC0011i;
import p044L2.C0496q;
import p128k.AbstractC1664d0;
import p132l.C1763a;
import p135m.C1777a;
import p135m.C1779c;

/* JADX INFO: renamed from: androidx.lifecycle.m */
/* JADX INFO: loaded from: classes.dex */
public final class C0976m extends AbstractC0970g {

    /* JADX INFO: renamed from: a */
    public final boolean f2678a;

    /* JADX INFO: renamed from: b */
    public C1777a f2679b;

    /* JADX INFO: renamed from: c */
    public EnumC0969f f2680c;

    /* JADX INFO: renamed from: d */
    public final WeakReference f2681d;

    /* JADX INFO: renamed from: e */
    public int f2682e;

    /* JADX INFO: renamed from: f */
    public boolean f2683f;

    /* JADX INFO: renamed from: g */
    public boolean f2684g;

    /* JADX INFO: renamed from: h */
    public final ArrayList f2685h;

    /* JADX INFO: renamed from: i */
    public final C0496q f2686i;

    public C0976m(InterfaceC0974k interfaceC0974k) {
        new AtomicReference();
        this.f2678a = true;
        this.f2679b = new C1777a();
        EnumC0969f enumC0969f = EnumC0969f.f2670g;
        this.f2680c = enumC0969f;
        this.f2685h = new ArrayList();
        this.f2681d = new WeakReference(interfaceC0974k);
        this.f2686i = new C0496q(enumC0969f);
    }

    @Override // androidx.lifecycle.AbstractC0970g
    /* JADX INFO: renamed from: a */
    public final void mo2117a(InterfaceC0973j interfaceC0973j) {
        Object obj;
        InterfaceC0974k interfaceC0974k;
        ArrayList arrayList = this.f2685h;
        m2121d("addObserver");
        EnumC0969f enumC0969f = this.f2680c;
        EnumC0969f enumC0969f2 = EnumC0969f.f2669f;
        if (enumC0969f != enumC0969f2) {
            enumC0969f2 = EnumC0969f.f2670g;
        }
        C0975l c0975l = new C0975l();
        int i3 = AbstractC0977n.f2687a;
        c0975l.f2677b = interfaceC0973j;
        c0975l.f2676a = enumC0969f2;
        C1777a c1777a = this.f2679b;
        C1779c c1779cMo3669g = c1777a.mo3669g(interfaceC0973j);
        if (c1779cMo3669g != null) {
            obj = c1779cMo3669g.f4906g;
        } else {
            HashMap map = c1777a.f4901j;
            C1779c c1779c = new C1779c(interfaceC0973j, c0975l);
            c1777a.f4915i++;
            C1779c c1779c2 = c1777a.f4913g;
            if (c1779c2 == null) {
                c1777a.f4912f = c1779c;
                c1777a.f4913g = c1779c;
            } else {
                c1779c2.f4907h = c1779c;
                c1779c.f4908i = c1779c2;
                c1777a.f4913g = c1779c;
            }
            map.put(interfaceC0973j, c1779c);
            obj = null;
        }
        if (((C0975l) obj) == null && (interfaceC0974k = (InterfaceC0974k) this.f2681d.get()) != null) {
            boolean z3 = this.f2682e != 0 || this.f2683f;
            EnumC0969f enumC0969fM2120c = m2120c(interfaceC0973j);
            this.f2682e++;
            while (c0975l.f2676a.compareTo(enumC0969fM2120c) < 0 && this.f2679b.f4901j.containsKey(interfaceC0973j)) {
                arrayList.add(c0975l.f2676a);
                C0966c c0966c = EnumC0968e.Companion;
                EnumC0969f enumC0969f3 = c0975l.f2676a;
                c0966c.getClass();
                EnumC0968e enumC0968eM2115a = C0966c.m2115a(enumC0969f3);
                if (enumC0968eM2115a == null) {
                    throw new IllegalStateException("no event up from " + c0975l.f2676a);
                }
                c0975l.m2119a(interfaceC0974k, enumC0968eM2115a);
                arrayList.remove(arrayList.size() - 1);
                enumC0969fM2120c = m2120c(interfaceC0973j);
            }
            if (!z3) {
                m2124g();
            }
            this.f2682e--;
        }
    }

    @Override // androidx.lifecycle.AbstractC0970g
    /* JADX INFO: renamed from: b */
    public final void mo2118b(InterfaceC0973j interfaceC0973j) {
        AbstractC0011i.m26e(interfaceC0973j, "observer");
        m2121d("removeObserver");
        this.f2679b.mo3670h(interfaceC0973j);
    }

    /* JADX INFO: renamed from: c */
    public final EnumC0969f m2120c(InterfaceC0973j interfaceC0973j) {
        HashMap map = this.f2679b.f4901j;
        C1779c c1779c = map.containsKey(interfaceC0973j) ? ((C1779c) map.get(interfaceC0973j)).f4908i : null;
        EnumC0969f enumC0969f = c1779c != null ? ((C0975l) c1779c.f4906g).f2676a : null;
        ArrayList arrayList = this.f2685h;
        EnumC0969f enumC0969f2 = arrayList.isEmpty() ? null : (EnumC0969f) arrayList.get(arrayList.size() - 1);
        EnumC0969f enumC0969f3 = this.f2680c;
        AbstractC0011i.m26e(enumC0969f3, "state1");
        if (enumC0969f == null || enumC0969f.compareTo(enumC0969f3) >= 0) {
            enumC0969f = enumC0969f3;
        }
        return (enumC0969f2 == null || enumC0969f2.compareTo(enumC0969f) >= 0) ? enumC0969f : enumC0969f2;
    }

    /* JADX INFO: renamed from: d */
    public final void m2121d(String str) {
        if (this.f2678a) {
            C1763a.m3665K0().f4885a.getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(AbstractC1664d0.m3552b("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m2122e(EnumC0968e enumC0968e) {
        AbstractC0011i.m26e(enumC0968e, "event");
        m2121d("handleLifecycleEvent");
        m2123f(enumC0968e.m2116a());
    }

    /* JADX INFO: renamed from: f */
    public final void m2123f(EnumC0969f enumC0969f) {
        EnumC0969f enumC0969f2 = this.f2680c;
        if (enumC0969f2 == enumC0969f) {
            return;
        }
        EnumC0969f enumC0969f3 = EnumC0969f.f2670g;
        EnumC0969f enumC0969f4 = EnumC0969f.f2669f;
        if (enumC0969f2 == enumC0969f3 && enumC0969f == enumC0969f4) {
            throw new IllegalStateException(("no event down from " + this.f2680c + " in component " + this.f2681d.get()).toString());
        }
        this.f2680c = enumC0969f;
        if (this.f2683f || this.f2682e != 0) {
            this.f2684g = true;
            return;
        }
        this.f2683f = true;
        m2124g();
        this.f2683f = false;
        if (this.f2680c == enumC0969f4) {
            this.f2679b = new C1777a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0031, code lost:
    
        r8.f2684g = false;
        r0 = r8.f2680c;
        r1 = r8.f2686i;
        r1.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
    
        if (r0 != null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003c, code lost:
    
        r0 = p048M2.AbstractC0529l.f1242a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
    
        r1.m974a(null, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0041, code lost:
    
        return;
     */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m2124g() {
        /*
            Method dump skipped, instruction units count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.C0976m.m2124g():void");
    }
}
