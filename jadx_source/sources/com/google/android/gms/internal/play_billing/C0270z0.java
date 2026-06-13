package com.google.android.gms.internal.play_billing;

import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0270z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0225k f3123a = new C0225k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile Logger f3125c;

    public C0270z0(Class cls) {
        this.f3124b = cls.getName();
    }

    public final Logger a() {
        Logger logger = this.f3125c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f3123a) {
            try {
                Logger logger2 = this.f3125c;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f3124b);
                this.f3125c = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
