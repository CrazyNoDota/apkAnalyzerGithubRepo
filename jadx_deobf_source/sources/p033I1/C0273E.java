package p033I1;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import p003A2.AbstractC0011i;
import p045M.C0510k;
import p084X0.AbstractC0818b;
import p084X0.C0827k;
import p084X0.C0828l;
import p087Y0.C0846j;
import p087Y0.C0847k;
import p096b0.C1021n;
import p098b2.InterfaceC1030g;
import p098b2.InterfaceC1035l;
import p108e1.C1332h;
import p108e1.C1338n;
import p118h1.C1391a;
import p126j1.C1591f0;
import p126j1.EnumC1579Z;
import p126j1.EnumC1615r0;
import p131k2.C1744h;
import p138m2.C1840N;
import p138m2.C1858d;
import p138m2.C1863g;
import p138m2.C1865i;
import p138m2.C1876t;
import p144o0.C1903a;
import p144o0.C1905c;
import p144o0.EnumC1906d;
import p144o0.InterfaceC1907e;
import p146o2.InterfaceC1913a;
import p156r0.C2031h;
import p156r0.C2032i;
import p156r0.C2034k;
import p156r0.C2038o;
import p159s0.C2062f;
import p162t0.InterfaceC2072b;
import p172w0.C2117a;
import p176x0.C2136d;
import p179y0.InterfaceC2159d;
import p182z0.InterfaceC2179c;

/* JADX INFO: renamed from: I1.E */
/* JADX INFO: loaded from: classes.dex */
public final class C0273E implements InterfaceC2072b {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f552f;

    /* JADX INFO: renamed from: g */
    public Object f553g;

    /* JADX INFO: renamed from: h */
    public Object f554h;

    /* JADX INFO: renamed from: i */
    public Object f555i;

    /* JADX INFO: renamed from: j */
    public Object f556j;

    /* JADX INFO: renamed from: k */
    public Object f557k;

    public /* synthetic */ C0273E() {
        this.f552f = 2;
    }

    /* JADX INFO: renamed from: c */
    public static C0273E m701c(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        C0273E c0273e = new C0273E(sharedPreferences, scheduledThreadPoolExecutor);
        synchronized (((ArrayDeque) c0273e.f556j)) {
            try {
                ((ArrayDeque) c0273e.f556j).clear();
                String string = ((SharedPreferences) c0273e.f553g).getString((String) c0273e.f554h, "");
                if (!TextUtils.isEmpty(string) && string.contains((String) c0273e.f555i)) {
                    String[] strArrSplit = string.split((String) c0273e.f555i, -1);
                    if (strArrSplit.length == 0) {
                        Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                    }
                    for (String str : strArrSplit) {
                        if (!TextUtils.isEmpty(str)) {
                            ((ArrayDeque) c0273e.f556j).add(str);
                        }
                    }
                }
            } finally {
            }
        }
        return c0273e;
    }

    /* JADX INFO: renamed from: e */
    public static void m702e(Throwable th) {
        Log.e("WebChromeClientImpl", th.getClass().getSimpleName() + ", Message: " + th.getMessage() + ", Stacktrace: " + Log.getStackTraceString(th));
    }

