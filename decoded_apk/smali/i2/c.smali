.class public final synthetic Li2/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb2/c;


# instance fields
.field public final synthetic f:I

.field public final synthetic g:Li2/G;


# direct methods
.method public synthetic constructor <init>(Li2/G;I)V
    .locals 0

    .line 1
    iput p2, p0, Li2/c;->f:I

    iput-object p1, p0, Li2/c;->g:Li2/G;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lz1/g;)V
    .locals 11

    .line 1
    iget v0, p0, Li2/c;->f:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    check-cast p1, Ljava/util/ArrayList;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Ljava/lang/String;

    .line 19
    .line 20
    new-instance v1, Lg2/g;

    .line 21
    .line 22
    const/16 v2, 0x9

    .line 23
    .line 24
    invoke-direct {v1, v0, p2, v2}, Lg2/g;-><init>(Ljava/util/ArrayList;Lz1/g;I)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Li2/c;->g:Li2/G;

    .line 28
    .line 29
    iget-object v0, v0, Li2/G;->f:Lm0/d;

    .line 30
    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    invoke-static {}, Li2/G;->a()Li2/b;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-static {p1}, La/a;->z0(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p2, p1}, Lz1/g;->f(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_0
    if-eqz p1, :cond_1

    .line 46
    .line 47
    :try_start_0
    new-instance p2, Lm0/b;

    .line 48
    .line 49
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object p1, p2, Lm0/b;->a:Ljava/lang/String;

    .line 53
    .line 54
    new-instance p1, LI1/q;

    .line 55
    .line 56
    const/16 v2, 0xd

    .line 57
    .line 58
    invoke-direct {p1, v2, v1}, LI1/q;-><init>(ILjava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, p2, p1}, Lm0/d;->a(Lm0/b;LI1/q;)V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :catch_0
    move-exception p1

    .line 66
    goto :goto_0

    .line 67
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 68
    .line 69
    const-string p2, "Purchase token must be set"

    .line 70
    .line 71
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    throw p1
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 75
    :goto_0
    new-instance p2, Li2/b;

    .line 76
    .line 77
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    const-string v2, "error"

    .line 86
    .line 87
    invoke-direct {p2, v2, v0, p1}, Li2/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    invoke-static {p2}, La/a;->z0(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    iget-object p2, v1, Lg2/g;->c:Lz1/g;

    .line 95
    .line 96
    invoke-virtual {p2, p1}, Lz1/g;->f(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :goto_1
    return-void

    .line 100
    :pswitch_0
    iget-object v0, p0, Li2/c;->g:Li2/G;

    .line 101
    .line 102
    new-instance v1, Ljava/util/ArrayList;

    .line 103
    .line 104
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 105
    .line 106
    .line 107
    check-cast p1, Ljava/util/ArrayList;

    .line 108
    .line 109
    const/4 v2, 0x0

    .line 110
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    check-cast p1, Li2/j;

    .line 115
    .line 116
    :try_start_1
    invoke-virtual {v0, p1}, Li2/G;->c(Li2/j;)Li2/l;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-virtual {v1, v2, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 121
    .line 122
    .line 123
    goto :goto_2

    .line 124
    :catchall_0
    move-exception p1

    .line 125
    invoke-static {p1}, La/a;->z0(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    :goto_2
    invoke-virtual {p2, v1}, Lz1/g;->f(Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    return-void

    .line 133
    :pswitch_1
    new-instance p1, Ljava/util/ArrayList;

    .line 134
    .line 135
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 136
    .line 137
    .line 138
    new-instance v0, Lg2/g;

    .line 139
    .line 140
    const/16 v1, 0x8

    .line 141
    .line 142
    invoke-direct {v0, p1, p2, v1}, Lg2/g;-><init>(Ljava/util/ArrayList;Lz1/g;I)V

    .line 143
    .line 144
    .line 145
    iget-object p1, p0, Li2/c;->g:Li2/G;

    .line 146
    .line 147
    iget-object p1, p1, Li2/G;->f:Lm0/d;

    .line 148
    .line 149
    if-nez p1, :cond_2

    .line 150
    .line 151
    invoke-static {}, Li2/G;->a()Li2/b;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    invoke-static {p1}, La/a;->z0(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    invoke-virtual {p2, p1}, Lz1/g;->f(Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    goto :goto_3

    .line 163
    :cond_2
    :try_start_2
    new-instance p2, LI1/q;

    .line 164
    .line 165
    const/16 v1, 0x10

    .line 166
    .line 167
    invoke-direct {p2, v1, v0}, LI1/q;-><init>(ILjava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {p1, p2}, Lm0/d;->e(LI1/q;)V
    :try_end_2
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_1

    .line 171
    .line 172
    .line 173
    goto :goto_3

    .line 174
    :catch_1
    move-exception p1

    .line 175
    new-instance p2, Li2/b;

    .line 176
    .line 177
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    const-string v2, "error"

    .line 186
    .line 187
    invoke-direct {p2, v2, v1, p1}, Li2/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    invoke-static {p2}, La/a;->z0(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    iget-object p2, v0, Lg2/g;->c:Lz1/g;

    .line 195
    .line 196
    invoke-virtual {p2, p1}, Lz1/g;->f(Ljava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    :goto_3
    return-void

    .line 200
    :pswitch_2
    iget-object p1, p0, Li2/c;->g:Li2/G;

    .line 201
    .line 202
    new-instance v0, Ljava/util/ArrayList;

    .line 203
    .line 204
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 205
    .line 206
    .line 207
    :try_start_3
    iget-object v1, p1, Li2/G;->f:Lm0/d;

    .line 208
    .line 209
    const/4 v2, 0x0

    .line 210
    if-eqz v1, :cond_3

    .line 211
    .line 212
    invoke-virtual {v1}, Lm0/d;->d()V

    .line 213
    .line 214
    .line 215
    iput-object v2, p1, Li2/G;->f:Lm0/d;

    .line 216
    .line 217
    :cond_3
    const/4 p1, 0x0

    .line 218
    invoke-virtual {v0, p1, v2}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 219
    .line 220
    .line 221
    goto :goto_4

    .line 222
    :catchall_1
    move-exception p1

    .line 223
    invoke-static {p1}, La/a;->z0(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    :goto_4
    invoke-virtual {p2, v0}, Lz1/g;->f(Ljava/lang/Object;)V

    .line 228
    .line 229
    .line 230
    return-void

    .line 231
    :pswitch_3
    iget-object v0, p0, Li2/c;->g:Li2/G;

    .line 232
    .line 233
    new-instance v1, Ljava/util/ArrayList;

    .line 234
    .line 235
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 236
    .line 237
    .line 238
    check-cast p1, Ljava/util/ArrayList;

    .line 239
    .line 240
    const/4 v2, 0x0

    .line 241
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object v3

    .line 245
    check-cast v3, Ljava/lang/Long;

    .line 246
    .line 247
    const/4 v4, 0x1

    .line 248
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 249
    .line 250
    .line 251
    move-result-object v5

    .line 252
    check-cast v5, Li2/g;

    .line 253
    .line 254
    const/4 v6, 0x2

    .line 255
    invoke-virtual {p1, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object p1

    .line 259
    check-cast p1, Li2/p;

    .line 260
    .line 261
    new-instance v7, Lg2/g;

    .line 262
    .line 263
    const/4 v8, 0x7

    .line 264
    invoke-direct {v7, v1, p2, v8}, Lg2/g;-><init>(Ljava/util/ArrayList;Lz1/g;I)V

    .line 265
    .line 266
    .line 267
    iget-object p2, v0, Li2/G;->f:Lm0/d;

    .line 268
    .line 269
    if-nez p2, :cond_13

    .line 270
    .line 271
    iget-object p2, v0, Li2/G;->g:Ly1/d;

    .line 272
    .line 273
    iget-object v1, v0, Li2/G;->i:Landroid/content/Context;

    .line 274
    .line 275
    iget-object v8, v0, Li2/G;->j:Lb0/o;

    .line 276
    .line 277
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 278
    .line 279
    .line 280
    new-instance v9, Lm0/c;

    .line 281
    .line 282
    invoke-direct {v9, v1}, Lm0/c;-><init>(Landroid/content/Context;)V

    .line 283
    .line 284
    .line 285
    if-eqz p1, :cond_4

    .line 286
    .line 287
    iget-object p1, p1, Li2/p;->a:Ljava/lang/Boolean;

    .line 288
    .line 289
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 290
    .line 291
    .line 292
    move-result p1

    .line 293
    if-eqz p1, :cond_4

    .line 294
    .line 295
    move v2, v4

    .line 296
    :cond_4
    new-instance p1, Lm0/i;

    .line 297
    .line 298
    invoke-direct {p1, v2}, Lm0/i;-><init>(Z)V

    .line 299
    .line 300
    .line 301
    iput-object p1, v9, Lm0/c;->a:Lm0/i;

    .line 302
    .line 303
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 304
    .line 305
    .line 306
    move-result p1

    .line 307
    if-eqz p1, :cond_7

    .line 308
    .line 309
    if-eq p1, v4, :cond_6

    .line 310
    .line 311
    if-eq p1, v6, :cond_5

    .line 312
    .line 313
    new-instance p1, Ljava/lang/StringBuilder;

    .line 314
    .line 315
    const-string p2, "Unknown BillingChoiceMode "

    .line 316
    .line 317
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 318
    .line 319
    .line 320
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 321
    .line 322
    .line 323
    const-string p2, ", Defaulting to PLAY_BILLING_ONLY"

    .line 324
    .line 325
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 326
    .line 327
    .line 328
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object p1

    .line 332
    const-string p2, "BillingClientFactoryImpl"

    .line 333
    .line 334
    invoke-static {p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 335
    .line 336
    .line 337
    goto :goto_5

    .line 338
    :cond_5
    new-instance p1, LI1/g;

    .line 339
    .line 340
    const/4 v2, 0x6

    .line 341
    invoke-direct {p1, p2, v2, v8}, LI1/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 342
    .line 343
    .line 344
    iput-object p1, v9, Lm0/c;->d:LI1/g;

    .line 345
    .line 346
    goto :goto_5

    .line 347
    :cond_6
    iput-boolean v4, v9, Lm0/c;->e:Z

    .line 348
    .line 349
    :cond_7
    :goto_5
    new-instance p1, Lb0/n;

    .line 350
    .line 351
    invoke-direct {p1, v8}, Lb0/n;-><init>(Ljava/lang/Object;)V

    .line 352
    .line 353
    .line 354
    iput-object p1, v9, Lm0/c;->c:Lb0/n;

    .line 355
    .line 356
    if-eqz v1, :cond_12

    .line 357
    .line 358
    iget-object p1, v9, Lm0/c;->c:Lb0/n;

    .line 359
    .line 360
    if-nez p1, :cond_b

    .line 361
    .line 362
    iget-object p1, v9, Lm0/c;->d:LI1/g;

    .line 363
    .line 364
    if-nez p1, :cond_a

    .line 365
    .line 366
    iget-boolean p1, v9, Lm0/c;->e:Z

    .line 367
    .line 368
    if-eqz p1, :cond_9

    .line 369
    .line 370
    invoke-virtual {v9}, Lm0/c;->a()Z

    .line 371
    .line 372
    .line 373
    move-result p1

    .line 374
    if-eqz p1, :cond_8

    .line 375
    .line 376
    new-instance p1, Lm0/C;

    .line 377
    .line 378
    invoke-direct {p1, v1}, Lm0/C;-><init>(Landroid/content/Context;)V

    .line 379
    .line 380
    .line 381
    goto/16 :goto_9

    .line 382
    .line 383
    :cond_8
    new-instance p1, Lm0/d;

    .line 384
    .line 385
    invoke-direct {p1, v1}, Lm0/d;-><init>(Landroid/content/Context;)V

    .line 386
    .line 387
    .line 388
    goto/16 :goto_9

    .line 389
    .line 390
    :cond_9
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 391
    .line 392
    const-string p2, "Please provide a valid listener for purchases updates."

    .line 393
    .line 394
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 395
    .line 396
    .line 397
    throw p1

    .line 398
    :cond_a
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 399
    .line 400
    const-string p2, "Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing."

    .line 401
    .line 402
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 403
    .line 404
    .line 405
    throw p1

    .line 406
    :cond_b
    iget-object p1, v9, Lm0/c;->a:Lm0/i;

    .line 407
    .line 408
    if-eqz p1, :cond_11

    .line 409
    .line 410
    iget-object p1, v9, Lm0/c;->a:Lm0/i;

    .line 411
    .line 412
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 413
    .line 414
    .line 415
    iget-object p1, v9, Lm0/c;->c:Lb0/n;

    .line 416
    .line 417
    if-eqz p1, :cond_f

    .line 418
    .line 419
    iget-object p1, v9, Lm0/c;->d:LI1/g;

    .line 420
    .line 421
    if-nez p1, :cond_d

    .line 422
    .line 423
    iget-object p1, v9, Lm0/c;->a:Lm0/i;

    .line 424
    .line 425
    iget-object p2, v9, Lm0/c;->c:Lb0/n;

    .line 426
    .line 427
    invoke-virtual {v9}, Lm0/c;->a()Z

    .line 428
    .line 429
    .line 430
    move-result v2

    .line 431
    if-eqz v2, :cond_c

    .line 432
    .line 433
    new-instance v2, Lm0/C;

    .line 434
    .line 435
    invoke-direct {v2, p1, v1, p2}, Lm0/C;-><init>(Lm0/i;Landroid/content/Context;Lb0/n;)V

    .line 436
    .line 437
    .line 438
    :goto_6
    move-object p1, v2

    .line 439
    goto :goto_9

    .line 440
    :cond_c
    new-instance v2, Lm0/d;

    .line 441
    .line 442
    invoke-direct {v2, p1, v1, p2}, Lm0/d;-><init>(Lm0/i;Landroid/content/Context;Lb0/n;)V

    .line 443
    .line 444
    .line 445
    goto :goto_6

    .line 446
    :cond_d
    iget-object p1, v9, Lm0/c;->a:Lm0/i;

    .line 447
    .line 448
    iget-object p2, v9, Lm0/c;->c:Lb0/n;

    .line 449
    .line 450
    iget-object v2, v9, Lm0/c;->d:LI1/g;

    .line 451
    .line 452
    invoke-virtual {v9}, Lm0/c;->a()Z

    .line 453
    .line 454
    .line 455
    move-result v4

    .line 456
    if-eqz v4, :cond_e

    .line 457
    .line 458
    new-instance v4, Lm0/C;

    .line 459
    .line 460
    invoke-direct {v4, p1, v1, p2, v2}, Lm0/C;-><init>(Lm0/i;Landroid/content/Context;Lb0/n;LI1/g;)V

    .line 461
    .line 462
    .line 463
    :goto_7
    move-object p1, v4

    .line 464
    goto :goto_9

    .line 465
    :cond_e
    new-instance v4, Lm0/d;

    .line 466
    .line 467
    invoke-direct {v4, p1, v1, p2, v2}, Lm0/d;-><init>(Lm0/i;Landroid/content/Context;Lb0/n;LI1/g;)V

    .line 468
    .line 469
    .line 470
    goto :goto_7

    .line 471
    :cond_f
    iget-object p1, v9, Lm0/c;->a:Lm0/i;

    .line 472
    .line 473
    invoke-virtual {v9}, Lm0/c;->a()Z

    .line 474
    .line 475
    .line 476
    move-result p2

    .line 477
    if-eqz p2, :cond_10

    .line 478
    .line 479
    new-instance p2, Lm0/C;

    .line 480
    .line 481
    invoke-direct {p2, p1, v1}, Lm0/C;-><init>(Lm0/i;Landroid/content/Context;)V

    .line 482
    .line 483
    .line 484
    :goto_8
    move-object p1, p2

    .line 485
    goto :goto_9

    .line 486
    :cond_10
    new-instance p2, Lm0/d;

    .line 487
    .line 488
    invoke-direct {p2, p1, v1}, Lm0/d;-><init>(Lm0/i;Landroid/content/Context;)V

    .line 489
    .line 490
    .line 491
    goto :goto_8

    .line 492
    :goto_9
    iput-object p1, v0, Li2/G;->f:Lm0/d;

    .line 493
    .line 494
    goto :goto_a

    .line 495
    :cond_11
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 496
    .line 497
    const-string p2, "Pending purchases for one-time products must be supported."

    .line 498
    .line 499
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 500
    .line 501
    .line 502
    throw p1

    .line 503
    :cond_12
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 504
    .line 505
    const-string p2, "Please provide a valid Context."

    .line 506
    .line 507
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 508
    .line 509
    .line 510
    throw p1

    .line 511
    :cond_13
    :goto_a
    :try_start_4
    iget-object p1, v0, Li2/G;->f:Lm0/d;

    .line 512
    .line 513
    new-instance p2, Li2/F;

    .line 514
    .line 515
    invoke-direct {p2, v0, v7, v3}, Li2/F;-><init>(Li2/G;Lg2/g;Ljava/lang/Long;)V

    .line 516
    .line 517
    .line 518
    invoke-virtual {p1, p2}, Lm0/d;->l(Li2/F;)V
    :try_end_4
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_2

    .line 519
    .line 520
    .line 521
    goto :goto_b

    .line 522
    :catch_2
    move-exception p1

    .line 523
    new-instance p2, Li2/b;

    .line 524
    .line 525
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 526
    .line 527
    .line 528
    move-result-object v0

    .line 529
    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 530
    .line 531
    .line 532
    move-result-object p1

    .line 533
    const-string v1, "error"

    .line 534
    .line 535
    invoke-direct {p2, v1, v0, p1}, Li2/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 536
    .line 537
    .line 538
    invoke-static {p2}, La/a;->z0(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    .line 539
    .line 540
    .line 541
    move-result-object p1

    .line 542
    iget-object p2, v7, Lg2/g;->c:Lz1/g;

    .line 543
    .line 544
    invoke-virtual {p2, p1}, Lz1/g;->f(Ljava/lang/Object;)V

    .line 545
    .line 546
    .line 547
    :goto_b
    return-void

    .line 548
    :pswitch_4
    new-instance p1, Ljava/util/ArrayList;

    .line 549
    .line 550
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 551
    .line 552
    .line 553
    new-instance v0, Lg2/g;

    .line 554
    .line 555
    const/4 v1, 0x6

    .line 556
    invoke-direct {v0, p1, p2, v1}, Lg2/g;-><init>(Ljava/util/ArrayList;Lz1/g;I)V

    .line 557
    .line 558
    .line 559
    iget-object p1, p0, Li2/c;->g:Li2/G;

    .line 560
    .line 561
    iget-object p1, p1, Li2/G;->f:Lm0/d;

    .line 562
    .line 563
    if-nez p1, :cond_14

    .line 564
    .line 565
    invoke-static {}, Li2/G;->a()Li2/b;

    .line 566
    .line 567
    .line 568
    move-result-object p1

    .line 569
    invoke-static {p1}, La/a;->z0(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    .line 570
    .line 571
    .line 572
    move-result-object p1

    .line 573
    invoke-virtual {p2, p1}, Lz1/g;->f(Ljava/lang/Object;)V

    .line 574
    .line 575
    .line 576
    goto :goto_c

    .line 577
    :cond_14
    :try_start_5
    new-instance p2, LI1/q;

    .line 578
    .line 579
    const/16 v1, 0xa

    .line 580
    .line 581
    invoke-direct {p2, v1, v0}, LI1/q;-><init>(ILjava/lang/Object;)V

    .line 582
    .line 583
    .line 584
    invoke-virtual {p1, p2}, Lm0/d;->c(LI1/q;)V
    :try_end_5
    .catch Ljava/lang/RuntimeException; {:try_start_5 .. :try_end_5} :catch_3

    .line 585
    .line 586
    .line 587
    goto :goto_c

    .line 588
    :catch_3
    move-exception p1

    .line 589
    new-instance p2, Li2/b;

    .line 590
    .line 591
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 592
    .line 593
    .line 594
    move-result-object v1

    .line 595
    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 596
    .line 597
    .line 598
    move-result-object p1

    .line 599
    const-string v2, "error"

    .line 600
    .line 601
    invoke-direct {p2, v2, v1, p1}, Li2/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 602
    .line 603
    .line 604
    invoke-static {p2}, La/a;->z0(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    .line 605
    .line 606
    .line 607
    move-result-object p1

    .line 608
    iget-object p2, v0, Lg2/g;->c:Lz1/g;

    .line 609
    .line 610
    invoke-virtual {p2, p1}, Lz1/g;->f(Ljava/lang/Object;)V

    .line 611
    .line 612
    .line 613
    :goto_c
    return-void

    .line 614
    :pswitch_5
    new-instance p1, Ljava/util/ArrayList;

    .line 615
    .line 616
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 617
    .line 618
    .line 619
    new-instance v0, Lg2/g;

    .line 620
    .line 621
    const/16 v1, 0xf

    .line 622
    .line 623
    invoke-direct {v0, p1, p2, v1}, Lg2/g;-><init>(Ljava/util/ArrayList;Lz1/g;I)V

    .line 624
    .line 625
    .line 626
    iget-object p1, p0, Li2/c;->g:Li2/G;

    .line 627
    .line 628
    iget-object v1, p1, Li2/G;->f:Lm0/d;

    .line 629
    .line 630
    if-nez v1, :cond_15

    .line 631
    .line 632
    invoke-static {}, Li2/G;->a()Li2/b;

    .line 633
    .line 634
    .line 635
    move-result-object p1

    .line 636
    invoke-static {p1}, La/a;->z0(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    .line 637
    .line 638
    .line 639
    move-result-object p1

    .line 640
    invoke-virtual {p2, p1}, Lz1/g;->f(Ljava/lang/Object;)V

    .line 641
    .line 642
    .line 643
    goto :goto_d

    .line 644
    :cond_15
    iget-object p1, p1, Li2/G;->h:LR1/d;

    .line 645
    .line 646
    if-nez p1, :cond_16

    .line 647
    .line 648
    new-instance p1, Li2/b;

    .line 649
    .line 650
    const/4 v0, 0x0

    .line 651
    const-string v1, "ACTIVITY_UNAVAILABLE"

    .line 652
    .line 653
    const-string v2, "Not attempting to show dialog"

    .line 654
    .line 655
    invoke-direct {p1, v1, v2, v0}, Li2/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 656
    .line 657
    .line 658
    invoke-static {p1}, La/a;->z0(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    .line 659
    .line 660
    .line 661
    move-result-object p1

    .line 662
    invoke-virtual {p2, p1}, Lz1/g;->f(Ljava/lang/Object;)V

    .line 663
    .line 664
    .line 665
    goto :goto_d

    .line 666
    :cond_16
    :try_start_6
    new-instance p2, LI1/q;

    .line 667
    .line 668
    const/16 v2, 0xf

    .line 669
    .line 670
    invoke-direct {p2, v2, v0}, LI1/q;-><init>(ILjava/lang/Object;)V

    .line 671
    .line 672
    .line 673
    invoke-virtual {v1, p1, p2}, Lm0/d;->k(LR1/d;LI1/q;)V
    :try_end_6
    .catch Ljava/lang/RuntimeException; {:try_start_6 .. :try_end_6} :catch_4

    .line 674
    .line 675
    .line 676
    goto :goto_d

    .line 677
    :catch_4
    move-exception p1

    .line 678
    new-instance p2, Li2/b;

    .line 679
    .line 680
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 681
    .line 682
    .line 683
    move-result-object v1

    .line 684
    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 685
    .line 686
    .line 687
    move-result-object p1

    .line 688
    const-string v2, "error"

    .line 689
    .line 690
    invoke-direct {p2, v2, v1, p1}, Li2/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 691
    .line 692
    .line 693
    invoke-static {p2}, La/a;->z0(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    .line 694
    .line 695
    .line 696
    move-result-object p1

    .line 697
    iget-object p2, v0, Lg2/g;->c:Lz1/g;

    .line 698
    .line 699
    invoke-virtual {p2, p1}, Lz1/g;->f(Ljava/lang/Object;)V

    .line 700
    .line 701
    .line 702
    :goto_d
    return-void

    .line 703
    :pswitch_6
    new-instance p1, Ljava/util/ArrayList;

    .line 704
    .line 705
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 706
    .line 707
    .line 708
    new-instance v0, Lg2/g;

    .line 709
    .line 710
    const/16 v1, 0xe

    .line 711
    .line 712
    invoke-direct {v0, p1, p2, v1}, Lg2/g;-><init>(Ljava/util/ArrayList;Lz1/g;I)V

    .line 713
    .line 714
    .line 715
    iget-object p1, p0, Li2/c;->g:Li2/G;

    .line 716
    .line 717
    iget-object p1, p1, Li2/G;->f:Lm0/d;

    .line 718
    .line 719
    if-nez p1, :cond_17

    .line 720
    .line 721
    invoke-static {}, Li2/G;->a()Li2/b;

    .line 722
    .line 723
    .line 724
    move-result-object p1

    .line 725
    invoke-static {p1}, La/a;->z0(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    .line 726
    .line 727
    .line 728
    move-result-object p1

    .line 729
    invoke-virtual {p2, p1}, Lz1/g;->f(Ljava/lang/Object;)V

    .line 730
    .line 731
    .line 732
    goto :goto_e

    .line 733
    :cond_17
    :try_start_7
    new-instance p2, LI1/q;

    .line 734
    .line 735
    const/16 v1, 0xe

    .line 736
    .line 737
    invoke-direct {p2, v1, v0}, LI1/q;-><init>(ILjava/lang/Object;)V

    .line 738
    .line 739
    .line 740
    invoke-virtual {p1, p2}, Lm0/d;->f(LI1/q;)V
    :try_end_7
    .catch Ljava/lang/RuntimeException; {:try_start_7 .. :try_end_7} :catch_5

    .line 741
    .line 742
    .line 743
    goto :goto_e

    .line 744
    :catch_5
    move-exception p1

    .line 745
    new-instance p2, Li2/b;

    .line 746
    .line 747
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 748
    .line 749
    .line 750
    move-result-object v1

    .line 751
    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 752
    .line 753
    .line 754
    move-result-object p1

    .line 755
    const-string v2, "error"

    .line 756
    .line 757
    invoke-direct {p2, v2, v1, p1}, Li2/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 758
    .line 759
    .line 760
    invoke-static {p2}, La/a;->z0(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    .line 761
    .line 762
    .line 763
    move-result-object p1

    .line 764
    iget-object p2, v0, Lg2/g;->c:Lz1/g;

    .line 765
    .line 766
    invoke-virtual {p2, p1}, Lz1/g;->f(Ljava/lang/Object;)V

    .line 767
    .line 768
    .line 769
    :goto_e
    return-void

    .line 770
    :pswitch_7
    iget-object v0, p0, Li2/c;->g:Li2/G;

    .line 771
    .line 772
    new-instance v1, Ljava/util/ArrayList;

    .line 773
    .line 774
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 775
    .line 776
    .line 777
    check-cast p1, Ljava/util/ArrayList;

    .line 778
    .line 779
    const/4 v2, 0x0

    .line 780
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 781
    .line 782
    .line 783
    move-result-object p1

    .line 784
    check-cast p1, Li2/h;

    .line 785
    .line 786
    :try_start_8
    invoke-virtual {v0, p1}, Li2/G;->b(Li2/h;)Ljava/lang/Boolean;

    .line 787
    .line 788
    .line 789
    move-result-object p1

    .line 790
    invoke-virtual {v1, v2, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 791
    .line 792
    .line 793
    goto :goto_f

    .line 794
    :catchall_2
    move-exception p1

    .line 795
    invoke-static {p1}, La/a;->z0(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    .line 796
    .line 797
    .line 798
    move-result-object v1

    .line 799
    :goto_f
    invoke-virtual {p2, v1}, Lz1/g;->f(Ljava/lang/Object;)V

    .line 800
    .line 801
    .line 802
    return-void

    .line 803
    :pswitch_8
    new-instance v0, Ljava/util/ArrayList;

    .line 804
    .line 805
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 806
    .line 807
    .line 808
    check-cast p1, Ljava/util/ArrayList;

    .line 809
    .line 810
    const/4 v1, 0x0

    .line 811
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 812
    .line 813
    .line 814
    move-result-object p1

    .line 815
    check-cast p1, Ljava/util/List;

    .line 816
    .line 817
    new-instance v1, Lg2/g;

    .line 818
    .line 819
    const/16 v2, 0xd

    .line 820
    .line 821
    invoke-direct {v1, v0, p2, v2}, Lg2/g;-><init>(Ljava/util/ArrayList;Lz1/g;I)V

    .line 822
    .line 823
    .line 824
    iget-object v0, p0, Li2/c;->g:Li2/G;

    .line 825
    .line 826
    iget-object v2, v0, Li2/G;->f:Lm0/d;

    .line 827
    .line 828
    if-nez v2, :cond_18

    .line 829
    .line 830
    invoke-static {}, Li2/G;->a()Li2/b;

    .line 831
    .line 832
    .line 833
    move-result-object p1

    .line 834
    invoke-static {p1}, La/a;->z0(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    .line 835
    .line 836
    .line 837
    move-result-object p1

    .line 838
    invoke-virtual {p2, p1}, Lz1/g;->f(Ljava/lang/Object;)V

    .line 839
    .line 840
    .line 841
    goto :goto_11

    .line 842
    :cond_18
    :try_start_9
    new-instance p2, Lb0/n;

    .line 843
    .line 844
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 845
    .line 846
    .line 847
    invoke-static {p1}, LM0/a;->I(Ljava/util/List;)Ljava/util/ArrayList;

    .line 848
    .line 849
    .line 850
    move-result-object p1

    .line 851
    invoke-virtual {p2, p1}, Lb0/n;->l(Ljava/util/ArrayList;)V

    .line 852
    .line 853
    .line 854
    iget-object p1, p2, Lb0/n;->f:Ljava/lang/Object;

    .line 855
    .line 856
    check-cast p1, Lcom/google/android/gms/internal/play_billing/D;

    .line 857
    .line 858
    if-eqz p1, :cond_19

    .line 859
    .line 860
    new-instance p1, Lb0/o;

    .line 861
    .line 862
    invoke-direct {p1, p2}, Lb0/o;-><init>(Lb0/n;)V

    .line 863
    .line 864
    .line 865
    iget-object p2, v0, Li2/G;->f:Lm0/d;

    .line 866
    .line 867
    new-instance v2, LI1/g;

    .line 868
    .line 869
    const/16 v3, 0xa

    .line 870
    .line 871
    invoke-direct {v2, v0, v3, v1}, LI1/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 872
    .line 873
    .line 874
    invoke-virtual {p2, p1, v2}, Lm0/d;->i(Lb0/o;LI1/g;)V

    .line 875
    .line 876
    .line 877
    goto :goto_11

    .line 878
    :catch_6
    move-exception p1

    .line 879
    goto :goto_10

    .line 880
    :cond_19
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 881
    .line 882
    const-string p2, "Product list must be set to a non empty list."

    .line 883
    .line 884
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 885
    .line 886
    .line 887
    throw p1
    :try_end_9
    .catch Ljava/lang/RuntimeException; {:try_start_9 .. :try_end_9} :catch_6

    .line 888
    :goto_10
    new-instance p2, Li2/b;

    .line 889
    .line 890
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 891
    .line 892
    .line 893
    move-result-object v0

    .line 894
    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 895
    .line 896
    .line 897
    move-result-object p1

    .line 898
    const-string v2, "error"

    .line 899
    .line 900
    invoke-direct {p2, v2, v0, p1}, Li2/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 901
    .line 902
    .line 903
    invoke-static {p2}, La/a;->z0(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    .line 904
    .line 905
    .line 906
    move-result-object p1

    .line 907
    iget-object p2, v1, Lg2/g;->c:Lz1/g;

    .line 908
    .line 909
    invoke-virtual {p2, p1}, Lz1/g;->f(Ljava/lang/Object;)V

    .line 910
    .line 911
    .line 912
    :goto_11
    return-void

    .line 913
    :pswitch_9
    new-instance v0, Ljava/util/ArrayList;

    .line 914
    .line 915
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 916
    .line 917
    .line 918
    check-cast p1, Ljava/util/ArrayList;

    .line 919
    .line 920
    const/4 v1, 0x0

    .line 921
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 922
    .line 923
    .line 924
    move-result-object p1

    .line 925
    check-cast p1, Li2/t;

    .line 926
    .line 927
    new-instance v1, Lg2/g;

    .line 928
    .line 929
    const/16 v2, 0xc

    .line 930
    .line 931
    invoke-direct {v1, v0, p2, v2}, Lg2/g;-><init>(Ljava/util/ArrayList;Lz1/g;I)V

    .line 932
    .line 933
    .line 934
    iget-object v0, p0, Li2/c;->g:Li2/G;

    .line 935
    .line 936
    iget-object v0, v0, Li2/G;->f:Lm0/d;

    .line 937
    .line 938
    if-nez v0, :cond_1a

    .line 939
    .line 940
    invoke-static {}, Li2/G;->a()Li2/b;

    .line 941
    .line 942
    .line 943
    move-result-object p1

    .line 944
    invoke-static {p1}, La/a;->z0(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    .line 945
    .line 946
    .line 947
    move-result-object p1

    .line 948
    invoke-virtual {p2, p1}, Lz1/g;->f(Ljava/lang/Object;)V

    .line 949
    .line 950
    .line 951
    goto :goto_12

    .line 952
    :cond_1a
    :try_start_a
    invoke-static {p1}, LM0/a;->J(Li2/t;)Ljava/lang/String;

    .line 953
    .line 954
    .line 955
    move-result-object p1

    .line 956
    new-instance p2, LI1/q;

    .line 957
    .line 958
    const/16 v2, 0xb

    .line 959
    .line 960
    invoke-direct {p2, v2, v1}, LI1/q;-><init>(ILjava/lang/Object;)V

    .line 961
    .line 962
    .line 963
    invoke-virtual {v0}, Lm0/d;->g()Z

    .line 964
    .line 965
    .line 966
    move-result v2

    .line 967
    const/4 v3, 0x0

    .line 968
    const/16 v4, 0xb

    .line 969
    .line 970
    if-nez v2, :cond_1b

    .line 971
    .line 972
    sget-object p1, Lm0/H;->k:Lm0/h;

    .line 973
    .line 974
    const/4 v2, 0x2

    .line 975
    invoke-virtual {v0, v2, v4, p1}, Lm0/d;->H(IILm0/h;)V

    .line 976
    .line 977
    .line 978
    invoke-virtual {p2, p1, v3}, LI1/q;->g(Lm0/h;Ljava/util/ArrayList;)V

    .line 979
    .line 980
    .line 981
    goto :goto_12

    .line 982
    :cond_1b
    new-instance v5, Lm0/p;

    .line 983
    .line 984
    const/4 v2, 0x3

    .line 985
    invoke-direct {v5, v0, p1, p2, v2}, Lm0/p;-><init>(Lm0/d;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 986
    .line 987
    .line 988
    new-instance v8, LC0/j;

    .line 989
    .line 990
    const/16 p1, 0x10

    .line 991
    .line 992
    invoke-direct {v8, v0, p1, p2}, LC0/j;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 993
    .line 994
    .line 995
    invoke-virtual {v0}, Lm0/d;->D()Landroid/os/Handler;

    .line 996
    .line 997
    .line 998
    move-result-object v9

    .line 999
    invoke-virtual {v0}, Lm0/d;->q()Ljava/util/concurrent/ExecutorService;

    .line 1000
    .line 1001
    .line 1002
    move-result-object v10

    .line 1003
    const-wide/16 v6, 0x7530

    .line 1004
    .line 1005
    invoke-static/range {v5 .. v10}, Lm0/d;->m(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 1006
    .line 1007
    .line 1008
    move-result-object p1

    .line 1009
    if-nez p1, :cond_1c

    .line 1010
    .line 1011
    invoke-virtual {v0}, Lm0/d;->n()Lm0/h;

    .line 1012
    .line 1013
    .line 1014
    move-result-object p1

    .line 1015
    const/16 v2, 0x19

    .line 1016
    .line 1017
    invoke-virtual {v0, v2, v4, p1}, Lm0/d;->H(IILm0/h;)V

    .line 1018
    .line 1019
    .line 1020
    invoke-virtual {p2, p1, v3}, LI1/q;->g(Lm0/h;Ljava/util/ArrayList;)V
    :try_end_a
    .catch Ljava/lang/RuntimeException; {:try_start_a .. :try_end_a} :catch_7

    .line 1021
    .line 1022
    .line 1023
    goto :goto_12

    .line 1024
    :catch_7
    move-exception p1

    .line 1025
    new-instance p2, Li2/b;

    .line 1026
    .line 1027
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1028
    .line 1029
    .line 1030
    move-result-object v0

    .line 1031
    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 1032
    .line 1033
    .line 1034
    move-result-object p1

    .line 1035
    const-string v2, "error"

    .line 1036
    .line 1037
    invoke-direct {p2, v2, v0, p1}, Li2/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1038
    .line 1039
    .line 1040
    invoke-static {p2}, La/a;->z0(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    .line 1041
    .line 1042
    .line 1043
    move-result-object p1

    .line 1044
    iget-object p2, v1, Lg2/g;->c:Lz1/g;

    .line 1045
    .line 1046
    invoke-virtual {p2, p1}, Lz1/g;->f(Ljava/lang/Object;)V

    .line 1047
    .line 1048
    .line 1049
    :cond_1c
    :goto_12
    return-void

    .line 1050
    :pswitch_a
    new-instance v0, Ljava/util/ArrayList;

    .line 1051
    .line 1052
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 1053
    .line 1054
    .line 1055
    check-cast p1, Ljava/util/ArrayList;

    .line 1056
    .line 1057
    const/4 v1, 0x0

    .line 1058
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1059
    .line 1060
    .line 1061
    move-result-object p1

    .line 1062
    check-cast p1, Li2/t;

    .line 1063
    .line 1064
    new-instance v1, Lg2/g;

    .line 1065
    .line 1066
    const/16 v2, 0xb

    .line 1067
    .line 1068
    invoke-direct {v1, v0, p2, v2}, Lg2/g;-><init>(Ljava/util/ArrayList;Lz1/g;I)V

    .line 1069
    .line 1070
    .line 1071
    iget-object v0, p0, Li2/c;->g:Li2/G;

    .line 1072
    .line 1073
    iget-object v2, v0, Li2/G;->f:Lm0/d;

    .line 1074
    .line 1075
    if-nez v2, :cond_1d

    .line 1076
    .line 1077
    invoke-static {}, Li2/G;->a()Li2/b;

    .line 1078
    .line 1079
    .line 1080
    move-result-object p1

    .line 1081
    invoke-static {p1}, La/a;->z0(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    .line 1082
    .line 1083
    .line 1084
    move-result-object p1

    .line 1085
    invoke-virtual {p2, p1}, Lz1/g;->f(Ljava/lang/Object;)V

    .line 1086
    .line 1087
    .line 1088
    goto :goto_13

    .line 1089
    :cond_1d
    :try_start_b
    new-instance p2, Lm0/b;

    .line 1090
    .line 1091
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 1092
    .line 1093
    .line 1094
    invoke-static {p1}, LM0/a;->J(Li2/t;)Ljava/lang/String;

    .line 1095
    .line 1096
    .line 1097
    move-result-object p1

    .line 1098
    iput-object p1, p2, Lm0/b;->a:Ljava/lang/String;

    .line 1099
    .line 1100
    iget-object p1, v0, Li2/G;->f:Lm0/d;

    .line 1101
    .line 1102
    new-instance v0, LN2/w;

    .line 1103
    .line 1104
    invoke-direct {v0, p2}, LN2/w;-><init>(Lm0/b;)V

    .line 1105
    .line 1106
    .line 1107
    new-instance p2, LI1/q;

    .line 1108
    .line 1109
    const/16 v2, 0x9

    .line 1110
    .line 1111
    invoke-direct {p2, v2, v1}, LI1/q;-><init>(ILjava/lang/Object;)V

    .line 1112
    .line 1113
    .line 1114
    invoke-virtual {p1, p2, v0}, Lm0/d;->j(LI1/q;LN2/w;)V
    :try_end_b
    .catch Ljava/lang/RuntimeException; {:try_start_b .. :try_end_b} :catch_8

    .line 1115
    .line 1116
    .line 1117
    goto :goto_13

    .line 1118
    :catch_8
    move-exception p1

    .line 1119
    new-instance p2, Li2/b;

    .line 1120
    .line 1121
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1122
    .line 1123
    .line 1124
    move-result-object v0

    .line 1125
    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 1126
    .line 1127
    .line 1128
    move-result-object p1

    .line 1129
    const-string v2, "error"

    .line 1130
    .line 1131
    invoke-direct {p2, v2, v0, p1}, Li2/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1132
    .line 1133
    .line 1134
    invoke-static {p2}, La/a;->z0(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    .line 1135
    .line 1136
    .line 1137
    move-result-object p1

    .line 1138
    iget-object p2, v1, Lg2/g;->c:Lz1/g;

    .line 1139
    .line 1140
    invoke-virtual {p2, p1}, Lz1/g;->f(Ljava/lang/Object;)V

    .line 1141
    .line 1142
    .line 1143
    :goto_13
    return-void

    .line 1144
    :pswitch_b
    new-instance v0, Ljava/util/ArrayList;

    .line 1145
    .line 1146
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 1147
    .line 1148
    .line 1149
    check-cast p1, Ljava/util/ArrayList;

    .line 1150
    .line 1151
    const/4 v1, 0x0

    .line 1152
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1153
    .line 1154
    .line 1155
    move-result-object p1

    .line 1156
    check-cast p1, Ljava/lang/String;

    .line 1157
    .line 1158
    new-instance v1, Lg2/g;

    .line 1159
    .line 1160
    const/16 v2, 0xa

    .line 1161
    .line 1162
    invoke-direct {v1, v0, p2, v2}, Lg2/g;-><init>(Ljava/util/ArrayList;Lz1/g;I)V

    .line 1163
    .line 1164
    .line 1165
    iget-object v0, p0, Li2/c;->g:Li2/G;

    .line 1166
    .line 1167
    iget-object v0, v0, Li2/G;->f:Lm0/d;

    .line 1168
    .line 1169
    if-nez v0, :cond_1e

    .line 1170
    .line 1171
    invoke-static {}, Li2/G;->a()Li2/b;

    .line 1172
    .line 1173
    .line 1174
    move-result-object p1

    .line 1175
    invoke-static {p1}, La/a;->z0(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    .line 1176
    .line 1177
    .line 1178
    move-result-object p1

    .line 1179
    invoke-virtual {p2, p1}, Lz1/g;->f(Ljava/lang/Object;)V

    .line 1180
    .line 1181
    .line 1182
    goto :goto_15

    .line 1183
    :cond_1e
    :try_start_c
    new-instance p2, LI1/q;

    .line 1184
    .line 1185
    const/16 v2, 0xc

    .line 1186
    .line 1187
    invoke-direct {p2, v2, v1}, LI1/q;-><init>(ILjava/lang/Object;)V

    .line 1188
    .line 1189
    .line 1190
    if-eqz p1, :cond_1f

    .line 1191
    .line 1192
    new-instance v2, LN2/w;

    .line 1193
    .line 1194
    invoke-direct {v2}, LN2/w;-><init>()V

    .line 1195
    .line 1196
    .line 1197
    iput-object p1, v2, LN2/w;->b:Ljava/lang/String;

    .line 1198
    .line 1199
    invoke-virtual {v0, p2, v2}, Lm0/d;->b(LI1/q;LN2/w;)V

    .line 1200
    .line 1201
    .line 1202
    goto :goto_15

    .line 1203
    :catch_9
    move-exception p1

    .line 1204
    goto :goto_14

    .line 1205
    :cond_1f
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 1206
    .line 1207
    const-string p2, "Purchase token must be set"

    .line 1208
    .line 1209
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1210
    .line 1211
    .line 1212
    throw p1
    :try_end_c
    .catch Ljava/lang/RuntimeException; {:try_start_c .. :try_end_c} :catch_9

    .line 1213
    :goto_14
    new-instance p2, Li2/b;

    .line 1214
    .line 1215
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1216
    .line 1217
    .line 1218
    move-result-object v0

    .line 1219
    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 1220
    .line 1221
    .line 1222
    move-result-object p1

    .line 1223
    const-string v2, "error"

    .line 1224
    .line 1225
    invoke-direct {p2, v2, v0, p1}, Li2/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1226
    .line 1227
    .line 1228
    invoke-static {p2}, La/a;->z0(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    .line 1229
    .line 1230
    .line 1231
    move-result-object p1

    .line 1232
    iget-object p2, v1, Lg2/g;->c:Lz1/g;

    .line 1233
    .line 1234
    invoke-virtual {p2, p1}, Lz1/g;->f(Ljava/lang/Object;)V

    .line 1235
    .line 1236
    .line 1237
    :goto_15
    return-void

    .line 1238
    :pswitch_c
    iget-object p1, p0, Li2/c;->g:Li2/G;

    .line 1239
    .line 1240
    new-instance v0, Ljava/util/ArrayList;

    .line 1241
    .line 1242
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 1243
    .line 1244
    .line 1245
    :try_start_d
    iget-object p1, p1, Li2/G;->f:Lm0/d;

    .line 1246
    .line 1247
    if-eqz p1, :cond_20

    .line 1248
    .line 1249
    invoke-virtual {p1}, Lm0/d;->g()Z

    .line 1250
    .line 1251
    .line 1252
    move-result p1

    .line 1253
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1254
    .line 1255
    .line 1256
    move-result-object p1

    .line 1257
    const/4 v1, 0x0

    .line 1258
    invoke-virtual {v0, v1, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 1259
    .line 1260
    .line 1261
    goto :goto_17

    .line 1262
    :catchall_3
    move-exception p1

    .line 1263
    goto :goto_16

    .line 1264
    :cond_20
    invoke-static {}, Li2/G;->a()Li2/b;

    .line 1265
    .line 1266
    .line 1267
    move-result-object p1

    .line 1268
    throw p1
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_3

    .line 1269
    :goto_16
    invoke-static {p1}, La/a;->z0(Ljava/lang/Throwable;)Ljava/util/ArrayList;

    .line 1270
    .line 1271
    .line 1272
    move-result-object v0

    .line 1273
    :goto_17
    invoke-virtual {p2, v0}, Lz1/g;->f(Ljava/lang/Object;)V

    .line 1274
    .line 1275
    .line 1276
    return-void

    .line 1277
    :pswitch_data_0
    .packed-switch 0x0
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
