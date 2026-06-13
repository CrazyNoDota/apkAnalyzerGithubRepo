package G0;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.common.internal.a f395c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f396d;
    public final Bundle e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.common.internal.a f397f;

    public l(com.google.android.gms.common.internal.a aVar, int i3, Bundle bundle) {
        this.f397f = aVar;
        Boolean bool = Boolean.TRUE;
        this.f395c = aVar;
        this.f393a = bool;
        this.f394b = false;
        this.f396d = i3;
        this.e = bundle;
    }

    public abstract void a(D0.a aVar);

    public abstract boolean b();

    public final void c() {
        synchronized (this) {
            this.f393a = null;
        }
        synchronized (this.f395c.f2839k) {
            this.f395c.f2839k.remove(this);
        }
    }
}
