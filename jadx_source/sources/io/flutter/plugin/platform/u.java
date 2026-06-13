package io.flutter.plugin.platform;

import android.app.AlertDialog;
import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: loaded from: classes.dex */
public final class u extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D f3918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public D f3919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f3920c;

    public u(Context context, D d3, Context context2) {
        super(context);
        this.f3918a = d3;
        this.f3920c = context2;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"window".equals(str)) {
            return super.getSystemService(str);
        }
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        for (int i3 = 0; i3 < stackTrace.length && i3 < 11; i3++) {
            if (stackTrace[i3].getClassName().equals(AlertDialog.class.getCanonicalName()) && stackTrace[i3].getMethodName().equals("<init>")) {
                return this.f3920c.getSystemService(str);
            }
        }
        if (this.f3919b == null) {
            this.f3919b = this.f3918a;
        }
        return this.f3919b;
    }
}
