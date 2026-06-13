package J2;

import A2.i;
import I2.AbstractC0062s;
import I2.C;
import I2.C0063t;
import I2.InterfaceC0069z;
import I2.Q;
import N2.o;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import k.d0;
import r2.InterfaceC0675i;

/* JADX INFO: loaded from: classes.dex */
public final class c extends AbstractC0062s implements InterfaceC0069z {
    private volatile c _immediate;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Handler f949h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f950i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f951j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c f952k;

    public c(Handler handler, String str, boolean z3) {
        this.f949h = handler;
        this.f950i = str;
        this.f951j = z3;
        this._immediate = z3 ? this : null;
        c cVar = this._immediate;
        if (cVar == null) {
            cVar = new c(handler, str, true);
            this._immediate = cVar;
        }
        this.f952k = cVar;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof c) && ((c) obj).f949h == this.f949h;
    }

    @Override // I2.AbstractC0062s
    public final void g(InterfaceC0675i interfaceC0675i, Runnable runnable) {
        if (this.f949h.post(runnable)) {
            return;
        }
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        Q q3 = (Q) interfaceC0675i.n(C0063t.f725g);
        if (q3 != null) {
            q3.a(cancellationException);
        }
        C.f657b.g(interfaceC0675i, runnable);
    }

    @Override // I2.AbstractC0062s
    public final boolean h() {
        return (this.f951j && i.a(Looper.myLooper(), this.f949h.getLooper())) ? false : true;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f949h);
    }

    @Override // I2.AbstractC0062s
    public final String toString() {
        c cVar;
        String str;
        P2.d dVar = C.f656a;
        c cVar2 = o.f1266a;
        if (this == cVar2) {
            str = "Dispatchers.Main";
        } else {
            try {
                cVar = cVar2.f952k;
            } catch (UnsupportedOperationException unused) {
                cVar = null;
            }
            str = this == cVar ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.f950i;
        if (string == null) {
            string = this.f949h.toString();
        }
        return this.f951j ? d0.a(string, ".immediate") : string;
    }

    public c(Handler handler) {
        this(handler, null, false);
    }
}
