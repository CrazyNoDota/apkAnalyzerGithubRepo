package p038J2;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import p003A2.AbstractC0011i;
import p034I2.AbstractC0316C;
import p034I2.AbstractC0370s;
import p034I2.C0371t;
import p034I2.InterfaceC0330Q;
import p034I2.InterfaceC0377z;
import p052N2.AbstractC0567o;
import p059P2.C0609d;
import p128k.AbstractC1664d0;
import p157r2.InterfaceC2047i;

/* JADX INFO: renamed from: J2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0440c extends AbstractC0370s implements InterfaceC0377z {
    private volatile C0440c _immediate;

    /* JADX INFO: renamed from: h */
    public final Handler f993h;

    /* JADX INFO: renamed from: i */
    public final String f994i;

    /* JADX INFO: renamed from: j */
    public final boolean f995j;

    /* JADX INFO: renamed from: k */
    public final C0440c f996k;

    public C0440c(Handler handler, String str, boolean z3) {
        this.f993h = handler;
        this.f994i = str;
        this.f995j = z3;
        this._immediate = z3 ? this : null;
        C0440c c0440c = this._immediate;
        if (c0440c == null) {
            c0440c = new C0440c(handler, str, true);
            this._immediate = c0440c;
        }
        this.f996k = c0440c;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C0440c) && ((C0440c) obj).f993h == this.f993h;
    }

    @Override // p034I2.AbstractC0370s
    /* JADX INFO: renamed from: g */
    public final void mo781g(InterfaceC2047i interfaceC2047i, Runnable runnable) {
        if (this.f993h.post(runnable)) {
            return;
        }
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        InterfaceC0330Q interfaceC0330Q = (InterfaceC0330Q) interfaceC2047i.mo832n(C0371t.f767g);
        if (interfaceC0330Q != null) {
            interfaceC0330Q.mo790a(cancellationException);
        }
        AbstractC0316C.f697b.mo781g(interfaceC2047i, runnable);
    }

    @Override // p034I2.AbstractC0370s
    /* JADX INFO: renamed from: h */
    public final boolean mo868h() {
        return (this.f995j && AbstractC0011i.m22a(Looper.myLooper(), this.f993h.getLooper())) ? false : true;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f993h);
    }

    @Override // p034I2.AbstractC0370s
    public final String toString() {
        C0440c c0440c;
        String str;
        C0609d c0609d = AbstractC0316C.f696a;
        C0440c c0440c2 = AbstractC0567o.f1318a;
        if (this == c0440c2) {
            str = "Dispatchers.Main";
        } else {
            try {
                c0440c = c0440c2.f996k;
            } catch (UnsupportedOperationException unused) {
                c0440c = null;
            }
            str = this == c0440c ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.f994i;
        if (string == null) {
            string = this.f993h.toString();
        }
        return this.f995j ? AbstractC1664d0.m3551a(string, ".immediate") : string;
    }

    public C0440c(Handler handler) {
        this(handler, null, false);
    }
}
