package F0;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import o.AbstractC0611d;
import o.C0609b;
import o.C0610c;

/* JADX INFO: loaded from: classes.dex */
public final class k implements E0.c, E0.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E0.a f284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z1.g f286d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f288g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f289h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ d f292k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedList f283a = new LinkedList();
    public final HashSet e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f287f = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f290i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public D0.a f291j = null;

    public k(d dVar, I0.c cVar) {
        this.f292k = dVar;
        Looper looper = dVar.f278m.getLooper();
        cVar.getClass();
        C0.d dVar2 = new C0.d(1, false);
        Set setEmptySet = Collections.emptySet();
        if (((C0610c) dVar2.f116h) == null) {
            dVar2.f116h = new C0610c(0);
        }
        ((C0610c) dVar2.f116h).addAll(setEmptySet);
        Context context = cVar.f483a;
        dVar2.f117i = context.getClass().getName();
        dVar2.f115g = context.getPackageName();
        C0.d dVar3 = new C0.d((C0610c) dVar2.f116h, (String) dVar2.f115g, (String) dVar2.f117i);
        I0.b bVar = (I0.b) cVar.f485c.f5612g;
        G0.o.f(bVar);
        G0.i iVar = cVar.f486d;
        Context context2 = cVar.f483a;
        bVar.getClass();
        I0.d dVar4 = new I0.d(context2, looper, dVar3, iVar, this, this);
        String str = cVar.f484b;
        if (str != null) {
            dVar4.f2846r = str;
        }
        this.f284b = dVar4;
        this.f285c = cVar.e;
        this.f286d = new z1.g(7);
        this.f288g = cVar.f487f;
    }

    @Override // E0.c
    public final void a(int i3) {
        Looper looperMyLooper = Looper.myLooper();
        d dVar = this.f292k;
        if (looperMyLooper == dVar.f278m.getLooper()) {
            i(i3);
        } else {
            dVar.f278m.post(new j(this, i3));
        }
    }

    @Override // E0.c
    public final void b() {
        Looper looperMyLooper = Looper.myLooper();
        d dVar = this.f292k;
        if (looperMyLooper == dVar.f278m.getLooper()) {
            h();
        } else {
            dVar.f278m.post(new C0.c(1, this));
        }
    }

    @Override // E0.d
    public final void c(D0.a aVar) {
        o(aVar, null);
    }

    public final void d(D0.a aVar) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
        } else {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (G0.o.h(aVar, D0.a.e)) {
                this.f284b.d();
            }
            throw null;
        }
    }

    public final void e(Status status) {
        G0.o.b(this.f292k.f278m);
        f(status, null, false);
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z3) {
        G0.o.b(this.f292k.f278m);
        if ((status == null) == (runtimeException == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f283a.iterator();
        while (it.hasNext()) {
            p pVar = (p) it.next();
            if (!z3 || pVar.f302a == 2) {
                if (status != null) {
                    pVar.c(status);
                } else {
                    pVar.d(runtimeException);
                }
                it.remove();
            }
        }
    }

    public final void g() {
        LinkedList linkedList = this.f283a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            p pVar = (p) arrayList.get(i3);
            if (!this.f284b.c()) {
                return;
            }
            if (k(pVar)) {
                linkedList.remove(pVar);
            }
        }
    }

    public final void h() {
        d dVar = this.f292k;
        G0.o.b(dVar.f278m);
        this.f291j = null;
        d(D0.a.e);
        if (this.f289h) {
            O0.e eVar = dVar.f278m;
            a aVar = this.f285c;
            eVar.removeMessages(11, aVar);
            dVar.f278m.removeMessages(9, aVar);
            this.f289h = false;
        }
        Iterator it = this.f287f.values().iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        g();
        j();
    }

    public final void i(int i3) {
        d dVar = this.f292k;
        G0.o.b(dVar.f278m);
        this.f291j = null;
        this.f289h = true;
        String strF = this.f284b.f();
        z1.g gVar = this.f286d;
        gVar.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i3 == 1) {
            sb.append(" due to service disconnection.");
        } else if (i3 == 3) {
            sb.append(" due to dead object exception.");
        }
        if (strF != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(strF);
        }
        gVar.F(true, new Status(20, sb.toString(), null, null));
        O0.e eVar = dVar.f278m;
        a aVar = this.f285c;
        eVar.sendMessageDelayed(Message.obtain(eVar, 9, aVar), 5000L);
        O0.e eVar2 = dVar.f278m;
        eVar2.sendMessageDelayed(Message.obtain(eVar2, 11, aVar), 120000L);
        ((SparseIntArray) dVar.f272g.f5612g).clear();
        Iterator it = this.f287f.values().iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
    }

    public final void j() {
        d dVar = this.f292k;
        O0.e eVar = dVar.f278m;
        a aVar = this.f285c;
        eVar.removeMessages(12, aVar);
        O0.e eVar2 = dVar.f278m;
        eVar2.sendMessageDelayed(eVar2.obtainMessage(12, aVar), dVar.f267a);
    }

    public final boolean k(p pVar) {
        D0.c cVar;
        if (pVar == null) {
            E0.a aVar = this.f284b;
            pVar.f(this.f286d, aVar.l());
            try {
                pVar.e(this);
            } catch (DeadObjectException unused) {
                a(1);
                aVar.k("DeadObjectException thrown while running ApiCallRunner.");
            }
            return true;
        }
        D0.c[] cVarArrB = pVar.b(this);
        if (cVarArrB == null || cVarArrB.length == 0) {
            cVar = null;
        } else {
            D0.c[] cVarArrB2 = this.f284b.b();
            if (cVarArrB2 == null) {
                cVarArrB2 = new D0.c[0];
            }
            int length = cVarArrB2.length;
            C0609b c0609b = new C0609b();
            if (length == 0) {
                c0609b.f5070f = AbstractC0611d.f5043a;
                c0609b.f5071g = AbstractC0611d.f5044b;
            } else {
                c0609b.a(length);
            }
            c0609b.f5072h = 0;
            for (D0.c cVar2 : cVarArrB2) {
                c0609b.put(cVar2.f189a, Long.valueOf(cVar2.a()));
            }
            int length2 = cVarArrB.length;
            for (int i3 = 0; i3 < length2; i3++) {
                cVar = cVarArrB[i3];
                Long l3 = (Long) c0609b.getOrDefault(cVar.f189a, null);
                if (l3 == null || l3.longValue() < cVar.a()) {
                    break;
                }
            }
            cVar = null;
        }
        if (cVar == null) {
            E0.a aVar2 = this.f284b;
            pVar.f(this.f286d, aVar2.l());
            try {
                pVar.e(this);
            } catch (DeadObjectException unused2) {
                a(1);
                aVar2.k("DeadObjectException thrown while running ApiCallRunner.");
            }
            return true;
        }
        Log.w("GoogleApiManager", this.f284b.getClass().getName() + " could not execute call because it requires feature (" + cVar.f189a + ", " + cVar.a() + ").");
        if (!this.f292k.f279n || !pVar.a(this)) {
            pVar.d(new E0.g(cVar));
            return true;
        }
        l lVar = new l(this.f285c, cVar);
        int iIndexOf = this.f290i.indexOf(lVar);
        if (iIndexOf >= 0) {
            l lVar2 = (l) this.f290i.get(iIndexOf);
            this.f292k.f278m.removeMessages(15, lVar2);
            O0.e eVar = this.f292k.f278m;
            eVar.sendMessageDelayed(Message.obtain(eVar, 15, lVar2), 5000L);
        } else {
            this.f290i.add(lVar);
            O0.e eVar2 = this.f292k.f278m;
            eVar2.sendMessageDelayed(Message.obtain(eVar2, 15, lVar), 5000L);
            O0.e eVar3 = this.f292k.f278m;
            eVar3.sendMessageDelayed(Message.obtain(eVar3, 16, lVar), 120000L);
            D0.a aVar3 = new D0.a(2, null);
            if (!l(aVar3)) {
                this.f292k.a(aVar3, this.f288g);
            }
        }
        return false;
    }

    public final boolean l(D0.a aVar) {
        synchronized (d.f265q) {
            this.f292k.getClass();
        }
        return false;
    }

    public final void m() {
        d dVar = this.f292k;
        G0.o.b(dVar.f278m);
        E0.a aVar = this.f284b;
        if (aVar.c() || aVar.a()) {
            return;
        }
        try {
            z1.g gVar = dVar.f272g;
            Context context = dVar.e;
            gVar.getClass();
            G0.o.f(context);
            int iN = aVar.n();
            SparseIntArray sparseIntArray = (SparseIntArray) gVar.f5612g;
            int iB = sparseIntArray.get(iN, -1);
            if (iB == -1) {
                iB = 0;
                int i3 = 0;
                while (true) {
                    if (i3 >= sparseIntArray.size()) {
                        iB = -1;
                        break;
                    }
                    int iKeyAt = sparseIntArray.keyAt(i3);
                    if (iKeyAt > iN && sparseIntArray.get(iKeyAt) == 0) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (iB == -1) {
                    iB = ((D0.d) gVar.f5613h).b(context, iN);
                }
                sparseIntArray.put(iN, iB);
            }
            if (iB != 0) {
                D0.a aVar2 = new D0.a(iB, null);
                Log.w("GoogleApiManager", "The service for " + aVar.getClass().getName() + " is not available: " + aVar2.toString());
                o(aVar2, null);
                return;
            }
            a aVar3 = this.f285c;
            m mVar = new m();
            mVar.f299f = dVar;
            mVar.f298d = null;
            mVar.e = null;
            mVar.f295a = false;
            mVar.f296b = aVar;
            mVar.f297c = aVar3;
            if (aVar.l()) {
                G0.o.f(null);
                throw null;
            }
            try {
                aVar.i(mVar);
            } catch (SecurityException e) {
                o(new D0.a(10), e);
            }
        } catch (IllegalStateException e3) {
            o(new D0.a(10), e3);
        }
    }

    public final void n(p pVar) {
        G0.o.b(this.f292k.f278m);
        boolean zC = this.f284b.c();
        LinkedList linkedList = this.f283a;
        if (zC) {
            if (k(pVar)) {
                j();
                return;
            } else {
                linkedList.add(pVar);
                return;
            }
        }
        linkedList.add(pVar);
        D0.a aVar = this.f291j;
        if (aVar == null || aVar.f183b == 0 || aVar.f184c == null) {
            m();
        } else {
            o(aVar, null);
        }
    }

    public final void o(D0.a aVar, RuntimeException runtimeException) {
        G0.o.b(this.f292k.f278m);
        G0.o.b(this.f292k.f278m);
        this.f291j = null;
        ((SparseIntArray) this.f292k.f272g.f5612g).clear();
        d(aVar);
        if ((this.f284b instanceof I0.d) && aVar.f183b != 24) {
            d dVar = this.f292k;
            dVar.f268b = true;
            O0.e eVar = dVar.f278m;
            eVar.sendMessageDelayed(eVar.obtainMessage(19), 300000L);
        }
        if (aVar.f183b == 4) {
            e(d.f264p);
            return;
        }
        if (this.f283a.isEmpty()) {
            this.f291j = aVar;
            return;
        }
        if (runtimeException != null) {
            G0.o.b(this.f292k.f278m);
            f(null, runtimeException, false);
            return;
        }
        if (!this.f292k.f279n) {
            e(d.b(this.f285c, aVar));
            return;
        }
        f(d.b(this.f285c, aVar), null, true);
        if (this.f283a.isEmpty() || l(aVar) || this.f292k.a(aVar, this.f288g)) {
            return;
        }
        if (aVar.f183b == 18) {
            this.f289h = true;
        }
        if (!this.f289h) {
            e(d.b(this.f285c, aVar));
            return;
        }
        d dVar2 = this.f292k;
        a aVar2 = this.f285c;
        O0.e eVar2 = dVar2.f278m;
        eVar2.sendMessageDelayed(Message.obtain(eVar2, 9, aVar2), 5000L);
    }

    public final void p() {
        G0.o.b(this.f292k.f278m);
        Status status = d.f263o;
        e(status);
        this.f286d.F(false, status);
        for (g gVar : (g[]) this.f287f.keySet().toArray(new g[0])) {
            n(new w(new W0.i()));
        }
        d(new D0.a(4));
        E0.a aVar = this.f284b;
        if (aVar.c()) {
            aVar.h(new C.k(1, this));
        }
    }
}
