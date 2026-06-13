package p152q0;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.BufferedReader;
import java.io.IOException;

/* JADX INFO: renamed from: q0.m */
/* JADX INFO: loaded from: classes.dex */
public final class C1963m {

    /* JADX INFO: renamed from: a */
    public final long f5477a;

    public C1963m(long j3) {
        this.f5477a = j3;
    }

    /* JADX INFO: renamed from: a */
    public static C1963m m3809a(BufferedReader bufferedReader) throws IOException {
        JsonReader jsonReader = new JsonReader(bufferedReader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    return jsonReader.peek() == JsonToken.STRING ? new C1963m(Long.parseLong(jsonReader.nextString())) : new C1963m(jsonReader.nextLong());
                }
                jsonReader.skipValue();
            }
            throw new IOException("Response is missing nextRequestWaitMillis field.");
        } finally {
            jsonReader.close();
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1963m) {
            return this.f5477a == ((C1963m) obj).f5477a;
        }
        return false;
    }

    public final int hashCode() {
        long j3 = this.f5477a;
        return ((int) ((j3 >>> 32) ^ j3)) ^ 1000003;
    }

    public final String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f5477a + "}";
    }
}
