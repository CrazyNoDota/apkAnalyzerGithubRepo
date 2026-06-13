.class public final synthetic Lz1/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LW0/a;
.implements LW0/g;


# instance fields
.field public final f:Lcom/google/firebase/iid/FirebaseInstanceId;

.field public final g:Ljava/lang/String;

.field public final h:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/google/firebase/iid/FirebaseInstanceId;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lz1/c;->f:Lcom/google/firebase/iid/FirebaseInstanceId;

    iput-object p2, p0, Lz1/c;->g:Ljava/lang/String;

    iput-object p3, p0, Lz1/c;->h:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lcom/google/firebase/iid/FirebaseInstanceId;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lz1/c;->f:Lcom/google/firebase/iid/FirebaseInstanceId;

    iput-object p2, p0, Lz1/c;->g:Ljava/lang/String;

    iput-object p3, p0, Lz1/c;->h:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)LW0/q;
    .locals 7

    .line 1
    iget-object v0, p0, Lz1/c;->f:Lcom/google/firebase/iid/FirebaseInstanceId;

    .line 2
    .line 3
    iget-object v1, p0, Lz1/c;->g:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lz1/c;->h:Ljava/lang/String;

    .line 6
    .line 7
    check-cast p1, Ljava/lang/String;

    .line 8
    .line 9
    sget-object v3, Lcom/google/firebase/iid/FirebaseInstanceId;->j:Lb2/a;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/google/firebase/iid/FirebaseInstanceId;->g()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    iget-object v0, v0, Lcom/google/firebase/iid/FirebaseInstanceId;->c:LI1/x;

    .line 16
    .line 17
    invoke-virtual {v0}, LI1/x;->a()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    monitor-enter v3

    .line 22
    :try_start_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 23
    .line 24
    .line 25
    move-result-wide v5

    .line 26
    invoke-static {p1, v0, v5, v6}, Lz1/h;->a(Ljava/lang/String;Ljava/lang/String;J)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    if-nez v0, :cond_0

    .line 31
    .line 32
    monitor-exit v3

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    :try_start_1
    iget-object v5, v3, Lb2/a;->g:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v5, Landroid/content/SharedPreferences;

    .line 37
    .line 38
    invoke-interface {v5}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    invoke-static {v4, v1, v2}, Lb2/a;->s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-interface {v5, v1, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 47
    .line 48
    .line 49
    invoke-interface {v5}, Landroid/content/SharedPreferences$Editor;->commit()Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 50
    .line 51
    .line 52
    monitor-exit v3

    .line 53
    :goto_0
    new-instance v0, Lz1/d;

    .line 54
    .line 55
    invoke-direct {v0, p1}, Lz1/d;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-static {v0}, LM0/a;->r(Ljava/lang/Object;)LW0/q;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    return-object p1

    .line 63
    :catchall_0
    move-exception p1

    .line 64
    :try_start_2
    monitor-exit v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 65
    throw p1
.end method

.method public m(LW0/h;)Ljava/lang/Object;
    .locals 11

    .line 1
    iget-object p1, p0, Lz1/c;->f:Lcom/google/firebase/iid/FirebaseInstanceId;

    .line 2
    .line 3
    iget-object v0, p0, Lz1/c;->g:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v1, p0, Lz1/c;->h:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/google/firebase/iid/FirebaseInstanceId;->f()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {p1, v0, v1}, Lcom/google/firebase/iid/FirebaseInstanceId;->i(Ljava/lang/String;Ljava/lang/String;)Lz1/h;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {p1, v3}, Lcom/google/firebase/iid/FirebaseInstanceId;->l(Lz1/h;)Z

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    if-nez v4, :cond_0

    .line 20
    .line 21
    new-instance p1, Lz1/d;

    .line 22
    .line 23
    iget-object v0, v3, Lz1/h;->a:Ljava/lang/String;

    .line 24
    .line 25
    invoke-direct {p1, v0}, Lz1/d;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-static {p1}, LM0/a;->r(Ljava/lang/Object;)LW0/q;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    goto/16 :goto_1

    .line 33
    .line 34
    :cond_0
    iget-object v4, p1, Lcom/google/firebase/iid/FirebaseInstanceId;->e:Lb2/a;

    .line 35
    .line 36
    monitor-enter v4

    .line 37
    :try_start_0
    new-instance v5, Landroid/util/Pair;

    .line 38
    .line 39
    invoke-direct {v5, v0, v1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iget-object v6, v4, Lb2/a;->h:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v6, Lo/b;

    .line 45
    .line 46
    const/4 v7, 0x0

    .line 47
    invoke-virtual {v6, v5, v7}, Lo/k;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    check-cast v6, LW0/h;

    .line 52
    .line 53
    const/4 v7, 0x3

    .line 54
    if-eqz v6, :cond_2

    .line 55
    .line 56
    const-string p1, "FirebaseInstanceId"

    .line 57
    .line 58
    invoke-static {p1, v7}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    if-eqz p1, :cond_1

    .line 63
    .line 64
    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    new-instance v1, Ljava/lang/StringBuilder;

    .line 73
    .line 74
    add-int/lit8 v0, v0, 0x1d

    .line 75
    .line 76
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 77
    .line 78
    .line 79
    const-string v0, "Joining ongoing request for: "

    .line 80
    .line 81
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    const-string p1, "FirebaseInstanceId"

    .line 88
    .line 89
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-static {p1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :catchall_0
    move-exception p1

    .line 98
    goto :goto_2

    .line 99
    :cond_1
    :goto_0
    monitor-exit v4

    .line 100
    move-object p1, v6

    .line 101
    goto :goto_1

    .line 102
    :cond_2
    :try_start_1
    const-string v6, "FirebaseInstanceId"

    .line 103
    .line 104
    invoke-static {v6, v7}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 105
    .line 106
    .line 107
    move-result v6

    .line 108
    if-eqz v6, :cond_3

    .line 109
    .line 110
    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v6

    .line 114
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 115
    .line 116
    .line 117
    move-result v7

    .line 118
    new-instance v8, Ljava/lang/StringBuilder;

    .line 119
    .line 120
    add-int/lit8 v7, v7, 0x18

    .line 121
    .line 122
    invoke-direct {v8, v7}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 123
    .line 124
    .line 125
    const-string v7, "Making new request for: "

    .line 126
    .line 127
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    const-string v6, "FirebaseInstanceId"

    .line 134
    .line 135
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v7

    .line 139
    invoke-static {v6, v7}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 140
    .line 141
    .line 142
    :cond_3
    iget-object v6, p1, Lcom/google/firebase/iid/FirebaseInstanceId;->d:Le1/n;

    .line 143
    .line 144
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 145
    .line 146
    .line 147
    new-instance v7, Landroid/os/Bundle;

    .line 148
    .line 149
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v6, v2, v0, v1, v7}, Le1/n;->s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)LW0/q;

    .line 153
    .line 154
    .line 155
    move-result-object v7

    .line 156
    sget-object v8, Lz1/a;->g:Lz1/a;

    .line 157
    .line 158
    new-instance v9, Lb0/o;

    .line 159
    .line 160
    const/16 v10, 0x10

    .line 161
    .line 162
    invoke-direct {v9, v10, v6}, Lb0/o;-><init>(ILjava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v7, v8, v9}, LW0/q;->i(Ljava/util/concurrent/Executor;LW0/a;)LW0/q;

    .line 166
    .line 167
    .line 168
    move-result-object v6

    .line 169
    new-instance v7, Lz1/c;

    .line 170
    .line 171
    invoke-direct {v7, p1, v0, v1, v2}, Lz1/c;-><init>(Lcom/google/firebase/iid/FirebaseInstanceId;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    iget-object v0, p1, Lcom/google/firebase/iid/FirebaseInstanceId;->a:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 175
    .line 176
    invoke-virtual {v6, v0, v7}, LW0/q;->k(Ljava/util/concurrent/Executor;LW0/g;)LW0/q;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    sget-object v1, Lz1/a;->i:Lz1/a;

    .line 181
    .line 182
    new-instance v2, Lb2/a;

    .line 183
    .line 184
    const/16 v6, 0x13

    .line 185
    .line 186
    const/4 v7, 0x0

    .line 187
    invoke-direct {v2, p1, v3, v6, v7}, Lb2/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v0, v1, v2}, LW0/q;->a(Ljava/util/concurrent/Executor;LW0/e;)LW0/q;

    .line 191
    .line 192
    .line 193
    iget-object p1, v4, Lb2/a;->g:Ljava/lang/Object;

    .line 194
    .line 195
    check-cast p1, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 196
    .line 197
    new-instance v1, Lb2/a;

    .line 198
    .line 199
    const/16 v2, 0x14

    .line 200
    .line 201
    const/4 v3, 0x0

    .line 202
    invoke-direct {v1, v4, v5, v2, v3}, Lb2/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v0, p1, v1}, LW0/q;->j(Ljava/util/concurrent/Executor;LW0/a;)LW0/q;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    iget-object v0, v4, Lb2/a;->h:Ljava/lang/Object;

    .line 210
    .line 211
    check-cast v0, Lo/b;

    .line 212
    .line 213
    invoke-virtual {v0, v5, p1}, Lo/k;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 214
    .line 215
    .line 216
    monitor-exit v4

    .line 217
    :goto_1
    return-object p1

    .line 218
    :goto_2
    :try_start_2
    monitor-exit v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 219
    throw p1
.end method
