.class public final Li2/d;
.super Lb2/r;
.source "SourceFile"


# static fields
.field public static final d:Li2/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Li2/d;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Li2/d;->d:Li2/d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final f(BLjava/nio/ByteBuffer;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const-string v2, "Nonnull field \"productType\" is null."

    .line 6
    .line 7
    const-string v3, "Nonnull field \"productId\" is null."

    .line 8
    .line 9
    const-string v4, "Nonnull field \"priceCurrencyCode\" is null."

    .line 10
    .line 11
    const-string v5, "Nonnull field \"formattedPrice\" is null."

    .line 12
    .line 13
    const-string v6, "Nonnull field \"priceAmountMicros\" is null."

    .line 14
    .line 15
    const-string v7, "Nonnull field \"signature\" is null."

    .line 16
    .line 17
    const-string v8, "Nonnull field \"originalJson\" is null."

    .line 18
    .line 19
    const-string v9, "Nonnull field \"purchaseTime\" is null."

    .line 20
    .line 21
    const-string v10, "Nonnull field \"quantity\" is null."

    .line 22
    .line 23
    const-string v11, "Nonnull field \"purchases\" is null."

    .line 24
    .line 25
    const-string v12, "Nonnull field \"externalTransactionToken\" is null."

    .line 26
    .line 27
    const-string v13, "Nonnull field \"purchaseToken\" is null."

    .line 28
    .line 29
    const-string v14, "Nonnull field \"products\" is null."

    .line 30
    .line 31
    const-string v15, "Nonnull field \"billingResult\" is null."

    .line 32
    .line 33
    move-object/from16 v16, v3

    .line 34
    .line 35
    const/16 v17, 0x0

    .line 36
    .line 37
    const/4 v3, 0x0

    .line 38
    packed-switch p1, :pswitch_data_0

    .line 39
    .line 40
    .line 41
    invoke-super/range {p0 .. p2}, Lb2/r;->f(BLjava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    return-object v1

    .line 46
    :pswitch_0
    invoke-virtual {v0, v1}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    check-cast v1, Ljava/util/ArrayList;

    .line 51
    .line 52
    new-instance v2, Li2/p;

    .line 53
    .line 54
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    check-cast v1, Ljava/lang/Boolean;

    .line 62
    .line 63
    if-eqz v1, :cond_0

    .line 64
    .line 65
    iput-object v1, v2, Li2/p;->a:Ljava/lang/Boolean;

    .line 66
    .line 67
    return-object v2

    .line 68
    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 69
    .line 70
    const-string v2, "Nonnull field \"enablePrepaidPlans\" is null."

    .line 71
    .line 72
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    throw v1

    .line 76
    :pswitch_1
    invoke-virtual {v0, v1}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    check-cast v1, Ljava/util/ArrayList;

    .line 81
    .line 82
    new-instance v2, Li2/m;

    .line 83
    .line 84
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    check-cast v3, Ljava/lang/Long;

    .line 92
    .line 93
    if-eqz v3, :cond_2

    .line 94
    .line 95
    iput-object v3, v2, Li2/m;->a:Ljava/lang/Long;

    .line 96
    .line 97
    const/4 v3, 0x1

    .line 98
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    check-cast v1, Ljava/lang/Long;

    .line 103
    .line 104
    if-eqz v1, :cond_1

    .line 105
    .line 106
    iput-object v1, v2, Li2/m;->b:Ljava/lang/Long;

    .line 107
    .line 108
    return-object v2

    .line 109
    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 110
    .line 111
    const-string v2, "Nonnull field \"subsequentCommitmentPaymentsCount\" is null."

    .line 112
    .line 113
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    throw v1

    .line 117
    :cond_2
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 118
    .line 119
    const-string v2, "Nonnull field \"commitmentPaymentsCount\" is null."

    .line 120
    .line 121
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    throw v1

    .line 125
    :pswitch_2
    invoke-virtual {v0, v1}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    check-cast v1, Ljava/util/ArrayList;

    .line 130
    .line 131
    new-instance v2, Li2/E;

    .line 132
    .line 133
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    check-cast v3, Ljava/lang/String;

    .line 141
    .line 142
    if-eqz v3, :cond_4

    .line 143
    .line 144
    iput-object v3, v2, Li2/E;->a:Ljava/lang/String;

    .line 145
    .line 146
    const/4 v3, 0x1

    .line 147
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    check-cast v3, Ljava/lang/String;

    .line 152
    .line 153
    iput-object v3, v2, Li2/E;->b:Ljava/lang/String;

    .line 154
    .line 155
    const/4 v3, 0x2

    .line 156
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    check-cast v1, Li2/t;

    .line 161
    .line 162
    if-eqz v1, :cond_3

    .line 163
    .line 164
    iput-object v1, v2, Li2/E;->c:Li2/t;

    .line 165
    .line 166
    return-object v2

    .line 167
    :cond_3
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 168
    .line 169
    const-string v2, "Nonnull field \"type\" is null."

    .line 170
    .line 171
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    throw v1

    .line 175
    :cond_4
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 176
    .line 177
    const-string v2, "Nonnull field \"id\" is null."

    .line 178
    .line 179
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    throw v1

    .line 183
    :pswitch_3
    invoke-virtual {v0, v1}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    check-cast v1, Ljava/util/ArrayList;

    .line 188
    .line 189
    new-instance v2, Li2/D;

    .line 190
    .line 191
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v3

    .line 198
    check-cast v3, Ljava/lang/String;

    .line 199
    .line 200
    iput-object v3, v2, Li2/D;->a:Ljava/lang/String;

    .line 201
    .line 202
    const/4 v3, 0x1

    .line 203
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v3

    .line 207
    check-cast v3, Ljava/lang/String;

    .line 208
    .line 209
    if-eqz v3, :cond_6

    .line 210
    .line 211
    iput-object v3, v2, Li2/D;->b:Ljava/lang/String;

    .line 212
    .line 213
    const/4 v3, 0x2

    .line 214
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    check-cast v1, Ljava/util/List;

    .line 219
    .line 220
    if-eqz v1, :cond_5

    .line 221
    .line 222
    iput-object v1, v2, Li2/D;->c:Ljava/util/List;

    .line 223
    .line 224
    return-object v2

    .line 225
    :cond_5
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 226
    .line 227
    invoke-direct {v1, v14}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    throw v1

    .line 231
    :cond_6
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 232
    .line 233
    invoke-direct {v1, v12}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    throw v1

    .line 237
    :pswitch_4
    invoke-virtual {v0, v1}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object v1

    .line 241
    check-cast v1, Ljava/util/ArrayList;

    .line 242
    .line 243
    new-instance v2, Li2/C;

    .line 244
    .line 245
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 246
    .line 247
    .line 248
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 249
    .line 250
    .line 251
    move-result-object v3

    .line 252
    check-cast v3, Ljava/lang/String;

    .line 253
    .line 254
    if-eqz v3, :cond_a

    .line 255
    .line 256
    iput-object v3, v2, Li2/C;->a:Ljava/lang/String;

    .line 257
    .line 258
    const/4 v3, 0x1

    .line 259
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v3

    .line 263
    check-cast v3, Ljava/lang/String;

    .line 264
    .line 265
    iput-object v3, v2, Li2/C;->b:Ljava/lang/String;

    .line 266
    .line 267
    const/4 v3, 0x2

    .line 268
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v3

    .line 272
    check-cast v3, Ljava/lang/String;

    .line 273
    .line 274
    if-eqz v3, :cond_9

    .line 275
    .line 276
    iput-object v3, v2, Li2/C;->c:Ljava/lang/String;

    .line 277
    .line 278
    const/4 v3, 0x3

    .line 279
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    move-result-object v3

    .line 283
    check-cast v3, Ljava/util/List;

    .line 284
    .line 285
    if-eqz v3, :cond_8

    .line 286
    .line 287
    iput-object v3, v2, Li2/C;->d:Ljava/util/List;

    .line 288
    .line 289
    const/4 v3, 0x4

    .line 290
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v3

    .line 294
    check-cast v3, Ljava/util/List;

    .line 295
    .line 296
    if-eqz v3, :cond_7

    .line 297
    .line 298
    iput-object v3, v2, Li2/C;->e:Ljava/util/List;

    .line 299
    .line 300
    const/4 v3, 0x5

    .line 301
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v1

    .line 305
    check-cast v1, Li2/m;

    .line 306
    .line 307
    iput-object v1, v2, Li2/C;->f:Li2/m;

    .line 308
    .line 309
    return-object v2

    .line 310
    :cond_7
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 311
    .line 312
    const-string v2, "Nonnull field \"pricingPhases\" is null."

    .line 313
    .line 314
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 315
    .line 316
    .line 317
    throw v1

    .line 318
    :cond_8
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 319
    .line 320
    const-string v2, "Nonnull field \"offerTags\" is null."

    .line 321
    .line 322
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    throw v1

    .line 326
    :cond_9
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 327
    .line 328
    const-string v2, "Nonnull field \"offerToken\" is null."

    .line 329
    .line 330
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 331
    .line 332
    .line 333
    throw v1

    .line 334
    :cond_a
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 335
    .line 336
    const-string v2, "Nonnull field \"basePlanId\" is null."

    .line 337
    .line 338
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 339
    .line 340
    .line 341
    throw v1

    .line 342
    :pswitch_5
    invoke-virtual {v0, v1}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 343
    .line 344
    .line 345
    move-result-object v1

    .line 346
    check-cast v1, Ljava/util/ArrayList;

    .line 347
    .line 348
    new-instance v2, Li2/y;

    .line 349
    .line 350
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 351
    .line 352
    .line 353
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    move-result-object v3

    .line 357
    check-cast v3, Li2/l;

    .line 358
    .line 359
    if-eqz v3, :cond_c

    .line 360
    .line 361
    iput-object v3, v2, Li2/y;->a:Li2/l;

    .line 362
    .line 363
    const/4 v3, 0x1

    .line 364
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v1

    .line 368
    check-cast v1, Ljava/util/List;

    .line 369
    .line 370
    if-eqz v1, :cond_b

    .line 371
    .line 372
    iput-object v1, v2, Li2/y;->b:Ljava/util/List;

    .line 373
    .line 374
    return-object v2

    .line 375
    :cond_b
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 376
    .line 377
    invoke-direct {v1, v11}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 378
    .line 379
    .line 380
    throw v1

    .line 381
    :cond_c
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 382
    .line 383
    invoke-direct {v1, v15}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    throw v1

    .line 387
    :pswitch_6
    invoke-virtual {v0, v1}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 388
    .line 389
    .line 390
    move-result-object v1

    .line 391
    check-cast v1, Ljava/util/ArrayList;

    .line 392
    .line 393
    new-instance v2, Li2/w;

    .line 394
    .line 395
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 396
    .line 397
    .line 398
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 399
    .line 400
    .line 401
    move-result-object v3

    .line 402
    check-cast v3, Li2/l;

    .line 403
    .line 404
    if-eqz v3, :cond_e

    .line 405
    .line 406
    iput-object v3, v2, Li2/w;->a:Li2/l;

    .line 407
    .line 408
    const/4 v3, 0x1

    .line 409
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 410
    .line 411
    .line 412
    move-result-object v1

    .line 413
    check-cast v1, Ljava/util/List;

    .line 414
    .line 415
    if-eqz v1, :cond_d

    .line 416
    .line 417
    iput-object v1, v2, Li2/w;->b:Ljava/util/List;

    .line 418
    .line 419
    return-object v2

    .line 420
    :cond_d
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 421
    .line 422
    invoke-direct {v1, v11}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 423
    .line 424
    .line 425
    throw v1

    .line 426
    :cond_e
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 427
    .line 428
    invoke-direct {v1, v15}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 429
    .line 430
    .line 431
    throw v1

    .line 432
    :pswitch_7
    invoke-virtual {v0, v1}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 433
    .line 434
    .line 435
    move-result-object v1

    .line 436
    check-cast v1, Ljava/util/ArrayList;

    .line 437
    .line 438
    new-instance v2, Li2/v;

    .line 439
    .line 440
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 441
    .line 442
    .line 443
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 444
    .line 445
    .line 446
    move-result-object v3

    .line 447
    check-cast v3, Ljava/lang/Long;

    .line 448
    .line 449
    if-eqz v3, :cond_14

    .line 450
    .line 451
    iput-object v3, v2, Li2/v;->a:Ljava/lang/Long;

    .line 452
    .line 453
    const/4 v3, 0x1

    .line 454
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 455
    .line 456
    .line 457
    move-result-object v3

    .line 458
    check-cast v3, Ljava/lang/Long;

    .line 459
    .line 460
    if-eqz v3, :cond_13

    .line 461
    .line 462
    iput-object v3, v2, Li2/v;->b:Ljava/lang/Long;

    .line 463
    .line 464
    const/4 v3, 0x2

    .line 465
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 466
    .line 467
    .line 468
    move-result-object v3

    .line 469
    check-cast v3, Ljava/lang/String;

    .line 470
    .line 471
    iput-object v3, v2, Li2/v;->c:Ljava/lang/String;

    .line 472
    .line 473
    const/4 v3, 0x3

    .line 474
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 475
    .line 476
    .line 477
    move-result-object v3

    .line 478
    check-cast v3, Ljava/lang/String;

    .line 479
    .line 480
    if-eqz v3, :cond_12

    .line 481
    .line 482
    iput-object v3, v2, Li2/v;->d:Ljava/lang/String;

    .line 483
    .line 484
    const/4 v3, 0x4

    .line 485
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 486
    .line 487
    .line 488
    move-result-object v3

    .line 489
    check-cast v3, Ljava/lang/String;

    .line 490
    .line 491
    if-eqz v3, :cond_11

    .line 492
    .line 493
    iput-object v3, v2, Li2/v;->e:Ljava/lang/String;

    .line 494
    .line 495
    const/4 v3, 0x5

    .line 496
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 497
    .line 498
    .line 499
    move-result-object v3

    .line 500
    check-cast v3, Ljava/lang/String;

    .line 501
    .line 502
    if-eqz v3, :cond_10

    .line 503
    .line 504
    iput-object v3, v2, Li2/v;->f:Ljava/lang/String;

    .line 505
    .line 506
    const/4 v3, 0x6

    .line 507
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 508
    .line 509
    .line 510
    move-result-object v1

    .line 511
    check-cast v1, Ljava/util/List;

    .line 512
    .line 513
    if-eqz v1, :cond_f

    .line 514
    .line 515
    iput-object v1, v2, Li2/v;->g:Ljava/util/List;

    .line 516
    .line 517
    return-object v2

    .line 518
    :cond_f
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 519
    .line 520
    invoke-direct {v1, v14}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 521
    .line 522
    .line 523
    throw v1

    .line 524
    :cond_10
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 525
    .line 526
    invoke-direct {v1, v7}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 527
    .line 528
    .line 529
    throw v1

    .line 530
    :cond_11
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 531
    .line 532
    invoke-direct {v1, v13}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 533
    .line 534
    .line 535
    throw v1

    .line 536
    :cond_12
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 537
    .line 538
    invoke-direct {v1, v8}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 539
    .line 540
    .line 541
    throw v1

    .line 542
    :cond_13
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 543
    .line 544
    invoke-direct {v1, v9}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 545
    .line 546
    .line 547
    throw v1

    .line 548
    :cond_14
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 549
    .line 550
    invoke-direct {v1, v10}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 551
    .line 552
    .line 553
    throw v1

    .line 554
    :pswitch_8
    invoke-virtual {v0, v1}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 555
    .line 556
    .line 557
    move-result-object v1

    .line 558
    check-cast v1, Ljava/util/ArrayList;

    .line 559
    .line 560
    new-instance v2, Li2/o;

    .line 561
    .line 562
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 563
    .line 564
    .line 565
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 566
    .line 567
    .line 568
    move-result-object v3

    .line 569
    check-cast v3, Ljava/util/List;

    .line 570
    .line 571
    if-eqz v3, :cond_16

    .line 572
    .line 573
    iput-object v3, v2, Li2/o;->a:Ljava/util/List;

    .line 574
    .line 575
    const/4 v3, 0x1

    .line 576
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 577
    .line 578
    .line 579
    move-result-object v1

    .line 580
    check-cast v1, Ljava/lang/String;

    .line 581
    .line 582
    if-eqz v1, :cond_15

    .line 583
    .line 584
    iput-object v1, v2, Li2/o;->b:Ljava/lang/String;

    .line 585
    .line 586
    return-object v2

    .line 587
    :cond_15
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 588
    .line 589
    invoke-direct {v1, v13}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 590
    .line 591
    .line 592
    throw v1

    .line 593
    :cond_16
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 594
    .line 595
    invoke-direct {v1, v14}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 596
    .line 597
    .line 598
    throw v1

    .line 599
    :pswitch_9
    invoke-virtual {v0, v1}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 600
    .line 601
    .line 602
    move-result-object v1

    .line 603
    check-cast v1, Ljava/util/ArrayList;

    .line 604
    .line 605
    new-instance v2, Li2/u;

    .line 606
    .line 607
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 608
    .line 609
    .line 610
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 611
    .line 612
    .line 613
    move-result-object v3

    .line 614
    check-cast v3, Ljava/lang/String;

    .line 615
    .line 616
    iput-object v3, v2, Li2/u;->a:Ljava/lang/String;

    .line 617
    .line 618
    const/4 v3, 0x1

    .line 619
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 620
    .line 621
    .line 622
    move-result-object v3

    .line 623
    check-cast v3, Ljava/lang/String;

    .line 624
    .line 625
    if-eqz v3, :cond_21

    .line 626
    .line 627
    iput-object v3, v2, Li2/u;->b:Ljava/lang/String;

    .line 628
    .line 629
    const/4 v3, 0x2

    .line 630
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 631
    .line 632
    .line 633
    move-result-object v3

    .line 634
    check-cast v3, Ljava/lang/Long;

    .line 635
    .line 636
    if-eqz v3, :cond_20

    .line 637
    .line 638
    iput-object v3, v2, Li2/u;->c:Ljava/lang/Long;

    .line 639
    .line 640
    const/4 v3, 0x3

    .line 641
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 642
    .line 643
    .line 644
    move-result-object v3

    .line 645
    check-cast v3, Ljava/lang/String;

    .line 646
    .line 647
    if-eqz v3, :cond_1f

    .line 648
    .line 649
    iput-object v3, v2, Li2/u;->d:Ljava/lang/String;

    .line 650
    .line 651
    const/4 v3, 0x4

    .line 652
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 653
    .line 654
    .line 655
    move-result-object v3

    .line 656
    check-cast v3, Ljava/lang/String;

    .line 657
    .line 658
    if-eqz v3, :cond_1e

    .line 659
    .line 660
    iput-object v3, v2, Li2/u;->e:Ljava/lang/String;

    .line 661
    .line 662
    const/4 v3, 0x5

    .line 663
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 664
    .line 665
    .line 666
    move-result-object v3

    .line 667
    check-cast v3, Ljava/util/List;

    .line 668
    .line 669
    if-eqz v3, :cond_1d

    .line 670
    .line 671
    iput-object v3, v2, Li2/u;->f:Ljava/util/List;

    .line 672
    .line 673
    const/4 v3, 0x6

    .line 674
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 675
    .line 676
    .line 677
    move-result-object v3

    .line 678
    check-cast v3, Ljava/lang/Boolean;

    .line 679
    .line 680
    if-eqz v3, :cond_1c

    .line 681
    .line 682
    iput-object v3, v2, Li2/u;->g:Ljava/lang/Boolean;

    .line 683
    .line 684
    const/4 v3, 0x7

    .line 685
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 686
    .line 687
    .line 688
    move-result-object v3

    .line 689
    check-cast v3, Ljava/lang/String;

    .line 690
    .line 691
    if-eqz v3, :cond_1b

    .line 692
    .line 693
    iput-object v3, v2, Li2/u;->h:Ljava/lang/String;

    .line 694
    .line 695
    const/16 v3, 0x8

    .line 696
    .line 697
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 698
    .line 699
    .line 700
    move-result-object v3

    .line 701
    check-cast v3, Ljava/lang/String;

    .line 702
    .line 703
    if-eqz v3, :cond_1a

    .line 704
    .line 705
    iput-object v3, v2, Li2/u;->i:Ljava/lang/String;

    .line 706
    .line 707
    const/16 v3, 0x9

    .line 708
    .line 709
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 710
    .line 711
    .line 712
    move-result-object v3

    .line 713
    check-cast v3, Ljava/lang/Boolean;

    .line 714
    .line 715
    if-eqz v3, :cond_19

    .line 716
    .line 717
    iput-object v3, v2, Li2/u;->j:Ljava/lang/Boolean;

    .line 718
    .line 719
    const/16 v3, 0xa

    .line 720
    .line 721
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 722
    .line 723
    .line 724
    move-result-object v3

    .line 725
    check-cast v3, Ljava/lang/Long;

    .line 726
    .line 727
    if-eqz v3, :cond_18

    .line 728
    .line 729
    iput-object v3, v2, Li2/u;->k:Ljava/lang/Long;

    .line 730
    .line 731
    const/16 v3, 0xb

    .line 732
    .line 733
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 734
    .line 735
    .line 736
    move-result-object v3

    .line 737
    check-cast v3, Li2/x;

    .line 738
    .line 739
    if-eqz v3, :cond_17

    .line 740
    .line 741
    iput-object v3, v2, Li2/u;->l:Li2/x;

    .line 742
    .line 743
    const/16 v3, 0xc

    .line 744
    .line 745
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 746
    .line 747
    .line 748
    move-result-object v3

    .line 749
    check-cast v3, Li2/e;

    .line 750
    .line 751
    iput-object v3, v2, Li2/u;->m:Li2/e;

    .line 752
    .line 753
    const/16 v3, 0xd

    .line 754
    .line 755
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 756
    .line 757
    .line 758
    move-result-object v1

    .line 759
    check-cast v1, Li2/o;

    .line 760
    .line 761
    iput-object v1, v2, Li2/u;->n:Li2/o;

    .line 762
    .line 763
    return-object v2

    .line 764
    :cond_17
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 765
    .line 766
    const-string v2, "Nonnull field \"purchaseState\" is null."

    .line 767
    .line 768
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 769
    .line 770
    .line 771
    throw v1

    .line 772
    :cond_18
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 773
    .line 774
    invoke-direct {v1, v10}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 775
    .line 776
    .line 777
    throw v1

    .line 778
    :cond_19
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 779
    .line 780
    const-string v2, "Nonnull field \"isAcknowledged\" is null."

    .line 781
    .line 782
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 783
    .line 784
    .line 785
    throw v1

    .line 786
    :cond_1a
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 787
    .line 788
    const-string v2, "Nonnull field \"developerPayload\" is null."

    .line 789
    .line 790
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 791
    .line 792
    .line 793
    throw v1

    .line 794
    :cond_1b
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 795
    .line 796
    invoke-direct {v1, v8}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 797
    .line 798
    .line 799
    throw v1

    .line 800
    :cond_1c
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 801
    .line 802
    const-string v2, "Nonnull field \"isAutoRenewing\" is null."

    .line 803
    .line 804
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 805
    .line 806
    .line 807
    throw v1

    .line 808
    :cond_1d
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 809
    .line 810
    invoke-direct {v1, v14}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 811
    .line 812
    .line 813
    throw v1

    .line 814
    :cond_1e
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 815
    .line 816
    invoke-direct {v1, v7}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 817
    .line 818
    .line 819
    throw v1

    .line 820
    :cond_1f
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 821
    .line 822
    invoke-direct {v1, v13}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 823
    .line 824
    .line 825
    throw v1

    .line 826
    :cond_20
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 827
    .line 828
    invoke-direct {v1, v9}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 829
    .line 830
    .line 831
    throw v1

    .line 832
    :cond_21
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 833
    .line 834
    const-string v2, "Nonnull field \"packageName\" is null."

    .line 835
    .line 836
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 837
    .line 838
    .line 839
    throw v1

    .line 840
    :pswitch_a
    invoke-virtual {v0, v1}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 841
    .line 842
    .line 843
    move-result-object v1

    .line 844
    check-cast v1, Ljava/util/ArrayList;

    .line 845
    .line 846
    new-instance v2, Li2/q;

    .line 847
    .line 848
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 849
    .line 850
    .line 851
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 852
    .line 853
    .line 854
    move-result-object v3

    .line 855
    check-cast v3, Ljava/lang/Long;

    .line 856
    .line 857
    if-eqz v3, :cond_27

    .line 858
    .line 859
    iput-object v3, v2, Li2/q;->a:Ljava/lang/Long;

    .line 860
    .line 861
    const/4 v3, 0x1

    .line 862
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 863
    .line 864
    .line 865
    move-result-object v3

    .line 866
    check-cast v3, Li2/A;

    .line 867
    .line 868
    if-eqz v3, :cond_26

    .line 869
    .line 870
    iput-object v3, v2, Li2/q;->b:Li2/A;

    .line 871
    .line 872
    const/4 v3, 0x2

    .line 873
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 874
    .line 875
    .line 876
    move-result-object v3

    .line 877
    check-cast v3, Ljava/lang/Long;

    .line 878
    .line 879
    if-eqz v3, :cond_25

    .line 880
    .line 881
    iput-object v3, v2, Li2/q;->c:Ljava/lang/Long;

    .line 882
    .line 883
    const/4 v3, 0x3

    .line 884
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 885
    .line 886
    .line 887
    move-result-object v3

    .line 888
    check-cast v3, Ljava/lang/String;

    .line 889
    .line 890
    if-eqz v3, :cond_24

    .line 891
    .line 892
    iput-object v3, v2, Li2/q;->d:Ljava/lang/String;

    .line 893
    .line 894
    const/4 v3, 0x4

    .line 895
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 896
    .line 897
    .line 898
    move-result-object v3

    .line 899
    check-cast v3, Ljava/lang/String;

    .line 900
    .line 901
    if-eqz v3, :cond_23

    .line 902
    .line 903
    iput-object v3, v2, Li2/q;->e:Ljava/lang/String;

    .line 904
    .line 905
    const/4 v3, 0x5

    .line 906
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 907
    .line 908
    .line 909
    move-result-object v1

    .line 910
    check-cast v1, Ljava/lang/String;

    .line 911
    .line 912
    if-eqz v1, :cond_22

    .line 913
    .line 914
    iput-object v1, v2, Li2/q;->f:Ljava/lang/String;

    .line 915
    .line 916
    return-object v2

    .line 917
    :cond_22
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 918
    .line 919
    invoke-direct {v1, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 920
    .line 921
    .line 922
    throw v1

    .line 923
    :cond_23
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 924
    .line 925
    invoke-direct {v1, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 926
    .line 927
    .line 928
    throw v1

    .line 929
    :cond_24
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 930
    .line 931
    const-string v2, "Nonnull field \"billingPeriod\" is null."

    .line 932
    .line 933
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 934
    .line 935
    .line 936
    throw v1

    .line 937
    :cond_25
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 938
    .line 939
    invoke-direct {v1, v6}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 940
    .line 941
    .line 942
    throw v1

    .line 943
    :cond_26
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 944
    .line 945
    const-string v2, "Nonnull field \"recurrenceMode\" is null."

    .line 946
    .line 947
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 948
    .line 949
    .line 950
    throw v1

    .line 951
    :cond_27
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 952
    .line 953
    const-string v2, "Nonnull field \"billingCycleCount\" is null."

    .line 954
    .line 955
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 956
    .line 957
    .line 958
    throw v1

    .line 959
    :pswitch_b
    invoke-virtual {v0, v1}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 960
    .line 961
    .line 962
    move-result-object v1

    .line 963
    check-cast v1, Ljava/util/ArrayList;

    .line 964
    .line 965
    new-instance v2, Li2/j;

    .line 966
    .line 967
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 968
    .line 969
    .line 970
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 971
    .line 972
    .line 973
    move-result-object v3

    .line 974
    check-cast v3, Ljava/lang/String;

    .line 975
    .line 976
    if-eqz v3, :cond_29

    .line 977
    .line 978
    iput-object v3, v2, Li2/j;->a:Ljava/lang/String;

    .line 979
    .line 980
    const/4 v3, 0x1

    .line 981
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 982
    .line 983
    .line 984
    move-result-object v3

    .line 985
    check-cast v3, Li2/B;

    .line 986
    .line 987
    if-eqz v3, :cond_28

    .line 988
    .line 989
    iput-object v3, v2, Li2/j;->b:Li2/B;

    .line 990
    .line 991
    const/4 v3, 0x2

    .line 992
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 993
    .line 994
    .line 995
    move-result-object v3

    .line 996
    check-cast v3, Ljava/lang/String;

    .line 997
    .line 998
    iput-object v3, v2, Li2/j;->c:Ljava/lang/String;

    .line 999
    .line 1000
    const/4 v3, 0x3

    .line 1001
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1002
    .line 1003
    .line 1004
    move-result-object v3

    .line 1005
    check-cast v3, Ljava/lang/String;

    .line 1006
    .line 1007
    iput-object v3, v2, Li2/j;->d:Ljava/lang/String;

    .line 1008
    .line 1009
    const/4 v3, 0x4

    .line 1010
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1011
    .line 1012
    .line 1013
    move-result-object v3

    .line 1014
    check-cast v3, Ljava/lang/String;

    .line 1015
    .line 1016
    iput-object v3, v2, Li2/j;->e:Ljava/lang/String;

    .line 1017
    .line 1018
    const/4 v3, 0x5

    .line 1019
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1020
    .line 1021
    .line 1022
    move-result-object v3

    .line 1023
    check-cast v3, Ljava/lang/String;

    .line 1024
    .line 1025
    iput-object v3, v2, Li2/j;->f:Ljava/lang/String;

    .line 1026
    .line 1027
    const/4 v3, 0x6

    .line 1028
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1029
    .line 1030
    .line 1031
    move-result-object v1

    .line 1032
    check-cast v1, Ljava/lang/String;

    .line 1033
    .line 1034
    iput-object v1, v2, Li2/j;->g:Ljava/lang/String;

    .line 1035
    .line 1036
    return-object v2

    .line 1037
    :cond_28
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 1038
    .line 1039
    const-string v2, "Nonnull field \"replacementMode\" is null."

    .line 1040
    .line 1041
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1042
    .line 1043
    .line 1044
    throw v1

    .line 1045
    :cond_29
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 1046
    .line 1047
    const-string v2, "Nonnull field \"product\" is null."

    .line 1048
    .line 1049
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1050
    .line 1051
    .line 1052
    throw v1

    .line 1053
    :pswitch_c
    invoke-virtual {v0, v1}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 1054
    .line 1055
    .line 1056
    move-result-object v1

    .line 1057
    check-cast v1, Ljava/util/ArrayList;

    .line 1058
    .line 1059
    new-instance v2, Li2/i;

    .line 1060
    .line 1061
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 1062
    .line 1063
    .line 1064
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1065
    .line 1066
    .line 1067
    move-result-object v3

    .line 1068
    check-cast v3, Li2/l;

    .line 1069
    .line 1070
    if-eqz v3, :cond_2b

    .line 1071
    .line 1072
    iput-object v3, v2, Li2/i;->a:Li2/l;

    .line 1073
    .line 1074
    const/4 v3, 0x1

    .line 1075
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1076
    .line 1077
    .line 1078
    move-result-object v1

    .line 1079
    check-cast v1, Ljava/lang/String;

    .line 1080
    .line 1081
    if-eqz v1, :cond_2a

    .line 1082
    .line 1083
    iput-object v1, v2, Li2/i;->b:Ljava/lang/String;

    .line 1084
    .line 1085
    return-object v2

    .line 1086
    :cond_2a
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 1087
    .line 1088
    const-string v2, "Nonnull field \"countryCode\" is null."

    .line 1089
    .line 1090
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1091
    .line 1092
    .line 1093
    throw v1

    .line 1094
    :cond_2b
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 1095
    .line 1096
    invoke-direct {v1, v15}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1097
    .line 1098
    .line 1099
    throw v1

    .line 1100
    :pswitch_d
    invoke-virtual {v0, v1}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 1101
    .line 1102
    .line 1103
    move-result-object v1

    .line 1104
    check-cast v1, Ljava/util/ArrayList;

    .line 1105
    .line 1106
    new-instance v2, Li2/f;

    .line 1107
    .line 1108
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 1109
    .line 1110
    .line 1111
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1112
    .line 1113
    .line 1114
    move-result-object v3

    .line 1115
    check-cast v3, Li2/l;

    .line 1116
    .line 1117
    if-eqz v3, :cond_2d

    .line 1118
    .line 1119
    iput-object v3, v2, Li2/f;->a:Li2/l;

    .line 1120
    .line 1121
    const/4 v3, 0x1

    .line 1122
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1123
    .line 1124
    .line 1125
    move-result-object v1

    .line 1126
    check-cast v1, Ljava/lang/String;

    .line 1127
    .line 1128
    if-eqz v1, :cond_2c

    .line 1129
    .line 1130
    iput-object v1, v2, Li2/f;->b:Ljava/lang/String;

    .line 1131
    .line 1132
    return-object v2

    .line 1133
    :cond_2c
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 1134
    .line 1135
    invoke-direct {v1, v12}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1136
    .line 1137
    .line 1138
    throw v1

    .line 1139
    :cond_2d
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 1140
    .line 1141
    invoke-direct {v1, v15}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1142
    .line 1143
    .line 1144
    throw v1

    .line 1145
    :pswitch_e
    invoke-virtual {v0, v1}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 1146
    .line 1147
    .line 1148
    move-result-object v1

    .line 1149
    check-cast v1, Ljava/util/ArrayList;

    .line 1150
    .line 1151
    new-instance v2, Li2/s;

    .line 1152
    .line 1153
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 1154
    .line 1155
    .line 1156
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1157
    .line 1158
    .line 1159
    move-result-object v3

    .line 1160
    check-cast v3, Li2/l;

    .line 1161
    .line 1162
    if-eqz v3, :cond_2f

    .line 1163
    .line 1164
    iput-object v3, v2, Li2/s;->a:Li2/l;

    .line 1165
    .line 1166
    const/4 v3, 0x1

    .line 1167
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1168
    .line 1169
    .line 1170
    move-result-object v1

    .line 1171
    check-cast v1, Ljava/util/List;

    .line 1172
    .line 1173
    if-eqz v1, :cond_2e

    .line 1174
    .line 1175
    iput-object v1, v2, Li2/s;->b:Ljava/util/List;

    .line 1176
    .line 1177
    return-object v2

    .line 1178
    :cond_2e
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 1179
    .line 1180
    const-string v2, "Nonnull field \"productDetails\" is null."

    .line 1181
    .line 1182
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1183
    .line 1184
    .line 1185
    throw v1

    .line 1186
    :cond_2f
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 1187
    .line 1188
    invoke-direct {v1, v15}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1189
    .line 1190
    .line 1191
    throw v1

    .line 1192
    :pswitch_f
    invoke-virtual {v0, v1}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 1193
    .line 1194
    .line 1195
    move-result-object v1

    .line 1196
    check-cast v1, Ljava/util/ArrayList;

    .line 1197
    .line 1198
    new-instance v4, Li2/r;

    .line 1199
    .line 1200
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 1201
    .line 1202
    .line 1203
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1204
    .line 1205
    .line 1206
    move-result-object v3

    .line 1207
    check-cast v3, Ljava/lang/String;

    .line 1208
    .line 1209
    if-eqz v3, :cond_34

    .line 1210
    .line 1211
    iput-object v3, v4, Li2/r;->a:Ljava/lang/String;

    .line 1212
    .line 1213
    const/4 v3, 0x1

    .line 1214
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1215
    .line 1216
    .line 1217
    move-result-object v3

    .line 1218
    check-cast v3, Ljava/lang/String;

    .line 1219
    .line 1220
    if-eqz v3, :cond_33

    .line 1221
    .line 1222
    iput-object v3, v4, Li2/r;->b:Ljava/lang/String;

    .line 1223
    .line 1224
    const/4 v3, 0x2

    .line 1225
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1226
    .line 1227
    .line 1228
    move-result-object v3

    .line 1229
    check-cast v3, Ljava/lang/String;

    .line 1230
    .line 1231
    if-eqz v3, :cond_32

    .line 1232
    .line 1233
    iput-object v3, v4, Li2/r;->c:Ljava/lang/String;

    .line 1234
    .line 1235
    const/4 v3, 0x3

    .line 1236
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1237
    .line 1238
    .line 1239
    move-result-object v3

    .line 1240
    check-cast v3, Li2/t;

    .line 1241
    .line 1242
    if-eqz v3, :cond_31

    .line 1243
    .line 1244
    iput-object v3, v4, Li2/r;->d:Li2/t;

    .line 1245
    .line 1246
    const/4 v2, 0x4

    .line 1247
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1248
    .line 1249
    .line 1250
    move-result-object v2

    .line 1251
    check-cast v2, Ljava/lang/String;

    .line 1252
    .line 1253
    if-eqz v2, :cond_30

    .line 1254
    .line 1255
    iput-object v2, v4, Li2/r;->e:Ljava/lang/String;

    .line 1256
    .line 1257
    const/4 v2, 0x5

    .line 1258
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1259
    .line 1260
    .line 1261
    move-result-object v2

    .line 1262
    check-cast v2, Li2/n;

    .line 1263
    .line 1264
    iput-object v2, v4, Li2/r;->f:Li2/n;

    .line 1265
    .line 1266
    const/4 v2, 0x6

    .line 1267
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1268
    .line 1269
    .line 1270
    move-result-object v1

    .line 1271
    check-cast v1, Ljava/util/List;

    .line 1272
    .line 1273
    iput-object v1, v4, Li2/r;->g:Ljava/util/List;

    .line 1274
    .line 1275
    return-object v4

    .line 1276
    :cond_30
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 1277
    .line 1278
    const-string v2, "Nonnull field \"title\" is null."

    .line 1279
    .line 1280
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1281
    .line 1282
    .line 1283
    throw v1

    .line 1284
    :cond_31
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 1285
    .line 1286
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1287
    .line 1288
    .line 1289
    throw v1

    .line 1290
    :cond_32
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 1291
    .line 1292
    move-object/from16 v4, v16

    .line 1293
    .line 1294
    invoke-direct {v1, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1295
    .line 1296
    .line 1297
    throw v1

    .line 1298
    :cond_33
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 1299
    .line 1300
    const-string v2, "Nonnull field \"name\" is null."

    .line 1301
    .line 1302
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1303
    .line 1304
    .line 1305
    throw v1

    .line 1306
    :cond_34
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 1307
    .line 1308
    const-string v2, "Nonnull field \"description\" is null."

    .line 1309
    .line 1310
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1311
    .line 1312
    .line 1313
    throw v1

    .line 1314
    :pswitch_10
    invoke-virtual {v0, v1}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 1315
    .line 1316
    .line 1317
    move-result-object v1

    .line 1318
    check-cast v1, Ljava/util/ArrayList;

    .line 1319
    .line 1320
    new-instance v2, Li2/n;

    .line 1321
    .line 1322
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 1323
    .line 1324
    .line 1325
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1326
    .line 1327
    .line 1328
    move-result-object v3

    .line 1329
    check-cast v3, Ljava/lang/Long;

    .line 1330
    .line 1331
    if-eqz v3, :cond_37

    .line 1332
    .line 1333
    iput-object v3, v2, Li2/n;->a:Ljava/lang/Long;

    .line 1334
    .line 1335
    const/4 v3, 0x1

    .line 1336
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1337
    .line 1338
    .line 1339
    move-result-object v3

    .line 1340
    check-cast v3, Ljava/lang/String;

    .line 1341
    .line 1342
    if-eqz v3, :cond_36

    .line 1343
    .line 1344
    iput-object v3, v2, Li2/n;->b:Ljava/lang/String;

    .line 1345
    .line 1346
    const/4 v3, 0x2

    .line 1347
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1348
    .line 1349
    .line 1350
    move-result-object v1

    .line 1351
    check-cast v1, Ljava/lang/String;

    .line 1352
    .line 1353
    if-eqz v1, :cond_35

    .line 1354
    .line 1355
    iput-object v1, v2, Li2/n;->c:Ljava/lang/String;

    .line 1356
    .line 1357
    return-object v2

    .line 1358
    :cond_35
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 1359
    .line 1360
    invoke-direct {v1, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1361
    .line 1362
    .line 1363
    throw v1

    .line 1364
    :cond_36
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 1365
    .line 1366
    invoke-direct {v1, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1367
    .line 1368
    .line 1369
    throw v1

    .line 1370
    :cond_37
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 1371
    .line 1372
    invoke-direct {v1, v6}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1373
    .line 1374
    .line 1375
    throw v1

    .line 1376
    :pswitch_11
    invoke-virtual {v0, v1}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 1377
    .line 1378
    .line 1379
    move-result-object v1

    .line 1380
    check-cast v1, Ljava/util/ArrayList;

    .line 1381
    .line 1382
    new-instance v2, Li2/l;

    .line 1383
    .line 1384
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 1385
    .line 1386
    .line 1387
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1388
    .line 1389
    .line 1390
    move-result-object v3

    .line 1391
    check-cast v3, Li2/k;

    .line 1392
    .line 1393
    if-eqz v3, :cond_39

    .line 1394
    .line 1395
    iput-object v3, v2, Li2/l;->a:Li2/k;

    .line 1396
    .line 1397
    const/4 v3, 0x1

    .line 1398
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1399
    .line 1400
    .line 1401
    move-result-object v1

    .line 1402
    check-cast v1, Ljava/lang/String;

    .line 1403
    .line 1404
    if-eqz v1, :cond_38

    .line 1405
    .line 1406
    iput-object v1, v2, Li2/l;->b:Ljava/lang/String;

    .line 1407
    .line 1408
    return-object v2

    .line 1409
    :cond_38
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 1410
    .line 1411
    const-string v2, "Nonnull field \"debugMessage\" is null."

    .line 1412
    .line 1413
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1414
    .line 1415
    .line 1416
    throw v1

    .line 1417
    :cond_39
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 1418
    .line 1419
    const-string v2, "Nonnull field \"responseCode\" is null."

    .line 1420
    .line 1421
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1422
    .line 1423
    .line 1424
    throw v1

    .line 1425
    :pswitch_12
    invoke-virtual {v0, v1}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 1426
    .line 1427
    .line 1428
    move-result-object v1

    .line 1429
    check-cast v1, Ljava/util/ArrayList;

    .line 1430
    .line 1431
    new-instance v2, Li2/e;

    .line 1432
    .line 1433
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 1434
    .line 1435
    .line 1436
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1437
    .line 1438
    .line 1439
    move-result-object v3

    .line 1440
    check-cast v3, Ljava/lang/String;

    .line 1441
    .line 1442
    iput-object v3, v2, Li2/e;->a:Ljava/lang/String;

    .line 1443
    .line 1444
    const/4 v3, 0x1

    .line 1445
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1446
    .line 1447
    .line 1448
    move-result-object v1

    .line 1449
    check-cast v1, Ljava/lang/String;

    .line 1450
    .line 1451
    iput-object v1, v2, Li2/e;->b:Ljava/lang/String;

    .line 1452
    .line 1453
    return-object v2

    .line 1454
    :pswitch_13
    move-object/from16 v4, v16

    .line 1455
    .line 1456
    invoke-virtual {v0, v1}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 1457
    .line 1458
    .line 1459
    move-result-object v1

    .line 1460
    check-cast v1, Ljava/util/ArrayList;

    .line 1461
    .line 1462
    new-instance v5, Li2/z;

    .line 1463
    .line 1464
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 1465
    .line 1466
    .line 1467
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1468
    .line 1469
    .line 1470
    move-result-object v3

    .line 1471
    check-cast v3, Ljava/lang/String;

    .line 1472
    .line 1473
    if-eqz v3, :cond_3b

    .line 1474
    .line 1475
    iput-object v3, v5, Li2/z;->a:Ljava/lang/String;

    .line 1476
    .line 1477
    const/4 v3, 0x1

    .line 1478
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1479
    .line 1480
    .line 1481
    move-result-object v1

    .line 1482
    check-cast v1, Li2/t;

    .line 1483
    .line 1484
    if-eqz v1, :cond_3a

    .line 1485
    .line 1486
    iput-object v1, v5, Li2/z;->b:Li2/t;

    .line 1487
    .line 1488
    return-object v5

    .line 1489
    :cond_3a
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 1490
    .line 1491
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1492
    .line 1493
    .line 1494
    throw v1

    .line 1495
    :cond_3b
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 1496
    .line 1497
    invoke-direct {v1, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1498
    .line 1499
    .line 1500
    throw v1

    .line 1501
    :pswitch_14
    invoke-virtual {v0, v1}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 1502
    .line 1503
    .line 1504
    move-result-object v1

    .line 1505
    if-nez v1, :cond_3c

    .line 1506
    .line 1507
    goto :goto_0

    .line 1508
    :cond_3c
    invoke-static {}, Li2/A;->values()[Li2/A;

    .line 1509
    .line 1510
    .line 1511
    move-result-object v2

    .line 1512
    check-cast v1, Ljava/lang/Long;

    .line 1513
    .line 1514
    invoke-virtual {v1}, Ljava/lang/Long;->intValue()I

    .line 1515
    .line 1516
    .line 1517
    move-result v1

    .line 1518
    aget-object v17, v2, v1

    .line 1519
    .line 1520
    :goto_0
    return-object v17

    .line 1521
    :pswitch_15
    invoke-virtual {v0, v1}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 1522
    .line 1523
    .line 1524
    move-result-object v1

    .line 1525
    if-nez v1, :cond_3d

    .line 1526
    .line 1527
    goto :goto_1

    .line 1528
    :cond_3d
    invoke-static {}, Li2/x;->values()[Li2/x;

    .line 1529
    .line 1530
    .line 1531
    move-result-object v2

    .line 1532
    check-cast v1, Ljava/lang/Long;

    .line 1533
    .line 1534
    invoke-virtual {v1}, Ljava/lang/Long;->intValue()I

    .line 1535
    .line 1536
    .line 1537
    move-result v1

    .line 1538
    aget-object v17, v2, v1

    .line 1539
    .line 1540
    :goto_1
    return-object v17

    .line 1541
    :pswitch_16
    invoke-virtual {v0, v1}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 1542
    .line 1543
    .line 1544
    move-result-object v1

    .line 1545
    if-nez v1, :cond_3e

    .line 1546
    .line 1547
    goto :goto_2

    .line 1548
    :cond_3e
    invoke-static {}, Li2/h;->values()[Li2/h;

    .line 1549
    .line 1550
    .line 1551
    move-result-object v2

    .line 1552
    check-cast v1, Ljava/lang/Long;

    .line 1553
    .line 1554
    invoke-virtual {v1}, Ljava/lang/Long;->intValue()I

    .line 1555
    .line 1556
    .line 1557
    move-result v1

    .line 1558
    aget-object v17, v2, v1

    .line 1559
    .line 1560
    :goto_2
    return-object v17

    .line 1561
    :pswitch_17
    invoke-virtual {v0, v1}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 1562
    .line 1563
    .line 1564
    move-result-object v1

    .line 1565
    if-nez v1, :cond_3f

    .line 1566
    .line 1567
    goto :goto_3

    .line 1568
    :cond_3f
    invoke-static {}, Li2/g;->values()[Li2/g;

    .line 1569
    .line 1570
    .line 1571
    move-result-object v2

    .line 1572
    check-cast v1, Ljava/lang/Long;

    .line 1573
    .line 1574
    invoke-virtual {v1}, Ljava/lang/Long;->intValue()I

    .line 1575
    .line 1576
    .line 1577
    move-result v1

    .line 1578
    aget-object v17, v2, v1

    .line 1579
    .line 1580
    :goto_3
    return-object v17

    .line 1581
    :pswitch_18
    invoke-virtual {v0, v1}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 1582
    .line 1583
    .line 1584
    move-result-object v1

    .line 1585
    if-nez v1, :cond_40

    .line 1586
    .line 1587
    goto :goto_4

    .line 1588
    :cond_40
    invoke-static {}, Li2/t;->values()[Li2/t;

    .line 1589
    .line 1590
    .line 1591
    move-result-object v2

    .line 1592
    check-cast v1, Ljava/lang/Long;

    .line 1593
    .line 1594
    invoke-virtual {v1}, Ljava/lang/Long;->intValue()I

    .line 1595
    .line 1596
    .line 1597
    move-result v1

    .line 1598
    aget-object v17, v2, v1

    .line 1599
    .line 1600
    :goto_4
    return-object v17

    .line 1601
    :pswitch_19
    invoke-virtual {v0, v1}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 1602
    .line 1603
    .line 1604
    move-result-object v1

    .line 1605
    if-nez v1, :cond_41

    .line 1606
    .line 1607
    goto :goto_5

    .line 1608
    :cond_41
    invoke-static {}, Li2/B;->values()[Li2/B;

    .line 1609
    .line 1610
    .line 1611
    move-result-object v2

    .line 1612
    check-cast v1, Ljava/lang/Long;

    .line 1613
    .line 1614
    invoke-virtual {v1}, Ljava/lang/Long;->intValue()I

    .line 1615
    .line 1616
    .line 1617
    move-result v1

    .line 1618
    aget-object v17, v2, v1

    .line 1619
    .line 1620
    :goto_5
    return-object v17

    .line 1621
    :pswitch_1a
    invoke-virtual {v0, v1}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 1622
    .line 1623
    .line 1624
    move-result-object v1

    .line 1625
    if-nez v1, :cond_42

    .line 1626
    .line 1627
    goto :goto_6

    .line 1628
    :cond_42
    invoke-static {}, Li2/k;->values()[Li2/k;

    .line 1629
    .line 1630
    .line 1631
    move-result-object v2

    .line 1632
    check-cast v1, Ljava/lang/Long;

    .line 1633
    .line 1634
    invoke-virtual {v1}, Ljava/lang/Long;->intValue()I

    .line 1635
    .line 1636
    .line 1637
    move-result v1

    .line 1638
    aget-object v17, v2, v1

    .line 1639
    .line 1640
    :goto_6
    return-object v17

    .line 1641
    :pswitch_data_0
    .packed-switch -0x7f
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

.method public final k(Lb2/q;Ljava/lang/Object;)V
    .locals 5

    .line 1
    instance-of v0, p2, Li2/k;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    const/16 v0, 0x81

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 9
    .line 10
    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    check-cast p2, Li2/k;

    .line 15
    .line 16
    iget p2, p2, Li2/k;->f:I

    .line 17
    .line 18
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    :goto_0
    invoke-virtual {p0, p1, v1}, Li2/d;->k(Lb2/q;Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_7

    .line 26
    .line 27
    :cond_1
    instance-of v0, p2, Li2/B;

    .line 28
    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    const/16 v0, 0x82

    .line 32
    .line 33
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 34
    .line 35
    .line 36
    if-nez p2, :cond_2

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    check-cast p2, Li2/B;

    .line 40
    .line 41
    iget p2, p2, Li2/B;->f:I

    .line 42
    .line 43
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    :goto_1
    invoke-virtual {p0, p1, v1}, Li2/d;->k(Lb2/q;Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    goto/16 :goto_7

    .line 51
    .line 52
    :cond_3
    instance-of v0, p2, Li2/t;

    .line 53
    .line 54
    if-eqz v0, :cond_5

    .line 55
    .line 56
    const/16 v0, 0x83

    .line 57
    .line 58
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 59
    .line 60
    .line 61
    if-nez p2, :cond_4

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_4
    check-cast p2, Li2/t;

    .line 65
    .line 66
    iget p2, p2, Li2/t;->f:I

    .line 67
    .line 68
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    :goto_2
    invoke-virtual {p0, p1, v1}, Li2/d;->k(Lb2/q;Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    goto/16 :goto_7

    .line 76
    .line 77
    :cond_5
    instance-of v0, p2, Li2/g;

    .line 78
    .line 79
    if-eqz v0, :cond_7

    .line 80
    .line 81
    const/16 v0, 0x84

    .line 82
    .line 83
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 84
    .line 85
    .line 86
    if-nez p2, :cond_6

    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_6
    check-cast p2, Li2/g;

    .line 90
    .line 91
    iget p2, p2, Li2/g;->f:I

    .line 92
    .line 93
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    :goto_3
    invoke-virtual {p0, p1, v1}, Li2/d;->k(Lb2/q;Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    goto/16 :goto_7

    .line 101
    .line 102
    :cond_7
    instance-of v0, p2, Li2/h;

    .line 103
    .line 104
    if-eqz v0, :cond_9

    .line 105
    .line 106
    const/16 v0, 0x85

    .line 107
    .line 108
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 109
    .line 110
    .line 111
    if-nez p2, :cond_8

    .line 112
    .line 113
    goto :goto_4

    .line 114
    :cond_8
    check-cast p2, Li2/h;

    .line 115
    .line 116
    iget p2, p2, Li2/h;->f:I

    .line 117
    .line 118
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    :goto_4
    invoke-virtual {p0, p1, v1}, Li2/d;->k(Lb2/q;Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    goto/16 :goto_7

    .line 126
    .line 127
    :cond_9
    instance-of v0, p2, Li2/x;

    .line 128
    .line 129
    if-eqz v0, :cond_b

    .line 130
    .line 131
    const/16 v0, 0x86

    .line 132
    .line 133
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 134
    .line 135
    .line 136
    if-nez p2, :cond_a

    .line 137
    .line 138
    goto :goto_5

    .line 139
    :cond_a
    check-cast p2, Li2/x;

    .line 140
    .line 141
    iget p2, p2, Li2/x;->f:I

    .line 142
    .line 143
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    :goto_5
    invoke-virtual {p0, p1, v1}, Li2/d;->k(Lb2/q;Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    goto/16 :goto_7

    .line 151
    .line 152
    :cond_b
    instance-of v0, p2, Li2/A;

    .line 153
    .line 154
    if-eqz v0, :cond_d

    .line 155
    .line 156
    const/16 v0, 0x87

    .line 157
    .line 158
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 159
    .line 160
    .line 161
    if-nez p2, :cond_c

    .line 162
    .line 163
    goto :goto_6

    .line 164
    :cond_c
    check-cast p2, Li2/A;

    .line 165
    .line 166
    iget p2, p2, Li2/A;->f:I

    .line 167
    .line 168
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    :goto_6
    invoke-virtual {p0, p1, v1}, Li2/d;->k(Lb2/q;Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    goto/16 :goto_7

    .line 176
    .line 177
    :cond_d
    instance-of v0, p2, Li2/z;

    .line 178
    .line 179
    const/4 v1, 0x2

    .line 180
    if-eqz v0, :cond_e

    .line 181
    .line 182
    const/16 v0, 0x88

    .line 183
    .line 184
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 185
    .line 186
    .line 187
    check-cast p2, Li2/z;

    .line 188
    .line 189
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 190
    .line 191
    .line 192
    new-instance v0, Ljava/util/ArrayList;

    .line 193
    .line 194
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 195
    .line 196
    .line 197
    iget-object v1, p2, Li2/z;->a:Ljava/lang/String;

    .line 198
    .line 199
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    iget-object p2, p2, Li2/z;->b:Li2/t;

    .line 203
    .line 204
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    invoke-virtual {p0, p1, v0}, Li2/d;->k(Lb2/q;Ljava/lang/Object;)V

    .line 208
    .line 209
    .line 210
    goto/16 :goto_7

    .line 211
    .line 212
    :cond_e
    instance-of v0, p2, Li2/e;

    .line 213
    .line 214
    if-eqz v0, :cond_f

    .line 215
    .line 216
    const/16 v0, 0x89

    .line 217
    .line 218
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 219
    .line 220
    .line 221
    check-cast p2, Li2/e;

    .line 222
    .line 223
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 224
    .line 225
    .line 226
    new-instance v0, Ljava/util/ArrayList;

    .line 227
    .line 228
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 229
    .line 230
    .line 231
    iget-object v1, p2, Li2/e;->a:Ljava/lang/String;

    .line 232
    .line 233
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    iget-object p2, p2, Li2/e;->b:Ljava/lang/String;

    .line 237
    .line 238
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    invoke-virtual {p0, p1, v0}, Li2/d;->k(Lb2/q;Ljava/lang/Object;)V

    .line 242
    .line 243
    .line 244
    goto/16 :goto_7

    .line 245
    .line 246
    :cond_f
    instance-of v0, p2, Li2/l;

    .line 247
    .line 248
    if-eqz v0, :cond_10

    .line 249
    .line 250
    const/16 v0, 0x8a

    .line 251
    .line 252
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 253
    .line 254
    .line 255
    check-cast p2, Li2/l;

    .line 256
    .line 257
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 258
    .line 259
    .line 260
    new-instance v0, Ljava/util/ArrayList;

    .line 261
    .line 262
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 263
    .line 264
    .line 265
    iget-object v1, p2, Li2/l;->a:Li2/k;

    .line 266
    .line 267
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 268
    .line 269
    .line 270
    iget-object p2, p2, Li2/l;->b:Ljava/lang/String;

    .line 271
    .line 272
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 273
    .line 274
    .line 275
    invoke-virtual {p0, p1, v0}, Li2/d;->k(Lb2/q;Ljava/lang/Object;)V

    .line 276
    .line 277
    .line 278
    goto/16 :goto_7

    .line 279
    .line 280
    :cond_10
    instance-of v0, p2, Li2/n;

    .line 281
    .line 282
    const/4 v2, 0x3

    .line 283
    if-eqz v0, :cond_11

    .line 284
    .line 285
    const/16 v0, 0x8b

    .line 286
    .line 287
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 288
    .line 289
    .line 290
    check-cast p2, Li2/n;

    .line 291
    .line 292
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 293
    .line 294
    .line 295
    new-instance v0, Ljava/util/ArrayList;

    .line 296
    .line 297
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 298
    .line 299
    .line 300
    iget-object v1, p2, Li2/n;->a:Ljava/lang/Long;

    .line 301
    .line 302
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    iget-object v1, p2, Li2/n;->b:Ljava/lang/String;

    .line 306
    .line 307
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 308
    .line 309
    .line 310
    iget-object p2, p2, Li2/n;->c:Ljava/lang/String;

    .line 311
    .line 312
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 313
    .line 314
    .line 315
    invoke-virtual {p0, p1, v0}, Li2/d;->k(Lb2/q;Ljava/lang/Object;)V

    .line 316
    .line 317
    .line 318
    goto/16 :goto_7

    .line 319
    .line 320
    :cond_11
    instance-of v0, p2, Li2/r;

    .line 321
    .line 322
    const/4 v3, 0x7

    .line 323
    if-eqz v0, :cond_12

    .line 324
    .line 325
    const/16 v0, 0x8c

    .line 326
    .line 327
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 328
    .line 329
    .line 330
    check-cast p2, Li2/r;

    .line 331
    .line 332
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 333
    .line 334
    .line 335
    new-instance v0, Ljava/util/ArrayList;

    .line 336
    .line 337
    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 338
    .line 339
    .line 340
    iget-object v1, p2, Li2/r;->a:Ljava/lang/String;

    .line 341
    .line 342
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 343
    .line 344
    .line 345
    iget-object v1, p2, Li2/r;->b:Ljava/lang/String;

    .line 346
    .line 347
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 348
    .line 349
    .line 350
    iget-object v1, p2, Li2/r;->c:Ljava/lang/String;

    .line 351
    .line 352
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 353
    .line 354
    .line 355
    iget-object v1, p2, Li2/r;->d:Li2/t;

    .line 356
    .line 357
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 358
    .line 359
    .line 360
    iget-object v1, p2, Li2/r;->e:Ljava/lang/String;

    .line 361
    .line 362
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 363
    .line 364
    .line 365
    iget-object v1, p2, Li2/r;->f:Li2/n;

    .line 366
    .line 367
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 368
    .line 369
    .line 370
    iget-object p2, p2, Li2/r;->g:Ljava/util/List;

    .line 371
    .line 372
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 373
    .line 374
    .line 375
    invoke-virtual {p0, p1, v0}, Li2/d;->k(Lb2/q;Ljava/lang/Object;)V

    .line 376
    .line 377
    .line 378
    goto/16 :goto_7

    .line 379
    .line 380
    :cond_12
    instance-of v0, p2, Li2/s;

    .line 381
    .line 382
    if-eqz v0, :cond_13

    .line 383
    .line 384
    const/16 v0, 0x8d

    .line 385
    .line 386
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 387
    .line 388
    .line 389
    check-cast p2, Li2/s;

    .line 390
    .line 391
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 392
    .line 393
    .line 394
    new-instance v0, Ljava/util/ArrayList;

    .line 395
    .line 396
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 397
    .line 398
    .line 399
    iget-object v1, p2, Li2/s;->a:Li2/l;

    .line 400
    .line 401
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 402
    .line 403
    .line 404
    iget-object p2, p2, Li2/s;->b:Ljava/util/List;

    .line 405
    .line 406
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 407
    .line 408
    .line 409
    invoke-virtual {p0, p1, v0}, Li2/d;->k(Lb2/q;Ljava/lang/Object;)V

    .line 410
    .line 411
    .line 412
    goto/16 :goto_7

    .line 413
    .line 414
    :cond_13
    instance-of v0, p2, Li2/f;

    .line 415
    .line 416
    if-eqz v0, :cond_14

    .line 417
    .line 418
    const/16 v0, 0x8e

    .line 419
    .line 420
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 421
    .line 422
    .line 423
    check-cast p2, Li2/f;

    .line 424
    .line 425
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 426
    .line 427
    .line 428
    new-instance v0, Ljava/util/ArrayList;

    .line 429
    .line 430
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 431
    .line 432
    .line 433
    iget-object v1, p2, Li2/f;->a:Li2/l;

    .line 434
    .line 435
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 436
    .line 437
    .line 438
    iget-object p2, p2, Li2/f;->b:Ljava/lang/String;

    .line 439
    .line 440
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 441
    .line 442
    .line 443
    invoke-virtual {p0, p1, v0}, Li2/d;->k(Lb2/q;Ljava/lang/Object;)V

    .line 444
    .line 445
    .line 446
    goto/16 :goto_7

    .line 447
    .line 448
    :cond_14
    instance-of v0, p2, Li2/i;

    .line 449
    .line 450
    if-eqz v0, :cond_15

    .line 451
    .line 452
    const/16 v0, 0x8f

    .line 453
    .line 454
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 455
    .line 456
    .line 457
    check-cast p2, Li2/i;

    .line 458
    .line 459
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 460
    .line 461
    .line 462
    new-instance v0, Ljava/util/ArrayList;

    .line 463
    .line 464
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 465
    .line 466
    .line 467
    iget-object v1, p2, Li2/i;->a:Li2/l;

    .line 468
    .line 469
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 470
    .line 471
    .line 472
    iget-object p2, p2, Li2/i;->b:Ljava/lang/String;

    .line 473
    .line 474
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 475
    .line 476
    .line 477
    invoke-virtual {p0, p1, v0}, Li2/d;->k(Lb2/q;Ljava/lang/Object;)V

    .line 478
    .line 479
    .line 480
    goto/16 :goto_7

    .line 481
    .line 482
    :cond_15
    instance-of v0, p2, Li2/j;

    .line 483
    .line 484
    if-eqz v0, :cond_16

    .line 485
    .line 486
    const/16 v0, 0x90

    .line 487
    .line 488
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 489
    .line 490
    .line 491
    check-cast p2, Li2/j;

    .line 492
    .line 493
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 494
    .line 495
    .line 496
    new-instance v0, Ljava/util/ArrayList;

    .line 497
    .line 498
    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 499
    .line 500
    .line 501
    iget-object v1, p2, Li2/j;->a:Ljava/lang/String;

    .line 502
    .line 503
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 504
    .line 505
    .line 506
    iget-object v1, p2, Li2/j;->b:Li2/B;

    .line 507
    .line 508
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 509
    .line 510
    .line 511
    iget-object v1, p2, Li2/j;->c:Ljava/lang/String;

    .line 512
    .line 513
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 514
    .line 515
    .line 516
    iget-object v1, p2, Li2/j;->d:Ljava/lang/String;

    .line 517
    .line 518
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 519
    .line 520
    .line 521
    iget-object v1, p2, Li2/j;->e:Ljava/lang/String;

    .line 522
    .line 523
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 524
    .line 525
    .line 526
    iget-object v1, p2, Li2/j;->f:Ljava/lang/String;

    .line 527
    .line 528
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 529
    .line 530
    .line 531
    iget-object p2, p2, Li2/j;->g:Ljava/lang/String;

    .line 532
    .line 533
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 534
    .line 535
    .line 536
    invoke-virtual {p0, p1, v0}, Li2/d;->k(Lb2/q;Ljava/lang/Object;)V

    .line 537
    .line 538
    .line 539
    goto/16 :goto_7

    .line 540
    .line 541
    :cond_16
    instance-of v0, p2, Li2/q;

    .line 542
    .line 543
    const/4 v4, 0x6

    .line 544
    if-eqz v0, :cond_17

    .line 545
    .line 546
    const/16 v0, 0x91

    .line 547
    .line 548
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 549
    .line 550
    .line 551
    check-cast p2, Li2/q;

    .line 552
    .line 553
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 554
    .line 555
    .line 556
    new-instance v0, Ljava/util/ArrayList;

    .line 557
    .line 558
    invoke-direct {v0, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 559
    .line 560
    .line 561
    iget-object v1, p2, Li2/q;->a:Ljava/lang/Long;

    .line 562
    .line 563
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 564
    .line 565
    .line 566
    iget-object v1, p2, Li2/q;->b:Li2/A;

    .line 567
    .line 568
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 569
    .line 570
    .line 571
    iget-object v1, p2, Li2/q;->c:Ljava/lang/Long;

    .line 572
    .line 573
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 574
    .line 575
    .line 576
    iget-object v1, p2, Li2/q;->d:Ljava/lang/String;

    .line 577
    .line 578
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 579
    .line 580
    .line 581
    iget-object v1, p2, Li2/q;->e:Ljava/lang/String;

    .line 582
    .line 583
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 584
    .line 585
    .line 586
    iget-object p2, p2, Li2/q;->f:Ljava/lang/String;

    .line 587
    .line 588
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 589
    .line 590
    .line 591
    invoke-virtual {p0, p1, v0}, Li2/d;->k(Lb2/q;Ljava/lang/Object;)V

    .line 592
    .line 593
    .line 594
    goto/16 :goto_7

    .line 595
    .line 596
    :cond_17
    instance-of v0, p2, Li2/u;

    .line 597
    .line 598
    if-eqz v0, :cond_18

    .line 599
    .line 600
    const/16 v0, 0x92

    .line 601
    .line 602
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 603
    .line 604
    .line 605
    check-cast p2, Li2/u;

    .line 606
    .line 607
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 608
    .line 609
    .line 610
    new-instance v0, Ljava/util/ArrayList;

    .line 611
    .line 612
    const/16 v1, 0xe

    .line 613
    .line 614
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 615
    .line 616
    .line 617
    iget-object v1, p2, Li2/u;->a:Ljava/lang/String;

    .line 618
    .line 619
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 620
    .line 621
    .line 622
    iget-object v1, p2, Li2/u;->b:Ljava/lang/String;

    .line 623
    .line 624
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 625
    .line 626
    .line 627
    iget-object v1, p2, Li2/u;->c:Ljava/lang/Long;

    .line 628
    .line 629
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 630
    .line 631
    .line 632
    iget-object v1, p2, Li2/u;->d:Ljava/lang/String;

    .line 633
    .line 634
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 635
    .line 636
    .line 637
    iget-object v1, p2, Li2/u;->e:Ljava/lang/String;

    .line 638
    .line 639
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 640
    .line 641
    .line 642
    iget-object v1, p2, Li2/u;->f:Ljava/util/List;

    .line 643
    .line 644
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 645
    .line 646
    .line 647
    iget-object v1, p2, Li2/u;->g:Ljava/lang/Boolean;

    .line 648
    .line 649
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 650
    .line 651
    .line 652
    iget-object v1, p2, Li2/u;->h:Ljava/lang/String;

    .line 653
    .line 654
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 655
    .line 656
    .line 657
    iget-object v1, p2, Li2/u;->i:Ljava/lang/String;

    .line 658
    .line 659
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 660
    .line 661
    .line 662
    iget-object v1, p2, Li2/u;->j:Ljava/lang/Boolean;

    .line 663
    .line 664
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 665
    .line 666
    .line 667
    iget-object v1, p2, Li2/u;->k:Ljava/lang/Long;

    .line 668
    .line 669
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 670
    .line 671
    .line 672
    iget-object v1, p2, Li2/u;->l:Li2/x;

    .line 673
    .line 674
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 675
    .line 676
    .line 677
    iget-object v1, p2, Li2/u;->m:Li2/e;

    .line 678
    .line 679
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 680
    .line 681
    .line 682
    iget-object p2, p2, Li2/u;->n:Li2/o;

    .line 683
    .line 684
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 685
    .line 686
    .line 687
    invoke-virtual {p0, p1, v0}, Li2/d;->k(Lb2/q;Ljava/lang/Object;)V

    .line 688
    .line 689
    .line 690
    goto/16 :goto_7

    .line 691
    .line 692
    :cond_18
    instance-of v0, p2, Li2/o;

    .line 693
    .line 694
    if-eqz v0, :cond_19

    .line 695
    .line 696
    const/16 v0, 0x93

    .line 697
    .line 698
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 699
    .line 700
    .line 701
    check-cast p2, Li2/o;

    .line 702
    .line 703
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 704
    .line 705
    .line 706
    new-instance v0, Ljava/util/ArrayList;

    .line 707
    .line 708
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 709
    .line 710
    .line 711
    iget-object v1, p2, Li2/o;->a:Ljava/util/List;

    .line 712
    .line 713
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 714
    .line 715
    .line 716
    iget-object p2, p2, Li2/o;->b:Ljava/lang/String;

    .line 717
    .line 718
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 719
    .line 720
    .line 721
    invoke-virtual {p0, p1, v0}, Li2/d;->k(Lb2/q;Ljava/lang/Object;)V

    .line 722
    .line 723
    .line 724
    goto/16 :goto_7

    .line 725
    .line 726
    :cond_19
    instance-of v0, p2, Li2/v;

    .line 727
    .line 728
    if-eqz v0, :cond_1a

    .line 729
    .line 730
    const/16 v0, 0x94

    .line 731
    .line 732
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 733
    .line 734
    .line 735
    check-cast p2, Li2/v;

    .line 736
    .line 737
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 738
    .line 739
    .line 740
    new-instance v0, Ljava/util/ArrayList;

    .line 741
    .line 742
    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 743
    .line 744
    .line 745
    iget-object v1, p2, Li2/v;->a:Ljava/lang/Long;

    .line 746
    .line 747
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 748
    .line 749
    .line 750
    iget-object v1, p2, Li2/v;->b:Ljava/lang/Long;

    .line 751
    .line 752
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 753
    .line 754
    .line 755
    iget-object v1, p2, Li2/v;->c:Ljava/lang/String;

    .line 756
    .line 757
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 758
    .line 759
    .line 760
    iget-object v1, p2, Li2/v;->d:Ljava/lang/String;

    .line 761
    .line 762
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 763
    .line 764
    .line 765
    iget-object v1, p2, Li2/v;->e:Ljava/lang/String;

    .line 766
    .line 767
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 768
    .line 769
    .line 770
    iget-object v1, p2, Li2/v;->f:Ljava/lang/String;

    .line 771
    .line 772
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 773
    .line 774
    .line 775
    iget-object p2, p2, Li2/v;->g:Ljava/util/List;

    .line 776
    .line 777
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 778
    .line 779
    .line 780
    invoke-virtual {p0, p1, v0}, Li2/d;->k(Lb2/q;Ljava/lang/Object;)V

    .line 781
    .line 782
    .line 783
    goto/16 :goto_7

    .line 784
    .line 785
    :cond_1a
    instance-of v0, p2, Li2/w;

    .line 786
    .line 787
    if-eqz v0, :cond_1b

    .line 788
    .line 789
    const/16 v0, 0x95

    .line 790
    .line 791
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 792
    .line 793
    .line 794
    check-cast p2, Li2/w;

    .line 795
    .line 796
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 797
    .line 798
    .line 799
    new-instance v0, Ljava/util/ArrayList;

    .line 800
    .line 801
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 802
    .line 803
    .line 804
    iget-object v1, p2, Li2/w;->a:Li2/l;

    .line 805
    .line 806
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 807
    .line 808
    .line 809
    iget-object p2, p2, Li2/w;->b:Ljava/util/List;

    .line 810
    .line 811
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 812
    .line 813
    .line 814
    invoke-virtual {p0, p1, v0}, Li2/d;->k(Lb2/q;Ljava/lang/Object;)V

    .line 815
    .line 816
    .line 817
    goto/16 :goto_7

    .line 818
    .line 819
    :cond_1b
    instance-of v0, p2, Li2/y;

    .line 820
    .line 821
    if-eqz v0, :cond_1c

    .line 822
    .line 823
    const/16 v0, 0x96

    .line 824
    .line 825
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 826
    .line 827
    .line 828
    check-cast p2, Li2/y;

    .line 829
    .line 830
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 831
    .line 832
    .line 833
    new-instance v0, Ljava/util/ArrayList;

    .line 834
    .line 835
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 836
    .line 837
    .line 838
    iget-object v1, p2, Li2/y;->a:Li2/l;

    .line 839
    .line 840
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 841
    .line 842
    .line 843
    iget-object p2, p2, Li2/y;->b:Ljava/util/List;

    .line 844
    .line 845
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 846
    .line 847
    .line 848
    invoke-virtual {p0, p1, v0}, Li2/d;->k(Lb2/q;Ljava/lang/Object;)V

    .line 849
    .line 850
    .line 851
    goto/16 :goto_7

    .line 852
    .line 853
    :cond_1c
    instance-of v0, p2, Li2/C;

    .line 854
    .line 855
    if-eqz v0, :cond_1d

    .line 856
    .line 857
    const/16 v0, 0x97

    .line 858
    .line 859
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 860
    .line 861
    .line 862
    check-cast p2, Li2/C;

    .line 863
    .line 864
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 865
    .line 866
    .line 867
    new-instance v0, Ljava/util/ArrayList;

    .line 868
    .line 869
    invoke-direct {v0, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 870
    .line 871
    .line 872
    iget-object v1, p2, Li2/C;->a:Ljava/lang/String;

    .line 873
    .line 874
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 875
    .line 876
    .line 877
    iget-object v1, p2, Li2/C;->b:Ljava/lang/String;

    .line 878
    .line 879
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 880
    .line 881
    .line 882
    iget-object v1, p2, Li2/C;->c:Ljava/lang/String;

    .line 883
    .line 884
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 885
    .line 886
    .line 887
    iget-object v1, p2, Li2/C;->d:Ljava/util/List;

    .line 888
    .line 889
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 890
    .line 891
    .line 892
    iget-object v1, p2, Li2/C;->e:Ljava/util/List;

    .line 893
    .line 894
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 895
    .line 896
    .line 897
    iget-object p2, p2, Li2/C;->f:Li2/m;

    .line 898
    .line 899
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 900
    .line 901
    .line 902
    invoke-virtual {p0, p1, v0}, Li2/d;->k(Lb2/q;Ljava/lang/Object;)V

    .line 903
    .line 904
    .line 905
    goto/16 :goto_7

    .line 906
    .line 907
    :cond_1d
    instance-of v0, p2, Li2/D;

    .line 908
    .line 909
    if-eqz v0, :cond_1e

    .line 910
    .line 911
    const/16 v0, 0x98

    .line 912
    .line 913
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 914
    .line 915
    .line 916
    check-cast p2, Li2/D;

    .line 917
    .line 918
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 919
    .line 920
    .line 921
    new-instance v0, Ljava/util/ArrayList;

    .line 922
    .line 923
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 924
    .line 925
    .line 926
    iget-object v1, p2, Li2/D;->a:Ljava/lang/String;

    .line 927
    .line 928
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 929
    .line 930
    .line 931
    iget-object v1, p2, Li2/D;->b:Ljava/lang/String;

    .line 932
    .line 933
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 934
    .line 935
    .line 936
    iget-object p2, p2, Li2/D;->c:Ljava/util/List;

    .line 937
    .line 938
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 939
    .line 940
    .line 941
    invoke-virtual {p0, p1, v0}, Li2/d;->k(Lb2/q;Ljava/lang/Object;)V

    .line 942
    .line 943
    .line 944
    goto :goto_7

    .line 945
    :cond_1e
    instance-of v0, p2, Li2/E;

    .line 946
    .line 947
    if-eqz v0, :cond_1f

    .line 948
    .line 949
    const/16 v0, 0x99

    .line 950
    .line 951
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 952
    .line 953
    .line 954
    check-cast p2, Li2/E;

    .line 955
    .line 956
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 957
    .line 958
    .line 959
    new-instance v0, Ljava/util/ArrayList;

    .line 960
    .line 961
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 962
    .line 963
    .line 964
    iget-object v1, p2, Li2/E;->a:Ljava/lang/String;

    .line 965
    .line 966
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 967
    .line 968
    .line 969
    iget-object v1, p2, Li2/E;->b:Ljava/lang/String;

    .line 970
    .line 971
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 972
    .line 973
    .line 974
    iget-object p2, p2, Li2/E;->c:Li2/t;

    .line 975
    .line 976
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 977
    .line 978
    .line 979
    invoke-virtual {p0, p1, v0}, Li2/d;->k(Lb2/q;Ljava/lang/Object;)V

    .line 980
    .line 981
    .line 982
    goto :goto_7

    .line 983
    :cond_1f
    instance-of v0, p2, Li2/m;

    .line 984
    .line 985
    if-eqz v0, :cond_20

    .line 986
    .line 987
    const/16 v0, 0x9a

    .line 988
    .line 989
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 990
    .line 991
    .line 992
    check-cast p2, Li2/m;

    .line 993
    .line 994
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 995
    .line 996
    .line 997
    new-instance v0, Ljava/util/ArrayList;

    .line 998
    .line 999
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 1000
    .line 1001
    .line 1002
    iget-object v1, p2, Li2/m;->a:Ljava/lang/Long;

    .line 1003
    .line 1004
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1005
    .line 1006
    .line 1007
    iget-object p2, p2, Li2/m;->b:Ljava/lang/Long;

    .line 1008
    .line 1009
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1010
    .line 1011
    .line 1012
    invoke-virtual {p0, p1, v0}, Li2/d;->k(Lb2/q;Ljava/lang/Object;)V

    .line 1013
    .line 1014
    .line 1015
    goto :goto_7

    .line 1016
    :cond_20
    instance-of v0, p2, Li2/p;

    .line 1017
    .line 1018
    if-eqz v0, :cond_21

    .line 1019
    .line 1020
    const/16 v0, 0x9b

    .line 1021
    .line 1022
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 1023
    .line 1024
    .line 1025
    check-cast p2, Li2/p;

    .line 1026
    .line 1027
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1028
    .line 1029
    .line 1030
    new-instance v0, Ljava/util/ArrayList;

    .line 1031
    .line 1032
    const/4 v1, 0x1

    .line 1033
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 1034
    .line 1035
    .line 1036
    iget-object p2, p2, Li2/p;->a:Ljava/lang/Boolean;

    .line 1037
    .line 1038
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1039
    .line 1040
    .line 1041
    invoke-virtual {p0, p1, v0}, Li2/d;->k(Lb2/q;Ljava/lang/Object;)V

    .line 1042
    .line 1043
    .line 1044
    goto :goto_7

    .line 1045
    :cond_21
    invoke-super {p0, p1, p2}, Lb2/r;->k(Lb2/q;Ljava/lang/Object;)V

    .line 1046
    .line 1047
    .line 1048
    :goto_7
    return-void
.end method
