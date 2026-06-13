package p119h2;

import android.content.Intent;
import io.flutter.plugins.firebase.messaging.AbstractServiceC1505a;

/* JADX INFO: renamed from: h2.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1402j implements InterfaceC1403k {

    /* JADX INFO: renamed from: a */
    public final Intent f3699a;

    /* JADX INFO: renamed from: b */
    public final int f3700b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractServiceC1505a f3701c;

    public C1402j(AbstractServiceC1505a abstractServiceC1505a, Intent intent, int i3) {
        this.f3701c = abstractServiceC1505a;
        this.f3699a = intent;
        this.f3700b = i3;
    }

    @Override // p119h2.InterfaceC1403k
    /* JADX INFO: renamed from: a */
    public final void mo3060a() {
        this.f3701c.stopSelf(this.f3700b);
    }

    @Override // p119h2.InterfaceC1403k
    public final Intent getIntent() {
        return this.f3699a;
    }
}
