package p073T1;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: T1.l */
/* JADX INFO: loaded from: classes.dex */
public final class C0775l implements InterfaceC0768e {

    /* JADX INFO: renamed from: a */
    public final Handler f1925a;

    public C0775l() {
        Looper mainLooper = Looper.getMainLooper();
        this.f1925a = Build.VERSION.SDK_INT >= 28 ? Handler.createAsync(mainLooper) : new Handler(mainLooper);
    }

    @Override // p073T1.InterfaceC0768e
    /* JADX INFO: renamed from: a */
    public final void mo1404a(RunnableC0766c runnableC0766c) {
        this.f1925a.post(runnableC0766c);
    }
}
