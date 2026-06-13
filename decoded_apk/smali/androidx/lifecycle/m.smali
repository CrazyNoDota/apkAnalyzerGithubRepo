.class public final Landroidx/lifecycle/m;
.super Landroidx/lifecycle/g;
.source "SourceFile"


# instance fields
.field public final a:Z

.field public b:Lm/a;

.field public c:Landroidx/lifecycle/f;

.field public final d:Ljava/lang/ref/WeakReference;

.field public e:I

.field public f:Z

.field public g:Z

.field public final h:Ljava/util/ArrayList;

.field public final i:LL2/q;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/k;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Landroidx/lifecycle/m;->a:Z

    .line 11
    .line 12
    new-instance v0, Lm/a;

    .line 13
    .line 14
    invoke-direct {v0}, Lm/a;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Landroidx/lifecycle/m;->b:Lm/a;

    .line 18
    .line 19
    sget-object v0, Landroidx/lifecycle/f;->g:Landroidx/lifecycle/f;

    .line 20
    .line 21
    iput-object v0, p0, Landroidx/lifecycle/m;->c:Landroidx/lifecycle/f;

    .line 22
    .line 23
    new-instance v1, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v1, p0, Landroidx/lifecycle/m;->h:Ljava/util/ArrayList;

    .line 29
    .line 30
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 31
    .line 32
    invoke-direct {v1, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iput-object v1, p0, Landroidx/lifecycle/m;->d:Ljava/lang/ref/WeakReference;

    .line 36
    .line 37
    new-instance p1, LL2/q;

    .line 38
    .line 39
    invoke-direct {p1, v0}, LL2/q;-><init>(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iput-object p1, p0, Landroidx/lifecycle/m;->i:LL2/q;

    .line 43
    .line 44
    return-void
.end method


# virtual methods
.method public final a(Landroidx/lifecycle/j;)V
    .locals 7

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/m;->h:Ljava/util/ArrayList;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const-string v2, "addObserver"

    .line 5
    .line 6
    invoke-virtual {p0, v2}, Landroidx/lifecycle/m;->d(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-object v2, p0, Landroidx/lifecycle/m;->c:Landroidx/lifecycle/f;

    .line 10
    .line 11
    sget-object v3, Landroidx/lifecycle/f;->f:Landroidx/lifecycle/f;

    .line 12
    .line 13
    if-ne v2, v3, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-object v3, Landroidx/lifecycle/f;->g:Landroidx/lifecycle/f;

    .line 17
    .line 18
    :goto_0
    new-instance v2, Landroidx/lifecycle/l;

    .line 19
    .line 20
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 21
    .line 22
    .line 23
    sget v4, Landroidx/lifecycle/n;->a:I

    .line 24
    .line 25
    iput-object p1, v2, Landroidx/lifecycle/l;->b:Landroidx/lifecycle/j;

    .line 26
    .line 27
    iput-object v3, v2, Landroidx/lifecycle/l;->a:Landroidx/lifecycle/f;

    .line 28
    .line 29
    iget-object v3, p0, Landroidx/lifecycle/m;->b:Lm/a;

    .line 30
    .line 31
    invoke-virtual {v3, p1}, Lm/a;->g(Ljava/lang/Object;)Lm/c;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    if-eqz v4, :cond_1

    .line 36
    .line 37
    iget-object v3, v4, Lm/c;->g:Ljava/lang/Object;

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_1
    iget-object v4, v3, Lm/a;->j:Ljava/util/HashMap;

    .line 41
    .line 42
    new-instance v5, Lm/c;

    .line 43
    .line 44
    invoke-direct {v5, p1, v2}, Lm/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iget v6, v3, Lm/f;->i:I

    .line 48
    .line 49
    add-int/2addr v6, v1

    .line 50
    iput v6, v3, Lm/f;->i:I

    .line 51
    .line 52
    iget-object v6, v3, Lm/f;->g:Lm/c;

    .line 53
    .line 54
    if-nez v6, :cond_2

    .line 55
    .line 56
    iput-object v5, v3, Lm/f;->f:Lm/c;

    .line 57
    .line 58
    iput-object v5, v3, Lm/f;->g:Lm/c;

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    iput-object v5, v6, Lm/c;->h:Lm/c;

    .line 62
    .line 63
    iput-object v6, v5, Lm/c;->i:Lm/c;

    .line 64
    .line 65
    iput-object v5, v3, Lm/f;->g:Lm/c;

    .line 66
    .line 67
    :goto_1
    invoke-virtual {v4, p1, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    const/4 v3, 0x0

    .line 71
    :goto_2
    check-cast v3, Landroidx/lifecycle/l;

    .line 72
    .line 73
    if-eqz v3, :cond_3

    .line 74
    .line 75
    return-void

    .line 76
    :cond_3
    iget-object v3, p0, Landroidx/lifecycle/m;->d:Ljava/lang/ref/WeakReference;

    .line 77
    .line 78
    invoke-virtual {v3}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    check-cast v3, Landroidx/lifecycle/k;

    .line 83
    .line 84
    if-nez v3, :cond_4

    .line 85
    .line 86
    return-void

    .line 87
    :cond_4
    iget v4, p0, Landroidx/lifecycle/m;->e:I

    .line 88
    .line 89
    if-nez v4, :cond_6

    .line 90
    .line 91
    iget-boolean v4, p0, Landroidx/lifecycle/m;->f:Z

    .line 92
    .line 93
    if-eqz v4, :cond_5

    .line 94
    .line 95
    goto :goto_3

    .line 96
    :cond_5
    const/4 v4, 0x0

    .line 97
    goto :goto_4

    .line 98
    :cond_6
    :goto_3
    move v4, v1

    .line 99
    :goto_4
    invoke-virtual {p0, p1}, Landroidx/lifecycle/m;->c(Landroidx/lifecycle/j;)Landroidx/lifecycle/f;

    .line 100
    .line 101
    .line 102
    move-result-object v5

    .line 103
    iget v6, p0, Landroidx/lifecycle/m;->e:I

    .line 104
    .line 105
    add-int/2addr v6, v1

    .line 106
    iput v6, p0, Landroidx/lifecycle/m;->e:I

    .line 107
    .line 108
    :goto_5
    iget-object v6, v2, Landroidx/lifecycle/l;->a:Landroidx/lifecycle/f;

    .line 109
    .line 110
    invoke-virtual {v6, v5}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 111
    .line 112
    .line 113
    move-result v5

    .line 114
    if-gez v5, :cond_8

    .line 115
    .line 116
    iget-object v5, p0, Landroidx/lifecycle/m;->b:Lm/a;

    .line 117
    .line 118
    iget-object v5, v5, Lm/a;->j:Ljava/util/HashMap;

    .line 119
    .line 120
    invoke-virtual {v5, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v5

    .line 124
    if-eqz v5, :cond_8

    .line 125
    .line 126
    iget-object v5, v2, Landroidx/lifecycle/l;->a:Landroidx/lifecycle/f;

    .line 127
    .line 128
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    sget-object v5, Landroidx/lifecycle/e;->Companion:Landroidx/lifecycle/c;

    .line 132
    .line 133
    iget-object v6, v2, Landroidx/lifecycle/l;->a:Landroidx/lifecycle/f;

    .line 134
    .line 135
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 136
    .line 137
    .line 138
    invoke-static {v6}, Landroidx/lifecycle/c;->a(Landroidx/lifecycle/f;)Landroidx/lifecycle/e;

    .line 139
    .line 140
    .line 141
    move-result-object v5

    .line 142
    if-eqz v5, :cond_7

    .line 143
    .line 144
    invoke-virtual {v2, v3, v5}, Landroidx/lifecycle/l;->a(Landroidx/lifecycle/k;Landroidx/lifecycle/e;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 148
    .line 149
    .line 150
    move-result v5

    .line 151
    sub-int/2addr v5, v1

    .line 152
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    invoke-virtual {p0, p1}, Landroidx/lifecycle/m;->c(Landroidx/lifecycle/j;)Landroidx/lifecycle/f;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    goto :goto_5

    .line 160
    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 161
    .line 162
    new-instance v0, Ljava/lang/StringBuilder;

    .line 163
    .line 164
    const-string v1, "no event up from "

    .line 165
    .line 166
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    iget-object v1, v2, Landroidx/lifecycle/l;->a:Landroidx/lifecycle/f;

    .line 170
    .line 171
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    throw p1

    .line 182
    :cond_8
    if-nez v4, :cond_9

    .line 183
    .line 184
    invoke-virtual {p0}, Landroidx/lifecycle/m;->g()V

    .line 185
    .line 186
    .line 187
    :cond_9
    iget p1, p0, Landroidx/lifecycle/m;->e:I

    .line 188
    .line 189
    add-int/lit8 p1, p1, -0x1

    .line 190
    .line 191
    iput p1, p0, Landroidx/lifecycle/m;->e:I

    .line 192
    .line 193
    return-void
.end method

.method public final b(Landroidx/lifecycle/j;)V
    .locals 1

    .line 1
    const-string v0, "observer"

    .line 2
    .line 3
    invoke-static {p1, v0}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "removeObserver"

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroidx/lifecycle/m;->d(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Landroidx/lifecycle/m;->b:Lm/a;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lm/a;->h(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final c(Landroidx/lifecycle/j;)Landroidx/lifecycle/f;
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/m;->b:Lm/a;

    .line 2
    .line 3
    iget-object v0, v0, Lm/a;->j:Ljava/util/HashMap;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lm/c;

    .line 17
    .line 18
    iget-object p1, p1, Lm/c;->i:Lm/c;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object p1, v2

    .line 22
    :goto_0
    if-eqz p1, :cond_1

    .line 23
    .line 24
    iget-object p1, p1, Lm/c;->g:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p1, Landroidx/lifecycle/l;

    .line 27
    .line 28
    iget-object p1, p1, Landroidx/lifecycle/l;->a:Landroidx/lifecycle/f;

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move-object p1, v2

    .line 32
    :goto_1
    iget-object v0, p0, Landroidx/lifecycle/m;->h:Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_2

    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    add-int/lit8 v1, v1, -0x1

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    move-object v2, v0

    .line 51
    check-cast v2, Landroidx/lifecycle/f;

    .line 52
    .line 53
    :cond_2
    iget-object v0, p0, Landroidx/lifecycle/m;->c:Landroidx/lifecycle/f;

    .line 54
    .line 55
    const-string v1, "state1"

    .line 56
    .line 57
    invoke-static {v0, v1}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    if-eqz p1, :cond_3

    .line 61
    .line 62
    invoke-virtual {p1, v0}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-gez v1, :cond_3

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_3
    move-object p1, v0

    .line 70
    :goto_2
    if-eqz v2, :cond_4

    .line 71
    .line 72
    invoke-virtual {v2, p1}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-gez v0, :cond_4

    .line 77
    .line 78
    goto :goto_3

    .line 79
    :cond_4
    move-object v2, p1

    .line 80
    :goto_3
    return-object v2
.end method

.method public final d(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Landroidx/lifecycle/m;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-static {}, Ll/a;->K0()Ll/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v0, v0, Ll/a;->a:Ll/d;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    if-ne v0, v1, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const-string v0, "Method "

    .line 30
    .line 31
    const-string v1, " must be called on the main thread"

    .line 32
    .line 33
    invoke-static {v0, p1, v1}, Lk/d0;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw v0

    .line 47
    :cond_1
    :goto_0
    return-void
.end method

.method public final e(Landroidx/lifecycle/e;)V
    .locals 1

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "handleLifecycleEvent"

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroidx/lifecycle/m;->d(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Landroidx/lifecycle/e;->a()Landroidx/lifecycle/f;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, Landroidx/lifecycle/m;->f(Landroidx/lifecycle/f;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final f(Landroidx/lifecycle/f;)V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/m;->c:Landroidx/lifecycle/f;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    sget-object v1, Landroidx/lifecycle/f;->g:Landroidx/lifecycle/f;

    .line 7
    .line 8
    sget-object v2, Landroidx/lifecycle/f;->f:Landroidx/lifecycle/f;

    .line 9
    .line 10
    if-ne v0, v1, :cond_2

    .line 11
    .line 12
    if-eq p1, v2, :cond_1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    const-string v0, "no event down from "

    .line 18
    .line 19
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Landroidx/lifecycle/m;->c:Landroidx/lifecycle/f;

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v0, " in component "

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Landroidx/lifecycle/m;->d:Ljava/lang/ref/WeakReference;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw v0

    .line 55
    :cond_2
    :goto_0
    iput-object p1, p0, Landroidx/lifecycle/m;->c:Landroidx/lifecycle/f;

    .line 56
    .line 57
    iget-boolean p1, p0, Landroidx/lifecycle/m;->f:Z

    .line 58
    .line 59
    const/4 v0, 0x1

    .line 60
    if-nez p1, :cond_5

    .line 61
    .line 62
    iget p1, p0, Landroidx/lifecycle/m;->e:I

    .line 63
    .line 64
    if-eqz p1, :cond_3

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_3
    iput-boolean v0, p0, Landroidx/lifecycle/m;->f:Z

    .line 68
    .line 69
    invoke-virtual {p0}, Landroidx/lifecycle/m;->g()V

    .line 70
    .line 71
    .line 72
    const/4 p1, 0x0

    .line 73
    iput-boolean p1, p0, Landroidx/lifecycle/m;->f:Z

    .line 74
    .line 75
    iget-object p1, p0, Landroidx/lifecycle/m;->c:Landroidx/lifecycle/f;

    .line 76
    .line 77
    if-ne p1, v2, :cond_4

    .line 78
    .line 79
    new-instance p1, Lm/a;

    .line 80
    .line 81
    invoke-direct {p1}, Lm/a;-><init>()V

    .line 82
    .line 83
    .line 84
    iput-object p1, p0, Landroidx/lifecycle/m;->b:Lm/a;

    .line 85
    .line 86
    :cond_4
    return-void

    .line 87
    :cond_5
    :goto_1
    iput-boolean v0, p0, Landroidx/lifecycle/m;->g:Z

    .line 88
    .line 89
    return-void
.end method

.method public final g()V
    .locals 8

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/m;->d:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/lifecycle/k;

    .line 8
    .line 9
    if-eqz v0, :cond_c

    .line 10
    .line 11
    :cond_0
    iget-object v1, p0, Landroidx/lifecycle/m;->b:Lm/a;

    .line 12
    .line 13
    iget v2, v1, Lm/f;->i:I

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v4, 0x0

    .line 17
    if-nez v2, :cond_1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    iget-object v1, v1, Lm/f;->f:Lm/c;

    .line 21
    .line 22
    invoke-static {v1}, LA2/i;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object v1, v1, Lm/c;->g:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v1, Landroidx/lifecycle/l;

    .line 28
    .line 29
    iget-object v1, v1, Landroidx/lifecycle/l;->a:Landroidx/lifecycle/f;

    .line 30
    .line 31
    iget-object v2, p0, Landroidx/lifecycle/m;->b:Lm/a;

    .line 32
    .line 33
    iget-object v2, v2, Lm/f;->g:Lm/c;

    .line 34
    .line 35
    invoke-static {v2}, LA2/i;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iget-object v2, v2, Lm/c;->g:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v2, Landroidx/lifecycle/l;

    .line 41
    .line 42
    iget-object v2, v2, Landroidx/lifecycle/l;->a:Landroidx/lifecycle/f;

    .line 43
    .line 44
    if-ne v1, v2, :cond_3

    .line 45
    .line 46
    iget-object v1, p0, Landroidx/lifecycle/m;->c:Landroidx/lifecycle/f;

    .line 47
    .line 48
    if-ne v1, v2, :cond_3

    .line 49
    .line 50
    :goto_0
    iput-boolean v4, p0, Landroidx/lifecycle/m;->g:Z

    .line 51
    .line 52
    iget-object v0, p0, Landroidx/lifecycle/m;->c:Landroidx/lifecycle/f;

    .line 53
    .line 54
    iget-object v1, p0, Landroidx/lifecycle/m;->i:LL2/q;

    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    if-nez v0, :cond_2

    .line 60
    .line 61
    sget-object v0, LM2/l;->a:LN2/w;

    .line 62
    .line 63
    :cond_2
    invoke-virtual {v1, v3, v0}, LL2/q;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_3
    iput-boolean v4, p0, Landroidx/lifecycle/m;->g:Z

    .line 68
    .line 69
    iget-object v1, p0, Landroidx/lifecycle/m;->c:Landroidx/lifecycle/f;

    .line 70
    .line 71
    iget-object v2, p0, Landroidx/lifecycle/m;->b:Lm/a;

    .line 72
    .line 73
    iget-object v2, v2, Lm/f;->f:Lm/c;

    .line 74
    .line 75
    invoke-static {v2}, LA2/i;->b(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    iget-object v2, v2, Lm/c;->g:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v2, Landroidx/lifecycle/l;

    .line 81
    .line 82
    iget-object v2, v2, Landroidx/lifecycle/l;->a:Landroidx/lifecycle/f;

    .line 83
    .line 84
    invoke-virtual {v1, v2}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-gez v1, :cond_9

    .line 89
    .line 90
    iget-object v1, p0, Landroidx/lifecycle/m;->b:Lm/a;

    .line 91
    .line 92
    new-instance v2, Lm/b;

    .line 93
    .line 94
    iget-object v4, v1, Lm/f;->g:Lm/c;

    .line 95
    .line 96
    iget-object v5, v1, Lm/f;->f:Lm/c;

    .line 97
    .line 98
    const/4 v6, 0x1

    .line 99
    invoke-direct {v2, v4, v5, v6}, Lm/b;-><init>(Lm/c;Lm/c;I)V

    .line 100
    .line 101
    .line 102
    iget-object v1, v1, Lm/f;->h:Ljava/util/WeakHashMap;

    .line 103
    .line 104
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 105
    .line 106
    invoke-virtual {v1, v2, v4}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    :cond_4
    invoke-virtual {v2}, Lm/b;->hasNext()Z

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    if-eqz v1, :cond_9

    .line 114
    .line 115
    iget-boolean v1, p0, Landroidx/lifecycle/m;->g:Z

    .line 116
    .line 117
    if-nez v1, :cond_9

    .line 118
    .line 119
    invoke-virtual {v2}, Lm/b;->next()Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    check-cast v1, Ljava/util/Map$Entry;

    .line 124
    .line 125
    const-string v4, "next()"

    .line 126
    .line 127
    invoke-static {v1, v4}, LA2/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    check-cast v4, Landroidx/lifecycle/j;

    .line 135
    .line 136
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    check-cast v1, Landroidx/lifecycle/l;

    .line 141
    .line 142
    :goto_1
    iget-object v5, v1, Landroidx/lifecycle/l;->a:Landroidx/lifecycle/f;

    .line 143
    .line 144
    iget-object v6, p0, Landroidx/lifecycle/m;->c:Landroidx/lifecycle/f;

    .line 145
    .line 146
    invoke-virtual {v5, v6}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 147
    .line 148
    .line 149
    move-result v5

    .line 150
    if-lez v5, :cond_4

    .line 151
    .line 152
    iget-boolean v5, p0, Landroidx/lifecycle/m;->g:Z

    .line 153
    .line 154
    if-nez v5, :cond_4

    .line 155
    .line 156
    iget-object v5, p0, Landroidx/lifecycle/m;->b:Lm/a;

    .line 157
    .line 158
    iget-object v5, v5, Lm/a;->j:Ljava/util/HashMap;

    .line 159
    .line 160
    invoke-virtual {v5, v4}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v5

    .line 164
    if-eqz v5, :cond_4

    .line 165
    .line 166
    sget-object v5, Landroidx/lifecycle/e;->Companion:Landroidx/lifecycle/c;

    .line 167
    .line 168
    iget-object v6, v1, Landroidx/lifecycle/l;->a:Landroidx/lifecycle/f;

    .line 169
    .line 170
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 171
    .line 172
    .line 173
    const-string v5, "state"

    .line 174
    .line 175
    invoke-static {v6, v5}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 179
    .line 180
    .line 181
    move-result v5

    .line 182
    const/4 v6, 0x2

    .line 183
    if-eq v5, v6, :cond_7

    .line 184
    .line 185
    const/4 v6, 0x3

    .line 186
    if-eq v5, v6, :cond_6

    .line 187
    .line 188
    const/4 v6, 0x4

    .line 189
    if-eq v5, v6, :cond_5

    .line 190
    .line 191
    move-object v5, v3

    .line 192
    goto :goto_2

    .line 193
    :cond_5
    sget-object v5, Landroidx/lifecycle/e;->ON_PAUSE:Landroidx/lifecycle/e;

    .line 194
    .line 195
    goto :goto_2

    .line 196
    :cond_6
    sget-object v5, Landroidx/lifecycle/e;->ON_STOP:Landroidx/lifecycle/e;

    .line 197
    .line 198
    goto :goto_2

    .line 199
    :cond_7
    sget-object v5, Landroidx/lifecycle/e;->ON_DESTROY:Landroidx/lifecycle/e;

    .line 200
    .line 201
    :goto_2
    if-eqz v5, :cond_8

    .line 202
    .line 203
    invoke-virtual {v5}, Landroidx/lifecycle/e;->a()Landroidx/lifecycle/f;

    .line 204
    .line 205
    .line 206
    move-result-object v6

    .line 207
    iget-object v7, p0, Landroidx/lifecycle/m;->h:Ljava/util/ArrayList;

    .line 208
    .line 209
    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    invoke-virtual {v1, v0, v5}, Landroidx/lifecycle/l;->a(Landroidx/lifecycle/k;Landroidx/lifecycle/e;)V

    .line 213
    .line 214
    .line 215
    iget-object v5, p0, Landroidx/lifecycle/m;->h:Ljava/util/ArrayList;

    .line 216
    .line 217
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 218
    .line 219
    .line 220
    move-result v6

    .line 221
    add-int/lit8 v6, v6, -0x1

    .line 222
    .line 223
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    goto :goto_1

    .line 227
    :cond_8
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 228
    .line 229
    new-instance v2, Ljava/lang/StringBuilder;

    .line 230
    .line 231
    const-string v3, "no event down from "

    .line 232
    .line 233
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    iget-object v1, v1, Landroidx/lifecycle/l;->a:Landroidx/lifecycle/f;

    .line 237
    .line 238
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 239
    .line 240
    .line 241
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v1

    .line 245
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    throw v0

    .line 249
    :cond_9
    iget-object v1, p0, Landroidx/lifecycle/m;->b:Lm/a;

    .line 250
    .line 251
    iget-object v1, v1, Lm/f;->g:Lm/c;

    .line 252
    .line 253
    iget-boolean v2, p0, Landroidx/lifecycle/m;->g:Z

    .line 254
    .line 255
    if-nez v2, :cond_0

    .line 256
    .line 257
    if-eqz v1, :cond_0

    .line 258
    .line 259
    iget-object v2, p0, Landroidx/lifecycle/m;->c:Landroidx/lifecycle/f;

    .line 260
    .line 261
    iget-object v1, v1, Lm/c;->g:Ljava/lang/Object;

    .line 262
    .line 263
    check-cast v1, Landroidx/lifecycle/l;

    .line 264
    .line 265
    iget-object v1, v1, Landroidx/lifecycle/l;->a:Landroidx/lifecycle/f;

    .line 266
    .line 267
    invoke-virtual {v2, v1}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 268
    .line 269
    .line 270
    move-result v1

    .line 271
    if-lez v1, :cond_0

    .line 272
    .line 273
    iget-object v1, p0, Landroidx/lifecycle/m;->b:Lm/a;

    .line 274
    .line 275
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 276
    .line 277
    .line 278
    new-instance v2, Lm/d;

    .line 279
    .line 280
    invoke-direct {v2, v1}, Lm/d;-><init>(Lm/f;)V

    .line 281
    .line 282
    .line 283
    iget-object v1, v1, Lm/f;->h:Ljava/util/WeakHashMap;

    .line 284
    .line 285
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 286
    .line 287
    invoke-virtual {v1, v2, v3}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    :cond_a
    invoke-virtual {v2}, Lm/d;->hasNext()Z

    .line 291
    .line 292
    .line 293
    move-result v1

    .line 294
    if-eqz v1, :cond_0

    .line 295
    .line 296
    iget-boolean v1, p0, Landroidx/lifecycle/m;->g:Z

    .line 297
    .line 298
    if-nez v1, :cond_0

    .line 299
    .line 300
    invoke-virtual {v2}, Lm/d;->next()Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v1

    .line 304
    check-cast v1, Ljava/util/Map$Entry;

    .line 305
    .line 306
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v3

    .line 310
    check-cast v3, Landroidx/lifecycle/j;

    .line 311
    .line 312
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    move-result-object v1

    .line 316
    check-cast v1, Landroidx/lifecycle/l;

    .line 317
    .line 318
    :goto_3
    iget-object v4, v1, Landroidx/lifecycle/l;->a:Landroidx/lifecycle/f;

    .line 319
    .line 320
    iget-object v5, p0, Landroidx/lifecycle/m;->c:Landroidx/lifecycle/f;

    .line 321
    .line 322
    invoke-virtual {v4, v5}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 323
    .line 324
    .line 325
    move-result v4

    .line 326
    if-gez v4, :cond_a

    .line 327
    .line 328
    iget-boolean v4, p0, Landroidx/lifecycle/m;->g:Z

    .line 329
    .line 330
    if-nez v4, :cond_a

    .line 331
    .line 332
    iget-object v4, p0, Landroidx/lifecycle/m;->b:Lm/a;

    .line 333
    .line 334
    iget-object v4, v4, Lm/a;->j:Ljava/util/HashMap;

    .line 335
    .line 336
    invoke-virtual {v4, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 337
    .line 338
    .line 339
    move-result v4

    .line 340
    if-eqz v4, :cond_a

    .line 341
    .line 342
    iget-object v4, v1, Landroidx/lifecycle/l;->a:Landroidx/lifecycle/f;

    .line 343
    .line 344
    iget-object v5, p0, Landroidx/lifecycle/m;->h:Ljava/util/ArrayList;

    .line 345
    .line 346
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 347
    .line 348
    .line 349
    sget-object v4, Landroidx/lifecycle/e;->Companion:Landroidx/lifecycle/c;

    .line 350
    .line 351
    iget-object v5, v1, Landroidx/lifecycle/l;->a:Landroidx/lifecycle/f;

    .line 352
    .line 353
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 354
    .line 355
    .line 356
    invoke-static {v5}, Landroidx/lifecycle/c;->a(Landroidx/lifecycle/f;)Landroidx/lifecycle/e;

    .line 357
    .line 358
    .line 359
    move-result-object v4

    .line 360
    if-eqz v4, :cond_b

    .line 361
    .line 362
    invoke-virtual {v1, v0, v4}, Landroidx/lifecycle/l;->a(Landroidx/lifecycle/k;Landroidx/lifecycle/e;)V

    .line 363
    .line 364
    .line 365
    iget-object v4, p0, Landroidx/lifecycle/m;->h:Ljava/util/ArrayList;

    .line 366
    .line 367
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 368
    .line 369
    .line 370
    move-result v5

    .line 371
    add-int/lit8 v5, v5, -0x1

    .line 372
    .line 373
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 374
    .line 375
    .line 376
    goto :goto_3

    .line 377
    :cond_b
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 378
    .line 379
    new-instance v2, Ljava/lang/StringBuilder;

    .line 380
    .line 381
    const-string v3, "no event up from "

    .line 382
    .line 383
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    iget-object v1, v1, Landroidx/lifecycle/l;->a:Landroidx/lifecycle/f;

    .line 387
    .line 388
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 389
    .line 390
    .line 391
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 392
    .line 393
    .line 394
    move-result-object v1

    .line 395
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 396
    .line 397
    .line 398
    throw v0

    .line 399
    :cond_c
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 400
    .line 401
    const-string v1, "LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state."

    .line 402
    .line 403
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 404
    .line 405
    .line 406
    throw v0
.end method
