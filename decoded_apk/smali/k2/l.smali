.class public final Lk2/l;
.super Lt2/f;
.source "SourceFile"

# interfaces
.implements Lz2/p;


# instance fields
.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:LN/e;

.field public final synthetic l:Ljava/lang/String;


# direct methods
.method public constructor <init>(LN/e;Ljava/lang/String;Lr2/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lk2/l;->k:LN/e;

    .line 2
    .line 3
    iput-object p2, p0, Lk2/l;->l:Ljava/lang/String;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lt2/f;-><init>(ILr2/d;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;Lr2/d;)Lr2/d;
    .locals 3

    .line 1
    new-instance v0, Lk2/l;

    .line 2
    .line 3
    iget-object v1, p0, Lk2/l;->k:LN/e;

    .line 4
    .line 5
    iget-object v2, p0, Lk2/l;->l:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p2}, Lk2/l;-><init>(LN/e;Ljava/lang/String;Lr2/d;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lk2/l;->j:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final i(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN/b;

    .line 2
    .line 3
    check-cast p2, Lr2/d;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lk2/l;->c(Ljava/lang/Object;Lr2/d;)Lr2/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lk2/l;

    .line 10
    .line 11
    sget-object p2, Lp2/h;->a:Lp2/h;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lk2/l;->l(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-object p2
.end method

.method public final l(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-static {p1}, LT2/a;->R(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lk2/l;->j:Ljava/lang/Object;

    .line 5
    .line 6
    check-cast p1, LN/b;

    .line 7
    .line 8
    iget-object v0, p0, Lk2/l;->k:LN/e;

    .line 9
    .line 10
    iget-object v1, p0, Lk2/l;->l:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {p1, v0, v1}, LN/b;->d(LN/e;Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    sget-object p1, Lp2/h;->a:Lp2/h;

    .line 16
    .line 17
    return-object p1
.end method
