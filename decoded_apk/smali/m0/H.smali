.class public abstract Lm0/H;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final A:Lm0/h;

.field public static final B:Lm0/h;

.field public static final C:Lm0/h;

.field public static final D:Lm0/h;

.field public static final E:Lm0/h;

.field public static final a:Lm0/h;

.field public static final b:Lm0/h;

.field public static final c:Lm0/h;

.field public static final d:Lm0/h;

.field public static final e:Lm0/h;

.field public static final f:Lm0/h;

.field public static final g:Lm0/h;

.field public static final h:Lm0/h;

.field public static final i:Lm0/h;

.field public static final j:Lm0/h;

.field public static final k:Lm0/h;

.field public static final l:Lm0/h;

.field public static final m:Lm0/h;

.field public static final n:Lm0/h;

.field public static final o:Lm0/h;

.field public static final p:Lm0/h;

.field public static final q:Lm0/h;

.field public static final r:Lm0/h;

.field public static final s:Lm0/h;

.field public static final t:Lm0/h;

.field public static final u:Lm0/h;

.field public static final v:Lm0/h;

.field public static final w:Lm0/h;

.field public static final x:Lm0/h;

.field public static final y:Lm0/h;

.field public static final z:Lm0/h;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x3

    .line 6
    iput v1, v0, Lm0/g;->a:I

    .line 7
    .line 8
    const-string v2, "Google Play In-app Billing API version is less than 3"

    .line 9
    .line 10
    iput-object v2, v0, Lm0/g;->b:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sput-object v0, Lm0/H;->a:Lm0/h;

    .line 17
    .line 18
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iput v1, v0, Lm0/g;->a:I

    .line 23
    .line 24
    const-string v2, "Google Play In-app Billing API version is less than 9"

    .line 25
    .line 26
    iput-object v2, v0, Lm0/g;->b:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sput-object v0, Lm0/H;->b:Lm0/h;

    .line 33
    .line 34
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput v1, v0, Lm0/g;->a:I

    .line 39
    .line 40
    const-string v1, "Billing service unavailable on device."

    .line 41
    .line 42
    iput-object v1, v0, Lm0/g;->b:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    sput-object v0, Lm0/H;->c:Lm0/h;

    .line 49
    .line 50
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    const/4 v2, 0x2

    .line 55
    iput v2, v0, Lm0/g;->a:I

    .line 56
    .line 57
    iput-object v1, v0, Lm0/g;->b:Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    sput-object v0, Lm0/H;->d:Lm0/h;

    .line 64
    .line 65
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    const/4 v1, 0x5

    .line 70
    iput v1, v0, Lm0/g;->a:I

    .line 71
    .line 72
    const-string v3, "Client is already in the process of connecting to billing service."

    .line 73
    .line 74
    iput-object v3, v0, Lm0/g;->b:Ljava/lang/String;

    .line 75
    .line 76
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    sput-object v0, Lm0/H;->e:Lm0/h;

    .line 81
    .line 82
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    iput v1, v0, Lm0/g;->a:I

    .line 87
    .line 88
    const-string v3, "The list of SKUs can\'t be empty."

    .line 89
    .line 90
    iput-object v3, v0, Lm0/g;->b:Ljava/lang/String;

    .line 91
    .line 92
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 93
    .line 94
    .line 95
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    iput v1, v0, Lm0/g;->a:I

    .line 100
    .line 101
    const-string v3, "SKU type can\'t be empty."

    .line 102
    .line 103
    iput-object v3, v0, Lm0/g;->b:Ljava/lang/String;

    .line 104
    .line 105
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 106
    .line 107
    .line 108
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    iput v1, v0, Lm0/g;->a:I

    .line 113
    .line 114
    const-string v3, "Product type can\'t be empty."

    .line 115
    .line 116
    iput-object v3, v0, Lm0/g;->b:Ljava/lang/String;

    .line 117
    .line 118
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    sput-object v0, Lm0/H;->f:Lm0/h;

    .line 123
    .line 124
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    const/4 v3, -0x2

    .line 129
    iput v3, v0, Lm0/g;->a:I

    .line 130
    .line 131
    const-string v4, "Client does not support extra params."

    .line 132
    .line 133
    iput-object v4, v0, Lm0/g;->b:Ljava/lang/String;

    .line 134
    .line 135
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    sput-object v0, Lm0/H;->g:Lm0/h;

    .line 140
    .line 141
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    iput v1, v0, Lm0/g;->a:I

    .line 146
    .line 147
    const-string v4, "Invalid purchase token."

    .line 148
    .line 149
    iput-object v4, v0, Lm0/g;->b:Ljava/lang/String;

    .line 150
    .line 151
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    sput-object v0, Lm0/H;->h:Lm0/h;

    .line 156
    .line 157
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    const/4 v4, 0x6

    .line 162
    iput v4, v0, Lm0/g;->a:I

    .line 163
    .line 164
    const-string v5, "An internal error occurred."

    .line 165
    .line 166
    iput-object v5, v0, Lm0/g;->b:Ljava/lang/String;

    .line 167
    .line 168
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    sput-object v0, Lm0/H;->i:Lm0/h;

    .line 173
    .line 174
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    iput v1, v0, Lm0/g;->a:I

    .line 179
    .line 180
    const-string v5, "SKU can\'t be null."

    .line 181
    .line 182
    iput-object v5, v0, Lm0/g;->b:Ljava/lang/String;

    .line 183
    .line 184
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 185
    .line 186
    .line 187
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    const/4 v5, 0x0

    .line 192
    iput v5, v0, Lm0/g;->a:I

    .line 193
    .line 194
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    sput-object v0, Lm0/H;->j:Lm0/h;

    .line 199
    .line 200
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    const/4 v5, -0x1

    .line 205
    iput v5, v0, Lm0/g;->a:I

    .line 206
    .line 207
    const-string v5, "Service connection is disconnected."

    .line 208
    .line 209
    iput-object v5, v0, Lm0/g;->b:Ljava/lang/String;

    .line 210
    .line 211
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    sput-object v0, Lm0/H;->k:Lm0/h;

    .line 216
    .line 217
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    iput v2, v0, Lm0/g;->a:I

    .line 222
    .line 223
    const-string v2, "Timeout communicating with service."

    .line 224
    .line 225
    iput-object v2, v0, Lm0/g;->b:Ljava/lang/String;

    .line 226
    .line 227
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    sput-object v0, Lm0/H;->l:Lm0/h;

    .line 232
    .line 233
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    iput v3, v0, Lm0/g;->a:I

    .line 238
    .line 239
    const-string v2, "Client does not support subscriptions."

    .line 240
    .line 241
    iput-object v2, v0, Lm0/g;->b:Ljava/lang/String;

    .line 242
    .line 243
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    sput-object v0, Lm0/H;->m:Lm0/h;

    .line 248
    .line 249
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    iput v3, v0, Lm0/g;->a:I

    .line 254
    .line 255
    const-string v2, "Client does not support subscriptions update."

    .line 256
    .line 257
    iput-object v2, v0, Lm0/g;->b:Ljava/lang/String;

    .line 258
    .line 259
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    sput-object v0, Lm0/H;->n:Lm0/h;

    .line 264
    .line 265
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    iput v3, v0, Lm0/g;->a:I

    .line 270
    .line 271
    const-string v2, "Client does not support get purchase history."

    .line 272
    .line 273
    iput-object v2, v0, Lm0/g;->b:Ljava/lang/String;

    .line 274
    .line 275
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 276
    .line 277
    .line 278
    move-result-object v0

    .line 279
    sput-object v0, Lm0/H;->o:Lm0/h;

    .line 280
    .line 281
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    iput v3, v0, Lm0/g;->a:I

    .line 286
    .line 287
    const-string v2, "Client does not support price change confirmation."

    .line 288
    .line 289
    iput-object v2, v0, Lm0/g;->b:Ljava/lang/String;

    .line 290
    .line 291
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    sput-object v0, Lm0/H;->p:Lm0/h;

    .line 296
    .line 297
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 298
    .line 299
    .line 300
    move-result-object v0

    .line 301
    iput v3, v0, Lm0/g;->a:I

    .line 302
    .line 303
    const-string v2, "Play Store version installed does not support cross selling products."

    .line 304
    .line 305
    iput-object v2, v0, Lm0/g;->b:Ljava/lang/String;

    .line 306
    .line 307
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 308
    .line 309
    .line 310
    move-result-object v0

    .line 311
    sput-object v0, Lm0/H;->q:Lm0/h;

    .line 312
    .line 313
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    iput v3, v0, Lm0/g;->a:I

    .line 318
    .line 319
    const-string v2, "Client does not support multi-item purchases."

    .line 320
    .line 321
    iput-object v2, v0, Lm0/g;->b:Ljava/lang/String;

    .line 322
    .line 323
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 324
    .line 325
    .line 326
    move-result-object v0

    .line 327
    sput-object v0, Lm0/H;->r:Lm0/h;

    .line 328
    .line 329
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 330
    .line 331
    .line 332
    move-result-object v0

    .line 333
    iput v3, v0, Lm0/g;->a:I

    .line 334
    .line 335
    const-string v2, "Client does not support offer_id_token."

    .line 336
    .line 337
    iput-object v2, v0, Lm0/g;->b:Ljava/lang/String;

    .line 338
    .line 339
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 340
    .line 341
    .line 342
    move-result-object v0

    .line 343
    sput-object v0, Lm0/H;->s:Lm0/h;

    .line 344
    .line 345
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 346
    .line 347
    .line 348
    move-result-object v0

    .line 349
    iput v3, v0, Lm0/g;->a:I

    .line 350
    .line 351
    const-string v2, "Client does not support ProductDetails."

    .line 352
    .line 353
    iput-object v2, v0, Lm0/g;->b:Ljava/lang/String;

    .line 354
    .line 355
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    sput-object v0, Lm0/H;->t:Lm0/h;

    .line 360
    .line 361
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 362
    .line 363
    .line 364
    move-result-object v0

    .line 365
    iput v3, v0, Lm0/g;->a:I

    .line 366
    .line 367
    const-string v2, "Client does not support in-app messages."

    .line 368
    .line 369
    iput-object v2, v0, Lm0/g;->b:Ljava/lang/String;

    .line 370
    .line 371
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 372
    .line 373
    .line 374
    move-result-object v0

    .line 375
    sput-object v0, Lm0/H;->u:Lm0/h;

    .line 376
    .line 377
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 378
    .line 379
    .line 380
    move-result-object v0

    .line 381
    iput v3, v0, Lm0/g;->a:I

    .line 382
    .line 383
    const-string v2, "Client does not support user choice billing."

    .line 384
    .line 385
    iput-object v2, v0, Lm0/g;->b:Ljava/lang/String;

    .line 386
    .line 387
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 388
    .line 389
    .line 390
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 391
    .line 392
    .line 393
    move-result-object v0

    .line 394
    iput v3, v0, Lm0/g;->a:I

    .line 395
    .line 396
    const-string v2, "Play Store version installed does not support external offer."

    .line 397
    .line 398
    iput-object v2, v0, Lm0/g;->b:Ljava/lang/String;

    .line 399
    .line 400
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 401
    .line 402
    .line 403
    move-result-object v0

    .line 404
    sput-object v0, Lm0/H;->v:Lm0/h;

    .line 405
    .line 406
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 407
    .line 408
    .line 409
    move-result-object v0

    .line 410
    iput v3, v0, Lm0/g;->a:I

    .line 411
    .line 412
    const-string v2, "Play Store version installed does not support multi-item purchases with season pass in one cart."

    .line 413
    .line 414
    iput-object v2, v0, Lm0/g;->b:Ljava/lang/String;

    .line 415
    .line 416
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 417
    .line 418
    .line 419
    move-result-object v0

    .line 420
    sput-object v0, Lm0/H;->w:Lm0/h;

    .line 421
    .line 422
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 423
    .line 424
    .line 425
    move-result-object v0

    .line 426
    iput v1, v0, Lm0/g;->a:I

    .line 427
    .line 428
    const-string v2, "Unknown feature"

    .line 429
    .line 430
    iput-object v2, v0, Lm0/g;->b:Ljava/lang/String;

    .line 431
    .line 432
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 433
    .line 434
    .line 435
    move-result-object v0

    .line 436
    sput-object v0, Lm0/H;->x:Lm0/h;

    .line 437
    .line 438
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 439
    .line 440
    .line 441
    move-result-object v0

    .line 442
    iput v3, v0, Lm0/g;->a:I

    .line 443
    .line 444
    const-string v2, "Play Store version installed does not support get billing config."

    .line 445
    .line 446
    iput-object v2, v0, Lm0/g;->b:Ljava/lang/String;

    .line 447
    .line 448
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 449
    .line 450
    .line 451
    move-result-object v0

    .line 452
    sput-object v0, Lm0/H;->y:Lm0/h;

    .line 453
    .line 454
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 455
    .line 456
    .line 457
    move-result-object v0

    .line 458
    iput v3, v0, Lm0/g;->a:I

    .line 459
    .line 460
    const-string v2, "Query product details with serialized docid is not supported."

    .line 461
    .line 462
    iput-object v2, v0, Lm0/g;->b:Ljava/lang/String;

    .line 463
    .line 464
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 465
    .line 466
    .line 467
    move-result-object v0

    .line 468
    sput-object v0, Lm0/H;->z:Lm0/h;

    .line 469
    .line 470
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 471
    .line 472
    .line 473
    move-result-object v0

    .line 474
    const/4 v2, 0x4

    .line 475
    iput v2, v0, Lm0/g;->a:I

    .line 476
    .line 477
    const-string v2, "Item is unavailable for purchase."

    .line 478
    .line 479
    iput-object v2, v0, Lm0/g;->b:Ljava/lang/String;

    .line 480
    .line 481
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 482
    .line 483
    .line 484
    move-result-object v0

    .line 485
    sput-object v0, Lm0/H;->A:Lm0/h;

    .line 486
    .line 487
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 488
    .line 489
    .line 490
    move-result-object v0

    .line 491
    iput v3, v0, Lm0/g;->a:I

    .line 492
    .line 493
    const-string v2, "Query product details with developer specified account is not supported."

    .line 494
    .line 495
    iput-object v2, v0, Lm0/g;->b:Ljava/lang/String;

    .line 496
    .line 497
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 498
    .line 499
    .line 500
    move-result-object v0

    .line 501
    sput-object v0, Lm0/H;->B:Lm0/h;

    .line 502
    .line 503
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 504
    .line 505
    .line 506
    move-result-object v0

    .line 507
    iput v3, v0, Lm0/g;->a:I

    .line 508
    .line 509
    const-string v2, "Play Store version installed does not support alternative billing only."

    .line 510
    .line 511
    iput-object v2, v0, Lm0/g;->b:Ljava/lang/String;

    .line 512
    .line 513
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 514
    .line 515
    .line 516
    move-result-object v0

    .line 517
    sput-object v0, Lm0/H;->C:Lm0/h;

    .line 518
    .line 519
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 520
    .line 521
    .line 522
    move-result-object v0

    .line 523
    iput v1, v0, Lm0/g;->a:I

    .line 524
    .line 525
    const-string v1, "To use this API you must specify a PurchasesUpdateListener when initializing a BillingClient."

    .line 526
    .line 527
    iput-object v1, v0, Lm0/g;->b:Ljava/lang/String;

    .line 528
    .line 529
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 530
    .line 531
    .line 532
    move-result-object v0

    .line 533
    sput-object v0, Lm0/H;->D:Lm0/h;

    .line 534
    .line 535
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 536
    .line 537
    .line 538
    move-result-object v0

    .line 539
    iput v4, v0, Lm0/g;->a:I

    .line 540
    .line 541
    const-string v1, "An error occurred while retrieving billing override."

    .line 542
    .line 543
    iput-object v1, v0, Lm0/g;->b:Ljava/lang/String;

    .line 544
    .line 545
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 546
    .line 547
    .line 548
    move-result-object v0

    .line 549
    sput-object v0, Lm0/H;->E:Lm0/h;

    .line 550
    .line 551
    return-void
.end method

.method public static a(Ljava/lang/String;I)Lm0/h;
    .locals 1

    .line 1
    invoke-static {}, Lm0/h;->a()Lm0/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput p1, v0, Lm0/g;->a:I

    .line 6
    .line 7
    iput-object p0, v0, Lm0/g;->b:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0}, Lm0/g;->a()Lm0/h;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
