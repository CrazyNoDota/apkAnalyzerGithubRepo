package p021F0;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IInterface;
import android.os.Parcel;
import androidx.lifecycle.C0976m;
import androidx.lifecycle.EnumC0968e;
import androidx.lifecycle.EnumC0969f;
import androidx.lifecycle.InterfaceC0973j;
import androidx.lifecycle.InterfaceC0974k;
import java.util.ArrayDeque;
import java.util.ArrayList;
import p003A2.AbstractC0011i;
import p008C.C0087k;
import p013D0.C0132c;
import p017E0.InterfaceC0150a;
import p024G0.AbstractC0223o;
import p024G0.C0216h;
import p032I0.C0265a;
import p032I0.C0268d;
import p040K1.C0448c;
import p054O0.AbstractC0596b;
import p075U.C0777a;
import p075U.C0781e;
import p075U.InterfaceC0782f;
import p081W0.AbstractC0804h;
import p081W0.C0805i;
import p081W0.InterfaceC0810n;
import p095b.C0992c;
import p095b.ExecutorC1000k;
import p135m.C1782f;

/* JADX INFO: renamed from: F0.u */
/* JADX INFO: loaded from: classes.dex */
public final class C0186u {

    /* JADX INFO: renamed from: a */
    public boolean f329a;

    /* JADX INFO: renamed from: b */
    public final Object f330b;

    /* JADX INFO: renamed from: c */
    public Object f331c;

    public C0186u() {
        this.f330b = new Object();
    }

    /* JADX INFO: renamed from: a */
    public void m571a(InterfaceC0150a interfaceC0150a, C0805i c0805i) {
        IInterface iInterface;
        C0087k c0087k = (C0087k) ((C0448c) this.f331c).f1015g;
        c0087k.getClass();
        C0268d c0268d = (C0268d) interfaceC0150a;
        synchronized (c0268d.f2971f) {
            if (c0268d.f2978m == 5) {
                throw new DeadObjectException();
            }
            if (!c0268d.mo504c()) {
                throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
            }
            iInterface = c0268d.f2975j;
            AbstractC0223o.m637g(iInterface, "Client is connected but service is null");
        }
        C0265a c0265a = (C0265a) iInterface;
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(c0265a.f513b);
        int i3 = AbstractC0596b.f1385a;
        C0216h c0216h = (C0216h) c0087k.f107g;
        if (c0216h == null) {
            parcelObtain.writeInt(0);
        } else {
            parcelObtain.writeInt(1);
            c0216h.writeToParcel(parcelObtain, 0);
        }
        try {
            c0265a.f512a.transact(1, parcelObtain, null, 1);
            parcelObtain.recycle();
            c0805i.m1495b(null);
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m572b(double d3, double d4) {
        boolean z3 = this.f329a;
        double[] dArr = (double[]) this.f330b;
        double d5 = 1.0d;
        if (!z3) {
            d5 = 1.0d / (((dArr[7] * d4) + (dArr[3] * d3)) + dArr[15]);
        }
        double d6 = ((dArr[4] * d4) + (dArr[0] * d3) + dArr[12]) * d5;
        double d7 = ((dArr[5] * d4) + (dArr[1] * d3) + dArr[13]) * d5;
        double[] dArr2 = (double[]) this.f331c;
        if (d6 < dArr2[0]) {
            dArr2[0] = d6;
        } else if (d6 > dArr2[1]) {
            dArr2[1] = d6;
        }
        if (d7 < dArr2[2]) {
            dArr2[2] = d7;
        } else if (d7 > dArr2[3]) {
            dArr2[3] = d7;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.lifecycle.k, java.lang.Object] */
    /* JADX INFO: renamed from: c */
    public void m573c() {
        ?? r02 = this.f330b;
        C0976m c0976mMo1122e = r02.mo1122e();
        if (c0976mMo1122e.f2680c != EnumC0969f.f2670g) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        c0976mMo1122e.mo2117a(new C0777a(0, r02));
        final C0781e c0781e = (C0781e) this.f331c;
        c0781e.getClass();
        if (c0781e.f1933a) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        c0976mMo1122e.mo2117a(new InterfaceC0973j() { // from class: U.b
            @Override // androidx.lifecycle.InterfaceC0973j
            /* JADX INFO: renamed from: a */
            public final void mo1460a(InterfaceC0974k interfaceC0974k, EnumC0968e enumC0968e) {
                AbstractC0011i.m26e(c0781e, "this$0");
            }
        });
        c0781e.f1933a = true;
        this.f329a = true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.k, java.lang.Object] */
    /* JADX INFO: renamed from: d */
    public void m574d(Bundle bundle) {
        if (!this.f329a) {
            m573c();
        }
        C0976m c0976mMo1122e = this.f330b.mo1122e();
        if (c0976mMo1122e.f2680c.compareTo(EnumC0969f.f2672i) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + c0976mMo1122e.f2680c).toString());
        }
        C0781e c0781e = (C0781e) this.f331c;
        if (!c0781e.f1933a) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        if (c0781e.f1934b) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        c0781e.f1936d = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        c0781e.f1934b = true;
    }

    /* JADX INFO: renamed from: e */
    public void m575e(InterfaceC0810n interfaceC0810n) {
        synchronized (this.f330b) {
            try {
                if (((ArrayDeque) this.f331c) == null) {
                    this.f331c = new ArrayDeque();
                }
                ((ArrayDeque) this.f331c).add(interfaceC0810n);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public void m576f(AbstractC0804h abstractC0804h) {
        InterfaceC0810n interfaceC0810n;
        synchronized (this.f330b) {
            if (((ArrayDeque) this.f331c) != null && !this.f329a) {
                this.f329a = true;
                while (true) {
                    synchronized (this.f330b) {
                        try {
                            interfaceC0810n = (InterfaceC0810n) ((ArrayDeque) this.f331c).poll();
                            if (interfaceC0810n == null) {
                                this.f329a = false;
                                return;
                            }
                        } finally {
                        }
                    }
                    interfaceC0810n.mo1498a(abstractC0804h);
                }
            }
        }
    }

    public C0186u(C0448c c0448c, C0132c[] c0132cArr, boolean z3) {
        this.f331c = c0448c;
        this.f330b = c0132cArr;
        boolean z4 = false;
        if (c0132cArr != null && z3) {
            z4 = true;
        }
        this.f329a = z4;
    }

    public C0186u(InterfaceC0782f interfaceC0782f) {
        this.f330b = interfaceC0782f;
        C0781e c0781e = new C0781e();
        c0781e.f1935c = new C1782f();
        this.f331c = c0781e;
    }

    public C0186u(ExecutorC1000k executorC1000k, C0992c c0992c) {
        this.f330b = new Object();
        this.f331c = new ArrayList();
    }

    public C0186u(boolean z3, double[] dArr, double[] dArr2) {
        this.f329a = z3;
        this.f330b = dArr;
        this.f331c = dArr2;
    }
}
