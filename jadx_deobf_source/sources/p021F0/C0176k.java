package p021F0;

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
import p008C.C0087k;
import p009C0.C0098d;
import p009C0.RunnableC0097c;
import p013D0.C0130a;
import p013D0.C0132c;
import p013D0.C0133d;
import p017E0.C0156g;
import p017E0.InterfaceC0150a;
import p017E0.InterfaceC0152c;
import p017E0.InterfaceC0153d;
import p024G0.AbstractC0223o;
import p024G0.C0217i;
import p032I0.C0266b;
import p032I0.C0267c;
import p032I0.C0268d;
import p054O0.HandlerC0599e;
import p081W0.C0805i;
import p143o.AbstractC1894d;
import p143o.C1892b;
import p143o.C1893c;
import p183z1.C2186g;

/* JADX INFO: renamed from: F0.k */
/* JADX INFO: loaded from: classes.dex */
public final class C0176k implements InterfaceC0152c, InterfaceC0153d {

    /* JADX INFO: renamed from: b */
    public final InterfaceC0150a f304b;

    /* JADX INFO: renamed from: c */
    public final C0166a f305c;

    /* JADX INFO: renamed from: d */
    public final C2186g f306d;

    /* JADX INFO: renamed from: g */
    public final int f309g;

    /* JADX INFO: renamed from: h */
    public boolean f310h;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0169d f313k;

    /* JADX INFO: renamed from: a */
    public final LinkedList f303a = new LinkedList();

    /* JADX INFO: renamed from: e */
    public final HashSet f307e = new HashSet();

    /* JADX INFO: renamed from: f */
    public final HashMap f308f = new HashMap();

    /* JADX INFO: renamed from: i */
    public final ArrayList f311i = new ArrayList();

    /* JADX INFO: renamed from: j */
    public C0130a f312j = null;

    public C0176k(C0169d c0169d, C0267c c0267c) {
        this.f313k = c0169d;
        Looper looper = c0169d.f298m.getLooper();
        c0267c.getClass();
        C0098d c0098d = new C0098d(1, false);
        Set setEmptySet = Collections.emptySet();
        if (((C1893c) c0098d.f125h) == null) {
            c0098d.f125h = new C1893c(0);
        }
        ((C1893c) c0098d.f125h).addAll(setEmptySet);
        Context context = c0267c.f515a;
        c0098d.f126i = context.getClass().getName();
        c0098d.f124g = context.getPackageName();
        C0098d c0098d2 = new C0098d((C1893c) c0098d.f125h, (String) c0098d.f124g, (String) c0098d.f126i);
        C0266b c0266b = (C0266b) c0267c.f517c.f5876g;
        AbstractC0223o.m636f(c0266b);
        C0217i c0217i = c0267c.f518d;
        Context context2 = c0267c.f515a;
        c0266b.getClass();
        C0268d c0268d = new C0268d(context2, looper, c0098d2, c0217i, this, this);
        String str = c0267c.f516b;
        if (str != null) {
            c0268d.f2983r = str;
        }
        this.f304b = c0268d;
        this.f305c = c0267c.f519e;
        this.f306d = new C2186g(7);
        this.f309g = c0267c.f520f;
    }

    @Override // p017E0.InterfaceC0152c
    /* JADX INFO: renamed from: a */
    public final void mo515a(int i3) {
        Looper looperMyLooper = Looper.myLooper();
        C0169d c0169d = this.f313k;
        if (looperMyLooper == c0169d.f298m.getLooper()) {
            m553i(i3);
        } else {
            c0169d.f298m.post(new RunnableC0175j(this, i3));
        }
    }

    @Override // p017E0.InterfaceC0152c
    /* JADX INFO: renamed from: b */
    public final void mo516b() {
        Looper looperMyLooper = Looper.myLooper();
        C0169d c0169d = this.f313k;
        if (looperMyLooper == c0169d.f298m.getLooper()) {
            m552h();
        } else {
            c0169d.f298m.post(new RunnableC0097c(1, this));
        }
    }

    @Override // p017E0.InterfaceC0153d
    /* JADX INFO: renamed from: c */
    public final void mo517c(C0130a c0130a) {
        m559o(c0130a, null);
    }

