package p137m1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import p143o.C1900j;

/* JADX INFO: renamed from: m1.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1824f extends BroadcastReceiver {

    /* JADX INFO: renamed from: b */
    public static final AtomicReference f5088b = new AtomicReference();

    /* JADX INFO: renamed from: a */
    public final Context f5089a;

    public C1824f(Context context) {
        this.f5089a = context;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        synchronized (C1825g.f5090k) {
            try {
                Iterator it = ((C1900j) C1825g.f5091l.values()).iterator();
                while (it.hasNext()) {
                    ((C1825g) it.next()).m3745g();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f5089a.unregisterReceiver(this);
    }
}
