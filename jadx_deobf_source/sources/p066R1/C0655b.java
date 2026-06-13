package p066R1;

import android.window.OnBackInvokedCallback;
import p003A2.AbstractC0011i;
import p184z2.InterfaceC2188a;

/* JADX INFO: renamed from: R1.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0655b implements OnBackInvokedCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1542a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1543b;

    public /* synthetic */ C0655b(int i3, Object obj) {
        this.f1542a = i3;
        this.f1543b = obj;
    }

    public final void onBackInvoked() {
        switch (this.f1542a) {
            case 0:
                ((AbstractActivityC0657d) this.f1543b).onBackPressed();
                break;
            default:
                InterfaceC2188a interfaceC2188a = (InterfaceC2188a) this.f1543b;
                AbstractC0011i.m26e(interfaceC2188a, "$onBackInvoked");
                interfaceC2188a.mo901a();
                break;
        }
    }
}
