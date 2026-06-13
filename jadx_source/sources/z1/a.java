package z1;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Executor {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f5596g = new a(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f5597h = new a(1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f5598i = new a(2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f5599f;

    public /* synthetic */ a(int i3) {
        this.f5599f = i3;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f5599f) {
            case 0:
                runnable.run();
                break;
            case 1:
                runnable.run();
                break;
            default:
                runnable.run();
                break;
        }
    }
}
