package q1;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class k implements Executor {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k f5276f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Handler f5277g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ k[] f5278h;

    static {
        k kVar = new k("INSTANCE", 0);
        f5276f = kVar;
        f5278h = new k[]{kVar};
        f5277g = new Handler(Looper.getMainLooper());
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f5278h.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        f5277g.post(runnable);
    }
}
