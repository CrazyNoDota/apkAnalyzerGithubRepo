package androidx.lifecycle;

import p003A2.AbstractC0011i;

/* JADX INFO: renamed from: androidx.lifecycle.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0966c {
    /* JADX INFO: renamed from: a */
    public static EnumC0968e m2115a(EnumC0969f enumC0969f) {
        AbstractC0011i.m26e(enumC0969f, "state");
        int iOrdinal = enumC0969f.ordinal();
        if (iOrdinal == 1) {
            return EnumC0968e.ON_CREATE;
        }
        if (iOrdinal == 2) {
            return EnumC0968e.ON_START;
        }
        if (iOrdinal != 3) {
            return null;
        }
        return EnumC0968e.ON_RESUME;
    }
}
