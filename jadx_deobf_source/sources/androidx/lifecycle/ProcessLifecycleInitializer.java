package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;
import p003A2.AbstractC0011i;
import p080W.C0795a;
import p080W.InterfaceC0796b;
import p154q2.C1996l;

/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements InterfaceC0796b {
    @Override // p080W.InterfaceC0796b
    /* JADX INFO: renamed from: a */
    public final List mo1484a() {
        return C1996l.f5533f;
    }

    @Override // p080W.InterfaceC0796b
    /* JADX INFO: renamed from: b */
    public final Object mo1485b(Context context) {
        AbstractC0011i.m26e(context, "context");
        C0795a c0795aM1481c = C0795a.m1481c(context);
        AbstractC0011i.m25d(c0795aM1481c, "getInstance(context)");
        if (!c0795aM1481c.f1988b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        if (!AbstractC0972i.f2675a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            AbstractC0011i.m24c(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new C0971h());
        }
        C0983t c0983t = C0983t.f2705n;
        c0983t.getClass();
        c0983t.f2710j = new Handler();
        c0983t.f2711k.m2122e(EnumC0968e.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        AbstractC0011i.m24c(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new C0982s(c0983t));
        return c0983t;
    }
}
