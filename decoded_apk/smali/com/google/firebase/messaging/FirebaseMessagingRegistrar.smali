.class public Lcom/google/firebase/messaging/FirebaseMessagingRegistrar;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/firebase/components/ComponentRegistrar;


# static fields
.field private static final LIBRARY_NAME:Ljava/lang/String; = "fire-fcm"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Le1/n;)Lcom/google/firebase/messaging/FirebaseMessaging;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/google/firebase/messaging/FirebaseMessagingRegistrar;->lambda$getComponents$0(Lp1/b;)Lcom/google/firebase/messaging/FirebaseMessaging;

    move-result-object p0

    return-object p0
.end method

.method private static synthetic lambda$getComponents$0(Lp1/b;)Lcom/google/firebase/messaging/FirebaseMessaging;
    .locals 9

    .line 1
    new-instance v8, Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 2
    .line 3
    const-class v0, Lm1/g;

    .line 4
    .line 5
    invoke-interface {p0, v0}, Lp1/b;->a(Ljava/lang/Class;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    move-object v1, v0

    .line 10
    check-cast v1, Lm1/g;

    .line 11
    .line 12
    const-class v0, LA1/a;

    .line 13
    .line 14
    invoke-interface {p0, v0}, Lp1/b;->a(Ljava/lang/Class;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    move-object v2, v0

    .line 19
    check-cast v2, LA1/a;

    .line 20
    .line 21
    const-class v0, LK1/b;

    .line 22
    .line 23
    invoke-interface {p0, v0}, Lp1/b;->c(Ljava/lang/Class;)LB1/a;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    const-class v0, Ly1/f;

    .line 28
    .line 29
    invoke-interface {p0, v0}, Lp1/b;->c(Ljava/lang/Class;)LB1/a;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    const-class v0, LC1/e;

    .line 34
    .line 35
    invoke-interface {p0, v0}, Lp1/b;->a(Ljava/lang/Class;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    move-object v5, v0

    .line 40
    check-cast v5, LC1/e;

    .line 41
    .line 42
    const-class v0, Lo0/f;

    .line 43
    .line 44
    invoke-interface {p0, v0}, Lp1/b;->a(Ljava/lang/Class;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    move-object v6, v0

    .line 49
    check-cast v6, Lo0/f;

    .line 50
    .line 51
    const-class v0, Lx1/c;

    .line 52
    .line 53
    invoke-interface {p0, v0}, Lp1/b;->a(Ljava/lang/Class;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    move-object v7, p0

    .line 58
    check-cast v7, Lx1/c;

    .line 59
    .line 60
    move-object v0, v8

    .line 61
    invoke-direct/range {v0 .. v7}, Lcom/google/firebase/messaging/FirebaseMessaging;-><init>(Lm1/g;LA1/a;LB1/a;LB1/a;LC1/e;Lo0/f;Lx1/c;)V

    .line 62
    .line 63
    .line 64
    return-object v8
.end method


# virtual methods
.method public getComponents()Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lp1/a;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 2
    .line 3
    invoke-static {v0}, Lp1/a;->a(Ljava/lang/Class;)La2/d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "fire-fcm"

    .line 8
    .line 9
    iput-object v1, v0, La2/d;->c:Ljava/lang/Object;

    .line 10
    .line 11
    const-class v2, Lm1/g;

    .line 12
    .line 13
    invoke-static {v2}, Lp1/h;->a(Ljava/lang/Class;)Lp1/h;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v0, v2}, La2/d;->a(Lp1/h;)V

    .line 18
    .line 19
    .line 20
    new-instance v2, Lp1/h;

    .line 21
    .line 22
    const-class v3, LA1/a;

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    invoke-direct {v2, v3, v4, v4}, Lp1/h;-><init>(Ljava/lang/Class;II)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v2}, La2/d;->a(Lp1/h;)V

    .line 29
    .line 30
    .line 31
    new-instance v2, Lp1/h;

    .line 32
    .line 33
    const-class v3, LK1/b;

    .line 34
    .line 35
    const/4 v5, 0x1

    .line 36
    invoke-direct {v2, v3, v4, v5}, Lp1/h;-><init>(Ljava/lang/Class;II)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v2}, La2/d;->a(Lp1/h;)V

    .line 40
    .line 41
    .line 42
    new-instance v2, Lp1/h;

    .line 43
    .line 44
    const-class v3, Ly1/f;

    .line 45
    .line 46
    invoke-direct {v2, v3, v4, v5}, Lp1/h;-><init>(Ljava/lang/Class;II)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v2}, La2/d;->a(Lp1/h;)V

    .line 50
    .line 51
    .line 52
    new-instance v2, Lp1/h;

    .line 53
    .line 54
    const-class v3, Lo0/f;

    .line 55
    .line 56
    invoke-direct {v2, v3, v4, v4}, Lp1/h;-><init>(Ljava/lang/Class;II)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v2}, La2/d;->a(Lp1/h;)V

    .line 60
    .line 61
    .line 62
    const-class v2, LC1/e;

    .line 63
    .line 64
    invoke-static {v2}, Lp1/h;->a(Ljava/lang/Class;)Lp1/h;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {v0, v2}, La2/d;->a(Lp1/h;)V

    .line 69
    .line 70
    .line 71
    const-class v2, Lx1/c;

    .line 72
    .line 73
    invoke-static {v2}, Lp1/h;->a(Ljava/lang/Class;)Lp1/h;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-virtual {v0, v2}, La2/d;->a(Lp1/h;)V

    .line 78
    .line 79
    .line 80
    new-instance v2, LB/c;

    .line 81
    .line 82
    const/4 v3, 0x5

    .line 83
    invoke-direct {v2, v3}, LB/c;-><init>(I)V

    .line 84
    .line 85
    .line 86
    iput-object v2, v0, La2/d;->f:Ljava/lang/Object;

    .line 87
    .line 88
    iget v2, v0, La2/d;->a:I

    .line 89
    .line 90
    if-nez v2, :cond_0

    .line 91
    .line 92
    iput v5, v0, La2/d;->a:I

    .line 93
    .line 94
    invoke-virtual {v0}, La2/d;->b()Lp1/a;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    const-string v2, "23.4.1"

    .line 99
    .line 100
    invoke-static {v1, v2}, La/a;->l(Ljava/lang/String;Ljava/lang/String;)Lp1/a;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    filled-new-array {v0, v1}, [Lp1/a;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    return-object v0

    .line 113
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 114
    .line 115
    const-string v1, "Instantiation type has already been set."

    .line 116
    .line 117
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    throw v0
.end method
