package p170v1;

import android.util.Base64;
import android.util.JsonWriter;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p163t1.C2074b;
import p163t1.C2075c;
import p163t1.InterfaceC2076d;
import p163t1.InterfaceC2077e;
import p163t1.InterfaceC2078f;
import p163t1.InterfaceC2079g;

/* JADX INFO: renamed from: v1.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2115e implements InterfaceC2077e, InterfaceC2079g {

    /* JADX INFO: renamed from: a */
    public final boolean f5727a = true;

    /* JADX INFO: renamed from: b */
    public final JsonWriter f5728b;

    /* JADX INFO: renamed from: c */
    public final HashMap f5729c;

    /* JADX INFO: renamed from: d */
    public final HashMap f5730d;

    /* JADX INFO: renamed from: e */
    public final C2111a f5731e;

    /* JADX INFO: renamed from: f */
    public final boolean f5732f;

    public C2115e(BufferedWriter bufferedWriter, HashMap map, HashMap map2, C2111a c2111a, boolean z3) {
        this.f5728b = new JsonWriter(bufferedWriter);
        this.f5729c = map;
        this.f5730d = map2;
        this.f5731e = c2111a;
        this.f5732f = z3;
    }

    @Override // p163t1.InterfaceC2079g
    /* JADX INFO: renamed from: a */
    public final InterfaceC2079g mo3919a(String str) throws IOException {
        m3971h();
        this.f5728b.value(str);
        return this;
    }

    @Override // p163t1.InterfaceC2079g
    /* JADX INFO: renamed from: b */
    public final InterfaceC2079g mo3920b(boolean z3) throws IOException {
        m3971h();
        this.f5728b.value(z3);
        return this;
    }

    @Override // p163t1.InterfaceC2077e
    /* JADX INFO: renamed from: c */
    public final InterfaceC2077e mo3916c(C2075c c2075c, Object obj) throws IOException {
        m3970g(obj, c2075c.f5658a);
        return this;
    }

    @Override // p163t1.InterfaceC2077e
    /* JADX INFO: renamed from: d */
    public final InterfaceC2077e mo3917d(C2075c c2075c, int i3) throws IOException {
        String str = c2075c.f5658a;
        m3971h();
        JsonWriter jsonWriter = this.f5728b;
        jsonWriter.name(str);
        m3971h();
        jsonWriter.value(i3);
        return this;
    }

    @Override // p163t1.InterfaceC2077e
    /* JADX INFO: renamed from: e */
    public final InterfaceC2077e mo3918e(C2075c c2075c, long j3) throws IOException {
        String str = c2075c.f5658a;
        m3971h();
        JsonWriter jsonWriter = this.f5728b;
        jsonWriter.name(str);
        m3971h();
        jsonWriter.value(j3);
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final void m3969f(Object obj) throws IOException {
        JsonWriter jsonWriter = this.f5728b;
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
                    m3969f(it.next());
                }
                jsonWriter.endArray();
                return;
            }
            if (obj instanceof Map) {
                jsonWriter.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        m3970g(entry.getValue(), (String) key);
                    } catch (ClassCastException e) {
                        throw new C2074b(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e);
                    }
                }
                jsonWriter.endObject();
                return;
            }
            InterfaceC2076d interfaceC2076d = (InterfaceC2076d) this.f5729c.get(obj.getClass());
            if (interfaceC2076d != null) {
                jsonWriter.beginObject();
                interfaceC2076d.mo742a(obj, this);
                jsonWriter.endObject();
                return;
            }
            InterfaceC2078f interfaceC2078f = (InterfaceC2078f) this.f5730d.get(obj.getClass());
            if (interfaceC2078f != null) {
                interfaceC2078f.mo742a(obj, this);
                return;
            }
            if (!(obj instanceof Enum)) {
                jsonWriter.beginObject();
                this.f5731e.mo742a(obj, this);
                throw null;
            }
            String strName = ((Enum) obj).name();
            m3971h();
            jsonWriter.value(strName);
            return;
        }
        if (obj instanceof byte[]) {
            m3971h();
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
                m3971h();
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
                m3969f(numberArr[i3]);
                i3++;
            }
        } else {
            Object[] objArr = (Object[]) obj;
            int length6 = objArr.length;
            while (i3 < length6) {
                m3969f(objArr[i3]);
                i3++;
            }
        }
        jsonWriter.endArray();
    }

    /* JADX INFO: renamed from: g */
    public final void m3970g(Object obj, String str) throws IOException {
        boolean z3 = this.f5732f;
        JsonWriter jsonWriter = this.f5728b;
        if (z3) {
            if (obj == null) {
                return;
            }
            m3971h();
            jsonWriter.name(str);
            m3969f(obj);
            return;
        }
        m3971h();
        jsonWriter.name(str);
        if (obj == null) {
            jsonWriter.nullValue();
        } else {
            m3969f(obj);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m3971h() {
        if (!this.f5727a) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
    }
}
