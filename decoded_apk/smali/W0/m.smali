.class public final LW0/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LW0/n;
.implements LW0/e;
.implements LW0/d;
.implements LW0/b;


# instance fields
.field public final synthetic f:I

.field public final g:Ljava/lang/Object;

.field public final h:Ljava/util/concurrent/Executor;

.field public final i:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LW0/o;LW0/b;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LW0/m;->f:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LW0/m;->g:Ljava/lang/Object;

    iput-object p1, p0, LW0/m;->h:Ljava/util/concurrent/Executor;

    iput-object p2, p0, LW0/m;->i:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LW0/o;LW0/d;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, LW0/m;->f:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LW0/m;->g:Ljava/lang/Object;

    iput-object p1, p0, LW0/m;->h:Ljava/util/concurrent/Executor;

    iput-object p2, p0, LW0/m;->i:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/util/concurrent/Executor;LW0/c;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LW0/m;->f:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LW0/m;->g:Ljava/lang/Object;

    iput-object p1, p0, LW0/m;->h:Ljava/util/concurrent/Executor;

    iput-object p2, p0, LW0/m;->i:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/util/concurrent/Executor;LW0/e;)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, LW0/m;->f:I

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LW0/m;->g:Ljava/lang/Object;

    iput-object p1, p0, LW0/m;->h:Ljava/util/concurrent/Executor;

    iput-object p2, p0, LW0/m;->i:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/util/concurrent/Executor;LW0/g;LW0/q;)V
    .locals 1

    const/4 v0, 0x4

    iput v0, p0, LW0/m;->f:I

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LW0/m;->h:Ljava/util/concurrent/Executor;

    iput-object p2, p0, LW0/m;->g:Ljava/lang/Object;

    iput-object p3, p0, LW0/m;->i:Ljava/lang/Object;

    return-void
.end method

