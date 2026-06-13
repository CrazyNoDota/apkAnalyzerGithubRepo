package W0;

import b2.C0184a;
import com.google.firebase.iid.FirebaseInstanceId;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes.dex */
public final class k implements e, d, b, c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CountDownLatch f1903f;

    public k(CountDownLatch countDownLatch) {
        this.f1903f = countDownLatch;
    }

    @Override // W0.b
    public void b() {
        this.f1903f.countDown();
    }

    @Override // W0.c
    public void c(h hVar) {
        C0184a c0184a = FirebaseInstanceId.f3257j;
        this.f1903f.countDown();
    }

    @Override // W0.d
    public void d(Exception exc) {
        this.f1903f.countDown();
    }

    @Override // W0.e
    public void p(Object obj) {
        this.f1903f.countDown();
    }

    public /* synthetic */ k() {
        this.f1903f = new CountDownLatch(1);
    }
}
