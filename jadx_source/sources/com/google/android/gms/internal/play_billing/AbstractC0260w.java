package com.google.android.gms.internal.play_billing;

import java.io.Serializable;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0260w implements Comparable, Serializable {
    public abstract int a(AbstractC0260w abstractC0260w);

    public abstract void b(StringBuilder sb);

    public abstract void c(StringBuilder sb);

    public final boolean equals(Object obj) {
        if (obj instanceof AbstractC0260w) {
            try {
                if (a((AbstractC0260w) obj) == 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    public abstract int hashCode();
}
