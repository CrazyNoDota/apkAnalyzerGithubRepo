package F0;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public final class w extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W0.i f313b;

    public w(W0.i iVar) {
        super(4);
        this.f313b = iVar;
    }

    @Override // F0.p
    public final boolean a(k kVar) {
        if (kVar.f287f.get(null) == null) {
            return false;
        }
        throw new ClassCastException();
    }

    @Override // F0.p
    public final D0.c[] b(k kVar) {
        if (kVar.f287f.get(null) == null) {
            return null;
        }
        throw new ClassCastException();
    }

    @Override // F0.p
    public final void c(Status status) {
        this.f313b.c(new C0.o(status));
    }

    @Override // F0.p
    public final void d(RuntimeException runtimeException) {
        this.f313b.c(runtimeException);
    }

    @Override // F0.p
    public final void e(k kVar) throws DeadObjectException {
        try {
            h(kVar);
        } catch (DeadObjectException e) {
            c(p.g(e));
            throw e;
        } catch (RemoteException e3) {
            c(p.g(e3));
        } catch (RuntimeException e4) {
            this.f313b.c(e4);
        }
    }

    public final void h(k kVar) {
        if (kVar.f287f.remove(null) != null) {
            throw new ClassCastException();
        }
        this.f313b.d(Boolean.FALSE);
    }

    @Override // F0.p
    public final /* bridge */ /* synthetic */ void f(z1.g gVar, boolean z3) {
    }
}
