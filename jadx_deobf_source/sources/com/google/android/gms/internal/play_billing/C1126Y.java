package com.google.android.gms.internal.play_billing;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p018E1.C0158b;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.Y */
/* JADX INFO: loaded from: classes.dex */
public final class C1126Y implements Map, Serializable {

    /* JADX INFO: renamed from: l */
    public static final C1126Y f3093l = new C1126Y(null, new Object[0], 0);

    /* JADX INFO: renamed from: f */
    public transient C1117V f3094f;

    /* JADX INFO: renamed from: g */
    public transient C1120W f3095g;

    /* JADX INFO: renamed from: h */
    public transient C1123X f3096h;

    /* JADX INFO: renamed from: i */
    public final transient Object f3097i;

    /* JADX INFO: renamed from: j */
    public final transient Object[] f3098j;

    /* JADX INFO: renamed from: k */
    public final transient int f3099k;

    public C1126Y(Object obj, Object[] objArr, int i3) {
        this.f3097i = obj;
        this.f3098j = objArr;
        this.f3099k = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r3v2, types: [int[]] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX INFO: renamed from: a */
    public static C1126Y m2408a(int i3, Object[] objArr, C0158b c0158b) {
        short[] sArr;
        char c3;
        char c4;
        ?? r6;
        ?? r4;
        ?? r42;
        int i4 = i3;
        Object[] objArrCopyOf = objArr;
        if (i4 == 0) {
            return f3093l;
        }
        int i5 = 1;
        C1067E c1067e = null;
        ?? r43 = 0;
        C1067E c1067e2 = null;
        C1067E c1067e3 = null;
        if (i4 == 1) {
            Objects.requireNonNull(objArrCopyOf[0]);
            Objects.requireNonNull(objArrCopyOf[1]);
            return new C1126Y(null, objArrCopyOf, 1);
        }
        AbstractC1154f1.m2490t(i4, objArrCopyOf.length >> 1);
        int iM2335m = AbstractC1079I.m2335m(i3);
        if (i4 == 1) {
            Objects.requireNonNull(objArrCopyOf[0]);
            Objects.requireNonNull(objArrCopyOf[1]);
            i4 = 1;
            c3 = 1;
            c4 = 2;
        } else {
            int i6 = iM2335m - 1;
            byte b3 = -1;
            if (iM2335m <= 128) {
                byte[] bArr = new byte[iM2335m];
                Arrays.fill(bArr, (byte) -1);
                int i7 = 0;
                int i8 = 0;
                while (i7 < i4) {
                    int i9 = i8 + i8;
                    int i10 = i7 + i7;
                    Object obj = objArrCopyOf[i10];
                    Objects.requireNonNull(obj);
                    Object obj2 = objArrCopyOf[i10 ^ i5];
                    Objects.requireNonNull(obj2);
                    int iM2475b = AbstractC1154f1.m2475b(obj.hashCode());
                    while (true) {
                        int i11 = iM2475b & i6;
                        int i12 = bArr[i11] & 255;
                        if (i12 == 255) {
                            bArr[i11] = (byte) i9;
                            if (i8 < i7) {
                                objArrCopyOf[i9] = obj;
                                objArrCopyOf[i9 ^ 1] = obj2;
                            }
                            i8++;
                        } else {
                            if (obj.equals(objArrCopyOf[i12 == true ? 1 : 0])) {
                                int i13 = ~i12;
                                Object obj3 = objArrCopyOf[i13 == true ? 1 : 0];
                                Objects.requireNonNull(obj3);
                                c1067e2 = new C1067E(obj, obj2, obj3);
                                objArrCopyOf[i13 == true ? 1 : 0] = obj2;
                                break;
                            }
                            iM2475b = i11 + 1;
                        }
                    }
                    i7++;
                    i5 = 1;
                }
                if (i8 == i4) {
                    r4 = bArr;
                } else {
                    r42 = new Object[]{bArr, Integer.valueOf(i8), c1067e2};
                    c4 = 2;
                    c3 = 1;
                    r43 = r42;
                }
            } else {
                if (iM2335m <= 32768) {
                    sArr = new short[iM2335m];
                    Arrays.fill(sArr, (short) -1);
                    int i14 = 0;
                    for (int i15 = 0; i15 < i4; i15++) {
                        int i16 = i14 + i14;
                        int i17 = i15 + i15;
                        Object obj4 = objArrCopyOf[i17];
                        Objects.requireNonNull(obj4);
                        Object obj5 = objArrCopyOf[i17 ^ 1];
                        Objects.requireNonNull(obj5);
                        int iM2475b2 = AbstractC1154f1.m2475b(obj4.hashCode());
                        while (true) {
                            int i18 = iM2475b2 & i6;
                            char c5 = (char) sArr[i18];
                            if (c5 == 65535) {
                                sArr[i18] = (short) i16;
                                if (i14 < i15) {
                                    objArrCopyOf[i16] = obj4;
                                    objArrCopyOf[i16 ^ 1] = obj5;
                                }
                                i14++;
                            } else {
                                if (obj4.equals(objArrCopyOf[c5])) {
                                    int i19 = c5 ^ 1;
                                    Object obj6 = objArrCopyOf[i19 == true ? 1 : 0];
                                    Objects.requireNonNull(obj6);
                                    C1067E c1067e4 = new C1067E(obj4, obj5, obj6);
                                    objArrCopyOf[i19 == true ? 1 : 0] = obj5;
                                    c1067e3 = c1067e4;
                                    break;
                                }
                                iM2475b2 = i18 + 1;
                            }
                        }
                    }
                    if (i14 != i4) {
                        Integer numValueOf = Integer.valueOf(i14);
                        c3 = 1;
                        c4 = 2;
                        r6 = new Object[]{sArr, numValueOf, c1067e3};
                        r43 = r6;
                    }
                    r4 = sArr;
                } else {
                    int i20 = 1;
                    sArr = new int[iM2335m];
                    Arrays.fill((int[]) sArr, -1);
                    int i21 = 0;
                    int i22 = 0;
                    while (i21 < i4) {
                        int i23 = i22 + i22;
                        int i24 = i21 + i21;
                        Object obj7 = objArrCopyOf[i24];
                        Objects.requireNonNull(obj7);
                        Object obj8 = objArrCopyOf[i24 ^ i20];
                        Objects.requireNonNull(obj8);
                        int iM2475b3 = AbstractC1154f1.m2475b(obj7.hashCode());
                        while (true) {
                            int i25 = iM2475b3 & i6;
                            ?? r15 = sArr[i25];
                            if (r15 == b3) {
                                sArr[i25] = i23;
                                if (i22 < i21) {
                                    objArrCopyOf[i23] = obj7;
                                    objArrCopyOf[i23 ^ 1] = obj8;
                                }
                                i22++;
                            } else {
                                if (obj7.equals(objArrCopyOf[r15])) {
                                    int i26 = r15 ^ 1;
                                    Object obj9 = objArrCopyOf[i26 == true ? 1 : 0];
                                    Objects.requireNonNull(obj9);
                                    C1067E c1067e5 = new C1067E(obj7, obj8, obj9);
                                    objArrCopyOf[i26 == true ? 1 : 0] = obj8;
                                    c1067e = c1067e5;
                                    break;
                                }
                                iM2475b3 = i25 + 1;
                                b3 = -1;
                            }
                        }
                        i21++;
                        i20 = 1;
                        b3 = -1;
                    }
                    if (i22 != i4) {
                        c3 = 1;
                        c4 = 2;
                        r6 = new Object[]{sArr, Integer.valueOf(i22), c1067e};
                        r43 = r6;
                    }
                    r4 = sArr;
                }
                c3 = 1;
                r43 = r42;
            }
            c4 = 2;
            r42 = r4;
            c3 = 1;
            r43 = r42;
        }
        boolean z3 = r43 instanceof Object[];
        ?? r44 = r43;
        if (z3) {
            Object[] objArr2 = (Object[]) r43;
            C1067E c1067e6 = (C1067E) objArr2[c4];
            if (c0158b == null) {
                throw c1067e6.m2290a();
            }
            c0158b.f252c = c1067e6;
            Object obj10 = objArr2[0];
            int iIntValue = ((Integer) objArr2[c3]).intValue();
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue + iIntValue);
            r44 = obj10;
            i4 = iIntValue;
        }
        return new C1126Y(r44, objArrCopyOf, i4);
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        C1123X c1123x = this.f3096h;
        if (c1123x == null) {
            c1123x = new C1123X(this.f3098j, 1, this.f3099k);
            this.f3096h = c1123x;
        }
        return c1123x.contains(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        C1117V c1117v = this.f3094f;
        if (c1117v != null) {
            return c1117v;
        }
        C1117V c1117v2 = new C1117V(this, this.f3098j, this.f3099k);
        this.f3094f = c1117v2;
        return c1117v2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0003  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0003 A[EDGE_INSN: B:44:0x0003->B:4:0x0003 BREAK  A[LOOP:0: B:16:0x0038->B:22:0x004e], EDGE_INSN: B:46:0x0003->B:4:0x0003 BREAK  A[LOOP:1: B:26:0x0063->B:32:0x007a], EDGE_INSN: B:48:0x0003->B:4:0x0003 BREAK  A[LOOP:2: B:34:0x0089->B:43:0x00a0]] */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object get(java.lang.Object r10) {
        /*
            r9 = this;
            r0 = 0
            if (r10 != 0) goto L6
        L3:
            r10 = r0
            goto L9c
        L6:
            r1 = 1
            int r2 = r9.f3099k
            java.lang.Object[] r3 = r9.f3098j
            if (r2 != r1) goto L20
            r2 = 0
            r2 = r3[r2]
            java.util.Objects.requireNonNull(r2)
            boolean r10 = r2.equals(r10)
            if (r10 == 0) goto L3
            r10 = r3[r1]
            java.util.Objects.requireNonNull(r10)
            goto L9c
        L20:
            java.lang.Object r2 = r9.f3097i
            if (r2 != 0) goto L25
            goto L3
        L25:
            boolean r4 = r2 instanceof byte[]
            r5 = -1
            if (r4 == 0) goto L51
            r4 = r2
            byte[] r4 = (byte[]) r4
            int r2 = r4.length
            int r6 = r2 + (-1)
            int r2 = r10.hashCode()
            int r2 = com.google.android.gms.internal.play_billing.AbstractC1154f1.m2475b(r2)
        L38:
            r2 = r2 & r6
            r5 = r4[r2]
            r7 = 255(0xff, float:3.57E-43)
            r5 = r5 & r7
            if (r5 != r7) goto L41
            goto L3
        L41:
            r7 = r3[r5]
            boolean r7 = r10.equals(r7)
            if (r7 == 0) goto L4e
            r10 = r5 ^ 1
            r10 = r3[r10]
            goto L9c
        L4e:
            int r2 = r2 + 1
            goto L38
        L51:
            boolean r4 = r2 instanceof short[]
            if (r4 == 0) goto L7d
            r4 = r2
            short[] r4 = (short[]) r4
            int r2 = r4.length
            int r6 = r2 + (-1)
            int r2 = r10.hashCode()
            int r2 = com.google.android.gms.internal.play_billing.AbstractC1154f1.m2475b(r2)
        L63:
            r2 = r2 & r6
            short r5 = r4[r2]
            char r5 = (char) r5
            r7 = 65535(0xffff, float:9.1834E-41)
            if (r5 != r7) goto L6d
            goto L3
        L6d:
            r7 = r3[r5]
            boolean r7 = r10.equals(r7)
            if (r7 == 0) goto L7a
            r10 = r5 ^ 1
            r10 = r3[r10]
            goto L9c
        L7a:
            int r2 = r2 + 1
            goto L63
        L7d:
            int[] r2 = (int[]) r2
            int r4 = r2.length
            int r4 = r4 + r5
            int r6 = r10.hashCode()
            int r6 = com.google.android.gms.internal.play_billing.AbstractC1154f1.m2475b(r6)
        L89:
            r6 = r6 & r4
            r7 = r2[r6]
            if (r7 != r5) goto L90
            goto L3
        L90:
            r8 = r3[r7]
            boolean r8 = r10.equals(r8)
            if (r8 == 0) goto La0
            r10 = r7 ^ 1
            r10 = r3[r10]
        L9c:
            if (r10 != 0) goto L9f
            return r0
        L9f:
            return r10
        La0:
            int r6 = r6 + 1
            goto L89
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.C1126Y.get(java.lang.Object):java.lang.Object");
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        C1117V c1117v = this.f3094f;
        if (c1117v == null) {
            c1117v = new C1117V(this, this.f3098j, this.f3099k);
            this.f3094f = c1117v;
        }
        Iterator it = c1117v.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C1120W c1120w = this.f3095g;
        if (c1120w != null) {
            return c1120w;
        }
        C1120W c1120w2 = new C1120W(this, new C1123X(this.f3098j, 0, this.f3099k));
        this.f3095g = c1120w2;
        return c1120w2;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final int size() {
        return this.f3099k;
    }

    public final String toString() {
        int i3 = this.f3099k;
        AbstractC1154f1.m2481j("size", i3);
        StringBuilder sb = new StringBuilder((int) Math.min(((long) i3) * 8, 1073741824L));
        sb.append('{');
        boolean z3 = true;
        for (Map.Entry entry : (C1117V) entrySet()) {
            if (!z3) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z3 = false;
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        C1123X c1123x = this.f3096h;
        if (c1123x != null) {
            return c1123x;
        }
        C1123X c1123x2 = new C1123X(this.f3098j, 1, this.f3099k);
        this.f3096h = c1123x2;
        return c1123x2;
    }
}
