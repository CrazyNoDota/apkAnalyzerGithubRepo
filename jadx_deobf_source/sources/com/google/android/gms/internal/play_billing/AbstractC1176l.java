package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.l */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1176l {
    /* JADX INFO: renamed from: a */
    public abstract AbstractC1079I mo2305a();

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1176l) {
            return mo2305a().equals(((AbstractC1176l) obj).mo2305a());
        }
        return false;
    }

    public final int hashCode() {
        return mo2305a().hashCode();
    }

    public final String toString() {
        return mo2305a().toString();
    }
}
