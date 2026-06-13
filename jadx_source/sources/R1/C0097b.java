package R1;

import android.window.OnBackInvokedCallback;

/* JADX INFO: renamed from: R1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0097b implements OnBackInvokedCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1479b;

    public /* synthetic */ C0097b(int i3, Object obj) {
        this.f1478a = i3;
        this.f1479b = obj;
    }

    public final void onBackInvoked() {
        switch (this.f1478a) {
            case 0:
                ((AbstractActivityC0099d) this.f1479b).onBackPressed();
                break;
            default:
                z2.a aVar = (z2.a) this.f1479b;
                A2.i.e(aVar, "$onBackInvoked");
                aVar.a();
                break;
        }
    }
}
