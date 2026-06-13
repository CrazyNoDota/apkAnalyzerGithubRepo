package F0;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class v extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final W0.i f311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D0.g f312d;

    public v(u uVar, W0.i iVar, D0.g gVar) {
        super(2);
        this.f311c = iVar;
        this.f310b = uVar;
        this.f312d = gVar;
        if (uVar.f307a) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // F0.p
    public final boolean a(k kVar) {
        return this.f310b.f307a;
    }

    @Override // F0.p
    public final D0.c[] b(k kVar) {
        return (D0.c[]) this.f310b.f308b;
    }

    @Override // F0.p
    public final void c(Status status) {
        this.f312d.getClass();
        this.f311c.c(status.f2827c != null ? new E0.f(status) : new C0.o(status));
    }

    @Override // F0.p
    public final void d(RuntimeException runtimeException) {
        this.f311c.c(runtimeException);
    }

    @Override // F0.p
    public final void e(k kVar) throws DeadObjectException {
        W0.i iVar = this.f311c;
        try {
            this.f310b.a(kVar.f284b, iVar);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e3) {
            c(p.g(e3));
        } catch (RuntimeException e4) {
            iVar.c(e4);
        }
    }

    @Override // F0.p
    public final void f(z1.g gVar, boolean z3) {
        Boolean boolValueOf = Boolean.valueOf(z3);
        Map map = (Map) gVar.f5613h;
        W0.i iVar = this.f311c;
        map.put(iVar, boolValueOf);
        iVar.f1900a.g(new z1.g(gVar, iVar, 6, false));
    }
}
