package p021F0;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Map;
import p009C0.C0109o;
import p013D0.C0132c;
import p013D0.C0136g;
import p017E0.C0155f;
import p081W0.C0805i;
import p183z1.C2186g;

/* JADX INFO: renamed from: F0.v */
/* JADX INFO: loaded from: classes.dex */
public final class C0187v extends AbstractC0181p {

    /* JADX INFO: renamed from: b */
    public final C0186u f332b;

    /* JADX INFO: renamed from: c */
    public final C0805i f333c;

    /* JADX INFO: renamed from: d */
    public final C0136g f334d;

    public C0187v(C0186u c0186u, C0805i c0805i, C0136g c0136g) {
        super(2);
        this.f333c = c0805i;
        this.f332b = c0186u;
        this.f334d = c0136g;
        if (c0186u.f329a) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // p021F0.AbstractC0181p
    /* JADX INFO: renamed from: a */
    public final boolean mo565a(C0176k c0176k) {
        return this.f332b.f329a;
    }

    @Override // p021F0.AbstractC0181p
    /* JADX INFO: renamed from: b */
    public final C0132c[] mo566b(C0176k c0176k) {
        return (C0132c[]) this.f332b.f330b;
    }

    @Override // p021F0.AbstractC0181p
    /* JADX INFO: renamed from: c */
    public final void mo567c(Status status) {
        this.f334d.getClass();
        this.f333c.m1496c(status.f2963c != null ? new C0155f(status) : new C0109o(status));
    }

    @Override // p021F0.AbstractC0181p
    /* JADX INFO: renamed from: d */
    public final void mo568d(RuntimeException runtimeException) {
        this.f333c.m1496c(runtimeException);
    }

    @Override // p021F0.AbstractC0181p
    /* JADX INFO: renamed from: e */
    public final void mo569e(C0176k c0176k) throws DeadObjectException {
        C0805i c0805i = this.f333c;
        try {
            this.f332b.m571a(c0176k.f304b, c0805i);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e3) {
            mo567c(AbstractC0181p.m564g(e3));
        } catch (RuntimeException e4) {
            c0805i.m1496c(e4);
        }
    }

    @Override // p021F0.AbstractC0181p
    /* JADX INFO: renamed from: f */
    public final void mo570f(C2186g c2186g, boolean z3) {
        Boolean boolValueOf = Boolean.valueOf(z3);
        Map map = (Map) c2186g.f5877h;
        C0805i c0805i = this.f333c;
        map.put(c0805i, boolValueOf);
        c0805i.f1990a.m1500g(new C2186g(c2186g, c0805i, 6, false));
    }
}
