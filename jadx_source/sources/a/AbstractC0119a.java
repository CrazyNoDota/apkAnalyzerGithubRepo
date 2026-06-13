package a;

import A2.i;
import B.C0002c;
import F2.b;
import G.l;
import G.m;
import G.n;
import G.o;
import G0.f;
import I1.C0029d;
import I1.C0032g;
import I1.E;
import M.k;
import T.t;
import T.u;
import Z0.d;
import a2.C0125d;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.hardware.display.DisplayManager;
import android.net.http.SslCertificate;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.View;
import android.webkit.WebSettings;
import android.widget.TextView;
import b2.c;
import b2.g;
import com.google.android.gms.internal.play_billing.AbstractC0244q0;
import com.google.crypto.tink.shaded.protobuf.A;
import com.google.crypto.tink.shaded.protobuf.AbstractC0276e;
import com.google.crypto.tink.shaded.protobuf.AbstractC0280i;
import com.google.crypto.tink.shaded.protobuf.AbstractC0284m;
import com.google.crypto.tink.shaded.protobuf.AbstractC0289s;
import com.google.crypto.tink.shaded.protobuf.AbstractC0294x;
import com.google.crypto.tink.shaded.protobuf.C;
import com.google.crypto.tink.shaded.protobuf.C0275d;
import com.google.crypto.tink.shaded.protobuf.InterfaceC0296z;
import com.google.crypto.tink.shaded.protobuf.J;
import com.google.crypto.tink.shaded.protobuf.T;
import com.google.crypto.tink.shaded.protobuf.c0;
import com.google.crypto.tink.shaded.protobuf.f0;
import com.google.crypto.tink.shaded.protobuf.r0;
import i2.C0372b;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import k.C0474t;
import k.d0;
import m0.C0546g;
import m0.C0547h;
import m0.H;
import m0.y;
import m2.C0560F;
import m2.C0575b;
import m2.C0584k;
import m2.C0588o;
import p.C0628c;
import p1.C0630a;
import p1.h;
import r2.C0676j;
import r2.InterfaceC0673g;
import r2.InterfaceC0674h;
import r2.InterfaceC0675i;
import z.C0741b;

