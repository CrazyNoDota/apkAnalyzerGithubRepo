package p152q0;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: q0.w */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1973w {

    /* JADX INFO: renamed from: f */
    public static final EnumC1973w f5486f;

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ EnumC1973w[] f5487g;

    static {
        EnumC1973w enumC1973w = new EnumC1973w("DEFAULT", 0);
        f5486f = enumC1973w;
        EnumC1973w enumC1973w2 = new EnumC1973w("UNMETERED_ONLY", 1);
        EnumC1973w enumC1973w3 = new EnumC1973w("UNMETERED_OR_DAILY", 2);
        EnumC1973w enumC1973w4 = new EnumC1973w("FAST_IF_RADIO_AWAKE", 3);
        EnumC1973w enumC1973w5 = new EnumC1973w("NEVER", 4);
        EnumC1973w enumC1973w6 = new EnumC1973w("UNRECOGNIZED", 5);
        f5487g = new EnumC1973w[]{enumC1973w, enumC1973w2, enumC1973w3, enumC1973w4, enumC1973w5, enumC1973w6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, enumC1973w);
        sparseArray.put(1, enumC1973w2);
        sparseArray.put(2, enumC1973w3);
        sparseArray.put(3, enumC1973w4);
        sparseArray.put(4, enumC1973w5);
        sparseArray.put(-1, enumC1973w6);
    }

    public static EnumC1973w valueOf(String str) {
        return (EnumC1973w) Enum.valueOf(EnumC1973w.class, str);
    }

    public static EnumC1973w[] values() {
        return (EnumC1973w[]) f5487g.clone();
    }
}
