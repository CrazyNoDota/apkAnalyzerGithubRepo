package p144o0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: o0.d */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1906d {

    /* JADX INFO: renamed from: f */
    public static final EnumC1906d f5316f;

    /* JADX INFO: renamed from: g */
    public static final EnumC1906d f5317g;

    /* JADX INFO: renamed from: h */
    public static final EnumC1906d f5318h;

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ EnumC1906d[] f5319i;

    static {
        EnumC1906d enumC1906d = new EnumC1906d("DEFAULT", 0);
        f5316f = enumC1906d;
        EnumC1906d enumC1906d2 = new EnumC1906d("VERY_LOW", 1);
        f5317g = enumC1906d2;
        EnumC1906d enumC1906d3 = new EnumC1906d("HIGHEST", 2);
        f5318h = enumC1906d3;
        f5319i = new EnumC1906d[]{enumC1906d, enumC1906d2, enumC1906d3};
    }

    public static EnumC1906d valueOf(String str) {
        return (EnumC1906d) Enum.valueOf(EnumC1906d.class, str);
    }

    public static EnumC1906d[] values() {
        return (EnumC1906d[]) f5319i.clone();
    }
}
