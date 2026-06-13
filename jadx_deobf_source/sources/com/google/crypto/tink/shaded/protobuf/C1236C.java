package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.C */
/* JADX INFO: loaded from: classes.dex */
public class C1236C extends IOException {

    /* JADX INFO: renamed from: f */
    public boolean f3272f;

    /* JADX INFO: renamed from: a */
    public static C1236C m2632a() {
        return new C1236C("Protocol message contained an invalid tag (zero).");
    }

    /* JADX INFO: renamed from: b */
    public static C1236C m2633b() {
        return new C1236C("Protocol message had invalid UTF-8.");
    }

    /* JADX INFO: renamed from: c */
    public static C1235B m2634c() {
        return new C1235B("Protocol message tag had invalid wire type.");
    }

    /* JADX INFO: renamed from: d */
    public static C1236C m2635d() {
        return new C1236C("CodedInputStream encountered a malformed varint.");
    }

    /* JADX INFO: renamed from: e */
    public static C1236C m2636e() {
        return new C1236C("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: renamed from: f */
    public static C1236C m2637f() {
        return new C1236C("Failed to parse the message.");
    }

    /* JADX INFO: renamed from: g */
    public static C1236C m2638g() {
        return new C1236C("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
