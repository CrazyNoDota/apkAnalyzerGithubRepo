package p183z1;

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
import kz.oigroup.sapar.R;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p003A2.AbstractC0010h;
import p008C.C0087k;
import p009C0.C0095a;
import p009C0.C0096b;
import p009C0.C0098d;
import p009C0.C0102h;
import p009C0.C0109o;
import p009C0.ExecutorC0112r;
import p013D0.C0133d;
import p014D1.C0146b;
import p024G0.AbstractC0223o;
import p024G0.C0234z;
import p032I0.C0266b;
import p033I1.C0271C;
import p033I1.C0304q;
import p040K1.C0448c;
import p044L2.InterfaceC0483d;
import p045M.AbstractC0509j;
import p045M.C0510k;
import p047M1.C0515c;
import p059P2.C0614i;
import p066R1.C0650C;
import p066R1.C0674u;
import p066R1.InterfaceC0676w;
import p071T.C0732M;
import p071T.InterfaceC0733N;
import p073T1.C0765b;
import p073T1.C0770g;
import p081W0.AbstractC0804h;
import p081W0.C0805i;
import p081W0.InterfaceC0797a;
import p081W0.InterfaceC0799c;
import p094a2.C0878d;
import p094a2.C0885k;
import p094a2.EnumC0879e;
import p098b2.C1024a;
import p098b2.C1034k;
import p098b2.C1042s;
import p098b2.InterfaceC1027d;
import p098b2.InterfaceC1035l;
import p098b2.InterfaceC1036m;
import p128k.AbstractC1664d0;
import p137m1.C1825g;
import p180y1.C2169d;

/* JADX INFO: renamed from: z1.g */
/* JADX INFO: loaded from: classes.dex */
public class C2186g implements InterfaceC0797a, InterfaceC0799c, InterfaceC0483d, InterfaceC0676w, InterfaceC1036m, InterfaceC1027d {

    /* JADX INFO: renamed from: i */
    public static C2186g f5873i;

    /* JADX INFO: renamed from: j */
    public static C2186g f5874j;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f5875f;

    /* JADX INFO: renamed from: g */
    public Object f5876g;

    /* JADX INFO: renamed from: h */
    public Object f5877h;

