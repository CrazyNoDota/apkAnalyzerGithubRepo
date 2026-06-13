.class public final Lcom/google/firebase/iid/Registrar;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/firebase/components/ComponentRegistrar;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final synthetic lambda$getComponents$0$Registrar(Lp1/b;)Lcom/google/firebase/iid/FirebaseInstanceId;
    .locals 5

    .line 1
    new-instance v0, Lcom/google/firebase/iid/FirebaseInstanceId;

    .line 2
    .line 3
    const-class v1, Lm1/g;

    .line 4
    .line 5
    invoke-interface {p0, v1}, Lp1/b;->a(Ljava/lang/Class;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Lm1/g;

    .line 10
    .line 11
    const-class v2, LK1/b;

    .line 12
    .line 13
    invoke-interface {p0, v2}, Lp1/b;->c(Ljava/lang/Class;)LB1/a;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    const-class v3, Ly1/f;

    .line 18
    .line 19
    invoke-interface {p0, v3}, Lp1/b;->c(Ljava/lang/Class;)LB1/a;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    const-class v4, LC1/e;

    .line 24
    .line 25
    invoke-interface {p0, v4}, Lp1/b;->a(Ljava/lang/Class;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, LC1/e;

    .line 30
    .line 31
    invoke-direct {v0, v1, v2, v3, p0}, Lcom/google/firebase/iid/FirebaseInstanceId;-><init>(Lm1/g;LB1/a;LB1/a;LC1/e;)V

    .line 32
    .line 33
    .line 34
    return-object v0
.end method

.method public static final synthetic lambda$getComponents$1$Registrar(Lp1/b;)LA1/a;
    .locals 2

    .line 1
    new-instance v0, Lz1/f;

    .line 2
    .line 3
    const-class v1, Lcom/google/firebase/iid/FirebaseInstanceId;

    .line 4
    .line 5
    invoke-interface {p0, v1}, Lp1/b;->a(Ljava/lang/Class;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/google/firebase/iid/FirebaseInstanceId;

    .line 10
    .line 11
    invoke-direct {v0, p0}, Lz1/f;-><init>(Lcom/google/firebase/iid/FirebaseInstanceId;)V

    .line 12
    .line 13
    .line 14
    return-object v0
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
    const-class v0, Lcom/google/firebase/iid/FirebaseInstanceId;

    .line 2
    .line 3
    invoke-static {v0}, Lp1/a;->a(Ljava/lang/Class;)La2/d;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-class v2, Lm1/g;

    .line 8
    .line 9
    invoke-static {v2}, Lp1/h;->a(Ljava/lang/Class;)Lp1/h;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v1, v2}, La2/d;->a(Lp1/h;)V

    .line 14
    .line 15
    .line 16
    new-instance v2, Lp1/h;

    .line 17
    .line 18
    const-class v3, LK1/b;

    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    const/4 v5, 0x1

    .line 22
    invoke-direct {v2, v3, v4, v5}, Lp1/h;-><init>(Ljava/lang/Class;II)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1, v2}, La2/d;->a(Lp1/h;)V

    .line 26
    .line 27
    .line 28
    new-instance v2, Lp1/h;

    .line 29
    .line 30
    const-class v3, Ly1/f;

    .line 31
    .line 32
    invoke-direct {v2, v3, v4, v5}, Lp1/h;-><init>(Ljava/lang/Class;II)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, v2}, La2/d;->a(Lp1/h;)V

    .line 36
    .line 37
    .line 38
    const-class v2, LC1/e;

    .line 39
    .line 40
    invoke-static {v2}, Lp1/h;->a(Ljava/lang/Class;)Lp1/h;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v1, v2}, La2/d;->a(Lp1/h;)V

    .line 45
    .line 46
    .line 47
    sget-object v2, Lz1/e;->g:Lz1/e;

    .line 48
    .line 49
    iput-object v2, v1, La2/d;->f:Ljava/lang/Object;

    .line 50
    .line 51
    iget v2, v1, La2/d;->a:I

    .line 52
    .line 53
    if-nez v2, :cond_0

    .line 54
    .line 55
    iput v5, v1, La2/d;->a:I

    .line 56
    .line 57
    invoke-virtual {v1}, La2/d;->b()Lp1/a;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    const-class v2, LA1/a;

    .line 62
    .line 63
    invoke-static {v2}, Lp1/a;->a(Ljava/lang/Class;)La2/d;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-static {v0}, Lp1/h;->a(Ljava/lang/Class;)Lp1/h;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v2, v0}, La2/d;->a(Lp1/h;)V

    .line 72
    .line 73
    .line 74
    sget-object v0, Lz1/e;->h:Lz1/e;

    .line 75
    .line 76
    iput-object v0, v2, La2/d;->f:Ljava/lang/Object;

    .line 77
    .line 78
    invoke-virtual {v2}, La2/d;->b()Lp1/a;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    const-string v2, "fire-iid"

    .line 83
    .line 84
    const-string v3, "21.1.0"

    .line 85
    .line 86
    invoke-static {v2, v3}, La/a;->l(Ljava/lang/String;Ljava/lang/String;)Lp1/a;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    filled-new-array {v1, v0, v2}, [Lp1/a;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    return-object v0

    .line 99
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 100
    .line 101
    const-string v1, "Instantiation type has already been set."

    .line 102
    .line 103
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    throw v0
.end method
