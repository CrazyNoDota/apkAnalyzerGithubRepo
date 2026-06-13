package p024G0;

import android.os.Bundle;
import com.google.android.gms.common.internal.AbstractC1054a;
import p013D0.C0130a;

/* JADX INFO: renamed from: G0.l */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0220l {

    /* JADX INFO: renamed from: a */
    public Boolean f422a;

    /* JADX INFO: renamed from: b */
    public boolean f423b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC1054a f424c;

    /* JADX INFO: renamed from: d */
    public final int f425d;

    /* JADX INFO: renamed from: e */
    public final Bundle f426e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AbstractC1054a f427f;

    public AbstractC0220l(AbstractC1054a abstractC1054a, int i3, Bundle bundle) {
        this.f427f = abstractC1054a;
        Boolean bool = Boolean.TRUE;
        this.f424c = abstractC1054a;
        this.f422a = bool;
        this.f423b = false;
        this.f425d = i3;
        this.f426e = bundle;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo627a(C0130a c0130a);

    /* JADX INFO: renamed from: b */
    public abstract boolean mo628b();

    /* JADX INFO: renamed from: c */
    public final void m629c() {
        synchronized (this) {
            this.f422a = null;
        }
        synchronized (this.f424c.f2976k) {
            this.f424c.f2976k.remove(this);
        }
    }
}