/* JADX INFO: renamed from: a.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0119a {
    public static int A(c0 c0Var, int i3, byte[] bArr, int i4, int i5, InterfaceC0296z interfaceC0296z, C0275d c0275d) {
        int i6 = (i3 & (-8)) | 4;
        Object objC = c0Var.c();
        int iK0 = k0(objC, c0Var, bArr, i4, i5, i6, c0275d);
        c0Var.d(objC);
        c0275d.f3189c = objC;
        interfaceC0296z.add(objC);
        while (iK0 < i5) {
            int iU = U(bArr, iK0, c0275d);
            if (i3 != c0275d.f3187a) {
                break;
            }
            Object objC2 = c0Var.c();
            int iK02 = k0(objC2, c0Var, bArr, iU, i5, i6, c0275d);
            c0Var.d(objC2);
            c0275d.f3189c = objC2;
            interfaceC0296z.add(objC2);
            iK0 = iK02;
        }
        return iK0;
    }

    public static void A0(Parcel parcel, int i3, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int iG0 = G0(parcel, i3);
        parcel.writeBundle(bundle);
        I0(parcel, iG0);
    }

    public static int B(c0 c0Var, int i3, byte[] bArr, int i4, int i5, InterfaceC0296z interfaceC0296z, C0275d c0275d) throws C {
        Object objC = c0Var.c();
        int iL0 = l0(objC, c0Var, bArr, i4, i5, c0275d);
        c0Var.d(objC);
        c0275d.f3189c = objC;
        interfaceC0296z.add(objC);
        while (iL0 < i5) {
            int iU = U(bArr, iL0, c0275d);
            if (i3 != c0275d.f3187a) {
                break;
            }
            Object objC2 = c0Var.c();
            int iL02 = l0(objC2, c0Var, bArr, iU, i5, c0275d);
            c0Var.d(objC2);
            c0275d.f3189c = objC2;
            interfaceC0296z.add(objC2);
            iL0 = iL02;
        }
        return iL0;
    }

    public static int C(byte[] bArr, int i3, InterfaceC0296z interfaceC0296z, C0275d c0275d) throws C {
        AbstractC0276e abstractC0276e = (AbstractC0276e) interfaceC0296z;
        int iU = U(bArr, i3, c0275d);
        int i4 = c0275d.f3187a + iU;
        while (iU < i4) {
            iU = W(bArr, iU, c0275d);
            abstractC0276e.i(c0275d.f3188b != 0);
        }
        if (iU == i4) {
            return iU;
        }
        throw C.g();
    }

    public static void C0(Parcel parcel, int i3, Parcelable parcelable, int i4) {
        if (parcelable == null) {
            return;
        }
        int iG0 = G0(parcel, i3);
        parcelable.writeToParcel(parcel, i4);
        I0(parcel, iG0);
    }

    public static int D(byte[] bArr, int i3, InterfaceC0296z interfaceC0296z, C0275d c0275d) throws C {
        AbstractC0284m abstractC0284m = (AbstractC0284m) interfaceC0296z;
        int iU = U(bArr, i3, c0275d);
        int i4 = c0275d.f3187a + iU;
        while (iU < i4) {
            abstractC0284m.i(Double.longBitsToDouble(w(bArr, iU)));
            iU += 8;
        }
        if (iU == i4) {
            return iU;
        }
        throw C.g();
    }

    public static void D0(Parcel parcel, int i3, String str) {
        if (str == null) {
            return;
        }
        int iG0 = G0(parcel, i3);
        parcel.writeString(str);
        I0(parcel, iG0);
    }

    public static int E(byte[] bArr, int i3, InterfaceC0296z interfaceC0296z, C0275d c0275d) throws C {
        AbstractC0294x abstractC0294x = (AbstractC0294x) interfaceC0296z;
        int iU = U(bArr, i3, c0275d);
        int i4 = c0275d.f3187a + iU;
        while (iU < i4) {
            abstractC0294x.i(u(bArr, iU));
            iU += 4;
        }
        if (iU == i4) {
            return iU;
        }
        throw C.g();
    }

    public static void E0(Parcel parcel, int i3, Parcelable[] parcelableArr, int i4) {
        if (parcelableArr == null) {
            return;
        }
        int iG0 = G0(parcel, i3);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i4);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        I0(parcel, iG0);
    }

    public static int F(byte[] bArr, int i3, InterfaceC0296z interfaceC0296z, C0275d c0275d) throws C {
        J j3 = (J) interfaceC0296z;
        int iU = U(bArr, i3, c0275d);
        int i4 = c0275d.f3187a + iU;
        while (iU < i4) {
            j3.i(w(bArr, iU));
            iU += 8;
        }
        if (iU == i4) {
            return iU;
        }
        throw C.g();
    }

    public static ArrayList F0(DisplayManager displayManager) {
        if (Build.VERSION.SDK_INT >= 28) {
            return new ArrayList();
        }
        try {
            Field declaredField = DisplayManager.class.getDeclaredField("mGlobal");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(displayManager);
            Field declaredField2 = obj.getClass().getDeclaredField("mDisplayListeners");
            declaredField2.setAccessible(true);
            ArrayList arrayList = (ArrayList) declaredField2.get(obj);
            ArrayList arrayList2 = new ArrayList();
            Field field = null;
            for (Object obj2 : arrayList) {
                if (field == null) {
                    field = obj2.getClass().getField("mListener");
                    field.setAccessible(true);
                }
                arrayList2.add((DisplayManager.DisplayListener) field.get(obj2));
            }
            return arrayList2;
        } catch (IllegalAccessException e) {
            e = e;
            Log.w("DisplayListenerProxy", "Could not extract WebView's display listeners. " + e);
            return new ArrayList();
        } catch (NoSuchFieldException e3) {
            e = e3;
            Log.w("DisplayListenerProxy", "Could not extract WebView's display listeners. " + e);
            return new ArrayList();
        }
    }

    public static int G(byte[] bArr, int i3, InterfaceC0296z interfaceC0296z, C0275d c0275d) throws C {
        AbstractC0289s abstractC0289s = (AbstractC0289s) interfaceC0296z;
        int iU = U(bArr, i3, c0275d);
        int i4 = c0275d.f3187a + iU;
        while (iU < i4) {
            abstractC0289s.i(Float.intBitsToFloat(u(bArr, iU)));
            iU += 4;
        }
        if (iU == i4) {
            return iU;
        }
        throw C.g();
    }

    public static int G0(Parcel parcel, int i3) {
        parcel.writeInt(i3 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static int H(byte[] bArr, int i3, InterfaceC0296z interfaceC0296z, C0275d c0275d) throws C {
        AbstractC0294x abstractC0294x = (AbstractC0294x) interfaceC0296z;
        int iU = U(bArr, i3, c0275d);
        int i4 = c0275d.f3187a + iU;
        while (iU < i4) {
            iU = U(bArr, iU, c0275d);
            abstractC0294x.i(d.d(c0275d.f3187a));
        }
        if (iU == i4) {
            return iU;
        }
        throw C.g();
    }

    public static y H0(String str, Bundle bundle) {
        C0547h c0547h = H.f4721i;
        if (bundle == null) {
            AbstractC0244q0.g("BillingClient", str.concat(" got null owned items list"));
            return new y(54, c0547h);
        }
        int iA = AbstractC0244q0.a("BillingClient", bundle);
        String strE = AbstractC0244q0.e("BillingClient", bundle);
        C0546g c0546gA = C0547h.a();
        c0546gA.f4786a = iA;
        c0546gA.f4787b = strE;
        C0547h c0547hA = c0546gA.a();
        if (iA != 0) {
            AbstractC0244q0.g("BillingClient", str + " failed. Response code: " + iA);
            return new y(23, c0547hA);
        }
        if (!bundle.containsKey("INAPP_PURCHASE_ITEM_LIST") || !bundle.containsKey("INAPP_PURCHASE_DATA_LIST") || !bundle.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
            AbstractC0244q0.g("BillingClient", "Bundle returned from " + str + " doesn't contain required fields.");
            return new y(55, c0547h);
        }
        ArrayList<String> stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList3 = bundle.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        if (stringArrayList == null) {
            AbstractC0244q0.g("BillingClient", "Bundle returned from " + str + " contains null SKUs list.");
            return new y(56, c0547h);
        }
        if (stringArrayList2 == null) {
            AbstractC0244q0.g("BillingClient", "Bundle returned from " + str + " contains null purchases list.");
            return new y(57, c0547h);
        }
        if (stringArrayList3 != null) {
            return new y(1, H.f4722j);
        }
        AbstractC0244q0.g("BillingClient", "Bundle returned from " + str + " contains null signatures list.");
        return new y(58, c0547h);
    }

    public static int I(byte[] bArr, int i3, InterfaceC0296z interfaceC0296z, C0275d c0275d) throws C {
        J j3 = (J) interfaceC0296z;
        int iU = U(bArr, i3, c0275d);
        int i4 = c0275d.f3187a + iU;
        while (iU < i4) {
            iU = W(bArr, iU, c0275d);
            j3.i(d.e(c0275d.f3188b));
        }
        if (iU == i4) {
            return iU;
        }
        throw C.g();
    }

    public static void I0(Parcel parcel, int i3) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i3 - 4);
        parcel.writeInt(iDataPosition - i3);
        parcel.setDataPosition(iDataPosition);
    }

    public static int J(byte[] bArr, int i3, InterfaceC0296z interfaceC0296z, C0275d c0275d) throws C {
        AbstractC0294x abstractC0294x = (AbstractC0294x) interfaceC0296z;
        int iU = U(bArr, i3, c0275d);
        int i4 = c0275d.f3187a + iU;
        while (iU < i4) {
            iU = U(bArr, iU, c0275d);
            abstractC0294x.i(c0275d.f3187a);
        }
        if (iU == i4) {
            return iU;
        }
        throw C.g();
    }

    public static void J0(Parcel parcel, int i3, int i4) {
        parcel.writeInt(i3 | (i4 << 16));
    }

    public static int K(byte[] bArr, int i3, InterfaceC0296z interfaceC0296z, C0275d c0275d) throws C {
        J j3 = (J) interfaceC0296z;
        int iU = U(bArr, i3, c0275d);
        int i4 = c0275d.f3187a + iU;
        while (iU < i4) {
            iU = W(bArr, iU, c0275d);
            j3.i(c0275d.f3188b);
        }
        if (iU == i4) {
            return iU;
        }
        throw C.g();
    }

    public static int L(int i3, byte[] bArr, int i4, int i5, InterfaceC0296z interfaceC0296z, C0275d c0275d) {
        AbstractC0294x abstractC0294x = (AbstractC0294x) interfaceC0296z;
        int iU = U(bArr, i4, c0275d);
        abstractC0294x.i(d.d(c0275d.f3187a));
        while (iU < i5) {
            int iU2 = U(bArr, iU, c0275d);
            if (i3 != c0275d.f3187a) {
                break;
            }
            iU = U(bArr, iU2, c0275d);
            abstractC0294x.i(d.d(c0275d.f3187a));
        }
        return iU;
    }

    public static int M(int i3, byte[] bArr, int i4, int i5, InterfaceC0296z interfaceC0296z, C0275d c0275d) {
        J j3 = (J) interfaceC0296z;
        int iW = W(bArr, i4, c0275d);
        j3.i(d.e(c0275d.f3188b));
        while (iW < i5) {
            int iU = U(bArr, iW, c0275d);
            if (i3 != c0275d.f3187a) {
                break;
            }
            iW = W(bArr, iU, c0275d);
            j3.i(d.e(c0275d.f3188b));
        }
        return iW;
    }

    public static int N(byte[] bArr, int i3, C0275d c0275d) throws C {
        int iU = U(bArr, i3, c0275d);
        int i4 = c0275d.f3187a;
        if (i4 < 0) {
            throw C.e();
        }
        if (i4 == 0) {
            c0275d.f3189c = "";
            return iU;
        }
        c0275d.f3189c = new String(bArr, iU, i4, A.f3128a);
        return iU + i4;
    }

    public static int O(int i3, byte[] bArr, int i4, int i5, InterfaceC0296z interfaceC0296z, C0275d c0275d) throws C {
        int iU = U(bArr, i4, c0275d);
        int i6 = c0275d.f3187a;
        if (i6 < 0) {
            throw C.e();
        }
        if (i6 == 0) {
            interfaceC0296z.add("");
        } else {
            interfaceC0296z.add(new String(bArr, iU, i6, A.f3128a));
            iU += i6;
        }
        while (iU < i5) {
            int iU2 = U(bArr, iU, c0275d);
            if (i3 != c0275d.f3187a) {
                break;
            }
            iU = U(bArr, iU2, c0275d);
            int i7 = c0275d.f3187a;
            if (i7 < 0) {
                throw C.e();
            }
            if (i7 == 0) {
                interfaceC0296z.add("");
            } else {
                interfaceC0296z.add(new String(bArr, iU, i7, A.f3128a));
                iU += i7;
            }
        }
        return iU;
    }

    public static int P(int i3, byte[] bArr, int i4, int i5, InterfaceC0296z interfaceC0296z, C0275d c0275d) throws C {
        int iU = U(bArr, i4, c0275d);
        int i6 = c0275d.f3187a;
        if (i6 < 0) {
            throw C.e();
        }
        if (i6 == 0) {
            interfaceC0296z.add("");
        } else {
            int i7 = iU + i6;
            if (r0.f3247a.y(bArr, iU, i7) != 0) {
                throw C.b();
            }
            interfaceC0296z.add(new String(bArr, iU, i6, A.f3128a));
            iU = i7;
        }
        while (iU < i5) {
            int iU2 = U(bArr, iU, c0275d);
            if (i3 != c0275d.f3187a) {
                break;
            }
            iU = U(bArr, iU2, c0275d);
            int i8 = c0275d.f3187a;
            if (i8 < 0) {
                throw C.e();
            }
            if (i8 == 0) {
                interfaceC0296z.add("");
            } else {
                int i9 = iU + i8;
                if (r0.f3247a.y(bArr, iU, i9) != 0) {
                    throw C.b();
                }
                interfaceC0296z.add(new String(bArr, iU, i8, A.f3128a));
                iU = i9;
            }
        }
        return iU;
    }

    public static int Q(byte[] bArr, int i3, C0275d c0275d) throws C {
        int iU = U(bArr, i3, c0275d);
        int i4 = c0275d.f3187a;
        if (i4 < 0) {
            throw C.e();
        }
        if (i4 == 0) {
            c0275d.f3189c = "";
            return iU;
        }
        c0275d.f3189c = r0.f3247a.j(bArr, iU, i4);
        return iU + i4;
    }

    public static int R(int i3, byte[] bArr, int i4, int i5, f0 f0Var, C0275d c0275d) throws C {
        if ((i3 >>> 3) == 0) {
            throw C.a();
        }
        int i6 = i3 & 7;
        if (i6 == 0) {
            int iW = W(bArr, i4, c0275d);
            f0Var.d(i3, Long.valueOf(c0275d.f3188b));
            return iW;
        }
        if (i6 == 1) {
            f0Var.d(i3, Long.valueOf(w(bArr, i4)));
            return i4 + 8;
        }
        if (i6 == 2) {
            int iU = U(bArr, i4, c0275d);
            int i7 = c0275d.f3187a;
            if (i7 < 0) {
                throw C.e();
            }
            if (i7 > bArr.length - iU) {
                throw C.g();
            }
            if (i7 == 0) {
                f0Var.d(i3, AbstractC0280i.f3204g);
            } else {
                f0Var.d(i3, AbstractC0280i.i(bArr, iU, i7));
            }
            return iU + i7;
        }
        if (i6 != 3) {
            if (i6 != 5) {
                throw C.a();
            }
            f0Var.d(i3, Integer.valueOf(u(bArr, i4)));
            return i4 + 4;
        }
        f0 f0VarC = f0.c();
        int i8 = (i3 & (-8)) | 4;
        int i9 = 0;
        while (true) {
            if (i4 >= i5) {
                break;
            }
            int iU2 = U(bArr, i4, c0275d);
            int i10 = c0275d.f3187a;
            if (i10 == i8) {
                i9 = i10;
                i4 = iU2;
                break;
            }
            i9 = i10;
            i4 = R(i10, bArr, iU2, i5, f0VarC, c0275d);
        }
        if (i4 > i5 || i9 != i8) {
            throw C.f();
        }
        f0Var.d(i3, f0VarC);
        return i4;
    }

    public static int T(int i3, byte[] bArr, int i4, C0275d c0275d) {
        int i5 = i3 & 127;
        int i6 = i4 + 1;
        byte b3 = bArr[i4];
        if (b3 >= 0) {
            c0275d.f3187a = i5 | (b3 << 7);
            return i6;
        }
        int i7 = i5 | ((b3 & 127) << 7);
        int i8 = i4 + 2;
        byte b4 = bArr[i6];
        if (b4 >= 0) {
            c0275d.f3187a = i7 | (b4 << 14);
            return i8;
        }
        int i9 = i7 | ((b4 & 127) << 14);
        int i10 = i4 + 3;
        byte b5 = bArr[i8];
        if (b5 >= 0) {
            c0275d.f3187a = i9 | (b5 << 21);
            return i10;
        }
        int i11 = i9 | ((b5 & 127) << 21);
        int i12 = i4 + 4;
        byte b6 = bArr[i10];
        if (b6 >= 0) {
            c0275d.f3187a = i11 | (b6 << 28);
            return i12;
        }
        int i13 = i11 | ((b6 & 127) << 28);
        while (true) {
            int i14 = i12 + 1;
            if (bArr[i12] >= 0) {
                c0275d.f3187a = i13;
                return i14;
            }
            i12 = i14;
        }
    }

    public static int U(byte[] bArr, int i3, C0275d c0275d) {
        int i4 = i3 + 1;
        byte b3 = bArr[i3];
        if (b3 < 0) {
            return T(b3, bArr, i4, c0275d);
        }
        c0275d.f3187a = b3;
        return i4;
    }

    public static int V(int i3, byte[] bArr, int i4, int i5, InterfaceC0296z interfaceC0296z, C0275d c0275d) {
        AbstractC0294x abstractC0294x = (AbstractC0294x) interfaceC0296z;
        int iU = U(bArr, i4, c0275d);
        abstractC0294x.i(c0275d.f3187a);
        while (iU < i5) {
            int iU2 = U(bArr, iU, c0275d);
            if (i3 != c0275d.f3187a) {
                break;
            }
            iU = U(bArr, iU2, c0275d);
            abstractC0294x.i(c0275d.f3187a);
        }
        return iU;
    }

    public static int W(byte[] bArr, int i3, C0275d c0275d) {
        int i4 = i3 + 1;
        long j3 = bArr[i3];
        if (j3 >= 0) {
            c0275d.f3188b = j3;
            return i4;
        }
        int i5 = i3 + 2;
        byte b3 = bArr[i4];
        long j4 = (j3 & 127) | (((long) (b3 & 127)) << 7);
        int i6 = 7;
        while (b3 < 0) {
            int i7 = i5 + 1;
            byte b4 = bArr[i5];
            i6 += 7;
            j4 |= ((long) (b4 & 127)) << i6;
            b3 = b4;
            i5 = i7;
        }
        c0275d.f3188b = j4;
        return i5;
    }

    public static int X(int i3, byte[] bArr, int i4, int i5, InterfaceC0296z interfaceC0296z, C0275d c0275d) {
        J j3 = (J) interfaceC0296z;
        int iW = W(bArr, i4, c0275d);
        j3.i(c0275d.f3188b);
        while (iW < i5) {
            int iU = U(bArr, iW, c0275d);
            if (i3 != c0275d.f3187a) {
                break;
            }
            iW = W(bArr, iU, c0275d);
            j3.i(c0275d.f3188b);
        }
        return iW;
    }

    public static void Y(String str, String str2, Exception exc) {
        String strG0 = g0(str);
        if (Log.isLoggable(strG0, 6)) {
            Log.e(strG0, str2, exc);
        }
    }

    public static String Z(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b3 : bArr) {
            int i3 = b3 & 255;
            sb.append("0123456789abcdef".charAt(i3 / 16));
            sb.append("0123456789abcdef".charAt(i3 % 16));
        }
        return sb.toString();
    }

    public static final boolean a(int i3, int i4, int i5, byte[] bArr, byte[] bArr2) {
        i.e(bArr, "a");
        i.e(bArr2, "b");
        for (int i6 = 0; i6 < i5; i6++) {
            if (bArr[i6 + i3] != bArr2[i6 + i4]) {
                return false;
            }
        }
        return true;
    }

    public static C0630a b0(String str, C0002c c0002c) {
        C0125d c0125dA = C0630a.a(K1.a.class);
        c0125dA.f2059b = 1;
        c0125dA.a(h.a(Context.class));
        c0125dA.f2062f = new C0032g(str, 2, c0002c);
        return c0125dA.b();
    }

    public static InterfaceC0673g c0(InterfaceC0673g interfaceC0673g, InterfaceC0674h interfaceC0674h) {
        i.e(interfaceC0674h, "key");
        if (i.a(interfaceC0673g.getKey(), interfaceC0674h)) {
            return interfaceC0673g;
        }
        return null;
    }

    public static int d0(Context context, int i3, int i4) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i3, typedValue, true);
        return typedValue.resourceId != 0 ? i3 : i4;
    }

    public static void e(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class e0(b bVar) {
        i.e(bVar, "<this>");
        Class clsA = ((A2.d) bVar).a();
        if (!clsA.isPrimitive()) {
            return clsA;
        }
        String name = clsA.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (!name.equals("double")) {
                }
                break;
            case 104431:
                if (!name.equals("int")) {
                }
                break;
            case 3039496:
                if (!name.equals("byte")) {
                }
                break;
            case 3052374:
                if (!name.equals("char")) {
                }
                break;
            case 3327612:
                if (!name.equals("long")) {
                }
                break;
            case 3625364:
                if (!name.equals("void")) {
                }
                break;
            case 64711720:
                if (!name.equals("boolean")) {
                }
                break;
            case 97526364:
                if (!name.equals("float")) {
                }
                break;
            case 109413500:
                if (!name.equals("short")) {
                }
                break;
        }
        return clsA;
    }

    public static final void f(long j3, long j4, long j5) {
        if ((j4 | j5) < 0 || j4 > j3 || j3 - j4 < j5) {
            throw new ArrayIndexOutOfBoundsException("size=" + j3 + " offset=" + j4 + " byteCount=" + j5);
        }
    }

    public static String f0(TypedArray typedArray, int i3, int i4) {
        String string = typedArray.getString(i3);
        return string == null ? typedArray.getString(i4) : string;
    }

    public static byte[] g(ArrayDeque arrayDeque, int i3) {
        if (arrayDeque.isEmpty()) {
            return new byte[0];
        }
        byte[] bArr = (byte[]) arrayDeque.remove();
        if (bArr.length == i3) {
            return bArr;
        }
        int length = i3 - bArr.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i3);
        while (length > 0) {
            byte[] bArr2 = (byte[]) arrayDeque.remove();
            int iMin = Math.min(length, bArr2.length);
            System.arraycopy(bArr2, 0, bArrCopyOf, i3 - length, iMin);
            length -= iMin;
        }
        return bArrCopyOf;
    }

    public static String g0(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            return "TRuntime.".concat(str);
        }
        String strConcat = "TRuntime.".concat(str);
        return strConcat.length() > 23 ? strConcat.substring(0, 23) : strConcat;
    }

    public static byte[] h(byte[] bArr, byte[] bArr2) {
        if (bArr.length != 32) {
            throw new IllegalArgumentException("The key length in bytes must be 32.");
        }
        byte b3 = 0;
        long jJ0 = j0(bArr, 0) & 67108863;
        long jJ02 = (j0(bArr, 3) >> 2) & 67108611;
        long jJ03 = (j0(bArr, 6) >> 4) & 67092735;
        long jJ04 = (j0(bArr, 9) >> 6) & 66076671;
        long jJ05 = (j0(bArr, 12) >> 8) & 1048575;
        long j3 = jJ02 * 5;
        long j4 = jJ03 * 5;
        long j5 = jJ04 * 5;
        long j6 = jJ05 * 5;
        int i3 = 17;
        byte[] bArr3 = new byte[17];
        long j7 = 0;
        int i4 = 0;
        long j8 = 0;
        long j9 = 0;
        long j10 = 0;
        long j11 = 0;
        while (i4 < bArr2.length) {
            int iMin = Math.min(16, bArr2.length - i4);
            System.arraycopy(bArr2, i4, bArr3, b3, iMin);
            bArr3[iMin] = 1;
            if (iMin != 16) {
                Arrays.fill(bArr3, iMin + 1, i3, b3);
            }
            long jJ06 = j11 + (j0(bArr3, b3) & 67108863);
            long jJ07 = j7 + ((j0(bArr3, 3) >> 2) & 67108863);
            long jJ08 = j8 + ((j0(bArr3, 6) >> 4) & 67108863);
            long jJ09 = j9 + ((j0(bArr3, 9) >> 6) & 67108863);
            long jJ010 = j10 + (((j0(bArr3, 12) >> 8) & 67108863) | ((long) (bArr3[16] << 24)));
            long j12 = (jJ010 * j3) + (jJ09 * j4) + (jJ08 * j5) + (jJ07 * j6) + (jJ06 * jJ0);
            long j13 = (jJ010 * j4) + (jJ09 * j5) + (jJ08 * j6) + (jJ07 * jJ0) + (jJ06 * jJ02);
            long j14 = (jJ010 * j5) + (jJ09 * j6) + (jJ08 * jJ0) + (jJ07 * jJ02) + (jJ06 * jJ03);
            long j15 = (jJ010 * j6) + (jJ09 * jJ0) + (jJ08 * jJ02) + (jJ07 * jJ03) + (jJ06 * jJ04);
            long j16 = jJ09 * jJ02;
            long j17 = jJ010 * jJ0;
            long j18 = j13 + (j12 >> 26);
            long j19 = j14 + (j18 >> 26);
            long j20 = j15 + (j19 >> 26);
            long j21 = j17 + j16 + (jJ08 * jJ03) + (jJ07 * jJ04) + (jJ06 * jJ05) + (j20 >> 26);
            long j22 = j21 >> 26;
            j10 = j21 & 67108863;
            long j23 = (j22 * 5) + (j12 & 67108863);
            long j24 = j23 & 67108863;
            j7 = (j18 & 67108863) + (j23 >> 26);
            i4 += 16;
            j8 = j19 & 67108863;
            j9 = j20 & 67108863;
            b3 = 0;
            i3 = 17;
            j11 = j24;
        }
        long j25 = j8 + (j7 >> 26);
        long j26 = j25 & 67108863;
        long j27 = j9 + (j25 >> 26);
        long j28 = j27 & 67108863;
        long j29 = j10 + (j27 >> 26);
        long j30 = j29 & 67108863;
        long j31 = ((j29 >> 26) * 5) + j11;
        long j32 = j31 >> 26;
        long j33 = j31 & 67108863;
        long j34 = (j7 & 67108863) + j32;
        long j35 = j33 + 5;
        long j36 = j35 & 67108863;
        long j37 = j34 + (j35 >> 26);
        long j38 = j26 + (j37 >> 26);
        long j39 = j28 + (j38 >> 26);
        long j40 = (j30 + (j39 >> 26)) - 67108864;
        long j41 = j40 >> 63;
        long j42 = ~j41;
        long j43 = (j34 & j41) | (j37 & 67108863 & j42);
        long j44 = (j26 & j41) | (j38 & 67108863 & j42);
        long j45 = (j28 & j41) | (j39 & 67108863 & j42);
        long j46 = ((j33 & j41) | (j36 & j42) | (j43 << 26)) & 4294967295L;
        long j47 = ((j43 >> 6) | (j44 << 20)) & 4294967295L;
        long j48 = ((j44 >> 12) | (j45 << 14)) & 4294967295L;
        long j49 = ((((j40 & j42) | (j30 & j41)) << 8) | (j45 >> 18)) & 4294967295L;
        long jJ011 = j0(bArr, 16) + j46;
        long jJ012 = j0(bArr, 20) + j47 + (jJ011 >> 32);
        long jJ013 = j0(bArr, 24) + j48 + (jJ012 >> 32);
        long jJ014 = (j0(bArr, 28) + j49 + (jJ013 >> 32)) & 4294967295L;
        byte[] bArr4 = new byte[16];
        v0(bArr4, jJ011 & 4294967295L, 0);
        v0(bArr4, jJ012 & 4294967295L, 4);
        v0(bArr4, jJ013 & 4294967295L, 8);
        v0(bArr4, jJ014, 12);
        return bArr4;
    }

    public static C0741b h0(C0474t c0474t) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            return new C0741b(n.c(c0474t));
        }
        TextPaint textPaint = new TextPaint(c0474t.getPaint());
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int iA = l.a(c0474t);
        int iD = l.d(c0474t);
        if (c0474t.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else if (i3 < 28 || (c0474t.getInputType() & 15) != 3) {
            boolean z3 = c0474t.getLayoutDirection() == 1;
            switch (c0474t.getTextDirection()) {
                case 2:
                    textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                    break;
                case 3:
                    textDirectionHeuristic = TextDirectionHeuristics.LTR;
                    break;
                case 4:
                    textDirectionHeuristic = TextDirectionHeuristics.RTL;
                    break;
                case 5:
                    textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                    break;
                case k.STRING_SET_FIELD_NUMBER /* 6 */:
                    break;
                case k.DOUBLE_FIELD_NUMBER /* 7 */:
                    textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    break;
                default:
                    if (z3) {
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    }
                    break;
            }
        } else {
            byte directionality = Character.getDirectionality(n.b(m.a(c0474t.getTextLocale()))[0].codePointAt(0));
            textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        return new C0741b(textPaint, textDirectionHeuristic, iA, iD);
    }

    public static int i(T.C c3, P.b bVar, View view, View view2, t tVar, boolean z3) {
        if (tVar.p() == 0 || c3.a() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (z3) {
            return Math.min(bVar.i(), bVar.e(view2) - bVar.f(view));
        }
        ((u) view.getLayoutParams()).getClass();
        throw null;
    }

    public static boolean i0(byte b3) {
        return b3 > -65;
    }

    public static int j(T.C c3, P.b bVar, View view, View view2, t tVar, boolean z3) {
        if (tVar.p() == 0 || c3.a() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z3) {
            return c3.a();
        }
        bVar.e(view2);
        bVar.f(view);
        ((u) view.getLayoutParams()).getClass();
        throw null;
    }

    public static long j0(byte[] bArr, int i3) {
        return ((long) (((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16))) & 4294967295L;
    }

    public static final void k(int i3, int i4) {
        if (i3 <= i4) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i3 + ") is greater than size (" + i4 + ").");
    }

    public static int k0(Object obj, c0 c0Var, byte[] bArr, int i3, int i4, int i5, C0275d c0275d) {
        int iJ = ((T) c0Var).J(obj, bArr, i3, i4, i5, c0275d);
        c0275d.f3189c = obj;
        return iJ;
    }

    public static C0630a l(String str, String str2) {
        K1.a aVar = new K1.a(str, str2);
        C0125d c0125dA = C0630a.a(K1.a.class);
        c0125dA.f2059b = 1;
        c0125dA.f2062f = new C0560F(22, aVar);
        return c0125dA.b();
    }

    public static int l0(Object obj, c0 c0Var, byte[] bArr, int i3, int i4, C0275d c0275d) throws C {
        int iT = i3 + 1;
        int i5 = bArr[i3];
        if (i5 < 0) {
            iT = T(i5, bArr, iT, c0275d);
            i5 = c0275d.f3187a;
        }
        int i6 = iT;
        if (i5 < 0 || i5 > i4 - i6) {
            throw C.g();
        }
        int i7 = i5 + i6;
        c0Var.g(obj, bArr, i6, i7, c0275d);
        c0275d.f3189c = obj;
        return i7;
    }

    public static C0372b m(String str) {
        return new C0372b("channel-error", d0.b("Unable to establish connection on channel: ", str, "."), "");
    }

    public static InterfaceC0675i m0(InterfaceC0673g interfaceC0673g, InterfaceC0674h interfaceC0674h) {
        i.e(interfaceC0674h, "key");
        return i.a(interfaceC0673g.getKey(), interfaceC0674h) ? C0676j.f5373f : interfaceC0673g;
    }

    public static void n(String str, String str2, Object obj) {
        String strG0 = g0(str);
        if (Log.isLoggable(strG0, 3)) {
            Log.d(strG0, String.format(str2, obj));
        }
    }

    public static byte[] o(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Expected a string of even length");
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = i3 * 2;
            int iDigit = Character.digit(str.charAt(i4), 16);
            int iDigit2 = Character.digit(str.charAt(i4 + 1), 16);
            if (iDigit == -1 || iDigit2 == -1) {
                throw new IllegalArgumentException("input is not hexadecimal");
            }
            bArr[i3] = (byte) ((iDigit * 16) + iDigit2);
        }
        return bArr;
    }

    public static int p(int i3, byte[] bArr, int i4, int i5, InterfaceC0296z interfaceC0296z, C0275d c0275d) {
        AbstractC0276e abstractC0276e = (AbstractC0276e) interfaceC0296z;
        int iW = W(bArr, i4, c0275d);
        abstractC0276e.i(c0275d.f3188b != 0);
        while (iW < i5) {
            int iU = U(bArr, iW, c0275d);
            if (i3 != c0275d.f3187a) {
                break;
            }
            iW = W(bArr, iU, c0275d);
            abstractC0276e.i(c0275d.f3188b != 0);
        }
        return iW;
    }

    public static void p0(TextView textView, int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException();
        }
        if (Build.VERSION.SDK_INT >= 28) {
            n.d(textView, i3);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i4 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i3 > Math.abs(i4)) {
            textView.setPadding(textView.getPaddingLeft(), i3 + i4, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static int q(byte[] bArr, int i3, C0275d c0275d) throws C {
        int iU = U(bArr, i3, c0275d);
        int i4 = c0275d.f3187a;
        if (i4 < 0) {
            throw C.e();
        }
        if (i4 > bArr.length - iU) {
            throw C.g();
        }
        if (i4 == 0) {
            c0275d.f3189c = AbstractC0280i.f3204g;
            return iU;
        }
        c0275d.f3189c = AbstractC0280i.i(bArr, iU, i4);
        return iU + i4;
    }

    public static void q0(TextView textView, int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException();
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i4 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i3 > Math.abs(i4)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i3 - i4);
        }
    }

    public static int r(int i3, byte[] bArr, int i4, int i5, InterfaceC0296z interfaceC0296z, C0275d c0275d) throws C {
        int iU = U(bArr, i4, c0275d);
        int i6 = c0275d.f3187a;
        if (i6 < 0) {
            throw C.e();
        }
        if (i6 > bArr.length - iU) {
            throw C.g();
        }
        if (i6 == 0) {
            interfaceC0296z.add(AbstractC0280i.f3204g);
        } else {
            interfaceC0296z.add(AbstractC0280i.i(bArr, iU, i6));
            iU += i6;
        }
        while (iU < i5) {
            int iU2 = U(bArr, iU, c0275d);
            if (i3 != c0275d.f3187a) {
                break;
            }
            iU = U(bArr, iU2, c0275d);
            int i7 = c0275d.f3187a;
            if (i7 < 0) {
                throw C.e();
            }
            if (i7 > bArr.length - iU) {
                throw C.g();
            }
            if (i7 == 0) {
                interfaceC0296z.add(AbstractC0280i.f3204g);
            } else {
                interfaceC0296z.add(AbstractC0280i.i(bArr, iU, i7));
                iU += i7;
            }
        }
        return iU;
    }

    public static void r0(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setTooltipText(charSequence);
            return;
        }
        k.r0 r0Var = k.r0.f4445j;
        if (r0Var != null && r0Var.f4447a == view) {
            k.r0.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new k.r0(view, charSequence);
            return;
        }
        k.r0 r0Var2 = k.r0.f4446k;
        if (r0Var2 != null && r0Var2.f4447a == view) {
            r0Var2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    public static double s(byte[] bArr, int i3) {
        return Double.longBitsToDouble(w(bArr, i3));
    }

    public static void s0(g gVar, final C0584k c0584k) {
        E e;
        i.e(gVar, "binaryMessenger");
        b2.l c0575b = (c0584k == null || (e = c0584k.f4989a) == null) ? new C0575b() : e.d();
        I1.C c3 = new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.getCName", c0575b, (f) null);
        if (c0584k != null) {
            final int i3 = 0;
            c3.p(new c() { // from class: m2.H
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    switch (i3) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName = (SslCertificate.DName) obj2;
                            try {
                                c0584k2.getClass();
                                listX = M0.a.v(dName.getCName());
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName2 = (SslCertificate.DName) obj3;
                            try {
                                c0584k3.getClass();
                                listX2 = M0.a.v(dName2.getDName());
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName3 = (SslCertificate.DName) obj4;
                            try {
                                c0584k4.getClass();
                                listX3 = M0.a.v(dName3.getOName());
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        default:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName4 = (SslCertificate.DName) obj5;
                            try {
                                c0584k5.getClass();
                                listX4 = M0.a.v(dName4.getUName());
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                    }
                }
            });
        } else {
            c3.p(null);
        }
        I1.C c4 = new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.getDName", c0575b, (f) null);
        if (c0584k != null) {
            final int i4 = 1;
            c4.p(new c() { // from class: m2.H
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    switch (i4) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName = (SslCertificate.DName) obj2;
                            try {
                                c0584k2.getClass();
                                listX = M0.a.v(dName.getCName());
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName2 = (SslCertificate.DName) obj3;
                            try {
                                c0584k3.getClass();
                                listX2 = M0.a.v(dName2.getDName());
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName3 = (SslCertificate.DName) obj4;
                            try {
                                c0584k4.getClass();
                                listX3 = M0.a.v(dName3.getOName());
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        default:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName4 = (SslCertificate.DName) obj5;
                            try {
                                c0584k5.getClass();
                                listX4 = M0.a.v(dName4.getUName());
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                    }
                }
            });
        } else {
            c4.p(null);
        }
        I1.C c5 = new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.getOName", c0575b, (f) null);
        if (c0584k != null) {
            final int i5 = 2;
            c5.p(new c() { // from class: m2.H
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    switch (i5) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName = (SslCertificate.DName) obj2;
                            try {
                                c0584k2.getClass();
                                listX = M0.a.v(dName.getCName());
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName2 = (SslCertificate.DName) obj3;
                            try {
                                c0584k3.getClass();
                                listX2 = M0.a.v(dName2.getDName());
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName3 = (SslCertificate.DName) obj4;
                            try {
                                c0584k4.getClass();
                                listX3 = M0.a.v(dName3.getOName());
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        default:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName4 = (SslCertificate.DName) obj5;
                            try {
                                c0584k5.getClass();
                                listX4 = M0.a.v(dName4.getUName());
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                    }
                }
            });
        } else {
            c5.p(null);
        }
        I1.C c6 = new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.getUName", c0575b, (f) null);
        if (c0584k == null) {
            c6.p(null);
        } else {
            final int i6 = 3;
            c6.p(new c() { // from class: m2.H
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    switch (i6) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName = (SslCertificate.DName) obj2;
                            try {
                                c0584k2.getClass();
                                listX = M0.a.v(dName.getCName());
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName2 = (SslCertificate.DName) obj3;
                            try {
                                c0584k3.getClass();
                                listX2 = M0.a.v(dName2.getDName());
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName3 = (SslCertificate.DName) obj4;
                            try {
                                c0584k4.getClass();
                                listX3 = M0.a.v(dName3.getOName());
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        default:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName4 = (SslCertificate.DName) obj5;
                            try {
                                c0584k5.getClass();
                                listX4 = M0.a.v(dName4.getUName());
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                    }
                }
            });
        }
    }

    public static int t(int i3, byte[] bArr, int i4, int i5, InterfaceC0296z interfaceC0296z, C0275d c0275d) {
        AbstractC0284m abstractC0284m = (AbstractC0284m) interfaceC0296z;
        abstractC0284m.i(s(bArr, i4));
        int i6 = i4 + 8;
        while (i6 < i5) {
            int iU = U(bArr, i6, c0275d);
            if (i3 != c0275d.f3187a) {
                break;
            }
            abstractC0284m.i(Double.longBitsToDouble(w(bArr, iU)));
            i6 = iU + 8;
        }
        return i6;
    }

    public static void t0(g gVar, final C0588o c0588o) {
        E e;
        i.e(gVar, "binaryMessenger");
        b2.l c0575b = (c0588o == null || (e = c0588o.f5001a) == null) ? new C0575b() : e.d();
        I1.C c3 = new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.instance", c0575b, (f) null);
        if (c0588o != null) {
            final int i3 = 0;
            c3.p(new c() { // from class: m2.D
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    switch (i3) {
                        case 0:
                            C0588o c0588o2 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj2).longValue();
                            try {
                                I1.E e3 = c0588o2.f5001a;
                                ((C0577d) e3.f520h).a(jLongValue, (C0593t) e3.f523k);
                                listX = M0.a.v(null);
                                break;
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            return;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C0593t c0593t = (C0593t) obj3;
                            Object obj4 = list.get(1);
                            A2.i.c(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj4;
                            try {
                                c0588o3.getClass();
                                try {
                                    String[] list2 = c0593t.f5016a.list(str);
                                    listX2 = M0.a.v(list2 == null ? new ArrayList() : Arrays.asList(list2));
                                } catch (IOException e4) {
                                    throw new RuntimeException(e4.getMessage());
                                }
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            return;
                        default:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj5 = list3.get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C0593t c0593t2 = (C0593t) obj5;
                            Object obj6 = list3.get(1);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                c0588o4.getClass();
                                listX3 = M0.a.v(((String) ((V1.e) c0593t2.f5017b.f970g).f1893d.f640c) + File.separator + str2);
                                break;
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            return;
                    }
                }
            });
        } else {
            c3.p(null);
        }
        I1.C c4 = new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.list", c0575b, (f) null);
        if (c0588o != null) {
            final int i4 = 1;
            c4.p(new c() { // from class: m2.D
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    switch (i4) {
                        case 0:
                            C0588o c0588o2 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj2).longValue();
                            try {
                                I1.E e3 = c0588o2.f5001a;
                                ((C0577d) e3.f520h).a(jLongValue, (C0593t) e3.f523k);
                                listX = M0.a.v(null);
                                break;
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            return;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C0593t c0593t = (C0593t) obj3;
                            Object obj4 = list.get(1);
                            A2.i.c(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj4;
                            try {
                                c0588o3.getClass();
                                try {
                                    String[] list2 = c0593t.f5016a.list(str);
                                    listX2 = M0.a.v(list2 == null ? new ArrayList() : Arrays.asList(list2));
                                } catch (IOException e4) {
                                    throw new RuntimeException(e4.getMessage());
                                }
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            return;
                        default:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj5 = list3.get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C0593t c0593t2 = (C0593t) obj5;
                            Object obj6 = list3.get(1);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                c0588o4.getClass();
                                listX3 = M0.a.v(((String) ((V1.e) c0593t2.f5017b.f970g).f1893d.f640c) + File.separator + str2);
                                break;
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            return;
                    }
                }
            });
        } else {
            c4.p(null);
        }
        I1.C c5 = new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.getAssetFilePathByName", c0575b, (f) null);
        if (c0588o == null) {
            c5.p(null);
        } else {
            final int i5 = 2;
            c5.p(new c() { // from class: m2.D
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    switch (i5) {
                        case 0:
                            C0588o c0588o2 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj2).longValue();
                            try {
                                I1.E e3 = c0588o2.f5001a;
                                ((C0577d) e3.f520h).a(jLongValue, (C0593t) e3.f523k);
                                listX = M0.a.v(null);
                                break;
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            return;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C0593t c0593t = (C0593t) obj3;
                            Object obj4 = list.get(1);
                            A2.i.c(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj4;
                            try {
                                c0588o3.getClass();
                                try {
                                    String[] list2 = c0593t.f5016a.list(str);
                                    listX2 = M0.a.v(list2 == null ? new ArrayList() : Arrays.asList(list2));
                                } catch (IOException e4) {
                                    throw new RuntimeException(e4.getMessage());
                                }
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            return;
                        default:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj5 = list3.get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C0593t c0593t2 = (C0593t) obj5;
                            Object obj6 = list3.get(1);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                c0588o4.getClass();
                                listX3 = M0.a.v(((String) ((V1.e) c0593t2.f5017b.f970g).f1893d.f640c) + File.separator + str2);
                                break;
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            return;
                    }
                }
            });
        }
    }

    public static int u(byte[] bArr, int i3) {
        return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
    }

    public static void u0(g gVar, final C0588o c0588o) {
        E e;
        i.e(gVar, "binaryMessenger");
        b2.l c0575b = (c0588o == null || (e = c0588o.f5001a) == null) ? new C0575b() : e.d();
        I1.C c3 = new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setDomStorageEnabled", c0575b, (f) null);
        if (c0588o != null) {
            final int i3 = 0;
            c3.p(new c() { // from class: m2.L
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    switch (i3) {
                        case 0:
                            C0588o c0588o2 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0588o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0588o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0588o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0588o c0588o5 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0588o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0588o c0588o6 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0588o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0588o c0588o7 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            A2.i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0588o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0588o c0588o8 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            A2.i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            A2.i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0588o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0588o c0588o9 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            A2.i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0588o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0588o c0588o10 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0588o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0588o c0588o11 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            A2.i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            A2.i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0588o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0588o c0588o12 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            A2.i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0588o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listX11 = M0.a.v(null);
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0588o c0588o13 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            A2.i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0588o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0588o c0588o14 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            A2.i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0588o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listX13 = M0.a.v(null);
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0588o c0588o15 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            A2.i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0588o15.getClass();
                                listX14 = M0.a.v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0588o c0588o16 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0597x enumC0597x = (EnumC0597x) obj29;
                            try {
                                c0588o16.getClass();
                                int iOrdinal = enumC0597x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0588o c0588o17 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0588o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        default:
                            C0588o c0588o18 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            A2.i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0588o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                    }
                }
            });
        } else {
            c3.p(null);
        }
        I1.C c4 = new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setJavaScriptCanOpenWindowsAutomatically", c0575b, (f) null);
        if (c0588o != null) {
            final int i4 = 15;
            c4.p(new c() { // from class: m2.L
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    switch (i4) {
                        case 0:
                            C0588o c0588o2 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0588o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0588o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0588o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0588o c0588o5 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0588o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0588o c0588o6 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0588o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0588o c0588o7 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            A2.i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0588o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0588o c0588o8 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            A2.i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            A2.i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0588o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0588o c0588o9 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            A2.i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0588o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0588o c0588o10 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0588o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0588o c0588o11 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            A2.i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            A2.i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0588o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0588o c0588o12 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            A2.i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0588o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listX11 = M0.a.v(null);
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0588o c0588o13 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            A2.i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0588o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0588o c0588o14 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            A2.i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0588o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listX13 = M0.a.v(null);
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0588o c0588o15 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            A2.i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0588o15.getClass();
                                listX14 = M0.a.v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0588o c0588o16 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0597x enumC0597x = (EnumC0597x) obj29;
                            try {
                                c0588o16.getClass();
                                int iOrdinal = enumC0597x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0588o c0588o17 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0588o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        default:
                            C0588o c0588o18 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            A2.i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0588o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                    }
                }
            });
        } else {
            c4.p(null);
        }
        I1.C c5 = new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setSupportMultipleWindows", c0575b, (f) null);
        if (c0588o != null) {
            final int i5 = 16;
            c5.p(new c() { // from class: m2.L
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    switch (i5) {
                        case 0:
                            C0588o c0588o2 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0588o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0588o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0588o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0588o c0588o5 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0588o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0588o c0588o6 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0588o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0588o c0588o7 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            A2.i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0588o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0588o c0588o8 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            A2.i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            A2.i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0588o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0588o c0588o9 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            A2.i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0588o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0588o c0588o10 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0588o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0588o c0588o11 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            A2.i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            A2.i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0588o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0588o c0588o12 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            A2.i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0588o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listX11 = M0.a.v(null);
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0588o c0588o13 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            A2.i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0588o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0588o c0588o14 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            A2.i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0588o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listX13 = M0.a.v(null);
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0588o c0588o15 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            A2.i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0588o15.getClass();
                                listX14 = M0.a.v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0588o c0588o16 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0597x enumC0597x = (EnumC0597x) obj29;
                            try {
                                c0588o16.getClass();
                                int iOrdinal = enumC0597x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0588o c0588o17 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0588o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        default:
                            C0588o c0588o18 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            A2.i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0588o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                    }
                }
            });
        } else {
            c5.p(null);
        }
        I1.C c6 = new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setJavaScriptEnabled", c0575b, (f) null);
        if (c0588o != null) {
            final int i6 = 1;
            c6.p(new c() { // from class: m2.L
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    switch (i6) {
                        case 0:
                            C0588o c0588o2 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0588o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0588o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0588o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0588o c0588o5 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0588o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0588o c0588o6 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0588o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0588o c0588o7 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            A2.i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0588o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0588o c0588o8 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            A2.i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            A2.i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0588o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0588o c0588o9 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            A2.i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0588o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0588o c0588o10 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0588o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0588o c0588o11 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            A2.i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            A2.i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0588o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0588o c0588o12 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            A2.i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0588o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listX11 = M0.a.v(null);
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0588o c0588o13 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            A2.i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0588o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0588o c0588o14 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            A2.i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0588o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listX13 = M0.a.v(null);
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0588o c0588o15 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            A2.i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0588o15.getClass();
                                listX14 = M0.a.v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0588o c0588o16 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0597x enumC0597x = (EnumC0597x) obj29;
                            try {
                                c0588o16.getClass();
                                int iOrdinal = enumC0597x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0588o c0588o17 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0588o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        default:
                            C0588o c0588o18 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            A2.i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0588o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                    }
                }
            });
        } else {
            c6.p(null);
        }
        I1.C c7 = new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setUserAgentString", c0575b, (f) null);
        if (c0588o != null) {
            final int i7 = 2;
            c7.p(new c() { // from class: m2.L
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    switch (i7) {
                        case 0:
                            C0588o c0588o2 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0588o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0588o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0588o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0588o c0588o5 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0588o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0588o c0588o6 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0588o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0588o c0588o7 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            A2.i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0588o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0588o c0588o8 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            A2.i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            A2.i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0588o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0588o c0588o9 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            A2.i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0588o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0588o c0588o10 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0588o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0588o c0588o11 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            A2.i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            A2.i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0588o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0588o c0588o12 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            A2.i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0588o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listX11 = M0.a.v(null);
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0588o c0588o13 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            A2.i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0588o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0588o c0588o14 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            A2.i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0588o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listX13 = M0.a.v(null);
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0588o c0588o15 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            A2.i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0588o15.getClass();
                                listX14 = M0.a.v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0588o c0588o16 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0597x enumC0597x = (EnumC0597x) obj29;
                            try {
                                c0588o16.getClass();
                                int iOrdinal = enumC0597x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0588o c0588o17 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0588o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        default:
                            C0588o c0588o18 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            A2.i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0588o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                    }
                }
            });
        } else {
            c7.p(null);
        }
        I1.C c8 = new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setMediaPlaybackRequiresUserGesture", c0575b, (f) null);
        if (c0588o != null) {
            final int i8 = 3;
            c8.p(new c() { // from class: m2.L
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    switch (i8) {
                        case 0:
                            C0588o c0588o2 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0588o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0588o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0588o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0588o c0588o5 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0588o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0588o c0588o6 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0588o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0588o c0588o7 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            A2.i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0588o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0588o c0588o8 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            A2.i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            A2.i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0588o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0588o c0588o9 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            A2.i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0588o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0588o c0588o10 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0588o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0588o c0588o11 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            A2.i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            A2.i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0588o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0588o c0588o12 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            A2.i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0588o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listX11 = M0.a.v(null);
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0588o c0588o13 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            A2.i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0588o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0588o c0588o14 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            A2.i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0588o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listX13 = M0.a.v(null);
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0588o c0588o15 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            A2.i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0588o15.getClass();
                                listX14 = M0.a.v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0588o c0588o16 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0597x enumC0597x = (EnumC0597x) obj29;
                            try {
                                c0588o16.getClass();
                                int iOrdinal = enumC0597x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0588o c0588o17 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0588o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        default:
                            C0588o c0588o18 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            A2.i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0588o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                    }
                }
            });
        } else {
            c8.p(null);
        }
        I1.C c9 = new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setSupportZoom", c0575b, (f) null);
        if (c0588o != null) {
            final int i9 = 4;
            c9.p(new c() { // from class: m2.L
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    switch (i9) {
                        case 0:
                            C0588o c0588o2 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0588o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0588o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0588o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0588o c0588o5 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0588o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0588o c0588o6 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0588o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0588o c0588o7 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            A2.i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0588o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0588o c0588o8 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            A2.i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            A2.i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0588o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0588o c0588o9 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            A2.i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0588o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0588o c0588o10 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0588o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0588o c0588o11 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            A2.i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            A2.i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0588o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0588o c0588o12 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            A2.i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0588o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listX11 = M0.a.v(null);
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0588o c0588o13 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            A2.i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0588o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0588o c0588o14 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            A2.i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0588o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listX13 = M0.a.v(null);
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0588o c0588o15 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            A2.i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0588o15.getClass();
                                listX14 = M0.a.v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0588o c0588o16 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0597x enumC0597x = (EnumC0597x) obj29;
                            try {
                                c0588o16.getClass();
                                int iOrdinal = enumC0597x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0588o c0588o17 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0588o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        default:
                            C0588o c0588o18 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            A2.i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0588o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                    }
                }
            });
        } else {
            c9.p(null);
        }
        I1.C c10 = new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setLoadWithOverviewMode", c0575b, (f) null);
        if (c0588o != null) {
            final int i10 = 5;
            c10.p(new c() { // from class: m2.L
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    switch (i10) {
                        case 0:
                            C0588o c0588o2 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0588o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0588o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0588o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0588o c0588o5 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0588o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0588o c0588o6 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0588o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0588o c0588o7 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            A2.i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0588o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0588o c0588o8 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            A2.i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            A2.i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0588o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0588o c0588o9 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            A2.i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0588o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0588o c0588o10 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0588o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0588o c0588o11 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            A2.i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            A2.i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0588o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0588o c0588o12 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            A2.i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0588o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listX11 = M0.a.v(null);
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0588o c0588o13 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            A2.i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0588o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0588o c0588o14 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            A2.i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0588o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listX13 = M0.a.v(null);
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0588o c0588o15 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            A2.i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0588o15.getClass();
                                listX14 = M0.a.v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0588o c0588o16 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0597x enumC0597x = (EnumC0597x) obj29;
                            try {
                                c0588o16.getClass();
                                int iOrdinal = enumC0597x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0588o c0588o17 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0588o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        default:
                            C0588o c0588o18 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            A2.i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0588o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                    }
                }
            });
        } else {
            c10.p(null);
        }
        I1.C c11 = new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setUseWideViewPort", c0575b, (f) null);
        if (c0588o != null) {
            final int i11 = 6;
            c11.p(new c() { // from class: m2.L
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    switch (i11) {
                        case 0:
                            C0588o c0588o2 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0588o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0588o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0588o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0588o c0588o5 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0588o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0588o c0588o6 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0588o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0588o c0588o7 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            A2.i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0588o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0588o c0588o8 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            A2.i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            A2.i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0588o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0588o c0588o9 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            A2.i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0588o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0588o c0588o10 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0588o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0588o c0588o11 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            A2.i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            A2.i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0588o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0588o c0588o12 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            A2.i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0588o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listX11 = M0.a.v(null);
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0588o c0588o13 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            A2.i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0588o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0588o c0588o14 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            A2.i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0588o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listX13 = M0.a.v(null);
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0588o c0588o15 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            A2.i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0588o15.getClass();
                                listX14 = M0.a.v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0588o c0588o16 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0597x enumC0597x = (EnumC0597x) obj29;
                            try {
                                c0588o16.getClass();
                                int iOrdinal = enumC0597x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0588o c0588o17 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0588o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        default:
                            C0588o c0588o18 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            A2.i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0588o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                    }
                }
            });
        } else {
            c11.p(null);
        }
        I1.C c12 = new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setDisplayZoomControls", c0575b, (f) null);
        if (c0588o != null) {
            final int i12 = 7;
            c12.p(new c() { // from class: m2.L
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    switch (i12) {
                        case 0:
                            C0588o c0588o2 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0588o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0588o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0588o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0588o c0588o5 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0588o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0588o c0588o6 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0588o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0588o c0588o7 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            A2.i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0588o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0588o c0588o8 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            A2.i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            A2.i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0588o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0588o c0588o9 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            A2.i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0588o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0588o c0588o10 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0588o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0588o c0588o11 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            A2.i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            A2.i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0588o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0588o c0588o12 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            A2.i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0588o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listX11 = M0.a.v(null);
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0588o c0588o13 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            A2.i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0588o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0588o c0588o14 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            A2.i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0588o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listX13 = M0.a.v(null);
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0588o c0588o15 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            A2.i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0588o15.getClass();
                                listX14 = M0.a.v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0588o c0588o16 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0597x enumC0597x = (EnumC0597x) obj29;
                            try {
                                c0588o16.getClass();
                                int iOrdinal = enumC0597x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0588o c0588o17 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0588o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        default:
                            C0588o c0588o18 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            A2.i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0588o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                    }
                }
            });
        } else {
            c12.p(null);
        }
        I1.C c13 = new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setBuiltInZoomControls", c0575b, (f) null);
        if (c0588o != null) {
            final int i13 = 8;
            c13.p(new c() { // from class: m2.L
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    switch (i13) {
                        case 0:
                            C0588o c0588o2 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0588o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0588o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0588o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0588o c0588o5 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0588o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0588o c0588o6 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0588o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0588o c0588o7 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            A2.i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0588o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0588o c0588o8 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            A2.i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            A2.i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0588o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0588o c0588o9 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            A2.i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0588o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0588o c0588o10 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0588o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0588o c0588o11 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            A2.i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            A2.i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0588o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0588o c0588o12 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            A2.i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0588o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listX11 = M0.a.v(null);
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0588o c0588o13 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            A2.i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0588o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0588o c0588o14 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            A2.i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0588o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listX13 = M0.a.v(null);
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0588o c0588o15 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            A2.i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0588o15.getClass();
                                listX14 = M0.a.v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0588o c0588o16 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0597x enumC0597x = (EnumC0597x) obj29;
                            try {
                                c0588o16.getClass();
                                int iOrdinal = enumC0597x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0588o c0588o17 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0588o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        default:
                            C0588o c0588o18 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            A2.i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0588o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                    }
                }
            });
        } else {
            c13.p(null);
        }
        I1.C c14 = new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setAllowFileAccess", c0575b, (f) null);
        if (c0588o != null) {
            final int i14 = 9;
            c14.p(new c() { // from class: m2.L
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    switch (i14) {
                        case 0:
                            C0588o c0588o2 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0588o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0588o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0588o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0588o c0588o5 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0588o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0588o c0588o6 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0588o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0588o c0588o7 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            A2.i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0588o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0588o c0588o8 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            A2.i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            A2.i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0588o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0588o c0588o9 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            A2.i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0588o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0588o c0588o10 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0588o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0588o c0588o11 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            A2.i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            A2.i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0588o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0588o c0588o12 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            A2.i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0588o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listX11 = M0.a.v(null);
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0588o c0588o13 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            A2.i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0588o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0588o c0588o14 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            A2.i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0588o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listX13 = M0.a.v(null);
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0588o c0588o15 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            A2.i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0588o15.getClass();
                                listX14 = M0.a.v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0588o c0588o16 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0597x enumC0597x = (EnumC0597x) obj29;
                            try {
                                c0588o16.getClass();
                                int iOrdinal = enumC0597x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0588o c0588o17 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0588o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        default:
                            C0588o c0588o18 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            A2.i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0588o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                    }
                }
            });
        } else {
            c14.p(null);
        }
        I1.C c15 = new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setAllowContentAccess", c0575b, (f) null);
        if (c0588o != null) {
            final int i15 = 10;
            c15.p(new c() { // from class: m2.L
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    switch (i15) {
                        case 0:
                            C0588o c0588o2 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0588o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0588o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0588o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0588o c0588o5 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0588o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0588o c0588o6 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0588o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0588o c0588o7 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            A2.i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0588o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0588o c0588o8 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            A2.i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            A2.i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0588o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0588o c0588o9 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            A2.i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0588o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0588o c0588o10 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0588o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0588o c0588o11 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            A2.i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            A2.i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0588o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0588o c0588o12 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            A2.i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0588o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listX11 = M0.a.v(null);
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0588o c0588o13 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            A2.i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0588o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0588o c0588o14 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            A2.i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0588o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listX13 = M0.a.v(null);
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0588o c0588o15 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            A2.i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0588o15.getClass();
                                listX14 = M0.a.v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0588o c0588o16 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0597x enumC0597x = (EnumC0597x) obj29;
                            try {
                                c0588o16.getClass();
                                int iOrdinal = enumC0597x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0588o c0588o17 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0588o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        default:
                            C0588o c0588o18 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            A2.i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0588o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                    }
                }
            });
        } else {
            c15.p(null);
        }
        I1.C c16 = new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setGeolocationEnabled", c0575b, (f) null);
        if (c0588o != null) {
            final int i16 = 11;
            c16.p(new c() { // from class: m2.L
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    switch (i16) {
                        case 0:
                            C0588o c0588o2 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0588o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0588o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0588o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0588o c0588o5 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0588o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0588o c0588o6 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0588o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0588o c0588o7 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            A2.i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0588o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0588o c0588o8 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            A2.i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            A2.i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0588o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0588o c0588o9 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            A2.i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0588o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0588o c0588o10 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0588o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0588o c0588o11 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            A2.i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            A2.i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0588o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0588o c0588o12 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            A2.i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0588o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listX11 = M0.a.v(null);
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0588o c0588o13 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            A2.i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0588o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0588o c0588o14 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            A2.i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0588o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listX13 = M0.a.v(null);
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0588o c0588o15 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            A2.i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0588o15.getClass();
                                listX14 = M0.a.v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0588o c0588o16 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0597x enumC0597x = (EnumC0597x) obj29;
                            try {
                                c0588o16.getClass();
                                int iOrdinal = enumC0597x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0588o c0588o17 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0588o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        default:
                            C0588o c0588o18 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            A2.i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0588o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                    }
                }
            });
        } else {
            c16.p(null);
        }
        I1.C c17 = new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setTextZoom", c0575b, (f) null);
        if (c0588o != null) {
            final int i17 = 12;
            c17.p(new c() { // from class: m2.L
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    switch (i17) {
                        case 0:
                            C0588o c0588o2 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0588o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0588o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0588o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0588o c0588o5 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0588o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0588o c0588o6 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0588o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0588o c0588o7 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            A2.i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0588o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0588o c0588o8 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            A2.i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            A2.i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0588o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0588o c0588o9 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            A2.i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0588o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0588o c0588o10 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0588o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0588o c0588o11 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            A2.i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            A2.i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0588o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0588o c0588o12 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            A2.i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0588o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listX11 = M0.a.v(null);
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0588o c0588o13 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            A2.i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0588o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0588o c0588o14 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            A2.i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0588o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listX13 = M0.a.v(null);
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0588o c0588o15 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            A2.i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0588o15.getClass();
                                listX14 = M0.a.v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0588o c0588o16 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0597x enumC0597x = (EnumC0597x) obj29;
                            try {
                                c0588o16.getClass();
                                int iOrdinal = enumC0597x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0588o c0588o17 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0588o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        default:
                            C0588o c0588o18 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            A2.i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0588o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                    }
                }
            });
        } else {
            c17.p(null);
        }
        I1.C c18 = new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.getUserAgentString", c0575b, (f) null);
        if (c0588o != null) {
            final int i18 = 13;
            c18.p(new c() { // from class: m2.L
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    switch (i18) {
                        case 0:
                            C0588o c0588o2 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0588o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0588o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0588o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0588o c0588o5 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0588o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0588o c0588o6 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0588o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0588o c0588o7 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            A2.i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0588o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0588o c0588o8 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            A2.i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            A2.i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0588o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0588o c0588o9 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            A2.i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0588o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0588o c0588o10 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0588o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0588o c0588o11 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            A2.i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            A2.i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0588o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0588o c0588o12 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            A2.i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0588o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listX11 = M0.a.v(null);
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0588o c0588o13 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            A2.i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0588o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0588o c0588o14 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            A2.i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0588o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listX13 = M0.a.v(null);
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0588o c0588o15 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            A2.i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0588o15.getClass();
                                listX14 = M0.a.v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0588o c0588o16 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0597x enumC0597x = (EnumC0597x) obj29;
                            try {
                                c0588o16.getClass();
                                int iOrdinal = enumC0597x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0588o c0588o17 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0588o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        default:
                            C0588o c0588o18 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            A2.i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0588o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                    }
                }
            });
        } else {
            c18.p(null);
        }
        I1.C c19 = new I1.C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setMixedContentMode", c0575b, (f) null);
        if (c0588o == null) {
            c19.p(null);
        } else {
            final int i19 = 14;
            c19.p(new c() { // from class: m2.L
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    List listX7;
                    List listX8;
                    List listX9;
                    List listX10;
                    List listX11;
                    List listX12;
                    List listX13;
                    List listX14;
                    List listX15;
                    List listX16;
                    List listX17;
                    switch (i19) {
                        case 0:
                            C0588o c0588o2 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            A2.i.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c0588o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c0588o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c0588o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0588o c0588o5 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0588o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0588o c0588o6 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0588o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        case 5:
                            C0588o c0588o7 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            A2.i.c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0588o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                        case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0588o c0588o8 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            A2.i.c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            A2.i.c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c0588o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listX7 = M0.a.v(null);
                            } catch (Throwable th7) {
                                listX7 = T2.a.X(th7);
                            }
                            gVar2.f(listX7);
                            break;
                        case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0588o c0588o9 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            A2.i.c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            A2.i.c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c0588o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listX8 = M0.a.v(null);
                            } catch (Throwable th8) {
                                listX8 = T2.a.X(th8);
                            }
                            gVar2.f(listX8);
                            break;
                        case M.k.BYTES_FIELD_NUMBER /* 8 */:
                            C0588o c0588o10 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            A2.i.c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            A2.i.c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c0588o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listX9 = M0.a.v(null);
                            } catch (Throwable th9) {
                                listX9 = T2.a.X(th9);
                            }
                            gVar2.f(listX9);
                            break;
                        case 9:
                            C0588o c0588o11 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            A2.i.c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            A2.i.c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c0588o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listX10 = M0.a.v(null);
                            } catch (Throwable th10) {
                                listX10 = T2.a.X(th10);
                            }
                            gVar2.f(listX10);
                            break;
                        case 10:
                            C0588o c0588o12 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            A2.i.c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            A2.i.c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c0588o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listX11 = M0.a.v(null);
                            } catch (Throwable th11) {
                                listX11 = T2.a.X(th11);
                            }
                            gVar2.f(listX11);
                            break;
                        case 11:
                            C0588o c0588o13 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            A2.i.c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            A2.i.c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c0588o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listX12 = M0.a.v(null);
                            } catch (Throwable th12) {
                                listX12 = T2.a.X(th12);
                            }
                            gVar2.f(listX12);
                            break;
                        case 12:
                            C0588o c0588o14 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            A2.i.c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            A2.i.c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c0588o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listX13 = M0.a.v(null);
                            } catch (Throwable th13) {
                                listX13 = T2.a.X(th13);
                            }
                            gVar2.f(listX13);
                            break;
                        case 13:
                            C0588o c0588o15 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            A2.i.c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c0588o15.getClass();
                                listX14 = M0.a.v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listX14 = T2.a.X(th14);
                            }
                            gVar2.f(listX14);
                            break;
                        case 14:
                            C0588o c0588o16 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            A2.i.c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            A2.i.c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC0597x enumC0597x = (EnumC0597x) obj29;
                            try {
                                c0588o16.getClass();
                                int iOrdinal = enumC0597x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listX15 = M0.a.v(null);
                            } catch (Throwable th15) {
                                listX15 = T2.a.X(th15);
                            }
                            gVar2.f(listX15);
                            break;
                        case 15:
                            C0588o c0588o17 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            A2.i.c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            A2.i.c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c0588o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listX16 = M0.a.v(null);
                            } catch (Throwable th16) {
                                listX16 = T2.a.X(th16);
                            }
                            gVar2.f(listX16);
                            break;
                        default:
                            C0588o c0588o18 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            A2.i.c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            A2.i.c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c0588o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listX17 = M0.a.v(null);
                            } catch (Throwable th17) {
                                listX17 = T2.a.X(th17);
                            }
                            gVar2.f(listX17);
                            break;
                    }
                }
            });
        }
    }

    public static int v(int i3, byte[] bArr, int i4, int i5, InterfaceC0296z interfaceC0296z, C0275d c0275d) {
        AbstractC0294x abstractC0294x = (AbstractC0294x) interfaceC0296z;
        abstractC0294x.i(u(bArr, i4));
        int i6 = i4 + 4;
        while (i6 < i5) {
            int iU = U(bArr, i6, c0275d);
            if (i3 != c0275d.f3187a) {
                break;
            }
            abstractC0294x.i(u(bArr, iU));
            i6 = iU + 4;
        }
        return i6;
    }

    public static void v0(byte[] bArr, long j3, int i3) {
        int i4 = 0;
        while (i4 < 4) {
            bArr[i3 + i4] = (byte) (255 & j3);
            i4++;
            j3 >>= 8;
        }
    }

    public static long w(byte[] bArr, int i3) {
        return ((((long) bArr[i3 + 7]) & 255) << 56) | (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i3 + 6]) & 255) << 48);
    }

    public static byte[] w0(C0029d c0029d) throws IOException {
        ArrayDeque arrayDeque = new ArrayDeque(20);
        int iMin = Math.min(8192, Math.max(128, Integer.highestOneBit(0) * 2));
        int i3 = 0;
        while (i3 < 2147483639) {
            int iMin2 = Math.min(iMin, 2147483639 - i3);
            byte[] bArr = new byte[iMin2];
            arrayDeque.add(bArr);
            int i4 = 0;
            while (i4 < iMin2) {
                int i5 = c0029d.read(bArr, i4, iMin2 - i4);
                if (i5 == -1) {
                    return g(arrayDeque, i3);
                }
                i4 += i5;
                i3 += i5;
            }
            long j3 = ((long) iMin) * ((long) (iMin < 4096 ? 4 : 2));
            iMin = j3 > 2147483647L ? Integer.MAX_VALUE : j3 < -2147483648L ? Integer.MIN_VALUE : (int) j3;
        }
        if (c0029d.read() == -1) {
            return g(arrayDeque, 2147483639);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }

    public static int x(int i3, byte[] bArr, int i4, int i5, InterfaceC0296z interfaceC0296z, C0275d c0275d) {
        J j3 = (J) interfaceC0296z;
        j3.i(w(bArr, i4));
        int i6 = i4 + 8;
        while (i6 < i5) {
            int iU = U(bArr, i6, c0275d);
            if (i3 != c0275d.f3187a) {
                break;
            }
            j3.i(w(bArr, iU));
            i6 = iU + 8;
        }
        return i6;
    }

    public static ActionMode.Callback x0(ActionMode.Callback callback, TextView textView) {
        int i3 = Build.VERSION.SDK_INT;
        return (i3 < 26 || i3 > 27 || (callback instanceof o) || callback == null) ? callback : new o(callback, textView);
    }

    public static float y(byte[] bArr, int i3) {
        return Float.intBitsToFloat(u(bArr, i3));
    }

    public static ArrayList y0(Exception exc) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(exc.toString());
        arrayList.add(exc.getClass().getSimpleName());
        arrayList.add("Cause: " + exc.getCause() + ", Stacktrace: " + Log.getStackTraceString(exc));
        return arrayList;
    }

    public static int z(int i3, byte[] bArr, int i4, int i5, InterfaceC0296z interfaceC0296z, C0275d c0275d) {
        AbstractC0289s abstractC0289s = (AbstractC0289s) interfaceC0296z;
        abstractC0289s.i(y(bArr, i4));
        int i6 = i4 + 4;
        while (i6 < i5) {
            int iU = U(bArr, i6, c0275d);
            if (i3 != c0275d.f3187a) {
                break;
            }
            abstractC0289s.i(Float.intBitsToFloat(u(bArr, iU)));
            i6 = iU + 4;
        }
        return i6;
    }

    public static ArrayList z0(Throwable th) {
        ArrayList arrayList = new ArrayList(3);
        if (th instanceof C0372b) {
            C0372b c0372b = (C0372b) th;
            arrayList.add(c0372b.f3634f);
            arrayList.add(c0372b.getMessage());
            arrayList.add(c0372b.f3635g);
        } else {
            arrayList.add(th.toString());
            arrayList.add(th.getClass().getSimpleName());
            arrayList.add("Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        }
        return arrayList;
    }

    public abstract void B0(byte[] bArr, int i3, int i4);

    public abstract String S(byte[] bArr, int i3, int i4);

    public abstract int a0(String str, byte[] bArr, int i3, int i4);

    public abstract boolean b(p.g gVar, C0628c c0628c);

    public abstract boolean c(p.g gVar, Object obj, Object obj2);

    public abstract boolean d(p.g gVar, p.f fVar, p.f fVar2);

    public abstract void n0(p.f fVar, p.f fVar2);

    public abstract void o0(p.f fVar, Thread thread);
}
