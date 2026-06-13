.class public final LF0/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LE0/c;
.implements LE0/d;


# instance fields
.field public final a:Ljava/util/LinkedList;

.field public final b:LE0/a;

.field public final c:LF0/a;

.field public final d:Lz1/g;

.field public final e:Ljava/util/HashSet;

.field public final f:Ljava/util/HashMap;

.field public final g:I

.field public h:Z

.field public final i:Ljava/util/ArrayList;

.field public j:LD0/a;

.field public final synthetic k:LF0/d;


# direct methods
.method public constructor <init>(LF0/d;LI0/c;)V
    .locals 7

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LF0/k;->k:LF0/d;

    .line 5
    .line 6
    new-instance v0, Ljava/util/LinkedList;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LF0/k;->a:Ljava/util/LinkedList;

    .line 12
    .line 13
    new-instance v0, Ljava/util/HashSet;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, LF0/k;->e:Ljava/util/HashSet;

    .line 19
    .line 20
    new-instance v0, Ljava/util/HashMap;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, LF0/k;->f:Ljava/util/HashMap;

    .line 26
    .line 27
    new-instance v0, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, LF0/k;->i:Ljava/util/ArrayList;

    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    iput-object v0, p0, LF0/k;->j:LD0/a;

    .line 36
    .line 37
    iget-object p1, p1, LF0/d;->m:LO0/e;

    .line 38
    .line 39
    invoke-virtual {p1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    new-instance p1, LC0/d;

    .line 47
    .line 48
    const/4 v0, 0x1

    .line 49
    const/4 v1, 0x0

    .line 50
    invoke-direct {p1, v0, v1}, LC0/d;-><init>(IZ)V

    .line 51
    .line 52
    .line 53
    invoke-static {}, Ljava/util/Collections;->emptySet()Ljava/util/Set;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iget-object v1, p1, LC0/d;->h:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v1, Lo/c;

    .line 60
    .line 61
    if-nez v1, :cond_0

    .line 62
    .line 63
    new-instance v1, Lo/c;

    .line 64
    .line 65
    const/4 v3, 0x0

    .line 66
    invoke-direct {v1, v3}, Lo/c;-><init>(I)V

    .line 67
    .line 68
    .line 69
    iput-object v1, p1, LC0/d;->h:Ljava/lang/Object;

    .line 70
    .line 71
    :cond_0
    iget-object v1, p1, LC0/d;->h:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v1, Lo/c;

    .line 74
    .line 75
    invoke-virtual {v1, v0}, Lo/c;->addAll(Ljava/util/Collection;)Z

    .line 76
    .line 77
    .line 78
    iget-object v0, p2, LI0/c;->a:Landroid/content/Context;

    .line 79
    .line 80
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    iput-object v1, p1, LC0/d;->i:Ljava/lang/Object;

    .line 89
    .line 90
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    iput-object v0, p1, LC0/d;->g:Ljava/lang/Object;

    .line 95
    .line 96
    new-instance v3, LC0/d;

    .line 97
    .line 98
    iget-object v0, p1, LC0/d;->h:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v0, Lo/c;

    .line 101
    .line 102
    iget-object v1, p1, LC0/d;->g:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast v1, Ljava/lang/String;

    .line 105
    .line 106
    iget-object p1, p1, LC0/d;->i:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast p1, Ljava/lang/String;

    .line 109
    .line 110
    invoke-direct {v3, v0, v1, p1}, LC0/d;-><init>(Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    iget-object p1, p2, LI0/c;->c:Lz1/g;

    .line 114
    .line 115
    iget-object p1, p1, Lz1/g;->g:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast p1, LI0/b;

    .line 118
    .line 119
    invoke-static {p1}, LG0/o;->f(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    iget-object v4, p2, LI0/c;->d:LG0/i;

    .line 123
    .line 124
    iget-object v1, p2, LI0/c;->a:Landroid/content/Context;

    .line 125
    .line 126
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 127
    .line 128
    .line 129
    new-instance p1, LI0/d;

    .line 130
    .line 131
    move-object v0, p1

    .line 132
    move-object v5, p0

    .line 133
    move-object v6, p0

    .line 134
    invoke-direct/range {v0 .. v6}, LI0/d;-><init>(Landroid/content/Context;Landroid/os/Looper;LC0/d;LG0/i;LF0/k;LF0/k;)V

    .line 135
    .line 136
    .line 137
    iget-object v0, p2, LI0/c;->b:Ljava/lang/String;

    .line 138
    .line 139
    if-eqz v0, :cond_1

    .line 140
    .line 141
    move-object v1, p1

    .line 142
    check-cast v1, Lcom/google/android/gms/common/internal/a;

    .line 143
    .line 144
    iput-object v0, v1, Lcom/google/android/gms/common/internal/a;->r:Ljava/lang/String;

    .line 145
    .line 146
    :cond_1
    iput-object p1, p0, LF0/k;->b:LE0/a;

    .line 147
    .line 148
    iget-object p1, p2, LI0/c;->e:LF0/a;

    .line 149
    .line 150
    iput-object p1, p0, LF0/k;->c:LF0/a;

    .line 151
    .line 152
    new-instance p1, Lz1/g;

    .line 153
    .line 154
    const/4 v0, 0x7

    .line 155
    invoke-direct {p1, v0}, Lz1/g;-><init>(I)V

    .line 156
    .line 157
    .line 158
    iput-object p1, p0, LF0/k;->d:Lz1/g;

    .line 159
    .line 160
    iget p1, p2, LI0/c;->f:I

    .line 161
    .line 162
    iput p1, p0, LF0/k;->g:I

    .line 163
    .line 164
    return-void
.end method


# virtual methods
.method public final a(I)V
    .locals 3

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LF0/k;->k:LF0/d;

    .line 6
    .line 7
    iget-object v2, v1, LF0/d;->m:LO0/e;

    .line 8
    .line 9
    invoke-virtual {v2}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    if-ne v0, v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, p1}, LF0/k;->i(I)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object v0, v1, LF0/d;->m:LO0/e;

    .line 20
    .line 21
    new-instance v1, LF0/j;

    .line 22
    .line 23
    invoke-direct {v1, p0, p1}, LF0/j;-><init>(LF0/k;I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final b()V
    .locals 3

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LF0/k;->k:LF0/d;

    .line 6
    .line 7
    iget-object v2, v1, LF0/d;->m:LO0/e;

    .line 8
    .line 9
    invoke-virtual {v2}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    if-ne v0, v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, LF0/k;->h()V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object v0, v1, LF0/d;->m:LO0/e;

    .line 20
    .line 21
    new-instance v1, LC0/c;

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    invoke-direct {v1, v2, p0}, LC0/c;-><init>(ILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final c(LD0/a;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, LF0/k;->o(LD0/a;Ljava/lang/RuntimeException;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final d(LD0/a;)V
    .locals 3

    .line 1
    iget-object v0, p0, LF0/k;->e:Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_2

    .line 12
    .line 13
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    sget-object v0, LD0/a;->e:LD0/a;

    .line 20
    .line 21
    invoke-static {p1, v0}, LG0/o;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    iget-object p1, p0, LF0/k;->b:LE0/a;

    .line 28
    .line 29
    invoke-interface {p1}, LE0/a;->d()V

    .line 30
    .line 31
    .line 32
    :cond_0
    const/4 p1, 0x0

    .line 33
    throw p1

    .line 34
    :cond_1
    new-instance p1, Ljava/lang/ClassCastException;

    .line 35
    .line 36
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 37
    .line 38
    .line 39
    throw p1

    .line 40
    :cond_2
    invoke-virtual {v0}, Ljava/util/HashSet;->clear()V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final e(Lcom/google/android/gms/common/api/Status;)V
    .locals 2

    .line 1
    iget-object v0, p0, LF0/k;->k:LF0/d;

    .line 2
    .line 3
    iget-object v0, v0, LF0/d;->m:LO0/e;

    .line 4
    .line 5
    invoke-static {v0}, LG0/o;->b(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p0, p1, v0, v1}, LF0/k;->f(Lcom/google/android/gms/common/api/Status;Ljava/lang/RuntimeException;Z)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final f(Lcom/google/android/gms/common/api/Status;Ljava/lang/RuntimeException;Z)V
    .locals 4

    .line 1
    iget-object v0, p0, LF0/k;->k:LF0/d;

    .line 2
    .line 3
    iget-object v0, v0, LF0/d;->m:LO0/e;

    .line 4
    .line 5
    invoke-static {v0}, LG0/o;->b(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    move v2, v1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v2, v0

    .line 15
    :goto_0
    if-eqz p2, :cond_1

    .line 16
    .line 17
    move v0, v1

    .line 18
    :cond_1
    if-eq v2, v0, :cond_6

    .line 19
    .line 20
    iget-object v0, p0, LF0/k;->a:Ljava/util/LinkedList;

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_5

    .line 31
    .line 32
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, LF0/p;

    .line 37
    .line 38
    if-eqz p3, :cond_3

    .line 39
    .line 40
    iget v2, v1, LF0/p;->a:I

    .line 41
    .line 42
    const/4 v3, 0x2

    .line 43
    if-ne v2, v3, :cond_2

    .line 44
    .line 45
    :cond_3
    if-eqz p1, :cond_4

    .line 46
    .line 47
    invoke-virtual {v1, p1}, LF0/p;->c(Lcom/google/android/gms/common/api/Status;)V

    .line 48
    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_4
    invoke-virtual {v1, p2}, LF0/p;->d(Ljava/lang/RuntimeException;)V

    .line 52
    .line 53
    .line 54
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_5
    return-void

    .line 59
    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 60
    .line 61
    const-string p2, "Status XOR exception should be null"

    .line 62
    .line 63
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw p1
.end method

.method public final g()V
    .locals 6

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, LF0/k;->a:Ljava/util/LinkedList;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/4 v3, 0x0

    .line 13
    :goto_0
    if-ge v3, v2, :cond_2

    .line 14
    .line 15
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    check-cast v4, LF0/p;

    .line 20
    .line 21
    iget-object v5, p0, LF0/k;->b:LE0/a;

    .line 22
    .line 23
    invoke-interface {v5}, LE0/a;->c()Z

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    if-nez v5, :cond_0

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_0
    invoke-virtual {p0, v4}, LF0/k;->k(LF0/p;)Z

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    if-eqz v5, :cond_1

    .line 35
    .line 36
    invoke-virtual {v1, v4}, Ljava/util/LinkedList;->remove(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    :goto_1
    return-void
.end method

.method public final h()V
    .locals 4

    .line 1
    iget-object v0, p0, LF0/k;->k:LF0/d;

    .line 2
    .line 3
    iget-object v1, v0, LF0/d;->m:LO0/e;

    .line 4
    .line 5
    invoke-static {v1}, LG0/o;->b(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    iput-object v1, p0, LF0/k;->j:LD0/a;

    .line 10
    .line 11
    sget-object v1, LD0/a;->e:LD0/a;

    .line 12
    .line 13
    invoke-virtual {p0, v1}, LF0/k;->d(LD0/a;)V

    .line 14
    .line 15
    .line 16
    iget-boolean v1, p0, LF0/k;->h:Z

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    iget-object v1, v0, LF0/d;->m:LO0/e;

    .line 21
    .line 22
    const/16 v2, 0xb

    .line 23
    .line 24
    iget-object v3, p0, LF0/k;->c:LF0/a;

    .line 25
    .line 26
    invoke-virtual {v1, v2, v3}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, v0, LF0/d;->m:LO0/e;

    .line 30
    .line 31
    const/16 v1, 0x9

    .line 32
    .line 33
    invoke-virtual {v0, v1, v3}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    iput-boolean v0, p0, LF0/k;->h:Z

    .line 38
    .line 39
    :cond_0
    iget-object v0, p0, LF0/k;->f:Ljava/util/HashMap;

    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-nez v1, :cond_1

    .line 54
    .line 55
    invoke-virtual {p0}, LF0/k;->g()V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, LF0/k;->j()V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    new-instance v0, Ljava/lang/ClassCastException;

    .line 70
    .line 71
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 72
    .line 73
    .line 74
    throw v0
.end method

.method public final i(I)V
    .locals 7

    .line 1
    iget-object v0, p0, LF0/k;->k:LF0/d;

    .line 2
    .line 3
    iget-object v1, v0, LF0/d;->m:LO0/e;

    .line 4
    .line 5
    invoke-static {v1}, LG0/o;->b(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    iput-object v1, p0, LF0/k;->j:LD0/a;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    iput-boolean v2, p0, LF0/k;->h:Z

    .line 13
    .line 14
    iget-object v3, p0, LF0/k;->b:LE0/a;

    .line 15
    .line 16
    invoke-interface {v3}, LE0/a;->f()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    iget-object v4, p0, LF0/k;->d:Lz1/g;

    .line 21
    .line 22
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    new-instance v5, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    const-string v6, "The connection to Google Play services was lost"

    .line 28
    .line 29
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    if-ne p1, v2, :cond_0

    .line 33
    .line 34
    const-string p1, " due to service disconnection."

    .line 35
    .line 36
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 v6, 0x3

    .line 41
    if-ne p1, v6, :cond_1

    .line 42
    .line 43
    const-string p1, " due to dead object exception."

    .line 44
    .line 45
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    :cond_1
    :goto_0
    if-eqz v3, :cond_2

    .line 49
    .line 50
    const-string p1, " Last reason for disconnect: "

    .line 51
    .line 52
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    :cond_2
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    new-instance v3, Lcom/google/android/gms/common/api/Status;

    .line 63
    .line 64
    const/16 v5, 0x14

    .line 65
    .line 66
    invoke-direct {v3, v5, p1, v1, v1}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;LD0/a;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v4, v2, v3}, Lz1/g;->F(ZLcom/google/android/gms/common/api/Status;)V

    .line 70
    .line 71
    .line 72
    iget-object p1, v0, LF0/d;->m:LO0/e;

    .line 73
    .line 74
    const/16 v1, 0x9

    .line 75
    .line 76
    iget-object v2, p0, LF0/k;->c:LF0/a;

    .line 77
    .line 78
    invoke-static {p1, v1, v2}, Landroid/os/Message;->obtain(Landroid/os/Handler;ILjava/lang/Object;)Landroid/os/Message;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    const-wide/16 v3, 0x1388

    .line 83
    .line 84
    invoke-virtual {p1, v1, v3, v4}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 85
    .line 86
    .line 87
    iget-object p1, v0, LF0/d;->m:LO0/e;

    .line 88
    .line 89
    const/16 v1, 0xb

    .line 90
    .line 91
    invoke-static {p1, v1, v2}, Landroid/os/Message;->obtain(Landroid/os/Handler;ILjava/lang/Object;)Landroid/os/Message;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    const-wide/32 v2, 0x1d4c0

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1, v1, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 99
    .line 100
    .line 101
    iget-object p1, v0, LF0/d;->g:Lz1/g;

    .line 102
    .line 103
    iget-object p1, p1, Lz1/g;->g:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast p1, Landroid/util/SparseIntArray;

    .line 106
    .line 107
    invoke-virtual {p1}, Landroid/util/SparseIntArray;->clear()V

    .line 108
    .line 109
    .line 110
    iget-object p1, p0, LF0/k;->f:Ljava/util/HashMap;

    .line 111
    .line 112
    invoke-virtual {p1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    if-nez v0, :cond_3

    .line 125
    .line 126
    return-void

    .line 127
    :cond_3
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 132
    .line 133
    .line 134
    new-instance p1, Ljava/lang/ClassCastException;

    .line 135
    .line 136
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 137
    .line 138
    .line 139
    throw p1
.end method

.method public final j()V
    .locals 5

    .line 1
    iget-object v0, p0, LF0/k;->k:LF0/d;

    .line 2
    .line 3
    iget-object v1, v0, LF0/d;->m:LO0/e;

    .line 4
    .line 5
    const/16 v2, 0xc

    .line 6
    .line 7
    iget-object v3, p0, LF0/k;->c:LF0/a;

    .line 8
    .line 9
    invoke-virtual {v1, v2, v3}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object v1, v0, LF0/d;->m:LO0/e;

    .line 13
    .line 14
    invoke-virtual {v1, v2, v3}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    iget-wide v3, v0, LF0/d;->a:J

    .line 19
    .line 20
    invoke-virtual {v1, v2, v3, v4}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final k(LF0/p;)Z
    .locals 13

    .line 1
    const-string v0, "DeadObjectException thrown while running ApiCallRunner."

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    iget-object v2, p0, LF0/k;->b:LE0/a;

    .line 7
    .line 8
    invoke-interface {v2}, LE0/a;->l()Z

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    iget-object v4, p0, LF0/k;->d:Lz1/g;

    .line 13
    .line 14
    invoke-virtual {p1, v4, v3}, LF0/p;->f(Lz1/g;Z)V

    .line 15
    .line 16
    .line 17
    :try_start_0
    invoke-virtual {p1, p0}, LF0/p;->e(LF0/k;)V
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catch_0
    invoke-virtual {p0, v1}, LF0/k;->a(I)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v2, v0}, LE0/a;->k(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    return v1

    .line 28
    :cond_0
    invoke-virtual {p1, p0}, LF0/p;->b(LF0/k;)[LD0/c;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    const/4 v3, 0x0

    .line 33
    const/4 v4, 0x0

    .line 34
    if-eqz v2, :cond_6

    .line 35
    .line 36
    array-length v5, v2

    .line 37
    if-nez v5, :cond_1

    .line 38
    .line 39
    goto :goto_4

    .line 40
    :cond_1
    iget-object v5, p0, LF0/k;->b:LE0/a;

    .line 41
    .line 42
    invoke-interface {v5}, LE0/a;->b()[LD0/c;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    if-nez v5, :cond_2

    .line 47
    .line 48
    new-array v5, v3, [LD0/c;

    .line 49
    .line 50
    :cond_2
    new-instance v6, Lo/b;

    .line 51
    .line 52
    array-length v7, v5

    .line 53
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 54
    .line 55
    .line 56
    if-nez v7, :cond_3

    .line 57
    .line 58
    sget-object v7, Lo/d;->a:[I

    .line 59
    .line 60
    iput-object v7, v6, Lo/k;->f:[I

    .line 61
    .line 62
    sget-object v7, Lo/d;->b:[Ljava/lang/Object;

    .line 63
    .line 64
    iput-object v7, v6, Lo/k;->g:[Ljava/lang/Object;

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_3
    invoke-virtual {v6, v7}, Lo/k;->a(I)V

    .line 68
    .line 69
    .line 70
    :goto_1
    const/4 v7, 0x0

    .line 71
    iput v7, v6, Lo/k;->h:I

    .line 72
    .line 73
    move v7, v3

    .line 74
    :goto_2
    array-length v8, v5

    .line 75
    if-ge v7, v8, :cond_4

    .line 76
    .line 77
    aget-object v8, v5, v7

    .line 78
    .line 79
    iget-object v9, v8, LD0/c;->a:Ljava/lang/String;

    .line 80
    .line 81
    invoke-virtual {v8}, LD0/c;->a()J

    .line 82
    .line 83
    .line 84
    move-result-wide v10

    .line 85
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 86
    .line 87
    .line 88
    move-result-object v8

    .line 89
    invoke-virtual {v6, v9, v8}, Lo/k;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    add-int/lit8 v7, v7, 0x1

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_4
    array-length v5, v2

    .line 96
    move v7, v3

    .line 97
    :goto_3
    if-ge v7, v5, :cond_6

    .line 98
    .line 99
    aget-object v8, v2, v7

    .line 100
    .line 101
    iget-object v9, v8, LD0/c;->a:Ljava/lang/String;

    .line 102
    .line 103
    invoke-virtual {v6, v9, v4}, Lo/k;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v9

    .line 107
    check-cast v9, Ljava/lang/Long;

    .line 108
    .line 109
    if-eqz v9, :cond_7

    .line 110
    .line 111
    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    .line 112
    .line 113
    .line 114
    move-result-wide v9

    .line 115
    invoke-virtual {v8}, LD0/c;->a()J

    .line 116
    .line 117
    .line 118
    move-result-wide v11

    .line 119
    cmp-long v9, v9, v11

    .line 120
    .line 121
    if-gez v9, :cond_5

    .line 122
    .line 123
    goto :goto_5

    .line 124
    :cond_5
    add-int/lit8 v7, v7, 0x1

    .line 125
    .line 126
    goto :goto_3

    .line 127
    :cond_6
    :goto_4
    move-object v8, v4

    .line 128
    :cond_7
    :goto_5
    if-nez v8, :cond_8

    .line 129
    .line 130
    iget-object v2, p0, LF0/k;->b:LE0/a;

    .line 131
    .line 132
    invoke-interface {v2}, LE0/a;->l()Z

    .line 133
    .line 134
    .line 135
    move-result v3

    .line 136
    iget-object v4, p0, LF0/k;->d:Lz1/g;

    .line 137
    .line 138
    invoke-virtual {p1, v4, v3}, LF0/p;->f(Lz1/g;Z)V

    .line 139
    .line 140
    .line 141
    :try_start_1
    invoke-virtual {p1, p0}, LF0/p;->e(LF0/k;)V
    :try_end_1
    .catch Landroid/os/DeadObjectException; {:try_start_1 .. :try_end_1} :catch_1

    .line 142
    .line 143
    .line 144
    goto :goto_6

    .line 145
    :catch_1
    invoke-virtual {p0, v1}, LF0/k;->a(I)V

    .line 146
    .line 147
    .line 148
    invoke-interface {v2, v0}, LE0/a;->k(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    :goto_6
    return v1

    .line 152
    :cond_8
    iget-object v0, p0, LF0/k;->b:LE0/a;

    .line 153
    .line 154
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    iget-object v2, v8, LD0/c;->a:Ljava/lang/String;

    .line 163
    .line 164
    invoke-virtual {v8}, LD0/c;->a()J

    .line 165
    .line 166
    .line 167
    move-result-wide v5

    .line 168
    new-instance v7, Ljava/lang/StringBuilder;

    .line 169
    .line 170
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    const-string v0, " could not execute call because it requires feature ("

    .line 177
    .line 178
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    const-string v0, ", "

    .line 185
    .line 186
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v7, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    const-string v0, ")."

    .line 193
    .line 194
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    const-string v2, "GoogleApiManager"

    .line 202
    .line 203
    invoke-static {v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 204
    .line 205
    .line 206
    iget-object v0, p0, LF0/k;->k:LF0/d;

    .line 207
    .line 208
    iget-boolean v0, v0, LF0/d;->n:Z

    .line 209
    .line 210
    if-eqz v0, :cond_b

    .line 211
    .line 212
    invoke-virtual {p1, p0}, LF0/p;->a(LF0/k;)Z

    .line 213
    .line 214
    .line 215
    move-result v0

    .line 216
    if-eqz v0, :cond_b

    .line 217
    .line 218
    iget-object p1, p0, LF0/k;->c:LF0/a;

    .line 219
    .line 220
    new-instance v0, LF0/l;

    .line 221
    .line 222
    invoke-direct {v0, p1, v8}, LF0/l;-><init>(LF0/a;LD0/c;)V

    .line 223
    .line 224
    .line 225
    iget-object p1, p0, LF0/k;->i:Ljava/util/ArrayList;

    .line 226
    .line 227
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 228
    .line 229
    .line 230
    move-result p1

    .line 231
    const-wide/16 v1, 0x1388

    .line 232
    .line 233
    const/16 v5, 0xf

    .line 234
    .line 235
    if-ltz p1, :cond_9

    .line 236
    .line 237
    iget-object v0, p0, LF0/k;->i:Ljava/util/ArrayList;

    .line 238
    .line 239
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object p1

    .line 243
    check-cast p1, LF0/l;

    .line 244
    .line 245
    iget-object v0, p0, LF0/k;->k:LF0/d;

    .line 246
    .line 247
    iget-object v0, v0, LF0/d;->m:LO0/e;

    .line 248
    .line 249
    invoke-virtual {v0, v5, p1}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 250
    .line 251
    .line 252
    iget-object v0, p0, LF0/k;->k:LF0/d;

    .line 253
    .line 254
    iget-object v0, v0, LF0/d;->m:LO0/e;

    .line 255
    .line 256
    invoke-static {v0, v5, p1}, Landroid/os/Message;->obtain(Landroid/os/Handler;ILjava/lang/Object;)Landroid/os/Message;

    .line 257
    .line 258
    .line 259
    move-result-object p1

    .line 260
    invoke-virtual {v0, p1, v1, v2}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 261
    .line 262
    .line 263
    goto :goto_7

    .line 264
    :cond_9
    iget-object p1, p0, LF0/k;->i:Ljava/util/ArrayList;

    .line 265
    .line 266
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 267
    .line 268
    .line 269
    iget-object p1, p0, LF0/k;->k:LF0/d;

    .line 270
    .line 271
    iget-object p1, p1, LF0/d;->m:LO0/e;

    .line 272
    .line 273
    invoke-static {p1, v5, v0}, Landroid/os/Message;->obtain(Landroid/os/Handler;ILjava/lang/Object;)Landroid/os/Message;

    .line 274
    .line 275
    .line 276
    move-result-object v5

    .line 277
    invoke-virtual {p1, v5, v1, v2}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 278
    .line 279
    .line 280
    iget-object p1, p0, LF0/k;->k:LF0/d;

    .line 281
    .line 282
    iget-object p1, p1, LF0/d;->m:LO0/e;

    .line 283
    .line 284
    const/16 v1, 0x10

    .line 285
    .line 286
    invoke-static {p1, v1, v0}, Landroid/os/Message;->obtain(Landroid/os/Handler;ILjava/lang/Object;)Landroid/os/Message;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    const-wide/32 v1, 0x1d4c0

    .line 291
    .line 292
    .line 293
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 294
    .line 295
    .line 296
    new-instance p1, LD0/a;

    .line 297
    .line 298
    const/4 v0, 0x2

    .line 299
    invoke-direct {p1, v0, v4}, LD0/a;-><init>(ILandroid/app/PendingIntent;)V

    .line 300
    .line 301
    .line 302
    invoke-virtual {p0, p1}, LF0/k;->l(LD0/a;)Z

    .line 303
    .line 304
    .line 305
    move-result v0

    .line 306
    if-nez v0, :cond_a

    .line 307
    .line 308
    iget-object v0, p0, LF0/k;->k:LF0/d;

    .line 309
    .line 310
    iget v1, p0, LF0/k;->g:I

    .line 311
    .line 312
    invoke-virtual {v0, p1, v1}, LF0/d;->a(LD0/a;I)Z

    .line 313
    .line 314
    .line 315
    :cond_a
    :goto_7
    return v3

    .line 316
    :cond_b
    new-instance v0, LE0/g;

    .line 317
    .line 318
    invoke-direct {v0, v8}, LE0/g;-><init>(LD0/c;)V

    .line 319
    .line 320
    .line 321
    invoke-virtual {p1, v0}, LF0/p;->d(Ljava/lang/RuntimeException;)V

    .line 322
    .line 323
    .line 324
    return v1
.end method

.method public final l(LD0/a;)Z
    .locals 1

    .line 1
    sget-object p1, LF0/d;->q:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter p1

    .line 4
    :try_start_0
    iget-object v0, p0, LF0/k;->k:LF0/d;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    monitor-exit p1

    .line 10
    const/4 p1, 0x0

    .line 11
    return p1

    .line 12
    :catchall_0
    move-exception v0

    .line 13
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    throw v0
.end method

.method public final m()V
    .locals 11

    .line 1
    iget-object v0, p0, LF0/k;->k:LF0/d;

    .line 2
    .line 3
    iget-object v1, v0, LF0/d;->m:LO0/e;

    .line 4
    .line 5
    invoke-static {v1}, LG0/o;->b(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, LF0/k;->b:LE0/a;

    .line 9
    .line 10
    invoke-interface {v1}, LE0/a;->c()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-nez v2, :cond_7

    .line 15
    .line 16
    invoke-interface {v1}, LE0/a;->a()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    goto/16 :goto_4

    .line 23
    .line 24
    :cond_0
    const/16 v2, 0xa

    .line 25
    .line 26
    :try_start_0
    iget-object v3, v0, LF0/d;->g:Lz1/g;

    .line 27
    .line 28
    iget-object v4, v0, LF0/d;->e:Landroid/content/Context;

    .line 29
    .line 30
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    invoke-static {v4}, LG0/o;->f(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    invoke-interface {v1}, LE0/a;->n()I

    .line 37
    .line 38
    .line 39
    move-result v5
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    iget-object v6, v3, Lz1/g;->g:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v6, Landroid/util/SparseIntArray;

    .line 43
    .line 44
    const/4 v7, -0x1

    .line 45
    :try_start_1
    invoke-virtual {v6, v5, v7}, Landroid/util/SparseIntArray;->get(II)I

    .line 46
    .line 47
    .line 48
    move-result v8

    .line 49
    if-eq v8, v7, :cond_1

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_1
    const/4 v8, 0x0

    .line 53
    move v9, v8

    .line 54
    :goto_0
    invoke-virtual {v6}, Landroid/util/SparseIntArray;->size()I

    .line 55
    .line 56
    .line 57
    move-result v10

    .line 58
    if-ge v9, v10, :cond_3

    .line 59
    .line 60
    invoke-virtual {v6, v9}, Landroid/util/SparseIntArray;->keyAt(I)I

    .line 61
    .line 62
    .line 63
    move-result v10

    .line 64
    if-le v10, v5, :cond_2

    .line 65
    .line 66
    invoke-virtual {v6, v10}, Landroid/util/SparseIntArray;->get(I)I

    .line 67
    .line 68
    .line 69
    move-result v10

    .line 70
    if-nez v10, :cond_2

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_2
    add-int/lit8 v9, v9, 0x1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_3
    move v8, v7

    .line 77
    :goto_1
    if-ne v8, v7, :cond_4

    .line 78
    .line 79
    iget-object v3, v3, Lz1/g;->h:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v3, LD0/d;

    .line 82
    .line 83
    invoke-virtual {v3, v4, v5}, LD0/e;->b(Landroid/content/Context;I)I

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    move v8, v3

    .line 88
    :cond_4
    invoke-virtual {v6, v5, v8}, Landroid/util/SparseIntArray;->put(II)V

    .line 89
    .line 90
    .line 91
    :goto_2
    if-eqz v8, :cond_5

    .line 92
    .line 93
    new-instance v0, LD0/a;

    .line 94
    .line 95
    const/4 v3, 0x0

    .line 96
    invoke-direct {v0, v8, v3}, LD0/a;-><init>(ILandroid/app/PendingIntent;)V

    .line 97
    .line 98
    .line 99
    const-string v4, "GoogleApiManager"

    .line 100
    .line 101
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    invoke-virtual {v0}, LD0/a;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    new-instance v6, Ljava/lang/StringBuilder;

    .line 114
    .line 115
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 116
    .line 117
    .line 118
    const-string v7, "The service for "

    .line 119
    .line 120
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    const-string v1, " is not available: "

    .line 127
    .line 128
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    invoke-static {v4, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 139
    .line 140
    .line 141
    invoke-virtual {p0, v0, v3}, LF0/k;->o(LD0/a;Ljava/lang/RuntimeException;)V
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_0

    .line 142
    .line 143
    .line 144
    return-void

    .line 145
    :catch_0
    move-exception v0

    .line 146
    goto :goto_3

    .line 147
    :cond_5
    new-instance v3, LF0/m;

    .line 148
    .line 149
    iget-object v4, p0, LF0/k;->c:LF0/a;

    .line 150
    .line 151
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 152
    .line 153
    .line 154
    iput-object v0, v3, LF0/m;->f:Ljava/lang/Object;

    .line 155
    .line 156
    const/4 v0, 0x0

    .line 157
    iput-object v0, v3, LF0/m;->d:Ljava/lang/Object;

    .line 158
    .line 159
    iput-object v0, v3, LF0/m;->e:Ljava/lang/Object;

    .line 160
    .line 161
    const/4 v0, 0x0

    .line 162
    iput-boolean v0, v3, LF0/m;->a:Z

    .line 163
    .line 164
    iput-object v1, v3, LF0/m;->b:Ljava/lang/Object;

    .line 165
    .line 166
    iput-object v4, v3, LF0/m;->c:Ljava/lang/Object;

    .line 167
    .line 168
    invoke-interface {v1}, LE0/a;->l()Z

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    if-nez v0, :cond_6

    .line 173
    .line 174
    :try_start_2
    invoke-interface {v1, v3}, LE0/a;->i(LF0/m;)V
    :try_end_2
    .catch Ljava/lang/SecurityException; {:try_start_2 .. :try_end_2} :catch_1

    .line 175
    .line 176
    .line 177
    return-void

    .line 178
    :catch_1
    move-exception v0

    .line 179
    new-instance v1, LD0/a;

    .line 180
    .line 181
    invoke-direct {v1, v2}, LD0/a;-><init>(I)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {p0, v1, v0}, LF0/k;->o(LD0/a;Ljava/lang/RuntimeException;)V

    .line 185
    .line 186
    .line 187
    return-void

    .line 188
    :cond_6
    const/4 v0, 0x0

    .line 189
    invoke-static {v0}, LG0/o;->f(Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    const/4 v0, 0x0

    .line 193
    throw v0

    .line 194
    :goto_3
    new-instance v1, LD0/a;

    .line 195
    .line 196
    invoke-direct {v1, v2}, LD0/a;-><init>(I)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {p0, v1, v0}, LF0/k;->o(LD0/a;Ljava/lang/RuntimeException;)V

    .line 200
    .line 201
    .line 202
    :cond_7
    :goto_4
    return-void
.end method

.method public final n(LF0/p;)V
    .locals 2

    .line 1
    iget-object v0, p0, LF0/k;->k:LF0/d;

    .line 2
    .line 3
    iget-object v0, v0, LF0/d;->m:LO0/e;

    .line 4
    .line 5
    invoke-static {v0}, LG0/o;->b(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LF0/k;->b:LE0/a;

    .line 9
    .line 10
    invoke-interface {v0}, LE0/a;->c()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iget-object v1, p0, LF0/k;->a:Ljava/util/LinkedList;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0, p1}, LF0/k;->k(LF0/p;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {p0}, LF0/k;->j()V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    invoke-virtual {v1, p1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    invoke-virtual {v1, p1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, LF0/k;->j:LD0/a;

    .line 36
    .line 37
    if-eqz p1, :cond_2

    .line 38
    .line 39
    iget v0, p1, LD0/a;->b:I

    .line 40
    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    iget-object v0, p1, LD0/a;->c:Landroid/app/PendingIntent;

    .line 44
    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    const/4 v0, 0x0

    .line 48
    invoke-virtual {p0, p1, v0}, LF0/k;->o(LD0/a;Ljava/lang/RuntimeException;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_2
    invoke-virtual {p0}, LF0/k;->m()V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public final o(LD0/a;Ljava/lang/RuntimeException;)V
    .locals 6

    .line 1
    iget-object v0, p0, LF0/k;->k:LF0/d;

    .line 2
    .line 3
    iget-object v0, v0, LF0/d;->m:LO0/e;

    .line 4
    .line 5
    invoke-static {v0}, LG0/o;->b(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LF0/k;->k:LF0/d;

    .line 9
    .line 10
    iget-object v0, v0, LF0/d;->m:LO0/e;

    .line 11
    .line 12
    invoke-static {v0}, LG0/o;->b(Landroid/os/Handler;)V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    iput-object v0, p0, LF0/k;->j:LD0/a;

    .line 17
    .line 18
    iget-object v1, p0, LF0/k;->k:LF0/d;

    .line 19
    .line 20
    iget-object v1, v1, LF0/d;->g:Lz1/g;

    .line 21
    .line 22
    iget-object v1, v1, Lz1/g;->g:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v1, Landroid/util/SparseIntArray;

    .line 25
    .line 26
    invoke-virtual {v1}, Landroid/util/SparseIntArray;->clear()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, p1}, LF0/k;->d(LD0/a;)V

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, LF0/k;->b:LE0/a;

    .line 33
    .line 34
    instance-of v1, v1, LI0/d;

    .line 35
    .line 36
    const/4 v2, 0x1

    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    iget v1, p1, LD0/a;->b:I

    .line 40
    .line 41
    const/16 v3, 0x18

    .line 42
    .line 43
    if-eq v1, v3, :cond_0

    .line 44
    .line 45
    iget-object v1, p0, LF0/k;->k:LF0/d;

    .line 46
    .line 47
    iput-boolean v2, v1, LF0/d;->b:Z

    .line 48
    .line 49
    iget-object v1, v1, LF0/d;->m:LO0/e;

    .line 50
    .line 51
    const/16 v3, 0x13

    .line 52
    .line 53
    invoke-virtual {v1, v3}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    const-wide/32 v4, 0x493e0

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1, v3, v4, v5}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 61
    .line 62
    .line 63
    :cond_0
    iget v1, p1, LD0/a;->b:I

    .line 64
    .line 65
    const/4 v3, 0x4

    .line 66
    if-ne v1, v3, :cond_1

    .line 67
    .line 68
    sget-object p1, LF0/d;->p:Lcom/google/android/gms/common/api/Status;

    .line 69
    .line 70
    invoke-virtual {p0, p1}, LF0/k;->e(Lcom/google/android/gms/common/api/Status;)V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :cond_1
    iget-object v1, p0, LF0/k;->a:Ljava/util/LinkedList;

    .line 75
    .line 76
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    if-eqz v1, :cond_2

    .line 81
    .line 82
    iput-object p1, p0, LF0/k;->j:LD0/a;

    .line 83
    .line 84
    return-void

    .line 85
    :cond_2
    if-eqz p2, :cond_3

    .line 86
    .line 87
    iget-object p1, p0, LF0/k;->k:LF0/d;

    .line 88
    .line 89
    iget-object p1, p1, LF0/d;->m:LO0/e;

    .line 90
    .line 91
    invoke-static {p1}, LG0/o;->b(Landroid/os/Handler;)V

    .line 92
    .line 93
    .line 94
    const/4 p1, 0x0

    .line 95
    invoke-virtual {p0, v0, p2, p1}, LF0/k;->f(Lcom/google/android/gms/common/api/Status;Ljava/lang/RuntimeException;Z)V

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :cond_3
    iget-object p2, p0, LF0/k;->k:LF0/d;

    .line 100
    .line 101
    iget-boolean p2, p2, LF0/d;->n:Z

    .line 102
    .line 103
    if-eqz p2, :cond_8

    .line 104
    .line 105
    iget-object p2, p0, LF0/k;->c:LF0/a;

    .line 106
    .line 107
    invoke-static {p2, p1}, LF0/d;->b(LF0/a;LD0/a;)Lcom/google/android/gms/common/api/Status;

    .line 108
    .line 109
    .line 110
    move-result-object p2

    .line 111
    invoke-virtual {p0, p2, v0, v2}, LF0/k;->f(Lcom/google/android/gms/common/api/Status;Ljava/lang/RuntimeException;Z)V

    .line 112
    .line 113
    .line 114
    iget-object p2, p0, LF0/k;->a:Ljava/util/LinkedList;

    .line 115
    .line 116
    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    .line 117
    .line 118
    .line 119
    move-result p2

    .line 120
    if-eqz p2, :cond_4

    .line 121
    .line 122
    goto :goto_0

    .line 123
    :cond_4
    invoke-virtual {p0, p1}, LF0/k;->l(LD0/a;)Z

    .line 124
    .line 125
    .line 126
    move-result p2

    .line 127
    if-nez p2, :cond_7

    .line 128
    .line 129
    iget-object p2, p0, LF0/k;->k:LF0/d;

    .line 130
    .line 131
    iget v0, p0, LF0/k;->g:I

    .line 132
    .line 133
    invoke-virtual {p2, p1, v0}, LF0/d;->a(LD0/a;I)Z

    .line 134
    .line 135
    .line 136
    move-result p2

    .line 137
    if-nez p2, :cond_7

    .line 138
    .line 139
    iget p2, p1, LD0/a;->b:I

    .line 140
    .line 141
    const/16 v0, 0x12

    .line 142
    .line 143
    if-ne p2, v0, :cond_5

    .line 144
    .line 145
    iput-boolean v2, p0, LF0/k;->h:Z

    .line 146
    .line 147
    :cond_5
    iget-boolean p2, p0, LF0/k;->h:Z

    .line 148
    .line 149
    if-eqz p2, :cond_6

    .line 150
    .line 151
    iget-object p1, p0, LF0/k;->k:LF0/d;

    .line 152
    .line 153
    iget-object p2, p0, LF0/k;->c:LF0/a;

    .line 154
    .line 155
    iget-object p1, p1, LF0/d;->m:LO0/e;

    .line 156
    .line 157
    const/16 v0, 0x9

    .line 158
    .line 159
    invoke-static {p1, v0, p2}, Landroid/os/Message;->obtain(Landroid/os/Handler;ILjava/lang/Object;)Landroid/os/Message;

    .line 160
    .line 161
    .line 162
    move-result-object p2

    .line 163
    const-wide/16 v0, 0x1388

    .line 164
    .line 165
    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 166
    .line 167
    .line 168
    return-void

    .line 169
    :cond_6
    iget-object p2, p0, LF0/k;->c:LF0/a;

    .line 170
    .line 171
    invoke-static {p2, p1}, LF0/d;->b(LF0/a;LD0/a;)Lcom/google/android/gms/common/api/Status;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    invoke-virtual {p0, p1}, LF0/k;->e(Lcom/google/android/gms/common/api/Status;)V

    .line 176
    .line 177
    .line 178
    :cond_7
    :goto_0
    return-void

    .line 179
    :cond_8
    iget-object p2, p0, LF0/k;->c:LF0/a;

    .line 180
    .line 181
    invoke-static {p2, p1}, LF0/d;->b(LF0/a;LD0/a;)Lcom/google/android/gms/common/api/Status;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    invoke-virtual {p0, p1}, LF0/k;->e(Lcom/google/android/gms/common/api/Status;)V

    .line 186
    .line 187
    .line 188
    return-void
.end method

.method public final p()V
    .locals 5

    .line 1
    iget-object v0, p0, LF0/k;->k:LF0/d;

    .line 2
    .line 3
    iget-object v0, v0, LF0/d;->m:LO0/e;

    .line 4
    .line 5
    invoke-static {v0}, LG0/o;->b(Landroid/os/Handler;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, LF0/d;->o:Lcom/google/android/gms/common/api/Status;

    .line 9
    .line 10
    invoke-virtual {p0, v0}, LF0/k;->e(Lcom/google/android/gms/common/api/Status;)V

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, LF0/k;->d:Lz1/g;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-virtual {v1, v2, v0}, Lz1/g;->F(ZLcom/google/android/gms/common/api/Status;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, LF0/k;->f:Ljava/util/HashMap;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-array v1, v2, [LF0/g;

    .line 26
    .line 27
    invoke-interface {v0, v1}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, [LF0/g;

    .line 32
    .line 33
    array-length v1, v0

    .line 34
    :goto_0
    if-ge v2, v1, :cond_0

    .line 35
    .line 36
    aget-object v3, v0, v2

    .line 37
    .line 38
    new-instance v3, LF0/w;

    .line 39
    .line 40
    new-instance v4, LW0/i;

    .line 41
    .line 42
    invoke-direct {v4}, LW0/i;-><init>()V

    .line 43
    .line 44
    .line 45
    invoke-direct {v3, v4}, LF0/w;-><init>(LW0/i;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v3}, LF0/k;->n(LF0/p;)V

    .line 49
    .line 50
    .line 51
    add-int/lit8 v2, v2, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    new-instance v0, LD0/a;

    .line 55
    .line 56
    const/4 v1, 0x4

    .line 57
    invoke-direct {v0, v1}, LD0/a;-><init>(I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, v0}, LF0/k;->d(LD0/a;)V

    .line 61
    .line 62
    .line 63
    iget-object v0, p0, LF0/k;->b:LE0/a;

    .line 64
    .line 65
    invoke-interface {v0}, LE0/a;->c()Z

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    if-eqz v1, :cond_1

    .line 70
    .line 71
    new-instance v1, LC/k;

    .line 72
    .line 73
    const/4 v2, 0x1

    .line 74
    invoke-direct {v1, v2, p0}, LC/k;-><init>(ILjava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    invoke-interface {v0, v1}, LE0/a;->h(LC/k;)V

    .line 78
    .line 79
    .line 80
    :cond_1
    return-void
.end method
