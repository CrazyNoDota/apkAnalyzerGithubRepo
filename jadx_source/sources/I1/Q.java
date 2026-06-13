package I1;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class Q extends Binder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K1.c f568a;

    public Q(K1.c cVar) {
        this.f568a = cVar;
    }

    public final void a(S s3) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "service received new intent via bind strategy");
        }
        Intent intent = s3.f569a;
        AbstractServiceC0034i abstractServiceC0034i = (AbstractServiceC0034i) this.f568a.f970g;
        abstractServiceC0034i.getClass();
        W0.i iVar = new W0.i();
        abstractServiceC0034i.f605f.execute(new RunnableC0033h(abstractServiceC0034i, intent, iVar, 0));
        iVar.f1900a.h(new R.d(), new C0042q(3, s3));
    }
}
