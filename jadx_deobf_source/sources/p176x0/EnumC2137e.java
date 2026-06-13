package p176x0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: x0.e */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2137e {

    /* JADX INFO: renamed from: f */
    public static final EnumC2137e f5768f;

    /* JADX INFO: renamed from: g */
    public static final EnumC2137e f5769g;

    /* JADX INFO: renamed from: h */
    public static final EnumC2137e f5770h;

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ EnumC2137e[] f5771i;

    static {
        EnumC2137e enumC2137e = new EnumC2137e("NETWORK_UNMETERED", 0);
        f5768f = enumC2137e;
        EnumC2137e enumC2137e2 = new EnumC2137e("DEVICE_IDLE", 1);
        f5769g = enumC2137e2;
        EnumC2137e enumC2137e3 = new EnumC2137e("DEVICE_CHARGING", 2);
        f5770h = enumC2137e3;
        f5771i = new EnumC2137e[]{enumC2137e, enumC2137e2, enumC2137e3};
    }

    public static EnumC2137e valueOf(String str) {
        return (EnumC2137e) Enum.valueOf(EnumC2137e.class, str);
    }

    public static EnumC2137e[] values() {
        return (EnumC2137e[]) f5771i.clone();
    }
}
