.class public final LW0/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LW0/n;
.implements LW0/e;
.implements LW0/d;
.implements LW0/b;


# instance fields
.field public final synthetic f:I

.field public final g:Ljava/util/concurrent/Executor;

.field public final h:LW0/a;

.field public final i:LW0/q;


# direct methods
.method public synthetic constructor <init>(Ljava/util/concurrent/Executor;LW0/a;LW0/q;I)V
    .locals 0

    .line 1
    iput p4, p0, LW0/l;->f:I

    iput-object p1, p0, LW0/l;->g:Ljava/util/concurrent/Executor;

    iput-object p2, p0, LW0/l;->h:LW0/a;

    iput-object p3, p0, LW0/l;->i:LW0/q;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(LW0/h;)V
    .locals 3

    .line 1
    iget v0, p0, LW0/l;->f:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, LC0/j;

    .line 7
    .line 8
    const/4 v1, 0x5

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v0, p0, p1, v1, v2}, LC0/j;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, LW0/l;->g:Ljava/util/concurrent/Executor;

    .line 14
    .line 15
    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :pswitch_0
    new-instance v0, LC0/j;

    .line 20
    .line 21
    const/4 v1, 0x4

    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-direct {v0, p0, p1, v1, v2}, LC0/j;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, LW0/l;->g:Ljava/util/concurrent/Executor;

    .line 27
    .line 28
    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    nop

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public b()V
    .locals 1

    .line 1
    iget-object v0, p0, LW0/l;->i:LW0/q;

    .line 2
    .line 3
    invoke-virtual {v0}, LW0/q;->n()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public d(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-object v0, p0, LW0/l;->i:LW0/q;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LW0/q;->l(Ljava/lang/Exception;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public p(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, LW0/l;->i:LW0/q;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LW0/q;->m(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
