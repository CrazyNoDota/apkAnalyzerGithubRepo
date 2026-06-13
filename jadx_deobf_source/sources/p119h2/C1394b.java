package p119h2;

import java.util.concurrent.CountDownLatch;
import p098b2.InterfaceC1037n;

/* JADX INFO: renamed from: h2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1394b implements InterfaceC1037n {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ CountDownLatch f3672a;

    public C1394b(CountDownLatch countDownLatch) {
        this.f3672a = countDownLatch;
    }

    @Override // p098b2.InterfaceC1037n
    /* JADX INFO: renamed from: a */
    public final void mo1060a(String str, String str2, Object obj) {
        this.f3672a.countDown();
    }

    @Override // p098b2.InterfaceC1037n
    /* JADX INFO: renamed from: b */
    public final void mo1061b(Object obj) {
        this.f3672a.countDown();
    }

    @Override // p098b2.InterfaceC1037n
    /* JADX INFO: renamed from: c */
    public final void mo1062c() {
        this.f3672a.countDown();
    }
}
