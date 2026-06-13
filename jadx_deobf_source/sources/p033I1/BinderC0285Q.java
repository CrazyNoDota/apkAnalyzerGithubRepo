package p033I1;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import p040K1.C0448c;
import p064R.ExecutorC0636d;
import p081W0.C0805i;

/* JADX INFO: renamed from: I1.Q */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC0285Q extends Binder {

    /* JADX INFO: renamed from: a */
    public final C0448c f604a;

    public BinderC0285Q(C0448c c0448c) {
        this.f604a = c0448c;
    }

    /* JADX INFO: renamed from: a */
    public final void m738a(C0286S c0286s) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "service received new intent via bind strategy");
        }
        Intent intent = c0286s.f605a;
        AbstractServiceC0296i abstractServiceC0296i = (AbstractServiceC0296i) this.f604a.f1015g;
        abstractServiceC0296i.getClass();
        C0805i c0805i = new C0805i();
        abstractServiceC0296i.f643f.execute(new RunnableC0295h(abstractServiceC0296i, intent, c0805i, 0));
        c0805i.f1990a.m1501h(new ExecutorC0636d(), new C0304q(3, c0286s));
    }
}
