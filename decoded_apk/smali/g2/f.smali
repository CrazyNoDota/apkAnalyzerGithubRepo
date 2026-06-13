.class public final synthetic Lg2/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb2/c;


# instance fields
.field public final synthetic f:I

.field public final synthetic g:Lg2/c;


# direct methods
.method public synthetic constructor <init>(Lg2/c;I)V
    .locals 0

    .line 1
    iput p2, p0, Lg2/f;->f:I

    iput-object p1, p0, Lg2/f;->g:Lg2/c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lz1/g;)V
    .locals 5

    .line 1
    iget v0, p0, Lg2/f;->f:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lg2/g;

    .line 12
    .line 13
    const/4 v1, 0x5

    .line 14
    invoke-direct {v0, p1, p2, v1}, Lg2/g;-><init>(Ljava/util/ArrayList;Lz1/g;I)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lg2/f;->g:Lg2/c;

    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    new-instance p2, LW0/i;

    .line 23
    .line 24
    invoke-direct {p2}, LW0/i;-><init>()V

    .line 25
    .line 26
    .line 27
    sget-object v1, Lio/flutter/plugins/firebase/core/FlutterFirebasePlugin;->cachedThreadPool:Ljava/util/concurrent/ExecutorService;

    .line 28
    .line 29
    new-instance v2, Lg2/a;

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    invoke-direct {v2, p1, p2, v3}, Lg2/a;-><init>(Lg2/c;LW0/i;I)V

    .line 33
    .line 34
    .line 35
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 36
    .line 37
    .line 38
    invoke-static {p2, v0}, Lg2/c;->e(LW0/i;Lg2/g;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :pswitch_0
    new-instance p1, Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 45
    .line 46
    .line 47
    new-instance v0, Lg2/g;

    .line 48
    .line 49
    const/4 v1, 0x4

    .line 50
    invoke-direct {v0, p1, p2, v1}, Lg2/g;-><init>(Ljava/util/ArrayList;Lz1/g;I)V

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, Lg2/f;->g:Lg2/c;

    .line 54
    .line 55
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    new-instance p2, LW0/i;

    .line 59
    .line 60
    invoke-direct {p2}, LW0/i;-><init>()V

    .line 61
    .line 62
    .line 63
    sget-object v1, Lio/flutter/plugins/firebase/core/FlutterFirebasePlugin;->cachedThreadPool:Ljava/util/concurrent/ExecutorService;

    .line 64
    .line 65
    new-instance v2, Lg2/a;

    .line 66
    .line 67
    const/4 v3, 0x1

    .line 68
    invoke-direct {v2, p1, p2, v3}, Lg2/a;-><init>(Lg2/c;LW0/i;I)V

    .line 69
    .line 70
    .line 71
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 72
    .line 73
    .line 74
    invoke-static {p2, v0}, Lg2/c;->e(LW0/i;Lg2/g;)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :pswitch_1
    new-instance v0, Ljava/util/ArrayList;

    .line 79
    .line 80
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 81
    .line 82
    .line 83
    check-cast p1, Ljava/util/ArrayList;

    .line 84
    .line 85
    const/4 v1, 0x0

    .line 86
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    check-cast v1, Ljava/lang/String;

    .line 91
    .line 92
    const/4 v2, 0x1

    .line 93
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    check-cast p1, Lg2/k;

    .line 98
    .line 99
    new-instance v2, Lg2/g;

    .line 100
    .line 101
    const/4 v3, 0x3

    .line 102
    invoke-direct {v2, v0, p2, v3}, Lg2/g;-><init>(Ljava/util/ArrayList;Lz1/g;I)V

    .line 103
    .line 104
    .line 105
    iget-object p2, p0, Lg2/f;->g:Lg2/c;

    .line 106
    .line 107
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 108
    .line 109
    .line 110
    new-instance v0, LW0/i;

    .line 111
    .line 112
    invoke-direct {v0}, LW0/i;-><init>()V

    .line 113
    .line 114
    .line 115
    sget-object v3, Lio/flutter/plugins/firebase/core/FlutterFirebasePlugin;->cachedThreadPool:Ljava/util/concurrent/ExecutorService;

    .line 116
    .line 117
    new-instance v4, LM1/b;

    .line 118
    .line 119
    invoke-direct {v4, p2, p1, v1, v0}, LM1/b;-><init>(Lg2/c;Lg2/k;Ljava/lang/String;LW0/i;)V

    .line 120
    .line 121
    .line 122
    invoke-interface {v3, v4}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 123
    .line 124
    .line 125
    invoke-static {v0, v2}, Lg2/c;->e(LW0/i;Lg2/g;)V

    .line 126
    .line 127
    .line 128
    return-void

    .line 129
    :pswitch_2
    new-instance v0, Ljava/util/ArrayList;

    .line 130
    .line 131
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 132
    .line 133
    .line 134
    check-cast p1, Ljava/util/ArrayList;

    .line 135
    .line 136
    const/4 v1, 0x0

    .line 137
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    check-cast p1, Ljava/lang/String;

    .line 142
    .line 143
    new-instance v1, Lg2/g;

    .line 144
    .line 145
    const/4 v2, 0x2

    .line 146
    invoke-direct {v1, v0, p2, v2}, Lg2/g;-><init>(Ljava/util/ArrayList;Lz1/g;I)V

    .line 147
    .line 148
    .line 149
    iget-object p2, p0, Lg2/f;->g:Lg2/c;

    .line 150
    .line 151
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 152
    .line 153
    .line 154
    new-instance p2, LW0/i;

    .line 155
    .line 156
    invoke-direct {p2}, LW0/i;-><init>()V

    .line 157
    .line 158
    .line 159
    sget-object v0, Lio/flutter/plugins/firebase/core/FlutterFirebasePlugin;->cachedThreadPool:Ljava/util/concurrent/ExecutorService;

    .line 160
    .line 161
    new-instance v2, LI1/m;

    .line 162
    .line 163
    const/4 v3, 0x4

    .line 164
    invoke-direct {v2, p1, v3, p2}, LI1/m;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    invoke-interface {v0, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 168
    .line 169
    .line 170
    invoke-static {p2, v1}, Lg2/c;->e(LW0/i;Lg2/g;)V

    .line 171
    .line 172
    .line 173
    return-void

    .line 174
    :pswitch_3
    new-instance v0, Ljava/util/ArrayList;

    .line 175
    .line 176
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 177
    .line 178
    .line 179
    check-cast p1, Ljava/util/ArrayList;

    .line 180
    .line 181
    const/4 v1, 0x0

    .line 182
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    check-cast v1, Ljava/lang/String;

    .line 187
    .line 188
    const/4 v2, 0x1

    .line 189
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    check-cast p1, Ljava/lang/Boolean;

    .line 194
    .line 195
    new-instance v2, Lg2/g;

    .line 196
    .line 197
    const/4 v3, 0x1

    .line 198
    invoke-direct {v2, v0, p2, v3}, Lg2/g;-><init>(Ljava/util/ArrayList;Lz1/g;I)V

    .line 199
    .line 200
    .line 201
    iget-object p2, p0, Lg2/f;->g:Lg2/c;

    .line 202
    .line 203
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 204
    .line 205
    .line 206
    new-instance p2, LW0/i;

    .line 207
    .line 208
    invoke-direct {p2}, LW0/i;-><init>()V

    .line 209
    .line 210
    .line 211
    sget-object v0, Lio/flutter/plugins/firebase/core/FlutterFirebasePlugin;->cachedThreadPool:Ljava/util/concurrent/ExecutorService;

    .line 212
    .line 213
    new-instance v3, Lg2/b;

    .line 214
    .line 215
    const/4 v4, 0x1

    .line 216
    invoke-direct {v3, v1, p1, p2, v4}, Lg2/b;-><init>(Ljava/lang/String;Ljava/lang/Boolean;LW0/i;I)V

    .line 217
    .line 218
    .line 219
    invoke-interface {v0, v3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 220
    .line 221
    .line 222
    invoke-static {p2, v2}, Lg2/c;->e(LW0/i;Lg2/g;)V

    .line 223
    .line 224
    .line 225
    return-void

    .line 226
    :pswitch_4
    new-instance v0, Ljava/util/ArrayList;

    .line 227
    .line 228
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 229
    .line 230
    .line 231
    check-cast p1, Ljava/util/ArrayList;

    .line 232
    .line 233
    const/4 v1, 0x0

    .line 234
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    check-cast v1, Ljava/lang/String;

    .line 239
    .line 240
    const/4 v2, 0x1

    .line 241
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object p1

    .line 245
    check-cast p1, Ljava/lang/Boolean;

    .line 246
    .line 247
    new-instance v2, Lg2/g;

    .line 248
    .line 249
    const/4 v3, 0x0

    .line 250
    invoke-direct {v2, v0, p2, v3}, Lg2/g;-><init>(Ljava/util/ArrayList;Lz1/g;I)V

    .line 251
    .line 252
    .line 253
    iget-object p2, p0, Lg2/f;->g:Lg2/c;

    .line 254
    .line 255
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 256
    .line 257
    .line 258
    new-instance p2, LW0/i;

    .line 259
    .line 260
    invoke-direct {p2}, LW0/i;-><init>()V

    .line 261
    .line 262
    .line 263
    sget-object v0, Lio/flutter/plugins/firebase/core/FlutterFirebasePlugin;->cachedThreadPool:Ljava/util/concurrent/ExecutorService;

    .line 264
    .line 265
    new-instance v3, Lg2/b;

    .line 266
    .line 267
    const/4 v4, 0x0

    .line 268
    invoke-direct {v3, v1, p1, p2, v4}, Lg2/b;-><init>(Ljava/lang/String;Ljava/lang/Boolean;LW0/i;I)V

    .line 269
    .line 270
    .line 271
    invoke-interface {v0, v3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 272
    .line 273
    .line 274
    invoke-static {p2, v2}, Lg2/c;->e(LW0/i;Lg2/g;)V

    .line 275
    .line 276
    .line 277
    return-void

    .line 278
    nop

    .line 279
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
