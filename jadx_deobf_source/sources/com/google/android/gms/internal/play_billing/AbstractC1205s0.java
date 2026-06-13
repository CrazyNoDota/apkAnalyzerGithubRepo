package com.google.android.gms.internal.play_billing;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.s0 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1205s0 {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m2564a(Unsafe unsafe, AbstractC1193p0 abstractC1193p0, long j3, Object obj, Object obj2) {
        while (!AbstractC1201r0.m2563a(unsafe, abstractC1193p0, j3, obj, obj2)) {
            if (unsafe.getObject(abstractC1193p0, j3) != obj) {
                return false;
            }
        }
        return true;
    }
}
