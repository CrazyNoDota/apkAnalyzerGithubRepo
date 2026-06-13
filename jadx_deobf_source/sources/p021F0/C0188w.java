package p021F0;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import p009C0.C0109o;
import p013D0.C0132c;
import p081W0.C0805i;
import p183z1.C2186g;

/* JADX INFO: renamed from: F0.w */
/* JADX INFO: loaded from: classes.dex */
public final class C0188w extends AbstractC0181p {

    /* JADX INFO: renamed from: b */
    public final C0805i f335b;

    public C0188w(C0805i c0805i) {
        super(4);
        this.f335b = c0805i;
    }

    @Override // p021F0.AbstractC0181p
    /* JADX INFO: renamed from: a */
    public final boolean mo565a(C0176k c0176k) {
        if (c0176k.f308f.get(null) == null) {
            return false;
        }
        throw new ClassCastException();
    }

    @Override // p021F0.AbstractC0181p
    /* JADX INFO: renamed from: b */
    public final C0132c[] mo566b(C0176k c0176k) {
        if (c0176k.f308f.get(null) == null) {
            return null;
        }
        throw new ClassCastException();
    }

    @Override // p021F0.AbstractC0181p
    /* JADX INFO: renamed from: c */
    public final void mo567c(Status status) {
        this.f335b.m1496c(new C0109o(status));
    }

    @Override // p021F0.AbstractC0181p
    /* JADX INFO: renamed from: d */
    public final void mo568d(RuntimeException runtimeException) {
        this.f335b.m1496c(runtimeException);
    }

    @Override // p021F0.AbstractC0181p
    /* JADX INFO: renamed from: e */
    public final void mo569e(C0176k c0176k) throws DeadObjectException {
        try {
            m577h(c0176k);
        } catch (DeadObjectException e) {
            mo567c(AbstractC0181p.m564g(e));
            throw e;
        } catch (RemoteException e3) {
            mo567c(AbstractC0181p.m564g(e3));
        } catch (RuntimeException e4) {
            this.f335b.m1496c(e4);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m577h(C0176k c0176k) {
        if (c0176k.f308f.remove(null) != null) {
            throw new ClassCastException();
        }
        this.f335b.m1497d(Boolean.FALSE);
    }

    @Override // p021F0.AbstractC0181p
    /* JADX INFO: renamed from: f */
    public final /* bridge */ /* synthetic */ void mo570f(C2186g c2186g, boolean z3) {
    }
}
