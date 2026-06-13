package p033I1;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.LocaleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.util.Log;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.AbstractC1515j;
import io.flutter.view.C1513h;
import java.io.File;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.Executor;
import p004B.C0050c;
import p024G0.C0214f;
import p045M.AbstractC0509j;
import p045M.C0510k;
import p087Y0.C0842f;
import p087Y0.C0846j;
import p087Y0.C0847k;
import p096b0.C1022o;
import p098b2.C1024a;
import p098b2.C1025b;
import p098b2.InterfaceC1026c;
import p098b2.InterfaceC1027d;
import p098b2.InterfaceC1030g;
import p098b2.InterfaceC1035l;
import p108e1.AbstractC1339o;
import p108e1.C1325a;
import p108e1.C1326b;
import p108e1.C1333i;
import p108e1.C1334j;
import p108e1.C1338n;
import p108e1.C1340p;
import p108e1.C1341q;
import p108e1.C1342r;
import p111f1.C1349d;
import p111f1.C1356k;
import p131k2.C1744h;
import p133l1.C1767a;
import p146o2.InterfaceC1913a;
import p162t0.InterfaceC2072b;
import p176x0.C2136d;
import p176x0.C2143k;
import p179y0.InterfaceC2159d;
import p180y1.C2169d;
import p182z0.InterfaceC2179c;

/* JADX INFO: renamed from: I1.C */
/* JADX INFO: loaded from: classes.dex */
public final class C0271C implements InterfaceC2072b {

    /* JADX INFO: renamed from: j */
    public static C0271C f545j;

    /* JADX INFO: renamed from: f */
    public Object f546f;

    /* JADX INFO: renamed from: g */
    public Object f547g;

    /* JADX INFO: renamed from: h */
    public Object f548h;

    /* JADX INFO: renamed from: i */
    public Object f549i;

    public /* synthetic */ C0271C(Object obj, Object obj2, Object obj3, Object obj4) {
        this.f546f = obj;
        this.f547g = obj2;
        this.f548h = obj3;
        this.f549i = obj4;
    }

