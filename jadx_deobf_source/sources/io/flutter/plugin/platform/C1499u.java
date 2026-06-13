package io.flutter.plugin.platform;

import android.app.AlertDialog;
import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: renamed from: io.flutter.plugin.platform.u */
/* JADX INFO: loaded from: classes.dex */
public final class C1499u extends ContextWrapper {

    /* JADX INFO: renamed from: a */
    public final WindowManagerC1478D f4098a;

    /* JADX INFO: renamed from: b */
    public WindowManagerC1478D f4099b;

    /* JADX INFO: renamed from: c */
    public final Context f4100c;

    public C1499u(Context context, WindowManagerC1478D windowManagerC1478D, Context context2) {
        super(context);
        this.f4098a = windowManagerC1478D;
        this.f4100c = context2;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"window".equals(str)) {
            return super.getSystemService(str);
        }
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        for (int i3 = 0; i3 < stackTrace.length && i3 < 11; i3++) {
            if (stackTrace[i3].getClassName().equals(AlertDialog.class.getCanonicalName()) && stackTrace[i3].getMethodName().equals("<init>")) {
                return this.f4100c.getSystemService(str);
            }
        }
        if (this.f4099b == null) {
            this.f4099b = this.f4098a;
        }
        return this.f4099b;
    }
}
