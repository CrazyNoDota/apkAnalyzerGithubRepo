.class public final LJ/t;
.super Lt2/f;
.source "SourceFile"

# interfaces
.implements Lz2/p;


# instance fields
.field public j:LJ/c;

.field public k:I

.field public synthetic l:Ljava/lang/Object;

.field public final synthetic m:LJ/O;


# direct methods
.method public constructor <init>(LJ/O;Lr2/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ/t;->m:LJ/O;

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
    new-instance v0, LJ/t;

    .line 2
    .line 3
    iget-object v1, p0, LJ/t;->m:LJ/O;

    .line 4
    .line 5
    invoke-direct {v0, v1, p2}, LJ/t;-><init>(LJ/O;Lr2/d;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, LJ/t;->l:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final i(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LL2/e;

    .line 2
    .line 3
    check-cast p2, Lr2/d;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LJ/t;->c(Ljava/lang/Object;Lr2/d;)Lr2/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LJ/t;

    .line 10
    .line 11
    sget-object p2, Lp2/h;->a:Lp2/h;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, LJ/t;->l(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final l(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    sget-object v0, Ls2/a;->f:Ls2/a;

    .line 2
    .line 3
    iget v1, p0, LJ/t;->k:I

    .line 4
    .line 5
    sget-object v2, Lp2/h;->a:Lp2/h;

    .line 6
    .line 7
    const/4 v3, 0x3

    .line 8
    const/4 v4, 0x1

    .line 9
    iget-object v5, p0, LJ/t;->m:LJ/O;

    .line 10
    .line 11
    const/4 v6, 0x2

    .line 12
    const/4 v7, 0x0

    .line 13
    if-eqz v1, :cond_3

    .line 14
    .line 15
    if-eq v1, v4, :cond_2

    .line 16
    .line 17
    if-eq v1, v6, :cond_1

    .line 18
    .line 19
    if-ne v1, v3, :cond_0

    .line 20
    .line 21
    invoke-static {p1}, LT2/a;->R(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    goto/16 :goto_3

    .line 25
    .line 26
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 29
    .line 30
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p1

    .line 34
    :cond_1
    iget-object v1, p0, LJ/t;->j:LJ/c;

    .line 35
    .line 36
    iget-object v4, p0, LJ/t;->l:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v4, LL2/e;

    .line 39
    .line 40
    invoke-static {p1}, LT2/a;->R(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_2
    iget-object v1, p0, LJ/t;->l:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v1, LL2/e;

    .line 47
    .line 48
    invoke-static {p1}, LT2/a;->R(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    move-object v4, v1

    .line 52
    goto :goto_0

    .line 53
    :cond_3
    invoke-static {p1}, LT2/a;->R(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iget-object p1, p0, LJ/t;->l:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast p1, LL2/e;

    .line 59
    .line 60
    iput-object p1, p0, LJ/t;->l:Ljava/lang/Object;

    .line 61
    .line 62
    iput v4, p0, LJ/t;->k:I

    .line 63
    .line 64
    iget-object v1, v5, LJ/O;->h:LI2/u;

    .line 65
    .line 66
    invoke-interface {v1}, LI2/u;->j()Lr2/i;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    new-instance v4, LJ/H;

    .line 71
    .line 72
    invoke-direct {v4, v5, v7}, LJ/H;-><init>(LJ/O;Lr2/d;)V

    .line 73
    .line 74
    .line 75
    invoke-static {v1, v4, p0}, LI2/w;->n(Lr2/i;Lz2/p;Lt2/f;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    if-ne v1, v0, :cond_4

    .line 80
    .line 81
    return-object v0

    .line 82
    :cond_4
    move-object v4, p1

    .line 83
    move-object p1, v1

    .line 84
    :goto_0
    move-object v1, p1

    .line 85
    check-cast v1, LJ/Z;

    .line 86
    .line 87
    instance-of p1, v1, LJ/c;

    .line 88
    .line 89
    if-eqz p1, :cond_5

    .line 90
    .line 91
    move-object p1, v1

    .line 92
    check-cast p1, LJ/c;

    .line 93
    .line 94
    iget-object p1, p1, LJ/c;->b:Ljava/lang/Object;

    .line 95
    .line 96
    iput-object v4, p0, LJ/t;->l:Ljava/lang/Object;

    .line 97
    .line 98
    move-object v8, v1

    .line 99
    check-cast v8, LJ/c;

    .line 100
    .line 101
    iput-object v8, p0, LJ/t;->j:LJ/c;

    .line 102
    .line 103
    iput v6, p0, LJ/t;->k:I

    .line 104
    .line 105
    invoke-interface {v4, p1, p0}, LL2/e;->b(Ljava/lang/Object;Lr2/d;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    if-ne p1, v0, :cond_6

    .line 110
    .line 111
    return-object v0

    .line 112
    :cond_5
    instance-of p1, v1, LJ/a0;

    .line 113
    .line 114
    if-nez p1, :cond_b

    .line 115
    .line 116
    instance-of p1, v1, LJ/S;

    .line 117
    .line 118
    if-nez p1, :cond_a

    .line 119
    .line 120
    instance-of p1, v1, LJ/P;

    .line 121
    .line 122
    if-eqz p1, :cond_6

    .line 123
    .line 124
    return-object v2

    .line 125
    :cond_6
    :goto_1
    iget-object p1, v5, LJ/O;->m:LC/k;

    .line 126
    .line 127
    iget-object p1, p1, LC/k;->g:Ljava/lang/Object;

    .line 128
    .line 129
    check-cast p1, LL2/q;

    .line 130
    .line 131
    new-instance v8, LJ/n;

    .line 132
    .line 133
    invoke-direct {v8, v5, v7}, LJ/n;-><init>(LJ/O;Lr2/d;)V

    .line 134
    .line 135
    .line 136
    new-instance v9, Lz1/g;

    .line 137
    .line 138
    const/16 v10, 0xc

    .line 139
    .line 140
    invoke-direct {v9, v8, v10, p1}, Lz1/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    new-instance p1, LJ/o;

    .line 144
    .line 145
    invoke-direct {p1, v6, v7}, Lt2/f;-><init>(ILr2/d;)V

    .line 146
    .line 147
    .line 148
    new-instance v6, Lz1/g;

    .line 149
    .line 150
    const/16 v8, 0xe

    .line 151
    .line 152
    invoke-direct {v6, v9, v8, p1}, Lz1/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    new-instance p1, LJ/p;

    .line 156
    .line 157
    invoke-direct {p1, v1, v7}, LJ/p;-><init>(LJ/Z;Lr2/d;)V

    .line 158
    .line 159
    .line 160
    new-instance v1, Lz1/g;

    .line 161
    .line 162
    const/16 v8, 0xd

    .line 163
    .line 164
    invoke-direct {v1, v6, v8, p1}, Lz1/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    new-instance p1, LK1/c;

    .line 168
    .line 169
    const/4 v6, 0x6

    .line 170
    invoke-direct {p1, v6, v1}, LK1/c;-><init>(ILjava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    new-instance v1, LJ/q;

    .line 174
    .line 175
    invoke-direct {v1, v5, v7}, LJ/q;-><init>(LJ/O;Lr2/d;)V

    .line 176
    .line 177
    .line 178
    new-instance v5, LL2/i;

    .line 179
    .line 180
    invoke-direct {v5, p1, v1}, LL2/i;-><init>(LK1/c;LJ/q;)V

    .line 181
    .line 182
    .line 183
    iput-object v7, p0, LJ/t;->l:Ljava/lang/Object;

    .line 184
    .line 185
    iput-object v7, p0, LJ/t;->j:LJ/c;

    .line 186
    .line 187
    iput v3, p0, LJ/t;->k:I

    .line 188
    .line 189
    instance-of p1, v4, LL2/t;

    .line 190
    .line 191
    if-nez p1, :cond_9

    .line 192
    .line 193
    invoke-virtual {v5, v4, p0}, LL2/i;->g(LL2/e;Lr2/d;)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    if-ne p1, v0, :cond_7

    .line 198
    .line 199
    goto :goto_2

    .line 200
    :cond_7
    move-object p1, v2

    .line 201
    :goto_2
    if-ne p1, v0, :cond_8

    .line 202
    .line 203
    return-object v0

    .line 204
    :cond_8
    :goto_3
    return-object v2

    .line 205
    :cond_9
    check-cast v4, LL2/t;

    .line 206
    .line 207
    iget-object p1, v4, LL2/t;->f:Ljava/lang/Throwable;

    .line 208
    .line 209
    throw p1

    .line 210
    :cond_a
    check-cast v1, LJ/S;

    .line 211
    .line 212
    iget-object p1, v1, LJ/S;->b:Ljava/lang/Throwable;

    .line 213
    .line 214
    throw p1

    .line 215
    :cond_b
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 216
    .line 217
    const-string v0, "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"

    .line 218
    .line 219
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    throw p1
.end method
