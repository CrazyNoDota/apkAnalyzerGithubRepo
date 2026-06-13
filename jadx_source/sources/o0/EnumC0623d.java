package o0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: o0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0623d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC0623d f5081f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final EnumC0623d f5082g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final EnumC0623d f5083h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ EnumC0623d[] f5084i;

    static {
        EnumC0623d enumC0623d = new EnumC0623d("DEFAULT", 0);
        f5081f = enumC0623d;
        EnumC0623d enumC0623d2 = new EnumC0623d("VERY_LOW", 1);
        f5082g = enumC0623d2;
        EnumC0623d enumC0623d3 = new EnumC0623d("HIGHEST", 2);
        f5083h = enumC0623d3;
        f5084i = new EnumC0623d[]{enumC0623d, enumC0623d2, enumC0623d3};
    }

    public static EnumC0623d valueOf(String str) {
        return (EnumC0623d) Enum.valueOf(EnumC0623d.class, str);
    }

    public static EnumC0623d[] values() {
        return (EnumC0623d[]) f5084i.clone();
    }
}
