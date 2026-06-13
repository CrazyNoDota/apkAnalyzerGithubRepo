.class public LO/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnCancelListener;
.implements Landroid/content/DialogInterface$OnDismissListener;
.implements Landroid/content/ComponentCallbacks;
.implements Landroid/view/View$OnCreateContextMenuListener;
.implements Landroidx/lifecycle/k;
.implements Landroidx/lifecycle/B;
.implements Landroidx/lifecycle/b;
.implements LU/f;


# static fields
.field public static final u:Ljava/lang/Object;


# instance fields
.field public final f:I

.field public final g:Ljava/lang/String;

.field public final h:LO/k;

.field public final i:Z

.field public j:LC0/d;

.field public final k:Landroidx/lifecycle/f;

.field public l:Landroidx/lifecycle/m;

.field public m:LF0/u;

.field public final n:Ljava/util/ArrayList;

.field public final o:LC/k;

.field public final p:LO/e;

.field public final q:Z

.field public r:I

.field public s:Z

.field public t:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LO/f;->u:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, LO/f;->f:I

    .line 6
    .line 7
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, LO/f;->g:Ljava/lang/String;

    .line 16
    .line 17
    new-instance v0, LO/k;

    .line 18
    .line 19
    invoke-direct {v0}, LO/k;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, LO/f;->h:LO/k;

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    iput-boolean v0, p0, LO/f;->i:Z

    .line 26
    .line 27
    new-instance v0, LO/c;

    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    invoke-direct {v0, p0, v1}, LO/c;-><init>(LO/f;I)V

    .line 31
    .line 32
    .line 33
    sget-object v0, Landroidx/lifecycle/f;->j:Landroidx/lifecycle/f;

    .line 34
    .line 35
    iput-object v0, p0, LO/f;->k:Landroidx/lifecycle/f;

    .line 36
    .line 37
    new-instance v0, Landroidx/lifecycle/p;

    .line 38
    .line 39
    invoke-direct {v0}, Landroidx/lifecycle/p;-><init>()V

    .line 40
    .line 41
    .line 42
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 43
    .line 44
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 45
    .line 46
    .line 47
    new-instance v0, Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object v0, p0, LO/f;->n:Ljava/util/ArrayList;

    .line 53
    .line 54
    new-instance v0, LC/k;

    .line 55
    .line 56
    const/16 v1, 0x9

    .line 57
    .line 58
    invoke-direct {v0, v1, p0}, LC/k;-><init>(ILjava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    iput-object v0, p0, LO/f;->o:LC/k;

    .line 62
    .line 63
    new-instance v0, Landroidx/lifecycle/m;

    .line 64
    .line 65
    invoke-direct {v0, p0}, Landroidx/lifecycle/m;-><init>(Landroidx/lifecycle/k;)V

    .line 66
    .line 67
    .line 68
    iput-object v0, p0, LO/f;->l:Landroidx/lifecycle/m;

    .line 69
    .line 70
    new-instance v0, LF0/u;

    .line 71
    .line 72
    invoke-direct {v0, p0}, LF0/u;-><init>(LU/f;)V

    .line 73
    .line 74
    .line 75
    iput-object v0, p0, LO/f;->m:LF0/u;

    .line 76
    .line 77
    iget-object v0, p0, LO/f;->n:Ljava/util/ArrayList;

    .line 78
    .line 79
    iget-object v1, p0, LO/f;->o:LC/k;

    .line 80
    .line 81
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    if-nez v2, :cond_1

    .line 86
    .line 87
    iget v2, p0, LO/f;->f:I

    .line 88
    .line 89
    if-ltz v2, :cond_0

    .line 90
    .line 91
    iget-object v0, v1, LC/k;->g:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v0, LO/f;

    .line 94
    .line 95
    iget-object v1, v0, LO/f;->m:LF0/u;

    .line 96
    .line 97
    invoke-virtual {v1}, LF0/u;->c()V

    .line 98
    .line 99
    .line 100
    invoke-static {v0}, Landroidx/lifecycle/x;->a(LU/f;)V

    .line 101
    .line 102
    .line 103
    const/4 v1, 0x0

    .line 104
    iget-object v0, v0, LO/f;->m:LF0/u;

    .line 105
    .line 106
    invoke-virtual {v0, v1}, LF0/u;->d(Landroid/os/Bundle;)V

    .line 107
    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_0
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    :cond_1
    :goto_0
    new-instance v0, LO/c;

    .line 114
    .line 115
    const/4 v1, 0x0

    .line 116
    invoke-direct {v0, p0, v1}, LO/c;-><init>(LO/f;I)V

    .line 117
    .line 118
    .line 119
    new-instance v0, LO/d;

    .line 120
    .line 121
    invoke-direct {v0, p0}, LO/d;-><init>(LO/f;)V

    .line 122
    .line 123
    .line 124
    new-instance v0, LO/e;

    .line 125
    .line 126
    invoke-direct {v0, p0}, LO/e;-><init>(LO/f;)V

    .line 127
    .line 128
    .line 129
    iput-object v0, p0, LO/f;->p:LO/e;

    .line 130
    .line 131
    const/4 v0, 0x1

    .line 132
    iput-boolean v0, p0, LO/f;->q:Z

    .line 133
    .line 134
    const/4 v0, -0x1

    .line 135
    iput v0, p0, LO/f;->r:I

    .line 136
    .line 137
    new-instance v0, LK1/c;

    .line 138
    .line 139
    const/16 v1, 0xa

    .line 140
    .line 141
    invoke-direct {v0, v1, p0}, LK1/c;-><init>(ILjava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    return-void
.end method


# virtual methods
.method public final a()LP/b;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    const-string v2, "Fragment "

    .line 6
    .line 7
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v2, " not attached to a context."

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw v0
.end method

.method public final c()LU/e;
    .locals 1

    .line 1
    iget-object v0, p0, LO/f;->m:LF0/u;

    .line 2
    .line 3
    iget-object v0, v0, LF0/u;->c:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, LU/e;

    .line 6
    .line 7
    return-object v0
.end method

.method public final d()LK1/c;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    const-string v1, "Can\'t access ViewModels from detached fragment"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public final e()Landroidx/lifecycle/m;
    .locals 1

    .line 1
    iget-object v0, p0, LO/f;->l:Landroidx/lifecycle/m;

    .line 2
    .line 3
    return-object v0
.end method

.method public final f()LO/k;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    const-string v2, "Fragment "

    .line 6
    .line 7
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v2, " not associated with a fragment manager."

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw v0
.end method

.method public onCancel(Landroid/content/DialogInterface;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onCreateContextMenu(Landroid/view/ContextMenu;Landroid/view/View;Landroid/view/ContextMenu$ContextMenuInfo;)V
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    new-instance p2, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    const-string p3, "Fragment "

    .line 6
    .line 7
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string p3, " not attached to an activity."

    .line 14
    .line 15
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public final onDismiss(Landroid/content/DialogInterface;)V
    .locals 3

    .line 1
    iget-boolean p1, p0, LO/f;->s:Z

    .line 2
    .line 3
    if-nez p1, :cond_4

    .line 4
    .line 5
    const-string p1, "FragmentManager"

    .line 6
    .line 7
    const/4 v0, 0x3

    .line 8
    invoke-static {p1, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const-string p1, "FragmentManager"

    .line 15
    .line 16
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    const-string v2, "onDismiss called for DialogFragment "

    .line 19
    .line 20
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-static {p1, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 31
    .line 32
    .line 33
    :cond_0
    iget-boolean p1, p0, LO/f;->t:Z

    .line 34
    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 p1, 0x1

    .line 39
    iput-boolean p1, p0, LO/f;->t:Z

    .line 40
    .line 41
    iput-boolean p1, p0, LO/f;->s:Z

    .line 42
    .line 43
    iget v1, p0, LO/f;->r:I

    .line 44
    .line 45
    if-ltz v1, :cond_3

    .line 46
    .line 47
    invoke-virtual {p0}, LO/f;->f()LO/k;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iget v0, p0, LO/f;->r:I

    .line 52
    .line 53
    if-ltz v0, :cond_2

    .line 54
    .line 55
    iget-object p1, p1, LO/k;->a:Ljava/util/ArrayList;

    .line 56
    .line 57
    monitor-enter p1

    .line 58
    :try_start_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    const/4 p1, -0x1

    .line 60
    iput p1, p0, LO/f;->r:I

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :catchall_0
    move-exception v0

    .line 64
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 65
    throw v0

    .line 66
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 67
    .line 68
    const-string v1, "Bad id: "

    .line 69
    .line 70
    invoke-static {v1, v0}, LA2/h;->j(Ljava/lang/String;I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    throw p1

    .line 78
    :cond_3
    invoke-virtual {p0}, LO/f;->f()LO/k;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    new-instance v2, LO/a;

    .line 83
    .line 84
    invoke-direct {v2, v1}, LO/a;-><init>(LO/k;)V

    .line 85
    .line 86
    .line 87
    new-instance v1, LO/m;

    .line 88
    .line 89
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 90
    .line 91
    .line 92
    iput v0, v1, LO/m;->a:I

    .line 93
    .line 94
    iput-object p0, v1, LO/m;->b:LO/f;

    .line 95
    .line 96
    iget-object v0, v2, LO/a;->a:Ljava/util/ArrayList;

    .line 97
    .line 98
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    const/4 v0, 0x0

    .line 102
    iput v0, v1, LO/m;->c:I

    .line 103
    .line 104
    iput v0, v1, LO/m;->d:I

    .line 105
    .line 106
    iput v0, v1, LO/m;->e:I

    .line 107
    .line 108
    iput v0, v1, LO/m;->f:I

    .line 109
    .line 110
    invoke-virtual {v2, p1}, LO/a;->a(Z)I

    .line 111
    .line 112
    .line 113
    :cond_4
    :goto_0
    return-void
.end method

.method public final onLowMemory()V
    .locals 0

    .line 1
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const/16 v1, 0x80

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v1, "{"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v1, "} ("

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget-object v1, p0, LO/f;->g:Ljava/lang/String;

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v1, ")"

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    return-object v0
.end method
