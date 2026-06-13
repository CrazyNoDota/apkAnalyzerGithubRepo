.class public final Lio/flutter/view/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LS1/j;
.implements LS1/k;


# instance fields
.field public final synthetic a:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lio/flutter/view/a;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/nio/ByteBuffer;[Ljava/lang/String;[Ljava/nio/ByteBuffer;)V
    .locals 17

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    sget-object v2, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 6
    .line 7
    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 8
    .line 9
    .line 10
    array-length v2, v1

    .line 11
    const/4 v4, 0x0

    .line 12
    :goto_0
    if-ge v4, v2, :cond_0

    .line 13
    .line 14
    aget-object v5, v1, v4

    .line 15
    .line 16
    sget-object v6, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 17
    .line 18
    invoke-virtual {v5, v6}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 19
    .line 20
    .line 21
    add-int/lit8 v4, v4, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move-object/from16 v4, p0

    .line 25
    .line 26
    iget-object v2, v4, Lio/flutter/view/a;->a:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v2, Lio/flutter/view/g;

    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    new-instance v5, Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 36
    .line 37
    .line 38
    :goto_1
    invoke-virtual/range {p1 .. p1}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 39
    .line 40
    .line 41
    move-result v6

    .line 42
    const/16 v7, 0x10

    .line 43
    .line 44
    const/4 v9, 0x1

    .line 45
    const/16 v10, 0xe

    .line 46
    .line 47
    iget-object v11, v2, Lio/flutter/view/g;->e:Lio/flutter/plugin/platform/j;

    .line 48
    .line 49
    const/4 v12, 0x0

    .line 50
    if-eqz v6, :cond_e

    .line 51
    .line 52
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 53
    .line 54
    .line 55
    move-result v6

    .line 56
    invoke-virtual {v2, v6}, Lio/flutter/view/g;->c(I)Lio/flutter/view/f;

    .line 57
    .line 58
    .line 59
    move-result-object v6

    .line 60
    iput-boolean v9, v6, Lio/flutter/view/f;->E:Z

    .line 61
    .line 62
    iget-object v13, v6, Lio/flutter/view/f;->r:Ljava/lang/String;

    .line 63
    .line 64
    iput-object v13, v6, Lio/flutter/view/f;->K:Ljava/lang/String;

    .line 65
    .line 66
    iget-object v13, v6, Lio/flutter/view/f;->p:Ljava/lang/String;

    .line 67
    .line 68
    iput-object v13, v6, Lio/flutter/view/f;->L:Ljava/lang/String;

    .line 69
    .line 70
    iget-wide v13, v6, Lio/flutter/view/f;->c:J

    .line 71
    .line 72
    iput-wide v13, v6, Lio/flutter/view/f;->F:J

    .line 73
    .line 74
    iget v13, v6, Lio/flutter/view/f;->d:I

    .line 75
    .line 76
    iput v13, v6, Lio/flutter/view/f;->G:I

    .line 77
    .line 78
    iget v13, v6, Lio/flutter/view/f;->g:I

    .line 79
    .line 80
    iput v13, v6, Lio/flutter/view/f;->H:I

    .line 81
    .line 82
    iget v13, v6, Lio/flutter/view/f;->h:I

    .line 83
    .line 84
    iput v13, v6, Lio/flutter/view/f;->I:I

    .line 85
    .line 86
    iget v13, v6, Lio/flutter/view/f;->l:F

    .line 87
    .line 88
    iput v13, v6, Lio/flutter/view/f;->J:F

    .line 89
    .line 90
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getLong()J

    .line 91
    .line 92
    .line 93
    move-result-wide v13

    .line 94
    iput-wide v13, v6, Lio/flutter/view/f;->c:J

    .line 95
    .line 96
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 97
    .line 98
    .line 99
    move-result v13

    .line 100
    iput v13, v6, Lio/flutter/view/f;->d:I

    .line 101
    .line 102
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 103
    .line 104
    .line 105
    move-result v13

    .line 106
    iput v13, v6, Lio/flutter/view/f;->e:I

    .line 107
    .line 108
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 109
    .line 110
    .line 111
    move-result v13

    .line 112
    iput v13, v6, Lio/flutter/view/f;->f:I

    .line 113
    .line 114
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 115
    .line 116
    .line 117
    move-result v13

    .line 118
    iput v13, v6, Lio/flutter/view/f;->g:I

    .line 119
    .line 120
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 121
    .line 122
    .line 123
    move-result v13

    .line 124
    iput v13, v6, Lio/flutter/view/f;->h:I

    .line 125
    .line 126
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 127
    .line 128
    .line 129
    move-result v13

    .line 130
    iput v13, v6, Lio/flutter/view/f;->i:I

    .line 131
    .line 132
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 133
    .line 134
    .line 135
    move-result v13

    .line 136
    iput v13, v6, Lio/flutter/view/f;->j:I

    .line 137
    .line 138
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 139
    .line 140
    .line 141
    move-result v13

    .line 142
    iput v13, v6, Lio/flutter/view/f;->k:I

    .line 143
    .line 144
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getFloat()F

    .line 145
    .line 146
    .line 147
    move-result v13

    .line 148
    iput v13, v6, Lio/flutter/view/f;->l:F

    .line 149
    .line 150
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getFloat()F

    .line 151
    .line 152
    .line 153
    move-result v13

    .line 154
    iput v13, v6, Lio/flutter/view/f;->m:F

    .line 155
    .line 156
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getFloat()F

    .line 157
    .line 158
    .line 159
    move-result v13

    .line 160
    iput v13, v6, Lio/flutter/view/f;->n:F

    .line 161
    .line 162
    invoke-static/range {p1 .. p2}, Lio/flutter/view/g;->d(Ljava/nio/ByteBuffer;[Ljava/lang/String;)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v13

    .line 166
    iput-object v13, v6, Lio/flutter/view/f;->o:Ljava/lang/String;

    .line 167
    .line 168
    invoke-static/range {p1 .. p2}, Lio/flutter/view/g;->d(Ljava/nio/ByteBuffer;[Ljava/lang/String;)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v13

    .line 172
    iput-object v13, v6, Lio/flutter/view/f;->p:Ljava/lang/String;

    .line 173
    .line 174
    invoke-static {v0, v1}, Lio/flutter/view/f;->C(Ljava/nio/ByteBuffer;[Ljava/nio/ByteBuffer;)Ljava/util/ArrayList;

    .line 175
    .line 176
    .line 177
    move-result-object v13

    .line 178
    iput-object v13, v6, Lio/flutter/view/f;->q:Ljava/util/ArrayList;

    .line 179
    .line 180
    invoke-static/range {p1 .. p2}, Lio/flutter/view/g;->d(Ljava/nio/ByteBuffer;[Ljava/lang/String;)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v13

    .line 184
    iput-object v13, v6, Lio/flutter/view/f;->r:Ljava/lang/String;

    .line 185
    .line 186
    invoke-static {v0, v1}, Lio/flutter/view/f;->C(Ljava/nio/ByteBuffer;[Ljava/nio/ByteBuffer;)Ljava/util/ArrayList;

    .line 187
    .line 188
    .line 189
    move-result-object v13

    .line 190
    iput-object v13, v6, Lio/flutter/view/f;->s:Ljava/util/ArrayList;

    .line 191
    .line 192
    invoke-static/range {p1 .. p2}, Lio/flutter/view/g;->d(Ljava/nio/ByteBuffer;[Ljava/lang/String;)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v13

    .line 196
    iput-object v13, v6, Lio/flutter/view/f;->t:Ljava/lang/String;

    .line 197
    .line 198
    invoke-static {v0, v1}, Lio/flutter/view/f;->C(Ljava/nio/ByteBuffer;[Ljava/nio/ByteBuffer;)Ljava/util/ArrayList;

    .line 199
    .line 200
    .line 201
    move-result-object v13

    .line 202
    iput-object v13, v6, Lio/flutter/view/f;->u:Ljava/util/ArrayList;

    .line 203
    .line 204
    invoke-static/range {p1 .. p2}, Lio/flutter/view/g;->d(Ljava/nio/ByteBuffer;[Ljava/lang/String;)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v13

    .line 208
    iput-object v13, v6, Lio/flutter/view/f;->v:Ljava/lang/String;

    .line 209
    .line 210
    invoke-static {v0, v1}, Lio/flutter/view/f;->C(Ljava/nio/ByteBuffer;[Ljava/nio/ByteBuffer;)Ljava/util/ArrayList;

    .line 211
    .line 212
    .line 213
    move-result-object v13

    .line 214
    iput-object v13, v6, Lio/flutter/view/f;->w:Ljava/util/ArrayList;

    .line 215
    .line 216
    invoke-static/range {p1 .. p2}, Lio/flutter/view/g;->d(Ljava/nio/ByteBuffer;[Ljava/lang/String;)Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v13

    .line 220
    iput-object v13, v6, Lio/flutter/view/f;->x:Ljava/lang/String;

    .line 221
    .line 222
    invoke-static {v0, v1}, Lio/flutter/view/f;->C(Ljava/nio/ByteBuffer;[Ljava/nio/ByteBuffer;)Ljava/util/ArrayList;

    .line 223
    .line 224
    .line 225
    move-result-object v13

    .line 226
    iput-object v13, v6, Lio/flutter/view/f;->y:Ljava/util/ArrayList;

    .line 227
    .line 228
    invoke-static/range {p1 .. p2}, Lio/flutter/view/g;->d(Ljava/nio/ByteBuffer;[Ljava/lang/String;)Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v13

    .line 232
    iput-object v13, v6, Lio/flutter/view/f;->z:Ljava/lang/String;

    .line 233
    .line 234
    invoke-static/range {p1 .. p2}, Lio/flutter/view/g;->d(Ljava/nio/ByteBuffer;[Ljava/lang/String;)Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v13

    .line 238
    iput-object v13, v6, Lio/flutter/view/f;->A:Ljava/lang/String;

    .line 239
    .line 240
    invoke-static/range {p1 .. p2}, Lio/flutter/view/g;->d(Ljava/nio/ByteBuffer;[Ljava/lang/String;)Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v13

    .line 244
    iput-object v13, v6, Lio/flutter/view/f;->B:Ljava/lang/String;

    .line 245
    .line 246
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 247
    .line 248
    .line 249
    move-result v13

    .line 250
    iput v13, v6, Lio/flutter/view/f;->C:I

    .line 251
    .line 252
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 253
    .line 254
    .line 255
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getFloat()F

    .line 256
    .line 257
    .line 258
    move-result v13

    .line 259
    iput v13, v6, Lio/flutter/view/f;->M:F

    .line 260
    .line 261
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getFloat()F

    .line 262
    .line 263
    .line 264
    move-result v13

    .line 265
    iput v13, v6, Lio/flutter/view/f;->N:F

    .line 266
    .line 267
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getFloat()F

    .line 268
    .line 269
    .line 270
    move-result v13

    .line 271
    iput v13, v6, Lio/flutter/view/f;->O:F

    .line 272
    .line 273
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getFloat()F

    .line 274
    .line 275
    .line 276
    move-result v13

    .line 277
    iput v13, v6, Lio/flutter/view/f;->P:F

    .line 278
    .line 279
    iget-object v13, v6, Lio/flutter/view/f;->Q:[F

    .line 280
    .line 281
    if-nez v13, :cond_1

    .line 282
    .line 283
    new-array v13, v7, [F

    .line 284
    .line 285
    iput-object v13, v6, Lio/flutter/view/f;->Q:[F

    .line 286
    .line 287
    :cond_1
    const/4 v13, 0x0

    .line 288
    :goto_2
    if-ge v13, v7, :cond_2

    .line 289
    .line 290
    iget-object v14, v6, Lio/flutter/view/f;->Q:[F

    .line 291
    .line 292
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getFloat()F

    .line 293
    .line 294
    .line 295
    move-result v15

    .line 296
    aput v15, v14, v13

    .line 297
    .line 298
    add-int/lit8 v13, v13, 0x1

    .line 299
    .line 300
    goto :goto_2

    .line 301
    :cond_2
    iput-boolean v9, v6, Lio/flutter/view/f;->X:Z

    .line 302
    .line 303
    iput-boolean v9, v6, Lio/flutter/view/f;->Z:Z

    .line 304
    .line 305
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 306
    .line 307
    .line 308
    move-result v7

    .line 309
    iget-object v13, v6, Lio/flutter/view/f;->S:Ljava/util/ArrayList;

    .line 310
    .line 311
    invoke-virtual {v13}, Ljava/util/ArrayList;->clear()V

    .line 312
    .line 313
    .line 314
    iget-object v14, v6, Lio/flutter/view/f;->T:Ljava/util/ArrayList;

    .line 315
    .line 316
    invoke-virtual {v14}, Ljava/util/ArrayList;->clear()V

    .line 317
    .line 318
    .line 319
    const/4 v15, 0x0

    .line 320
    :goto_3
    iget-object v3, v6, Lio/flutter/view/f;->a:Lio/flutter/view/g;

    .line 321
    .line 322
    if-ge v15, v7, :cond_3

    .line 323
    .line 324
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 325
    .line 326
    .line 327
    move-result v8

    .line 328
    invoke-virtual {v3, v8}, Lio/flutter/view/g;->c(I)Lio/flutter/view/f;

    .line 329
    .line 330
    .line 331
    move-result-object v3

    .line 332
    iput-object v6, v3, Lio/flutter/view/f;->R:Lio/flutter/view/f;

    .line 333
    .line 334
    invoke-virtual {v13, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 335
    .line 336
    .line 337
    add-int/lit8 v15, v15, 0x1

    .line 338
    .line 339
    goto :goto_3

    .line 340
    :cond_3
    const/4 v8, 0x0

    .line 341
    :goto_4
    if-ge v8, v7, :cond_4

    .line 342
    .line 343
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 344
    .line 345
    .line 346
    move-result v13

    .line 347
    invoke-virtual {v3, v13}, Lio/flutter/view/g;->c(I)Lio/flutter/view/f;

    .line 348
    .line 349
    .line 350
    move-result-object v13

    .line 351
    iput-object v6, v13, Lio/flutter/view/f;->R:Lio/flutter/view/f;

    .line 352
    .line 353
    invoke-virtual {v14, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 354
    .line 355
    .line 356
    add-int/lit8 v8, v8, 0x1

    .line 357
    .line 358
    goto :goto_4

    .line 359
    :cond_4
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 360
    .line 361
    .line 362
    move-result v7

    .line 363
    if-nez v7, :cond_5

    .line 364
    .line 365
    iput-object v12, v6, Lio/flutter/view/f;->U:Ljava/util/ArrayList;

    .line 366
    .line 367
    goto :goto_8

    .line 368
    :cond_5
    iget-object v8, v6, Lio/flutter/view/f;->U:Ljava/util/ArrayList;

    .line 369
    .line 370
    if-nez v8, :cond_6

    .line 371
    .line 372
    new-instance v8, Ljava/util/ArrayList;

    .line 373
    .line 374
    invoke-direct {v8, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 375
    .line 376
    .line 377
    iput-object v8, v6, Lio/flutter/view/f;->U:Ljava/util/ArrayList;

    .line 378
    .line 379
    goto :goto_5

    .line 380
    :cond_6
    invoke-virtual {v8}, Ljava/util/ArrayList;->clear()V

    .line 381
    .line 382
    .line 383
    :goto_5
    const/4 v8, 0x0

    .line 384
    :goto_6
    if-ge v8, v7, :cond_9

    .line 385
    .line 386
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 387
    .line 388
    .line 389
    move-result v12

    .line 390
    invoke-virtual {v3, v12}, Lio/flutter/view/g;->b(I)Lio/flutter/view/e;

    .line 391
    .line 392
    .line 393
    move-result-object v12

    .line 394
    iget v13, v12, Lio/flutter/view/e;->c:I

    .line 395
    .line 396
    if-ne v13, v9, :cond_7

    .line 397
    .line 398
    iput-object v12, v6, Lio/flutter/view/f;->V:Lio/flutter/view/e;

    .line 399
    .line 400
    goto :goto_7

    .line 401
    :cond_7
    const/4 v14, 0x2

    .line 402
    if-ne v13, v14, :cond_8

    .line 403
    .line 404
    iput-object v12, v6, Lio/flutter/view/f;->W:Lio/flutter/view/e;

    .line 405
    .line 406
    goto :goto_7

    .line 407
    :cond_8
    iget-object v13, v6, Lio/flutter/view/f;->U:Ljava/util/ArrayList;

    .line 408
    .line 409
    invoke-virtual {v13, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 410
    .line 411
    .line 412
    :goto_7
    iget-object v13, v6, Lio/flutter/view/f;->U:Ljava/util/ArrayList;

    .line 413
    .line 414
    invoke-virtual {v13, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 415
    .line 416
    .line 417
    add-int/lit8 v8, v8, 0x1

    .line 418
    .line 419
    goto :goto_6

    .line 420
    :cond_9
    :goto_8
    invoke-virtual {v6, v10}, Lio/flutter/view/f;->D(I)Z

    .line 421
    .line 422
    .line 423
    move-result v3

    .line 424
    if-eqz v3, :cond_a

    .line 425
    .line 426
    goto/16 :goto_1

    .line 427
    .line 428
    :cond_a
    const/4 v3, 0x6

    .line 429
    invoke-virtual {v6, v3}, Lio/flutter/view/f;->D(I)Z

    .line 430
    .line 431
    .line 432
    move-result v3

    .line 433
    if-eqz v3, :cond_b

    .line 434
    .line 435
    iput-object v6, v2, Lio/flutter/view/g;->n:Lio/flutter/view/f;

    .line 436
    .line 437
    :cond_b
    iget-boolean v3, v6, Lio/flutter/view/f;->E:Z

    .line 438
    .line 439
    if-eqz v3, :cond_c

    .line 440
    .line 441
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 442
    .line 443
    .line 444
    :cond_c
    iget v3, v6, Lio/flutter/view/f;->i:I

    .line 445
    .line 446
    const/4 v7, -0x1

    .line 447
    if-eq v3, v7, :cond_d

    .line 448
    .line 449
    invoke-interface {v11, v3}, Lio/flutter/plugin/platform/j;->k(I)Z

    .line 450
    .line 451
    .line 452
    move-result v3

    .line 453
    if-nez v3, :cond_d

    .line 454
    .line 455
    iget v3, v6, Lio/flutter/view/f;->i:I

    .line 456
    .line 457
    invoke-interface {v11, v3}, Lio/flutter/plugin/platform/j;->n(I)Landroid/view/View;

    .line 458
    .line 459
    .line 460
    move-result-object v3

    .line 461
    if-eqz v3, :cond_d

    .line 462
    .line 463
    const/4 v6, 0x0

    .line 464
    invoke-virtual {v3, v6}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 465
    .line 466
    .line 467
    goto/16 :goto_1

    .line 468
    .line 469
    :cond_d
    const/4 v6, 0x0

    .line 470
    goto/16 :goto_1

    .line 471
    .line 472
    :cond_e
    const/4 v6, 0x0

    .line 473
    new-instance v0, Ljava/util/HashSet;

    .line 474
    .line 475
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 476
    .line 477
    .line 478
    iget-object v1, v2, Lio/flutter/view/g;->g:Ljava/util/HashMap;

    .line 479
    .line 480
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 481
    .line 482
    .line 483
    move-result-object v3

    .line 484
    invoke-virtual {v1, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 485
    .line 486
    .line 487
    move-result-object v3

    .line 488
    check-cast v3, Lio/flutter/view/f;

    .line 489
    .line 490
    new-instance v8, Ljava/util/ArrayList;

    .line 491
    .line 492
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 493
    .line 494
    .line 495
    if-eqz v3, :cond_f

    .line 496
    .line 497
    new-array v13, v7, [F

    .line 498
    .line 499
    invoke-static {v13, v6}, Landroid/opengl/Matrix;->setIdentityM([FI)V

    .line 500
    .line 501
    .line 502
    invoke-virtual {v3, v13, v0, v6}, Lio/flutter/view/f;->H([FLjava/util/HashSet;Z)V

    .line 503
    .line 504
    .line 505
    invoke-virtual {v3, v8}, Lio/flutter/view/f;->z(Ljava/util/ArrayList;)V

    .line 506
    .line 507
    .line 508
    :cond_f
    invoke-virtual {v8}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 509
    .line 510
    .line 511
    move-result-object v3

    .line 512
    move-object v6, v12

    .line 513
    :cond_10
    :goto_9
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 514
    .line 515
    .line 516
    move-result v13

    .line 517
    iget-object v14, v2, Lio/flutter/view/g;->q:Ljava/util/ArrayList;

    .line 518
    .line 519
    if-eqz v13, :cond_11

    .line 520
    .line 521
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 522
    .line 523
    .line 524
    move-result-object v13

    .line 525
    check-cast v13, Lio/flutter/view/f;

    .line 526
    .line 527
    iget v15, v13, Lio/flutter/view/f;->b:I

    .line 528
    .line 529
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 530
    .line 531
    .line 532
    move-result-object v15

    .line 533
    invoke-virtual {v14, v15}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 534
    .line 535
    .line 536
    move-result v14

    .line 537
    if-nez v14, :cond_10

    .line 538
    .line 539
    move-object v6, v13

    .line 540
    goto :goto_9

    .line 541
    :cond_11
    if-nez v6, :cond_12

    .line 542
    .line 543
    invoke-virtual {v8}, Ljava/util/ArrayList;->isEmpty()Z

    .line 544
    .line 545
    .line 546
    move-result v3

    .line 547
    if-nez v3, :cond_12

    .line 548
    .line 549
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 550
    .line 551
    .line 552
    move-result v3

    .line 553
    sub-int/2addr v3, v9

    .line 554
    invoke-virtual {v8, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 555
    .line 556
    .line 557
    move-result-object v3

    .line 558
    move-object v6, v3

    .line 559
    check-cast v6, Lio/flutter/view/f;

    .line 560
    .line 561
    :cond_12
    if-eqz v6, :cond_16

    .line 562
    .line 563
    iget v3, v6, Lio/flutter/view/f;->b:I

    .line 564
    .line 565
    iget v13, v2, Lio/flutter/view/g;->r:I

    .line 566
    .line 567
    if-ne v3, v13, :cond_13

    .line 568
    .line 569
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 570
    .line 571
    .line 572
    move-result v3

    .line 573
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    .line 574
    .line 575
    .line 576
    move-result v13

    .line 577
    if-eq v3, v13, :cond_16

    .line 578
    .line 579
    :cond_13
    iget v3, v6, Lio/flutter/view/f;->b:I

    .line 580
    .line 581
    iput v3, v2, Lio/flutter/view/g;->r:I

    .line 582
    .line 583
    invoke-virtual {v6}, Lio/flutter/view/f;->B()Ljava/lang/String;

    .line 584
    .line 585
    .line 586
    move-result-object v3

    .line 587
    if-nez v3, :cond_14

    .line 588
    .line 589
    const-string v3, " "

    .line 590
    .line 591
    :cond_14
    sget v13, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 592
    .line 593
    const/16 v15, 0x1c

    .line 594
    .line 595
    if-lt v13, v15, :cond_15

    .line 596
    .line 597
    iget-object v6, v2, Lio/flutter/view/g;->a:Landroid/view/View;

    .line 598
    .line 599
    invoke-static {v6, v3}, LB/e;->s(Landroid/view/View;Ljava/lang/String;)V

    .line 600
    .line 601
    .line 602
    goto :goto_a

    .line 603
    :cond_15
    iget v6, v6, Lio/flutter/view/f;->b:I

    .line 604
    .line 605
    const/16 v13, 0x20

    .line 606
    .line 607
    invoke-virtual {v2, v6, v13}, Lio/flutter/view/g;->e(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 608
    .line 609
    .line 610
    move-result-object v6

    .line 611
    invoke-virtual {v6}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 612
    .line 613
    .line 614
    move-result-object v13

    .line 615
    invoke-interface {v13, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 616
    .line 617
    .line 618
    invoke-virtual {v2, v6}, Lio/flutter/view/g;->i(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 619
    .line 620
    .line 621
    :cond_16
    :goto_a
    invoke-virtual {v14}, Ljava/util/ArrayList;->clear()V

    .line 622
    .line 623
    .line 624
    invoke-virtual {v8}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 625
    .line 626
    .line 627
    move-result-object v3

    .line 628
    :goto_b
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 629
    .line 630
    .line 631
    move-result v6

    .line 632
    if-eqz v6, :cond_17

    .line 633
    .line 634
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 635
    .line 636
    .line 637
    move-result-object v6

    .line 638
    check-cast v6, Lio/flutter/view/f;

    .line 639
    .line 640
    iget v6, v6, Lio/flutter/view/f;->b:I

    .line 641
    .line 642
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 643
    .line 644
    .line 645
    move-result-object v6

    .line 646
    invoke-virtual {v14, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 647
    .line 648
    .line 649
    goto :goto_b

    .line 650
    :cond_17
    invoke-virtual {v1}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 651
    .line 652
    .line 653
    move-result-object v1

    .line 654
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 655
    .line 656
    .line 657
    move-result-object v1

    .line 658
    :goto_c
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 659
    .line 660
    .line 661
    move-result v3

    .line 662
    const/4 v6, 0x4

    .line 663
    if-eqz v3, :cond_1e

    .line 664
    .line 665
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 666
    .line 667
    .line 668
    move-result-object v3

    .line 669
    check-cast v3, Ljava/util/Map$Entry;

    .line 670
    .line 671
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 672
    .line 673
    .line 674
    move-result-object v3

    .line 675
    check-cast v3, Lio/flutter/view/f;

    .line 676
    .line 677
    invoke-virtual {v0, v3}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 678
    .line 679
    .line 680
    move-result v8

    .line 681
    if-nez v8, :cond_1d

    .line 682
    .line 683
    iput-object v12, v3, Lio/flutter/view/f;->R:Lio/flutter/view/f;

    .line 684
    .line 685
    iget v8, v3, Lio/flutter/view/f;->i:I

    .line 686
    .line 687
    const/high16 v13, 0x10000

    .line 688
    .line 689
    const/4 v14, -0x1

    .line 690
    if-eq v8, v14, :cond_18

    .line 691
    .line 692
    iget-object v8, v2, Lio/flutter/view/g;->j:Ljava/lang/Integer;

    .line 693
    .line 694
    if-eqz v8, :cond_18

    .line 695
    .line 696
    iget-object v14, v2, Lio/flutter/view/g;->d:Lio/flutter/view/AccessibilityViewEmbedder;

    .line 697
    .line 698
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 699
    .line 700
    .line 701
    move-result v8

    .line 702
    invoke-virtual {v14, v8}, Lio/flutter/view/AccessibilityViewEmbedder;->platformViewOfNode(I)Landroid/view/View;

    .line 703
    .line 704
    .line 705
    move-result-object v8

    .line 706
    iget v14, v3, Lio/flutter/view/f;->i:I

    .line 707
    .line 708
    invoke-interface {v11, v14}, Lio/flutter/plugin/platform/j;->n(I)Landroid/view/View;

    .line 709
    .line 710
    .line 711
    move-result-object v14

    .line 712
    if-ne v8, v14, :cond_18

    .line 713
    .line 714
    iget-object v8, v2, Lio/flutter/view/g;->j:Ljava/lang/Integer;

    .line 715
    .line 716
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 717
    .line 718
    .line 719
    move-result v8

    .line 720
    invoke-virtual {v2, v8, v13}, Lio/flutter/view/g;->h(II)V

    .line 721
    .line 722
    .line 723
    iput-object v12, v2, Lio/flutter/view/g;->j:Ljava/lang/Integer;

    .line 724
    .line 725
    :cond_18
    iget v8, v3, Lio/flutter/view/f;->i:I

    .line 726
    .line 727
    const/4 v14, -0x1

    .line 728
    if-eq v8, v14, :cond_19

    .line 729
    .line 730
    invoke-interface {v11, v8}, Lio/flutter/plugin/platform/j;->n(I)Landroid/view/View;

    .line 731
    .line 732
    .line 733
    move-result-object v8

    .line 734
    if-eqz v8, :cond_19

    .line 735
    .line 736
    invoke-virtual {v8, v6}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 737
    .line 738
    .line 739
    :cond_19
    iget-object v6, v2, Lio/flutter/view/g;->i:Lio/flutter/view/f;

    .line 740
    .line 741
    if-ne v6, v3, :cond_1a

    .line 742
    .line 743
    iget v6, v6, Lio/flutter/view/f;->b:I

    .line 744
    .line 745
    invoke-virtual {v2, v6, v13}, Lio/flutter/view/g;->h(II)V

    .line 746
    .line 747
    .line 748
    iput-object v12, v2, Lio/flutter/view/g;->i:Lio/flutter/view/f;

    .line 749
    .line 750
    :cond_1a
    iget-object v6, v2, Lio/flutter/view/g;->n:Lio/flutter/view/f;

    .line 751
    .line 752
    if-ne v6, v3, :cond_1b

    .line 753
    .line 754
    iput-object v12, v2, Lio/flutter/view/g;->n:Lio/flutter/view/f;

    .line 755
    .line 756
    :cond_1b
    iget-object v6, v2, Lio/flutter/view/g;->p:Lio/flutter/view/f;

    .line 757
    .line 758
    if-ne v6, v3, :cond_1c

    .line 759
    .line 760
    iput-object v12, v2, Lio/flutter/view/g;->p:Lio/flutter/view/f;

    .line 761
    .line 762
    :cond_1c
    invoke-interface {v1}, Ljava/util/Iterator;->remove()V

    .line 763
    .line 764
    .line 765
    goto :goto_c

    .line 766
    :cond_1d
    const/4 v14, -0x1

    .line 767
    goto :goto_c

    .line 768
    :cond_1e
    const/16 v0, 0x800

    .line 769
    .line 770
    const/4 v1, 0x0

    .line 771
    invoke-virtual {v2, v1, v0}, Lio/flutter/view/g;->e(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 772
    .line 773
    .line 774
    move-result-object v3

    .line 775
    invoke-virtual {v3, v9}, Landroid/view/accessibility/AccessibilityEvent;->setContentChangeTypes(I)V

    .line 776
    .line 777
    .line 778
    invoke-virtual {v2, v3}, Lio/flutter/view/g;->i(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 779
    .line 780
    .line 781
    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 782
    .line 783
    .line 784
    move-result-object v3

    .line 785
    :goto_d
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 786
    .line 787
    .line 788
    move-result v5

    .line 789
    if-eqz v5, :cond_3e

    .line 790
    .line 791
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 792
    .line 793
    .line 794
    move-result-object v5

    .line 795
    check-cast v5, Lio/flutter/view/f;

    .line 796
    .line 797
    iget v8, v5, Lio/flutter/view/f;->l:F

    .line 798
    .line 799
    invoke-static {v8}, Ljava/lang/Float;->isNaN(F)Z

    .line 800
    .line 801
    .line 802
    move-result v8

    .line 803
    if-nez v8, :cond_2a

    .line 804
    .line 805
    iget v8, v5, Lio/flutter/view/f;->J:F

    .line 806
    .line 807
    invoke-static {v8}, Ljava/lang/Float;->isNaN(F)Z

    .line 808
    .line 809
    .line 810
    move-result v8

    .line 811
    if-nez v8, :cond_2a

    .line 812
    .line 813
    iget v8, v5, Lio/flutter/view/f;->J:F

    .line 814
    .line 815
    iget v11, v5, Lio/flutter/view/f;->l:F

    .line 816
    .line 817
    cmpl-float v8, v8, v11

    .line 818
    .line 819
    if-eqz v8, :cond_2a

    .line 820
    .line 821
    iget v8, v5, Lio/flutter/view/f;->b:I

    .line 822
    .line 823
    const/16 v11, 0x1000

    .line 824
    .line 825
    invoke-virtual {v2, v8, v11}, Lio/flutter/view/g;->e(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 826
    .line 827
    .line 828
    move-result-object v8

    .line 829
    iget v11, v5, Lio/flutter/view/f;->l:F

    .line 830
    .line 831
    iget v13, v5, Lio/flutter/view/f;->m:F

    .line 832
    .line 833
    invoke-static {v13}, Ljava/lang/Float;->isInfinite(F)Z

    .line 834
    .line 835
    .line 836
    move-result v14

    .line 837
    const v15, 0x47c35000    # 100000.0f

    .line 838
    .line 839
    .line 840
    if-eqz v14, :cond_20

    .line 841
    .line 842
    const v13, 0x4788b800    # 70000.0f

    .line 843
    .line 844
    .line 845
    cmpl-float v14, v11, v13

    .line 846
    .line 847
    if-lez v14, :cond_1f

    .line 848
    .line 849
    move v11, v13

    .line 850
    :cond_1f
    move v13, v15

    .line 851
    :cond_20
    iget v14, v5, Lio/flutter/view/f;->n:F

    .line 852
    .line 853
    invoke-static {v14}, Ljava/lang/Float;->isInfinite(F)Z

    .line 854
    .line 855
    .line 856
    move-result v14

    .line 857
    if-eqz v14, :cond_22

    .line 858
    .line 859
    add-float/2addr v13, v15

    .line 860
    const v14, -0x38774800    # -70000.0f

    .line 861
    .line 862
    .line 863
    cmpg-float v16, v11, v14

    .line 864
    .line 865
    if-gez v16, :cond_21

    .line 866
    .line 867
    move v11, v14

    .line 868
    :cond_21
    add-float/2addr v11, v15

    .line 869
    goto :goto_e

    .line 870
    :cond_22
    iget v14, v5, Lio/flutter/view/f;->n:F

    .line 871
    .line 872
    sub-float/2addr v13, v14

    .line 873
    sub-float/2addr v11, v14

    .line 874
    :goto_e
    sget-object v14, Lio/flutter/view/d;->k:Lio/flutter/view/d;

    .line 875
    .line 876
    invoke-static {v5, v14}, Lio/flutter/view/f;->y(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 877
    .line 878
    .line 879
    move-result v14

    .line 880
    if-nez v14, :cond_25

    .line 881
    .line 882
    sget-object v14, Lio/flutter/view/d;->l:Lio/flutter/view/d;

    .line 883
    .line 884
    invoke-static {v5, v14}, Lio/flutter/view/f;->y(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 885
    .line 886
    .line 887
    move-result v14

    .line 888
    if-eqz v14, :cond_23

    .line 889
    .line 890
    goto :goto_f

    .line 891
    :cond_23
    sget-object v14, Lio/flutter/view/d;->i:Lio/flutter/view/d;

    .line 892
    .line 893
    invoke-static {v5, v14}, Lio/flutter/view/f;->y(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 894
    .line 895
    .line 896
    move-result v14

    .line 897
    if-nez v14, :cond_24

    .line 898
    .line 899
    sget-object v14, Lio/flutter/view/d;->j:Lio/flutter/view/d;

    .line 900
    .line 901
    invoke-static {v5, v14}, Lio/flutter/view/f;->y(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 902
    .line 903
    .line 904
    move-result v14

    .line 905
    if-eqz v14, :cond_26

    .line 906
    .line 907
    :cond_24
    float-to-int v11, v11

    .line 908
    invoke-virtual {v8, v11}, Landroid/view/accessibility/AccessibilityRecord;->setScrollX(I)V

    .line 909
    .line 910
    .line 911
    float-to-int v11, v13

    .line 912
    invoke-virtual {v8, v11}, Landroid/view/accessibility/AccessibilityRecord;->setMaxScrollX(I)V

    .line 913
    .line 914
    .line 915
    goto :goto_10

    .line 916
    :cond_25
    :goto_f
    float-to-int v11, v11

    .line 917
    invoke-virtual {v8, v11}, Landroid/view/accessibility/AccessibilityRecord;->setScrollY(I)V

    .line 918
    .line 919
    .line 920
    float-to-int v11, v13

    .line 921
    invoke-virtual {v8, v11}, Landroid/view/accessibility/AccessibilityRecord;->setMaxScrollY(I)V

    .line 922
    .line 923
    .line 924
    :cond_26
    :goto_10
    iget v11, v5, Lio/flutter/view/f;->j:I

    .line 925
    .line 926
    if-lez v11, :cond_29

    .line 927
    .line 928
    invoke-virtual {v8, v11}, Landroid/view/accessibility/AccessibilityRecord;->setItemCount(I)V

    .line 929
    .line 930
    .line 931
    iget v11, v5, Lio/flutter/view/f;->k:I

    .line 932
    .line 933
    invoke-virtual {v8, v11}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    .line 934
    .line 935
    .line 936
    iget-object v11, v5, Lio/flutter/view/f;->T:Ljava/util/ArrayList;

    .line 937
    .line 938
    invoke-virtual {v11}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 939
    .line 940
    .line 941
    move-result-object v11

    .line 942
    move v13, v1

    .line 943
    :cond_27
    :goto_11
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 944
    .line 945
    .line 946
    move-result v14

    .line 947
    if-eqz v14, :cond_28

    .line 948
    .line 949
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 950
    .line 951
    .line 952
    move-result-object v14

    .line 953
    check-cast v14, Lio/flutter/view/f;

    .line 954
    .line 955
    invoke-virtual {v14, v10}, Lio/flutter/view/f;->D(I)Z

    .line 956
    .line 957
    .line 958
    move-result v14

    .line 959
    if-nez v14, :cond_27

    .line 960
    .line 961
    add-int/lit8 v13, v13, 0x1

    .line 962
    .line 963
    goto :goto_11

    .line 964
    :cond_28
    iget v11, v5, Lio/flutter/view/f;->k:I

    .line 965
    .line 966
    add-int/2addr v11, v13

    .line 967
    sub-int/2addr v11, v9

    .line 968
    invoke-virtual {v8, v11}, Landroid/view/accessibility/AccessibilityRecord;->setToIndex(I)V

    .line 969
    .line 970
    .line 971
    :cond_29
    invoke-virtual {v2, v8}, Lio/flutter/view/g;->i(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 972
    .line 973
    .line 974
    :cond_2a
    invoke-virtual {v5, v7}, Lio/flutter/view/f;->D(I)Z

    .line 975
    .line 976
    .line 977
    move-result v8

    .line 978
    if-eqz v8, :cond_2d

    .line 979
    .line 980
    iget-object v8, v5, Lio/flutter/view/f;->p:Ljava/lang/String;

    .line 981
    .line 982
    if-nez v8, :cond_2b

    .line 983
    .line 984
    iget-object v11, v5, Lio/flutter/view/f;->L:Ljava/lang/String;

    .line 985
    .line 986
    if-nez v11, :cond_2b

    .line 987
    .line 988
    goto :goto_12

    .line 989
    :cond_2b
    if-eqz v8, :cond_2c

    .line 990
    .line 991
    iget-object v11, v5, Lio/flutter/view/f;->L:Ljava/lang/String;

    .line 992
    .line 993
    invoke-virtual {v8, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 994
    .line 995
    .line 996
    move-result v8

    .line 997
    if-nez v8, :cond_2d

    .line 998
    .line 999
    :cond_2c
    iget v8, v5, Lio/flutter/view/f;->b:I

    .line 1000
    .line 1001
    invoke-virtual {v2, v8, v0}, Lio/flutter/view/g;->e(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 1002
    .line 1003
    .line 1004
    move-result-object v8

    .line 1005
    invoke-virtual {v8, v9}, Landroid/view/accessibility/AccessibilityEvent;->setContentChangeTypes(I)V

    .line 1006
    .line 1007
    .line 1008
    invoke-virtual {v2, v8}, Lio/flutter/view/g;->i(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 1009
    .line 1010
    .line 1011
    :cond_2d
    :goto_12
    iget-object v8, v2, Lio/flutter/view/g;->i:Lio/flutter/view/f;

    .line 1012
    .line 1013
    const-wide/16 v13, 0x0

    .line 1014
    .line 1015
    if-eqz v8, :cond_2f

    .line 1016
    .line 1017
    iget v8, v8, Lio/flutter/view/f;->b:I

    .line 1018
    .line 1019
    iget v11, v5, Lio/flutter/view/f;->b:I

    .line 1020
    .line 1021
    if-ne v8, v11, :cond_2f

    .line 1022
    .line 1023
    iget-wide v0, v5, Lio/flutter/view/f;->F:J

    .line 1024
    .line 1025
    const/4 v8, 0x3

    .line 1026
    invoke-static {v8}, LA2/h;->f(I)I

    .line 1027
    .line 1028
    .line 1029
    move-result v11

    .line 1030
    int-to-long v10, v11

    .line 1031
    and-long/2addr v0, v10

    .line 1032
    cmp-long v0, v0, v13

    .line 1033
    .line 1034
    if-eqz v0, :cond_2e

    .line 1035
    .line 1036
    goto :goto_13

    .line 1037
    :cond_2e
    invoke-virtual {v5, v8}, Lio/flutter/view/f;->D(I)Z

    .line 1038
    .line 1039
    .line 1040
    move-result v0

    .line 1041
    if-eqz v0, :cond_2f

    .line 1042
    .line 1043
    iget v0, v5, Lio/flutter/view/f;->b:I

    .line 1044
    .line 1045
    invoke-virtual {v2, v0, v6}, Lio/flutter/view/g;->e(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 1046
    .line 1047
    .line 1048
    move-result-object v0

    .line 1049
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 1050
    .line 1051
    .line 1052
    move-result-object v1

    .line 1053
    iget-object v8, v5, Lio/flutter/view/f;->p:Ljava/lang/String;

    .line 1054
    .line 1055
    invoke-interface {v1, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1056
    .line 1057
    .line 1058
    invoke-virtual {v2, v0}, Lio/flutter/view/g;->i(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 1059
    .line 1060
    .line 1061
    :cond_2f
    :goto_13
    iget-object v0, v2, Lio/flutter/view/g;->n:Lio/flutter/view/f;

    .line 1062
    .line 1063
    if-eqz v0, :cond_31

    .line 1064
    .line 1065
    iget v1, v0, Lio/flutter/view/f;->b:I

    .line 1066
    .line 1067
    iget v8, v5, Lio/flutter/view/f;->b:I

    .line 1068
    .line 1069
    if-ne v1, v8, :cond_31

    .line 1070
    .line 1071
    iget-object v10, v2, Lio/flutter/view/g;->o:Lio/flutter/view/f;

    .line 1072
    .line 1073
    if-eqz v10, :cond_30

    .line 1074
    .line 1075
    iget v10, v10, Lio/flutter/view/f;->b:I

    .line 1076
    .line 1077
    if-eq v10, v1, :cond_31

    .line 1078
    .line 1079
    :cond_30
    iput-object v0, v2, Lio/flutter/view/g;->o:Lio/flutter/view/f;

    .line 1080
    .line 1081
    const/16 v0, 0x8

    .line 1082
    .line 1083
    invoke-virtual {v2, v8, v0}, Lio/flutter/view/g;->e(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 1084
    .line 1085
    .line 1086
    move-result-object v0

    .line 1087
    invoke-virtual {v2, v0}, Lio/flutter/view/g;->i(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 1088
    .line 1089
    .line 1090
    goto :goto_14

    .line 1091
    :cond_31
    if-nez v0, :cond_32

    .line 1092
    .line 1093
    iput-object v12, v2, Lio/flutter/view/g;->o:Lio/flutter/view/f;

    .line 1094
    .line 1095
    :cond_32
    :goto_14
    iget-object v0, v2, Lio/flutter/view/g;->n:Lio/flutter/view/f;

    .line 1096
    .line 1097
    if-eqz v0, :cond_3d

    .line 1098
    .line 1099
    iget v0, v0, Lio/flutter/view/f;->b:I

    .line 1100
    .line 1101
    iget v1, v5, Lio/flutter/view/f;->b:I

    .line 1102
    .line 1103
    if-ne v0, v1, :cond_3d

    .line 1104
    .line 1105
    iget-wide v0, v5, Lio/flutter/view/f;->F:J

    .line 1106
    .line 1107
    const/4 v8, 0x5

    .line 1108
    invoke-static {v8}, LA2/h;->f(I)I

    .line 1109
    .line 1110
    .line 1111
    move-result v10

    .line 1112
    int-to-long v10, v10

    .line 1113
    and-long/2addr v0, v10

    .line 1114
    cmp-long v0, v0, v13

    .line 1115
    .line 1116
    if-eqz v0, :cond_3d

    .line 1117
    .line 1118
    invoke-virtual {v5, v8}, Lio/flutter/view/f;->D(I)Z

    .line 1119
    .line 1120
    .line 1121
    move-result v0

    .line 1122
    if-eqz v0, :cond_3d

    .line 1123
    .line 1124
    iget-object v0, v2, Lio/flutter/view/g;->i:Lio/flutter/view/f;

    .line 1125
    .line 1126
    if-eqz v0, :cond_33

    .line 1127
    .line 1128
    iget v0, v0, Lio/flutter/view/f;->b:I

    .line 1129
    .line 1130
    iget-object v1, v2, Lio/flutter/view/g;->n:Lio/flutter/view/f;

    .line 1131
    .line 1132
    iget v1, v1, Lio/flutter/view/f;->b:I

    .line 1133
    .line 1134
    if-ne v0, v1, :cond_3d

    .line 1135
    .line 1136
    :cond_33
    iget-object v0, v5, Lio/flutter/view/f;->K:Ljava/lang/String;

    .line 1137
    .line 1138
    const-string v1, ""

    .line 1139
    .line 1140
    if-eqz v0, :cond_34

    .line 1141
    .line 1142
    goto :goto_15

    .line 1143
    :cond_34
    move-object v0, v1

    .line 1144
    :goto_15
    iget-object v8, v5, Lio/flutter/view/f;->r:Ljava/lang/String;

    .line 1145
    .line 1146
    if-eqz v8, :cond_35

    .line 1147
    .line 1148
    move-object v1, v8

    .line 1149
    :cond_35
    iget v8, v5, Lio/flutter/view/f;->b:I

    .line 1150
    .line 1151
    invoke-virtual {v2, v8, v7}, Lio/flutter/view/g;->e(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 1152
    .line 1153
    .line 1154
    move-result-object v8

    .line 1155
    invoke-virtual {v8, v0}, Landroid/view/accessibility/AccessibilityRecord;->setBeforeText(Ljava/lang/CharSequence;)V

    .line 1156
    .line 1157
    .line 1158
    invoke-virtual {v8}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 1159
    .line 1160
    .line 1161
    move-result-object v10

    .line 1162
    invoke-interface {v10, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1163
    .line 1164
    .line 1165
    const/4 v10, 0x0

    .line 1166
    :goto_16
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 1167
    .line 1168
    .line 1169
    move-result v11

    .line 1170
    if-ge v10, v11, :cond_37

    .line 1171
    .line 1172
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 1173
    .line 1174
    .line 1175
    move-result v11

    .line 1176
    if-ge v10, v11, :cond_37

    .line 1177
    .line 1178
    invoke-virtual {v0, v10}, Ljava/lang/String;->charAt(I)C

    .line 1179
    .line 1180
    .line 1181
    move-result v11

    .line 1182
    invoke-virtual {v1, v10}, Ljava/lang/String;->charAt(I)C

    .line 1183
    .line 1184
    .line 1185
    move-result v13

    .line 1186
    if-eq v11, v13, :cond_36

    .line 1187
    .line 1188
    goto :goto_17

    .line 1189
    :cond_36
    add-int/lit8 v10, v10, 0x1

    .line 1190
    .line 1191
    goto :goto_16

    .line 1192
    :cond_37
    :goto_17
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 1193
    .line 1194
    .line 1195
    move-result v11

    .line 1196
    if-lt v10, v11, :cond_38

    .line 1197
    .line 1198
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 1199
    .line 1200
    .line 1201
    move-result v11

    .line 1202
    if-lt v10, v11, :cond_38

    .line 1203
    .line 1204
    move-object v8, v12

    .line 1205
    goto :goto_1a

    .line 1206
    :cond_38
    invoke-virtual {v8, v10}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    .line 1207
    .line 1208
    .line 1209
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 1210
    .line 1211
    .line 1212
    move-result v11

    .line 1213
    sub-int/2addr v11, v9

    .line 1214
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 1215
    .line 1216
    .line 1217
    move-result v13

    .line 1218
    sub-int/2addr v13, v9

    .line 1219
    :goto_18
    if-lt v11, v10, :cond_3a

    .line 1220
    .line 1221
    if-lt v13, v10, :cond_3a

    .line 1222
    .line 1223
    invoke-virtual {v0, v11}, Ljava/lang/String;->charAt(I)C

    .line 1224
    .line 1225
    .line 1226
    move-result v14

    .line 1227
    invoke-virtual {v1, v13}, Ljava/lang/String;->charAt(I)C

    .line 1228
    .line 1229
    .line 1230
    move-result v6

    .line 1231
    if-eq v14, v6, :cond_39

    .line 1232
    .line 1233
    goto :goto_19

    .line 1234
    :cond_39
    add-int/lit8 v11, v11, -0x1

    .line 1235
    .line 1236
    add-int/lit8 v13, v13, -0x1

    .line 1237
    .line 1238
    const/4 v6, 0x4

    .line 1239
    goto :goto_18

    .line 1240
    :cond_3a
    :goto_19
    sub-int/2addr v11, v10

    .line 1241
    add-int/2addr v11, v9

    .line 1242
    invoke-virtual {v8, v11}, Landroid/view/accessibility/AccessibilityRecord;->setRemovedCount(I)V

    .line 1243
    .line 1244
    .line 1245
    sub-int/2addr v13, v10

    .line 1246
    add-int/2addr v13, v9

    .line 1247
    invoke-virtual {v8, v13}, Landroid/view/accessibility/AccessibilityRecord;->setAddedCount(I)V

    .line 1248
    .line 1249
    .line 1250
    :goto_1a
    if-eqz v8, :cond_3b

    .line 1251
    .line 1252
    invoke-virtual {v2, v8}, Lio/flutter/view/g;->i(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 1253
    .line 1254
    .line 1255
    :cond_3b
    iget v0, v5, Lio/flutter/view/f;->H:I

    .line 1256
    .line 1257
    iget v6, v5, Lio/flutter/view/f;->g:I

    .line 1258
    .line 1259
    if-ne v0, v6, :cond_3c

    .line 1260
    .line 1261
    iget v0, v5, Lio/flutter/view/f;->I:I

    .line 1262
    .line 1263
    iget v6, v5, Lio/flutter/view/f;->h:I

    .line 1264
    .line 1265
    if-eq v0, v6, :cond_3d

    .line 1266
    .line 1267
    :cond_3c
    iget v0, v5, Lio/flutter/view/f;->b:I

    .line 1268
    .line 1269
    const/16 v6, 0x2000

    .line 1270
    .line 1271
    invoke-virtual {v2, v0, v6}, Lio/flutter/view/g;->e(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 1272
    .line 1273
    .line 1274
    move-result-object v0

    .line 1275
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 1276
    .line 1277
    .line 1278
    move-result-object v6

    .line 1279
    invoke-interface {v6, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1280
    .line 1281
    .line 1282
    iget v6, v5, Lio/flutter/view/f;->g:I

    .line 1283
    .line 1284
    invoke-virtual {v0, v6}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    .line 1285
    .line 1286
    .line 1287
    iget v5, v5, Lio/flutter/view/f;->h:I

    .line 1288
    .line 1289
    invoke-virtual {v0, v5}, Landroid/view/accessibility/AccessibilityRecord;->setToIndex(I)V

    .line 1290
    .line 1291
    .line 1292
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 1293
    .line 1294
    .line 1295
    move-result v1

    .line 1296
    invoke-virtual {v0, v1}, Landroid/view/accessibility/AccessibilityRecord;->setItemCount(I)V

    .line 1297
    .line 1298
    .line 1299
    invoke-virtual {v2, v0}, Lio/flutter/view/g;->i(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 1300
    .line 1301
    .line 1302
    :cond_3d
    const/16 v0, 0x800

    .line 1303
    .line 1304
    const/4 v1, 0x0

    .line 1305
    const/4 v6, 0x4

    .line 1306
    const/16 v10, 0xe

    .line 1307
    .line 1308
    goto/16 :goto_d

    .line 1309
    .line 1310
    :cond_3e
    return-void
.end method
