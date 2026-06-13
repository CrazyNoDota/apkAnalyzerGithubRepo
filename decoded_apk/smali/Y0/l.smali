.class public abstract LY0/l;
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
    const-string v0, "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey"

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
    const-class v2, LY0/k;

    .line 10
    .line 11
    invoke-direct {v1, v2}, Le1/j;-><init>(Ljava/lang/Class;)V

    .line 12
    .line 13
    .line 14
    sput-object v1, LY0/l;->a:Le1/j;

    .line 15
    .line 16
    new-instance v1, Le1/i;

    .line 17
    .line 18
    invoke-direct {v1, v0}, Le1/i;-><init>(Ll1/a;)V

    .line 19
    .line 20
    .line 21
    sput-object v1, LY0/l;->b:Le1/i;

    .line 22
    .line 23
    new-instance v1, Le1/b;

    .line 24
    .line 25
    const-class v2, LY0/f;

    .line 26
    .line 27
    invoke-direct {v1, v2}, Le1/b;-><init>(Ljava/lang/Class;)V

    .line 28
    .line 29
    .line 30
    sput-object v1, LY0/l;->c:Le1/b;

    .line 31
    .line 32
    new-instance v1, LB/c;

    .line 33
    .line 34
    const/16 v2, 0xd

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
    sput-object v2, LY0/l;->d:Le1/a;

    .line 45
    .line 46
    return-void
.end method

.method public static a(Lj1/O;)LY0/j;
    .locals 3

    .line 1
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_4

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq v0, v1, :cond_3

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    if-eq v0, v1, :cond_2

    .line 13
    .line 14
    const/4 v1, 0x4

    .line 15
    if-eq v0, v1, :cond_1

    .line 16
    .line 17
    const/4 v1, 0x5

    .line 18
    if-ne v0, v1, :cond_0

    .line 19
    .line 20
    sget-object p0, LY0/j;->d:LY0/j;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_0
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 24
    .line 25
    new-instance v1, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    const-string v2, "Unable to parse HashType: "

    .line 28
    .line 29
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Lj1/O;->a()I

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-direct {v0, p0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw v0

    .line 47
    :cond_1
    sget-object p0, LY0/j;->g:LY0/j;

    .line 48
    .line 49
    return-object p0

    .line 50
    :cond_2
    sget-object p0, LY0/j;->e:LY0/j;

    .line 51
    .line 52
    return-object p0

    .line 53
    :cond_3
    sget-object p0, LY0/j;->f:LY0/j;

    .line 54
    .line 55
    return-object p0

    .line 56
    :cond_4
    sget-object p0, LY0/j;->c:LY0/j;

    .line 57
    .line 58
    return-object p0
.end method
