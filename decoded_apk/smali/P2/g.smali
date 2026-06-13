.class public abstract LP2/g;
.super LI2/J;
.source "SourceFile"


# instance fields
.field public h:LP2/b;


# virtual methods
.method public final g(Lr2/i;Ljava/lang/Runnable;)V
    .locals 2

    .line 1
    iget-object p1, p0, LP2/g;->h:LP2/b;

    .line 2
    .line 3
    sget-object v0, LP2/b;->m:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 4
    .line 5
    sget-object v0, LP2/k;->g:LP2/i;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p1, p2, v0, v1}, LP2/b;->b(Ljava/lang/Runnable;LP2/i;Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
