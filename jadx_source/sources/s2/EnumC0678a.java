package s2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: s2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0678a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC0678a f5389f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ EnumC0678a[] f5390g;

    static {
        EnumC0678a enumC0678a = new EnumC0678a("COROUTINE_SUSPENDED", 0);
        f5389f = enumC0678a;
        f5390g = new EnumC0678a[]{enumC0678a, new EnumC0678a("UNDECIDED", 1), new EnumC0678a("RESUMED", 2)};
    }

    public static EnumC0678a valueOf(String str) {
        return (EnumC0678a) Enum.valueOf(EnumC0678a.class, str);
    }

    public static EnumC0678a[] values() {
        return (EnumC0678a[]) f5390g.clone();
    }
}
