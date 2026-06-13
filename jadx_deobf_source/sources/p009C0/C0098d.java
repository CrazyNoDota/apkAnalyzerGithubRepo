package p009C0;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.play_billing.C1168j;
import com.google.crypto.tink.shaded.protobuf.C1236C;
import com.google.crypto.tink.shaded.protobuf.C1287o;
import com.google.firebase.messaging.FirebaseMessagingService;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingBackgroundService;
import io.flutter.view.EnumC1509d;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.xmlpull.v1.XmlPullParserException;
import p003A2.AbstractC0010h;
import p003A2.AbstractC0011i;
import p008C.C0087k;
import p009C0.C0098d;
import p013D0.C0136g;
import p024G0.C0214f;
import p024G0.C0234z;
import p028H0.C0248b;
import p033I1.C0270B;
import p033I1.C0271C;
import p033I1.RunnableC0300m;
import p040K1.C0448c;
import p046M0.AbstractC0511a;
import p047M1.C0515c;
import p055O1.C0600a;
import p062Q1.ThreadFactoryC0622a;
import p066R1.C0668o;
import p066R1.C0674u;
import p066R1.C0675v;
import p066R1.C0678y;
import p066R1.InterfaceC0676w;
import p066R1.InterfaceC0677x;
import p066R1.RunnableC0673t;
import p069S1.C0704c;
import p071T.AbstractC0735a;
import p071T.C0736b;
import p072T0.C0761a;
import p073T1.C0765b;
import p073T1.C0770g;
import p074T2.AbstractC0776a;
import p079V1.C0794e;
import p079V1.RunnableC0791b;
import p081W0.AbstractC0804h;
import p081W0.InterfaceC0799c;
import p084X0.AbstractC0818b;
import p084X0.AbstractC0832p;
import p084X0.C0822f;
import p084X0.C0824h;
import p084X0.C0827k;
import p084X0.C0828l;
import p087Y0.C0846j;
import p087Y0.C0849m;
import p087Y0.C0850n;
import p087Y0.C0852p;
import p087Y0.C0853q;
import p087Y0.C0855s;
import p087Y0.C0856t;
import p095b.C0996g;
import p096b0.C1022o;
import p098b2.C1024a;
import p098b2.C1025b;
import p098b2.C1031h;
import p098b2.C1041r;
import p098b2.C1042s;
import p098b2.InterfaceC1028e;
import p098b2.InterfaceC1030g;
import p098b2.InterfaceC1035l;
import p098b2.InterfaceC1036m;
import p098b2.InterfaceC1037n;
import p098b2.InterfaceC1038o;
import p101c1.C1046a;
import p101c1.C1047b;
import p101c1.C1048c;
import p103d.C1310f;
import p105d1.C1321b;
import p108e1.C1332h;
import p108e1.C1338n;
import p111f1.C1346a;
import p111f1.C1349d;
import p111f1.C1350e;
import p111f1.C1355j;
import p111f1.C1356k;
import p112g.AbstractC1362a;
import p113g0.C1372j;
import p118h1.C1391a;
import p119h2.C1394b;
import p122i1.InterfaceC1418a;
import p125j0.C1553j;
import p125j0.C1554k;
import p126j1.C1568N;
import p126j1.C1591f0;
import p126j1.C1593g0;
import p126j1.EnumC1615r0;
import p130k1.AbstractC1721p;
import p130k1.C1715j;
import p133l1.C1767a;
import p136m0.C1817y;
import p143o.C1896f;
import p161t.AbstractC2070f;
import p161t.InterfaceC2066b;
import p165u.AbstractC2089d;
import p180y1.C2169d;
import p183z1.C2186g;

