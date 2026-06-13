.class public Lcom/google/firebase/concurrent/ExecutorsRegistrar;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/firebase/components/ComponentRegistrar;


# static fields
.field public static final a:Lp1/l;

.field public static final b:Lp1/l;

.field public static final c:Lp1/l;

.field public static final d:Lp1/l;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lp1/l;

    .line 2
    .line 3
    new-instance v1, Lp1/d;

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    invoke-direct {v1, v2}, Lp1/d;-><init>(I)V

    .line 7
    .line 8
    .line 9
    invoke-direct {v0, v1}, Lp1/l;-><init>(LB1/a;)V

    .line 10
    .line 11
    .line 12
    sput-object v0, Lcom/google/firebase/concurrent/ExecutorsRegistrar;->a:Lp1/l;

    .line 13
    .line 14
    new-instance v0, Lp1/l;

    .line 15
    .line 16
    new-instance v1, Lp1/d;

    .line 17
    .line 18
    const/4 v2, 0x3

    .line 19
    invoke-direct {v1, v2}, Lp1/d;-><init>(I)V

    .line 20
    .line 21
    .line 22
    invoke-direct {v0, v1}, Lp1/l;-><init>(LB1/a;)V

    .line 23
    .line 24
    .line 25
    sput-object v0, Lcom/google/firebase/concurrent/ExecutorsRegistrar;->b:Lp1/l;

    .line 26
    .line 27
    new-instance v0, Lp1/l;

    .line 28
    .line 29
    new-instance v1, Lp1/d;

    .line 30
    .line 31
    const/4 v2, 0x4

    .line 32
    invoke-direct {v1, v2}, Lp1/d;-><init>(I)V

    .line 33
    .line 34
    .line 35
    invoke-direct {v0, v1}, Lp1/l;-><init>(LB1/a;)V

    .line 36
    .line 37
    .line 38
    sput-object v0, Lcom/google/firebase/concurrent/ExecutorsRegistrar;->c:Lp1/l;

    .line 39
    .line 40
    new-instance v0, Lp1/l;

    .line 41
    .line 42
    new-instance v1, Lp1/d;

    .line 43
    .line 44
    const/4 v2, 0x5

    .line 45
    invoke-direct {v1, v2}, Lp1/d;-><init>(I)V

    .line 46
    .line 47
    .line 48
    invoke-direct {v0, v1}, Lp1/l;-><init>(LB1/a;)V

    .line 49
    .line 50
    .line 51
    sput-object v0, Lcom/google/firebase/concurrent/ExecutorsRegistrar;->d:Lp1/l;

    .line 52
    .line 53
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final getComponents()Ljava/util/List;
    .locals 24

    .line 1
    new-instance v0, Lp1/p;

    .line 2
    .line 3
    const-class v1, Lo1/a;

    .line 4
    .line 5
    const-class v2, Ljava/util/concurrent/ScheduledExecutorService;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lp1/p;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    new-instance v3, Lp1/p;

    .line 11
    .line 12
    const-class v4, Ljava/util/concurrent/ExecutorService;

    .line 13
    .line 14
    invoke-direct {v3, v1, v4}, Lp1/p;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 15
    .line 16
    .line 17
    new-instance v5, Lp1/p;

    .line 18
    .line 19
    const-class v6, Ljava/util/concurrent/Executor;

    .line 20
    .line 21
    invoke-direct {v5, v1, v6}, Lp1/p;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 22
    .line 23
    .line 24
    filled-new-array {v3, v5}, [Lp1/p;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v3, Ljava/util/HashSet;

    .line 29
    .line 30
    invoke-direct {v3}, Ljava/util/HashSet;-><init>()V

    .line 31
    .line 32
    .line 33
    new-instance v5, Ljava/util/HashSet;

    .line 34
    .line 35
    invoke-direct {v5}, Ljava/util/HashSet;-><init>()V

    .line 36
    .line 37
    .line 38
    new-instance v14, Ljava/util/HashSet;

    .line 39
    .line 40
    invoke-direct {v14}, Ljava/util/HashSet;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v3, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    array-length v0, v1

    .line 47
    const/4 v12, 0x0

    .line 48
    move v7, v12

    .line 49
    :goto_0
    const-string v15, "Null interface"

    .line 50
    .line 51
    if-ge v7, v0, :cond_0

    .line 52
    .line 53
    aget-object v8, v1, v7

    .line 54
    .line 55
    invoke-static {v8, v15}, La/a;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    add-int/lit8 v7, v7, 0x1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    invoke-static {v3, v1}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    new-instance v13, Lm2/N;

    .line 65
    .line 66
    const/4 v0, 0x7

    .line 67
    invoke-direct {v13, v0}, Lm2/N;-><init>(I)V

    .line 68
    .line 69
    .line 70
    new-instance v0, Lp1/a;

    .line 71
    .line 72
    new-instance v9, Ljava/util/HashSet;

    .line 73
    .line 74
    invoke-direct {v9, v3}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 75
    .line 76
    .line 77
    new-instance v10, Ljava/util/HashSet;

    .line 78
    .line 79
    invoke-direct {v10, v5}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 80
    .line 81
    .line 82
    const/4 v8, 0x0

    .line 83
    move-object v7, v0

    .line 84
    move v11, v12

    .line 85
    invoke-direct/range {v7 .. v14}, Lp1/a;-><init>(Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;IILp1/c;Ljava/util/Set;)V

    .line 86
    .line 87
    .line 88
    new-instance v1, Lp1/p;

    .line 89
    .line 90
    const-class v3, Lo1/b;

    .line 91
    .line 92
    invoke-direct {v1, v3, v2}, Lp1/p;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 93
    .line 94
    .line 95
    new-instance v5, Lp1/p;

    .line 96
    .line 97
    invoke-direct {v5, v3, v4}, Lp1/p;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 98
    .line 99
    .line 100
    new-instance v7, Lp1/p;

    .line 101
    .line 102
    invoke-direct {v7, v3, v6}, Lp1/p;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 103
    .line 104
    .line 105
    filled-new-array {v5, v7}, [Lp1/p;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    new-instance v5, Ljava/util/HashSet;

    .line 110
    .line 111
    invoke-direct {v5}, Ljava/util/HashSet;-><init>()V

    .line 112
    .line 113
    .line 114
    new-instance v7, Ljava/util/HashSet;

    .line 115
    .line 116
    invoke-direct {v7}, Ljava/util/HashSet;-><init>()V

    .line 117
    .line 118
    .line 119
    new-instance v23, Ljava/util/HashSet;

    .line 120
    .line 121
    invoke-direct/range {v23 .. v23}, Ljava/util/HashSet;-><init>()V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v5, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    array-length v1, v3

    .line 128
    const/16 v21, 0x0

    .line 129
    .line 130
    move/from16 v8, v21

    .line 131
    .line 132
    :goto_1
    if-ge v8, v1, :cond_1

    .line 133
    .line 134
    aget-object v9, v3, v8

    .line 135
    .line 136
    invoke-static {v9, v15}, La/a;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    add-int/lit8 v8, v8, 0x1

    .line 140
    .line 141
    goto :goto_1

    .line 142
    :cond_1
    invoke-static {v5, v3}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    new-instance v1, Lm2/N;

    .line 146
    .line 147
    const/16 v3, 0x8

    .line 148
    .line 149
    invoke-direct {v1, v3}, Lm2/N;-><init>(I)V

    .line 150
    .line 151
    .line 152
    new-instance v3, Lp1/a;

    .line 153
    .line 154
    new-instance v8, Ljava/util/HashSet;

    .line 155
    .line 156
    invoke-direct {v8, v5}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 157
    .line 158
    .line 159
    new-instance v5, Ljava/util/HashSet;

    .line 160
    .line 161
    invoke-direct {v5, v7}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 162
    .line 163
    .line 164
    const/16 v17, 0x0

    .line 165
    .line 166
    move-object/from16 v16, v3

    .line 167
    .line 168
    move-object/from16 v18, v8

    .line 169
    .line 170
    move-object/from16 v19, v5

    .line 171
    .line 172
    move/from16 v20, v21

    .line 173
    .line 174
    move-object/from16 v22, v1

    .line 175
    .line 176
    invoke-direct/range {v16 .. v23}, Lp1/a;-><init>(Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;IILp1/c;Ljava/util/Set;)V

    .line 177
    .line 178
    .line 179
    new-instance v1, Lp1/p;

    .line 180
    .line 181
    const-class v5, Lo1/c;

    .line 182
    .line 183
    invoke-direct {v1, v5, v2}, Lp1/p;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 184
    .line 185
    .line 186
    new-instance v2, Lp1/p;

    .line 187
    .line 188
    invoke-direct {v2, v5, v4}, Lp1/p;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 189
    .line 190
    .line 191
    new-instance v4, Lp1/p;

    .line 192
    .line 193
    invoke-direct {v4, v5, v6}, Lp1/p;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 194
    .line 195
    .line 196
    filled-new-array {v2, v4}, [Lp1/p;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    new-instance v4, Ljava/util/HashSet;

    .line 201
    .line 202
    invoke-direct {v4}, Ljava/util/HashSet;-><init>()V

    .line 203
    .line 204
    .line 205
    new-instance v5, Ljava/util/HashSet;

    .line 206
    .line 207
    invoke-direct {v5}, Ljava/util/HashSet;-><init>()V

    .line 208
    .line 209
    .line 210
    new-instance v14, Ljava/util/HashSet;

    .line 211
    .line 212
    invoke-direct {v14}, Ljava/util/HashSet;-><init>()V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v4, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    array-length v1, v2

    .line 219
    const/4 v12, 0x0

    .line 220
    move v7, v12

    .line 221
    :goto_2
    if-ge v7, v1, :cond_2

    .line 222
    .line 223
    aget-object v8, v2, v7

    .line 224
    .line 225
    invoke-static {v8, v15}, La/a;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    add-int/lit8 v7, v7, 0x1

    .line 229
    .line 230
    goto :goto_2

    .line 231
    :cond_2
    invoke-static {v4, v2}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    new-instance v13, Lm2/N;

    .line 235
    .line 236
    const/16 v1, 0x9

    .line 237
    .line 238
    invoke-direct {v13, v1}, Lm2/N;-><init>(I)V

    .line 239
    .line 240
    .line 241
    new-instance v1, Lp1/a;

    .line 242
    .line 243
    new-instance v9, Ljava/util/HashSet;

    .line 244
    .line 245
    invoke-direct {v9, v4}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 246
    .line 247
    .line 248
    new-instance v10, Ljava/util/HashSet;

    .line 249
    .line 250
    invoke-direct {v10, v5}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 251
    .line 252
    .line 253
    const/4 v8, 0x0

    .line 254
    move-object v7, v1

    .line 255
    move v11, v12

    .line 256
    invoke-direct/range {v7 .. v14}, Lp1/a;-><init>(Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;IILp1/c;Ljava/util/Set;)V

    .line 257
    .line 258
    .line 259
    new-instance v2, Lp1/p;

    .line 260
    .line 261
    const-class v4, Lo1/d;

    .line 262
    .line 263
    invoke-direct {v2, v4, v6}, Lp1/p;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 264
    .line 265
    .line 266
    invoke-static {v2}, Lp1/a;->b(Lp1/p;)La2/d;

    .line 267
    .line 268
    .line 269
    move-result-object v2

    .line 270
    new-instance v4, Lm2/N;

    .line 271
    .line 272
    const/16 v5, 0xa

    .line 273
    .line 274
    invoke-direct {v4, v5}, Lm2/N;-><init>(I)V

    .line 275
    .line 276
    .line 277
    iput-object v4, v2, La2/d;->f:Ljava/lang/Object;

    .line 278
    .line 279
    invoke-virtual {v2}, La2/d;->b()Lp1/a;

    .line 280
    .line 281
    .line 282
    move-result-object v2

    .line 283
    filled-new-array {v0, v3, v1, v2}, [Lp1/a;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 288
    .line 289
    .line 290
    move-result-object v0

    .line 291
    return-object v0
.end method
