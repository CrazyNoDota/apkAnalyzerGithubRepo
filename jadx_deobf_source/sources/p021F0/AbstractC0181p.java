package p021F0;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import p013D0.C0132c;
import p183z1.C2186g;

/* JADX INFO: renamed from: F0.p */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0181p {

    /* JADX INFO: renamed from: a */
    public final int f324a;

    public AbstractC0181p(int i3) {
        this.f324a = i3;
    }

    /* JADX INFO: renamed from: g */
    public static Status m564g(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage(), null, null);
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo565a(C0176k c0176k);

    /* JADX INFO: renamed from: b */
    public abstract C0132c[] mo566b(C0176k c0176k);

    /* JADX INFO: renamed from: c */
    public abstract void mo567c(Status status);

    /* JADX INFO: renamed from: d */
    public abstract void mo568d(RuntimeException runtimeException);

    /* JADX INFO: renamed from: e */
    public abstract void mo569e(C0176k c0176k);

    /* JADX INFO: renamed from: f */
    public abstract void mo570f(C2186g c2186g, boolean z3);
}
