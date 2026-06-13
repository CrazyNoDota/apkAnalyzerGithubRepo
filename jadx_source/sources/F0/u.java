package F0;

import A2.i;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IInterface;
import android.os.Parcel;
import androidx.lifecycle.k;
import b.C0166c;
import b.ExecutorC0174k;
import java.util.ArrayDeque;
import java.util.ArrayList;
import m.C0537f;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f309c;

    public u() {
        this.f308b = new Object();
    }

    public void a(E0.a aVar, W0.i iVar) {
        IInterface iInterface;
        C.k kVar = (C.k) ((K1.c) this.f309c).f970g;
        kVar.getClass();
        I0.d dVar = (I0.d) aVar;
        synchronized (dVar.f2834f) {
            if (dVar.f2841m == 5) {
                throw new DeadObjectException();
            }
            if (!dVar.c()) {
                throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
            }
            iInterface = dVar.f2838j;
            G0.o.g(iInterface, "Client is connected but service is null");
        }
        I0.a aVar2 = (I0.a) iInterface;
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(aVar2.f481b);
        int i3 = O0.b.f1331a;
        G0.h hVar = (G0.h) kVar.f99g;
        if (hVar == null) {
            parcelObtain.writeInt(0);
        } else {
            parcelObtain.writeInt(1);
            hVar.writeToParcel(parcelObtain, 0);
        }
        try {
            aVar2.f480a.transact(1, parcelObtain, null, 1);
            parcelObtain.recycle();
            iVar.b(null);
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
    }

    public void b(double d3, double d4) {
        boolean z3 = this.f307a;
        double[] dArr = (double[]) this.f308b;
        double d5 = 1.0d;
        if (!z3) {
            d5 = 1.0d / (((dArr[7] * d4) + (dArr[3] * d3)) + dArr[15]);
        }
        double d6 = ((dArr[4] * d4) + (dArr[0] * d3) + dArr[12]) * d5;
        double d7 = ((dArr[5] * d4) + (dArr[1] * d3) + dArr[13]) * d5;
        double[] dArr2 = (double[]) this.f309c;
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
    public void c() {
        ?? r02 = this.f308b;
        androidx.lifecycle.m mVarE = r02.e();
        if (mVarE.f2555c != androidx.lifecycle.f.f2545g) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        mVarE.a(new U.a(0, r02));
        final U.e eVar = (U.e) this.f309c;
        eVar.getClass();
        if (eVar.f1847a) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        mVarE.a(new androidx.lifecycle.j() { // from class: U.b
            @Override // androidx.lifecycle.j
            public final void a(k kVar, androidx.lifecycle.e eVar2) {
                i.e(eVar, "this$0");
            }
        });
        eVar.f1847a = true;
        this.f307a = true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.k, java.lang.Object] */
    public void d(Bundle bundle) {
        if (!this.f307a) {
            c();
        }
        androidx.lifecycle.m mVarE = this.f308b.e();
        if (mVarE.f2555c.compareTo(androidx.lifecycle.f.f2547i) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + mVarE.f2555c).toString());
        }
        U.e eVar = (U.e) this.f309c;
        if (!eVar.f1847a) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        if (eVar.f1848b) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        eVar.f1850d = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        eVar.f1848b = true;
    }

    public void e(W0.n nVar) {
        synchronized (this.f308b) {
            try {
                if (((ArrayDeque) this.f309c) == null) {
                    this.f309c = new ArrayDeque();
                }
                ((ArrayDeque) this.f309c).add(nVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f(W0.h hVar) {
        W0.n nVar;
        synchronized (this.f308b) {
            if (((ArrayDeque) this.f309c) != null && !this.f307a) {
                this.f307a = true;
                while (true) {
                    synchronized (this.f308b) {
                        try {
                            nVar = (W0.n) ((ArrayDeque) this.f309c).poll();
                            if (nVar == null) {
                                this.f307a = false;
                                return;
                            }
                        } finally {
                        }
                    }
                    nVar.a(hVar);
                }
            }
        }
    }

    public u(K1.c cVar, D0.c[] cVarArr, boolean z3) {
        this.f309c = cVar;
        this.f308b = cVarArr;
        boolean z4 = false;
        if (cVarArr != null && z3) {
            z4 = true;
        }
        this.f307a = z4;
    }

    public u(U.f fVar) {
        this.f308b = fVar;
        U.e eVar = new U.e();
        eVar.f1849c = new C0537f();
        this.f309c = eVar;
    }

    public u(ExecutorC0174k executorC0174k, C0166c c0166c) {
        this.f308b = new Object();
        this.f309c = new ArrayList();
    }

    public u(boolean z3, double[] dArr, double[] dArr2) {
        this.f307a = z3;
        this.f308b = dArr;
        this.f309c = dArr2;
    }
}
