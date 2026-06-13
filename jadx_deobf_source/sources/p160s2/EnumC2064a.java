package p160s2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: s2.a */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2064a {

    /* JADX INFO: renamed from: f */
    public static final EnumC2064a f5641f;

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ EnumC2064a[] f5642g;

    static {
        EnumC2064a enumC2064a = new EnumC2064a("COROUTINE_SUSPENDED", 0);
        f5641f = enumC2064a;
        f5642g = new EnumC2064a[]{enumC2064a, new EnumC2064a("UNDECIDED", 1), new EnumC2064a("RESUMED", 2)};
    }

    public static EnumC2064a valueOf(String str) {
        return (EnumC2064a) Enum.valueOf(EnumC2064a.class, str);
    }

    public static EnumC2064a[] values() {
        return (EnumC2064a[]) f5642g.clone();
    }
}
