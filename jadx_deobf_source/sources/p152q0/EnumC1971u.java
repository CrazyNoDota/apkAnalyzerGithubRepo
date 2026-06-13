package p152q0;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: q0.u */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1971u {

    /* JADX INFO: renamed from: f */
    public static final SparseArray f5484f;

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ EnumC1971u[] f5485g;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC1971u EF15;

    static {
        EnumC1971u enumC1971u = new EnumC1971u("MOBILE", 0);
        EnumC1971u enumC1971u2 = new EnumC1971u("WIFI", 1);
        EnumC1971u enumC1971u3 = new EnumC1971u("MOBILE_MMS", 2);
        EnumC1971u enumC1971u4 = new EnumC1971u("MOBILE_SUPL", 3);
        EnumC1971u enumC1971u5 = new EnumC1971u("MOBILE_DUN", 4);
        EnumC1971u enumC1971u6 = new EnumC1971u("MOBILE_HIPRI", 5);
        EnumC1971u enumC1971u7 = new EnumC1971u("WIMAX", 6);
        EnumC1971u enumC1971u8 = new EnumC1971u("BLUETOOTH", 7);
        EnumC1971u enumC1971u9 = new EnumC1971u("DUMMY", 8);
        EnumC1971u enumC1971u10 = new EnumC1971u("ETHERNET", 9);
        EnumC1971u enumC1971u11 = new EnumC1971u("MOBILE_FOTA", 10);
        EnumC1971u enumC1971u12 = new EnumC1971u("MOBILE_IMS", 11);
        EnumC1971u enumC1971u13 = new EnumC1971u("MOBILE_CBS", 12);
        EnumC1971u enumC1971u14 = new EnumC1971u("WIFI_P2P", 13);
        EnumC1971u enumC1971u15 = new EnumC1971u("MOBILE_IA", 14);
        EnumC1971u enumC1971u16 = new EnumC1971u("MOBILE_EMERGENCY", 15);
        EnumC1971u enumC1971u17 = new EnumC1971u("PROXY", 16);
        EnumC1971u enumC1971u18 = new EnumC1971u("VPN", 17);
        EnumC1971u enumC1971u19 = new EnumC1971u("NONE", 18);
        f5485g = new EnumC1971u[]{enumC1971u, enumC1971u2, enumC1971u3, enumC1971u4, enumC1971u5, enumC1971u6, enumC1971u7, enumC1971u8, enumC1971u9, enumC1971u10, enumC1971u11, enumC1971u12, enumC1971u13, enumC1971u14, enumC1971u15, enumC1971u16, enumC1971u17, enumC1971u18, enumC1971u19};
        SparseArray sparseArray = new SparseArray();
        f5484f = sparseArray;
        sparseArray.put(0, enumC1971u);
        sparseArray.put(1, enumC1971u2);
        sparseArray.put(2, enumC1971u3);
        sparseArray.put(3, enumC1971u4);
        sparseArray.put(4, enumC1971u5);
        sparseArray.put(5, enumC1971u6);
        sparseArray.put(6, enumC1971u7);
        sparseArray.put(7, enumC1971u8);
        sparseArray.put(8, enumC1971u9);
        sparseArray.put(9, enumC1971u10);
        sparseArray.put(10, enumC1971u11);
        sparseArray.put(11, enumC1971u12);
        sparseArray.put(12, enumC1971u13);
        sparseArray.put(13, enumC1971u14);
        sparseArray.put(14, enumC1971u15);
        sparseArray.put(15, enumC1971u16);
        sparseArray.put(16, enumC1971u17);
        sparseArray.put(17, enumC1971u18);
        sparseArray.put(-1, enumC1971u19);
    }

    public static EnumC1971u valueOf(String str) {
        return (EnumC1971u) Enum.valueOf(EnumC1971u.class, str);
    }

    public static EnumC1971u[] values() {
        return (EnumC1971u[]) f5485g.clone();
    }
}