    /* JADX INFO: renamed from: a */
    public void m703a(Object obj, Object obj2, C1591f0 c1591f0, boolean z3) {
        byte[] bArrArray;
        if (((ConcurrentHashMap) this.f554h) == null) {
            throw new IllegalStateException("addPrimitive cannot be called after build");
        }
        if (obj == null && obj2 == null) {
            throw new GeneralSecurityException("at least one of the `fullPrimitive` or `primitive` must be set");
        }
        if (c1591f0.m3424F() != EnumC1579Z.f4440h) {
            throw new GeneralSecurityException("only ENABLED key is allowed");
        }
        Integer numValueOf = Integer.valueOf(c1591f0.m3422D());
        if (c1591f0.m3423E() == EnumC1615r0.f4449j) {
            numValueOf = null;
        }
        AbstractC0818b abstractC0818bM3001a = C1332h.f3492b.m3001a(C1338n.m3007j(c1591f0.m3421C().m3387D(), c1591f0.m3421C().m3388E(), c1591f0.m3421C().m3386C(), c1591f0.m3423E(), numValueOf));
        int iOrdinal = c1591f0.m3423E().ordinal();
        if (iOrdinal == 1) {
            bArrArray = ByteBuffer.allocate(5).put((byte) 1).putInt(c1591f0.m3422D()).array();
        } else if (iOrdinal == 2) {
            bArrArray = ByteBuffer.allocate(5).put((byte) 0).putInt(c1591f0.m3422D()).array();
        } else if (iOrdinal != 3) {
            if (iOrdinal != 4) {
                throw new GeneralSecurityException("unknown output prefix type");
            }
            bArrArray = ByteBuffer.allocate(5).put((byte) 0).putInt(c1591f0.m3422D()).array();
        } else {
            bArrArray = AbstractC0818b.f2022a;
        }
        C0827k c0827k = new C0827k(obj, obj2, bArrArray, c1591f0.m3424F(), c1591f0.m3423E(), c1591f0.m3422D(), c1591f0.m3421C().m3387D(), abstractC0818bM3001a);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f554h;
        ArrayList arrayList = (ArrayList) this.f555i;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(c0827k);
        byte[] bArr = c0827k.f2036c;
        C0828l c0828l = new C0828l(bArr != null ? Arrays.copyOf(bArr, bArr.length) : null);
        List list = (List) concurrentHashMap.put(c0828l, Collections.unmodifiableList(arrayList2));
        if (list != null) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(list);
            arrayList3.add(c0827k);
            concurrentHashMap.put(c0828l, Collections.unmodifiableList(arrayList3));
        }
        arrayList.add(c0827k);
        if (z3) {
            if (((C0827k) this.f556j) != null) {
                throw new IllegalStateException("you cannot set two primary primitives");
            }
            this.f556j = c0827k;
        }
    }

    /* JADX INFO: renamed from: b */
    public C0847k m704b() {
        if (((Integer) this.f553g) == null) {
            throw new GeneralSecurityException("AES key size is not set");
        }
        if (((Integer) this.f554h) == null) {
            throw new GeneralSecurityException("HMAC key size is not set");
        }
        Integer num = (Integer) this.f555i;
        if (num == null) {
            throw new GeneralSecurityException("tag size is not set");
        }
        if (((C0846j) this.f556j) == null) {
            throw new GeneralSecurityException("hash type is not set");
        }
        if (((C0846j) this.f557k) == null) {
            throw new GeneralSecurityException("variant is not set");
        }
        int iIntValue = num.intValue();
        C0846j c0846j = (C0846j) this.f556j;
        if (c0846j == C0846j.f2063c) {
            if (iIntValue > 20) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num));
            }
        } else if (c0846j == C0846j.f2064d) {
            if (iIntValue > 28) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num));
            }
        } else if (c0846j == C0846j.f2065e) {
            if (iIntValue > 32) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num));
            }
        } else if (c0846j == C0846j.f2066f) {
            if (iIntValue > 48) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num));
            }
        } else {
            if (c0846j != C0846j.f2067g) {
                throw new GeneralSecurityException("unknown hash type; must be SHA1, SHA224, SHA256, SHA384 or SHA512");
            }
            if (iIntValue > 64) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num));
            }
        }
        return new C0847k(((Integer) this.f553g).intValue(), ((Integer) this.f554h).intValue(), ((Integer) this.f555i).intValue(), (C0846j) this.f557k, (C0846j) this.f556j);
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC1035l m705d() {
        if (((C1865i) this.f555i) == null) {
            this.f555i = new C1865i(this);
        }
        C1865i c1865i = (C1865i) this.f555i;
        AbstractC0011i.m23b(c1865i);
        return c1865i;
    }

    /* JADX INFO: renamed from: f */
    public void m706f(Runnable runnable) {
        Context context = (Context) this.f556j;
        if (context instanceof Activity) {
            ((Activity) context).runOnUiThread(runnable);
        } else {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m707g(C1903a c1903a) {
        C1840N c1840n = new C1840N(11);
        C2032i c2032i = (C2032i) this.f553g;
        String str = (String) this.f554h;
        InterfaceC1907e interfaceC1907e = (InterfaceC1907e) this.f556j;
        C1905c c1905c = (C1905c) this.f555i;
        C2038o c2038o = (C2038o) this.f557k;
        EnumC1906d enumC1906d = EnumC1906d.f5316f;
        C1744h c1744hM3894a = C2032i.m3894a();
        c1744hM3894a.m3663x(c2032i.f5597a);
        c1744hM3894a.f4816i = enumC1906d;
        c1744hM3894a.f4815h = c2032i.f5598b;
        C2032i c2032iM3658r = c1744hM3894a.m3658r();
        C1338n c1338n = new C1338n();
        c1338n.f3506e = new HashMap();
        c1338n.f3504c = Long.valueOf(c2038o.f5614a.mo0a());
        c1338n.f3505d = Long.valueOf(c2038o.f5615b.mo0a());
        c1338n.f3502a = str;
        c1338n.f3503b = new C2034k(c1905c, (byte[]) interfaceC1907e.apply(c1903a.f5312a));
        c1338n.f3507f = null;
        C2031h c2031hM3017i = c1338n.m3017i();
        C2117a c2117a = (C2117a) c2038o.f5616c;
        c2117a.getClass();
        c2117a.f5736b.execute(new RunnableC0295h(c2117a, c2032iM3658r, c1840n, c2031hM3017i));
    }

    @Override // p146o2.InterfaceC1913a
    public Object get() {
        return new C2117a((Executor) ((InterfaceC1913a) this.f553g).get(), (C2062f) ((InterfaceC1913a) this.f554h).get(), (C2136d) ((C1744h) this.f555i).get(), (InterfaceC2159d) ((InterfaceC1913a) this.f556j).get(), (InterfaceC2179c) ((InterfaceC1913a) this.f557k).get());
    }

    public String toString() {
        switch (this.f552f) {
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                StringBuilder sb = new StringBuilder();
                sb.append("FontRequest {mProviderAuthority: " + ((String) this.f554h) + ", mProviderPackage: " + ((String) this.f555i) + ", mQuery: " + ((String) this.f553g) + ", mCertificates:");
                int i3 = 0;
                while (true) {
                    List list = (List) this.f556j;
                    if (i3 >= list.size()) {
                        sb.append("}mCertificatesArray: 0");
                        return sb.toString();
                    }
                    sb.append(" [");
                    List list2 = (List) list.get(i3);
                    for (int i4 = 0; i4 < list2.size(); i4++) {
                        sb.append(" \"");
                        sb.append(Base64.encodeToString((byte[]) list2.get(i4), 0));
                        sb.append("\"");
                    }
                    sb.append(" ]");
                    i3++;
                }
                break;
            default:
                return super.toString();
        }
    }

    public /* synthetic */ C0273E(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i3) {
        this.f552f = i3;
        this.f553g = obj;
        this.f554h = obj2;
        this.f555i = obj3;
        this.f556j = obj4;
        this.f557k = obj5;
    }

    public C0273E(InterfaceC1030g interfaceC1030g, Context context, C1876t c1876t) {
        this.f552f = 3;
        AbstractC0011i.m26e(interfaceC1030g, "binaryMessenger");
        this.f553g = interfaceC1030g;
        this.f554h = new C1858d(new C1021n(new C1863g(interfaceC1030g)));
        this.f556j = context;
        this.f557k = c1876t;
    }

    public C0273E(String str, String str2, String str3, List list) {
        this.f552f = 6;
        this.f554h = str;
        this.f555i = str2;
        this.f553g = str3;
        list.getClass();
        this.f556j = list;
        this.f557k = str + "-" + str2 + "-" + str3;
    }

    public C0273E(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.f552f = 0;
        this.f556j = new ArrayDeque();
        this.f553g = sharedPreferences;
        this.f554h = "topic_operation_queue";
        this.f555i = ",";
        this.f557k = scheduledThreadPoolExecutor;
    }

    public C0273E(Class cls) {
        this.f552f = 1;
        this.f554h = new ConcurrentHashMap();
        this.f555i = new ArrayList();
        this.f553g = cls;
        this.f557k = C1391a.f3661b;
    }
}
