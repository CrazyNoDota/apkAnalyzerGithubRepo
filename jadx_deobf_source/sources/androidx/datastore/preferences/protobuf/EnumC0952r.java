package androidx.datastore.preferences.protobuf;

import p045M.AbstractC0509j;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.r */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0952r {

    /* JADX INFO: renamed from: g */
    public static final EnumC0952r f2644g;

    /* JADX INFO: renamed from: h */
    public static final EnumC0952r f2645h;

    /* JADX INFO: renamed from: i */
    public static final EnumC0952r[] f2646i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ EnumC0952r[] f2647j;

    /* JADX INFO: renamed from: f */
    public final int f2648f;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC0952r EF0;

    static {
        EnumC0893A enumC0893A = EnumC0893A.DOUBLE;
        EnumC0952r enumC0952r = new EnumC0952r("DOUBLE", 0, 0, 1, enumC0893A);
        EnumC0893A enumC0893A2 = EnumC0893A.FLOAT;
        EnumC0952r enumC0952r2 = new EnumC0952r("FLOAT", 1, 1, 1, enumC0893A2);
        EnumC0893A enumC0893A3 = EnumC0893A.LONG;
        EnumC0952r enumC0952r3 = new EnumC0952r("INT64", 2, 2, 1, enumC0893A3);
        EnumC0952r enumC0952r4 = new EnumC0952r("UINT64", 3, 3, 1, enumC0893A3);
        EnumC0893A enumC0893A4 = EnumC0893A.INT;
        EnumC0952r enumC0952r5 = new EnumC0952r("INT32", 4, 4, 1, enumC0893A4);
        EnumC0952r enumC0952r6 = new EnumC0952r("FIXED64", 5, 5, 1, enumC0893A3);
        EnumC0952r enumC0952r7 = new EnumC0952r("FIXED32", 6, 6, 1, enumC0893A4);
        EnumC0893A enumC0893A5 = EnumC0893A.BOOLEAN;
        EnumC0952r enumC0952r8 = new EnumC0952r("BOOL", 7, 7, 1, enumC0893A5);
        EnumC0893A enumC0893A6 = EnumC0893A.STRING;
        EnumC0952r enumC0952r9 = new EnumC0952r("STRING", 8, 8, 1, enumC0893A6);
        EnumC0893A enumC0893A7 = EnumC0893A.MESSAGE;
        EnumC0952r enumC0952r10 = new EnumC0952r("MESSAGE", 9, 9, 1, enumC0893A7);
        EnumC0893A enumC0893A8 = EnumC0893A.BYTE_STRING;
        EnumC0952r enumC0952r11 = new EnumC0952r("BYTES", 10, 10, 1, enumC0893A8);
        EnumC0952r enumC0952r12 = new EnumC0952r("UINT32", 11, 11, 1, enumC0893A4);
        EnumC0893A enumC0893A9 = EnumC0893A.ENUM;
        EnumC0952r enumC0952r13 = new EnumC0952r("ENUM", 12, 12, 1, enumC0893A9);
        EnumC0952r enumC0952r14 = new EnumC0952r("SFIXED32", 13, 13, 1, enumC0893A4);
        EnumC0952r enumC0952r15 = new EnumC0952r("SFIXED64", 14, 14, 1, enumC0893A3);
        EnumC0952r enumC0952r16 = new EnumC0952r("SINT32", 15, 15, 1, enumC0893A4);
        EnumC0952r enumC0952r17 = new EnumC0952r("SINT64", 16, 16, 1, enumC0893A3);
        EnumC0952r enumC0952r18 = new EnumC0952r("GROUP", 17, 17, 1, enumC0893A7);
        EnumC0952r enumC0952r19 = new EnumC0952r("DOUBLE_LIST", 18, 18, 2, enumC0893A);
        EnumC0952r enumC0952r20 = new EnumC0952r("FLOAT_LIST", 19, 19, 2, enumC0893A2);
        EnumC0952r enumC0952r21 = new EnumC0952r("INT64_LIST", 20, 20, 2, enumC0893A3);
        EnumC0952r enumC0952r22 = new EnumC0952r("UINT64_LIST", 21, 21, 2, enumC0893A3);
        EnumC0952r enumC0952r23 = new EnumC0952r("INT32_LIST", 22, 22, 2, enumC0893A4);
        EnumC0952r enumC0952r24 = new EnumC0952r("FIXED64_LIST", 23, 23, 2, enumC0893A3);
        EnumC0952r enumC0952r25 = new EnumC0952r("FIXED32_LIST", 24, 24, 2, enumC0893A4);
        EnumC0952r enumC0952r26 = new EnumC0952r("BOOL_LIST", 25, 25, 2, enumC0893A5);
        EnumC0952r enumC0952r27 = new EnumC0952r("STRING_LIST", 26, 26, 2, enumC0893A6);
        EnumC0952r enumC0952r28 = new EnumC0952r("MESSAGE_LIST", 27, 27, 2, enumC0893A7);
        EnumC0952r enumC0952r29 = new EnumC0952r("BYTES_LIST", 28, 28, 2, enumC0893A8);
        EnumC0952r enumC0952r30 = new EnumC0952r("UINT32_LIST", 29, 29, 2, enumC0893A4);
        EnumC0952r enumC0952r31 = new EnumC0952r("ENUM_LIST", 30, 30, 2, enumC0893A9);
        EnumC0952r enumC0952r32 = new EnumC0952r("SFIXED32_LIST", 31, 31, 2, enumC0893A4);
        EnumC0952r enumC0952r33 = new EnumC0952r("SFIXED64_LIST", 32, 32, 2, enumC0893A3);
        EnumC0952r enumC0952r34 = new EnumC0952r("SINT32_LIST", 33, 33, 2, enumC0893A4);
        EnumC0952r enumC0952r35 = new EnumC0952r("SINT64_LIST", 34, 34, 2, enumC0893A3);
        EnumC0952r enumC0952r36 = new EnumC0952r("DOUBLE_LIST_PACKED", 35, 35, 3, enumC0893A);
        f2644g = enumC0952r36;
        EnumC0952r enumC0952r37 = new EnumC0952r("FLOAT_LIST_PACKED", 36, 36, 3, enumC0893A2);
        EnumC0952r enumC0952r38 = new EnumC0952r("INT64_LIST_PACKED", 37, 37, 3, enumC0893A3);
        EnumC0952r enumC0952r39 = new EnumC0952r("UINT64_LIST_PACKED", 38, 38, 3, enumC0893A3);
        EnumC0952r enumC0952r40 = new EnumC0952r("INT32_LIST_PACKED", 39, 39, 3, enumC0893A4);
        EnumC0952r enumC0952r41 = new EnumC0952r("FIXED64_LIST_PACKED", 40, 40, 3, enumC0893A3);
        EnumC0952r enumC0952r42 = new EnumC0952r("FIXED32_LIST_PACKED", 41, 41, 3, enumC0893A4);
        EnumC0952r enumC0952r43 = new EnumC0952r("BOOL_LIST_PACKED", 42, 42, 3, enumC0893A5);
        EnumC0952r enumC0952r44 = new EnumC0952r("UINT32_LIST_PACKED", 43, 43, 3, enumC0893A4);
        EnumC0952r enumC0952r45 = new EnumC0952r("ENUM_LIST_PACKED", 44, 44, 3, enumC0893A9);
        EnumC0952r enumC0952r46 = new EnumC0952r("SFIXED32_LIST_PACKED", 45, 45, 3, enumC0893A4);
        EnumC0952r enumC0952r47 = new EnumC0952r("SFIXED64_LIST_PACKED", 46, 46, 3, enumC0893A3);
        EnumC0952r enumC0952r48 = new EnumC0952r("SINT32_LIST_PACKED", 47, 47, 3, enumC0893A4);
        EnumC0952r enumC0952r49 = new EnumC0952r("SINT64_LIST_PACKED", 48, 48, 3, enumC0893A3);
        f2645h = enumC0952r49;
        f2647j = new EnumC0952r[]{enumC0952r, enumC0952r2, enumC0952r3, enumC0952r4, enumC0952r5, enumC0952r6, enumC0952r7, enumC0952r8, enumC0952r9, enumC0952r10, enumC0952r11, enumC0952r12, enumC0952r13, enumC0952r14, enumC0952r15, enumC0952r16, enumC0952r17, enumC0952r18, enumC0952r19, enumC0952r20, enumC0952r21, enumC0952r22, enumC0952r23, enumC0952r24, enumC0952r25, enumC0952r26, enumC0952r27, enumC0952r28, enumC0952r29, enumC0952r30, enumC0952r31, enumC0952r32, enumC0952r33, enumC0952r34, enumC0952r35, enumC0952r36, enumC0952r37, enumC0952r38, enumC0952r39, enumC0952r40, enumC0952r41, enumC0952r42, enumC0952r43, enumC0952r44, enumC0952r45, enumC0952r46, enumC0952r47, enumC0952r48, enumC0952r49, new EnumC0952r("GROUP_LIST", 49, 49, 2, enumC0893A7), new EnumC0952r("MAP", 50, 50, 4, EnumC0893A.VOID)};
        EnumC0952r[] enumC0952rArrValues = values();
        f2646i = new EnumC0952r[enumC0952rArrValues.length];
        for (EnumC0952r enumC0952r50 : enumC0952rArrValues) {
            f2646i[enumC0952r50.f2648f] = enumC0952r50;
        }
    }

    public EnumC0952r(String str, int i3, int i4, int i5, EnumC0893A enumC0893A) {
        this.f2648f = i4;
        int iM989b = AbstractC0509j.m989b(i5);
        if (iM989b == 1 || iM989b == 3) {
            enumC0893A.getClass();
        }
        if (i5 == 1) {
            enumC0893A.ordinal();
        }
    }

    public static EnumC0952r valueOf(String str) {
        return (EnumC0952r) Enum.valueOf(EnumC0952r.class, str);
    }

    public static EnumC0952r[] values() {
        return (EnumC0952r[]) f2647j.clone();
    }

    /* JADX INFO: renamed from: a */
    public final int m2094a() {
        return this.f2648f;
    }
}
