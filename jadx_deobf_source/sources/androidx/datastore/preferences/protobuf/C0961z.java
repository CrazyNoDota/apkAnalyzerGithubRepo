package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.z */
/* JADX INFO: loaded from: classes.dex */
public class C0961z extends IOException {

    /* JADX INFO: renamed from: f */
    public boolean f2665f;

    /* JADX INFO: renamed from: a */
    public static C0961z m2110a() {
        return new C0961z("Protocol message had invalid UTF-8.");
    }

    /* JADX INFO: renamed from: b */
    public static C0960y m2111b() {
        return new C0960y("Protocol message tag had invalid wire type.");
    }

    /* JADX INFO: renamed from: c */
    public static C0961z m2112c() {
        return new C0961z("CodedInputStream encountered a malformed varint.");
    }

    /* JADX INFO: renamed from: d */
    public static C0961z m2113d() {
        return new C0961z("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: renamed from: e */
    public static C0961z m2114e() {
        return new C0961z("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
