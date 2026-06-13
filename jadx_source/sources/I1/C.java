package I1;

import B.C0002c;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.LocaleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.util.Log;
import b2.C0184a;
import e1.C0312a;
import e1.C0313b;
import io.flutter.embedding.engine.FlutterJNI;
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
import k2.C0507h;
import t0.InterfaceC0686b;
import x0.C0719d;
import x0.C0726k;
import y0.InterfaceC0732d;
import z0.InterfaceC0745c;

/* JADX INFO: loaded from: classes.dex */
public final class C implements InterfaceC0686b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static C f511j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f512f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f513g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f514h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f515i;

    public /* synthetic */ C(Object obj, Object obj2, Object obj3, Object obj4) {
        this.f512f = obj;
        this.f513g = obj2;
        this.f514h = obj3;
        this.f515i = obj4;
    }

    public static synchronized C e() {
        try {
            if (f511j == null) {
                f511j = new C(0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f511j;
    }

    public Y0.f a() throws GeneralSecurityException {
        b0.o oVar;
        Y0.k kVar = (Y0.k) this.f512f;
        if (kVar == null) {
            throw new GeneralSecurityException("Cannot build without parameters");
        }
        b0.o oVar2 = (b0.o) this.f513g;
        if (oVar2 == null || (oVar = (b0.o) this.f514h) == null) {
            throw new GeneralSecurityException("Cannot build without key material");
        }
        if (kVar.f1993b != ((l1.a) oVar2.f2762g).f4672a.length) {
            throw new GeneralSecurityException("AES key size mismatch");
        }
        if (kVar.f1994c != ((l1.a) oVar.f2762g).f4672a.length) {
            throw new GeneralSecurityException("HMAC key size mismatch");
        }
        Y0.j jVar = Y0.j.f1976j;
        Y0.j jVar2 = kVar.e;
        if (jVar2 != jVar && ((Integer) this.f515i) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (jVar2 == jVar && ((Integer) this.f515i) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (jVar2 == jVar) {
            l1.a.a(new byte[0]);
        } else if (jVar2 == Y0.j.f1975i) {
            l1.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f515i).intValue()).array());
        } else {
            if (jVar2 != Y0.j.f1974h) {
                throw new IllegalStateException("Unknown AesCtrHmacAeadParameters.Variant: " + ((Y0.k) this.f512f).e);
            }
            l1.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f515i).intValue()).array());
        }
        return new Y0.f();
    }

    public SpannableString b() {
        if (((String) this.f512f) == null) {
            return null;
        }
        SpannableString spannableString = new SpannableString((String) this.f512f);
        ArrayList<io.flutter.view.j> arrayList = (ArrayList) this.f513g;
        if (arrayList != null) {
            for (io.flutter.view.j jVar : arrayList) {
                int iB = M.j.b(jVar.f4059c);
                if (iB == 0) {
                    spannableString.setSpan(new TtsSpan.Builder("android.type.verbatim").build(), jVar.f4057a, jVar.f4058b, 0);
                } else if (iB == 1) {
                    spannableString.setSpan(new LocaleSpan(Locale.forLanguageTag(((io.flutter.view.h) jVar).f4056d)), jVar.f4057a, jVar.f4058b, 0);
                }
            }
        }
        String str = (String) this.f515i;
        if (str != null && !str.isEmpty()) {
            spannableString.setSpan(new URLSpan((String) this.f515i), 0, ((String) this.f512f).length(), 0);
        }
        String str2 = (String) this.f514h;
        if (str2 != null && !str2.isEmpty()) {
            spannableString.setSpan(new LocaleSpan(Locale.forLanguageTag((String) this.f514h)), 0, ((String) this.f512f).length(), 0);
        }
        return spannableString;
    }

    public f1.k c() {
        Integer num = (Integer) this.f512f;
        if (num == null) {
            throw new GeneralSecurityException("key size is not set");
        }
        if (((Integer) this.f513g) == null) {
            throw new GeneralSecurityException("tag size is not set");
        }
        if (((f1.d) this.f514h) == null) {
            throw new GeneralSecurityException("hash type is not set");
        }
        if (((f1.d) this.f515i) == null) {
            throw new GeneralSecurityException("variant is not set");
        }
        if (num.intValue() < 16) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 16 bytes", (Integer) this.f512f));
        }
        Integer num2 = (Integer) this.f513g;
        int iIntValue = num2.intValue();
        f1.d dVar = (f1.d) this.f514h;
        if (iIntValue < 10) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", num2));
        }
        if (dVar == f1.d.f3400g) {
            if (iIntValue > 20) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num2));
            }
        } else if (dVar == f1.d.f3401h) {
            if (iIntValue > 28) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num2));
            }
        } else if (dVar == f1.d.f3402i) {
            if (iIntValue > 32) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num2));
            }
        } else if (dVar == f1.d.f3403j) {
            if (iIntValue > 48) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num2));
            }
        } else {
            if (dVar != f1.d.f3404k) {
                throw new GeneralSecurityException("unknown hash type; must be SHA256, SHA384 or SHA512");
            }
            if (iIntValue > 64) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num2));
            }
        }
        return new f1.k(((Integer) this.f512f).intValue(), ((Integer) this.f513g).intValue(), (f1.d) this.f515i, (f1.d) this.f514h);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object d(t2.b r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof J.C0078i
            if (r0 == 0) goto L13
            r0 = r7
            J.i r0 = (J.C0078i) r0
            int r1 = r0.f863l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f863l = r1
            goto L18
        L13:
            J.i r0 = new J.i
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f861j
            s2.a r1 = s2.EnumC0678a.f5389f
            int r2 = r0.f863l
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            I1.C r0 = r0.f860i
            T2.a.R(r7)
            goto L64
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L34:
            I1.C r0 = r0.f860i
            T2.a.R(r7)
            goto L74
        L3a:
            T2.a.R(r7)
            java.lang.Object r7 = r6.f514h
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r2 = r6.f515i
            J.O r2 = (J.O) r2
            if (r7 == 0) goto L67
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L4e
            goto L67
        L4e:
            J.Y r7 = r2.f()
            J.l r4 = new J.l
            r5 = 0
            r4.<init>(r2, r6, r5)
            r0.f860i = r6
            r0.f863l = r3
            java.lang.Object r7 = r7.b(r4, r0)
            if (r7 != r1) goto L63
            return r1
        L63:
            r0 = r6
        L64:
            J.c r7 = (J.C0072c) r7
            goto L76
        L67:
            r0.f860i = r6
            r0.f863l = r4
            r7 = 0
            java.lang.Object r7 = J.O.e(r2, r7, r0)
            if (r7 != r1) goto L73
            return r1
        L73:
            r0 = r6
        L74:
            J.c r7 = (J.C0072c) r7
        L76:
            java.lang.Object r0 = r0.f515i
            J.O r0 = (J.O) r0
            C.k r0 = r0.f807m
            r0.D(r7)
            p2.h r7 = p2.C0638h.f5170a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: I1.C.d(t2.b):java.lang.Object");
    }

    public File f(Context context) {
        ((y1.d) this.f513g).getClass();
        return new File(context.getDir("lib", 0), System.mapLibraryName("flutter"));
    }

    public boolean g(Context context) {
        if (((Boolean) this.f514h) == null) {
            this.f514h = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!((Boolean) this.f513g).booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.f514h).booleanValue();
    }

    @Override // o2.a
    public Object get() {
        return new C0726k((Executor) ((o2.a) this.f512f).get(), (InterfaceC0732d) ((o2.a) this.f513g).get(), (C0719d) ((C0507h) this.f514h).get(), (InterfaceC0745c) ((o2.a) this.f515i).get());
    }

    public boolean h(Context context) {
        if (((Boolean) this.f513g) == null) {
            this.f513g = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
        }
        if (!((Boolean) this.f513g).booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.f513g).booleanValue();
    }

    public void i(String str, Object... objArr) {
        String str2 = String.format(Locale.US, str, objArr);
        if (((C0002c) this.f515i) != null) {
            FlutterJNI.lambda$loadLibrary$0(str2);
        }
    }

    public void j(C0312a c0312a) throws GeneralSecurityException {
        c0312a.getClass();
        e1.p pVar = new e1.p(e1.n.class, c0312a.f3330a);
        HashMap map = (HashMap) this.f513g;
        if (!map.containsKey(pVar)) {
            map.put(pVar, c0312a);
            return;
        }
        C0312a c0312a2 = (C0312a) map.get(pVar);
        if (c0312a2.equals(c0312a) && c0312a.equals(c0312a2)) {
            return;
        }
        throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: " + pVar);
    }

    public void k(C0313b c0313b) throws GeneralSecurityException {
        e1.q qVar = new e1.q(c0313b.f3332a, e1.n.class);
        HashMap map = (HashMap) this.f512f;
        if (!map.containsKey(qVar)) {
            map.put(qVar, c0313b);
            return;
        }
        C0313b c0313b2 = (C0313b) map.get(qVar);
        if (c0313b2.equals(c0313b) && c0313b.equals(c0313b2)) {
            return;
        }
        throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: " + qVar);
    }

    public void l(e1.i iVar) throws GeneralSecurityException {
        iVar.getClass();
        e1.p pVar = new e1.p(e1.o.class, iVar.f3345a);
        HashMap map = (HashMap) this.f515i;
        if (!map.containsKey(pVar)) {
            map.put(pVar, iVar);
            return;
        }
        e1.i iVar2 = (e1.i) map.get(pVar);
        if (iVar2.equals(iVar) && iVar.equals(iVar2)) {
            return;
        }
        throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: " + pVar);
    }

    public void m(e1.j jVar) throws GeneralSecurityException {
        e1.q qVar = new e1.q(jVar.f3346a, e1.o.class);
        HashMap map = (HashMap) this.f514h;
        if (!map.containsKey(qVar)) {
            map.put(qVar, jVar);
            return;
        }
        e1.j jVar2 = (e1.j) map.get(qVar);
        if (jVar2.equals(jVar) && jVar.equals(jVar2)) {
            return;
        }
        throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: " + qVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object n(t2.b r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof J.T
            if (r0 == 0) goto L13
            r0 = r8
            J.T r0 = (J.T) r0
            int r1 = r0.f822m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f822m = r1
            goto L18
        L13:
            J.T r0 = new J.T
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f820k
            s2.a r1 = s2.EnumC0678a.f5389f
            int r2 = r0.f822m
            p2.h r3 = p2.C0638h.f5170a
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L44
            if (r2 == r5) goto L3b
            if (r2 != r4) goto L33
            Q2.a r1 = r0.f819j
            I1.C r0 = r0.f818i
            T2.a.R(r8)     // Catch: java.lang.Throwable -> L31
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
            Q2.a r2 = r0.f819j
            I1.C r5 = r0.f818i
            T2.a.R(r8)
            r8 = r2
            goto L66
        L44:
            T2.a.R(r8)
            java.lang.Object r8 = r7.f513g
            I2.l r8 = (I2.C0056l) r8
            java.lang.Object r8 = r8.E()
            boolean r8 = r8 instanceof I2.M
            if (r8 != 0) goto L54
            return r3
        L54:
            r0.f818i = r7
            java.lang.Object r8 = r7.f512f
            Q2.d r8 = (Q2.d) r8
            r0.f819j = r8
            r0.f822m = r5
            java.lang.Object r2 = r8.c(r0)
            if (r2 != r1) goto L65
            return r1
        L65:
            r5 = r7
        L66:
            java.lang.Object r2 = r5.f513g     // Catch: java.lang.Throwable -> L97
            I2.l r2 = (I2.C0056l) r2     // Catch: java.lang.Throwable -> L97
            java.lang.Object r2 = r2.E()     // Catch: java.lang.Throwable -> L97
            boolean r2 = r2 instanceof I2.M     // Catch: java.lang.Throwable -> L97
            if (r2 != 0) goto L78
            Q2.d r8 = (Q2.d) r8
            r8.e(r6)
            return r3
        L78:
            r0.f818i = r5     // Catch: java.lang.Throwable -> L97
            r0.f819j = r8     // Catch: java.lang.Throwable -> L97
            r0.f822m = r4     // Catch: java.lang.Throwable -> L97
            java.lang.Object r0 = r5.d(r0)     // Catch: java.lang.Throwable -> L97
            if (r0 != r1) goto L85
            return r1
        L85:
            r1 = r8
            r0 = r5
        L87:
            java.lang.Object r8 = r0.f513g     // Catch: java.lang.Throwable -> L31
            I2.l r8 = (I2.C0056l) r8     // Catch: java.lang.Throwable -> L31
            r8.K(r3)     // Catch: java.lang.Throwable -> L31
            Q2.d r1 = (Q2.d) r1
            r1.e(r6)
            return r3
        L94:
            r1 = r8
            r8 = r0
            goto L99
        L97:
            r0 = move-exception
            goto L94
        L99:
            Q2.d r1 = (Q2.d) r1
            r1.e(r6)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: I1.C.n(t2.b):java.lang.Object");
    }

    public void o(Object obj, b2.d dVar) {
        ((b2.g) this.f513g).s((String) this.f512f, ((b2.l) this.f514h).b(obj), dVar == null ? null : new b2.b(this, 0, dVar));
    }

    public void p(b2.c cVar) {
        String str = (String) this.f512f;
        b2.g gVar = (b2.g) this.f513g;
        G0.f fVar = (G0.f) this.f515i;
        if (fVar != null) {
            gVar.b(str, cVar != null ? new C0184a(this, 0, cVar) : null, fVar);
        } else {
            gVar.u(str, cVar != null ? new C0184a(this, 0, cVar) : null);
        }
    }

    public C(e1.r rVar) {
        this.f512f = new HashMap(rVar.f3363a);
        this.f513g = new HashMap(rVar.f3364b);
        this.f514h = new HashMap(rVar.f3365c);
        this.f515i = new HashMap(rVar.f3366d);
    }

    public C(b2.g gVar, String str, b2.l lVar, G0.f fVar) {
        this.f513g = gVar;
        this.f512f = str;
        this.f514h = lVar;
        this.f515i = fVar;
    }

    public C(int i3) {
        switch (i3) {
            case M.k.BYTES_FIELD_NUMBER /* 8 */:
                this.f512f = new HashMap();
                this.f513g = new HashMap();
                this.f514h = new HashMap();
                this.f515i = new HashMap();
                break;
            case 11:
                y1.d dVar = new y1.d(20);
                G0.f fVar = new G0.f(20);
                this.f512f = new HashSet();
                this.f513g = dVar;
                this.f514h = fVar;
                break;
            default:
                this.f512f = null;
                this.f513g = null;
                this.f514h = null;
                this.f515i = new ArrayDeque();
                break;
        }
    }
}