    public /* synthetic */ C2186g(Object obj, int i3, Object obj2) {
        this.f5875f = i3;
        this.f5876g = obj;
        this.f5877h = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0088, code lost:
    
        if (r2 != 8) goto L53;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int m4027b(p183z1.C2186g r11, org.json.JSONArray r12) throws org.json.JSONException, java.lang.NoSuchFieldException {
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
            int[] r5 = p045M.AbstractC0509j.m990c(r5)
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
            int r3 = p045M.AbstractC0509j.m989b(r9)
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
            java.lang.String r12 = p003A2.AbstractC0010h.m17l(r12, r3)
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
        throw new UnsupportedOperationException("Method not decompiled: p183z1.C2186g.m4027b(z1.g, org.json.JSONArray):int");
    }

    /* JADX INFO: renamed from: e */
    public static ArrayList m4028e(C2186g c2186g, JSONArray jSONArray) throws JSONException, NoSuchFieldException {
        c2186g.getClass();
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            String string = jSONArray.getString(i3);
            for (EnumC0879e enumC0879e : EnumC0879e.values()) {
                if (enumC0879e.f2167f.equals(string)) {
                    int iOrdinal = enumC0879e.ordinal();
                    if (iOrdinal == 0) {
                        arrayList.add(EnumC0879e.f2164g);
                    } else if (iOrdinal == 1) {
                        arrayList.add(EnumC0879e.f2165h);
                    }
                }
            }
            throw new NoSuchFieldException(AbstractC0010h.m17l("No such SystemUiOverlay: ", string));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public static int m4029i(C2186g c2186g, String str) throws NoSuchFieldException {
        String str2;
        c2186g.getClass();
        for (int i3 : AbstractC0509j.m990c(4)) {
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
                int iM989b = AbstractC0509j.m989b(i3);
                if (iM989b == 0) {
                    return 1;
                }
                if (iM989b != 1) {
                    return iM989b != 2 ? 4 : 3;
                }
                return 2;
            }
        }
        throw new NoSuchFieldException(AbstractC0010h.m17l("No such SystemUiMode: ", str));
    }

    /* JADX INFO: renamed from: j */
    public static C0878d m4030j(C2186g c2186g, JSONObject jSONObject) {
        c2186g.getClass();
        return new C0878d(!jSONObject.isNull("statusBarColor") ? Integer.valueOf(jSONObject.getInt("statusBarColor")) : null, !jSONObject.isNull("statusBarIconBrightness") ? AbstractC0010h.m6a(jSONObject.getString("statusBarIconBrightness")) : 0, !jSONObject.isNull("systemStatusBarContrastEnforced") ? Boolean.valueOf(jSONObject.getBoolean("systemStatusBarContrastEnforced")) : null, !jSONObject.isNull("systemNavigationBarColor") ? Integer.valueOf(jSONObject.getInt("systemNavigationBarColor")) : null, !jSONObject.isNull("systemNavigationBarIconBrightness") ? AbstractC0010h.m6a(jSONObject.getString("systemNavigationBarIconBrightness")) : 0, !jSONObject.isNull("systemNavigationBarDividerColor") ? Integer.valueOf(jSONObject.getInt("systemNavigationBarDividerColor")) : null, jSONObject.isNull("systemNavigationBarContrastEnforced") ? null : Boolean.valueOf(jSONObject.getBoolean("systemNavigationBarContrastEnforced")));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p183z1.C2186g m4031k(android.content.Context r5) {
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
        throw new UnsupportedOperationException("Method not decompiled: p183z1.C2186g.m4031k(android.content.Context):z1.g");
    }

    /* JADX INFO: renamed from: n */
    public static HashMap m4032n(String str, int i3, int i4, int i5, int i6) {
        HashMap map = new HashMap();
        map.put("text", str);
        map.put("selectionBase", Integer.valueOf(i3));
        map.put("selectionExtent", Integer.valueOf(i4));
        map.put("composingBase", Integer.valueOf(i5));
        map.put("composingExtent", Integer.valueOf(i6));
        return map;
    }

    /* JADX INFO: renamed from: t */
    public static synchronized C2186g m4033t() {
        try {
            if (f5873i == null) {
                C2186g c2186g = new C2186g(0);
                c2186g.f5876g = null;
                c2186g.f5877h = null;
                f5873i = c2186g;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f5873i;
    }

    /* JADX INFO: renamed from: A */
    public MotionEvent m4034A(C0650C c0650c) {
        PriorityQueue priorityQueue;
        LongSparseArray longSparseArray;
        long j3;
        while (true) {
            priorityQueue = (PriorityQueue) this.f5877h;
            boolean zIsEmpty = priorityQueue.isEmpty();
            longSparseArray = (LongSparseArray) this.f5876g;
            j3 = c0650c.f1528a;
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

    /* JADX INFO: renamed from: B */
    public C0146b m4035B() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(m4042r());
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
        int i4 = AbstractC0509j.m990c(5)[iOptInt];
        if (i4 == 0) {
            throw new NullPointerException("Null registrationStatus");
        }
        String str = i4 == 0 ? " registrationStatus" : "";
        if (str.isEmpty()) {
            return new C0146b(strOptString, i4, strOptString2, strOptString3, jOptLong2, jOptLong, strOptString4);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    /* JADX INFO: renamed from: C */
    public void m4036C() {
        try {
            ((FileLock) this.f5877h).release();
            ((FileChannel) this.f5876g).close();
        } catch (IOException e) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e);
        }
    }

    /* JADX INFO: renamed from: D */
    public void m4037D(Locale locale) {
        Locale.setDefault(locale);
        Context context = (Context) this.f5877h;
        Configuration configuration = context.getResources().getConfiguration();
        configuration.setLocale(locale);
        context.createConfigurationContext(configuration);
    }

    /* JADX INFO: renamed from: E */
    public Key m4038E(byte[] bArr) throws Exception {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        String str = (String) this.f5876g;
        Key key = keyStore.getKey(str, null);
        if (key == null) {
            throw new Exception(AbstractC0010h.m17l("No key found under alias: ", str));
        }
        if (!(key instanceof PrivateKey)) {
            throw new Exception("Not an instance of a PrivateKey");
        }
        Cipher cipherMo1078u = mo1078u();
        cipherMo1078u.init(4, (PrivateKey) key, mo1077q());
        return cipherMo1078u.unwrap(bArr, "AES", 3);
    }

    /* JADX INFO: renamed from: F */
    public void m4039F(boolean z3, Status status) {
        HashMap map;
        HashMap map2;
        synchronized (((Map) this.f5876g)) {
            map = new HashMap((Map) this.f5876g);
        }
        synchronized (((Map) this.f5877h)) {
            map2 = new HashMap((Map) this.f5877h);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z3 || ((Boolean) entry.getValue()).booleanValue()) {
                entry.getKey().getClass();
                throw new ClassCastException();
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z3 || ((Boolean) entry2.getValue()).booleanValue()) {
                ((C0805i) entry2.getKey()).m1496c(new C0109o(status));
            }
        }
    }

    @Override // p066R1.InterfaceC0676w
    /* JADX INFO: renamed from: a */
    public void mo1255a(KeyEvent keyEvent, C0234z c0234z) {
        int action = keyEvent.getAction();
        if (action != 0 && action != 1) {
            c0234z.m654a(false);
            return;
        }
        Character chM1171a = ((C0614i) this.f5877h).m1171a(keyEvent.getUnicodeChar());
        boolean z3 = action != 0;
        C0304q c0304q = new C0304q(5, c0234z);
        C0448c c0448c = (C0448c) this.f5876g;
        HashMap map = new HashMap();
        map.put("type", z3 ? "keyup" : "keydown");
        map.put("keymap", "android");
        map.put("flags", Integer.valueOf(keyEvent.getFlags()));
        map.put("plainCodePoint", Integer.valueOf(keyEvent.getUnicodeChar(0)));
        map.put("codePoint", Integer.valueOf(keyEvent.getUnicodeChar()));
        map.put("keyCode", Integer.valueOf(keyEvent.getKeyCode()));
        map.put("scanCode", Integer.valueOf(keyEvent.getScanCode()));
        map.put("metaState", Integer.valueOf(keyEvent.getMetaState()));
        map.put("character", chM1171a.toString());
        map.put("source", Integer.valueOf(keyEvent.getSource()));
        map.put("deviceId", Integer.valueOf(keyEvent.getDeviceId()));
        map.put("repeatCount", Integer.valueOf(keyEvent.getRepeatCount()));
        ((C0271C) c0448c.f1015g).m699o(map, new C0304q(6, c0304q));
    }

    @Override // p081W0.InterfaceC0799c
    /* JADX INFO: renamed from: c */
    public void mo428c(AbstractC0804h abstractC0804h) {
        ((Map) ((C2186g) this.f5877h).f5877h).remove((C0805i) this.f5876g);
    }

    @Override // p098b2.InterfaceC1027d
    /* JADX INFO: renamed from: f */
    public void mo747f(Object obj) {
        switch (this.f5875f) {
            case 27:
                C0098d c0098d = (C0098d) this.f5877h;
                ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) c0098d.f125h;
                C0885k c0885k = (C0885k) this.f5876g;
                concurrentLinkedQueue.remove(c0885k);
                if (!((ConcurrentLinkedQueue) c0098d.f125h).isEmpty()) {
                    Log.e("SettingsChannel", "The queue becomes empty after removing config generation " + String.valueOf(c0885k.f2203a));
                }
                break;
            default:
                ((C0770g) this.f5876g).mo1254a(((InterfaceC1035l) ((C0271C) ((C1024a) this.f5877h).f2903h).f548h).mo2240b(obj));
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    @Override // p044L2.InterfaceC0483d
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo384g(p044L2.InterfaceC0484e r7, p157r2.InterfaceC2042d r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p183z1.C2186g.mo384g(L2.e, r2.d):java.lang.Object");
    }

    @Override // p098b2.InterfaceC1036m
    /* JADX INFO: renamed from: h */
    public void mo385h(C1024a c1024a, C0515c c0515c) {
        C0087k c0087k = (C0087k) this.f5877h;
        if (((C0098d) c0087k.f107g) == null) {
            c0515c.mo1061b((Map) this.f5876g);
            return;
        }
        String str = (String) c1024a.f2902g;
        str.getClass();
        if (!str.equals("getKeyboardState")) {
            c0515c.mo1062c();
            return;
        }
        try {
            this.f5876g = Collections.unmodifiableMap(((C0674u) ((InterfaceC0676w[]) ((C0098d) c0087k.f107g).f125h)[0]).f1625g);
        } catch (IllegalStateException e) {
            c0515c.mo1060a("error", e.getMessage(), null);
        }
        c0515c.mo1061b((Map) this.f5876g);
    }

    /* JADX INFO: renamed from: l */
    public void m4040l(Object obj, String str) {
        ((ArrayList) this.f5876g).add(str + "=" + String.valueOf(obj));
    }

    @Override // p081W0.InterfaceC0797a
    /* JADX INFO: renamed from: m */
    public Object mo156m(AbstractC0804h abstractC0804h) {
        Bundle bundle;
        C0095a c0095a = (C0095a) this.f5876g;
        c0095a.getClass();
        return (abstractC0804h.mo1493f() && (bundle = (Bundle) abstractC0804h.mo1490c()) != null && bundle.containsKey("google.messenger")) ? c0095a.m404b((Bundle) this.f5877h).m1504k(ExecutorC0112r.f160f, C0096b.f119g) : abstractC0804h;
    }

    /* JADX INFO: renamed from: o */
    public String mo1076o() {
        return ((Context) this.f5877h).getPackageName() + ".FlutterSecureStoragePluginKey";
    }

    /* JADX INFO: renamed from: p */
    public View m4041p(int i3, int i4, int i5, int i6) {
        InterfaceC0733N interfaceC0733N = (InterfaceC0733N) this.f5876g;
        int iMo388k = interfaceC0733N.mo388k();
        int iMo387j = interfaceC0733N.mo387j();
        int i7 = i4 > i3 ? 1 : -1;
        View view = null;
        while (i3 != i4) {
            View viewMo386i = interfaceC0733N.mo386i(i3);
            int iMo394q = interfaceC0733N.mo394q(viewMo386i);
            int iMo391n = interfaceC0733N.mo391n(viewMo386i);
            C0732M c0732m = (C0732M) this.f5877h;
            c0732m.f1796b = iMo388k;
            c0732m.f1797c = iMo387j;
            c0732m.f1798d = iMo394q;
            c0732m.f1799e = iMo391n;
            if (i5 != 0) {
                c0732m.f1795a = i5;
                if (c0732m.m1347a()) {
                    return viewMo386i;
                }
            }
            if (i6 != 0) {
                c0732m.f1795a = i6;
                if (c0732m.m1347a()) {
                    view = viewMo386i;
                }
            }
            i3 += i7;
        }
        return view;
    }

    /* JADX INFO: renamed from: q */
    public AlgorithmParameterSpec mo1077q() {
        return null;
    }

    /* JADX INFO: renamed from: r */
    public File m4042r() {
        if (((File) this.f5876g) == null) {
            synchronized (this) {
                try {
                    if (((File) this.f5876g) == null) {
                        C1825g c1825g = (C1825g) this.f5877h;
                        c1825g.m3742a();
                        this.f5876g = new File(c1825g.f5092a.getFilesDir(), "PersistedInstallation." + ((C1825g) this.f5877h).m3744f() + ".json");
                    }
                } finally {
                }
            }
        }
        return (File) this.f5876g;
    }

    /* JADX INFO: renamed from: s */
    public List m4043s() {
        ArrayList arrayList;
        if (((ArrayList) this.f5876g).isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (((ArrayList) this.f5876g)) {
            arrayList = new ArrayList((ArrayList) this.f5876g);
        }
        return arrayList;
    }

    public String toString() {
        switch (this.f5875f) {
            case 9:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.f5877h.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = (ArrayList) this.f5876g;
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
                sb2.append((String) this.f5876g);
                sb2.append(", library path: ");
                FlutterCallbackInformation flutterCallbackInformation = (FlutterCallbackInformation) this.f5877h;
                sb2.append(flutterCallbackInformation.callbackLibraryPath);
                sb2.append(", function: ");
                return AbstractC1664d0.m3553c(sb2, flutterCallbackInformation.callbackName, " )");
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public Cipher mo1078u() {
        return Cipher.getInstance("RSA/ECB/PKCS1Padding", "AndroidKeyStoreBCWorkaround");
    }

    /* JADX INFO: renamed from: v */
    public String m4044v(String str) {
        String str2 = (String) this.f5877h;
        Resources resources = (Resources) this.f5876g;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    /* JADX INFO: renamed from: w */
    public boolean m4045w(Context context) {
        if (((Boolean) this.f5877h) == null) {
            this.f5877h = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!((Boolean) this.f5876g).booleanValue() && Log.isLoggable("FirebaseInstanceId", 3)) {
            Log.d("FirebaseInstanceId", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.f5877h).booleanValue();
    }

    /* JADX INFO: renamed from: x */
    public boolean m4046x(Context context) {
        if (((Boolean) this.f5876g) == null) {
            this.f5876g = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
        }
        if (!((Boolean) this.f5876g).booleanValue() && Log.isLoggable("FirebaseInstanceId", 3)) {
            Log.d("FirebaseInstanceId", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.f5876g).booleanValue();
    }

    /* JADX INFO: renamed from: y */
    public void m4047y(C0146b c0146b) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", c0146b.f232a);
            jSONObject.put("Status", AbstractC0509j.m989b(c0146b.f233b));
            jSONObject.put("AuthToken", c0146b.f234c);
            jSONObject.put("RefreshToken", c0146b.f235d);
            jSONObject.put("TokenCreationEpochInSecs", c0146b.f237f);
            jSONObject.put("ExpiresInSecs", c0146b.f236e);
            jSONObject.put("FisError", c0146b.f238g);
            C1825g c1825g = (C1825g) this.f5877h;
            c1825g.m3742a();
            File fileCreateTempFile = File.createTempFile("PersistedInstallation", "tmp", c1825g.f5092a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (fileCreateTempFile.renameTo(m4042r())) {
            } else {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: z */
    public KeyGenParameterSpec mo1079z(Calendar calendar, Calendar calendar2) {
        String str = (String) this.f5876g;
        return new KeyGenParameterSpec.Builder(str, 3).setCertificateSubject(new X500Principal(AbstractC0010h.m17l("CN=", str))).setDigests("SHA-256").setBlockModes("ECB").setEncryptionPaddings("PKCS1Padding").setCertificateSerialNumber(BigInteger.valueOf(1L)).setCertificateNotBefore(calendar.getTime()).setCertificateNotAfter(calendar2.getTime()).build();
    }

    public /* synthetic */ C2186g(Object obj, Object obj2, int i3, boolean z3) {
        this.f5875f = i3;
        this.f5877h = obj;
        this.f5876g = obj2;
    }

    public C2186g(C0266b c0266b, C2169d c2169d) {
        this.f5875f = 5;
        this.f5877h = "ClientTelemetry.API";
        this.f5876g = c0266b;
    }

    public C2186g(Context context, int i3) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        this.f5875f = i3;
        switch (i3) {
            case 15:
                this.f5877h = context;
                String strMo1076o = mo1076o();
                this.f5876g = strMo1076o;
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                keyStore.load(null);
                if (keyStore.getKey(strMo1076o, null) == null) {
                    Locale locale = Locale.getDefault();
                    try {
                        m4037D(Locale.ENGLISH);
                        Calendar calendar = Calendar.getInstance();
                        Calendar calendar2 = Calendar.getInstance();
                        calendar2.add(1, 25);
                        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
                        keyPairGenerator.initialize(mo1079z(calendar, calendar2));
                        keyPairGenerator.generateKeyPair();
                        return;
                    } finally {
                        m4037D(locale);
                    }
                }
                return;
            default:
                AbstractC0223o.m636f(context);
                Resources resources = context.getResources();
                this.f5876g = resources;
                this.f5877h = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
                return;
        }
    }

    public C2186g(IBinder iBinder) throws RemoteException {
        boolean z3;
        this.f5875f = 1;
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
            this.f5876g = new Messenger(iBinder);
            this.f5877h = null;
        } else {
            if (interfaceDescriptor != "com.google.android.gms.iid.IMessengerCompat" && (interfaceDescriptor == null || !interfaceDescriptor.equals("com.google.android.gms.iid.IMessengerCompat"))) {
                Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
                throw new RemoteException();
            }
            this.f5877h = new C0102h(iBinder);
            this.f5876g = null;
        }
    }

    public /* synthetic */ C2186g(Object obj) {
        this.f5875f = 9;
        this.f5877h = obj;
        this.f5876g = new ArrayList();
    }

    public C2186g(C0448c c0448c) {
        this.f5875f = 17;
        this.f5877h = new C0614i();
        this.f5876g = c0448c;
    }

    public C2186g(C0087k c0087k) {
        this.f5875f = 21;
        this.f5877h = c0087k;
        this.f5876g = new HashMap();
    }

    public C2186g(int i3) {
        this.f5875f = i3;
        switch (i3) {
            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                this.f5876g = Collections.synchronizedMap(new WeakHashMap());
                this.f5877h = Collections.synchronizedMap(new WeakHashMap());
                break;
            case 11:
                C0133d c0133d = C0133d.f206c;
                this.f5876g = new SparseIntArray();
                this.f5877h = c0133d;
                break;
            case 16:
                this.f5876g = new ArrayList();
                this.f5877h = new HashMap();
                new HashMap();
                break;
            case 18:
                this.f5876g = new LongSparseArray();
                this.f5877h = new PriorityQueue();
                break;
        }
    }

    public C2186g(C0765b c0765b, int i3) {
        this.f5875f = i3;
        switch (i3) {
            case 23:
                C0448c c0448c = new C0448c(22, this);
                C0098d c0098d = new C0098d(c0765b, "flutter/platform", C1034k.f2912a, 19);
                this.f5876g = c0098d;
                c0098d.m423P(c0448c);
                break;
            case 24:
                C0448c c0448c2 = new C0448c(23, this);
                C0098d c0098d2 = new C0098d(c0765b, "flutter/platform_views_2", C1042s.f2916a, 19);
                this.f5876g = c0098d2;
                c0098d2.m423P(c0448c2);
                break;
            case 25:
                C0087k c0087k = new C0087k(22, this);
                C0098d c0098d3 = new C0098d(c0765b, "flutter/platform_views", C1042s.f2916a, 19);
                this.f5876g = c0098d3;
                c0098d3.m423P(c0087k);
                break;
            case 26:
            case 27:
            default:
                C0448c c0448c3 = new C0448c(20, this);
                C0098d c0098d4 = new C0098d(c0765b, "flutter/localization", C1034k.f2912a, 19);
                this.f5876g = c0098d4;
                c0098d4.m423P(c0448c3);
                break;
            case 28:
                C0448c c0448c4 = new C0448c(28, this);
                C0098d c0098d5 = new C0098d(c0765b, "flutter/textinput", C1034k.f2912a, 19);
                this.f5876g = c0098d5;
                c0098d5.m423P(c0448c4);
                break;
        }
    }

    public C2186g(C1825g c1825g) {
        this.f5875f = 4;
        this.f5877h = c1825g;
    }

    public C2186g(C0765b c0765b, PackageManager packageManager) {
        this.f5875f = 26;
        C0087k c0087k = new C0087k(23, this);
        this.f5876g = packageManager;
        new C0098d(c0765b, "flutter/processtext", C1042s.f2916a, 19).m423P(c0087k);
    }

    public C2186g(InterfaceC0733N interfaceC0733N) {
        this.f5875f = 19;
        this.f5876g = interfaceC0733N;
        C0732M c0732m = new C0732M();
        c0732m.f1795a = 0;
        this.f5877h = c0732m;
    }

    public C2186g(AssetManager assetManager, String str, FlutterCallbackInformation flutterCallbackInformation) {
        this.f5875f = 20;
        this.f5876g = str;
        this.f5877h = flutterCallbackInformation;
    }
}
