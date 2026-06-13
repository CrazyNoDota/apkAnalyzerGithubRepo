package p152q0;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: q0.t */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1970t {

    /* JADX INFO: renamed from: f */
    public static final SparseArray f5482f;

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ EnumC1970t[] f5483g;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC1970t EF15;

    static {
        EnumC1970t enumC1970t = new EnumC1970t("UNKNOWN_MOBILE_SUBTYPE", 0);
        EnumC1970t enumC1970t2 = new EnumC1970t("GPRS", 1);
        EnumC1970t enumC1970t3 = new EnumC1970t("EDGE", 2);
        EnumC1970t enumC1970t4 = new EnumC1970t("UMTS", 3);
        EnumC1970t enumC1970t5 = new EnumC1970t("CDMA", 4);
        EnumC1970t enumC1970t6 = new EnumC1970t("EVDO_0", 5);
        EnumC1970t enumC1970t7 = new EnumC1970t("EVDO_A", 6);
        EnumC1970t enumC1970t8 = new EnumC1970t("RTT", 7);
        EnumC1970t enumC1970t9 = new EnumC1970t("HSDPA", 8);
        EnumC1970t enumC1970t10 = new EnumC1970t("HSUPA", 9);
        EnumC1970t enumC1970t11 = new EnumC1970t("HSPA", 10);
        EnumC1970t enumC1970t12 = new EnumC1970t("IDEN", 11);
        EnumC1970t enumC1970t13 = new EnumC1970t("EVDO_B", 12);
        EnumC1970t enumC1970t14 = new EnumC1970t("LTE", 13);
        EnumC1970t enumC1970t15 = new EnumC1970t("EHRPD", 14);
        EnumC1970t enumC1970t16 = new EnumC1970t("HSPAP", 15);
        EnumC1970t enumC1970t17 = new EnumC1970t("GSM", 16);
        EnumC1970t enumC1970t18 = new EnumC1970t("TD_SCDMA", 17);
        EnumC1970t enumC1970t19 = new EnumC1970t("IWLAN", 18);
        EnumC1970t enumC1970t20 = new EnumC1970t("LTE_CA", 19);
        f5483g = new EnumC1970t[]{enumC1970t, enumC1970t2, enumC1970t3, enumC1970t4, enumC1970t5, enumC1970t6, enumC1970t7, enumC1970t8, enumC1970t9, enumC1970t10, enumC1970t11, enumC1970t12, enumC1970t13, enumC1970t14, enumC1970t15, enumC1970t16, enumC1970t17, enumC1970t18, enumC1970t19, enumC1970t20, new EnumC1970t("COMBINED", 20)};
        SparseArray sparseArray = new SparseArray();
        f5482f = sparseArray;
        sparseArray.put(0, enumC1970t);
        sparseArray.put(1, enumC1970t2);
        sparseArray.put(2, enumC1970t3);
        sparseArray.put(3, enumC1970t4);
        sparseArray.put(4, enumC1970t5);
        sparseArray.put(5, enumC1970t6);
        sparseArray.put(6, enumC1970t7);
        sparseArray.put(7, enumC1970t8);
        sparseArray.put(8, enumC1970t9);
        sparseArray.put(9, enumC1970t10);
        sparseArray.put(10, enumC1970t11);
        sparseArray.put(11, enumC1970t12);
        sparseArray.put(12, enumC1970t13);
        sparseArray.put(13, enumC1970t14);
        sparseArray.put(14, enumC1970t15);
        sparseArray.put(15, enumC1970t16);
        sparseArray.put(16, enumC1970t17);
        sparseArray.put(17, enumC1970t18);
        sparseArray.put(18, enumC1970t19);
        sparseArray.put(19, enumC1970t20);
    }

    public static EnumC1970t valueOf(String str) {
        return (EnumC1970t) Enum.valueOf(EnumC1970t.class, str);
    }

    public static EnumC1970t[] values() {
        return (EnumC1970t[]) f5483g.clone();
    }
}
