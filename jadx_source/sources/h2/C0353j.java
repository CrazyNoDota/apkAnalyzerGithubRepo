package h2;

import android.content.Intent;

/* JADX INFO: renamed from: h2.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0353j implements InterfaceC0354k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Intent f3543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugins.firebase.messaging.a f3545c;

    public C0353j(io.flutter.plugins.firebase.messaging.a aVar, Intent intent, int i3) {
        this.f3545c = aVar;
        this.f3543a = intent;
        this.f3544b = i3;
    }

    @Override // h2.InterfaceC0354k
    public final void a() {
        this.f3545c.stopSelf(this.f3544b);
    }

    @Override // h2.InterfaceC0354k
    public final Intent getIntent() {
        return this.f3543a;
    }
}
