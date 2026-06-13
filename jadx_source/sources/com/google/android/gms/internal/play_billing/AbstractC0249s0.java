package com.google.android.gms.internal.play_billing;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0249s0 {
    public static /* synthetic */ boolean a(Unsafe unsafe, AbstractC0241p0 abstractC0241p0, long j3, Object obj, Object obj2) {
        while (!AbstractC0246r0.a(unsafe, abstractC0241p0, j3, obj, obj2)) {
            if (unsafe.getObject(abstractC0241p0, j3) != obj) {
                return false;
            }
        }
        return true;
    }
}
