package p153q1;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: q1.k */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1984k implements Executor {

    /* JADX INFO: renamed from: f */
    public static final EnumC1984k f5523f;

    /* JADX INFO: renamed from: g */
    public static final Handler f5524g;

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ EnumC1984k[] f5525h;

    static {
        EnumC1984k enumC1984k = new EnumC1984k("INSTANCE", 0);
        f5523f = enumC1984k;
        f5525h = new EnumC1984k[]{enumC1984k};
        f5524g = new Handler(Looper.getMainLooper());
    }

    public static EnumC1984k valueOf(String str) {
        return (EnumC1984k) Enum.valueOf(EnumC1984k.class, str);
    }

    public static EnumC1984k[] values() {
        return (EnumC1984k[]) f5525h.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        f5524g.post(runnable);
    }
}
