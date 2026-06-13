package com.google.android.gms.internal.play_billing;

import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.z0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1232z0 {

    /* JADX INFO: renamed from: a */
    public final C1172k f3265a = new C1172k();

    /* JADX INFO: renamed from: b */
    public final String f3266b;

    /* JADX INFO: renamed from: c */
    public volatile Logger f3267c;

    public C1232z0(Class cls) {
        this.f3266b = cls.getName();
    }

    /* JADX INFO: renamed from: a */
    public final Logger m2629a() {
        Logger logger = this.f3267c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f3265a) {
            try {
                Logger logger2 = this.f3267c;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f3266b);
                this.f3267c = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
