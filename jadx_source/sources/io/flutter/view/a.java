package io.flutter.view;

import android.opengl.Matrix;
import android.os.Build;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a implements S1.j, S1.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f3948a;

    public /* synthetic */ a(Object obj) {
        this.f3948a = obj;
    }

    public void a(ByteBuffer byteBuffer, String[] strArr, ByteBuffer[] byteBufferArr) {
        int i3;
        io.flutter.plugin.platform.j jVar;
        ArrayList arrayList;
        int i4;
        f fVar;
        int i5;
        int i6;
        f fVar2;
        String str;
        float f2;
        float f3;
        View viewN;
        Integer num;
        g gVar;
        View viewN2;
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        for (ByteBuffer byteBuffer2 : byteBufferArr) {
            byteBuffer2.order(ByteOrder.LITTLE_ENDIAN);
        }
        g gVar2 = (g) this.f3948a;
        gVar2.getClass();
        ArrayList<f> arrayList2 = new ArrayList();
        while (true) {
            boolean zHasRemaining = byteBuffer.hasRemaining();
            i3 = 14;
            jVar = gVar2.e;
            if (!zHasRemaining) {
                break;
            }
            f fVarC = gVar2.c(byteBuffer.getInt());
            fVarC.f3985E = true;
            fVarC.K = fVarC.f4024r;
            fVarC.f3991L = fVarC.f4022p;
            fVarC.f3986F = fVarC.f4010c;
            fVarC.f3987G = fVarC.f4011d;
            fVarC.f3988H = fVarC.f4013g;
            fVarC.f3989I = fVarC.f4014h;
            fVarC.f3990J = fVarC.f4018l;
            fVarC.f4010c = byteBuffer.getLong();
            fVarC.f4011d = byteBuffer.getInt();
            fVarC.e = byteBuffer.getInt();
            fVarC.f4012f = byteBuffer.getInt();
            fVarC.f4013g = byteBuffer.getInt();
            fVarC.f4014h = byteBuffer.getInt();
            fVarC.f4015i = byteBuffer.getInt();
            fVarC.f4016j = byteBuffer.getInt();
            fVarC.f4017k = byteBuffer.getInt();
            fVarC.f4018l = byteBuffer.getFloat();
            fVarC.f4019m = byteBuffer.getFloat();
            fVarC.f4020n = byteBuffer.getFloat();
            fVarC.f4021o = g.d(byteBuffer, strArr);
            fVarC.f4022p = g.d(byteBuffer, strArr);
            fVarC.f4023q = f.C(byteBuffer, byteBufferArr);
            fVarC.f4024r = g.d(byteBuffer, strArr);
            fVarC.f4025s = f.C(byteBuffer, byteBufferArr);
            fVarC.f4026t = g.d(byteBuffer, strArr);
            fVarC.f4027u = f.C(byteBuffer, byteBufferArr);
            fVarC.f4028v = g.d(byteBuffer, strArr);
            fVarC.w = f.C(byteBuffer, byteBufferArr);
            fVarC.f4029x = g.d(byteBuffer, strArr);
            fVarC.f4030y = f.C(byteBuffer, byteBufferArr);
            fVarC.f4031z = g.d(byteBuffer, strArr);
            fVarC.f3981A = g.d(byteBuffer, strArr);
            fVarC.f3982B = g.d(byteBuffer, strArr);
            fVarC.f3983C = byteBuffer.getInt();
            byteBuffer.getInt();
            fVarC.f3992M = byteBuffer.getFloat();
            fVarC.f3993N = byteBuffer.getFloat();
            fVarC.f3994O = byteBuffer.getFloat();
            fVarC.f3995P = byteBuffer.getFloat();
            if (fVarC.f3996Q == null) {
                fVarC.f3996Q = new float[16];
            }
            for (int i7 = 0; i7 < 16; i7++) {
                fVarC.f3996Q[i7] = byteBuffer.getFloat();
            }
            fVarC.f4003X = true;
            fVarC.f4005Z = true;
            int i8 = byteBuffer.getInt();
            ArrayList arrayList3 = fVarC.f3998S;
            arrayList3.clear();
            ArrayList arrayList4 = fVarC.f3999T;
            arrayList4.clear();
            int i9 = 0;
            while (true) {
                gVar = fVarC.f4006a;
                if (i9 >= i8) {
                    break;
                }
                f fVarC2 = gVar.c(byteBuffer.getInt());
                fVarC2.f3997R = fVarC;
                arrayList3.add(fVarC2);
                i9++;
            }
            for (int i10 = 0; i10 < i8; i10++) {
                f fVarC3 = gVar.c(byteBuffer.getInt());
                fVarC3.f3997R = fVarC;
                arrayList4.add(fVarC3);
            }
            int i11 = byteBuffer.getInt();
            if (i11 == 0) {
                fVarC.f4000U = null;
            } else {
                ArrayList arrayList5 = fVarC.f4000U;
                if (arrayList5 == null) {
                    fVarC.f4000U = new ArrayList(i11);
                } else {
                    arrayList5.clear();
                }
                for (int i12 = 0; i12 < i11; i12++) {
                    e eVarB = gVar.b(byteBuffer.getInt());
                    int i13 = eVarB.f3979c;
                    if (i13 == 1) {
                        fVarC.f4001V = eVarB;
                    } else if (i13 == 2) {
                        fVarC.f4002W = eVarB;
                    } else {
                        fVarC.f4000U.add(eVarB);
                    }
                    fVarC.f4000U.add(eVarB);
                }
            }
            if (!fVarC.D(14)) {
                if (fVarC.D(6)) {
                    gVar2.f4045n = fVarC;
                }
                if (fVarC.f3985E) {
                    arrayList2.add(fVarC);
                }
                int i14 = fVarC.f4015i;
                if (i14 != -1 && !jVar.k(i14) && (viewN2 = jVar.n(fVarC.f4015i)) != null) {
                    viewN2.setImportantForAccessibility(0);
                }
            }
        }
        HashSet hashSet = new HashSet();
        HashMap map = gVar2.f4038g;
        f fVar3 = (f) map.get(0);
        ArrayList arrayList6 = new ArrayList();
        if (fVar3 != null) {
            float[] fArr = new float[16];
            Matrix.setIdentityM(fArr, 0);
            fVar3.H(fArr, hashSet, false);
            fVar3.z(arrayList6);
        }
        Iterator it = arrayList6.iterator();
        f fVar4 = null;
        while (true) {
            boolean zHasNext = it.hasNext();
            arrayList = gVar2.f4048q;
            if (!zHasNext) {
                break;
            }
            f fVar5 = (f) it.next();
            if (!arrayList.contains(Integer.valueOf(fVar5.f4008b))) {
                fVar4 = fVar5;
            }
        }
        if (fVar4 == null && !arrayList6.isEmpty()) {
            fVar4 = (f) arrayList6.get(arrayList6.size() - 1);
        }
        if (fVar4 != null && (fVar4.f4008b != gVar2.f4049r || arrayList6.size() != arrayList.size())) {
            gVar2.f4049r = fVar4.f4008b;
            String strB = fVar4.B();
            if (strB == null) {
                strB = " ";
            }
            if (Build.VERSION.SDK_INT >= 28) {
                gVar2.f4033a.setAccessibilityPaneTitle(strB);
            } else {
                AccessibilityEvent accessibilityEventE = gVar2.e(fVar4.f4008b, 32);
                accessibilityEventE.getText().add(strB);
                gVar2.i(accessibilityEventE);
            }
        }
        arrayList.clear();
        Iterator it2 = arrayList6.iterator();
        while (it2.hasNext()) {
            arrayList.add(Integer.valueOf(((f) it2.next()).f4008b));
        }
        Iterator it3 = map.entrySet().iterator();
        while (true) {
            i4 = 4;
            if (!it3.hasNext()) {
                break;
            }
            f fVar6 = (f) ((Map.Entry) it3.next()).getValue();
            if (!hashSet.contains(fVar6)) {
                fVar6.f3997R = null;
                if (fVar6.f4015i != -1 && (num = gVar2.f4041j) != null && gVar2.f4036d.platformViewOfNode(num.intValue()) == jVar.n(fVar6.f4015i)) {
                    gVar2.h(gVar2.f4041j.intValue(), 65536);
                    gVar2.f4041j = null;
                }
                int i15 = fVar6.f4015i;
                if (i15 != -1 && (viewN = jVar.n(i15)) != null) {
                    viewN.setImportantForAccessibility(4);
                }
                f fVar7 = gVar2.f4040i;
                if (fVar7 == fVar6) {
                    gVar2.h(fVar7.f4008b, 65536);
                    gVar2.f4040i = null;
                }
                if (gVar2.f4045n == fVar6) {
                    gVar2.f4045n = null;
                }
                if (gVar2.f4047p == fVar6) {
                    gVar2.f4047p = null;
                }
                it3.remove();
            }
        }
        int i16 = 2048;
        int i17 = 0;
        AccessibilityEvent accessibilityEventE2 = gVar2.e(0, 2048);
        accessibilityEventE2.setContentChangeTypes(1);
        gVar2.i(accessibilityEventE2);
        for (f fVar8 : arrayList2) {
            if (!Float.isNaN(fVar8.f4018l) && !Float.isNaN(fVar8.f3990J) && fVar8.f3990J != fVar8.f4018l) {
                AccessibilityEvent accessibilityEventE3 = gVar2.e(fVar8.f4008b, 4096);
                float f4 = fVar8.f4018l;
                float f5 = fVar8.f4019m;
                if (Float.isInfinite(f5)) {
                    if (f4 > 70000.0f) {
                        f4 = 70000.0f;
                    }
                    f5 = 100000.0f;
                }
                if (Float.isInfinite(fVar8.f4020n)) {
                    f2 = f5 + 100000.0f;
                    if (f4 < -70000.0f) {
                        f4 = -70000.0f;
                    }
                    f3 = f4 + 100000.0f;
                } else {
                    float f6 = fVar8.f4020n;
                    f2 = f5 - f6;
                    f3 = f4 - f6;
                }
                if (f.y(fVar8, d.f3961k) || f.y(fVar8, d.f3962l)) {
                    accessibilityEventE3.setScrollY((int) f3);
                    accessibilityEventE3.setMaxScrollY((int) f2);
                } else if (f.y(fVar8, d.f3959i) || f.y(fVar8, d.f3960j)) {
                    accessibilityEventE3.setScrollX((int) f3);
                    accessibilityEventE3.setMaxScrollX((int) f2);
                }
                int i18 = fVar8.f4016j;
                if (i18 > 0) {
                    accessibilityEventE3.setItemCount(i18);
                    accessibilityEventE3.setFromIndex(fVar8.f4017k);
                    Iterator it4 = fVar8.f3999T.iterator();
                    int i19 = i17;
                    while (it4.hasNext()) {
                        if (!((f) it4.next()).D(i3)) {
                            i19++;
                        }
                    }
                    accessibilityEventE3.setToIndex((fVar8.f4017k + i19) - 1);
                }
                gVar2.i(accessibilityEventE3);
            }
            if (fVar8.D(16) && (((str = fVar8.f4022p) != null || fVar8.f3991L != null) && (str == null || !str.equals(fVar8.f3991L)))) {
                AccessibilityEvent accessibilityEventE4 = gVar2.e(fVar8.f4008b, i16);
                accessibilityEventE4.setContentChangeTypes(1);
                gVar2.i(accessibilityEventE4);
            }
            f fVar9 = gVar2.f4040i;
            if (fVar9 != null && fVar9.f4008b == fVar8.f4008b && (fVar8.f3986F & ((long) A2.h.f(3))) == 0 && fVar8.D(3)) {
                AccessibilityEvent accessibilityEventE5 = gVar2.e(fVar8.f4008b, i4);
                accessibilityEventE5.getText().add(fVar8.f4022p);
                gVar2.i(accessibilityEventE5);
            }
            f fVar10 = gVar2.f4045n;
            if (fVar10 != null && (i5 = fVar10.f4008b) == (i6 = fVar8.f4008b) && ((fVar2 = gVar2.f4046o) == null || fVar2.f4008b != i5)) {
                gVar2.f4046o = fVar10;
                gVar2.i(gVar2.e(i6, 8));
            } else if (fVar10 == null) {
                gVar2.f4046o = null;
            }
            f fVar11 = gVar2.f4045n;
            if (fVar11 != null && fVar11.f4008b == fVar8.f4008b && (fVar8.f3986F & ((long) A2.h.f(5))) != 0 && fVar8.D(5) && ((fVar = gVar2.f4040i) == null || fVar.f4008b == gVar2.f4045n.f4008b)) {
                String str2 = fVar8.K;
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = fVar8.f4024r;
                String str4 = str3 != null ? str3 : "";
                AccessibilityEvent accessibilityEventE6 = gVar2.e(fVar8.f4008b, 16);
                accessibilityEventE6.setBeforeText(str2);
                accessibilityEventE6.getText().add(str4);
                int i20 = 0;
                while (i20 < str2.length() && i20 < str4.length() && str2.charAt(i20) == str4.charAt(i20)) {
                    i20++;
                }
                if (i20 < str2.length() || i20 < str4.length()) {
                    accessibilityEventE6.setFromIndex(i20);
                    int length = str2.length() - 1;
                    int length2 = str4.length() - 1;
                    while (length >= i20 && length2 >= i20 && str2.charAt(length) == str4.charAt(length2)) {
                        length--;
                        length2--;
                    }
                    accessibilityEventE6.setRemovedCount((length - i20) + 1);
                    accessibilityEventE6.setAddedCount((length2 - i20) + 1);
                } else {
                    accessibilityEventE6 = null;
                }
                if (accessibilityEventE6 != null) {
                    gVar2.i(accessibilityEventE6);
                }
                if (fVar8.f3988H != fVar8.f4013g || fVar8.f3989I != fVar8.f4014h) {
                    AccessibilityEvent accessibilityEventE7 = gVar2.e(fVar8.f4008b, 8192);
                    accessibilityEventE7.getText().add(str4);
                    accessibilityEventE7.setFromIndex(fVar8.f4013g);
                    accessibilityEventE7.setToIndex(fVar8.f4014h);
                    accessibilityEventE7.setItemCount(str4.length());
                    gVar2.i(accessibilityEventE7);
                }
            }
            i16 = 2048;
            i17 = 0;
            i4 = 4;
            i3 = 14;
        }
    }
}
