package com.google.crypto.tink.shaded.protobuf;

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
/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.r */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1293r {

    /* JADX INFO: renamed from: g */
    public static final EnumC1293r f3389g;

    /* JADX INFO: renamed from: h */
    public static final EnumC1293r f3390h;

    /* JADX INFO: renamed from: i */
    public static final EnumC1293r[] f3391i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ EnumC1293r[] f3392j;

    /* JADX INFO: renamed from: f */
    public final int f3393f;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC1293r EF0;

    static {
        EnumC1237D enumC1237D = EnumC1237D.DOUBLE;
        EnumC1293r enumC1293r = new EnumC1293r("DOUBLE", 0, 0, 1, enumC1237D);
        EnumC1237D enumC1237D2 = EnumC1237D.FLOAT;
        EnumC1293r enumC1293r2 = new EnumC1293r("FLOAT", 1, 1, 1, enumC1237D2);
        EnumC1237D enumC1237D3 = EnumC1237D.LONG;
        EnumC1293r enumC1293r3 = new EnumC1293r("INT64", 2, 2, 1, enumC1237D3);
        EnumC1293r enumC1293r4 = new EnumC1293r("UINT64", 3, 3, 1, enumC1237D3);
        EnumC1237D enumC1237D4 = EnumC1237D.INT;
        EnumC1293r enumC1293r5 = new EnumC1293r("INT32", 4, 4, 1, enumC1237D4);
        EnumC1293r enumC1293r6 = new EnumC1293r("FIXED64", 5, 5, 1, enumC1237D3);
        EnumC1293r enumC1293r7 = new EnumC1293r("FIXED32", 6, 6, 1, enumC1237D4);
        EnumC1237D enumC1237D5 = EnumC1237D.BOOLEAN;
        EnumC1293r enumC1293r8 = new EnumC1293r("BOOL", 7, 7, 1, enumC1237D5);
        EnumC1237D enumC1237D6 = EnumC1237D.STRING;
        EnumC1293r enumC1293r9 = new EnumC1293r("STRING", 8, 8, 1, enumC1237D6);
        EnumC1237D enumC1237D7 = EnumC1237D.MESSAGE;
        EnumC1293r enumC1293r10 = new EnumC1293r("MESSAGE", 9, 9, 1, enumC1237D7);
        EnumC1237D enumC1237D8 = EnumC1237D.BYTE_STRING;
        EnumC1293r enumC1293r11 = new EnumC1293r("BYTES", 10, 10, 1, enumC1237D8);
        EnumC1293r enumC1293r12 = new EnumC1293r("UINT32", 11, 11, 1, enumC1237D4);
        EnumC1237D enumC1237D9 = EnumC1237D.ENUM;
        EnumC1293r enumC1293r13 = new EnumC1293r("ENUM", 12, 12, 1, enumC1237D9);
        EnumC1293r enumC1293r14 = new EnumC1293r("SFIXED32", 13, 13, 1, enumC1237D4);
        EnumC1293r enumC1293r15 = new EnumC1293r("SFIXED64", 14, 14, 1, enumC1237D3);
        EnumC1293r enumC1293r16 = new EnumC1293r("SINT32", 15, 15, 1, enumC1237D4);
        EnumC1293r enumC1293r17 = new EnumC1293r("SINT64", 16, 16, 1, enumC1237D3);
        EnumC1293r enumC1293r18 = new EnumC1293r("GROUP", 17, 17, 1, enumC1237D7);
        EnumC1293r enumC1293r19 = new EnumC1293r("DOUBLE_LIST", 18, 18, 2, enumC1237D);
        EnumC1293r enumC1293r20 = new EnumC1293r("FLOAT_LIST", 19, 19, 2, enumC1237D2);
        EnumC1293r enumC1293r21 = new EnumC1293r("INT64_LIST", 20, 20, 2, enumC1237D3);
        EnumC1293r enumC1293r22 = new EnumC1293r("UINT64_LIST", 21, 21, 2, enumC1237D3);
        EnumC1293r enumC1293r23 = new EnumC1293r("INT32_LIST", 22, 22, 2, enumC1237D4);
        EnumC1293r enumC1293r24 = new EnumC1293r("FIXED64_LIST", 23, 23, 2, enumC1237D3);
        EnumC1293r enumC1293r25 = new EnumC1293r("FIXED32_LIST", 24, 24, 2, enumC1237D4);
        EnumC1293r enumC1293r26 = new EnumC1293r("BOOL_LIST", 25, 25, 2, enumC1237D5);
        EnumC1293r enumC1293r27 = new EnumC1293r("STRING_LIST", 26, 26, 2, enumC1237D6);
        EnumC1293r enumC1293r28 = new EnumC1293r("MESSAGE_LIST", 27, 27, 2, enumC1237D7);
        EnumC1293r enumC1293r29 = new EnumC1293r("BYTES_LIST", 28, 28, 2, enumC1237D8);
        EnumC1293r enumC1293r30 = new EnumC1293r("UINT32_LIST", 29, 29, 2, enumC1237D4);
        EnumC1293r enumC1293r31 = new EnumC1293r("ENUM_LIST", 30, 30, 2, enumC1237D9);
        EnumC1293r enumC1293r32 = new EnumC1293r("SFIXED32_LIST", 31, 31, 2, enumC1237D4);
        EnumC1293r enumC1293r33 = new EnumC1293r("SFIXED64_LIST", 32, 32, 2, enumC1237D3);
        EnumC1293r enumC1293r34 = new EnumC1293r("SINT32_LIST", 33, 33, 2, enumC1237D4);
        EnumC1293r enumC1293r35 = new EnumC1293r("SINT64_LIST", 34, 34, 2, enumC1237D3);
        EnumC1293r enumC1293r36 = new EnumC1293r("DOUBLE_LIST_PACKED", 35, 35, 3, enumC1237D);
        f3389g = enumC1293r36;
        EnumC1293r enumC1293r37 = new EnumC1293r("FLOAT_LIST_PACKED", 36, 36, 3, enumC1237D2);
        EnumC1293r enumC1293r38 = new EnumC1293r("INT64_LIST_PACKED", 37, 37, 3, enumC1237D3);
        EnumC1293r enumC1293r39 = new EnumC1293r("UINT64_LIST_PACKED", 38, 38, 3, enumC1237D3);
        EnumC1293r enumC1293r40 = new EnumC1293r("INT32_LIST_PACKED", 39, 39, 3, enumC1237D4);
        EnumC1293r enumC1293r41 = new EnumC1293r("FIXED64_LIST_PACKED", 40, 40, 3, enumC1237D3);
        EnumC1293r enumC1293r42 = new EnumC1293r("FIXED32_LIST_PACKED", 41, 41, 3, enumC1237D4);
        EnumC1293r enumC1293r43 = new EnumC1293r("BOOL_LIST_PACKED", 42, 42, 3, enumC1237D5);
        EnumC1293r enumC1293r44 = new EnumC1293r("UINT32_LIST_PACKED", 43, 43, 3, enumC1237D4);
        EnumC1293r enumC1293r45 = new EnumC1293r("ENUM_LIST_PACKED", 44, 44, 3, enumC1237D9);
        EnumC1293r enumC1293r46 = new EnumC1293r("SFIXED32_LIST_PACKED", 45, 45, 3, enumC1237D4);
        EnumC1293r enumC1293r47 = new EnumC1293r("SFIXED64_LIST_PACKED", 46, 46, 3, enumC1237D3);
        EnumC1293r enumC1293r48 = new EnumC1293r("SINT32_LIST_PACKED", 47, 47, 3, enumC1237D4);
        EnumC1293r enumC1293r49 = new EnumC1293r("SINT64_LIST_PACKED", 48, 48, 3, enumC1237D3);
        f3390h = enumC1293r49;
        f3392j = new EnumC1293r[]{enumC1293r, enumC1293r2, enumC1293r3, enumC1293r4, enumC1293r5, enumC1293r6, enumC1293r7, enumC1293r8, enumC1293r9, enumC1293r10, enumC1293r11, enumC1293r12, enumC1293r13, enumC1293r14, enumC1293r15, enumC1293r16, enumC1293r17, enumC1293r18, enumC1293r19, enumC1293r20, enumC1293r21, enumC1293r22, enumC1293r23, enumC1293r24, enumC1293r25, enumC1293r26, enumC1293r27, enumC1293r28, enumC1293r29, enumC1293r30, enumC1293r31, enumC1293r32, enumC1293r33, enumC1293r34, enumC1293r35, enumC1293r36, enumC1293r37, enumC1293r38, enumC1293r39, enumC1293r40, enumC1293r41, enumC1293r42, enumC1293r43, enumC1293r44, enumC1293r45, enumC1293r46, enumC1293r47, enumC1293r48, enumC1293r49, new EnumC1293r("GROUP_LIST", 49, 49, 2, enumC1237D7), new EnumC1293r("MAP", 50, 50, 4, EnumC1237D.VOID)};
        EnumC1293r[] enumC1293rArrValues = values();
        f3391i = new EnumC1293r[enumC1293rArrValues.length];
        for (EnumC1293r enumC1293r50 : enumC1293rArrValues) {
            f3391i[enumC1293r50.f3393f] = enumC1293r50;
        }
    }

    public EnumC1293r(String str, int i3, int i4, int i5, EnumC1237D enumC1237D) {
        this.f3393f = i4;
        int iM989b = AbstractC0509j.m989b(i5);
        if (iM989b == 1 || iM989b == 3) {
            enumC1237D.getClass();
        }
        if (i5 == 1) {
            enumC1237D.ordinal();
        }
    }

    public static EnumC1293r valueOf(String str) {
        return (EnumC1293r) Enum.valueOf(EnumC1293r.class, str);
    }

    public static EnumC1293r[] values() {
        return (EnumC1293r[]) f3392j.clone();
    }

    /* JADX INFO: renamed from: a */
    public final int m2908a() {
        return this.f3393f;
    }
}
