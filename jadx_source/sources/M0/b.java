package M0;

import K1.c;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f1145b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f1146a;

    static {
        b bVar = new b();
        bVar.f1146a = null;
        f1145b = bVar;
    }

    public static c a(Context context) {
        c cVar;
        b bVar = f1145b;
        synchronized (bVar) {
            try {
                if (bVar.f1146a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    bVar.f1146a = new c(8, context);
                }
                cVar = bVar.f1146a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }
}
