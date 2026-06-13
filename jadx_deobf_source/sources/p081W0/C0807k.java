package p081W0;

import com.google.firebase.iid.FirebaseInstanceId;
import java.util.concurrent.CountDownLatch;
import p098b2.C1024a;

/* JADX INFO: renamed from: W0.k */
/* JADX INFO: loaded from: classes.dex */
public final class C0807k implements InterfaceC0801e, InterfaceC0800d, InterfaceC0798b, InterfaceC0799c {

    /* JADX INFO: renamed from: f */
    public final CountDownLatch f1993f;

    public C0807k(CountDownLatch countDownLatch) {
        this.f1993f = countDownLatch;
    }

    @Override // p081W0.InterfaceC0798b
    /* JADX INFO: renamed from: b */
    public void mo1486b() {
        this.f1993f.countDown();
    }

    @Override // p081W0.InterfaceC0799c
    /* JADX INFO: renamed from: c */
    public void mo428c(AbstractC0804h abstractC0804h) {
        C1024a c1024a = FirebaseInstanceId.f3404j;
        this.f1993f.countDown();
    }

    @Override // p081W0.InterfaceC0800d
    /* JADX INFO: renamed from: d */
    public void mo1487d(Exception exc) {
        this.f1993f.countDown();
    }

    @Override // p081W0.InterfaceC0801e
    /* JADX INFO: renamed from: p */
    public void mo758p(Object obj) {
        this.f1993f.countDown();
    }

    public /* synthetic */ C0807k() {
        this.f1993f = new CountDownLatch(1);
    }
}
