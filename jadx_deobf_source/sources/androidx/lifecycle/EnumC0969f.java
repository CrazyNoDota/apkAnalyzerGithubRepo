package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: androidx.lifecycle.f */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0969f {

    /* JADX INFO: renamed from: f */
    public static final EnumC0969f f2669f;

    /* JADX INFO: renamed from: g */
    public static final EnumC0969f f2670g;

    /* JADX INFO: renamed from: h */
    public static final EnumC0969f f2671h;

    /* JADX INFO: renamed from: i */
    public static final EnumC0969f f2672i;

    /* JADX INFO: renamed from: j */
    public static final EnumC0969f f2673j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ EnumC0969f[] f2674k;

    static {
        EnumC0969f enumC0969f = new EnumC0969f("DESTROYED", 0);
        f2669f = enumC0969f;
        EnumC0969f enumC0969f2 = new EnumC0969f("INITIALIZED", 1);
        f2670g = enumC0969f2;
        EnumC0969f enumC0969f3 = new EnumC0969f("CREATED", 2);
        f2671h = enumC0969f3;
        EnumC0969f enumC0969f4 = new EnumC0969f("STARTED", 3);
        f2672i = enumC0969f4;
        EnumC0969f enumC0969f5 = new EnumC0969f("RESUMED", 4);
        f2673j = enumC0969f5;
        f2674k = new EnumC0969f[]{enumC0969f, enumC0969f2, enumC0969f3, enumC0969f4, enumC0969f5};
    }

    public static EnumC0969f valueOf(String str) {
        return (EnumC0969f) Enum.valueOf(EnumC0969f.class, str);
    }

    public static EnumC0969f[] values() {
        return (EnumC0969f[]) f2674k.clone();
    }
}
