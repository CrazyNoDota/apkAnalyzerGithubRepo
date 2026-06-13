package androidx.datastore.preferences.protobuf;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF12' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q0 */
/* JADX INFO: loaded from: classes.dex */
public class EnumC0951q0 {

    /* JADX INFO: renamed from: h */
    public static final C0943m0 f2638h;

    /* JADX INFO: renamed from: i */
    public static final C0945n0 f2639i;

    /* JADX INFO: renamed from: j */
    public static final C0947o0 f2640j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ EnumC0951q0[] f2641k;

    /* JADX INFO: renamed from: f */
    public final EnumC0953r0 f2642f;

    /* JADX INFO: renamed from: g */
    public final int f2643g;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC0951q0 EF10;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC0951q0 EF11;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC0951q0 EF12;

    static {
        EnumC0951q0 enumC0951q0 = new EnumC0951q0("DOUBLE", 0, EnumC0953r0.DOUBLE, 1);
        EnumC0951q0 enumC0951q02 = new EnumC0951q0("FLOAT", 1, EnumC0953r0.FLOAT, 5);
        EnumC0953r0 enumC0953r0 = EnumC0953r0.LONG;
        EnumC0951q0 enumC0951q03 = new EnumC0951q0("INT64", 2, enumC0953r0, 0);
        EnumC0951q0 enumC0951q04 = new EnumC0951q0("UINT64", 3, enumC0953r0, 0);
        EnumC0953r0 enumC0953r02 = EnumC0953r0.INT;
        EnumC0951q0 enumC0951q05 = new EnumC0951q0("INT32", 4, enumC0953r02, 0);
        EnumC0951q0 enumC0951q06 = new EnumC0951q0("FIXED64", 5, enumC0953r0, 1);
        EnumC0951q0 enumC0951q07 = new EnumC0951q0("FIXED32", 6, enumC0953r02, 5);
        EnumC0951q0 enumC0951q08 = new EnumC0951q0("BOOL", 7, EnumC0953r0.BOOLEAN, 0);
        C0943m0 c0943m0 = new C0943m0("STRING", 8, EnumC0953r0.STRING, 2);
        f2638h = c0943m0;
        EnumC0953r0 enumC0953r03 = EnumC0953r0.MESSAGE;
        C0945n0 c0945n0 = new C0945n0("GROUP", 9, enumC0953r03, 3);
        f2639i = c0945n0;
        C0947o0 c0947o0 = new C0947o0("MESSAGE", 10, enumC0953r03, 2);
        f2640j = c0947o0;
        f2641k = new EnumC0951q0[]{enumC0951q0, enumC0951q02, enumC0951q03, enumC0951q04, enumC0951q05, enumC0951q06, enumC0951q07, enumC0951q08, c0943m0, c0945n0, c0947o0, new C0949p0("BYTES", 11, EnumC0953r0.BYTE_STRING, 2), new EnumC0951q0("UINT32", 12, enumC0953r02, 0), new EnumC0951q0("ENUM", 13, EnumC0953r0.ENUM, 0), new EnumC0951q0("SFIXED32", 14, enumC0953r02, 5), new EnumC0951q0("SFIXED64", 15, enumC0953r0, 1), new EnumC0951q0("SINT32", 16, enumC0953r02, 0), new EnumC0951q0("SINT64", 17, enumC0953r0, 0)};
    }

    public EnumC0951q0(String str, int i3, EnumC0953r0 enumC0953r0, int i4) {
        this.f2642f = enumC0953r0;
        this.f2643g = i4;
    }

    public static EnumC0951q0 valueOf(String str) {
        return (EnumC0951q0) Enum.valueOf(EnumC0951q0.class, str);
    }

    public static EnumC0951q0[] values() {
        return (EnumC0951q0[]) f2641k.clone();
    }
}
