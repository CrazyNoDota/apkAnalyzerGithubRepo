package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements W.b {
    @Override // W.b
    public final List a() {
        return q2.l.f5286f;
    }

    @Override // W.b
    public final Object b(Context context) {
        A2.i.e(context, "context");
        W.a aVarC = W.a.c(context);
        A2.i.d(aVarC, "getInstance(context)");
        if (!aVarC.f1898b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        if (!i.f2550a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            A2.i.c(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new h());
        }
        t tVar = t.f2578n;
        tVar.getClass();
        tVar.f2583j = new Handler();
        tVar.f2584k.e(e.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        A2.i.c(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new s(tVar));
        return tVar;
    }
}
