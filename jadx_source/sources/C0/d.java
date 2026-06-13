package C0;

import G0.z;
import I1.B;
import I1.RunnableC0038m;
import R1.t;
import R1.u;
import R1.v;
import R1.w;
import R1.x;
import R1.y;
import T.AbstractC0102a;
import T.C0103b;
import Y0.s;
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
import b.C0170g;
import b2.C0184a;
import c1.C0187a;
import c1.C0188b;
import c1.C0189c;
import com.google.android.gms.internal.play_billing.C0222j;
import com.google.crypto.tink.shaded.protobuf.C;
import com.google.crypto.tink.shaded.protobuf.C0286o;
import com.google.firebase.messaging.FirebaseMessagingService;
import d1.C0308b;
import g.AbstractC0319a;
import g0.C0329j;
import h1.C0343a;
import h2.C0345b;
import i1.InterfaceC0363a;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingBackgroundService;
import j1.N;
import j1.f0;
import j1.g0;
import j1.r0;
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
import o.C0613f;
import org.xmlpull.v1.XmlPullParserException;
import t.AbstractC0684f;
import t.InterfaceC0680b;
import u.AbstractC0698d;

/* JADX INFO: loaded from: classes.dex */
public /* synthetic */ class d implements W0.c, b2.e, b2.m, InterfaceC0363a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static d f113j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f114f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f115g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f116h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f117i;

    public /* synthetic */ d(int i3, boolean z3) {
        this.f114f = i3;
    }

    public static d F() {
        if (f113j == null) {
            y1.d dVar = new y1.d(6);
            Q1.a aVar = new Q1.a();
            aVar.f1399a = 0;
            ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool(aVar);
            V1.e eVar = new V1.e(new FlutterJNI(), executorServiceNewCachedThreadPool);
            d dVar2 = new d(6, false);
            dVar2.f116h = eVar;
            dVar2.f115g = dVar;
            dVar2.f117i = executorServiceNewCachedThreadPool;
            f113j = dVar2;
        }
        return f113j;
    }

    public static d I(Context context, AttributeSet attributeSet, int[] iArr, int i3) {
        return new d(context, context.obtainStyledAttributes(attributeSet, iArr, i3, 0));
    }

    public static final d L(X0.f fVar, C0308b c0308b) throws GeneralSecurityException, IOException {
        byte[] bArr = new byte[0];
        ByteArrayInputStream byteArrayInputStream = (ByteArrayInputStream) fVar.f1938b;
        try {
            N nC = N.C(byteArrayInputStream, C0286o.a());
            byteArrayInputStream.close();
            if (nC.A().size() == 0) {
                throw new GeneralSecurityException("empty keyset");
            }
            try {
                g0 g0VarG = g0.G(c0308b.b(nC.A().k(), bArr), C0286o.a());
                if (g0VarG.B() > 0) {
                    return r(g0VarG);
                }
                throw new GeneralSecurityException("empty keyset");
            } catch (C unused) {
                throw new GeneralSecurityException("invalid keyset, corrupted key material");
            }
        } catch (Throwable th) {
            byteArrayInputStream.close();
            throw th;
        }
    }

    public static final d r(g0 g0Var) throws GeneralSecurityException {
        if (g0Var.B() <= 0) {
            throw new GeneralSecurityException("empty keyset");
        }
        ArrayList arrayList = new ArrayList(g0Var.B());
        for (f0 f0Var : g0Var.C()) {
            f0Var.getClass();
            try {
                try {
                    X0.b bVarA = e1.h.f3343b.a(e1.n.j(f0Var.C().D(), f0Var.C().E(), f0Var.C().C(), f0Var.E(), f0Var.E() == r0.f4251j ? null : Integer.valueOf(f0Var.D())));
                    int iOrdinal = f0Var.F().ordinal();
                    if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3) {
                        throw new GeneralSecurityException("Unknown key status");
                    }
                    arrayList.add(new X0.h(bVarA));
                } catch (GeneralSecurityException unused) {
                    arrayList.add(null);
                }
            } catch (GeneralSecurityException e) {
                throw new H0.b("Creating a protokey serialization failed", e);
            }
        }
        return new d(g0Var, Collections.unmodifiableList(arrayList));
    }

    public List A(byte[] bArr) {
        List list = (List) ((ConcurrentHashMap) this.f116h).get(new X0.l(bArr));
        return list != null ? list : Collections.emptyList();
    }

    public View B(int i3) {
        return ((RecyclerView) ((C.k) this.f116h).f99g).getChildAt(i3);
    }

    public int C() {
        return ((RecyclerView) ((C.k) this.f116h).f99g).getChildCount();
    }

    public boolean D(KeyEvent keyEvent) {
        if (((HashSet) this.f115g).remove(keyEvent)) {
            return false;
        }
        w[] wVarArr = (w[]) this.f116h;
        if (wVarArr.length <= 0) {
            J(keyEvent);
            return true;
        }
        v vVar = new v(this, keyEvent);
        for (w wVar : wVarArr) {
            z zVar = new z();
            zVar.f433b = vVar;
            zVar.f432a = false;
            wVar.a(keyEvent, zVar);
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean E() {
        /*
            Method dump skipped, instruction units count: 1443
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.d.E():boolean");
    }

    public void G(String str, Object obj, b2.n nVar) {
        ((b2.g) this.f116h).s((String) this.f115g, ((b2.o) this.f117i).d(new C0184a(str, obj, 1, false)), nVar == null ? null : new b2.b(this, 1, nVar));
    }

    public void H(d.f fVar) throws Exception {
        C0170g c0170g = (C0170g) this.f117i;
        HashMap map = c0170g.f2709b;
        String str = (String) this.f115g;
        Integer num = (Integer) map.get(str);
        G0.f fVar2 = (G0.f) this.f116h;
        if (num != null) {
            c0170g.f2711d.add(str);
            try {
                c0170g.b(num.intValue(), fVar2, fVar);
                return;
            } catch (Exception e) {
                c0170g.f2711d.remove(str);
                throw e;
            }
        }
        throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + fVar2 + " and input " + fVar + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void J(android.view.KeyEvent r9) {
        /*
            Method dump skipped, instruction units count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.d.J(android.view.KeyEvent):void");
    }

    public void K(Activity activity, C0329j c0329j) {
        A2.i.e(activity, "activity");
        ReentrantLock reentrantLock = (ReentrantLock) this.f115g;
        reentrantLock.lock();
        WeakHashMap weakHashMap = (WeakHashMap) this.f117i;
        try {
            if (c0329j.equals((C0329j) weakHashMap.get(activity))) {
                return;
            }
            reentrantLock.unlock();
            for (j0.j jVar : ((j0.k) ((b0.o) this.f116h).f2762g).f4222b) {
                if (jVar.f4216a.equals(activity)) {
                    jVar.f4218c = c0329j;
                    jVar.f4217b.accept(c0329j);
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public void M() {
        ((TypedArray) this.f115g).recycle();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        r4 = r3.f4843a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
    
        if (r4 >= r6.length) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0039, code lost:
    
        r6[r4] = r2;
        r3.f4843a = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003f, code lost:
    
        r1 = r1 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void N(java.util.ArrayList r8) {
        /*
            r7 = this;
            int r0 = r8.size()
            r1 = 0
        L5:
            if (r1 >= r0) goto L42
            java.lang.Object r2 = r8.get(r1)
            T.a r2 = (T.AbstractC0102a) r2
            r2.getClass()
            java.lang.Object r3 = r7.f116h
            m0.y r3 = (m0.y) r3
            r3.getClass()
            java.lang.String r4 = "instance"
            A2.i.e(r2, r4)
            int r4 = r3.f4843a
            r5 = 0
        L1f:
            java.lang.Object r6 = r3.f4844b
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
            int r4 = r3.f4843a
            int r5 = r6.length
            if (r4 >= r5) goto L3f
            r6[r4] = r2
            int r4 = r4 + 1
            r3.f4843a = r4
        L3f:
            int r1 = r1 + 1
            goto L5
        L42:
            r8.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.d.N(java.util.ArrayList):void");
    }

    public void O(int i3) {
        if (i3 != 16 && i3 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i3 * 8)));
        }
        this.f116h = Integer.valueOf(i3);
    }

    public void P(b2.m mVar) {
        ((b2.g) this.f116h).u((String) this.f115g, mVar == null ? null : new C0184a(this, 2, mVar));
    }

    public void Q(O1.a aVar) {
        ((b2.g) this.f116h).u((String) this.f115g, aVar == null ? null : new d(this, aVar));
    }

    public void R(final long j3, final C.k kVar) {
        if (((S1.c) this.f117i) != null) {
            Log.e("FLTFireBGExecutor", "Background isolate already started.");
            return;
        }
        Object obj = F().f115g;
        final V1.e eVar = new V1.e(new FlutterJNI(), (ExecutorService) F().f117i);
        final Handler handler = new Handler(Looper.getMainLooper());
        handler.post(new Runnable() { // from class: h2.a
            @Override // java.lang.Runnable
            public final void run() {
                C0.d dVar = this.f3512f;
                dVar.getClass();
                Context context = M0.a.e;
                V1.e eVar2 = eVar;
                eVar2.c(context);
                Context context2 = M0.a.e;
                t tVar = new t(dVar, eVar2, kVar, j3);
                if (Looper.myLooper() != Looper.getMainLooper()) {
                    throw new IllegalStateException("ensureInitializationComplete must be called on the main thread");
                }
                if (eVar2.f1891b == null) {
                    throw new IllegalStateException("ensureInitializationComplete must be called after startInitialization");
                }
                boolean z3 = eVar2.f1890a;
                Handler handler2 = handler;
                if (z3) {
                    handler2.post(tVar);
                } else {
                    eVar2.f1894f.execute(new V1.b(eVar2, context2, handler2, tVar, 0));
                }
            }
        });
    }

    @Override // i1.InterfaceC0363a
    public byte[] a(byte[] bArr, int i3) throws GeneralSecurityException {
        byte[] bArrB0;
        if (i3 > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        if (!A2.h.d(1)) {
            throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
        }
        Cipher cipher = (Cipher) k1.j.f4532b.f4534a.c("AES/ECB/NoPadding");
        cipher.init(1, (SecretKeySpec) this.f116h);
        int iMax = Math.max(1, (int) Math.ceil(((double) bArr.length) / 16.0d));
        if (iMax * 16 == bArr.length) {
            bArrB0 = T2.a.a0((iMax - 1) * 16, 0, 16, bArr, (byte[]) this.f115g);
        } else {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, (iMax - 1) * 16, bArr.length);
            if (bArrCopyOfRange.length >= 16) {
                throw new IllegalArgumentException("x must be smaller than a block.");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArrCopyOfRange, 16);
            bArrCopyOf[bArrCopyOfRange.length] = -128;
            bArrB0 = T2.a.b0(bArrCopyOf, (byte[]) this.f117i);
        }
        byte[] bArrDoFinal = new byte[16];
        for (int i4 = 0; i4 < iMax - 1; i4++) {
            bArrDoFinal = cipher.doFinal(T2.a.a0(0, i4 * 16, 16, bArrDoFinal, bArr));
        }
        return Arrays.copyOf(cipher.doFinal(T2.a.b0(bArrB0, bArrDoFinal)), i3);
    }

    public Y0.m b() throws GeneralSecurityException {
        b0.o oVar;
        Y0.n nVar = (Y0.n) this.f116h;
        if (nVar == null || (oVar = (b0.o) this.f115g) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (nVar.f2001b != ((l1.a) oVar.f2762g).f4672a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        Y0.j jVar = Y0.j.f1979m;
        Y0.j jVar2 = nVar.e;
        if (jVar2 != jVar && ((Integer) this.f117i) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (jVar2 == jVar && ((Integer) this.f117i) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (jVar2 == jVar) {
            l1.a.a(new byte[0]);
        } else if (jVar2 == Y0.j.f1978l) {
            l1.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f117i).intValue()).array());
        } else {
            if (jVar2 != Y0.j.f1977k) {
                throw new IllegalStateException("Unknown AesEaxParameters.Variant: " + ((Y0.n) this.f116h).e);
            }
            l1.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f117i).intValue()).array());
        }
        return new Y0.m();
    }

    @Override // W0.c
    public void c(W0.h hVar) {
        a aVar = (a) this.f116h;
        String str = (String) this.f115g;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.f117i;
        synchronized (aVar.f103a) {
            aVar.f103a.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    public Y0.p d() throws GeneralSecurityException {
        b0.o oVar;
        Y0.q qVar = (Y0.q) this.f116h;
        if (qVar == null || (oVar = (b0.o) this.f115g) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (qVar.f2008b != ((l1.a) oVar.f2762g).f4672a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        Y0.j jVar = Y0.j.f1982p;
        Y0.j jVar2 = qVar.e;
        if (jVar2 != jVar && ((Integer) this.f117i) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (jVar2 == jVar && ((Integer) this.f117i) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (jVar2 == jVar) {
            l1.a.a(new byte[0]);
        } else if (jVar2 == Y0.j.f1981o) {
            l1.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f117i).intValue()).array());
        } else {
            if (jVar2 != Y0.j.f1980n) {
                throw new IllegalStateException("Unknown AesGcmParameters.Variant: " + ((Y0.q) this.f116h).e);
            }
            l1.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f117i).intValue()).array());
        }
        return new Y0.p();
    }

    public s e() throws GeneralSecurityException {
        b0.o oVar;
        Y0.t tVar = (Y0.t) this.f116h;
        if (tVar == null || (oVar = (b0.o) this.f115g) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (tVar.f2015b != ((l1.a) oVar.f2762g).f4672a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        Y0.j jVar = Y0.j.f1985s;
        Y0.j jVar2 = tVar.f2016c;
        if (jVar2 != jVar && ((Integer) this.f117i) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (jVar2 == jVar && ((Integer) this.f117i) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (jVar2 == jVar) {
            l1.a.a(new byte[0]);
        } else if (jVar2 == Y0.j.f1984r) {
            l1.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f117i).intValue()).array());
        } else {
            if (jVar2 != Y0.j.f1983q) {
                throw new IllegalStateException("Unknown AesGcmSivParameters.Variant: " + ((Y0.t) this.f116h).f2016c);
            }
            l1.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f117i).intValue()).array());
        }
        return new s();
    }

    @Override // b2.e
    public void f(ByteBuffer byteBuffer, T1.g gVar) {
        String str;
        d dVar = (d) this.f117i;
        String str2 = (String) ((b2.s) dVar.f117i).b(byteBuffer).f2767g;
        boolean zEquals = str2.equals("listen");
        AtomicReference atomicReference = (AtomicReference) this.f115g;
        String str3 = (String) dVar.f115g;
        b2.s sVar = (b2.s) dVar.f117i;
        O1.a aVar = (O1.a) this.f116h;
        if (!zEquals) {
            if (!str2.equals("cancel")) {
                gVar.a(null);
                return;
            }
            if (((b2.h) atomicReference.getAndSet(null)) == null) {
                gVar.a(sVar.f("error", "No active stream to cancel", null));
                return;
            }
            try {
                aVar.f1337h = null;
                gVar.a(sVar.a(null));
                return;
            } catch (RuntimeException e) {
                Log.e("EventChannel#" + str3, "Failed to close event stream", e);
                gVar.a(sVar.f("error", e.getMessage(), null));
                return;
            }
        }
        b2.h hVar = new b2.h(this);
        if (((b2.h) atomicReference.getAndSet(hVar)) != null) {
            try {
                aVar.f1337h = null;
            } catch (RuntimeException e3) {
                Log.e("EventChannel#" + str3, "Failed to close existing event stream", e3);
            }
        }
        try {
            aVar.f1337h = hVar;
            if (!aVar.f1340k && (str = aVar.f1339j) != null) {
                aVar.f1340k = true;
                hVar.a(str);
            }
            gVar.a(sVar.a(null));
        } catch (RuntimeException e4) {
            atomicReference.set(null);
            Log.e("EventChannel#" + str3, "Failed to open event stream", e4);
            gVar.a(sVar.f("error", e4.getMessage(), null));
        }
    }

    public C0187a g() throws GeneralSecurityException {
        b0.o oVar;
        C0189c c0189c = (C0189c) this.f116h;
        if (c0189c == null || (oVar = (b0.o) this.f115g) == null) {
            throw new IllegalArgumentException("Cannot build without parameters and/or key material");
        }
        if (c0189c.f2791b != ((l1.a) oVar.f2762g).f4672a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        C0188b c0188b = C0188b.f2789d;
        C0188b c0188b2 = c0189c.f2792c;
        if (c0188b2 != c0188b && ((Integer) this.f117i) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (c0188b2 == c0188b && ((Integer) this.f117i) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (c0188b2 == c0188b) {
            l1.a.a(new byte[0]);
        } else if (c0188b2 == C0188b.f2788c) {
            l1.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f117i).intValue()).array());
        } else {
            if (c0188b2 != C0188b.f2787b) {
                throw new IllegalStateException("Unknown AesSivParameters.Variant: " + ((C0189c) this.f116h).f2792c);
            }
            l1.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f117i).intValue()).array());
        }
        return new C0187a();
    }

    @Override // b2.m
    public void h(C0184a c0184a, M1.c cVar) {
        if (!((String) c0184a.f2767g).equals("MessagingBackground#initialized")) {
            cVar.c();
            return;
        }
        ((AtomicBoolean) this.f116h).set(true);
        List list = FlutterFirebaseMessagingBackgroundService.f3933m;
        Log.i("FLTFireMsgService", "FlutterFirebaseMessagingBackgroundService started!");
        List list2 = FlutterFirebaseMessagingBackgroundService.f3933m;
        synchronized (list2) {
            try {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    FlutterFirebaseMessagingBackgroundService.f3934n.p((Intent) it.next(), null);
                }
                FlutterFirebaseMessagingBackgroundService.f3933m.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        cVar.b(Boolean.TRUE);
    }

    public f1.a i() throws GeneralSecurityException {
        b0.o oVar;
        l1.a aVarA;
        f1.e eVar = (f1.e) this.f116h;
        if (eVar == null || (oVar = (b0.o) this.f115g) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (eVar.f3411b != ((l1.a) oVar.f2762g).f4672a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        f1.d dVar = f1.d.f3399f;
        f1.d dVar2 = eVar.f3413d;
        if (dVar2 != dVar && ((Integer) this.f117i) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (dVar2 == dVar && ((Integer) this.f117i) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (dVar2 == dVar) {
            aVarA = l1.a.a(new byte[0]);
        } else if (dVar2 == f1.d.e || dVar2 == f1.d.f3398d) {
            aVarA = l1.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f117i).intValue()).array());
        } else {
            if (dVar2 != f1.d.f3397c) {
                throw new IllegalStateException("Unknown AesCmacParametersParameters.Variant: " + ((f1.e) this.f116h).f3413d);
            }
            aVarA = l1.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f117i).intValue()).array());
        }
        return new f1.a((f1.e) this.f116h, aVarA);
    }

    public f1.e j() {
        Integer num = (Integer) this.f116h;
        if (num == null) {
            throw new GeneralSecurityException("key size not set");
        }
        if (((Integer) this.f115g) == null) {
            throw new GeneralSecurityException("tag size not set");
        }
        if (((f1.d) this.f117i) != null) {
            return new f1.e(num.intValue(), ((Integer) this.f115g).intValue(), (f1.d) this.f117i);
        }
        throw new GeneralSecurityException("variant not set");
    }

    public f1.j k() throws GeneralSecurityException {
        b0.o oVar;
        l1.a aVarA;
        f1.k kVar = (f1.k) this.f116h;
        if (kVar == null || (oVar = (b0.o) this.f115g) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (kVar.f3421b != ((l1.a) oVar.f2762g).f4672a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        f1.d dVar = f1.d.f3408o;
        f1.d dVar2 = kVar.f3423d;
        if (dVar2 != dVar && ((Integer) this.f117i) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (dVar2 == dVar && ((Integer) this.f117i) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (dVar2 == dVar) {
            aVarA = l1.a.a(new byte[0]);
        } else if (dVar2 == f1.d.f3407n || dVar2 == f1.d.f3406m) {
            aVarA = l1.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.f117i).intValue()).array());
        } else {
            if (dVar2 != f1.d.f3405l) {
                throw new IllegalStateException("Unknown HmacParameters.Variant: " + ((f1.k) this.f116h).f3423d);
            }
            aVarA = l1.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.f117i).intValue()).array());
        }
        return new f1.j((f1.k) this.f116h, aVarA);
    }

    public void l(Activity activity) {
        ReentrantLock reentrantLock = (ReentrantLock) this.f115g;
        reentrantLock.lock();
        try {
            ((WeakHashMap) this.f117i).put(activity, null);
        } finally {
            reentrantLock.unlock();
        }
    }

    public void m(int i3, io.flutter.view.d dVar) {
        ((FlutterJNI) this.f115g).dispatchSemanticsAction(i3, dVar);
    }

    public void n(int i3, io.flutter.view.d dVar, Serializable serializable) {
        ((FlutterJNI) this.f115g).dispatchSemanticsAction(i3, dVar, serializable);
    }

    public byte[] o(byte[] bArr) throws BadPaddingException, IllegalBlockSizeException, InvalidKeyException, InvalidAlgorithmParameterException {
        int iX = x();
        byte[] bArr2 = new byte[iX];
        ((SecureRandom) this.f115g).nextBytes(bArr2);
        AlgorithmParameterSpec algorithmParameterSpecY = y(bArr2);
        Key key = (Key) this.f117i;
        Cipher cipher = (Cipher) this.f116h;
        cipher.init(1, key, algorithmParameterSpecY);
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        byte[] bArr3 = new byte[bArrDoFinal.length + iX];
        System.arraycopy(bArr2, 0, bArr3, 0, iX);
        System.arraycopy(bArrDoFinal, 0, bArr3, iX, bArrDoFinal.length);
        return bArr3;
    }

    public void p(Intent intent, CountDownLatch countDownLatch) {
        if (((S1.c) this.f117i) == null) {
            Log.i("FLTFireBGExecutor", "A background message could not be handled in Dart as no onBackgroundMessage handler has been registered.");
            return;
        }
        C0345b c0345b = countDownLatch != null ? new C0345b(countDownLatch) : null;
        B b3 = (B) intent.getParcelableExtra("notification");
        if (b3 == null) {
            Log.e("FLTFireBGExecutor", "RemoteMessage instance not found in Intent.");
            return;
        }
        HashMap mapI = T2.a.I(b3);
        d dVar = (d) this.f115g;
        y yVar = new y();
        yVar.put("userCallbackHandle", Long.valueOf(M0.a.e.getSharedPreferences("io.flutter.firebase.messaging.callback", 0).getLong("user_callback_handle", 0L)));
        yVar.put("message", mapI);
        dVar.G("MessagingBackground#onMessage", yVar, c0345b);
    }

    public int q(int i3, int i4) {
        ArrayList arrayList = (ArrayList) this.f117i;
        int size = arrayList.size();
        while (i4 < size) {
            ((AbstractC0102a) arrayList.get(i4)).getClass();
            i4++;
        }
        return i3;
    }

    public String s() {
        return "VGhpcyBpcyB0aGUga2V5IGZvciBhIHNlY3VyZSBzdG9yYWdlIEFFUyBLZXkK";
    }

    public Cipher t() {
        return Cipher.getInstance("AES/CBC/PKCS7Padding");
    }

    public String toString() {
        switch (this.f114f) {
            case 9:
                return ((C0103b) this.f115g).toString() + ", hidden list:" + ((ArrayList) this.f117i).size();
            case 10:
                return X0.p.a((g0) this.f116h).toString();
            case 21:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.f115g);
                sb.append('{');
                C0222j c0222j = ((C0222j) this.f116h).f3028b;
                String str = "";
                while (c0222j != null) {
                    Object obj = c0222j.f3027a;
                    sb.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        sb.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r2.length() - 1);
                    }
                    c0222j = c0222j.f3028b;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public ColorStateList u(int i3) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.f115g;
        if (typedArray.hasValue(i3) && (resourceId = typedArray.getResourceId(i3, 0)) != 0) {
            Object obj = AbstractC0319a.f3434a;
            ColorStateList colorStateList = ((Context) this.f116h).getColorStateList(resourceId);
            if (colorStateList != null) {
                return colorStateList;
            }
        }
        return typedArray.getColorStateList(i3);
    }

    public Drawable v(int i3) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.f115g;
        return (!typedArray.hasValue(i3) || (resourceId = typedArray.getResourceId(i3, 0)) == 0) ? typedArray.getDrawable(i3) : AbstractC0319a.a((Context) this.f116h, resourceId);
    }

    public Typeface w(int i3, int i4, q qVar) {
        int i5 = 11;
        int resourceId = ((TypedArray) this.f115g).getResourceId(i3, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.f117i) == null) {
            this.f117i = new TypedValue();
        }
        TypedValue typedValue = (TypedValue) this.f117i;
        Object obj = AbstractC0684f.f5401a;
        Context context = (Context) this.f116h;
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
            qVar.a();
            return null;
        }
        int i6 = typedValue.assetCookie;
        C0613f c0613f = AbstractC0698d.f5420b;
        Typeface typeface = (Typeface) c0613f.a(AbstractC0698d.b(resources, resourceId, string, i6, i4));
        if (typeface != null) {
            new Handler(Looper.getMainLooper()).post(new RunnableC0038m(qVar, i5, typeface));
            return typeface;
        }
        try {
            if (string.toLowerCase().endsWith(".xml")) {
                InterfaceC0680b interfaceC0680bD = T2.a.D(resources.getXml(resourceId), resources);
                if (interfaceC0680bD != null) {
                    return AbstractC0698d.a(context, interfaceC0680bD, resources, resourceId, string, typedValue.assetCookie, i4, qVar);
                }
                Log.e("ResourcesCompat", "Failed to find font-family tag");
                qVar.a();
                return null;
            }
            int i7 = typedValue.assetCookie;
            Typeface typefaceI = AbstractC0698d.f5419a.i(context, resources, resourceId, string, i4);
            if (typefaceI != null) {
                c0613f.b(AbstractC0698d.b(resources, resourceId, string, i7, i4), typefaceI);
            }
            if (typefaceI != null) {
                new Handler(Looper.getMainLooper()).post(new RunnableC0038m(qVar, i5, typefaceI));
            } else {
                qVar.a();
            }
            return typefaceI;
        } catch (IOException e) {
            Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), e);
            qVar.a();
            return null;
        } catch (XmlPullParserException e3) {
            Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), e3);
            qVar.a();
            return null;
        }
    }

    public int x() {
        return 16;
    }

    public AlgorithmParameterSpec y(byte[] bArr) {
        return new IvParameterSpec(bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x016d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object z(java.lang.Class r15) throws java.security.GeneralSecurityException {
        /*
            Method dump skipped, instruction units count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.d.z(java.lang.Class):java.lang.Object");
    }

    public /* synthetic */ d(Object obj, String str, Object obj2, int i3) {
        this.f114f = i3;
        this.f116h = obj;
        this.f115g = str;
        this.f117i = obj2;
    }

    public d(String str) {
        this.f114f = 21;
        C0222j c0222j = new C0222j();
        this.f116h = c0222j;
        this.f117i = c0222j;
        this.f115g = str;
    }

    public d(Set set, String str, String str2) {
        this.f114f = 2;
        T0.a aVar = T0.a.f1800a;
        Set setEmptySet = set == null ? Collections.emptySet() : Collections.unmodifiableSet(set);
        Map mapEmptyMap = Collections.emptyMap();
        this.f115g = str2;
        this.f117i = aVar;
        HashSet hashSet = new HashSet(setEmptySet);
        Iterator it = mapEmptyMap.values().iterator();
        if (!it.hasNext()) {
            this.f116h = Collections.unmodifiableSet(hashSet);
        } else {
            it.next().getClass();
            throw new ClassCastException();
        }
    }

    public d(Context context, z1.g gVar) throws Exception {
        this.f114f = 4;
        this.f115g = new SecureRandom();
        String strS = s();
        SharedPreferences sharedPreferences = context.getSharedPreferences("FlutterSecureKeyStorage", 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        String string = sharedPreferences.getString(strS, null);
        this.f116h = t();
        if (string != null) {
            try {
                this.f117i = gVar.E(Base64.decode(string, 0));
                return;
            } catch (Exception e) {
                Log.e("StorageCipher18Impl", "unwrap key failed", e);
            }
        }
        byte[] bArr = new byte[16];
        ((SecureRandom) this.f115g).nextBytes(bArr);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f117i = secretKeySpec;
        gVar.getClass();
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        String str = (String) gVar.f5612g;
        Certificate certificate = keyStore.getCertificate(str);
        if (certificate != null) {
            PublicKey publicKey = certificate.getPublicKey();
            if (publicKey != null) {
                Cipher cipherU = gVar.u();
                cipherU.init(3, publicKey, gVar.q());
                editorEdit.putString(strS, Base64.encodeToString(cipherU.wrap(secretKeySpec), 0));
                editorEdit.apply();
                return;
            }
            throw new Exception(A2.h.l("No key found under alias: ", str));
        }
        throw new Exception(A2.h.l("No certificate found under alias: ", str));
    }

    public d(C0170g c0170g, String str, G0.f fVar) {
        this.f114f = 22;
        this.f117i = c0170g;
        this.f115g = str;
        this.f116h = fVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(b2.g gVar, String str) {
        this(gVar, str, b2.s.f2781a, 19);
        this.f114f = 19;
    }

    public d(C.k kVar) {
        this.f114f = 9;
        this.f116h = kVar;
        this.f115g = new C0103b();
        this.f117i = new ArrayList();
    }

    public d(b2.g gVar) {
        this.f114f = 18;
        b2.s sVar = b2.s.f2781a;
        this.f116h = gVar;
        this.f115g = "com.llfbandit.app_links/events";
        this.f117i = sVar;
    }

    public d(FirebaseMessagingService firebaseMessagingService, C.k kVar, ExecutorService executorService) {
        this.f114f = 3;
        this.f116h = executorService;
        this.f115g = firebaseMessagingService;
        this.f117i = kVar;
    }

    public d(byte[] bArr) throws GeneralSecurityException {
        this.f114f = 29;
        k1.p.a(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f116h = secretKeySpec;
        if (A2.h.d(1)) {
            Cipher cipher = (Cipher) k1.j.f4532b.f4534a.c("AES/ECB/NoPadding");
            cipher.init(1, secretKeySpec);
            byte[] bArrP = T2.a.p(cipher.doFinal(new byte[16]));
            this.f115g = bArrP;
            this.f117i = T2.a.p(bArrP);
            return;
        }
        throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
    }

    public d(Context context, TypedArray typedArray) {
        this.f114f = 28;
        this.f116h = context;
        this.f115g = typedArray;
    }

    public d(D0.g gVar) {
        this.f114f = 8;
        this.f116h = new m0.y(30);
        this.f115g = new ArrayList();
        this.f117i = new ArrayList();
        new y1.d(7, this);
    }

    public d(T1.b bVar, FlutterJNI flutterJNI) {
        this.f114f = 15;
        C.k kVar = new C.k(17, this);
        I1.C c3 = new I1.C((b2.g) bVar, "flutter/accessibility", (b2.l) b2.r.f2778a, (G0.f) null);
        this.f116h = c3;
        c3.p(kVar);
        this.f115g = flutterJNI;
    }

    public d(x xVar) {
        this.f114f = 7;
        this.f115g = new HashSet();
        this.f117i = xVar;
        R1.o oVar = (R1.o) xVar;
        this.f116h = new w[]{new u(oVar.getBinaryMessenger()), new z1.g(new K1.c(oVar.getBinaryMessenger()))};
        new C.k(oVar.getBinaryMessenger()).f99g = this;
    }

    public d(int i3) {
        this.f114f = i3;
        switch (i3) {
            case 26:
                this.f116h = new AtomicBoolean(false);
                break;
            default:
                this.f116h = new ConcurrentLinkedQueue();
                break;
        }
    }

    public d(d dVar, O1.a aVar) {
        this.f114f = 17;
        this.f117i = dVar;
        this.f115g = new AtomicReference(null);
        this.f116h = aVar;
    }

    public d(ConcurrentHashMap concurrentHashMap, X0.k kVar, C0343a c0343a, Class cls) {
        this.f114f = 11;
        this.f116h = concurrentHashMap;
        this.f115g = kVar;
        this.f117i = c0343a;
    }

    public d(b0.o oVar) {
        this.f114f = 27;
        this.f116h = oVar;
        this.f115g = new ReentrantLock();
        this.f117i = new WeakHashMap();
    }

    public d(g0 g0Var, List list) {
        this.f114f = 10;
        this.f116h = g0Var;
        this.f115g = list;
        this.f117i = C0343a.f3506b;
    }
}
