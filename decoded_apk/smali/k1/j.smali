.class public final Lk1/j;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final b:Lk1/j;

.field public static final c:Lk1/j;


# instance fields
.field public final a:Lk1/i;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lk1/j;

    .line 2
    .line 3
    new-instance v1, LD0/g;

    .line 4
    .line 5
    const/16 v2, 0xe

    .line 6
    .line 7
    invoke-direct {v1, v2}, LD0/g;-><init>(I)V

    .line 8
    .line 9
    .line 10
    invoke-direct {v0, v1}, Lk1/j;-><init>(Lk1/k;)V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lk1/j;->b:Lk1/j;

    .line 14
    .line 15
    new-instance v0, Lk1/j;

    .line 16
    .line 17
    new-instance v1, LG0/f;

    .line 18
    .line 19
    const/16 v2, 0xf

    .line 20
    .line 21
    invoke-direct {v1, v2}, LG0/f;-><init>(I)V

    .line 22
    .line 23
    .line 24
    invoke-direct {v0, v1}, Lk1/j;-><init>(Lk1/k;)V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lk1/j;->c:Lk1/j;

    .line 28
    .line 29
    new-instance v0, Lk1/j;

    .line 30
    .line 31
    new-instance v1, LD0/g;

    .line 32
    .line 33
    const/16 v2, 0x10

    .line 34
    .line 35
    invoke-direct {v1, v2}, LD0/g;-><init>(I)V

    .line 36
    .line 37
    .line 38
    invoke-direct {v0, v1}, Lk1/j;-><init>(Lk1/k;)V

    .line 39
    .line 40
    .line 41
    new-instance v0, Lk1/j;

    .line 42
    .line 43
    new-instance v1, Ly1/d;

    .line 44
    .line 45
    const/16 v2, 0xf

    .line 46
    .line 47
    invoke-direct {v1, v2}, Ly1/d;-><init>(I)V

    .line 48
    .line 49
    .line 50
    invoke-direct {v0, v1}, Lk1/j;-><init>(Lk1/k;)V

    .line 51
    .line 52
    .line 53
    new-instance v0, Lk1/j;

    .line 54
    .line 55
    new-instance v1, LG0/f;

    .line 56
    .line 57
    const/16 v2, 0xe

    .line 58
    .line 59
    invoke-direct {v1, v2}, LG0/f;-><init>(I)V

    .line 60
    .line 61
    .line 62
    invoke-direct {v0, v1}, Lk1/j;-><init>(Lk1/k;)V

    .line 63
    .line 64
    .line 65
    new-instance v0, Lk1/j;

    .line 66
    .line 67
    new-instance v1, LD0/g;

    .line 68
    .line 69
    const/16 v2, 0xf

    .line 70
    .line 71
    invoke-direct {v1, v2}, LD0/g;-><init>(I)V

    .line 72
    .line 73
    .line 74
    invoke-direct {v0, v1}, Lk1/j;-><init>(Lk1/k;)V

    .line 75
    .line 76
    .line 77
    new-instance v0, Lk1/j;

    .line 78
    .line 79
    new-instance v1, Ly1/d;

    .line 80
    .line 81
    const/16 v2, 0xe

    .line 82
    .line 83
    invoke-direct {v1, v2}, Ly1/d;-><init>(I)V

    .line 84
    .line 85
    .line 86
    invoke-direct {v0, v1}, Lk1/j;-><init>(Lk1/k;)V

    .line 87
    .line 88
    .line 89
    return-void
.end method

.method public constructor <init>(Lk1/k;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lb1/a;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    new-instance v0, Lk1/h;

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    invoke-direct {v0, p1, v1}, Lk1/h;-><init>(Lk1/k;I)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lk1/j;->a:Lk1/i;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const-string v0, "java.vendor"

    .line 22
    .line 23
    invoke-static {v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string v1, "The Android Project"

    .line 28
    .line 29
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    new-instance v0, Lk1/h;

    .line 36
    .line 37
    const/4 v1, 0x0

    .line 38
    invoke-direct {v0, p1, v1}, Lk1/h;-><init>(Lk1/k;I)V

    .line 39
    .line 40
    .line 41
    iput-object v0, p0, Lk1/j;->a:Lk1/i;

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    new-instance v0, Lb0/n;

    .line 45
    .line 46
    invoke-direct {v0, p1}, Lb0/n;-><init>(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    iput-object v0, p0, Lk1/j;->a:Lk1/i;

    .line 50
    .line 51
    :goto_0
    return-void
.end method
