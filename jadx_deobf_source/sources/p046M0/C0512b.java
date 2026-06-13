package p046M0;

import android.content.Context;
import p040K1.C0448c;

/* JADX INFO: renamed from: M0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0512b {

    /* JADX INFO: renamed from: b */
    public static final C0512b f1194b;

    /* JADX INFO: renamed from: a */
    public C0448c f1195a;

    static {
        C0512b c0512b = new C0512b();
        c0512b.f1195a = null;
        f1194b = c0512b;
    }

    /* JADX INFO: renamed from: a */
    public static C0448c m1049a(Context context) {
        C0448c c0448c;
        C0512b c0512b = f1194b;
        synchronized (c0512b) {
            try {
                if (c0512b.f1195a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    c0512b.f1195a = new C0448c(8, context);
                }
                c0448c = c0512b.f1195a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0448c;
    }
}
