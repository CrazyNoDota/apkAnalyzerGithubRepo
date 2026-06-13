.class public abstract Lc1/d;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Le1/j;

.field public static final b:Le1/i;

.field public static final c:Le1/b;

.field public static final d:Le1/a;

.field public static final e:Ljava/util/Map;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    const-string v0, "type.googleapis.com/google.crypto.tink.AesSivKey"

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
    const-class v2, Lc1/c;

    .line 10
    .line 11
    invoke-direct {v1, v2}, Le1/j;-><init>(Ljava/lang/Class;)V

    .line 12
    .line 13
    .line 14
    sput-object v1, Lc1/d;->a:Le1/j;

    .line 15
    .line 16
    new-instance v1, Le1/i;

    .line 17
    .line 18
    invoke-direct {v1, v0}, Le1/i;-><init>(Ll1/a;)V

    .line 19
    .line 20
    .line 21
    sput-object v1, Lc1/d;->b:Le1/i;

    .line 22
    .line 23
    new-instance v1, Le1/b;

    .line 24
    .line 25
    const-class v2, Lc1/a;

    .line 26
    .line 27
    invoke-direct {v1, v2}, Le1/b;-><init>(Ljava/lang/Class;)V

    .line 28
    .line 29
    .line 30
    sput-object v1, Lc1/d;->c:Le1/b;

    .line 31
    .line 32
    new-instance v1, LB/c;

    .line 33
    .line 34
    const/16 v2, 0x13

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
    sput-object v2, Lc1/d;->d:Le1/a;

    .line 45
    .line 46
    new-instance v0, Ljava/util/HashMap;

    .line 47
    .line 48
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 49
    .line 50
    .line 51
    sget-object v1, Lc1/b;->d:Lc1/b;

    .line 52
    .line 53
    sget-object v2, Lj1/r0;->j:Lj1/r0;

    .line 54
    .line 55
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    sget-object v3, Lc1/b;->b:Lc1/b;

    .line 59
    .line 60
    sget-object v4, Lj1/r0;->h:Lj1/r0;

    .line 61
    .line 62
    invoke-virtual {v0, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    sget-object v5, Lc1/b;->c:Lc1/b;

    .line 66
    .line 67
    sget-object v6, Lj1/r0;->k:Lj1/r0;

    .line 68
    .line 69
    invoke-virtual {v0, v5, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 73
    .line 74
    .line 75
    new-instance v0, Ljava/util/EnumMap;

    .line 76
    .line 77
    const-class v7, Lj1/r0;

    .line 78
    .line 79
    invoke-direct {v0, v7}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, v2, v1}, Ljava/util/EnumMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, v4, v3}, Ljava/util/EnumMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0, v6, v5}, Ljava/util/EnumMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    sget-object v1, Lj1/r0;->i:Lj1/r0;

    .line 92
    .line 93
    invoke-virtual {v0, v1, v5}, Ljava/util/EnumMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    sput-object v0, Lc1/d;->e:Ljava/util/Map;

    .line 101
    .line 102
    return-void
.end method
