.class public final Lcom/google/crypto/tink/shaded/protobuf/T;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/crypto/tink/shaded/protobuf/c0;


# static fields
.field public static final o:[I

.field public static final p:Lsun/misc/Unsafe;


# instance fields
.field public final a:[I

.field public final b:[Ljava/lang/Object;

.field public final c:I

.field public final d:I

.field public final e:Lcom/google/crypto/tink/shaded/protobuf/a;

.field public final f:Z

.field public final g:Z

.field public final h:[I

.field public final i:I

.field public final j:I

.field public final k:Lcom/google/crypto/tink/shaded/protobuf/V;

.field public final l:Lcom/google/crypto/tink/shaded/protobuf/I;

.field public final m:Lcom/google/crypto/tink/shaded/protobuf/g0;

.field public final n:Lcom/google/crypto/tink/shaded/protobuf/N;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [I

    .line 3
    .line 4
    sput-object v0, Lcom/google/crypto/tink/shaded/protobuf/T;->o:[I

    .line 5
    .line 6
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/o0;->m()Lsun/misc/Unsafe;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Lcom/google/crypto/tink/shaded/protobuf/T;->p:Lsun/misc/Unsafe;

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>([I[Ljava/lang/Object;IILcom/google/crypto/tink/shaded/protobuf/a;Z[IIILcom/google/crypto/tink/shaded/protobuf/V;Lcom/google/crypto/tink/shaded/protobuf/I;Lcom/google/crypto/tink/shaded/protobuf/g0;Lcom/google/crypto/tink/shaded/protobuf/p;Lcom/google/crypto/tink/shaded/protobuf/N;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 3
    iput-object p2, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->b:[Ljava/lang/Object;

    .line 4
    iput p3, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->c:I

    .line 5
    iput p4, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->d:I

    .line 6
    instance-of p1, p5, Lcom/google/crypto/tink/shaded/protobuf/w;

    iput-boolean p1, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->f:Z

    .line 7
    iput-boolean p6, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->g:Z

    .line 8
    iput-object p7, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->h:[I

    .line 9
    iput p8, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->i:I

    .line 10
    iput p9, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->j:I

    .line 11
    iput-object p10, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->k:Lcom/google/crypto/tink/shaded/protobuf/V;

    .line 12
    iput-object p11, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->l:Lcom/google/crypto/tink/shaded/protobuf/I;

    .line 13
    iput-object p12, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->m:Lcom/google/crypto/tink/shaded/protobuf/g0;

    .line 14
    iput-object p5, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->e:Lcom/google/crypto/tink/shaded/protobuf/a;

    .line 15
    iput-object p14, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->n:Lcom/google/crypto/tink/shaded/protobuf/N;

    return-void
.end method

.method public static C(Lcom/google/crypto/tink/shaded/protobuf/b0;Lcom/google/crypto/tink/shaded/protobuf/V;Lcom/google/crypto/tink/shaded/protobuf/I;Lcom/google/crypto/tink/shaded/protobuf/g0;Lcom/google/crypto/tink/shaded/protobuf/p;Lcom/google/crypto/tink/shaded/protobuf/N;)Lcom/google/crypto/tink/shaded/protobuf/T;
    .locals 1

    .line 1
    instance-of v0, p0, Lcom/google/crypto/tink/shaded/protobuf/b0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static/range {p0 .. p5}, Lcom/google/crypto/tink/shaded/protobuf/T;->D(Lcom/google/crypto/tink/shaded/protobuf/b0;Lcom/google/crypto/tink/shaded/protobuf/V;Lcom/google/crypto/tink/shaded/protobuf/I;Lcom/google/crypto/tink/shaded/protobuf/g0;Lcom/google/crypto/tink/shaded/protobuf/p;Lcom/google/crypto/tink/shaded/protobuf/N;)Lcom/google/crypto/tink/shaded/protobuf/T;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    new-instance p0, Ljava/lang/ClassCastException;

    .line 14
    .line 15
    invoke-direct {p0}, Ljava/lang/ClassCastException;-><init>()V

    .line 16
    .line 17
    .line 18
    throw p0
.end method

.method public static D(Lcom/google/crypto/tink/shaded/protobuf/b0;Lcom/google/crypto/tink/shaded/protobuf/V;Lcom/google/crypto/tink/shaded/protobuf/I;Lcom/google/crypto/tink/shaded/protobuf/g0;Lcom/google/crypto/tink/shaded/protobuf/p;Lcom/google/crypto/tink/shaded/protobuf/N;)Lcom/google/crypto/tink/shaded/protobuf/T;
    .locals 34

    .line 1
    invoke-virtual/range {p0 .. p0}, Lcom/google/crypto/tink/shaded/protobuf/b0;->d()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    const/4 v2, 0x0

    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v10, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v10, v2

    .line 12
    :goto_0
    invoke-virtual/range {p0 .. p0}, Lcom/google/crypto/tink/shaded/protobuf/b0;->c()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    const v6, 0xd800

    .line 25
    .line 26
    .line 27
    if-lt v5, v6, :cond_1

    .line 28
    .line 29
    const/4 v5, 0x1

    .line 30
    :goto_1
    add-int/lit8 v7, v5, 0x1

    .line 31
    .line 32
    invoke-virtual {v0, v5}, Ljava/lang/String;->charAt(I)C

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    if-lt v5, v6, :cond_2

    .line 37
    .line 38
    move v5, v7

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const/4 v7, 0x1

    .line 41
    :cond_2
    add-int/lit8 v5, v7, 0x1

    .line 42
    .line 43
    invoke-virtual {v0, v7}, Ljava/lang/String;->charAt(I)C

    .line 44
    .line 45
    .line 46
    move-result v7

    .line 47
    if-lt v7, v6, :cond_4

    .line 48
    .line 49
    and-int/lit16 v7, v7, 0x1fff

    .line 50
    .line 51
    const/16 v9, 0xd

    .line 52
    .line 53
    :goto_2
    add-int/lit8 v11, v5, 0x1

    .line 54
    .line 55
    invoke-virtual {v0, v5}, Ljava/lang/String;->charAt(I)C

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    if-lt v5, v6, :cond_3

    .line 60
    .line 61
    and-int/lit16 v5, v5, 0x1fff

    .line 62
    .line 63
    shl-int/2addr v5, v9

    .line 64
    or-int/2addr v7, v5

    .line 65
    add-int/lit8 v9, v9, 0xd

    .line 66
    .line 67
    move v5, v11

    .line 68
    goto :goto_2

    .line 69
    :cond_3
    shl-int/2addr v5, v9

    .line 70
    or-int/2addr v7, v5

    .line 71
    move v5, v11

    .line 72
    :cond_4
    if-nez v7, :cond_5

    .line 73
    .line 74
    sget-object v7, Lcom/google/crypto/tink/shaded/protobuf/T;->o:[I

    .line 75
    .line 76
    move v9, v2

    .line 77
    move v11, v9

    .line 78
    move v13, v11

    .line 79
    move v14, v13

    .line 80
    move v15, v14

    .line 81
    move-object v12, v7

    .line 82
    move v7, v15

    .line 83
    goto/16 :goto_b

    .line 84
    .line 85
    :cond_5
    add-int/lit8 v7, v5, 0x1

    .line 86
    .line 87
    invoke-virtual {v0, v5}, Ljava/lang/String;->charAt(I)C

    .line 88
    .line 89
    .line 90
    move-result v5

    .line 91
    if-lt v5, v6, :cond_7

    .line 92
    .line 93
    and-int/lit16 v5, v5, 0x1fff

    .line 94
    .line 95
    const/16 v9, 0xd

    .line 96
    .line 97
    :goto_3
    add-int/lit8 v11, v7, 0x1

    .line 98
    .line 99
    invoke-virtual {v0, v7}, Ljava/lang/String;->charAt(I)C

    .line 100
    .line 101
    .line 102
    move-result v7

    .line 103
    if-lt v7, v6, :cond_6

    .line 104
    .line 105
    and-int/lit16 v7, v7, 0x1fff

    .line 106
    .line 107
    shl-int/2addr v7, v9

    .line 108
    or-int/2addr v5, v7

    .line 109
    add-int/lit8 v9, v9, 0xd

    .line 110
    .line 111
    move v7, v11

    .line 112
    goto :goto_3

    .line 113
    :cond_6
    shl-int/2addr v7, v9

    .line 114
    or-int/2addr v5, v7

    .line 115
    move v7, v11

    .line 116
    :cond_7
    add-int/lit8 v9, v7, 0x1

    .line 117
    .line 118
    invoke-virtual {v0, v7}, Ljava/lang/String;->charAt(I)C

    .line 119
    .line 120
    .line 121
    move-result v7

    .line 122
    if-lt v7, v6, :cond_9

    .line 123
    .line 124
    and-int/lit16 v7, v7, 0x1fff

    .line 125
    .line 126
    const/16 v11, 0xd

    .line 127
    .line 128
    :goto_4
    add-int/lit8 v12, v9, 0x1

    .line 129
    .line 130
    invoke-virtual {v0, v9}, Ljava/lang/String;->charAt(I)C

    .line 131
    .line 132
    .line 133
    move-result v9

    .line 134
    if-lt v9, v6, :cond_8

    .line 135
    .line 136
    and-int/lit16 v9, v9, 0x1fff

    .line 137
    .line 138
    shl-int/2addr v9, v11

    .line 139
    or-int/2addr v7, v9

    .line 140
    add-int/lit8 v11, v11, 0xd

    .line 141
    .line 142
    move v9, v12

    .line 143
    goto :goto_4

    .line 144
    :cond_8
    shl-int/2addr v9, v11

    .line 145
    or-int/2addr v7, v9

    .line 146
    move v9, v12

    .line 147
    :cond_9
    add-int/lit8 v11, v9, 0x1

    .line 148
    .line 149
    invoke-virtual {v0, v9}, Ljava/lang/String;->charAt(I)C

    .line 150
    .line 151
    .line 152
    move-result v9

    .line 153
    if-lt v9, v6, :cond_b

    .line 154
    .line 155
    and-int/lit16 v9, v9, 0x1fff

    .line 156
    .line 157
    const/16 v12, 0xd

    .line 158
    .line 159
    :goto_5
    add-int/lit8 v13, v11, 0x1

    .line 160
    .line 161
    invoke-virtual {v0, v11}, Ljava/lang/String;->charAt(I)C

    .line 162
    .line 163
    .line 164
    move-result v11

    .line 165
    if-lt v11, v6, :cond_a

    .line 166
    .line 167
    and-int/lit16 v11, v11, 0x1fff

    .line 168
    .line 169
    shl-int/2addr v11, v12

    .line 170
    or-int/2addr v9, v11

    .line 171
    add-int/lit8 v12, v12, 0xd

    .line 172
    .line 173
    move v11, v13

    .line 174
    goto :goto_5

    .line 175
    :cond_a
    shl-int/2addr v11, v12

    .line 176
    or-int/2addr v9, v11

    .line 177
    move v11, v13

    .line 178
    :cond_b
    add-int/lit8 v12, v11, 0x1

    .line 179
    .line 180
    invoke-virtual {v0, v11}, Ljava/lang/String;->charAt(I)C

    .line 181
    .line 182
    .line 183
    move-result v11

    .line 184
    if-lt v11, v6, :cond_d

    .line 185
    .line 186
    and-int/lit16 v11, v11, 0x1fff

    .line 187
    .line 188
    const/16 v13, 0xd

    .line 189
    .line 190
    :goto_6
    add-int/lit8 v14, v12, 0x1

    .line 191
    .line 192
    invoke-virtual {v0, v12}, Ljava/lang/String;->charAt(I)C

    .line 193
    .line 194
    .line 195
    move-result v12

    .line 196
    if-lt v12, v6, :cond_c

    .line 197
    .line 198
    and-int/lit16 v12, v12, 0x1fff

    .line 199
    .line 200
    shl-int/2addr v12, v13

    .line 201
    or-int/2addr v11, v12

    .line 202
    add-int/lit8 v13, v13, 0xd

    .line 203
    .line 204
    move v12, v14

    .line 205
    goto :goto_6

    .line 206
    :cond_c
    shl-int/2addr v12, v13

    .line 207
    or-int/2addr v11, v12

    .line 208
    move v12, v14

    .line 209
    :cond_d
    add-int/lit8 v13, v12, 0x1

    .line 210
    .line 211
    invoke-virtual {v0, v12}, Ljava/lang/String;->charAt(I)C

    .line 212
    .line 213
    .line 214
    move-result v12

    .line 215
    if-lt v12, v6, :cond_f

    .line 216
    .line 217
    and-int/lit16 v12, v12, 0x1fff

    .line 218
    .line 219
    const/16 v14, 0xd

    .line 220
    .line 221
    :goto_7
    add-int/lit8 v15, v13, 0x1

    .line 222
    .line 223
    invoke-virtual {v0, v13}, Ljava/lang/String;->charAt(I)C

    .line 224
    .line 225
    .line 226
    move-result v13

    .line 227
    if-lt v13, v6, :cond_e

    .line 228
    .line 229
    and-int/lit16 v13, v13, 0x1fff

    .line 230
    .line 231
    shl-int/2addr v13, v14

    .line 232
    or-int/2addr v12, v13

    .line 233
    add-int/lit8 v14, v14, 0xd

    .line 234
    .line 235
    move v13, v15

    .line 236
    goto :goto_7

    .line 237
    :cond_e
    shl-int/2addr v13, v14

    .line 238
    or-int/2addr v12, v13

    .line 239
    move v13, v15

    .line 240
    :cond_f
    add-int/lit8 v14, v13, 0x1

    .line 241
    .line 242
    invoke-virtual {v0, v13}, Ljava/lang/String;->charAt(I)C

    .line 243
    .line 244
    .line 245
    move-result v13

    .line 246
    if-lt v13, v6, :cond_11

    .line 247
    .line 248
    and-int/lit16 v13, v13, 0x1fff

    .line 249
    .line 250
    const/16 v15, 0xd

    .line 251
    .line 252
    :goto_8
    add-int/lit8 v16, v14, 0x1

    .line 253
    .line 254
    invoke-virtual {v0, v14}, Ljava/lang/String;->charAt(I)C

    .line 255
    .line 256
    .line 257
    move-result v14

    .line 258
    if-lt v14, v6, :cond_10

    .line 259
    .line 260
    and-int/lit16 v14, v14, 0x1fff

    .line 261
    .line 262
    shl-int/2addr v14, v15

    .line 263
    or-int/2addr v13, v14

    .line 264
    add-int/lit8 v15, v15, 0xd

    .line 265
    .line 266
    move/from16 v14, v16

    .line 267
    .line 268
    goto :goto_8

    .line 269
    :cond_10
    shl-int/2addr v14, v15

    .line 270
    or-int/2addr v13, v14

    .line 271
    move/from16 v14, v16

    .line 272
    .line 273
    :cond_11
    add-int/lit8 v15, v14, 0x1

    .line 274
    .line 275
    invoke-virtual {v0, v14}, Ljava/lang/String;->charAt(I)C

    .line 276
    .line 277
    .line 278
    move-result v14

    .line 279
    if-lt v14, v6, :cond_13

    .line 280
    .line 281
    and-int/lit16 v14, v14, 0x1fff

    .line 282
    .line 283
    const/16 v16, 0xd

    .line 284
    .line 285
    :goto_9
    add-int/lit8 v17, v15, 0x1

    .line 286
    .line 287
    invoke-virtual {v0, v15}, Ljava/lang/String;->charAt(I)C

    .line 288
    .line 289
    .line 290
    move-result v15

    .line 291
    if-lt v15, v6, :cond_12

    .line 292
    .line 293
    and-int/lit16 v15, v15, 0x1fff

    .line 294
    .line 295
    shl-int v15, v15, v16

    .line 296
    .line 297
    or-int/2addr v14, v15

    .line 298
    add-int/lit8 v16, v16, 0xd

    .line 299
    .line 300
    move/from16 v15, v17

    .line 301
    .line 302
    goto :goto_9

    .line 303
    :cond_12
    shl-int v15, v15, v16

    .line 304
    .line 305
    or-int/2addr v14, v15

    .line 306
    move/from16 v15, v17

    .line 307
    .line 308
    :cond_13
    add-int/lit8 v16, v15, 0x1

    .line 309
    .line 310
    invoke-virtual {v0, v15}, Ljava/lang/String;->charAt(I)C

    .line 311
    .line 312
    .line 313
    move-result v15

    .line 314
    if-lt v15, v6, :cond_15

    .line 315
    .line 316
    and-int/lit16 v15, v15, 0x1fff

    .line 317
    .line 318
    move/from16 v2, v16

    .line 319
    .line 320
    const/16 v16, 0xd

    .line 321
    .line 322
    :goto_a
    add-int/lit8 v18, v2, 0x1

    .line 323
    .line 324
    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    .line 325
    .line 326
    .line 327
    move-result v2

    .line 328
    if-lt v2, v6, :cond_14

    .line 329
    .line 330
    and-int/lit16 v2, v2, 0x1fff

    .line 331
    .line 332
    shl-int v2, v2, v16

    .line 333
    .line 334
    or-int/2addr v15, v2

    .line 335
    add-int/lit8 v16, v16, 0xd

    .line 336
    .line 337
    move/from16 v2, v18

    .line 338
    .line 339
    goto :goto_a

    .line 340
    :cond_14
    shl-int v2, v2, v16

    .line 341
    .line 342
    or-int/2addr v15, v2

    .line 343
    move/from16 v16, v18

    .line 344
    .line 345
    :cond_15
    add-int v2, v15, v13

    .line 346
    .line 347
    add-int/2addr v2, v14

    .line 348
    new-array v2, v2, [I

    .line 349
    .line 350
    mul-int/lit8 v14, v5, 0x2

    .line 351
    .line 352
    add-int/2addr v14, v7

    .line 353
    move v7, v9

    .line 354
    move v9, v12

    .line 355
    move-object v12, v2

    .line 356
    move v2, v5

    .line 357
    move/from16 v5, v16

    .line 358
    .line 359
    :goto_b
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/T;->p:Lsun/misc/Unsafe;

    .line 360
    .line 361
    invoke-virtual/range {p0 .. p0}, Lcom/google/crypto/tink/shaded/protobuf/b0;->b()[Ljava/lang/Object;

    .line 362
    .line 363
    .line 364
    move-result-object v18

    .line 365
    invoke-virtual/range {p0 .. p0}, Lcom/google/crypto/tink/shaded/protobuf/b0;->a()Lcom/google/crypto/tink/shaded/protobuf/a;

    .line 366
    .line 367
    .line 368
    move-result-object v19

    .line 369
    invoke-virtual/range {v19 .. v19}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 370
    .line 371
    .line 372
    move-result-object v3

    .line 373
    mul-int/lit8 v6, v9, 0x3

    .line 374
    .line 375
    new-array v6, v6, [I

    .line 376
    .line 377
    mul-int/2addr v9, v1

    .line 378
    new-array v9, v9, [Ljava/lang/Object;

    .line 379
    .line 380
    add-int/2addr v13, v15

    .line 381
    move/from16 v24, v13

    .line 382
    .line 383
    move/from16 v23, v15

    .line 384
    .line 385
    const/16 v21, 0x0

    .line 386
    .line 387
    const/16 v22, 0x0

    .line 388
    .line 389
    :goto_c
    if-ge v5, v4, :cond_33

    .line 390
    .line 391
    add-int/lit8 v25, v5, 0x1

    .line 392
    .line 393
    invoke-virtual {v0, v5}, Ljava/lang/String;->charAt(I)C

    .line 394
    .line 395
    .line 396
    move-result v5

    .line 397
    const v1, 0xd800

    .line 398
    .line 399
    .line 400
    if-lt v5, v1, :cond_17

    .line 401
    .line 402
    and-int/lit16 v5, v5, 0x1fff

    .line 403
    .line 404
    move/from16 v1, v25

    .line 405
    .line 406
    const/16 v25, 0xd

    .line 407
    .line 408
    :goto_d
    add-int/lit8 v27, v1, 0x1

    .line 409
    .line 410
    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    .line 411
    .line 412
    .line 413
    move-result v1

    .line 414
    move/from16 v28, v4

    .line 415
    .line 416
    const v4, 0xd800

    .line 417
    .line 418
    .line 419
    if-lt v1, v4, :cond_16

    .line 420
    .line 421
    and-int/lit16 v1, v1, 0x1fff

    .line 422
    .line 423
    shl-int v1, v1, v25

    .line 424
    .line 425
    or-int/2addr v5, v1

    .line 426
    add-int/lit8 v25, v25, 0xd

    .line 427
    .line 428
    move/from16 v1, v27

    .line 429
    .line 430
    move/from16 v4, v28

    .line 431
    .line 432
    goto :goto_d

    .line 433
    :cond_16
    shl-int v1, v1, v25

    .line 434
    .line 435
    or-int/2addr v5, v1

    .line 436
    move/from16 v1, v27

    .line 437
    .line 438
    goto :goto_e

    .line 439
    :cond_17
    move/from16 v28, v4

    .line 440
    .line 441
    move/from16 v1, v25

    .line 442
    .line 443
    :goto_e
    add-int/lit8 v4, v1, 0x1

    .line 444
    .line 445
    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    .line 446
    .line 447
    .line 448
    move-result v1

    .line 449
    move/from16 v25, v4

    .line 450
    .line 451
    const v4, 0xd800

    .line 452
    .line 453
    .line 454
    if-lt v1, v4, :cond_19

    .line 455
    .line 456
    and-int/lit16 v1, v1, 0x1fff

    .line 457
    .line 458
    move/from16 v4, v25

    .line 459
    .line 460
    const/16 v25, 0xd

    .line 461
    .line 462
    :goto_f
    add-int/lit8 v27, v4, 0x1

    .line 463
    .line 464
    invoke-virtual {v0, v4}, Ljava/lang/String;->charAt(I)C

    .line 465
    .line 466
    .line 467
    move-result v4

    .line 468
    move/from16 v29, v13

    .line 469
    .line 470
    const v13, 0xd800

    .line 471
    .line 472
    .line 473
    if-lt v4, v13, :cond_18

    .line 474
    .line 475
    and-int/lit16 v4, v4, 0x1fff

    .line 476
    .line 477
    shl-int v4, v4, v25

    .line 478
    .line 479
    or-int/2addr v1, v4

    .line 480
    add-int/lit8 v25, v25, 0xd

    .line 481
    .line 482
    move/from16 v4, v27

    .line 483
    .line 484
    move/from16 v13, v29

    .line 485
    .line 486
    goto :goto_f

    .line 487
    :cond_18
    shl-int v4, v4, v25

    .line 488
    .line 489
    or-int/2addr v1, v4

    .line 490
    move/from16 v4, v27

    .line 491
    .line 492
    goto :goto_10

    .line 493
    :cond_19
    move/from16 v29, v13

    .line 494
    .line 495
    move/from16 v4, v25

    .line 496
    .line 497
    :goto_10
    and-int/lit16 v13, v1, 0xff

    .line 498
    .line 499
    move/from16 v25, v15

    .line 500
    .line 501
    and-int/lit16 v15, v1, 0x400

    .line 502
    .line 503
    if-eqz v15, :cond_1a

    .line 504
    .line 505
    add-int/lit8 v15, v21, 0x1

    .line 506
    .line 507
    aput v22, v12, v21

    .line 508
    .line 509
    move/from16 v21, v15

    .line 510
    .line 511
    :cond_1a
    const/16 v15, 0x33

    .line 512
    .line 513
    if-lt v13, v15, :cond_22

    .line 514
    .line 515
    add-int/lit8 v15, v4, 0x1

    .line 516
    .line 517
    invoke-virtual {v0, v4}, Ljava/lang/String;->charAt(I)C

    .line 518
    .line 519
    .line 520
    move-result v4

    .line 521
    move/from16 v27, v15

    .line 522
    .line 523
    const v15, 0xd800

    .line 524
    .line 525
    .line 526
    if-lt v4, v15, :cond_1c

    .line 527
    .line 528
    and-int/lit16 v4, v4, 0x1fff

    .line 529
    .line 530
    move/from16 v15, v27

    .line 531
    .line 532
    const/16 v27, 0xd

    .line 533
    .line 534
    :goto_11
    add-int/lit8 v31, v15, 0x1

    .line 535
    .line 536
    invoke-virtual {v0, v15}, Ljava/lang/String;->charAt(I)C

    .line 537
    .line 538
    .line 539
    move-result v15

    .line 540
    move/from16 v32, v11

    .line 541
    .line 542
    const v11, 0xd800

    .line 543
    .line 544
    .line 545
    if-lt v15, v11, :cond_1b

    .line 546
    .line 547
    and-int/lit16 v11, v15, 0x1fff

    .line 548
    .line 549
    shl-int v11, v11, v27

    .line 550
    .line 551
    or-int/2addr v4, v11

    .line 552
    add-int/lit8 v27, v27, 0xd

    .line 553
    .line 554
    move/from16 v15, v31

    .line 555
    .line 556
    move/from16 v11, v32

    .line 557
    .line 558
    goto :goto_11

    .line 559
    :cond_1b
    shl-int v11, v15, v27

    .line 560
    .line 561
    or-int/2addr v4, v11

    .line 562
    move/from16 v15, v31

    .line 563
    .line 564
    goto :goto_12

    .line 565
    :cond_1c
    move/from16 v32, v11

    .line 566
    .line 567
    move/from16 v15, v27

    .line 568
    .line 569
    :goto_12
    add-int/lit8 v11, v13, -0x33

    .line 570
    .line 571
    move/from16 v27, v15

    .line 572
    .line 573
    const/16 v15, 0x9

    .line 574
    .line 575
    if-eq v11, v15, :cond_1f

    .line 576
    .line 577
    const/16 v15, 0x11

    .line 578
    .line 579
    if-ne v11, v15, :cond_1d

    .line 580
    .line 581
    goto :goto_13

    .line 582
    :cond_1d
    const/16 v15, 0xc

    .line 583
    .line 584
    if-ne v11, v15, :cond_1e

    .line 585
    .line 586
    if-nez v10, :cond_1e

    .line 587
    .line 588
    div-int/lit8 v11, v22, 0x3

    .line 589
    .line 590
    const/4 v15, 0x2

    .line 591
    mul-int/2addr v11, v15

    .line 592
    const/4 v15, 0x1

    .line 593
    add-int/2addr v11, v15

    .line 594
    add-int/lit8 v15, v14, 0x1

    .line 595
    .line 596
    aget-object v14, v18, v14

    .line 597
    .line 598
    aput-object v14, v9, v11

    .line 599
    .line 600
    move v14, v15

    .line 601
    :cond_1e
    const/4 v15, 0x2

    .line 602
    goto :goto_14

    .line 603
    :cond_1f
    :goto_13
    div-int/lit8 v11, v22, 0x3

    .line 604
    .line 605
    const/4 v15, 0x2

    .line 606
    mul-int/2addr v11, v15

    .line 607
    const/16 v20, 0x1

    .line 608
    .line 609
    add-int/lit8 v11, v11, 0x1

    .line 610
    .line 611
    add-int/lit8 v26, v14, 0x1

    .line 612
    .line 613
    aget-object v14, v18, v14

    .line 614
    .line 615
    aput-object v14, v9, v11

    .line 616
    .line 617
    move/from16 v14, v26

    .line 618
    .line 619
    :goto_14
    mul-int/2addr v4, v15

    .line 620
    aget-object v11, v18, v4

    .line 621
    .line 622
    instance-of v15, v11, Ljava/lang/reflect/Field;

    .line 623
    .line 624
    if-eqz v15, :cond_20

    .line 625
    .line 626
    check-cast v11, Ljava/lang/reflect/Field;

    .line 627
    .line 628
    :goto_15
    move/from16 v30, v14

    .line 629
    .line 630
    goto :goto_16

    .line 631
    :cond_20
    check-cast v11, Ljava/lang/String;

    .line 632
    .line 633
    invoke-static {v3, v11}, Lcom/google/crypto/tink/shaded/protobuf/T;->Q(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 634
    .line 635
    .line 636
    move-result-object v11

    .line 637
    aput-object v11, v18, v4

    .line 638
    .line 639
    goto :goto_15

    .line 640
    :goto_16
    invoke-virtual {v8, v11}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 641
    .line 642
    .line 643
    move-result-wide v14

    .line 644
    long-to-int v11, v14

    .line 645
    add-int/lit8 v4, v4, 0x1

    .line 646
    .line 647
    aget-object v14, v18, v4

    .line 648
    .line 649
    instance-of v15, v14, Ljava/lang/reflect/Field;

    .line 650
    .line 651
    if-eqz v15, :cond_21

    .line 652
    .line 653
    check-cast v14, Ljava/lang/reflect/Field;

    .line 654
    .line 655
    goto :goto_17

    .line 656
    :cond_21
    check-cast v14, Ljava/lang/String;

    .line 657
    .line 658
    invoke-static {v3, v14}, Lcom/google/crypto/tink/shaded/protobuf/T;->Q(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 659
    .line 660
    .line 661
    move-result-object v14

    .line 662
    aput-object v14, v18, v4

    .line 663
    .line 664
    :goto_17
    invoke-virtual {v8, v14}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 665
    .line 666
    .line 667
    move-result-wide v14

    .line 668
    long-to-int v4, v14

    .line 669
    move v14, v4

    .line 670
    const/4 v4, 0x0

    .line 671
    const/16 v20, 0x1

    .line 672
    .line 673
    move/from16 v33, v27

    .line 674
    .line 675
    move/from16 v27, v7

    .line 676
    .line 677
    move/from16 v7, v30

    .line 678
    .line 679
    move/from16 v30, v33

    .line 680
    .line 681
    goto/16 :goto_23

    .line 682
    .line 683
    :cond_22
    move/from16 v32, v11

    .line 684
    .line 685
    add-int/lit8 v11, v14, 0x1

    .line 686
    .line 687
    aget-object v15, v18, v14

    .line 688
    .line 689
    check-cast v15, Ljava/lang/String;

    .line 690
    .line 691
    invoke-static {v3, v15}, Lcom/google/crypto/tink/shaded/protobuf/T;->Q(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 692
    .line 693
    .line 694
    move-result-object v15

    .line 695
    move/from16 v27, v7

    .line 696
    .line 697
    const/16 v7, 0x9

    .line 698
    .line 699
    if-eq v13, v7, :cond_23

    .line 700
    .line 701
    const/16 v7, 0x11

    .line 702
    .line 703
    if-ne v13, v7, :cond_24

    .line 704
    .line 705
    :cond_23
    const/16 v20, 0x1

    .line 706
    .line 707
    const/16 v26, 0x2

    .line 708
    .line 709
    goto/16 :goto_1c

    .line 710
    .line 711
    :cond_24
    const/16 v7, 0x1b

    .line 712
    .line 713
    if-eq v13, v7, :cond_25

    .line 714
    .line 715
    const/16 v7, 0x31

    .line 716
    .line 717
    if-ne v13, v7, :cond_26

    .line 718
    .line 719
    :cond_25
    const/16 v20, 0x1

    .line 720
    .line 721
    const/16 v26, 0x2

    .line 722
    .line 723
    goto :goto_1b

    .line 724
    :cond_26
    const/16 v7, 0xc

    .line 725
    .line 726
    if-eq v13, v7, :cond_2a

    .line 727
    .line 728
    const/16 v7, 0x1e

    .line 729
    .line 730
    if-eq v13, v7, :cond_2a

    .line 731
    .line 732
    const/16 v7, 0x2c

    .line 733
    .line 734
    if-ne v13, v7, :cond_27

    .line 735
    .line 736
    goto :goto_19

    .line 737
    :cond_27
    const/16 v7, 0x32

    .line 738
    .line 739
    if-ne v13, v7, :cond_28

    .line 740
    .line 741
    add-int/lit8 v7, v23, 0x1

    .line 742
    .line 743
    aput v22, v12, v23

    .line 744
    .line 745
    div-int/lit8 v23, v22, 0x3

    .line 746
    .line 747
    const/16 v26, 0x2

    .line 748
    .line 749
    mul-int/lit8 v23, v23, 0x2

    .line 750
    .line 751
    add-int/lit8 v30, v14, 0x2

    .line 752
    .line 753
    aget-object v11, v18, v11

    .line 754
    .line 755
    aput-object v11, v9, v23

    .line 756
    .line 757
    and-int/lit16 v11, v1, 0x800

    .line 758
    .line 759
    if-eqz v11, :cond_29

    .line 760
    .line 761
    add-int/lit8 v23, v23, 0x1

    .line 762
    .line 763
    add-int/lit8 v11, v14, 0x3

    .line 764
    .line 765
    aget-object v14, v18, v30

    .line 766
    .line 767
    aput-object v14, v9, v23

    .line 768
    .line 769
    move/from16 v23, v7

    .line 770
    .line 771
    :cond_28
    :goto_18
    const/16 v20, 0x1

    .line 772
    .line 773
    goto :goto_1d

    .line 774
    :cond_29
    move/from16 v23, v7

    .line 775
    .line 776
    move/from16 v11, v30

    .line 777
    .line 778
    goto :goto_18

    .line 779
    :cond_2a
    :goto_19
    if-nez v10, :cond_2b

    .line 780
    .line 781
    div-int/lit8 v7, v22, 0x3

    .line 782
    .line 783
    const/16 v26, 0x2

    .line 784
    .line 785
    mul-int/lit8 v7, v7, 0x2

    .line 786
    .line 787
    const/16 v20, 0x1

    .line 788
    .line 789
    add-int/lit8 v7, v7, 0x1

    .line 790
    .line 791
    add-int/lit8 v14, v14, 0x2

    .line 792
    .line 793
    aget-object v11, v18, v11

    .line 794
    .line 795
    aput-object v11, v9, v7

    .line 796
    .line 797
    :goto_1a
    move v11, v14

    .line 798
    goto :goto_1d

    .line 799
    :cond_2b
    const/16 v20, 0x1

    .line 800
    .line 801
    const/16 v26, 0x2

    .line 802
    .line 803
    goto :goto_1d

    .line 804
    :goto_1b
    div-int/lit8 v7, v22, 0x3

    .line 805
    .line 806
    mul-int/lit8 v7, v7, 0x2

    .line 807
    .line 808
    add-int/lit8 v7, v7, 0x1

    .line 809
    .line 810
    add-int/lit8 v14, v14, 0x2

    .line 811
    .line 812
    aget-object v11, v18, v11

    .line 813
    .line 814
    aput-object v11, v9, v7

    .line 815
    .line 816
    goto :goto_1a

    .line 817
    :goto_1c
    div-int/lit8 v7, v22, 0x3

    .line 818
    .line 819
    mul-int/lit8 v7, v7, 0x2

    .line 820
    .line 821
    add-int/lit8 v7, v7, 0x1

    .line 822
    .line 823
    invoke-virtual {v15}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    .line 824
    .line 825
    .line 826
    move-result-object v14

    .line 827
    aput-object v14, v9, v7

    .line 828
    .line 829
    :goto_1d
    invoke-virtual {v8, v15}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 830
    .line 831
    .line 832
    move-result-wide v14

    .line 833
    long-to-int v7, v14

    .line 834
    and-int/lit16 v14, v1, 0x1000

    .line 835
    .line 836
    const/16 v15, 0x1000

    .line 837
    .line 838
    if-ne v14, v15, :cond_2f

    .line 839
    .line 840
    const/16 v14, 0x11

    .line 841
    .line 842
    if-gt v13, v14, :cond_2f

    .line 843
    .line 844
    add-int/lit8 v14, v4, 0x1

    .line 845
    .line 846
    invoke-virtual {v0, v4}, Ljava/lang/String;->charAt(I)C

    .line 847
    .line 848
    .line 849
    move-result v4

    .line 850
    const v15, 0xd800

    .line 851
    .line 852
    .line 853
    if-lt v4, v15, :cond_2d

    .line 854
    .line 855
    and-int/lit16 v4, v4, 0x1fff

    .line 856
    .line 857
    const/16 v19, 0xd

    .line 858
    .line 859
    :goto_1e
    add-int/lit8 v30, v14, 0x1

    .line 860
    .line 861
    invoke-virtual {v0, v14}, Ljava/lang/String;->charAt(I)C

    .line 862
    .line 863
    .line 864
    move-result v14

    .line 865
    if-lt v14, v15, :cond_2c

    .line 866
    .line 867
    and-int/lit16 v14, v14, 0x1fff

    .line 868
    .line 869
    shl-int v14, v14, v19

    .line 870
    .line 871
    or-int/2addr v4, v14

    .line 872
    add-int/lit8 v19, v19, 0xd

    .line 873
    .line 874
    move/from16 v14, v30

    .line 875
    .line 876
    goto :goto_1e

    .line 877
    :cond_2c
    shl-int v14, v14, v19

    .line 878
    .line 879
    or-int/2addr v4, v14

    .line 880
    :goto_1f
    const/4 v14, 0x2

    .line 881
    goto :goto_20

    .line 882
    :cond_2d
    move/from16 v30, v14

    .line 883
    .line 884
    goto :goto_1f

    .line 885
    :goto_20
    mul-int/lit8 v19, v2, 0x2

    .line 886
    .line 887
    div-int/lit8 v26, v4, 0x20

    .line 888
    .line 889
    add-int v26, v26, v19

    .line 890
    .line 891
    aget-object v14, v18, v26

    .line 892
    .line 893
    instance-of v15, v14, Ljava/lang/reflect/Field;

    .line 894
    .line 895
    if-eqz v15, :cond_2e

    .line 896
    .line 897
    check-cast v14, Ljava/lang/reflect/Field;

    .line 898
    .line 899
    goto :goto_21

    .line 900
    :cond_2e
    check-cast v14, Ljava/lang/String;

    .line 901
    .line 902
    invoke-static {v3, v14}, Lcom/google/crypto/tink/shaded/protobuf/T;->Q(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 903
    .line 904
    .line 905
    move-result-object v14

    .line 906
    aput-object v14, v18, v26

    .line 907
    .line 908
    :goto_21
    invoke-virtual {v8, v14}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 909
    .line 910
    .line 911
    move-result-wide v14

    .line 912
    long-to-int v14, v14

    .line 913
    rem-int/lit8 v4, v4, 0x20

    .line 914
    .line 915
    goto :goto_22

    .line 916
    :cond_2f
    const v14, 0xfffff

    .line 917
    .line 918
    .line 919
    move/from16 v30, v4

    .line 920
    .line 921
    const/4 v4, 0x0

    .line 922
    :goto_22
    const/16 v15, 0x12

    .line 923
    .line 924
    if-lt v13, v15, :cond_30

    .line 925
    .line 926
    const/16 v15, 0x31

    .line 927
    .line 928
    if-gt v13, v15, :cond_30

    .line 929
    .line 930
    add-int/lit8 v15, v24, 0x1

    .line 931
    .line 932
    aput v7, v12, v24

    .line 933
    .line 934
    move/from16 v24, v15

    .line 935
    .line 936
    :cond_30
    move/from16 v33, v11

    .line 937
    .line 938
    move v11, v7

    .line 939
    move/from16 v7, v33

    .line 940
    .line 941
    :goto_23
    add-int/lit8 v15, v22, 0x1

    .line 942
    .line 943
    aput v5, v6, v22

    .line 944
    .line 945
    add-int/lit8 v5, v22, 0x2

    .line 946
    .line 947
    move-object/from16 v26, v0

    .line 948
    .line 949
    and-int/lit16 v0, v1, 0x200

    .line 950
    .line 951
    if-eqz v0, :cond_31

    .line 952
    .line 953
    const/high16 v0, 0x20000000

    .line 954
    .line 955
    goto :goto_24

    .line 956
    :cond_31
    const/4 v0, 0x0

    .line 957
    :goto_24
    and-int/lit16 v1, v1, 0x100

    .line 958
    .line 959
    if-eqz v1, :cond_32

    .line 960
    .line 961
    const/high16 v1, 0x10000000

    .line 962
    .line 963
    goto :goto_25

    .line 964
    :cond_32
    const/4 v1, 0x0

    .line 965
    :goto_25
    or-int/2addr v0, v1

    .line 966
    shl-int/lit8 v1, v13, 0x14

    .line 967
    .line 968
    or-int/2addr v0, v1

    .line 969
    or-int/2addr v0, v11

    .line 970
    aput v0, v6, v15

    .line 971
    .line 972
    add-int/lit8 v22, v22, 0x3

    .line 973
    .line 974
    shl-int/lit8 v0, v4, 0x14

    .line 975
    .line 976
    or-int/2addr v0, v14

    .line 977
    aput v0, v6, v5

    .line 978
    .line 979
    move v14, v7

    .line 980
    move/from16 v15, v25

    .line 981
    .line 982
    move-object/from16 v0, v26

    .line 983
    .line 984
    move/from16 v7, v27

    .line 985
    .line 986
    move/from16 v4, v28

    .line 987
    .line 988
    move/from16 v13, v29

    .line 989
    .line 990
    move/from16 v5, v30

    .line 991
    .line 992
    move/from16 v11, v32

    .line 993
    .line 994
    const/4 v1, 0x2

    .line 995
    goto/16 :goto_c

    .line 996
    .line 997
    :cond_33
    move/from16 v27, v7

    .line 998
    .line 999
    move/from16 v32, v11

    .line 1000
    .line 1001
    move/from16 v29, v13

    .line 1002
    .line 1003
    move/from16 v25, v15

    .line 1004
    .line 1005
    new-instance v0, Lcom/google/crypto/tink/shaded/protobuf/T;

    .line 1006
    .line 1007
    invoke-virtual/range {p0 .. p0}, Lcom/google/crypto/tink/shaded/protobuf/b0;->a()Lcom/google/crypto/tink/shaded/protobuf/a;

    .line 1008
    .line 1009
    .line 1010
    move-result-object v1

    .line 1011
    move-object v4, v0

    .line 1012
    move-object v5, v6

    .line 1013
    move-object v6, v9

    .line 1014
    move/from16 v8, v32

    .line 1015
    .line 1016
    move-object v9, v1

    .line 1017
    move-object v11, v12

    .line 1018
    move/from16 v12, v25

    .line 1019
    .line 1020
    move-object/from16 v14, p1

    .line 1021
    .line 1022
    move-object/from16 v15, p2

    .line 1023
    .line 1024
    move-object/from16 v16, p3

    .line 1025
    .line 1026
    move-object/from16 v17, p4

    .line 1027
    .line 1028
    move-object/from16 v18, p5

    .line 1029
    .line 1030
    invoke-direct/range {v4 .. v18}, Lcom/google/crypto/tink/shaded/protobuf/T;-><init>([I[Ljava/lang/Object;IILcom/google/crypto/tink/shaded/protobuf/a;Z[IIILcom/google/crypto/tink/shaded/protobuf/V;Lcom/google/crypto/tink/shaded/protobuf/I;Lcom/google/crypto/tink/shaded/protobuf/g0;Lcom/google/crypto/tink/shaded/protobuf/p;Lcom/google/crypto/tink/shaded/protobuf/N;)V

    .line 1031
    .line 1032
    .line 1033
    return-object v0
.end method

.method public static E(I)J
    .locals 2

    .line 1
    const v0, 0xfffff

    and-int/2addr p0, v0

    int-to-long v0, p0

    return-wide v0
.end method

.method public static F(JLjava/lang/Object;)I
    .locals 1

    .line 1
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Integer;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public static G(JLjava/lang/Object;)J
    .locals 1

    .line 1
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Long;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 10
    .line 11
    .line 12
    move-result-wide p0

    .line 13
    return-wide p0
.end method

.method public static Q(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;
    .locals 5

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 2
    .line 3
    .line 4
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/NoSuchFieldException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-object p0

    .line 6
    :catch_0
    invoke-virtual {p0}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    array-length v1, v0

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    if-ge v2, v1, :cond_1

    .line 13
    .line 14
    aget-object v3, v0, v2

    .line 15
    .line 16
    invoke-virtual {v3}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    if-eqz v4, :cond_0

    .line 25
    .line 26
    return-object v3

    .line 27
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    new-instance v1, Ljava/lang/RuntimeException;

    .line 31
    .line 32
    new-instance v2, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    const-string v3, "Field "

    .line 35
    .line 36
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string p1, " for "

    .line 43
    .line 44
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string p0, " not found. Known fields are "

    .line 55
    .line 56
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-static {v0}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-direct {v1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    throw v1
.end method

.method public static W(I)I
    .locals 1

    .line 1
    const/high16 v0, 0xff00000

    and-int/2addr p0, v0

    ushr-int/lit8 p0, p0, 0x14

    return p0
.end method

.method public static Z(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/L;)V
    .locals 5

    .line 1
    instance-of v0, p1, Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    check-cast p1, Ljava/lang/String;

    .line 6
    .line 7
    iget-object p2, p2, Lcom/google/crypto/tink/shaded/protobuf/L;->a:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p2, Lcom/google/crypto/tink/shaded/protobuf/l;

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    invoke-virtual {p2, p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/l;->r0(II)V

    .line 13
    .line 14
    .line 15
    iget p0, p2, Lcom/google/crypto/tink/shaded/protobuf/l;->i:I

    .line 16
    .line 17
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    mul-int/lit8 v0, v0, 0x3

    .line 22
    .line 23
    invoke-static {v0}, Lcom/google/crypto/tink/shaded/protobuf/l;->h0(I)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    invoke-static {v1}, Lcom/google/crypto/tink/shaded/protobuf/l;->h0(I)I

    .line 32
    .line 33
    .line 34
    move-result v1
    :try_end_0
    .catch Lcom/google/crypto/tink/shaded/protobuf/q0; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    iget-object v2, p2, Lcom/google/crypto/tink/shaded/protobuf/l;->g:[B

    .line 36
    .line 37
    iget v3, p2, Lcom/google/crypto/tink/shaded/protobuf/l;->h:I

    .line 38
    .line 39
    if-ne v1, v0, :cond_0

    .line 40
    .line 41
    add-int v0, p0, v1

    .line 42
    .line 43
    :try_start_1
    iput v0, p2, Lcom/google/crypto/tink/shaded/protobuf/l;->i:I

    .line 44
    .line 45
    sub-int/2addr v3, v0

    .line 46
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/r0;->a:LM0/a;

    .line 47
    .line 48
    invoke-virtual {v4, p1, v2, v0, v3}, LM0/a;->m(Ljava/lang/String;[BII)I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    iput p0, p2, Lcom/google/crypto/tink/shaded/protobuf/l;->i:I

    .line 53
    .line 54
    sub-int v2, v0, p0

    .line 55
    .line 56
    sub-int/2addr v2, v1

    .line 57
    invoke-virtual {p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/l;->s0(I)V

    .line 58
    .line 59
    .line 60
    iput v0, p2, Lcom/google/crypto/tink/shaded/protobuf/l;->i:I

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :catch_0
    move-exception p0

    .line 64
    goto :goto_0

    .line 65
    :catch_1
    move-exception v0

    .line 66
    goto :goto_1

    .line 67
    :cond_0
    invoke-static {p1}, Lcom/google/crypto/tink/shaded/protobuf/r0;->b(Ljava/lang/String;)I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    invoke-virtual {p2, v0}, Lcom/google/crypto/tink/shaded/protobuf/l;->s0(I)V

    .line 72
    .line 73
    .line 74
    iget v0, p2, Lcom/google/crypto/tink/shaded/protobuf/l;->i:I

    .line 75
    .line 76
    sub-int/2addr v3, v0

    .line 77
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/r0;->a:LM0/a;

    .line 78
    .line 79
    invoke-virtual {v1, p1, v2, v0, v3}, LM0/a;->m(Ljava/lang/String;[BII)I

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    iput v0, p2, Lcom/google/crypto/tink/shaded/protobuf/l;->i:I
    :try_end_1
    .catch Lcom/google/crypto/tink/shaded/protobuf/q0; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_1 .. :try_end_1} :catch_0

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :goto_0
    new-instance p1, Landroidx/datastore/preferences/protobuf/k;

    .line 87
    .line 88
    invoke-direct {p1, p0}, Landroidx/datastore/preferences/protobuf/k;-><init>(Ljava/lang/IndexOutOfBoundsException;)V

    .line 89
    .line 90
    .line 91
    throw p1

    .line 92
    :goto_1
    iput p0, p2, Lcom/google/crypto/tink/shaded/protobuf/l;->i:I

    .line 93
    .line 94
    sget-object p0, Ljava/util/logging/Level;->WARNING:Ljava/util/logging/Level;

    .line 95
    .line 96
    const-string v1, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!"

    .line 97
    .line 98
    sget-object v2, Lcom/google/crypto/tink/shaded/protobuf/l;->j:Ljava/util/logging/Logger;

    .line 99
    .line 100
    invoke-virtual {v2, p0, v1, v0}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 101
    .line 102
    .line 103
    sget-object p0, Lcom/google/crypto/tink/shaded/protobuf/A;->a:Ljava/nio/charset/Charset;

    .line 104
    .line 105
    invoke-virtual {p1, p0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    :try_start_2
    array-length p1, p0

    .line 110
    invoke-virtual {p2, p1}, Lcom/google/crypto/tink/shaded/protobuf/l;->s0(I)V

    .line 111
    .line 112
    .line 113
    array-length p1, p0

    .line 114
    const/4 v0, 0x0

    .line 115
    invoke-virtual {p2, p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/l;->l0([BII)V
    :try_end_2
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_2 .. :try_end_2} :catch_2

    .line 116
    .line 117
    .line 118
    goto :goto_2

    .line 119
    :catch_2
    move-exception p0

    .line 120
    new-instance p1, Landroidx/datastore/preferences/protobuf/k;

    .line 121
    .line 122
    invoke-direct {p1, p0}, Landroidx/datastore/preferences/protobuf/k;-><init>(Ljava/lang/IndexOutOfBoundsException;)V

    .line 123
    .line 124
    .line 125
    throw p1

    .line 126
    :cond_1
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 127
    .line 128
    invoke-virtual {p2, p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/L;->b(ILcom/google/crypto/tink/shaded/protobuf/i;)V

    .line 129
    .line 130
    .line 131
    :goto_2
    return-void
.end method

.method public static l(Ljava/lang/Object;)V
    .locals 3

    .line 1
    invoke-static {p0}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 9
    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const-string v2, "Mutating immutable message: "

    .line 13
    .line 14
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw v0
.end method

.method public static t(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return p0

    .line 5
    :cond_0
    instance-of v0, p0, Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    check-cast p0, Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/w;->p()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_1
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method public static v(Lcom/google/crypto/tink/shaded/protobuf/w;J)Ljava/util/List;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p0}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/List;

    .line 8
    .line 9
    return-object p0
.end method


# virtual methods
.method public final A(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->X(I)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const v2, 0xfffff

    .line 10
    .line 11
    .line 12
    and-int/2addr v1, v2

    .line 13
    int-to-long v1, v1

    .line 14
    invoke-virtual {p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    invoke-interface {v0}, Lcom/google/crypto/tink/shaded/protobuf/c0;->c()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    return-object p1

    .line 25
    :cond_0
    sget-object p1, Lcom/google/crypto/tink/shaded/protobuf/T;->p:Lsun/misc/Unsafe;

    .line 26
    .line 27
    invoke-virtual {p1, p2, v1, v2}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    if-eqz p2, :cond_1

    .line 36
    .line 37
    return-object p1

    .line 38
    :cond_1
    invoke-interface {v0}, Lcom/google/crypto/tink/shaded/protobuf/c0;->c()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    invoke-interface {v0, p2, p1}, Lcom/google/crypto/tink/shaded/protobuf/c0;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    return-object p2
.end method

.method public final B(Ljava/lang/Object;II)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-virtual {p0, p3}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, Lcom/google/crypto/tink/shaded/protobuf/c0;->c()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    sget-object p2, Lcom/google/crypto/tink/shaded/protobuf/T;->p:Lsun/misc/Unsafe;

    .line 17
    .line 18
    invoke-virtual {p0, p3}, Lcom/google/crypto/tink/shaded/protobuf/T;->X(I)I

    .line 19
    .line 20
    .line 21
    move-result p3

    .line 22
    const v1, 0xfffff

    .line 23
    .line 24
    .line 25
    and-int/2addr p3, v1

    .line 26
    int-to-long v1, p3

    .line 27
    invoke-virtual {p2, p1, v1, v2}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    if-eqz p2, :cond_1

    .line 36
    .line 37
    return-object p1

    .line 38
    :cond_1
    invoke-interface {v0}, Lcom/google/crypto/tink/shaded/protobuf/c0;->c()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    invoke-interface {v0, p2, p1}, Lcom/google/crypto/tink/shaded/protobuf/c0;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    return-object p2
.end method

.method public final H(IJLjava/lang/Object;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/T;->p:Lsun/misc/Unsafe;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p4, p2, p3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v2, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->n:Lcom/google/crypto/tink/shaded/protobuf/N;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    invoke-static {v1}, Lcom/google/crypto/tink/shaded/protobuf/N;->c(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/N;->e()Lcom/google/crypto/tink/shaded/protobuf/M;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-static {v2, v1}, Lcom/google/crypto/tink/shaded/protobuf/N;->d(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/M;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p4, p2, p3, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    invoke-static {p1}, Lcom/google/crypto/tink/shaded/protobuf/N;->a(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    const/4 p1, 0x0

    .line 36
    throw p1
.end method

.method public final I(Ljava/lang/Object;[BIIIIIIIJILcom/google/crypto/tink/shaded/protobuf/d;)I
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v4, p2

    move/from16 v5, p3

    move/from16 v9, p6

    move/from16 v2, p7

    move-wide/from16 v6, p10

    move/from16 v10, p12

    move-object/from16 v8, p13

    .line 1
    sget-object v3, Lcom/google/crypto/tink/shaded/protobuf/T;->p:Lsun/misc/Unsafe;

    add-int/lit8 v11, v10, 0x2

    .line 2
    iget-object v12, v0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    aget v11, v12, v11

    const v12, 0xfffff

    and-int/2addr v11, v12

    int-to-long v11, v11

    const/4 v13, 0x2

    const/4 v14, 0x5

    const/4 v15, 0x1

    packed-switch p9, :pswitch_data_0

    goto/16 :goto_3

    :pswitch_0
    const/4 v3, 0x3

    if-ne v2, v3, :cond_4

    .line 3
    invoke-virtual {v0, v1, v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(Ljava/lang/Object;II)Ljava/lang/Object;

    move-result-object v11

    and-int/lit8 v2, p5, -0x8

    or-int/lit8 v7, v2, 0x4

    .line 4
    invoke-virtual {v0, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    move-result-object v3

    move-object v2, v11

    move-object/from16 v4, p2

    move/from16 v5, p3

    move/from16 v6, p4

    move-object/from16 v8, p13

    .line 5
    invoke-static/range {v2 .. v8}, La/a;->k0(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/c0;[BIIILcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v2

    .line 6
    invoke-virtual {v0, v1, v9, v10, v11}, Lcom/google/crypto/tink/shaded/protobuf/T;->V(Ljava/lang/Object;IILjava/lang/Object;)V

    goto/16 :goto_4

    :pswitch_1
    if-nez v2, :cond_4

    .line 7
    invoke-static {v4, v5, v8}, La/a;->W([BILcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v2

    .line 8
    iget-wide v4, v8, Lcom/google/crypto/tink/shaded/protobuf/d;->b:J

    invoke-static {v4, v5}, LZ0/d;->e(J)J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-virtual {v3, v1, v6, v7, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 9
    invoke-virtual {v3, v1, v11, v12, v9}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto/16 :goto_4

    :pswitch_2
    if-nez v2, :cond_4

    .line 10
    invoke-static {v4, v5, v8}, La/a;->U([BILcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v2

    .line 11
    iget v4, v8, Lcom/google/crypto/tink/shaded/protobuf/d;->a:I

    invoke-static {v4}, LZ0/d;->d(I)I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v3, v1, v6, v7, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 12
    invoke-virtual {v3, v1, v11, v12, v9}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto/16 :goto_4

    :pswitch_3
    if-nez v2, :cond_4

    .line 13
    invoke-static {v4, v5, v8}, La/a;->U([BILcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v2

    .line 14
    iget v4, v8, Lcom/google/crypto/tink/shaded/protobuf/d;->a:I

    .line 15
    invoke-virtual {v0, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->n(I)V

    .line 16
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v3, v1, v6, v7, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 17
    invoke-virtual {v3, v1, v11, v12, v9}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto/16 :goto_4

    :pswitch_4
    if-ne v2, v13, :cond_4

    .line 18
    invoke-static {v4, v5, v8}, La/a;->q([BILcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v2

    .line 19
    iget-object v4, v8, Lcom/google/crypto/tink/shaded/protobuf/d;->c:Ljava/lang/Object;

    invoke-virtual {v3, v1, v6, v7, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 20
    invoke-virtual {v3, v1, v11, v12, v9}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto/16 :goto_4

    :pswitch_5
    if-ne v2, v13, :cond_4

    .line 21
    invoke-virtual {v0, v1, v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(Ljava/lang/Object;II)Ljava/lang/Object;

    move-result-object v11

    .line 22
    invoke-virtual {v0, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    move-result-object v3

    move-object v2, v11

    move-object/from16 v4, p2

    move/from16 v5, p3

    move/from16 v6, p4

    move-object/from16 v7, p13

    .line 23
    invoke-static/range {v2 .. v7}, La/a;->l0(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/c0;[BIILcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v2

    .line 24
    invoke-virtual {v0, v1, v9, v10, v11}, Lcom/google/crypto/tink/shaded/protobuf/T;->V(Ljava/lang/Object;IILjava/lang/Object;)V

    goto/16 :goto_4

    :pswitch_6
    if-ne v2, v13, :cond_4

    .line 25
    invoke-static {v4, v5, v8}, La/a;->U([BILcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v2

    .line 26
    iget v5, v8, Lcom/google/crypto/tink/shaded/protobuf/d;->a:I

    if-nez v5, :cond_0

    .line 27
    const-string v4, ""

    invoke-virtual {v3, v1, v6, v7, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    goto :goto_1

    :cond_0
    const/high16 v8, 0x20000000

    and-int v8, p8, v8

    if-eqz v8, :cond_2

    add-int v8, v2, v5

    .line 28
    invoke-static {v4, v2, v8}, Lcom/google/crypto/tink/shaded/protobuf/r0;->e([BII)Z

    move-result v8

    if-eqz v8, :cond_1

    goto :goto_0

    .line 29
    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/C;->b()Lcom/google/crypto/tink/shaded/protobuf/C;

    move-result-object v1

    throw v1

    .line 30
    :cond_2
    :goto_0
    new-instance v8, Ljava/lang/String;

    sget-object v10, Lcom/google/crypto/tink/shaded/protobuf/A;->a:Ljava/nio/charset/Charset;

    invoke-direct {v8, v4, v2, v5, v10}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 31
    invoke-virtual {v3, v1, v6, v7, v8}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    add-int/2addr v2, v5

    .line 32
    :goto_1
    invoke-virtual {v3, v1, v11, v12, v9}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto/16 :goto_4

    :pswitch_7
    if-nez v2, :cond_4

    .line 33
    invoke-static {v4, v5, v8}, La/a;->W([BILcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v2

    .line 34
    iget-wide v4, v8, Lcom/google/crypto/tink/shaded/protobuf/d;->b:J

    const-wide/16 v13, 0x0

    cmp-long v4, v4, v13

    if-eqz v4, :cond_3

    goto :goto_2

    :cond_3
    const/4 v15, 0x0

    :goto_2
    invoke-static {v15}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    invoke-virtual {v3, v1, v6, v7, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 35
    invoke-virtual {v3, v1, v11, v12, v9}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto/16 :goto_4

    :pswitch_8
    if-ne v2, v14, :cond_4

    .line 36
    invoke-static/range {p2 .. p3}, La/a;->u([BI)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v3, v1, v6, v7, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    add-int/lit8 v2, v5, 0x4

    .line 37
    invoke-virtual {v3, v1, v11, v12, v9}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_4

    :pswitch_9
    if-ne v2, v15, :cond_4

    .line 38
    invoke-static/range {p2 .. p3}, La/a;->w([BI)J

    move-result-wide v13

    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {v3, v1, v6, v7, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    add-int/lit8 v2, v5, 0x8

    .line 39
    invoke-virtual {v3, v1, v11, v12, v9}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_4

    :pswitch_a
    if-nez v2, :cond_4

    .line 40
    invoke-static {v4, v5, v8}, La/a;->U([BILcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v2

    .line 41
    iget v4, v8, Lcom/google/crypto/tink/shaded/protobuf/d;->a:I

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v3, v1, v6, v7, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 42
    invoke-virtual {v3, v1, v11, v12, v9}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_4

    :pswitch_b
    if-nez v2, :cond_4

    .line 43
    invoke-static {v4, v5, v8}, La/a;->W([BILcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v2

    .line 44
    iget-wide v4, v8, Lcom/google/crypto/tink/shaded/protobuf/d;->b:J

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-virtual {v3, v1, v6, v7, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 45
    invoke-virtual {v3, v1, v11, v12, v9}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_4

    :pswitch_c
    if-ne v2, v14, :cond_4

    .line 46
    invoke-static/range {p2 .. p3}, La/a;->y([BI)F

    move-result v2

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v3, v1, v6, v7, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    add-int/lit8 v2, v5, 0x4

    .line 47
    invoke-virtual {v3, v1, v11, v12, v9}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_4

    :pswitch_d
    if-ne v2, v15, :cond_4

    .line 48
    invoke-static/range {p2 .. p3}, La/a;->s([BI)D

    move-result-wide v13

    invoke-static {v13, v14}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v2

    invoke-virtual {v3, v1, v6, v7, v2}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    add-int/lit8 v2, v5, 0x8

    .line 49
    invoke-virtual {v3, v1, v11, v12, v9}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    goto :goto_4

    :cond_4
    :goto_3
    move v2, v5

    :goto_4
    return v2

    nop

    :pswitch_data_0
    .packed-switch 0x33
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_a
        :pswitch_3
        :pswitch_8
        :pswitch_9
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final J(Ljava/lang/Object;[BIIILcom/google/crypto/tink/shaded/protobuf/d;)I
    .locals 31

    .line 1
    move-object/from16 v14, p0

    .line 2
    .line 3
    move-object/from16 v15, p1

    .line 4
    .line 5
    move-object/from16 v13, p2

    .line 6
    .line 7
    move/from16 v11, p4

    .line 8
    .line 9
    move/from16 v12, p5

    .line 10
    .line 11
    move-object/from16 v10, p6

    .line 12
    .line 13
    invoke-static/range {p1 .. p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->l(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/T;->p:Lsun/misc/Unsafe;

    .line 17
    .line 18
    move/from16 v0, p3

    .line 19
    .line 20
    const/4 v1, -0x1

    .line 21
    const/4 v2, 0x0

    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    const v5, 0xfffff

    .line 25
    .line 26
    .line 27
    :goto_0
    if-ge v0, v11, :cond_18

    .line 28
    .line 29
    add-int/lit8 v3, v0, 0x1

    .line 30
    .line 31
    aget-byte v0, v13, v0

    .line 32
    .line 33
    if-gez v0, :cond_0

    .line 34
    .line 35
    invoke-static {v0, v13, v3, v10}, La/a;->T(I[BILcom/google/crypto/tink/shaded/protobuf/d;)I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    iget v3, v10, Lcom/google/crypto/tink/shaded/protobuf/d;->a:I

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_0
    move/from16 v29, v3

    .line 43
    .line 44
    move v3, v0

    .line 45
    move/from16 v0, v29

    .line 46
    .line 47
    :goto_1
    ushr-int/lit8 v6, v3, 0x3

    .line 48
    .line 49
    and-int/lit8 v9, v3, 0x7

    .line 50
    .line 51
    iget v7, v14, Lcom/google/crypto/tink/shaded/protobuf/T;->d:I

    .line 52
    .line 53
    move/from16 v19, v0

    .line 54
    .line 55
    iget v0, v14, Lcom/google/crypto/tink/shaded/protobuf/T;->c:I

    .line 56
    .line 57
    move/from16 v20, v3

    .line 58
    .line 59
    const/4 v3, 0x3

    .line 60
    if-le v6, v1, :cond_2

    .line 61
    .line 62
    div-int/2addr v2, v3

    .line 63
    if-lt v6, v0, :cond_1

    .line 64
    .line 65
    if-gt v6, v7, :cond_1

    .line 66
    .line 67
    invoke-virtual {v14, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->T(II)I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    goto :goto_2

    .line 72
    :cond_1
    const/4 v0, -0x1

    .line 73
    :goto_2
    move v2, v0

    .line 74
    const/4 v1, -0x1

    .line 75
    const/4 v7, 0x0

    .line 76
    goto :goto_4

    .line 77
    :cond_2
    if-lt v6, v0, :cond_3

    .line 78
    .line 79
    if-gt v6, v7, :cond_3

    .line 80
    .line 81
    const/4 v7, 0x0

    .line 82
    invoke-virtual {v14, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->T(II)I

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    goto :goto_3

    .line 87
    :cond_3
    const/4 v7, 0x0

    .line 88
    const/4 v0, -0x1

    .line 89
    :goto_3
    move v2, v0

    .line 90
    const/4 v1, -0x1

    .line 91
    :goto_4
    if-ne v2, v1, :cond_4

    .line 92
    .line 93
    move/from16 v24, v5

    .line 94
    .line 95
    move/from16 v17, v6

    .line 96
    .line 97
    move/from16 v21, v7

    .line 98
    .line 99
    move/from16 v28, v21

    .line 100
    .line 101
    move-object/from16 v27, v8

    .line 102
    .line 103
    move v6, v12

    .line 104
    move/from16 v2, v19

    .line 105
    .line 106
    move/from16 v7, v20

    .line 107
    .line 108
    move/from16 v20, v1

    .line 109
    .line 110
    move/from16 v19, v4

    .line 111
    .line 112
    goto/16 :goto_11

    .line 113
    .line 114
    :cond_4
    add-int/lit8 v0, v2, 0x1

    .line 115
    .line 116
    iget-object v1, v14, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 117
    .line 118
    aget v0, v1, v0

    .line 119
    .line 120
    invoke-static {v0}, Lcom/google/crypto/tink/shaded/protobuf/T;->W(I)I

    .line 121
    .line 122
    .line 123
    move-result v3

    .line 124
    const v16, 0xfffff

    .line 125
    .line 126
    .line 127
    and-int v7, v0, v16

    .line 128
    .line 129
    int-to-long v11, v7

    .line 130
    const/16 v7, 0x11

    .line 131
    .line 132
    move/from16 v22, v0

    .line 133
    .line 134
    if-gt v3, v7, :cond_c

    .line 135
    .line 136
    add-int/lit8 v7, v2, 0x2

    .line 137
    .line 138
    aget v1, v1, v7

    .line 139
    .line 140
    ushr-int/lit8 v7, v1, 0x14

    .line 141
    .line 142
    const/4 v0, 0x1

    .line 143
    shl-int v7, v0, v7

    .line 144
    .line 145
    move-wide/from16 v24, v11

    .line 146
    .line 147
    const v11, 0xfffff

    .line 148
    .line 149
    .line 150
    and-int/2addr v1, v11

    .line 151
    if-eq v1, v5, :cond_6

    .line 152
    .line 153
    if-eq v5, v11, :cond_5

    .line 154
    .line 155
    int-to-long v11, v5

    .line 156
    invoke-virtual {v8, v15, v11, v12, v4}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 157
    .line 158
    .line 159
    :cond_5
    int-to-long v4, v1

    .line 160
    invoke-virtual {v8, v15, v4, v5}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 161
    .line 162
    .line 163
    move-result v4

    .line 164
    move v12, v1

    .line 165
    move v11, v4

    .line 166
    goto :goto_5

    .line 167
    :cond_6
    move v11, v4

    .line 168
    move v12, v5

    .line 169
    :goto_5
    const/4 v1, 0x5

    .line 170
    packed-switch v3, :pswitch_data_0

    .line 171
    .line 172
    .line 173
    move/from16 v17, v6

    .line 174
    .line 175
    move/from16 v6, v19

    .line 176
    .line 177
    move/from16 v18, v20

    .line 178
    .line 179
    const/16 v20, -0x1

    .line 180
    .line 181
    move/from16 v19, v12

    .line 182
    .line 183
    move v12, v2

    .line 184
    goto/16 :goto_c

    .line 185
    .line 186
    :pswitch_0
    const/4 v0, 0x3

    .line 187
    if-ne v9, v0, :cond_7

    .line 188
    .line 189
    invoke-virtual {v14, v2, v15}, Lcom/google/crypto/tink/shaded/protobuf/T;->A(ILjava/lang/Object;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v9

    .line 193
    shl-int/lit8 v0, v6, 0x3

    .line 194
    .line 195
    or-int/lit8 v5, v0, 0x4

    .line 196
    .line 197
    invoke-virtual {v14, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    move/from16 v4, v19

    .line 202
    .line 203
    move-object v0, v9

    .line 204
    const/16 v17, -0x1

    .line 205
    .line 206
    move v3, v2

    .line 207
    move-object/from16 v2, p2

    .line 208
    .line 209
    move/from16 v19, v12

    .line 210
    .line 211
    move/from16 v18, v20

    .line 212
    .line 213
    move v12, v3

    .line 214
    move v3, v4

    .line 215
    move/from16 v4, p4

    .line 216
    .line 217
    move/from16 v20, v17

    .line 218
    .line 219
    move/from16 v17, v6

    .line 220
    .line 221
    move-object/from16 v6, p6

    .line 222
    .line 223
    invoke-static/range {v0 .. v6}, La/a;->k0(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/c0;[BIIILcom/google/crypto/tink/shaded/protobuf/d;)I

    .line 224
    .line 225
    .line 226
    move-result v0

    .line 227
    invoke-virtual {v14, v15, v12, v9}, Lcom/google/crypto/tink/shaded/protobuf/T;->U(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 228
    .line 229
    .line 230
    :goto_6
    or-int v4, v11, v7

    .line 231
    .line 232
    move/from16 v11, p4

    .line 233
    .line 234
    :goto_7
    move v2, v12

    .line 235
    move/from16 v1, v17

    .line 236
    .line 237
    move/from16 v3, v18

    .line 238
    .line 239
    move/from16 v5, v19

    .line 240
    .line 241
    :goto_8
    move/from16 v12, p5

    .line 242
    .line 243
    goto/16 :goto_0

    .line 244
    .line 245
    :cond_7
    move/from16 v17, v6

    .line 246
    .line 247
    move/from16 v4, v19

    .line 248
    .line 249
    move/from16 v18, v20

    .line 250
    .line 251
    const/16 v20, -0x1

    .line 252
    .line 253
    move/from16 v19, v12

    .line 254
    .line 255
    move v12, v2

    .line 256
    :cond_8
    move v6, v4

    .line 257
    goto/16 :goto_c

    .line 258
    .line 259
    :pswitch_1
    move/from16 v17, v6

    .line 260
    .line 261
    move/from16 v4, v19

    .line 262
    .line 263
    move/from16 v18, v20

    .line 264
    .line 265
    const/16 v20, -0x1

    .line 266
    .line 267
    move/from16 v19, v12

    .line 268
    .line 269
    move v12, v2

    .line 270
    if-nez v9, :cond_8

    .line 271
    .line 272
    invoke-static {v13, v4, v10}, La/a;->W([BILcom/google/crypto/tink/shaded/protobuf/d;)I

    .line 273
    .line 274
    .line 275
    move-result v6

    .line 276
    iget-wide v0, v10, Lcom/google/crypto/tink/shaded/protobuf/d;->b:J

    .line 277
    .line 278
    invoke-static {v0, v1}, LZ0/d;->e(J)J

    .line 279
    .line 280
    .line 281
    move-result-wide v4

    .line 282
    move-object v0, v8

    .line 283
    move-object/from16 v1, p1

    .line 284
    .line 285
    move-wide/from16 v2, v24

    .line 286
    .line 287
    invoke-virtual/range {v0 .. v5}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    .line 288
    .line 289
    .line 290
    :goto_9
    or-int v4, v11, v7

    .line 291
    .line 292
    move/from16 v11, p4

    .line 293
    .line 294
    move v0, v6

    .line 295
    goto :goto_7

    .line 296
    :pswitch_2
    move/from16 v17, v6

    .line 297
    .line 298
    move/from16 v4, v19

    .line 299
    .line 300
    move/from16 v18, v20

    .line 301
    .line 302
    const/16 v20, -0x1

    .line 303
    .line 304
    move/from16 v19, v12

    .line 305
    .line 306
    move v12, v2

    .line 307
    if-nez v9, :cond_8

    .line 308
    .line 309
    invoke-static {v13, v4, v10}, La/a;->U([BILcom/google/crypto/tink/shaded/protobuf/d;)I

    .line 310
    .line 311
    .line 312
    move-result v0

    .line 313
    iget v1, v10, Lcom/google/crypto/tink/shaded/protobuf/d;->a:I

    .line 314
    .line 315
    invoke-static {v1}, LZ0/d;->d(I)I

    .line 316
    .line 317
    .line 318
    move-result v1

    .line 319
    move-wide/from16 v2, v24

    .line 320
    .line 321
    invoke-virtual {v8, v15, v2, v3, v1}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 322
    .line 323
    .line 324
    goto :goto_6

    .line 325
    :pswitch_3
    move/from16 v17, v6

    .line 326
    .line 327
    move/from16 v4, v19

    .line 328
    .line 329
    move/from16 v18, v20

    .line 330
    .line 331
    const/16 v20, -0x1

    .line 332
    .line 333
    move/from16 v19, v12

    .line 334
    .line 335
    move v12, v2

    .line 336
    move-wide/from16 v2, v24

    .line 337
    .line 338
    if-nez v9, :cond_8

    .line 339
    .line 340
    invoke-static {v13, v4, v10}, La/a;->U([BILcom/google/crypto/tink/shaded/protobuf/d;)I

    .line 341
    .line 342
    .line 343
    move-result v0

    .line 344
    iget v1, v10, Lcom/google/crypto/tink/shaded/protobuf/d;->a:I

    .line 345
    .line 346
    invoke-virtual {v14, v12}, Lcom/google/crypto/tink/shaded/protobuf/T;->n(I)V

    .line 347
    .line 348
    .line 349
    invoke-virtual {v8, v15, v2, v3, v1}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 350
    .line 351
    .line 352
    goto :goto_6

    .line 353
    :pswitch_4
    move/from16 v17, v6

    .line 354
    .line 355
    move/from16 v4, v19

    .line 356
    .line 357
    move/from16 v18, v20

    .line 358
    .line 359
    const/4 v0, 0x2

    .line 360
    const/16 v20, -0x1

    .line 361
    .line 362
    move/from16 v19, v12

    .line 363
    .line 364
    move v12, v2

    .line 365
    move-wide/from16 v2, v24

    .line 366
    .line 367
    if-ne v9, v0, :cond_8

    .line 368
    .line 369
    invoke-static {v13, v4, v10}, La/a;->q([BILcom/google/crypto/tink/shaded/protobuf/d;)I

    .line 370
    .line 371
    .line 372
    move-result v0

    .line 373
    iget-object v1, v10, Lcom/google/crypto/tink/shaded/protobuf/d;->c:Ljava/lang/Object;

    .line 374
    .line 375
    invoke-virtual {v8, v15, v2, v3, v1}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 376
    .line 377
    .line 378
    goto/16 :goto_6

    .line 379
    .line 380
    :pswitch_5
    move/from16 v17, v6

    .line 381
    .line 382
    move/from16 v4, v19

    .line 383
    .line 384
    move/from16 v18, v20

    .line 385
    .line 386
    const/4 v0, 0x2

    .line 387
    const/16 v20, -0x1

    .line 388
    .line 389
    move/from16 v19, v12

    .line 390
    .line 391
    move v12, v2

    .line 392
    if-ne v9, v0, :cond_8

    .line 393
    .line 394
    invoke-virtual {v14, v12, v15}, Lcom/google/crypto/tink/shaded/protobuf/T;->A(ILjava/lang/Object;)Ljava/lang/Object;

    .line 395
    .line 396
    .line 397
    move-result-object v6

    .line 398
    invoke-virtual {v14, v12}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 399
    .line 400
    .line 401
    move-result-object v1

    .line 402
    move-object v0, v6

    .line 403
    move-object/from16 v2, p2

    .line 404
    .line 405
    move v3, v4

    .line 406
    move/from16 v4, p4

    .line 407
    .line 408
    move-object/from16 v5, p6

    .line 409
    .line 410
    invoke-static/range {v0 .. v5}, La/a;->l0(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/c0;[BIILcom/google/crypto/tink/shaded/protobuf/d;)I

    .line 411
    .line 412
    .line 413
    move-result v0

    .line 414
    invoke-virtual {v14, v15, v12, v6}, Lcom/google/crypto/tink/shaded/protobuf/T;->U(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 415
    .line 416
    .line 417
    goto/16 :goto_6

    .line 418
    .line 419
    :pswitch_6
    move/from16 v17, v6

    .line 420
    .line 421
    move/from16 v4, v19

    .line 422
    .line 423
    move/from16 v18, v20

    .line 424
    .line 425
    const/4 v0, 0x2

    .line 426
    const/16 v20, -0x1

    .line 427
    .line 428
    move/from16 v19, v12

    .line 429
    .line 430
    move v12, v2

    .line 431
    move-wide/from16 v2, v24

    .line 432
    .line 433
    if-ne v9, v0, :cond_8

    .line 434
    .line 435
    const/high16 v0, 0x20000000

    .line 436
    .line 437
    and-int v0, v22, v0

    .line 438
    .line 439
    if-nez v0, :cond_9

    .line 440
    .line 441
    invoke-static {v13, v4, v10}, La/a;->N([BILcom/google/crypto/tink/shaded/protobuf/d;)I

    .line 442
    .line 443
    .line 444
    move-result v0

    .line 445
    goto :goto_a

    .line 446
    :cond_9
    invoke-static {v13, v4, v10}, La/a;->Q([BILcom/google/crypto/tink/shaded/protobuf/d;)I

    .line 447
    .line 448
    .line 449
    move-result v0

    .line 450
    :goto_a
    iget-object v1, v10, Lcom/google/crypto/tink/shaded/protobuf/d;->c:Ljava/lang/Object;

    .line 451
    .line 452
    invoke-virtual {v8, v15, v2, v3, v1}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 453
    .line 454
    .line 455
    goto/16 :goto_6

    .line 456
    .line 457
    :pswitch_7
    move/from16 v17, v6

    .line 458
    .line 459
    move/from16 v4, v19

    .line 460
    .line 461
    move/from16 v18, v20

    .line 462
    .line 463
    const/16 v20, -0x1

    .line 464
    .line 465
    move/from16 v19, v12

    .line 466
    .line 467
    move v12, v2

    .line 468
    move-wide/from16 v2, v24

    .line 469
    .line 470
    if-nez v9, :cond_8

    .line 471
    .line 472
    invoke-static {v13, v4, v10}, La/a;->W([BILcom/google/crypto/tink/shaded/protobuf/d;)I

    .line 473
    .line 474
    .line 475
    move-result v1

    .line 476
    iget-wide v4, v10, Lcom/google/crypto/tink/shaded/protobuf/d;->b:J

    .line 477
    .line 478
    const-wide/16 v22, 0x0

    .line 479
    .line 480
    cmp-long v4, v4, v22

    .line 481
    .line 482
    if-eqz v4, :cond_a

    .line 483
    .line 484
    goto :goto_b

    .line 485
    :cond_a
    const/4 v0, 0x0

    .line 486
    :goto_b
    invoke-static {v15, v2, v3, v0}, Lcom/google/crypto/tink/shaded/protobuf/o0;->n(Ljava/lang/Object;JZ)V

    .line 487
    .line 488
    .line 489
    or-int v4, v11, v7

    .line 490
    .line 491
    move/from16 v11, p4

    .line 492
    .line 493
    move v0, v1

    .line 494
    goto/16 :goto_7

    .line 495
    .line 496
    :pswitch_8
    move/from16 v17, v6

    .line 497
    .line 498
    move/from16 v4, v19

    .line 499
    .line 500
    move/from16 v18, v20

    .line 501
    .line 502
    const/16 v20, -0x1

    .line 503
    .line 504
    move/from16 v19, v12

    .line 505
    .line 506
    move v12, v2

    .line 507
    move-wide/from16 v2, v24

    .line 508
    .line 509
    if-ne v9, v1, :cond_8

    .line 510
    .line 511
    invoke-static {v13, v4}, La/a;->u([BI)I

    .line 512
    .line 513
    .line 514
    move-result v0

    .line 515
    invoke-virtual {v8, v15, v2, v3, v0}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 516
    .line 517
    .line 518
    add-int/lit8 v0, v4, 0x4

    .line 519
    .line 520
    goto/16 :goto_6

    .line 521
    .line 522
    :pswitch_9
    move/from16 v17, v6

    .line 523
    .line 524
    move/from16 v4, v19

    .line 525
    .line 526
    move/from16 v18, v20

    .line 527
    .line 528
    const/16 v20, -0x1

    .line 529
    .line 530
    move/from16 v19, v12

    .line 531
    .line 532
    move v12, v2

    .line 533
    move-wide/from16 v2, v24

    .line 534
    .line 535
    if-ne v9, v0, :cond_8

    .line 536
    .line 537
    invoke-static {v13, v4}, La/a;->w([BI)J

    .line 538
    .line 539
    .line 540
    move-result-wide v5

    .line 541
    move-object v0, v8

    .line 542
    move-object/from16 v1, p1

    .line 543
    .line 544
    move v9, v4

    .line 545
    move-wide v4, v5

    .line 546
    invoke-virtual/range {v0 .. v5}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    .line 547
    .line 548
    .line 549
    add-int/lit8 v0, v9, 0x8

    .line 550
    .line 551
    goto/16 :goto_6

    .line 552
    .line 553
    :pswitch_a
    move/from16 v17, v6

    .line 554
    .line 555
    move/from16 v6, v19

    .line 556
    .line 557
    move/from16 v18, v20

    .line 558
    .line 559
    const/16 v20, -0x1

    .line 560
    .line 561
    move/from16 v19, v12

    .line 562
    .line 563
    move v12, v2

    .line 564
    move-wide/from16 v2, v24

    .line 565
    .line 566
    if-nez v9, :cond_b

    .line 567
    .line 568
    invoke-static {v13, v6, v10}, La/a;->U([BILcom/google/crypto/tink/shaded/protobuf/d;)I

    .line 569
    .line 570
    .line 571
    move-result v0

    .line 572
    iget v1, v10, Lcom/google/crypto/tink/shaded/protobuf/d;->a:I

    .line 573
    .line 574
    invoke-virtual {v8, v15, v2, v3, v1}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 575
    .line 576
    .line 577
    goto/16 :goto_6

    .line 578
    .line 579
    :pswitch_b
    move/from16 v17, v6

    .line 580
    .line 581
    move/from16 v6, v19

    .line 582
    .line 583
    move/from16 v18, v20

    .line 584
    .line 585
    const/16 v20, -0x1

    .line 586
    .line 587
    move/from16 v19, v12

    .line 588
    .line 589
    move v12, v2

    .line 590
    move-wide/from16 v2, v24

    .line 591
    .line 592
    if-nez v9, :cond_b

    .line 593
    .line 594
    invoke-static {v13, v6, v10}, La/a;->W([BILcom/google/crypto/tink/shaded/protobuf/d;)I

    .line 595
    .line 596
    .line 597
    move-result v6

    .line 598
    iget-wide v4, v10, Lcom/google/crypto/tink/shaded/protobuf/d;->b:J

    .line 599
    .line 600
    move-object v0, v8

    .line 601
    move-object/from16 v1, p1

    .line 602
    .line 603
    invoke-virtual/range {v0 .. v5}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    .line 604
    .line 605
    .line 606
    goto/16 :goto_9

    .line 607
    .line 608
    :pswitch_c
    move/from16 v17, v6

    .line 609
    .line 610
    move/from16 v6, v19

    .line 611
    .line 612
    move/from16 v18, v20

    .line 613
    .line 614
    const/16 v20, -0x1

    .line 615
    .line 616
    move/from16 v19, v12

    .line 617
    .line 618
    move v12, v2

    .line 619
    move-wide/from16 v2, v24

    .line 620
    .line 621
    if-ne v9, v1, :cond_b

    .line 622
    .line 623
    invoke-static {v13, v6}, La/a;->y([BI)F

    .line 624
    .line 625
    .line 626
    move-result v0

    .line 627
    invoke-static {v15, v2, v3, v0}, Lcom/google/crypto/tink/shaded/protobuf/o0;->s(Ljava/lang/Object;JF)V

    .line 628
    .line 629
    .line 630
    add-int/lit8 v0, v6, 0x4

    .line 631
    .line 632
    goto/16 :goto_6

    .line 633
    .line 634
    :pswitch_d
    move/from16 v17, v6

    .line 635
    .line 636
    move/from16 v6, v19

    .line 637
    .line 638
    move/from16 v18, v20

    .line 639
    .line 640
    const/16 v20, -0x1

    .line 641
    .line 642
    move/from16 v19, v12

    .line 643
    .line 644
    move v12, v2

    .line 645
    move-wide/from16 v2, v24

    .line 646
    .line 647
    if-ne v9, v0, :cond_b

    .line 648
    .line 649
    invoke-static {v13, v6}, La/a;->s([BI)D

    .line 650
    .line 651
    .line 652
    move-result-wide v0

    .line 653
    invoke-static {v15, v2, v3, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/o0;->r(Ljava/lang/Object;JD)V

    .line 654
    .line 655
    .line 656
    add-int/lit8 v0, v6, 0x8

    .line 657
    .line 658
    goto/16 :goto_6

    .line 659
    .line 660
    :cond_b
    :goto_c
    move v2, v6

    .line 661
    move-object/from16 v27, v8

    .line 662
    .line 663
    move/from16 v28, v12

    .line 664
    .line 665
    move/from16 v7, v18

    .line 666
    .line 667
    move/from16 v24, v19

    .line 668
    .line 669
    const/16 v21, 0x0

    .line 670
    .line 671
    move/from16 v6, p5

    .line 672
    .line 673
    move/from16 v19, v11

    .line 674
    .line 675
    goto/16 :goto_11

    .line 676
    .line 677
    :cond_c
    move/from16 v17, v6

    .line 678
    .line 679
    move/from16 v6, v19

    .line 680
    .line 681
    move/from16 v18, v20

    .line 682
    .line 683
    const/16 v20, -0x1

    .line 684
    .line 685
    move-wide/from16 v29, v11

    .line 686
    .line 687
    move v12, v2

    .line 688
    move-wide/from16 v1, v29

    .line 689
    .line 690
    const/16 v0, 0x1b

    .line 691
    .line 692
    if-ne v3, v0, :cond_10

    .line 693
    .line 694
    const/4 v0, 0x2

    .line 695
    if-ne v9, v0, :cond_f

    .line 696
    .line 697
    invoke-virtual {v8, v15, v1, v2}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 698
    .line 699
    .line 700
    move-result-object v0

    .line 701
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 702
    .line 703
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/b;

    .line 704
    .line 705
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/b;->h()Z

    .line 706
    .line 707
    .line 708
    move-result v3

    .line 709
    if-nez v3, :cond_e

    .line 710
    .line 711
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 712
    .line 713
    .line 714
    move-result v3

    .line 715
    if-nez v3, :cond_d

    .line 716
    .line 717
    const/16 v3, 0xa

    .line 718
    .line 719
    goto :goto_d

    .line 720
    :cond_d
    mul-int/lit8 v3, v3, 0x2

    .line 721
    .line 722
    :goto_d
    invoke-interface {v0, v3}, Lcom/google/crypto/tink/shaded/protobuf/z;->d(I)Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 723
    .line 724
    .line 725
    move-result-object v0

    .line 726
    invoke-virtual {v8, v15, v1, v2, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 727
    .line 728
    .line 729
    :cond_e
    move-object v7, v0

    .line 730
    invoke-virtual {v14, v12}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 731
    .line 732
    .line 733
    move-result-object v0

    .line 734
    move/from16 v1, v18

    .line 735
    .line 736
    move-object/from16 v2, p2

    .line 737
    .line 738
    move v3, v6

    .line 739
    move/from16 v19, v4

    .line 740
    .line 741
    move/from16 v4, p4

    .line 742
    .line 743
    move/from16 v24, v5

    .line 744
    .line 745
    move-object v5, v7

    .line 746
    move-object/from16 v6, p6

    .line 747
    .line 748
    invoke-static/range {v0 .. v6}, La/a;->B(Lcom/google/crypto/tink/shaded/protobuf/c0;I[BIILcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/d;)I

    .line 749
    .line 750
    .line 751
    move-result v0

    .line 752
    move/from16 v11, p4

    .line 753
    .line 754
    move v2, v12

    .line 755
    move/from16 v1, v17

    .line 756
    .line 757
    move/from16 v3, v18

    .line 758
    .line 759
    move/from16 v4, v19

    .line 760
    .line 761
    move/from16 v5, v24

    .line 762
    .line 763
    goto/16 :goto_8

    .line 764
    .line 765
    :cond_f
    move/from16 v19, v4

    .line 766
    .line 767
    move/from16 v24, v5

    .line 768
    .line 769
    move v14, v6

    .line 770
    move-object/from16 v27, v8

    .line 771
    .line 772
    move/from16 v28, v12

    .line 773
    .line 774
    const/16 v21, 0x0

    .line 775
    .line 776
    goto/16 :goto_10

    .line 777
    .line 778
    :cond_10
    move/from16 v19, v4

    .line 779
    .line 780
    move/from16 v24, v5

    .line 781
    .line 782
    const/16 v0, 0x31

    .line 783
    .line 784
    if-gt v3, v0, :cond_12

    .line 785
    .line 786
    move/from16 v0, v22

    .line 787
    .line 788
    int-to-long v4, v0

    .line 789
    move-object/from16 v0, p0

    .line 790
    .line 791
    move-wide/from16 v25, v1

    .line 792
    .line 793
    move-object/from16 v1, p1

    .line 794
    .line 795
    move-object/from16 v2, p2

    .line 796
    .line 797
    move v11, v3

    .line 798
    move v3, v6

    .line 799
    move-wide/from16 v22, v4

    .line 800
    .line 801
    move/from16 v4, p4

    .line 802
    .line 803
    move/from16 v5, v18

    .line 804
    .line 805
    move v7, v6

    .line 806
    move v6, v9

    .line 807
    move v9, v7

    .line 808
    const/16 v21, 0x0

    .line 809
    .line 810
    move v7, v12

    .line 811
    move-object/from16 v27, v8

    .line 812
    .line 813
    move v14, v9

    .line 814
    move-wide/from16 v8, v22

    .line 815
    .line 816
    move v10, v11

    .line 817
    move/from16 v28, v12

    .line 818
    .line 819
    move-wide/from16 v11, v25

    .line 820
    .line 821
    move-object/from16 v13, p6

    .line 822
    .line 823
    invoke-virtual/range {v0 .. v13}, Lcom/google/crypto/tink/shaded/protobuf/T;->L(Ljava/lang/Object;[BIIIIIJIJLcom/google/crypto/tink/shaded/protobuf/d;)I

    .line 824
    .line 825
    .line 826
    move-result v0

    .line 827
    if-eq v0, v14, :cond_11

    .line 828
    .line 829
    move-object/from16 v14, p0

    .line 830
    .line 831
    move-object/from16 v13, p2

    .line 832
    .line 833
    move/from16 v11, p4

    .line 834
    .line 835
    move/from16 v12, p5

    .line 836
    .line 837
    move-object/from16 v10, p6

    .line 838
    .line 839
    move/from16 v1, v17

    .line 840
    .line 841
    move/from16 v3, v18

    .line 842
    .line 843
    :goto_e
    move/from16 v4, v19

    .line 844
    .line 845
    move/from16 v5, v24

    .line 846
    .line 847
    move-object/from16 v8, v27

    .line 848
    .line 849
    move/from16 v2, v28

    .line 850
    .line 851
    goto/16 :goto_0

    .line 852
    .line 853
    :cond_11
    move/from16 v6, p5

    .line 854
    .line 855
    move v2, v0

    .line 856
    :goto_f
    move/from16 v7, v18

    .line 857
    .line 858
    goto/16 :goto_11

    .line 859
    .line 860
    :cond_12
    move-wide/from16 v25, v1

    .line 861
    .line 862
    move v11, v3

    .line 863
    move v14, v6

    .line 864
    move-object/from16 v27, v8

    .line 865
    .line 866
    move/from16 v28, v12

    .line 867
    .line 868
    move/from16 v0, v22

    .line 869
    .line 870
    const/16 v21, 0x0

    .line 871
    .line 872
    const/16 v1, 0x32

    .line 873
    .line 874
    if-ne v11, v1, :cond_14

    .line 875
    .line 876
    const/4 v1, 0x2

    .line 877
    if-eq v9, v1, :cond_13

    .line 878
    .line 879
    :goto_10
    move/from16 v6, p5

    .line 880
    .line 881
    move v2, v14

    .line 882
    goto :goto_f

    .line 883
    :cond_13
    move-object/from16 v14, p0

    .line 884
    .line 885
    move-wide/from16 v7, v25

    .line 886
    .line 887
    move/from16 v13, v28

    .line 888
    .line 889
    invoke-virtual {v14, v13, v7, v8, v15}, Lcom/google/crypto/tink/shaded/protobuf/T;->H(IJLjava/lang/Object;)V

    .line 890
    .line 891
    .line 892
    const/4 v12, 0x0

    .line 893
    throw v12

    .line 894
    :cond_14
    const/4 v12, 0x0

    .line 895
    move/from16 v16, v0

    .line 896
    .line 897
    move v10, v14

    .line 898
    move-wide/from16 v7, v25

    .line 899
    .line 900
    move/from16 v13, v28

    .line 901
    .line 902
    move-object/from16 v14, p0

    .line 903
    .line 904
    move-object/from16 v0, p0

    .line 905
    .line 906
    move-object/from16 v1, p1

    .line 907
    .line 908
    move-object/from16 v2, p2

    .line 909
    .line 910
    move v3, v10

    .line 911
    move/from16 v4, p4

    .line 912
    .line 913
    move/from16 v5, v18

    .line 914
    .line 915
    move/from16 v6, v17

    .line 916
    .line 917
    move-wide/from16 v22, v7

    .line 918
    .line 919
    move v7, v9

    .line 920
    move/from16 v8, v16

    .line 921
    .line 922
    move v9, v11

    .line 923
    move v14, v10

    .line 924
    move-wide/from16 v10, v22

    .line 925
    .line 926
    move v12, v13

    .line 927
    move/from16 v16, v13

    .line 928
    .line 929
    move-object/from16 v13, p6

    .line 930
    .line 931
    invoke-virtual/range {v0 .. v13}, Lcom/google/crypto/tink/shaded/protobuf/T;->I(Ljava/lang/Object;[BIIIIIIIJILcom/google/crypto/tink/shaded/protobuf/d;)I

    .line 932
    .line 933
    .line 934
    move-result v0

    .line 935
    if-eq v0, v14, :cond_15

    .line 936
    .line 937
    move-object/from16 v14, p0

    .line 938
    .line 939
    move-object/from16 v13, p2

    .line 940
    .line 941
    move/from16 v11, p4

    .line 942
    .line 943
    move/from16 v12, p5

    .line 944
    .line 945
    move-object/from16 v10, p6

    .line 946
    .line 947
    move/from16 v2, v16

    .line 948
    .line 949
    move/from16 v1, v17

    .line 950
    .line 951
    move/from16 v3, v18

    .line 952
    .line 953
    move/from16 v4, v19

    .line 954
    .line 955
    move/from16 v5, v24

    .line 956
    .line 957
    move-object/from16 v8, v27

    .line 958
    .line 959
    goto/16 :goto_0

    .line 960
    .line 961
    :cond_15
    move/from16 v6, p5

    .line 962
    .line 963
    move v2, v0

    .line 964
    move/from16 v28, v16

    .line 965
    .line 966
    goto :goto_f

    .line 967
    :goto_11
    if-ne v7, v6, :cond_16

    .line 968
    .line 969
    if-eqz v6, :cond_16

    .line 970
    .line 971
    move v0, v2

    .line 972
    move v3, v7

    .line 973
    move/from16 v4, v19

    .line 974
    .line 975
    move/from16 v5, v24

    .line 976
    .line 977
    :goto_12
    const v1, 0xfffff

    .line 978
    .line 979
    .line 980
    goto :goto_13

    .line 981
    :cond_16
    move-object v0, v15

    .line 982
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 983
    .line 984
    iget-object v1, v0, Lcom/google/crypto/tink/shaded/protobuf/w;->unknownFields:Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 985
    .line 986
    sget-object v3, Lcom/google/crypto/tink/shaded/protobuf/f0;->f:Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 987
    .line 988
    if-ne v1, v3, :cond_17

    .line 989
    .line 990
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/f0;->c()Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 991
    .line 992
    .line 993
    move-result-object v1

    .line 994
    iput-object v1, v0, Lcom/google/crypto/tink/shaded/protobuf/w;->unknownFields:Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 995
    .line 996
    :cond_17
    move-object v4, v1

    .line 997
    move v0, v7

    .line 998
    move-object/from16 v1, p2

    .line 999
    .line 1000
    move/from16 v3, p4

    .line 1001
    .line 1002
    move-object/from16 v5, p6

    .line 1003
    .line 1004
    invoke-static/range {v0 .. v5}, La/a;->R(I[BIILcom/google/crypto/tink/shaded/protobuf/f0;Lcom/google/crypto/tink/shaded/protobuf/d;)I

    .line 1005
    .line 1006
    .line 1007
    move-result v0

    .line 1008
    move-object/from16 v14, p0

    .line 1009
    .line 1010
    move-object/from16 v13, p2

    .line 1011
    .line 1012
    move/from16 v11, p4

    .line 1013
    .line 1014
    move-object/from16 v10, p6

    .line 1015
    .line 1016
    move v12, v6

    .line 1017
    move v3, v7

    .line 1018
    move/from16 v1, v17

    .line 1019
    .line 1020
    goto/16 :goto_e

    .line 1021
    .line 1022
    :cond_18
    move/from16 v19, v4

    .line 1023
    .line 1024
    move/from16 v24, v5

    .line 1025
    .line 1026
    move-object/from16 v27, v8

    .line 1027
    .line 1028
    move v6, v12

    .line 1029
    goto :goto_12

    .line 1030
    :goto_13
    if-eq v5, v1, :cond_19

    .line 1031
    .line 1032
    int-to-long v1, v5

    .line 1033
    move-object/from16 v5, v27

    .line 1034
    .line 1035
    invoke-virtual {v5, v15, v1, v2, v4}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 1036
    .line 1037
    .line 1038
    :cond_19
    move-object/from16 v1, p0

    .line 1039
    .line 1040
    iget v2, v1, Lcom/google/crypto/tink/shaded/protobuf/T;->i:I

    .line 1041
    .line 1042
    :goto_14
    iget v4, v1, Lcom/google/crypto/tink/shaded/protobuf/T;->j:I

    .line 1043
    .line 1044
    if-ge v2, v4, :cond_1a

    .line 1045
    .line 1046
    iget-object v4, v1, Lcom/google/crypto/tink/shaded/protobuf/T;->h:[I

    .line 1047
    .line 1048
    aget v4, v4, v2

    .line 1049
    .line 1050
    const/4 v5, 0x0

    .line 1051
    invoke-virtual {v1, v15, v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/T;->m(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 1052
    .line 1053
    .line 1054
    add-int/lit8 v2, v2, 0x1

    .line 1055
    .line 1056
    goto :goto_14

    .line 1057
    :cond_1a
    if-nez v6, :cond_1c

    .line 1058
    .line 1059
    move/from16 v2, p4

    .line 1060
    .line 1061
    if-ne v0, v2, :cond_1b

    .line 1062
    .line 1063
    goto :goto_15

    .line 1064
    :cond_1b
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/C;->f()Lcom/google/crypto/tink/shaded/protobuf/C;

    .line 1065
    .line 1066
    .line 1067
    move-result-object v0

    .line 1068
    throw v0

    .line 1069
    :cond_1c
    move/from16 v2, p4

    .line 1070
    .line 1071
    if-gt v0, v2, :cond_1d

    .line 1072
    .line 1073
    if-ne v3, v6, :cond_1d

    .line 1074
    .line 1075
    :goto_15
    return v0

    .line 1076
    :cond_1d
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/C;->f()Lcom/google/crypto/tink/shaded/protobuf/C;

    .line 1077
    .line 1078
    .line 1079
    move-result-object v0

    .line 1080
    throw v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_a
        :pswitch_3
        :pswitch_8
        :pswitch_9
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final K(Ljava/lang/Object;[BIILcom/google/crypto/tink/shaded/protobuf/d;)V
    .locals 30

    .line 1
    move-object/from16 v14, p0

    .line 2
    .line 3
    move-object/from16 v15, p1

    .line 4
    .line 5
    move-object/from16 v13, p2

    .line 6
    .line 7
    move/from16 v11, p4

    .line 8
    .line 9
    move-object/from16 v12, p5

    .line 10
    .line 11
    invoke-static/range {p1 .. p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->l(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    sget-object v10, Lcom/google/crypto/tink/shaded/protobuf/T;->p:Lsun/misc/Unsafe;

    .line 15
    .line 16
    const/4 v9, 0x0

    .line 17
    move/from16 v0, p3

    .line 18
    .line 19
    move v2, v9

    .line 20
    move v5, v2

    .line 21
    const/4 v1, -0x1

    .line 22
    const v6, 0xfffff

    .line 23
    .line 24
    .line 25
    :goto_0
    if-ge v0, v11, :cond_17

    .line 26
    .line 27
    add-int/lit8 v3, v0, 0x1

    .line 28
    .line 29
    aget-byte v0, v13, v0

    .line 30
    .line 31
    if-gez v0, :cond_0

    .line 32
    .line 33
    invoke-static {v0, v13, v3, v12}, La/a;->T(I[BILcom/google/crypto/tink/shaded/protobuf/d;)I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    iget v3, v12, Lcom/google/crypto/tink/shaded/protobuf/d;->a:I

    .line 38
    .line 39
    move v4, v0

    .line 40
    move/from16 v16, v3

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_0
    move/from16 v16, v0

    .line 44
    .line 45
    move v4, v3

    .line 46
    :goto_1
    ushr-int/lit8 v3, v16, 0x3

    .line 47
    .line 48
    and-int/lit8 v0, v16, 0x7

    .line 49
    .line 50
    iget v8, v14, Lcom/google/crypto/tink/shaded/protobuf/T;->d:I

    .line 51
    .line 52
    iget v7, v14, Lcom/google/crypto/tink/shaded/protobuf/T;->c:I

    .line 53
    .line 54
    if-le v3, v1, :cond_2

    .line 55
    .line 56
    div-int/lit8 v2, v2, 0x3

    .line 57
    .line 58
    if-lt v3, v7, :cond_1

    .line 59
    .line 60
    if-gt v3, v8, :cond_1

    .line 61
    .line 62
    invoke-virtual {v14, v3, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->T(II)I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    goto :goto_2

    .line 67
    :cond_1
    const/4 v1, -0x1

    .line 68
    :goto_2
    move v8, v1

    .line 69
    const/4 v7, -0x1

    .line 70
    goto :goto_3

    .line 71
    :cond_2
    if-lt v3, v7, :cond_1

    .line 72
    .line 73
    if-gt v3, v8, :cond_1

    .line 74
    .line 75
    invoke-virtual {v14, v3, v9}, Lcom/google/crypto/tink/shaded/protobuf/T;->T(II)I

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    goto :goto_2

    .line 80
    :goto_3
    if-ne v8, v7, :cond_3

    .line 81
    .line 82
    move/from16 v19, v3

    .line 83
    .line 84
    move v2, v4

    .line 85
    move/from16 v26, v5

    .line 86
    .line 87
    move/from16 v17, v7

    .line 88
    .line 89
    move/from16 v18, v9

    .line 90
    .line 91
    move/from16 v27, v18

    .line 92
    .line 93
    move-object/from16 v28, v10

    .line 94
    .line 95
    goto/16 :goto_12

    .line 96
    .line 97
    :cond_3
    add-int/lit8 v1, v8, 0x1

    .line 98
    .line 99
    iget-object v2, v14, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 100
    .line 101
    aget v1, v2, v1

    .line 102
    .line 103
    invoke-static {v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->W(I)I

    .line 104
    .line 105
    .line 106
    move-result v11

    .line 107
    const v17, 0xfffff

    .line 108
    .line 109
    .line 110
    and-int v7, v1, v17

    .line 111
    .line 112
    move/from16 v19, v3

    .line 113
    .line 114
    move/from16 p3, v4

    .line 115
    .line 116
    int-to-long v3, v7

    .line 117
    const/16 v7, 0x11

    .line 118
    .line 119
    if-gt v11, v7, :cond_c

    .line 120
    .line 121
    add-int/lit8 v7, v8, 0x2

    .line 122
    .line 123
    aget v2, v2, v7

    .line 124
    .line 125
    ushr-int/lit8 v7, v2, 0x14

    .line 126
    .line 127
    const/4 v9, 0x1

    .line 128
    shl-int v7, v9, v7

    .line 129
    .line 130
    const v9, 0xfffff

    .line 131
    .line 132
    .line 133
    and-int/2addr v2, v9

    .line 134
    move/from16 v17, v7

    .line 135
    .line 136
    if-eq v2, v6, :cond_6

    .line 137
    .line 138
    if-eq v6, v9, :cond_4

    .line 139
    .line 140
    int-to-long v6, v6

    .line 141
    invoke-virtual {v10, v15, v6, v7, v5}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 142
    .line 143
    .line 144
    :cond_4
    if-eq v2, v9, :cond_5

    .line 145
    .line 146
    int-to-long v5, v2

    .line 147
    invoke-virtual {v10, v15, v5, v6}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 148
    .line 149
    .line 150
    move-result v5

    .line 151
    :cond_5
    move v7, v2

    .line 152
    :goto_4
    move v6, v5

    .line 153
    goto :goto_5

    .line 154
    :cond_6
    move v7, v6

    .line 155
    goto :goto_4

    .line 156
    :goto_5
    const/4 v2, 0x5

    .line 157
    packed-switch v11, :pswitch_data_0

    .line 158
    .line 159
    .line 160
    :cond_7
    move/from16 v11, p3

    .line 161
    .line 162
    goto/16 :goto_c

    .line 163
    .line 164
    :pswitch_0
    if-nez v0, :cond_7

    .line 165
    .line 166
    move/from16 v5, p3

    .line 167
    .line 168
    invoke-static {v13, v5, v12}, La/a;->W([BILcom/google/crypto/tink/shaded/protobuf/d;)I

    .line 169
    .line 170
    .line 171
    move-result v11

    .line 172
    iget-wide v0, v12, Lcom/google/crypto/tink/shaded/protobuf/d;->b:J

    .line 173
    .line 174
    invoke-static {v0, v1}, LZ0/d;->e(J)J

    .line 175
    .line 176
    .line 177
    move-result-wide v21

    .line 178
    move-object v0, v10

    .line 179
    move-object/from16 v1, p1

    .line 180
    .line 181
    move-wide v2, v3

    .line 182
    move-wide/from16 v4, v21

    .line 183
    .line 184
    invoke-virtual/range {v0 .. v5}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    .line 185
    .line 186
    .line 187
    :goto_6
    or-int v5, v6, v17

    .line 188
    .line 189
    move v6, v7

    .line 190
    move v2, v8

    .line 191
    move v0, v11

    .line 192
    :goto_7
    move/from16 v1, v19

    .line 193
    .line 194
    const/4 v9, 0x0

    .line 195
    move/from16 v11, p4

    .line 196
    .line 197
    goto/16 :goto_0

    .line 198
    .line 199
    :pswitch_1
    move/from16 v5, p3

    .line 200
    .line 201
    if-nez v0, :cond_8

    .line 202
    .line 203
    invoke-static {v13, v5, v12}, La/a;->U([BILcom/google/crypto/tink/shaded/protobuf/d;)I

    .line 204
    .line 205
    .line 206
    move-result v0

    .line 207
    iget v1, v12, Lcom/google/crypto/tink/shaded/protobuf/d;->a:I

    .line 208
    .line 209
    invoke-static {v1}, LZ0/d;->d(I)I

    .line 210
    .line 211
    .line 212
    move-result v1

    .line 213
    invoke-virtual {v10, v15, v3, v4, v1}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 214
    .line 215
    .line 216
    :goto_8
    or-int v5, v6, v17

    .line 217
    .line 218
    move/from16 v11, p4

    .line 219
    .line 220
    move v6, v7

    .line 221
    move v2, v8

    .line 222
    move/from16 v1, v19

    .line 223
    .line 224
    const/4 v9, 0x0

    .line 225
    goto/16 :goto_0

    .line 226
    .line 227
    :cond_8
    move v11, v5

    .line 228
    goto/16 :goto_c

    .line 229
    .line 230
    :pswitch_2
    move/from16 v5, p3

    .line 231
    .line 232
    if-nez v0, :cond_8

    .line 233
    .line 234
    invoke-static {v13, v5, v12}, La/a;->U([BILcom/google/crypto/tink/shaded/protobuf/d;)I

    .line 235
    .line 236
    .line 237
    move-result v0

    .line 238
    iget v1, v12, Lcom/google/crypto/tink/shaded/protobuf/d;->a:I

    .line 239
    .line 240
    invoke-virtual {v10, v15, v3, v4, v1}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 241
    .line 242
    .line 243
    goto :goto_8

    .line 244
    :pswitch_3
    move/from16 v5, p3

    .line 245
    .line 246
    const/4 v1, 0x2

    .line 247
    if-ne v0, v1, :cond_8

    .line 248
    .line 249
    invoke-static {v13, v5, v12}, La/a;->q([BILcom/google/crypto/tink/shaded/protobuf/d;)I

    .line 250
    .line 251
    .line 252
    move-result v0

    .line 253
    iget-object v1, v12, Lcom/google/crypto/tink/shaded/protobuf/d;->c:Ljava/lang/Object;

    .line 254
    .line 255
    invoke-virtual {v10, v15, v3, v4, v1}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 256
    .line 257
    .line 258
    goto :goto_8

    .line 259
    :pswitch_4
    move/from16 v5, p3

    .line 260
    .line 261
    const/4 v1, 0x2

    .line 262
    if-ne v0, v1, :cond_8

    .line 263
    .line 264
    invoke-virtual {v14, v8, v15}, Lcom/google/crypto/tink/shaded/protobuf/T;->A(ILjava/lang/Object;)Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v11

    .line 268
    invoke-virtual {v14, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 269
    .line 270
    .line 271
    move-result-object v1

    .line 272
    move-object v0, v11

    .line 273
    move-object/from16 v2, p2

    .line 274
    .line 275
    move v3, v5

    .line 276
    move/from16 v4, p4

    .line 277
    .line 278
    move-object/from16 v5, p5

    .line 279
    .line 280
    invoke-static/range {v0 .. v5}, La/a;->l0(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/c0;[BIILcom/google/crypto/tink/shaded/protobuf/d;)I

    .line 281
    .line 282
    .line 283
    move-result v0

    .line 284
    invoke-virtual {v14, v15, v8, v11}, Lcom/google/crypto/tink/shaded/protobuf/T;->U(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 285
    .line 286
    .line 287
    goto :goto_8

    .line 288
    :pswitch_5
    move/from16 v5, p3

    .line 289
    .line 290
    const/4 v2, 0x2

    .line 291
    if-ne v0, v2, :cond_8

    .line 292
    .line 293
    const/high16 v0, 0x20000000

    .line 294
    .line 295
    and-int/2addr v0, v1

    .line 296
    if-nez v0, :cond_9

    .line 297
    .line 298
    invoke-static {v13, v5, v12}, La/a;->N([BILcom/google/crypto/tink/shaded/protobuf/d;)I

    .line 299
    .line 300
    .line 301
    move-result v0

    .line 302
    goto :goto_9

    .line 303
    :cond_9
    invoke-static {v13, v5, v12}, La/a;->Q([BILcom/google/crypto/tink/shaded/protobuf/d;)I

    .line 304
    .line 305
    .line 306
    move-result v0

    .line 307
    :goto_9
    iget-object v1, v12, Lcom/google/crypto/tink/shaded/protobuf/d;->c:Ljava/lang/Object;

    .line 308
    .line 309
    invoke-virtual {v10, v15, v3, v4, v1}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 310
    .line 311
    .line 312
    goto :goto_8

    .line 313
    :pswitch_6
    move/from16 v5, p3

    .line 314
    .line 315
    if-nez v0, :cond_8

    .line 316
    .line 317
    invoke-static {v13, v5, v12}, La/a;->W([BILcom/google/crypto/tink/shaded/protobuf/d;)I

    .line 318
    .line 319
    .line 320
    move-result v0

    .line 321
    iget-wide v1, v12, Lcom/google/crypto/tink/shaded/protobuf/d;->b:J

    .line 322
    .line 323
    const-wide/16 v23, 0x0

    .line 324
    .line 325
    cmp-long v1, v1, v23

    .line 326
    .line 327
    if-eqz v1, :cond_a

    .line 328
    .line 329
    const/4 v1, 0x1

    .line 330
    goto :goto_a

    .line 331
    :cond_a
    const/4 v1, 0x0

    .line 332
    :goto_a
    invoke-static {v15, v3, v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/o0;->n(Ljava/lang/Object;JZ)V

    .line 333
    .line 334
    .line 335
    goto :goto_8

    .line 336
    :pswitch_7
    move/from16 v5, p3

    .line 337
    .line 338
    if-ne v0, v2, :cond_8

    .line 339
    .line 340
    invoke-static {v13, v5}, La/a;->u([BI)I

    .line 341
    .line 342
    .line 343
    move-result v0

    .line 344
    invoke-virtual {v10, v15, v3, v4, v0}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 345
    .line 346
    .line 347
    add-int/lit8 v0, v5, 0x4

    .line 348
    .line 349
    goto/16 :goto_8

    .line 350
    .line 351
    :pswitch_8
    move/from16 v5, p3

    .line 352
    .line 353
    const/4 v1, 0x1

    .line 354
    if-ne v0, v1, :cond_8

    .line 355
    .line 356
    invoke-static {v13, v5}, La/a;->w([BI)J

    .line 357
    .line 358
    .line 359
    move-result-wide v21

    .line 360
    move-object v0, v10

    .line 361
    move-object/from16 v1, p1

    .line 362
    .line 363
    move-wide v2, v3

    .line 364
    move v11, v5

    .line 365
    move-wide/from16 v4, v21

    .line 366
    .line 367
    invoke-virtual/range {v0 .. v5}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    .line 368
    .line 369
    .line 370
    :goto_b
    add-int/lit8 v0, v11, 0x8

    .line 371
    .line 372
    goto/16 :goto_8

    .line 373
    .line 374
    :pswitch_9
    move/from16 v11, p3

    .line 375
    .line 376
    if-nez v0, :cond_b

    .line 377
    .line 378
    invoke-static {v13, v11, v12}, La/a;->U([BILcom/google/crypto/tink/shaded/protobuf/d;)I

    .line 379
    .line 380
    .line 381
    move-result v0

    .line 382
    iget v1, v12, Lcom/google/crypto/tink/shaded/protobuf/d;->a:I

    .line 383
    .line 384
    invoke-virtual {v10, v15, v3, v4, v1}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 385
    .line 386
    .line 387
    goto/16 :goto_8

    .line 388
    .line 389
    :pswitch_a
    move/from16 v11, p3

    .line 390
    .line 391
    if-nez v0, :cond_b

    .line 392
    .line 393
    invoke-static {v13, v11, v12}, La/a;->W([BILcom/google/crypto/tink/shaded/protobuf/d;)I

    .line 394
    .line 395
    .line 396
    move-result v11

    .line 397
    iget-wide v1, v12, Lcom/google/crypto/tink/shaded/protobuf/d;->b:J

    .line 398
    .line 399
    move-object v0, v10

    .line 400
    move-wide/from16 v21, v1

    .line 401
    .line 402
    move-object/from16 v1, p1

    .line 403
    .line 404
    move-wide v2, v3

    .line 405
    move-wide/from16 v4, v21

    .line 406
    .line 407
    invoke-virtual/range {v0 .. v5}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    .line 408
    .line 409
    .line 410
    goto/16 :goto_6

    .line 411
    .line 412
    :pswitch_b
    move/from16 v11, p3

    .line 413
    .line 414
    if-ne v0, v2, :cond_b

    .line 415
    .line 416
    invoke-static {v13, v11}, La/a;->y([BI)F

    .line 417
    .line 418
    .line 419
    move-result v0

    .line 420
    invoke-static {v15, v3, v4, v0}, Lcom/google/crypto/tink/shaded/protobuf/o0;->s(Ljava/lang/Object;JF)V

    .line 421
    .line 422
    .line 423
    add-int/lit8 v0, v11, 0x4

    .line 424
    .line 425
    goto/16 :goto_8

    .line 426
    .line 427
    :pswitch_c
    move/from16 v11, p3

    .line 428
    .line 429
    const/4 v1, 0x1

    .line 430
    if-ne v0, v1, :cond_b

    .line 431
    .line 432
    invoke-static {v13, v11}, La/a;->s([BI)D

    .line 433
    .line 434
    .line 435
    move-result-wide v0

    .line 436
    invoke-static {v15, v3, v4, v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/o0;->r(Ljava/lang/Object;JD)V

    .line 437
    .line 438
    .line 439
    goto :goto_b

    .line 440
    :cond_b
    :goto_c
    move/from16 v26, v6

    .line 441
    .line 442
    move v6, v7

    .line 443
    move/from16 v27, v8

    .line 444
    .line 445
    move-object/from16 v28, v10

    .line 446
    .line 447
    move v2, v11

    .line 448
    const/16 v17, -0x1

    .line 449
    .line 450
    const/16 v18, 0x0

    .line 451
    .line 452
    goto/16 :goto_12

    .line 453
    .line 454
    :cond_c
    move/from16 v7, p3

    .line 455
    .line 456
    const v9, 0xfffff

    .line 457
    .line 458
    .line 459
    const/16 v2, 0x1b

    .line 460
    .line 461
    if-ne v11, v2, :cond_10

    .line 462
    .line 463
    const/4 v2, 0x2

    .line 464
    if-ne v0, v2, :cond_f

    .line 465
    .line 466
    invoke-virtual {v10, v15, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 467
    .line 468
    .line 469
    move-result-object v0

    .line 470
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 471
    .line 472
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/b;

    .line 473
    .line 474
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/b;->h()Z

    .line 475
    .line 476
    .line 477
    move-result v1

    .line 478
    if-nez v1, :cond_e

    .line 479
    .line 480
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 481
    .line 482
    .line 483
    move-result v1

    .line 484
    if-nez v1, :cond_d

    .line 485
    .line 486
    const/16 v1, 0xa

    .line 487
    .line 488
    goto :goto_d

    .line 489
    :cond_d
    mul-int/lit8 v1, v1, 0x2

    .line 490
    .line 491
    :goto_d
    invoke-interface {v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->d(I)Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 492
    .line 493
    .line 494
    move-result-object v0

    .line 495
    invoke-virtual {v10, v15, v3, v4, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 496
    .line 497
    .line 498
    :cond_e
    move-object v11, v0

    .line 499
    invoke-virtual {v14, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 500
    .line 501
    .line 502
    move-result-object v0

    .line 503
    move/from16 v1, v16

    .line 504
    .line 505
    move-object/from16 v2, p2

    .line 506
    .line 507
    move v3, v7

    .line 508
    move/from16 v4, p4

    .line 509
    .line 510
    move v7, v5

    .line 511
    move-object v5, v11

    .line 512
    move v11, v6

    .line 513
    move-object/from16 v6, p5

    .line 514
    .line 515
    invoke-static/range {v0 .. v6}, La/a;->B(Lcom/google/crypto/tink/shaded/protobuf/c0;I[BIILcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/d;)I

    .line 516
    .line 517
    .line 518
    move-result v0

    .line 519
    move v5, v7

    .line 520
    move v2, v8

    .line 521
    move v6, v11

    .line 522
    goto/16 :goto_7

    .line 523
    .line 524
    :cond_f
    move v11, v6

    .line 525
    move/from16 v26, v5

    .line 526
    .line 527
    move v14, v7

    .line 528
    move/from16 v27, v8

    .line 529
    .line 530
    move-object/from16 v28, v10

    .line 531
    .line 532
    move/from16 v25, v11

    .line 533
    .line 534
    const/16 v17, -0x1

    .line 535
    .line 536
    const/16 v18, 0x0

    .line 537
    .line 538
    goto/16 :goto_11

    .line 539
    .line 540
    :cond_10
    move/from16 v29, v6

    .line 541
    .line 542
    move v6, v5

    .line 543
    move/from16 v5, v29

    .line 544
    .line 545
    const/16 v2, 0x31

    .line 546
    .line 547
    if-gt v11, v2, :cond_12

    .line 548
    .line 549
    int-to-long v1, v1

    .line 550
    move/from16 p3, v0

    .line 551
    .line 552
    move-object/from16 v0, p0

    .line 553
    .line 554
    move-wide/from16 v21, v1

    .line 555
    .line 556
    move-object/from16 v1, p1

    .line 557
    .line 558
    move-object/from16 v2, p2

    .line 559
    .line 560
    move-wide/from16 v23, v3

    .line 561
    .line 562
    move v3, v7

    .line 563
    move/from16 v4, p4

    .line 564
    .line 565
    move/from16 v25, v5

    .line 566
    .line 567
    move/from16 v5, v16

    .line 568
    .line 569
    move/from16 v26, v6

    .line 570
    .line 571
    move/from16 v6, p3

    .line 572
    .line 573
    move v14, v7

    .line 574
    const/16 v17, -0x1

    .line 575
    .line 576
    move v7, v8

    .line 577
    move/from16 v27, v8

    .line 578
    .line 579
    const/16 v18, 0x0

    .line 580
    .line 581
    move-wide/from16 v8, v21

    .line 582
    .line 583
    move-object/from16 v28, v10

    .line 584
    .line 585
    move v10, v11

    .line 586
    move-wide/from16 v11, v23

    .line 587
    .line 588
    move-object/from16 v13, p5

    .line 589
    .line 590
    invoke-virtual/range {v0 .. v13}, Lcom/google/crypto/tink/shaded/protobuf/T;->L(Ljava/lang/Object;[BIIIIIJIJLcom/google/crypto/tink/shaded/protobuf/d;)I

    .line 591
    .line 592
    .line 593
    move-result v0

    .line 594
    if-eq v0, v14, :cond_11

    .line 595
    .line 596
    move-object/from16 v14, p0

    .line 597
    .line 598
    move-object/from16 v13, p2

    .line 599
    .line 600
    move/from16 v11, p4

    .line 601
    .line 602
    move-object/from16 v12, p5

    .line 603
    .line 604
    move/from16 v9, v18

    .line 605
    .line 606
    move/from16 v1, v19

    .line 607
    .line 608
    move/from16 v6, v25

    .line 609
    .line 610
    :goto_e
    move/from16 v5, v26

    .line 611
    .line 612
    move/from16 v2, v27

    .line 613
    .line 614
    :goto_f
    move-object/from16 v10, v28

    .line 615
    .line 616
    goto/16 :goto_0

    .line 617
    .line 618
    :cond_11
    move v2, v0

    .line 619
    :goto_10
    move/from16 v6, v25

    .line 620
    .line 621
    goto/16 :goto_12

    .line 622
    .line 623
    :cond_12
    move/from16 p3, v0

    .line 624
    .line 625
    move-wide/from16 v23, v3

    .line 626
    .line 627
    move/from16 v25, v5

    .line 628
    .line 629
    move/from16 v26, v6

    .line 630
    .line 631
    move v14, v7

    .line 632
    move/from16 v27, v8

    .line 633
    .line 634
    move-object/from16 v28, v10

    .line 635
    .line 636
    const/16 v17, -0x1

    .line 637
    .line 638
    const/16 v18, 0x0

    .line 639
    .line 640
    const/16 v0, 0x32

    .line 641
    .line 642
    if-ne v11, v0, :cond_14

    .line 643
    .line 644
    move/from16 v7, p3

    .line 645
    .line 646
    const/4 v0, 0x2

    .line 647
    if-eq v7, v0, :cond_13

    .line 648
    .line 649
    :goto_11
    move v2, v14

    .line 650
    goto :goto_10

    .line 651
    :cond_13
    move-object/from16 v14, p0

    .line 652
    .line 653
    move-wide/from16 v9, v23

    .line 654
    .line 655
    move/from16 v13, v27

    .line 656
    .line 657
    invoke-virtual {v14, v13, v9, v10, v15}, Lcom/google/crypto/tink/shaded/protobuf/T;->H(IJLjava/lang/Object;)V

    .line 658
    .line 659
    .line 660
    const/4 v0, 0x0

    .line 661
    throw v0

    .line 662
    :cond_14
    move/from16 v7, p3

    .line 663
    .line 664
    move v12, v14

    .line 665
    move-wide/from16 v9, v23

    .line 666
    .line 667
    move/from16 v13, v27

    .line 668
    .line 669
    move-object/from16 v14, p0

    .line 670
    .line 671
    move-object/from16 v0, p0

    .line 672
    .line 673
    move v8, v1

    .line 674
    move-object/from16 v1, p1

    .line 675
    .line 676
    move-object/from16 v2, p2

    .line 677
    .line 678
    move v3, v12

    .line 679
    move/from16 v4, p4

    .line 680
    .line 681
    move/from16 v5, v16

    .line 682
    .line 683
    move/from16 v6, v19

    .line 684
    .line 685
    move-wide/from16 v20, v9

    .line 686
    .line 687
    move v9, v11

    .line 688
    move-wide/from16 v10, v20

    .line 689
    .line 690
    move v14, v12

    .line 691
    move v12, v13

    .line 692
    move/from16 v20, v13

    .line 693
    .line 694
    move-object/from16 v13, p5

    .line 695
    .line 696
    invoke-virtual/range {v0 .. v13}, Lcom/google/crypto/tink/shaded/protobuf/T;->I(Ljava/lang/Object;[BIIIIIIIJILcom/google/crypto/tink/shaded/protobuf/d;)I

    .line 697
    .line 698
    .line 699
    move-result v0

    .line 700
    if-eq v0, v14, :cond_15

    .line 701
    .line 702
    move-object/from16 v14, p0

    .line 703
    .line 704
    move-object/from16 v13, p2

    .line 705
    .line 706
    move/from16 v11, p4

    .line 707
    .line 708
    move-object/from16 v12, p5

    .line 709
    .line 710
    move/from16 v9, v18

    .line 711
    .line 712
    move/from16 v1, v19

    .line 713
    .line 714
    move/from16 v2, v20

    .line 715
    .line 716
    move/from16 v6, v25

    .line 717
    .line 718
    move/from16 v5, v26

    .line 719
    .line 720
    goto :goto_f

    .line 721
    :cond_15
    move v2, v0

    .line 722
    move/from16 v27, v20

    .line 723
    .line 724
    goto :goto_10

    .line 725
    :goto_12
    move-object v0, v15

    .line 726
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 727
    .line 728
    iget-object v1, v0, Lcom/google/crypto/tink/shaded/protobuf/w;->unknownFields:Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 729
    .line 730
    sget-object v3, Lcom/google/crypto/tink/shaded/protobuf/f0;->f:Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 731
    .line 732
    if-ne v1, v3, :cond_16

    .line 733
    .line 734
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/f0;->c()Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 735
    .line 736
    .line 737
    move-result-object v1

    .line 738
    iput-object v1, v0, Lcom/google/crypto/tink/shaded/protobuf/w;->unknownFields:Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 739
    .line 740
    :cond_16
    move-object v4, v1

    .line 741
    move/from16 v0, v16

    .line 742
    .line 743
    move-object/from16 v1, p2

    .line 744
    .line 745
    move/from16 v3, p4

    .line 746
    .line 747
    move-object/from16 v5, p5

    .line 748
    .line 749
    invoke-static/range {v0 .. v5}, La/a;->R(I[BIILcom/google/crypto/tink/shaded/protobuf/f0;Lcom/google/crypto/tink/shaded/protobuf/d;)I

    .line 750
    .line 751
    .line 752
    move-result v0

    .line 753
    move-object/from16 v14, p0

    .line 754
    .line 755
    move-object/from16 v13, p2

    .line 756
    .line 757
    move/from16 v11, p4

    .line 758
    .line 759
    move-object/from16 v12, p5

    .line 760
    .line 761
    move/from16 v9, v18

    .line 762
    .line 763
    move/from16 v1, v19

    .line 764
    .line 765
    goto/16 :goto_e

    .line 766
    .line 767
    :cond_17
    move/from16 v26, v5

    .line 768
    .line 769
    move v7, v6

    .line 770
    move-object/from16 v28, v10

    .line 771
    .line 772
    const v1, 0xfffff

    .line 773
    .line 774
    .line 775
    if-eq v7, v1, :cond_18

    .line 776
    .line 777
    int-to-long v1, v7

    .line 778
    move/from16 v5, v26

    .line 779
    .line 780
    move-object/from16 v3, v28

    .line 781
    .line 782
    invoke-virtual {v3, v15, v1, v2, v5}, Lsun/misc/Unsafe;->putInt(Ljava/lang/Object;JI)V

    .line 783
    .line 784
    .line 785
    :cond_18
    move/from16 v1, p4

    .line 786
    .line 787
    if-ne v0, v1, :cond_19

    .line 788
    .line 789
    return-void

    .line 790
    :cond_19
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/C;->f()Lcom/google/crypto/tink/shaded/protobuf/C;

    .line 791
    .line 792
    .line 793
    move-result-object v0

    .line 794
    throw v0

    .line 795
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_9
        :pswitch_2
        :pswitch_7
        :pswitch_8
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final L(Ljava/lang/Object;[BIIIIIJIJLcom/google/crypto/tink/shaded/protobuf/d;)I
    .locals 13

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move/from16 v3, p3

    move/from16 v4, p6

    move/from16 v7, p7

    move-wide/from16 v5, p11

    move-object/from16 v8, p13

    .line 1
    sget-object v9, Lcom/google/crypto/tink/shaded/protobuf/T;->p:Lsun/misc/Unsafe;

    invoke-virtual {v9, p1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lcom/google/crypto/tink/shaded/protobuf/z;

    .line 2
    check-cast v10, Lcom/google/crypto/tink/shaded/protobuf/b;

    invoke-virtual {v10}, Lcom/google/crypto/tink/shaded/protobuf/b;->h()Z

    move-result v11

    const/4 v12, 0x2

    if-nez v11, :cond_1

    .line 3
    invoke-interface {v10}, Ljava/util/List;->size()I

    move-result v11

    if-nez v11, :cond_0

    const/16 v11, 0xa

    goto :goto_0

    :cond_0
    mul-int/2addr v11, v12

    .line 4
    :goto_0
    invoke-interface {v10, v11}, Lcom/google/crypto/tink/shaded/protobuf/z;->d(I)Lcom/google/crypto/tink/shaded/protobuf/z;

    move-result-object v10

    .line 5
    invoke-virtual {v9, p1, v5, v6, v10}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    :cond_1
    const/4 v1, 0x1

    const/4 v5, 0x5

    packed-switch p10, :pswitch_data_0

    goto/16 :goto_2

    :pswitch_0
    const/4 v1, 0x3

    if-ne v4, v1, :cond_d

    .line 6
    invoke-virtual {p0, v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    move-result-object v1

    move-object/from16 p6, v1

    move/from16 p7, p5

    move-object/from16 p8, p2

    move/from16 p9, p3

    move/from16 p10, p4

    move-object/from16 p11, v10

    move-object/from16 p12, p13

    .line 7
    invoke-static/range {p6 .. p12}, La/a;->A(Lcom/google/crypto/tink/shaded/protobuf/c0;I[BIILcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v1

    goto/16 :goto_3

    :pswitch_1
    if-ne v4, v12, :cond_2

    .line 8
    invoke-static {p2, v3, v10, v8}, La/a;->I([BILcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v1

    goto/16 :goto_3

    :cond_2
    if-nez v4, :cond_d

    move-object/from16 p6, p2

    move/from16 p7, p3

    move/from16 p8, p4

    move-object/from16 p9, v10

    move-object/from16 p10, p13

    .line 9
    invoke-static/range {p5 .. p10}, La/a;->M(I[BIILcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v1

    goto/16 :goto_3

    :pswitch_2
    if-ne v4, v12, :cond_3

    .line 10
    invoke-static {p2, v3, v10, v8}, La/a;->H([BILcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v1

    goto/16 :goto_3

    :cond_3
    if-nez v4, :cond_d

    move-object/from16 p6, p2

    move/from16 p7, p3

    move/from16 p8, p4

    move-object/from16 p9, v10

    move-object/from16 p10, p13

    .line 11
    invoke-static/range {p5 .. p10}, La/a;->L(I[BIILcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v1

    goto/16 :goto_3

    :pswitch_3
    if-ne v4, v12, :cond_4

    .line 12
    invoke-static {p2, v3, v10, v8}, La/a;->J([BILcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v1

    goto :goto_1

    :cond_4
    if-nez v4, :cond_d

    move/from16 v1, p5

    move-object v2, p2

    move/from16 v3, p3

    move/from16 v4, p4

    move-object v5, v10

    move-object/from16 v6, p13

    .line 13
    invoke-static/range {v1 .. v6}, La/a;->V(I[BIILcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v1

    .line 14
    :goto_1
    invoke-virtual {p0, v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->n(I)V

    .line 15
    sget-object v2, Lcom/google/crypto/tink/shaded/protobuf/d0;->a:Ljava/lang/Class;

    goto/16 :goto_3

    :pswitch_4
    if-ne v4, v12, :cond_d

    move-object/from16 p6, p2

    move/from16 p7, p3

    move/from16 p8, p4

    move-object/from16 p9, v10

    move-object/from16 p10, p13

    .line 16
    invoke-static/range {p5 .. p10}, La/a;->r(I[BIILcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v1

    goto/16 :goto_3

    :pswitch_5
    if-ne v4, v12, :cond_d

    .line 17
    invoke-virtual {p0, v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    move-result-object v1

    move-object/from16 p6, v1

    move/from16 p7, p5

    move-object/from16 p8, p2

    move/from16 p9, p3

    move/from16 p10, p4

    move-object/from16 p11, v10

    move-object/from16 p12, p13

    .line 18
    invoke-static/range {p6 .. p12}, La/a;->B(Lcom/google/crypto/tink/shaded/protobuf/c0;I[BIILcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v1

    goto/16 :goto_3

    :pswitch_6
    if-ne v4, v12, :cond_d

    const-wide/32 v4, 0x20000000

    and-long v4, p8, v4

    const-wide/16 v6, 0x0

    cmp-long v1, v4, v6

    if-nez v1, :cond_5

    move-object/from16 p6, p2

    move/from16 p7, p3

    move/from16 p8, p4

    move-object/from16 p9, v10

    move-object/from16 p10, p13

    .line 19
    invoke-static/range {p5 .. p10}, La/a;->O(I[BIILcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v1

    goto/16 :goto_3

    :cond_5
    move-object/from16 p6, p2

    move/from16 p7, p3

    move/from16 p8, p4

    move-object/from16 p9, v10

    move-object/from16 p10, p13

    .line 20
    invoke-static/range {p5 .. p10}, La/a;->P(I[BIILcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v1

    goto/16 :goto_3

    :pswitch_7
    if-ne v4, v12, :cond_6

    .line 21
    invoke-static {p2, v3, v10, v8}, La/a;->C([BILcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v1

    goto/16 :goto_3

    :cond_6
    if-nez v4, :cond_d

    move-object/from16 p6, p2

    move/from16 p7, p3

    move/from16 p8, p4

    move-object/from16 p9, v10

    move-object/from16 p10, p13

    .line 22
    invoke-static/range {p5 .. p10}, La/a;->p(I[BIILcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v1

    goto/16 :goto_3

    :pswitch_8
    if-ne v4, v12, :cond_7

    .line 23
    invoke-static {p2, v3, v10, v8}, La/a;->E([BILcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v1

    goto/16 :goto_3

    :cond_7
    if-ne v4, v5, :cond_d

    move-object/from16 p6, p2

    move/from16 p7, p3

    move/from16 p8, p4

    move-object/from16 p9, v10

    move-object/from16 p10, p13

    .line 24
    invoke-static/range {p5 .. p10}, La/a;->v(I[BIILcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v1

    goto/16 :goto_3

    :pswitch_9
    if-ne v4, v12, :cond_8

    .line 25
    invoke-static {p2, v3, v10, v8}, La/a;->F([BILcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v1

    goto/16 :goto_3

    :cond_8
    if-ne v4, v1, :cond_d

    move-object/from16 p6, p2

    move/from16 p7, p3

    move/from16 p8, p4

    move-object/from16 p9, v10

    move-object/from16 p10, p13

    .line 26
    invoke-static/range {p5 .. p10}, La/a;->x(I[BIILcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v1

    goto/16 :goto_3

    :pswitch_a
    if-ne v4, v12, :cond_9

    .line 27
    invoke-static {p2, v3, v10, v8}, La/a;->J([BILcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v1

    goto/16 :goto_3

    :cond_9
    if-nez v4, :cond_d

    move-object/from16 p6, p2

    move/from16 p7, p3

    move/from16 p8, p4

    move-object/from16 p9, v10

    move-object/from16 p10, p13

    .line 28
    invoke-static/range {p5 .. p10}, La/a;->V(I[BIILcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v1

    goto :goto_3

    :pswitch_b
    if-ne v4, v12, :cond_a

    .line 29
    invoke-static {p2, v3, v10, v8}, La/a;->K([BILcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v1

    goto :goto_3

    :cond_a
    if-nez v4, :cond_d

    move-object/from16 p6, p2

    move/from16 p7, p3

    move/from16 p8, p4

    move-object/from16 p9, v10

    move-object/from16 p10, p13

    .line 30
    invoke-static/range {p5 .. p10}, La/a;->X(I[BIILcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v1

    goto :goto_3

    :pswitch_c
    if-ne v4, v12, :cond_b

    .line 31
    invoke-static {p2, v3, v10, v8}, La/a;->G([BILcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v1

    goto :goto_3

    :cond_b
    if-ne v4, v5, :cond_d

    move-object/from16 p6, p2

    move/from16 p7, p3

    move/from16 p8, p4

    move-object/from16 p9, v10

    move-object/from16 p10, p13

    .line 32
    invoke-static/range {p5 .. p10}, La/a;->z(I[BIILcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v1

    goto :goto_3

    :pswitch_d
    if-ne v4, v12, :cond_c

    .line 33
    invoke-static {p2, v3, v10, v8}, La/a;->D([BILcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v1

    goto :goto_3

    :cond_c
    if-ne v4, v1, :cond_d

    move-object/from16 p6, p2

    move/from16 p7, p3

    move/from16 p8, p4

    move-object/from16 p9, v10

    move-object/from16 p10, p13

    .line 34
    invoke-static/range {p5 .. p10}, La/a;->t(I[BIILcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/d;)I

    move-result v1

    goto :goto_3

    :cond_d
    :goto_2
    move v1, v3

    :goto_3
    return v1

    nop

    :pswitch_data_0
    .packed-switch 0x12
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_a
        :pswitch_3
        :pswitch_8
        :pswitch_9
        :pswitch_2
        :pswitch_1
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_a
        :pswitch_3
        :pswitch_8
        :pswitch_9
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final M(Ljava/lang/Object;JLandroidx/datastore/preferences/protobuf/j;Lcom/google/crypto/tink/shaded/protobuf/c0;Lcom/google/crypto/tink/shaded/protobuf/o;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->l:Lcom/google/crypto/tink/shaded/protobuf/I;

    .line 2
    .line 3
    invoke-virtual {v0, p2, p3, p1}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget p2, p4, Landroidx/datastore/preferences/protobuf/j;->b:I

    .line 8
    .line 9
    and-int/lit8 p3, p2, 0x7

    .line 10
    .line 11
    const/4 v0, 0x3

    .line 12
    if-ne p3, v0, :cond_3

    .line 13
    .line 14
    :cond_0
    invoke-interface {p5}, Lcom/google/crypto/tink/shaded/protobuf/c0;->c()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p3

    .line 18
    invoke-virtual {p4, p3, p5, p6}, Landroidx/datastore/preferences/protobuf/j;->c(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/c0;Lcom/google/crypto/tink/shaded/protobuf/o;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {p5, p3}, Lcom/google/crypto/tink/shaded/protobuf/c0;->d(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {p1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    iget-object p3, p4, Landroidx/datastore/preferences/protobuf/j;->e:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p3, LZ0/d;

    .line 30
    .line 31
    invoke-virtual {p3}, LZ0/d;->g()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_2

    .line 36
    .line 37
    iget v0, p4, Landroidx/datastore/preferences/protobuf/j;->d:I

    .line 38
    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-virtual {p3}, LZ0/d;->C()I

    .line 43
    .line 44
    .line 45
    move-result p3

    .line 46
    if-eq p3, p2, :cond_0

    .line 47
    .line 48
    iput p3, p4, Landroidx/datastore/preferences/protobuf/j;->d:I

    .line 49
    .line 50
    :cond_2
    :goto_0
    return-void

    .line 51
    :cond_3
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/C;->c()Lcom/google/crypto/tink/shaded/protobuf/B;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    throw p1
.end method

.method public final N(Ljava/lang/Object;ILandroidx/datastore/preferences/protobuf/j;Lcom/google/crypto/tink/shaded/protobuf/c0;Lcom/google/crypto/tink/shaded/protobuf/o;)V
    .locals 2

    .line 1
    const v0, 0xfffff

    .line 2
    .line 3
    .line 4
    and-int/2addr p2, v0

    .line 5
    int-to-long v0, p2

    .line 6
    iget-object p2, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->l:Lcom/google/crypto/tink/shaded/protobuf/I;

    .line 7
    .line 8
    invoke-virtual {p2, v0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget p2, p3, Landroidx/datastore/preferences/protobuf/j;->b:I

    .line 13
    .line 14
    and-int/lit8 v0, p2, 0x7

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    if-ne v0, v1, :cond_3

    .line 18
    .line 19
    :cond_0
    invoke-interface {p4}, Lcom/google/crypto/tink/shaded/protobuf/c0;->c()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p3, v0, p4, p5}, Landroidx/datastore/preferences/protobuf/j;->e(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/c0;Lcom/google/crypto/tink/shaded/protobuf/o;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p4, v0}, Lcom/google/crypto/tink/shaded/protobuf/c0;->d(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    iget-object v0, p3, Landroidx/datastore/preferences/protobuf/j;->e:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v0, LZ0/d;

    .line 35
    .line 36
    invoke-virtual {v0}, LZ0/d;->g()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-nez v1, :cond_2

    .line 41
    .line 42
    iget v1, p3, Landroidx/datastore/preferences/protobuf/j;->d:I

    .line 43
    .line 44
    if-eqz v1, :cond_1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    invoke-virtual {v0}, LZ0/d;->C()I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eq v0, p2, :cond_0

    .line 52
    .line 53
    iput v0, p3, Landroidx/datastore/preferences/protobuf/j;->d:I

    .line 54
    .line 55
    :cond_2
    :goto_0
    return-void

    .line 56
    :cond_3
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/C;->c()Lcom/google/crypto/tink/shaded/protobuf/B;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    throw p1
.end method

.method public final O(ILandroidx/datastore/preferences/protobuf/j;Ljava/lang/Object;)V
    .locals 4

    .line 1
    const/high16 v0, 0x20000000

    .line 2
    .line 3
    and-int/2addr v0, p1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    const/4 v1, 0x2

    .line 10
    const v2, 0xfffff

    .line 11
    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    and-int/2addr p1, v2

    .line 16
    int-to-long v2, p1

    .line 17
    invoke-virtual {p2, v1}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p2, Landroidx/datastore/preferences/protobuf/j;->e:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p1, LZ0/d;

    .line 23
    .line 24
    invoke-virtual {p1}, LZ0/d;->B()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-static {v2, v3, p3, p1}, Lcom/google/crypto/tink/shaded/protobuf/o0;->v(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    iget-boolean v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->f:Z

    .line 33
    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    and-int/2addr p1, v2

    .line 37
    int-to-long v2, p1

    .line 38
    invoke-virtual {p2, v1}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p2, Landroidx/datastore/preferences/protobuf/j;->e:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p1, LZ0/d;

    .line 44
    .line 45
    invoke-virtual {p1}, LZ0/d;->A()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-static {v2, v3, p3, p1}, Lcom/google/crypto/tink/shaded/protobuf/o0;->v(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    and-int/2addr p1, v2

    .line 54
    int-to-long v0, p1

    .line 55
    invoke-virtual {p2}, Landroidx/datastore/preferences/protobuf/j;->i()Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-static {v0, v1, p3, p1}, Lcom/google/crypto/tink/shaded/protobuf/o0;->v(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    :goto_1
    return-void
.end method

.method public final P(ILandroidx/datastore/preferences/protobuf/j;Ljava/lang/Object;)V
    .locals 5

    .line 1
    const/high16 v0, 0x20000000

    .line 2
    .line 3
    and-int/2addr v0, p1

    .line 4
    const/4 v1, 0x0

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move v0, v2

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v0, v1

    .line 11
    :goto_0
    const v3, 0xfffff

    .line 12
    .line 13
    .line 14
    iget-object v4, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->l:Lcom/google/crypto/tink/shaded/protobuf/I;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    and-int/2addr p1, v3

    .line 19
    int-to-long v0, p1

    .line 20
    invoke-virtual {v4, v0, v1, p3}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p2, p1, v2}, Landroidx/datastore/preferences/protobuf/j;->J(Ljava/util/List;Z)V

    .line 25
    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    and-int/2addr p1, v3

    .line 29
    int-to-long v2, p1

    .line 30
    invoke-virtual {v4, v2, v3, p3}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p2, p1, v1}, Landroidx/datastore/preferences/protobuf/j;->J(Ljava/util/List;Z)V

    .line 35
    .line 36
    .line 37
    :goto_1
    return-void
.end method

.method public final R(ILjava/lang/Object;)V
    .locals 4

    .line 1
    add-int/lit8 p1, p1, 0x2

    .line 2
    .line 3
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 4
    .line 5
    aget p1, v0, p1

    .line 6
    .line 7
    const v0, 0xfffff

    .line 8
    .line 9
    .line 10
    and-int/2addr v0, p1

    .line 11
    int-to-long v0, v0

    .line 12
    const-wide/32 v2, 0xfffff

    .line 13
    .line 14
    .line 15
    cmp-long v2, v0, v2

    .line 16
    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    ushr-int/lit8 p1, p1, 0x14

    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    shl-int p1, v2, p1

    .line 24
    .line 25
    sget-object v2, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 26
    .line 27
    invoke-virtual {v2, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    or-int/2addr p1, v2

    .line 32
    invoke-static {p1, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/o0;->t(IJLjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final S(Ljava/lang/Object;II)V
    .locals 2

    .line 1
    add-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 4
    .line 5
    aget p3, v0, p3

    .line 6
    .line 7
    const v0, 0xfffff

    .line 8
    .line 9
    .line 10
    and-int/2addr p3, v0

    .line 11
    int-to-long v0, p3

    .line 12
    invoke-static {p2, v0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/o0;->t(IJLjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final T(II)I
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    div-int/lit8 v1, v1, 0x3

    .line 5
    .line 6
    add-int/lit8 v1, v1, -0x1

    .line 7
    .line 8
    :goto_0
    if-gt p2, v1, :cond_2

    .line 9
    .line 10
    add-int v2, v1, p2

    .line 11
    .line 12
    ushr-int/lit8 v2, v2, 0x1

    .line 13
    .line 14
    mul-int/lit8 v3, v2, 0x3

    .line 15
    .line 16
    aget v4, v0, v3

    .line 17
    .line 18
    if-ne p1, v4, :cond_0

    .line 19
    .line 20
    return v3

    .line 21
    :cond_0
    if-ge p1, v4, :cond_1

    .line 22
    .line 23
    add-int/lit8 v2, v2, -0x1

    .line 24
    .line 25
    move v1, v2

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 28
    .line 29
    move p2, v2

    .line 30
    goto :goto_0

    .line 31
    :cond_2
    const/4 p1, -0x1

    .line 32
    return p1
.end method

.method public final U(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/T;->p:Lsun/misc/Unsafe;

    .line 2
    .line 3
    invoke-virtual {p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->X(I)I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const v2, 0xfffff

    .line 8
    .line 9
    .line 10
    and-int/2addr v1, v2

    .line 11
    int-to-long v1, v1

    .line 12
    invoke-virtual {v0, p1, v1, v2, p3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p2, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final V(Ljava/lang/Object;IILjava/lang/Object;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/T;->p:Lsun/misc/Unsafe;

    .line 2
    .line 3
    invoke-virtual {p0, p3}, Lcom/google/crypto/tink/shaded/protobuf/T;->X(I)I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const v2, 0xfffff

    .line 8
    .line 9
    .line 10
    and-int/2addr v1, v2

    .line 11
    int-to-long v1, v1

    .line 12
    invoke-virtual {v0, p1, v1, v2, p4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(Ljava/lang/Object;II)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final X(I)I
    .locals 1

    .line 1
    add-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 4
    .line 5
    aget p1, v0, p1

    .line 6
    .line 7
    return p1
.end method

.method public final Y(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/L;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget-object v3, v0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 8
    .line 9
    array-length v4, v3

    .line 10
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/T;->p:Lsun/misc/Unsafe;

    .line 11
    .line 12
    const v6, 0xfffff

    .line 13
    .line 14
    .line 15
    move v9, v6

    .line 16
    const/4 v8, 0x0

    .line 17
    const/4 v10, 0x0

    .line 18
    :goto_0
    if-ge v8, v4, :cond_5

    .line 19
    .line 20
    invoke-virtual {v0, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->X(I)I

    .line 21
    .line 22
    .line 23
    move-result v11

    .line 24
    aget v12, v3, v8

    .line 25
    .line 26
    invoke-static {v11}, Lcom/google/crypto/tink/shaded/protobuf/T;->W(I)I

    .line 27
    .line 28
    .line 29
    move-result v13

    .line 30
    const/16 v14, 0x11

    .line 31
    .line 32
    const/4 v15, 0x1

    .line 33
    if-gt v13, v14, :cond_1

    .line 34
    .line 35
    add-int/lit8 v14, v8, 0x2

    .line 36
    .line 37
    aget v14, v3, v14

    .line 38
    .line 39
    and-int v7, v14, v6

    .line 40
    .line 41
    if-eq v7, v9, :cond_0

    .line 42
    .line 43
    int-to-long v9, v7

    .line 44
    invoke-virtual {v5, v1, v9, v10}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 45
    .line 46
    .line 47
    move-result v10

    .line 48
    move v9, v7

    .line 49
    :cond_0
    ushr-int/lit8 v7, v14, 0x14

    .line 50
    .line 51
    shl-int v7, v15, v7

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_1
    const/4 v7, 0x0

    .line 55
    :goto_1
    and-int/2addr v11, v6

    .line 56
    move/from16 v16, v7

    .line 57
    .line 58
    int-to-long v6, v11

    .line 59
    packed-switch v13, :pswitch_data_0

    .line 60
    .line 61
    .line 62
    :cond_2
    :goto_2
    const/4 v13, 0x0

    .line 63
    goto/16 :goto_4

    .line 64
    .line 65
    :pswitch_0
    invoke-virtual {v0, v1, v12, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 66
    .line 67
    .line 68
    move-result v11

    .line 69
    if-eqz v11, :cond_2

    .line 70
    .line 71
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v6

    .line 75
    invoke-virtual {v0, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 76
    .line 77
    .line 78
    move-result-object v7

    .line 79
    invoke-virtual {v2, v12, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/L;->h(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/c0;)V

    .line 80
    .line 81
    .line 82
    goto :goto_2

    .line 83
    :pswitch_1
    invoke-virtual {v0, v1, v12, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 84
    .line 85
    .line 86
    move-result v11

    .line 87
    if-eqz v11, :cond_2

    .line 88
    .line 89
    invoke-static {v6, v7, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->G(JLjava/lang/Object;)J

    .line 90
    .line 91
    .line 92
    move-result-wide v6

    .line 93
    invoke-virtual {v2, v6, v7, v12}, Lcom/google/crypto/tink/shaded/protobuf/L;->o(JI)V

    .line 94
    .line 95
    .line 96
    goto :goto_2

    .line 97
    :pswitch_2
    invoke-virtual {v0, v1, v12, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 98
    .line 99
    .line 100
    move-result v11

    .line 101
    if-eqz v11, :cond_2

    .line 102
    .line 103
    invoke-static {v6, v7, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->F(JLjava/lang/Object;)I

    .line 104
    .line 105
    .line 106
    move-result v6

    .line 107
    invoke-virtual {v2, v12, v6}, Lcom/google/crypto/tink/shaded/protobuf/L;->n(II)V

    .line 108
    .line 109
    .line 110
    goto :goto_2

    .line 111
    :pswitch_3
    invoke-virtual {v0, v1, v12, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 112
    .line 113
    .line 114
    move-result v11

    .line 115
    if-eqz v11, :cond_2

    .line 116
    .line 117
    invoke-static {v6, v7, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->G(JLjava/lang/Object;)J

    .line 118
    .line 119
    .line 120
    move-result-wide v6

    .line 121
    invoke-virtual {v2, v6, v7, v12}, Lcom/google/crypto/tink/shaded/protobuf/L;->m(JI)V

    .line 122
    .line 123
    .line 124
    goto :goto_2

    .line 125
    :pswitch_4
    invoke-virtual {v0, v1, v12, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 126
    .line 127
    .line 128
    move-result v11

    .line 129
    if-eqz v11, :cond_2

    .line 130
    .line 131
    invoke-static {v6, v7, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->F(JLjava/lang/Object;)I

    .line 132
    .line 133
    .line 134
    move-result v6

    .line 135
    invoke-virtual {v2, v12, v6}, Lcom/google/crypto/tink/shaded/protobuf/L;->l(II)V

    .line 136
    .line 137
    .line 138
    goto :goto_2

    .line 139
    :pswitch_5
    invoke-virtual {v0, v1, v12, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 140
    .line 141
    .line 142
    move-result v11

    .line 143
    if-eqz v11, :cond_2

    .line 144
    .line 145
    invoke-static {v6, v7, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->F(JLjava/lang/Object;)I

    .line 146
    .line 147
    .line 148
    move-result v6

    .line 149
    invoke-virtual {v2, v12, v6}, Lcom/google/crypto/tink/shaded/protobuf/L;->d(II)V

    .line 150
    .line 151
    .line 152
    goto :goto_2

    .line 153
    :pswitch_6
    invoke-virtual {v0, v1, v12, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 154
    .line 155
    .line 156
    move-result v11

    .line 157
    if-eqz v11, :cond_2

    .line 158
    .line 159
    invoke-static {v6, v7, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->F(JLjava/lang/Object;)I

    .line 160
    .line 161
    .line 162
    move-result v6

    .line 163
    invoke-virtual {v2, v12, v6}, Lcom/google/crypto/tink/shaded/protobuf/L;->p(II)V

    .line 164
    .line 165
    .line 166
    goto :goto_2

    .line 167
    :pswitch_7
    invoke-virtual {v0, v1, v12, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 168
    .line 169
    .line 170
    move-result v11

    .line 171
    if-eqz v11, :cond_2

    .line 172
    .line 173
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v6

    .line 177
    check-cast v6, Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 178
    .line 179
    invoke-virtual {v2, v12, v6}, Lcom/google/crypto/tink/shaded/protobuf/L;->b(ILcom/google/crypto/tink/shaded/protobuf/i;)V

    .line 180
    .line 181
    .line 182
    goto :goto_2

    .line 183
    :pswitch_8
    invoke-virtual {v0, v1, v12, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 184
    .line 185
    .line 186
    move-result v11

    .line 187
    if-eqz v11, :cond_2

    .line 188
    .line 189
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v6

    .line 193
    invoke-virtual {v0, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 194
    .line 195
    .line 196
    move-result-object v7

    .line 197
    invoke-virtual {v2, v12, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/L;->k(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/c0;)V

    .line 198
    .line 199
    .line 200
    goto/16 :goto_2

    .line 201
    .line 202
    :pswitch_9
    invoke-virtual {v0, v1, v12, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 203
    .line 204
    .line 205
    move-result v11

    .line 206
    if-eqz v11, :cond_2

    .line 207
    .line 208
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v6

    .line 212
    invoke-static {v12, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->Z(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/L;)V

    .line 213
    .line 214
    .line 215
    goto/16 :goto_2

    .line 216
    .line 217
    :pswitch_a
    invoke-virtual {v0, v1, v12, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 218
    .line 219
    .line 220
    move-result v11

    .line 221
    if-eqz v11, :cond_2

    .line 222
    .line 223
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 224
    .line 225
    invoke-virtual {v11, v6, v7, v1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v6

    .line 229
    check-cast v6, Ljava/lang/Boolean;

    .line 230
    .line 231
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 232
    .line 233
    .line 234
    move-result v6

    .line 235
    invoke-virtual {v2, v12, v6}, Lcom/google/crypto/tink/shaded/protobuf/L;->a(IZ)V

    .line 236
    .line 237
    .line 238
    goto/16 :goto_2

    .line 239
    .line 240
    :pswitch_b
    invoke-virtual {v0, v1, v12, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 241
    .line 242
    .line 243
    move-result v11

    .line 244
    if-eqz v11, :cond_2

    .line 245
    .line 246
    invoke-static {v6, v7, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->F(JLjava/lang/Object;)I

    .line 247
    .line 248
    .line 249
    move-result v6

    .line 250
    invoke-virtual {v2, v12, v6}, Lcom/google/crypto/tink/shaded/protobuf/L;->e(II)V

    .line 251
    .line 252
    .line 253
    goto/16 :goto_2

    .line 254
    .line 255
    :pswitch_c
    invoke-virtual {v0, v1, v12, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 256
    .line 257
    .line 258
    move-result v11

    .line 259
    if-eqz v11, :cond_2

    .line 260
    .line 261
    invoke-static {v6, v7, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->G(JLjava/lang/Object;)J

    .line 262
    .line 263
    .line 264
    move-result-wide v6

    .line 265
    invoke-virtual {v2, v6, v7, v12}, Lcom/google/crypto/tink/shaded/protobuf/L;->f(JI)V

    .line 266
    .line 267
    .line 268
    goto/16 :goto_2

    .line 269
    .line 270
    :pswitch_d
    invoke-virtual {v0, v1, v12, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 271
    .line 272
    .line 273
    move-result v11

    .line 274
    if-eqz v11, :cond_2

    .line 275
    .line 276
    invoke-static {v6, v7, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->F(JLjava/lang/Object;)I

    .line 277
    .line 278
    .line 279
    move-result v6

    .line 280
    invoke-virtual {v2, v12, v6}, Lcom/google/crypto/tink/shaded/protobuf/L;->i(II)V

    .line 281
    .line 282
    .line 283
    goto/16 :goto_2

    .line 284
    .line 285
    :pswitch_e
    invoke-virtual {v0, v1, v12, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 286
    .line 287
    .line 288
    move-result v11

    .line 289
    if-eqz v11, :cond_2

    .line 290
    .line 291
    invoke-static {v6, v7, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->G(JLjava/lang/Object;)J

    .line 292
    .line 293
    .line 294
    move-result-wide v6

    .line 295
    invoke-virtual {v2, v6, v7, v12}, Lcom/google/crypto/tink/shaded/protobuf/L;->q(JI)V

    .line 296
    .line 297
    .line 298
    goto/16 :goto_2

    .line 299
    .line 300
    :pswitch_f
    invoke-virtual {v0, v1, v12, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 301
    .line 302
    .line 303
    move-result v11

    .line 304
    if-eqz v11, :cond_2

    .line 305
    .line 306
    invoke-static {v6, v7, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->G(JLjava/lang/Object;)J

    .line 307
    .line 308
    .line 309
    move-result-wide v6

    .line 310
    invoke-virtual {v2, v6, v7, v12}, Lcom/google/crypto/tink/shaded/protobuf/L;->j(JI)V

    .line 311
    .line 312
    .line 313
    goto/16 :goto_2

    .line 314
    .line 315
    :pswitch_10
    invoke-virtual {v0, v1, v12, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 316
    .line 317
    .line 318
    move-result v11

    .line 319
    if-eqz v11, :cond_2

    .line 320
    .line 321
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 322
    .line 323
    invoke-virtual {v11, v6, v7, v1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 324
    .line 325
    .line 326
    move-result-object v6

    .line 327
    check-cast v6, Ljava/lang/Float;

    .line 328
    .line 329
    invoke-virtual {v6}, Ljava/lang/Float;->floatValue()F

    .line 330
    .line 331
    .line 332
    move-result v6

    .line 333
    invoke-virtual {v2, v12, v6}, Lcom/google/crypto/tink/shaded/protobuf/L;->g(IF)V

    .line 334
    .line 335
    .line 336
    goto/16 :goto_2

    .line 337
    .line 338
    :pswitch_11
    invoke-virtual {v0, v1, v12, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 339
    .line 340
    .line 341
    move-result v11

    .line 342
    if-eqz v11, :cond_2

    .line 343
    .line 344
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 345
    .line 346
    invoke-virtual {v11, v6, v7, v1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    move-result-object v6

    .line 350
    check-cast v6, Ljava/lang/Double;

    .line 351
    .line 352
    invoke-virtual {v6}, Ljava/lang/Double;->doubleValue()D

    .line 353
    .line 354
    .line 355
    move-result-wide v6

    .line 356
    invoke-virtual {v2, v12, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/L;->c(ID)V

    .line 357
    .line 358
    .line 359
    goto/16 :goto_2

    .line 360
    .line 361
    :pswitch_12
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 362
    .line 363
    .line 364
    move-result-object v6

    .line 365
    if-nez v6, :cond_3

    .line 366
    .line 367
    goto/16 :goto_2

    .line 368
    .line 369
    :cond_3
    invoke-virtual {v0, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Ljava/lang/Object;

    .line 370
    .line 371
    .line 372
    move-result-object v1

    .line 373
    iget-object v2, v0, Lcom/google/crypto/tink/shaded/protobuf/T;->n:Lcom/google/crypto/tink/shaded/protobuf/N;

    .line 374
    .line 375
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 376
    .line 377
    .line 378
    invoke-static {v1}, LA2/h;->o(Ljava/lang/Object;)V

    .line 379
    .line 380
    .line 381
    const/4 v1, 0x0

    .line 382
    throw v1

    .line 383
    :pswitch_13
    aget v11, v3, v8

    .line 384
    .line 385
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 386
    .line 387
    .line 388
    move-result-object v6

    .line 389
    check-cast v6, Ljava/util/List;

    .line 390
    .line 391
    invoke-virtual {v0, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 392
    .line 393
    .line 394
    move-result-object v7

    .line 395
    invoke-static {v11, v6, v2, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->K(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Lcom/google/crypto/tink/shaded/protobuf/c0;)V

    .line 396
    .line 397
    .line 398
    goto/16 :goto_2

    .line 399
    .line 400
    :pswitch_14
    aget v11, v3, v8

    .line 401
    .line 402
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 403
    .line 404
    .line 405
    move-result-object v6

    .line 406
    check-cast v6, Ljava/util/List;

    .line 407
    .line 408
    invoke-static {v11, v6, v2, v15}, Lcom/google/crypto/tink/shaded/protobuf/d0;->R(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 409
    .line 410
    .line 411
    goto/16 :goto_2

    .line 412
    .line 413
    :pswitch_15
    aget v11, v3, v8

    .line 414
    .line 415
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    move-result-object v6

    .line 419
    check-cast v6, Ljava/util/List;

    .line 420
    .line 421
    invoke-static {v11, v6, v2, v15}, Lcom/google/crypto/tink/shaded/protobuf/d0;->Q(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 422
    .line 423
    .line 424
    goto/16 :goto_2

    .line 425
    .line 426
    :pswitch_16
    aget v11, v3, v8

    .line 427
    .line 428
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 429
    .line 430
    .line 431
    move-result-object v6

    .line 432
    check-cast v6, Ljava/util/List;

    .line 433
    .line 434
    invoke-static {v11, v6, v2, v15}, Lcom/google/crypto/tink/shaded/protobuf/d0;->P(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 435
    .line 436
    .line 437
    goto/16 :goto_2

    .line 438
    .line 439
    :pswitch_17
    aget v11, v3, v8

    .line 440
    .line 441
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 442
    .line 443
    .line 444
    move-result-object v6

    .line 445
    check-cast v6, Ljava/util/List;

    .line 446
    .line 447
    invoke-static {v11, v6, v2, v15}, Lcom/google/crypto/tink/shaded/protobuf/d0;->O(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 448
    .line 449
    .line 450
    goto/16 :goto_2

    .line 451
    .line 452
    :pswitch_18
    aget v11, v3, v8

    .line 453
    .line 454
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 455
    .line 456
    .line 457
    move-result-object v6

    .line 458
    check-cast v6, Ljava/util/List;

    .line 459
    .line 460
    invoke-static {v11, v6, v2, v15}, Lcom/google/crypto/tink/shaded/protobuf/d0;->G(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 461
    .line 462
    .line 463
    goto/16 :goto_2

    .line 464
    .line 465
    :pswitch_19
    aget v11, v3, v8

    .line 466
    .line 467
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 468
    .line 469
    .line 470
    move-result-object v6

    .line 471
    check-cast v6, Ljava/util/List;

    .line 472
    .line 473
    invoke-static {v11, v6, v2, v15}, Lcom/google/crypto/tink/shaded/protobuf/d0;->T(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 474
    .line 475
    .line 476
    goto/16 :goto_2

    .line 477
    .line 478
    :pswitch_1a
    aget v11, v3, v8

    .line 479
    .line 480
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 481
    .line 482
    .line 483
    move-result-object v6

    .line 484
    check-cast v6, Ljava/util/List;

    .line 485
    .line 486
    invoke-static {v11, v6, v2, v15}, Lcom/google/crypto/tink/shaded/protobuf/d0;->D(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 487
    .line 488
    .line 489
    goto/16 :goto_2

    .line 490
    .line 491
    :pswitch_1b
    aget v11, v3, v8

    .line 492
    .line 493
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 494
    .line 495
    .line 496
    move-result-object v6

    .line 497
    check-cast v6, Ljava/util/List;

    .line 498
    .line 499
    invoke-static {v11, v6, v2, v15}, Lcom/google/crypto/tink/shaded/protobuf/d0;->H(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 500
    .line 501
    .line 502
    goto/16 :goto_2

    .line 503
    .line 504
    :pswitch_1c
    aget v11, v3, v8

    .line 505
    .line 506
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 507
    .line 508
    .line 509
    move-result-object v6

    .line 510
    check-cast v6, Ljava/util/List;

    .line 511
    .line 512
    invoke-static {v11, v6, v2, v15}, Lcom/google/crypto/tink/shaded/protobuf/d0;->I(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 513
    .line 514
    .line 515
    goto/16 :goto_2

    .line 516
    .line 517
    :pswitch_1d
    aget v11, v3, v8

    .line 518
    .line 519
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 520
    .line 521
    .line 522
    move-result-object v6

    .line 523
    check-cast v6, Ljava/util/List;

    .line 524
    .line 525
    invoke-static {v11, v6, v2, v15}, Lcom/google/crypto/tink/shaded/protobuf/d0;->L(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 526
    .line 527
    .line 528
    goto/16 :goto_2

    .line 529
    .line 530
    :pswitch_1e
    aget v11, v3, v8

    .line 531
    .line 532
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 533
    .line 534
    .line 535
    move-result-object v6

    .line 536
    check-cast v6, Ljava/util/List;

    .line 537
    .line 538
    invoke-static {v11, v6, v2, v15}, Lcom/google/crypto/tink/shaded/protobuf/d0;->U(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 539
    .line 540
    .line 541
    goto/16 :goto_2

    .line 542
    .line 543
    :pswitch_1f
    aget v11, v3, v8

    .line 544
    .line 545
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 546
    .line 547
    .line 548
    move-result-object v6

    .line 549
    check-cast v6, Ljava/util/List;

    .line 550
    .line 551
    invoke-static {v11, v6, v2, v15}, Lcom/google/crypto/tink/shaded/protobuf/d0;->M(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 552
    .line 553
    .line 554
    goto/16 :goto_2

    .line 555
    .line 556
    :pswitch_20
    aget v11, v3, v8

    .line 557
    .line 558
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 559
    .line 560
    .line 561
    move-result-object v6

    .line 562
    check-cast v6, Ljava/util/List;

    .line 563
    .line 564
    invoke-static {v11, v6, v2, v15}, Lcom/google/crypto/tink/shaded/protobuf/d0;->J(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 565
    .line 566
    .line 567
    goto/16 :goto_2

    .line 568
    .line 569
    :pswitch_21
    aget v11, v3, v8

    .line 570
    .line 571
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 572
    .line 573
    .line 574
    move-result-object v6

    .line 575
    check-cast v6, Ljava/util/List;

    .line 576
    .line 577
    invoke-static {v11, v6, v2, v15}, Lcom/google/crypto/tink/shaded/protobuf/d0;->F(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 578
    .line 579
    .line 580
    goto/16 :goto_2

    .line 581
    .line 582
    :pswitch_22
    aget v11, v3, v8

    .line 583
    .line 584
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 585
    .line 586
    .line 587
    move-result-object v6

    .line 588
    check-cast v6, Ljava/util/List;

    .line 589
    .line 590
    const/4 v12, 0x0

    .line 591
    invoke-static {v11, v6, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/d0;->R(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 592
    .line 593
    .line 594
    :goto_3
    move v13, v12

    .line 595
    goto/16 :goto_4

    .line 596
    .line 597
    :pswitch_23
    const/4 v12, 0x0

    .line 598
    aget v11, v3, v8

    .line 599
    .line 600
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 601
    .line 602
    .line 603
    move-result-object v6

    .line 604
    check-cast v6, Ljava/util/List;

    .line 605
    .line 606
    invoke-static {v11, v6, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/d0;->Q(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 607
    .line 608
    .line 609
    goto :goto_3

    .line 610
    :pswitch_24
    const/4 v12, 0x0

    .line 611
    aget v11, v3, v8

    .line 612
    .line 613
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 614
    .line 615
    .line 616
    move-result-object v6

    .line 617
    check-cast v6, Ljava/util/List;

    .line 618
    .line 619
    invoke-static {v11, v6, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/d0;->P(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 620
    .line 621
    .line 622
    goto :goto_3

    .line 623
    :pswitch_25
    const/4 v12, 0x0

    .line 624
    aget v11, v3, v8

    .line 625
    .line 626
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 627
    .line 628
    .line 629
    move-result-object v6

    .line 630
    check-cast v6, Ljava/util/List;

    .line 631
    .line 632
    invoke-static {v11, v6, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/d0;->O(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 633
    .line 634
    .line 635
    goto :goto_3

    .line 636
    :pswitch_26
    const/4 v12, 0x0

    .line 637
    aget v11, v3, v8

    .line 638
    .line 639
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 640
    .line 641
    .line 642
    move-result-object v6

    .line 643
    check-cast v6, Ljava/util/List;

    .line 644
    .line 645
    invoke-static {v11, v6, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/d0;->G(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 646
    .line 647
    .line 648
    goto :goto_3

    .line 649
    :pswitch_27
    const/4 v12, 0x0

    .line 650
    aget v11, v3, v8

    .line 651
    .line 652
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 653
    .line 654
    .line 655
    move-result-object v6

    .line 656
    check-cast v6, Ljava/util/List;

    .line 657
    .line 658
    invoke-static {v11, v6, v2, v12}, Lcom/google/crypto/tink/shaded/protobuf/d0;->T(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 659
    .line 660
    .line 661
    goto :goto_3

    .line 662
    :pswitch_28
    aget v11, v3, v8

    .line 663
    .line 664
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 665
    .line 666
    .line 667
    move-result-object v6

    .line 668
    check-cast v6, Ljava/util/List;

    .line 669
    .line 670
    invoke-static {v11, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/d0;->E(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;)V

    .line 671
    .line 672
    .line 673
    goto/16 :goto_2

    .line 674
    .line 675
    :pswitch_29
    aget v11, v3, v8

    .line 676
    .line 677
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 678
    .line 679
    .line 680
    move-result-object v6

    .line 681
    check-cast v6, Ljava/util/List;

    .line 682
    .line 683
    invoke-virtual {v0, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 684
    .line 685
    .line 686
    move-result-object v7

    .line 687
    invoke-static {v11, v6, v2, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->N(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Lcom/google/crypto/tink/shaded/protobuf/c0;)V

    .line 688
    .line 689
    .line 690
    goto/16 :goto_2

    .line 691
    .line 692
    :pswitch_2a
    aget v11, v3, v8

    .line 693
    .line 694
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 695
    .line 696
    .line 697
    move-result-object v6

    .line 698
    check-cast v6, Ljava/util/List;

    .line 699
    .line 700
    invoke-static {v11, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/d0;->S(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;)V

    .line 701
    .line 702
    .line 703
    goto/16 :goto_2

    .line 704
    .line 705
    :pswitch_2b
    aget v11, v3, v8

    .line 706
    .line 707
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 708
    .line 709
    .line 710
    move-result-object v6

    .line 711
    check-cast v6, Ljava/util/List;

    .line 712
    .line 713
    const/4 v13, 0x0

    .line 714
    invoke-static {v11, v6, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/d0;->D(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 715
    .line 716
    .line 717
    goto/16 :goto_4

    .line 718
    .line 719
    :pswitch_2c
    const/4 v13, 0x0

    .line 720
    aget v11, v3, v8

    .line 721
    .line 722
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 723
    .line 724
    .line 725
    move-result-object v6

    .line 726
    check-cast v6, Ljava/util/List;

    .line 727
    .line 728
    invoke-static {v11, v6, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/d0;->H(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 729
    .line 730
    .line 731
    goto/16 :goto_4

    .line 732
    .line 733
    :pswitch_2d
    const/4 v13, 0x0

    .line 734
    aget v11, v3, v8

    .line 735
    .line 736
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 737
    .line 738
    .line 739
    move-result-object v6

    .line 740
    check-cast v6, Ljava/util/List;

    .line 741
    .line 742
    invoke-static {v11, v6, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/d0;->I(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 743
    .line 744
    .line 745
    goto/16 :goto_4

    .line 746
    .line 747
    :pswitch_2e
    const/4 v13, 0x0

    .line 748
    aget v11, v3, v8

    .line 749
    .line 750
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 751
    .line 752
    .line 753
    move-result-object v6

    .line 754
    check-cast v6, Ljava/util/List;

    .line 755
    .line 756
    invoke-static {v11, v6, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/d0;->L(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 757
    .line 758
    .line 759
    goto/16 :goto_4

    .line 760
    .line 761
    :pswitch_2f
    const/4 v13, 0x0

    .line 762
    aget v11, v3, v8

    .line 763
    .line 764
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 765
    .line 766
    .line 767
    move-result-object v6

    .line 768
    check-cast v6, Ljava/util/List;

    .line 769
    .line 770
    invoke-static {v11, v6, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/d0;->U(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 771
    .line 772
    .line 773
    goto/16 :goto_4

    .line 774
    .line 775
    :pswitch_30
    const/4 v13, 0x0

    .line 776
    aget v11, v3, v8

    .line 777
    .line 778
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 779
    .line 780
    .line 781
    move-result-object v6

    .line 782
    check-cast v6, Ljava/util/List;

    .line 783
    .line 784
    invoke-static {v11, v6, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/d0;->M(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 785
    .line 786
    .line 787
    goto/16 :goto_4

    .line 788
    .line 789
    :pswitch_31
    const/4 v13, 0x0

    .line 790
    aget v11, v3, v8

    .line 791
    .line 792
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 793
    .line 794
    .line 795
    move-result-object v6

    .line 796
    check-cast v6, Ljava/util/List;

    .line 797
    .line 798
    invoke-static {v11, v6, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/d0;->J(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 799
    .line 800
    .line 801
    goto/16 :goto_4

    .line 802
    .line 803
    :pswitch_32
    const/4 v13, 0x0

    .line 804
    aget v11, v3, v8

    .line 805
    .line 806
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 807
    .line 808
    .line 809
    move-result-object v6

    .line 810
    check-cast v6, Ljava/util/List;

    .line 811
    .line 812
    invoke-static {v11, v6, v2, v13}, Lcom/google/crypto/tink/shaded/protobuf/d0;->F(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 813
    .line 814
    .line 815
    goto/16 :goto_4

    .line 816
    .line 817
    :pswitch_33
    const/4 v13, 0x0

    .line 818
    and-int v11, v10, v16

    .line 819
    .line 820
    if-eqz v11, :cond_4

    .line 821
    .line 822
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 823
    .line 824
    .line 825
    move-result-object v6

    .line 826
    invoke-virtual {v0, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 827
    .line 828
    .line 829
    move-result-object v7

    .line 830
    invoke-virtual {v2, v12, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/L;->h(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/c0;)V

    .line 831
    .line 832
    .line 833
    goto/16 :goto_4

    .line 834
    .line 835
    :pswitch_34
    const/4 v13, 0x0

    .line 836
    and-int v11, v10, v16

    .line 837
    .line 838
    if-eqz v11, :cond_4

    .line 839
    .line 840
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 841
    .line 842
    .line 843
    move-result-wide v6

    .line 844
    invoke-virtual {v2, v6, v7, v12}, Lcom/google/crypto/tink/shaded/protobuf/L;->o(JI)V

    .line 845
    .line 846
    .line 847
    goto/16 :goto_4

    .line 848
    .line 849
    :pswitch_35
    const/4 v13, 0x0

    .line 850
    and-int v11, v10, v16

    .line 851
    .line 852
    if-eqz v11, :cond_4

    .line 853
    .line 854
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 855
    .line 856
    .line 857
    move-result v6

    .line 858
    invoke-virtual {v2, v12, v6}, Lcom/google/crypto/tink/shaded/protobuf/L;->n(II)V

    .line 859
    .line 860
    .line 861
    goto/16 :goto_4

    .line 862
    .line 863
    :pswitch_36
    const/4 v13, 0x0

    .line 864
    and-int v11, v10, v16

    .line 865
    .line 866
    if-eqz v11, :cond_4

    .line 867
    .line 868
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 869
    .line 870
    .line 871
    move-result-wide v6

    .line 872
    invoke-virtual {v2, v6, v7, v12}, Lcom/google/crypto/tink/shaded/protobuf/L;->m(JI)V

    .line 873
    .line 874
    .line 875
    goto/16 :goto_4

    .line 876
    .line 877
    :pswitch_37
    const/4 v13, 0x0

    .line 878
    and-int v11, v10, v16

    .line 879
    .line 880
    if-eqz v11, :cond_4

    .line 881
    .line 882
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 883
    .line 884
    .line 885
    move-result v6

    .line 886
    invoke-virtual {v2, v12, v6}, Lcom/google/crypto/tink/shaded/protobuf/L;->l(II)V

    .line 887
    .line 888
    .line 889
    goto/16 :goto_4

    .line 890
    .line 891
    :pswitch_38
    const/4 v13, 0x0

    .line 892
    and-int v11, v10, v16

    .line 893
    .line 894
    if-eqz v11, :cond_4

    .line 895
    .line 896
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 897
    .line 898
    .line 899
    move-result v6

    .line 900
    invoke-virtual {v2, v12, v6}, Lcom/google/crypto/tink/shaded/protobuf/L;->d(II)V

    .line 901
    .line 902
    .line 903
    goto/16 :goto_4

    .line 904
    .line 905
    :pswitch_39
    const/4 v13, 0x0

    .line 906
    and-int v11, v10, v16

    .line 907
    .line 908
    if-eqz v11, :cond_4

    .line 909
    .line 910
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 911
    .line 912
    .line 913
    move-result v6

    .line 914
    invoke-virtual {v2, v12, v6}, Lcom/google/crypto/tink/shaded/protobuf/L;->p(II)V

    .line 915
    .line 916
    .line 917
    goto/16 :goto_4

    .line 918
    .line 919
    :pswitch_3a
    const/4 v13, 0x0

    .line 920
    and-int v11, v10, v16

    .line 921
    .line 922
    if-eqz v11, :cond_4

    .line 923
    .line 924
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 925
    .line 926
    .line 927
    move-result-object v6

    .line 928
    check-cast v6, Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 929
    .line 930
    invoke-virtual {v2, v12, v6}, Lcom/google/crypto/tink/shaded/protobuf/L;->b(ILcom/google/crypto/tink/shaded/protobuf/i;)V

    .line 931
    .line 932
    .line 933
    goto/16 :goto_4

    .line 934
    .line 935
    :pswitch_3b
    const/4 v13, 0x0

    .line 936
    and-int v11, v10, v16

    .line 937
    .line 938
    if-eqz v11, :cond_4

    .line 939
    .line 940
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 941
    .line 942
    .line 943
    move-result-object v6

    .line 944
    invoke-virtual {v0, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 945
    .line 946
    .line 947
    move-result-object v7

    .line 948
    invoke-virtual {v2, v12, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/L;->k(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/c0;)V

    .line 949
    .line 950
    .line 951
    goto/16 :goto_4

    .line 952
    .line 953
    :pswitch_3c
    const/4 v13, 0x0

    .line 954
    and-int v11, v10, v16

    .line 955
    .line 956
    if-eqz v11, :cond_4

    .line 957
    .line 958
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 959
    .line 960
    .line 961
    move-result-object v6

    .line 962
    invoke-static {v12, v6, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->Z(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/L;)V

    .line 963
    .line 964
    .line 965
    goto/16 :goto_4

    .line 966
    .line 967
    :pswitch_3d
    const/4 v13, 0x0

    .line 968
    and-int v11, v10, v16

    .line 969
    .line 970
    if-eqz v11, :cond_4

    .line 971
    .line 972
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 973
    .line 974
    invoke-virtual {v11, v6, v7, v1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->c(JLjava/lang/Object;)Z

    .line 975
    .line 976
    .line 977
    move-result v6

    .line 978
    invoke-virtual {v2, v12, v6}, Lcom/google/crypto/tink/shaded/protobuf/L;->a(IZ)V

    .line 979
    .line 980
    .line 981
    goto :goto_4

    .line 982
    :pswitch_3e
    const/4 v13, 0x0

    .line 983
    and-int v11, v10, v16

    .line 984
    .line 985
    if-eqz v11, :cond_4

    .line 986
    .line 987
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 988
    .line 989
    .line 990
    move-result v6

    .line 991
    invoke-virtual {v2, v12, v6}, Lcom/google/crypto/tink/shaded/protobuf/L;->e(II)V

    .line 992
    .line 993
    .line 994
    goto :goto_4

    .line 995
    :pswitch_3f
    const/4 v13, 0x0

    .line 996
    and-int v11, v10, v16

    .line 997
    .line 998
    if-eqz v11, :cond_4

    .line 999
    .line 1000
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1001
    .line 1002
    .line 1003
    move-result-wide v6

    .line 1004
    invoke-virtual {v2, v6, v7, v12}, Lcom/google/crypto/tink/shaded/protobuf/L;->f(JI)V

    .line 1005
    .line 1006
    .line 1007
    goto :goto_4

    .line 1008
    :pswitch_40
    const/4 v13, 0x0

    .line 1009
    and-int v11, v10, v16

    .line 1010
    .line 1011
    if-eqz v11, :cond_4

    .line 1012
    .line 1013
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1014
    .line 1015
    .line 1016
    move-result v6

    .line 1017
    invoke-virtual {v2, v12, v6}, Lcom/google/crypto/tink/shaded/protobuf/L;->i(II)V

    .line 1018
    .line 1019
    .line 1020
    goto :goto_4

    .line 1021
    :pswitch_41
    const/4 v13, 0x0

    .line 1022
    and-int v11, v10, v16

    .line 1023
    .line 1024
    if-eqz v11, :cond_4

    .line 1025
    .line 1026
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1027
    .line 1028
    .line 1029
    move-result-wide v6

    .line 1030
    invoke-virtual {v2, v6, v7, v12}, Lcom/google/crypto/tink/shaded/protobuf/L;->q(JI)V

    .line 1031
    .line 1032
    .line 1033
    goto :goto_4

    .line 1034
    :pswitch_42
    const/4 v13, 0x0

    .line 1035
    and-int v11, v10, v16

    .line 1036
    .line 1037
    if-eqz v11, :cond_4

    .line 1038
    .line 1039
    invoke-virtual {v5, v1, v6, v7}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1040
    .line 1041
    .line 1042
    move-result-wide v6

    .line 1043
    invoke-virtual {v2, v6, v7, v12}, Lcom/google/crypto/tink/shaded/protobuf/L;->j(JI)V

    .line 1044
    .line 1045
    .line 1046
    goto :goto_4

    .line 1047
    :pswitch_43
    const/4 v13, 0x0

    .line 1048
    and-int v11, v10, v16

    .line 1049
    .line 1050
    if-eqz v11, :cond_4

    .line 1051
    .line 1052
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 1053
    .line 1054
    invoke-virtual {v11, v6, v7, v1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->f(JLjava/lang/Object;)F

    .line 1055
    .line 1056
    .line 1057
    move-result v6

    .line 1058
    invoke-virtual {v2, v12, v6}, Lcom/google/crypto/tink/shaded/protobuf/L;->g(IF)V

    .line 1059
    .line 1060
    .line 1061
    goto :goto_4

    .line 1062
    :pswitch_44
    const/4 v13, 0x0

    .line 1063
    and-int v11, v10, v16

    .line 1064
    .line 1065
    if-eqz v11, :cond_4

    .line 1066
    .line 1067
    sget-object v11, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 1068
    .line 1069
    invoke-virtual {v11, v6, v7, v1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->e(JLjava/lang/Object;)D

    .line 1070
    .line 1071
    .line 1072
    move-result-wide v6

    .line 1073
    invoke-virtual {v2, v12, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/L;->c(ID)V

    .line 1074
    .line 1075
    .line 1076
    :cond_4
    :goto_4
    add-int/lit8 v8, v8, 0x3

    .line 1077
    .line 1078
    const v6, 0xfffff

    .line 1079
    .line 1080
    .line 1081
    goto/16 :goto_0

    .line 1082
    .line 1083
    :cond_5
    iget-object v3, v0, Lcom/google/crypto/tink/shaded/protobuf/T;->m:Lcom/google/crypto/tink/shaded/protobuf/g0;

    .line 1084
    .line 1085
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1086
    .line 1087
    .line 1088
    check-cast v1, Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 1089
    .line 1090
    iget-object v1, v1, Lcom/google/crypto/tink/shaded/protobuf/w;->unknownFields:Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 1091
    .line 1092
    invoke-virtual {v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/f0;->e(Lcom/google/crypto/tink/shaded/protobuf/L;)V

    .line 1093
    .line 1094
    .line 1095
    return-void

    .line 1096
    nop

    .line 1097
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final a(Ljava/lang/Object;)Z
    .locals 13

    .line 1
    const v0, 0xfffff

    .line 2
    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    move v3, v0

    .line 6
    move v2, v1

    .line 7
    move v4, v2

    .line 8
    :goto_0
    iget v5, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->i:I

    .line 9
    .line 10
    const/4 v6, 0x1

    .line 11
    if-ge v2, v5, :cond_f

    .line 12
    .line 13
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->h:[I

    .line 14
    .line 15
    aget v5, v5, v2

    .line 16
    .line 17
    iget-object v7, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 18
    .line 19
    aget v8, v7, v5

    .line 20
    .line 21
    invoke-virtual {p0, v5}, Lcom/google/crypto/tink/shaded/protobuf/T;->X(I)I

    .line 22
    .line 23
    .line 24
    move-result v9

    .line 25
    add-int/lit8 v10, v5, 0x2

    .line 26
    .line 27
    aget v7, v7, v10

    .line 28
    .line 29
    and-int v10, v7, v0

    .line 30
    .line 31
    ushr-int/lit8 v7, v7, 0x14

    .line 32
    .line 33
    shl-int v7, v6, v7

    .line 34
    .line 35
    if-eq v10, v3, :cond_1

    .line 36
    .line 37
    if-eq v10, v0, :cond_0

    .line 38
    .line 39
    sget-object v3, Lcom/google/crypto/tink/shaded/protobuf/T;->p:Lsun/misc/Unsafe;

    .line 40
    .line 41
    int-to-long v11, v10

    .line 42
    invoke-virtual {v3, p1, v11, v12}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    :cond_0
    move v3, v10

    .line 47
    :cond_1
    const/high16 v10, 0x10000000

    .line 48
    .line 49
    and-int/2addr v10, v9

    .line 50
    if-eqz v10, :cond_4

    .line 51
    .line 52
    if-ne v3, v0, :cond_2

    .line 53
    .line 54
    invoke-virtual {p0, v5, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v10

    .line 58
    goto :goto_1

    .line 59
    :cond_2
    and-int v10, v4, v7

    .line 60
    .line 61
    if-eqz v10, :cond_3

    .line 62
    .line 63
    move v10, v6

    .line 64
    goto :goto_1

    .line 65
    :cond_3
    move v10, v1

    .line 66
    :goto_1
    if-nez v10, :cond_4

    .line 67
    .line 68
    return v1

    .line 69
    :cond_4
    invoke-static {v9}, Lcom/google/crypto/tink/shaded/protobuf/T;->W(I)I

    .line 70
    .line 71
    .line 72
    move-result v10

    .line 73
    const/16 v11, 0x9

    .line 74
    .line 75
    if-eq v10, v11, :cond_b

    .line 76
    .line 77
    const/16 v11, 0x11

    .line 78
    .line 79
    if-eq v10, v11, :cond_b

    .line 80
    .line 81
    const/16 v6, 0x1b

    .line 82
    .line 83
    if-eq v10, v6, :cond_8

    .line 84
    .line 85
    const/16 v6, 0x3c

    .line 86
    .line 87
    if-eq v10, v6, :cond_7

    .line 88
    .line 89
    const/16 v6, 0x44

    .line 90
    .line 91
    if-eq v10, v6, :cond_7

    .line 92
    .line 93
    const/16 v6, 0x31

    .line 94
    .line 95
    if-eq v10, v6, :cond_8

    .line 96
    .line 97
    const/16 v6, 0x32

    .line 98
    .line 99
    if-eq v10, v6, :cond_5

    .line 100
    .line 101
    goto/16 :goto_4

    .line 102
    .line 103
    :cond_5
    and-int v6, v9, v0

    .line 104
    .line 105
    int-to-long v6, v6

    .line 106
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 107
    .line 108
    invoke-virtual {v8, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v6

    .line 112
    iget-object v7, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->n:Lcom/google/crypto/tink/shaded/protobuf/N;

    .line 113
    .line 114
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 115
    .line 116
    .line 117
    check-cast v6, Lcom/google/crypto/tink/shaded/protobuf/M;

    .line 118
    .line 119
    invoke-virtual {v6}, Ljava/util/HashMap;->isEmpty()Z

    .line 120
    .line 121
    .line 122
    move-result v6

    .line 123
    if-eqz v6, :cond_6

    .line 124
    .line 125
    goto/16 :goto_4

    .line 126
    .line 127
    :cond_6
    invoke-virtual {p0, v5}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-static {p1}, LA2/h;->o(Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    const/4 p1, 0x0

    .line 135
    throw p1

    .line 136
    :cond_7
    invoke-virtual {p0, p1, v8, v5}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 137
    .line 138
    .line 139
    move-result v6

    .line 140
    if-eqz v6, :cond_e

    .line 141
    .line 142
    invoke-virtual {p0, v5}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 143
    .line 144
    .line 145
    move-result-object v5

    .line 146
    and-int v6, v9, v0

    .line 147
    .line 148
    int-to-long v6, v6

    .line 149
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 150
    .line 151
    invoke-virtual {v8, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v6

    .line 155
    invoke-interface {v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/c0;->a(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v5

    .line 159
    if-nez v5, :cond_e

    .line 160
    .line 161
    return v1

    .line 162
    :cond_8
    and-int v6, v9, v0

    .line 163
    .line 164
    int-to-long v6, v6

    .line 165
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 166
    .line 167
    invoke-virtual {v8, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v6

    .line 171
    check-cast v6, Ljava/util/List;

    .line 172
    .line 173
    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    .line 174
    .line 175
    .line 176
    move-result v7

    .line 177
    if-eqz v7, :cond_9

    .line 178
    .line 179
    goto :goto_4

    .line 180
    :cond_9
    invoke-virtual {p0, v5}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 181
    .line 182
    .line 183
    move-result-object v5

    .line 184
    move v7, v1

    .line 185
    :goto_2
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 186
    .line 187
    .line 188
    move-result v8

    .line 189
    if-ge v7, v8, :cond_e

    .line 190
    .line 191
    invoke-interface {v6, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v8

    .line 195
    invoke-interface {v5, v8}, Lcom/google/crypto/tink/shaded/protobuf/c0;->a(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-result v8

    .line 199
    if-nez v8, :cond_a

    .line 200
    .line 201
    return v1

    .line 202
    :cond_a
    add-int/lit8 v7, v7, 0x1

    .line 203
    .line 204
    goto :goto_2

    .line 205
    :cond_b
    if-ne v3, v0, :cond_c

    .line 206
    .line 207
    invoke-virtual {p0, v5, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    move-result v6

    .line 211
    goto :goto_3

    .line 212
    :cond_c
    and-int/2addr v7, v4

    .line 213
    if-eqz v7, :cond_d

    .line 214
    .line 215
    goto :goto_3

    .line 216
    :cond_d
    move v6, v1

    .line 217
    :goto_3
    if-eqz v6, :cond_e

    .line 218
    .line 219
    invoke-virtual {p0, v5}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 220
    .line 221
    .line 222
    move-result-object v5

    .line 223
    and-int v6, v9, v0

    .line 224
    .line 225
    int-to-long v6, v6

    .line 226
    sget-object v8, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 227
    .line 228
    invoke-virtual {v8, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v6

    .line 232
    invoke-interface {v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/c0;->a(Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    move-result v5

    .line 236
    if-nez v5, :cond_e

    .line 237
    .line 238
    return v1

    .line 239
    :cond_e
    :goto_4
    add-int/lit8 v2, v2, 0x1

    .line 240
    .line 241
    goto/16 :goto_0

    .line 242
    .line 243
    :cond_f
    return v6
.end method

.method public final b(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 6

    .line 1
    invoke-static {p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->l(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    :goto_0
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 9
    .line 10
    array-length v2, v1

    .line 11
    if-ge v0, v2, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/T;->X(I)I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const v3, 0xfffff

    .line 18
    .line 19
    .line 20
    and-int/2addr v3, v2

    .line 21
    int-to-long v3, v3

    .line 22
    aget v1, v1, v0

    .line 23
    .line 24
    invoke-static {v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->W(I)I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    packed-switch v2, :pswitch_data_0

    .line 29
    .line 30
    .line 31
    goto/16 :goto_1

    .line 32
    .line 33
    :pswitch_0
    invoke-virtual {p0, p1, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->z(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    goto/16 :goto_1

    .line 37
    .line 38
    :pswitch_1
    invoke-virtual {p0, p2, v1, v0}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_0

    .line 43
    .line 44
    sget-object v2, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 45
    .line 46
    invoke-virtual {v2, v3, v4, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-static {v3, v4, p1, v2}, Lcom/google/crypto/tink/shaded/protobuf/o0;->v(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, p1, v1, v0}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(Ljava/lang/Object;II)V

    .line 54
    .line 55
    .line 56
    goto/16 :goto_1

    .line 57
    .line 58
    :pswitch_2
    invoke-virtual {p0, p1, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->z(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    goto/16 :goto_1

    .line 62
    .line 63
    :pswitch_3
    invoke-virtual {p0, p2, v1, v0}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-eqz v2, :cond_0

    .line 68
    .line 69
    sget-object v2, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 70
    .line 71
    invoke-virtual {v2, v3, v4, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-static {v3, v4, p1, v2}, Lcom/google/crypto/tink/shaded/protobuf/o0;->v(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0, p1, v1, v0}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(Ljava/lang/Object;II)V

    .line 79
    .line 80
    .line 81
    goto/16 :goto_1

    .line 82
    .line 83
    :pswitch_4
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/d0;->a:Ljava/lang/Class;

    .line 84
    .line 85
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 86
    .line 87
    invoke-virtual {v1, v3, v4, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    invoke-virtual {v1, v3, v4, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->n:Lcom/google/crypto/tink/shaded/protobuf/N;

    .line 96
    .line 97
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    .line 99
    .line 100
    invoke-static {v2, v1}, Lcom/google/crypto/tink/shaded/protobuf/N;->d(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/M;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    invoke-static {v3, v4, p1, v1}, Lcom/google/crypto/tink/shaded/protobuf/o0;->v(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    goto/16 :goto_1

    .line 108
    .line 109
    :pswitch_5
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->l:Lcom/google/crypto/tink/shaded/protobuf/I;

    .line 110
    .line 111
    invoke-virtual {v1, v3, v4, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/I;->b(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    goto/16 :goto_1

    .line 115
    .line 116
    :pswitch_6
    invoke-virtual {p0, p1, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->y(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    goto/16 :goto_1

    .line 120
    .line 121
    :pswitch_7
    invoke-virtual {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    if-eqz v1, :cond_0

    .line 126
    .line 127
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 128
    .line 129
    invoke-virtual {v1, v3, v4, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->h(JLjava/lang/Object;)J

    .line 130
    .line 131
    .line 132
    move-result-wide v1

    .line 133
    invoke-static {p1, v3, v4, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/o0;->u(Ljava/lang/Object;JJ)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    goto/16 :goto_1

    .line 140
    .line 141
    :pswitch_8
    invoke-virtual {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    if-eqz v1, :cond_0

    .line 146
    .line 147
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 148
    .line 149
    invoke-virtual {v1, v3, v4, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    invoke-static {v1, v3, v4, p1}, Lcom/google/crypto/tink/shaded/protobuf/o0;->t(IJLjava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    goto/16 :goto_1

    .line 160
    .line 161
    :pswitch_9
    invoke-virtual {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v1

    .line 165
    if-eqz v1, :cond_0

    .line 166
    .line 167
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 168
    .line 169
    invoke-virtual {v1, v3, v4, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->h(JLjava/lang/Object;)J

    .line 170
    .line 171
    .line 172
    move-result-wide v1

    .line 173
    invoke-static {p1, v3, v4, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/o0;->u(Ljava/lang/Object;JJ)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    goto/16 :goto_1

    .line 180
    .line 181
    :pswitch_a
    invoke-virtual {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v1

    .line 185
    if-eqz v1, :cond_0

    .line 186
    .line 187
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 188
    .line 189
    invoke-virtual {v1, v3, v4, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 190
    .line 191
    .line 192
    move-result v1

    .line 193
    invoke-static {v1, v3, v4, p1}, Lcom/google/crypto/tink/shaded/protobuf/o0;->t(IJLjava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    goto/16 :goto_1

    .line 200
    .line 201
    :pswitch_b
    invoke-virtual {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result v1

    .line 205
    if-eqz v1, :cond_0

    .line 206
    .line 207
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 208
    .line 209
    invoke-virtual {v1, v3, v4, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 210
    .line 211
    .line 212
    move-result v1

    .line 213
    invoke-static {v1, v3, v4, p1}, Lcom/google/crypto/tink/shaded/protobuf/o0;->t(IJLjava/lang/Object;)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    goto/16 :goto_1

    .line 220
    .line 221
    :pswitch_c
    invoke-virtual {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v1

    .line 225
    if-eqz v1, :cond_0

    .line 226
    .line 227
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 228
    .line 229
    invoke-virtual {v1, v3, v4, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 230
    .line 231
    .line 232
    move-result v1

    .line 233
    invoke-static {v1, v3, v4, p1}, Lcom/google/crypto/tink/shaded/protobuf/o0;->t(IJLjava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    .line 237
    .line 238
    .line 239
    goto/16 :goto_1

    .line 240
    .line 241
    :pswitch_d
    invoke-virtual {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 242
    .line 243
    .line 244
    move-result v1

    .line 245
    if-eqz v1, :cond_0

    .line 246
    .line 247
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 248
    .line 249
    invoke-virtual {v1, v3, v4, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v1

    .line 253
    invoke-static {v3, v4, p1, v1}, Lcom/google/crypto/tink/shaded/protobuf/o0;->v(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    .line 257
    .line 258
    .line 259
    goto/16 :goto_1

    .line 260
    .line 261
    :pswitch_e
    invoke-virtual {p0, p1, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->y(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 262
    .line 263
    .line 264
    goto/16 :goto_1

    .line 265
    .line 266
    :pswitch_f
    invoke-virtual {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 267
    .line 268
    .line 269
    move-result v1

    .line 270
    if-eqz v1, :cond_0

    .line 271
    .line 272
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 273
    .line 274
    invoke-virtual {v1, v3, v4, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    move-result-object v1

    .line 278
    invoke-static {v3, v4, p1, v1}, Lcom/google/crypto/tink/shaded/protobuf/o0;->v(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    .line 282
    .line 283
    .line 284
    goto/16 :goto_1

    .line 285
    .line 286
    :pswitch_10
    invoke-virtual {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 287
    .line 288
    .line 289
    move-result v1

    .line 290
    if-eqz v1, :cond_0

    .line 291
    .line 292
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 293
    .line 294
    invoke-virtual {v1, v3, v4, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->c(JLjava/lang/Object;)Z

    .line 295
    .line 296
    .line 297
    move-result v1

    .line 298
    invoke-static {p1, v3, v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/o0;->n(Ljava/lang/Object;JZ)V

    .line 299
    .line 300
    .line 301
    invoke-virtual {p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    .line 302
    .line 303
    .line 304
    goto/16 :goto_1

    .line 305
    .line 306
    :pswitch_11
    invoke-virtual {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 307
    .line 308
    .line 309
    move-result v1

    .line 310
    if-eqz v1, :cond_0

    .line 311
    .line 312
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 313
    .line 314
    invoke-virtual {v1, v3, v4, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 315
    .line 316
    .line 317
    move-result v1

    .line 318
    invoke-static {v1, v3, v4, p1}, Lcom/google/crypto/tink/shaded/protobuf/o0;->t(IJLjava/lang/Object;)V

    .line 319
    .line 320
    .line 321
    invoke-virtual {p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    .line 322
    .line 323
    .line 324
    goto/16 :goto_1

    .line 325
    .line 326
    :pswitch_12
    invoke-virtual {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 327
    .line 328
    .line 329
    move-result v1

    .line 330
    if-eqz v1, :cond_0

    .line 331
    .line 332
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 333
    .line 334
    invoke-virtual {v1, v3, v4, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->h(JLjava/lang/Object;)J

    .line 335
    .line 336
    .line 337
    move-result-wide v1

    .line 338
    invoke-static {p1, v3, v4, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/o0;->u(Ljava/lang/Object;JJ)V

    .line 339
    .line 340
    .line 341
    invoke-virtual {p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    .line 342
    .line 343
    .line 344
    goto :goto_1

    .line 345
    :pswitch_13
    invoke-virtual {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 346
    .line 347
    .line 348
    move-result v1

    .line 349
    if-eqz v1, :cond_0

    .line 350
    .line 351
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 352
    .line 353
    invoke-virtual {v1, v3, v4, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 354
    .line 355
    .line 356
    move-result v1

    .line 357
    invoke-static {v1, v3, v4, p1}, Lcom/google/crypto/tink/shaded/protobuf/o0;->t(IJLjava/lang/Object;)V

    .line 358
    .line 359
    .line 360
    invoke-virtual {p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    .line 361
    .line 362
    .line 363
    goto :goto_1

    .line 364
    :pswitch_14
    invoke-virtual {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 365
    .line 366
    .line 367
    move-result v1

    .line 368
    if-eqz v1, :cond_0

    .line 369
    .line 370
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 371
    .line 372
    invoke-virtual {v1, v3, v4, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->h(JLjava/lang/Object;)J

    .line 373
    .line 374
    .line 375
    move-result-wide v1

    .line 376
    invoke-static {p1, v3, v4, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/o0;->u(Ljava/lang/Object;JJ)V

    .line 377
    .line 378
    .line 379
    invoke-virtual {p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    .line 380
    .line 381
    .line 382
    goto :goto_1

    .line 383
    :pswitch_15
    invoke-virtual {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 384
    .line 385
    .line 386
    move-result v1

    .line 387
    if-eqz v1, :cond_0

    .line 388
    .line 389
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 390
    .line 391
    invoke-virtual {v1, v3, v4, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->h(JLjava/lang/Object;)J

    .line 392
    .line 393
    .line 394
    move-result-wide v1

    .line 395
    invoke-static {p1, v3, v4, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/o0;->u(Ljava/lang/Object;JJ)V

    .line 396
    .line 397
    .line 398
    invoke-virtual {p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    .line 399
    .line 400
    .line 401
    goto :goto_1

    .line 402
    :pswitch_16
    invoke-virtual {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 403
    .line 404
    .line 405
    move-result v1

    .line 406
    if-eqz v1, :cond_0

    .line 407
    .line 408
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 409
    .line 410
    invoke-virtual {v1, v3, v4, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->f(JLjava/lang/Object;)F

    .line 411
    .line 412
    .line 413
    move-result v1

    .line 414
    invoke-static {p1, v3, v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/o0;->s(Ljava/lang/Object;JF)V

    .line 415
    .line 416
    .line 417
    invoke-virtual {p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    .line 418
    .line 419
    .line 420
    goto :goto_1

    .line 421
    :pswitch_17
    invoke-virtual {p0, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 422
    .line 423
    .line 424
    move-result v1

    .line 425
    if-eqz v1, :cond_0

    .line 426
    .line 427
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 428
    .line 429
    invoke-virtual {v1, v3, v4, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->e(JLjava/lang/Object;)D

    .line 430
    .line 431
    .line 432
    move-result-wide v1

    .line 433
    invoke-static {p1, v3, v4, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/o0;->r(Ljava/lang/Object;JD)V

    .line 434
    .line 435
    .line 436
    invoke-virtual {p0, v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    .line 437
    .line 438
    .line 439
    :cond_0
    :goto_1
    add-int/lit8 v0, v0, 0x3

    .line 440
    .line 441
    goto/16 :goto_0

    .line 442
    .line 443
    :cond_1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->m:Lcom/google/crypto/tink/shaded/protobuf/g0;

    .line 444
    .line 445
    invoke-static {v0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/d0;->B(Lcom/google/crypto/tink/shaded/protobuf/g0;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 446
    .line 447
    .line 448
    return-void

    .line 449
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final c()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->k:Lcom/google/crypto/tink/shaded/protobuf/V;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->e:Lcom/google/crypto/tink/shaded/protobuf/a;

    .line 7
    .line 8
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/w;->s()Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method public final d(Ljava/lang/Object;)V
    .locals 7

    .line 1
    invoke-static {p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    instance-of v0, p1, Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    move-object v0, p1

    .line 13
    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/w;->i()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/w;->h()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/w;->q()V

    .line 22
    .line 23
    .line 24
    :cond_1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 25
    .line 26
    array-length v0, v0

    .line 27
    const/4 v1, 0x0

    .line 28
    :goto_0
    if-ge v1, v0, :cond_4

    .line 29
    .line 30
    invoke-virtual {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->X(I)I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    const v3, 0xfffff

    .line 35
    .line 36
    .line 37
    and-int/2addr v3, v2

    .line 38
    int-to-long v3, v3

    .line 39
    invoke-static {v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->W(I)I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    const/16 v5, 0x9

    .line 44
    .line 45
    if-eq v2, v5, :cond_2

    .line 46
    .line 47
    packed-switch v2, :pswitch_data_0

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :pswitch_0
    sget-object v2, Lcom/google/crypto/tink/shaded/protobuf/T;->p:Lsun/misc/Unsafe;

    .line 52
    .line 53
    invoke-virtual {v2, p1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    if-eqz v5, :cond_3

    .line 58
    .line 59
    iget-object v6, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->n:Lcom/google/crypto/tink/shaded/protobuf/N;

    .line 60
    .line 61
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/N;->f(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v2, p1, v3, v4, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :pswitch_1
    iget-object v2, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->l:Lcom/google/crypto/tink/shaded/protobuf/I;

    .line 72
    .line 73
    invoke-virtual {v2, v3, v4, p1}, Lcom/google/crypto/tink/shaded/protobuf/I;->a(JLjava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_2
    :pswitch_2
    invoke-virtual {p0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-eqz v2, :cond_3

    .line 82
    .line 83
    invoke-virtual {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/T;->p:Lsun/misc/Unsafe;

    .line 88
    .line 89
    invoke-virtual {v5, p1, v3, v4}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    invoke-interface {v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/c0;->d(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    :cond_3
    :goto_1
    add-int/lit8 v1, v1, 0x3

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_4
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->m:Lcom/google/crypto/tink/shaded/protobuf/g0;

    .line 100
    .line 101
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    .line 103
    .line 104
    invoke-static {p1}, Lcom/google/crypto/tink/shaded/protobuf/g0;->b(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    nop

    .line 109
    :pswitch_data_0
    .packed-switch 0x11
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final e(Lcom/google/crypto/tink/shaded/protobuf/w;)I
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->g:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->r(Lcom/google/crypto/tink/shaded/protobuf/w;)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->q(Lcom/google/crypto/tink/shaded/protobuf/w;)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    :goto_0
    return p1
.end method

.method public final f(Lcom/google/crypto/tink/shaded/protobuf/w;Ljava/lang/Object;)Z
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    const/4 v4, 0x1

    .line 7
    if-ge v3, v1, :cond_2

    .line 8
    .line 9
    invoke-virtual {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->X(I)I

    .line 10
    .line 11
    .line 12
    move-result v5

    .line 13
    const v6, 0xfffff

    .line 14
    .line 15
    .line 16
    and-int v7, v5, v6

    .line 17
    .line 18
    int-to-long v7, v7

    .line 19
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/T;->W(I)I

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    packed-switch v5, :pswitch_data_0

    .line 24
    .line 25
    .line 26
    goto/16 :goto_1

    .line 27
    .line 28
    :pswitch_0
    add-int/lit8 v5, v3, 0x2

    .line 29
    .line 30
    aget v5, v0, v5

    .line 31
    .line 32
    and-int/2addr v5, v6

    .line 33
    int-to-long v5, v5

    .line 34
    sget-object v9, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 35
    .line 36
    invoke-virtual {v9, v5, v6, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 37
    .line 38
    .line 39
    move-result v10

    .line 40
    invoke-virtual {v9, v5, v6, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    if-ne v10, v5, :cond_0

    .line 45
    .line 46
    invoke-virtual {v9, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    invoke-virtual {v9, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v6

    .line 54
    invoke-static {v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/d0;->C(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    if-eqz v5, :cond_0

    .line 59
    .line 60
    goto/16 :goto_1

    .line 61
    .line 62
    :cond_0
    move v4, v2

    .line 63
    goto/16 :goto_1

    .line 64
    .line 65
    :pswitch_1
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 66
    .line 67
    invoke-virtual {v4, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    invoke-virtual {v4, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    invoke-static {v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/d0;->C(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v4

    .line 79
    goto/16 :goto_1

    .line 80
    .line 81
    :pswitch_2
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 82
    .line 83
    invoke-virtual {v4, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    invoke-virtual {v4, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    invoke-static {v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/d0;->C(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v4

    .line 95
    goto/16 :goto_1

    .line 96
    .line 97
    :pswitch_3
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Ljava/lang/Object;I)Z

    .line 98
    .line 99
    .line 100
    move-result v5

    .line 101
    if-eqz v5, :cond_0

    .line 102
    .line 103
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 104
    .line 105
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    invoke-static {v6, v5}, Lcom/google/crypto/tink/shaded/protobuf/d0;->C(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v5

    .line 117
    if-eqz v5, :cond_0

    .line 118
    .line 119
    goto/16 :goto_1

    .line 120
    .line 121
    :pswitch_4
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Ljava/lang/Object;I)Z

    .line 122
    .line 123
    .line 124
    move-result v5

    .line 125
    if-eqz v5, :cond_0

    .line 126
    .line 127
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 128
    .line 129
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->h(JLjava/lang/Object;)J

    .line 130
    .line 131
    .line 132
    move-result-wide v9

    .line 133
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->h(JLjava/lang/Object;)J

    .line 134
    .line 135
    .line 136
    move-result-wide v5

    .line 137
    cmp-long v5, v9, v5

    .line 138
    .line 139
    if-nez v5, :cond_0

    .line 140
    .line 141
    goto/16 :goto_1

    .line 142
    .line 143
    :pswitch_5
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Ljava/lang/Object;I)Z

    .line 144
    .line 145
    .line 146
    move-result v5

    .line 147
    if-eqz v5, :cond_0

    .line 148
    .line 149
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 150
    .line 151
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 152
    .line 153
    .line 154
    move-result v6

    .line 155
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 156
    .line 157
    .line 158
    move-result v5

    .line 159
    if-ne v6, v5, :cond_0

    .line 160
    .line 161
    goto/16 :goto_1

    .line 162
    .line 163
    :pswitch_6
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Ljava/lang/Object;I)Z

    .line 164
    .line 165
    .line 166
    move-result v5

    .line 167
    if-eqz v5, :cond_0

    .line 168
    .line 169
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 170
    .line 171
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->h(JLjava/lang/Object;)J

    .line 172
    .line 173
    .line 174
    move-result-wide v9

    .line 175
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->h(JLjava/lang/Object;)J

    .line 176
    .line 177
    .line 178
    move-result-wide v5

    .line 179
    cmp-long v5, v9, v5

    .line 180
    .line 181
    if-nez v5, :cond_0

    .line 182
    .line 183
    goto/16 :goto_1

    .line 184
    .line 185
    :pswitch_7
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Ljava/lang/Object;I)Z

    .line 186
    .line 187
    .line 188
    move-result v5

    .line 189
    if-eqz v5, :cond_0

    .line 190
    .line 191
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 192
    .line 193
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 194
    .line 195
    .line 196
    move-result v6

    .line 197
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 198
    .line 199
    .line 200
    move-result v5

    .line 201
    if-ne v6, v5, :cond_0

    .line 202
    .line 203
    goto/16 :goto_1

    .line 204
    .line 205
    :pswitch_8
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Ljava/lang/Object;I)Z

    .line 206
    .line 207
    .line 208
    move-result v5

    .line 209
    if-eqz v5, :cond_0

    .line 210
    .line 211
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 212
    .line 213
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 214
    .line 215
    .line 216
    move-result v6

    .line 217
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 218
    .line 219
    .line 220
    move-result v5

    .line 221
    if-ne v6, v5, :cond_0

    .line 222
    .line 223
    goto/16 :goto_1

    .line 224
    .line 225
    :pswitch_9
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Ljava/lang/Object;I)Z

    .line 226
    .line 227
    .line 228
    move-result v5

    .line 229
    if-eqz v5, :cond_0

    .line 230
    .line 231
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 232
    .line 233
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 234
    .line 235
    .line 236
    move-result v6

    .line 237
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 238
    .line 239
    .line 240
    move-result v5

    .line 241
    if-ne v6, v5, :cond_0

    .line 242
    .line 243
    goto/16 :goto_1

    .line 244
    .line 245
    :pswitch_a
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Ljava/lang/Object;I)Z

    .line 246
    .line 247
    .line 248
    move-result v5

    .line 249
    if-eqz v5, :cond_0

    .line 250
    .line 251
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 252
    .line 253
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v6

    .line 257
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v5

    .line 261
    invoke-static {v6, v5}, Lcom/google/crypto/tink/shaded/protobuf/d0;->C(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    move-result v5

    .line 265
    if-eqz v5, :cond_0

    .line 266
    .line 267
    goto/16 :goto_1

    .line 268
    .line 269
    :pswitch_b
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Ljava/lang/Object;I)Z

    .line 270
    .line 271
    .line 272
    move-result v5

    .line 273
    if-eqz v5, :cond_0

    .line 274
    .line 275
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 276
    .line 277
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object v6

    .line 281
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v5

    .line 285
    invoke-static {v6, v5}, Lcom/google/crypto/tink/shaded/protobuf/d0;->C(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 286
    .line 287
    .line 288
    move-result v5

    .line 289
    if-eqz v5, :cond_0

    .line 290
    .line 291
    goto/16 :goto_1

    .line 292
    .line 293
    :pswitch_c
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Ljava/lang/Object;I)Z

    .line 294
    .line 295
    .line 296
    move-result v5

    .line 297
    if-eqz v5, :cond_0

    .line 298
    .line 299
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 300
    .line 301
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v6

    .line 305
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    move-result-object v5

    .line 309
    invoke-static {v6, v5}, Lcom/google/crypto/tink/shaded/protobuf/d0;->C(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 310
    .line 311
    .line 312
    move-result v5

    .line 313
    if-eqz v5, :cond_0

    .line 314
    .line 315
    goto/16 :goto_1

    .line 316
    .line 317
    :pswitch_d
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Ljava/lang/Object;I)Z

    .line 318
    .line 319
    .line 320
    move-result v5

    .line 321
    if-eqz v5, :cond_0

    .line 322
    .line 323
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 324
    .line 325
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->c(JLjava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    move-result v6

    .line 329
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->c(JLjava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    move-result v5

    .line 333
    if-ne v6, v5, :cond_0

    .line 334
    .line 335
    goto/16 :goto_1

    .line 336
    .line 337
    :pswitch_e
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Ljava/lang/Object;I)Z

    .line 338
    .line 339
    .line 340
    move-result v5

    .line 341
    if-eqz v5, :cond_0

    .line 342
    .line 343
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 344
    .line 345
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 346
    .line 347
    .line 348
    move-result v6

    .line 349
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 350
    .line 351
    .line 352
    move-result v5

    .line 353
    if-ne v6, v5, :cond_0

    .line 354
    .line 355
    goto/16 :goto_1

    .line 356
    .line 357
    :pswitch_f
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Ljava/lang/Object;I)Z

    .line 358
    .line 359
    .line 360
    move-result v5

    .line 361
    if-eqz v5, :cond_0

    .line 362
    .line 363
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 364
    .line 365
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->h(JLjava/lang/Object;)J

    .line 366
    .line 367
    .line 368
    move-result-wide v9

    .line 369
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->h(JLjava/lang/Object;)J

    .line 370
    .line 371
    .line 372
    move-result-wide v5

    .line 373
    cmp-long v5, v9, v5

    .line 374
    .line 375
    if-nez v5, :cond_0

    .line 376
    .line 377
    goto/16 :goto_1

    .line 378
    .line 379
    :pswitch_10
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Ljava/lang/Object;I)Z

    .line 380
    .line 381
    .line 382
    move-result v5

    .line 383
    if-eqz v5, :cond_0

    .line 384
    .line 385
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 386
    .line 387
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 388
    .line 389
    .line 390
    move-result v6

    .line 391
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 392
    .line 393
    .line 394
    move-result v5

    .line 395
    if-ne v6, v5, :cond_0

    .line 396
    .line 397
    goto :goto_1

    .line 398
    :pswitch_11
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Ljava/lang/Object;I)Z

    .line 399
    .line 400
    .line 401
    move-result v5

    .line 402
    if-eqz v5, :cond_0

    .line 403
    .line 404
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 405
    .line 406
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->h(JLjava/lang/Object;)J

    .line 407
    .line 408
    .line 409
    move-result-wide v9

    .line 410
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->h(JLjava/lang/Object;)J

    .line 411
    .line 412
    .line 413
    move-result-wide v5

    .line 414
    cmp-long v5, v9, v5

    .line 415
    .line 416
    if-nez v5, :cond_0

    .line 417
    .line 418
    goto :goto_1

    .line 419
    :pswitch_12
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Ljava/lang/Object;I)Z

    .line 420
    .line 421
    .line 422
    move-result v5

    .line 423
    if-eqz v5, :cond_0

    .line 424
    .line 425
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 426
    .line 427
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->h(JLjava/lang/Object;)J

    .line 428
    .line 429
    .line 430
    move-result-wide v9

    .line 431
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->h(JLjava/lang/Object;)J

    .line 432
    .line 433
    .line 434
    move-result-wide v5

    .line 435
    cmp-long v5, v9, v5

    .line 436
    .line 437
    if-nez v5, :cond_0

    .line 438
    .line 439
    goto :goto_1

    .line 440
    :pswitch_13
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Ljava/lang/Object;I)Z

    .line 441
    .line 442
    .line 443
    move-result v5

    .line 444
    if-eqz v5, :cond_0

    .line 445
    .line 446
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 447
    .line 448
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->f(JLjava/lang/Object;)F

    .line 449
    .line 450
    .line 451
    move-result v6

    .line 452
    invoke-static {v6}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 453
    .line 454
    .line 455
    move-result v6

    .line 456
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->f(JLjava/lang/Object;)F

    .line 457
    .line 458
    .line 459
    move-result v5

    .line 460
    invoke-static {v5}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 461
    .line 462
    .line 463
    move-result v5

    .line 464
    if-ne v6, v5, :cond_0

    .line 465
    .line 466
    goto :goto_1

    .line 467
    :pswitch_14
    invoke-virtual {p0, p1, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->k(Lcom/google/crypto/tink/shaded/protobuf/w;Ljava/lang/Object;I)Z

    .line 468
    .line 469
    .line 470
    move-result v5

    .line 471
    if-eqz v5, :cond_0

    .line 472
    .line 473
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 474
    .line 475
    invoke-virtual {v5, v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->e(JLjava/lang/Object;)D

    .line 476
    .line 477
    .line 478
    move-result-wide v9

    .line 479
    invoke-static {v9, v10}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 480
    .line 481
    .line 482
    move-result-wide v9

    .line 483
    invoke-virtual {v5, v7, v8, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->e(JLjava/lang/Object;)D

    .line 484
    .line 485
    .line 486
    move-result-wide v5

    .line 487
    invoke-static {v5, v6}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 488
    .line 489
    .line 490
    move-result-wide v5

    .line 491
    cmp-long v5, v9, v5

    .line 492
    .line 493
    if-nez v5, :cond_0

    .line 494
    .line 495
    :goto_1
    if-nez v4, :cond_1

    .line 496
    .line 497
    return v2

    .line 498
    :cond_1
    add-int/lit8 v3, v3, 0x3

    .line 499
    .line 500
    goto/16 :goto_0

    .line 501
    .line 502
    :cond_2
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->m:Lcom/google/crypto/tink/shaded/protobuf/g0;

    .line 503
    .line 504
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 505
    .line 506
    .line 507
    iget-object p1, p1, Lcom/google/crypto/tink/shaded/protobuf/w;->unknownFields:Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 508
    .line 509
    check-cast p2, Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 510
    .line 511
    iget-object p2, p2, Lcom/google/crypto/tink/shaded/protobuf/w;->unknownFields:Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 512
    .line 513
    invoke-virtual {p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/f0;->equals(Ljava/lang/Object;)Z

    .line 514
    .line 515
    .line 516
    move-result p1

    .line 517
    if-nez p1, :cond_3

    .line 518
    .line 519
    return v2

    .line 520
    :cond_3
    return v4

    .line 521
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final g(Ljava/lang/Object;[BIILcom/google/crypto/tink/shaded/protobuf/d;)V
    .locals 8

    .line 1
    iget-boolean v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->g:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual/range {p0 .. p5}, Lcom/google/crypto/tink/shaded/protobuf/T;->K(Ljava/lang/Object;[BIILcom/google/crypto/tink/shaded/protobuf/d;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v6, 0x0

    .line 10
    move-object v1, p0

    .line 11
    move-object v2, p1

    .line 12
    move-object v3, p2

    .line 13
    move v4, p3

    .line 14
    move v5, p4

    .line 15
    move-object v7, p5

    .line 16
    invoke-virtual/range {v1 .. v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->J(Ljava/lang/Object;[BIIILcom/google/crypto/tink/shaded/protobuf/d;)I

    .line 17
    .line 18
    .line 19
    :goto_0
    return-void
.end method

.method public final h(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/L;)V
    .locals 10

    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->g:Z

    .line 5
    .line 6
    if-eqz v0, :cond_3

    .line 7
    .line 8
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 9
    .line 10
    array-length v1, v0

    .line 11
    const/4 v2, 0x0

    .line 12
    move v3, v2

    .line 13
    :goto_0
    if-ge v3, v1, :cond_2

    .line 14
    .line 15
    invoke-virtual {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->X(I)I

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    aget v5, v0, v3

    .line 20
    .line 21
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->W(I)I

    .line 22
    .line 23
    .line 24
    move-result v6

    .line 25
    const/4 v7, 0x1

    .line 26
    const v8, 0xfffff

    .line 27
    .line 28
    .line 29
    packed-switch v6, :pswitch_data_0

    .line 30
    .line 31
    .line 32
    goto/16 :goto_1

    .line 33
    .line 34
    :pswitch_0
    invoke-virtual {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 35
    .line 36
    .line 37
    move-result v6

    .line 38
    if-eqz v6, :cond_1

    .line 39
    .line 40
    and-int/2addr v4, v8

    .line 41
    int-to-long v6, v4

    .line 42
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 43
    .line 44
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    invoke-virtual {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    invoke-virtual {p2, v5, v4, v6}, Lcom/google/crypto/tink/shaded/protobuf/L;->h(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/c0;)V

    .line 53
    .line 54
    .line 55
    goto/16 :goto_1

    .line 56
    .line 57
    :pswitch_1
    invoke-virtual {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    if-eqz v6, :cond_1

    .line 62
    .line 63
    and-int/2addr v4, v8

    .line 64
    int-to-long v6, v4

    .line 65
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->G(JLjava/lang/Object;)J

    .line 66
    .line 67
    .line 68
    move-result-wide v6

    .line 69
    invoke-virtual {p2, v6, v7, v5}, Lcom/google/crypto/tink/shaded/protobuf/L;->o(JI)V

    .line 70
    .line 71
    .line 72
    goto/16 :goto_1

    .line 73
    .line 74
    :pswitch_2
    invoke-virtual {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 75
    .line 76
    .line 77
    move-result v6

    .line 78
    if-eqz v6, :cond_1

    .line 79
    .line 80
    and-int/2addr v4, v8

    .line 81
    int-to-long v6, v4

    .line 82
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->F(JLjava/lang/Object;)I

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    invoke-virtual {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/L;->n(II)V

    .line 87
    .line 88
    .line 89
    goto/16 :goto_1

    .line 90
    .line 91
    :pswitch_3
    invoke-virtual {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 92
    .line 93
    .line 94
    move-result v6

    .line 95
    if-eqz v6, :cond_1

    .line 96
    .line 97
    and-int/2addr v4, v8

    .line 98
    int-to-long v6, v4

    .line 99
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->G(JLjava/lang/Object;)J

    .line 100
    .line 101
    .line 102
    move-result-wide v6

    .line 103
    invoke-virtual {p2, v6, v7, v5}, Lcom/google/crypto/tink/shaded/protobuf/L;->m(JI)V

    .line 104
    .line 105
    .line 106
    goto/16 :goto_1

    .line 107
    .line 108
    :pswitch_4
    invoke-virtual {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 109
    .line 110
    .line 111
    move-result v6

    .line 112
    if-eqz v6, :cond_1

    .line 113
    .line 114
    and-int/2addr v4, v8

    .line 115
    int-to-long v6, v4

    .line 116
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->F(JLjava/lang/Object;)I

    .line 117
    .line 118
    .line 119
    move-result v4

    .line 120
    invoke-virtual {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/L;->l(II)V

    .line 121
    .line 122
    .line 123
    goto/16 :goto_1

    .line 124
    .line 125
    :pswitch_5
    invoke-virtual {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 126
    .line 127
    .line 128
    move-result v6

    .line 129
    if-eqz v6, :cond_1

    .line 130
    .line 131
    and-int/2addr v4, v8

    .line 132
    int-to-long v6, v4

    .line 133
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->F(JLjava/lang/Object;)I

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    invoke-virtual {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/L;->d(II)V

    .line 138
    .line 139
    .line 140
    goto/16 :goto_1

    .line 141
    .line 142
    :pswitch_6
    invoke-virtual {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 143
    .line 144
    .line 145
    move-result v6

    .line 146
    if-eqz v6, :cond_1

    .line 147
    .line 148
    and-int/2addr v4, v8

    .line 149
    int-to-long v6, v4

    .line 150
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->F(JLjava/lang/Object;)I

    .line 151
    .line 152
    .line 153
    move-result v4

    .line 154
    invoke-virtual {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/L;->p(II)V

    .line 155
    .line 156
    .line 157
    goto/16 :goto_1

    .line 158
    .line 159
    :pswitch_7
    invoke-virtual {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 160
    .line 161
    .line 162
    move-result v6

    .line 163
    if-eqz v6, :cond_1

    .line 164
    .line 165
    and-int/2addr v4, v8

    .line 166
    int-to-long v6, v4

    .line 167
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 168
    .line 169
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v4

    .line 173
    check-cast v4, Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 174
    .line 175
    invoke-virtual {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/L;->b(ILcom/google/crypto/tink/shaded/protobuf/i;)V

    .line 176
    .line 177
    .line 178
    goto/16 :goto_1

    .line 179
    .line 180
    :pswitch_8
    invoke-virtual {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 181
    .line 182
    .line 183
    move-result v6

    .line 184
    if-eqz v6, :cond_1

    .line 185
    .line 186
    and-int/2addr v4, v8

    .line 187
    int-to-long v6, v4

    .line 188
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 189
    .line 190
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v4

    .line 194
    invoke-virtual {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 195
    .line 196
    .line 197
    move-result-object v6

    .line 198
    invoke-virtual {p2, v5, v4, v6}, Lcom/google/crypto/tink/shaded/protobuf/L;->k(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/c0;)V

    .line 199
    .line 200
    .line 201
    goto/16 :goto_1

    .line 202
    .line 203
    :pswitch_9
    invoke-virtual {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 204
    .line 205
    .line 206
    move-result v6

    .line 207
    if-eqz v6, :cond_1

    .line 208
    .line 209
    and-int/2addr v4, v8

    .line 210
    int-to-long v6, v4

    .line 211
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 212
    .line 213
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v4

    .line 217
    invoke-static {v5, v4, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->Z(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/L;)V

    .line 218
    .line 219
    .line 220
    goto/16 :goto_1

    .line 221
    .line 222
    :pswitch_a
    invoke-virtual {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 223
    .line 224
    .line 225
    move-result v6

    .line 226
    if-eqz v6, :cond_1

    .line 227
    .line 228
    and-int/2addr v4, v8

    .line 229
    int-to-long v6, v4

    .line 230
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 231
    .line 232
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v4

    .line 236
    check-cast v4, Ljava/lang/Boolean;

    .line 237
    .line 238
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 239
    .line 240
    .line 241
    move-result v4

    .line 242
    invoke-virtual {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/L;->a(IZ)V

    .line 243
    .line 244
    .line 245
    goto/16 :goto_1

    .line 246
    .line 247
    :pswitch_b
    invoke-virtual {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 248
    .line 249
    .line 250
    move-result v6

    .line 251
    if-eqz v6, :cond_1

    .line 252
    .line 253
    and-int/2addr v4, v8

    .line 254
    int-to-long v6, v4

    .line 255
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->F(JLjava/lang/Object;)I

    .line 256
    .line 257
    .line 258
    move-result v4

    .line 259
    invoke-virtual {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/L;->e(II)V

    .line 260
    .line 261
    .line 262
    goto/16 :goto_1

    .line 263
    .line 264
    :pswitch_c
    invoke-virtual {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 265
    .line 266
    .line 267
    move-result v6

    .line 268
    if-eqz v6, :cond_1

    .line 269
    .line 270
    and-int/2addr v4, v8

    .line 271
    int-to-long v6, v4

    .line 272
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->G(JLjava/lang/Object;)J

    .line 273
    .line 274
    .line 275
    move-result-wide v6

    .line 276
    invoke-virtual {p2, v6, v7, v5}, Lcom/google/crypto/tink/shaded/protobuf/L;->f(JI)V

    .line 277
    .line 278
    .line 279
    goto/16 :goto_1

    .line 280
    .line 281
    :pswitch_d
    invoke-virtual {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 282
    .line 283
    .line 284
    move-result v6

    .line 285
    if-eqz v6, :cond_1

    .line 286
    .line 287
    and-int/2addr v4, v8

    .line 288
    int-to-long v6, v4

    .line 289
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->F(JLjava/lang/Object;)I

    .line 290
    .line 291
    .line 292
    move-result v4

    .line 293
    invoke-virtual {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/L;->i(II)V

    .line 294
    .line 295
    .line 296
    goto/16 :goto_1

    .line 297
    .line 298
    :pswitch_e
    invoke-virtual {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 299
    .line 300
    .line 301
    move-result v6

    .line 302
    if-eqz v6, :cond_1

    .line 303
    .line 304
    and-int/2addr v4, v8

    .line 305
    int-to-long v6, v4

    .line 306
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->G(JLjava/lang/Object;)J

    .line 307
    .line 308
    .line 309
    move-result-wide v6

    .line 310
    invoke-virtual {p2, v6, v7, v5}, Lcom/google/crypto/tink/shaded/protobuf/L;->q(JI)V

    .line 311
    .line 312
    .line 313
    goto/16 :goto_1

    .line 314
    .line 315
    :pswitch_f
    invoke-virtual {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 316
    .line 317
    .line 318
    move-result v6

    .line 319
    if-eqz v6, :cond_1

    .line 320
    .line 321
    and-int/2addr v4, v8

    .line 322
    int-to-long v6, v4

    .line 323
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->G(JLjava/lang/Object;)J

    .line 324
    .line 325
    .line 326
    move-result-wide v6

    .line 327
    invoke-virtual {p2, v6, v7, v5}, Lcom/google/crypto/tink/shaded/protobuf/L;->j(JI)V

    .line 328
    .line 329
    .line 330
    goto/16 :goto_1

    .line 331
    .line 332
    :pswitch_10
    invoke-virtual {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 333
    .line 334
    .line 335
    move-result v6

    .line 336
    if-eqz v6, :cond_1

    .line 337
    .line 338
    and-int/2addr v4, v8

    .line 339
    int-to-long v6, v4

    .line 340
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 341
    .line 342
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 343
    .line 344
    .line 345
    move-result-object v4

    .line 346
    check-cast v4, Ljava/lang/Float;

    .line 347
    .line 348
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 349
    .line 350
    .line 351
    move-result v4

    .line 352
    invoke-virtual {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/L;->g(IF)V

    .line 353
    .line 354
    .line 355
    goto/16 :goto_1

    .line 356
    .line 357
    :pswitch_11
    invoke-virtual {p0, p1, v5, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 358
    .line 359
    .line 360
    move-result v6

    .line 361
    if-eqz v6, :cond_1

    .line 362
    .line 363
    and-int/2addr v4, v8

    .line 364
    int-to-long v6, v4

    .line 365
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 366
    .line 367
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object v4

    .line 371
    check-cast v4, Ljava/lang/Double;

    .line 372
    .line 373
    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    .line 374
    .line 375
    .line 376
    move-result-wide v6

    .line 377
    invoke-virtual {p2, v5, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/L;->c(ID)V

    .line 378
    .line 379
    .line 380
    goto/16 :goto_1

    .line 381
    .line 382
    :pswitch_12
    and-int/2addr v4, v8

    .line 383
    int-to-long v4, v4

    .line 384
    sget-object v6, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 385
    .line 386
    invoke-virtual {v6, v4, v5, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 387
    .line 388
    .line 389
    move-result-object v4

    .line 390
    if-nez v4, :cond_0

    .line 391
    .line 392
    goto/16 :goto_1

    .line 393
    .line 394
    :cond_0
    invoke-virtual {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Ljava/lang/Object;

    .line 395
    .line 396
    .line 397
    move-result-object p1

    .line 398
    iget-object p2, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->n:Lcom/google/crypto/tink/shaded/protobuf/N;

    .line 399
    .line 400
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 401
    .line 402
    .line 403
    invoke-static {p1}, LA2/h;->o(Ljava/lang/Object;)V

    .line 404
    .line 405
    .line 406
    const/4 p1, 0x0

    .line 407
    throw p1

    .line 408
    :pswitch_13
    aget v5, v0, v3

    .line 409
    .line 410
    and-int/2addr v4, v8

    .line 411
    int-to-long v6, v4

    .line 412
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 413
    .line 414
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 415
    .line 416
    .line 417
    move-result-object v4

    .line 418
    check-cast v4, Ljava/util/List;

    .line 419
    .line 420
    invoke-virtual {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 421
    .line 422
    .line 423
    move-result-object v6

    .line 424
    invoke-static {v5, v4, p2, v6}, Lcom/google/crypto/tink/shaded/protobuf/d0;->K(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Lcom/google/crypto/tink/shaded/protobuf/c0;)V

    .line 425
    .line 426
    .line 427
    goto/16 :goto_1

    .line 428
    .line 429
    :pswitch_14
    aget v5, v0, v3

    .line 430
    .line 431
    and-int/2addr v4, v8

    .line 432
    int-to-long v8, v4

    .line 433
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 434
    .line 435
    invoke-virtual {v4, v8, v9, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 436
    .line 437
    .line 438
    move-result-object v4

    .line 439
    check-cast v4, Ljava/util/List;

    .line 440
    .line 441
    invoke-static {v5, v4, p2, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->R(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 442
    .line 443
    .line 444
    goto/16 :goto_1

    .line 445
    .line 446
    :pswitch_15
    aget v5, v0, v3

    .line 447
    .line 448
    and-int/2addr v4, v8

    .line 449
    int-to-long v8, v4

    .line 450
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 451
    .line 452
    invoke-virtual {v4, v8, v9, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 453
    .line 454
    .line 455
    move-result-object v4

    .line 456
    check-cast v4, Ljava/util/List;

    .line 457
    .line 458
    invoke-static {v5, v4, p2, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->Q(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 459
    .line 460
    .line 461
    goto/16 :goto_1

    .line 462
    .line 463
    :pswitch_16
    aget v5, v0, v3

    .line 464
    .line 465
    and-int/2addr v4, v8

    .line 466
    int-to-long v8, v4

    .line 467
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 468
    .line 469
    invoke-virtual {v4, v8, v9, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 470
    .line 471
    .line 472
    move-result-object v4

    .line 473
    check-cast v4, Ljava/util/List;

    .line 474
    .line 475
    invoke-static {v5, v4, p2, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->P(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 476
    .line 477
    .line 478
    goto/16 :goto_1

    .line 479
    .line 480
    :pswitch_17
    aget v5, v0, v3

    .line 481
    .line 482
    and-int/2addr v4, v8

    .line 483
    int-to-long v8, v4

    .line 484
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 485
    .line 486
    invoke-virtual {v4, v8, v9, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 487
    .line 488
    .line 489
    move-result-object v4

    .line 490
    check-cast v4, Ljava/util/List;

    .line 491
    .line 492
    invoke-static {v5, v4, p2, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->O(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 493
    .line 494
    .line 495
    goto/16 :goto_1

    .line 496
    .line 497
    :pswitch_18
    aget v5, v0, v3

    .line 498
    .line 499
    and-int/2addr v4, v8

    .line 500
    int-to-long v8, v4

    .line 501
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 502
    .line 503
    invoke-virtual {v4, v8, v9, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 504
    .line 505
    .line 506
    move-result-object v4

    .line 507
    check-cast v4, Ljava/util/List;

    .line 508
    .line 509
    invoke-static {v5, v4, p2, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->G(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 510
    .line 511
    .line 512
    goto/16 :goto_1

    .line 513
    .line 514
    :pswitch_19
    aget v5, v0, v3

    .line 515
    .line 516
    and-int/2addr v4, v8

    .line 517
    int-to-long v8, v4

    .line 518
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 519
    .line 520
    invoke-virtual {v4, v8, v9, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 521
    .line 522
    .line 523
    move-result-object v4

    .line 524
    check-cast v4, Ljava/util/List;

    .line 525
    .line 526
    invoke-static {v5, v4, p2, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->T(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 527
    .line 528
    .line 529
    goto/16 :goto_1

    .line 530
    .line 531
    :pswitch_1a
    aget v5, v0, v3

    .line 532
    .line 533
    and-int/2addr v4, v8

    .line 534
    int-to-long v8, v4

    .line 535
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 536
    .line 537
    invoke-virtual {v4, v8, v9, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 538
    .line 539
    .line 540
    move-result-object v4

    .line 541
    check-cast v4, Ljava/util/List;

    .line 542
    .line 543
    invoke-static {v5, v4, p2, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->D(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 544
    .line 545
    .line 546
    goto/16 :goto_1

    .line 547
    .line 548
    :pswitch_1b
    aget v5, v0, v3

    .line 549
    .line 550
    and-int/2addr v4, v8

    .line 551
    int-to-long v8, v4

    .line 552
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 553
    .line 554
    invoke-virtual {v4, v8, v9, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 555
    .line 556
    .line 557
    move-result-object v4

    .line 558
    check-cast v4, Ljava/util/List;

    .line 559
    .line 560
    invoke-static {v5, v4, p2, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->H(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 561
    .line 562
    .line 563
    goto/16 :goto_1

    .line 564
    .line 565
    :pswitch_1c
    aget v5, v0, v3

    .line 566
    .line 567
    and-int/2addr v4, v8

    .line 568
    int-to-long v8, v4

    .line 569
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 570
    .line 571
    invoke-virtual {v4, v8, v9, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 572
    .line 573
    .line 574
    move-result-object v4

    .line 575
    check-cast v4, Ljava/util/List;

    .line 576
    .line 577
    invoke-static {v5, v4, p2, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->I(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 578
    .line 579
    .line 580
    goto/16 :goto_1

    .line 581
    .line 582
    :pswitch_1d
    aget v5, v0, v3

    .line 583
    .line 584
    and-int/2addr v4, v8

    .line 585
    int-to-long v8, v4

    .line 586
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 587
    .line 588
    invoke-virtual {v4, v8, v9, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 589
    .line 590
    .line 591
    move-result-object v4

    .line 592
    check-cast v4, Ljava/util/List;

    .line 593
    .line 594
    invoke-static {v5, v4, p2, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->L(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 595
    .line 596
    .line 597
    goto/16 :goto_1

    .line 598
    .line 599
    :pswitch_1e
    aget v5, v0, v3

    .line 600
    .line 601
    and-int/2addr v4, v8

    .line 602
    int-to-long v8, v4

    .line 603
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 604
    .line 605
    invoke-virtual {v4, v8, v9, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 606
    .line 607
    .line 608
    move-result-object v4

    .line 609
    check-cast v4, Ljava/util/List;

    .line 610
    .line 611
    invoke-static {v5, v4, p2, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->U(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 612
    .line 613
    .line 614
    goto/16 :goto_1

    .line 615
    .line 616
    :pswitch_1f
    aget v5, v0, v3

    .line 617
    .line 618
    and-int/2addr v4, v8

    .line 619
    int-to-long v8, v4

    .line 620
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 621
    .line 622
    invoke-virtual {v4, v8, v9, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 623
    .line 624
    .line 625
    move-result-object v4

    .line 626
    check-cast v4, Ljava/util/List;

    .line 627
    .line 628
    invoke-static {v5, v4, p2, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->M(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 629
    .line 630
    .line 631
    goto/16 :goto_1

    .line 632
    .line 633
    :pswitch_20
    aget v5, v0, v3

    .line 634
    .line 635
    and-int/2addr v4, v8

    .line 636
    int-to-long v8, v4

    .line 637
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 638
    .line 639
    invoke-virtual {v4, v8, v9, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 640
    .line 641
    .line 642
    move-result-object v4

    .line 643
    check-cast v4, Ljava/util/List;

    .line 644
    .line 645
    invoke-static {v5, v4, p2, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->J(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 646
    .line 647
    .line 648
    goto/16 :goto_1

    .line 649
    .line 650
    :pswitch_21
    aget v5, v0, v3

    .line 651
    .line 652
    and-int/2addr v4, v8

    .line 653
    int-to-long v8, v4

    .line 654
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 655
    .line 656
    invoke-virtual {v4, v8, v9, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 657
    .line 658
    .line 659
    move-result-object v4

    .line 660
    check-cast v4, Ljava/util/List;

    .line 661
    .line 662
    invoke-static {v5, v4, p2, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->F(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 663
    .line 664
    .line 665
    goto/16 :goto_1

    .line 666
    .line 667
    :pswitch_22
    aget v5, v0, v3

    .line 668
    .line 669
    and-int/2addr v4, v8

    .line 670
    int-to-long v6, v4

    .line 671
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 672
    .line 673
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 674
    .line 675
    .line 676
    move-result-object v4

    .line 677
    check-cast v4, Ljava/util/List;

    .line 678
    .line 679
    invoke-static {v5, v4, p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/d0;->R(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 680
    .line 681
    .line 682
    goto/16 :goto_1

    .line 683
    .line 684
    :pswitch_23
    aget v5, v0, v3

    .line 685
    .line 686
    and-int/2addr v4, v8

    .line 687
    int-to-long v6, v4

    .line 688
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 689
    .line 690
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 691
    .line 692
    .line 693
    move-result-object v4

    .line 694
    check-cast v4, Ljava/util/List;

    .line 695
    .line 696
    invoke-static {v5, v4, p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/d0;->Q(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 697
    .line 698
    .line 699
    goto/16 :goto_1

    .line 700
    .line 701
    :pswitch_24
    aget v5, v0, v3

    .line 702
    .line 703
    and-int/2addr v4, v8

    .line 704
    int-to-long v6, v4

    .line 705
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 706
    .line 707
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 708
    .line 709
    .line 710
    move-result-object v4

    .line 711
    check-cast v4, Ljava/util/List;

    .line 712
    .line 713
    invoke-static {v5, v4, p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/d0;->P(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 714
    .line 715
    .line 716
    goto/16 :goto_1

    .line 717
    .line 718
    :pswitch_25
    aget v5, v0, v3

    .line 719
    .line 720
    and-int/2addr v4, v8

    .line 721
    int-to-long v6, v4

    .line 722
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 723
    .line 724
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 725
    .line 726
    .line 727
    move-result-object v4

    .line 728
    check-cast v4, Ljava/util/List;

    .line 729
    .line 730
    invoke-static {v5, v4, p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/d0;->O(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 731
    .line 732
    .line 733
    goto/16 :goto_1

    .line 734
    .line 735
    :pswitch_26
    aget v5, v0, v3

    .line 736
    .line 737
    and-int/2addr v4, v8

    .line 738
    int-to-long v6, v4

    .line 739
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 740
    .line 741
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 742
    .line 743
    .line 744
    move-result-object v4

    .line 745
    check-cast v4, Ljava/util/List;

    .line 746
    .line 747
    invoke-static {v5, v4, p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/d0;->G(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 748
    .line 749
    .line 750
    goto/16 :goto_1

    .line 751
    .line 752
    :pswitch_27
    aget v5, v0, v3

    .line 753
    .line 754
    and-int/2addr v4, v8

    .line 755
    int-to-long v6, v4

    .line 756
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 757
    .line 758
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 759
    .line 760
    .line 761
    move-result-object v4

    .line 762
    check-cast v4, Ljava/util/List;

    .line 763
    .line 764
    invoke-static {v5, v4, p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/d0;->T(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 765
    .line 766
    .line 767
    goto/16 :goto_1

    .line 768
    .line 769
    :pswitch_28
    aget v5, v0, v3

    .line 770
    .line 771
    and-int/2addr v4, v8

    .line 772
    int-to-long v6, v4

    .line 773
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 774
    .line 775
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 776
    .line 777
    .line 778
    move-result-object v4

    .line 779
    check-cast v4, Ljava/util/List;

    .line 780
    .line 781
    invoke-static {v5, v4, p2}, Lcom/google/crypto/tink/shaded/protobuf/d0;->E(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;)V

    .line 782
    .line 783
    .line 784
    goto/16 :goto_1

    .line 785
    .line 786
    :pswitch_29
    aget v5, v0, v3

    .line 787
    .line 788
    and-int/2addr v4, v8

    .line 789
    int-to-long v6, v4

    .line 790
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 791
    .line 792
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 793
    .line 794
    .line 795
    move-result-object v4

    .line 796
    check-cast v4, Ljava/util/List;

    .line 797
    .line 798
    invoke-virtual {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 799
    .line 800
    .line 801
    move-result-object v6

    .line 802
    invoke-static {v5, v4, p2, v6}, Lcom/google/crypto/tink/shaded/protobuf/d0;->N(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Lcom/google/crypto/tink/shaded/protobuf/c0;)V

    .line 803
    .line 804
    .line 805
    goto/16 :goto_1

    .line 806
    .line 807
    :pswitch_2a
    aget v5, v0, v3

    .line 808
    .line 809
    and-int/2addr v4, v8

    .line 810
    int-to-long v6, v4

    .line 811
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 812
    .line 813
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 814
    .line 815
    .line 816
    move-result-object v4

    .line 817
    check-cast v4, Ljava/util/List;

    .line 818
    .line 819
    invoke-static {v5, v4, p2}, Lcom/google/crypto/tink/shaded/protobuf/d0;->S(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;)V

    .line 820
    .line 821
    .line 822
    goto/16 :goto_1

    .line 823
    .line 824
    :pswitch_2b
    aget v5, v0, v3

    .line 825
    .line 826
    and-int/2addr v4, v8

    .line 827
    int-to-long v6, v4

    .line 828
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 829
    .line 830
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 831
    .line 832
    .line 833
    move-result-object v4

    .line 834
    check-cast v4, Ljava/util/List;

    .line 835
    .line 836
    invoke-static {v5, v4, p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/d0;->D(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 837
    .line 838
    .line 839
    goto/16 :goto_1

    .line 840
    .line 841
    :pswitch_2c
    aget v5, v0, v3

    .line 842
    .line 843
    and-int/2addr v4, v8

    .line 844
    int-to-long v6, v4

    .line 845
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 846
    .line 847
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 848
    .line 849
    .line 850
    move-result-object v4

    .line 851
    check-cast v4, Ljava/util/List;

    .line 852
    .line 853
    invoke-static {v5, v4, p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/d0;->H(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 854
    .line 855
    .line 856
    goto/16 :goto_1

    .line 857
    .line 858
    :pswitch_2d
    aget v5, v0, v3

    .line 859
    .line 860
    and-int/2addr v4, v8

    .line 861
    int-to-long v6, v4

    .line 862
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 863
    .line 864
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 865
    .line 866
    .line 867
    move-result-object v4

    .line 868
    check-cast v4, Ljava/util/List;

    .line 869
    .line 870
    invoke-static {v5, v4, p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/d0;->I(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 871
    .line 872
    .line 873
    goto/16 :goto_1

    .line 874
    .line 875
    :pswitch_2e
    aget v5, v0, v3

    .line 876
    .line 877
    and-int/2addr v4, v8

    .line 878
    int-to-long v6, v4

    .line 879
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 880
    .line 881
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 882
    .line 883
    .line 884
    move-result-object v4

    .line 885
    check-cast v4, Ljava/util/List;

    .line 886
    .line 887
    invoke-static {v5, v4, p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/d0;->L(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 888
    .line 889
    .line 890
    goto/16 :goto_1

    .line 891
    .line 892
    :pswitch_2f
    aget v5, v0, v3

    .line 893
    .line 894
    and-int/2addr v4, v8

    .line 895
    int-to-long v6, v4

    .line 896
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 897
    .line 898
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 899
    .line 900
    .line 901
    move-result-object v4

    .line 902
    check-cast v4, Ljava/util/List;

    .line 903
    .line 904
    invoke-static {v5, v4, p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/d0;->U(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 905
    .line 906
    .line 907
    goto/16 :goto_1

    .line 908
    .line 909
    :pswitch_30
    aget v5, v0, v3

    .line 910
    .line 911
    and-int/2addr v4, v8

    .line 912
    int-to-long v6, v4

    .line 913
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 914
    .line 915
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 916
    .line 917
    .line 918
    move-result-object v4

    .line 919
    check-cast v4, Ljava/util/List;

    .line 920
    .line 921
    invoke-static {v5, v4, p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/d0;->M(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 922
    .line 923
    .line 924
    goto/16 :goto_1

    .line 925
    .line 926
    :pswitch_31
    aget v5, v0, v3

    .line 927
    .line 928
    and-int/2addr v4, v8

    .line 929
    int-to-long v6, v4

    .line 930
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 931
    .line 932
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 933
    .line 934
    .line 935
    move-result-object v4

    .line 936
    check-cast v4, Ljava/util/List;

    .line 937
    .line 938
    invoke-static {v5, v4, p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/d0;->J(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 939
    .line 940
    .line 941
    goto/16 :goto_1

    .line 942
    .line 943
    :pswitch_32
    aget v5, v0, v3

    .line 944
    .line 945
    and-int/2addr v4, v8

    .line 946
    int-to-long v6, v4

    .line 947
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 948
    .line 949
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 950
    .line 951
    .line 952
    move-result-object v4

    .line 953
    check-cast v4, Ljava/util/List;

    .line 954
    .line 955
    invoke-static {v5, v4, p2, v2}, Lcom/google/crypto/tink/shaded/protobuf/d0;->F(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/L;Z)V

    .line 956
    .line 957
    .line 958
    goto/16 :goto_1

    .line 959
    .line 960
    :pswitch_33
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 961
    .line 962
    .line 963
    move-result v6

    .line 964
    if-eqz v6, :cond_1

    .line 965
    .line 966
    and-int/2addr v4, v8

    .line 967
    int-to-long v6, v4

    .line 968
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 969
    .line 970
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 971
    .line 972
    .line 973
    move-result-object v4

    .line 974
    invoke-virtual {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 975
    .line 976
    .line 977
    move-result-object v6

    .line 978
    invoke-virtual {p2, v5, v4, v6}, Lcom/google/crypto/tink/shaded/protobuf/L;->h(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/c0;)V

    .line 979
    .line 980
    .line 981
    goto/16 :goto_1

    .line 982
    .line 983
    :pswitch_34
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 984
    .line 985
    .line 986
    move-result v6

    .line 987
    if-eqz v6, :cond_1

    .line 988
    .line 989
    and-int/2addr v4, v8

    .line 990
    int-to-long v6, v4

    .line 991
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 992
    .line 993
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->h(JLjava/lang/Object;)J

    .line 994
    .line 995
    .line 996
    move-result-wide v6

    .line 997
    invoke-virtual {p2, v6, v7, v5}, Lcom/google/crypto/tink/shaded/protobuf/L;->o(JI)V

    .line 998
    .line 999
    .line 1000
    goto/16 :goto_1

    .line 1001
    .line 1002
    :pswitch_35
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1003
    .line 1004
    .line 1005
    move-result v6

    .line 1006
    if-eqz v6, :cond_1

    .line 1007
    .line 1008
    and-int/2addr v4, v8

    .line 1009
    int-to-long v6, v4

    .line 1010
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 1011
    .line 1012
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 1013
    .line 1014
    .line 1015
    move-result v4

    .line 1016
    invoke-virtual {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/L;->n(II)V

    .line 1017
    .line 1018
    .line 1019
    goto/16 :goto_1

    .line 1020
    .line 1021
    :pswitch_36
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1022
    .line 1023
    .line 1024
    move-result v6

    .line 1025
    if-eqz v6, :cond_1

    .line 1026
    .line 1027
    and-int/2addr v4, v8

    .line 1028
    int-to-long v6, v4

    .line 1029
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 1030
    .line 1031
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->h(JLjava/lang/Object;)J

    .line 1032
    .line 1033
    .line 1034
    move-result-wide v6

    .line 1035
    invoke-virtual {p2, v6, v7, v5}, Lcom/google/crypto/tink/shaded/protobuf/L;->m(JI)V

    .line 1036
    .line 1037
    .line 1038
    goto/16 :goto_1

    .line 1039
    .line 1040
    :pswitch_37
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1041
    .line 1042
    .line 1043
    move-result v6

    .line 1044
    if-eqz v6, :cond_1

    .line 1045
    .line 1046
    and-int/2addr v4, v8

    .line 1047
    int-to-long v6, v4

    .line 1048
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 1049
    .line 1050
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 1051
    .line 1052
    .line 1053
    move-result v4

    .line 1054
    invoke-virtual {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/L;->l(II)V

    .line 1055
    .line 1056
    .line 1057
    goto/16 :goto_1

    .line 1058
    .line 1059
    :pswitch_38
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1060
    .line 1061
    .line 1062
    move-result v6

    .line 1063
    if-eqz v6, :cond_1

    .line 1064
    .line 1065
    and-int/2addr v4, v8

    .line 1066
    int-to-long v6, v4

    .line 1067
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 1068
    .line 1069
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 1070
    .line 1071
    .line 1072
    move-result v4

    .line 1073
    invoke-virtual {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/L;->d(II)V

    .line 1074
    .line 1075
    .line 1076
    goto/16 :goto_1

    .line 1077
    .line 1078
    :pswitch_39
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1079
    .line 1080
    .line 1081
    move-result v6

    .line 1082
    if-eqz v6, :cond_1

    .line 1083
    .line 1084
    and-int/2addr v4, v8

    .line 1085
    int-to-long v6, v4

    .line 1086
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 1087
    .line 1088
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 1089
    .line 1090
    .line 1091
    move-result v4

    .line 1092
    invoke-virtual {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/L;->p(II)V

    .line 1093
    .line 1094
    .line 1095
    goto/16 :goto_1

    .line 1096
    .line 1097
    :pswitch_3a
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1098
    .line 1099
    .line 1100
    move-result v6

    .line 1101
    if-eqz v6, :cond_1

    .line 1102
    .line 1103
    and-int/2addr v4, v8

    .line 1104
    int-to-long v6, v4

    .line 1105
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 1106
    .line 1107
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1108
    .line 1109
    .line 1110
    move-result-object v4

    .line 1111
    check-cast v4, Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 1112
    .line 1113
    invoke-virtual {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/L;->b(ILcom/google/crypto/tink/shaded/protobuf/i;)V

    .line 1114
    .line 1115
    .line 1116
    goto/16 :goto_1

    .line 1117
    .line 1118
    :pswitch_3b
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1119
    .line 1120
    .line 1121
    move-result v6

    .line 1122
    if-eqz v6, :cond_1

    .line 1123
    .line 1124
    and-int/2addr v4, v8

    .line 1125
    int-to-long v6, v4

    .line 1126
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 1127
    .line 1128
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1129
    .line 1130
    .line 1131
    move-result-object v4

    .line 1132
    invoke-virtual {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 1133
    .line 1134
    .line 1135
    move-result-object v6

    .line 1136
    invoke-virtual {p2, v5, v4, v6}, Lcom/google/crypto/tink/shaded/protobuf/L;->k(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/c0;)V

    .line 1137
    .line 1138
    .line 1139
    goto/16 :goto_1

    .line 1140
    .line 1141
    :pswitch_3c
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1142
    .line 1143
    .line 1144
    move-result v6

    .line 1145
    if-eqz v6, :cond_1

    .line 1146
    .line 1147
    and-int/2addr v4, v8

    .line 1148
    int-to-long v6, v4

    .line 1149
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 1150
    .line 1151
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 1152
    .line 1153
    .line 1154
    move-result-object v4

    .line 1155
    invoke-static {v5, v4, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->Z(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/L;)V

    .line 1156
    .line 1157
    .line 1158
    goto/16 :goto_1

    .line 1159
    .line 1160
    :pswitch_3d
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1161
    .line 1162
    .line 1163
    move-result v6

    .line 1164
    if-eqz v6, :cond_1

    .line 1165
    .line 1166
    and-int/2addr v4, v8

    .line 1167
    int-to-long v6, v4

    .line 1168
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 1169
    .line 1170
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->c(JLjava/lang/Object;)Z

    .line 1171
    .line 1172
    .line 1173
    move-result v4

    .line 1174
    invoke-virtual {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/L;->a(IZ)V

    .line 1175
    .line 1176
    .line 1177
    goto/16 :goto_1

    .line 1178
    .line 1179
    :pswitch_3e
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1180
    .line 1181
    .line 1182
    move-result v6

    .line 1183
    if-eqz v6, :cond_1

    .line 1184
    .line 1185
    and-int/2addr v4, v8

    .line 1186
    int-to-long v6, v4

    .line 1187
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 1188
    .line 1189
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 1190
    .line 1191
    .line 1192
    move-result v4

    .line 1193
    invoke-virtual {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/L;->e(II)V

    .line 1194
    .line 1195
    .line 1196
    goto :goto_1

    .line 1197
    :pswitch_3f
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1198
    .line 1199
    .line 1200
    move-result v6

    .line 1201
    if-eqz v6, :cond_1

    .line 1202
    .line 1203
    and-int/2addr v4, v8

    .line 1204
    int-to-long v6, v4

    .line 1205
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 1206
    .line 1207
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->h(JLjava/lang/Object;)J

    .line 1208
    .line 1209
    .line 1210
    move-result-wide v6

    .line 1211
    invoke-virtual {p2, v6, v7, v5}, Lcom/google/crypto/tink/shaded/protobuf/L;->f(JI)V

    .line 1212
    .line 1213
    .line 1214
    goto :goto_1

    .line 1215
    :pswitch_40
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1216
    .line 1217
    .line 1218
    move-result v6

    .line 1219
    if-eqz v6, :cond_1

    .line 1220
    .line 1221
    and-int/2addr v4, v8

    .line 1222
    int-to-long v6, v4

    .line 1223
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 1224
    .line 1225
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 1226
    .line 1227
    .line 1228
    move-result v4

    .line 1229
    invoke-virtual {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/L;->i(II)V

    .line 1230
    .line 1231
    .line 1232
    goto :goto_1

    .line 1233
    :pswitch_41
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1234
    .line 1235
    .line 1236
    move-result v6

    .line 1237
    if-eqz v6, :cond_1

    .line 1238
    .line 1239
    and-int/2addr v4, v8

    .line 1240
    int-to-long v6, v4

    .line 1241
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 1242
    .line 1243
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->h(JLjava/lang/Object;)J

    .line 1244
    .line 1245
    .line 1246
    move-result-wide v6

    .line 1247
    invoke-virtual {p2, v6, v7, v5}, Lcom/google/crypto/tink/shaded/protobuf/L;->q(JI)V

    .line 1248
    .line 1249
    .line 1250
    goto :goto_1

    .line 1251
    :pswitch_42
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1252
    .line 1253
    .line 1254
    move-result v6

    .line 1255
    if-eqz v6, :cond_1

    .line 1256
    .line 1257
    and-int/2addr v4, v8

    .line 1258
    int-to-long v6, v4

    .line 1259
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 1260
    .line 1261
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->h(JLjava/lang/Object;)J

    .line 1262
    .line 1263
    .line 1264
    move-result-wide v6

    .line 1265
    invoke-virtual {p2, v6, v7, v5}, Lcom/google/crypto/tink/shaded/protobuf/L;->j(JI)V

    .line 1266
    .line 1267
    .line 1268
    goto :goto_1

    .line 1269
    :pswitch_43
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1270
    .line 1271
    .line 1272
    move-result v6

    .line 1273
    if-eqz v6, :cond_1

    .line 1274
    .line 1275
    and-int/2addr v4, v8

    .line 1276
    int-to-long v6, v4

    .line 1277
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 1278
    .line 1279
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->f(JLjava/lang/Object;)F

    .line 1280
    .line 1281
    .line 1282
    move-result v4

    .line 1283
    invoke-virtual {p2, v5, v4}, Lcom/google/crypto/tink/shaded/protobuf/L;->g(IF)V

    .line 1284
    .line 1285
    .line 1286
    goto :goto_1

    .line 1287
    :pswitch_44
    invoke-virtual {p0, v3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1288
    .line 1289
    .line 1290
    move-result v6

    .line 1291
    if-eqz v6, :cond_1

    .line 1292
    .line 1293
    and-int/2addr v4, v8

    .line 1294
    int-to-long v6, v4

    .line 1295
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 1296
    .line 1297
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->e(JLjava/lang/Object;)D

    .line 1298
    .line 1299
    .line 1300
    move-result-wide v6

    .line 1301
    invoke-virtual {p2, v5, v6, v7}, Lcom/google/crypto/tink/shaded/protobuf/L;->c(ID)V

    .line 1302
    .line 1303
    .line 1304
    :cond_1
    :goto_1
    add-int/lit8 v3, v3, 0x3

    .line 1305
    .line 1306
    goto/16 :goto_0

    .line 1307
    .line 1308
    :cond_2
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->m:Lcom/google/crypto/tink/shaded/protobuf/g0;

    .line 1309
    .line 1310
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1311
    .line 1312
    .line 1313
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/w;

    .line 1314
    .line 1315
    iget-object p1, p1, Lcom/google/crypto/tink/shaded/protobuf/w;->unknownFields:Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 1316
    .line 1317
    invoke-virtual {p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/f0;->e(Lcom/google/crypto/tink/shaded/protobuf/L;)V

    .line 1318
    .line 1319
    .line 1320
    goto :goto_2

    .line 1321
    :cond_3
    invoke-virtual {p0, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->Y(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/L;)V

    .line 1322
    .line 1323
    .line 1324
    :goto_2
    return-void

    .line 1325
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final i(Lcom/google/crypto/tink/shaded/protobuf/w;)I
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    if-ge v2, v1, :cond_3

    .line 7
    .line 8
    invoke-virtual {p0, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->X(I)I

    .line 9
    .line 10
    .line 11
    move-result v4

    .line 12
    aget v5, v0, v2

    .line 13
    .line 14
    const v6, 0xfffff

    .line 15
    .line 16
    .line 17
    and-int/2addr v6, v4

    .line 18
    int-to-long v6, v6

    .line 19
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->W(I)I

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    const/16 v8, 0x4d5

    .line 24
    .line 25
    const/16 v9, 0x4cf

    .line 26
    .line 27
    const/16 v10, 0x25

    .line 28
    .line 29
    packed-switch v4, :pswitch_data_0

    .line 30
    .line 31
    .line 32
    goto/16 :goto_4

    .line 33
    .line 34
    :pswitch_0
    invoke-virtual {p0, p1, v5, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-eqz v4, :cond_2

    .line 39
    .line 40
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 41
    .line 42
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    mul-int/lit8 v3, v3, 0x35

    .line 47
    .line 48
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    :goto_1
    add-int/2addr v4, v3

    .line 53
    move v3, v4

    .line 54
    goto/16 :goto_4

    .line 55
    .line 56
    :pswitch_1
    invoke-virtual {p0, p1, v5, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-eqz v4, :cond_2

    .line 61
    .line 62
    mul-int/lit8 v3, v3, 0x35

    .line 63
    .line 64
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->G(JLjava/lang/Object;)J

    .line 65
    .line 66
    .line 67
    move-result-wide v4

    .line 68
    invoke-static {v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/A;->b(J)I

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    goto :goto_1

    .line 73
    :pswitch_2
    invoke-virtual {p0, p1, v5, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    if-eqz v4, :cond_2

    .line 78
    .line 79
    mul-int/lit8 v3, v3, 0x35

    .line 80
    .line 81
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->F(JLjava/lang/Object;)I

    .line 82
    .line 83
    .line 84
    move-result v4

    .line 85
    goto :goto_1

    .line 86
    :pswitch_3
    invoke-virtual {p0, p1, v5, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    if-eqz v4, :cond_2

    .line 91
    .line 92
    mul-int/lit8 v3, v3, 0x35

    .line 93
    .line 94
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->G(JLjava/lang/Object;)J

    .line 95
    .line 96
    .line 97
    move-result-wide v4

    .line 98
    invoke-static {v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/A;->b(J)I

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    goto :goto_1

    .line 103
    :pswitch_4
    invoke-virtual {p0, p1, v5, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 104
    .line 105
    .line 106
    move-result v4

    .line 107
    if-eqz v4, :cond_2

    .line 108
    .line 109
    mul-int/lit8 v3, v3, 0x35

    .line 110
    .line 111
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->F(JLjava/lang/Object;)I

    .line 112
    .line 113
    .line 114
    move-result v4

    .line 115
    goto :goto_1

    .line 116
    :pswitch_5
    invoke-virtual {p0, p1, v5, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 117
    .line 118
    .line 119
    move-result v4

    .line 120
    if-eqz v4, :cond_2

    .line 121
    .line 122
    mul-int/lit8 v3, v3, 0x35

    .line 123
    .line 124
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->F(JLjava/lang/Object;)I

    .line 125
    .line 126
    .line 127
    move-result v4

    .line 128
    goto :goto_1

    .line 129
    :pswitch_6
    invoke-virtual {p0, p1, v5, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 130
    .line 131
    .line 132
    move-result v4

    .line 133
    if-eqz v4, :cond_2

    .line 134
    .line 135
    mul-int/lit8 v3, v3, 0x35

    .line 136
    .line 137
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->F(JLjava/lang/Object;)I

    .line 138
    .line 139
    .line 140
    move-result v4

    .line 141
    goto :goto_1

    .line 142
    :pswitch_7
    invoke-virtual {p0, p1, v5, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 143
    .line 144
    .line 145
    move-result v4

    .line 146
    if-eqz v4, :cond_2

    .line 147
    .line 148
    mul-int/lit8 v3, v3, 0x35

    .line 149
    .line 150
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 151
    .line 152
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 157
    .line 158
    .line 159
    move-result v4

    .line 160
    goto :goto_1

    .line 161
    :pswitch_8
    invoke-virtual {p0, p1, v5, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 162
    .line 163
    .line 164
    move-result v4

    .line 165
    if-eqz v4, :cond_2

    .line 166
    .line 167
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 168
    .line 169
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v4

    .line 173
    mul-int/lit8 v3, v3, 0x35

    .line 174
    .line 175
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 176
    .line 177
    .line 178
    move-result v4

    .line 179
    goto :goto_1

    .line 180
    :pswitch_9
    invoke-virtual {p0, p1, v5, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 181
    .line 182
    .line 183
    move-result v4

    .line 184
    if-eqz v4, :cond_2

    .line 185
    .line 186
    mul-int/lit8 v3, v3, 0x35

    .line 187
    .line 188
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 189
    .line 190
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v4

    .line 194
    check-cast v4, Ljava/lang/String;

    .line 195
    .line 196
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    .line 197
    .line 198
    .line 199
    move-result v4

    .line 200
    goto/16 :goto_1

    .line 201
    .line 202
    :pswitch_a
    invoke-virtual {p0, p1, v5, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 203
    .line 204
    .line 205
    move-result v4

    .line 206
    if-eqz v4, :cond_2

    .line 207
    .line 208
    mul-int/lit8 v3, v3, 0x35

    .line 209
    .line 210
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 211
    .line 212
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v4

    .line 216
    check-cast v4, Ljava/lang/Boolean;

    .line 217
    .line 218
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 219
    .line 220
    .line 221
    move-result v4

    .line 222
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/A;->a:Ljava/nio/charset/Charset;

    .line 223
    .line 224
    if-eqz v4, :cond_0

    .line 225
    .line 226
    :goto_2
    move v8, v9

    .line 227
    :cond_0
    add-int/2addr v8, v3

    .line 228
    move v3, v8

    .line 229
    goto/16 :goto_4

    .line 230
    .line 231
    :pswitch_b
    invoke-virtual {p0, p1, v5, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 232
    .line 233
    .line 234
    move-result v4

    .line 235
    if-eqz v4, :cond_2

    .line 236
    .line 237
    mul-int/lit8 v3, v3, 0x35

    .line 238
    .line 239
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->F(JLjava/lang/Object;)I

    .line 240
    .line 241
    .line 242
    move-result v4

    .line 243
    goto/16 :goto_1

    .line 244
    .line 245
    :pswitch_c
    invoke-virtual {p0, p1, v5, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 246
    .line 247
    .line 248
    move-result v4

    .line 249
    if-eqz v4, :cond_2

    .line 250
    .line 251
    mul-int/lit8 v3, v3, 0x35

    .line 252
    .line 253
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->G(JLjava/lang/Object;)J

    .line 254
    .line 255
    .line 256
    move-result-wide v4

    .line 257
    invoke-static {v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/A;->b(J)I

    .line 258
    .line 259
    .line 260
    move-result v4

    .line 261
    goto/16 :goto_1

    .line 262
    .line 263
    :pswitch_d
    invoke-virtual {p0, p1, v5, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 264
    .line 265
    .line 266
    move-result v4

    .line 267
    if-eqz v4, :cond_2

    .line 268
    .line 269
    mul-int/lit8 v3, v3, 0x35

    .line 270
    .line 271
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->F(JLjava/lang/Object;)I

    .line 272
    .line 273
    .line 274
    move-result v4

    .line 275
    goto/16 :goto_1

    .line 276
    .line 277
    :pswitch_e
    invoke-virtual {p0, p1, v5, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 278
    .line 279
    .line 280
    move-result v4

    .line 281
    if-eqz v4, :cond_2

    .line 282
    .line 283
    mul-int/lit8 v3, v3, 0x35

    .line 284
    .line 285
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->G(JLjava/lang/Object;)J

    .line 286
    .line 287
    .line 288
    move-result-wide v4

    .line 289
    invoke-static {v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/A;->b(J)I

    .line 290
    .line 291
    .line 292
    move-result v4

    .line 293
    goto/16 :goto_1

    .line 294
    .line 295
    :pswitch_f
    invoke-virtual {p0, p1, v5, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 296
    .line 297
    .line 298
    move-result v4

    .line 299
    if-eqz v4, :cond_2

    .line 300
    .line 301
    mul-int/lit8 v3, v3, 0x35

    .line 302
    .line 303
    invoke-static {v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->G(JLjava/lang/Object;)J

    .line 304
    .line 305
    .line 306
    move-result-wide v4

    .line 307
    invoke-static {v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/A;->b(J)I

    .line 308
    .line 309
    .line 310
    move-result v4

    .line 311
    goto/16 :goto_1

    .line 312
    .line 313
    :pswitch_10
    invoke-virtual {p0, p1, v5, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 314
    .line 315
    .line 316
    move-result v4

    .line 317
    if-eqz v4, :cond_2

    .line 318
    .line 319
    mul-int/lit8 v3, v3, 0x35

    .line 320
    .line 321
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 322
    .line 323
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 324
    .line 325
    .line 326
    move-result-object v4

    .line 327
    check-cast v4, Ljava/lang/Float;

    .line 328
    .line 329
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 330
    .line 331
    .line 332
    move-result v4

    .line 333
    invoke-static {v4}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 334
    .line 335
    .line 336
    move-result v4

    .line 337
    goto/16 :goto_1

    .line 338
    .line 339
    :pswitch_11
    invoke-virtual {p0, p1, v5, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 340
    .line 341
    .line 342
    move-result v4

    .line 343
    if-eqz v4, :cond_2

    .line 344
    .line 345
    mul-int/lit8 v3, v3, 0x35

    .line 346
    .line 347
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 348
    .line 349
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 350
    .line 351
    .line 352
    move-result-object v4

    .line 353
    check-cast v4, Ljava/lang/Double;

    .line 354
    .line 355
    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    .line 356
    .line 357
    .line 358
    move-result-wide v4

    .line 359
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 360
    .line 361
    .line 362
    move-result-wide v4

    .line 363
    invoke-static {v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/A;->b(J)I

    .line 364
    .line 365
    .line 366
    move-result v4

    .line 367
    goto/16 :goto_1

    .line 368
    .line 369
    :pswitch_12
    mul-int/lit8 v3, v3, 0x35

    .line 370
    .line 371
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 372
    .line 373
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 374
    .line 375
    .line 376
    move-result-object v4

    .line 377
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 378
    .line 379
    .line 380
    move-result v4

    .line 381
    goto/16 :goto_1

    .line 382
    .line 383
    :pswitch_13
    mul-int/lit8 v3, v3, 0x35

    .line 384
    .line 385
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 386
    .line 387
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 388
    .line 389
    .line 390
    move-result-object v4

    .line 391
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 392
    .line 393
    .line 394
    move-result v4

    .line 395
    goto/16 :goto_1

    .line 396
    .line 397
    :pswitch_14
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 398
    .line 399
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 400
    .line 401
    .line 402
    move-result-object v4

    .line 403
    if-eqz v4, :cond_1

    .line 404
    .line 405
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 406
    .line 407
    .line 408
    move-result v10

    .line 409
    :cond_1
    :goto_3
    mul-int/lit8 v3, v3, 0x35

    .line 410
    .line 411
    add-int/2addr v3, v10

    .line 412
    goto/16 :goto_4

    .line 413
    .line 414
    :pswitch_15
    mul-int/lit8 v3, v3, 0x35

    .line 415
    .line 416
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 417
    .line 418
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->h(JLjava/lang/Object;)J

    .line 419
    .line 420
    .line 421
    move-result-wide v4

    .line 422
    invoke-static {v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/A;->b(J)I

    .line 423
    .line 424
    .line 425
    move-result v4

    .line 426
    goto/16 :goto_1

    .line 427
    .line 428
    :pswitch_16
    mul-int/lit8 v3, v3, 0x35

    .line 429
    .line 430
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 431
    .line 432
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 433
    .line 434
    .line 435
    move-result v4

    .line 436
    goto/16 :goto_1

    .line 437
    .line 438
    :pswitch_17
    mul-int/lit8 v3, v3, 0x35

    .line 439
    .line 440
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 441
    .line 442
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->h(JLjava/lang/Object;)J

    .line 443
    .line 444
    .line 445
    move-result-wide v4

    .line 446
    invoke-static {v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/A;->b(J)I

    .line 447
    .line 448
    .line 449
    move-result v4

    .line 450
    goto/16 :goto_1

    .line 451
    .line 452
    :pswitch_18
    mul-int/lit8 v3, v3, 0x35

    .line 453
    .line 454
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 455
    .line 456
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 457
    .line 458
    .line 459
    move-result v4

    .line 460
    goto/16 :goto_1

    .line 461
    .line 462
    :pswitch_19
    mul-int/lit8 v3, v3, 0x35

    .line 463
    .line 464
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 465
    .line 466
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 467
    .line 468
    .line 469
    move-result v4

    .line 470
    goto/16 :goto_1

    .line 471
    .line 472
    :pswitch_1a
    mul-int/lit8 v3, v3, 0x35

    .line 473
    .line 474
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 475
    .line 476
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 477
    .line 478
    .line 479
    move-result v4

    .line 480
    goto/16 :goto_1

    .line 481
    .line 482
    :pswitch_1b
    mul-int/lit8 v3, v3, 0x35

    .line 483
    .line 484
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 485
    .line 486
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 487
    .line 488
    .line 489
    move-result-object v4

    .line 490
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 491
    .line 492
    .line 493
    move-result v4

    .line 494
    goto/16 :goto_1

    .line 495
    .line 496
    :pswitch_1c
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 497
    .line 498
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 499
    .line 500
    .line 501
    move-result-object v4

    .line 502
    if-eqz v4, :cond_1

    .line 503
    .line 504
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 505
    .line 506
    .line 507
    move-result v10

    .line 508
    goto :goto_3

    .line 509
    :pswitch_1d
    mul-int/lit8 v3, v3, 0x35

    .line 510
    .line 511
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 512
    .line 513
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 514
    .line 515
    .line 516
    move-result-object v4

    .line 517
    check-cast v4, Ljava/lang/String;

    .line 518
    .line 519
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    .line 520
    .line 521
    .line 522
    move-result v4

    .line 523
    goto/16 :goto_1

    .line 524
    .line 525
    :pswitch_1e
    mul-int/lit8 v3, v3, 0x35

    .line 526
    .line 527
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 528
    .line 529
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->c(JLjava/lang/Object;)Z

    .line 530
    .line 531
    .line 532
    move-result v4

    .line 533
    sget-object v5, Lcom/google/crypto/tink/shaded/protobuf/A;->a:Ljava/nio/charset/Charset;

    .line 534
    .line 535
    if-eqz v4, :cond_0

    .line 536
    .line 537
    goto/16 :goto_2

    .line 538
    .line 539
    :pswitch_1f
    mul-int/lit8 v3, v3, 0x35

    .line 540
    .line 541
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 542
    .line 543
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 544
    .line 545
    .line 546
    move-result v4

    .line 547
    goto/16 :goto_1

    .line 548
    .line 549
    :pswitch_20
    mul-int/lit8 v3, v3, 0x35

    .line 550
    .line 551
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 552
    .line 553
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->h(JLjava/lang/Object;)J

    .line 554
    .line 555
    .line 556
    move-result-wide v4

    .line 557
    invoke-static {v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/A;->b(J)I

    .line 558
    .line 559
    .line 560
    move-result v4

    .line 561
    goto/16 :goto_1

    .line 562
    .line 563
    :pswitch_21
    mul-int/lit8 v3, v3, 0x35

    .line 564
    .line 565
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 566
    .line 567
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 568
    .line 569
    .line 570
    move-result v4

    .line 571
    goto/16 :goto_1

    .line 572
    .line 573
    :pswitch_22
    mul-int/lit8 v3, v3, 0x35

    .line 574
    .line 575
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 576
    .line 577
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->h(JLjava/lang/Object;)J

    .line 578
    .line 579
    .line 580
    move-result-wide v4

    .line 581
    invoke-static {v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/A;->b(J)I

    .line 582
    .line 583
    .line 584
    move-result v4

    .line 585
    goto/16 :goto_1

    .line 586
    .line 587
    :pswitch_23
    mul-int/lit8 v3, v3, 0x35

    .line 588
    .line 589
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 590
    .line 591
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->h(JLjava/lang/Object;)J

    .line 592
    .line 593
    .line 594
    move-result-wide v4

    .line 595
    invoke-static {v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/A;->b(J)I

    .line 596
    .line 597
    .line 598
    move-result v4

    .line 599
    goto/16 :goto_1

    .line 600
    .line 601
    :pswitch_24
    mul-int/lit8 v3, v3, 0x35

    .line 602
    .line 603
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 604
    .line 605
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->f(JLjava/lang/Object;)F

    .line 606
    .line 607
    .line 608
    move-result v4

    .line 609
    invoke-static {v4}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 610
    .line 611
    .line 612
    move-result v4

    .line 613
    goto/16 :goto_1

    .line 614
    .line 615
    :pswitch_25
    mul-int/lit8 v3, v3, 0x35

    .line 616
    .line 617
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 618
    .line 619
    invoke-virtual {v4, v6, v7, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->e(JLjava/lang/Object;)D

    .line 620
    .line 621
    .line 622
    move-result-wide v4

    .line 623
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 624
    .line 625
    .line 626
    move-result-wide v4

    .line 627
    invoke-static {v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/A;->b(J)I

    .line 628
    .line 629
    .line 630
    move-result v4

    .line 631
    goto/16 :goto_1

    .line 632
    .line 633
    :cond_2
    :goto_4
    add-int/lit8 v2, v2, 0x3

    .line 634
    .line 635
    goto/16 :goto_0

    .line 636
    .line 637
    :cond_3
    mul-int/lit8 v3, v3, 0x35

    .line 638
    .line 639
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->m:Lcom/google/crypto/tink/shaded/protobuf/g0;

    .line 640
    .line 641
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 642
    .line 643
    .line 644
    iget-object p1, p1, Lcom/google/crypto/tink/shaded/protobuf/w;->unknownFields:Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 645
    .line 646
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/f0;->hashCode()I

    .line 647
    .line 648
    .line 649
    move-result p1

    .line 650
    add-int/2addr p1, v3

    .line 651
    return p1

    .line 652
    nop

    .line 653
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final j(Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/j;Lcom/google/crypto/tink/shaded/protobuf/o;)V
    .locals 1

    .line 1
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->l(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->m:Lcom/google/crypto/tink/shaded/protobuf/g0;

    .line 8
    .line 9
    invoke-virtual {p0, v0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/T;->w(Lcom/google/crypto/tink/shaded/protobuf/g0;Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/j;Lcom/google/crypto/tink/shaded/protobuf/o;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final k(Lcom/google/crypto/tink/shaded/protobuf/w;Ljava/lang/Object;I)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p3, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0, p3, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    if-ne p1, p2, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    return p1
.end method

.method public final m(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 2

    .line 1
    iget-object p3, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 2
    .line 3
    aget p3, p3, p2

    .line 4
    .line 5
    invoke-virtual {p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->X(I)I

    .line 6
    .line 7
    .line 8
    move-result p3

    .line 9
    const v0, 0xfffff

    .line 10
    .line 11
    .line 12
    and-int/2addr p3, v0

    .line 13
    int-to-long v0, p3

    .line 14
    sget-object p3, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 15
    .line 16
    invoke-virtual {p3, v0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    invoke-virtual {p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->n(I)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final n(I)V
    .locals 1

    .line 1
    div-int/lit8 p1, p1, 0x3

    .line 2
    .line 3
    mul-int/lit8 p1, p1, 0x2

    .line 4
    .line 5
    add-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->b:[Ljava/lang/Object;

    .line 8
    .line 9
    aget-object p1, v0, p1

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/ClassCastException;

    .line 15
    .line 16
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 17
    .line 18
    .line 19
    throw p1
.end method

.method public final o(I)Ljava/lang/Object;
    .locals 1

    .line 1
    div-int/lit8 p1, p1, 0x3

    .line 2
    .line 3
    mul-int/lit8 p1, p1, 0x2

    .line 4
    .line 5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->b:[Ljava/lang/Object;

    .line 6
    .line 7
    aget-object p1, v0, p1

    .line 8
    .line 9
    return-object p1
.end method

.method public final p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;
    .locals 3

    .line 1
    div-int/lit8 p1, p1, 0x3

    .line 2
    .line 3
    mul-int/lit8 p1, p1, 0x2

    .line 4
    .line 5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->b:[Ljava/lang/Object;

    .line 6
    .line 7
    aget-object v1, v0, p1

    .line 8
    .line 9
    check-cast v1, Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    return-object v1

    .line 14
    :cond_0
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/Z;->c:Lcom/google/crypto/tink/shaded/protobuf/Z;

    .line 15
    .line 16
    add-int/lit8 v2, p1, 0x1

    .line 17
    .line 18
    aget-object v2, v0, v2

    .line 19
    .line 20
    check-cast v2, Ljava/lang/Class;

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/Z;->a(Ljava/lang/Class;)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    aput-object v1, v0, p1

    .line 27
    .line 28
    return-object v1
.end method

.method public final q(Lcom/google/crypto/tink/shaded/protobuf/w;)I
    .locals 13

    .line 1
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/T;->p:Lsun/misc/Unsafe;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const v2, 0xfffff

    .line 5
    .line 6
    .line 7
    move v3, v1

    .line 8
    move v4, v3

    .line 9
    move v6, v4

    .line 10
    move v5, v2

    .line 11
    :goto_0
    iget-object v7, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 12
    .line 13
    array-length v8, v7

    .line 14
    if-ge v3, v8, :cond_5

    .line 15
    .line 16
    invoke-virtual {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->X(I)I

    .line 17
    .line 18
    .line 19
    move-result v8

    .line 20
    aget v9, v7, v3

    .line 21
    .line 22
    invoke-static {v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->W(I)I

    .line 23
    .line 24
    .line 25
    move-result v10

    .line 26
    const/16 v11, 0x11

    .line 27
    .line 28
    if-gt v10, v11, :cond_0

    .line 29
    .line 30
    add-int/lit8 v11, v3, 0x2

    .line 31
    .line 32
    aget v7, v7, v11

    .line 33
    .line 34
    and-int v11, v7, v2

    .line 35
    .line 36
    ushr-int/lit8 v7, v7, 0x14

    .line 37
    .line 38
    const/4 v12, 0x1

    .line 39
    shl-int v7, v12, v7

    .line 40
    .line 41
    if-eq v11, v5, :cond_1

    .line 42
    .line 43
    int-to-long v5, v11

    .line 44
    invoke-virtual {v0, p1, v5, v6}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    move v5, v11

    .line 49
    goto :goto_1

    .line 50
    :cond_0
    move v7, v1

    .line 51
    :cond_1
    :goto_1
    and-int/2addr v8, v2

    .line 52
    int-to-long v11, v8

    .line 53
    packed-switch v10, :pswitch_data_0

    .line 54
    .line 55
    .line 56
    goto/16 :goto_4

    .line 57
    .line 58
    :pswitch_0
    invoke-virtual {p0, p1, v9, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 59
    .line 60
    .line 61
    move-result v7

    .line 62
    if-eqz v7, :cond_4

    .line 63
    .line 64
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v7

    .line 68
    check-cast v7, Lcom/google/crypto/tink/shaded/protobuf/a;

    .line 69
    .line 70
    invoke-virtual {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 71
    .line 72
    .line 73
    move-result-object v8

    .line 74
    invoke-static {v9, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/l;->V(ILcom/google/crypto/tink/shaded/protobuf/a;Lcom/google/crypto/tink/shaded/protobuf/c0;)I

    .line 75
    .line 76
    .line 77
    move-result v7

    .line 78
    :goto_2
    add-int/2addr v4, v7

    .line 79
    goto/16 :goto_4

    .line 80
    .line 81
    :pswitch_1
    invoke-virtual {p0, p1, v9, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 82
    .line 83
    .line 84
    move-result v7

    .line 85
    if-eqz v7, :cond_4

    .line 86
    .line 87
    invoke-static {v11, v12, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->G(JLjava/lang/Object;)J

    .line 88
    .line 89
    .line 90
    move-result-wide v7

    .line 91
    invoke-static {v7, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->c0(JI)I

    .line 92
    .line 93
    .line 94
    move-result v7

    .line 95
    goto :goto_2

    .line 96
    :pswitch_2
    invoke-virtual {p0, p1, v9, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 97
    .line 98
    .line 99
    move-result v7

    .line 100
    if-eqz v7, :cond_4

    .line 101
    .line 102
    invoke-static {v11, v12, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->F(JLjava/lang/Object;)I

    .line 103
    .line 104
    .line 105
    move-result v7

    .line 106
    invoke-static {v9, v7}, Lcom/google/crypto/tink/shaded/protobuf/l;->b0(II)I

    .line 107
    .line 108
    .line 109
    move-result v7

    .line 110
    goto :goto_2

    .line 111
    :pswitch_3
    invoke-virtual {p0, p1, v9, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 112
    .line 113
    .line 114
    move-result v7

    .line 115
    if-eqz v7, :cond_4

    .line 116
    .line 117
    invoke-static {v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->a0(I)I

    .line 118
    .line 119
    .line 120
    move-result v7

    .line 121
    goto :goto_2

    .line 122
    :pswitch_4
    invoke-virtual {p0, p1, v9, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 123
    .line 124
    .line 125
    move-result v7

    .line 126
    if-eqz v7, :cond_4

    .line 127
    .line 128
    invoke-static {v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->Z(I)I

    .line 129
    .line 130
    .line 131
    move-result v7

    .line 132
    goto :goto_2

    .line 133
    :pswitch_5
    invoke-virtual {p0, p1, v9, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 134
    .line 135
    .line 136
    move-result v7

    .line 137
    if-eqz v7, :cond_4

    .line 138
    .line 139
    invoke-static {v11, v12, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->F(JLjava/lang/Object;)I

    .line 140
    .line 141
    .line 142
    move-result v7

    .line 143
    invoke-static {v9, v7}, Lcom/google/crypto/tink/shaded/protobuf/l;->R(II)I

    .line 144
    .line 145
    .line 146
    move-result v7

    .line 147
    goto :goto_2

    .line 148
    :pswitch_6
    invoke-virtual {p0, p1, v9, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 149
    .line 150
    .line 151
    move-result v7

    .line 152
    if-eqz v7, :cond_4

    .line 153
    .line 154
    invoke-static {v11, v12, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->F(JLjava/lang/Object;)I

    .line 155
    .line 156
    .line 157
    move-result v7

    .line 158
    invoke-static {v9, v7}, Lcom/google/crypto/tink/shaded/protobuf/l;->g0(II)I

    .line 159
    .line 160
    .line 161
    move-result v7

    .line 162
    goto :goto_2

    .line 163
    :pswitch_7
    invoke-virtual {p0, p1, v9, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 164
    .line 165
    .line 166
    move-result v7

    .line 167
    if-eqz v7, :cond_4

    .line 168
    .line 169
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v7

    .line 173
    check-cast v7, Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 174
    .line 175
    invoke-static {v9, v7}, Lcom/google/crypto/tink/shaded/protobuf/l;->O(ILcom/google/crypto/tink/shaded/protobuf/i;)I

    .line 176
    .line 177
    .line 178
    move-result v7

    .line 179
    goto :goto_2

    .line 180
    :pswitch_8
    invoke-virtual {p0, p1, v9, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 181
    .line 182
    .line 183
    move-result v7

    .line 184
    if-eqz v7, :cond_4

    .line 185
    .line 186
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v7

    .line 190
    invoke-virtual {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 191
    .line 192
    .line 193
    move-result-object v8

    .line 194
    invoke-static {v9, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/d0;->o(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/c0;)I

    .line 195
    .line 196
    .line 197
    move-result v7

    .line 198
    goto :goto_2

    .line 199
    :pswitch_9
    invoke-virtual {p0, p1, v9, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 200
    .line 201
    .line 202
    move-result v7

    .line 203
    if-eqz v7, :cond_4

    .line 204
    .line 205
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v7

    .line 209
    instance-of v8, v7, Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 210
    .line 211
    if-eqz v8, :cond_2

    .line 212
    .line 213
    check-cast v7, Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 214
    .line 215
    invoke-static {v9, v7}, Lcom/google/crypto/tink/shaded/protobuf/l;->O(ILcom/google/crypto/tink/shaded/protobuf/i;)I

    .line 216
    .line 217
    .line 218
    move-result v7

    .line 219
    :goto_3
    add-int/2addr v7, v4

    .line 220
    move v4, v7

    .line 221
    goto/16 :goto_4

    .line 222
    .line 223
    :cond_2
    check-cast v7, Ljava/lang/String;

    .line 224
    .line 225
    invoke-static {v7, v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->d0(Ljava/lang/String;I)I

    .line 226
    .line 227
    .line 228
    move-result v7

    .line 229
    goto :goto_3

    .line 230
    :pswitch_a
    invoke-virtual {p0, p1, v9, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 231
    .line 232
    .line 233
    move-result v7

    .line 234
    if-eqz v7, :cond_4

    .line 235
    .line 236
    invoke-static {v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->N(I)I

    .line 237
    .line 238
    .line 239
    move-result v7

    .line 240
    goto/16 :goto_2

    .line 241
    .line 242
    :pswitch_b
    invoke-virtual {p0, p1, v9, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 243
    .line 244
    .line 245
    move-result v7

    .line 246
    if-eqz v7, :cond_4

    .line 247
    .line 248
    invoke-static {v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->S(I)I

    .line 249
    .line 250
    .line 251
    move-result v7

    .line 252
    goto/16 :goto_2

    .line 253
    .line 254
    :pswitch_c
    invoke-virtual {p0, p1, v9, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 255
    .line 256
    .line 257
    move-result v7

    .line 258
    if-eqz v7, :cond_4

    .line 259
    .line 260
    invoke-static {v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->T(I)I

    .line 261
    .line 262
    .line 263
    move-result v7

    .line 264
    goto/16 :goto_2

    .line 265
    .line 266
    :pswitch_d
    invoke-virtual {p0, p1, v9, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 267
    .line 268
    .line 269
    move-result v7

    .line 270
    if-eqz v7, :cond_4

    .line 271
    .line 272
    invoke-static {v11, v12, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->F(JLjava/lang/Object;)I

    .line 273
    .line 274
    .line 275
    move-result v7

    .line 276
    invoke-static {v9, v7}, Lcom/google/crypto/tink/shaded/protobuf/l;->W(II)I

    .line 277
    .line 278
    .line 279
    move-result v7

    .line 280
    goto/16 :goto_2

    .line 281
    .line 282
    :pswitch_e
    invoke-virtual {p0, p1, v9, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 283
    .line 284
    .line 285
    move-result v7

    .line 286
    if-eqz v7, :cond_4

    .line 287
    .line 288
    invoke-static {v11, v12, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->G(JLjava/lang/Object;)J

    .line 289
    .line 290
    .line 291
    move-result-wide v7

    .line 292
    invoke-static {v7, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->i0(JI)I

    .line 293
    .line 294
    .line 295
    move-result v7

    .line 296
    goto/16 :goto_2

    .line 297
    .line 298
    :pswitch_f
    invoke-virtual {p0, p1, v9, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 299
    .line 300
    .line 301
    move-result v7

    .line 302
    if-eqz v7, :cond_4

    .line 303
    .line 304
    invoke-static {v11, v12, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->G(JLjava/lang/Object;)J

    .line 305
    .line 306
    .line 307
    move-result-wide v7

    .line 308
    invoke-static {v7, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->Y(JI)I

    .line 309
    .line 310
    .line 311
    move-result v7

    .line 312
    goto/16 :goto_2

    .line 313
    .line 314
    :pswitch_10
    invoke-virtual {p0, p1, v9, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 315
    .line 316
    .line 317
    move-result v7

    .line 318
    if-eqz v7, :cond_4

    .line 319
    .line 320
    invoke-static {v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->U(I)I

    .line 321
    .line 322
    .line 323
    move-result v7

    .line 324
    goto/16 :goto_2

    .line 325
    .line 326
    :pswitch_11
    invoke-virtual {p0, p1, v9, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 327
    .line 328
    .line 329
    move-result v7

    .line 330
    if-eqz v7, :cond_4

    .line 331
    .line 332
    invoke-static {v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->Q(I)I

    .line 333
    .line 334
    .line 335
    move-result v7

    .line 336
    goto/16 :goto_2

    .line 337
    .line 338
    :pswitch_12
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    move-result-object v7

    .line 342
    invoke-virtual {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Ljava/lang/Object;

    .line 343
    .line 344
    .line 345
    move-result-object v8

    .line 346
    iget-object v9, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->n:Lcom/google/crypto/tink/shaded/protobuf/N;

    .line 347
    .line 348
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 349
    .line 350
    .line 351
    invoke-static {v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/N;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 352
    .line 353
    .line 354
    goto/16 :goto_4

    .line 355
    .line 356
    :pswitch_13
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 357
    .line 358
    .line 359
    move-result-object v7

    .line 360
    check-cast v7, Ljava/util/List;

    .line 361
    .line 362
    invoke-virtual {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 363
    .line 364
    .line 365
    move-result-object v8

    .line 366
    invoke-static {v9, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/d0;->j(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/c0;)I

    .line 367
    .line 368
    .line 369
    move-result v7

    .line 370
    goto/16 :goto_2

    .line 371
    .line 372
    :pswitch_14
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 373
    .line 374
    .line 375
    move-result-object v7

    .line 376
    check-cast v7, Ljava/util/List;

    .line 377
    .line 378
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->t(Ljava/util/List;)I

    .line 379
    .line 380
    .line 381
    move-result v7

    .line 382
    if-lez v7, :cond_4

    .line 383
    .line 384
    invoke-static {v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->f0(I)I

    .line 385
    .line 386
    .line 387
    move-result v8

    .line 388
    invoke-static {v7, v8, v7, v4}, LA2/h;->h(IIII)I

    .line 389
    .line 390
    .line 391
    move-result v4

    .line 392
    goto/16 :goto_4

    .line 393
    .line 394
    :pswitch_15
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 395
    .line 396
    .line 397
    move-result-object v7

    .line 398
    check-cast v7, Ljava/util/List;

    .line 399
    .line 400
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->r(Ljava/util/List;)I

    .line 401
    .line 402
    .line 403
    move-result v7

    .line 404
    if-lez v7, :cond_4

    .line 405
    .line 406
    invoke-static {v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->f0(I)I

    .line 407
    .line 408
    .line 409
    move-result v8

    .line 410
    invoke-static {v7, v8, v7, v4}, LA2/h;->h(IIII)I

    .line 411
    .line 412
    .line 413
    move-result v4

    .line 414
    goto/16 :goto_4

    .line 415
    .line 416
    :pswitch_16
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 417
    .line 418
    .line 419
    move-result-object v7

    .line 420
    check-cast v7, Ljava/util/List;

    .line 421
    .line 422
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->i(Ljava/util/List;)I

    .line 423
    .line 424
    .line 425
    move-result v7

    .line 426
    if-lez v7, :cond_4

    .line 427
    .line 428
    invoke-static {v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->f0(I)I

    .line 429
    .line 430
    .line 431
    move-result v8

    .line 432
    invoke-static {v7, v8, v7, v4}, LA2/h;->h(IIII)I

    .line 433
    .line 434
    .line 435
    move-result v4

    .line 436
    goto/16 :goto_4

    .line 437
    .line 438
    :pswitch_17
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 439
    .line 440
    .line 441
    move-result-object v7

    .line 442
    check-cast v7, Ljava/util/List;

    .line 443
    .line 444
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->g(Ljava/util/List;)I

    .line 445
    .line 446
    .line 447
    move-result v7

    .line 448
    if-lez v7, :cond_4

    .line 449
    .line 450
    invoke-static {v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->f0(I)I

    .line 451
    .line 452
    .line 453
    move-result v8

    .line 454
    invoke-static {v7, v8, v7, v4}, LA2/h;->h(IIII)I

    .line 455
    .line 456
    .line 457
    move-result v4

    .line 458
    goto/16 :goto_4

    .line 459
    .line 460
    :pswitch_18
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 461
    .line 462
    .line 463
    move-result-object v7

    .line 464
    check-cast v7, Ljava/util/List;

    .line 465
    .line 466
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->e(Ljava/util/List;)I

    .line 467
    .line 468
    .line 469
    move-result v7

    .line 470
    if-lez v7, :cond_4

    .line 471
    .line 472
    invoke-static {v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->f0(I)I

    .line 473
    .line 474
    .line 475
    move-result v8

    .line 476
    invoke-static {v7, v8, v7, v4}, LA2/h;->h(IIII)I

    .line 477
    .line 478
    .line 479
    move-result v4

    .line 480
    goto/16 :goto_4

    .line 481
    .line 482
    :pswitch_19
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 483
    .line 484
    .line 485
    move-result-object v7

    .line 486
    check-cast v7, Ljava/util/List;

    .line 487
    .line 488
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->w(Ljava/util/List;)I

    .line 489
    .line 490
    .line 491
    move-result v7

    .line 492
    if-lez v7, :cond_4

    .line 493
    .line 494
    invoke-static {v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->f0(I)I

    .line 495
    .line 496
    .line 497
    move-result v8

    .line 498
    invoke-static {v7, v8, v7, v4}, LA2/h;->h(IIII)I

    .line 499
    .line 500
    .line 501
    move-result v4

    .line 502
    goto/16 :goto_4

    .line 503
    .line 504
    :pswitch_1a
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 505
    .line 506
    .line 507
    move-result-object v7

    .line 508
    check-cast v7, Ljava/util/List;

    .line 509
    .line 510
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->b(Ljava/util/List;)I

    .line 511
    .line 512
    .line 513
    move-result v7

    .line 514
    if-lez v7, :cond_4

    .line 515
    .line 516
    invoke-static {v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->f0(I)I

    .line 517
    .line 518
    .line 519
    move-result v8

    .line 520
    invoke-static {v7, v8, v7, v4}, LA2/h;->h(IIII)I

    .line 521
    .line 522
    .line 523
    move-result v4

    .line 524
    goto/16 :goto_4

    .line 525
    .line 526
    :pswitch_1b
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 527
    .line 528
    .line 529
    move-result-object v7

    .line 530
    check-cast v7, Ljava/util/List;

    .line 531
    .line 532
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->g(Ljava/util/List;)I

    .line 533
    .line 534
    .line 535
    move-result v7

    .line 536
    if-lez v7, :cond_4

    .line 537
    .line 538
    invoke-static {v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->f0(I)I

    .line 539
    .line 540
    .line 541
    move-result v8

    .line 542
    invoke-static {v7, v8, v7, v4}, LA2/h;->h(IIII)I

    .line 543
    .line 544
    .line 545
    move-result v4

    .line 546
    goto/16 :goto_4

    .line 547
    .line 548
    :pswitch_1c
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 549
    .line 550
    .line 551
    move-result-object v7

    .line 552
    check-cast v7, Ljava/util/List;

    .line 553
    .line 554
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->i(Ljava/util/List;)I

    .line 555
    .line 556
    .line 557
    move-result v7

    .line 558
    if-lez v7, :cond_4

    .line 559
    .line 560
    invoke-static {v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->f0(I)I

    .line 561
    .line 562
    .line 563
    move-result v8

    .line 564
    invoke-static {v7, v8, v7, v4}, LA2/h;->h(IIII)I

    .line 565
    .line 566
    .line 567
    move-result v4

    .line 568
    goto/16 :goto_4

    .line 569
    .line 570
    :pswitch_1d
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 571
    .line 572
    .line 573
    move-result-object v7

    .line 574
    check-cast v7, Ljava/util/List;

    .line 575
    .line 576
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->l(Ljava/util/List;)I

    .line 577
    .line 578
    .line 579
    move-result v7

    .line 580
    if-lez v7, :cond_4

    .line 581
    .line 582
    invoke-static {v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->f0(I)I

    .line 583
    .line 584
    .line 585
    move-result v8

    .line 586
    invoke-static {v7, v8, v7, v4}, LA2/h;->h(IIII)I

    .line 587
    .line 588
    .line 589
    move-result v4

    .line 590
    goto/16 :goto_4

    .line 591
    .line 592
    :pswitch_1e
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 593
    .line 594
    .line 595
    move-result-object v7

    .line 596
    check-cast v7, Ljava/util/List;

    .line 597
    .line 598
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->y(Ljava/util/List;)I

    .line 599
    .line 600
    .line 601
    move-result v7

    .line 602
    if-lez v7, :cond_4

    .line 603
    .line 604
    invoke-static {v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->f0(I)I

    .line 605
    .line 606
    .line 607
    move-result v8

    .line 608
    invoke-static {v7, v8, v7, v4}, LA2/h;->h(IIII)I

    .line 609
    .line 610
    .line 611
    move-result v4

    .line 612
    goto/16 :goto_4

    .line 613
    .line 614
    :pswitch_1f
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 615
    .line 616
    .line 617
    move-result-object v7

    .line 618
    check-cast v7, Ljava/util/List;

    .line 619
    .line 620
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->n(Ljava/util/List;)I

    .line 621
    .line 622
    .line 623
    move-result v7

    .line 624
    if-lez v7, :cond_4

    .line 625
    .line 626
    invoke-static {v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->f0(I)I

    .line 627
    .line 628
    .line 629
    move-result v8

    .line 630
    invoke-static {v7, v8, v7, v4}, LA2/h;->h(IIII)I

    .line 631
    .line 632
    .line 633
    move-result v4

    .line 634
    goto/16 :goto_4

    .line 635
    .line 636
    :pswitch_20
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 637
    .line 638
    .line 639
    move-result-object v7

    .line 640
    check-cast v7, Ljava/util/List;

    .line 641
    .line 642
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->g(Ljava/util/List;)I

    .line 643
    .line 644
    .line 645
    move-result v7

    .line 646
    if-lez v7, :cond_4

    .line 647
    .line 648
    invoke-static {v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->f0(I)I

    .line 649
    .line 650
    .line 651
    move-result v8

    .line 652
    invoke-static {v7, v8, v7, v4}, LA2/h;->h(IIII)I

    .line 653
    .line 654
    .line 655
    move-result v4

    .line 656
    goto/16 :goto_4

    .line 657
    .line 658
    :pswitch_21
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 659
    .line 660
    .line 661
    move-result-object v7

    .line 662
    check-cast v7, Ljava/util/List;

    .line 663
    .line 664
    invoke-static {v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->i(Ljava/util/List;)I

    .line 665
    .line 666
    .line 667
    move-result v7

    .line 668
    if-lez v7, :cond_4

    .line 669
    .line 670
    invoke-static {v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->f0(I)I

    .line 671
    .line 672
    .line 673
    move-result v8

    .line 674
    invoke-static {v7, v8, v7, v4}, LA2/h;->h(IIII)I

    .line 675
    .line 676
    .line 677
    move-result v4

    .line 678
    goto/16 :goto_4

    .line 679
    .line 680
    :pswitch_22
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 681
    .line 682
    .line 683
    move-result-object v7

    .line 684
    check-cast v7, Ljava/util/List;

    .line 685
    .line 686
    invoke-static {v9, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->s(ILjava/util/List;)I

    .line 687
    .line 688
    .line 689
    move-result v7

    .line 690
    goto/16 :goto_2

    .line 691
    .line 692
    :pswitch_23
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 693
    .line 694
    .line 695
    move-result-object v7

    .line 696
    check-cast v7, Ljava/util/List;

    .line 697
    .line 698
    invoke-static {v9, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->q(ILjava/util/List;)I

    .line 699
    .line 700
    .line 701
    move-result v7

    .line 702
    goto/16 :goto_2

    .line 703
    .line 704
    :pswitch_24
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 705
    .line 706
    .line 707
    move-result-object v7

    .line 708
    check-cast v7, Ljava/util/List;

    .line 709
    .line 710
    invoke-static {v9, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->h(ILjava/util/List;)I

    .line 711
    .line 712
    .line 713
    move-result v7

    .line 714
    goto/16 :goto_2

    .line 715
    .line 716
    :pswitch_25
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 717
    .line 718
    .line 719
    move-result-object v7

    .line 720
    check-cast v7, Ljava/util/List;

    .line 721
    .line 722
    invoke-static {v9, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->f(ILjava/util/List;)I

    .line 723
    .line 724
    .line 725
    move-result v7

    .line 726
    goto/16 :goto_2

    .line 727
    .line 728
    :pswitch_26
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 729
    .line 730
    .line 731
    move-result-object v7

    .line 732
    check-cast v7, Ljava/util/List;

    .line 733
    .line 734
    invoke-static {v9, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->d(ILjava/util/List;)I

    .line 735
    .line 736
    .line 737
    move-result v7

    .line 738
    goto/16 :goto_2

    .line 739
    .line 740
    :pswitch_27
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 741
    .line 742
    .line 743
    move-result-object v7

    .line 744
    check-cast v7, Ljava/util/List;

    .line 745
    .line 746
    invoke-static {v9, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->v(ILjava/util/List;)I

    .line 747
    .line 748
    .line 749
    move-result v7

    .line 750
    goto/16 :goto_2

    .line 751
    .line 752
    :pswitch_28
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 753
    .line 754
    .line 755
    move-result-object v7

    .line 756
    check-cast v7, Ljava/util/List;

    .line 757
    .line 758
    invoke-static {v9, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->c(ILjava/util/List;)I

    .line 759
    .line 760
    .line 761
    move-result v7

    .line 762
    goto/16 :goto_2

    .line 763
    .line 764
    :pswitch_29
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 765
    .line 766
    .line 767
    move-result-object v7

    .line 768
    check-cast v7, Ljava/util/List;

    .line 769
    .line 770
    invoke-virtual {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 771
    .line 772
    .line 773
    move-result-object v8

    .line 774
    invoke-static {v9, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/d0;->p(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/c0;)I

    .line 775
    .line 776
    .line 777
    move-result v7

    .line 778
    goto/16 :goto_2

    .line 779
    .line 780
    :pswitch_2a
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 781
    .line 782
    .line 783
    move-result-object v7

    .line 784
    check-cast v7, Ljava/util/List;

    .line 785
    .line 786
    invoke-static {v9, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->u(ILjava/util/List;)I

    .line 787
    .line 788
    .line 789
    move-result v7

    .line 790
    goto/16 :goto_2

    .line 791
    .line 792
    :pswitch_2b
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 793
    .line 794
    .line 795
    move-result-object v7

    .line 796
    check-cast v7, Ljava/util/List;

    .line 797
    .line 798
    invoke-static {v9, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->a(ILjava/util/List;)I

    .line 799
    .line 800
    .line 801
    move-result v7

    .line 802
    goto/16 :goto_2

    .line 803
    .line 804
    :pswitch_2c
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 805
    .line 806
    .line 807
    move-result-object v7

    .line 808
    check-cast v7, Ljava/util/List;

    .line 809
    .line 810
    invoke-static {v9, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->f(ILjava/util/List;)I

    .line 811
    .line 812
    .line 813
    move-result v7

    .line 814
    goto/16 :goto_2

    .line 815
    .line 816
    :pswitch_2d
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 817
    .line 818
    .line 819
    move-result-object v7

    .line 820
    check-cast v7, Ljava/util/List;

    .line 821
    .line 822
    invoke-static {v9, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->h(ILjava/util/List;)I

    .line 823
    .line 824
    .line 825
    move-result v7

    .line 826
    goto/16 :goto_2

    .line 827
    .line 828
    :pswitch_2e
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 829
    .line 830
    .line 831
    move-result-object v7

    .line 832
    check-cast v7, Ljava/util/List;

    .line 833
    .line 834
    invoke-static {v9, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->k(ILjava/util/List;)I

    .line 835
    .line 836
    .line 837
    move-result v7

    .line 838
    goto/16 :goto_2

    .line 839
    .line 840
    :pswitch_2f
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 841
    .line 842
    .line 843
    move-result-object v7

    .line 844
    check-cast v7, Ljava/util/List;

    .line 845
    .line 846
    invoke-static {v9, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->x(ILjava/util/List;)I

    .line 847
    .line 848
    .line 849
    move-result v7

    .line 850
    goto/16 :goto_2

    .line 851
    .line 852
    :pswitch_30
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 853
    .line 854
    .line 855
    move-result-object v7

    .line 856
    check-cast v7, Ljava/util/List;

    .line 857
    .line 858
    invoke-static {v9, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->m(ILjava/util/List;)I

    .line 859
    .line 860
    .line 861
    move-result v7

    .line 862
    goto/16 :goto_2

    .line 863
    .line 864
    :pswitch_31
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 865
    .line 866
    .line 867
    move-result-object v7

    .line 868
    check-cast v7, Ljava/util/List;

    .line 869
    .line 870
    invoke-static {v9, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->f(ILjava/util/List;)I

    .line 871
    .line 872
    .line 873
    move-result v7

    .line 874
    goto/16 :goto_2

    .line 875
    .line 876
    :pswitch_32
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 877
    .line 878
    .line 879
    move-result-object v7

    .line 880
    check-cast v7, Ljava/util/List;

    .line 881
    .line 882
    invoke-static {v9, v7}, Lcom/google/crypto/tink/shaded/protobuf/d0;->h(ILjava/util/List;)I

    .line 883
    .line 884
    .line 885
    move-result v7

    .line 886
    goto/16 :goto_2

    .line 887
    .line 888
    :pswitch_33
    and-int/2addr v7, v6

    .line 889
    if-eqz v7, :cond_4

    .line 890
    .line 891
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 892
    .line 893
    .line 894
    move-result-object v7

    .line 895
    check-cast v7, Lcom/google/crypto/tink/shaded/protobuf/a;

    .line 896
    .line 897
    invoke-virtual {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 898
    .line 899
    .line 900
    move-result-object v8

    .line 901
    invoke-static {v9, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/l;->V(ILcom/google/crypto/tink/shaded/protobuf/a;Lcom/google/crypto/tink/shaded/protobuf/c0;)I

    .line 902
    .line 903
    .line 904
    move-result v7

    .line 905
    goto/16 :goto_2

    .line 906
    .line 907
    :pswitch_34
    and-int/2addr v7, v6

    .line 908
    if-eqz v7, :cond_4

    .line 909
    .line 910
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 911
    .line 912
    .line 913
    move-result-wide v7

    .line 914
    invoke-static {v7, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->c0(JI)I

    .line 915
    .line 916
    .line 917
    move-result v7

    .line 918
    goto/16 :goto_2

    .line 919
    .line 920
    :pswitch_35
    and-int/2addr v7, v6

    .line 921
    if-eqz v7, :cond_4

    .line 922
    .line 923
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 924
    .line 925
    .line 926
    move-result v7

    .line 927
    invoke-static {v9, v7}, Lcom/google/crypto/tink/shaded/protobuf/l;->b0(II)I

    .line 928
    .line 929
    .line 930
    move-result v7

    .line 931
    goto/16 :goto_2

    .line 932
    .line 933
    :pswitch_36
    and-int/2addr v7, v6

    .line 934
    if-eqz v7, :cond_4

    .line 935
    .line 936
    invoke-static {v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->a0(I)I

    .line 937
    .line 938
    .line 939
    move-result v7

    .line 940
    goto/16 :goto_2

    .line 941
    .line 942
    :pswitch_37
    and-int/2addr v7, v6

    .line 943
    if-eqz v7, :cond_4

    .line 944
    .line 945
    invoke-static {v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->Z(I)I

    .line 946
    .line 947
    .line 948
    move-result v7

    .line 949
    goto/16 :goto_2

    .line 950
    .line 951
    :pswitch_38
    and-int/2addr v7, v6

    .line 952
    if-eqz v7, :cond_4

    .line 953
    .line 954
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 955
    .line 956
    .line 957
    move-result v7

    .line 958
    invoke-static {v9, v7}, Lcom/google/crypto/tink/shaded/protobuf/l;->R(II)I

    .line 959
    .line 960
    .line 961
    move-result v7

    .line 962
    goto/16 :goto_2

    .line 963
    .line 964
    :pswitch_39
    and-int/2addr v7, v6

    .line 965
    if-eqz v7, :cond_4

    .line 966
    .line 967
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 968
    .line 969
    .line 970
    move-result v7

    .line 971
    invoke-static {v9, v7}, Lcom/google/crypto/tink/shaded/protobuf/l;->g0(II)I

    .line 972
    .line 973
    .line 974
    move-result v7

    .line 975
    goto/16 :goto_2

    .line 976
    .line 977
    :pswitch_3a
    and-int/2addr v7, v6

    .line 978
    if-eqz v7, :cond_4

    .line 979
    .line 980
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 981
    .line 982
    .line 983
    move-result-object v7

    .line 984
    check-cast v7, Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 985
    .line 986
    invoke-static {v9, v7}, Lcom/google/crypto/tink/shaded/protobuf/l;->O(ILcom/google/crypto/tink/shaded/protobuf/i;)I

    .line 987
    .line 988
    .line 989
    move-result v7

    .line 990
    goto/16 :goto_2

    .line 991
    .line 992
    :pswitch_3b
    and-int/2addr v7, v6

    .line 993
    if-eqz v7, :cond_4

    .line 994
    .line 995
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 996
    .line 997
    .line 998
    move-result-object v7

    .line 999
    invoke-virtual {p0, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 1000
    .line 1001
    .line 1002
    move-result-object v8

    .line 1003
    invoke-static {v9, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/d0;->o(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/c0;)I

    .line 1004
    .line 1005
    .line 1006
    move-result v7

    .line 1007
    goto/16 :goto_2

    .line 1008
    .line 1009
    :pswitch_3c
    and-int/2addr v7, v6

    .line 1010
    if-eqz v7, :cond_4

    .line 1011
    .line 1012
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 1013
    .line 1014
    .line 1015
    move-result-object v7

    .line 1016
    instance-of v8, v7, Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 1017
    .line 1018
    if-eqz v8, :cond_3

    .line 1019
    .line 1020
    check-cast v7, Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 1021
    .line 1022
    invoke-static {v9, v7}, Lcom/google/crypto/tink/shaded/protobuf/l;->O(ILcom/google/crypto/tink/shaded/protobuf/i;)I

    .line 1023
    .line 1024
    .line 1025
    move-result v7

    .line 1026
    goto/16 :goto_3

    .line 1027
    .line 1028
    :cond_3
    check-cast v7, Ljava/lang/String;

    .line 1029
    .line 1030
    invoke-static {v7, v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->d0(Ljava/lang/String;I)I

    .line 1031
    .line 1032
    .line 1033
    move-result v7

    .line 1034
    goto/16 :goto_3

    .line 1035
    .line 1036
    :pswitch_3d
    and-int/2addr v7, v6

    .line 1037
    if-eqz v7, :cond_4

    .line 1038
    .line 1039
    invoke-static {v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->N(I)I

    .line 1040
    .line 1041
    .line 1042
    move-result v7

    .line 1043
    goto/16 :goto_2

    .line 1044
    .line 1045
    :pswitch_3e
    and-int/2addr v7, v6

    .line 1046
    if-eqz v7, :cond_4

    .line 1047
    .line 1048
    invoke-static {v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->S(I)I

    .line 1049
    .line 1050
    .line 1051
    move-result v7

    .line 1052
    goto/16 :goto_2

    .line 1053
    .line 1054
    :pswitch_3f
    and-int/2addr v7, v6

    .line 1055
    if-eqz v7, :cond_4

    .line 1056
    .line 1057
    invoke-static {v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->T(I)I

    .line 1058
    .line 1059
    .line 1060
    move-result v7

    .line 1061
    goto/16 :goto_2

    .line 1062
    .line 1063
    :pswitch_40
    and-int/2addr v7, v6

    .line 1064
    if-eqz v7, :cond_4

    .line 1065
    .line 1066
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getInt(Ljava/lang/Object;J)I

    .line 1067
    .line 1068
    .line 1069
    move-result v7

    .line 1070
    invoke-static {v9, v7}, Lcom/google/crypto/tink/shaded/protobuf/l;->W(II)I

    .line 1071
    .line 1072
    .line 1073
    move-result v7

    .line 1074
    goto/16 :goto_2

    .line 1075
    .line 1076
    :pswitch_41
    and-int/2addr v7, v6

    .line 1077
    if-eqz v7, :cond_4

    .line 1078
    .line 1079
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1080
    .line 1081
    .line 1082
    move-result-wide v7

    .line 1083
    invoke-static {v7, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->i0(JI)I

    .line 1084
    .line 1085
    .line 1086
    move-result v7

    .line 1087
    goto/16 :goto_2

    .line 1088
    .line 1089
    :pswitch_42
    and-int/2addr v7, v6

    .line 1090
    if-eqz v7, :cond_4

    .line 1091
    .line 1092
    invoke-virtual {v0, p1, v11, v12}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 1093
    .line 1094
    .line 1095
    move-result-wide v7

    .line 1096
    invoke-static {v7, v8, v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->Y(JI)I

    .line 1097
    .line 1098
    .line 1099
    move-result v7

    .line 1100
    goto/16 :goto_2

    .line 1101
    .line 1102
    :pswitch_43
    and-int/2addr v7, v6

    .line 1103
    if-eqz v7, :cond_4

    .line 1104
    .line 1105
    invoke-static {v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->U(I)I

    .line 1106
    .line 1107
    .line 1108
    move-result v7

    .line 1109
    goto/16 :goto_2

    .line 1110
    .line 1111
    :pswitch_44
    and-int/2addr v7, v6

    .line 1112
    if-eqz v7, :cond_4

    .line 1113
    .line 1114
    invoke-static {v9}, Lcom/google/crypto/tink/shaded/protobuf/l;->Q(I)I

    .line 1115
    .line 1116
    .line 1117
    move-result v7

    .line 1118
    goto/16 :goto_2

    .line 1119
    .line 1120
    :cond_4
    :goto_4
    add-int/lit8 v3, v3, 0x3

    .line 1121
    .line 1122
    goto/16 :goto_0

    .line 1123
    .line 1124
    :cond_5
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->m:Lcom/google/crypto/tink/shaded/protobuf/g0;

    .line 1125
    .line 1126
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1127
    .line 1128
    .line 1129
    iget-object p1, p1, Lcom/google/crypto/tink/shaded/protobuf/w;->unknownFields:Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 1130
    .line 1131
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/f0;->b()I

    .line 1132
    .line 1133
    .line 1134
    move-result p1

    .line 1135
    add-int/2addr p1, v4

    .line 1136
    return p1

    .line 1137
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final r(Lcom/google/crypto/tink/shaded/protobuf/w;)I
    .locals 9

    .line 1
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/T;->p:Lsun/misc/Unsafe;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    move v2, v1

    .line 5
    :goto_0
    iget-object v3, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 6
    .line 7
    array-length v4, v3

    .line 8
    if-ge v1, v4, :cond_4

    .line 9
    .line 10
    invoke-virtual {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->X(I)I

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->W(I)I

    .line 15
    .line 16
    .line 17
    move-result v5

    .line 18
    aget v6, v3, v1

    .line 19
    .line 20
    const v7, 0xfffff

    .line 21
    .line 22
    .line 23
    and-int/2addr v4, v7

    .line 24
    int-to-long v7, v4

    .line 25
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/r;->g:Lcom/google/crypto/tink/shaded/protobuf/r;

    .line 26
    .line 27
    invoke-virtual {v4}, Lcom/google/crypto/tink/shaded/protobuf/r;->a()I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-lt v5, v4, :cond_0

    .line 32
    .line 33
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/r;->h:Lcom/google/crypto/tink/shaded/protobuf/r;

    .line 34
    .line 35
    invoke-virtual {v4}, Lcom/google/crypto/tink/shaded/protobuf/r;->a()I

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-gt v5, v4, :cond_0

    .line 40
    .line 41
    add-int/lit8 v4, v1, 0x2

    .line 42
    .line 43
    aget v3, v3, v4

    .line 44
    .line 45
    :cond_0
    packed-switch v5, :pswitch_data_0

    .line 46
    .line 47
    .line 48
    goto/16 :goto_2

    .line 49
    .line 50
    :pswitch_0
    invoke-virtual {p0, p1, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-eqz v3, :cond_3

    .line 55
    .line 56
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/o0;->l(Lcom/google/crypto/tink/shaded/protobuf/w;J)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    check-cast v3, Lcom/google/crypto/tink/shaded/protobuf/a;

    .line 61
    .line 62
    invoke-virtual {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    invoke-static {v6, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/l;->V(ILcom/google/crypto/tink/shaded/protobuf/a;Lcom/google/crypto/tink/shaded/protobuf/c0;)I

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    :goto_1
    add-int/2addr v3, v2

    .line 71
    move v2, v3

    .line 72
    goto/16 :goto_2

    .line 73
    .line 74
    :pswitch_1
    invoke-virtual {p0, p1, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    if-eqz v3, :cond_3

    .line 79
    .line 80
    invoke-static {v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->G(JLjava/lang/Object;)J

    .line 81
    .line 82
    .line 83
    move-result-wide v3

    .line 84
    invoke-static {v3, v4, v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->c0(JI)I

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    goto :goto_1

    .line 89
    :pswitch_2
    invoke-virtual {p0, p1, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    if-eqz v3, :cond_3

    .line 94
    .line 95
    invoke-static {v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->F(JLjava/lang/Object;)I

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    invoke-static {v6, v3}, Lcom/google/crypto/tink/shaded/protobuf/l;->b0(II)I

    .line 100
    .line 101
    .line 102
    move-result v3

    .line 103
    goto :goto_1

    .line 104
    :pswitch_3
    invoke-virtual {p0, p1, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 105
    .line 106
    .line 107
    move-result v3

    .line 108
    if-eqz v3, :cond_3

    .line 109
    .line 110
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->a0(I)I

    .line 111
    .line 112
    .line 113
    move-result v3

    .line 114
    goto :goto_1

    .line 115
    :pswitch_4
    invoke-virtual {p0, p1, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 116
    .line 117
    .line 118
    move-result v3

    .line 119
    if-eqz v3, :cond_3

    .line 120
    .line 121
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->Z(I)I

    .line 122
    .line 123
    .line 124
    move-result v3

    .line 125
    goto :goto_1

    .line 126
    :pswitch_5
    invoke-virtual {p0, p1, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 127
    .line 128
    .line 129
    move-result v3

    .line 130
    if-eqz v3, :cond_3

    .line 131
    .line 132
    invoke-static {v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->F(JLjava/lang/Object;)I

    .line 133
    .line 134
    .line 135
    move-result v3

    .line 136
    invoke-static {v6, v3}, Lcom/google/crypto/tink/shaded/protobuf/l;->R(II)I

    .line 137
    .line 138
    .line 139
    move-result v3

    .line 140
    goto :goto_1

    .line 141
    :pswitch_6
    invoke-virtual {p0, p1, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 142
    .line 143
    .line 144
    move-result v3

    .line 145
    if-eqz v3, :cond_3

    .line 146
    .line 147
    invoke-static {v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->F(JLjava/lang/Object;)I

    .line 148
    .line 149
    .line 150
    move-result v3

    .line 151
    invoke-static {v6, v3}, Lcom/google/crypto/tink/shaded/protobuf/l;->g0(II)I

    .line 152
    .line 153
    .line 154
    move-result v3

    .line 155
    goto :goto_1

    .line 156
    :pswitch_7
    invoke-virtual {p0, p1, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 157
    .line 158
    .line 159
    move-result v3

    .line 160
    if-eqz v3, :cond_3

    .line 161
    .line 162
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/o0;->l(Lcom/google/crypto/tink/shaded/protobuf/w;J)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    check-cast v3, Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 167
    .line 168
    invoke-static {v6, v3}, Lcom/google/crypto/tink/shaded/protobuf/l;->O(ILcom/google/crypto/tink/shaded/protobuf/i;)I

    .line 169
    .line 170
    .line 171
    move-result v3

    .line 172
    goto :goto_1

    .line 173
    :pswitch_8
    invoke-virtual {p0, p1, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 174
    .line 175
    .line 176
    move-result v3

    .line 177
    if-eqz v3, :cond_3

    .line 178
    .line 179
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/o0;->l(Lcom/google/crypto/tink/shaded/protobuf/w;J)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v3

    .line 183
    invoke-virtual {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 184
    .line 185
    .line 186
    move-result-object v4

    .line 187
    invoke-static {v6, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/d0;->o(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/c0;)I

    .line 188
    .line 189
    .line 190
    move-result v3

    .line 191
    goto :goto_1

    .line 192
    :pswitch_9
    invoke-virtual {p0, p1, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 193
    .line 194
    .line 195
    move-result v3

    .line 196
    if-eqz v3, :cond_3

    .line 197
    .line 198
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/o0;->l(Lcom/google/crypto/tink/shaded/protobuf/w;J)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v3

    .line 202
    instance-of v4, v3, Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 203
    .line 204
    if-eqz v4, :cond_1

    .line 205
    .line 206
    check-cast v3, Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 207
    .line 208
    invoke-static {v6, v3}, Lcom/google/crypto/tink/shaded/protobuf/l;->O(ILcom/google/crypto/tink/shaded/protobuf/i;)I

    .line 209
    .line 210
    .line 211
    move-result v3

    .line 212
    goto/16 :goto_1

    .line 213
    .line 214
    :cond_1
    check-cast v3, Ljava/lang/String;

    .line 215
    .line 216
    invoke-static {v3, v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->d0(Ljava/lang/String;I)I

    .line 217
    .line 218
    .line 219
    move-result v3

    .line 220
    goto/16 :goto_1

    .line 221
    .line 222
    :pswitch_a
    invoke-virtual {p0, p1, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 223
    .line 224
    .line 225
    move-result v3

    .line 226
    if-eqz v3, :cond_3

    .line 227
    .line 228
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->N(I)I

    .line 229
    .line 230
    .line 231
    move-result v3

    .line 232
    goto/16 :goto_1

    .line 233
    .line 234
    :pswitch_b
    invoke-virtual {p0, p1, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 235
    .line 236
    .line 237
    move-result v3

    .line 238
    if-eqz v3, :cond_3

    .line 239
    .line 240
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->S(I)I

    .line 241
    .line 242
    .line 243
    move-result v3

    .line 244
    goto/16 :goto_1

    .line 245
    .line 246
    :pswitch_c
    invoke-virtual {p0, p1, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 247
    .line 248
    .line 249
    move-result v3

    .line 250
    if-eqz v3, :cond_3

    .line 251
    .line 252
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->T(I)I

    .line 253
    .line 254
    .line 255
    move-result v3

    .line 256
    goto/16 :goto_1

    .line 257
    .line 258
    :pswitch_d
    invoke-virtual {p0, p1, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 259
    .line 260
    .line 261
    move-result v3

    .line 262
    if-eqz v3, :cond_3

    .line 263
    .line 264
    invoke-static {v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->F(JLjava/lang/Object;)I

    .line 265
    .line 266
    .line 267
    move-result v3

    .line 268
    invoke-static {v6, v3}, Lcom/google/crypto/tink/shaded/protobuf/l;->W(II)I

    .line 269
    .line 270
    .line 271
    move-result v3

    .line 272
    goto/16 :goto_1

    .line 273
    .line 274
    :pswitch_e
    invoke-virtual {p0, p1, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 275
    .line 276
    .line 277
    move-result v3

    .line 278
    if-eqz v3, :cond_3

    .line 279
    .line 280
    invoke-static {v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->G(JLjava/lang/Object;)J

    .line 281
    .line 282
    .line 283
    move-result-wide v3

    .line 284
    invoke-static {v3, v4, v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->i0(JI)I

    .line 285
    .line 286
    .line 287
    move-result v3

    .line 288
    goto/16 :goto_1

    .line 289
    .line 290
    :pswitch_f
    invoke-virtual {p0, p1, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 291
    .line 292
    .line 293
    move-result v3

    .line 294
    if-eqz v3, :cond_3

    .line 295
    .line 296
    invoke-static {v7, v8, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->G(JLjava/lang/Object;)J

    .line 297
    .line 298
    .line 299
    move-result-wide v3

    .line 300
    invoke-static {v3, v4, v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->Y(JI)I

    .line 301
    .line 302
    .line 303
    move-result v3

    .line 304
    goto/16 :goto_1

    .line 305
    .line 306
    :pswitch_10
    invoke-virtual {p0, p1, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 307
    .line 308
    .line 309
    move-result v3

    .line 310
    if-eqz v3, :cond_3

    .line 311
    .line 312
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->U(I)I

    .line 313
    .line 314
    .line 315
    move-result v3

    .line 316
    goto/16 :goto_1

    .line 317
    .line 318
    :pswitch_11
    invoke-virtual {p0, p1, v6, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 319
    .line 320
    .line 321
    move-result v3

    .line 322
    if-eqz v3, :cond_3

    .line 323
    .line 324
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->Q(I)I

    .line 325
    .line 326
    .line 327
    move-result v3

    .line 328
    goto/16 :goto_1

    .line 329
    .line 330
    :pswitch_12
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/o0;->l(Lcom/google/crypto/tink/shaded/protobuf/w;J)Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object v3

    .line 334
    invoke-virtual {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    move-result-object v4

    .line 338
    iget-object v5, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->n:Lcom/google/crypto/tink/shaded/protobuf/N;

    .line 339
    .line 340
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 341
    .line 342
    .line 343
    invoke-static {v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/N;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 344
    .line 345
    .line 346
    goto/16 :goto_2

    .line 347
    .line 348
    :pswitch_13
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->v(Lcom/google/crypto/tink/shaded/protobuf/w;J)Ljava/util/List;

    .line 349
    .line 350
    .line 351
    move-result-object v3

    .line 352
    invoke-virtual {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 353
    .line 354
    .line 355
    move-result-object v4

    .line 356
    invoke-static {v6, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/d0;->j(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/c0;)I

    .line 357
    .line 358
    .line 359
    move-result v3

    .line 360
    goto/16 :goto_1

    .line 361
    .line 362
    :pswitch_14
    invoke-virtual {v0, p1, v7, v8}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 363
    .line 364
    .line 365
    move-result-object v3

    .line 366
    check-cast v3, Ljava/util/List;

    .line 367
    .line 368
    invoke-static {v3}, Lcom/google/crypto/tink/shaded/protobuf/d0;->t(Ljava/util/List;)I

    .line 369
    .line 370
    .line 371
    move-result v3

    .line 372
    if-lez v3, :cond_3

    .line 373
    .line 374
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->f0(I)I

    .line 375
    .line 376
    .line 377
    move-result v4

    .line 378
    invoke-static {v3, v4, v3, v2}, LA2/h;->h(IIII)I

    .line 379
    .line 380
    .line 381
    move-result v2

    .line 382
    goto/16 :goto_2

    .line 383
    .line 384
    :pswitch_15
    invoke-virtual {v0, p1, v7, v8}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object v3

    .line 388
    check-cast v3, Ljava/util/List;

    .line 389
    .line 390
    invoke-static {v3}, Lcom/google/crypto/tink/shaded/protobuf/d0;->r(Ljava/util/List;)I

    .line 391
    .line 392
    .line 393
    move-result v3

    .line 394
    if-lez v3, :cond_3

    .line 395
    .line 396
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->f0(I)I

    .line 397
    .line 398
    .line 399
    move-result v4

    .line 400
    invoke-static {v3, v4, v3, v2}, LA2/h;->h(IIII)I

    .line 401
    .line 402
    .line 403
    move-result v2

    .line 404
    goto/16 :goto_2

    .line 405
    .line 406
    :pswitch_16
    invoke-virtual {v0, p1, v7, v8}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 407
    .line 408
    .line 409
    move-result-object v3

    .line 410
    check-cast v3, Ljava/util/List;

    .line 411
    .line 412
    invoke-static {v3}, Lcom/google/crypto/tink/shaded/protobuf/d0;->i(Ljava/util/List;)I

    .line 413
    .line 414
    .line 415
    move-result v3

    .line 416
    if-lez v3, :cond_3

    .line 417
    .line 418
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->f0(I)I

    .line 419
    .line 420
    .line 421
    move-result v4

    .line 422
    invoke-static {v3, v4, v3, v2}, LA2/h;->h(IIII)I

    .line 423
    .line 424
    .line 425
    move-result v2

    .line 426
    goto/16 :goto_2

    .line 427
    .line 428
    :pswitch_17
    invoke-virtual {v0, p1, v7, v8}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 429
    .line 430
    .line 431
    move-result-object v3

    .line 432
    check-cast v3, Ljava/util/List;

    .line 433
    .line 434
    invoke-static {v3}, Lcom/google/crypto/tink/shaded/protobuf/d0;->g(Ljava/util/List;)I

    .line 435
    .line 436
    .line 437
    move-result v3

    .line 438
    if-lez v3, :cond_3

    .line 439
    .line 440
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->f0(I)I

    .line 441
    .line 442
    .line 443
    move-result v4

    .line 444
    invoke-static {v3, v4, v3, v2}, LA2/h;->h(IIII)I

    .line 445
    .line 446
    .line 447
    move-result v2

    .line 448
    goto/16 :goto_2

    .line 449
    .line 450
    :pswitch_18
    invoke-virtual {v0, p1, v7, v8}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 451
    .line 452
    .line 453
    move-result-object v3

    .line 454
    check-cast v3, Ljava/util/List;

    .line 455
    .line 456
    invoke-static {v3}, Lcom/google/crypto/tink/shaded/protobuf/d0;->e(Ljava/util/List;)I

    .line 457
    .line 458
    .line 459
    move-result v3

    .line 460
    if-lez v3, :cond_3

    .line 461
    .line 462
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->f0(I)I

    .line 463
    .line 464
    .line 465
    move-result v4

    .line 466
    invoke-static {v3, v4, v3, v2}, LA2/h;->h(IIII)I

    .line 467
    .line 468
    .line 469
    move-result v2

    .line 470
    goto/16 :goto_2

    .line 471
    .line 472
    :pswitch_19
    invoke-virtual {v0, p1, v7, v8}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 473
    .line 474
    .line 475
    move-result-object v3

    .line 476
    check-cast v3, Ljava/util/List;

    .line 477
    .line 478
    invoke-static {v3}, Lcom/google/crypto/tink/shaded/protobuf/d0;->w(Ljava/util/List;)I

    .line 479
    .line 480
    .line 481
    move-result v3

    .line 482
    if-lez v3, :cond_3

    .line 483
    .line 484
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->f0(I)I

    .line 485
    .line 486
    .line 487
    move-result v4

    .line 488
    invoke-static {v3, v4, v3, v2}, LA2/h;->h(IIII)I

    .line 489
    .line 490
    .line 491
    move-result v2

    .line 492
    goto/16 :goto_2

    .line 493
    .line 494
    :pswitch_1a
    invoke-virtual {v0, p1, v7, v8}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 495
    .line 496
    .line 497
    move-result-object v3

    .line 498
    check-cast v3, Ljava/util/List;

    .line 499
    .line 500
    invoke-static {v3}, Lcom/google/crypto/tink/shaded/protobuf/d0;->b(Ljava/util/List;)I

    .line 501
    .line 502
    .line 503
    move-result v3

    .line 504
    if-lez v3, :cond_3

    .line 505
    .line 506
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->f0(I)I

    .line 507
    .line 508
    .line 509
    move-result v4

    .line 510
    invoke-static {v3, v4, v3, v2}, LA2/h;->h(IIII)I

    .line 511
    .line 512
    .line 513
    move-result v2

    .line 514
    goto/16 :goto_2

    .line 515
    .line 516
    :pswitch_1b
    invoke-virtual {v0, p1, v7, v8}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 517
    .line 518
    .line 519
    move-result-object v3

    .line 520
    check-cast v3, Ljava/util/List;

    .line 521
    .line 522
    invoke-static {v3}, Lcom/google/crypto/tink/shaded/protobuf/d0;->g(Ljava/util/List;)I

    .line 523
    .line 524
    .line 525
    move-result v3

    .line 526
    if-lez v3, :cond_3

    .line 527
    .line 528
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->f0(I)I

    .line 529
    .line 530
    .line 531
    move-result v4

    .line 532
    invoke-static {v3, v4, v3, v2}, LA2/h;->h(IIII)I

    .line 533
    .line 534
    .line 535
    move-result v2

    .line 536
    goto/16 :goto_2

    .line 537
    .line 538
    :pswitch_1c
    invoke-virtual {v0, p1, v7, v8}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 539
    .line 540
    .line 541
    move-result-object v3

    .line 542
    check-cast v3, Ljava/util/List;

    .line 543
    .line 544
    invoke-static {v3}, Lcom/google/crypto/tink/shaded/protobuf/d0;->i(Ljava/util/List;)I

    .line 545
    .line 546
    .line 547
    move-result v3

    .line 548
    if-lez v3, :cond_3

    .line 549
    .line 550
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->f0(I)I

    .line 551
    .line 552
    .line 553
    move-result v4

    .line 554
    invoke-static {v3, v4, v3, v2}, LA2/h;->h(IIII)I

    .line 555
    .line 556
    .line 557
    move-result v2

    .line 558
    goto/16 :goto_2

    .line 559
    .line 560
    :pswitch_1d
    invoke-virtual {v0, p1, v7, v8}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 561
    .line 562
    .line 563
    move-result-object v3

    .line 564
    check-cast v3, Ljava/util/List;

    .line 565
    .line 566
    invoke-static {v3}, Lcom/google/crypto/tink/shaded/protobuf/d0;->l(Ljava/util/List;)I

    .line 567
    .line 568
    .line 569
    move-result v3

    .line 570
    if-lez v3, :cond_3

    .line 571
    .line 572
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->f0(I)I

    .line 573
    .line 574
    .line 575
    move-result v4

    .line 576
    invoke-static {v3, v4, v3, v2}, LA2/h;->h(IIII)I

    .line 577
    .line 578
    .line 579
    move-result v2

    .line 580
    goto/16 :goto_2

    .line 581
    .line 582
    :pswitch_1e
    invoke-virtual {v0, p1, v7, v8}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 583
    .line 584
    .line 585
    move-result-object v3

    .line 586
    check-cast v3, Ljava/util/List;

    .line 587
    .line 588
    invoke-static {v3}, Lcom/google/crypto/tink/shaded/protobuf/d0;->y(Ljava/util/List;)I

    .line 589
    .line 590
    .line 591
    move-result v3

    .line 592
    if-lez v3, :cond_3

    .line 593
    .line 594
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->f0(I)I

    .line 595
    .line 596
    .line 597
    move-result v4

    .line 598
    invoke-static {v3, v4, v3, v2}, LA2/h;->h(IIII)I

    .line 599
    .line 600
    .line 601
    move-result v2

    .line 602
    goto/16 :goto_2

    .line 603
    .line 604
    :pswitch_1f
    invoke-virtual {v0, p1, v7, v8}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 605
    .line 606
    .line 607
    move-result-object v3

    .line 608
    check-cast v3, Ljava/util/List;

    .line 609
    .line 610
    invoke-static {v3}, Lcom/google/crypto/tink/shaded/protobuf/d0;->n(Ljava/util/List;)I

    .line 611
    .line 612
    .line 613
    move-result v3

    .line 614
    if-lez v3, :cond_3

    .line 615
    .line 616
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->f0(I)I

    .line 617
    .line 618
    .line 619
    move-result v4

    .line 620
    invoke-static {v3, v4, v3, v2}, LA2/h;->h(IIII)I

    .line 621
    .line 622
    .line 623
    move-result v2

    .line 624
    goto/16 :goto_2

    .line 625
    .line 626
    :pswitch_20
    invoke-virtual {v0, p1, v7, v8}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 627
    .line 628
    .line 629
    move-result-object v3

    .line 630
    check-cast v3, Ljava/util/List;

    .line 631
    .line 632
    invoke-static {v3}, Lcom/google/crypto/tink/shaded/protobuf/d0;->g(Ljava/util/List;)I

    .line 633
    .line 634
    .line 635
    move-result v3

    .line 636
    if-lez v3, :cond_3

    .line 637
    .line 638
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->f0(I)I

    .line 639
    .line 640
    .line 641
    move-result v4

    .line 642
    invoke-static {v3, v4, v3, v2}, LA2/h;->h(IIII)I

    .line 643
    .line 644
    .line 645
    move-result v2

    .line 646
    goto/16 :goto_2

    .line 647
    .line 648
    :pswitch_21
    invoke-virtual {v0, p1, v7, v8}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 649
    .line 650
    .line 651
    move-result-object v3

    .line 652
    check-cast v3, Ljava/util/List;

    .line 653
    .line 654
    invoke-static {v3}, Lcom/google/crypto/tink/shaded/protobuf/d0;->i(Ljava/util/List;)I

    .line 655
    .line 656
    .line 657
    move-result v3

    .line 658
    if-lez v3, :cond_3

    .line 659
    .line 660
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->f0(I)I

    .line 661
    .line 662
    .line 663
    move-result v4

    .line 664
    invoke-static {v3, v4, v3, v2}, LA2/h;->h(IIII)I

    .line 665
    .line 666
    .line 667
    move-result v2

    .line 668
    goto/16 :goto_2

    .line 669
    .line 670
    :pswitch_22
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->v(Lcom/google/crypto/tink/shaded/protobuf/w;J)Ljava/util/List;

    .line 671
    .line 672
    .line 673
    move-result-object v3

    .line 674
    invoke-static {v6, v3}, Lcom/google/crypto/tink/shaded/protobuf/d0;->s(ILjava/util/List;)I

    .line 675
    .line 676
    .line 677
    move-result v3

    .line 678
    goto/16 :goto_1

    .line 679
    .line 680
    :pswitch_23
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->v(Lcom/google/crypto/tink/shaded/protobuf/w;J)Ljava/util/List;

    .line 681
    .line 682
    .line 683
    move-result-object v3

    .line 684
    invoke-static {v6, v3}, Lcom/google/crypto/tink/shaded/protobuf/d0;->q(ILjava/util/List;)I

    .line 685
    .line 686
    .line 687
    move-result v3

    .line 688
    goto/16 :goto_1

    .line 689
    .line 690
    :pswitch_24
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->v(Lcom/google/crypto/tink/shaded/protobuf/w;J)Ljava/util/List;

    .line 691
    .line 692
    .line 693
    move-result-object v3

    .line 694
    invoke-static {v6, v3}, Lcom/google/crypto/tink/shaded/protobuf/d0;->h(ILjava/util/List;)I

    .line 695
    .line 696
    .line 697
    move-result v3

    .line 698
    goto/16 :goto_1

    .line 699
    .line 700
    :pswitch_25
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->v(Lcom/google/crypto/tink/shaded/protobuf/w;J)Ljava/util/List;

    .line 701
    .line 702
    .line 703
    move-result-object v3

    .line 704
    invoke-static {v6, v3}, Lcom/google/crypto/tink/shaded/protobuf/d0;->f(ILjava/util/List;)I

    .line 705
    .line 706
    .line 707
    move-result v3

    .line 708
    goto/16 :goto_1

    .line 709
    .line 710
    :pswitch_26
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->v(Lcom/google/crypto/tink/shaded/protobuf/w;J)Ljava/util/List;

    .line 711
    .line 712
    .line 713
    move-result-object v3

    .line 714
    invoke-static {v6, v3}, Lcom/google/crypto/tink/shaded/protobuf/d0;->d(ILjava/util/List;)I

    .line 715
    .line 716
    .line 717
    move-result v3

    .line 718
    goto/16 :goto_1

    .line 719
    .line 720
    :pswitch_27
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->v(Lcom/google/crypto/tink/shaded/protobuf/w;J)Ljava/util/List;

    .line 721
    .line 722
    .line 723
    move-result-object v3

    .line 724
    invoke-static {v6, v3}, Lcom/google/crypto/tink/shaded/protobuf/d0;->v(ILjava/util/List;)I

    .line 725
    .line 726
    .line 727
    move-result v3

    .line 728
    goto/16 :goto_1

    .line 729
    .line 730
    :pswitch_28
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->v(Lcom/google/crypto/tink/shaded/protobuf/w;J)Ljava/util/List;

    .line 731
    .line 732
    .line 733
    move-result-object v3

    .line 734
    invoke-static {v6, v3}, Lcom/google/crypto/tink/shaded/protobuf/d0;->c(ILjava/util/List;)I

    .line 735
    .line 736
    .line 737
    move-result v3

    .line 738
    goto/16 :goto_1

    .line 739
    .line 740
    :pswitch_29
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->v(Lcom/google/crypto/tink/shaded/protobuf/w;J)Ljava/util/List;

    .line 741
    .line 742
    .line 743
    move-result-object v3

    .line 744
    invoke-virtual {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 745
    .line 746
    .line 747
    move-result-object v4

    .line 748
    invoke-static {v6, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/d0;->p(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/c0;)I

    .line 749
    .line 750
    .line 751
    move-result v3

    .line 752
    goto/16 :goto_1

    .line 753
    .line 754
    :pswitch_2a
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->v(Lcom/google/crypto/tink/shaded/protobuf/w;J)Ljava/util/List;

    .line 755
    .line 756
    .line 757
    move-result-object v3

    .line 758
    invoke-static {v6, v3}, Lcom/google/crypto/tink/shaded/protobuf/d0;->u(ILjava/util/List;)I

    .line 759
    .line 760
    .line 761
    move-result v3

    .line 762
    goto/16 :goto_1

    .line 763
    .line 764
    :pswitch_2b
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->v(Lcom/google/crypto/tink/shaded/protobuf/w;J)Ljava/util/List;

    .line 765
    .line 766
    .line 767
    move-result-object v3

    .line 768
    invoke-static {v6, v3}, Lcom/google/crypto/tink/shaded/protobuf/d0;->a(ILjava/util/List;)I

    .line 769
    .line 770
    .line 771
    move-result v3

    .line 772
    goto/16 :goto_1

    .line 773
    .line 774
    :pswitch_2c
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->v(Lcom/google/crypto/tink/shaded/protobuf/w;J)Ljava/util/List;

    .line 775
    .line 776
    .line 777
    move-result-object v3

    .line 778
    invoke-static {v6, v3}, Lcom/google/crypto/tink/shaded/protobuf/d0;->f(ILjava/util/List;)I

    .line 779
    .line 780
    .line 781
    move-result v3

    .line 782
    goto/16 :goto_1

    .line 783
    .line 784
    :pswitch_2d
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->v(Lcom/google/crypto/tink/shaded/protobuf/w;J)Ljava/util/List;

    .line 785
    .line 786
    .line 787
    move-result-object v3

    .line 788
    invoke-static {v6, v3}, Lcom/google/crypto/tink/shaded/protobuf/d0;->h(ILjava/util/List;)I

    .line 789
    .line 790
    .line 791
    move-result v3

    .line 792
    goto/16 :goto_1

    .line 793
    .line 794
    :pswitch_2e
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->v(Lcom/google/crypto/tink/shaded/protobuf/w;J)Ljava/util/List;

    .line 795
    .line 796
    .line 797
    move-result-object v3

    .line 798
    invoke-static {v6, v3}, Lcom/google/crypto/tink/shaded/protobuf/d0;->k(ILjava/util/List;)I

    .line 799
    .line 800
    .line 801
    move-result v3

    .line 802
    goto/16 :goto_1

    .line 803
    .line 804
    :pswitch_2f
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->v(Lcom/google/crypto/tink/shaded/protobuf/w;J)Ljava/util/List;

    .line 805
    .line 806
    .line 807
    move-result-object v3

    .line 808
    invoke-static {v6, v3}, Lcom/google/crypto/tink/shaded/protobuf/d0;->x(ILjava/util/List;)I

    .line 809
    .line 810
    .line 811
    move-result v3

    .line 812
    goto/16 :goto_1

    .line 813
    .line 814
    :pswitch_30
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->v(Lcom/google/crypto/tink/shaded/protobuf/w;J)Ljava/util/List;

    .line 815
    .line 816
    .line 817
    move-result-object v3

    .line 818
    invoke-static {v6, v3}, Lcom/google/crypto/tink/shaded/protobuf/d0;->m(ILjava/util/List;)I

    .line 819
    .line 820
    .line 821
    move-result v3

    .line 822
    goto/16 :goto_1

    .line 823
    .line 824
    :pswitch_31
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->v(Lcom/google/crypto/tink/shaded/protobuf/w;J)Ljava/util/List;

    .line 825
    .line 826
    .line 827
    move-result-object v3

    .line 828
    invoke-static {v6, v3}, Lcom/google/crypto/tink/shaded/protobuf/d0;->f(ILjava/util/List;)I

    .line 829
    .line 830
    .line 831
    move-result v3

    .line 832
    goto/16 :goto_1

    .line 833
    .line 834
    :pswitch_32
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/T;->v(Lcom/google/crypto/tink/shaded/protobuf/w;J)Ljava/util/List;

    .line 835
    .line 836
    .line 837
    move-result-object v3

    .line 838
    invoke-static {v6, v3}, Lcom/google/crypto/tink/shaded/protobuf/d0;->h(ILjava/util/List;)I

    .line 839
    .line 840
    .line 841
    move-result v3

    .line 842
    goto/16 :goto_1

    .line 843
    .line 844
    :pswitch_33
    invoke-virtual {p0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 845
    .line 846
    .line 847
    move-result v3

    .line 848
    if-eqz v3, :cond_3

    .line 849
    .line 850
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/o0;->l(Lcom/google/crypto/tink/shaded/protobuf/w;J)Ljava/lang/Object;

    .line 851
    .line 852
    .line 853
    move-result-object v3

    .line 854
    check-cast v3, Lcom/google/crypto/tink/shaded/protobuf/a;

    .line 855
    .line 856
    invoke-virtual {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 857
    .line 858
    .line 859
    move-result-object v4

    .line 860
    invoke-static {v6, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/l;->V(ILcom/google/crypto/tink/shaded/protobuf/a;Lcom/google/crypto/tink/shaded/protobuf/c0;)I

    .line 861
    .line 862
    .line 863
    move-result v3

    .line 864
    goto/16 :goto_1

    .line 865
    .line 866
    :pswitch_34
    invoke-virtual {p0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 867
    .line 868
    .line 869
    move-result v3

    .line 870
    if-eqz v3, :cond_3

    .line 871
    .line 872
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/o0;->k(Lcom/google/crypto/tink/shaded/protobuf/w;J)J

    .line 873
    .line 874
    .line 875
    move-result-wide v3

    .line 876
    invoke-static {v3, v4, v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->c0(JI)I

    .line 877
    .line 878
    .line 879
    move-result v3

    .line 880
    goto/16 :goto_1

    .line 881
    .line 882
    :pswitch_35
    invoke-virtual {p0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 883
    .line 884
    .line 885
    move-result v3

    .line 886
    if-eqz v3, :cond_3

    .line 887
    .line 888
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/o0;->j(Lcom/google/crypto/tink/shaded/protobuf/w;J)I

    .line 889
    .line 890
    .line 891
    move-result v3

    .line 892
    invoke-static {v6, v3}, Lcom/google/crypto/tink/shaded/protobuf/l;->b0(II)I

    .line 893
    .line 894
    .line 895
    move-result v3

    .line 896
    goto/16 :goto_1

    .line 897
    .line 898
    :pswitch_36
    invoke-virtual {p0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 899
    .line 900
    .line 901
    move-result v3

    .line 902
    if-eqz v3, :cond_3

    .line 903
    .line 904
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->a0(I)I

    .line 905
    .line 906
    .line 907
    move-result v3

    .line 908
    goto/16 :goto_1

    .line 909
    .line 910
    :pswitch_37
    invoke-virtual {p0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 911
    .line 912
    .line 913
    move-result v3

    .line 914
    if-eqz v3, :cond_3

    .line 915
    .line 916
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->Z(I)I

    .line 917
    .line 918
    .line 919
    move-result v3

    .line 920
    goto/16 :goto_1

    .line 921
    .line 922
    :pswitch_38
    invoke-virtual {p0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 923
    .line 924
    .line 925
    move-result v3

    .line 926
    if-eqz v3, :cond_3

    .line 927
    .line 928
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/o0;->j(Lcom/google/crypto/tink/shaded/protobuf/w;J)I

    .line 929
    .line 930
    .line 931
    move-result v3

    .line 932
    invoke-static {v6, v3}, Lcom/google/crypto/tink/shaded/protobuf/l;->R(II)I

    .line 933
    .line 934
    .line 935
    move-result v3

    .line 936
    goto/16 :goto_1

    .line 937
    .line 938
    :pswitch_39
    invoke-virtual {p0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 939
    .line 940
    .line 941
    move-result v3

    .line 942
    if-eqz v3, :cond_3

    .line 943
    .line 944
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/o0;->j(Lcom/google/crypto/tink/shaded/protobuf/w;J)I

    .line 945
    .line 946
    .line 947
    move-result v3

    .line 948
    invoke-static {v6, v3}, Lcom/google/crypto/tink/shaded/protobuf/l;->g0(II)I

    .line 949
    .line 950
    .line 951
    move-result v3

    .line 952
    goto/16 :goto_1

    .line 953
    .line 954
    :pswitch_3a
    invoke-virtual {p0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 955
    .line 956
    .line 957
    move-result v3

    .line 958
    if-eqz v3, :cond_3

    .line 959
    .line 960
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/o0;->l(Lcom/google/crypto/tink/shaded/protobuf/w;J)Ljava/lang/Object;

    .line 961
    .line 962
    .line 963
    move-result-object v3

    .line 964
    check-cast v3, Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 965
    .line 966
    invoke-static {v6, v3}, Lcom/google/crypto/tink/shaded/protobuf/l;->O(ILcom/google/crypto/tink/shaded/protobuf/i;)I

    .line 967
    .line 968
    .line 969
    move-result v3

    .line 970
    goto/16 :goto_1

    .line 971
    .line 972
    :pswitch_3b
    invoke-virtual {p0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 973
    .line 974
    .line 975
    move-result v3

    .line 976
    if-eqz v3, :cond_3

    .line 977
    .line 978
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/o0;->l(Lcom/google/crypto/tink/shaded/protobuf/w;J)Ljava/lang/Object;

    .line 979
    .line 980
    .line 981
    move-result-object v3

    .line 982
    invoke-virtual {p0, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 983
    .line 984
    .line 985
    move-result-object v4

    .line 986
    invoke-static {v6, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/d0;->o(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/c0;)I

    .line 987
    .line 988
    .line 989
    move-result v3

    .line 990
    goto/16 :goto_1

    .line 991
    .line 992
    :pswitch_3c
    invoke-virtual {p0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 993
    .line 994
    .line 995
    move-result v3

    .line 996
    if-eqz v3, :cond_3

    .line 997
    .line 998
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/o0;->l(Lcom/google/crypto/tink/shaded/protobuf/w;J)Ljava/lang/Object;

    .line 999
    .line 1000
    .line 1001
    move-result-object v3

    .line 1002
    instance-of v4, v3, Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 1003
    .line 1004
    if-eqz v4, :cond_2

    .line 1005
    .line 1006
    check-cast v3, Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 1007
    .line 1008
    invoke-static {v6, v3}, Lcom/google/crypto/tink/shaded/protobuf/l;->O(ILcom/google/crypto/tink/shaded/protobuf/i;)I

    .line 1009
    .line 1010
    .line 1011
    move-result v3

    .line 1012
    goto/16 :goto_1

    .line 1013
    .line 1014
    :cond_2
    check-cast v3, Ljava/lang/String;

    .line 1015
    .line 1016
    invoke-static {v3, v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->d0(Ljava/lang/String;I)I

    .line 1017
    .line 1018
    .line 1019
    move-result v3

    .line 1020
    goto/16 :goto_1

    .line 1021
    .line 1022
    :pswitch_3d
    invoke-virtual {p0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1023
    .line 1024
    .line 1025
    move-result v3

    .line 1026
    if-eqz v3, :cond_3

    .line 1027
    .line 1028
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->N(I)I

    .line 1029
    .line 1030
    .line 1031
    move-result v3

    .line 1032
    goto/16 :goto_1

    .line 1033
    .line 1034
    :pswitch_3e
    invoke-virtual {p0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1035
    .line 1036
    .line 1037
    move-result v3

    .line 1038
    if-eqz v3, :cond_3

    .line 1039
    .line 1040
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->S(I)I

    .line 1041
    .line 1042
    .line 1043
    move-result v3

    .line 1044
    goto/16 :goto_1

    .line 1045
    .line 1046
    :pswitch_3f
    invoke-virtual {p0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1047
    .line 1048
    .line 1049
    move-result v3

    .line 1050
    if-eqz v3, :cond_3

    .line 1051
    .line 1052
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->T(I)I

    .line 1053
    .line 1054
    .line 1055
    move-result v3

    .line 1056
    goto/16 :goto_1

    .line 1057
    .line 1058
    :pswitch_40
    invoke-virtual {p0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1059
    .line 1060
    .line 1061
    move-result v3

    .line 1062
    if-eqz v3, :cond_3

    .line 1063
    .line 1064
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/o0;->j(Lcom/google/crypto/tink/shaded/protobuf/w;J)I

    .line 1065
    .line 1066
    .line 1067
    move-result v3

    .line 1068
    invoke-static {v6, v3}, Lcom/google/crypto/tink/shaded/protobuf/l;->W(II)I

    .line 1069
    .line 1070
    .line 1071
    move-result v3

    .line 1072
    goto/16 :goto_1

    .line 1073
    .line 1074
    :pswitch_41
    invoke-virtual {p0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1075
    .line 1076
    .line 1077
    move-result v3

    .line 1078
    if-eqz v3, :cond_3

    .line 1079
    .line 1080
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/o0;->k(Lcom/google/crypto/tink/shaded/protobuf/w;J)J

    .line 1081
    .line 1082
    .line 1083
    move-result-wide v3

    .line 1084
    invoke-static {v3, v4, v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->i0(JI)I

    .line 1085
    .line 1086
    .line 1087
    move-result v3

    .line 1088
    goto/16 :goto_1

    .line 1089
    .line 1090
    :pswitch_42
    invoke-virtual {p0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1091
    .line 1092
    .line 1093
    move-result v3

    .line 1094
    if-eqz v3, :cond_3

    .line 1095
    .line 1096
    invoke-static {p1, v7, v8}, Lcom/google/crypto/tink/shaded/protobuf/o0;->k(Lcom/google/crypto/tink/shaded/protobuf/w;J)J

    .line 1097
    .line 1098
    .line 1099
    move-result-wide v3

    .line 1100
    invoke-static {v3, v4, v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->Y(JI)I

    .line 1101
    .line 1102
    .line 1103
    move-result v3

    .line 1104
    goto/16 :goto_1

    .line 1105
    .line 1106
    :pswitch_43
    invoke-virtual {p0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1107
    .line 1108
    .line 1109
    move-result v3

    .line 1110
    if-eqz v3, :cond_3

    .line 1111
    .line 1112
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->U(I)I

    .line 1113
    .line 1114
    .line 1115
    move-result v3

    .line 1116
    goto/16 :goto_1

    .line 1117
    .line 1118
    :pswitch_44
    invoke-virtual {p0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 1119
    .line 1120
    .line 1121
    move-result v3

    .line 1122
    if-eqz v3, :cond_3

    .line 1123
    .line 1124
    invoke-static {v6}, Lcom/google/crypto/tink/shaded/protobuf/l;->Q(I)I

    .line 1125
    .line 1126
    .line 1127
    move-result v3

    .line 1128
    goto/16 :goto_1

    .line 1129
    .line 1130
    :cond_3
    :goto_2
    add-int/lit8 v1, v1, 0x3

    .line 1131
    .line 1132
    goto/16 :goto_0

    .line 1133
    .line 1134
    :cond_4
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->m:Lcom/google/crypto/tink/shaded/protobuf/g0;

    .line 1135
    .line 1136
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1137
    .line 1138
    .line 1139
    iget-object p1, p1, Lcom/google/crypto/tink/shaded/protobuf/w;->unknownFields:Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 1140
    .line 1141
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/f0;->b()I

    .line 1142
    .line 1143
    .line 1144
    move-result p1

    .line 1145
    add-int/2addr p1, v2

    .line 1146
    return p1

    .line 1147
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final s(ILjava/lang/Object;)Z
    .locals 7

    .line 1
    add-int/lit8 v0, p1, 0x2

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 4
    .line 5
    aget v0, v1, v0

    .line 6
    .line 7
    const v1, 0xfffff

    .line 8
    .line 9
    .line 10
    and-int v2, v0, v1

    .line 11
    .line 12
    int-to-long v2, v2

    .line 13
    const-wide/32 v4, 0xfffff

    .line 14
    .line 15
    .line 16
    cmp-long v4, v2, v4

    .line 17
    .line 18
    const/4 v5, 0x0

    .line 19
    const/4 v6, 0x1

    .line 20
    if-nez v4, :cond_11

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->X(I)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    and-int v0, p1, v1

    .line 27
    .line 28
    int-to-long v0, v0

    .line 29
    invoke-static {p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->W(I)I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    const-wide/16 v2, 0x0

    .line 34
    .line 35
    packed-switch p1, :pswitch_data_0

    .line 36
    .line 37
    .line 38
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 39
    .line 40
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 41
    .line 42
    .line 43
    throw p1

    .line 44
    :pswitch_0
    sget-object p1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 45
    .line 46
    invoke-virtual {p1, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-eqz p1, :cond_0

    .line 51
    .line 52
    move v5, v6

    .line 53
    :cond_0
    return v5

    .line 54
    :pswitch_1
    sget-object p1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 55
    .line 56
    invoke-virtual {p1, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->h(JLjava/lang/Object;)J

    .line 57
    .line 58
    .line 59
    move-result-wide p1

    .line 60
    cmp-long p1, p1, v2

    .line 61
    .line 62
    if-eqz p1, :cond_1

    .line 63
    .line 64
    move v5, v6

    .line 65
    :cond_1
    return v5

    .line 66
    :pswitch_2
    sget-object p1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 67
    .line 68
    invoke-virtual {p1, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    if-eqz p1, :cond_2

    .line 73
    .line 74
    move v5, v6

    .line 75
    :cond_2
    return v5

    .line 76
    :pswitch_3
    sget-object p1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 77
    .line 78
    invoke-virtual {p1, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->h(JLjava/lang/Object;)J

    .line 79
    .line 80
    .line 81
    move-result-wide p1

    .line 82
    cmp-long p1, p1, v2

    .line 83
    .line 84
    if-eqz p1, :cond_3

    .line 85
    .line 86
    move v5, v6

    .line 87
    :cond_3
    return v5

    .line 88
    :pswitch_4
    sget-object p1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 89
    .line 90
    invoke-virtual {p1, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    if-eqz p1, :cond_4

    .line 95
    .line 96
    move v5, v6

    .line 97
    :cond_4
    return v5

    .line 98
    :pswitch_5
    sget-object p1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 99
    .line 100
    invoke-virtual {p1, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    if-eqz p1, :cond_5

    .line 105
    .line 106
    move v5, v6

    .line 107
    :cond_5
    return v5

    .line 108
    :pswitch_6
    sget-object p1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 109
    .line 110
    invoke-virtual {p1, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    if-eqz p1, :cond_6

    .line 115
    .line 116
    move v5, v6

    .line 117
    :cond_6
    return v5

    .line 118
    :pswitch_7
    sget-object p1, Lcom/google/crypto/tink/shaded/protobuf/i;->g:Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 119
    .line 120
    sget-object v2, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 121
    .line 122
    invoke-virtual {v2, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object p2

    .line 126
    invoke-virtual {p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/h;->equals(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result p1

    .line 130
    xor-int/2addr p1, v6

    .line 131
    return p1

    .line 132
    :pswitch_8
    sget-object p1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 133
    .line 134
    invoke-virtual {p1, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    if-eqz p1, :cond_7

    .line 139
    .line 140
    move v5, v6

    .line 141
    :cond_7
    return v5

    .line 142
    :pswitch_9
    sget-object p1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 143
    .line 144
    invoke-virtual {p1, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    instance-of p2, p1, Ljava/lang/String;

    .line 149
    .line 150
    if-eqz p2, :cond_8

    .line 151
    .line 152
    check-cast p1, Ljava/lang/String;

    .line 153
    .line 154
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 155
    .line 156
    .line 157
    move-result p1

    .line 158
    xor-int/2addr p1, v6

    .line 159
    return p1

    .line 160
    :cond_8
    instance-of p2, p1, Lcom/google/crypto/tink/shaded/protobuf/i;

    .line 161
    .line 162
    if-eqz p2, :cond_9

    .line 163
    .line 164
    sget-object p2, Lcom/google/crypto/tink/shaded/protobuf/i;->g:Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 165
    .line 166
    invoke-virtual {p2, p1}, Lcom/google/crypto/tink/shaded/protobuf/h;->equals(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result p1

    .line 170
    xor-int/2addr p1, v6

    .line 171
    return p1

    .line 172
    :cond_9
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 173
    .line 174
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 175
    .line 176
    .line 177
    throw p1

    .line 178
    :pswitch_a
    sget-object p1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 179
    .line 180
    invoke-virtual {p1, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->c(JLjava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result p1

    .line 184
    return p1

    .line 185
    :pswitch_b
    sget-object p1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 186
    .line 187
    invoke-virtual {p1, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 188
    .line 189
    .line 190
    move-result p1

    .line 191
    if-eqz p1, :cond_a

    .line 192
    .line 193
    move v5, v6

    .line 194
    :cond_a
    return v5

    .line 195
    :pswitch_c
    sget-object p1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 196
    .line 197
    invoke-virtual {p1, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->h(JLjava/lang/Object;)J

    .line 198
    .line 199
    .line 200
    move-result-wide p1

    .line 201
    cmp-long p1, p1, v2

    .line 202
    .line 203
    if-eqz p1, :cond_b

    .line 204
    .line 205
    move v5, v6

    .line 206
    :cond_b
    return v5

    .line 207
    :pswitch_d
    sget-object p1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 208
    .line 209
    invoke-virtual {p1, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 210
    .line 211
    .line 212
    move-result p1

    .line 213
    if-eqz p1, :cond_c

    .line 214
    .line 215
    move v5, v6

    .line 216
    :cond_c
    return v5

    .line 217
    :pswitch_e
    sget-object p1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 218
    .line 219
    invoke-virtual {p1, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->h(JLjava/lang/Object;)J

    .line 220
    .line 221
    .line 222
    move-result-wide p1

    .line 223
    cmp-long p1, p1, v2

    .line 224
    .line 225
    if-eqz p1, :cond_d

    .line 226
    .line 227
    move v5, v6

    .line 228
    :cond_d
    return v5

    .line 229
    :pswitch_f
    sget-object p1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 230
    .line 231
    invoke-virtual {p1, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->h(JLjava/lang/Object;)J

    .line 232
    .line 233
    .line 234
    move-result-wide p1

    .line 235
    cmp-long p1, p1, v2

    .line 236
    .line 237
    if-eqz p1, :cond_e

    .line 238
    .line 239
    move v5, v6

    .line 240
    :cond_e
    return v5

    .line 241
    :pswitch_10
    sget-object p1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 242
    .line 243
    invoke-virtual {p1, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->f(JLjava/lang/Object;)F

    .line 244
    .line 245
    .line 246
    move-result p1

    .line 247
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 248
    .line 249
    .line 250
    move-result p1

    .line 251
    if-eqz p1, :cond_f

    .line 252
    .line 253
    move v5, v6

    .line 254
    :cond_f
    return v5

    .line 255
    :pswitch_11
    sget-object p1, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 256
    .line 257
    invoke-virtual {p1, v0, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->e(JLjava/lang/Object;)D

    .line 258
    .line 259
    .line 260
    move-result-wide p1

    .line 261
    invoke-static {p1, p2}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 262
    .line 263
    .line 264
    move-result-wide p1

    .line 265
    cmp-long p1, p1, v2

    .line 266
    .line 267
    if-eqz p1, :cond_10

    .line 268
    .line 269
    move v5, v6

    .line 270
    :cond_10
    return v5

    .line 271
    :cond_11
    ushr-int/lit8 p1, v0, 0x14

    .line 272
    .line 273
    shl-int p1, v6, p1

    .line 274
    .line 275
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 276
    .line 277
    invoke-virtual {v0, v2, v3, p2}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 278
    .line 279
    .line 280
    move-result p2

    .line 281
    and-int/2addr p1, p2

    .line 282
    if-eqz p1, :cond_12

    .line 283
    .line 284
    move v5, v6

    .line 285
    :cond_12
    return v5

    .line 286
    nop

    .line 287
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final u(Ljava/lang/Object;II)Z
    .locals 2

    .line 1
    add-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 4
    .line 5
    aget p3, v0, p3

    .line 6
    .line 7
    const v0, 0xfffff

    .line 8
    .line 9
    .line 10
    and-int/2addr p3, v0

    .line 11
    int-to-long v0, p3

    .line 12
    sget-object p3, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 13
    .line 14
    invoke-virtual {p3, v0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->g(JLjava/lang/Object;)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-ne p1, p2, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    :goto_0
    return p1
.end method

.method public final w(Lcom/google/crypto/tink/shaded/protobuf/g0;Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/j;Lcom/google/crypto/tink/shaded/protobuf/o;)V
    .locals 17

    move-object/from16 v8, p0

    move-object/from16 v9, p1

    move-object/from16 v10, p2

    move-object/from16 v0, p3

    move-object/from16 v11, p4

    .line 1
    iget-object v12, v8, Lcom/google/crypto/tink/shaded/protobuf/T;->h:[I

    iget v13, v8, Lcom/google/crypto/tink/shaded/protobuf/T;->j:I

    iget v14, v8, Lcom/google/crypto/tink/shaded/protobuf/T;->i:I

    const/4 v7, 0x0

    .line 2
    :cond_0
    :goto_0
    :try_start_0
    invoke-virtual/range {p3 .. p3}, Landroidx/datastore/preferences/protobuf/j;->a()I

    move-result v1

    .line 3
    iget v2, v8, Lcom/google/crypto/tink/shaded/protobuf/T;->c:I

    const/4 v3, 0x0

    if-lt v1, v2, :cond_1

    iget v2, v8, Lcom/google/crypto/tink/shaded/protobuf/T;->d:I

    if-gt v1, v2, :cond_1

    .line 4
    invoke-virtual {v8, v1, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->T(II)I

    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    goto/16 :goto_a

    :cond_1
    const/4 v2, -0x1

    :goto_1
    if-gez v2, :cond_9

    const v2, 0x7fffffff

    if-ne v1, v2, :cond_4

    :goto_2
    if-ge v14, v13, :cond_2

    .line 5
    aget v0, v12, v14

    .line 6
    invoke-virtual {v8, v10, v0, v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->m(Ljava/lang/Object;ILjava/lang/Object;)V

    add-int/lit8 v14, v14, 0x1

    goto :goto_2

    :cond_2
    if-eqz v7, :cond_3

    .line 7
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    move-object v0, v10

    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/w;

    iput-object v7, v0, Lcom/google/crypto/tink/shaded/protobuf/w;->unknownFields:Lcom/google/crypto/tink/shaded/protobuf/f0;

    :cond_3
    return-void

    .line 9
    :cond_4
    :try_start_1
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-nez v7, :cond_5

    .line 10
    invoke-static/range {p2 .. p2}, Lcom/google/crypto/tink/shaded/protobuf/g0;->a(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/f0;

    move-result-object v7

    .line 11
    :cond_5
    invoke-static {v7, v0}, Lcom/google/crypto/tink/shaded/protobuf/g0;->c(Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/j;)Z

    move-result v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v1, :cond_6

    goto :goto_0

    :cond_6
    :goto_3
    if-ge v14, v13, :cond_7

    .line 12
    aget v0, v12, v14

    .line 13
    invoke-virtual {v8, v10, v0, v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->m(Ljava/lang/Object;ILjava/lang/Object;)V

    add-int/lit8 v14, v14, 0x1

    goto :goto_3

    :cond_7
    if-eqz v7, :cond_8

    .line 14
    move-object v0, v10

    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/w;

    iput-object v7, v0, Lcom/google/crypto/tink/shaded/protobuf/w;->unknownFields:Lcom/google/crypto/tink/shaded/protobuf/f0;

    :cond_8
    return-void

    .line 15
    :cond_9
    :try_start_2
    invoke-virtual {v8, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->X(I)I

    move-result v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 16
    :try_start_3
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->W(I)I

    move-result v5
    :try_end_3
    .catch Lcom/google/crypto/tink/shaded/protobuf/B; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    const/4 v15, 0x3

    iget-object v6, v0, Landroidx/datastore/preferences/protobuf/j;->e:Ljava/lang/Object;

    check-cast v6, LZ0/d;

    iget-object v3, v8, Lcom/google/crypto/tink/shaded/protobuf/T;->l:Lcom/google/crypto/tink/shaded/protobuf/I;

    packed-switch v5, :pswitch_data_0

    if-nez v7, :cond_a

    .line 17
    :try_start_4
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static/range {p2 .. p2}, Lcom/google/crypto/tink/shaded/protobuf/g0;->a(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/f0;

    move-result-object v7

    goto :goto_4

    :catch_0
    const/16 v16, 0x0

    goto/16 :goto_8

    .line 18
    :cond_a
    :goto_4
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v7, v0}, Lcom/google/crypto/tink/shaded/protobuf/g0;->c(Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/j;)Z

    move-result v1
    :try_end_4
    .catch Lcom/google/crypto/tink/shaded/protobuf/B; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    if-nez v1, :cond_d

    :goto_5
    if-ge v14, v13, :cond_b

    .line 19
    aget v0, v12, v14

    .line 20
    invoke-virtual {v8, v10, v0, v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->m(Ljava/lang/Object;ILjava/lang/Object;)V

    add-int/lit8 v14, v14, 0x1

    goto :goto_5

    :cond_b
    if-eqz v7, :cond_c

    .line 21
    move-object v0, v10

    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/w;

    iput-object v7, v0, Lcom/google/crypto/tink/shaded/protobuf/w;->unknownFields:Lcom/google/crypto/tink/shaded/protobuf/f0;

    :cond_c
    return-void

    .line 22
    :pswitch_0
    :try_start_5
    invoke-virtual {v8, v10, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(Ljava/lang/Object;II)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/google/crypto/tink/shaded/protobuf/a;

    .line 23
    invoke-virtual {v8, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    move-result-object v4

    .line 24
    invoke-virtual {v0, v15}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 25
    invoke-virtual {v0, v3, v4, v11}, Landroidx/datastore/preferences/protobuf/j;->c(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/c0;Lcom/google/crypto/tink/shaded/protobuf/o;)V

    .line 26
    invoke-virtual {v8, v10, v1, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->V(Ljava/lang/Object;IILjava/lang/Object;)V

    :cond_d
    :goto_6
    const/16 v16, 0x0

    goto/16 :goto_0

    .line 27
    :pswitch_1
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v3

    const/4 v5, 0x0

    .line 28
    invoke-virtual {v0, v5}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 29
    invoke-virtual {v6}, LZ0/d;->z()J

    move-result-wide v5

    .line 30
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    .line 31
    invoke-static {v3, v4, v10, v5}, Lcom/google/crypto/tink/shaded/protobuf/o0;->v(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 32
    invoke-virtual {v8, v10, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(Ljava/lang/Object;II)V

    goto :goto_6

    .line 33
    :pswitch_2
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v3

    const/4 v5, 0x0

    .line 34
    invoke-virtual {v0, v5}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 35
    invoke-virtual {v6}, LZ0/d;->y()I

    move-result v5

    .line 36
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    .line 37
    invoke-static {v3, v4, v10, v5}, Lcom/google/crypto/tink/shaded/protobuf/o0;->v(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 38
    invoke-virtual {v8, v10, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(Ljava/lang/Object;II)V

    goto :goto_6

    .line 39
    :pswitch_3
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v3

    const/4 v5, 0x1

    .line 40
    invoke-virtual {v0, v5}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 41
    invoke-virtual {v6}, LZ0/d;->x()J

    move-result-wide v5

    .line 42
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    .line 43
    invoke-static {v3, v4, v10, v5}, Lcom/google/crypto/tink/shaded/protobuf/o0;->v(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 44
    invoke-virtual {v8, v10, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(Ljava/lang/Object;II)V

    goto :goto_6

    .line 45
    :pswitch_4
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v3

    const/4 v5, 0x5

    .line 46
    invoke-virtual {v0, v5}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 47
    invoke-virtual {v6}, LZ0/d;->w()I

    move-result v5

    .line 48
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    .line 49
    invoke-static {v3, v4, v10, v5}, Lcom/google/crypto/tink/shaded/protobuf/o0;->v(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 50
    invoke-virtual {v8, v10, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(Ljava/lang/Object;II)V

    goto :goto_6

    :pswitch_5
    const/4 v3, 0x0

    .line 51
    invoke-virtual {v0, v3}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 52
    invoke-virtual {v6}, LZ0/d;->q()I

    move-result v3

    .line 53
    invoke-virtual {v8, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->n(I)V

    .line 54
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v4

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v4, v5, v10, v3}, Lcom/google/crypto/tink/shaded/protobuf/o0;->v(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 55
    invoke-virtual {v8, v10, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(Ljava/lang/Object;II)V

    goto :goto_6

    .line 56
    :pswitch_6
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v3

    const/4 v5, 0x0

    .line 57
    invoke-virtual {v0, v5}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 58
    invoke-virtual {v6}, LZ0/d;->D()I

    move-result v5

    .line 59
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    .line 60
    invoke-static {v3, v4, v10, v5}, Lcom/google/crypto/tink/shaded/protobuf/o0;->v(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 61
    invoke-virtual {v8, v10, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(Ljava/lang/Object;II)V

    goto/16 :goto_6

    .line 62
    :pswitch_7
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v3

    invoke-virtual/range {p3 .. p3}, Landroidx/datastore/preferences/protobuf/j;->i()Lcom/google/crypto/tink/shaded/protobuf/i;

    move-result-object v5

    invoke-static {v3, v4, v10, v5}, Lcom/google/crypto/tink/shaded/protobuf/o0;->v(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 63
    invoke-virtual {v8, v10, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(Ljava/lang/Object;II)V

    goto/16 :goto_6

    .line 64
    :pswitch_8
    invoke-virtual {v8, v10, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->B(Ljava/lang/Object;II)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/google/crypto/tink/shaded/protobuf/a;

    .line 65
    invoke-virtual {v8, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    move-result-object v4

    const/4 v5, 0x2

    .line 66
    invoke-virtual {v0, v5}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 67
    invoke-virtual {v0, v3, v4, v11}, Landroidx/datastore/preferences/protobuf/j;->e(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/c0;Lcom/google/crypto/tink/shaded/protobuf/o;)V

    .line 68
    invoke-virtual {v8, v10, v1, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->V(Ljava/lang/Object;IILjava/lang/Object;)V

    goto/16 :goto_6

    .line 69
    :pswitch_9
    invoke-virtual {v8, v4, v0, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILandroidx/datastore/preferences/protobuf/j;Ljava/lang/Object;)V

    .line 70
    invoke-virtual {v8, v10, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(Ljava/lang/Object;II)V

    goto/16 :goto_6

    .line 71
    :pswitch_a
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v3

    const/4 v5, 0x0

    .line 72
    invoke-virtual {v0, v5}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 73
    invoke-virtual {v6}, LZ0/d;->m()Z

    move-result v5

    .line 74
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    .line 75
    invoke-static {v3, v4, v10, v5}, Lcom/google/crypto/tink/shaded/protobuf/o0;->v(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 76
    invoke-virtual {v8, v10, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(Ljava/lang/Object;II)V

    goto/16 :goto_6

    .line 77
    :pswitch_b
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v3

    const/4 v5, 0x5

    .line 78
    invoke-virtual {v0, v5}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 79
    invoke-virtual {v6}, LZ0/d;->r()I

    move-result v5

    .line 80
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    .line 81
    invoke-static {v3, v4, v10, v5}, Lcom/google/crypto/tink/shaded/protobuf/o0;->v(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 82
    invoke-virtual {v8, v10, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(Ljava/lang/Object;II)V

    goto/16 :goto_6

    .line 83
    :pswitch_c
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v3

    const/4 v5, 0x1

    .line 84
    invoke-virtual {v0, v5}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 85
    invoke-virtual {v6}, LZ0/d;->s()J

    move-result-wide v5

    .line 86
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    .line 87
    invoke-static {v3, v4, v10, v5}, Lcom/google/crypto/tink/shaded/protobuf/o0;->v(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 88
    invoke-virtual {v8, v10, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(Ljava/lang/Object;II)V

    goto/16 :goto_6

    .line 89
    :pswitch_d
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v3

    const/4 v5, 0x0

    .line 90
    invoke-virtual {v0, v5}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 91
    invoke-virtual {v6}, LZ0/d;->u()I

    move-result v5

    .line 92
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    .line 93
    invoke-static {v3, v4, v10, v5}, Lcom/google/crypto/tink/shaded/protobuf/o0;->v(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 94
    invoke-virtual {v8, v10, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(Ljava/lang/Object;II)V

    goto/16 :goto_6

    .line 95
    :pswitch_e
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v3

    const/4 v5, 0x0

    .line 96
    invoke-virtual {v0, v5}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 97
    invoke-virtual {v6}, LZ0/d;->E()J

    move-result-wide v5

    .line 98
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    .line 99
    invoke-static {v3, v4, v10, v5}, Lcom/google/crypto/tink/shaded/protobuf/o0;->v(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 100
    invoke-virtual {v8, v10, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(Ljava/lang/Object;II)V

    goto/16 :goto_6

    .line 101
    :pswitch_f
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v3

    const/4 v5, 0x0

    .line 102
    invoke-virtual {v0, v5}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 103
    invoke-virtual {v6}, LZ0/d;->v()J

    move-result-wide v5

    .line 104
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    .line 105
    invoke-static {v3, v4, v10, v5}, Lcom/google/crypto/tink/shaded/protobuf/o0;->v(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 106
    invoke-virtual {v8, v10, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(Ljava/lang/Object;II)V

    goto/16 :goto_6

    .line 107
    :pswitch_10
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v3

    const/4 v5, 0x5

    .line 108
    invoke-virtual {v0, v5}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 109
    invoke-virtual {v6}, LZ0/d;->t()F

    move-result v5

    .line 110
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    .line 111
    invoke-static {v3, v4, v10, v5}, Lcom/google/crypto/tink/shaded/protobuf/o0;->v(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 112
    invoke-virtual {v8, v10, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(Ljava/lang/Object;II)V

    goto/16 :goto_6

    .line 113
    :pswitch_11
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v3

    const/4 v5, 0x1

    .line 114
    invoke-virtual {v0, v5}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 115
    invoke-virtual {v6}, LZ0/d;->p()D

    move-result-wide v5

    .line 116
    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v5

    .line 117
    invoke-static {v3, v4, v10, v5}, Lcom/google/crypto/tink/shaded/protobuf/o0;->v(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 118
    invoke-virtual {v8, v10, v1, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(Ljava/lang/Object;II)V

    goto/16 :goto_6

    .line 119
    :pswitch_12
    invoke-virtual {v8, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->o(I)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v8, v10, v2, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->x(Ljava/lang/Object;ILjava/lang/Object;)V
    :try_end_5
    .catch Lcom/google/crypto/tink/shaded/protobuf/B; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    const/16 v16, 0x0

    :try_start_6
    throw v16
    :try_end_6
    .catch Lcom/google/crypto/tink/shaded/protobuf/B; {:try_start_6 .. :try_end_6} :catch_3
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    :pswitch_13
    const/16 v16, 0x0

    .line 120
    :try_start_7
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v3

    .line 121
    invoke-virtual {v8, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    move-result-object v6
    :try_end_7
    .catch Lcom/google/crypto/tink/shaded/protobuf/B; {:try_start_7 .. :try_end_7} :catch_2
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    move-object/from16 v1, p0

    move-object/from16 v2, p2

    move-object/from16 v5, p3

    move-object v15, v7

    move-object/from16 v7, p4

    .line 122
    :try_start_8
    invoke-virtual/range {v1 .. v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->M(Ljava/lang/Object;JLandroidx/datastore/preferences/protobuf/j;Lcom/google/crypto/tink/shaded/protobuf/c0;Lcom/google/crypto/tink/shaded/protobuf/o;)V

    :goto_7
    move-object v7, v15

    goto/16 :goto_0

    :catchall_1
    move-exception v0

    move-object v7, v15

    goto/16 :goto_a

    :catch_1
    move-object v7, v15

    goto/16 :goto_8

    :catchall_2
    move-exception v0

    move-object v15, v7

    goto/16 :goto_a

    :catch_2
    move-object v15, v7

    goto/16 :goto_8

    :pswitch_14
    move-object v15, v7

    const/16 v16, 0x0

    .line 123
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v1

    invoke-virtual {v3, v1, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 124
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->H(Ljava/util/List;)V

    goto :goto_7

    :pswitch_15
    move-object v15, v7

    const/16 v16, 0x0

    .line 125
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v1

    invoke-virtual {v3, v1, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 126
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->F(Ljava/util/List;)V

    goto :goto_7

    :pswitch_16
    move-object v15, v7

    const/16 v16, 0x0

    .line 127
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v1

    invoke-virtual {v3, v1, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 128
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->D(Ljava/util/List;)V

    goto :goto_7

    :pswitch_17
    move-object v15, v7

    const/16 v16, 0x0

    .line 129
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v1

    invoke-virtual {v3, v1, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 130
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->B(Ljava/util/List;)V

    goto :goto_7

    :pswitch_18
    move-object v15, v7

    const/16 v16, 0x0

    .line 131
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v4

    invoke-virtual {v3, v4, v5, v10}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v3

    .line 132
    invoke-virtual {v0, v3}, Landroidx/datastore/preferences/protobuf/j;->o(Ljava/util/List;)V

    .line 133
    invoke-virtual {v8, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->n(I)V

    .line 134
    invoke-static {v10, v1, v3, v15, v9}, Lcom/google/crypto/tink/shaded/protobuf/d0;->z(Ljava/lang/Object;ILjava/util/List;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/g0;)Ljava/lang/Object;

    goto :goto_7

    :pswitch_19
    move-object v15, v7

    const/16 v16, 0x0

    .line 135
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v1

    invoke-virtual {v3, v1, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 136
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->L(Ljava/util/List;)V

    goto :goto_7

    :pswitch_1a
    move-object v15, v7

    const/16 v16, 0x0

    .line 137
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v1

    invoke-virtual {v3, v1, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 138
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->g(Ljava/util/List;)V

    goto :goto_7

    :pswitch_1b
    move-object v15, v7

    const/16 v16, 0x0

    .line 139
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v1

    invoke-virtual {v3, v1, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 140
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->r(Ljava/util/List;)V

    goto/16 :goto_7

    :pswitch_1c
    move-object v15, v7

    const/16 v16, 0x0

    .line 141
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v1

    invoke-virtual {v3, v1, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 142
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->t(Ljava/util/List;)V

    goto/16 :goto_7

    :pswitch_1d
    move-object v15, v7

    const/16 v16, 0x0

    .line 143
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v1

    invoke-virtual {v3, v1, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 144
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->x(Ljava/util/List;)V

    goto/16 :goto_7

    :pswitch_1e
    move-object v15, v7

    const/16 v16, 0x0

    .line 145
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v1

    invoke-virtual {v3, v1, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 146
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->N(Ljava/util/List;)V

    goto/16 :goto_7

    :pswitch_1f
    move-object v15, v7

    const/16 v16, 0x0

    .line 147
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v1

    invoke-virtual {v3, v1, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 148
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->z(Ljava/util/List;)V

    goto/16 :goto_7

    :pswitch_20
    move-object v15, v7

    const/16 v16, 0x0

    .line 149
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v1

    invoke-virtual {v3, v1, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 150
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->v(Ljava/util/List;)V

    goto/16 :goto_7

    :pswitch_21
    move-object v15, v7

    const/16 v16, 0x0

    .line 151
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v1

    invoke-virtual {v3, v1, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 152
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->m(Ljava/util/List;)V

    goto/16 :goto_7

    :pswitch_22
    move-object v15, v7

    const/16 v16, 0x0

    .line 153
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v1

    invoke-virtual {v3, v1, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 154
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->H(Ljava/util/List;)V

    goto/16 :goto_7

    :pswitch_23
    move-object v15, v7

    const/16 v16, 0x0

    .line 155
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v1

    invoke-virtual {v3, v1, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 156
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->F(Ljava/util/List;)V

    goto/16 :goto_7

    :pswitch_24
    move-object v15, v7

    const/16 v16, 0x0

    .line 157
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v1

    invoke-virtual {v3, v1, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 158
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->D(Ljava/util/List;)V

    goto/16 :goto_7

    :pswitch_25
    move-object v15, v7

    const/16 v16, 0x0

    .line 159
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v1

    invoke-virtual {v3, v1, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 160
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->B(Ljava/util/List;)V

    goto/16 :goto_7

    :pswitch_26
    move-object v15, v7

    const/16 v16, 0x0

    .line 161
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v4

    invoke-virtual {v3, v4, v5, v10}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v3

    .line 162
    invoke-virtual {v0, v3}, Landroidx/datastore/preferences/protobuf/j;->o(Ljava/util/List;)V

    .line 163
    invoke-virtual {v8, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->n(I)V

    .line 164
    invoke-static {v10, v1, v3, v15, v9}, Lcom/google/crypto/tink/shaded/protobuf/d0;->z(Ljava/lang/Object;ILjava/util/List;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/g0;)Ljava/lang/Object;

    goto/16 :goto_7

    :pswitch_27
    move-object v15, v7

    const/16 v16, 0x0

    .line 165
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v1

    invoke-virtual {v3, v1, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 166
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->L(Ljava/util/List;)V

    goto/16 :goto_7

    :pswitch_28
    move-object v15, v7

    const/16 v16, 0x0

    .line 167
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v1

    invoke-virtual {v3, v1, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 168
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->k(Ljava/util/List;)V

    goto/16 :goto_7

    :pswitch_29
    move-object v15, v7

    const/16 v16, 0x0

    .line 169
    invoke-virtual {v8, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    move-result-object v5

    move-object/from16 v1, p0

    move-object/from16 v2, p2

    move v3, v4

    move-object/from16 v4, p3

    move-object/from16 v6, p4

    .line 170
    invoke-virtual/range {v1 .. v6}, Lcom/google/crypto/tink/shaded/protobuf/T;->N(Ljava/lang/Object;ILandroidx/datastore/preferences/protobuf/j;Lcom/google/crypto/tink/shaded/protobuf/c0;Lcom/google/crypto/tink/shaded/protobuf/o;)V

    goto/16 :goto_7

    :pswitch_2a
    move-object v15, v7

    const/16 v16, 0x0

    .line 171
    invoke-virtual {v8, v4, v0, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->P(ILandroidx/datastore/preferences/protobuf/j;Ljava/lang/Object;)V

    goto/16 :goto_7

    :pswitch_2b
    move-object v15, v7

    const/16 v16, 0x0

    .line 172
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v1

    invoke-virtual {v3, v1, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 173
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->g(Ljava/util/List;)V

    goto/16 :goto_7

    :pswitch_2c
    move-object v15, v7

    const/16 v16, 0x0

    .line 174
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v1

    invoke-virtual {v3, v1, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 175
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->r(Ljava/util/List;)V

    goto/16 :goto_7

    :pswitch_2d
    move-object v15, v7

    const/16 v16, 0x0

    .line 176
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v1

    invoke-virtual {v3, v1, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 177
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->t(Ljava/util/List;)V

    goto/16 :goto_7

    :pswitch_2e
    move-object v15, v7

    const/16 v16, 0x0

    .line 178
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v1

    invoke-virtual {v3, v1, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 179
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->x(Ljava/util/List;)V

    goto/16 :goto_7

    :pswitch_2f
    move-object v15, v7

    const/16 v16, 0x0

    .line 180
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v1

    invoke-virtual {v3, v1, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 181
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->N(Ljava/util/List;)V

    goto/16 :goto_7

    :pswitch_30
    move-object v15, v7

    const/16 v16, 0x0

    .line 182
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v1

    invoke-virtual {v3, v1, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 183
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->z(Ljava/util/List;)V

    goto/16 :goto_7

    :pswitch_31
    move-object v15, v7

    const/16 v16, 0x0

    .line 184
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v1

    invoke-virtual {v3, v1, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 185
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->v(Ljava/util/List;)V

    goto/16 :goto_7

    :pswitch_32
    move-object v15, v7

    const/16 v16, 0x0

    .line 186
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v1

    invoke-virtual {v3, v1, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/I;->c(JLjava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 187
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->m(Ljava/util/List;)V
    :try_end_8
    .catch Lcom/google/crypto/tink/shaded/protobuf/B; {:try_start_8 .. :try_end_8} :catch_1
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    goto/16 :goto_7

    :pswitch_33
    const/16 v16, 0x0

    .line 188
    :try_start_9
    invoke-virtual {v8, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->A(ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/google/crypto/tink/shaded/protobuf/a;

    .line 189
    invoke-virtual {v8, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    move-result-object v3

    .line 190
    invoke-virtual {v0, v15}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 191
    invoke-virtual {v0, v1, v3, v11}, Landroidx/datastore/preferences/protobuf/j;->c(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/c0;Lcom/google/crypto/tink/shaded/protobuf/o;)V

    .line 192
    invoke-virtual {v8, v10, v2, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->U(Ljava/lang/Object;ILjava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_34
    const/16 v16, 0x0

    .line 193
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v3

    const/4 v1, 0x0

    .line 194
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 195
    invoke-virtual {v6}, LZ0/d;->z()J

    move-result-wide v5

    .line 196
    invoke-static {v10, v3, v4, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/o0;->u(Ljava/lang/Object;JJ)V

    .line 197
    invoke-virtual {v8, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_35
    const/16 v16, 0x0

    .line 198
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v3

    const/4 v1, 0x0

    .line 199
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 200
    invoke-virtual {v6}, LZ0/d;->y()I

    move-result v1

    .line 201
    invoke-static {v1, v3, v4, v10}, Lcom/google/crypto/tink/shaded/protobuf/o0;->t(IJLjava/lang/Object;)V

    .line 202
    invoke-virtual {v8, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_36
    const/16 v16, 0x0

    .line 203
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v3

    const/4 v1, 0x1

    .line 204
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 205
    invoke-virtual {v6}, LZ0/d;->x()J

    move-result-wide v5

    .line 206
    invoke-static {v10, v3, v4, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/o0;->u(Ljava/lang/Object;JJ)V

    .line 207
    invoke-virtual {v8, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_37
    const/16 v16, 0x0

    .line 208
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v3

    const/4 v1, 0x5

    .line 209
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 210
    invoke-virtual {v6}, LZ0/d;->w()I

    move-result v1

    .line 211
    invoke-static {v1, v3, v4, v10}, Lcom/google/crypto/tink/shaded/protobuf/o0;->t(IJLjava/lang/Object;)V

    .line 212
    invoke-virtual {v8, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_38
    const/4 v1, 0x0

    const/16 v16, 0x0

    .line 213
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 214
    invoke-virtual {v6}, LZ0/d;->q()I

    move-result v1

    .line 215
    invoke-virtual {v8, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->n(I)V

    .line 216
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v3

    invoke-static {v1, v3, v4, v10}, Lcom/google/crypto/tink/shaded/protobuf/o0;->t(IJLjava/lang/Object;)V

    .line 217
    invoke-virtual {v8, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_39
    const/16 v16, 0x0

    .line 218
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v3

    const/4 v1, 0x0

    .line 219
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 220
    invoke-virtual {v6}, LZ0/d;->D()I

    move-result v1

    .line 221
    invoke-static {v1, v3, v4, v10}, Lcom/google/crypto/tink/shaded/protobuf/o0;->t(IJLjava/lang/Object;)V

    .line 222
    invoke-virtual {v8, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_3a
    const/16 v16, 0x0

    .line 223
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v3

    invoke-virtual/range {p3 .. p3}, Landroidx/datastore/preferences/protobuf/j;->i()Lcom/google/crypto/tink/shaded/protobuf/i;

    move-result-object v1

    invoke-static {v3, v4, v10, v1}, Lcom/google/crypto/tink/shaded/protobuf/o0;->v(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 224
    invoke-virtual {v8, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_3b
    const/16 v16, 0x0

    .line 225
    invoke-virtual {v8, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->A(ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/google/crypto/tink/shaded/protobuf/a;

    .line 226
    invoke-virtual {v8, v2}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    move-result-object v3

    const/4 v4, 0x2

    .line 227
    invoke-virtual {v0, v4}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 228
    invoke-virtual {v0, v1, v3, v11}, Landroidx/datastore/preferences/protobuf/j;->e(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/c0;Lcom/google/crypto/tink/shaded/protobuf/o;)V

    .line 229
    invoke-virtual {v8, v10, v2, v1}, Lcom/google/crypto/tink/shaded/protobuf/T;->U(Ljava/lang/Object;ILjava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_3c
    const/16 v16, 0x0

    .line 230
    invoke-virtual {v8, v4, v0, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->O(ILandroidx/datastore/preferences/protobuf/j;Ljava/lang/Object;)V

    .line 231
    invoke-virtual {v8, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_3d
    const/16 v16, 0x0

    .line 232
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v3

    const/4 v1, 0x0

    .line 233
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 234
    invoke-virtual {v6}, LZ0/d;->m()Z

    move-result v1

    .line 235
    invoke-static {v10, v3, v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/o0;->n(Ljava/lang/Object;JZ)V

    .line 236
    invoke-virtual {v8, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_3e
    const/16 v16, 0x0

    .line 237
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v3

    const/4 v1, 0x5

    .line 238
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 239
    invoke-virtual {v6}, LZ0/d;->r()I

    move-result v1

    .line 240
    invoke-static {v1, v3, v4, v10}, Lcom/google/crypto/tink/shaded/protobuf/o0;->t(IJLjava/lang/Object;)V

    .line 241
    invoke-virtual {v8, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_3f
    const/16 v16, 0x0

    .line 242
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v3

    const/4 v1, 0x1

    .line 243
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 244
    invoke-virtual {v6}, LZ0/d;->s()J

    move-result-wide v5

    .line 245
    invoke-static {v10, v3, v4, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/o0;->u(Ljava/lang/Object;JJ)V

    .line 246
    invoke-virtual {v8, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_40
    const/16 v16, 0x0

    .line 247
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v3

    const/4 v1, 0x0

    .line 248
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 249
    invoke-virtual {v6}, LZ0/d;->u()I

    move-result v1

    .line 250
    invoke-static {v1, v3, v4, v10}, Lcom/google/crypto/tink/shaded/protobuf/o0;->t(IJLjava/lang/Object;)V

    .line 251
    invoke-virtual {v8, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_41
    const/16 v16, 0x0

    .line 252
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v3

    const/4 v1, 0x0

    .line 253
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 254
    invoke-virtual {v6}, LZ0/d;->E()J

    move-result-wide v5

    .line 255
    invoke-static {v10, v3, v4, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/o0;->u(Ljava/lang/Object;JJ)V

    .line 256
    invoke-virtual {v8, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_42
    const/16 v16, 0x0

    .line 257
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v3

    const/4 v1, 0x0

    .line 258
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 259
    invoke-virtual {v6}, LZ0/d;->v()J

    move-result-wide v5

    .line 260
    invoke-static {v10, v3, v4, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/o0;->u(Ljava/lang/Object;JJ)V

    .line 261
    invoke-virtual {v8, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_43
    const/16 v16, 0x0

    .line 262
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v3

    const/4 v1, 0x5

    .line 263
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 264
    invoke-virtual {v6}, LZ0/d;->t()F

    move-result v1

    .line 265
    invoke-static {v10, v3, v4, v1}, Lcom/google/crypto/tink/shaded/protobuf/o0;->s(Ljava/lang/Object;JF)V

    .line 266
    invoke-virtual {v8, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    goto/16 :goto_0

    :pswitch_44
    const/16 v16, 0x0

    .line 267
    invoke-static {v4}, Lcom/google/crypto/tink/shaded/protobuf/T;->E(I)J

    move-result-wide v3

    const/4 v1, 0x1

    .line 268
    invoke-virtual {v0, v1}, Landroidx/datastore/preferences/protobuf/j;->P(I)V

    .line 269
    invoke-virtual {v6}, LZ0/d;->p()D

    move-result-wide v5

    .line 270
    invoke-static {v10, v3, v4, v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/o0;->r(Ljava/lang/Object;JD)V

    .line 271
    invoke-virtual {v8, v2, v10}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V
    :try_end_9
    .catch Lcom/google/crypto/tink/shaded/protobuf/B; {:try_start_9 .. :try_end_9} :catch_3
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    goto/16 :goto_0

    .line 272
    :catch_3
    :goto_8
    :try_start_a
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-nez v7, :cond_e

    .line 273
    invoke-static/range {p2 .. p2}, Lcom/google/crypto/tink/shaded/protobuf/g0;->a(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/f0;

    move-result-object v1

    move-object v7, v1

    .line 274
    :cond_e
    invoke-static {v7, v0}, Lcom/google/crypto/tink/shaded/protobuf/g0;->c(Ljava/lang/Object;Landroidx/datastore/preferences/protobuf/j;)Z

    move-result v1
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    if-nez v1, :cond_0

    :goto_9
    if-ge v14, v13, :cond_f

    .line 275
    aget v0, v12, v14

    .line 276
    invoke-virtual {v8, v10, v0, v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->m(Ljava/lang/Object;ILjava/lang/Object;)V

    add-int/lit8 v14, v14, 0x1

    goto :goto_9

    :cond_f
    if-eqz v7, :cond_10

    .line 277
    move-object v0, v10

    check-cast v0, Lcom/google/crypto/tink/shaded/protobuf/w;

    iput-object v7, v0, Lcom/google/crypto/tink/shaded/protobuf/w;->unknownFields:Lcom/google/crypto/tink/shaded/protobuf/f0;

    :cond_10
    return-void

    :goto_a
    if-ge v14, v13, :cond_11

    .line 278
    aget v1, v12, v14

    .line 279
    invoke-virtual {v8, v10, v1, v7}, Lcom/google/crypto/tink/shaded/protobuf/T;->m(Ljava/lang/Object;ILjava/lang/Object;)V

    add-int/lit8 v14, v14, 0x1

    goto :goto_a

    :cond_11
    if-eqz v7, :cond_12

    .line 280
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 281
    move-object v1, v10

    check-cast v1, Lcom/google/crypto/tink/shaded/protobuf/w;

    iput-object v7, v1, Lcom/google/crypto/tink/shaded/protobuf/w;->unknownFields:Lcom/google/crypto/tink/shaded/protobuf/f0;

    .line 282
    :cond_12
    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final x(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 4

    .line 1
    invoke-virtual {p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->X(I)I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    const v0, 0xfffff

    .line 6
    .line 7
    .line 8
    and-int/2addr p2, v0

    .line 9
    int-to-long v0, p2

    .line 10
    sget-object p2, Lcom/google/crypto/tink/shaded/protobuf/o0;->c:Lcom/google/crypto/tink/shaded/protobuf/n0;

    .line 11
    .line 12
    invoke-virtual {p2, v0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/n0;->i(JLjava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    iget-object v2, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->n:Lcom/google/crypto/tink/shaded/protobuf/N;

    .line 17
    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    invoke-static {p2}, Lcom/google/crypto/tink/shaded/protobuf/N;->c(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_1

    .line 28
    .line 29
    sget-object v3, Lcom/google/crypto/tink/shaded/protobuf/M;->g:Lcom/google/crypto/tink/shaded/protobuf/M;

    .line 30
    .line 31
    invoke-virtual {v3}, Lcom/google/crypto/tink/shaded/protobuf/M;->c()Lcom/google/crypto/tink/shaded/protobuf/M;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-static {v3, p2}, Lcom/google/crypto/tink/shaded/protobuf/N;->d(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/M;

    .line 36
    .line 37
    .line 38
    invoke-static {v0, v1, p1, v3}, Lcom/google/crypto/tink/shaded/protobuf/o0;->v(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    move-object p2, v3

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    sget-object p2, Lcom/google/crypto/tink/shaded/protobuf/M;->g:Lcom/google/crypto/tink/shaded/protobuf/M;

    .line 47
    .line 48
    invoke-virtual {p2}, Lcom/google/crypto/tink/shaded/protobuf/M;->c()Lcom/google/crypto/tink/shaded/protobuf/M;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-static {v0, v1, p1, p2}, Lcom/google/crypto/tink/shaded/protobuf/o0;->v(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    :goto_0
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    check-cast p2, Lcom/google/crypto/tink/shaded/protobuf/M;

    .line 59
    .line 60
    invoke-static {p3}, LA2/h;->o(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    const/4 p1, 0x0

    .line 64
    throw p1
.end method

.method public final y(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 5

    .line 1
    invoke-virtual {p0, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->X(I)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const v1, 0xfffff

    .line 13
    .line 14
    .line 15
    and-int/2addr v0, v1

    .line 16
    int-to-long v0, v0

    .line 17
    sget-object v2, Lcom/google/crypto/tink/shaded/protobuf/T;->p:Lsun/misc/Unsafe;

    .line 18
    .line 19
    invoke-virtual {v2, p3, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    if-eqz v3, :cond_4

    .line 24
    .line 25
    invoke-virtual {p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 26
    .line 27
    .line 28
    move-result-object p3

    .line 29
    invoke-virtual {p0, p2, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->s(ILjava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-nez v4, :cond_2

    .line 34
    .line 35
    invoke-static {v3}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-nez v4, :cond_1

    .line 40
    .line 41
    invoke-virtual {v2, p1, v0, v1, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-interface {p3}, Lcom/google/crypto/tink/shaded/protobuf/c0;->c()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    invoke-interface {p3, v4, v3}, Lcom/google/crypto/tink/shaded/protobuf/c0;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v2, p1, v0, v1, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :goto_0
    invoke-virtual {p0, p2, p1}, Lcom/google/crypto/tink/shaded/protobuf/T;->R(ILjava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_2
    invoke-virtual {v2, p1, v0, v1}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-static {p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    if-nez v4, :cond_3

    .line 68
    .line 69
    invoke-interface {p3}, Lcom/google/crypto/tink/shaded/protobuf/c0;->c()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    invoke-interface {p3, v4, p2}, Lcom/google/crypto/tink/shaded/protobuf/c0;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2, p1, v0, v1, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    move-object p2, v4

    .line 80
    :cond_3
    invoke-interface {p3, p2, v3}, Lcom/google/crypto/tink/shaded/protobuf/c0;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 85
    .line 86
    new-instance v0, Ljava/lang/StringBuilder;

    .line 87
    .line 88
    const-string v1, "Source subfield "

    .line 89
    .line 90
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 94
    .line 95
    aget p2, v1, p2

    .line 96
    .line 97
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    const-string p2, " is present but null: "

    .line 101
    .line 102
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    throw p1
.end method

.method public final z(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/T;->a:[I

    .line 2
    .line 3
    aget v1, v0, p2

    .line 4
    .line 5
    invoke-virtual {p0, p3, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->X(I)I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const v3, 0xfffff

    .line 17
    .line 18
    .line 19
    and-int/2addr v2, v3

    .line 20
    int-to-long v2, v2

    .line 21
    sget-object v4, Lcom/google/crypto/tink/shaded/protobuf/T;->p:Lsun/misc/Unsafe;

    .line 22
    .line 23
    invoke-virtual {v4, p3, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    if-eqz v5, :cond_4

    .line 28
    .line 29
    invoke-virtual {p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->p(I)Lcom/google/crypto/tink/shaded/protobuf/c0;

    .line 30
    .line 31
    .line 32
    move-result-object p3

    .line 33
    invoke-virtual {p0, p1, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->u(Ljava/lang/Object;II)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_2

    .line 38
    .line 39
    invoke-static {v5}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_1

    .line 44
    .line 45
    invoke-virtual {v4, p1, v2, v3, v5}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    invoke-interface {p3}, Lcom/google/crypto/tink/shaded/protobuf/c0;->c()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-interface {p3, v0, v5}, Lcom/google/crypto/tink/shaded/protobuf/c0;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v4, p1, v2, v3, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :goto_0
    invoke-virtual {p0, p1, v1, p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->S(Ljava/lang/Object;II)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_2
    invoke-virtual {v4, p1, v2, v3}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    invoke-static {p2}, Lcom/google/crypto/tink/shaded/protobuf/T;->t(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-nez v0, :cond_3

    .line 72
    .line 73
    invoke-interface {p3}, Lcom/google/crypto/tink/shaded/protobuf/c0;->c()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-interface {p3, v0, p2}, Lcom/google/crypto/tink/shaded/protobuf/c0;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v4, p1, v2, v3, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    move-object p2, v0

    .line 84
    :cond_3
    invoke-interface {p3, p2, v5}, Lcom/google/crypto/tink/shaded/protobuf/c0;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 89
    .line 90
    new-instance v1, Ljava/lang/StringBuilder;

    .line 91
    .line 92
    const-string v2, "Source subfield "

    .line 93
    .line 94
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    aget p2, v0, p2

    .line 98
    .line 99
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    const-string p2, " is present but null: "

    .line 103
    .line 104
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p2

    .line 114
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    throw p1
.end method
