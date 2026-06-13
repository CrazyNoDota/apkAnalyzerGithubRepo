package p074T2;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.net.http.SslCertificate;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.Process;
import android.os.StrictMode;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Xml;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.CookieManager;
import android.webkit.WebView;
import android.widget.EdgeEffect;
import com.google.crypto.tink.shaded.protobuf.AbstractC1275i;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.GeneralSecurityException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParserException;
import p003A2.AbstractC0010h;
import p003A2.AbstractC0011i;
import p003A2.AbstractC0022t;
import p004B.C0031I;
import p004B.C0033K;
import p004B.C0034L;
import p004B.C0044W;
import p023G.AbstractC0195c;
import p023G.AbstractC0196d;
import p024G0.C0214f;
import p028H0.C0248b;
import p033I1.C0269A;
import p033I1.C0270B;
import p033I1.C0271C;
import p033I1.C0273E;
import p034I2.AbstractC0374w;
import p034I2.C0365n;
import p045M.C0510k;
import p046M0.AbstractC0511a;
import p052N2.C0572t;
import p067R2.C0695p;
import p067R2.InterfaceC0699t;
import p069S1.C0704c;
import p074T2.AbstractC0776a;
import p083X.AbstractC0816a;
import p096b0.AbstractC1010c;
import p096b0.AbstractC1017j;
import p096b0.C1009b;
import p096b0.InterfaceC1011d;
import p098b2.InterfaceC1026c;
import p098b2.InterfaceC1030g;
import p098b2.InterfaceC1035l;
import p113g0.C1375m;
import p113g0.InterfaceC1374l;
import p128k.AbstractC1664d0;
import p129k0.C1705a;
import p134l2.C1769b;
import p138m2.C1852a;
import p138m2.C1854b;
import p138m2.C1867k;
import p138m2.C1871o;
import p142n2.InterfaceC1889b;
import p142n2.InterfaceC1890c;
import p143o.C1892b;
import p143o.C1898h;
import p143o.C1901k;
import p149p1.C1925a;
import p149p1.C1930f;
import p149p1.C1931g;
import p149p1.C1932h;
import p149p1.C1933i;
import p149p1.C1940p;
import p150p2.C1945d;
import p151q.AbstractC1950a;
import p154q2.AbstractC1989e;
import p160s2.EnumC2064a;
import p161t.AbstractC2065a;
import p161t.C2067c;
import p161t.C2068d;
import p161t.C2069e;
import p161t.InterfaceC2066b;
import p183z1.C2186g;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: T2.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0776a {

    /* JADX INFO: renamed from: a */
    public static long f1926a;

    /* JADX INFO: renamed from: b */
    public static Method f1927b;

    /* JADX INFO: renamed from: c */
    public static Method f1928c;

    /* JADX INFO: renamed from: d */
    public static Method f1929d;

    /* JADX INFO: renamed from: A */
    public static boolean m1407A(byte b3) {
        return b3 > -65;
    }

    /* JADX INFO: renamed from: B */
    public static MappedByteBuffer m1408B(Context context, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return map;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: C */
    public static float m1409C(EdgeEffect edgeEffect, float f2, float f3) {
        if (Build.VERSION.SDK_INT >= 31) {
            return AbstractC0196d.m582c(edgeEffect, f2, f3);
        }
        AbstractC0195c.m579a(edgeEffect, f2, f3);
        return f2;
    }

    /* JADX INFO: renamed from: D */
    public static InterfaceC2066b m1410D(XmlResourceParser xmlResourceParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        xmlResourceParser.require(2, null, "font-family");
        if (xmlResourceParser.getName().equals("font-family")) {
            TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), AbstractC1950a.f5411a);
            String string = typedArrayObtainAttributes.getString(0);
            String string2 = typedArrayObtainAttributes.getString(4);
            String string3 = typedArrayObtainAttributes.getString(5);
            int resourceId = typedArrayObtainAttributes.getResourceId(1, 0);
            int integer = typedArrayObtainAttributes.getInteger(2, 1);
            int integer2 = typedArrayObtainAttributes.getInteger(3, 500);
            String string4 = typedArrayObtainAttributes.getString(6);
            typedArrayObtainAttributes.recycle();
            if (string != null && string2 != null && string3 != null) {
                while (xmlResourceParser.next() != 3) {
                    m1419O(xmlResourceParser);
                }
                return new C2069e(new C0273E(string, string2, string3, m1412F(resources, resourceId)), integer, integer2, string4);
            }
            ArrayList arrayList = new ArrayList();
            while (xmlResourceParser.next() != 3) {
                if (xmlResourceParser.getEventType() == 2) {
                    if (xmlResourceParser.getName().equals("font")) {
                        TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), AbstractC1950a.f5412b);
                        int i3 = typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(8) ? 8 : 1, 400);
                        boolean z3 = 1 == typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(6) ? 6 : 2, 0);
                        int i4 = typedArrayObtainAttributes2.hasValue(9) ? 9 : 3;
                        String string5 = typedArrayObtainAttributes2.getString(typedArrayObtainAttributes2.hasValue(7) ? 7 : 4);
                        int i5 = typedArrayObtainAttributes2.getInt(i4, 0);
                        int i6 = typedArrayObtainAttributes2.hasValue(5) ? 5 : 0;
                        int resourceId2 = typedArrayObtainAttributes2.getResourceId(i6, 0);
                        String string6 = typedArrayObtainAttributes2.getString(i6);
                        typedArrayObtainAttributes2.recycle();
                        while (xmlResourceParser.next() != 3) {
                            m1419O(xmlResourceParser);
                        }
                        arrayList.add(new C2068d(i3, i5, resourceId2, string6, string5, z3));
                    } else {
                        m1419O(xmlResourceParser);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                return new C2067c((C2068d[]) arrayList.toArray(new C2068d[0]));
            }
        } else {
            m1419O(xmlResourceParser);
        }
        return null;
    }

    /* JADX INFO: renamed from: E */
    public static boolean m1411E(Parcel parcel, int i3) {
        m1436c0(parcel, i3, 4);
        return parcel.readInt() != 0;
    }

    /* JADX INFO: renamed from: F */
    public static List m1412F(Resources resources, int i3) {
        if (i3 == 0) {
            return Collections.emptyList();
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i3);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (AbstractC2065a.m3913a(typedArrayObtainTypedArray, 0) == 1) {
                for (int i4 = 0; i4 < typedArrayObtainTypedArray.length(); i4++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i4, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i3);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    /* JADX INFO: renamed from: G */
    public static int m1413G(Parcel parcel, int i3) {
        m1436c0(parcel, i3, 4);
        return parcel.readInt();
    }

    /* JADX INFO: renamed from: H */
    public static int m1414H(Parcel parcel, int i3) {
        return (i3 & (-65536)) != -65536 ? (char) (i3 >> 16) : parcel.readInt();
    }

    /* JADX INFO: renamed from: I */
    public static HashMap m1415I(C0270B c0270b) {
        int iIntValue;
        long jLongValue;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (c0270b.f542a.getString("collapse_key") != null) {
            map.put("collapseKey", c0270b.f542a.getString("collapse_key"));
        }
        if (c0270b.f542a.getString("from") != null) {
            map.put("from", c0270b.f542a.getString("from"));
        }
        if (c0270b.f542a.getString("google.to") != null) {
            map.put("to", c0270b.f542a.getString("google.to"));
        }
        if (c0270b.m683b() != null) {
            map.put("messageId", c0270b.m683b());
        }
        if (c0270b.f542a.getString("message_type") != null) {
            map.put("messageType", c0270b.f542a.getString("message_type"));
        }
        if (((C1901k) c0270b.m682a()).f5307h > 0) {
            for (Map.Entry entry : ((C1892b) c0270b.m682a()).entrySet()) {
                map2.put((String) entry.getKey(), entry.getValue());
            }
        }
        map.put("data", map2);
        Bundle bundle = c0270b.f542a;
        Object obj = bundle.get("google.ttl");
        if (obj instanceof Integer) {
            iIntValue = ((Integer) obj).intValue();
        } else if (obj instanceof String) {
            try {
                iIntValue = Integer.parseInt((String) obj);
            } catch (NumberFormatException unused) {
                Log.w("FirebaseMessaging", "Invalid TTL: " + obj);
                iIntValue = 0;
            }
        } else {
            iIntValue = 0;
        }
        map.put("ttl", Integer.valueOf(iIntValue));
        Object obj2 = bundle.get("google.sent_time");
        if (obj2 instanceof Long) {
            jLongValue = ((Long) obj2).longValue();
        } else if (obj2 instanceof String) {
            try {
                jLongValue = Long.parseLong((String) obj2);
            } catch (NumberFormatException unused2) {
                Log.w("FirebaseMessaging", "Invalid sent time: " + obj2);
                jLongValue = 0;
            }
        } else {
            jLongValue = 0;
        }
        map.put("sentTime", Long.valueOf(jLongValue));
        if (c0270b.m684c() != null) {
            C0269A c0269aM684c = c0270b.m684c();
            HashMap map3 = new HashMap();
            HashMap map4 = new HashMap();
            String str = c0269aM684c.f524a;
            if (str != null) {
                map3.put("title", str);
            }
            String str2 = c0269aM684c.f525b;
            if (str2 != null) {
                map3.put("titleLocKey", str2);
            }
            String[] strArr = c0269aM684c.f526c;
            if (strArr != null) {
                map3.put("titleLocArgs", Arrays.asList(strArr));
            }
            String str3 = c0269aM684c.f527d;
            if (str3 != null) {
                map3.put("body", str3);
            }
            String str4 = c0269aM684c.f528e;
            if (str4 != null) {
                map3.put("bodyLocKey", str4);
            }
            String[] strArr2 = c0269aM684c.f529f;
            if (strArr2 != null) {
                map3.put("bodyLocArgs", Arrays.asList(strArr2));
            }
            String str5 = c0269aM684c.f536m;
            if (str5 != null) {
                map4.put("channelId", str5);
            }
            String str6 = c0269aM684c.f535l;
            if (str6 != null) {
                map4.put("clickAction", str6);
            }
            String str7 = c0269aM684c.f534k;
            if (str7 != null) {
                map4.put("color", str7);
            }
            String str8 = c0269aM684c.f530g;
            if (str8 != null) {
                map4.put("smallIcon", str8);
            }
            String str9 = c0269aM684c.f531h;
            if ((str9 != null ? Uri.parse(str9) : null) != null) {
                map4.put("imageUrl", (str9 != null ? Uri.parse(str9) : null).toString());
            }
            Uri uri = c0269aM684c.f537n;
            if (uri != null) {
                map4.put("link", uri.toString());
            }
            Integer num = c0269aM684c.f541r;
            if (num != null) {
                map4.put("count", num);
            }
            Integer num2 = c0269aM684c.f539p;
            if (num2 != null) {
                map4.put("priority", num2);
            }
            String str10 = c0269aM684c.f532i;
            if (str10 != null) {
                map4.put("sound", str10);
            }
            String str11 = c0269aM684c.f538o;
            if (str11 != null) {
                map4.put("ticker", str11);
            }
            Integer num3 = c0269aM684c.f540q;
            if (num3 != null) {
                map4.put("visibility", num3);
            }
            String str12 = c0269aM684c.f533j;
            if (str12 != null) {
                map4.put("tag", str12);
            }
            map3.put("android", map4);
            map.put("notification", map3);
        }
        return map;
    }

    /* JADX INFO: renamed from: L */
    public static void m1416L(InterfaceC1030g interfaceC1030g, final C1867k c1867k) {
        C0273E c0273e;
        AbstractC0011i.m26e(interfaceC1030g, "binaryMessenger");
        InterfaceC1035l c1854b = (c1867k == null || (c0273e = c1867k.f5222a) == null) ? new C1854b() : c0273e.m705d();
        C0271C c0271c = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.pigeon_defaultConstructor", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i3 = 0;
            c0271c.m700p(new InterfaceC1026c() { // from class: m2.K
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    switch (i3) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k2.f5222a.f554h).m3751a(((Long) obj2).longValue(), new C1847V(c1867k2));
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            C1847V c1847v = (C1847V) obj3;
                            Object obj4 = list.get(1);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c1867k3.getClass();
                                c1847v.f5159c = zBooleanValue;
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            C1847V c1847v2 = (C1847V) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c1867k4.getClass();
                                c1847v2.f5160d = zBooleanValue2;
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj7 = list3.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            C1847V c1847v3 = (C1847V) obj7;
                            Object obj8 = list3.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c1867k5.getClass();
                                c1847v3.f5161e = zBooleanValue3;
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1867k c1867k6 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj9 = list4.get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            C1847V c1847v4 = (C1847V) obj9;
                            Object obj10 = list4.get(1);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c1867k6.getClass();
                                c1847v4.f5162f = zBooleanValue4;
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        default:
                            C1867k c1867k7 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj11 = list5.get(0);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            C1847V c1847v5 = (C1847V) obj11;
                            Object obj12 = list5.get(1);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c1867k7.getClass();
                                c1847v5.f5163g = zBooleanValue5;
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                    }
                }
            });
        } else {
            c0271c.m700p(null);
        }
        C0271C c0271c2 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.setSynchronousReturnValueForOnShowFileChooser", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i4 = 1;
            c0271c2.m700p(new InterfaceC1026c() { // from class: m2.K
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    switch (i4) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k2.f5222a.f554h).m3751a(((Long) obj2).longValue(), new C1847V(c1867k2));
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            C1847V c1847v = (C1847V) obj3;
                            Object obj4 = list.get(1);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c1867k3.getClass();
                                c1847v.f5159c = zBooleanValue;
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            C1847V c1847v2 = (C1847V) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c1867k4.getClass();
                                c1847v2.f5160d = zBooleanValue2;
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj7 = list3.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            C1847V c1847v3 = (C1847V) obj7;
                            Object obj8 = list3.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c1867k5.getClass();
                                c1847v3.f5161e = zBooleanValue3;
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1867k c1867k6 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj9 = list4.get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            C1847V c1847v4 = (C1847V) obj9;
                            Object obj10 = list4.get(1);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c1867k6.getClass();
                                c1847v4.f5162f = zBooleanValue4;
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        default:
                            C1867k c1867k7 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj11 = list5.get(0);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            C1847V c1847v5 = (C1847V) obj11;
                            Object obj12 = list5.get(1);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c1867k7.getClass();
                                c1847v5.f5163g = zBooleanValue5;
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                    }
                }
            });
        } else {
            c0271c2.m700p(null);
        }
        C0271C c0271c3 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.setSynchronousReturnValueForOnConsoleMessage", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i5 = 2;
            c0271c3.m700p(new InterfaceC1026c() { // from class: m2.K
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    switch (i5) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k2.f5222a.f554h).m3751a(((Long) obj2).longValue(), new C1847V(c1867k2));
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            C1847V c1847v = (C1847V) obj3;
                            Object obj4 = list.get(1);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c1867k3.getClass();
                                c1847v.f5159c = zBooleanValue;
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            C1847V c1847v2 = (C1847V) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c1867k4.getClass();
                                c1847v2.f5160d = zBooleanValue2;
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj7 = list3.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            C1847V c1847v3 = (C1847V) obj7;
                            Object obj8 = list3.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c1867k5.getClass();
                                c1847v3.f5161e = zBooleanValue3;
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1867k c1867k6 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj9 = list4.get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            C1847V c1847v4 = (C1847V) obj9;
                            Object obj10 = list4.get(1);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c1867k6.getClass();
                                c1847v4.f5162f = zBooleanValue4;
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        default:
                            C1867k c1867k7 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj11 = list5.get(0);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            C1847V c1847v5 = (C1847V) obj11;
                            Object obj12 = list5.get(1);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c1867k7.getClass();
                                c1847v5.f5163g = zBooleanValue5;
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                    }
                }
            });
        } else {
            c0271c3.m700p(null);
        }
        C0271C c0271c4 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.setSynchronousReturnValueForOnJsAlert", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i6 = 3;
            c0271c4.m700p(new InterfaceC1026c() { // from class: m2.K
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    switch (i6) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k2.f5222a.f554h).m3751a(((Long) obj2).longValue(), new C1847V(c1867k2));
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            C1847V c1847v = (C1847V) obj3;
                            Object obj4 = list.get(1);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c1867k3.getClass();
                                c1847v.f5159c = zBooleanValue;
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            C1847V c1847v2 = (C1847V) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c1867k4.getClass();
                                c1847v2.f5160d = zBooleanValue2;
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj7 = list3.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            C1847V c1847v3 = (C1847V) obj7;
                            Object obj8 = list3.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c1867k5.getClass();
                                c1847v3.f5161e = zBooleanValue3;
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1867k c1867k6 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj9 = list4.get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            C1847V c1847v4 = (C1847V) obj9;
                            Object obj10 = list4.get(1);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c1867k6.getClass();
                                c1847v4.f5162f = zBooleanValue4;
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        default:
                            C1867k c1867k7 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj11 = list5.get(0);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            C1847V c1847v5 = (C1847V) obj11;
                            Object obj12 = list5.get(1);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c1867k7.getClass();
                                c1847v5.f5163g = zBooleanValue5;
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                    }
                }
            });
        } else {
            c0271c4.m700p(null);
        }
        C0271C c0271c5 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.setSynchronousReturnValueForOnJsConfirm", c1854b, (C0214f) null);
        if (c1867k != null) {
            final int i7 = 4;
            c0271c5.m700p(new InterfaceC1026c() { // from class: m2.K
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    switch (i7) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k2.f5222a.f554h).m3751a(((Long) obj2).longValue(), new C1847V(c1867k2));
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            C1847V c1847v = (C1847V) obj3;
                            Object obj4 = list.get(1);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c1867k3.getClass();
                                c1847v.f5159c = zBooleanValue;
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            C1847V c1847v2 = (C1847V) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c1867k4.getClass();
                                c1847v2.f5160d = zBooleanValue2;
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj7 = list3.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            C1847V c1847v3 = (C1847V) obj7;
                            Object obj8 = list3.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c1867k5.getClass();
                                c1847v3.f5161e = zBooleanValue3;
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1867k c1867k6 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj9 = list4.get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            C1847V c1847v4 = (C1847V) obj9;
                            Object obj10 = list4.get(1);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c1867k6.getClass();
                                c1847v4.f5162f = zBooleanValue4;
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        default:
                            C1867k c1867k7 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj11 = list5.get(0);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            C1847V c1847v5 = (C1847V) obj11;
                            Object obj12 = list5.get(1);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c1867k7.getClass();
                                c1847v5.f5163g = zBooleanValue5;
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                    }
                }
            });
        } else {
            c0271c5.m700p(null);
        }
        C0271C c0271c6 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.setSynchronousReturnValueForOnJsPrompt", c1854b, (C0214f) null);
        if (c1867k == null) {
            c0271c6.m700p(null);
        } else {
            final int i8 = 5;
            c0271c6.m700p(new InterfaceC1026c() { // from class: m2.K
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    List listM1428X6;
                    switch (i8) {
                        case 0:
                            C1867k c1867k2 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1867k2.f5222a.f554h).m3751a(((Long) obj2).longValue(), new C1847V(c1867k2));
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1867k c1867k3 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            C1847V c1847v = (C1847V) obj3;
                            Object obj4 = list.get(1);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c1867k3.getClass();
                                c1847v.f5159c = zBooleanValue;
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1867k c1867k4 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            C1847V c1847v2 = (C1847V) obj5;
                            Object obj6 = list2.get(1);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c1867k4.getClass();
                                c1847v2.f5160d = zBooleanValue2;
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1867k c1867k5 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj7 = list3.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            C1847V c1847v3 = (C1847V) obj7;
                            Object obj8 = list3.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c1867k5.getClass();
                                c1847v3.f5161e = zBooleanValue3;
                                listM1428X4 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        case 4:
                            C1867k c1867k6 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj9 = list4.get(0);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            C1847V c1847v4 = (C1847V) obj9;
                            Object obj10 = list4.get(1);
                            AbstractC0011i.m24c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c1867k6.getClass();
                                c1847v4.f5162f = zBooleanValue4;
                                listM1428X5 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                        default:
                            C1867k c1867k7 = c1867k;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj11 = list5.get(0);
                            AbstractC0011i.m24c(obj11, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            C1847V c1847v5 = (C1847V) obj11;
                            Object obj12 = list5.get(1);
                            AbstractC0011i.m24c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c1867k7.getClass();
                                c1847v5.f5163g = zBooleanValue5;
                                listM1428X6 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th6) {
                                listM1428X6 = AbstractC0776a.m1428X(th6);
                            }
                            c2186g.mo747f(listM1428X6);
                            break;
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: M */
    public static void m1417M(InterfaceC1030g interfaceC1030g, final C1871o c1871o) {
        C0273E c0273e;
        AbstractC0011i.m26e(interfaceC1030g, "binaryMessenger");
        InterfaceC1035l c1854b = (c1871o == null || (c0273e = c1871o.f5234a) == null) ? new C1854b() : c0273e.m705d();
        C0271C c0271c = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.CookieManager.instance", c1854b, (C0214f) null);
        if (c1871o != null) {
            final int i3 = 0;
            c0271c.m700p(new InterfaceC1026c() { // from class: m2.A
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
                            try {
                                ((C1858d) c1871o2.f5234a.f554h).m3751a(((Long) obj2).longValue(), CookieManager.getInstance());
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager = (CookieManager) obj3;
                            Object obj4 = list.get(1);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj4;
                            Object obj5 = list.get(2);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj5;
                            try {
                                c1871o3.getClass();
                                cookieManager.setCookie(str, str2);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.CookieManager");
                            C1828B c1828b = new C1828B(c2186g, 0);
                            c1871o.getClass();
                            ((CookieManager) obj6).removeAllCookies(new C1870n(c1828b, 0));
                            break;
                        default:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj7 = list2.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager2 = (CookieManager) obj7;
                            Object obj8 = list2.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj8;
                            Object obj9 = list2.get(2);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj9).booleanValue();
                            try {
                                c1871o4.getClass();
                                cookieManager2.setAcceptThirdPartyCookies(webView, zBooleanValue);
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                    }
                }
            });
        } else {
            c0271c.m700p(null);
        }
        C0271C c0271c2 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.CookieManager.setCookie", c1854b, (C0214f) null);
        if (c1871o != null) {
            final int i4 = 1;
            c0271c2.m700p(new InterfaceC1026c() { // from class: m2.A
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
                            try {
                                ((C1858d) c1871o2.f5234a.f554h).m3751a(((Long) obj2).longValue(), CookieManager.getInstance());
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager = (CookieManager) obj3;
                            Object obj4 = list.get(1);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj4;
                            Object obj5 = list.get(2);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj5;
                            try {
                                c1871o3.getClass();
                                cookieManager.setCookie(str, str2);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.CookieManager");
                            C1828B c1828b = new C1828B(c2186g, 0);
                            c1871o.getClass();
                            ((CookieManager) obj6).removeAllCookies(new C1870n(c1828b, 0));
                            break;
                        default:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj7 = list2.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager2 = (CookieManager) obj7;
                            Object obj8 = list2.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj8;
                            Object obj9 = list2.get(2);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj9).booleanValue();
                            try {
                                c1871o4.getClass();
                                cookieManager2.setAcceptThirdPartyCookies(webView, zBooleanValue);
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                    }
                }
            });
        } else {
            c0271c2.m700p(null);
        }
        C0271C c0271c3 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.CookieManager.removeAllCookies", c1854b, (C0214f) null);
        if (c1871o != null) {
            final int i5 = 2;
            c0271c3.m700p(new InterfaceC1026c() { // from class: m2.A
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
                            try {
                                ((C1858d) c1871o2.f5234a.f554h).m3751a(((Long) obj2).longValue(), CookieManager.getInstance());
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager = (CookieManager) obj3;
                            Object obj4 = list.get(1);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj4;
                            Object obj5 = list.get(2);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj5;
                            try {
                                c1871o3.getClass();
                                cookieManager.setCookie(str, str2);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.CookieManager");
                            C1828B c1828b = new C1828B(c2186g, 0);
                            c1871o.getClass();
                            ((CookieManager) obj6).removeAllCookies(new C1870n(c1828b, 0));
                            break;
                        default:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj7 = list2.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager2 = (CookieManager) obj7;
                            Object obj8 = list2.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj8;
                            Object obj9 = list2.get(2);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj9).booleanValue();
                            try {
                                c1871o4.getClass();
                                cookieManager2.setAcceptThirdPartyCookies(webView, zBooleanValue);
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                    }
                }
            });
        } else {
            c0271c3.m700p(null);
        }
        C0271C c0271c4 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.CookieManager.setAcceptThirdPartyCookies", c1854b, (C0214f) null);
        if (c1871o == null) {
            c0271c4.m700p(null);
        } else {
            final int i6 = 3;
            c0271c4.m700p(new InterfaceC1026c() { // from class: m2.A
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    switch (i6) {
                        case 0:
                            C1871o c1871o2 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C1858d) c1871o2.f5234a.f554h).m3751a(((Long) obj2).longValue(), CookieManager.getInstance());
                                listM1428X = AbstractC0511a.m1037v(null);
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager = (CookieManager) obj3;
                            Object obj4 = list.get(1);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj4;
                            Object obj5 = list.get(2);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj5;
                            try {
                                c1871o3.getClass();
                                cookieManager.setCookie(str, str2);
                                listM1428X2 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.webkit.CookieManager");
                            C1828B c1828b = new C1828B(c2186g, 0);
                            c1871o.getClass();
                            ((CookieManager) obj6).removeAllCookies(new C1870n(c1828b, 0));
                            break;
                        default:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj7 = list2.get(0);
                            AbstractC0011i.m24c(obj7, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager2 = (CookieManager) obj7;
                            Object obj8 = list2.get(1);
                            AbstractC0011i.m24c(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj8;
                            Object obj9 = list2.get(2);
                            AbstractC0011i.m24c(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj9).booleanValue();
                            try {
                                c1871o4.getClass();
                                cookieManager2.setAcceptThirdPartyCookies(webView, zBooleanValue);
                                listM1428X3 = AbstractC0511a.m1037v(null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: N */
    public static void m1418N(InterfaceC1030g interfaceC1030g, final C1871o c1871o) {
        C0273E c0273e;
        AbstractC0011i.m26e(interfaceC1030g, "binaryMessenger");
        InterfaceC1035l c1854b = (c1871o == null || (c0273e = c1871o.f5234a) == null) ? new C1854b() : c0273e.m705d();
        C0271C c0271c = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.getIssuedBy", c1854b, (C0214f) null);
        if (c1871o != null) {
            final int i3 = 0;
            c0271c.m700p(new InterfaceC1026c() { // from class: m2.G
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    X509Certificate x509Certificate;
                    switch (i3) {
                        case 0:
                            C1871o c1871o2 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate = (SslCertificate) obj2;
                            try {
                                c1871o2.getClass();
                                listM1428X = AbstractC0511a.m1037v(sslCertificate.getIssuedBy());
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate2 = (SslCertificate) obj3;
                            try {
                                c1871o3.getClass();
                                listM1428X2 = AbstractC0511a.m1037v(sslCertificate2.getIssuedTo());
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate3 = (SslCertificate) obj4;
                            try {
                                c1871o4.getClass();
                                Date validNotAfterDate = sslCertificate3.getValidNotAfterDate();
                                listM1428X3 = AbstractC0511a.m1037v(validNotAfterDate != null ? Long.valueOf(validNotAfterDate.getTime()) : null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1871o c1871o5 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate4 = (SslCertificate) obj5;
                            try {
                                c1871o5.getClass();
                                Date validNotBeforeDate = sslCertificate4.getValidNotBeforeDate();
                                listM1428X4 = AbstractC0511a.m1037v(validNotBeforeDate != null ? Long.valueOf(validNotBeforeDate.getTime()) : null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        default:
                            C1871o c1871o6 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate5 = (SslCertificate) obj6;
                            try {
                                c1871o6.f5234a.getClass();
                                if (Build.VERSION.SDK_INT >= 29) {
                                    x509Certificate = sslCertificate5.getX509Certificate();
                                } else {
                                    Log.d("SslCertificateProxyApi", "SslCertificate.getX509Certificate requires Build.VERSION_CODES.Q.");
                                    x509Certificate = null;
                                }
                                listM1428X5 = AbstractC0511a.m1037v(x509Certificate);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                    }
                }
            });
        } else {
            c0271c.m700p(null);
        }
        C0271C c0271c2 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.getIssuedTo", c1854b, (C0214f) null);
        if (c1871o != null) {
            final int i4 = 1;
            c0271c2.m700p(new InterfaceC1026c() { // from class: m2.G
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    X509Certificate x509Certificate;
                    switch (i4) {
                        case 0:
                            C1871o c1871o2 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate = (SslCertificate) obj2;
                            try {
                                c1871o2.getClass();
                                listM1428X = AbstractC0511a.m1037v(sslCertificate.getIssuedBy());
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate2 = (SslCertificate) obj3;
                            try {
                                c1871o3.getClass();
                                listM1428X2 = AbstractC0511a.m1037v(sslCertificate2.getIssuedTo());
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate3 = (SslCertificate) obj4;
                            try {
                                c1871o4.getClass();
                                Date validNotAfterDate = sslCertificate3.getValidNotAfterDate();
                                listM1428X3 = AbstractC0511a.m1037v(validNotAfterDate != null ? Long.valueOf(validNotAfterDate.getTime()) : null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1871o c1871o5 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate4 = (SslCertificate) obj5;
                            try {
                                c1871o5.getClass();
                                Date validNotBeforeDate = sslCertificate4.getValidNotBeforeDate();
                                listM1428X4 = AbstractC0511a.m1037v(validNotBeforeDate != null ? Long.valueOf(validNotBeforeDate.getTime()) : null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        default:
                            C1871o c1871o6 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate5 = (SslCertificate) obj6;
                            try {
                                c1871o6.f5234a.getClass();
                                if (Build.VERSION.SDK_INT >= 29) {
                                    x509Certificate = sslCertificate5.getX509Certificate();
                                } else {
                                    Log.d("SslCertificateProxyApi", "SslCertificate.getX509Certificate requires Build.VERSION_CODES.Q.");
                                    x509Certificate = null;
                                }
                                listM1428X5 = AbstractC0511a.m1037v(x509Certificate);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                    }
                }
            });
        } else {
            c0271c2.m700p(null);
        }
        C0271C c0271c3 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.getValidNotAfterMsSinceEpoch", c1854b, (C0214f) null);
        if (c1871o != null) {
            final int i5 = 2;
            c0271c3.m700p(new InterfaceC1026c() { // from class: m2.G
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    X509Certificate x509Certificate;
                    switch (i5) {
                        case 0:
                            C1871o c1871o2 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate = (SslCertificate) obj2;
                            try {
                                c1871o2.getClass();
                                listM1428X = AbstractC0511a.m1037v(sslCertificate.getIssuedBy());
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate2 = (SslCertificate) obj3;
                            try {
                                c1871o3.getClass();
                                listM1428X2 = AbstractC0511a.m1037v(sslCertificate2.getIssuedTo());
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate3 = (SslCertificate) obj4;
                            try {
                                c1871o4.getClass();
                                Date validNotAfterDate = sslCertificate3.getValidNotAfterDate();
                                listM1428X3 = AbstractC0511a.m1037v(validNotAfterDate != null ? Long.valueOf(validNotAfterDate.getTime()) : null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1871o c1871o5 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate4 = (SslCertificate) obj5;
                            try {
                                c1871o5.getClass();
                                Date validNotBeforeDate = sslCertificate4.getValidNotBeforeDate();
                                listM1428X4 = AbstractC0511a.m1037v(validNotBeforeDate != null ? Long.valueOf(validNotBeforeDate.getTime()) : null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        default:
                            C1871o c1871o6 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate5 = (SslCertificate) obj6;
                            try {
                                c1871o6.f5234a.getClass();
                                if (Build.VERSION.SDK_INT >= 29) {
                                    x509Certificate = sslCertificate5.getX509Certificate();
                                } else {
                                    Log.d("SslCertificateProxyApi", "SslCertificate.getX509Certificate requires Build.VERSION_CODES.Q.");
                                    x509Certificate = null;
                                }
                                listM1428X5 = AbstractC0511a.m1037v(x509Certificate);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                    }
                }
            });
        } else {
            c0271c3.m700p(null);
        }
        C0271C c0271c4 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.getValidNotBeforeMsSinceEpoch", c1854b, (C0214f) null);
        if (c1871o != null) {
            final int i6 = 3;
            c0271c4.m700p(new InterfaceC1026c() { // from class: m2.G
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    X509Certificate x509Certificate;
                    switch (i6) {
                        case 0:
                            C1871o c1871o2 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate = (SslCertificate) obj2;
                            try {
                                c1871o2.getClass();
                                listM1428X = AbstractC0511a.m1037v(sslCertificate.getIssuedBy());
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate2 = (SslCertificate) obj3;
                            try {
                                c1871o3.getClass();
                                listM1428X2 = AbstractC0511a.m1037v(sslCertificate2.getIssuedTo());
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate3 = (SslCertificate) obj4;
                            try {
                                c1871o4.getClass();
                                Date validNotAfterDate = sslCertificate3.getValidNotAfterDate();
                                listM1428X3 = AbstractC0511a.m1037v(validNotAfterDate != null ? Long.valueOf(validNotAfterDate.getTime()) : null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1871o c1871o5 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate4 = (SslCertificate) obj5;
                            try {
                                c1871o5.getClass();
                                Date validNotBeforeDate = sslCertificate4.getValidNotBeforeDate();
                                listM1428X4 = AbstractC0511a.m1037v(validNotBeforeDate != null ? Long.valueOf(validNotBeforeDate.getTime()) : null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        default:
                            C1871o c1871o6 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate5 = (SslCertificate) obj6;
                            try {
                                c1871o6.f5234a.getClass();
                                if (Build.VERSION.SDK_INT >= 29) {
                                    x509Certificate = sslCertificate5.getX509Certificate();
                                } else {
                                    Log.d("SslCertificateProxyApi", "SslCertificate.getX509Certificate requires Build.VERSION_CODES.Q.");
                                    x509Certificate = null;
                                }
                                listM1428X5 = AbstractC0511a.m1037v(x509Certificate);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                    }
                }
            });
        } else {
            c0271c4.m700p(null);
        }
        C0271C c0271c5 = new C0271C(interfaceC1030g, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.getX509Certificate", c1854b, (C0214f) null);
        if (c1871o == null) {
            c0271c5.m700p(null);
        } else {
            final int i7 = 4;
            c0271c5.m700p(new InterfaceC1026c() { // from class: m2.G
                @Override // p098b2.InterfaceC1026c
                /* JADX INFO: renamed from: b */
                public final void mo152b(Object obj, C2186g c2186g) {
                    List listM1428X;
                    List listM1428X2;
                    List listM1428X3;
                    List listM1428X4;
                    List listM1428X5;
                    X509Certificate x509Certificate;
                    switch (i7) {
                        case 0:
                            C1871o c1871o2 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate = (SslCertificate) obj2;
                            try {
                                c1871o2.getClass();
                                listM1428X = AbstractC0511a.m1037v(sslCertificate.getIssuedBy());
                            } catch (Throwable th) {
                                listM1428X = AbstractC0776a.m1428X(th);
                            }
                            c2186g.mo747f(listM1428X);
                            break;
                        case 1:
                            C1871o c1871o3 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate2 = (SslCertificate) obj3;
                            try {
                                c1871o3.getClass();
                                listM1428X2 = AbstractC0511a.m1037v(sslCertificate2.getIssuedTo());
                            } catch (Throwable th2) {
                                listM1428X2 = AbstractC0776a.m1428X(th2);
                            }
                            c2186g.mo747f(listM1428X2);
                            break;
                        case 2:
                            C1871o c1871o4 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate3 = (SslCertificate) obj4;
                            try {
                                c1871o4.getClass();
                                Date validNotAfterDate = sslCertificate3.getValidNotAfterDate();
                                listM1428X3 = AbstractC0511a.m1037v(validNotAfterDate != null ? Long.valueOf(validNotAfterDate.getTime()) : null);
                            } catch (Throwable th3) {
                                listM1428X3 = AbstractC0776a.m1428X(th3);
                            }
                            c2186g.mo747f(listM1428X3);
                            break;
                        case 3:
                            C1871o c1871o5 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate4 = (SslCertificate) obj5;
                            try {
                                c1871o5.getClass();
                                Date validNotBeforeDate = sslCertificate4.getValidNotBeforeDate();
                                listM1428X4 = AbstractC0511a.m1037v(validNotBeforeDate != null ? Long.valueOf(validNotBeforeDate.getTime()) : null);
                            } catch (Throwable th4) {
                                listM1428X4 = AbstractC0776a.m1428X(th4);
                            }
                            c2186g.mo747f(listM1428X4);
                            break;
                        default:
                            C1871o c1871o6 = c1871o;
                            AbstractC0011i.m24c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            AbstractC0011i.m24c(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate5 = (SslCertificate) obj6;
                            try {
                                c1871o6.f5234a.getClass();
                                if (Build.VERSION.SDK_INT >= 29) {
                                    x509Certificate = sslCertificate5.getX509Certificate();
                                } else {
                                    Log.d("SslCertificateProxyApi", "SslCertificate.getX509Certificate requires Build.VERSION_CODES.Q.");
                                    x509Certificate = null;
                                }
                                listM1428X5 = AbstractC0511a.m1037v(x509Certificate);
                            } catch (Throwable th5) {
                                listM1428X5 = AbstractC0776a.m1428X(th5);
                            }
                            c2186g.mo747f(listM1428X5);
                            break;
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: O */
    public static void m1419O(XmlResourceParser xmlResourceParser) throws XmlPullParserException, IOException {
        int i3 = 1;
        while (i3 > 0) {
            int next = xmlResourceParser.next();
            if (next == 2) {
                i3++;
            } else if (next == 3) {
                i3--;
            }
        }
    }

    /* JADX INFO: renamed from: P */
    public static void m1420P(Parcel parcel, int i3) {
        parcel.setDataPosition(parcel.dataPosition() + m1414H(parcel, i3));
    }

    /* JADX INFO: renamed from: Q */
    public static final Object m1421Q(C0572t c0572t, C0572t c0572t2, InterfaceC2203p interfaceC2203p) throws Throwable {
        Object c0365n;
        Object objM823L;
        try {
            AbstractC0022t.m35a(2, interfaceC2203p);
            c0365n = interfaceC2203p.mo664i(c0572t2, c0572t);
        } catch (Throwable th) {
            c0365n = new C0365n(th, false);
        }
        EnumC2064a enumC2064a = EnumC2064a.f5641f;
        if (c0365n == enumC2064a || (objM823L = c0572t.m823L(c0365n)) == AbstractC0374w.f771d) {
            return enumC2064a;
        }
        if (objM823L instanceof C0365n) {
            throw ((C0365n) objM823L).f756a;
        }
        return AbstractC0374w.m880l(objM823L);
    }

    /* JADX INFO: renamed from: R */
    public static final void m1422R(Object obj) throws Throwable {
        if (obj instanceof C1945d) {
            throw ((C1945d) obj).f5405f;
        }
    }

    /* JADX INFO: renamed from: S */
    public static boolean m1423S(View view, InterfaceC1890c interfaceC1890c) {
        if (view == null) {
            return false;
        }
        if (interfaceC1890c.mo3749a(view)) {
            return true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                if (m1423S(viewGroup.getChildAt(i3), interfaceC1890c)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: T */
    public static String m1424T(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }

    /* JADX INFO: renamed from: U */
    public static int m1425U(Parcel parcel) {
        int i3 = parcel.readInt();
        int iM1414H = m1414H(parcel, i3);
        char c3 = (char) i3;
        int iDataPosition = parcel.dataPosition();
        if (c3 != 20293) {
            throw new C0248b("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(i3))), parcel);
        }
        int i4 = iM1414H + iDataPosition;
        if (i4 < iDataPosition || i4 > parcel.dataSize()) {
            throw new C0248b(AbstractC0010h.m16k("Size read is invalid start=", iDataPosition, " end=", i4), parcel);
        }
        return i4;
    }

    /* JADX INFO: renamed from: V */
    public static Object m1426V(Object obj) {
        if (obj == null) {
            return JSONObject.NULL;
        }
        if ((obj instanceof JSONArray) || (obj instanceof JSONObject) || obj.equals(JSONObject.NULL)) {
            return obj;
        }
        if (obj instanceof Collection) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                jSONArray.put(m1426V(it.next()));
            }
            return jSONArray;
        }
        if (obj.getClass().isArray()) {
            JSONArray jSONArray2 = new JSONArray();
            int length = Array.getLength(obj);
            for (int i3 = 0; i3 < length; i3++) {
                jSONArray2.put(m1426V(Array.get(obj, i3)));
            }
            return jSONArray2;
        }
        if (obj instanceof Map) {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                jSONObject.put((String) entry.getKey(), m1426V(entry.getValue()));
            }
            return jSONObject;
        }
        if (!(obj instanceof Boolean) && !(obj instanceof Byte) && !(obj instanceof Character) && !(obj instanceof Double) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Long) && !(obj instanceof Short) && !(obj instanceof String)) {
            if (obj.getClass().getPackage().getName().startsWith("java.")) {
                return obj.toString();
            }
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: W */
    public static ArrayList m1427W(Throwable th) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(th.toString());
        arrayList.add(th.getClass().getSimpleName());
        arrayList.add("Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        return arrayList;
    }

    /* JADX INFO: renamed from: X */
    public static List m1428X(Throwable th) {
        if (th instanceof C1852a) {
            C1852a c1852a = (C1852a) th;
            return AbstractC1989e.m3823N(c1852a.f5182f, ((C1852a) th).f5183g, c1852a.f5184h);
        }
        return AbstractC1989e.m3823N(th.getClass().getSimpleName(), th.toString(), "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
    }

    /* JADX INFO: renamed from: Y */
    public static ArrayList m1429Y(Throwable th) {
        ArrayList arrayList = new ArrayList(3);
        if (th instanceof C1769b) {
            C1769b c1769b = (C1769b) th;
            arrayList.add(c1769b.f4891f);
            arrayList.add(c1769b.getMessage());
            arrayList.add(null);
        } else {
            arrayList.add(th.toString());
            arrayList.add(th.getClass().getSimpleName());
            arrayList.add("Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: Z */
    public static final void m1430Z(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i3) {
        if (i3 < 0 || byteBuffer2.remaining() < i3 || byteBuffer3.remaining() < i3 || byteBuffer.remaining() < i3) {
            throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
        }
        for (int i4 = 0; i4 < i3; i4++) {
            byteBuffer.put((byte) (byteBuffer2.get() ^ byteBuffer3.get()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0082 -> B:25:0x0065). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0085 -> B:25:0x0065). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m1431a(java.util.List r6, p035J.C0416k r7, p164t2.AbstractC2081b r8) throws java.lang.Throwable {
        /*
            boolean r0 = r8 instanceof p035J.C0410e
            if (r0 == 0) goto L13
            r0 = r8
            J.e r0 = (p035J.C0410e) r0
            int r1 = r0.f895l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f895l = r1
            goto L18
        L13:
            J.e r0 = new J.e
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f894k
            s2.a r1 = p160s2.EnumC2064a.f5641f
            int r2 = r0.f895l
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L42
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            java.util.Iterator r6 = r0.f893j
            java.io.Serializable r7 = r0.f892i
            A2.q r7 = (p003A2.C0019q) r7
            m1422R(r8)     // Catch: java.lang.Throwable -> L30
            goto L65
        L30:
            r8 = move-exception
            goto L7e
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            java.io.Serializable r6 = r0.f892i
            java.util.List r6 = (java.util.List) r6
            m1422R(r8)
            goto L5c
        L42:
            m1422R(r8)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            J.g r2 = new J.g
            r5 = 0
            r2.<init>(r6, r8, r5)
            r0.f892i = r8
            r0.f895l = r4
            java.lang.Object r6 = r7.m900a(r2, r0)
            if (r6 != r1) goto L5b
            goto L93
        L5b:
            r6 = r8
        L5c:
            A2.q r7 = new A2.q
            r7.<init>()
            java.util.Iterator r6 = r6.iterator()
        L65:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L8b
            java.lang.Object r8 = r6.next()
            z2.l r8 = (p184z2.InterfaceC2199l) r8
            r0.f892i = r7     // Catch: java.lang.Throwable -> L30
            r0.f893j = r6     // Catch: java.lang.Throwable -> L30
            r0.f895l = r3     // Catch: java.lang.Throwable -> L30
            java.lang.Object r8 = r8.mo32j(r0)     // Catch: java.lang.Throwable -> L30
            if (r8 != r1) goto L65
            goto L93
        L7e:
            java.lang.Object r2 = r7.f22f
            if (r2 != 0) goto L85
            r7.f22f = r8
            goto L65
        L85:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            p046M0.AbstractC0511a.m1023a(r2, r8)
            goto L65
        L8b:
            java.lang.Object r6 = r7.f22f
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            if (r6 != 0) goto L94
            p2.h r1 = p150p2.C1949h.f5410a
        L93:
            return r1
        L94:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p074T2.AbstractC0776a.m1431a(java.util.List, J.k, t2.b):java.lang.Object");
    }

    /* JADX INFO: renamed from: a0 */
    public static final byte[] m1432a0(int i3, int i4, int i5, byte[] bArr, byte[] bArr2) {
        if (i5 < 0 || bArr.length - i5 < i3 || bArr2.length - i5 < i4) {
            throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
        }
        byte[] bArr3 = new byte[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            bArr3[i6] = (byte) (bArr[i6 + i3] ^ bArr2[i6 + i4]);
        }
        return bArr3;
    }

    /* JADX INFO: renamed from: b */
    public static final List m1433b(Throwable th) {
        return AbstractC1989e.m3823N(th.getClass().getSimpleName(), th.toString(), "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
    }

    /* JADX INFO: renamed from: b0 */
    public static final byte[] m1434b0(byte[] bArr, byte[] bArr2) {
        if (bArr.length == bArr2.length) {
            return m1432a0(0, 0, bArr.length, bArr, bArr2);
        }
        throw new IllegalArgumentException("The lengths of x and y should match.");
    }

    /* JADX INFO: renamed from: c */
    public static final C0695p m1435c(InterfaceC0699t interfaceC0699t) {
        AbstractC0011i.m26e(interfaceC0699t, "<this>");
        return new C0695p(interfaceC0699t);
    }

    /* JADX INFO: renamed from: c0 */
    public static void m1436c0(Parcel parcel, int i3, int i4) {
        int iM1414H = m1414H(parcel, i3);
        if (iM1414H == i4) {
            return;
        }
        String hexString = Integer.toHexString(iM1414H);
        StringBuilder sb = new StringBuilder("Expected size ");
        sb.append(i4);
        sb.append(" got ");
        sb.append(iM1414H);
        sb.append(" (0x");
        throw new C0248b(AbstractC1664d0.m3553c(sb, hexString, ")"), parcel);
    }

    /* JADX INFO: renamed from: d */
    public static void m1437d(Context context, InterfaceC1889b interfaceC1889b) throws Exception {
        Rect rect;
        C0044W c0044wMo55b;
        Activity activityM1453t = m1453t(context);
        if (activityM1453t != null) {
            InterfaceC1374l.f3619a.getClass();
            int i3 = C1375m.f3620b;
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 30) {
                rect = ((WindowManager) activityM1453t.getSystemService(WindowManager.class)).getMaximumWindowMetrics().getBounds();
                AbstractC0011i.m25d(rect, "wm.maximumWindowMetrics.bounds");
            } else {
                Object systemService = activityM1453t.getSystemService("window");
                AbstractC0011i.m24c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                AbstractC0011i.m25d(defaultDisplay, "display");
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                rect = new Rect(0, 0, point.x, point.y);
            }
            if (i4 < 30) {
                c0044wMo55b = (i4 >= 30 ? new C0034L() : i4 >= 29 ? new C0033K() : new C0031I()).mo55b();
                AbstractC0011i.m25d(c0044wMo55b, "{\n            WindowInse…ilder().build()\n        }");
            } else {
                if (i4 < 30) {
                    throw new Exception("Incompatible SDK version");
                }
                c0044wMo55b = C1705a.f4720a.m3618a(activityM1453t);
            }
            int i5 = rect.left;
            int i6 = rect.top;
            int i7 = rect.right;
            int i8 = rect.bottom;
            if (i5 > i7) {
                throw new IllegalArgumentException(AbstractC0010h.m16k("Left must be less than or equal to right, left: ", i5, ", right: ", i7).toString());
            }
            if (i6 > i8) {
                throw new IllegalArgumentException(AbstractC0010h.m16k("top must be less than or equal to bottom, top: ", i6, ", bottom: ", i8).toString());
            }
            AbstractC0011i.m26e(c0044wMo55b, "_windowInsetsCompat");
            ((C0704c) interfaceC1889b).f1691a.updateDisplayMetrics(0, new Rect(i5, i6, i7, i8).width(), new Rect(i5, i6, i7, i8).height(), context.getResources().getDisplayMetrics().density);
        }
    }

    /* JADX INFO: renamed from: e */
    public static Object m1438e(Class cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(AbstractC0776a.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    /* JADX INFO: renamed from: f */
    public static final void m1439f(Closeable closeable, Throwable th) throws IOException {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                AbstractC0511a.m1023a(th, th2);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m1440g(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static byte[] m1441h(byte[]... bArr) throws GeneralSecurityException {
        int length = 0;
        for (byte[] bArr2 : bArr) {
            if (length > Integer.MAX_VALUE - bArr2.length) {
                throw new GeneralSecurityException("exceeded size limit");
            }
            length += bArr2.length;
        }
        byte[] bArr3 = new byte[length];
        int length2 = 0;
        for (byte[] bArr4 : bArr) {
            System.arraycopy(bArr4, 0, bArr3, length2, bArr4.length);
            length2 += bArr4.length;
        }
        return bArr3;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m1442i(File file, Resources resources, int i3) throws Throwable {
        InputStream inputStreamOpenRawResource;
        try {
            inputStreamOpenRawResource = resources.openRawResource(i3);
            try {
                boolean zM1443j = m1443j(file, inputStreamOpenRawResource);
                m1440g(inputStreamOpenRawResource);
                return zM1443j;
            } catch (Throwable th) {
                th = th;
                m1440g(inputStreamOpenRawResource);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStreamOpenRawResource = null;
        }
    }

    /* JADX INFO: renamed from: j */
    public static boolean m1443j(File file, InputStream inputStream) throws Throwable {
        FileOutputStream fileOutputStream;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file, false);
            } catch (IOException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i3 = inputStream.read(bArr);
                if (i3 == -1) {
                    m1440g(fileOutputStream);
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return true;
                }
                fileOutputStream.write(bArr, 0, i3);
            }
        } catch (IOException e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
            m1440g(fileOutputStream2);
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
            return false;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            m1440g(fileOutputStream2);
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
            throw th;
        }
    }

    /* JADX INFO: renamed from: k */
    public static Bundle m1444k(Parcel parcel, int i3) {
        int iM1414H = m1414H(parcel, i3);
        int iDataPosition = parcel.dataPosition();
        if (iM1414H == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iM1414H);
        return bundle;
    }

    /* JADX INFO: renamed from: l */
    public static final C1945d m1445l(Throwable th) {
        AbstractC0011i.m26e(th, "exception");
        return new C1945d(th);
    }

    /* JADX INFO: renamed from: m */
    public static Parcelable m1446m(Parcel parcel, int i3, Parcelable.Creator creator) {
        int iM1414H = m1414H(parcel, i3);
        int iDataPosition = parcel.dataPosition();
        if (iM1414H == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iM1414H);
        return parcelable;
    }

    /* JADX INFO: renamed from: n */
    public static String m1447n(Parcel parcel, int i3) {
        int iM1414H = m1414H(parcel, i3);
        int iDataPosition = parcel.dataPosition();
        if (iM1414H == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iM1414H);
        return string;
    }

    /* JADX INFO: renamed from: o */
    public static Object[] m1448o(Parcel parcel, int i3, Parcelable.Creator creator) {
        int iM1414H = m1414H(parcel, i3);
        int iDataPosition = parcel.dataPosition();
        if (iM1414H == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iM1414H);
        return objArrCreateTypedArray;
    }

    /* JADX INFO: renamed from: p */
    public static byte[] m1449p(byte[] bArr) {
        if (bArr.length != 16) {
            throw new IllegalArgumentException("value must be a block.");
        }
        byte[] bArr2 = new byte[16];
        for (int i3 = 0; i3 < 16; i3++) {
            byte b3 = (byte) ((bArr[i3] << 1) & 254);
            bArr2[i3] = b3;
            if (i3 < 15) {
                bArr2[i3] = (byte) (((byte) ((bArr[i3 + 1] >> 7) & 1)) | b3);
            }
        }
        bArr2[15] = (byte) (((byte) ((bArr[0] >> 7) & 135)) ^ bArr2[15]);
        return bArr2;
    }

    /* JADX INFO: renamed from: q */
    public static void m1450q(ArrayList arrayList) {
        HashMap map = new HashMap(arrayList.size());
        Iterator it = arrayList.iterator();
        while (true) {
            int i3 = 0;
            if (!it.hasNext()) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    for (C1930f c1930f : (Set) it2.next()) {
                        for (C1932h c1932h : c1930f.f5377a.f5363c) {
                            if (c1932h.f5384c == 0) {
                                Set<C1930f> set = (Set) map.get(new C1931g(c1932h.f5382a, c1932h.f5383b == 2));
                                if (set != null) {
                                    for (C1930f c1930f2 : set) {
                                        c1930f.f5378b.add(c1930f2);
                                        c1930f2.f5379c.add(c1930f);
                                    }
                                }
                            }
                        }
                    }
                }
                HashSet<C1930f> hashSet = new HashSet();
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                HashSet hashSet2 = new HashSet();
                for (C1930f c1930f3 : hashSet) {
                    if (c1930f3.f5379c.isEmpty()) {
                        hashSet2.add(c1930f3);
                    }
                }
                while (!hashSet2.isEmpty()) {
                    C1930f c1930f4 = (C1930f) hashSet2.iterator().next();
                    hashSet2.remove(c1930f4);
                    i3++;
                    for (C1930f c1930f5 : c1930f4.f5378b) {
                        c1930f5.f5379c.remove(c1930f4);
                        if (c1930f5.f5379c.isEmpty()) {
                            hashSet2.add(c1930f5);
                        }
                    }
                }
                if (i3 == arrayList.size()) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                for (C1930f c1930f6 : hashSet) {
                    if (!c1930f6.f5379c.isEmpty() && !c1930f6.f5378b.isEmpty()) {
                        arrayList2.add(c1930f6.f5377a);
                    }
                }
                throw new C1933i("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
            }
            C1925a c1925a = (C1925a) it.next();
            C1930f c1930f7 = new C1930f(c1925a);
            for (C1940p c1940p : c1925a.f5362b) {
                boolean z3 = c1925a.f5365e == 0;
                C1931g c1931g = new C1931g(c1940p, !z3);
                if (!map.containsKey(c1931g)) {
                    map.put(c1931g, new HashSet());
                }
                Set set2 = (Set) map.get(c1931g);
                if (!set2.isEmpty() && z3) {
                    throw new IllegalArgumentException("Multiple components provide " + c1940p + ".");
                }
                set2.add(c1930f7);
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m1451r(Parcel parcel, int i3) {
        if (parcel.dataPosition() != i3) {
            throw new C0248b(AbstractC0010h.m15j("Overread allowed size end=", i3), parcel);
        }
    }

    /* JADX INFO: renamed from: s */
    public static String m1452s(AbstractC1275i abstractC1275i) {
        StringBuilder sb = new StringBuilder(abstractC1275i.size());
        for (int i3 = 0; i3 < abstractC1275i.size(); i3++) {
            byte bMo2801g = abstractC1275i.mo2801g(i3);
            if (bMo2801g == 34) {
                sb.append("\\\"");
            } else if (bMo2801g == 39) {
                sb.append("\\'");
            } else if (bMo2801g != 92) {
                switch (bMo2801g) {
                    case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                        sb.append("\\a");
                        break;
                    case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bMo2801g < 32 || bMo2801g > 126) {
                            sb.append('\\');
                            sb.append((char) (((bMo2801g >>> 6) & 3) + 48));
                            sb.append((char) (((bMo2801g >>> 3) & 7) + 48));
                            sb.append((char) ((bMo2801g & 7) + 48));
                        } else {
                            sb.append((char) bMo2801g);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: t */
    public static Activity m1453t(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return m1453t(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    public static float m1454u(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return AbstractC0196d.m581b(edgeEffect);
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: v */
    public static C0270B m1455v(Map map) {
        Object obj = map.get("message");
        Objects.requireNonNull(obj);
        Map map2 = (Map) obj;
        Object obj2 = map2.get("to");
        Objects.requireNonNull(obj2);
        String str = (String) obj2;
        Bundle bundle = new Bundle();
        C1892b c1892b = new C1892b();
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException(AbstractC0010h.m17l("Invalid to: ", str));
        }
        bundle.putString("google.to", str);
        String str2 = (String) map2.get("collapseKey");
        String str3 = (String) map2.get("messageId");
        String str4 = (String) map2.get("messageType");
        Integer num = (Integer) map2.get("ttl");
        Map map3 = (Map) map2.get("data");
        if (str2 != null) {
            bundle.putString("collapse_key", str2);
        }
        if (str4 != null) {
            bundle.putString("message_type", str4);
        }
        if (str3 != null) {
            bundle.putString("google.message_id", str3);
        }
        if (num != null) {
            bundle.putString("google.ttl", String.valueOf(num.intValue()));
        }
        if (map3 != null) {
            c1892b.clear();
            c1892b.putAll(map3);
        }
        Bundle bundle2 = new Bundle();
        for (Map.Entry entry : (C1898h) c1892b.entrySet()) {
            bundle2.putString((String) entry.getKey(), (String) entry.getValue());
        }
        bundle2.putAll(bundle);
        bundle.remove("from");
        return new C0270B(bundle2);
    }

    /* JADX INFO: renamed from: w */
    public static File m1456w(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i3 = 0; i3 < 100; i3++) {
            File file = new File(cacheDir, str + i3);
            if (file.createNewFile()) {
                return file;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: x */
    public static void m1457x(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw ((RuntimeException) cause);
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    /* JADX INFO: renamed from: y */
    public static boolean m1458y() {
        if (Build.VERSION.SDK_INT >= 29) {
            return AbstractC0816a.m1513c();
        }
        try {
            if (f1927b == null) {
                f1926a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f1927b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f1927b.invoke(null, Long.valueOf(f1926a))).booleanValue();
        } catch (Exception e) {
            m1457x("isTagEnabled", e);
            return false;
        }
    }

    /* JADX INFO: renamed from: z */
    public static boolean m1459z(String str) {
        C1009b c1009b = AbstractC1017j.f2891a;
        Set<InterfaceC1011d> setUnmodifiableSet = Collections.unmodifiableSet(AbstractC1010c.f2884c);
        HashSet hashSet = new HashSet();
        for (InterfaceC1011d interfaceC1011d : setUnmodifiableSet) {
            if (((AbstractC1010c) interfaceC1011d).f2885a.equals(str)) {
                hashSet.add(interfaceC1011d);
            }
        }
        if (hashSet.isEmpty()) {
            throw new RuntimeException("Unknown feature ".concat(str));
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            AbstractC1010c abstractC1010c = (AbstractC1010c) ((InterfaceC1011d) it.next());
            if (abstractC1010c.mo2197a() || abstractC1010c.mo2198b()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: K */
    public abstract void mo143K(boolean z3);

    /* JADX INFO: renamed from: J */
    public void mo144J(boolean z3) {
    }
}
