package x0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: x0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0720e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC0720e f5509f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final EnumC0720e f5510g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final EnumC0720e f5511h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ EnumC0720e[] f5512i;

    static {
        EnumC0720e enumC0720e = new EnumC0720e("NETWORK_UNMETERED", 0);
        f5509f = enumC0720e;
        EnumC0720e enumC0720e2 = new EnumC0720e("DEVICE_IDLE", 1);
        f5510g = enumC0720e2;
        EnumC0720e enumC0720e3 = new EnumC0720e("DEVICE_CHARGING", 2);
        f5511h = enumC0720e3;
        f5512i = new EnumC0720e[]{enumC0720e, enumC0720e2, enumC0720e3};
    }

    public static EnumC0720e valueOf(String str) {
        return (EnumC0720e) Enum.valueOf(EnumC0720e.class, str);
    }

    public static EnumC0720e[] values() {
        return (EnumC0720e[]) f5512i.clone();
    }
}
