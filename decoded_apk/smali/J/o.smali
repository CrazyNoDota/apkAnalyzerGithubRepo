.class public final LJ/o;
.super Lt2/f;
.source "SourceFile"

# interfaces
.implements Lz2/p;


# instance fields
.field public synthetic j:Ljava/lang/Object;


# virtual methods
.method public final c(Ljava/lang/Object;Lr2/d;)Lr2/d;
    .locals 2

    .line 1
    new-instance v0, LJ/o;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1, p2}, Lt2/f;-><init>(ILr2/d;)V

    .line 5
    .line 6
    .line 7
    iput-object p1, v0, LJ/o;->j:Ljava/lang/Object;

    .line 8
    .line 9
    return-object v0
.end method

.method public final i(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LJ/Z;

    .line 2
    .line 3
    check-cast p2, Lr2/d;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LJ/o;->c(Ljava/lang/Object;Lr2/d;)Lr2/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LJ/o;

    .line 10
    .line 11
    sget-object p2, Lp2/h;->a:Lp2/h;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, LJ/o;->l(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final l(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p1}, LT2/a;->R(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, LJ/o;->j:Ljava/lang/Object;

    .line 5
    .line 6
    check-cast p1, LJ/Z;

    .line 7
    .line 8
    instance-of p1, p1, LJ/P;

    .line 9
    .line 10
    xor-int/lit8 p1, p1, 0x1

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
