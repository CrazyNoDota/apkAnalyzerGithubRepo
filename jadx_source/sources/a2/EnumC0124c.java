package a2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: a2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0124c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC0124c f2056f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ EnumC0124c[] f2057g;

    static {
        EnumC0124c enumC0124c = new EnumC0124c("PLAIN_TEXT", 0);
        f2056f = enumC0124c;
        f2057g = new EnumC0124c[]{enumC0124c};
    }

    public static EnumC0124c a(String str) throws NoSuchFieldException {
        for (EnumC0124c enumC0124c : values()) {
            enumC0124c.getClass();
            if ("text/plain".equals(str)) {
                return enumC0124c;
            }
        }
        throw new NoSuchFieldException(A2.h.l("No such ClipboardContentFormat: ", str));
    }

    public static EnumC0124c valueOf(String str) {
        return (EnumC0124c) Enum.valueOf(EnumC0124c.class, str);
    }

    public static EnumC0124c[] values() {
        return (EnumC0124c[]) f2057g.clone();
    }
}
