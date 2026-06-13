package p091a;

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
import com.google.android.gms.internal.play_billing.AbstractC1197q0;
import com.google.crypto.tink.shaded.protobuf.AbstractC1234A;
import com.google.crypto.tink.shaded.protobuf.AbstractC1243J;
import com.google.crypto.tink.shaded.protobuf.AbstractC1267e;
import com.google.crypto.tink.shaded.protobuf.AbstractC1275i;
import com.google.crypto.tink.shaded.protobuf.AbstractC1283m;
import com.google.crypto.tink.shaded.protobuf.AbstractC1294r0;
import com.google.crypto.tink.shaded.protobuf.AbstractC1295s;
import com.google.crypto.tink.shaded.protobuf.AbstractC1300x;
import com.google.crypto.tink.shaded.protobuf.C1236C;
import com.google.crypto.tink.shaded.protobuf.C1252T;
import com.google.crypto.tink.shaded.protobuf.C1265d;
import com.google.crypto.tink.shaded.protobuf.C1270f0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1264c0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC1302z;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p003A2.AbstractC0011i;
import p003A2.InterfaceC0006d;
import p004B.C0050c;
import p022F2.InterfaceC0191b;
import p023G.AbstractC0204l;
import p023G.AbstractC0205m;
import p023G.AbstractC0206n;
import p023G.ActionModeCallbackC0207o;
import p024G0.C0214f;
import p033I1.C0271C;
import p033I1.C0273E;
import p033I1.C0291d;
import p033I1.C0294g;
import p040K1.C0446a;
import p045M.C0510k;
import p046M0.AbstractC0511a;
import p056P.AbstractC0602b;
import p071T.AbstractC0754t;
import p071T.C0722C;
import p071T.C0755u;
import p074T2.AbstractC0776a;
import p079V1.C0794e;
import p090Z0.AbstractC0870d;
import p094a2.C0878d;
import p098b2.InterfaceC1026c;
import p098b2.InterfaceC1030g;
import p098b2.InterfaceC1035l;
import p123i2.C1427b;
import p128k.AbstractC1664d0;
import p128k.C1695t;
import p128k.ViewOnLongClickListenerC1692r0;
import p136m0.AbstractC1790H;
import p136m0.C1799g;
import p136m0.C1800h;
import p136m0.C1817y;
import p138m2.C1832F;
import p138m2.C1854b;
import p138m2.C1867k;
import p138m2.C1871o;
import p147p.AbstractFutureC1920g;
import p147p.C1916c;
import p147p.C1919f;
import p149p1.C1925a;
import p149p1.C1932h;
import p157r2.C2048j;
import p157r2.InterfaceC2045g;
import p157r2.InterfaceC2046h;
import p157r2.InterfaceC2047i;
import p181z.C2175b;
import p183z1.C2186g;

