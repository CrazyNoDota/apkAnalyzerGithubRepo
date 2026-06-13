.class public final LJ/p;
.super Lt2/f;
.source "SourceFile"

# interfaces
.implements Lz2/p;


# instance fields
.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:LJ/Z;


# direct methods
.method public constructor <init>(LJ/Z;Lr2/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ/p;->k:LJ/Z;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lt2/f;-><init>(ILr2/d;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;Lr2/d;)Lr2/d;
    .locals 2

    .line 1
    new-instance v0, LJ/p;

    .line 2
    .line 3
    iget-object v1, p0, LJ/p;->k:LJ/Z;

    .line 4
    .line 5
    invoke-direct {v0, v1, p2}, LJ/p;-><init>(LJ/Z;Lr2/d;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, LJ/p;->j:Ljava/lang/Object;

    .line 9
    .line 10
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
    invoke-virtual {p0, p1, p2}, LJ/p;->c(Ljava/lang/Object;Lr2/d;)Lr2/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LJ/p;

    .line 10
    .line 11
    sget-object p2, Lp2/h;->a:Lp2/h;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, LJ/p;->l(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final l(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-static {p1}, LT2/a;->R(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, LJ/p;->j:Ljava/lang/Object;

    .line 5
    .line 6
    check-cast p1, LJ/Z;

    .line 7
    .line 8
    instance-of v0, p1, LJ/c;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget p1, p1, LJ/Z;->a:I

    .line 13
    .line 14
    iget-object v0, p0, LJ/p;->k:LJ/Z;

    .line 15
    .line 16
    iget v0, v0, LJ/Z;->a:I

    .line 17
    .line 18
    if-gt p1, v0, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method
