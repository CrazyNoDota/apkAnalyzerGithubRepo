package com.google.android.gms.internal.play_billing;

import java.io.Serializable;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.w */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1220w implements Comparable, Serializable {
    /* JADX INFO: renamed from: a */
    public abstract int mo2596a(AbstractC1220w abstractC1220w);

    /* JADX INFO: renamed from: b */
    public abstract void mo2597b(StringBuilder sb);

    /* JADX INFO: renamed from: c */
    public abstract void mo2598c(StringBuilder sb);

    public final boolean equals(Object obj) {
        if (obj instanceof AbstractC1220w) {
            try {
                if (mo2596a((AbstractC1220w) obj) == 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    public abstract int hashCode();
}
