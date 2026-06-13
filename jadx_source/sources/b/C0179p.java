package b;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* JADX INFO: renamed from: b.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0179p implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z2.l f2743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z2.l f2744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z2.a f2745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z2.a f2746d;

    public C0179p(z2.l lVar, z2.l lVar2, z2.a aVar, z2.a aVar2) {
        this.f2743a = lVar;
        this.f2744b = lVar2;
        this.f2745c = aVar;
        this.f2746d = aVar2;
    }

    public final void onBackCancelled() {
        this.f2746d.a();
    }

    public final void onBackInvoked() {
        this.f2745c.a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        A2.i.e(backEvent, "backEvent");
        this.f2744b.j(new C0165b(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        A2.i.e(backEvent, "backEvent");
        this.f2743a.j(new C0165b(backEvent));
    }
}
