.class public abstract LY0/B;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Le1/j;

.field public static final b:Le1/i;

.field public static final c:Le1/b;

.field public static final d:Le1/a;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-string v0, "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key"

    .line 2
    .line 3
    invoke-static {v0}, Le1/s;->b(Ljava/lang/String;)Ll1/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Le1/j;

    .line 8
    .line 9
    const-class v2, LY0/A;

    .line 10
    .line 11
    invoke-direct {v1, v2}, Le1/j;-><init>(Ljava/lang/Class;)V

    .line 12
    .line 13
    .line 14
    sput-object v1, LY0/B;->a:Le1/j;

    .line 15
    .line 16
    new-instance v1, Le1/i;

    .line 17
    .line 18
    invoke-direct {v1, v0}, Le1/i;-><init>(Ll1/a;)V

    .line 19
    .line 20
    .line 21
    sput-object v1, LY0/B;->b:Le1/i;

    .line 22
    .line 23
    new-instance v1, Le1/b;

    .line 24
    .line 25
    const-class v2, LY0/z;

    .line 26
    .line 27
    invoke-direct {v1, v2}, Le1/b;-><init>(Ljava/lang/Class;)V

    .line 28
    .line 29
    .line 30
    sput-object v1, LY0/B;->c:Le1/b;

    .line 31
    .line 32
    new-instance v1, LB/c;

    .line 33
    .line 34
    const/16 v2, 0x12

    .line 35
    .line 36
    invoke-direct {v1, v2}, LB/c;-><init>(I)V

    .line 37
    .line 38
    .line 39
    new-instance v2, Le1/a;

    .line 40
    .line 41
    invoke-direct {v2, v0, v1}, Le1/a;-><init>(Ll1/a;LB/c;)V

    .line 42
    .line 43
    .line 44
    sput-object v2, LY0/B;->d:Le1/a;

    .line 45
    .line 46
    return-void
.end method