.method private final c(LW0/h;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, LW0/h;->f()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    move-object v0, p1

    .line 8
    check-cast v0, LW0/q;

    .line 9
    .line 10
    iget-boolean v0, v0, LW0/q;->d:Z

    .line 11
    .line 12
    if-nez v0, :cond_2

    .line 13
    .line 14
    iget-object v0, p0, LW0/m;->g:Ljava/lang/Object;

    .line 15
    .line 16
    monitor-enter v0

    .line 17
    :try_start_0
    iget-object v1, p0, LW0/m;->i:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v1, LW0/d;

    .line 20
    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    monitor-exit v0

    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    goto :goto_2

    .line 27
    :cond_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    iget-object v0, p0, LW0/m;->h:Ljava/util/concurrent/Executor;

    .line 29
    .line 30
    check-cast v0, LW0/o;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, LW0/m;->g:Ljava/lang/Object;

    .line 36
    .line 37
    monitor-enter v1

    .line 38
    :try_start_1
    iget-object v0, p0, LW0/m;->i:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v0, LW0/d;

    .line 41
    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    invoke-virtual {p1}, LW0/h;->b()Ljava/lang/Exception;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-static {p1}, LG0/o;->f(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-interface {v0, p1}, LW0/d;->d(Ljava/lang/Exception;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :catchall_1
    move-exception p1

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    :goto_0
    monitor-exit v1

    .line 58
    return-void

    .line 59
    :goto_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 60
    throw p1

    .line 61
    :goto_2
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 62
    throw p1

    .line 63
    :cond_2
    return-void
.end method


# virtual methods
.method public final a(LW0/h;)V
    .locals 4

    .line 1
    iget v0, p0, LW0/m;->f:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, LC0/j;

    .line 7
    .line 8
    const/16 v1, 0x8

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-direct {v0, p0, p1, v1, v2}, LC0/j;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, LW0/m;->h:Ljava/util/concurrent/Executor;

    .line 15
    .line 16
    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :pswitch_0
    invoke-virtual {p1}, LW0/h;->f()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-object v0, p0, LW0/m;->g:Ljava/lang/Object;

    .line 27
    .line 28
    monitor-enter v0

    .line 29
    :try_start_0
    iget-object v1, p0, LW0/m;->i:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v1, LW0/e;

    .line 32
    .line 33
    if-nez v1, :cond_0

    .line 34
    .line 35
    monitor-exit v0

    .line 36
    goto :goto_1

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    iget-object v0, p0, LW0/m;->h:Ljava/util/concurrent/Executor;

    .line 41
    .line 42
    new-instance v1, LC0/j;

    .line 43
    .line 44
    const/4 v2, 0x7

    .line 45
    const/4 v3, 0x0

    .line 46
    invoke-direct {v1, p0, p1, v2, v3}, LC0/j;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 47
    .line 48
    .line 49
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :goto_0
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 54
    throw p1

    .line 55
    :cond_1
    :goto_1
    return-void

    .line 56
    :pswitch_1
    invoke-direct {p0, p1}, LW0/m;->c(LW0/h;)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :pswitch_2
    iget-object v0, p0, LW0/m;->g:Ljava/lang/Object;

    .line 61
    .line 62
    monitor-enter v0

    .line 63
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 64
    iget-object v0, p0, LW0/m;->h:Ljava/util/concurrent/Executor;

    .line 65
    .line 66
    new-instance v1, LC0/j;

    .line 67
    .line 68
    const/4 v2, 0x6

    .line 69
    const/4 v3, 0x0

    .line 70
    invoke-direct {v1, p0, p1, v2, v3}, LC0/j;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 71
    .line 72
    .line 73
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :catchall_1
    move-exception p1

    .line 78
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 79
    throw p1

    .line 80
    :pswitch_3
    check-cast p1, LW0/q;

    .line 81
    .line 82
    iget-boolean p1, p1, LW0/q;->d:Z

    .line 83
    .line 84
    if-eqz p1, :cond_4

    .line 85
    .line 86
    iget-object p1, p0, LW0/m;->g:Ljava/lang/Object;

    .line 87
    .line 88
    monitor-enter p1

    .line 89
    :try_start_4
    iget-object v0, p0, LW0/m;->i:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast v0, LW0/b;

    .line 92
    .line 93
    if-nez v0, :cond_2

    .line 94
    .line 95
    monitor-exit p1

    .line 96
    goto :goto_5

    .line 97
    :catchall_2
    move-exception v0

    .line 98
    goto :goto_4

    .line 99
    :cond_2
    monitor-exit p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 100
    iget-object p1, p0, LW0/m;->h:Ljava/util/concurrent/Executor;

    .line 101
    .line 102
    check-cast p1, LW0/o;

    .line 103
    .line 104
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    .line 106
    .line 107
    iget-object v0, p0, LW0/m;->g:Ljava/lang/Object;

    .line 108
    .line 109
    monitor-enter v0

    .line 110
    :try_start_5
    iget-object p1, p0, LW0/m;->i:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast p1, LW0/b;

    .line 113
    .line 114
    if-eqz p1, :cond_3

    .line 115
    .line 116
    invoke-interface {p1}, LW0/b;->b()V

    .line 117
    .line 118
    .line 119
    goto :goto_2

    .line 120
    :catchall_3
    move-exception p1

    .line 121
    goto :goto_3

    .line 122
    :cond_3
    :goto_2
    monitor-exit v0

    .line 123
    goto :goto_5

    .line 124
    :goto_3
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 125
    throw p1

    .line 126
    :goto_4
    :try_start_6
    monitor-exit p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 127
    throw v0

    .line 128
    :cond_4
    :goto_5
    return-void

    .line 129
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public b()V
    .locals 1

    .line 1
    iget-object v0, p0, LW0/m;->i:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LW0/q;

    .line 4
    .line 5
    invoke-virtual {v0}, LW0/q;->n()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public d(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-object v0, p0, LW0/m;->i:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LW0/q;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LW0/q;->l(Ljava/lang/Exception;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public p(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, LW0/m;->i:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LW0/q;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LW0/q;->m(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