/* JADX INFO: renamed from: C0.d */
/* JADX INFO: loaded from: classes.dex */
public /* synthetic */ class C0098d implements InterfaceC0799c, InterfaceC1028e, InterfaceC1036m, InterfaceC1418a {

    /* JADX INFO: renamed from: j */
    public static C0098d f122j;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f123f;

    /* JADX INFO: renamed from: g */
    public Object f124g;

    /* JADX INFO: renamed from: h */
    public Object f125h;

    /* JADX INFO: renamed from: i */
    public Object f126i;

    public /* synthetic */ C0098d(int i3, boolean z3) {
        this.f123f = i3;
    }

    /* JADX INFO: renamed from: F */
    public static C0098d m407F() {
        if (f122j == null) {
            C2169d c2169d = new C2169d(6);
            ThreadFactoryC0622a threadFactoryC0622a = new ThreadFactoryC0622a();
            threadFactoryC0622a.f1456a = 0;
            ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool(threadFactoryC0622a);
            C0794e c0794e = new C0794e(new FlutterJNI(), executorServiceNewCachedThreadPool);
            C0098d c0098d = new C0098d(6, false);
            c0098d.f125h = c0794e;
            c0098d.f124g = c2169d;
            c0098d.f126i = executorServiceNewCachedThreadPool;
            f122j = c0098d;
        }
        return f122j;
    }

    /* JADX INFO: renamed from: I */
    public static C0098d m408I(Context context, AttributeSet attributeSet, int[] iArr, int i3) {
        return new C0098d(context, context.obtainStyledAttributes(attributeSet, iArr, i3, 0));
    }

    /* JADX INFO: renamed from: L */
    public static final C0098d m409L(C0822f c0822f, C1321b c1321b) throws GeneralSecurityException, IOException {
        byte[] bArr = new byte[0];
        ByteArrayInputStream byteArrayInputStream = (ByteArrayInputStream) c0822f.f2030b;
        try {
            C1568N c1568nM3354C = C1568N.m3354C(byteArrayInputStream, C1287o.m2884a());
            byteArrayInputStream.close();
            if (c1568nM3354C.m3357A().size() == 0) {
                throw new GeneralSecurityException("empty keyset");
            }
            try {
                C1593g0 c1593g0M3428G = C1593g0.m3428G(c1321b.mo1515b(c1568nM3354C.m3357A().m2810k(), bArr), C1287o.m2884a());
                if (c1593g0M3428G.m3432B() > 0) {
                    return m410r(c1593g0M3428G);
                }
                throw new GeneralSecurityException("empty keyset");
            } catch (C1236C unused) {
                throw new GeneralSecurityException("invalid keyset, corrupted key material");
            }
        } catch (Throwable th) {
            byteArrayInputStream.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: r */
    public static final C0098d m410r(C1593g0 c1593g0) throws GeneralSecurityException {
        if (c1593g0.m3432B() <= 0) {
            throw new GeneralSecurityException("empty keyset");
        }
        ArrayList arrayList = new ArrayList(c1593g0.m3432B());
        for (C1591f0 c1591f0 : c1593g0.m3433C()) {
            c1591f0.getClass();
            try {
                try {
                    AbstractC0818b abstractC0818bM3001a = C1332h.f3492b.m3001a(C1338n.m3007j(c1591f0.m3421C().m3387D(), c1591f0.m3421C().m3388E(), c1591f0.m3421C().m3386C(), c1591f0.m3423E(), c1591f0.m3423E() == EnumC1615r0.f4449j ? null : Integer.valueOf(c1591f0.m3422D())));
                    int iOrdinal = c1591f0.m3424F().ordinal();
                    if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3) {
                        throw new GeneralSecurityException("Unknown key status");
                    }
                    arrayList.add(new C0824h(abstractC0818bM3001a));
                } catch (GeneralSecurityException unused) {
                    arrayList.add(null);
                }
            } catch (GeneralSecurityException e) {
                throw new C0248b("Creating a protokey serialization failed", e);
            }
        }
        return new C0098d(c1593g0, Collections.unmodifiableList(arrayList));
    }

    /* JADX INFO: renamed from: A */
    public List m411A(byte[] bArr) {
        List list = (List) ((ConcurrentHashMap) this.f125h).get(new C0828l(bArr));
        return list != null ? list : Collections.emptyList();
    }

    /* JADX INFO: renamed from: B */
    public View m412B(int i3) {
        return ((RecyclerView) ((C0087k) this.f125h).f107g).getChildAt(i3);
    }

    /* JADX INFO: renamed from: C */
    public int m413C() {
        return ((RecyclerView) ((C0087k) this.f125h).f107g).getChildCount();
    }

    /* JADX INFO: renamed from: D */
    public boolean m414D(KeyEvent keyEvent) {
        if (((HashSet) this.f124g).remove(keyEvent)) {
            return false;
        }
        InterfaceC0676w[] interfaceC0676wArr = (InterfaceC0676w[]) this.f125h;
        if (interfaceC0676wArr.length <= 0) {
            m418J(keyEvent);
            return true;
        }
        C0675v c0675v = new C0675v(this, keyEvent);
        for (InterfaceC0676w interfaceC0676w : interfaceC0676wArr) {
            C0234z c0234z = new C0234z();
            c0234z.f465b = c0675v;
            c0234z.f464a = false;
            interfaceC0676w.mo1255a(keyEvent, c0234z);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x03b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:248:0x01fb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x021d  */
    /* JADX WARN: Type inference failed for: r0v106 */
    /* JADX WARN: Type inference failed for: r0v107, types: [int] */
    /* JADX WARN: Type inference failed for: r0v183 */
    /* JADX WARN: Type inference failed for: r0v184 */
    /* JADX WARN: Type inference failed for: r0v185 */
    /* JADX WARN: Type inference failed for: r0v186 */
    /* JADX INFO: renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m415E() {
        /*
            Method dump skipped, instruction units count: 1443
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p009C0.C0098d.m415E():boolean");
    }

    /* JADX INFO: renamed from: G */
    public void m416G(String str, Object obj, InterfaceC1037n interfaceC1037n) {
        ((InterfaceC1030g) this.f125h).mo923s((String) this.f124g, ((InterfaceC1038o) this.f126i).mo2244d(new C1024a(str, obj, 1, false)), interfaceC1037n == null ? null : new C1025b(this, 1, interfaceC1037n));
    }

    /* JADX INFO: renamed from: H */
    public void m417H(C1310f c1310f) throws Exception {
        C0996g c0996g = (C0996g) this.f126i;
        HashMap map = c0996g.f2841b;
        String str = (String) this.f124g;
        Integer num = (Integer) map.get(str);
        C0214f c0214f = (C0214f) this.f125h;
        if (num != null) {
            c0996g.f2843d.add(str);
            try {
                c0996g.m2184b(num.intValue(), c0214f, c1310f);
                return;
            } catch (Exception e) {
                c0996g.f2843d.remove(str);
                throw e;
            }
        }
        throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + c0214f + " and input " + c1310f + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0090  */
    /* JADX INFO: renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m418J(android.view.KeyEvent r9) {
        /*
            Method dump skipped, instruction units count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p009C0.C0098d.m418J(android.view.KeyEvent):void");
    }

    /* JADX INFO: renamed from: K */
    public void m419K(Activity activity, C1372j c1372j) {
        AbstractC0011i.m26e(activity, "activity");
        ReentrantLock reentrantLock = (ReentrantLock) this.f124g;
        reentrantLock.lock();
        WeakHashMap weakHashMap = (WeakHashMap) this.f126i;
        try {
            if (c1372j.equals((C1372j) weakHashMap.get(activity))) {
                return;
            }
            reentrantLock.unlock();
            for (C1553j c1553j : ((C1554k) ((C1022o) this.f125h).f2897g).f4420b) {
                if (c1553j.f4414a.equals(activity)) {
                    c1553j.f4416c = c1372j;
                    c1553j.f4415b.accept(c1372j);
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: M */
    public void m420M() {
        ((TypedArray) this.f124g).recycle();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        r4 = r3.f5072a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
    
        if (r4 >= r6.length) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0039, code lost:
    
        r6[r4] = r2;
        r3.f5072a = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003f, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX INFO: renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m421N(java.util.ArrayList r8) {
        /*
            r7 = this;
            int r0 = r8.size()
            r1 = 0
        L5:
            if (r1 >= r0) goto L42
            java.lang.Object r2 = r8.get(r1)
            T.a r2 = (p071T.AbstractC0735a) r2
            r2.getClass()
            java.lang.Object r3 = r7.f125h
            m0.y r3 = (p136m0.C1817y) r3
            r3.getClass()
            java.lang.String r4 = "instance"
            p003A2.AbstractC0011i.m26e(r2, r4)
            int r4 = r3.f5072a
            r5 = 0
        L1f:
            java.lang.Object r6 = r3.f5073b
            java.lang.Object[] r6 = (java.lang.Object[]) r6
            if (r5 >= r4) goto L34
            r6 = r6[r5]
            if (r6 == r2) goto L2c
            int r5 = r5 + 1
            goto L1f
        L2c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "Already in the pool!"
            r8.<init>(r0)
            throw r8
        L34:
            int r4 = r3.f5072a
            int r5 = r6.length
            if (r4 >= r5) goto L3f
            r6[r4] = r2
            int r4 = r4 + 1
            r3.f5072a = r4
        L3f:
            int r1 = r1 + 1
            goto L5
        L42:
            r8.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p009C0.C0098d.m421N(java.util.ArrayList):void");
    }

    /* JADX INFO: renamed from: O */
    public void m422O(int i3) {
        if (i3 != 16 && i3 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i3 * 8)));
        }
        this.f125h = Integer.valueOf(i3);
    }

    /* JADX INFO: renamed from: P */
    public void m423P(InterfaceC1036m interfaceC1036m) {
        ((InterfaceC1030g) this.f125h).mo925u((String) this.f124g, interfaceC1036m == null ? null : new C1024a(this, 2, interfaceC1036m));
    }

    /* JADX INFO: renamed from: Q */
    public void m424Q(C0600a c0600a) {
        ((InterfaceC1030g) this.f125h).mo925u((String) this.f124g, c0600a == null ? null : new C0098d(this, c0600a));
    }

    /* JADX INFO: renamed from: R */
    public void m425R(final long j3, final C0087k c0087k) {
        if (((C0704c) this.f126i) != null) {
            Log.e("FLTFireBGExecutor", "Background isolate already started.");
            return;
        }
        Object obj = m407F().f124g;
        final C0794e c0794e = new C0794e(new FlutterJNI(), (ExecutorService) m407F().f126i);
        final Handler handler = new Handler(Looper.getMainLooper());
        handler.post(new Runnable() { // from class: h2.a
            @Override // java.lang.Runnable
            public final void run() {
                C0098d c0098d = this.f3667f;
                c0098d.getClass();
                Context context = AbstractC0511a.f1193e;
                C0794e c0794e2 = c0794e;
                c0794e2.m1480c(context);
                Context context2 = AbstractC0511a.f1193e;
                RunnableC0673t runnableC0673t = new RunnableC0673t(c0098d, c0794e2, c0087k, j3);
                if (Looper.myLooper() != Looper.getMainLooper()) {
                    throw new IllegalStateException("ensureInitializationComplete must be called on the main thread");
                }
                if (c0794e2.f1979b == null) {
                    throw new IllegalStateException("ensureInitializationComplete must be called after startInitialization");
                }
                boolean z3 = c0794e2.f1978a;
                Handler handler2 = handler;
                if (z3) {
                    handler2.post(runnableC0673t);
                } else {
                    c0794e2.f1983f.execute(new RunnableC0791b(c0794e2, context2, handler2, runnableC0673t, 0));
                }
            }
        });
    }

    @Override // p122i1.InterfaceC1418a
    /* JADX INFO: renamed from: a */
    public byte[] mo426a(byte[] bArr, int i3) throws GeneralSecurityException {
        byte[] bArrM1434b0;
        if (i3 > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        if (!AbstractC0010h.m9d(1)) {
            throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
        }
        Cipher cipher = (Cipher) C1715j.f4746b.f4748a.mo2202c("AES/ECB/NoPadding");
        cipher.init(1, (SecretKeySpec) this.f125h);
        int iMax = Math.max(1, (int) Math.ceil(((double) bArr.length) / 16.0d));
        if (iMax * 16 == bArr.length) {
            bArrM1434b0 = AbstractC0776a.m1432a0((iMax - 1) * 16, 0, 16, bArr, (byte[]) this.f124g);
        } else {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, (iMax - 1) * 16, bArr.length);
            if (bArrCopyOfRange.length >= 16) {
                throw new IllegalArgumentException("x must be smaller than a block.");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArrCopyOfRange, 16);
            bArrCopyOf[bArrCopyOfRange.length] = -128;
            bArrM1434b0 = AbstractC0776a.m1434b0(bArrCopyOf, (byte[]) this.f126i);
        }
        byte[] bArrDoFinal = new byte[16];
        for (int i4 = 0; i4 < iMax - 1; i4++) {
            bArrDoFinal = cipher.doFinal(AbstractC0776a.m1432a0(0, i4 * 16, 16, bArrDoFinal, bArr));
        }
        return Arrays.copyOf(cipher.doFinal(AbstractC0776a.m1434b0(bArrM1434b0, bArrDoFinal)), i3);
    }

    /* JADX INFO: renamed from: b */
    public C0849m m427b() throws GeneralSecurityException {
        C1022o c1022o;
        C0850n c0850n = (C0850n) this.f125h;
        if (c0850n == null || (c1022o = (C1022o) this.f124g) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (c0850n.f2097b != ((C1767a) c1022o.f2897g).f4889a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        C0846j c0846j = C0846j.f2073m;
        C0846j c0846j2 = c0850n.f2100e;
        if (c0846j2 != c0846j && ((Integer) this.f126i) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (c0846j2 == c0846j && ((Integer) this.f126i) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (c0846j2 == c0846j) {
            C1767a.m3668a(new byte[0]);
        } else if (c0846j2 == C0846j.f2072l) {
            C1767a.m3668a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f126i).intValue()).array());
        } else {
            if (c0846j2 != C0846j.f2071k) {
                throw new IllegalStateException("Unknown AesEaxParameters.Variant: " + ((C0850n) this.f125h).f2100e);
            }
            C1767a.m3668a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f126i).intValue()).array());
        }
        return new C0849m();
    }

    @Override // p081W0.InterfaceC0799c
    /* JADX INFO: renamed from: c */
    public void mo428c(AbstractC0804h abstractC0804h) {
        C0095a c0095a = (C0095a) this.f125h;
        String str = (String) this.f124g;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.f126i;
        synchronized (c0095a.f111a) {
            c0095a.f111a.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    /* JADX INFO: renamed from: d */
    public C0852p m429d() throws GeneralSecurityException {
        C1022o c1022o;
        C0853q c0853q = (C0853q) this.f125h;
        if (c0853q == null || (c1022o = (C1022o) this.f124g) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (c0853q.f2105b != ((C1767a) c1022o.f2897g).f4889a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        C0846j c0846j = C0846j.f2076p;
        C0846j c0846j2 = c0853q.f2108e;
        if (c0846j2 != c0846j && ((Integer) this.f126i) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (c0846j2 == c0846j && ((Integer) this.f126i) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (c0846j2 == c0846j) {
            C1767a.m3668a(new byte[0]);
        } else if (c0846j2 == C0846j.f2075o) {
            C1767a.m3668a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f126i).intValue()).array());
        } else {
            if (c0846j2 != C0846j.f2074n) {
                throw new IllegalStateException("Unknown AesGcmParameters.Variant: " + ((C0853q) this.f125h).f2108e);
            }
            C1767a.m3668a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f126i).intValue()).array());
        }
        return new C0852p();
    }

    /* JADX INFO: renamed from: e */
    public C0855s m430e() throws GeneralSecurityException {
        C1022o c1022o;
        C0856t c0856t = (C0856t) this.f125h;
        if (c0856t == null || (c1022o = (C1022o) this.f124g) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (c0856t.f2113b != ((C1767a) c1022o.f2897g).f4889a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        C0846j c0846j = C0846j.f2079s;
        C0846j c0846j2 = c0856t.f2114c;
        if (c0846j2 != c0846j && ((Integer) this.f126i) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (c0846j2 == c0846j && ((Integer) this.f126i) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (c0846j2 == c0846j) {
            C1767a.m3668a(new byte[0]);
        } else if (c0846j2 == C0846j.f2078r) {
            C1767a.m3668a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f126i).intValue()).array());
        } else {
            if (c0846j2 != C0846j.f2077q) {
                throw new IllegalStateException("Unknown AesGcmSivParameters.Variant: " + ((C0856t) this.f125h).f2114c);
            }
            C1767a.m3668a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f126i).intValue()).array());
        }
        return new C0855s();
    }

    @Override // p098b2.InterfaceC1028e
    /* JADX INFO: renamed from: f */
    public void mo383f(ByteBuffer byteBuffer, C0770g c0770g) {
        String str;
        C0098d c0098d = (C0098d) this.f126i;
        String str2 = (String) ((C1042s) c0098d.f126i).mo2242b(byteBuffer).f2902g;
        boolean zEquals = str2.equals("listen");
        AtomicReference atomicReference = (AtomicReference) this.f124g;
        String str3 = (String) c0098d.f124g;
        C1042s c1042s = (C1042s) c0098d.f126i;
        C0600a c0600a = (C0600a) this.f125h;
        if (!zEquals) {
            if (!str2.equals("cancel")) {
                c0770g.mo1254a(null);
                return;
            }
            if (((C1031h) atomicReference.getAndSet(null)) == null) {
                c0770g.mo1254a(c1042s.mo2246f("error", "No active stream to cancel", null));
                return;
            }
            try {
                c0600a.f1391h = null;
                c0770g.mo1254a(c1042s.mo2241a(null));
                return;
            } catch (RuntimeException e) {
                Log.e("EventChannel#" + str3, "Failed to close event stream", e);
                c0770g.mo1254a(c1042s.mo2246f("error", e.getMessage(), null));
                return;
            }
        }
        C1031h c1031h = new C1031h(this);
        if (((C1031h) atomicReference.getAndSet(c1031h)) != null) {
            try {
                c0600a.f1391h = null;
            } catch (RuntimeException e3) {
                Log.e("EventChannel#" + str3, "Failed to close existing event stream", e3);
            }
        }
        try {
            c0600a.f1391h = c1031h;
            if (!c0600a.f1394k && (str = c0600a.f1393j) != null) {
                c0600a.f1394k = true;
                c1031h.m2238a(str);
            }
            c0770g.mo1254a(c1042s.mo2241a(null));
        } catch (RuntimeException e4) {
            atomicReference.set(null);
            Log.e("EventChannel#" + str3, "Failed to open event stream", e4);
            c0770g.mo1254a(c1042s.mo2246f("error", e4.getMessage(), null));
        }
    }

    /* JADX INFO: renamed from: g */
    public C1046a m431g() throws GeneralSecurityException {
        C1022o c1022o;
        C1048c c1048c = (C1048c) this.f125h;
        if (c1048c == null || (c1022o = (C1022o) this.f124g) == null) {
            throw new IllegalArgumentException("Cannot build without parameters and/or key material");
        }
        if (c1048c.f2926b != ((C1767a) c1022o.f2897g).f4889a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        C1047b c1047b = C1047b.f2924d;
        C1047b c1047b2 = c1048c.f2927c;
        if (c1047b2 != c1047b && ((Integer) this.f126i) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (c1047b2 == c1047b && ((Integer) this.f126i) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (c1047b2 == c1047b) {
            C1767a.m3668a(new byte[0]);
        } else if (c1047b2 == C1047b.f2923c) {
            C1767a.m3668a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f126i).intValue()).array());
        } else {
            if (c1047b2 != C1047b.f2922b) {
                throw new IllegalStateException("Unknown AesSivParameters.Variant: " + ((C1048c) this.f125h).f2927c);
            }
            C1767a.m3668a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f126i).intValue()).array());
        }
        return new C1046a();
    }

    @Override // p098b2.InterfaceC1036m
    /* JADX INFO: renamed from: h */
    public void mo385h(C1024a c1024a, C0515c c0515c) {
        if (!((String) c1024a.f2902g).equals("MessagingBackground#initialized")) {
            c0515c.mo1062c();
            return;
        }
        ((AtomicBoolean) this.f125h).set(true);
        List list = FlutterFirebaseMessagingBackgroundService.f4113m;
        Log.i("FLTFireMsgService", "FlutterFirebaseMessagingBackgroundService started!");
        List list2 = FlutterFirebaseMessagingBackgroundService.f4113m;
        synchronized (list2) {
            try {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    FlutterFirebaseMessagingBackgroundService.f4114n.m439p((Intent) it.next(), null);
                }
                FlutterFirebaseMessagingBackgroundService.f4113m.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        c0515c.mo1061b(Boolean.TRUE);
    }

    /* JADX INFO: renamed from: i */
    public C1346a m432i() throws GeneralSecurityException {
        C1022o c1022o;
        C1767a c1767aM3668a;
        C1350e c1350e = (C1350e) this.f125h;
        if (c1350e == null || (c1022o = (C1022o) this.f124g) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (c1350e.f3564b != ((C1767a) c1022o.f2897g).f4889a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        C1349d c1349d = C1349d.f3552f;
        C1349d c1349d2 = c1350e.f3566d;
        if (c1349d2 != c1349d && ((Integer) this.f126i) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (c1349d2 == c1349d && ((Integer) this.f126i) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (c1349d2 == c1349d) {
            c1767aM3668a = C1767a.m3668a(new byte[0]);
        } else if (c1349d2 == C1349d.f3551e || c1349d2 == C1349d.f3550d) {
            c1767aM3668a = C1767a.m3668a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f126i).intValue()).array());
        } else {
            if (c1349d2 != C1349d.f3549c) {
                throw new IllegalStateException("Unknown AesCmacParametersParameters.Variant: " + ((C1350e) this.f125h).f3566d);
            }
            c1767aM3668a = C1767a.m3668a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f126i).intValue()).array());
        }
        return new C1346a((C1350e) this.f125h, c1767aM3668a);
    }

    /* JADX INFO: renamed from: j */
    public C1350e m433j() {
        Integer num = (Integer) this.f125h;
        if (num == null) {
            throw new GeneralSecurityException("key size not set");
        }
        if (((Integer) this.f124g) == null) {
            throw new GeneralSecurityException("tag size not set");
        }
        if (((C1349d) this.f126i) != null) {
            return new C1350e(num.intValue(), ((Integer) this.f124g).intValue(), (C1349d) this.f126i);
        }
        throw new GeneralSecurityException("variant not set");
    }

    /* JADX INFO: renamed from: k */
    public C1355j m434k() throws GeneralSecurityException {
        C1022o c1022o;
        C1767a c1767aM3668a;
        C1356k c1356k = (C1356k) this.f125h;
        if (c1356k == null || (c1022o = (C1022o) this.f124g) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (c1356k.f3574b != ((C1767a) c1022o.f2897g).f4889a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        C1349d c1349d = C1349d.f3561o;
        C1349d c1349d2 = c1356k.f3576d;
        if (c1349d2 != c1349d && ((Integer) this.f126i) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (c1349d2 == c1349d && ((Integer) this.f126i) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (c1349d2 == c1349d) {
            c1767aM3668a = C1767a.m3668a(new byte[0]);
        } else if (c1349d2 == C1349d.f3560n || c1349d2 == C1349d.f3559m) {
            c1767aM3668a = C1767a.m3668a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f126i).intValue()).array());
        } else {
            if (c1349d2 != C1349d.f3558l) {
                throw new IllegalStateException("Unknown HmacParameters.Variant: " + ((C1356k) this.f125h).f3576d);
            }
            c1767aM3668a = C1767a.m3668a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f126i).intValue()).array());
        }
        return new C1355j((C1356k) this.f125h, c1767aM3668a);
    }

    /* JADX INFO: renamed from: l */
    public void m435l(Activity activity) {
        ReentrantLock reentrantLock = (ReentrantLock) this.f124g;
        reentrantLock.lock();
        try {
            ((WeakHashMap) this.f126i).put(activity, null);
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: m */
    public void m436m(int i3, EnumC1509d enumC1509d) {
        ((FlutterJNI) this.f124g).dispatchSemanticsAction(i3, enumC1509d);
    }

    /* JADX INFO: renamed from: n */
    public void m437n(int i3, EnumC1509d enumC1509d, Serializable serializable) {
        ((FlutterJNI) this.f124g).dispatchSemanticsAction(i3, enumC1509d, serializable);
    }

    /* JADX INFO: renamed from: o */
    public byte[] m438o(byte[] bArr) throws BadPaddingException, IllegalBlockSizeException, InvalidKeyException, InvalidAlgorithmParameterException {
        int iMo446x = mo446x();
        byte[] bArr2 = new byte[iMo446x];
        ((SecureRandom) this.f124g).nextBytes(bArr2);
        AlgorithmParameterSpec algorithmParameterSpecMo447y = mo447y(bArr2);
        Key key = (Key) this.f126i;
        Cipher cipher = (Cipher) this.f125h;
        cipher.init(1, key, algorithmParameterSpecMo447y);
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        byte[] bArr3 = new byte[bArrDoFinal.length + iMo446x];
        System.arraycopy(bArr2, 0, bArr3, 0, iMo446x);
        System.arraycopy(bArrDoFinal, 0, bArr3, iMo446x, bArrDoFinal.length);
        return bArr3;
    }

    /* JADX INFO: renamed from: p */
    public void m439p(Intent intent, CountDownLatch countDownLatch) {
        if (((C0704c) this.f126i) == null) {
            Log.i("FLTFireBGExecutor", "A background message could not be handled in Dart as no onBackgroundMessage handler has been registered.");
            return;
        }
        C1394b c1394b = countDownLatch != null ? new C1394b(countDownLatch) : null;
        C0270B c0270b = (C0270B) intent.getParcelableExtra("notification");
        if (c0270b == null) {
            Log.e("FLTFireBGExecutor", "RemoteMessage instance not found in Intent.");
            return;
        }
        HashMap mapM1415I = AbstractC0776a.m1415I(c0270b);
        C0098d c0098d = (C0098d) this.f124g;
        C0678y c0678y = new C0678y();
        c0678y.put("userCallbackHandle", Long.valueOf(AbstractC0511a.f1193e.getSharedPreferences("io.flutter.firebase.messaging.callback", 0).getLong("user_callback_handle", 0L)));
        c0678y.put("message", mapM1415I);
        c0098d.m416G("MessagingBackground#onMessage", c0678y, c1394b);
    }

    /* JADX INFO: renamed from: q */
    public int m440q(int i3, int i4) {
        ArrayList arrayList = (ArrayList) this.f126i;
        int size = arrayList.size();
        while (i4 < size) {
            ((AbstractC0735a) arrayList.get(i4)).getClass();
            i4++;
        }
        return i3;
    }

    /* JADX INFO: renamed from: s */
    public String mo441s() {
        return "VGhpcyBpcyB0aGUga2V5IGZvciBhIHNlY3VyZSBzdG9yYWdlIEFFUyBLZXkK";
    }

    /* JADX INFO: renamed from: t */
    public Cipher mo442t() {
        return Cipher.getInstance("AES/CBC/PKCS7Padding");
    }

    public String toString() {
        switch (this.f123f) {
            case 9:
                return ((C0736b) this.f124g).toString() + ", hidden list:" + ((ArrayList) this.f126i).size();
            case 10:
                return AbstractC0832p.m1541a((C1593g0) this.f125h).toString();
            case 21:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.f124g);
                sb.append('{');
                C1168j c1168j = ((C1168j) this.f125h).f3169b;
                String str = "";
                while (c1168j != null) {
                    Object obj = c1168j.f3168a;
                    sb.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        sb.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r2.length() - 1);
                    }
                    c1168j = c1168j.f3169b;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public ColorStateList m443u(int i3) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.f124g;
        if (typedArray.hasValue(i3) && (resourceId = typedArray.getResourceId(i3, 0)) != 0) {
            Object obj = AbstractC1362a.f3588a;
            ColorStateList colorStateList = ((Context) this.f125h).getColorStateList(resourceId);
            if (colorStateList != null) {
                return colorStateList;
            }
        }
        return typedArray.getColorStateList(i3);
    }

    /* JADX INFO: renamed from: v */
    public Drawable m444v(int i3) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.f124g;
        return (!typedArray.hasValue(i3) || (resourceId = typedArray.getResourceId(i3, 0)) == 0) ? typedArray.getDrawable(i3) : AbstractC1362a.m3041a((Context) this.f125h, resourceId);
    }

    /* JADX INFO: renamed from: w */
    public Typeface m445w(int i3, int i4, C0111q c0111q) {
        int i5 = 11;
        int resourceId = ((TypedArray) this.f124g).getResourceId(i3, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.f126i) == null) {
            this.f126i = new TypedValue();
        }
        TypedValue typedValue = (TypedValue) this.f126i;
        Object obj = AbstractC2070f.f5654a;
        Context context = (Context) this.f125h;
        if (context.isRestricted()) {
            return null;
        }
        Resources resources = context.getResources();
        resources.getValue(resourceId, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(resourceId) + "\" (" + Integer.toHexString(resourceId) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        if (!string.startsWith("res/")) {
            c0111q.m461a();
            return null;
        }
        int i6 = typedValue.assetCookie;
        C1896f c1896f = AbstractC2089d.f5674b;
        Typeface typeface = (Typeface) c1896f.m3774a(AbstractC2089d.m3934b(resources, resourceId, string, i6, i4));
        if (typeface != null) {
            new Handler(Looper.getMainLooper()).post(new RunnableC0300m(c0111q, i5, typeface));
            return typeface;
        }
        try {
            if (string.toLowerCase().endsWith(".xml")) {
                InterfaceC2066b interfaceC2066bM1410D = AbstractC0776a.m1410D(resources.getXml(resourceId), resources);
                if (interfaceC2066bM1410D != null) {
                    return AbstractC2089d.m3933a(context, interfaceC2066bM1410D, resources, resourceId, string, typedValue.assetCookie, i4, c0111q);
                }
                Log.e("ResourcesCompat", "Failed to find font-family tag");
                c0111q.m461a();
                return null;
            }
            int i7 = typedValue.assetCookie;
            Typeface typefaceMo1044i = AbstractC2089d.f5673a.mo1044i(context, resources, resourceId, string, i4);
            if (typefaceMo1044i != null) {
                c1896f.m3775b(AbstractC2089d.m3934b(resources, resourceId, string, i7, i4), typefaceMo1044i);
            }
            if (typefaceMo1044i != null) {
                new Handler(Looper.getMainLooper()).post(new RunnableC0300m(c0111q, i5, typefaceMo1044i));
            } else {
                c0111q.m461a();
            }
            return typefaceMo1044i;
        } catch (IOException e) {
            Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), e);
            c0111q.m461a();
            return null;
        } catch (XmlPullParserException e3) {
            Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), e3);
            c0111q.m461a();
            return null;
        }
    }

    /* JADX INFO: renamed from: x */
    public int mo446x() {
        return 16;
    }

    /* JADX INFO: renamed from: y */
    public AlgorithmParameterSpec mo447y(byte[] bArr) {
        return new IvParameterSpec(bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x016d  */
    /* JADX INFO: renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object m448z(java.lang.Class r15) throws java.security.GeneralSecurityException {
        /*
            Method dump skipped, instruction units count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p009C0.C0098d.m448z(java.lang.Class):java.lang.Object");
    }

    public /* synthetic */ C0098d(Object obj, String str, Object obj2, int i3) {
        this.f123f = i3;
        this.f125h = obj;
        this.f124g = str;
        this.f126i = obj2;
    }

    public C0098d(String str) {
        this.f123f = 21;
        C1168j c1168j = new C1168j();
        this.f125h = c1168j;
        this.f126i = c1168j;
        this.f124g = str;
    }

    public C0098d(Set set, String str, String str2) {
        this.f123f = 2;
        C0761a c0761a = C0761a.f1886a;
        Set setEmptySet = set == null ? Collections.emptySet() : Collections.unmodifiableSet(set);
        Map mapEmptyMap = Collections.emptyMap();
        this.f124g = str2;
        this.f126i = c0761a;
        HashSet hashSet = new HashSet(setEmptySet);
        Iterator it = mapEmptyMap.values().iterator();
        if (!it.hasNext()) {
            this.f125h = Collections.unmodifiableSet(hashSet);
        } else {
            it.next().getClass();
            throw new ClassCastException();
        }
    }

    public C0098d(Context context, C2186g c2186g) throws Exception {
        this.f123f = 4;
        this.f124g = new SecureRandom();
        String strMo441s = mo441s();
        SharedPreferences sharedPreferences = context.getSharedPreferences("FlutterSecureKeyStorage", 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        String string = sharedPreferences.getString(strMo441s, null);
        this.f125h = mo442t();
        if (string != null) {
            try {
                this.f126i = c2186g.m4038E(Base64.decode(string, 0));
                return;
            } catch (Exception e) {
                Log.e("StorageCipher18Impl", "unwrap key failed", e);
            }
        }
        byte[] bArr = new byte[16];
        ((SecureRandom) this.f124g).nextBytes(bArr);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f126i = secretKeySpec;
        c2186g.getClass();
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        String str = (String) c2186g.f5876g;
        Certificate certificate = keyStore.getCertificate(str);
        if (certificate != null) {
            PublicKey publicKey = certificate.getPublicKey();
            if (publicKey != null) {
                Cipher cipherMo1078u = c2186g.mo1078u();
                cipherMo1078u.init(3, publicKey, c2186g.mo1077q());
                editorEdit.putString(strMo441s, Base64.encodeToString(cipherMo1078u.wrap(secretKeySpec), 0));
                editorEdit.apply();
                return;
            }
            throw new Exception(AbstractC0010h.m17l("No key found under alias: ", str));
        }
        throw new Exception(AbstractC0010h.m17l("No certificate found under alias: ", str));
    }

    public C0098d(C0996g c0996g, String str, C0214f c0214f) {
        this.f123f = 22;
        this.f126i = c0996g;
        this.f124g = str;
        this.f125h = c0214f;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0098d(InterfaceC1030g interfaceC1030g, String str) {
        this(interfaceC1030g, str, C1042s.f2916a, 19);
        this.f123f = 19;
    }

    public C0098d(C0087k c0087k) {
        this.f123f = 9;
        this.f125h = c0087k;
        this.f124g = new C0736b();
        this.f126i = new ArrayList();
    }

    public C0098d(InterfaceC1030g interfaceC1030g) {
        this.f123f = 18;
        C1042s c1042s = C1042s.f2916a;
        this.f125h = interfaceC1030g;
        this.f124g = "com.llfbandit.app_links/events";
        this.f126i = c1042s;
    }

    public C0098d(FirebaseMessagingService firebaseMessagingService, C0087k c0087k, ExecutorService executorService) {
        this.f123f = 3;
        this.f125h = executorService;
        this.f124g = firebaseMessagingService;
        this.f126i = c0087k;
    }

    public C0098d(byte[] bArr) throws GeneralSecurityException {
        this.f123f = 29;
        AbstractC1721p.m3627a(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f125h = secretKeySpec;
        if (AbstractC0010h.m9d(1)) {
            Cipher cipher = (Cipher) C1715j.f4746b.f4748a.mo2202c("AES/ECB/NoPadding");
            cipher.init(1, secretKeySpec);
            byte[] bArrM1449p = AbstractC0776a.m1449p(cipher.doFinal(new byte[16]));
            this.f124g = bArrM1449p;
            this.f126i = AbstractC0776a.m1449p(bArrM1449p);
            return;
        }
        throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
    }

    public C0098d(Context context, TypedArray typedArray) {
        this.f123f = 28;
        this.f125h = context;
        this.f124g = typedArray;
    }

    public C0098d(C0136g c0136g) {
        this.f123f = 8;
        this.f125h = new C1817y(30);
        this.f124g = new ArrayList();
        this.f126i = new ArrayList();
        new C2169d(7, this);
    }

    public C0098d(C0765b c0765b, FlutterJNI flutterJNI) {
        this.f123f = 15;
        C0087k c0087k = new C0087k(17, this);
        C0271C c0271c = new C0271C((InterfaceC1030g) c0765b, "flutter/accessibility", (InterfaceC1035l) C1041r.f2913a, (C0214f) null);
        this.f125h = c0271c;
        c0271c.m700p(c0087k);
        this.f124g = flutterJNI;
    }

    public C0098d(InterfaceC0677x interfaceC0677x) {
        this.f123f = 7;
        this.f124g = new HashSet();
        this.f126i = interfaceC0677x;
        C0668o c0668o = (C0668o) interfaceC0677x;
        this.f125h = new InterfaceC0676w[]{new C0674u(c0668o.getBinaryMessenger()), new C2186g(new C0448c(c0668o.getBinaryMessenger()))};
        new C0087k(c0668o.getBinaryMessenger()).f107g = this;
    }

    public C0098d(int i3) {
        this.f123f = i3;
        switch (i3) {
            case 26:
                this.f125h = new AtomicBoolean(false);
                break;
            default:
                this.f125h = new ConcurrentLinkedQueue();
                break;
        }
    }

    public C0098d(C0098d c0098d, C0600a c0600a) {
        this.f123f = 17;
        this.f126i = c0098d;
        this.f124g = new AtomicReference(null);
        this.f125h = c0600a;
    }

    public C0098d(ConcurrentHashMap concurrentHashMap, C0827k c0827k, C1391a c1391a, Class cls) {
        this.f123f = 11;
        this.f125h = concurrentHashMap;
        this.f124g = c0827k;
        this.f126i = c1391a;
    }

    public C0098d(C1022o c1022o) {
        this.f123f = 27;
        this.f125h = c1022o;
        this.f124g = new ReentrantLock();
        this.f126i = new WeakHashMap();
    }

    public C0098d(C1593g0 c1593g0, List list) {
        this.f123f = 10;
        this.f125h = c1593g0;
        this.f124g = list;
        this.f126i = C1391a.f3661b;
    }
}
