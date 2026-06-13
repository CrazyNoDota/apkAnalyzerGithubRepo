package v1;

import android.util.Base64;
import android.util.JsonWriter;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import t1.C0688b;
import t1.C0689c;
import t1.InterfaceC0690d;
import t1.InterfaceC0691e;
import t1.InterfaceC0692f;
import t1.InterfaceC0693g;

/* JADX INFO: renamed from: v1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0710e implements InterfaceC0691e, InterfaceC0693g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5471a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JsonWriter f5472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f5473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f5474d;
    public final C0706a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f5475f;

    public C0710e(BufferedWriter bufferedWriter, HashMap map, HashMap map2, C0706a c0706a, boolean z3) {
        this.f5472b = new JsonWriter(bufferedWriter);
        this.f5473c = map;
        this.f5474d = map2;
        this.e = c0706a;
        this.f5475f = z3;
    }

    @Override // t1.InterfaceC0693g
    public final InterfaceC0693g a(String str) throws IOException {
        h();
        this.f5472b.value(str);
        return this;
    }

    @Override // t1.InterfaceC0693g
    public final InterfaceC0693g b(boolean z3) throws IOException {
        h();
        this.f5472b.value(z3);
        return this;
    }

    @Override // t1.InterfaceC0691e
    public final InterfaceC0691e c(C0689c c0689c, Object obj) throws IOException {
        g(obj, c0689c.f5405a);
        return this;
    }

    @Override // t1.InterfaceC0691e
    public final InterfaceC0691e d(C0689c c0689c, int i3) throws IOException {
        String str = c0689c.f5405a;
        h();
        JsonWriter jsonWriter = this.f5472b;
        jsonWriter.name(str);
        h();
        jsonWriter.value(i3);
        return this;
    }

    @Override // t1.InterfaceC0691e
    public final InterfaceC0691e e(C0689c c0689c, long j3) throws IOException {
        String str = c0689c.f5405a;
        h();
        JsonWriter jsonWriter = this.f5472b;
        jsonWriter.name(str);
        h();
        jsonWriter.value(j3);
        return this;
    }

    public final void f(Object obj) throws IOException {
        JsonWriter jsonWriter = this.f5472b;
        if (obj == null) {
            jsonWriter.nullValue();
            return;
        }
        if (obj instanceof Number) {
            jsonWriter.value((Number) obj);
            return;
        }
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                jsonWriter.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    f(it.next());
                }
                jsonWriter.endArray();
                return;
            }
            if (obj instanceof Map) {
                jsonWriter.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        g(entry.getValue(), (String) key);
                    } catch (ClassCastException e) {
                        throw new C0688b(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e);
                    }
                }
                jsonWriter.endObject();
                return;
            }
            InterfaceC0690d interfaceC0690d = (InterfaceC0690d) this.f5473c.get(obj.getClass());
            if (interfaceC0690d != null) {
                jsonWriter.beginObject();
                interfaceC0690d.a(obj, this);
                jsonWriter.endObject();
                return;
            }
            InterfaceC0692f interfaceC0692f = (InterfaceC0692f) this.f5474d.get(obj.getClass());
            if (interfaceC0692f != null) {
                interfaceC0692f.a(obj, this);
                return;
            }
            if (!(obj instanceof Enum)) {
                jsonWriter.beginObject();
                this.e.a(obj, this);
                throw null;
            }
            String strName = ((Enum) obj).name();
            h();
            jsonWriter.value(strName);
            return;
        }
        if (obj instanceof byte[]) {
            h();
            jsonWriter.value(Base64.encodeToString((byte[]) obj, 2));
            return;
        }
        jsonWriter.beginArray();
        int i3 = 0;
        if (obj instanceof int[]) {
            int length = ((int[]) obj).length;
            while (i3 < length) {
                jsonWriter.value(r6[i3]);
                i3++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i3 < length2) {
                long j3 = jArr[i3];
                h();
                jsonWriter.value(j3);
                i3++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i3 < length3) {
                jsonWriter.value(dArr[i3]);
                i3++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i3 < length4) {
                jsonWriter.value(zArr[i3]);
                i3++;
            }
        } else if (obj instanceof Number[]) {
            Number[] numberArr = (Number[]) obj;
            int length5 = numberArr.length;
            while (i3 < length5) {
                f(numberArr[i3]);
                i3++;
            }
        } else {
            Object[] objArr = (Object[]) obj;
            int length6 = objArr.length;
            while (i3 < length6) {
                f(objArr[i3]);
                i3++;
            }
        }
        jsonWriter.endArray();
    }

    public final void g(Object obj, String str) throws IOException {
        boolean z3 = this.f5475f;
        JsonWriter jsonWriter = this.f5472b;
        if (z3) {
            if (obj == null) {
                return;
            }
            h();
            jsonWriter.name(str);
            f(obj);
            return;
        }
        h();
        jsonWriter.name(str);
        if (obj == null) {
            jsonWriter.nullValue();
        } else {
            f(obj);
        }
    }

    public final void h() {
        if (!this.f5471a) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
    }
}