/* JADX INFO: renamed from: a.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0872a {
    /* JADX INFO: renamed from: A */
    public static int m1608A(InterfaceC1264c0 interfaceC1264c0, int i3, byte[] bArr, int i4, int i5, InterfaceC1302z interfaceC1302z, C1265d c1265d) {
        int i6 = (i3 & (-8)) | 4;
        Object objMo2713c = interfaceC1264c0.mo2713c();
        int iM1659k0 = m1659k0(objMo2713c, interfaceC1264c0, bArr, i4, i5, i6, c1265d);
        interfaceC1264c0.mo2714d(objMo2713c);
        c1265d.f3332c = objMo2713c;
        interfaceC1302z.add(objMo2713c);
        while (iM1659k0 < i5) {
            int iM1636U = m1636U(bArr, iM1659k0, c1265d);
            if (i3 != c1265d.f3330a) {
                break;
            }
            Object objMo2713c2 = interfaceC1264c0.mo2713c();
            int iM1659k02 = m1659k0(objMo2713c2, interfaceC1264c0, bArr, iM1636U, i5, i6, c1265d);
            interfaceC1264c0.mo2714d(objMo2713c2);
            c1265d.f3332c = objMo2713c2;
            interfaceC1302z.add(objMo2713c2);
            iM1659k0 = iM1659k02;
        }
        return iM1659k0;
    }

    /* JADX INFO: renamed from: A0 */
    public static void m1609A0(Parcel parcel, int i3, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int iM1620G0 = m1620G0(parcel, i3);
        parcel.writeBundle(bundle);
        m1624I0(parcel, iM1620G0);
    }

    /* JADX INFO: renamed from: B */
    public static int m1610B(InterfaceC1264c0 interfaceC1264c0, int i3, byte[] bArr, int i4, int i5, InterfaceC1302z interfaceC1302z, C1265d c1265d) throws C1236C {
        Object objMo2713c = interfaceC1264c0.mo2713c();
        int iM1661l0 = m1661l0(objMo2713c, interfaceC1264c0, bArr, i4, i5, c1265d);
        interfaceC1264c0.mo2714d(objMo2713c);
        c1265d.f3332c = objMo2713c;
        interfaceC1302z.add(objMo2713c);
        while (iM1661l0 < i5) {
            int iM1636U = m1636U(bArr, iM1661l0, c1265d);
            if (i3 != c1265d.f3330a) {
                break;
            }
            Object objMo2713c2 = interfaceC1264c0.mo2713c();
            int iM1661l02 = m1661l0(objMo2713c2, interfaceC1264c0, bArr, iM1636U, i5, c1265d);
            interfaceC1264c0.mo2714d(objMo2713c2);
            c1265d.f3332c = objMo2713c2;
            interfaceC1302z.add(objMo2713c2);
            iM1661l0 = iM1661l02;
        }
        return iM1661l0;
    }

    /* JADX INFO: renamed from: C */
    public static int m1611C(byte[] bArr, int i3, InterfaceC1302z interfaceC1302z, C1265d c1265d) throws C1236C {
        AbstractC1267e abstractC1267e = (AbstractC1267e) interfaceC1302z;
        int iM1636U = m1636U(bArr, i3, c1265d);
        int i4 = c1265d.f3330a + iM1636U;
        while (iM1636U < i4) {
            iM1636U = m1638W(bArr, iM1636U, c1265d);
            abstractC1267e.m2795i(c1265d.f3331b != 0);
        }
        if (iM1636U == i4) {
            return iM1636U;
        }
        throw C1236C.m2638g();
    }

    /* JADX INFO: renamed from: C0 */
    public static void m1612C0(Parcel parcel, int i3, Parcelable parcelable, int i4) {
        if (parcelable == null) {
            return;
        }
        int iM1620G0 = m1620G0(parcel, i3);
        parcelable.writeToParcel(parcel, i4);
        m1624I0(parcel, iM1620G0);
    }

    /* JADX INFO: renamed from: D */
    public static int m1613D(byte[] bArr, int i3, InterfaceC1302z interfaceC1302z, C1265d c1265d) throws C1236C {
        AbstractC1283m abstractC1283m = (AbstractC1283m) interfaceC1302z;
        int iM1636U = m1636U(bArr, i3, c1265d);
        int i4 = c1265d.f3330a + iM1636U;
        while (iM1636U < i4) {
            abstractC1283m.m2873i(Double.longBitsToDouble(m1680w(bArr, iM1636U)));
            iM1636U += 8;
        }
        if (iM1636U == i4) {
            return iM1636U;
        }
        throw C1236C.m2638g();
    }

    /* JADX INFO: renamed from: D0 */
    public static void m1614D0(Parcel parcel, int i3, String str) {
        if (str == null) {
            return;
        }
        int iM1620G0 = m1620G0(parcel, i3);
        parcel.writeString(str);
        m1624I0(parcel, iM1620G0);
    }

    /* JADX INFO: renamed from: E */
    public static int m1615E(byte[] bArr, int i3, InterfaceC1302z interfaceC1302z, C1265d c1265d) throws C1236C {
        AbstractC1300x abstractC1300x = (AbstractC1300x) interfaceC1302z;
        int iM1636U = m1636U(bArr, i3, c1265d);
        int i4 = c1265d.f3330a + iM1636U;
        while (iM1636U < i4) {
            abstractC1300x.m2938i(m1676u(bArr, iM1636U));
            iM1636U += 4;
        }
        if (iM1636U == i4) {
            return iM1636U;
        }
        throw C1236C.m2638g();
    }

    /* JADX INFO: renamed from: E0 */
    public static void m1616E0(Parcel parcel, int i3, Parcelable[] parcelableArr, int i4) {
        if (parcelableArr == null) {
            return;
        }
        int iM1620G0 = m1620G0(parcel, i3);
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
        m1624I0(parcel, iM1620G0);
    }

    /* JADX INFO: renamed from: F */
    public static int m1617F(byte[] bArr, int i3, InterfaceC1302z interfaceC1302z, C1265d c1265d) throws C1236C {
        AbstractC1243J abstractC1243J = (AbstractC1243J) interfaceC1302z;
        int iM1636U = m1636U(bArr, i3, c1265d);
        int i4 = c1265d.f3330a + iM1636U;
        while (iM1636U < i4) {
            abstractC1243J.m2648i(m1680w(bArr, iM1636U));
            iM1636U += 8;
        }
        if (iM1636U == i4) {
            return iM1636U;
        }
        throw C1236C.m2638g();
    }

    /* JADX INFO: renamed from: F0 */
    public static ArrayList m1618F0(DisplayManager displayManager) {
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

    /* JADX INFO: renamed from: G */
    public static int m1619G(byte[] bArr, int i3, InterfaceC1302z interfaceC1302z, C1265d c1265d) throws C1236C {
        AbstractC1295s abstractC1295s = (AbstractC1295s) interfaceC1302z;
        int iM1636U = m1636U(bArr, i3, c1265d);
        int i4 = c1265d.f3330a + iM1636U;
        while (iM1636U < i4) {
            abstractC1295s.m2914i(Float.intBitsToFloat(m1676u(bArr, iM1636U)));
            iM1636U += 4;
        }
        if (iM1636U == i4) {
            return iM1636U;
        }
        throw C1236C.m2638g();
    }

    /* JADX INFO: renamed from: G0 */
    public static int m1620G0(Parcel parcel, int i3) {
        parcel.writeInt(i3 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    /* JADX INFO: renamed from: H */
    public static int m1621H(byte[] bArr, int i3, InterfaceC1302z interfaceC1302z, C1265d c1265d) throws C1236C {
        AbstractC1300x abstractC1300x = (AbstractC1300x) interfaceC1302z;
        int iM1636U = m1636U(bArr, i3, c1265d);
        int i4 = c1265d.f3330a + iM1636U;
        while (iM1636U < i4) {
            iM1636U = m1636U(bArr, iM1636U, c1265d);
            abstractC1300x.m2938i(AbstractC0870d.m1573d(c1265d.f3330a));
        }
        if (iM1636U == i4) {
            return iM1636U;
        }
        throw C1236C.m2638g();
    }

    /* JADX INFO: renamed from: H0 */
    public static C1817y m1622H0(String str, Bundle bundle) {
        C1800h c1800h = AbstractC1790H.f4940i;
        if (bundle == null) {
            AbstractC1197q0.m2555g("BillingClient", str.concat(" got null owned items list"));
            return new C1817y(54, c1800h);
        }
        int iM2549a = AbstractC1197q0.m2549a("BillingClient", bundle);
        String strM2553e = AbstractC1197q0.m2553e("BillingClient", bundle);
        C1799g c1799gM3728a = C1800h.m3728a();
        c1799gM3728a.f5009a = iM2549a;
        c1799gM3728a.f5010b = strM2553e;
        C1800h c1800hM3727a = c1799gM3728a.m3727a();
        if (iM2549a != 0) {
            AbstractC1197q0.m2555g("BillingClient", str + " failed. Response code: " + iM2549a);
            return new C1817y(23, c1800hM3727a);
        }
        if (!bundle.containsKey("INAPP_PURCHASE_ITEM_LIST") || !bundle.containsKey("INAPP_PURCHASE_DATA_LIST") || !bundle.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
            AbstractC1197q0.m2555g("BillingClient", "Bundle returned from " + str + " doesn't contain required fields.");
            return new C1817y(55, c1800h);
        }
        ArrayList<String> stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList3 = bundle.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        if (stringArrayList == null) {
            AbstractC1197q0.m2555g("BillingClient", "Bundle returned from " + str + " contains null SKUs list.");
            return new C1817y(56, c1800h);
        }
        if (stringArrayList2 == null) {
            AbstractC1197q0.m2555g("BillingClient", "Bundle returned from " + str + " contains null purchases list.");
            return new C1817y(57, c1800h);
        }
        if (stringArrayList3 != null) {
            return new C1817y(1, AbstractC1790H.f4941j);
        }
        AbstractC1197q0.m2555g("BillingClient", "Bundle returned from " + str + " contains null signatures list.");
        return new C1817y(58, c1800h);
    }

    /* JADX INFO: renamed from: I */
    public static int m1623I(byte[] bArr, int i3, InterfaceC1302z interfaceC1302z, C1265d c1265d) throws C1236C {
        AbstractC1243J abstractC1243J = (AbstractC1243J) interfaceC1302z;
        int iM1636U = m1636U(bArr, i3, c1265d);
        int i4 = c1265d.f3330a + iM1636U;
        while (iM1636U < i4) {
            iM1636U = m1638W(bArr, iM1636U, c1265d);
            abstractC1243J.m2648i(AbstractC0870d.m1574e(c1265d.f3331b));
        }
        if (iM1636U == i4) {
            return iM1636U;
        }
        throw C1236C.m2638g();
    }

    /* JADX INFO: renamed from: I0 */
    public static void m1624I0(Parcel parcel, int i3) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i3 - 4);
        parcel.writeInt(iDataPosition - i3);
        parcel.setDataPosition(iDataPosition);
    }

    /* JADX INFO: renamed from: J */
    public static int m1625J(byte[] bArr, int i3, InterfaceC1302z interfaceC1302z, C1265d c1265d) throws C1236C {
        AbstractC1300x abstractC1300x = (AbstractC1300x) interfaceC1302z;
        int iM1636U = m1636U(bArr, i3, c1265d);
        int i4 = c1265d.f3330a + iM1636U;
        while (iM1636U < i4) {
            iM1636U = m1636U(bArr, iM1636U, c1265d);
            abstractC1300x.m2938i(c1265d.f3330a);
        }
        if (iM1636U == i4) {
            return iM1636U;
        }
        throw C1236C.m2638g();
    }

    /* JADX INFO: renamed from: J0 */
    public static void m1626J0(Parcel parcel, int i3, int i4) {
        parcel.writeInt(i3 | (i4 << 16));
    }

    /* JADX INFO: renamed from: K */
    public static int m1627K(byte[] bArr, int i3, InterfaceC1302z interfaceC1302z, C1265d c1265d) throws C1236C {
        AbstractC1243J abstractC1243J = (AbstractC1243J) interfaceC1302z;
        int iM1636U = m1636U(bArr, i3, c1265d);
        int i4 = c1265d.f3330a + iM1636U;
        while (iM1636U < i4) {
            iM1636U = m1638W(bArr, iM1636U, c1265d);
            abstractC1243J.m2648i(c1265d.f3331b);
        }
        if (iM1636U == i4) {
            return iM1636U;
        }
        throw C1236C.m2638g();
    }

    /* JADX INFO: renamed from: L */
    public static int m1628L(int i3, byte[] bArr, int i4, int i5, InterfaceC1302z interfaceC1302z, C1265d c1265d) {
        AbstractC1300x abstractC1300x = (AbstractC1300x) interfaceC1302z;
        int iM1636U = m1636U(bArr, i4, c1265d);
        abstractC1300x.m2938i(AbstractC0870d.m1573d(c1265d.f3330a));
        while (iM1636U < i5) {
            int iM1636U2 = m1636U(bArr, iM1636U, c1265d);
            if (i3 != c1265d.f3330a) {
                break;
            }
            iM1636U = m1636U(bArr, iM1636U2, c1265d);
            abstractC1300x.m2938i(AbstractC0870d.m1573d(c1265d.f3330a));
        }
        return iM1636U;
    }

    /* JADX INFO: renamed from: M */
    public static int m1629M(int i3, byte[] bArr, int i4, int i5, InterfaceC1302z interfaceC1302z, C1265d c1265d) {
        AbstractC1243J abstractC1243J = (AbstractC1243J) interfaceC1302z;
        int iM1638W = m1638W(bArr, i4, c1265d);
        abstractC1243J.m2648i(AbstractC0870d.m1574e(c1265d.f3331b));
        while (iM1638W < i5) {
            int iM1636U = m1636U(bArr, iM1638W, c1265d);
            if (i3 != c1265d.f3330a) {
                break;
            }
            iM1638W = m1638W(bArr, iM1636U, c1265d);
            abstractC1243J.m2648i(AbstractC0870d.m1574e(c1265d.f3331b));
        }
        return iM1638W;
    }

    /* JADX INFO: renamed from: N */
    public static int m1630N(byte[] bArr, int i3, C1265d c1265d) throws C1236C {
        int iM1636U = m1636U(bArr, i3, c1265d);
        int i4 = c1265d.f3330a;
        if (i4 < 0) {
            throw C1236C.m2636e();
        }
        if (i4 == 0) {
            c1265d.f3332c = "";
            return iM1636U;
        }
        c1265d.f3332c = new String(bArr, iM1636U, i4, AbstractC1234A.f3270a);
        return iM1636U + i4;
    }

    /* JADX INFO: renamed from: O */
    public static int m1631O(int i3, byte[] bArr, int i4, int i5, InterfaceC1302z interfaceC1302z, C1265d c1265d) throws C1236C {
        int iM1636U = m1636U(bArr, i4, c1265d);
        int i6 = c1265d.f3330a;
        if (i6 < 0) {
            throw C1236C.m2636e();
        }
        if (i6 == 0) {
            interfaceC1302z.add("");
        } else {
            interfaceC1302z.add(new String(bArr, iM1636U, i6, AbstractC1234A.f3270a));
            iM1636U += i6;
        }
        while (iM1636U < i5) {
            int iM1636U2 = m1636U(bArr, iM1636U, c1265d);
            if (i3 != c1265d.f3330a) {
                break;
            }
            iM1636U = m1636U(bArr, iM1636U2, c1265d);
            int i7 = c1265d.f3330a;
            if (i7 < 0) {
                throw C1236C.m2636e();
            }
            if (i7 == 0) {
                interfaceC1302z.add("");
            } else {
                interfaceC1302z.add(new String(bArr, iM1636U, i7, AbstractC1234A.f3270a));
                iM1636U += i7;
            }
        }
        return iM1636U;
    }

    /* JADX INFO: renamed from: P */
    public static int m1632P(int i3, byte[] bArr, int i4, int i5, InterfaceC1302z interfaceC1302z, C1265d c1265d) throws C1236C {
        int iM1636U = m1636U(bArr, i4, c1265d);
        int i6 = c1265d.f3330a;
        if (i6 < 0) {
            throw C1236C.m2636e();
        }
        if (i6 == 0) {
            interfaceC1302z.add("");
        } else {
            int i7 = iM1636U + i6;
            if (AbstractC1294r0.f3394a.mo1048y(bArr, iM1636U, i7) != 0) {
                throw C1236C.m2633b();
            }
            interfaceC1302z.add(new String(bArr, iM1636U, i6, AbstractC1234A.f3270a));
            iM1636U = i7;
        }
        while (iM1636U < i5) {
            int iM1636U2 = m1636U(bArr, iM1636U, c1265d);
            if (i3 != c1265d.f3330a) {
                break;
            }
            iM1636U = m1636U(bArr, iM1636U2, c1265d);
            int i8 = c1265d.f3330a;
            if (i8 < 0) {
                throw C1236C.m2636e();
            }
            if (i8 == 0) {
                interfaceC1302z.add("");
            } else {
                int i9 = iM1636U + i8;
                if (AbstractC1294r0.f3394a.mo1048y(bArr, iM1636U, i9) != 0) {
                    throw C1236C.m2633b();
                }
                interfaceC1302z.add(new String(bArr, iM1636U, i8, AbstractC1234A.f3270a));
                iM1636U = i9;
            }
        }
        return iM1636U;
    }

    /* JADX INFO: renamed from: Q */
    public static int m1633Q(byte[] bArr, int i3, C1265d c1265d) throws C1236C {
        int iM1636U = m1636U(bArr, i3, c1265d);
        int i4 = c1265d.f3330a;
        if (i4 < 0) {
            throw C1236C.m2636e();
        }
        if (i4 == 0) {
            c1265d.f3332c = "";
            return iM1636U;
        }
        c1265d.f3332c = AbstractC1294r0.f3394a.mo1045j(bArr, iM1636U, i4);
        return iM1636U + i4;
    }

    /* JADX INFO: renamed from: R */
    public static int m1634R(int i3, byte[] bArr, int i4, int i5, C1270f0 c1270f0, C1265d c1265d) throws C1236C {
        if ((i3 >>> 3) == 0) {
            throw C1236C.m2632a();
        }
        int i6 = i3 & 7;
        if (i6 == 0) {
            int iM1638W = m1638W(bArr, i4, c1265d);
            c1270f0.m2799d(i3, Long.valueOf(c1265d.f3331b));
            return iM1638W;
        }
        if (i6 == 1) {
            c1270f0.m2799d(i3, Long.valueOf(m1680w(bArr, i4)));
            return i4 + 8;
        }
        if (i6 == 2) {
            int iM1636U = m1636U(bArr, i4, c1265d);
            int i7 = c1265d.f3330a;
            if (i7 < 0) {
                throw C1236C.m2636e();
            }
            if (i7 > bArr.length - iM1636U) {
                throw C1236C.m2638g();
            }
            if (i7 == 0) {
                c1270f0.m2799d(i3, AbstractC1275i.f3348g);
            } else {
                c1270f0.m2799d(i3, AbstractC1275i.m2809i(bArr, iM1636U, i7));
            }
            return iM1636U + i7;
        }
        if (i6 != 3) {
            if (i6 != 5) {
                throw C1236C.m2632a();
            }
            c1270f0.m2799d(i3, Integer.valueOf(m1676u(bArr, i4)));
            return i4 + 4;
        }
        C1270f0 c1270f0M2796c = C1270f0.m2796c();
        int i8 = (i3 & (-8)) | 4;
        int i9 = 0;
        while (true) {
            if (i4 >= i5) {
                break;
            }
            int iM1636U2 = m1636U(bArr, i4, c1265d);
            int i10 = c1265d.f3330a;
            if (i10 == i8) {
                i9 = i10;
                i4 = iM1636U2;
                break;
            }
            i9 = i10;
            i4 = m1634R(i10, bArr, iM1636U2, i5, c1270f0M2796c, c1265d);
        }
        if (i4 > i5 || i9 != i8) {
            throw C1236C.m2637f();
        }
        c1270f0.m2799d(i3, c1270f0M2796c);
        return i4;
    }

    /* JADX INFO: renamed from: T */
    public static int m1635T(int i3, byte[] bArr, int i4, C1265d c1265d) {
        int i5 = i3 & 127;
        int i6 = i4 + 1;
        byte b3 = bArr[i4];
        if (b3 >= 0) {
            c1265d.f3330a = i5 | (b3 << 7);
            return i6;
        }
        int i7 = i5 | ((b3 & 127) << 7);
        int i8 = i4 + 2;
        byte b4 = bArr[i6];
        if (b4 >= 0) {
            c1265d.f3330a = i7 | (b4 << 14);
            return i8;
        }
        int i9 = i7 | ((b4 & 127) << 14);
        int i10 = i4 + 3;
        byte b5 = bArr[i8];
        if (b5 >= 0) {
            c1265d.f3330a = i9 | (b5 << 21);
            return i10;
        }
        int i11 = i9 | ((b5 & 127) << 21);
        int i12 = i4 + 4;
        byte b6 = bArr[i10];
        if (b6 >= 0) {
            c1265d.f3330a = i11 | (b6 << 28);
            return i12;
        }
        int i13 = i11 | ((b6 & 127) << 28);
        while (true) {
            int i14 = i12 + 1;
            if (bArr[i12] >= 0) {
                c1265d.f3330a = i13;
                return i14;
            }
            i12 = i14;
        }
    }

    /* JADX INFO: renamed from: U */
    public static int m1636U(byte[] bArr, int i3, C1265d c1265d) {
        int i4 = i3 + 1;
        byte b3 = bArr[i3];
        if (b3 < 0) {
            return m1635T(b3, bArr, i4, c1265d);
        }
        c1265d.f3330a = b3;
        return i4;
    }

    /* JADX INFO: renamed from: V */
    public static int m1637V(int i3, byte[] bArr, int i4, int i5, InterfaceC1302z interfaceC1302z, C1265d c1265d) {
        AbstractC1300x abstractC1300x = (AbstractC1300x) interfaceC1302z;
        int iM1636U = m1636U(bArr, i4, c1265d);
        abstractC1300x.m2938i(c1265d.f3330a);
        while (iM1636U < i5) {
            int iM1636U2 = m1636U(bArr, iM1636U, c1265d);
            if (i3 != c1265d.f3330a) {
                break;
            }
            iM1636U = m1636U(bArr, iM1636U2, c1265d);
            abstractC1300x.m2938i(c1265d.f3330a);
        }
        return iM1636U;
    }

    /* JADX INFO: renamed from: W */
    public static int m1638W(byte[] bArr, int i3, C1265d c1265d) {
        int i4 = i3 + 1;
        long j3 = bArr[i3];
        if (j3 >= 0) {
            c1265d.f3331b = j3;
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
        c1265d.f3331b = j4;
        return i5;
    }

    /* JADX INFO: renamed from: X */
    public static int m1639X(int i3, byte[] bArr, int i4, int i5, InterfaceC1302z interfaceC1302z, C1265d c1265d) {
        AbstractC1243J abstractC1243J = (AbstractC1243J) interfaceC1302z;
        int iM1638W = m1638W(bArr, i4, c1265d);
        abstractC1243J.m2648i(c1265d.f3331b);
        while (iM1638W < i5) {
            int iM1636U = m1636U(bArr, iM1638W, c1265d);
            if (i3 != c1265d.f3330a) {
                break;
            }
            iM1638W = m1638W(bArr, iM1636U, c1265d);
            abstractC1243J.m2648i(c1265d.f3331b);
        }
        return iM1638W;
    }

    /* JADX INFO: renamed from: Y */
    public static void m1640Y(String str, String str2, Exception exc) {
        String strM1651g0 = m1651g0(str);
        if (Log.isLoggable(strM1651g0, 6)) {
            Log.e(strM1651g0, str2, exc);
        }
    }

    /* JADX INFO: renamed from: Z */
    public static String m1641Z(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b3 : bArr) {
            int i3 = b3 & 255;
            sb.append("0123456789abcdef".charAt(i3 / 16));
            sb.append("0123456789abcdef".charAt(i3 % 16));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m1642a(int i3, int i4, int i5, byte[] bArr, byte[] bArr2) {
        AbstractC0011i.m26e(bArr, "a");
        AbstractC0011i.m26e(bArr2, "b");
        for (int i6 = 0; i6 < i5; i6++) {
            if (bArr[i6 + i3] != bArr2[i6 + i4]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b0 */
    public static C1925a m1643b0(String str, C0050c c0050c) {
        C0878d c0878dM3795a = C1925a.m3795a(C0446a.class);
        c0878dM3795a.f2158b = 1;
        c0878dM3795a.m1705a(C1932h.m3802a(Context.class));
        c0878dM3795a.f2162f = new C0294g(str, 2, c0050c);
        return c0878dM3795a.m1706b();
    }

    /* JADX INFO: renamed from: c0 */
    public static InterfaceC2045g m1644c0(InterfaceC2045g interfaceC2045g, InterfaceC2046h interfaceC2046h) {
        AbstractC0011i.m26e(interfaceC2046h, "key");
        if (AbstractC0011i.m22a(interfaceC2045g.getKey(), interfaceC2046h)) {
            return interfaceC2045g;
        }
        return null;
    }

    /* JADX INFO: renamed from: d0 */
    public static int m1645d0(Context context, int i3, int i4) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i3, typedValue, true);
        return typedValue.resourceId != 0 ? i3 : i4;
    }

    /* JADX INFO: renamed from: e */
    public static void m1646e(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: e0 */
    public static final Class m1647e0(InterfaceC0191b interfaceC0191b) {
        AbstractC0011i.m26e(interfaceC0191b, "<this>");
        Class clsMo3a = ((InterfaceC0006d) interfaceC0191b).mo3a();
        if (!clsMo3a.isPrimitive()) {
            return clsMo3a;
        }
        String name = clsMo3a.getName();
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
        return clsMo3a;
    }

    /* JADX INFO: renamed from: f */
    public static final void m1648f(long j3, long j4, long j5) {
        if ((j4 | j5) < 0 || j4 > j3 || j3 - j4 < j5) {
            throw new ArrayIndexOutOfBoundsException("size=" + j3 + " offset=" + j4 + " byteCount=" + j5);
        }
    }

    /* JADX INFO: renamed from: f0 */
    public static String m1649f0(TypedArray typedArray, int i3, int i4) {
        String string = typedArray.getString(i3);
        return string == null ? typedArray.getString(i4) : string;
    }

    /* JADX INFO: renamed from: g */
    public static byte[] m1650g(ArrayDeque arrayDeque, int i3) {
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

    /* JADX INFO: renamed from: g0 */
    public static String m1651g0(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            return "TRuntime.".concat(str);
        }
        String strConcat = "TRuntime.".concat(str);
        return strConcat.length() > 23 ? strConcat.substring(0, 23) : strConcat;
    }

    /* JADX INFO: renamed from: h */
    public static byte[] m1652h(byte[] bArr, byte[] bArr2) {
        if (bArr.length != 32) {
            throw new IllegalArgumentException("The key length in bytes must be 32.");
        }
        byte b3 = 0;
        long jM1657j0 = m1657j0(bArr, 0) & 67108863;
        long jM1657j02 = (m1657j0(bArr, 3) >> 2) & 67108611;
        long jM1657j03 = (m1657j0(bArr, 6) >> 4) & 67092735;
        long jM1657j04 = (m1657j0(bArr, 9) >> 6) & 66076671;
        long jM1657j05 = (m1657j0(bArr, 12) >> 8) & 1048575;
        long j3 = jM1657j02 * 5;
        long j4 = jM1657j03 * 5;
        long j5 = jM1657j04 * 5;
        long j6 = jM1657j05 * 5;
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
            long jM1657j06 = j11 + (m1657j0(bArr3, b3) & 67108863);
            long jM1657j07 = j7 + ((m1657j0(bArr3, 3) >> 2) & 67108863);
            long jM1657j08 = j8 + ((m1657j0(bArr3, 6) >> 4) & 67108863);
            long jM1657j09 = j9 + ((m1657j0(bArr3, 9) >> 6) & 67108863);
            long jM1657j010 = j10 + (((m1657j0(bArr3, 12) >> 8) & 67108863) | ((long) (bArr3[16] << 24)));
            long j12 = (jM1657j010 * j3) + (jM1657j09 * j4) + (jM1657j08 * j5) + (jM1657j07 * j6) + (jM1657j06 * jM1657j0);
            long j13 = (jM1657j010 * j4) + (jM1657j09 * j5) + (jM1657j08 * j6) + (jM1657j07 * jM1657j0) + (jM1657j06 * jM1657j02);
            long j14 = (jM1657j010 * j5) + (jM1657j09 * j6) + (jM1657j08 * jM1657j0) + (jM1657j07 * jM1657j02) + (jM1657j06 * jM1657j03);
            long j15 = (jM1657j010 * j6) + (jM1657j09 * jM1657j0) + (jM1657j08 * jM1657j02) + (jM1657j07 * jM1657j03) + (jM1657j06 * jM1657j04);
            long j16 = jM1657j09 * jM1657j02;
            long j17 = jM1657j010 * jM1657j0;
            long j18 = j13 + (j12 >> 26);
            long j19 = j14 + (j18 >> 26);
            long j20 = j15 + (j19 >> 26);
            long j21 = j17 + j16 + (jM1657j08 * jM1657j03) + (jM1657j07 * jM1657j04) + (jM1657j06 * jM1657j05) + (j20 >> 26);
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
        long jM1657j011 = m1657j0(bArr, 16) + j46;
        long jM1657j012 = m1657j0(bArr, 20) + j47 + (jM1657j011 >> 32);
        long jM1657j013 = m1657j0(bArr, 24) + j48 + (jM1657j012 >> 32);
        long jM1657j014 = (m1657j0(bArr, 28) + j49 + (jM1657j013 >> 32)) & 4294967295L;
        byte[] bArr4 = new byte[16];
        m1679v0(bArr4, jM1657j011 & 4294967295L, 0);
        m1679v0(bArr4, jM1657j012 & 4294967295L, 4);
        m1679v0(bArr4, jM1657j013 & 4294967295L, 8);
        m1679v0(bArr4, jM1657j014, 12);
        return bArr4;
    }

    /* JADX INFO: renamed from: h0 */
    public static C2175b m1653h0(C1695t c1695t) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            return new C2175b(AbstractC0206n.m608c(c1695t));
        }
        TextPaint textPaint = new TextPaint(c1695t.getPaint());
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int iM597a = AbstractC0204l.m597a(c1695t);
        int iM600d = AbstractC0204l.m600d(c1695t);
        if (c1695t.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else if (i3 < 28 || (c1695t.getInputType() & 15) != 3) {
            boolean z3 = c1695t.getLayoutDirection() == 1;
            switch (c1695t.getTextDirection()) {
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
                case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                    break;
                case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                    textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    break;
                default:
                    if (z3) {
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    }
                    break;
            }
        } else {
            byte directionality = Character.getDirectionality(AbstractC0206n.m607b(AbstractC0205m.m605a(c1695t.getTextLocale()))[0].codePointAt(0));
            textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        return new C2175b(textPaint, textDirectionHeuristic, iM597a, iM600d);
    }

    /* JADX INFO: renamed from: i */
    public static int m1654i(C0722C c0722c, AbstractC0602b abstractC0602b, View view, View view2, AbstractC0754t abstractC0754t, boolean z3) {
        if (abstractC0754t.m1388p() == 0 || c0722c.m1344a() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (z3) {
            return Math.min(abstractC0602b.mo1153i(), abstractC0602b.mo1149e(view2) - abstractC0602b.mo1150f(view));
        }
        ((C0755u) view.getLayoutParams()).getClass();
        throw null;
    }

    /* JADX INFO: renamed from: i0 */
    public static boolean m1655i0(byte b3) {
        return b3 > -65;
    }

    /* JADX INFO: renamed from: j */
    public static int m1656j(C0722C c0722c, AbstractC0602b abstractC0602b, View view, View view2, AbstractC0754t abstractC0754t, boolean z3) {
        if (abstractC0754t.m1388p() == 0 || c0722c.m1344a() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z3) {
            return c0722c.m1344a();
        }
        abstractC0602b.mo1149e(view2);
        abstractC0602b.mo1150f(view);
        ((C0755u) view.getLayoutParams()).getClass();
        throw null;
    }

    /* JADX INFO: renamed from: j0 */
    public static long m1657j0(byte[] bArr, int i3) {
        return ((long) (((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16))) & 4294967295L;
    }

    /* JADX INFO: renamed from: k */
    public static final void m1658k(int i3, int i4) {
        if (i3 <= i4) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i3 + ") is greater than size (" + i4 + ").");
    }

    /* JADX INFO: renamed from: k0 */
    public static int m1659k0(Object obj, InterfaceC1264c0 interfaceC1264c0, byte[] bArr, int i3, int i4, int i5, C1265d c1265d) {
        int iM2697J = ((C1252T) interfaceC1264c0).m2697J(obj, bArr, i3, i4, i5, c1265d);
        c1265d.f3332c = obj;
        return iM2697J;
    }

    /* JADX INFO: renamed from: l */
    public static C1925a m1660l(String str, String str2) {
        C0446a c0446a = new C0446a(str, str2);
        C0878d c0878dM3795a = C1925a.m3795a(C0446a.class);
        c0878dM3795a.f2158b = 1;
        c0878dM3795a.f2162f = new C1832F(22, c0446a);
        return c0878dM3795a.m1706b();
    }

    /* JADX INFO: renamed from: l0 */
    public static int m1661l0(Object obj, InterfaceC1264c0 interfaceC1264c0, byte[] bArr, int i3, int i4, C1265d c1265d) throws C1236C {
        int iM1635T = i3 + 1;
        int i5 = bArr[i3];
        if (i5 < 0) {
            iM1635T = m1635T(i5, bArr, iM1635T, c1265d);
            i5 = c1265d.f3330a;
        }
        int i6 = iM1635T;
        if (i5 < 0 || i5 > i4 - i6) {
            throw C1236C.m2638g();
        }
        int i7 = i5 + i6;
        interfaceC1264c0.mo2717g(obj, bArr, i6, i7, c1265d);
        c1265d.f3332c = obj;
        return i7;
    }

    /* JADX INFO: renamed from: m */
    public static C1427b m1662m(String str) {
        return new C1427b("channel-error", AbstractC1664d0.m3552b("Unable to establish connection on channel: ", str, "."), "");
    }

    /* JADX INFO: renamed from: m0 */
    public static InterfaceC2047i m1663m0(InterfaceC2045g interfaceC2045g, InterfaceC2046h interfaceC2046h) {
        AbstractC0011i.m26e(interfaceC2046h, "key");
        return AbstractC0011i.m22a(interfaceC2045g.getKey(), interfaceC2046h) ? C2048j.f5625f : interfaceC2045g;
    }

    /* JADX INFO: renamed from: n */
    public static void m1664n(String str, String str2, Object obj) {
        String strM1651g0 = m1651g0(str);
        if (Log.isLoggable(strM1651g0, 3)) {
            Log.d(strM1651g0, String.format(str2, obj));
        }
    }

    /* JADX INFO: renamed from: o */
    public static byte[] m1665o(String str) {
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

    /* JADX INFO: renamed from: p */
    public static int m1666p(int i3, byte[] bArr, int i4, int i5, InterfaceC1302z interfaceC1302z, C1265d c1265d) {
        AbstractC1267e abstractC1267e = (AbstractC1267e) interfaceC1302z;
        int iM1638W = m1638W(bArr, i4, c1265d);
        abstractC1267e.m2795i(c1265d.f3331b != 0);
        while (iM1638W < i5) {
            int iM1636U = m1636U(bArr, iM1638W, c1265d);
            if (i3 != c1265d.f3330a) {
                break;
            }
            iM1638W = m1638W(bArr, iM1636U, c1265d);
            abstractC1267e.m2795i(c1265d.f3331b != 0);
        }
        return iM1638W;
    }

    /* JADX INFO: renamed from: p0 */
    public static void m1667p0(TextView textView, int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException();
        }
        if (Build.VERSION.SDK_INT >= 28) {
            AbstractC0206n.m609d(textView, i3);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i4 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i3 > Math.abs(i4)) {
            textView.setPadding(textView.getPaddingLeft(), i3 + i4, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: q */
    public static int m1668q(byte[] bArr, int i3, C1265d c1265d) throws C1236C {
        int iM1636U = m1636U(bArr, i3, c1265d);
        int i4 = c1265d.f3330a;
        if (i4 < 0) {
            throw C1236C.m2636e();
        }
        if (i4 > bArr.length - iM1636U) {
            throw C1236C.m2638g();
        }
        if (i4 == 0) {
            c1265d.f3332c = AbstractC1275i.f3348g;
            return iM1636U;
        }
        c1265d.f3332c = AbstractC1275i.m2809i(bArr, iM1636U, i4);
        return iM1636U + i4;
    }

    /* JADX INFO: renamed from: q0 */
    public static void m1669q0(TextView textView, int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException();
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i4 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i3 > Math.abs(i4)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i3 - i4);
        }
    }

    /* JADX INFO: renamed from: r */
    public static int m1670r(int i3, byte[] bArr, int i4, int i5, InterfaceC1302z interfaceC1302z, C1265d c1265d) throws C1236C {
        int iM1636U = m1636U(bArr, i4, c1265d);
        int i6 = c1265d.f3330a;
        if (i6 < 0) {
            throw C1236C.m2636e();
        }
        if (i6 > bArr.length - iM1636U) {
            throw C1236C.m2638g();
        }
        if (i6 == 0) {
            interfaceC1302z.add(AbstractC1275i.f3348g);
        } else {
            interfaceC1302z.add(AbstractC1275i.m2809i(bArr, iM1636U, i6));
            iM1636U += i6;
        }
        while (iM1636U < i5) {
            int iM1636U2 = m1636U(bArr, iM1636U, c1265d);
            if (i3 != c1265d.f3330a) {
                break;
            }
            iM1636U = m1636U(bArr, iM1636U2, c1265d);
            int i7 = c1265d.f3330a;
            if (i7 < 0) {
                throw C1236C.m2636e();
            }
            if (i7 > bArr.length - iM1636U) {
                throw C1236C.m2638g();
            }
            if (i7 == 0) {
                interfaceC1302z.add(AbstractC1275i.f3348g);
            } else {
                interfaceC1302z.add(AbstractC1275i.m2809i(bArr, iM1636U, i7));
                iM1636U += i7;
            }
        }
        return iM1636U;
    }

    /* JADX INFO: renamed from: r0 */
    public static void m1671r0(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setTooltipText(charSequence);
            return;
        }
        ViewOnLongClickListenerC1692r0 viewOnLongClickListenerC1692r0 = ViewOnLongClickListenerC1692r0.f4654j;
        if (viewOnLongClickListenerC1692r0 != null && viewOnLongClickListenerC1692r0.f4656a == view) {
            ViewOnLongClickListenerC1692r0.m3583b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new ViewOnLongClickListenerC1692r0(view, charSequence);
            return;
        }
        ViewOnLongClickListenerC1692r0 viewOnLongClickListenerC1692r02 = ViewOnLongClickListenerC1692r0.f4655k;
        if (viewOnLongClickListenerC1692r02 != null && viewOnLongClickListenerC1692r02.f4656a == view) {
            viewOnLongClickListenerC1692r02.m3584a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    /* JADX INFO: renamed from: s */
    public static double m1672s(byte[] bArr, int i3) {
        return Double.longBitsToDouble(m1680w(bArr, i3));
    }

    /* JADX INFO: renamed from: s0 */
    public static void m1673s0(InterfaceC1030g interfaceC1030g, final C1867k c1867k) {
        C0273E c0273e;
        AbstractC0011i.m26e(interfaceC1030g, "binaryMessenger");
        InterfaceC1035l c1854b = (c1867k == null || (c0273e = c1867k.f5222a) == null) ? new C1854b() : c0273e.m705d();
        C0271C c0271c = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.getCName", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i3 = 0;
            c0271c.m700p(new InterfaceC1026c() { // from class: m2.H
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    switch (i3) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName = (SslCertificate.DName) obj2;
                            try {
                                c1867k2.getClass();
                                listM1428X = AbstractC0511a.m1037v(dName.getCName());
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName2 = (SslCertificate.DName) obj3;
                            try {
                                c1867k3.getClass();
                                listM1428X2 = AbstractC0511a.m1037v(dName2.getDName());
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName3 = (SslCertificate.DName) obj4;
                            try {
                                c1867k4.getClass();
                                listM1428X3 = AbstractC0511a.m1037v(dName3.getOName());
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        default:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName4 = (SslCertificate.DName) obj5;
                            try {
                                c1867k5.getClass();
                                listM1428X4 = AbstractC0511a.m1037v(dName4.getUName());
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                    }
                }
            });
        } else {
            c0271c.m700p(null);
        }
        C0271C c0271c2 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.getDName", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i4 = 1;
            c0271c2.m700p(new InterfaceC1026c() { // from class: m2.H
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    switch (i4) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName = (SslCertificate.DName) obj2;
                            try {
                                c1867k2.getClass();
                                listM1428X = AbstractC0511a.m1037v(dName.getCName());
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName2 = (SslCertificate.DName) obj3;
                            try {
                                c1867k3.getClass();
                                listM1428X2 = AbstractC0511a.m1037v(dName2.getDName());
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName3 = (SslCertificate.DName) obj4;
                            try {
                                c1867k4.getClass();
                                listM1428X3 = AbstractC0511a.m1037v(dName3.getOName());
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        default:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName4 = (SslCertificate.DName) obj5;
                            try {
                                c1867k5.getClass();
                                listM1428X4 = AbstractC0511a.m1037v(dName4.getUName());
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                    }
                }
            });
        } else {
            c0271c2.m700p(null);
        }
        C0271C c0271c3 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.getOName", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i5 = 2;
            c0271c3.m700p(new InterfaceC1026c() { // from class: m2.H
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    switch (i5) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName = (SslCertificate.DName) obj2;
                            try {
                                c1867k2.getClass();
                                listM1428X = AbstractC0511a.m1037v(dName.getCName());
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName2 = (SslCertificate.DName) obj3;
                            try {
                                c1867k3.getClass();
                                listM1428X2 = AbstractC0511a.m1037v(dName2.getDName());
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName3 = (SslCertificate.DName) obj4;
                            try {
                                c1867k4.getClass();
                                listM1428X3 = AbstractC0511a.m1037v(dName3.getOName());
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        default:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName4 = (SslCertificate.DName) obj5;
                            try {
                                c1867k5.getClass();
                                listM1428X4 = AbstractC0511a.m1037v(dName4.getUName());
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                    }
                }
            });
        } else {
            c0271c3.m700p(null);
        }
        C0271C c0271c4 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.getUName", c1854b, (C0214f) null);
        if (c1867k == null) {
            c0271c4.m700p(null);
        } else {
            final int i6 = 3;
            c0271c4.m700p(new InterfaceC1026c() { // from class: m2.H
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    switch (i6) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName = (SslCertificate.DName) obj2;
                            try {
                                c1867k2.getClass();
                                listM1428X = AbstractC0511a.m1037v(dName.getCName());
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName2 = (SslCertificate.DName) obj3;
                            try {
                                c1867k3.getClass();
                                listM1428X2 = AbstractC0511a.m1037v(dName2.getDName());
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName3 = (SslCertificate.DName) obj4;
                            try {
                                c1867k4.getClass();
                                listM1428X3 = AbstractC0511a.m1037v(dName3.getOName());
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        default:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName4 = (SslCertificate.DName) obj5;
                            try {
                                c1867k5.getClass();
                                listM1428X4 = AbstractC0511a.m1037v(dName4.getUName());
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: t */
    public static int m1674t(int i3, byte[] bArr, int i4, int i5, InterfaceC1302z interfaceC1302z, C1265d c1265d) {
        AbstractC1283m abstractC1283m = (AbstractC1283m) interfaceC1302z;
        abstractC1283m.m2873i(m1672s(bArr, i4));
        int i6 = i4 + 8;
        while (i6 < i5) {
            int iM1636U = m1636U(bArr, i6, c1265d);
            if (i3 != c1265d.f3330a) {
                break;
            }
            abstractC1283m.m2873i(Double.longBitsToDouble(m1680w(bArr, iM1636U)));
            i6 = iM1636U + 8;
        }
        return i6;
    }

    /* JADX INFO: renamed from: t0 */
    public static void m1675t0(InterfaceC1030g interfaceC1030g, final C1871o c1871o) {
        C0273E c0273e;
        AbstractC0011i.m26e(interfaceC1030g, "binaryMessenger");
        InterfaceC1035l c1854b = (c1871o == null || (c0273e = c1871o.f5234a) == null) ? new C1854b() : c0273e.m705d();
        C0271C c0271c = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.instance", c1854b, (C0214f) null);
        if (c1871o != null) {
            final int i3 = 0;
            c0271c.m700p(new InterfaceC1026c() { // from class: m2.D
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    switch (i3) {
                        case 0:
                            C1871o c1871o2 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj2).longValue();
                            try {
                                C0273E c0273e2 = c1871o2.f5234a;
                                ((C1858d) c0273e2.f554h).m3751a(jLongValue, (C1876t) c0273e2.f557k);
                                listM1428X = AbstractC0511a.m1037v(null);
                                break;
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            return;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C1876t c1876t = (C1876t) obj3;
                            Object obj4 = list.get(1);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj4;
                            try {
                                c1871o3.getClass();
                                try {
                                    String[] list2 = c1876t.f5249a.list(str);
                                    listM1428X2 = AbstractC0511a.m1037v(list2 == null ? new ArrayList() : Arrays.asList(list2));
                                } catch (IOException e) {
                                    throw new RuntimeException(e.getMessage());
                                }
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            return;
                        default:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj5 = list3.get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C1876t c1876t2 = (C1876t) obj5;
                            Object obj6 = list3.get(1);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                c1871o4.getClass();
                                listM1428X3 = AbstractC0511a.m1037v(((String) ((C0794e) c1876t2.f5250b.f1015g).f1981d.f678c) + File.separator + str2);
                                break;
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            return;
                    }
                }
            });
        } else {
            c0271c.m700p(null);
        }
        C0271C c0271c2 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.list", c1854b, (C0214f) null);
        if (c1871o != null) {
            final int i4 = 1;
            c0271c2.m700p(new InterfaceC1026c() { // from class: m2.D
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    switch (i4) {
                        case 0:
                            C1871o c1871o2 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj2).longValue();
                            try {
                                C0273E c0273e2 = c1871o2.f5234a;
                                ((C1858d) c0273e2.f554h).m3751a(jLongValue, (C1876t) c0273e2.f557k);
                                listM1428X = AbstractC0511a.m1037v(null);
                                break;
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            return;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C1876t c1876t = (C1876t) obj3;
                            Object obj4 = list.get(1);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj4;
                            try {
                                c1871o3.getClass();
                                try {
                                    String[] list2 = c1876t.f5249a.list(str);
                                    listM1428X2 = AbstractC0511a.m1037v(list2 == null ? new ArrayList() : Arrays.asList(list2));
                                } catch (IOException e) {
                                    throw new RuntimeException(e.getMessage());
                                }
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            return;
                        default:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj5 = list3.get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C1876t c1876t2 = (C1876t) obj5;
                            Object obj6 = list3.get(1);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                c1871o4.getClass();
                                listM1428X3 = AbstractC0511a.m1037v(((String) ((C0794e) c1876t2.f5250b.f1015g).f1981d.f678c) + File.separator + str2);
                                break;
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            return;
                    }
                }
            });
        } else {
            c0271c2.m700p(null);
        }
        C0271C c0271c3 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.getAssetFilePathByName", c1854b, (C0214f) null);
        if (c1871o == null) {
            c0271c3.m700p(null);
        } else {
            final int i5 = 2;
            c0271c3.m700p(new InterfaceC1026c() { // from class: m2.D
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    switch (i5) {
                        case 0:
                            C1871o c1871o2 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj2).longValue();
                            try {
                                C0273E c0273e2 = c1871o2.f5234a;
                                ((C1858d) c0273e2.f554h).m3751a(jLongValue, (C1876t) c0273e2.f557k);
                                listM1428X = AbstractC0511a.m1037v(null);
                                break;
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            return;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C1876t c1876t = (C1876t) obj3;
                            Object obj4 = list.get(1);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj4;
                            try {
                                c1871o3.getClass();
                                try {
                                    String[] list2 = c1876t.f5249a.list(str);
                                    listM1428X2 = AbstractC0511a.m1037v(list2 == null ? new ArrayList() : Arrays.asList(list2));
                                } catch (IOException e) {
                                    throw new RuntimeException(e.getMessage());
                                }
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            return;
                        default:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj5 = list3.get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.FlutterAssetManager");
                            C1876t c1876t2 = (C1876t) obj5;
                            Object obj6 = list3.get(1);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                c1871o4.getClass();
                                listM1428X3 = AbstractC0511a.m1037v(((String) ((C0794e) c1876t2.f5250b.f1015g).f1981d.f678c) + File.separator + str2);
                                break;
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            return;
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: u */
    public static int m1676u(byte[] bArr, int i3) {
        return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: u0 */
    public static void m1677u0(InterfaceC1030g interfaceC1030g, final C1871o c1871o) {
        C0273E c0273e;
        AbstractC0011i.m26e(interfaceC1030g, "binaryMessenger");
        InterfaceC1035l c1854b = (c1871o == null || (c0273e = c1871o.f5234a) == null) ? new C1854b() : c0273e.m705d();
        C0271C c0271c = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setDomStorageEnabled", c1854b, (C0214f) null);
        if (c1871o != null) {
            final int i3 = 0;
            c0271c.m700p(new InterfaceC1026c() { // from class: m2.L
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    switch (i3) {
                        case 0:
                            C1871o c1871o2 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c1871o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c1871o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c1871o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1871o c1871o5 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c1871o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1871o c1871o6 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c1871o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1871o c1871o7 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c1871o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1871o c1871o8 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c1871o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1871o c1871o9 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c1871o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1871o c1871o10 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c1871o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1871o c1871o11 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c1871o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1871o c1871o12 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c1871o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listM1428X11 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1871o c1871o13 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c1871o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1871o c1871o14 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c1871o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listM1428X13 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1871o c1871o15 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c1871o15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1871o c1871o16 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1880x enumC1880x = (EnumC1880x) obj29;
                            try {
                                c1871o16.getClass();
                                int iOrdinal = enumC1880x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1871o c1871o17 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c1871o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        default:
                            C1871o c1871o18 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c1871o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                    }
                }
            });
        } else {
            c0271c.m700p(null);
        }
        C0271C c0271c2 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setJavaScriptCanOpenWindowsAutomatically", c1854b, (C0214f) null);
        if (c1871o != null) {
            final int i4 = 15;
            c0271c2.m700p(new InterfaceC1026c() { // from class: m2.L
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    switch (i4) {
                        case 0:
                            C1871o c1871o2 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c1871o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c1871o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c1871o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1871o c1871o5 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c1871o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1871o c1871o6 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c1871o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1871o c1871o7 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c1871o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1871o c1871o8 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c1871o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1871o c1871o9 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c1871o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1871o c1871o10 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c1871o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1871o c1871o11 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c1871o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1871o c1871o12 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c1871o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listM1428X11 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1871o c1871o13 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c1871o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1871o c1871o14 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c1871o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listM1428X13 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1871o c1871o15 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c1871o15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1871o c1871o16 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1880x enumC1880x = (EnumC1880x) obj29;
                            try {
                                c1871o16.getClass();
                                int iOrdinal = enumC1880x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1871o c1871o17 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c1871o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        default:
                            C1871o c1871o18 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c1871o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                    }
                }
            });
        } else {
            c0271c2.m700p(null);
        }
        C0271C c0271c3 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setSupportMultipleWindows", c1854b, (C0214f) null);
        if (c1871o != null) {
            final int i5 = 16;
            c0271c3.m700p(new InterfaceC1026c() { // from class: m2.L
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    switch (i5) {
                        case 0:
                            C1871o c1871o2 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c1871o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c1871o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c1871o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1871o c1871o5 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c1871o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1871o c1871o6 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c1871o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1871o c1871o7 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c1871o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1871o c1871o8 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c1871o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1871o c1871o9 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c1871o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1871o c1871o10 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c1871o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1871o c1871o11 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c1871o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1871o c1871o12 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c1871o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listM1428X11 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1871o c1871o13 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c1871o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1871o c1871o14 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c1871o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listM1428X13 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1871o c1871o15 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c1871o15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1871o c1871o16 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1880x enumC1880x = (EnumC1880x) obj29;
                            try {
                                c1871o16.getClass();
                                int iOrdinal = enumC1880x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1871o c1871o17 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c1871o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        default:
                            C1871o c1871o18 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c1871o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                    }
                }
            });
        } else {
            c0271c3.m700p(null);
        }
        C0271C c0271c4 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setJavaScriptEnabled", c1854b, (C0214f) null);
        if (c1871o != null) {
            final int i6 = 1;
            c0271c4.m700p(new InterfaceC1026c() { // from class: m2.L
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    switch (i6) {
                        case 0:
                            C1871o c1871o2 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c1871o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c1871o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c1871o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1871o c1871o5 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c1871o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1871o c1871o6 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c1871o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1871o c1871o7 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c1871o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1871o c1871o8 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c1871o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1871o c1871o9 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c1871o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1871o c1871o10 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c1871o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1871o c1871o11 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c1871o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1871o c1871o12 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c1871o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listM1428X11 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1871o c1871o13 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c1871o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1871o c1871o14 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c1871o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listM1428X13 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1871o c1871o15 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c1871o15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1871o c1871o16 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1880x enumC1880x = (EnumC1880x) obj29;
                            try {
                                c1871o16.getClass();
                                int iOrdinal = enumC1880x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1871o c1871o17 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c1871o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        default:
                            C1871o c1871o18 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c1871o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                    }
                }
            });
        } else {
            c0271c4.m700p(null);
        }
        C0271C c0271c5 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setUserAgentString", c1854b, (C0214f) null);
        if (c1871o != null) {
            final int i7 = 2;
            c0271c5.m700p(new InterfaceC1026c() { // from class: m2.L
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    switch (i7) {
                        case 0:
                            C1871o c1871o2 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c1871o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c1871o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c1871o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1871o c1871o5 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c1871o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1871o c1871o6 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c1871o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1871o c1871o7 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c1871o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1871o c1871o8 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c1871o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1871o c1871o9 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c1871o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1871o c1871o10 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c1871o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1871o c1871o11 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c1871o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1871o c1871o12 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c1871o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listM1428X11 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1871o c1871o13 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c1871o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1871o c1871o14 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c1871o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listM1428X13 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1871o c1871o15 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c1871o15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1871o c1871o16 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1880x enumC1880x = (EnumC1880x) obj29;
                            try {
                                c1871o16.getClass();
                                int iOrdinal = enumC1880x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1871o c1871o17 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c1871o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        default:
                            C1871o c1871o18 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c1871o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                    }
                }
            });
        } else {
            c0271c5.m700p(null);
        }
        C0271C c0271c6 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setMediaPlaybackRequiresUserGesture", c1854b, (C0214f) null);
        if (c1871o != null) {
            final int i8 = 3;
            c0271c6.m700p(new InterfaceC1026c() { // from class: m2.L
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    switch (i8) {
                        case 0:
                            C1871o c1871o2 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c1871o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c1871o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c1871o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1871o c1871o5 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c1871o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1871o c1871o6 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c1871o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1871o c1871o7 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c1871o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1871o c1871o8 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c1871o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1871o c1871o9 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c1871o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1871o c1871o10 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c1871o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1871o c1871o11 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c1871o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1871o c1871o12 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c1871o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listM1428X11 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1871o c1871o13 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c1871o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1871o c1871o14 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c1871o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listM1428X13 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1871o c1871o15 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c1871o15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1871o c1871o16 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1880x enumC1880x = (EnumC1880x) obj29;
                            try {
                                c1871o16.getClass();
                                int iOrdinal = enumC1880x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1871o c1871o17 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c1871o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        default:
                            C1871o c1871o18 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c1871o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                    }
                }
            });
        } else {
            c0271c6.m700p(null);
        }
        C0271C c0271c7 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setSupportZoom", c1854b, (C0214f) null);
        if (c1871o != null) {
            final int i9 = 4;
            c0271c7.m700p(new InterfaceC1026c() { // from class: m2.L
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    switch (i9) {
                        case 0:
                            C1871o c1871o2 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c1871o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c1871o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c1871o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1871o c1871o5 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c1871o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1871o c1871o6 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c1871o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1871o c1871o7 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c1871o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1871o c1871o8 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c1871o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1871o c1871o9 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c1871o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1871o c1871o10 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c1871o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1871o c1871o11 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c1871o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1871o c1871o12 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c1871o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listM1428X11 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1871o c1871o13 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c1871o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1871o c1871o14 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c1871o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listM1428X13 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1871o c1871o15 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c1871o15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1871o c1871o16 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1880x enumC1880x = (EnumC1880x) obj29;
                            try {
                                c1871o16.getClass();
                                int iOrdinal = enumC1880x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1871o c1871o17 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c1871o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        default:
                            C1871o c1871o18 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c1871o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                    }
                }
            });
        } else {
            c0271c7.m700p(null);
        }
        C0271C c0271c8 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setLoadWithOverviewMode", c1854b, (C0214f) null);
        if (c1871o != null) {
            final int i10 = 5;
            c0271c8.m700p(new InterfaceC1026c() { // from class: m2.L
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    switch (i10) {
                        case 0:
                            C1871o c1871o2 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c1871o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c1871o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c1871o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1871o c1871o5 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c1871o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1871o c1871o6 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c1871o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1871o c1871o7 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c1871o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1871o c1871o8 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c1871o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1871o c1871o9 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c1871o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1871o c1871o10 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c1871o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1871o c1871o11 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c1871o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1871o c1871o12 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c1871o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listM1428X11 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1871o c1871o13 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c1871o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1871o c1871o14 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c1871o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listM1428X13 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1871o c1871o15 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c1871o15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1871o c1871o16 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1880x enumC1880x = (EnumC1880x) obj29;
                            try {
                                c1871o16.getClass();
                                int iOrdinal = enumC1880x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1871o c1871o17 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c1871o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        default:
                            C1871o c1871o18 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c1871o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                    }
                }
            });
        } else {
            c0271c8.m700p(null);
        }
        C0271C c0271c9 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setUseWideViewPort", c1854b, (C0214f) null);
        if (c1871o != null) {
            final int i11 = 6;
            c0271c9.m700p(new InterfaceC1026c() { // from class: m2.L
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    switch (i11) {
                        case 0:
                            C1871o c1871o2 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c1871o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c1871o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c1871o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1871o c1871o5 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c1871o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1871o c1871o6 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c1871o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1871o c1871o7 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c1871o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1871o c1871o8 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c1871o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1871o c1871o9 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c1871o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1871o c1871o10 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c1871o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1871o c1871o11 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c1871o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1871o c1871o12 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c1871o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listM1428X11 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1871o c1871o13 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c1871o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1871o c1871o14 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c1871o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listM1428X13 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1871o c1871o15 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c1871o15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1871o c1871o16 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1880x enumC1880x = (EnumC1880x) obj29;
                            try {
                                c1871o16.getClass();
                                int iOrdinal = enumC1880x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1871o c1871o17 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c1871o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        default:
                            C1871o c1871o18 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c1871o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                    }
                }
            });
        } else {
            c0271c9.m700p(null);
        }
        C0271C c0271c10 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setDisplayZoomControls", c1854b, (C0214f) null);
        if (c1871o != null) {
            final int i12 = 7;
            c0271c10.m700p(new InterfaceC1026c() { // from class: m2.L
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    switch (i12) {
                        case 0:
                            C1871o c1871o2 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c1871o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c1871o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c1871o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1871o c1871o5 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c1871o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1871o c1871o6 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c1871o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1871o c1871o7 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c1871o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1871o c1871o8 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c1871o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1871o c1871o9 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c1871o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1871o c1871o10 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c1871o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1871o c1871o11 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c1871o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1871o c1871o12 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c1871o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listM1428X11 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1871o c1871o13 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c1871o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1871o c1871o14 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c1871o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listM1428X13 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1871o c1871o15 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c1871o15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1871o c1871o16 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1880x enumC1880x = (EnumC1880x) obj29;
                            try {
                                c1871o16.getClass();
                                int iOrdinal = enumC1880x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1871o c1871o17 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c1871o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        default:
                            C1871o c1871o18 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c1871o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                    }
                }
            });
        } else {
            c0271c10.m700p(null);
        }
        C0271C c0271c11 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setBuiltInZoomControls", c1854b, (C0214f) null);
        if (c1871o != null) {
            final int i13 = 8;
            c0271c11.m700p(new InterfaceC1026c() { // from class: m2.L
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    switch (i13) {
                        case 0:
                            C1871o c1871o2 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c1871o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c1871o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c1871o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1871o c1871o5 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c1871o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1871o c1871o6 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c1871o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1871o c1871o7 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c1871o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1871o c1871o8 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c1871o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1871o c1871o9 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c1871o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1871o c1871o10 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c1871o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1871o c1871o11 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c1871o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1871o c1871o12 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c1871o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listM1428X11 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1871o c1871o13 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c1871o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1871o c1871o14 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c1871o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listM1428X13 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1871o c1871o15 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c1871o15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1871o c1871o16 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1880x enumC1880x = (EnumC1880x) obj29;
                            try {
                                c1871o16.getClass();
                                int iOrdinal = enumC1880x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1871o c1871o17 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c1871o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        default:
                            C1871o c1871o18 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c1871o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                    }
                }
            });
        } else {
            c0271c11.m700p(null);
        }
        C0271C c0271c12 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setAllowFileAccess", c1854b, (C0214f) null);
        if (c1871o != null) {
            final int i14 = 9;
            c0271c12.m700p(new InterfaceC1026c() { // from class: m2.L
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    switch (i14) {
                        case 0:
                            C1871o c1871o2 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c1871o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c1871o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c1871o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1871o c1871o5 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c1871o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1871o c1871o6 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c1871o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1871o c1871o7 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c1871o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1871o c1871o8 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c1871o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1871o c1871o9 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c1871o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1871o c1871o10 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c1871o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1871o c1871o11 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c1871o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1871o c1871o12 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c1871o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listM1428X11 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1871o c1871o13 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c1871o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1871o c1871o14 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c1871o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listM1428X13 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1871o c1871o15 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c1871o15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1871o c1871o16 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1880x enumC1880x = (EnumC1880x) obj29;
                            try {
                                c1871o16.getClass();
                                int iOrdinal = enumC1880x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1871o c1871o17 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c1871o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        default:
                            C1871o c1871o18 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c1871o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                    }
                }
            });
        } else {
            c0271c12.m700p(null);
        }
        C0271C c0271c13 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setAllowContentAccess", c1854b, (C0214f) null);
        if (c1871o != null) {
            final int i15 = 10;
            c0271c13.m700p(new InterfaceC1026c() { // from class: m2.L
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    switch (i15) {
                        case 0:
                            C1871o c1871o2 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c1871o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c1871o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c1871o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1871o c1871o5 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c1871o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1871o c1871o6 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c1871o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1871o c1871o7 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c1871o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1871o c1871o8 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c1871o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1871o c1871o9 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c1871o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1871o c1871o10 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c1871o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1871o c1871o11 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c1871o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1871o c1871o12 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c1871o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listM1428X11 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1871o c1871o13 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c1871o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1871o c1871o14 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c1871o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listM1428X13 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1871o c1871o15 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c1871o15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1871o c1871o16 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1880x enumC1880x = (EnumC1880x) obj29;
                            try {
                                c1871o16.getClass();
                                int iOrdinal = enumC1880x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1871o c1871o17 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c1871o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        default:
                            C1871o c1871o18 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c1871o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                    }
                }
            });
        } else {
            c0271c13.m700p(null);
        }
        C0271C c0271c14 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setGeolocationEnabled", c1854b, (C0214f) null);
        if (c1871o != null) {
            final int i16 = 11;
            c0271c14.m700p(new InterfaceC1026c() { // from class: m2.L
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    switch (i16) {
                        case 0:
                            C1871o c1871o2 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c1871o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c1871o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c1871o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1871o c1871o5 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c1871o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1871o c1871o6 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c1871o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1871o c1871o7 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c1871o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1871o c1871o8 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c1871o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1871o c1871o9 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c1871o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1871o c1871o10 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c1871o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1871o c1871o11 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c1871o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1871o c1871o12 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c1871o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listM1428X11 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1871o c1871o13 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c1871o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1871o c1871o14 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c1871o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listM1428X13 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1871o c1871o15 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c1871o15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1871o c1871o16 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1880x enumC1880x = (EnumC1880x) obj29;
                            try {
                                c1871o16.getClass();
                                int iOrdinal = enumC1880x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1871o c1871o17 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c1871o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        default:
                            C1871o c1871o18 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c1871o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                    }
                }
            });
        } else {
            c0271c14.m700p(null);
        }
        C0271C c0271c15 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setTextZoom", c1854b, (C0214f) null);
        if (c1871o != null) {
            final int i17 = 12;
            c0271c15.m700p(new InterfaceC1026c() { // from class: m2.L
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    switch (i17) {
                        case 0:
                            C1871o c1871o2 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c1871o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c1871o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c1871o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1871o c1871o5 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c1871o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1871o c1871o6 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c1871o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1871o c1871o7 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c1871o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1871o c1871o8 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c1871o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1871o c1871o9 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c1871o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1871o c1871o10 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c1871o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1871o c1871o11 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c1871o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1871o c1871o12 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c1871o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listM1428X11 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1871o c1871o13 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c1871o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1871o c1871o14 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c1871o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listM1428X13 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1871o c1871o15 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c1871o15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1871o c1871o16 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1880x enumC1880x = (EnumC1880x) obj29;
                            try {
                                c1871o16.getClass();
                                int iOrdinal = enumC1880x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1871o c1871o17 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c1871o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        default:
                            C1871o c1871o18 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c1871o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                    }
                }
            });
        } else {
            c0271c15.m700p(null);
        }
        C0271C c0271c16 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebSettings.getUserAgentString", c1854b, (C0214f) null);
        if (c1871o != null) {
            final int i18 = 13;
            c0271c16.m700p(new InterfaceC1026c() { // from class: m2.L
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    switch (i18) {
                        case 0:
                            C1871o c1871o2 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c1871o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c1871o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c1871o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1871o c1871o5 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c1871o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1871o c1871o6 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c1871o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1871o c1871o7 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c1871o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1871o c1871o8 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c1871o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1871o c1871o9 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c1871o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1871o c1871o10 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c1871o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1871o c1871o11 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c1871o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1871o c1871o12 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c1871o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listM1428X11 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1871o c1871o13 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c1871o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1871o c1871o14 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c1871o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listM1428X13 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1871o c1871o15 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c1871o15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1871o c1871o16 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1880x enumC1880x = (EnumC1880x) obj29;
                            try {
                                c1871o16.getClass();
                                int iOrdinal = enumC1880x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1871o c1871o17 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c1871o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        default:
                            C1871o c1871o18 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c1871o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                    }
                }
            });
        } else {
            c0271c16.m700p(null);
        }
        C0271C c0271c17 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setMixedContentMode", c1854b, (C0214f) null);
        if (c1871o == null) {
            c0271c17.m700p(null);
        } else {
            final int i19 = 14;
            c0271c17.m700p(new InterfaceC1026c() { // from class: m2.L
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    List listM1428X7;
                    List listM1428X8;
                    List listM1428X9;
                    List listM1428X10;
                    List listM1428X11;
                    List listM1428X12;
                    List listM1428X13;
                    List listM1428X14;
                    List listM1428X15;
                    List listM1428X16;
                    List listM1428X17;
                    switch (i19) {
                        case 0:
                            C1871o c1871o2 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj2;
                            Object obj3 = list.get(1);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            try {
                                c1871o2.getClass();
                                webSettings.setDomStorageEnabled(zBooleanValue);
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj4 = list2.get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj4;
                            Object obj5 = list2.get(1);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                            try {
                                c1871o3.getClass();
                                webSettings2.setJavaScriptEnabled(zBooleanValue2);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj6 = list3.get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj6;
                            String str = (String) list3.get(1);
                            try {
                                c1871o4.getClass();
                                webSettings3.setUserAgentString(str);
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1871o c1871o5 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj7 = list4.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj7;
                            Object obj8 = list4.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c1871o5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(zBooleanValue3);
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1871o c1871o6 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj9 = list5.get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj9;
                            Object obj10 = list5.get(1);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c1871o6.getClass();
                                webSettings5.setSupportZoom(zBooleanValue4);
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        case 5:
                            C1871o c1871o7 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj11 = list6.get(0);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj11;
                            Object obj12 = list6.get(1);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c1871o7.getClass();
                                webSettings6.setLoadWithOverviewMode(zBooleanValue5);
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1871o c1871o8 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj13 = list7.get(0);
                            AbstractC0011i.m24c(obj13, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj13;
                            Object obj14 = list7.get(1);
                            AbstractC0011i.m24c(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue6 = ((Boolean) obj14).booleanValue();
                            try {
                                c1871o8.getClass();
                                webSettings7.setUseWideViewPort(zBooleanValue6);
                                listM1428X7 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th7) {
                                listM1428X7 = AbstractC0776a.m1428X(th7);
                            }
                            c2186g.mo747f(listM1428X7);
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1871o c1871o9 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj15 = list8.get(0);
                            AbstractC0011i.m24c(obj15, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj15;
                            Object obj16 = list8.get(1);
                            AbstractC0011i.m24c(obj16, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue7 = ((Boolean) obj16).booleanValue();
                            try {
                                c1871o9.getClass();
                                webSettings8.setDisplayZoomControls(zBooleanValue7);
                                listM1428X8 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th8) {
                                listM1428X8 = AbstractC0776a.m1428X(th8);
                            }
                            c2186g.mo747f(listM1428X8);
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            C1871o c1871o10 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj17 = list9.get(0);
                            AbstractC0011i.m24c(obj17, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj17;
                            Object obj18 = list9.get(1);
                            AbstractC0011i.m24c(obj18, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue8 = ((Boolean) obj18).booleanValue();
                            try {
                                c1871o10.getClass();
                                webSettings9.setBuiltInZoomControls(zBooleanValue8);
                                listM1428X9 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th9) {
                                listM1428X9 = AbstractC0776a.m1428X(th9);
                            }
                            c2186g.mo747f(listM1428X9);
                            break;
                        case 9:
                            C1871o c1871o11 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj19 = list10.get(0);
                            AbstractC0011i.m24c(obj19, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj19;
                            Object obj20 = list10.get(1);
                            AbstractC0011i.m24c(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue9 = ((Boolean) obj20).booleanValue();
                            try {
                                c1871o11.getClass();
                                webSettings10.setAllowFileAccess(zBooleanValue9);
                                listM1428X10 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th10) {
                                listM1428X10 = AbstractC0776a.m1428X(th10);
                            }
                            c2186g.mo747f(listM1428X10);
                            break;
                        case 10:
                            C1871o c1871o12 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            Object obj21 = list11.get(0);
                            AbstractC0011i.m24c(obj21, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj21;
                            Object obj22 = list11.get(1);
                            AbstractC0011i.m24c(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue10 = ((Boolean) obj22).booleanValue();
                            try {
                                c1871o12.getClass();
                                webSettings11.setAllowContentAccess(zBooleanValue10);
                                listM1428X11 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th11) {
                                listM1428X11 = AbstractC0776a.m1428X(th11);
                            }
                            c2186g.mo747f(listM1428X11);
                            break;
                        case 11:
                            C1871o c1871o13 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj;
                            Object obj23 = list12.get(0);
                            AbstractC0011i.m24c(obj23, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj23;
                            Object obj24 = list12.get(1);
                            AbstractC0011i.m24c(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue11 = ((Boolean) obj24).booleanValue();
                            try {
                                c1871o13.getClass();
                                webSettings12.setGeolocationEnabled(zBooleanValue11);
                                listM1428X12 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th12) {
                                listM1428X12 = AbstractC0776a.m1428X(th12);
                            }
                            c2186g.mo747f(listM1428X12);
                            break;
                        case 12:
                            C1871o c1871o14 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            Object obj25 = list13.get(0);
                            AbstractC0011i.m24c(obj25, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj25;
                            Object obj26 = list13.get(1);
                            AbstractC0011i.m24c(obj26, "null cannot be cast to non-null type kotlin.Long");
                            long jLongValue = ((Long) obj26).longValue();
                            try {
                                c1871o14.getClass();
                                webSettings13.setTextZoom((int) jLongValue);
                                listM1428X13 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th13) {
                                listM1428X13 = AbstractC0776a.m1428X(th13);
                            }
                            c2186g.mo747f(listM1428X13);
                            break;
                        case 13:
                            C1871o c1871o15 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj27 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj27, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj27;
                            try {
                                c1871o15.getClass();
                                listM1428X14 = AbstractC0511a.m1037v(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                listM1428X14 = AbstractC0776a.m1428X(th14);
                            }
                            c2186g.mo747f(listM1428X14);
                            break;
                        case 14:
                            C1871o c1871o16 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj;
                            Object obj28 = list14.get(0);
                            AbstractC0011i.m24c(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj28;
                            Object obj29 = list14.get(1);
                            AbstractC0011i.m24c(obj29, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1880x enumC1880x = (EnumC1880x) obj29;
                            try {
                                c1871o16.getClass();
                                int iOrdinal = enumC1880x.ordinal();
                                if (iOrdinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (iOrdinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (iOrdinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                listM1428X15 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th15) {
                                listM1428X15 = AbstractC0776a.m1428X(th15);
                            }
                            c2186g.mo747f(listM1428X15);
                            break;
                        case 15:
                            C1871o c1871o17 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            Object obj30 = list15.get(0);
                            AbstractC0011i.m24c(obj30, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj30;
                            Object obj31 = list15.get(1);
                            AbstractC0011i.m24c(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue12 = ((Boolean) obj31).booleanValue();
                            try {
                                c1871o17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(zBooleanValue12);
                                listM1428X16 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th16) {
                                listM1428X16 = AbstractC0776a.m1428X(th16);
                            }
                            c2186g.mo747f(listM1428X16);
                            break;
                        default:
                            C1871o c1871o18 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj;
                            Object obj32 = list16.get(0);
                            AbstractC0011i.m24c(obj32, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj32;
                            Object obj33 = list16.get(1);
                            AbstractC0011i.m24c(obj33, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue13 = ((Boolean) obj33).booleanValue();
                            try {
                                c1871o18.getClass();
                                webSettings17.setSupportMultipleWindows(zBooleanValue13);
                                listM1428X17 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th17) {
                                listM1428X17 = AbstractC0776a.m1428X(th17);
                            }
                            c2186g.mo747f(listM1428X17);
                            break;
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: v */
    public static int m1678v(int i3, byte[] bArr, int i4, int i5, InterfaceC1302z interfaceC1302z, C1265d c1265d) {
        AbstractC1300x abstractC1300x = (AbstractC1300x) interfaceC1302z;
        abstractC1300x.m2938i(m1676u(bArr, i4));
        int i6 = i4 + 4;
        while (i6 < i5) {
            int iM1636U = m1636U(bArr, i6, c1265d);
            if (i3 != c1265d.f3330a) {
                break;
            }
            abstractC1300x.m2938i(m1676u(bArr, iM1636U));
            i6 = iM1636U + 4;
        }
        return i6;
    }

    /* JADX INFO: renamed from: v0 */
    public static void m1679v0(byte[] bArr, long j3, int i3) {
        int i4 = 0;
        while (i4 < 4) {
            bArr[i3 + i4] = (byte) (255 & j3);
            i4++;
            j3 >>= 8;
        }
    }

    /* JADX INFO: renamed from: w */
    public static long m1680w(byte[] bArr, int i3) {
        return ((((long) bArr[i3 + 7]) & 255) << 56) | (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i3 + 6]) & 255) << 48);
    }

    /* JADX INFO: renamed from: w0 */
    public static byte[] m1681w0(C0291d c0291d) throws IOException {
        ArrayDeque arrayDeque = new ArrayDeque(20);
        int iMin = Math.min(8192, Math.max(128, Integer.highestOneBit(0) * 2));
        int i3 = 0;
        while (i3 < 2147483639) {
            int iMin2 = Math.min(iMin, 2147483639 - i3);
            byte[] bArr = new byte[iMin2];
            arrayDeque.add(bArr);
            int i4 = 0;
            while (i4 < iMin2) {
                int i5 = c0291d.read(bArr, i4, iMin2 - i4);
                if (i5 == -1) {
                    return m1650g(arrayDeque, i3);
                }
                i4 += i5;
                i3 += i5;
            }
            long j3 = ((long) iMin) * ((long) (iMin < 4096 ? 4 : 2));
            iMin = j3 > 2147483647L ? Integer.MAX_VALUE : j3 < -2147483648L ? Integer.MIN_VALUE : (int) j3;
        }
        if (c0291d.read() == -1) {
            return m1650g(arrayDeque, 2147483639);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }

    /* JADX INFO: renamed from: x */
    public static int m1682x(int i3, byte[] bArr, int i4, int i5, InterfaceC1302z interfaceC1302z, C1265d c1265d) {
        AbstractC1243J abstractC1243J = (AbstractC1243J) interfaceC1302z;
        abstractC1243J.m2648i(m1680w(bArr, i4));
        int i6 = i4 + 8;
        while (i6 < i5) {
            int iM1636U = m1636U(bArr, i6, c1265d);
            if (i3 != c1265d.f3330a) {
                break;
            }
            abstractC1243J.m2648i(m1680w(bArr, iM1636U));
            i6 = iM1636U + 8;
        }
        return i6;
    }

    /* JADX INFO: renamed from: x0 */
    public static ActionMode.Callback m1683x0(ActionMode.Callback callback, TextView textView) {
        int i3 = Build.VERSION.SDK_INT;
        return (i3 < 26 || i3 > 27 || (callback instanceof ActionModeCallbackC0207o) || callback == null) ? callback : new ActionModeCallbackC0207o(callback, textView);
    }

    /* JADX INFO: renamed from: y */
    public static float m1684y(byte[] bArr, int i3) {
        return Float.intBitsToFloat(m1676u(bArr, i3));
    }

    /* JADX INFO: renamed from: y0 */
    public static ArrayList m1685y0(Exception exc) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(exc.toString());
        arrayList.add(exc.getClass().getSimpleName());
        arrayList.add("Cause: " + exc.getCause() + ", Stacktrace: " + Log.getStackTraceString(exc));
        return arrayList;
    }

    /* JADX INFO: renamed from: z */
    public static int m1686z(int i3, byte[] bArr, int i4, int i5, InterfaceC1302z interfaceC1302z, C1265d c1265d) {
        AbstractC1295s abstractC1295s = (AbstractC1295s) interfaceC1302z;
        abstractC1295s.m2914i(m1684y(bArr, i4));
        int i6 = i4 + 4;
        while (i6 < i5) {
            int iM1636U = m1636U(bArr, i6, c1265d);
            if (i3 != c1265d.f3330a) {
                break;
            }
            abstractC1295s.m2914i(Float.intBitsToFloat(m1676u(bArr, iM1636U)));
            i6 = iM1636U + 4;
        }
        return i6;
    }

    /* JADX INFO: renamed from: z0 */
    public static ArrayList m1687z0(Throwable th) {
        ArrayList arrayList = new ArrayList(3);
        if (th instanceof C1427b) {
            C1427b c1427b = (C1427b) th;
            arrayList.add(c1427b.f3796f);
            arrayList.add(c1427b.getMessage());
            arrayList.add(c1427b.f3797g);
        } else {
            arrayList.add(th.toString());
            arrayList.add(th.getClass().getSimpleName());
            arrayList.add("Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: B0 */
    public abstract void mo1688B0(byte[] bArr, int i3, int i4);

    /* JADX INFO: renamed from: S */
    public abstract String mo1689S(byte[] bArr, int i3, int i4);

    /* JADX INFO: renamed from: a0 */
    public abstract int mo1690a0(String str, byte[] bArr, int i3, int i4);

    /* JADX INFO: renamed from: b */
    public abstract boolean mo1691b(AbstractFutureC1920g abstractFutureC1920g, C1916c c1916c);

    /* JADX INFO: renamed from: c */
    public abstract boolean mo1692c(AbstractFutureC1920g abstractFutureC1920g, Object obj, Object obj2);

    /* JADX INFO: renamed from: d */
    public abstract boolean mo1693d(AbstractFutureC1920g abstractFutureC1920g, C1919f c1919f, C1919f c1919f2);

    /* JADX INFO: renamed from: n0 */
    public abstract void mo1694n0(C1919f c1919f, C1919f c1919f2);

    /* JADX INFO: renamed from: o0 */
    public abstract void mo1695o0(C1919f c1919f, Thread thread);
}
