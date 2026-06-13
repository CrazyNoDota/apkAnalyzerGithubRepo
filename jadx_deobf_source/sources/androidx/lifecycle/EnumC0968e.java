package androidx.lifecycle;

import p045M.C0510k;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: androidx.lifecycle.e */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0968e {
    private static final /* synthetic */ EnumC0968e[] $VALUES;
    public static final C0966c Companion;
    public static final EnumC0968e ON_ANY;
    public static final EnumC0968e ON_CREATE;
    public static final EnumC0968e ON_DESTROY;
    public static final EnumC0968e ON_PAUSE;
    public static final EnumC0968e ON_RESUME;
    public static final EnumC0968e ON_START;
    public static final EnumC0968e ON_STOP;

    static {
        EnumC0968e enumC0968e = new EnumC0968e("ON_CREATE", 0);
        ON_CREATE = enumC0968e;
        EnumC0968e enumC0968e2 = new EnumC0968e("ON_START", 1);
        ON_START = enumC0968e2;
        EnumC0968e enumC0968e3 = new EnumC0968e("ON_RESUME", 2);
        ON_RESUME = enumC0968e3;
        EnumC0968e enumC0968e4 = new EnumC0968e("ON_PAUSE", 3);
        ON_PAUSE = enumC0968e4;
        EnumC0968e enumC0968e5 = new EnumC0968e("ON_STOP", 4);
        ON_STOP = enumC0968e5;
        EnumC0968e enumC0968e6 = new EnumC0968e("ON_DESTROY", 5);
        ON_DESTROY = enumC0968e6;
        EnumC0968e enumC0968e7 = new EnumC0968e("ON_ANY", 6);
        ON_ANY = enumC0968e7;
        $VALUES = new EnumC0968e[]{enumC0968e, enumC0968e2, enumC0968e3, enumC0968e4, enumC0968e5, enumC0968e6, enumC0968e7};
        Companion = new C0966c();
    }

    public static EnumC0968e valueOf(String str) {
        return (EnumC0968e) Enum.valueOf(EnumC0968e.class, str);
    }

    public static EnumC0968e[] values() {
        return (EnumC0968e[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final EnumC0969f m2116a() {
        switch (AbstractC0967d.f2668a[ordinal()]) {
            case 1:
            case 2:
                return EnumC0969f.f2671h;
            case 3:
            case 4:
                return EnumC0969f.f2672i;
            case 5:
                return EnumC0969f.f2673j;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                return EnumC0969f.f2669f;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