    /* JADX INFO: renamed from: d */
    public final void m548d(C0130a c0130a) {
        HashSet hashSet = this.f307e;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
        } else {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (AbstractC0223o.m638h(c0130a, C0130a.f194e)) {
                this.f304b.mo505d();
            }
            throw null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m549e(Status status) {
        AbstractC0223o.m632b(this.f313k.f298m);
        m550f(status, null, false);
    }

    /* JADX INFO: renamed from: f */
    public final void m550f(Status status, RuntimeException runtimeException, boolean z3) {
        AbstractC0223o.m632b(this.f313k.f298m);
        if ((status == null) == (runtimeException == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f303a.iterator();
        while (it.hasNext()) {
            AbstractC0181p abstractC0181p = (AbstractC0181p) it.next();
            if (!z3 || abstractC0181p.f324a == 2) {
                if (status != null) {
                    abstractC0181p.mo567c(status);
                } else {
                    abstractC0181p.mo568d(runtimeException);
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m551g() {
        LinkedList linkedList = this.f303a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            AbstractC0181p abstractC0181p = (AbstractC0181p) arrayList.get(i3);
            if (!this.f304b.mo504c()) {
                return;
            }
            if (m555k(abstractC0181p)) {
                linkedList.remove(abstractC0181p);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m552h() {
        C0169d c0169d = this.f313k;
        AbstractC0223o.m632b(c0169d.f298m);
        this.f312j = null;
        m548d(C0130a.f194e);
        if (this.f310h) {
            HandlerC0599e handlerC0599e = c0169d.f298m;
            C0166a c0166a = this.f305c;
            handlerC0599e.removeMessages(11, c0166a);
            c0169d.f298m.removeMessages(9, c0166a);
            this.f310h = false;
        }
        Iterator it = this.f308f.values().iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        m551g();
        m554j();
    }

    /* JADX INFO: renamed from: i */
    public final void m553i(int i3) {
        C0169d c0169d = this.f313k;
        AbstractC0223o.m632b(c0169d.f298m);
        this.f312j = null;
        this.f310h = true;
        String strMo507f = this.f304b.mo507f();
        C2186g c2186g = this.f306d;
        c2186g.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i3 == 1) {
            sb.append(" due to service disconnection.");
        } else if (i3 == 3) {
            sb.append(" due to dead object exception.");
        }
        if (strMo507f != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(strMo507f);
        }
        c2186g.m4039F(true, new Status(20, sb.toString(), null, null));
        HandlerC0599e handlerC0599e = c0169d.f298m;
        C0166a c0166a = this.f305c;
        handlerC0599e.sendMessageDelayed(Message.obtain(handlerC0599e, 9, c0166a), 5000L);
        HandlerC0599e handlerC0599e2 = c0169d.f298m;
        handlerC0599e2.sendMessageDelayed(Message.obtain(handlerC0599e2, 11, c0166a), 120000L);
        ((SparseIntArray) c0169d.f292g.f5876g).clear();
        Iterator it = this.f308f.values().iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m554j() {
        C0169d c0169d = this.f313k;
        HandlerC0599e handlerC0599e = c0169d.f298m;
        C0166a c0166a = this.f305c;
        handlerC0599e.removeMessages(12, c0166a);
        HandlerC0599e handlerC0599e2 = c0169d.f298m;
        handlerC0599e2.sendMessageDelayed(handlerC0599e2.obtainMessage(12, c0166a), c0169d.f286a);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m555k(AbstractC0181p abstractC0181p) {
        C0132c c0132c;
        if (abstractC0181p == null) {
            InterfaceC0150a interfaceC0150a = this.f304b;
            abstractC0181p.mo570f(this.f306d, interfaceC0150a.mo513l());
            try {
                abstractC0181p.mo569e(this);
            } catch (DeadObjectException unused) {
                mo515a(1);
                interfaceC0150a.mo512k("DeadObjectException thrown while running ApiCallRunner.");
            }
            return true;
        }
        C0132c[] c0132cArrMo566b = abstractC0181p.mo566b(this);
        if (c0132cArrMo566b == null || c0132cArrMo566b.length == 0) {
            c0132c = null;
        } else {
            C0132c[] c0132cArrMo503b = this.f304b.mo503b();
            if (c0132cArrMo503b == null) {
                c0132cArrMo503b = new C0132c[0];
            }
            int length = c0132cArrMo503b.length;
            C1892b c1892b = new C1892b();
            if (length == 0) {
                c1892b.f5305f = AbstractC1894d.f5277a;
                c1892b.f5306g = AbstractC1894d.f5278b;
            } else {
                c1892b.m3777a(length);
            }
            c1892b.f5307h = 0;
            for (C0132c c0132c2 : c0132cArrMo503b) {
                c1892b.put(c0132c2.f202a, Long.valueOf(c0132c2.m480a()));
            }
            int length2 = c0132cArrMo566b.length;
            for (int i3 = 0; i3 < length2; i3++) {
                c0132c = c0132cArrMo566b[i3];
                Long l3 = (Long) c1892b.getOrDefault(c0132c.f202a, null);
                if (l3 == null || l3.longValue() < c0132c.m480a()) {
                    break;
                }
            }
            c0132c = null;
        }
        if (c0132c == null) {
            InterfaceC0150a interfaceC0150a2 = this.f304b;
            abstractC0181p.mo570f(this.f306d, interfaceC0150a2.mo513l());
            try {
                abstractC0181p.mo569e(this);
            } catch (DeadObjectException unused2) {
                mo515a(1);
                interfaceC0150a2.mo512k("DeadObjectException thrown while running ApiCallRunner.");
            }
            return true;
        }
        Log.w("GoogleApiManager", this.f304b.getClass().getName() + " could not execute call because it requires feature (" + c0132c.f202a + ", " + c0132c.m480a() + ").");
        if (!this.f313k.f299n || !abstractC0181p.mo565a(this)) {
            abstractC0181p.mo568d(new C0156g(c0132c));
            return true;
        }
        C0177l c0177l = new C0177l(this.f305c, c0132c);
        int iIndexOf = this.f311i.indexOf(c0177l);
        if (iIndexOf >= 0) {
            C0177l c0177l2 = (C0177l) this.f311i.get(iIndexOf);
            this.f313k.f298m.removeMessages(15, c0177l2);
            HandlerC0599e handlerC0599e = this.f313k.f298m;
            handlerC0599e.sendMessageDelayed(Message.obtain(handlerC0599e, 15, c0177l2), 5000L);
        } else {
            this.f311i.add(c0177l);
            HandlerC0599e handlerC0599e2 = this.f313k.f298m;
            handlerC0599e2.sendMessageDelayed(Message.obtain(handlerC0599e2, 15, c0177l), 5000L);
            HandlerC0599e handlerC0599e3 = this.f313k.f298m;
            handlerC0599e3.sendMessageDelayed(Message.obtain(handlerC0599e3, 16, c0177l), 120000L);
            C0130a c0130a = new C0130a(2, null);
            if (!m556l(c0130a)) {
                this.f313k.m545a(c0130a, this.f309g);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m556l(C0130a c0130a) {
        synchronized (C0169d.f284q) {
            this.f313k.getClass();
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final void m557m() {
        C0169d c0169d = this.f313k;
        AbstractC0223o.m632b(c0169d.f298m);
        InterfaceC0150a interfaceC0150a = this.f304b;
        if (interfaceC0150a.mo504c() || interfaceC0150a.mo502a()) {
            return;
        }
        try {
            C2186g c2186g = c0169d.f292g;
            Context context = c0169d.f290e;
            c2186g.getClass();
            AbstractC0223o.m636f(context);
            int iMo514n = interfaceC0150a.mo514n();
            SparseIntArray sparseIntArray = (SparseIntArray) c2186g.f5876g;
            int iM487b = sparseIntArray.get(iMo514n, -1);
            if (iM487b == -1) {
                iM487b = 0;
                int i3 = 0;
                while (true) {
                    if (i3 >= sparseIntArray.size()) {
                        iM487b = -1;
                        break;
                    }
                    int iKeyAt = sparseIntArray.keyAt(i3);
                    if (iKeyAt > iMo514n && sparseIntArray.get(iKeyAt) == 0) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (iM487b == -1) {
                    iM487b = ((C0133d) c2186g.f5877h).m487b(context, iMo514n);
                }
                sparseIntArray.put(iMo514n, iM487b);
            }
            if (iM487b != 0) {
                C0130a c0130a = new C0130a(iM487b, null);
                Log.w("GoogleApiManager", "The service for " + interfaceC0150a.getClass().getName() + " is not available: " + c0130a.toString());
                m559o(c0130a, null);
                return;
            }
            C0166a c0166a = this.f305c;
            C0178m c0178m = new C0178m();
            c0178m.f321f = c0169d;
            c0178m.f319d = null;
            c0178m.f320e = null;
            c0178m.f316a = false;
            c0178m.f317b = interfaceC0150a;
            c0178m.f318c = c0166a;
            if (interfaceC0150a.mo513l()) {
                AbstractC0223o.m636f(null);
                throw null;
            }
            try {
                interfaceC0150a.mo510i(c0178m);
            } catch (SecurityException e) {
                m559o(new C0130a(10), e);
            }
        } catch (IllegalStateException e3) {
            m559o(new C0130a(10), e3);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m558n(AbstractC0181p abstractC0181p) {
        AbstractC0223o.m632b(this.f313k.f298m);
        boolean zMo504c = this.f304b.mo504c();
        LinkedList linkedList = this.f303a;
        if (zMo504c) {
            if (m555k(abstractC0181p)) {
                m554j();
                return;
            } else {
                linkedList.add(abstractC0181p);
                return;
            }
        }
        linkedList.add(abstractC0181p);
        C0130a c0130a = this.f312j;
        if (c0130a == null || c0130a.f196b == 0 || c0130a.f197c == null) {
            m557m();
        } else {
            m559o(c0130a, null);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m559o(C0130a c0130a, RuntimeException runtimeException) {
        AbstractC0223o.m632b(this.f313k.f298m);
        AbstractC0223o.m632b(this.f313k.f298m);
        this.f312j = null;
        ((SparseIntArray) this.f313k.f292g.f5876g).clear();
        m548d(c0130a);
        if ((this.f304b instanceof C0268d) && c0130a.f196b != 24) {
            C0169d c0169d = this.f313k;
            c0169d.f287b = true;
            HandlerC0599e handlerC0599e = c0169d.f298m;
            handlerC0599e.sendMessageDelayed(handlerC0599e.obtainMessage(19), 300000L);
        }
        if (c0130a.f196b == 4) {
            m549e(C0169d.f283p);
            return;
        }
        if (this.f303a.isEmpty()) {
            this.f312j = c0130a;
            return;
        }
        if (runtimeException != null) {
            AbstractC0223o.m632b(this.f313k.f298m);
            m550f(null, runtimeException, false);
            return;
        }
        if (!this.f313k.f299n) {
            m549e(C0169d.m543b(this.f305c, c0130a));
            return;
        }
        m550f(C0169d.m543b(this.f305c, c0130a), null, true);
        if (this.f303a.isEmpty() || m556l(c0130a) || this.f313k.m545a(c0130a, this.f309g)) {
            return;
        }
        if (c0130a.f196b == 18) {
            this.f310h = true;
        }
        if (!this.f310h) {
            m549e(C0169d.m543b(this.f305c, c0130a));
            return;
        }
        C0169d c0169d2 = this.f313k;
        C0166a c0166a = this.f305c;
        HandlerC0599e handlerC0599e2 = c0169d2.f298m;
        handlerC0599e2.sendMessageDelayed(Message.obtain(handlerC0599e2, 9, c0166a), 5000L);
    }

    /* JADX INFO: renamed from: p */
    public final void m560p() {
        AbstractC0223o.m632b(this.f313k.f298m);
        Status status = C0169d.f282o;
        m549e(status);
        this.f306d.m4039F(false, status);
        for (AbstractC0172g abstractC0172g : (AbstractC0172g[]) this.f308f.keySet().toArray(new AbstractC0172g[0])) {
            m558n(new C0188w(new C0805i()));
        }
        m548d(new C0130a(4));
        InterfaceC0150a interfaceC0150a = this.f304b;
        if (interfaceC0150a.mo504c()) {
            interfaceC0150a.mo509h(new C0087k(1, this));
        }
    }
}
