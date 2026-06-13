package I1;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import h1.C0343a;
import j1.Z;
import j1.f0;
import j1.r0;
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
import k2.C0507h;
import m2.C0568N;
import m2.C0577d;
import m2.C0580g;
import m2.C0582i;
import m2.C0593t;
import o0.C0620a;
import o0.C0622c;
import o0.EnumC0623d;
import o0.InterfaceC0624e;
import t0.InterfaceC0686b;
import w0.C0711a;
import x0.C0719d;
import y0.InterfaceC0732d;
import z0.InterfaceC0745c;

/* JADX INFO: loaded from: classes.dex */
public final class E implements InterfaceC0686b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f518f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f519g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f520h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f521i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f522j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f523k;

    public /* synthetic */ E() {
        this.f518f = 2;
    }

    public static E c(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        E e = new E(sharedPreferences, scheduledThreadPoolExecutor);
        synchronized (((ArrayDeque) e.f522j)) {
            try {
                ((ArrayDeque) e.f522j).clear();
                String string = ((SharedPreferences) e.f519g).getString((String) e.f520h, "");
                if (!TextUtils.isEmpty(string) && string.contains((String) e.f521i)) {
                    String[] strArrSplit = string.split((String) e.f521i, -1);
                    if (strArrSplit.length == 0) {
                        Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                    }
                    for (String str : strArrSplit) {
                        if (!TextUtils.isEmpty(str)) {
                            ((ArrayDeque) e.f522j).add(str);
                        }
                    }
                }
            } finally {
            }
        }
        return e;
    }

    public static void e(Throwable th) {
        Log.e("WebChromeClientImpl", th.getClass().getSimpleName() + ", Message: " + th.getMessage() + ", Stacktrace: " + Log.getStackTraceString(th));
    }

    public void a(Object obj, Object obj2, f0 f0Var, boolean z3) {
        byte[] bArrArray;
        if (((ConcurrentHashMap) this.f520h) == null) {
            throw new IllegalStateException("addPrimitive cannot be called after build");
        }
        if (obj == null && obj2 == null) {
            throw new GeneralSecurityException("at least one of the `fullPrimitive` or `primitive` must be set");
        }
        if (f0Var.F() != Z.f4242h) {
            throw new GeneralSecurityException("only ENABLED key is allowed");
        }
        Integer numValueOf = Integer.valueOf(f0Var.D());
        if (f0Var.E() == r0.f4251j) {
            numValueOf = null;
        }
        X0.b bVarA = e1.h.f3343b.a(e1.n.j(f0Var.C().D(), f0Var.C().E(), f0Var.C().C(), f0Var.E(), numValueOf));
        int iOrdinal = f0Var.E().ordinal();
        if (iOrdinal == 1) {
            bArrArray = ByteBuffer.allocate(5).put((byte) 1).putInt(f0Var.D()).array();
        } else if (iOrdinal == 2) {
            bArrArray = ByteBuffer.allocate(5).put((byte) 0).putInt(f0Var.D()).array();
        } else if (iOrdinal != 3) {
            if (iOrdinal != 4) {
                throw new GeneralSecurityException("unknown output prefix type");
            }
            bArrArray = ByteBuffer.allocate(5).put((byte) 0).putInt(f0Var.D()).array();
        } else {
            bArrArray = X0.b.f1931a;
        }
        X0.k kVar = new X0.k(obj, obj2, bArrArray, f0Var.F(), f0Var.E(), f0Var.D(), f0Var.C().D(), bVarA);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f520h;
        ArrayList arrayList = (ArrayList) this.f521i;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(kVar);
        byte[] bArr = kVar.f1944c;
        X0.l lVar = new X0.l(bArr != null ? Arrays.copyOf(bArr, bArr.length) : null);
        List list = (List) concurrentHashMap.put(lVar, Collections.unmodifiableList(arrayList2));
        if (list != null) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(list);
            arrayList3.add(kVar);
            concurrentHashMap.put(lVar, Collections.unmodifiableList(arrayList3));
        }
        arrayList.add(kVar);
        if (z3) {
            if (((X0.k) this.f522j) != null) {
                throw new IllegalStateException("you cannot set two primary primitives");
            }
            this.f522j = kVar;
        }
    }

    public Y0.k b() {
        if (((Integer) this.f519g) == null) {
            throw new GeneralSecurityException("AES key size is not set");
        }
        if (((Integer) this.f520h) == null) {
            throw new GeneralSecurityException("HMAC key size is not set");
        }
        Integer num = (Integer) this.f521i;
        if (num == null) {
            throw new GeneralSecurityException("tag size is not set");
        }
        if (((Y0.j) this.f522j) == null) {
            throw new GeneralSecurityException("hash type is not set");
        }
        if (((Y0.j) this.f523k) == null) {
            throw new GeneralSecurityException("variant is not set");
        }
        int iIntValue = num.intValue();
        Y0.j jVar = (Y0.j) this.f522j;
        if (jVar == Y0.j.f1970c) {
            if (iIntValue > 20) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num));
            }
        } else if (jVar == Y0.j.f1971d) {
            if (iIntValue > 28) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num));
            }
        } else if (jVar == Y0.j.e) {
            if (iIntValue > 32) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num));
            }
        } else if (jVar == Y0.j.f1972f) {
            if (iIntValue > 48) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num));
            }
        } else {
            if (jVar != Y0.j.f1973g) {
                throw new GeneralSecurityException("unknown hash type; must be SHA1, SHA224, SHA256, SHA384 or SHA512");
            }
            if (iIntValue > 64) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num));
            }
        }
        return new Y0.k(((Integer) this.f519g).intValue(), ((Integer) this.f520h).intValue(), ((Integer) this.f521i).intValue(), (Y0.j) this.f523k, (Y0.j) this.f522j);
    }

    public b2.l d() {
        if (((C0582i) this.f521i) == null) {
            this.f521i = new C0582i(this);
        }
        C0582i c0582i = (C0582i) this.f521i;
        A2.i.b(c0582i);
        return c0582i;
    }

    public void f(Runnable runnable) {
        Context context = (Context) this.f522j;
        if (context instanceof Activity) {
            ((Activity) context).runOnUiThread(runnable);
        } else {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    public void g(C0620a c0620a) {
        C0568N c0568n = new C0568N(11);
        r0.i iVar = (r0.i) this.f519g;
        String str = (String) this.f520h;
        InterfaceC0624e interfaceC0624e = (InterfaceC0624e) this.f522j;
        C0622c c0622c = (C0622c) this.f521i;
        r0.o oVar = (r0.o) this.f523k;
        EnumC0623d enumC0623d = EnumC0623d.f5081f;
        C0507h c0507hA = r0.i.a();
        c0507hA.x(iVar.f5346a);
        c0507hA.f4601i = enumC0623d;
        c0507hA.f4600h = iVar.f5347b;
        r0.i iVarR = c0507hA.r();
        e1.n nVar = new e1.n();
        nVar.e = new HashMap();
        nVar.f3355c = Long.valueOf(oVar.f5362a.a());
        nVar.f3356d = Long.valueOf(oVar.f5363b.a());
        nVar.f3353a = str;
        nVar.f3354b = new r0.k(c0622c, (byte[]) interfaceC0624e.apply(c0620a.f5077a));
        nVar.f3357f = null;
        r0.h hVarI = nVar.i();
        C0711a c0711a = (C0711a) oVar.f5364c;
        c0711a.getClass();
        c0711a.f5479b.execute(new RunnableC0033h(c0711a, iVarR, c0568n, hVarI));
    }

    @Override // o2.a
    public Object get() {
        return new C0711a((Executor) ((o2.a) this.f519g).get(), (s0.f) ((o2.a) this.f520h).get(), (C0719d) ((C0507h) this.f521i).get(), (InterfaceC0732d) ((o2.a) this.f522j).get(), (InterfaceC0745c) ((o2.a) this.f523k).get());
    }

    public String toString() {
        switch (this.f518f) {
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                StringBuilder sb = new StringBuilder();
                sb.append("FontRequest {mProviderAuthority: " + ((String) this.f520h) + ", mProviderPackage: " + ((String) this.f521i) + ", mQuery: " + ((String) this.f519g) + ", mCertificates:");
                int i3 = 0;
                while (true) {
                    List list = (List) this.f522j;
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

    public /* synthetic */ E(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i3) {
        this.f518f = i3;
        this.f519g = obj;
        this.f520h = obj2;
        this.f521i = obj3;
        this.f522j = obj4;
        this.f523k = obj5;
    }

    public E(b2.g gVar, Context context, C0593t c0593t) {
        this.f518f = 3;
        A2.i.e(gVar, "binaryMessenger");
        this.f519g = gVar;
        this.f520h = new C0577d(new b0.n(new C0580g(gVar)));
        this.f522j = context;
        this.f523k = c0593t;
    }

    public E(String str, String str2, String str3, List list) {
        this.f518f = 6;
        this.f520h = str;
        this.f521i = str2;
        this.f519g = str3;
        list.getClass();
        this.f522j = list;
        this.f523k = str + "-" + str2 + "-" + str3;
    }

    public E(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.f518f = 0;
        this.f522j = new ArrayDeque();
        this.f519g = sharedPreferences;
        this.f520h = "topic_operation_queue";
        this.f521i = ",";
        this.f523k = scheduledThreadPoolExecutor;
    }

    public E(Class cls) {
        this.f518f = 1;
        this.f520h = new ConcurrentHashMap();
        this.f521i = new ArrayList();
        this.f519g = cls;
        this.f523k = C0343a.f3506b;
    }
}
