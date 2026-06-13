.class public interface abstract Lg2/h;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Lb2/g;Lg2/c;)V
    .locals 4

    .line 1
    new-instance v0, LI1/C;

    .line 2
    .line 3
    new-instance v1, Lb2/r;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "dev.flutter.pigeon.FirebaseAppHostApi.setAutomaticDataCollectionEnabled"

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-direct {v0, p0, v2, v1, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 12
    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    new-instance v1, Lg2/f;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-direct {v1, p1, v2}, Lg2/f;-><init>(Lg2/c;I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, LI1/C;->p(Lb2/c;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-virtual {v0, v3}, LI1/C;->p(Lb2/c;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    new-instance v0, LI1/C;

    .line 30
    .line 31
    new-instance v1, Lb2/r;

    .line 32
    .line 33
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 34
    .line 35
    .line 36
    const-string v2, "dev.flutter.pigeon.FirebaseAppHostApi.setAutomaticResourceManagementEnabled"

    .line 37
    .line 38
    invoke-direct {v0, p0, v2, v1, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 39
    .line 40
    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    new-instance v1, Lg2/f;

    .line 44
    .line 45
    const/4 v2, 0x1

    .line 46
    invoke-direct {v1, p1, v2}, Lg2/f;-><init>(Lg2/c;I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v1}, LI1/C;->p(Lb2/c;)V

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    invoke-virtual {v0, v3}, LI1/C;->p(Lb2/c;)V

    .line 54
    .line 55
    .line 56
    :goto_1
    new-instance v0, LI1/C;

    .line 57
    .line 58
    new-instance v1, Lb2/r;

    .line 59
    .line 60
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 61
    .line 62
    .line 63
    const-string v2, "dev.flutter.pigeon.FirebaseAppHostApi.delete"

    .line 64
    .line 65
    invoke-direct {v0, p0, v2, v1, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 66
    .line 67
    .line 68
    if-eqz p1, :cond_2

    .line 69
    .line 70
    new-instance p0, Lg2/f;

    .line 71
    .line 72
    const/4 v1, 0x2

    .line 73
    invoke-direct {p0, p1, v1}, Lg2/f;-><init>(Lg2/c;I)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0, p0}, LI1/C;->p(Lb2/c;)V

    .line 77
    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_2
    invoke-virtual {v0, v3}, LI1/C;->p(Lb2/c;)V

    .line 81
    .line 82
    .line 83
    :goto_2
    return-void
.end method
