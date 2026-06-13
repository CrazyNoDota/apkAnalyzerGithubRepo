.class public final Lcom/google/android/gms/internal/play_billing/Y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Map;
.implements Ljava/io/Serializable;


# static fields
.field public static final l:Lcom/google/android/gms/internal/play_billing/Y;


# instance fields
.field public transient f:Lcom/google/android/gms/internal/play_billing/V;

.field public transient g:Lcom/google/android/gms/internal/play_billing/W;

.field public transient h:Lcom/google/android/gms/internal/play_billing/X;

.field public final transient i:Ljava/lang/Object;

.field public final transient j:[Ljava/lang/Object;

.field public final transient k:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/google/android/gms/internal/play_billing/Y;

    const/4 v1, 0x0

    new-array v2, v1, [Ljava/lang/Object;

    const/4 v3, 0x0

    invoke-direct {v0, v3, v2, v1}, Lcom/google/android/gms/internal/play_billing/Y;-><init>(Ljava/lang/Object;[Ljava/lang/Object;I)V

    sput-object v0, Lcom/google/android/gms/internal/play_billing/Y;->l:Lcom/google/android/gms/internal/play_billing/Y;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;[Ljava/lang/Object;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/gms/internal/play_billing/Y;->i:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/android/gms/internal/play_billing/Y;->j:[Ljava/lang/Object;

    .line 7
    .line 8
    iput p3, p0, Lcom/google/android/gms/internal/play_billing/Y;->k:I

    .line 9
    .line 10
    return-void
.end method

.method public static a(I[Ljava/lang/Object;LE1/b;)Lcom/google/android/gms/internal/play_billing/Y;
    .locals 16

    .line 1
    move/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lcom/google/android/gms/internal/play_billing/Y;->l:Lcom/google/android/gms/internal/play_billing/Y;

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v3, 0x1

    .line 13
    const/4 v4, 0x0

    .line 14
    const/4 v5, 0x0

    .line 15
    if-ne v0, v3, :cond_1

    .line 16
    .line 17
    aget-object v0, v1, v5

    .line 18
    .line 19
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    aget-object v0, v1, v3

    .line 23
    .line 24
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    new-instance v0, Lcom/google/android/gms/internal/play_billing/Y;

    .line 28
    .line 29
    invoke-direct {v0, v4, v1, v3}, Lcom/google/android/gms/internal/play_billing/Y;-><init>(Ljava/lang/Object;[Ljava/lang/Object;I)V

    .line 30
    .line 31
    .line 32
    return-object v0

    .line 33
    :cond_1
    array-length v6, v1

    .line 34
    shr-int/2addr v6, v3

    .line 35
    invoke-static {v0, v6}, Lcom/google/android/gms/internal/play_billing/f1;->t(II)V

    .line 36
    .line 37
    .line 38
    invoke-static/range {p0 .. p0}, Lcom/google/android/gms/internal/play_billing/I;->m(I)I

    .line 39
    .line 40
    .line 41
    move-result v6

    .line 42
    if-ne v0, v3, :cond_2

    .line 43
    .line 44
    aget-object v0, v1, v5

    .line 45
    .line 46
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    aget-object v0, v1, v3

    .line 50
    .line 51
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move v0, v3

    .line 55
    move v7, v0

    .line 56
    const/4 v3, 0x2

    .line 57
    goto/16 :goto_d

    .line 58
    .line 59
    :cond_2
    add-int/lit8 v8, v6, -0x1

    .line 60
    .line 61
    const/4 v9, -0x1

    .line 62
    const/16 v10, 0x80

    .line 63
    .line 64
    const/4 v11, 0x3

    .line 65
    if-gt v6, v10, :cond_8

    .line 66
    .line 67
    new-array v6, v6, [B

    .line 68
    .line 69
    invoke-static {v6, v9}, Ljava/util/Arrays;->fill([BB)V

    .line 70
    .line 71
    .line 72
    move v9, v5

    .line 73
    move v10, v9

    .line 74
    :goto_0
    if-ge v9, v0, :cond_6

    .line 75
    .line 76
    add-int v12, v10, v10

    .line 77
    .line 78
    add-int v13, v9, v9

    .line 79
    .line 80
    aget-object v14, v1, v13

    .line 81
    .line 82
    invoke-static {v14}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    xor-int/2addr v13, v3

    .line 86
    aget-object v13, v1, v13

    .line 87
    .line 88
    invoke-static {v13}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v14}, Ljava/lang/Object;->hashCode()I

    .line 92
    .line 93
    .line 94
    move-result v15

    .line 95
    invoke-static {v15}, Lcom/google/android/gms/internal/play_billing/f1;->b(I)I

    .line 96
    .line 97
    .line 98
    move-result v15

    .line 99
    :goto_1
    and-int/2addr v15, v8

    .line 100
    aget-byte v7, v6, v15

    .line 101
    .line 102
    const/16 v3, 0xff

    .line 103
    .line 104
    and-int/2addr v7, v3

    .line 105
    if-ne v7, v3, :cond_4

    .line 106
    .line 107
    int-to-byte v3, v12

    .line 108
    aput-byte v3, v6, v15

    .line 109
    .line 110
    if-ge v10, v9, :cond_3

    .line 111
    .line 112
    aput-object v14, v1, v12

    .line 113
    .line 114
    xor-int/lit8 v3, v12, 0x1

    .line 115
    .line 116
    aput-object v13, v1, v3

    .line 117
    .line 118
    :cond_3
    add-int/lit8 v10, v10, 0x1

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_4
    aget-object v3, v1, v7

    .line 122
    .line 123
    invoke-virtual {v14, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v3

    .line 127
    if-eqz v3, :cond_5

    .line 128
    .line 129
    xor-int/lit8 v3, v7, 0x1

    .line 130
    .line 131
    new-instance v4, Lcom/google/android/gms/internal/play_billing/E;

    .line 132
    .line 133
    aget-object v7, v1, v3

    .line 134
    .line 135
    invoke-static {v7}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    invoke-direct {v4, v14, v13, v7}, Lcom/google/android/gms/internal/play_billing/E;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    aput-object v13, v1, v3

    .line 142
    .line 143
    :goto_2
    add-int/lit8 v9, v9, 0x1

    .line 144
    .line 145
    const/4 v3, 0x1

    .line 146
    goto :goto_0

    .line 147
    :cond_5
    add-int/lit8 v15, v15, 0x1

    .line 148
    .line 149
    const/4 v3, 0x1

    .line 150
    goto :goto_1

    .line 151
    :cond_6
    if-ne v10, v0, :cond_7

    .line 152
    .line 153
    move-object v4, v6

    .line 154
    :goto_3
    const/4 v3, 0x2

    .line 155
    :goto_4
    const/4 v7, 0x1

    .line 156
    goto/16 :goto_d

    .line 157
    .line 158
    :cond_7
    new-array v3, v11, [Ljava/lang/Object;

    .line 159
    .line 160
    aput-object v6, v3, v5

    .line 161
    .line 162
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 163
    .line 164
    .line 165
    move-result-object v6

    .line 166
    const/4 v7, 0x1

    .line 167
    aput-object v6, v3, v7

    .line 168
    .line 169
    const/4 v6, 0x2

    .line 170
    aput-object v4, v3, v6

    .line 171
    .line 172
    move-object v4, v3

    .line 173
    move v3, v6

    .line 174
    goto :goto_4

    .line 175
    :cond_8
    const v3, 0x8000

    .line 176
    .line 177
    .line 178
    if-gt v6, v3, :cond_e

    .line 179
    .line 180
    new-array v3, v6, [S

    .line 181
    .line 182
    invoke-static {v3, v9}, Ljava/util/Arrays;->fill([SS)V

    .line 183
    .line 184
    .line 185
    move v6, v5

    .line 186
    move v7, v6

    .line 187
    :goto_5
    if-ge v6, v0, :cond_c

    .line 188
    .line 189
    add-int v9, v7, v7

    .line 190
    .line 191
    add-int v10, v6, v6

    .line 192
    .line 193
    aget-object v12, v1, v10

    .line 194
    .line 195
    invoke-static {v12}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    const/4 v13, 0x1

    .line 199
    xor-int/2addr v10, v13

    .line 200
    aget-object v10, v1, v10

    .line 201
    .line 202
    invoke-static {v10}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    invoke-virtual {v12}, Ljava/lang/Object;->hashCode()I

    .line 206
    .line 207
    .line 208
    move-result v13

    .line 209
    invoke-static {v13}, Lcom/google/android/gms/internal/play_billing/f1;->b(I)I

    .line 210
    .line 211
    .line 212
    move-result v13

    .line 213
    :goto_6
    and-int/2addr v13, v8

    .line 214
    aget-short v14, v3, v13

    .line 215
    .line 216
    int-to-char v14, v14

    .line 217
    const v15, 0xffff

    .line 218
    .line 219
    .line 220
    if-ne v14, v15, :cond_a

    .line 221
    .line 222
    int-to-short v14, v9

    .line 223
    aput-short v14, v3, v13

    .line 224
    .line 225
    if-ge v7, v6, :cond_9

    .line 226
    .line 227
    aput-object v12, v1, v9

    .line 228
    .line 229
    xor-int/lit8 v9, v9, 0x1

    .line 230
    .line 231
    aput-object v10, v1, v9

    .line 232
    .line 233
    :cond_9
    add-int/lit8 v7, v7, 0x1

    .line 234
    .line 235
    goto :goto_7

    .line 236
    :cond_a
    aget-object v15, v1, v14

    .line 237
    .line 238
    invoke-virtual {v12, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-result v15

    .line 242
    if-eqz v15, :cond_b

    .line 243
    .line 244
    xor-int/lit8 v4, v14, 0x1

    .line 245
    .line 246
    new-instance v9, Lcom/google/android/gms/internal/play_billing/E;

    .line 247
    .line 248
    aget-object v13, v1, v4

    .line 249
    .line 250
    invoke-static {v13}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    invoke-direct {v9, v12, v10, v13}, Lcom/google/android/gms/internal/play_billing/E;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 254
    .line 255
    .line 256
    aput-object v10, v1, v4

    .line 257
    .line 258
    move-object v4, v9

    .line 259
    :goto_7
    add-int/lit8 v6, v6, 0x1

    .line 260
    .line 261
    goto :goto_5

    .line 262
    :cond_b
    add-int/lit8 v13, v13, 0x1

    .line 263
    .line 264
    goto :goto_6

    .line 265
    :cond_c
    if-ne v7, v0, :cond_d

    .line 266
    .line 267
    :goto_8
    move-object v4, v3

    .line 268
    goto :goto_3

    .line 269
    :cond_d
    new-array v6, v11, [Ljava/lang/Object;

    .line 270
    .line 271
    aput-object v3, v6, v5

    .line 272
    .line 273
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 274
    .line 275
    .line 276
    move-result-object v3

    .line 277
    const/4 v7, 0x1

    .line 278
    aput-object v3, v6, v7

    .line 279
    .line 280
    const/4 v3, 0x2

    .line 281
    aput-object v4, v6, v3

    .line 282
    .line 283
    :goto_9
    move-object v4, v6

    .line 284
    goto :goto_d

    .line 285
    :cond_e
    const/4 v7, 0x1

    .line 286
    new-array v3, v6, [I

    .line 287
    .line 288
    invoke-static {v3, v9}, Ljava/util/Arrays;->fill([II)V

    .line 289
    .line 290
    .line 291
    move v6, v5

    .line 292
    move v10, v6

    .line 293
    :goto_a
    if-ge v6, v0, :cond_12

    .line 294
    .line 295
    add-int v12, v10, v10

    .line 296
    .line 297
    add-int v13, v6, v6

    .line 298
    .line 299
    aget-object v14, v1, v13

    .line 300
    .line 301
    invoke-static {v14}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    xor-int/2addr v13, v7

    .line 305
    aget-object v7, v1, v13

    .line 306
    .line 307
    invoke-static {v7}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 308
    .line 309
    .line 310
    invoke-virtual {v14}, Ljava/lang/Object;->hashCode()I

    .line 311
    .line 312
    .line 313
    move-result v13

    .line 314
    invoke-static {v13}, Lcom/google/android/gms/internal/play_billing/f1;->b(I)I

    .line 315
    .line 316
    .line 317
    move-result v13

    .line 318
    :goto_b
    and-int/2addr v13, v8

    .line 319
    aget v15, v3, v13

    .line 320
    .line 321
    if-ne v15, v9, :cond_10

    .line 322
    .line 323
    aput v12, v3, v13

    .line 324
    .line 325
    if-ge v10, v6, :cond_f

    .line 326
    .line 327
    aput-object v14, v1, v12

    .line 328
    .line 329
    xor-int/lit8 v12, v12, 0x1

    .line 330
    .line 331
    aput-object v7, v1, v12

    .line 332
    .line 333
    :cond_f
    add-int/lit8 v10, v10, 0x1

    .line 334
    .line 335
    goto :goto_c

    .line 336
    :cond_10
    aget-object v9, v1, v15

    .line 337
    .line 338
    invoke-virtual {v14, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 339
    .line 340
    .line 341
    move-result v9

    .line 342
    if-eqz v9, :cond_11

    .line 343
    .line 344
    xor-int/lit8 v4, v15, 0x1

    .line 345
    .line 346
    new-instance v9, Lcom/google/android/gms/internal/play_billing/E;

    .line 347
    .line 348
    aget-object v12, v1, v4

    .line 349
    .line 350
    invoke-static {v12}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    invoke-direct {v9, v14, v7, v12}, Lcom/google/android/gms/internal/play_billing/E;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 354
    .line 355
    .line 356
    aput-object v7, v1, v4

    .line 357
    .line 358
    move-object v4, v9

    .line 359
    :goto_c
    add-int/lit8 v6, v6, 0x1

    .line 360
    .line 361
    const/4 v7, 0x1

    .line 362
    const/4 v9, -0x1

    .line 363
    goto :goto_a

    .line 364
    :cond_11
    add-int/lit8 v13, v13, 0x1

    .line 365
    .line 366
    const/4 v9, -0x1

    .line 367
    goto :goto_b

    .line 368
    :cond_12
    if-ne v10, v0, :cond_13

    .line 369
    .line 370
    goto :goto_8

    .line 371
    :cond_13
    new-array v6, v11, [Ljava/lang/Object;

    .line 372
    .line 373
    aput-object v3, v6, v5

    .line 374
    .line 375
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 376
    .line 377
    .line 378
    move-result-object v3

    .line 379
    const/4 v7, 0x1

    .line 380
    aput-object v3, v6, v7

    .line 381
    .line 382
    const/4 v3, 0x2

    .line 383
    aput-object v4, v6, v3

    .line 384
    .line 385
    goto :goto_9

    .line 386
    :goto_d
    instance-of v6, v4, [Ljava/lang/Object;

    .line 387
    .line 388
    if-eqz v6, :cond_15

    .line 389
    .line 390
    check-cast v4, [Ljava/lang/Object;

    .line 391
    .line 392
    aget-object v0, v4, v3

    .line 393
    .line 394
    check-cast v0, Lcom/google/android/gms/internal/play_billing/E;

    .line 395
    .line 396
    if-eqz v2, :cond_14

    .line 397
    .line 398
    iput-object v0, v2, LE1/b;->c:Ljava/lang/Object;

    .line 399
    .line 400
    aget-object v0, v4, v5

    .line 401
    .line 402
    aget-object v2, v4, v7

    .line 403
    .line 404
    check-cast v2, Ljava/lang/Integer;

    .line 405
    .line 406
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 407
    .line 408
    .line 409
    move-result v2

    .line 410
    add-int v3, v2, v2

    .line 411
    .line 412
    invoke-static {v1, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 413
    .line 414
    .line 415
    move-result-object v1

    .line 416
    move-object v4, v0

    .line 417
    move v0, v2

    .line 418
    goto :goto_e

    .line 419
    :cond_14
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/E;->a()Ljava/lang/IllegalArgumentException;

    .line 420
    .line 421
    .line 422
    move-result-object v0

    .line 423
    throw v0

    .line 424
    :cond_15
    :goto_e
    new-instance v2, Lcom/google/android/gms/internal/play_billing/Y;

    .line 425
    .line 426
    invoke-direct {v2, v4, v1, v0}, Lcom/google/android/gms/internal/play_billing/Y;-><init>(Ljava/lang/Object;[Ljava/lang/Object;I)V

    .line 427
    .line 428
    .line 429
    return-object v2
.end method


# virtual methods
.method public final clear()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public final containsKey(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/Y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    return p1

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    return p1
.end method

.method public final containsValue(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/Y;->h:Lcom/google/android/gms/internal/play_billing/X;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/android/gms/internal/play_billing/X;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/google/android/gms/internal/play_billing/Y;->j:[Ljava/lang/Object;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    iget v3, p0, Lcom/google/android/gms/internal/play_billing/Y;->k:I

    .line 11
    .line 12
    invoke-direct {v0, v1, v2, v3}, Lcom/google/android/gms/internal/play_billing/X;-><init>([Ljava/lang/Object;II)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/google/android/gms/internal/play_billing/Y;->h:Lcom/google/android/gms/internal/play_billing/X;

    .line 16
    .line 17
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/play_billing/D;->contains(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public final entrySet()Ljava/util/Set;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/Y;->f:Lcom/google/android/gms/internal/play_billing/V;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/android/gms/internal/play_billing/V;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/google/android/gms/internal/play_billing/Y;->j:[Ljava/lang/Object;

    .line 8
    .line 9
    iget v2, p0, Lcom/google/android/gms/internal/play_billing/Y;->k:I

    .line 10
    .line 11
    invoke-direct {v0, p0, v1, v2}, Lcom/google/android/gms/internal/play_billing/V;-><init>(Lcom/google/android/gms/internal/play_billing/Y;[Ljava/lang/Object;I)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/google/android/gms/internal/play_billing/Y;->f:Lcom/google/android/gms/internal/play_billing/V;

    .line 15
    .line 16
    :cond_0
    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    instance-of v0, p1, Ljava/util/Map;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    :goto_0
    return p1

    .line 11
    :cond_1
    check-cast p1, Ljava/util/Map;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/Y;->entrySet()Ljava/util/Set;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    return p1
.end method

.method public final get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_1

    .line 3
    .line 4
    :cond_0
    :goto_0
    move-object p1, v0

    .line 5
    goto/16 :goto_4

    .line 6
    .line 7
    :cond_1
    const/4 v1, 0x1

    .line 8
    iget v2, p0, Lcom/google/android/gms/internal/play_billing/Y;->k:I

    .line 9
    .line 10
    iget-object v3, p0, Lcom/google/android/gms/internal/play_billing/Y;->j:[Ljava/lang/Object;

    .line 11
    .line 12
    if-ne v2, v1, :cond_2

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    aget-object v2, v3, v2

    .line 16
    .line 17
    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    aget-object p1, v3, v1

    .line 27
    .line 28
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    goto/16 :goto_4

    .line 32
    .line 33
    :cond_2
    iget-object v2, p0, Lcom/google/android/gms/internal/play_billing/Y;->i:Ljava/lang/Object;

    .line 34
    .line 35
    if-nez v2, :cond_3

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_3
    instance-of v4, v2, [B

    .line 39
    .line 40
    const/4 v5, -0x1

    .line 41
    if-eqz v4, :cond_6

    .line 42
    .line 43
    move-object v4, v2

    .line 44
    check-cast v4, [B

    .line 45
    .line 46
    array-length v2, v4

    .line 47
    add-int/lit8 v6, v2, -0x1

    .line 48
    .line 49
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/f1;->b(I)I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    :goto_1
    and-int/2addr v2, v6

    .line 58
    aget-byte v5, v4, v2

    .line 59
    .line 60
    const/16 v7, 0xff

    .line 61
    .line 62
    and-int/2addr v5, v7

    .line 63
    if-ne v5, v7, :cond_4

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_4
    aget-object v7, v3, v5

    .line 67
    .line 68
    invoke-virtual {p1, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v7

    .line 72
    if-eqz v7, :cond_5

    .line 73
    .line 74
    xor-int/lit8 p1, v5, 0x1

    .line 75
    .line 76
    aget-object p1, v3, p1

    .line 77
    .line 78
    goto :goto_4

    .line 79
    :cond_5
    add-int/lit8 v2, v2, 0x1

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_6
    instance-of v4, v2, [S

    .line 83
    .line 84
    if-eqz v4, :cond_9

    .line 85
    .line 86
    move-object v4, v2

    .line 87
    check-cast v4, [S

    .line 88
    .line 89
    array-length v2, v4

    .line 90
    add-int/lit8 v6, v2, -0x1

    .line 91
    .line 92
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    invoke-static {v2}, Lcom/google/android/gms/internal/play_billing/f1;->b(I)I

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    :goto_2
    and-int/2addr v2, v6

    .line 101
    aget-short v5, v4, v2

    .line 102
    .line 103
    int-to-char v5, v5

    .line 104
    const v7, 0xffff

    .line 105
    .line 106
    .line 107
    if-ne v5, v7, :cond_7

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_7
    aget-object v7, v3, v5

    .line 111
    .line 112
    invoke-virtual {p1, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v7

    .line 116
    if-eqz v7, :cond_8

    .line 117
    .line 118
    xor-int/lit8 p1, v5, 0x1

    .line 119
    .line 120
    aget-object p1, v3, p1

    .line 121
    .line 122
    goto :goto_4

    .line 123
    :cond_8
    add-int/lit8 v2, v2, 0x1

    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_9
    check-cast v2, [I

    .line 127
    .line 128
    array-length v4, v2

    .line 129
    add-int/2addr v4, v5

    .line 130
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 131
    .line 132
    .line 133
    move-result v6

    .line 134
    invoke-static {v6}, Lcom/google/android/gms/internal/play_billing/f1;->b(I)I

    .line 135
    .line 136
    .line 137
    move-result v6

    .line 138
    :goto_3
    and-int/2addr v6, v4

    .line 139
    aget v7, v2, v6

    .line 140
    .line 141
    if-ne v7, v5, :cond_a

    .line 142
    .line 143
    goto/16 :goto_0

    .line 144
    .line 145
    :cond_a
    aget-object v8, v3, v7

    .line 146
    .line 147
    invoke-virtual {p1, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v8

    .line 151
    if-eqz v8, :cond_c

    .line 152
    .line 153
    xor-int/lit8 p1, v7, 0x1

    .line 154
    .line 155
    aget-object p1, v3, p1

    .line 156
    .line 157
    :goto_4
    if-nez p1, :cond_b

    .line 158
    .line 159
    return-object v0

    .line 160
    :cond_b
    return-object p1

    .line 161
    :cond_c
    add-int/lit8 v6, v6, 0x1

    .line 162
    .line 163
    goto :goto_3
.end method

.method public final getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/play_billing/Y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    return-object p2
.end method

.method public final hashCode()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/Y;->f:Lcom/google/android/gms/internal/play_billing/V;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/android/gms/internal/play_billing/V;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/google/android/gms/internal/play_billing/Y;->j:[Ljava/lang/Object;

    .line 8
    .line 9
    iget v2, p0, Lcom/google/android/gms/internal/play_billing/Y;->k:I

    .line 10
    .line 11
    invoke-direct {v0, p0, v1, v2}, Lcom/google/android/gms/internal/play_billing/V;-><init>(Lcom/google/android/gms/internal/play_billing/Y;[Ljava/lang/Object;I)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/google/android/gms/internal/play_billing/Y;->f:Lcom/google/android/gms/internal/play_billing/V;

    .line 15
    .line 16
    :cond_0
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const/4 v1, 0x0

    .line 21
    move v2, v1

    .line 22
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-eqz v3, :cond_2

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    if-eqz v3, :cond_1

    .line 33
    .line 34
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move v3, v1

    .line 40
    :goto_1
    add-int/2addr v2, v3

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    return v2
.end method

.method public final isEmpty()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/Y;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public final keySet()Ljava/util/Set;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/Y;->g:Lcom/google/android/gms/internal/play_billing/W;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/android/gms/internal/play_billing/X;

    .line 6
    .line 7
    iget v1, p0, Lcom/google/android/gms/internal/play_billing/Y;->k:I

    .line 8
    .line 9
    iget-object v2, p0, Lcom/google/android/gms/internal/play_billing/Y;->j:[Ljava/lang/Object;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-direct {v0, v2, v3, v1}, Lcom/google/android/gms/internal/play_billing/X;-><init>([Ljava/lang/Object;II)V

    .line 13
    .line 14
    .line 15
    new-instance v1, Lcom/google/android/gms/internal/play_billing/W;

    .line 16
    .line 17
    invoke-direct {v1, p0, v0}, Lcom/google/android/gms/internal/play_billing/W;-><init>(Lcom/google/android/gms/internal/play_billing/Y;Lcom/google/android/gms/internal/play_billing/X;)V

    .line 18
    .line 19
    .line 20
    iput-object v1, p0, Lcom/google/android/gms/internal/play_billing/Y;->g:Lcom/google/android/gms/internal/play_billing/W;

    .line 21
    .line 22
    return-object v1

    .line 23
    :cond_0
    return-object v0
.end method

.method public final put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p1
.end method

.method public final putAll(Ljava/util/Map;)V
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p1
.end method

.method public final remove(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p1
.end method

.method public final size()I
    .locals 1

    iget v0, p0, Lcom/google/android/gms/internal/play_billing/Y;->k:I

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    .line 1
    const-string v0, "size"

    .line 2
    .line 3
    iget v1, p0, Lcom/google/android/gms/internal/play_billing/Y;->k:I

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/f1;->j(Ljava/lang/String;I)V

    .line 6
    .line 7
    .line 8
    int-to-long v0, v1

    .line 9
    const-wide/16 v2, 0x8

    .line 10
    .line 11
    mul-long/2addr v0, v2

    .line 12
    new-instance v2, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    const-wide/32 v3, 0x40000000

    .line 15
    .line 16
    .line 17
    invoke-static {v0, v1, v3, v4}, Ljava/lang/Math;->min(JJ)J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    long-to-int v0, v0

    .line 22
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 23
    .line 24
    .line 25
    const/16 v0, 0x7b

    .line 26
    .line 27
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/Y;->entrySet()Ljava/util/Set;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Lcom/google/android/gms/internal/play_billing/V;

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/V;->iterator()Ljava/util/Iterator;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const/4 v1, 0x1

    .line 41
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_1

    .line 46
    .line 47
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    check-cast v3, Ljava/util/Map$Entry;

    .line 52
    .line 53
    if-nez v1, :cond_0

    .line 54
    .line 55
    const-string v1, ", "

    .line 56
    .line 57
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    :cond_0
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const/16 v1, 0x3d

    .line 68
    .line 69
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    const/4 v1, 0x0

    .line 80
    goto :goto_0

    .line 81
    :cond_1
    const/16 v0, 0x7d

    .line 82
    .line 83
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    return-object v0
.end method

.method public final values()Ljava/util/Collection;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/Y;->h:Lcom/google/android/gms/internal/play_billing/X;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/android/gms/internal/play_billing/X;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/google/android/gms/internal/play_billing/Y;->j:[Ljava/lang/Object;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    iget v3, p0, Lcom/google/android/gms/internal/play_billing/Y;->k:I

    .line 11
    .line 12
    invoke-direct {v0, v1, v2, v3}, Lcom/google/android/gms/internal/play_billing/X;-><init>([Ljava/lang/Object;II)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/google/android/gms/internal/play_billing/Y;->h:Lcom/google/android/gms/internal/play_billing/X;

    .line 16
    .line 17
    :cond_0
    return-object v0
.end method
