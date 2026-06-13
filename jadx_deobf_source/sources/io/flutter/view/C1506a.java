package io.flutter.view;

import android.opengl.Matrix;
import android.os.Build;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import io.flutter.plugin.platform.InterfaceC1488j;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import p003A2.AbstractC0010h;
import p069S1.InterfaceC0711j;
import p069S1.InterfaceC0712k;

/* JADX INFO: renamed from: io.flutter.view.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1506a implements InterfaceC0711j, InterfaceC0712k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f4128a;

    public /* synthetic */ C1506a(Object obj) {
        this.f4128a = obj;
    }

    /* JADX INFO: renamed from: a */
    public void m3185a(ByteBuffer byteBuffer, String[] strArr, ByteBuffer[] byteBufferArr) {
        int i3;
        InterfaceC1488j interfaceC1488j;
        ArrayList arrayList;
        int i4;
        C1511f c1511f;
        int i5;
        int i6;
        C1511f c1511f2;
        String str;
        float f2;
        float f3;
        View viewMo2228n;
        Integer num;
        C1512g c1512g;
        View viewMo2228n2;
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        for (ByteBuffer byteBuffer2 : byteBufferArr) {
            byteBuffer2.order(ByteOrder.LITTLE_ENDIAN);
        }
        C1512g c1512g2 = (C1512g) this.f4128a;
        c1512g2.getClass();
        ArrayList<C1511f> arrayList2 = new ArrayList();
        while (true) {
            boolean zHasRemaining = byteBuffer.hasRemaining();
            i3 = 14;
            interfaceC1488j = c1512g2.f4222e;
            if (!zHasRemaining) {
                break;
            }
            C1511f c1511fM3226c = c1512g2.m3226c(byteBuffer.getInt());
            c1511fM3226c.f4167E = true;
            c1511fM3226c.f4173K = c1511fM3226c.f4208r;
            c1511fM3226c.f4174L = c1511fM3226c.f4206p;
            c1511fM3226c.f4168F = c1511fM3226c.f4193c;
            c1511fM3226c.f4169G = c1511fM3226c.f4194d;
            c1511fM3226c.f4170H = c1511fM3226c.f4197g;
            c1511fM3226c.f4171I = c1511fM3226c.f4198h;
            c1511fM3226c.f4172J = c1511fM3226c.f4202l;
            c1511fM3226c.f4193c = byteBuffer.getLong();
            c1511fM3226c.f4194d = byteBuffer.getInt();
            c1511fM3226c.f4195e = byteBuffer.getInt();
            c1511fM3226c.f4196f = byteBuffer.getInt();
            c1511fM3226c.f4197g = byteBuffer.getInt();
            c1511fM3226c.f4198h = byteBuffer.getInt();
            c1511fM3226c.f4199i = byteBuffer.getInt();
            c1511fM3226c.f4200j = byteBuffer.getInt();
            c1511fM3226c.f4201k = byteBuffer.getInt();
            c1511fM3226c.f4202l = byteBuffer.getFloat();
            c1511fM3226c.f4203m = byteBuffer.getFloat();
            c1511fM3226c.f4204n = byteBuffer.getFloat();
            c1511fM3226c.f4205o = C1512g.m3223d(byteBuffer, strArr);
            c1511fM3226c.f4206p = C1512g.m3223d(byteBuffer, strArr);
            c1511fM3226c.f4207q = C1511f.m3189C(byteBuffer, byteBufferArr);
            c1511fM3226c.f4208r = C1512g.m3223d(byteBuffer, strArr);
            c1511fM3226c.f4209s = C1511f.m3189C(byteBuffer, byteBufferArr);
            c1511fM3226c.f4210t = C1512g.m3223d(byteBuffer, strArr);
            c1511fM3226c.f4211u = C1511f.m3189C(byteBuffer, byteBufferArr);
            c1511fM3226c.f4212v = C1512g.m3223d(byteBuffer, strArr);
            c1511fM3226c.f4213w = C1511f.m3189C(byteBuffer, byteBufferArr);
            c1511fM3226c.f4214x = C1512g.m3223d(byteBuffer, strArr);
            c1511fM3226c.f4215y = C1511f.m3189C(byteBuffer, byteBufferArr);
            c1511fM3226c.f4216z = C1512g.m3223d(byteBuffer, strArr);
            c1511fM3226c.f4163A = C1512g.m3223d(byteBuffer, strArr);
            c1511fM3226c.f4164B = C1512g.m3223d(byteBuffer, strArr);
            c1511fM3226c.f4165C = byteBuffer.getInt();
            byteBuffer.getInt();
            c1511fM3226c.f4175M = byteBuffer.getFloat();
            c1511fM3226c.f4176N = byteBuffer.getFloat();
            c1511fM3226c.f4177O = byteBuffer.getFloat();
            c1511fM3226c.f4178P = byteBuffer.getFloat();
            if (c1511fM3226c.f4179Q == null) {
                c1511fM3226c.f4179Q = new float[16];
            }
            for (int i7 = 0; i7 < 16; i7++) {
                c1511fM3226c.f4179Q[i7] = byteBuffer.getFloat();
            }
            c1511fM3226c.f4186X = true;
            c1511fM3226c.f4188Z = true;
            int i8 = byteBuffer.getInt();
            ArrayList arrayList3 = c1511fM3226c.f4181S;
            arrayList3.clear();
            ArrayList arrayList4 = c1511fM3226c.f4182T;
            arrayList4.clear();
            int i9 = 0;
            while (true) {
                c1512g = c1511fM3226c.f4189a;
                if (i9 >= i8) {
                    break;
                }
                C1511f c1511fM3226c2 = c1512g.m3226c(byteBuffer.getInt());
                c1511fM3226c2.f4180R = c1511fM3226c;
                arrayList3.add(c1511fM3226c2);
                i9++;
            }
            for (int i10 = 0; i10 < i8; i10++) {
                C1511f c1511fM3226c3 = c1512g.m3226c(byteBuffer.getInt());
                c1511fM3226c3.f4180R = c1511fM3226c;
                arrayList4.add(c1511fM3226c3);
            }
            int i11 = byteBuffer.getInt();
            if (i11 == 0) {
                c1511fM3226c.f4183U = null;
            } else {
                ArrayList arrayList5 = c1511fM3226c.f4183U;
                if (arrayList5 == null) {
                    c1511fM3226c.f4183U = new ArrayList(i11);
                } else {
                    arrayList5.clear();
                }
                for (int i12 = 0; i12 < i11; i12++) {
                    C1510e c1510eM3225b = c1512g.m3225b(byteBuffer.getInt());
                    int i13 = c1510eM3225b.f4160c;
                    if (i13 == 1) {
                        c1511fM3226c.f4184V = c1510eM3225b;
                    } else if (i13 == 2) {
                        c1511fM3226c.f4185W = c1510eM3225b;
                    } else {
                        c1511fM3226c.f4183U.add(c1510eM3225b);
                    }
                    c1511fM3226c.f4183U.add(c1510eM3225b);
                }
            }
            if (!c1511fM3226c.m3218D(14)) {
                if (c1511fM3226c.m3218D(6)) {
                    c1512g2.f4231n = c1511fM3226c;
                }
                if (c1511fM3226c.f4167E) {
                    arrayList2.add(c1511fM3226c);
                }
                int i14 = c1511fM3226c.f4199i;
                if (i14 != -1 && !interfaceC1488j.mo2227k(i14) && (viewMo2228n2 = interfaceC1488j.mo2228n(c1511fM3226c.f4199i)) != null) {
                    viewMo2228n2.setImportantForAccessibility(0);
                }
            }
        }
        HashSet hashSet = new HashSet();
        HashMap map = c1512g2.f4224g;
        C1511f c1511f3 = (C1511f) map.get(0);
        ArrayList arrayList6 = new ArrayList();
        if (c1511f3 != null) {
            float[] fArr = new float[16];
            Matrix.setIdentityM(fArr, 0);
            c1511f3.m3221H(fArr, hashSet, false);
            c1511f3.m3222z(arrayList6);
        }
        Iterator it = arrayList6.iterator();
        C1511f c1511f4 = null;
        while (true) {
            boolean zHasNext = it.hasNext();
            arrayList = c1512g2.f4234q;
            if (!zHasNext) {
                break;
            }
            C1511f c1511f5 = (C1511f) it.next();
            if (!arrayList.contains(Integer.valueOf(c1511f5.f4191b))) {
                c1511f4 = c1511f5;
            }
        }
        if (c1511f4 == null && !arrayList6.isEmpty()) {
            c1511f4 = (C1511f) arrayList6.get(arrayList6.size() - 1);
        }
        if (c1511f4 != null && (c1511f4.f4191b != c1512g2.f4235r || arrayList6.size() != arrayList.size())) {
            c1512g2.f4235r = c1511f4.f4191b;
            String strM3217B = c1511f4.m3217B();
            if (strM3217B == null) {
                strM3217B = " ";
            }
            if (Build.VERSION.SDK_INT >= 28) {
                c1512g2.f4218a.setAccessibilityPaneTitle(strM3217B);
            } else {
                AccessibilityEvent accessibilityEventM3227e = c1512g2.m3227e(c1511f4.f4191b, 32);
                accessibilityEventM3227e.getText().add(strM3217B);
                c1512g2.m3231i(accessibilityEventM3227e);
            }
        }
        arrayList.clear();
        Iterator it2 = arrayList6.iterator();
        while (it2.hasNext()) {
            arrayList.add(Integer.valueOf(((C1511f) it2.next()).f4191b));
        }
        Iterator it3 = map.entrySet().iterator();
        while (true) {
            i4 = 4;
            if (!it3.hasNext()) {
                break;
            }
            C1511f c1511f6 = (C1511f) ((Map.Entry) it3.next()).getValue();
            if (!hashSet.contains(c1511f6)) {
                c1511f6.f4180R = null;
                if (c1511f6.f4199i != -1 && (num = c1512g2.f4227j) != null && c1512g2.f4221d.platformViewOfNode(num.intValue()) == interfaceC1488j.mo2228n(c1511f6.f4199i)) {
                    c1512g2.m3230h(c1512g2.f4227j.intValue(), 65536);
                    c1512g2.f4227j = null;
                }
                int i15 = c1511f6.f4199i;
                if (i15 != -1 && (viewMo2228n = interfaceC1488j.mo2228n(i15)) != null) {
                    viewMo2228n.setImportantForAccessibility(4);
                }
                C1511f c1511f7 = c1512g2.f4226i;
                if (c1511f7 == c1511f6) {
                    c1512g2.m3230h(c1511f7.f4191b, 65536);
                    c1512g2.f4226i = null;
                }
                if (c1512g2.f4231n == c1511f6) {
                    c1512g2.f4231n = null;
                }
                if (c1512g2.f4233p == c1511f6) {
                    c1512g2.f4233p = null;
                }
                it3.remove();
            }
        }
        int i16 = 2048;
        int i17 = 0;
        AccessibilityEvent accessibilityEventM3227e2 = c1512g2.m3227e(0, 2048);
        accessibilityEventM3227e2.setContentChangeTypes(1);
        c1512g2.m3231i(accessibilityEventM3227e2);
        for (C1511f c1511f8 : arrayList2) {
            if (!Float.isNaN(c1511f8.f4202l) && !Float.isNaN(c1511f8.f4172J) && c1511f8.f4172J != c1511f8.f4202l) {
                AccessibilityEvent accessibilityEventM3227e3 = c1512g2.m3227e(c1511f8.f4191b, 4096);
                float f4 = c1511f8.f4202l;
                float f5 = c1511f8.f4203m;
                if (Float.isInfinite(f5)) {
                    if (f4 > 70000.0f) {
                        f4 = 70000.0f;
                    }
                    f5 = 100000.0f;
                }
                if (Float.isInfinite(c1511f8.f4204n)) {
                    f2 = f5 + 100000.0f;
                    if (f4 < -70000.0f) {
                        f4 = -70000.0f;
                    }
                    f3 = f4 + 100000.0f;
                } else {
                    float f6 = c1511f8.f4204n;
                    f2 = f5 - f6;
                    f3 = f4 - f6;
                }
                if (C1511f.m3215y(c1511f8, EnumC1509d.f4141k) || C1511f.m3215y(c1511f8, EnumC1509d.f4142l)) {
                    accessibilityEventM3227e3.setScrollY((int) f3);
                    accessibilityEventM3227e3.setMaxScrollY((int) f2);
                } else if (C1511f.m3215y(c1511f8, EnumC1509d.f4139i) || C1511f.m3215y(c1511f8, EnumC1509d.f4140j)) {
                    accessibilityEventM3227e3.setScrollX((int) f3);
                    accessibilityEventM3227e3.setMaxScrollX((int) f2);
                }
                int i18 = c1511f8.f4200j;
                if (i18 > 0) {
                    accessibilityEventM3227e3.setItemCount(i18);
                    accessibilityEventM3227e3.setFromIndex(c1511f8.f4201k);
                    Iterator it4 = c1511f8.f4182T.iterator();
                    int i19 = i17;
                    while (it4.hasNext()) {
                        if (!((C1511f) it4.next()).m3218D(i3)) {
                            i19++;
                        }
                    }
                    accessibilityEventM3227e3.setToIndex((c1511f8.f4201k + i19) - 1);
                }
                c1512g2.m3231i(accessibilityEventM3227e3);
            }
            if (c1511f8.m3218D(16) && (((str = c1511f8.f4206p) != null || c1511f8.f4174L != null) && (str == null || !str.equals(c1511f8.f4174L)))) {
                AccessibilityEvent accessibilityEventM3227e4 = c1512g2.m3227e(c1511f8.f4191b, i16);
                accessibilityEventM3227e4.setContentChangeTypes(1);
                c1512g2.m3231i(accessibilityEventM3227e4);
            }
            C1511f c1511f9 = c1512g2.f4226i;
            if (c1511f9 != null && c1511f9.f4191b == c1511f8.f4191b && (c1511f8.f4168F & ((long) AbstractC0010h.m11f(3))) == 0 && c1511f8.m3218D(3)) {
                AccessibilityEvent accessibilityEventM3227e5 = c1512g2.m3227e(c1511f8.f4191b, i4);
                accessibilityEventM3227e5.getText().add(c1511f8.f4206p);
                c1512g2.m3231i(accessibilityEventM3227e5);
            }
            C1511f c1511f10 = c1512g2.f4231n;
            if (c1511f10 != null && (i5 = c1511f10.f4191b) == (i6 = c1511f8.f4191b) && ((c1511f2 = c1512g2.f4232o) == null || c1511f2.f4191b != i5)) {
                c1512g2.f4232o = c1511f10;
                c1512g2.m3231i(c1512g2.m3227e(i6, 8));
            } else if (c1511f10 == null) {
                c1512g2.f4232o = null;
            }
            C1511f c1511f11 = c1512g2.f4231n;
            if (c1511f11 != null && c1511f11.f4191b == c1511f8.f4191b && (c1511f8.f4168F & ((long) AbstractC0010h.m11f(5))) != 0 && c1511f8.m3218D(5) && ((c1511f = c1512g2.f4226i) == null || c1511f.f4191b == c1512g2.f4231n.f4191b)) {
                String str2 = c1511f8.f4173K;
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = c1511f8.f4208r;
                String str4 = str3 != null ? str3 : "";
                AccessibilityEvent accessibilityEventM3227e6 = c1512g2.m3227e(c1511f8.f4191b, 16);
                accessibilityEventM3227e6.setBeforeText(str2);
                accessibilityEventM3227e6.getText().add(str4);
                int i20 = 0;
                while (i20 < str2.length() && i20 < str4.length() && str2.charAt(i20) == str4.charAt(i20)) {
                    i20++;
                }
                if (i20 < str2.length() || i20 < str4.length()) {
                    accessibilityEventM3227e6.setFromIndex(i20);
                    int length = str2.length() - 1;
                    int length2 = str4.length() - 1;
                    while (length >= i20 && length2 >= i20 && str2.charAt(length) == str4.charAt(length2)) {
                        length--;
                        length2--;
                    }
                    accessibilityEventM3227e6.setRemovedCount((length - i20) + 1);
                    accessibilityEventM3227e6.setAddedCount((length2 - i20) + 1);
                } else {
                    accessibilityEventM3227e6 = null;
                }
                if (accessibilityEventM3227e6 != null) {
                    c1512g2.m3231i(accessibilityEventM3227e6);
                }
                if (c1511f8.f4170H != c1511f8.f4197g || c1511f8.f4171I != c1511f8.f4198h) {
                    AccessibilityEvent accessibilityEventM3227e7 = c1512g2.m3227e(c1511f8.f4191b, 8192);
                    accessibilityEventM3227e7.getText().add(str4);
                    accessibilityEventM3227e7.setFromIndex(c1511f8.f4197g);
                    accessibilityEventM3227e7.setToIndex(c1511f8.f4198h);
                    accessibilityEventM3227e7.setItemCount(str4.length());
                    c1512g2.m3231i(accessibilityEventM3227e7);
                }
            }
            i16 = 2048;
            i17 = 0;
            i4 = 4;
            i3 = 14;
        }
    }
}
