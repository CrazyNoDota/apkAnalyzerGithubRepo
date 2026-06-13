package p094a2;

import p003A2.AbstractC0010h;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: a2.c */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0877c {

    /* JADX INFO: renamed from: f */
    public static final EnumC0877c f2155f;

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ EnumC0877c[] f2156g;

    static {
        EnumC0877c enumC0877c = new EnumC0877c("PLAIN_TEXT", 0);
        f2155f = enumC0877c;
        f2156g = new EnumC0877c[]{enumC0877c};
    }

    /* JADX INFO: renamed from: a */
    public static EnumC0877c m1704a(String str) throws NoSuchFieldException {
        for (EnumC0877c enumC0877c : values()) {
            enumC0877c.getClass();
            if ("text/plain".equals(str)) {
                return enumC0877c;
            }
        }
        throw new NoSuchFieldException(AbstractC0010h.m17l("No such ClipboardContentFormat: ", str));
    }

    public static EnumC0877c valueOf(String str) {
        return (EnumC0877c) Enum.valueOf(EnumC0877c.class, str);
    }

    public static EnumC0877c[] values() {
        return (EnumC0877c[]) f2156g.clone();
    }
}
