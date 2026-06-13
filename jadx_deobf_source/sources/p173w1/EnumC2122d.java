package p173w1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: w1.d */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2122d {

    /* JADX INFO: renamed from: f */
    public static final EnumC2122d f5742f;

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ EnumC2122d[] f5743g;

    static {
        EnumC2122d enumC2122d = new EnumC2122d("DEFAULT", 0);
        f5742f = enumC2122d;
        f5743g = new EnumC2122d[]{enumC2122d, new EnumC2122d("SIGNED", 1), new EnumC2122d("FIXED", 2)};
    }

    public static EnumC2122d valueOf(String str) {
        return (EnumC2122d) Enum.valueOf(EnumC2122d.class, str);
    }

    public static EnumC2122d[] values() {
        return (EnumC2122d[]) f5743g.clone();
    }
}
