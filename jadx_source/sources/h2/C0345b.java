package h2;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: renamed from: h2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0345b implements b2.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f3517a;

    public C0345b(CountDownLatch countDownLatch) {
        this.f3517a = countDownLatch;
    }

    @Override // b2.n
    public final void a(String str, String str2, Object obj) {
        this.f3517a.countDown();
    }

    @Override // b2.n
    public final void b(Object obj) {
        this.f3517a.countDown();
    }

    @Override // b2.n
    public final void c() {
        this.f3517a.countDown();
    }
}
