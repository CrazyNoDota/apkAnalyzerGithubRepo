package p152q0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: q0.p */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1966p {

    /* JADX INFO: renamed from: f */
    public static final EnumC1966p f5480f;

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ EnumC1966p[] f5481g;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC1966p EF0;

    static {
        EnumC1966p enumC1966p = new EnumC1966p("UNKNOWN", 0);
        EnumC1966p enumC1966p2 = new EnumC1966p("ANDROID_FIREBASE", 1);
        f5480f = enumC1966p2;
        f5481g = new EnumC1966p[]{enumC1966p, enumC1966p2};
    }

    public static EnumC1966p valueOf(String str) {
        return (EnumC1966p) Enum.valueOf(EnumC1966p.class, str);
    }

    public static EnumC1966p[] values() {
        return (EnumC1966p[]) f5481g.clone();
    }
}