    /* JADX INFO: renamed from: e */
    public static synchronized C0271C m685e() {
        try {
            if (f545j == null) {
                f545j = new C0271C(0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f545j;
    }

    /* JADX INFO: renamed from: a */
    public C0842f m686a() throws GeneralSecurityException {
        C1022o c1022o;
        C0847k c0847k = (C0847k) this.f546f;
        if (c0847k == null) {
            throw new GeneralSecurityException("Cannot build without parameters");
        }
        C1022o c1022o2 = (C1022o) this.f547g;
        if (c1022o2 == null || (c1022o = (C1022o) this.f548h) == null) {
            throw new GeneralSecurityException("Cannot build without key material");
        }
        if (c0847k.f2088b != ((C1767a) c1022o2.f2897g).f4889a.length) {
            throw new GeneralSecurityException("AES key size mismatch");
        }
        if (c0847k.f2089c != ((C1767a) c1022o.f2897g).f4889a.length) {
            throw new GeneralSecurityException("HMAC key size mismatch");
        }
        C0846j c0846j = C0846j.f2070j;
        C0846j c0846j2 = c0847k.f2091e;
        if (c0846j2 != c0846j && ((Integer) this.f549i) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (c0846j2 == c0846j && ((Integer) this.f549i) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (c0846j2 == c0846j) {
            C1767a.m3668a(new byte[0]);
        } else if (c0846j2 == C0846j.f2069i) {
            C1767a.m3668a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f549i).intValue()).array());
        } else {
            if (c0846j2 != C0846j.f2068h) {
                throw new IllegalStateException("Unknown AesCtrHmacAeadParameters.Variant: " + ((C0847k) this.f546f).f2091e);
            }
            C1767a.m3668a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f549i).intValue()).array());
        }
        return new C0842f();
    }

    /* JADX INFO: renamed from: b */
    public SpannableString m687b() {
        if (((String) this.f546f) == null) {
            return null;
        }
        SpannableString spannableString = new SpannableString((String) this.f546f);
        ArrayList<AbstractC1515j> arrayList = (ArrayList) this.f547g;
        if (arrayList != null) {
            for (AbstractC1515j abstractC1515j : arrayList) {
                int iM989b = AbstractC0509j.m989b(abstractC1515j.f4246c);
                if (iM989b == 0) {
                    spannableString.setSpan(new TtsSpan.Builder("android.type.verbatim").build(), abstractC1515j.f4244a, abstractC1515j.f4245b, 0);
                } else if (iM989b == 1) {
                    spannableString.setSpan(new LocaleSpan(Locale.forLanguageTag(((C1513h) abstractC1515j).f4243d)), abstractC1515j.f4244a, abstractC1515j.f4245b, 0);
                }
            }
        }
        String str = (String) this.f549i;
        if (str != null && !str.isEmpty()) {
            spannableString.setSpan(new URLSpan((String) this.f549i), 0, ((String) this.f546f).length(), 0);
        }
        String str2 = (String) this.f548h;
        if (str2 != null && !str2.isEmpty()) {
            spannableString.setSpan(new LocaleSpan(Locale.forLanguageTag((String) this.f548h)), 0, ((String) this.f546f).length(), 0);
        }
        return spannableString;
    }

    /* JADX INFO: renamed from: c */
    public C1356k m688c() {
        Integer num = (Integer) this.f546f;
        if (num == null) {
            throw new GeneralSecurityException("key size is not set");
        }
        if (((Integer) this.f547g) == null) {
            throw new GeneralSecurityException("tag size is not set");
        }
        if (((C1349d) this.f548h) == null) {
            throw new GeneralSecurityException("hash type is not set");
        }
        if (((C1349d) this.f549i) == null) {
            throw new GeneralSecurityException("variant is not set");
        }
        if (num.intValue() < 16) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 16 bytes", (Integer) this.f546f));
        }
        Integer num2 = (Integer) this.f547g;
        int iIntValue = num2.intValue();
        C1349d c1349d = (C1349d) this.f548h;
        if (iIntValue < 10) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", num2));
        }
        if (c1349d == C1349d.f3553g) {
            if (iIntValue > 20) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num2));
            }
        } else if (c1349d == C1349d.f3554h) {
            if (iIntValue > 28) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num2));
            }
        } else if (c1349d == C1349d.f3555i) {
            if (iIntValue > 32) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num2));
            }
        } else if (c1349d == C1349d.f3556j) {
            if (iIntValue > 48) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num2));
            }
        } else {
            if (c1349d != C1349d.f3557k) {
                throw new GeneralSecurityException("unknown hash type; must be SHA256, SHA384 or SHA512");
            }
            if (iIntValue > 64) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num2));
            }
        }
        return new C1356k(((Integer) this.f546f).intValue(), ((Integer) this.f547g).intValue(), (C1349d) this.f549i, (C1349d) this.f548h);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object m689d(p164t2.AbstractC2081b r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof p035J.C0414i
            if (r0 == 0) goto L13
            r0 = r7
            J.i r0 = (p035J.C0414i) r0
            int r1 = r0.f906l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f906l = r1
            goto L18
        L13:
            J.i r0 = new J.i
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f904j
            s2.a r1 = p160s2.EnumC2064a.f5641f
            int r2 = r0.f906l
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            I1.C r0 = r0.f903i
            p074T2.AbstractC0776a.m1422R(r7)
            goto L64
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L34:
            I1.C r0 = r0.f903i
            p074T2.AbstractC0776a.m1422R(r7)
            goto L74
        L3a:
            p074T2.AbstractC0776a.m1422R(r7)
            java.lang.Object r7 = r6.f548h
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r2 = r6.f549i
            J.O r2 = (p035J.C0392O) r2
            if (r7 == 0) goto L67
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L4e
            goto L67
        L4e:
            J.Y r7 = r2.m891f()
            J.l r4 = new J.l
            r5 = 0
            r4.<init>(r2, r6, r5)
            r0.f903i = r6
            r0.f906l = r3
            java.lang.Object r7 = r7.m897b(r4, r0)
            if (r7 != r1) goto L63
            return r1
        L63:
            r0 = r6
        L64:
            J.c r7 = (p035J.C0407c) r7
            goto L76
        L67:
            r0.f903i = r6
            r0.f906l = r4
            r7 = 0
            java.lang.Object r7 = p035J.C0392O.m890e(r2, r7, r0)
            if (r7 != r1) goto L73
            return r1
        L73:
            r0 = r6
        L74:
            J.c r7 = (p035J.C0407c) r7
        L76:
            java.lang.Object r0 = r0.f549i
            J.O r0 = (p035J.C0392O) r0
            C.k r0 = r0.f850m
            r0.m380D(r7)
            p2.h r7 = p150p2.C1949h.f5410a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p033I1.C0271C.m689d(t2.b):java.lang.Object");
    }

    /* JADX INFO: renamed from: f */
    public File m690f(Context context) {
        ((C2169d) this.f547g).getClass();
        return new File(context.getDir("lib", 0), System.mapLibraryName("flutter"));
    }

    /* JADX INFO: renamed from: g */
    public boolean m691g(Context context) {
        if (((Boolean) this.f548h) == null) {
            this.f548h = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!((Boolean) this.f547g).booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.f548h).booleanValue();
    }

    @Override // p146o2.InterfaceC1913a
    public Object get() {
        return new C2143k((Executor) ((InterfaceC1913a) this.f546f).get(), (InterfaceC2159d) ((InterfaceC1913a) this.f547g).get(), (C2136d) ((C1744h) this.f548h).get(), (InterfaceC2179c) ((InterfaceC1913a) this.f549i).get());
    }

    /* JADX INFO: renamed from: h */
    public boolean m692h(Context context) {
        if (((Boolean) this.f547g) == null) {
            this.f547g = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
        }
        if (!((Boolean) this.f547g).booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.f547g).booleanValue();
    }

    /* JADX INFO: renamed from: i */
    public void m693i(String str, Object... objArr) {
        String str2 = String.format(Locale.US, str, objArr);
        if (((C0050c) this.f549i) != null) {
            FlutterJNI.lambda$loadLibrary$0(str2);
        }
    }

    /* JADX INFO: renamed from: j */
    public void m694j(C1325a c1325a) throws GeneralSecurityException {
        c1325a.getClass();
        C1340p c1340p = new C1340p(C1338n.class, c1325a.f3479a);
        HashMap map = (HashMap) this.f547g;
        if (!map.containsKey(c1340p)) {
            map.put(c1340p, c1325a);
            return;
        }
        C1325a c1325a2 = (C1325a) map.get(c1340p);
        if (c1325a2.equals(c1325a) && c1325a.equals(c1325a2)) {
            return;
        }
        throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: " + c1340p);
    }

    /* JADX INFO: renamed from: k */
    public void m695k(C1326b c1326b) throws GeneralSecurityException {
        C1341q c1341q = new C1341q(c1326b.f3481a, C1338n.class);
        HashMap map = (HashMap) this.f546f;
        if (!map.containsKey(c1341q)) {
            map.put(c1341q, c1326b);
            return;
        }
        C1326b c1326b2 = (C1326b) map.get(c1341q);
        if (c1326b2.equals(c1326b) && c1326b.equals(c1326b2)) {
            return;
        }
        throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: " + c1341q);
    }

    /* JADX INFO: renamed from: l */
    public void m696l(C1333i c1333i) throws GeneralSecurityException {
        c1333i.getClass();
        C1340p c1340p = new C1340p(AbstractC1339o.class, c1333i.f3494a);
        HashMap map = (HashMap) this.f549i;
        if (!map.containsKey(c1340p)) {
            map.put(c1340p, c1333i);
            return;
        }
        C1333i c1333i2 = (C1333i) map.get(c1340p);
        if (c1333i2.equals(c1333i) && c1333i.equals(c1333i2)) {
            return;
        }
        throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: " + c1340p);
    }

    /* JADX INFO: renamed from: m */
    public void m697m(C1334j c1334j) throws GeneralSecurityException {
        C1341q c1341q = new C1341q(c1334j.f3495a, AbstractC1339o.class);
        HashMap map = (HashMap) this.f548h;
        if (!map.containsKey(c1341q)) {
            map.put(c1341q, c1334j);
            return;
        }
        C1334j c1334j2 = (C1334j) map.get(c1341q);
        if (c1334j2.equals(c1334j) && c1334j.equals(c1334j2)) {
            return;
        }
        throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: " + c1341q);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object m698n(p164t2.AbstractC2081b r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof p035J.C0396T
            if (r0 == 0) goto L13
            r0 = r8
            J.T r0 = (p035J.C0396T) r0
            int r1 = r0.f865m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f865m = r1
            goto L18
        L13:
            J.T r0 = new J.T
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f863k
            s2.a r1 = p160s2.EnumC2064a.f5641f
            int r2 = r0.f865m
            p2.h r3 = p150p2.C1949h.f5410a
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L44
            if (r2 == r5) goto L3b
            if (r2 != r4) goto L33
            Q2.a r1 = r0.f862j
            I1.C r0 = r0.f861i
            p074T2.AbstractC0776a.m1422R(r8)     // Catch: java.lang.Throwable -> L31
            goto L87
        L31:
            r8 = move-exception
            goto L99
        L33:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L3b:
            Q2.a r2 = r0.f862j
            I1.C r5 = r0.f861i
            p074T2.AbstractC0776a.m1422R(r8)
            r8 = r2
            goto L66
        L44:
            p074T2.AbstractC0776a.m1422R(r8)
            java.lang.Object r8 = r7.f547g
            I2.l r8 = (p034I2.C0361l) r8
            java.lang.Object r8 = r8.m817E()
            boolean r8 = r8 instanceof p034I2.InterfaceC0326M
            if (r8 != 0) goto L54
            return r3
        L54:
            r0.f861i = r7
            java.lang.Object r8 = r7.f546f
            Q2.d r8 = (p063Q2.C0626d) r8
            r0.f862j = r8
            r0.f865m = r5
            java.lang.Object r2 = r8.m1177c(r0)
            if (r2 != r1) goto L65
            return r1
        L65:
            r5 = r7
        L66:
            java.lang.Object r2 = r5.f547g     // Catch: java.lang.Throwable -> L97
            I2.l r2 = (p034I2.C0361l) r2     // Catch: java.lang.Throwable -> L97
            java.lang.Object r2 = r2.m817E()     // Catch: java.lang.Throwable -> L97
            boolean r2 = r2 instanceof p034I2.InterfaceC0326M     // Catch: java.lang.Throwable -> L97
            if (r2 != 0) goto L78
            Q2.d r8 = (p063Q2.C0626d) r8
            r8.m1179e(r6)
            return r3
        L78:
            r0.f861i = r5     // Catch: java.lang.Throwable -> L97
            r0.f862j = r8     // Catch: java.lang.Throwable -> L97
            r0.f865m = r4     // Catch: java.lang.Throwable -> L97
            java.lang.Object r0 = r5.m689d(r0)     // Catch: java.lang.Throwable -> L97
            if (r0 != r1) goto L85
            return r1
        L85:
            r1 = r8
            r0 = r5
        L87:
            java.lang.Object r8 = r0.f547g     // Catch: java.lang.Throwable -> L31
            I2.l r8 = (p034I2.C0361l) r8     // Catch: java.lang.Throwable -> L31
            r8.m822K(r3)     // Catch: java.lang.Throwable -> L31
            Q2.d r1 = (p063Q2.C0626d) r1
            r1.m1179e(r6)
            return r3
        L94:
            r1 = r8
            r8 = r0
            goto L99
        L97:
            r0 = move-exception
            goto L94
        L99:
            Q2.d r1 = (p063Q2.C0626d) r1
            r1.m1179e(r6)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p033I1.C0271C.m698n(t2.b):java.lang.Object");
    }

    /* JADX INFO: renamed from: o */
    public void m699o(Object obj, InterfaceC1027d interfaceC1027d) {
        ((InterfaceC1030g) this.f547g).mo923s((String) this.f546f, ((InterfaceC1035l) this.f548h).mo2240b(obj), interfaceC1027d == null ? null : new C1025b(this, 0, interfaceC1027d));
    }

    /* JADX INFO: renamed from: p */
    public void m700p(InterfaceC1026c interfaceC1026c) {
        String str = (String) this.f546f;
        InterfaceC1030g interfaceC1030g = (InterfaceC1030g) this.f547g;
        C0214f c0214f = (C0214f) this.f549i;
        if (c0214f != null) {
            interfaceC1030g.mo920b(str, interfaceC1026c != null ? new C1024a(this, 0, interfaceC1026c) : null, c0214f);
        } else {
            interfaceC1030g.mo925u(str, interfaceC1026c != null ? new C1024a(this, 0, interfaceC1026c) : null);
        }
    }

    public C0271C(C1342r c1342r) {
        this.f546f = new HashMap(c1342r.f3513a);
        this.f547g = new HashMap(c1342r.f3514b);
        this.f548h = new HashMap(c1342r.f3515c);
        this.f549i = new HashMap(c1342r.f3516d);
    }

    public C0271C(InterfaceC1030g interfaceC1030g, String str, InterfaceC1035l interfaceC1035l, C0214f c0214f) {
        this.f547g = interfaceC1030g;
        this.f546f = str;
        this.f548h = interfaceC1035l;
        this.f549i = c0214f;
    }

    public C0271C(int i3) {
        switch (i3) {
            case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                this.f546f = new HashMap();
                this.f547g = new HashMap();
                this.f548h = new HashMap();
                this.f549i = new HashMap();
                break;
            case 11:
                C2169d c2169d = new C2169d(20);
                C0214f c0214f = new C0214f(20);
                this.f546f = new HashSet();
                this.f547g = c2169d;
                this.f548h = c0214f;
                break;
            default:
                this.f546f = null;
                this.f547g = null;
                this.f548h = null;
                this.f549i = new ArrayDeque();
                break;
        }
    }
}
