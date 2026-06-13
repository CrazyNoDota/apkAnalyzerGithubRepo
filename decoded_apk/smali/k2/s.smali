.class public final Lk2/s;
.super Lt2/f;
.source "SourceFile"

# interfaces
.implements Lz2/p;


# instance fields
.field public j:LA2/q;

.field public k:I

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic m:Lk2/K;

.field public final synthetic n:LA2/q;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lk2/K;LA2/q;Lr2/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lk2/s;->l:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lk2/s;->m:Lk2/K;

    .line 4
    .line 5
    iput-object p3, p0, Lk2/s;->n:LA2/q;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lt2/f;-><init>(ILr2/d;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;Lr2/d;)Lr2/d;
    .locals 3

    .line 1
    new-instance p1, Lk2/s;

    .line 2
    .line 3
    iget-object v0, p0, Lk2/s;->m:Lk2/K;

    .line 4
    .line 5
    iget-object v1, p0, Lk2/s;->n:LA2/q;

    .line 6
    .line 7
    iget-object v2, p0, Lk2/s;->l:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {p1, v2, v0, v1, p2}, Lk2/s;-><init>(Ljava/lang/String;Lk2/K;LA2/q;Lr2/d;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final i(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LI2/u;

    .line 2
    .line 3
    check-cast p2, Lr2/d;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lk2/s;->c(Ljava/lang/Object;Lr2/d;)Lr2/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lk2/s;

    .line 10
    .line 11
    sget-object p2, Lp2/h;->a:Lp2/h;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lk2/s;->l(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final l(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Ls2/a;->f:Ls2/a;

    .line 2
    .line 3
    iget v1, p0, Lk2/s;->k:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lk2/s;->j:LA2/q;

    .line 11
    .line 12
    invoke-static {p1}, LT2/a;->R(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_1
    invoke-static {p1}, LT2/a;->R(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lk2/s;->l:Ljava/lang/String;

    .line 28
    .line 29
    new-instance v1, LN/e;

    .line 30
    .line 31
    invoke-direct {v1, p1}, LN/e;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lk2/s;->m:Lk2/K;

    .line 35
    .line 36
    iget-object v3, p1, Lk2/K;->f:Landroid/content/Context;

    .line 37
    .line 38
    if-eqz v3, :cond_3

    .line 39
    .line 40
    invoke-static {v3}, Lk2/L;->a(Landroid/content/Context;)LK1/c;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    iget-object v3, v3, LK1/c;->g:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v3, LJ/h;

    .line 47
    .line 48
    invoke-interface {v3}, LJ/h;->getData()LL2/d;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    new-instance v4, Lk2/h;

    .line 53
    .line 54
    const/4 v5, 0x1

    .line 55
    invoke-direct {v4, v3, v1, p1, v5}, Lk2/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, Lk2/s;->n:LA2/q;

    .line 59
    .line 60
    iput-object p1, p0, Lk2/s;->j:LA2/q;

    .line 61
    .line 62
    iput v2, p0, Lk2/s;->k:I

    .line 63
    .line 64
    invoke-static {v4, p0}, LL2/r;->c(LL2/d;Lt2/b;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    if-ne v1, v0, :cond_2

    .line 69
    .line 70
    return-object v0

    .line 71
    :cond_2
    move-object v0, p1

    .line 72
    move-object p1, v1

    .line 73
    :goto_0
    iput-object p1, v0, LA2/q;->f:Ljava/lang/Object;

    .line 74
    .line 75
    sget-object p1, Lp2/h;->a:Lp2/h;

    .line 76
    .line 77
    return-object p1

    .line 78
    :cond_3
    const-string p1, "context"

    .line 79
    .line 80
    invoke-static {p1}, LA2/i;->g(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    const/4 p1, 0x0

    .line 84
    throw p1
.end method
