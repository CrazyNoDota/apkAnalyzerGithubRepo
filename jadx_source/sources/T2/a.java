package T2;

import A2.h;
import A2.i;
import B.I;
import B.K;
import B.L;
import B.W;
import G.c;
import G.d;
import G0.f;
import H0.b;
import I1.A;
import I1.B;
import I1.C;
import I1.E;
import I2.AbstractC0066w;
import I2.C0058n;
import M.k;
import N2.t;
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
import b0.j;
import b2.g;
import b2.l;
import com.google.crypto.tink.shaded.protobuf.AbstractC0280i;
import g0.C0332m;
import g0.InterfaceC0331l;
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
import k.d0;
import k0.C0481a;
import l2.C0524b;
import m2.C0574a;
import m2.C0575b;
import m2.C0584k;
import m2.C0588o;
import n2.InterfaceC0606b;
import n2.InterfaceC0607c;
import o.C0609b;
import o.C0615h;
import o.C0618k;
import org.json.JSONArray;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParserException;
import p1.C0630a;
import p2.C0634d;
import q.AbstractC0639a;
import q2.AbstractC0646e;
import s2.EnumC0678a;
import t.AbstractC0679a;
import t.C0681c;
import t.C0682d;
import t.C0683e;
import t.InterfaceC0680b;
import z2.p;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f1840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f1841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f1842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Method f1843d;

    public static boolean A(byte b3) {
        return b3 > -65;
    }

    public static MappedByteBuffer B(Context context, Uri uri) {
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

    public static float C(EdgeEffect edgeEffect, float f2, float f3) {
        if (Build.VERSION.SDK_INT >= 31) {
            return d.c(edgeEffect, f2, f3);
        }
        c.a(edgeEffect, f2, f3);
        return f2;
    }

    public static InterfaceC0680b D(XmlResourceParser xmlResourceParser, Resources resources) throws XmlPullParserException, IOException {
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
            TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), AbstractC0639a.f5171a);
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
                    O(xmlResourceParser);
                }
                return new C0683e(new E(string, string2, string3, F(resources, resourceId)), integer, integer2, string4);
            }
            ArrayList arrayList = new ArrayList();
            while (xmlResourceParser.next() != 3) {
                if (xmlResourceParser.getEventType() == 2) {
                    if (xmlResourceParser.getName().equals("font")) {
                        TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), AbstractC0639a.f5172b);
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
                            O(xmlResourceParser);
                        }
                        arrayList.add(new C0682d(i3, i5, resourceId2, string6, string5, z3));
                    } else {
                        O(xmlResourceParser);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                return new C0681c((C0682d[]) arrayList.toArray(new C0682d[0]));
            }
        } else {
            O(xmlResourceParser);
        }
        return null;
    }

    public static boolean E(Parcel parcel, int i3) {
        c0(parcel, i3, 4);
        return parcel.readInt() != 0;
    }

    public static List F(Resources resources, int i3) {
        if (i3 == 0) {
            return Collections.emptyList();
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i3);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (AbstractC0679a.a(typedArrayObtainTypedArray, 0) == 1) {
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

    public static int G(Parcel parcel, int i3) {
        c0(parcel, i3, 4);
        return parcel.readInt();
    }

    public static int H(Parcel parcel, int i3) {
        return (i3 & (-65536)) != -65536 ? (char) (i3 >> 16) : parcel.readInt();
    }

    public static HashMap I(B b3) {
        int iIntValue;
        long jLongValue;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (b3.f508a.getString("collapse_key") != null) {
            map.put("collapseKey", b3.f508a.getString("collapse_key"));
        }
        if (b3.f508a.getString("from") != null) {
            map.put("from", b3.f508a.getString("from"));
        }
        if (b3.f508a.getString("google.to") != null) {
            map.put("to", b3.f508a.getString("google.to"));
        }
        if (b3.b() != null) {
            map.put("messageId", b3.b());
        }
        if (b3.f508a.getString("message_type") != null) {
            map.put("messageType", b3.f508a.getString("message_type"));
        }
        if (((C0618k) b3.a()).f5072h > 0) {
            for (Map.Entry entry : ((C0609b) b3.a()).entrySet()) {
                map2.put((String) entry.getKey(), entry.getValue());
            }
        }
        map.put("data", map2);
        Bundle bundle = b3.f508a;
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
        if (b3.c() != null) {
            A aC = b3.c();
            HashMap map3 = new HashMap();
            HashMap map4 = new HashMap();
            String str = aC.f491a;
            if (str != null) {
                map3.put("title", str);
            }
            String str2 = aC.f492b;
            if (str2 != null) {
                map3.put("titleLocKey", str2);
            }
            String[] strArr = aC.f493c;
            if (strArr != null) {
                map3.put("titleLocArgs", Arrays.asList(strArr));
            }
            String str3 = aC.f494d;
            if (str3 != null) {
                map3.put("body", str3);
            }
            String str4 = aC.e;
            if (str4 != null) {
                map3.put("bodyLocKey", str4);
            }
            String[] strArr2 = aC.f495f;
            if (strArr2 != null) {
                map3.put("bodyLocArgs", Arrays.asList(strArr2));
            }
            String str5 = aC.f502m;
            if (str5 != null) {
                map4.put("channelId", str5);
            }
            String str6 = aC.f501l;
            if (str6 != null) {
                map4.put("clickAction", str6);
            }
            String str7 = aC.f500k;
            if (str7 != null) {
                map4.put("color", str7);
            }
            String str8 = aC.f496g;
            if (str8 != null) {
                map4.put("smallIcon", str8);
            }
            String str9 = aC.f497h;
            if ((str9 != null ? Uri.parse(str9) : null) != null) {
                map4.put("imageUrl", (str9 != null ? Uri.parse(str9) : null).toString());
            }
            Uri uri = aC.f503n;
            if (uri != null) {
                map4.put("link", uri.toString());
            }
            Integer num = aC.f507r;
            if (num != null) {
                map4.put("count", num);
            }
            Integer num2 = aC.f505p;
            if (num2 != null) {
                map4.put("priority", num2);
            }
            String str10 = aC.f498i;
            if (str10 != null) {
                map4.put("sound", str10);
            }
            String str11 = aC.f504o;
            if (str11 != null) {
                map4.put("ticker", str11);
            }
            Integer num3 = aC.f506q;
            if (num3 != null) {
                map4.put("visibility", num3);
            }
            String str12 = aC.f499j;
            if (str12 != null) {
                map4.put("tag", str12);
            }
            map3.put("android", map4);
            map.put("notification", map3);
        }
        return map;
    }

    public static void L(g gVar, final C0584k c0584k) {
        E e;
        i.e(gVar, "binaryMessenger");
        l c0575b = (c0584k == null || (e = c0584k.f4989a) == null) ? new C0575b() : e.d();
        C c3 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.pigeon_defaultConstructor", c0575b, (f) null);
        if (c0584k != null) {
            final int i3 = 0;
            c3.p(new b2.c() { // from class: m2.K
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    switch (i3) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k2.f4989a.f520h).a(((Long) obj2).longValue(), new V(c0584k2));
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            V v3 = (V) obj3;
                            Object obj4 = list.get(1);
                            A2.i.c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c0584k3.getClass();
                                v3.f4928c = zBooleanValue;
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            V v4 = (V) obj5;
                            Object obj6 = list2.get(1);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0584k4.getClass();
                                v4.f4929d = zBooleanValue2;
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj7 = list3.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            V v5 = (V) obj7;
                            Object obj8 = list3.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0584k5.getClass();
                                v5.e = zBooleanValue3;
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0584k c0584k6 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj9 = list4.get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            V v6 = (V) obj9;
                            Object obj10 = list4.get(1);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0584k6.getClass();
                                v6.f4930f = zBooleanValue4;
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        default:
                            C0584k c0584k7 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj11 = list5.get(0);
                            A2.i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            V v7 = (V) obj11;
                            Object obj12 = list5.get(1);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0584k7.getClass();
                                v7.f4931g = zBooleanValue5;
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                    }
                }
            });
        } else {
            c3.p(null);
        }
        C c4 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.setSynchronousReturnValueForOnShowFileChooser", c0575b, (f) null);
        if (c0584k != null) {
            final int i4 = 1;
            c4.p(new b2.c() { // from class: m2.K
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    switch (i4) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k2.f4989a.f520h).a(((Long) obj2).longValue(), new V(c0584k2));
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            V v3 = (V) obj3;
                            Object obj4 = list.get(1);
                            A2.i.c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c0584k3.getClass();
                                v3.f4928c = zBooleanValue;
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            V v4 = (V) obj5;
                            Object obj6 = list2.get(1);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0584k4.getClass();
                                v4.f4929d = zBooleanValue2;
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj7 = list3.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            V v5 = (V) obj7;
                            Object obj8 = list3.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0584k5.getClass();
                                v5.e = zBooleanValue3;
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0584k c0584k6 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj9 = list4.get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            V v6 = (V) obj9;
                            Object obj10 = list4.get(1);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0584k6.getClass();
                                v6.f4930f = zBooleanValue4;
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        default:
                            C0584k c0584k7 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj11 = list5.get(0);
                            A2.i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            V v7 = (V) obj11;
                            Object obj12 = list5.get(1);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0584k7.getClass();
                                v7.f4931g = zBooleanValue5;
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                    }
                }
            });
        } else {
            c4.p(null);
        }
        C c5 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.setSynchronousReturnValueForOnConsoleMessage", c0575b, (f) null);
        if (c0584k != null) {
            final int i5 = 2;
            c5.p(new b2.c() { // from class: m2.K
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    switch (i5) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k2.f4989a.f520h).a(((Long) obj2).longValue(), new V(c0584k2));
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            V v3 = (V) obj3;
                            Object obj4 = list.get(1);
                            A2.i.c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c0584k3.getClass();
                                v3.f4928c = zBooleanValue;
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            V v4 = (V) obj5;
                            Object obj6 = list2.get(1);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0584k4.getClass();
                                v4.f4929d = zBooleanValue2;
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj7 = list3.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            V v5 = (V) obj7;
                            Object obj8 = list3.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0584k5.getClass();
                                v5.e = zBooleanValue3;
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0584k c0584k6 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj9 = list4.get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            V v6 = (V) obj9;
                            Object obj10 = list4.get(1);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0584k6.getClass();
                                v6.f4930f = zBooleanValue4;
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        default:
                            C0584k c0584k7 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj11 = list5.get(0);
                            A2.i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            V v7 = (V) obj11;
                            Object obj12 = list5.get(1);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0584k7.getClass();
                                v7.f4931g = zBooleanValue5;
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                    }
                }
            });
        } else {
            c5.p(null);
        }
        C c6 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.setSynchronousReturnValueForOnJsAlert", c0575b, (f) null);
        if (c0584k != null) {
            final int i6 = 3;
            c6.p(new b2.c() { // from class: m2.K
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    switch (i6) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k2.f4989a.f520h).a(((Long) obj2).longValue(), new V(c0584k2));
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            V v3 = (V) obj3;
                            Object obj4 = list.get(1);
                            A2.i.c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c0584k3.getClass();
                                v3.f4928c = zBooleanValue;
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            V v4 = (V) obj5;
                            Object obj6 = list2.get(1);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0584k4.getClass();
                                v4.f4929d = zBooleanValue2;
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj7 = list3.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            V v5 = (V) obj7;
                            Object obj8 = list3.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0584k5.getClass();
                                v5.e = zBooleanValue3;
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0584k c0584k6 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj9 = list4.get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            V v6 = (V) obj9;
                            Object obj10 = list4.get(1);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0584k6.getClass();
                                v6.f4930f = zBooleanValue4;
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        default:
                            C0584k c0584k7 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj11 = list5.get(0);
                            A2.i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            V v7 = (V) obj11;
                            Object obj12 = list5.get(1);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0584k7.getClass();
                                v7.f4931g = zBooleanValue5;
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                    }
                }
            });
        } else {
            c6.p(null);
        }
        C c7 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.setSynchronousReturnValueForOnJsConfirm", c0575b, (f) null);
        if (c0584k != null) {
            final int i7 = 4;
            c7.p(new b2.c() { // from class: m2.K
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    switch (i7) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k2.f4989a.f520h).a(((Long) obj2).longValue(), new V(c0584k2));
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            V v3 = (V) obj3;
                            Object obj4 = list.get(1);
                            A2.i.c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c0584k3.getClass();
                                v3.f4928c = zBooleanValue;
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            V v4 = (V) obj5;
                            Object obj6 = list2.get(1);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0584k4.getClass();
                                v4.f4929d = zBooleanValue2;
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj7 = list3.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            V v5 = (V) obj7;
                            Object obj8 = list3.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0584k5.getClass();
                                v5.e = zBooleanValue3;
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0584k c0584k6 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj9 = list4.get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            V v6 = (V) obj9;
                            Object obj10 = list4.get(1);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0584k6.getClass();
                                v6.f4930f = zBooleanValue4;
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        default:
                            C0584k c0584k7 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj11 = list5.get(0);
                            A2.i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            V v7 = (V) obj11;
                            Object obj12 = list5.get(1);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0584k7.getClass();
                                v7.f4931g = zBooleanValue5;
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                    }
                }
            });
        } else {
            c7.p(null);
        }
        C c8 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.setSynchronousReturnValueForOnJsPrompt", c0575b, (f) null);
        if (c0584k == null) {
            c8.p(null);
        } else {
            final int i8 = 5;
            c8.p(new b2.c() { // from class: m2.K
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    List listX6;
                    switch (i8) {
                        case 0:
                            C0584k c0584k2 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0584k2.f4989a.f520h).a(((Long) obj2).longValue(), new V(c0584k2));
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0584k c0584k3 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            V v3 = (V) obj3;
                            Object obj4 = list.get(1);
                            A2.i.c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c0584k3.getClass();
                                v3.f4928c = zBooleanValue;
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0584k c0584k4 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            V v4 = (V) obj5;
                            Object obj6 = list2.get(1);
                            A2.i.c(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c0584k4.getClass();
                                v4.f4929d = zBooleanValue2;
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0584k c0584k5 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj;
                            Object obj7 = list3.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            V v5 = (V) obj7;
                            Object obj8 = list3.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue3 = ((Boolean) obj8).booleanValue();
                            try {
                                c0584k5.getClass();
                                v5.e = zBooleanValue3;
                                listX4 = M0.a.v(null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        case 4:
                            C0584k c0584k6 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj9 = list4.get(0);
                            A2.i.c(obj9, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            V v6 = (V) obj9;
                            Object obj10 = list4.get(1);
                            A2.i.c(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue4 = ((Boolean) obj10).booleanValue();
                            try {
                                c0584k6.getClass();
                                v6.f4930f = zBooleanValue4;
                                listX5 = M0.a.v(null);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                        default:
                            C0584k c0584k7 = c0584k;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj11 = list5.get(0);
                            A2.i.c(obj11, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            V v7 = (V) obj11;
                            Object obj12 = list5.get(1);
                            A2.i.c(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue5 = ((Boolean) obj12).booleanValue();
                            try {
                                c0584k7.getClass();
                                v7.f4931g = zBooleanValue5;
                                listX6 = M0.a.v(null);
                            } catch (Throwable th6) {
                                listX6 = T2.a.X(th6);
                            }
                            gVar2.f(listX6);
                            break;
                    }
                }
            });
        }
    }

    public static void M(g gVar, final C0588o c0588o) {
        E e;
        i.e(gVar, "binaryMessenger");
        l c0575b = (c0588o == null || (e = c0588o.f5001a) == null) ? new C0575b() : e.d();
        C c3 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.CookieManager.instance", c0575b, (f) null);
        if (c0588o != null) {
            final int i3 = 0;
            c3.p(new b2.c() { // from class: m2.A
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
                            try {
                                ((C0577d) c0588o2.f5001a.f520h).a(((Long) obj2).longValue(), CookieManager.getInstance());
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager = (CookieManager) obj3;
                            Object obj4 = list.get(1);
                            A2.i.c(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj4;
                            Object obj5 = list.get(2);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj5;
                            try {
                                c0588o3.getClass();
                                cookieManager.setCookie(str, str2);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.CookieManager");
                            C0556B c0556b = new C0556B(gVar2, 0);
                            c0588o.getClass();
                            ((CookieManager) obj6).removeAllCookies(new C0587n(c0556b, 0));
                            break;
                        default:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj7 = list2.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager2 = (CookieManager) obj7;
                            Object obj8 = list2.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj8;
                            Object obj9 = list2.get(2);
                            A2.i.c(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj9).booleanValue();
                            try {
                                c0588o4.getClass();
                                cookieManager2.setAcceptThirdPartyCookies(webView, zBooleanValue);
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                    }
                }
            });
        } else {
            c3.p(null);
        }
        C c4 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.CookieManager.setCookie", c0575b, (f) null);
        if (c0588o != null) {
            final int i4 = 1;
            c4.p(new b2.c() { // from class: m2.A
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
                            try {
                                ((C0577d) c0588o2.f5001a.f520h).a(((Long) obj2).longValue(), CookieManager.getInstance());
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager = (CookieManager) obj3;
                            Object obj4 = list.get(1);
                            A2.i.c(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj4;
                            Object obj5 = list.get(2);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj5;
                            try {
                                c0588o3.getClass();
                                cookieManager.setCookie(str, str2);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.CookieManager");
                            C0556B c0556b = new C0556B(gVar2, 0);
                            c0588o.getClass();
                            ((CookieManager) obj6).removeAllCookies(new C0587n(c0556b, 0));
                            break;
                        default:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj7 = list2.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager2 = (CookieManager) obj7;
                            Object obj8 = list2.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj8;
                            Object obj9 = list2.get(2);
                            A2.i.c(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj9).booleanValue();
                            try {
                                c0588o4.getClass();
                                cookieManager2.setAcceptThirdPartyCookies(webView, zBooleanValue);
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                    }
                }
            });
        } else {
            c4.p(null);
        }
        C c5 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.CookieManager.removeAllCookies", c0575b, (f) null);
        if (c0588o != null) {
            final int i5 = 2;
            c5.p(new b2.c() { // from class: m2.A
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
                            try {
                                ((C0577d) c0588o2.f5001a.f520h).a(((Long) obj2).longValue(), CookieManager.getInstance());
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager = (CookieManager) obj3;
                            Object obj4 = list.get(1);
                            A2.i.c(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj4;
                            Object obj5 = list.get(2);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj5;
                            try {
                                c0588o3.getClass();
                                cookieManager.setCookie(str, str2);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.CookieManager");
                            C0556B c0556b = new C0556B(gVar2, 0);
                            c0588o.getClass();
                            ((CookieManager) obj6).removeAllCookies(new C0587n(c0556b, 0));
                            break;
                        default:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj7 = list2.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager2 = (CookieManager) obj7;
                            Object obj8 = list2.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj8;
                            Object obj9 = list2.get(2);
                            A2.i.c(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj9).booleanValue();
                            try {
                                c0588o4.getClass();
                                cookieManager2.setAcceptThirdPartyCookies(webView, zBooleanValue);
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                    }
                }
            });
        } else {
            c5.p(null);
        }
        C c6 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.CookieManager.setAcceptThirdPartyCookies", c0575b, (f) null);
        if (c0588o == null) {
            c6.p(null);
        } else {
            final int i6 = 3;
            c6.p(new b2.c() { // from class: m2.A
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    switch (i6) {
                        case 0:
                            C0588o c0588o2 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C0577d) c0588o2.f5001a.f520h).a(((Long) obj2).longValue(), CookieManager.getInstance());
                                listX = M0.a.v(null);
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj3 = list.get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager = (CookieManager) obj3;
                            Object obj4 = list.get(1);
                            A2.i.c(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj4;
                            Object obj5 = list.get(2);
                            A2.i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj5;
                            try {
                                c0588o3.getClass();
                                cookieManager.setCookie(str, str2);
                                listX2 = M0.a.v(null);
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.webkit.CookieManager");
                            C0556B c0556b = new C0556B(gVar2, 0);
                            c0588o.getClass();
                            ((CookieManager) obj6).removeAllCookies(new C0587n(c0556b, 0));
                            break;
                        default:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj7 = list2.get(0);
                            A2.i.c(obj7, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager2 = (CookieManager) obj7;
                            Object obj8 = list2.get(1);
                            A2.i.c(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj8;
                            Object obj9 = list2.get(2);
                            A2.i.c(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj9).booleanValue();
                            try {
                                c0588o4.getClass();
                                cookieManager2.setAcceptThirdPartyCookies(webView, zBooleanValue);
                                listX3 = M0.a.v(null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                    }
                }
            });
        }
    }

    public static void N(g gVar, final C0588o c0588o) {
        E e;
        i.e(gVar, "binaryMessenger");
        l c0575b = (c0588o == null || (e = c0588o.f5001a) == null) ? new C0575b() : e.d();
        C c3 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.getIssuedBy", c0575b, (f) null);
        if (c0588o != null) {
            final int i3 = 0;
            c3.p(new b2.c() { // from class: m2.G
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    X509Certificate x509Certificate;
                    switch (i3) {
                        case 0:
                            C0588o c0588o2 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate = (SslCertificate) obj2;
                            try {
                                c0588o2.getClass();
                                listX = M0.a.v(sslCertificate.getIssuedBy());
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate2 = (SslCertificate) obj3;
                            try {
                                c0588o3.getClass();
                                listX2 = M0.a.v(sslCertificate2.getIssuedTo());
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate3 = (SslCertificate) obj4;
                            try {
                                c0588o4.getClass();
                                Date validNotAfterDate = sslCertificate3.getValidNotAfterDate();
                                listX3 = M0.a.v(validNotAfterDate != null ? Long.valueOf(validNotAfterDate.getTime()) : null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0588o c0588o5 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate4 = (SslCertificate) obj5;
                            try {
                                c0588o5.getClass();
                                Date validNotBeforeDate = sslCertificate4.getValidNotBeforeDate();
                                listX4 = M0.a.v(validNotBeforeDate != null ? Long.valueOf(validNotBeforeDate.getTime()) : null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        default:
                            C0588o c0588o6 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate5 = (SslCertificate) obj6;
                            try {
                                c0588o6.f5001a.getClass();
                                if (Build.VERSION.SDK_INT >= 29) {
                                    x509Certificate = sslCertificate5.getX509Certificate();
                                } else {
                                    Log.d("SslCertificateProxyApi", "SslCertificate.getX509Certificate requires Build.VERSION_CODES.Q.");
                                    x509Certificate = null;
                                }
                                listX5 = M0.a.v(x509Certificate);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                    }
                }
            });
        } else {
            c3.p(null);
        }
        C c4 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.getIssuedTo", c0575b, (f) null);
        if (c0588o != null) {
            final int i4 = 1;
            c4.p(new b2.c() { // from class: m2.G
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    X509Certificate x509Certificate;
                    switch (i4) {
                        case 0:
                            C0588o c0588o2 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate = (SslCertificate) obj2;
                            try {
                                c0588o2.getClass();
                                listX = M0.a.v(sslCertificate.getIssuedBy());
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate2 = (SslCertificate) obj3;
                            try {
                                c0588o3.getClass();
                                listX2 = M0.a.v(sslCertificate2.getIssuedTo());
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate3 = (SslCertificate) obj4;
                            try {
                                c0588o4.getClass();
                                Date validNotAfterDate = sslCertificate3.getValidNotAfterDate();
                                listX3 = M0.a.v(validNotAfterDate != null ? Long.valueOf(validNotAfterDate.getTime()) : null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0588o c0588o5 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate4 = (SslCertificate) obj5;
                            try {
                                c0588o5.getClass();
                                Date validNotBeforeDate = sslCertificate4.getValidNotBeforeDate();
                                listX4 = M0.a.v(validNotBeforeDate != null ? Long.valueOf(validNotBeforeDate.getTime()) : null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        default:
                            C0588o c0588o6 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate5 = (SslCertificate) obj6;
                            try {
                                c0588o6.f5001a.getClass();
                                if (Build.VERSION.SDK_INT >= 29) {
                                    x509Certificate = sslCertificate5.getX509Certificate();
                                } else {
                                    Log.d("SslCertificateProxyApi", "SslCertificate.getX509Certificate requires Build.VERSION_CODES.Q.");
                                    x509Certificate = null;
                                }
                                listX5 = M0.a.v(x509Certificate);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                    }
                }
            });
        } else {
            c4.p(null);
        }
        C c5 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.getValidNotAfterMsSinceEpoch", c0575b, (f) null);
        if (c0588o != null) {
            final int i5 = 2;
            c5.p(new b2.c() { // from class: m2.G
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    X509Certificate x509Certificate;
                    switch (i5) {
                        case 0:
                            C0588o c0588o2 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate = (SslCertificate) obj2;
                            try {
                                c0588o2.getClass();
                                listX = M0.a.v(sslCertificate.getIssuedBy());
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate2 = (SslCertificate) obj3;
                            try {
                                c0588o3.getClass();
                                listX2 = M0.a.v(sslCertificate2.getIssuedTo());
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate3 = (SslCertificate) obj4;
                            try {
                                c0588o4.getClass();
                                Date validNotAfterDate = sslCertificate3.getValidNotAfterDate();
                                listX3 = M0.a.v(validNotAfterDate != null ? Long.valueOf(validNotAfterDate.getTime()) : null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0588o c0588o5 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate4 = (SslCertificate) obj5;
                            try {
                                c0588o5.getClass();
                                Date validNotBeforeDate = sslCertificate4.getValidNotBeforeDate();
                                listX4 = M0.a.v(validNotBeforeDate != null ? Long.valueOf(validNotBeforeDate.getTime()) : null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        default:
                            C0588o c0588o6 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate5 = (SslCertificate) obj6;
                            try {
                                c0588o6.f5001a.getClass();
                                if (Build.VERSION.SDK_INT >= 29) {
                                    x509Certificate = sslCertificate5.getX509Certificate();
                                } else {
                                    Log.d("SslCertificateProxyApi", "SslCertificate.getX509Certificate requires Build.VERSION_CODES.Q.");
                                    x509Certificate = null;
                                }
                                listX5 = M0.a.v(x509Certificate);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                    }
                }
            });
        } else {
            c5.p(null);
        }
        C c6 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.getValidNotBeforeMsSinceEpoch", c0575b, (f) null);
        if (c0588o != null) {
            final int i6 = 3;
            c6.p(new b2.c() { // from class: m2.G
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    X509Certificate x509Certificate;
                    switch (i6) {
                        case 0:
                            C0588o c0588o2 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate = (SslCertificate) obj2;
                            try {
                                c0588o2.getClass();
                                listX = M0.a.v(sslCertificate.getIssuedBy());
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate2 = (SslCertificate) obj3;
                            try {
                                c0588o3.getClass();
                                listX2 = M0.a.v(sslCertificate2.getIssuedTo());
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate3 = (SslCertificate) obj4;
                            try {
                                c0588o4.getClass();
                                Date validNotAfterDate = sslCertificate3.getValidNotAfterDate();
                                listX3 = M0.a.v(validNotAfterDate != null ? Long.valueOf(validNotAfterDate.getTime()) : null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0588o c0588o5 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate4 = (SslCertificate) obj5;
                            try {
                                c0588o5.getClass();
                                Date validNotBeforeDate = sslCertificate4.getValidNotBeforeDate();
                                listX4 = M0.a.v(validNotBeforeDate != null ? Long.valueOf(validNotBeforeDate.getTime()) : null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        default:
                            C0588o c0588o6 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate5 = (SslCertificate) obj6;
                            try {
                                c0588o6.f5001a.getClass();
                                if (Build.VERSION.SDK_INT >= 29) {
                                    x509Certificate = sslCertificate5.getX509Certificate();
                                } else {
                                    Log.d("SslCertificateProxyApi", "SslCertificate.getX509Certificate requires Build.VERSION_CODES.Q.");
                                    x509Certificate = null;
                                }
                                listX5 = M0.a.v(x509Certificate);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                    }
                }
            });
        } else {
            c6.p(null);
        }
        C c7 = new C(gVar, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.getX509Certificate", c0575b, (f) null);
        if (c0588o == null) {
            c7.p(null);
        } else {
            final int i7 = 4;
            c7.p(new b2.c() { // from class: m2.G
                @Override // b2.c
                public final void b(Object obj, z1.g gVar2) {
                    List listX;
                    List listX2;
                    List listX3;
                    List listX4;
                    List listX5;
                    X509Certificate x509Certificate;
                    switch (i7) {
                        case 0:
                            C0588o c0588o2 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj2 = ((List) obj).get(0);
                            A2.i.c(obj2, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate = (SslCertificate) obj2;
                            try {
                                c0588o2.getClass();
                                listX = M0.a.v(sslCertificate.getIssuedBy());
                            } catch (Throwable th) {
                                listX = T2.a.X(th);
                            }
                            gVar2.f(listX);
                            break;
                        case 1:
                            C0588o c0588o3 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj).get(0);
                            A2.i.c(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate2 = (SslCertificate) obj3;
                            try {
                                c0588o3.getClass();
                                listX2 = M0.a.v(sslCertificate2.getIssuedTo());
                            } catch (Throwable th2) {
                                listX2 = T2.a.X(th2);
                            }
                            gVar2.f(listX2);
                            break;
                        case 2:
                            C0588o c0588o4 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj).get(0);
                            A2.i.c(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate3 = (SslCertificate) obj4;
                            try {
                                c0588o4.getClass();
                                Date validNotAfterDate = sslCertificate3.getValidNotAfterDate();
                                listX3 = M0.a.v(validNotAfterDate != null ? Long.valueOf(validNotAfterDate.getTime()) : null);
                            } catch (Throwable th3) {
                                listX3 = T2.a.X(th3);
                            }
                            gVar2.f(listX3);
                            break;
                        case 3:
                            C0588o c0588o5 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj).get(0);
                            A2.i.c(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate4 = (SslCertificate) obj5;
                            try {
                                c0588o5.getClass();
                                Date validNotBeforeDate = sslCertificate4.getValidNotBeforeDate();
                                listX4 = M0.a.v(validNotBeforeDate != null ? Long.valueOf(validNotBeforeDate.getTime()) : null);
                            } catch (Throwable th4) {
                                listX4 = T2.a.X(th4);
                            }
                            gVar2.f(listX4);
                            break;
                        default:
                            C0588o c0588o6 = c0588o;
                            A2.i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj).get(0);
                            A2.i.c(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate5 = (SslCertificate) obj6;
                            try {
                                c0588o6.f5001a.getClass();
                                if (Build.VERSION.SDK_INT >= 29) {
                                    x509Certificate = sslCertificate5.getX509Certificate();
                                } else {
                                    Log.d("SslCertificateProxyApi", "SslCertificate.getX509Certificate requires Build.VERSION_CODES.Q.");
                                    x509Certificate = null;
                                }
                                listX5 = M0.a.v(x509Certificate);
                            } catch (Throwable th5) {
                                listX5 = T2.a.X(th5);
                            }
                            gVar2.f(listX5);
                            break;
                    }
                }
            });
        }
    }

    public static void O(XmlResourceParser xmlResourceParser) throws XmlPullParserException, IOException {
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

    public static void P(Parcel parcel, int i3) {
        parcel.setDataPosition(parcel.dataPosition() + H(parcel, i3));
    }

    public static final Object Q(t tVar, t tVar2, p pVar) throws Throwable {
        Object c0058n;
        Object objL;
        try {
            A2.t.a(2, pVar);
            c0058n = pVar.i(tVar2, tVar);
        } catch (Throwable th) {
            c0058n = new C0058n(th, false);
        }
        EnumC0678a enumC0678a = EnumC0678a.f5389f;
        if (c0058n == enumC0678a || (objL = tVar.L(c0058n)) == AbstractC0066w.f729d) {
            return enumC0678a;
        }
        if (objL instanceof C0058n) {
            throw ((C0058n) objL).f714a;
        }
        return AbstractC0066w.l(objL);
    }

    public static final void R(Object obj) throws Throwable {
        if (obj instanceof C0634d) {
            throw ((C0634d) obj).f5165f;
        }
    }

    public static boolean S(View view, InterfaceC0607c interfaceC0607c) {
        if (view == null) {
            return false;
        }
        if (interfaceC0607c.a(view)) {
            return true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                if (S(viewGroup.getChildAt(i3), interfaceC0607c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String T(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }

    public static int U(Parcel parcel) {
        int i3 = parcel.readInt();
        int iH = H(parcel, i3);
        char c3 = (char) i3;
        int iDataPosition = parcel.dataPosition();
        if (c3 != 20293) {
            throw new b("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(i3))), parcel);
        }
        int i4 = iH + iDataPosition;
        if (i4 < iDataPosition || i4 > parcel.dataSize()) {
            throw new b(h.k("Size read is invalid start=", iDataPosition, " end=", i4), parcel);
        }
        return i4;
    }

    public static Object V(Object obj) {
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
                jSONArray.put(V(it.next()));
            }
            return jSONArray;
        }
        if (obj.getClass().isArray()) {
            JSONArray jSONArray2 = new JSONArray();
            int length = Array.getLength(obj);
            for (int i3 = 0; i3 < length; i3++) {
                jSONArray2.put(V(Array.get(obj, i3)));
            }
            return jSONArray2;
        }
        if (obj instanceof Map) {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                jSONObject.put((String) entry.getKey(), V(entry.getValue()));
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

    public static ArrayList W(Throwable th) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(th.toString());
        arrayList.add(th.getClass().getSimpleName());
        arrayList.add("Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        return arrayList;
    }

    public static List X(Throwable th) {
        if (th instanceof C0574a) {
            C0574a c0574a = (C0574a) th;
            return AbstractC0646e.N(c0574a.f4950f, ((C0574a) th).f4951g, c0574a.f4952h);
        }
        return AbstractC0646e.N(th.getClass().getSimpleName(), th.toString(), "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
    }

    public static ArrayList Y(Throwable th) {
        ArrayList arrayList = new ArrayList(3);
        if (th instanceof C0524b) {
            C0524b c0524b = (C0524b) th;
            arrayList.add(c0524b.f4674f);
            arrayList.add(c0524b.getMessage());
            arrayList.add(null);
        } else {
            arrayList.add(th.toString());
            arrayList.add(th.getClass().getSimpleName());
            arrayList.add("Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        }
        return arrayList;
    }

    public static final void Z(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i3) {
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(java.util.List r6, J.C0080k r7, t2.b r8) throws java.lang.Throwable {
        /*
            boolean r0 = r8 instanceof J.C0074e
            if (r0 == 0) goto L13
            r0 = r8
            J.e r0 = (J.C0074e) r0
            int r1 = r0.f852l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f852l = r1
            goto L18
        L13:
            J.e r0 = new J.e
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f851k
            s2.a r1 = s2.EnumC0678a.f5389f
            int r2 = r0.f852l
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L42
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            java.util.Iterator r6 = r0.f850j
            java.io.Serializable r7 = r0.f849i
            A2.q r7 = (A2.q) r7
            R(r8)     // Catch: java.lang.Throwable -> L30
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
            java.io.Serializable r6 = r0.f849i
            java.util.List r6 = (java.util.List) r6
            R(r8)
            goto L5c
        L42:
            R(r8)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            J.g r2 = new J.g
            r5 = 0
            r2.<init>(r6, r8, r5)
            r0.f849i = r8
            r0.f852l = r4
            java.lang.Object r6 = r7.a(r2, r0)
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
            z2.l r8 = (z2.l) r8
            r0.f849i = r7     // Catch: java.lang.Throwable -> L30
            r0.f850j = r6     // Catch: java.lang.Throwable -> L30
            r0.f852l = r3     // Catch: java.lang.Throwable -> L30
            java.lang.Object r8 = r8.j(r0)     // Catch: java.lang.Throwable -> L30
            if (r8 != r1) goto L65
            goto L93
        L7e:
            java.lang.Object r2 = r7.f22f
            if (r2 != 0) goto L85
            r7.f22f = r8
            goto L65
        L85:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            M0.a.a(r2, r8)
            goto L65
        L8b:
            java.lang.Object r6 = r7.f22f
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            if (r6 != 0) goto L94
            p2.h r1 = p2.C0638h.f5170a
        L93:
            return r1
        L94:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: T2.a.a(java.util.List, J.k, t2.b):java.lang.Object");
    }

    public static final byte[] a0(int i3, int i4, int i5, byte[] bArr, byte[] bArr2) {
        if (i5 < 0 || bArr.length - i5 < i3 || bArr2.length - i5 < i4) {
            throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
        }
        byte[] bArr3 = new byte[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            bArr3[i6] = (byte) (bArr[i6 + i3] ^ bArr2[i6 + i4]);
        }
        return bArr3;
    }

    public static final List b(Throwable th) {
        return AbstractC0646e.N(th.getClass().getSimpleName(), th.toString(), "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
    }

    public static final byte[] b0(byte[] bArr, byte[] bArr2) {
        if (bArr.length == bArr2.length) {
            return a0(0, 0, bArr.length, bArr, bArr2);
        }
        throw new IllegalArgumentException("The lengths of x and y should match.");
    }

    public static final R2.p c(R2.t tVar) {
        i.e(tVar, "<this>");
        return new R2.p(tVar);
    }

    public static void c0(Parcel parcel, int i3, int i4) {
        int iH = H(parcel, i3);
        if (iH == i4) {
            return;
        }
        String hexString = Integer.toHexString(iH);
        StringBuilder sb = new StringBuilder("Expected size ");
        sb.append(i4);
        sb.append(" got ");
        sb.append(iH);
        sb.append(" (0x");
        throw new b(d0.c(sb, hexString, ")"), parcel);
    }

    public static void d(Context context, InterfaceC0606b interfaceC0606b) throws Exception {
        Rect rect;
        W wB;
        Activity activityT = t(context);
        if (activityT != null) {
            InterfaceC0331l.f3465a.getClass();
            int i3 = C0332m.f3466b;
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 30) {
                rect = ((WindowManager) activityT.getSystemService(WindowManager.class)).getMaximumWindowMetrics().getBounds();
                i.d(rect, "wm.maximumWindowMetrics.bounds");
            } else {
                Object systemService = activityT.getSystemService("window");
                i.c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                i.d(defaultDisplay, "display");
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                rect = new Rect(0, 0, point.x, point.y);
            }
            if (i4 < 30) {
                wB = (i4 >= 30 ? new L() : i4 >= 29 ? new K() : new I()).b();
                i.d(wB, "{\n            WindowInse…ilder().build()\n        }");
            } else {
                if (i4 < 30) {
                    throw new Exception("Incompatible SDK version");
                }
                wB = C0481a.f4508a.a(activityT);
            }
            int i5 = rect.left;
            int i6 = rect.top;
            int i7 = rect.right;
            int i8 = rect.bottom;
            if (i5 > i7) {
                throw new IllegalArgumentException(h.k("Left must be less than or equal to right, left: ", i5, ", right: ", i7).toString());
            }
            if (i6 > i8) {
                throw new IllegalArgumentException(h.k("top must be less than or equal to bottom, top: ", i6, ", bottom: ", i8).toString());
            }
            i.e(wB, "_windowInsetsCompat");
            ((S1.c) interfaceC0606b).f1621a.updateDisplayMetrics(0, new Rect(i5, i6, i7, i8).width(), new Rect(i5, i6, i7, i8).height(), context.getResources().getDisplayMetrics().density);
        }
    }

    public static Object e(Class cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(a.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    public static final void f(Closeable closeable, Throwable th) throws IOException {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                M0.a.a(th, th2);
            }
        }
    }

    public static void g(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static byte[] h(byte[]... bArr) throws GeneralSecurityException {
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

    public static boolean i(File file, Resources resources, int i3) throws Throwable {
        InputStream inputStreamOpenRawResource;
        try {
            inputStreamOpenRawResource = resources.openRawResource(i3);
            try {
                boolean zJ = j(file, inputStreamOpenRawResource);
                g(inputStreamOpenRawResource);
                return zJ;
            } catch (Throwable th) {
                th = th;
                g(inputStreamOpenRawResource);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStreamOpenRawResource = null;
        }
    }

    public static boolean j(File file, InputStream inputStream) throws Throwable {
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
                    g(fileOutputStream);
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return true;
                }
                fileOutputStream.write(bArr, 0, i3);
            }
        } catch (IOException e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
            g(fileOutputStream2);
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
            return false;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            g(fileOutputStream2);
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
            throw th;
        }
    }

    public static Bundle k(Parcel parcel, int i3) {
        int iH = H(parcel, i3);
        int iDataPosition = parcel.dataPosition();
        if (iH == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iH);
        return bundle;
    }

    public static final C0634d l(Throwable th) {
        i.e(th, "exception");
        return new C0634d(th);
    }

    public static Parcelable m(Parcel parcel, int i3, Parcelable.Creator creator) {
        int iH = H(parcel, i3);
        int iDataPosition = parcel.dataPosition();
        if (iH == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iH);
        return parcelable;
    }

    public static String n(Parcel parcel, int i3) {
        int iH = H(parcel, i3);
        int iDataPosition = parcel.dataPosition();
        if (iH == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iH);
        return string;
    }

    public static Object[] o(Parcel parcel, int i3, Parcelable.Creator creator) {
        int iH = H(parcel, i3);
        int iDataPosition = parcel.dataPosition();
        if (iH == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iH);
        return objArrCreateTypedArray;
    }

    public static byte[] p(byte[] bArr) {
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

    public static void q(ArrayList arrayList) {
        HashMap map = new HashMap(arrayList.size());
        Iterator it = arrayList.iterator();
        while (true) {
            int i3 = 0;
            if (!it.hasNext()) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    for (p1.f fVar : (Set) it2.next()) {
                        for (p1.h hVar : fVar.f5137a.f5125c) {
                            if (hVar.f5144c == 0) {
                                Set<p1.f> set = (Set) map.get(new p1.g(hVar.f5142a, hVar.f5143b == 2));
                                if (set != null) {
                                    for (p1.f fVar2 : set) {
                                        fVar.f5138b.add(fVar2);
                                        fVar2.f5139c.add(fVar);
                                    }
                                }
                            }
                        }
                    }
                }
                HashSet<p1.f> hashSet = new HashSet();
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                HashSet hashSet2 = new HashSet();
                for (p1.f fVar3 : hashSet) {
                    if (fVar3.f5139c.isEmpty()) {
                        hashSet2.add(fVar3);
                    }
                }
                while (!hashSet2.isEmpty()) {
                    p1.f fVar4 = (p1.f) hashSet2.iterator().next();
                    hashSet2.remove(fVar4);
                    i3++;
                    for (p1.f fVar5 : fVar4.f5138b) {
                        fVar5.f5139c.remove(fVar4);
                        if (fVar5.f5139c.isEmpty()) {
                            hashSet2.add(fVar5);
                        }
                    }
                }
                if (i3 == arrayList.size()) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                for (p1.f fVar6 : hashSet) {
                    if (!fVar6.f5139c.isEmpty() && !fVar6.f5138b.isEmpty()) {
                        arrayList2.add(fVar6.f5137a);
                    }
                }
                throw new p1.i("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
            }
            C0630a c0630a = (C0630a) it.next();
            p1.f fVar7 = new p1.f(c0630a);
            for (p1.p pVar : c0630a.f5124b) {
                boolean z3 = c0630a.e == 0;
                p1.g gVar = new p1.g(pVar, !z3);
                if (!map.containsKey(gVar)) {
                    map.put(gVar, new HashSet());
                }
                Set set2 = (Set) map.get(gVar);
                if (!set2.isEmpty() && z3) {
                    throw new IllegalArgumentException("Multiple components provide " + pVar + ".");
                }
                set2.add(fVar7);
            }
        }
    }

    public static void r(Parcel parcel, int i3) {
        if (parcel.dataPosition() != i3) {
            throw new b(h.j("Overread allowed size end=", i3), parcel);
        }
    }

    public static String s(AbstractC0280i abstractC0280i) {
        StringBuilder sb = new StringBuilder(abstractC0280i.size());
        for (int i3 = 0; i3 < abstractC0280i.size(); i3++) {
            byte bG = abstractC0280i.g(i3);
            if (bG == 34) {
                sb.append("\\\"");
            } else if (bG == 39) {
                sb.append("\\'");
            } else if (bG != 92) {
                switch (bG) {
                    case k.DOUBLE_FIELD_NUMBER /* 7 */:
                        sb.append("\\a");
                        break;
                    case k.BYTES_FIELD_NUMBER /* 8 */:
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
                        if (bG < 32 || bG > 126) {
                            sb.append('\\');
                            sb.append((char) (((bG >>> 6) & 3) + 48));
                            sb.append((char) (((bG >>> 3) & 7) + 48));
                            sb.append((char) ((bG & 7) + 48));
                        } else {
                            sb.append((char) bG);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static Activity t(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return t(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static float u(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return d.b(edgeEffect);
        }
        return 0.0f;
    }

    public static B v(Map map) {
        Object obj = map.get("message");
        Objects.requireNonNull(obj);
        Map map2 = (Map) obj;
        Object obj2 = map2.get("to");
        Objects.requireNonNull(obj2);
        String str = (String) obj2;
        Bundle bundle = new Bundle();
        C0609b c0609b = new C0609b();
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException(h.l("Invalid to: ", str));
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
            c0609b.clear();
            c0609b.putAll(map3);
        }
        Bundle bundle2 = new Bundle();
        for (Map.Entry entry : (C0615h) c0609b.entrySet()) {
            bundle2.putString((String) entry.getKey(), (String) entry.getValue());
        }
        bundle2.putAll(bundle);
        bundle.remove("from");
        return new B(bundle2);
    }

    public static File w(Context context) {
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

    public static void x(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw ((RuntimeException) cause);
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    public static boolean y() {
        if (Build.VERSION.SDK_INT >= 29) {
            return X.a.c();
        }
        try {
            if (f1841b == null) {
                f1840a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f1841b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f1841b.invoke(null, Long.valueOf(f1840a))).booleanValue();
        } catch (Exception e) {
            x("isTagEnabled", e);
            return false;
        }
    }

    public static boolean z(String str) {
        b0.b bVar = j.f2756a;
        Set<b0.d> setUnmodifiableSet = Collections.unmodifiableSet(b0.c.f2750c);
        HashSet hashSet = new HashSet();
        for (b0.d dVar : setUnmodifiableSet) {
            if (((b0.c) dVar).f2751a.equals(str)) {
                hashSet.add(dVar);
            }
        }
        if (hashSet.isEmpty()) {
            throw new RuntimeException("Unknown feature ".concat(str));
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            b0.c cVar = (b0.c) ((b0.d) it.next());
            if (cVar.a() || cVar.b()) {
                return true;
            }
        }
        return false;
    }

    public abstract void K(boolean z3);

    public void J(boolean z3) {
    }
}
