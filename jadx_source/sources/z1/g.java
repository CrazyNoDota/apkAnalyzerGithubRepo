package z1;

import C.k;
import C0.o;
import C0.r;
import G0.z;
import I1.C0042q;
import M.j;
import R1.C;
import R1.u;
import R1.w;
import T.M;
import T.N;
import W0.i;
import a2.C0125d;
import a2.C0132k;
import a2.EnumC0126e;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import b2.C0184a;
import b2.l;
import b2.m;
import b2.s;
import com.google.android.gms.common.api.Status;
import io.flutter.view.FlutterCallbackInformation;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.security.Key;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.cert.CertificateException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.crypto.Cipher;
import javax.security.auth.x500.X500Principal;
import k.d0;
import kz.oigroup.sapar.R;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class g implements W0.a, W0.c, L2.d, w, m, b2.d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static g f5609i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static g f5610j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f5611f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f5612g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f5613h;

    public /* synthetic */ g(Object obj, int i3, Object obj2) {
        this.f5611f = i3;
        this.f5612g = obj;
        this.f5613h = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0088, code lost:
    
        if (r2 != 8) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int b(z1.g r11, org.json.JSONArray r12) throws org.json.JSONException, java.lang.NoSuchFieldException {
        /*
            r11.getClass()
            r11 = 0
            r0 = r11
            r1 = r0
            r2 = r1
        L7:
            int r3 = r12.length()
            r4 = 2
            r5 = 4
            r6 = 1
            if (r0 >= r3) goto L6b
            java.lang.String r3 = r12.getString(r0)
            int[] r5 = M.j.c(r5)
            int r7 = r5.length
            r8 = r11
        L1a:
            if (r8 >= r7) goto L5f
            r9 = r5[r8]
            r10 = 1
            if (r9 == r10) goto L35
            r10 = 2
            if (r9 == r10) goto L32
            r10 = 3
            if (r9 == r10) goto L2f
            r10 = 4
            if (r9 != r10) goto L2d
            java.lang.String r10 = "DeviceOrientation.landscapeRight"
            goto L37
        L2d:
            r11 = 0
            throw r11
        L2f:
            java.lang.String r10 = "DeviceOrientation.landscapeLeft"
            goto L37
        L32:
            java.lang.String r10 = "DeviceOrientation.portraitDown"
            goto L37
        L35:
            java.lang.String r10 = "DeviceOrientation.portraitUp"
        L37:
            boolean r10 = r10.equals(r3)
            if (r10 == 0) goto L5c
            int r3 = M.j.b(r9)
            if (r3 == 0) goto L54
            if (r3 == r6) goto L51
            if (r3 == r4) goto L4e
            r4 = 3
            if (r3 == r4) goto L4b
            goto L56
        L4b:
            r1 = r1 | 8
            goto L56
        L4e:
            r1 = r1 | 2
            goto L56
        L51:
            r1 = r1 | 4
            goto L56
        L54:
            r1 = r1 | 1
        L56:
            if (r2 != 0) goto L59
            r2 = r1
        L59:
            int r0 = r0 + 1
            goto L7
        L5c:
            int r8 = r8 + 1
            goto L1a
        L5f:
            java.lang.NoSuchFieldException r11 = new java.lang.NoSuchFieldException
            java.lang.String r12 = "No such DeviceOrientation: "
            java.lang.String r12 = A2.h.l(r12, r3)
            r11.<init>(r12)
            throw r11
        L6b:
            if (r1 == 0) goto L8c
            r12 = 8
            r0 = 9
            switch(r1) {
                case 2: goto L8d;
                case 3: goto L84;
                case 4: goto L82;
                case 5: goto L7f;
                case 6: goto L84;
                case 7: goto L84;
                case 8: goto L7d;
                case 9: goto L84;
                case 10: goto L7a;
                case 11: goto L78;
                case 12: goto L84;
                case 13: goto L84;
                case 14: goto L84;
                case 15: goto L75;
                default: goto L74;
            }
        L74:
            goto L8a
        L75:
            r11 = 13
            goto L8d
        L78:
            r11 = r4
            goto L8d
        L7a:
            r11 = 11
            goto L8d
        L7d:
            r11 = r12
            goto L8d
        L7f:
            r11 = 12
            goto L8d
        L82:
            r11 = r0
            goto L8d
        L84:
            if (r2 == r4) goto L8d
            if (r2 == r5) goto L82
            if (r2 == r12) goto L7d
        L8a:
            r11 = r6
            goto L8d
        L8c:
            r11 = -1
        L8d:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: z1.g.b(z1.g, org.json.JSONArray):int");
    }

    public static ArrayList e(g gVar, JSONArray jSONArray) throws JSONException, NoSuchFieldException {
        gVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            String string = jSONArray.getString(i3);
            for (EnumC0126e enumC0126e : EnumC0126e.values()) {
                if (enumC0126e.f2067f.equals(string)) {
                    int iOrdinal = enumC0126e.ordinal();
                    if (iOrdinal == 0) {
                        arrayList.add(EnumC0126e.f2064g);
                    } else if (iOrdinal == 1) {
                        arrayList.add(EnumC0126e.f2065h);
                    }
                }
            }
            throw new NoSuchFieldException(A2.h.l("No such SystemUiOverlay: ", string));
        }
        return arrayList;
    }

    public static int i(g gVar, String str) throws NoSuchFieldException {
        String str2;
        gVar.getClass();
        for (int i3 : j.c(4)) {
            if (i3 == 1) {
                str2 = "SystemUiMode.leanBack";
            } else if (i3 == 2) {
                str2 = "SystemUiMode.immersive";
            } else if (i3 == 3) {
                str2 = "SystemUiMode.immersiveSticky";
            } else {
                if (i3 != 4) {
                    throw null;
                }
                str2 = "SystemUiMode.edgeToEdge";
            }
            if (str2.equals(str)) {
                int iB = j.b(i3);
                if (iB == 0) {
                    return 1;
                }
                if (iB != 1) {
                    return iB != 2 ? 4 : 3;
                }
                return 2;
            }
        }
        throw new NoSuchFieldException(A2.h.l("No such SystemUiMode: ", str));
    }

    public static C0125d j(g gVar, JSONObject jSONObject) {
        gVar.getClass();
        return new C0125d(!jSONObject.isNull("statusBarColor") ? Integer.valueOf(jSONObject.getInt("statusBarColor")) : null, !jSONObject.isNull("statusBarIconBrightness") ? A2.h.a(jSONObject.getString("statusBarIconBrightness")) : 0, !jSONObject.isNull("systemStatusBarContrastEnforced") ? Boolean.valueOf(jSONObject.getBoolean("systemStatusBarContrastEnforced")) : null, !jSONObject.isNull("systemNavigationBarColor") ? Integer.valueOf(jSONObject.getInt("systemNavigationBarColor")) : null, !jSONObject.isNull("systemNavigationBarIconBrightness") ? A2.h.a(jSONObject.getString("systemNavigationBarIconBrightness")) : 0, !jSONObject.isNull("systemNavigationBarDividerColor") ? Integer.valueOf(jSONObject.getInt("systemNavigationBarDividerColor")) : null, jSONObject.isNull("systemNavigationBarContrastEnforced") ? null : Boolean.valueOf(jSONObject.getBoolean("systemNavigationBarContrastEnforced")));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static z1.g k(android.content.Context r5) {
        /*
            java.lang.String r0 = "generatefid.lock"
            r1 = 0
            java.io.File r2 = new java.io.File     // Catch: java.nio.channels.OverlappingFileLockException -> L2f java.lang.Error -> L33 java.io.IOException -> L35
            java.io.File r5 = r5.getFilesDir()     // Catch: java.nio.channels.OverlappingFileLockException -> L2f java.lang.Error -> L33 java.io.IOException -> L35
            r2.<init>(r5, r0)     // Catch: java.nio.channels.OverlappingFileLockException -> L2f java.lang.Error -> L33 java.io.IOException -> L35
            java.io.RandomAccessFile r5 = new java.io.RandomAccessFile     // Catch: java.nio.channels.OverlappingFileLockException -> L2f java.lang.Error -> L33 java.io.IOException -> L35
            java.lang.String r0 = "rw"
            r5.<init>(r2, r0)     // Catch: java.nio.channels.OverlappingFileLockException -> L2f java.lang.Error -> L33 java.io.IOException -> L35
            java.nio.channels.FileChannel r5 = r5.getChannel()     // Catch: java.nio.channels.OverlappingFileLockException -> L2f java.lang.Error -> L33 java.io.IOException -> L35
            java.nio.channels.FileLock r0 = r5.lock()     // Catch: java.nio.channels.OverlappingFileLockException -> L28 java.lang.Error -> L2b java.io.IOException -> L2d
            z1.g r2 = new z1.g     // Catch: java.nio.channels.OverlappingFileLockException -> L22 java.lang.Error -> L24 java.io.IOException -> L26
            r3 = 3
            r2.<init>(r5, r3, r0)     // Catch: java.nio.channels.OverlappingFileLockException -> L22 java.lang.Error -> L24 java.io.IOException -> L26
            return r2
        L22:
            r2 = move-exception
            goto L37
        L24:
            r2 = move-exception
            goto L37
        L26:
            r2 = move-exception
            goto L37
        L28:
            r2 = move-exception
        L29:
            r0 = r1
            goto L37
        L2b:
            r2 = move-exception
            goto L29
        L2d:
            r2 = move-exception
            goto L29
        L2f:
            r2 = move-exception
        L30:
            r5 = r1
            r0 = r5
            goto L37
        L33:
            r2 = move-exception
            goto L30
        L35:
            r2 = move-exception
            goto L30
        L37:
            java.lang.String r3 = "CrossProcessLock"
            java.lang.String r4 = "encountered error while creating and acquiring the lock, ignoring"
            android.util.Log.e(r3, r4, r2)
            if (r0 == 0) goto L43
            r0.release()     // Catch: java.io.IOException -> L43
        L43:
            if (r5 == 0) goto L48
            r5.close()     // Catch: java.io.IOException -> L48
        L48:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: z1.g.k(android.content.Context):z1.g");
    }

    public static HashMap n(String str, int i3, int i4, int i5, int i6) {
        HashMap map = new HashMap();
        map.put("text", str);
        map.put("selectionBase", Integer.valueOf(i3));
        map.put("selectionExtent", Integer.valueOf(i4));
        map.put("composingBase", Integer.valueOf(i5));
        map.put("composingExtent", Integer.valueOf(i6));
        return map;
    }

    public static synchronized g t() {
        try {
            if (f5609i == null) {
                g gVar = new g(0);
                gVar.f5612g = null;
                gVar.f5613h = null;
                f5609i = gVar;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f5609i;
    }

    public MotionEvent A(C c3) {
        PriorityQueue priorityQueue;
        LongSparseArray longSparseArray;
        long j3;
        while (true) {
            priorityQueue = (PriorityQueue) this.f5613h;
            boolean zIsEmpty = priorityQueue.isEmpty();
            longSparseArray = (LongSparseArray) this.f5612g;
            j3 = c3.f1466a;
            if (zIsEmpty || ((Long) priorityQueue.peek()).longValue() >= j3) {
                break;
            }
            longSparseArray.remove(((Long) priorityQueue.poll()).longValue());
        }
        if (!priorityQueue.isEmpty() && ((Long) priorityQueue.peek()).longValue() == j3) {
            priorityQueue.poll();
        }
        MotionEvent motionEvent = (MotionEvent) longSparseArray.get(j3);
        longSparseArray.remove(j3);
        return motionEvent;
    }

    public D1.b B() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(r());
            while (true) {
                try {
                    int i3 = fileInputStream.read(bArr, 0, 16384);
                    if (i3 < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i3);
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String strOptString = jSONObject.optString("Fid", null);
        int iOptInt = jSONObject.optInt("Status", 0);
        String strOptString2 = jSONObject.optString("AuthToken", null);
        String strOptString3 = jSONObject.optString("RefreshToken", null);
        long jOptLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long jOptLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String strOptString4 = jSONObject.optString("FisError", null);
        int i4 = j.c(5)[iOptInt];
        if (i4 == 0) {
            throw new NullPointerException("Null registrationStatus");
        }
        String str = i4 == 0 ? " registrationStatus" : "";
        if (str.isEmpty()) {
            return new D1.b(strOptString, i4, strOptString2, strOptString3, jOptLong2, jOptLong, strOptString4);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public void C() {
        try {
            ((FileLock) this.f5613h).release();
            ((FileChannel) this.f5612g).close();
        } catch (IOException e) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e);
        }
    }

    public void D(Locale locale) {
        Locale.setDefault(locale);
        Context context = (Context) this.f5613h;
        Configuration configuration = context.getResources().getConfiguration();
        configuration.setLocale(locale);
        context.createConfigurationContext(configuration);
    }

    public Key E(byte[] bArr) throws Exception {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        String str = (String) this.f5612g;
        Key key = keyStore.getKey(str, null);
        if (key == null) {
            throw new Exception(A2.h.l("No key found under alias: ", str));
        }
        if (!(key instanceof PrivateKey)) {
            throw new Exception("Not an instance of a PrivateKey");
        }
        Cipher cipherU = u();
        cipherU.init(4, (PrivateKey) key, q());
        return cipherU.unwrap(bArr, "AES", 3);
    }

    public void F(boolean z3, Status status) {
        HashMap map;
        HashMap map2;
        synchronized (((Map) this.f5612g)) {
            map = new HashMap((Map) this.f5612g);
        }
        synchronized (((Map) this.f5613h)) {
            map2 = new HashMap((Map) this.f5613h);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z3 || ((Boolean) entry.getValue()).booleanValue()) {
                entry.getKey().getClass();
                throw new ClassCastException();
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z3 || ((Boolean) entry2.getValue()).booleanValue()) {
                ((i) entry2.getKey()).c(new o(status));
            }
        }
    }

    @Override // R1.w
    public void a(KeyEvent keyEvent, z zVar) {
        int action = keyEvent.getAction();
        if (action != 0 && action != 1) {
            zVar.a(false);
            return;
        }
        Character chA = ((P2.i) this.f5613h).a(keyEvent.getUnicodeChar());
        boolean z3 = action != 0;
        C0042q c0042q = new C0042q(5, zVar);
        K1.c cVar = (K1.c) this.f5612g;
        HashMap map = new HashMap();
        map.put("type", z3 ? "keyup" : "keydown");
        map.put("keymap", "android");
        map.put("flags", Integer.valueOf(keyEvent.getFlags()));
        map.put("plainCodePoint", Integer.valueOf(keyEvent.getUnicodeChar(0)));
        map.put("codePoint", Integer.valueOf(keyEvent.getUnicodeChar()));
        map.put("keyCode", Integer.valueOf(keyEvent.getKeyCode()));
        map.put("scanCode", Integer.valueOf(keyEvent.getScanCode()));
        map.put("metaState", Integer.valueOf(keyEvent.getMetaState()));
        map.put("character", chA.toString());
        map.put("source", Integer.valueOf(keyEvent.getSource()));
        map.put("deviceId", Integer.valueOf(keyEvent.getDeviceId()));
        map.put("repeatCount", Integer.valueOf(keyEvent.getRepeatCount()));
        ((I1.C) cVar.f970g).o(map, new C0042q(6, c0042q));
    }

    @Override // W0.c
    public void c(W0.h hVar) {
        ((Map) ((g) this.f5613h).f5613h).remove((i) this.f5612g);
    }

    @Override // b2.d
    public void f(Object obj) {
        switch (this.f5611f) {
            case 27:
                C0.d dVar = (C0.d) this.f5613h;
                ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) dVar.f116h;
                C0132k c0132k = (C0132k) this.f5612g;
                concurrentLinkedQueue.remove(c0132k);
                if (!((ConcurrentLinkedQueue) dVar.f116h).isEmpty()) {
                    Log.e("SettingsChannel", "The queue becomes empty after removing config generation " + String.valueOf(c0132k.f2100a));
                }
                break;
            default:
                ((T1.g) this.f5612g).a(((l) ((I1.C) ((C0184a) this.f5613h).f2768h).f514h).b(obj));
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    @Override // L2.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object g(L2.e r7, r2.InterfaceC0670d r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z1.g.g(L2.e, r2.d):java.lang.Object");
    }

    @Override // b2.m
    public void h(C0184a c0184a, M1.c cVar) {
        k kVar = (k) this.f5613h;
        if (((C0.d) kVar.f99g) == null) {
            cVar.b((Map) this.f5612g);
            return;
        }
        String str = (String) c0184a.f2767g;
        str.getClass();
        if (!str.equals("getKeyboardState")) {
            cVar.c();
            return;
        }
        try {
            this.f5612g = Collections.unmodifiableMap(((u) ((w[]) ((C0.d) kVar.f99g).f116h)[0]).f1558g);
        } catch (IllegalStateException e) {
            cVar.a("error", e.getMessage(), null);
        }
        cVar.b((Map) this.f5612g);
    }

    public void l(Object obj, String str) {
        ((ArrayList) this.f5612g).add(str + "=" + String.valueOf(obj));
    }

    @Override // W0.a
    public Object m(W0.h hVar) {
        Bundle bundle;
        C0.a aVar = (C0.a) this.f5612g;
        aVar.getClass();
        return (hVar.f() && (bundle = (Bundle) hVar.c()) != null && bundle.containsKey("google.messenger")) ? aVar.b((Bundle) this.f5613h).k(r.f149f, C0.b.f110g) : hVar;
    }

    public String o() {
        return ((Context) this.f5613h).getPackageName() + ".FlutterSecureStoragePluginKey";
    }

    public View p(int i3, int i4, int i5, int i6) {
        N n3 = (N) this.f5612g;
        int iK = n3.k();
        int iJ = n3.j();
        int i7 = i4 > i3 ? 1 : -1;
        View view = null;
        while (i3 != i4) {
            View viewI = n3.i(i3);
            int iQ = n3.q(viewI);
            int iN = n3.n(viewI);
            M m3 = (M) this.f5613h;
            m3.f1717b = iK;
            m3.f1718c = iJ;
            m3.f1719d = iQ;
            m3.e = iN;
            if (i5 != 0) {
                m3.f1716a = i5;
                if (m3.a()) {
                    return viewI;
                }
            }
            if (i6 != 0) {
                m3.f1716a = i6;
                if (m3.a()) {
                    view = viewI;
                }
            }
            i3 += i7;
        }
        return view;
    }

    public AlgorithmParameterSpec q() {
        return null;
    }

    public File r() {
        if (((File) this.f5612g) == null) {
            synchronized (this) {
                try {
                    if (((File) this.f5612g) == null) {
                        m1.g gVar = (m1.g) this.f5613h;
                        gVar.a();
                        this.f5612g = new File(gVar.f4863a.getFilesDir(), "PersistedInstallation." + ((m1.g) this.f5613h).f() + ".json");
                    }
                } finally {
                }
            }
        }
        return (File) this.f5612g;
    }

    public List s() {
        ArrayList arrayList;
        if (((ArrayList) this.f5612g).isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (((ArrayList) this.f5612g)) {
            arrayList = new ArrayList((ArrayList) this.f5612g);
        }
        return arrayList;
    }

    public String toString() {
        switch (this.f5611f) {
            case 9:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.f5613h.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = (ArrayList) this.f5612g;
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    sb.append((String) arrayList.get(i3));
                    if (i3 < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            case 20:
                StringBuilder sb2 = new StringBuilder("DartCallback( bundle path: ");
                sb2.append((String) this.f5612g);
                sb2.append(", library path: ");
                FlutterCallbackInformation flutterCallbackInformation = (FlutterCallbackInformation) this.f5613h;
                sb2.append(flutterCallbackInformation.callbackLibraryPath);
                sb2.append(", function: ");
                return d0.c(sb2, flutterCallbackInformation.callbackName, " )");
            default:
                return super.toString();
        }
    }

    public Cipher u() {
        return Cipher.getInstance("RSA/ECB/PKCS1Padding", "AndroidKeyStoreBCWorkaround");
    }

    public String v(String str) {
        String str2 = (String) this.f5613h;
        Resources resources = (Resources) this.f5612g;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    public boolean w(Context context) {
        if (((Boolean) this.f5613h) == null) {
            this.f5613h = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!((Boolean) this.f5612g).booleanValue() && Log.isLoggable("FirebaseInstanceId", 3)) {
            Log.d("FirebaseInstanceId", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.f5613h).booleanValue();
    }

    public boolean x(Context context) {
        if (((Boolean) this.f5612g) == null) {
            this.f5612g = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
        }
        if (!((Boolean) this.f5612g).booleanValue() && Log.isLoggable("FirebaseInstanceId", 3)) {
            Log.d("FirebaseInstanceId", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.f5612g).booleanValue();
    }

    public void y(D1.b bVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", bVar.f217a);
            jSONObject.put("Status", j.b(bVar.f218b));
            jSONObject.put("AuthToken", bVar.f219c);
            jSONObject.put("RefreshToken", bVar.f220d);
            jSONObject.put("TokenCreationEpochInSecs", bVar.f221f);
            jSONObject.put("ExpiresInSecs", bVar.e);
            jSONObject.put("FisError", bVar.f222g);
            m1.g gVar = (m1.g) this.f5613h;
            gVar.a();
            File fileCreateTempFile = File.createTempFile("PersistedInstallation", "tmp", gVar.f4863a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (fileCreateTempFile.renameTo(r())) {
            } else {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public KeyGenParameterSpec z(Calendar calendar, Calendar calendar2) {
        String str = (String) this.f5612g;
        return new KeyGenParameterSpec.Builder(str, 3).setCertificateSubject(new X500Principal(A2.h.l("CN=", str))).setDigests("SHA-256").setBlockModes("ECB").setEncryptionPaddings("PKCS1Padding").setCertificateSerialNumber(BigInteger.valueOf(1L)).setCertificateNotBefore(calendar.getTime()).setCertificateNotAfter(calendar2.getTime()).build();
    }

    public /* synthetic */ g(Object obj, Object obj2, int i3, boolean z3) {
        this.f5611f = i3;
        this.f5613h = obj;
        this.f5612g = obj2;
    }

    public g(I0.b bVar, y1.d dVar) {
        this.f5611f = 5;
        this.f5613h = "ClientTelemetry.API";
        this.f5612g = bVar;
    }

    public g(Context context, int i3) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        this.f5611f = i3;
        switch (i3) {
            case 15:
                this.f5613h = context;
                String strO = o();
                this.f5612g = strO;
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                keyStore.load(null);
                if (keyStore.getKey(strO, null) == null) {
                    Locale locale = Locale.getDefault();
                    try {
                        D(Locale.ENGLISH);
                        Calendar calendar = Calendar.getInstance();
                        Calendar calendar2 = Calendar.getInstance();
                        calendar2.add(1, 25);
                        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
                        keyPairGenerator.initialize(z(calendar, calendar2));
                        keyPairGenerator.generateKeyPair();
                        return;
                    } finally {
                        D(locale);
                    }
                }
                return;
            default:
                G0.o.f(context);
                Resources resources = context.getResources();
                this.f5612g = resources;
                this.f5613h = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
                return;
        }
    }

    public g(IBinder iBinder) throws RemoteException {
        boolean z3;
        this.f5611f = 1;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        boolean z4 = true;
        if (interfaceDescriptor != "android.os.IMessenger") {
            z3 = false;
            if (interfaceDescriptor == null) {
                z4 = false;
            } else if (interfaceDescriptor.equals("android.os.IMessenger")) {
            }
            z3 = z4;
        } else {
            z3 = z4;
        }
        if (z3) {
            this.f5612g = new Messenger(iBinder);
            this.f5613h = null;
        } else {
            if (interfaceDescriptor != "com.google.android.gms.iid.IMessengerCompat" && (interfaceDescriptor == null || !interfaceDescriptor.equals("com.google.android.gms.iid.IMessengerCompat"))) {
                Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
                throw new RemoteException();
            }
            this.f5613h = new C0.h(iBinder);
            this.f5612g = null;
        }
    }

    public /* synthetic */ g(Object obj) {
        this.f5611f = 9;
        this.f5613h = obj;
        this.f5612g = new ArrayList();
    }

    public g(K1.c cVar) {
        this.f5611f = 17;
        this.f5613h = new P2.i();
        this.f5612g = cVar;
    }

    public g(k kVar) {
        this.f5611f = 21;
        this.f5613h = kVar;
        this.f5612g = new HashMap();
    }

    public g(int i3) {
        this.f5611f = i3;
        switch (i3) {
            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                this.f5612g = Collections.synchronizedMap(new WeakHashMap());
                this.f5613h = Collections.synchronizedMap(new WeakHashMap());
                break;
            case 11:
                D0.d dVar = D0.d.f193c;
                this.f5612g = new SparseIntArray();
                this.f5613h = dVar;
                break;
            case 16:
                this.f5612g = new ArrayList();
                this.f5613h = new HashMap();
                new HashMap();
                break;
            case 18:
                this.f5612g = new LongSparseArray();
                this.f5613h = new PriorityQueue();
                break;
        }
    }

    public g(T1.b bVar, int i3) {
        this.f5611f = i3;
        switch (i3) {
            case 23:
                K1.c cVar = new K1.c(22, this);
                C0.d dVar = new C0.d(bVar, "flutter/platform", b2.k.f2777a, 19);
                this.f5612g = dVar;
                dVar.P(cVar);
                break;
            case 24:
                K1.c cVar2 = new K1.c(23, this);
                C0.d dVar2 = new C0.d(bVar, "flutter/platform_views_2", s.f2781a, 19);
                this.f5612g = dVar2;
                dVar2.P(cVar2);
                break;
            case 25:
                k kVar = new k(22, this);
                C0.d dVar3 = new C0.d(bVar, "flutter/platform_views", s.f2781a, 19);
                this.f5612g = dVar3;
                dVar3.P(kVar);
                break;
            case 26:
            case 27:
            default:
                K1.c cVar3 = new K1.c(20, this);
                C0.d dVar4 = new C0.d(bVar, "flutter/localization", b2.k.f2777a, 19);
                this.f5612g = dVar4;
                dVar4.P(cVar3);
                break;
            case 28:
                K1.c cVar4 = new K1.c(28, this);
                C0.d dVar5 = new C0.d(bVar, "flutter/textinput", b2.k.f2777a, 19);
                this.f5612g = dVar5;
                dVar5.P(cVar4);
                break;
        }
    }

    public g(m1.g gVar) {
        this.f5611f = 4;
        this.f5613h = gVar;
    }

    public g(T1.b bVar, PackageManager packageManager) {
        this.f5611f = 26;
        k kVar = new k(23, this);
        this.f5612g = packageManager;
        new C0.d(bVar, "flutter/processtext", s.f2781a, 19).P(kVar);
    }

    public g(N n3) {
        this.f5611f = 19;
        this.f5612g = n3;
        M m3 = new M();
        m3.f1716a = 0;
        this.f5613h = m3;
    }

    public g(AssetManager assetManager, String str, FlutterCallbackInformation flutterCallbackInformation) {
        this.f5611f = 20;
        this.f5612g = str;
        this.f5613h = flutterCallbackInformation;
    }
}
