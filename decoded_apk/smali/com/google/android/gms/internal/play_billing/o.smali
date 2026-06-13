.class public final synthetic Lcom/google/android/gms/internal/play_billing/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/function/Function;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/google/android/gms/internal/play_billing/o;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/play_billing/o;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lcom/google/android/gms/internal/play_billing/H;

    .line 7
    .line 8
    iget v0, p1, Lcom/google/android/gms/internal/play_billing/x;->b:I

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    if-eq v0, v1, :cond_0

    .line 14
    .line 15
    iget-object v2, p1, Lcom/google/android/gms/internal/play_billing/x;->a:[Ljava/lang/Object;

    .line 16
    .line 17
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/I;->o(I[Ljava/lang/Object;)Lcom/google/android/gms/internal/play_billing/I;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    iput v2, p1, Lcom/google/android/gms/internal/play_billing/x;->b:I

    .line 26
    .line 27
    iput-boolean v1, p1, Lcom/google/android/gms/internal/play_billing/x;->c:Z

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object p1, p1, Lcom/google/android/gms/internal/play_billing/x;->a:[Ljava/lang/Object;

    .line 31
    .line 32
    const/4 v0, 0x0

    .line 33
    aget-object p1, p1, v0

    .line 34
    .line 35
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    new-instance v0, Lcom/google/android/gms/internal/play_billing/b0;

    .line 39
    .line 40
    invoke-direct {v0, p1}, Lcom/google/android/gms/internal/play_billing/b0;-><init>(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    sget-object v0, Lcom/google/android/gms/internal/play_billing/Z;->n:Lcom/google/android/gms/internal/play_billing/Z;

    .line 45
    .line 46
    :goto_0
    return-object v0

    .line 47
    :pswitch_0
    check-cast p1, Lcom/google/android/gms/internal/play_billing/z;

    .line 48
    .line 49
    const/4 v0, 0x1

    .line 50
    iput-boolean v0, p1, Lcom/google/android/gms/internal/play_billing/x;->c:Z

    .line 51
    .line 52
    iget-object v0, p1, Lcom/google/android/gms/internal/play_billing/x;->a:[Ljava/lang/Object;

    .line 53
    .line 54
    iget p1, p1, Lcom/google/android/gms/internal/play_billing/x;->b:I

    .line 55
    .line 56
    invoke-static {p1, v0}, Lcom/google/android/gms/internal/play_billing/D;->o(I[Ljava/lang/Object;)Lcom/google/android/gms/internal/play_billing/T;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    return-object p1

    .line 61
    :pswitch_1
    check-cast p1, Lcom/google/android/gms/internal/play_billing/F;

    .line 62
    .line 63
    iget-object p1, p1, Lcom/google/android/gms/internal/play_billing/F;->a:Ljava/util/ArrayList;

    .line 64
    .line 65
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    const-string v1, "initialCapacity"

    .line 70
    .line 71
    invoke-static {v1, v0}, Lcom/google/android/gms/internal/play_billing/f1;->j(Ljava/lang/String;I)V

    .line 72
    .line 73
    .line 74
    new-array v0, v0, [Ljava/lang/Object;

    .line 75
    .line 76
    sget-object v1, Lcom/google/android/gms/internal/play_billing/P;->f:Lcom/google/android/gms/internal/play_billing/P;

    .line 77
    .line 78
    invoke-static {p1, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    instance-of v1, p1, Lcom/google/android/gms/internal/play_billing/K;

    .line 86
    .line 87
    const/4 v2, 0x0

    .line 88
    if-eqz v1, :cond_2

    .line 89
    .line 90
    check-cast p1, Lcom/google/android/gms/internal/play_billing/K;

    .line 91
    .line 92
    :goto_1
    move v1, v2

    .line 93
    goto :goto_2

    .line 94
    :cond_2
    new-instance v1, Lcom/google/android/gms/internal/play_billing/K;

    .line 95
    .line 96
    invoke-direct {v1, p1}, Lcom/google/android/gms/internal/play_billing/K;-><init>(Ljava/util/Iterator;)V

    .line 97
    .line 98
    .line 99
    move-object p1, v1

    .line 100
    goto :goto_1

    .line 101
    :goto_2
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/K;->hasNext()Z

    .line 102
    .line 103
    .line 104
    move-result v3

    .line 105
    const/4 v4, 0x1

    .line 106
    if-eqz v3, :cond_15

    .line 107
    .line 108
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/K;->next()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    check-cast v3, Lcom/google/android/gms/internal/play_billing/Q;

    .line 113
    .line 114
    :cond_3
    :goto_3
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/K;->hasNext()Z

    .line 115
    .line 116
    .line 117
    move-result v5

    .line 118
    if-eqz v5, :cond_13

    .line 119
    .line 120
    iget-boolean v5, p1, Lcom/google/android/gms/internal/play_billing/K;->g:Z

    .line 121
    .line 122
    if-nez v5, :cond_4

    .line 123
    .line 124
    iget-object v5, p1, Lcom/google/android/gms/internal/play_billing/K;->f:Ljava/util/Iterator;

    .line 125
    .line 126
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v5

    .line 130
    iput-object v5, p1, Lcom/google/android/gms/internal/play_billing/K;->h:Ljava/lang/Object;

    .line 131
    .line 132
    iput-boolean v4, p1, Lcom/google/android/gms/internal/play_billing/K;->g:Z

    .line 133
    .line 134
    :cond_4
    iget-object v5, p1, Lcom/google/android/gms/internal/play_billing/K;->h:Ljava/lang/Object;

    .line 135
    .line 136
    check-cast v5, Lcom/google/android/gms/internal/play_billing/Q;

    .line 137
    .line 138
    iget-object v6, v3, Lcom/google/android/gms/internal/play_billing/Q;->f:Lcom/google/android/gms/internal/play_billing/w;

    .line 139
    .line 140
    iget-object v7, v5, Lcom/google/android/gms/internal/play_billing/Q;->g:Lcom/google/android/gms/internal/play_billing/w;

    .line 141
    .line 142
    invoke-virtual {v6, v7}, Lcom/google/android/gms/internal/play_billing/w;->a(Lcom/google/android/gms/internal/play_billing/w;)I

    .line 143
    .line 144
    .line 145
    move-result v6

    .line 146
    if-gtz v6, :cond_13

    .line 147
    .line 148
    iget-object v6, v5, Lcom/google/android/gms/internal/play_billing/Q;->f:Lcom/google/android/gms/internal/play_billing/w;

    .line 149
    .line 150
    iget-object v7, v3, Lcom/google/android/gms/internal/play_billing/Q;->g:Lcom/google/android/gms/internal/play_billing/w;

    .line 151
    .line 152
    invoke-virtual {v6, v7}, Lcom/google/android/gms/internal/play_billing/w;->a(Lcom/google/android/gms/internal/play_billing/w;)I

    .line 153
    .line 154
    .line 155
    move-result v8

    .line 156
    if-gtz v8, :cond_13

    .line 157
    .line 158
    iget-object v8, v3, Lcom/google/android/gms/internal/play_billing/Q;->f:Lcom/google/android/gms/internal/play_billing/w;

    .line 159
    .line 160
    invoke-virtual {v8, v6}, Lcom/google/android/gms/internal/play_billing/w;->a(Lcom/google/android/gms/internal/play_billing/w;)I

    .line 161
    .line 162
    .line 163
    move-result v9

    .line 164
    iget-object v10, v5, Lcom/google/android/gms/internal/play_billing/Q;->g:Lcom/google/android/gms/internal/play_billing/w;

    .line 165
    .line 166
    invoke-virtual {v7, v10}, Lcom/google/android/gms/internal/play_billing/w;->a(Lcom/google/android/gms/internal/play_billing/w;)I

    .line 167
    .line 168
    .line 169
    move-result v11

    .line 170
    if-ltz v9, :cond_6

    .line 171
    .line 172
    if-lez v11, :cond_5

    .line 173
    .line 174
    goto :goto_4

    .line 175
    :cond_5
    move-object v9, v3

    .line 176
    goto :goto_7

    .line 177
    :cond_6
    :goto_4
    if-gtz v9, :cond_8

    .line 178
    .line 179
    if-gez v11, :cond_7

    .line 180
    .line 181
    goto :goto_5

    .line 182
    :cond_7
    move-object v9, v5

    .line 183
    goto :goto_7

    .line 184
    :cond_8
    :goto_5
    if-ltz v9, :cond_9

    .line 185
    .line 186
    move-object v6, v8

    .line 187
    :cond_9
    if-gtz v11, :cond_a

    .line 188
    .line 189
    move-object v10, v7

    .line 190
    :cond_a
    invoke-virtual {v6, v10}, Lcom/google/android/gms/internal/play_billing/w;->a(Lcom/google/android/gms/internal/play_billing/w;)I

    .line 191
    .line 192
    .line 193
    move-result v9

    .line 194
    if-gtz v9, :cond_b

    .line 195
    .line 196
    move v9, v4

    .line 197
    goto :goto_6

    .line 198
    :cond_b
    move v9, v2

    .line 199
    :goto_6
    if-eqz v9, :cond_12

    .line 200
    .line 201
    new-instance v9, Lcom/google/android/gms/internal/play_billing/Q;

    .line 202
    .line 203
    invoke-direct {v9, v6, v10}, Lcom/google/android/gms/internal/play_billing/Q;-><init>(Lcom/google/android/gms/internal/play_billing/w;Lcom/google/android/gms/internal/play_billing/w;)V

    .line 204
    .line 205
    .line 206
    :goto_7
    iget-object v6, v9, Lcom/google/android/gms/internal/play_billing/Q;->f:Lcom/google/android/gms/internal/play_billing/w;

    .line 207
    .line 208
    iget-object v9, v9, Lcom/google/android/gms/internal/play_billing/Q;->g:Lcom/google/android/gms/internal/play_billing/w;

    .line 209
    .line 210
    invoke-virtual {v6, v9}, Lcom/google/android/gms/internal/play_billing/w;->equals(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    move-result v6

    .line 214
    if-eqz v6, :cond_11

    .line 215
    .line 216
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/K;->next()Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v5

    .line 220
    check-cast v5, Lcom/google/android/gms/internal/play_billing/Q;

    .line 221
    .line 222
    iget-object v6, v5, Lcom/google/android/gms/internal/play_billing/Q;->f:Lcom/google/android/gms/internal/play_billing/w;

    .line 223
    .line 224
    invoke-virtual {v8, v6}, Lcom/google/android/gms/internal/play_billing/w;->a(Lcom/google/android/gms/internal/play_billing/w;)I

    .line 225
    .line 226
    .line 227
    move-result v6

    .line 228
    iget-object v9, v5, Lcom/google/android/gms/internal/play_billing/Q;->g:Lcom/google/android/gms/internal/play_billing/w;

    .line 229
    .line 230
    invoke-virtual {v7, v9}, Lcom/google/android/gms/internal/play_billing/w;->a(Lcom/google/android/gms/internal/play_billing/w;)I

    .line 231
    .line 232
    .line 233
    move-result v7

    .line 234
    if-gtz v6, :cond_c

    .line 235
    .line 236
    if-gez v7, :cond_3

    .line 237
    .line 238
    :cond_c
    if-ltz v6, :cond_e

    .line 239
    .line 240
    if-lez v7, :cond_d

    .line 241
    .line 242
    goto :goto_9

    .line 243
    :cond_d
    :goto_8
    move-object v3, v5

    .line 244
    goto/16 :goto_3

    .line 245
    .line 246
    :cond_e
    :goto_9
    if-gtz v6, :cond_f

    .line 247
    .line 248
    goto :goto_a

    .line 249
    :cond_f
    iget-object v8, v5, Lcom/google/android/gms/internal/play_billing/Q;->f:Lcom/google/android/gms/internal/play_billing/w;

    .line 250
    .line 251
    :goto_a
    if-gez v7, :cond_10

    .line 252
    .line 253
    move-object v3, v5

    .line 254
    :cond_10
    new-instance v5, Lcom/google/android/gms/internal/play_billing/Q;

    .line 255
    .line 256
    iget-object v3, v3, Lcom/google/android/gms/internal/play_billing/Q;->g:Lcom/google/android/gms/internal/play_billing/w;

    .line 257
    .line 258
    invoke-direct {v5, v8, v3}, Lcom/google/android/gms/internal/play_billing/Q;-><init>(Lcom/google/android/gms/internal/play_billing/w;Lcom/google/android/gms/internal/play_billing/w;)V

    .line 259
    .line 260
    .line 261
    goto :goto_8

    .line 262
    :cond_11
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 263
    .line 264
    filled-new-array {v3, v5}, [Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    const-string v1, "Overlapping ranges not permitted but found %s overlapping %s"

    .line 269
    .line 270
    invoke-static {v1, v0}, Lcom/google/android/gms/internal/play_billing/f1;->f(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 275
    .line 276
    .line 277
    throw p1

    .line 278
    :cond_12
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 279
    .line 280
    filled-new-array {v3, v5}, [Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    const-string v1, "intersection is undefined for disconnected ranges %s and %s"

    .line 285
    .line 286
    invoke-static {v1, v0}, Lcom/google/android/gms/internal/play_billing/f1;->f(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    throw p1

    .line 294
    :cond_13
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 295
    .line 296
    .line 297
    array-length v4, v0

    .line 298
    add-int/lit8 v5, v1, 0x1

    .line 299
    .line 300
    invoke-static {v4, v5}, Lcom/google/android/gms/internal/play_billing/x;->b(II)I

    .line 301
    .line 302
    .line 303
    move-result v6

    .line 304
    if-gt v6, v4, :cond_14

    .line 305
    .line 306
    goto :goto_b

    .line 307
    :cond_14
    invoke-static {v0, v6}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 308
    .line 309
    .line 310
    move-result-object v0

    .line 311
    :goto_b
    aput-object v3, v0, v1

    .line 312
    .line 313
    move v1, v5

    .line 314
    goto/16 :goto_2

    .line 315
    .line 316
    :cond_15
    invoke-static {v1, v0}, Lcom/google/android/gms/internal/play_billing/D;->o(I[Ljava/lang/Object;)Lcom/google/android/gms/internal/play_billing/T;

    .line 317
    .line 318
    .line 319
    move-result-object p1

    .line 320
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 321
    .line 322
    .line 323
    move-result v0

    .line 324
    if-eqz v0, :cond_16

    .line 325
    .line 326
    sget-object p1, Lcom/google/android/gms/internal/play_billing/G;->g:Lcom/google/android/gms/internal/play_billing/G;

    .line 327
    .line 328
    goto :goto_e

    .line 329
    :cond_16
    iget v0, p1, Lcom/google/android/gms/internal/play_billing/T;->i:I

    .line 330
    .line 331
    if-ne v0, v4, :cond_1a

    .line 332
    .line 333
    invoke-virtual {p1, v2}, Lcom/google/android/gms/internal/play_billing/D;->q(I)Lcom/google/android/gms/internal/play_billing/A;

    .line 334
    .line 335
    .line 336
    move-result-object v0

    .line 337
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/A;->next()Ljava/lang/Object;

    .line 338
    .line 339
    .line 340
    move-result-object v1

    .line 341
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/A;->hasNext()Z

    .line 342
    .line 343
    .line 344
    move-result v3

    .line 345
    if-nez v3, :cond_17

    .line 346
    .line 347
    check-cast v1, Lcom/google/android/gms/internal/play_billing/Q;

    .line 348
    .line 349
    sget-object v0, Lcom/google/android/gms/internal/play_billing/Q;->h:Lcom/google/android/gms/internal/play_billing/Q;

    .line 350
    .line 351
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/play_billing/Q;->equals(Ljava/lang/Object;)Z

    .line 352
    .line 353
    .line 354
    move-result v0

    .line 355
    if-eqz v0, :cond_1a

    .line 356
    .line 357
    sget-object p1, Lcom/google/android/gms/internal/play_billing/G;->h:Lcom/google/android/gms/internal/play_billing/G;

    .line 358
    .line 359
    goto :goto_e

    .line 360
    :cond_17
    new-instance p1, Ljava/lang/StringBuilder;

    .line 361
    .line 362
    const-string v3, "expected one element but was: <"

    .line 363
    .line 364
    invoke-direct {p1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 365
    .line 366
    .line 367
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 368
    .line 369
    .line 370
    :goto_c
    const/4 v1, 0x4

    .line 371
    if-ge v2, v1, :cond_18

    .line 372
    .line 373
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/A;->hasNext()Z

    .line 374
    .line 375
    .line 376
    move-result v1

    .line 377
    if-eqz v1, :cond_18

    .line 378
    .line 379
    const-string v1, ", "

    .line 380
    .line 381
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 382
    .line 383
    .line 384
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/A;->next()Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object v1

    .line 388
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 389
    .line 390
    .line 391
    add-int/lit8 v2, v2, 0x1

    .line 392
    .line 393
    goto :goto_c

    .line 394
    :cond_18
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/A;->hasNext()Z

    .line 395
    .line 396
    .line 397
    move-result v0

    .line 398
    if-nez v0, :cond_19

    .line 399
    .line 400
    goto :goto_d

    .line 401
    :cond_19
    const-string v0, ", ..."

    .line 402
    .line 403
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 404
    .line 405
    .line 406
    :goto_d
    const/16 v0, 0x3e

    .line 407
    .line 408
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 409
    .line 410
    .line 411
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 412
    .line 413
    .line 414
    move-result-object p1

    .line 415
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 416
    .line 417
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 418
    .line 419
    .line 420
    throw v0

    .line 421
    :cond_1a
    new-instance v0, Lcom/google/android/gms/internal/play_billing/G;

    .line 422
    .line 423
    invoke-direct {v0, p1}, Lcom/google/android/gms/internal/play_billing/G;-><init>(Lcom/google/android/gms/internal/play_billing/T;)V

    .line 424
    .line 425
    .line 426
    move-object p1, v0

    .line 427
    :goto_e
    return-object p1

    .line 428
    nop

    .line 429
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
