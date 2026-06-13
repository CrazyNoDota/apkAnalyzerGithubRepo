.class public final Lm2/i;
.super Lm2/b;
.source "SourceFile"


# instance fields
.field public final d:LI1/E;


# direct methods
.method public constructor <init>(LI1/E;)V
    .locals 1

    .line 1
    const-string v0, "registrar"

    .line 2
    .line 3
    invoke-static {p1, v0}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lm2/i;->d:LI1/E;

    .line 10
    .line 11
    return-void
.end method

.method public static final l(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "Failed to create new Dart proxy instance of "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string p0, ": "

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string p0, ". "

    .line 20
    .line 21
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    const-string p1, "PigeonProxyApiBaseCodec"

    .line 32
    .line 33
    invoke-static {p1, p0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 34
    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public final f(BLjava/nio/ByteBuffer;)Ljava/lang/Object;
    .locals 3

    .line 1
    const-string v0, "buffer"

    .line 2
    .line 3
    invoke-static {p2, v0}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/16 v0, -0x80

    .line 7
    .line 8
    if-ne p1, v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0, p2}, Lb2/r;->e(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const-string p2, "null cannot be cast to non-null type kotlin.Long"

    .line 15
    .line 16
    invoke-static {p1, p2}, LA2/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    check-cast p1, Ljava/lang/Long;

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 22
    .line 23
    .line 24
    move-result-wide p1

    .line 25
    iget-object v0, p0, Lm2/i;->d:LI1/E;

    .line 26
    .line 27
    iget-object v0, v0, LI1/E;->h:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v0, Lm2/d;

    .line 30
    .line 31
    invoke-virtual {v0, p1, p2}, Lm2/d;->e(J)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-nez v0, :cond_0

    .line 36
    .line 37
    new-instance v1, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    const-string v2, "Failed to find instance with identifier: "

    .line 40
    .line 41
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    const-string p2, "PigeonProxyApiBaseCodec"

    .line 52
    .line 53
    invoke-static {p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 54
    .line 55
    .line 56
    :cond_0
    return-object v0

    .line 57
    :cond_1
    invoke-super {p0, p1, p2}, Lm2/b;->f(BLjava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    return-object p1
.end method

.method public final k(Lb2/q;Ljava/lang/Object;)V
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
    instance-of v3, v2, Ljava/lang/Boolean;

    .line 8
    .line 9
    if-nez v3, :cond_46

    .line 10
    .line 11
    instance-of v3, v2, [B

    .line 12
    .line 13
    if-nez v3, :cond_46

    .line 14
    .line 15
    instance-of v3, v2, Ljava/lang/Double;

    .line 16
    .line 17
    if-nez v3, :cond_46

    .line 18
    .line 19
    instance-of v3, v2, [D

    .line 20
    .line 21
    if-nez v3, :cond_46

    .line 22
    .line 23
    instance-of v3, v2, [F

    .line 24
    .line 25
    if-nez v3, :cond_46

    .line 26
    .line 27
    instance-of v3, v2, Ljava/lang/Integer;

    .line 28
    .line 29
    if-nez v3, :cond_46

    .line 30
    .line 31
    instance-of v3, v2, [I

    .line 32
    .line 33
    if-nez v3, :cond_46

    .line 34
    .line 35
    instance-of v3, v2, Ljava/util/List;

    .line 36
    .line 37
    if-nez v3, :cond_46

    .line 38
    .line 39
    instance-of v3, v2, Ljava/lang/Long;

    .line 40
    .line 41
    if-nez v3, :cond_46

    .line 42
    .line 43
    instance-of v3, v2, [J

    .line 44
    .line 45
    if-nez v3, :cond_46

    .line 46
    .line 47
    instance-of v3, v2, Ljava/util/Map;

    .line 48
    .line 49
    if-nez v3, :cond_46

    .line 50
    .line 51
    instance-of v3, v2, Ljava/lang/String;

    .line 52
    .line 53
    if-nez v3, :cond_46

    .line 54
    .line 55
    instance-of v3, v2, Lm2/s;

    .line 56
    .line 57
    if-nez v3, :cond_46

    .line 58
    .line 59
    instance-of v3, v2, Lm2/l;

    .line 60
    .line 61
    if-nez v3, :cond_46

    .line 62
    .line 63
    instance-of v3, v2, Lm2/y;

    .line 64
    .line 65
    if-nez v3, :cond_46

    .line 66
    .line 67
    instance-of v3, v2, Lm2/P;

    .line 68
    .line 69
    if-nez v3, :cond_46

    .line 70
    .line 71
    instance-of v3, v2, Lm2/x;

    .line 72
    .line 73
    if-nez v3, :cond_46

    .line 74
    .line 75
    if-nez v2, :cond_0

    .line 76
    .line 77
    goto/16 :goto_5

    .line 78
    .line 79
    :cond_0
    instance-of v3, v2, Landroid/webkit/WebResourceRequest;

    .line 80
    .line 81
    const/4 v4, 0x0

    .line 82
    iget-object v5, v0, Lm2/i;->d:LI1/E;

    .line 83
    .line 84
    if-eqz v3, :cond_3

    .line 85
    .line 86
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    .line 88
    .line 89
    move-object v3, v2

    .line 90
    check-cast v3, Landroid/webkit/WebResourceRequest;

    .line 91
    .line 92
    new-instance v6, Lm2/h;

    .line 93
    .line 94
    const/4 v7, 0x7

    .line 95
    invoke-direct {v6, v7, v2}, Lm2/h;-><init>(ILjava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    iget-object v7, v5, LI1/E;->h:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v7, Lm2/d;

    .line 101
    .line 102
    invoke-virtual {v7, v3}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v8

    .line 106
    if-eqz v8, :cond_1

    .line 107
    .line 108
    goto/16 :goto_4

    .line 109
    .line 110
    :cond_1
    invoke-virtual {v7, v3}, Lm2/d;->b(Ljava/lang/Object;)J

    .line 111
    .line 112
    .line 113
    move-result-wide v7

    .line 114
    invoke-interface {v3}, Landroid/webkit/WebResourceRequest;->getUrl()Landroid/net/Uri;

    .line 115
    .line 116
    .line 117
    move-result-object v9

    .line 118
    invoke-virtual {v9}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v11

    .line 122
    invoke-interface {v3}, Landroid/webkit/WebResourceRequest;->isForMainFrame()Z

    .line 123
    .line 124
    .line 125
    move-result v9

    .line 126
    invoke-interface {v3}, Landroid/webkit/WebResourceRequest;->isRedirect()Z

    .line 127
    .line 128
    .line 129
    move-result v10

    .line 130
    invoke-interface {v3}, Landroid/webkit/WebResourceRequest;->hasGesture()Z

    .line 131
    .line 132
    .line 133
    move-result v12

    .line 134
    invoke-interface {v3}, Landroid/webkit/WebResourceRequest;->getMethod()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v15

    .line 138
    invoke-interface {v3}, Landroid/webkit/WebResourceRequest;->getRequestHeaders()Ljava/util/Map;

    .line 139
    .line 140
    .line 141
    move-result-object v13

    .line 142
    if-nez v13, :cond_2

    .line 143
    .line 144
    invoke-static {}, Ljava/util/Collections;->emptyMap()Ljava/util/Map;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    :goto_0
    move-object/from16 v16, v3

    .line 149
    .line 150
    goto :goto_1

    .line 151
    :cond_2
    invoke-interface {v3}, Landroid/webkit/WebResourceRequest;->getRequestHeaders()Ljava/util/Map;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    goto :goto_0

    .line 156
    :goto_1
    invoke-virtual {v5}, LI1/E;->d()Lb2/l;

    .line 157
    .line 158
    .line 159
    move-result-object v3

    .line 160
    new-instance v14, LI1/C;

    .line 161
    .line 162
    iget-object v13, v5, LI1/E;->g:Ljava/lang/Object;

    .line 163
    .line 164
    check-cast v13, Lb2/g;

    .line 165
    .line 166
    const-string v0, "dev.flutter.pigeon.webview_flutter_android.WebResourceRequest.pigeon_newInstance"

    .line 167
    .line 168
    invoke-direct {v14, v13, v0, v3, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 169
    .line 170
    .line 171
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 176
    .line 177
    .line 178
    move-result-object v3

    .line 179
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 180
    .line 181
    .line 182
    move-result-object v13

    .line 183
    invoke-static {v12}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 184
    .line 185
    .line 186
    move-result-object v4

    .line 187
    move-object v10, v0

    .line 188
    move-object v12, v3

    .line 189
    move-object v0, v14

    .line 190
    move-object v14, v4

    .line 191
    filled-new-array/range {v10 .. v16}, [Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v3

    .line 195
    invoke-static {v3}, Lq2/e;->N([Ljava/lang/Object;)Ljava/util/List;

    .line 196
    .line 197
    .line 198
    move-result-object v3

    .line 199
    new-instance v4, Lm2/F;

    .line 200
    .line 201
    const/16 v7, 0xa

    .line 202
    .line 203
    invoke-direct {v4, v7, v6}, Lm2/F;-><init>(ILjava/lang/Object;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v0, v3, v4}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 207
    .line 208
    .line 209
    goto/16 :goto_4

    .line 210
    .line 211
    :cond_3
    instance-of v0, v2, Landroid/webkit/WebResourceResponse;

    .line 212
    .line 213
    if-eqz v0, :cond_5

    .line 214
    .line 215
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 216
    .line 217
    .line 218
    move-object v0, v2

    .line 219
    check-cast v0, Landroid/webkit/WebResourceResponse;

    .line 220
    .line 221
    new-instance v3, Lm2/h;

    .line 222
    .line 223
    const/16 v6, 0x12

    .line 224
    .line 225
    invoke-direct {v3, v6, v2}, Lm2/h;-><init>(ILjava/lang/Object;)V

    .line 226
    .line 227
    .line 228
    iget-object v6, v5, LI1/E;->h:Ljava/lang/Object;

    .line 229
    .line 230
    check-cast v6, Lm2/d;

    .line 231
    .line 232
    invoke-virtual {v6, v0}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    move-result v7

    .line 236
    if-eqz v7, :cond_4

    .line 237
    .line 238
    goto/16 :goto_4

    .line 239
    .line 240
    :cond_4
    invoke-virtual {v6, v0}, Lm2/d;->b(Ljava/lang/Object;)J

    .line 241
    .line 242
    .line 243
    move-result-wide v6

    .line 244
    invoke-virtual {v0}, Landroid/webkit/WebResourceResponse;->getStatusCode()I

    .line 245
    .line 246
    .line 247
    move-result v0

    .line 248
    int-to-long v8, v0

    .line 249
    invoke-virtual {v5}, LI1/E;->d()Lb2/l;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    new-instance v10, LI1/C;

    .line 254
    .line 255
    iget-object v11, v5, LI1/E;->g:Ljava/lang/Object;

    .line 256
    .line 257
    check-cast v11, Lb2/g;

    .line 258
    .line 259
    const-string v12, "dev.flutter.pigeon.webview_flutter_android.WebResourceResponse.pigeon_newInstance"

    .line 260
    .line 261
    invoke-direct {v10, v11, v12, v0, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 262
    .line 263
    .line 264
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 269
    .line 270
    .line 271
    move-result-object v4

    .line 272
    filled-new-array {v0, v4}, [Ljava/lang/Long;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    invoke-static {v0}, Lq2/e;->N([Ljava/lang/Object;)Ljava/util/List;

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    new-instance v4, Lm2/F;

    .line 281
    .line 282
    const/16 v6, 0xb

    .line 283
    .line 284
    invoke-direct {v4, v6, v3}, Lm2/F;-><init>(ILjava/lang/Object;)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v10, v0, v4}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 288
    .line 289
    .line 290
    goto/16 :goto_4

    .line 291
    .line 292
    :cond_5
    instance-of v0, v2, Landroid/webkit/WebResourceError;

    .line 293
    .line 294
    if-eqz v0, :cond_7

    .line 295
    .line 296
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 297
    .line 298
    .line 299
    move-object v0, v2

    .line 300
    check-cast v0, Landroid/webkit/WebResourceError;

    .line 301
    .line 302
    new-instance v3, Lm2/h;

    .line 303
    .line 304
    const/16 v6, 0x14

    .line 305
    .line 306
    invoke-direct {v3, v6, v2}, Lm2/h;-><init>(ILjava/lang/Object;)V

    .line 307
    .line 308
    .line 309
    iget-object v6, v5, LI1/E;->h:Ljava/lang/Object;

    .line 310
    .line 311
    check-cast v6, Lm2/d;

    .line 312
    .line 313
    invoke-virtual {v6, v0}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    move-result v7

    .line 317
    if-eqz v7, :cond_6

    .line 318
    .line 319
    goto/16 :goto_4

    .line 320
    .line 321
    :cond_6
    invoke-virtual {v6, v0}, Lm2/d;->b(Ljava/lang/Object;)J

    .line 322
    .line 323
    .line 324
    move-result-wide v6

    .line 325
    invoke-virtual {v0}, Landroid/webkit/WebResourceError;->getErrorCode()I

    .line 326
    .line 327
    .line 328
    move-result v8

    .line 329
    int-to-long v8, v8

    .line 330
    invoke-virtual {v0}, Landroid/webkit/WebResourceError;->getDescription()Ljava/lang/CharSequence;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v0

    .line 338
    invoke-virtual {v5}, LI1/E;->d()Lb2/l;

    .line 339
    .line 340
    .line 341
    move-result-object v10

    .line 342
    new-instance v11, LI1/C;

    .line 343
    .line 344
    iget-object v12, v5, LI1/E;->g:Ljava/lang/Object;

    .line 345
    .line 346
    check-cast v12, Lb2/g;

    .line 347
    .line 348
    const-string v13, "dev.flutter.pigeon.webview_flutter_android.WebResourceError.pigeon_newInstance"

    .line 349
    .line 350
    invoke-direct {v11, v12, v13, v10, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 351
    .line 352
    .line 353
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 354
    .line 355
    .line 356
    move-result-object v4

    .line 357
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 358
    .line 359
    .line 360
    move-result-object v6

    .line 361
    filled-new-array {v4, v6, v0}, [Ljava/lang/Object;

    .line 362
    .line 363
    .line 364
    move-result-object v0

    .line 365
    invoke-static {v0}, Lq2/e;->N([Ljava/lang/Object;)Ljava/util/List;

    .line 366
    .line 367
    .line 368
    move-result-object v0

    .line 369
    new-instance v4, Lm2/F;

    .line 370
    .line 371
    const/16 v6, 0x9

    .line 372
    .line 373
    invoke-direct {v4, v6, v3}, Lm2/F;-><init>(ILjava/lang/Object;)V

    .line 374
    .line 375
    .line 376
    invoke-virtual {v11, v0, v4}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 377
    .line 378
    .line 379
    goto/16 :goto_4

    .line 380
    .line 381
    :cond_7
    instance-of v0, v2, Lm2/c0;

    .line 382
    .line 383
    if-eqz v0, :cond_9

    .line 384
    .line 385
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 386
    .line 387
    .line 388
    move-object v0, v2

    .line 389
    check-cast v0, Lm2/c0;

    .line 390
    .line 391
    new-instance v3, Lm2/h;

    .line 392
    .line 393
    const/16 v6, 0x15

    .line 394
    .line 395
    invoke-direct {v3, v6, v2}, Lm2/h;-><init>(ILjava/lang/Object;)V

    .line 396
    .line 397
    .line 398
    iget-object v6, v5, LI1/E;->h:Ljava/lang/Object;

    .line 399
    .line 400
    check-cast v6, Lm2/d;

    .line 401
    .line 402
    invoke-virtual {v6, v0}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 403
    .line 404
    .line 405
    move-result v7

    .line 406
    if-eqz v7, :cond_8

    .line 407
    .line 408
    goto/16 :goto_4

    .line 409
    .line 410
    :cond_8
    invoke-virtual {v6, v0}, Lm2/d;->b(Ljava/lang/Object;)J

    .line 411
    .line 412
    .line 413
    move-result-wide v6

    .line 414
    invoke-virtual {v5}, LI1/E;->d()Lb2/l;

    .line 415
    .line 416
    .line 417
    move-result-object v8

    .line 418
    new-instance v9, LI1/C;

    .line 419
    .line 420
    iget-object v10, v5, LI1/E;->g:Ljava/lang/Object;

    .line 421
    .line 422
    check-cast v10, Lb2/g;

    .line 423
    .line 424
    const-string v11, "dev.flutter.pigeon.webview_flutter_android.WebViewPoint.pigeon_newInstance"

    .line 425
    .line 426
    invoke-direct {v9, v10, v11, v8, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 427
    .line 428
    .line 429
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 430
    .line 431
    .line 432
    move-result-object v4

    .line 433
    iget-wide v6, v0, Lm2/c0;->a:J

    .line 434
    .line 435
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 436
    .line 437
    .line 438
    move-result-object v6

    .line 439
    iget-wide v7, v0, Lm2/c0;->b:J

    .line 440
    .line 441
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 442
    .line 443
    .line 444
    move-result-object v0

    .line 445
    filled-new-array {v4, v6, v0}, [Ljava/lang/Long;

    .line 446
    .line 447
    .line 448
    move-result-object v0

    .line 449
    invoke-static {v0}, Lq2/e;->N([Ljava/lang/Object;)Ljava/util/List;

    .line 450
    .line 451
    .line 452
    move-result-object v0

    .line 453
    new-instance v4, Lm2/F;

    .line 454
    .line 455
    const/16 v6, 0x12

    .line 456
    .line 457
    invoke-direct {v4, v6, v3}, Lm2/F;-><init>(ILjava/lang/Object;)V

    .line 458
    .line 459
    .line 460
    invoke-virtual {v9, v0, v4}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 461
    .line 462
    .line 463
    goto/16 :goto_4

    .line 464
    .line 465
    :cond_9
    instance-of v0, v2, Landroid/webkit/ConsoleMessage;

    .line 466
    .line 467
    const/4 v3, 0x3

    .line 468
    const/4 v6, 0x1

    .line 469
    if-eqz v0, :cond_10

    .line 470
    .line 471
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 472
    .line 473
    .line 474
    move-object v0, v2

    .line 475
    check-cast v0, Landroid/webkit/ConsoleMessage;

    .line 476
    .line 477
    new-instance v7, Lm2/h;

    .line 478
    .line 479
    const/16 v8, 0x16

    .line 480
    .line 481
    invoke-direct {v7, v8, v2}, Lm2/h;-><init>(ILjava/lang/Object;)V

    .line 482
    .line 483
    .line 484
    iget-object v8, v5, LI1/E;->h:Ljava/lang/Object;

    .line 485
    .line 486
    check-cast v8, Lm2/d;

    .line 487
    .line 488
    invoke-virtual {v8, v0}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 489
    .line 490
    .line 491
    move-result v9

    .line 492
    if-eqz v9, :cond_a

    .line 493
    .line 494
    goto/16 :goto_4

    .line 495
    .line 496
    :cond_a
    invoke-virtual {v8, v0}, Lm2/d;->b(Ljava/lang/Object;)J

    .line 497
    .line 498
    .line 499
    move-result-wide v8

    .line 500
    invoke-virtual {v0}, Landroid/webkit/ConsoleMessage;->lineNumber()I

    .line 501
    .line 502
    .line 503
    move-result v10

    .line 504
    int-to-long v10, v10

    .line 505
    invoke-virtual {v0}, Landroid/webkit/ConsoleMessage;->message()Ljava/lang/String;

    .line 506
    .line 507
    .line 508
    move-result-object v12

    .line 509
    sget-object v13, Lm2/m;->a:[I

    .line 510
    .line 511
    invoke-virtual {v0}, Landroid/webkit/ConsoleMessage;->messageLevel()Landroid/webkit/ConsoleMessage$MessageLevel;

    .line 512
    .line 513
    .line 514
    move-result-object v14

    .line 515
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 516
    .line 517
    .line 518
    move-result v14

    .line 519
    aget v13, v13, v14

    .line 520
    .line 521
    if-eq v13, v6, :cond_f

    .line 522
    .line 523
    const/4 v6, 0x2

    .line 524
    if-eq v13, v6, :cond_e

    .line 525
    .line 526
    if-eq v13, v3, :cond_d

    .line 527
    .line 528
    const/4 v3, 0x4

    .line 529
    if-eq v13, v3, :cond_c

    .line 530
    .line 531
    const/4 v3, 0x5

    .line 532
    if-eq v13, v3, :cond_b

    .line 533
    .line 534
    sget-object v3, Lm2/l;->l:Lm2/l;

    .line 535
    .line 536
    goto :goto_2

    .line 537
    :cond_b
    sget-object v3, Lm2/l;->g:Lm2/l;

    .line 538
    .line 539
    goto :goto_2

    .line 540
    :cond_c
    sget-object v3, Lm2/l;->h:Lm2/l;

    .line 541
    .line 542
    goto :goto_2

    .line 543
    :cond_d
    sget-object v3, Lm2/l;->k:Lm2/l;

    .line 544
    .line 545
    goto :goto_2

    .line 546
    :cond_e
    sget-object v3, Lm2/l;->i:Lm2/l;

    .line 547
    .line 548
    goto :goto_2

    .line 549
    :cond_f
    sget-object v3, Lm2/l;->j:Lm2/l;

    .line 550
    .line 551
    :goto_2
    invoke-virtual {v0}, Landroid/webkit/ConsoleMessage;->sourceId()Ljava/lang/String;

    .line 552
    .line 553
    .line 554
    move-result-object v0

    .line 555
    invoke-virtual {v5}, LI1/E;->d()Lb2/l;

    .line 556
    .line 557
    .line 558
    move-result-object v6

    .line 559
    new-instance v13, LI1/C;

    .line 560
    .line 561
    iget-object v14, v5, LI1/E;->g:Ljava/lang/Object;

    .line 562
    .line 563
    check-cast v14, Lb2/g;

    .line 564
    .line 565
    const-string v15, "dev.flutter.pigeon.webview_flutter_android.ConsoleMessage.pigeon_newInstance"

    .line 566
    .line 567
    invoke-direct {v13, v14, v15, v6, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 568
    .line 569
    .line 570
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 571
    .line 572
    .line 573
    move-result-object v4

    .line 574
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 575
    .line 576
    .line 577
    move-result-object v6

    .line 578
    filled-new-array {v4, v6, v12, v3, v0}, [Ljava/lang/Object;

    .line 579
    .line 580
    .line 581
    move-result-object v0

    .line 582
    invoke-static {v0}, Lq2/e;->N([Ljava/lang/Object;)Ljava/util/List;

    .line 583
    .line 584
    .line 585
    move-result-object v0

    .line 586
    new-instance v3, LI1/q;

    .line 587
    .line 588
    const/16 v4, 0x16

    .line 589
    .line 590
    invoke-direct {v3, v4, v7}, LI1/q;-><init>(ILjava/lang/Object;)V

    .line 591
    .line 592
    .line 593
    invoke-virtual {v13, v0, v3}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 594
    .line 595
    .line 596
    goto/16 :goto_4

    .line 597
    .line 598
    :cond_10
    instance-of v0, v2, Landroid/webkit/CookieManager;

    .line 599
    .line 600
    if-eqz v0, :cond_12

    .line 601
    .line 602
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 603
    .line 604
    .line 605
    move-object v0, v2

    .line 606
    check-cast v0, Landroid/webkit/CookieManager;

    .line 607
    .line 608
    new-instance v3, Lm2/h;

    .line 609
    .line 610
    const/16 v6, 0x17

    .line 611
    .line 612
    invoke-direct {v3, v6, v2}, Lm2/h;-><init>(ILjava/lang/Object;)V

    .line 613
    .line 614
    .line 615
    iget-object v6, v5, LI1/E;->h:Ljava/lang/Object;

    .line 616
    .line 617
    check-cast v6, Lm2/d;

    .line 618
    .line 619
    invoke-virtual {v6, v0}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 620
    .line 621
    .line 622
    move-result v7

    .line 623
    if-eqz v7, :cond_11

    .line 624
    .line 625
    goto/16 :goto_4

    .line 626
    .line 627
    :cond_11
    invoke-virtual {v6, v0}, Lm2/d;->b(Ljava/lang/Object;)J

    .line 628
    .line 629
    .line 630
    move-result-wide v6

    .line 631
    invoke-virtual {v5}, LI1/E;->d()Lb2/l;

    .line 632
    .line 633
    .line 634
    move-result-object v0

    .line 635
    new-instance v8, LI1/C;

    .line 636
    .line 637
    iget-object v9, v5, LI1/E;->g:Ljava/lang/Object;

    .line 638
    .line 639
    check-cast v9, Lb2/g;

    .line 640
    .line 641
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.CookieManager.pigeon_newInstance"

    .line 642
    .line 643
    invoke-direct {v8, v9, v10, v0, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 644
    .line 645
    .line 646
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 647
    .line 648
    .line 649
    move-result-object v0

    .line 650
    invoke-static {v0}, LM0/a;->v(Ljava/lang/Object;)Ljava/util/List;

    .line 651
    .line 652
    .line 653
    move-result-object v0

    .line 654
    new-instance v4, LI1/q;

    .line 655
    .line 656
    const/16 v6, 0x17

    .line 657
    .line 658
    invoke-direct {v4, v6, v3}, LI1/q;-><init>(ILjava/lang/Object;)V

    .line 659
    .line 660
    .line 661
    invoke-virtual {v8, v0, v4}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 662
    .line 663
    .line 664
    goto/16 :goto_4

    .line 665
    .line 666
    :cond_12
    instance-of v0, v2, Landroid/webkit/WebView;

    .line 667
    .line 668
    if-eqz v0, :cond_14

    .line 669
    .line 670
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 671
    .line 672
    .line 673
    move-object v0, v2

    .line 674
    check-cast v0, Landroid/webkit/WebView;

    .line 675
    .line 676
    new-instance v3, Lm2/h;

    .line 677
    .line 678
    const/16 v6, 0x18

    .line 679
    .line 680
    invoke-direct {v3, v6, v2}, Lm2/h;-><init>(ILjava/lang/Object;)V

    .line 681
    .line 682
    .line 683
    iget-object v6, v5, LI1/E;->h:Ljava/lang/Object;

    .line 684
    .line 685
    check-cast v6, Lm2/d;

    .line 686
    .line 687
    invoke-virtual {v6, v0}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 688
    .line 689
    .line 690
    move-result v7

    .line 691
    if-eqz v7, :cond_13

    .line 692
    .line 693
    goto/16 :goto_4

    .line 694
    .line 695
    :cond_13
    invoke-virtual {v6, v0}, Lm2/d;->b(Ljava/lang/Object;)J

    .line 696
    .line 697
    .line 698
    move-result-wide v6

    .line 699
    invoke-virtual {v5}, LI1/E;->d()Lb2/l;

    .line 700
    .line 701
    .line 702
    move-result-object v0

    .line 703
    new-instance v8, LI1/C;

    .line 704
    .line 705
    iget-object v9, v5, LI1/E;->g:Ljava/lang/Object;

    .line 706
    .line 707
    check-cast v9, Lb2/g;

    .line 708
    .line 709
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.WebView.pigeon_newInstance"

    .line 710
    .line 711
    invoke-direct {v8, v9, v10, v0, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 712
    .line 713
    .line 714
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 715
    .line 716
    .line 717
    move-result-object v0

    .line 718
    invoke-static {v0}, LM0/a;->v(Ljava/lang/Object;)Ljava/util/List;

    .line 719
    .line 720
    .line 721
    move-result-object v0

    .line 722
    new-instance v4, Lm2/F;

    .line 723
    .line 724
    const/16 v6, 0xf

    .line 725
    .line 726
    invoke-direct {v4, v6, v3}, Lm2/F;-><init>(ILjava/lang/Object;)V

    .line 727
    .line 728
    .line 729
    invoke-virtual {v8, v0, v4}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 730
    .line 731
    .line 732
    goto/16 :goto_4

    .line 733
    .line 734
    :cond_14
    instance-of v0, v2, Landroid/webkit/WebSettings;

    .line 735
    .line 736
    if-eqz v0, :cond_16

    .line 737
    .line 738
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 739
    .line 740
    .line 741
    move-object v0, v2

    .line 742
    check-cast v0, Landroid/webkit/WebSettings;

    .line 743
    .line 744
    new-instance v3, Lm2/h;

    .line 745
    .line 746
    const/16 v6, 0x19

    .line 747
    .line 748
    invoke-direct {v3, v6, v2}, Lm2/h;-><init>(ILjava/lang/Object;)V

    .line 749
    .line 750
    .line 751
    iget-object v6, v5, LI1/E;->h:Ljava/lang/Object;

    .line 752
    .line 753
    check-cast v6, Lm2/d;

    .line 754
    .line 755
    invoke-virtual {v6, v0}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 756
    .line 757
    .line 758
    move-result v7

    .line 759
    if-eqz v7, :cond_15

    .line 760
    .line 761
    goto/16 :goto_4

    .line 762
    .line 763
    :cond_15
    invoke-virtual {v6, v0}, Lm2/d;->b(Ljava/lang/Object;)J

    .line 764
    .line 765
    .line 766
    move-result-wide v6

    .line 767
    invoke-virtual {v5}, LI1/E;->d()Lb2/l;

    .line 768
    .line 769
    .line 770
    move-result-object v0

    .line 771
    new-instance v8, LI1/C;

    .line 772
    .line 773
    iget-object v9, v5, LI1/E;->g:Ljava/lang/Object;

    .line 774
    .line 775
    check-cast v9, Lb2/g;

    .line 776
    .line 777
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.WebSettings.pigeon_newInstance"

    .line 778
    .line 779
    invoke-direct {v8, v9, v10, v0, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 780
    .line 781
    .line 782
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 783
    .line 784
    .line 785
    move-result-object v0

    .line 786
    invoke-static {v0}, LM0/a;->v(Ljava/lang/Object;)Ljava/util/List;

    .line 787
    .line 788
    .line 789
    move-result-object v0

    .line 790
    new-instance v4, Lm2/F;

    .line 791
    .line 792
    const/16 v6, 0xc

    .line 793
    .line 794
    invoke-direct {v4, v6, v3}, Lm2/F;-><init>(ILjava/lang/Object;)V

    .line 795
    .line 796
    .line 797
    invoke-virtual {v8, v0, v4}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 798
    .line 799
    .line 800
    goto/16 :goto_4

    .line 801
    .line 802
    :cond_16
    instance-of v0, v2, Lm2/w;

    .line 803
    .line 804
    const-string v7, "new-instance-error"

    .line 805
    .line 806
    const-string v8, ""

    .line 807
    .line 808
    if-eqz v0, :cond_18

    .line 809
    .line 810
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 811
    .line 812
    .line 813
    move-object v0, v2

    .line 814
    check-cast v0, Lm2/w;

    .line 815
    .line 816
    iget-object v3, v5, LI1/E;->h:Ljava/lang/Object;

    .line 817
    .line 818
    check-cast v3, Lm2/d;

    .line 819
    .line 820
    invoke-virtual {v3, v0}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 821
    .line 822
    .line 823
    move-result v0

    .line 824
    const-string v3, "JavaScriptChannel"

    .line 825
    .line 826
    if-eqz v0, :cond_17

    .line 827
    .line 828
    goto/16 :goto_4

    .line 829
    .line 830
    :cond_17
    new-instance v0, Lm2/a;

    .line 831
    .line 832
    const-string v4, "Attempting to create a new Dart instance of JavaScriptChannel, but the class has a nonnull callback method."

    .line 833
    .line 834
    invoke-direct {v0, v7, v4, v8}, Lm2/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 835
    .line 836
    .line 837
    invoke-static {v0}, LT2/a;->l(Ljava/lang/Throwable;)Lp2/d;

    .line 838
    .line 839
    .line 840
    move-result-object v0

    .line 841
    invoke-static {v0}, Lp2/e;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 842
    .line 843
    .line 844
    move-result-object v0

    .line 845
    invoke-static {v3, v2, v0}, Lm2/i;->l(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 846
    .line 847
    .line 848
    goto/16 :goto_4

    .line 849
    .line 850
    :cond_18
    instance-of v0, v2, Landroid/webkit/WebViewClient;

    .line 851
    .line 852
    if-eqz v0, :cond_1a

    .line 853
    .line 854
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 855
    .line 856
    .line 857
    move-object v0, v2

    .line 858
    check-cast v0, Landroid/webkit/WebViewClient;

    .line 859
    .line 860
    new-instance v3, Lm2/h;

    .line 861
    .line 862
    const/4 v6, 0x0

    .line 863
    invoke-direct {v3, v6, v2}, Lm2/h;-><init>(ILjava/lang/Object;)V

    .line 864
    .line 865
    .line 866
    iget-object v6, v5, LI1/E;->h:Ljava/lang/Object;

    .line 867
    .line 868
    check-cast v6, Lm2/d;

    .line 869
    .line 870
    invoke-virtual {v6, v0}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 871
    .line 872
    .line 873
    move-result v7

    .line 874
    if-eqz v7, :cond_19

    .line 875
    .line 876
    goto/16 :goto_4

    .line 877
    .line 878
    :cond_19
    invoke-virtual {v6, v0}, Lm2/d;->b(Ljava/lang/Object;)J

    .line 879
    .line 880
    .line 881
    move-result-wide v6

    .line 882
    invoke-virtual {v5}, LI1/E;->d()Lb2/l;

    .line 883
    .line 884
    .line 885
    move-result-object v0

    .line 886
    new-instance v8, LI1/C;

    .line 887
    .line 888
    iget-object v9, v5, LI1/E;->g:Ljava/lang/Object;

    .line 889
    .line 890
    check-cast v9, Lb2/g;

    .line 891
    .line 892
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_newInstance"

    .line 893
    .line 894
    invoke-direct {v8, v9, v10, v0, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 895
    .line 896
    .line 897
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 898
    .line 899
    .line 900
    move-result-object v0

    .line 901
    invoke-static {v0}, LM0/a;->v(Ljava/lang/Object;)Ljava/util/List;

    .line 902
    .line 903
    .line 904
    move-result-object v0

    .line 905
    new-instance v4, Lm2/F;

    .line 906
    .line 907
    const/16 v6, 0x10

    .line 908
    .line 909
    invoke-direct {v4, v6, v3}, Lm2/F;-><init>(ILjava/lang/Object;)V

    .line 910
    .line 911
    .line 912
    invoke-virtual {v8, v0, v4}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 913
    .line 914
    .line 915
    goto/16 :goto_4

    .line 916
    .line 917
    :cond_1a
    instance-of v0, v2, Landroid/webkit/DownloadListener;

    .line 918
    .line 919
    if-eqz v0, :cond_1c

    .line 920
    .line 921
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 922
    .line 923
    .line 924
    move-object v0, v2

    .line 925
    check-cast v0, Landroid/webkit/DownloadListener;

    .line 926
    .line 927
    iget-object v3, v5, LI1/E;->h:Ljava/lang/Object;

    .line 928
    .line 929
    check-cast v3, Lm2/d;

    .line 930
    .line 931
    invoke-virtual {v3, v0}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 932
    .line 933
    .line 934
    move-result v0

    .line 935
    const-string v3, "DownloadListener"

    .line 936
    .line 937
    if-eqz v0, :cond_1b

    .line 938
    .line 939
    goto/16 :goto_4

    .line 940
    .line 941
    :cond_1b
    new-instance v0, Lm2/a;

    .line 942
    .line 943
    const-string v4, "Attempting to create a new Dart instance of DownloadListener, but the class has a nonnull callback method."

    .line 944
    .line 945
    invoke-direct {v0, v7, v4, v8}, Lm2/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 946
    .line 947
    .line 948
    invoke-static {v0}, LT2/a;->l(Ljava/lang/Throwable;)Lp2/d;

    .line 949
    .line 950
    .line 951
    move-result-object v0

    .line 952
    invoke-static {v0}, Lp2/e;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 953
    .line 954
    .line 955
    move-result-object v0

    .line 956
    invoke-static {v3, v2, v0}, Lm2/i;->l(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 957
    .line 958
    .line 959
    goto/16 :goto_4

    .line 960
    .line 961
    :cond_1c
    instance-of v0, v2, Lm2/V;

    .line 962
    .line 963
    if-eqz v0, :cond_1e

    .line 964
    .line 965
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 966
    .line 967
    .line 968
    move-object v0, v2

    .line 969
    check-cast v0, Lm2/V;

    .line 970
    .line 971
    iget-object v3, v5, LI1/E;->h:Ljava/lang/Object;

    .line 972
    .line 973
    check-cast v3, Lm2/d;

    .line 974
    .line 975
    invoke-virtual {v3, v0}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 976
    .line 977
    .line 978
    move-result v0

    .line 979
    const-string v3, "WebChromeClient"

    .line 980
    .line 981
    if-eqz v0, :cond_1d

    .line 982
    .line 983
    goto/16 :goto_4

    .line 984
    .line 985
    :cond_1d
    new-instance v0, Lm2/a;

    .line 986
    .line 987
    const-string v4, "Attempting to create a new Dart instance of WebChromeClient, but the class has a nonnull callback method."

    .line 988
    .line 989
    invoke-direct {v0, v7, v4, v8}, Lm2/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 990
    .line 991
    .line 992
    invoke-static {v0}, LT2/a;->l(Ljava/lang/Throwable;)Lp2/d;

    .line 993
    .line 994
    .line 995
    move-result-object v0

    .line 996
    invoke-static {v0}, Lp2/e;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 997
    .line 998
    .line 999
    move-result-object v0

    .line 1000
    invoke-static {v3, v2, v0}, Lm2/i;->l(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 1001
    .line 1002
    .line 1003
    goto/16 :goto_4

    .line 1004
    .line 1005
    :cond_1e
    instance-of v0, v2, Lm2/t;

    .line 1006
    .line 1007
    if-eqz v0, :cond_20

    .line 1008
    .line 1009
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1010
    .line 1011
    .line 1012
    move-object v0, v2

    .line 1013
    check-cast v0, Lm2/t;

    .line 1014
    .line 1015
    new-instance v3, Lm2/h;

    .line 1016
    .line 1017
    const/4 v6, 0x1

    .line 1018
    invoke-direct {v3, v6, v2}, Lm2/h;-><init>(ILjava/lang/Object;)V

    .line 1019
    .line 1020
    .line 1021
    iget-object v6, v5, LI1/E;->h:Ljava/lang/Object;

    .line 1022
    .line 1023
    check-cast v6, Lm2/d;

    .line 1024
    .line 1025
    invoke-virtual {v6, v0}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 1026
    .line 1027
    .line 1028
    move-result v7

    .line 1029
    if-eqz v7, :cond_1f

    .line 1030
    .line 1031
    goto/16 :goto_4

    .line 1032
    .line 1033
    :cond_1f
    invoke-virtual {v6, v0}, Lm2/d;->b(Ljava/lang/Object;)J

    .line 1034
    .line 1035
    .line 1036
    move-result-wide v6

    .line 1037
    invoke-virtual {v5}, LI1/E;->d()Lb2/l;

    .line 1038
    .line 1039
    .line 1040
    move-result-object v0

    .line 1041
    new-instance v8, LI1/C;

    .line 1042
    .line 1043
    iget-object v9, v5, LI1/E;->g:Ljava/lang/Object;

    .line 1044
    .line 1045
    check-cast v9, Lb2/g;

    .line 1046
    .line 1047
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.pigeon_newInstance"

    .line 1048
    .line 1049
    invoke-direct {v8, v9, v10, v0, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 1050
    .line 1051
    .line 1052
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1053
    .line 1054
    .line 1055
    move-result-object v0

    .line 1056
    invoke-static {v0}, LM0/a;->v(Ljava/lang/Object;)Ljava/util/List;

    .line 1057
    .line 1058
    .line 1059
    move-result-object v0

    .line 1060
    new-instance v4, LI1/q;

    .line 1061
    .line 1062
    const/16 v6, 0x1b

    .line 1063
    .line 1064
    invoke-direct {v4, v6, v3}, LI1/q;-><init>(ILjava/lang/Object;)V

    .line 1065
    .line 1066
    .line 1067
    invoke-virtual {v8, v0, v4}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 1068
    .line 1069
    .line 1070
    goto/16 :goto_4

    .line 1071
    .line 1072
    :cond_20
    instance-of v0, v2, Landroid/webkit/WebStorage;

    .line 1073
    .line 1074
    if-eqz v0, :cond_22

    .line 1075
    .line 1076
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1077
    .line 1078
    .line 1079
    move-object v0, v2

    .line 1080
    check-cast v0, Landroid/webkit/WebStorage;

    .line 1081
    .line 1082
    new-instance v3, Lm2/h;

    .line 1083
    .line 1084
    const/4 v6, 0x2

    .line 1085
    invoke-direct {v3, v6, v2}, Lm2/h;-><init>(ILjava/lang/Object;)V

    .line 1086
    .line 1087
    .line 1088
    iget-object v6, v5, LI1/E;->h:Ljava/lang/Object;

    .line 1089
    .line 1090
    check-cast v6, Lm2/d;

    .line 1091
    .line 1092
    invoke-virtual {v6, v0}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 1093
    .line 1094
    .line 1095
    move-result v7

    .line 1096
    if-eqz v7, :cond_21

    .line 1097
    .line 1098
    goto/16 :goto_4

    .line 1099
    .line 1100
    :cond_21
    invoke-virtual {v6, v0}, Lm2/d;->b(Ljava/lang/Object;)J

    .line 1101
    .line 1102
    .line 1103
    move-result-wide v6

    .line 1104
    invoke-virtual {v5}, LI1/E;->d()Lb2/l;

    .line 1105
    .line 1106
    .line 1107
    move-result-object v0

    .line 1108
    new-instance v8, LI1/C;

    .line 1109
    .line 1110
    iget-object v9, v5, LI1/E;->g:Ljava/lang/Object;

    .line 1111
    .line 1112
    check-cast v9, Lb2/g;

    .line 1113
    .line 1114
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.WebStorage.pigeon_newInstance"

    .line 1115
    .line 1116
    invoke-direct {v8, v9, v10, v0, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 1117
    .line 1118
    .line 1119
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1120
    .line 1121
    .line 1122
    move-result-object v0

    .line 1123
    invoke-static {v0}, LM0/a;->v(Ljava/lang/Object;)Ljava/util/List;

    .line 1124
    .line 1125
    .line 1126
    move-result-object v0

    .line 1127
    new-instance v4, Lm2/F;

    .line 1128
    .line 1129
    const/16 v6, 0xd

    .line 1130
    .line 1131
    invoke-direct {v4, v6, v3}, Lm2/F;-><init>(ILjava/lang/Object;)V

    .line 1132
    .line 1133
    .line 1134
    invoke-virtual {v8, v0, v4}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 1135
    .line 1136
    .line 1137
    goto/16 :goto_4

    .line 1138
    .line 1139
    :cond_22
    instance-of v0, v2, Landroid/webkit/WebChromeClient$FileChooserParams;

    .line 1140
    .line 1141
    if-eqz v0, :cond_27

    .line 1142
    .line 1143
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1144
    .line 1145
    .line 1146
    move-object v0, v2

    .line 1147
    check-cast v0, Landroid/webkit/WebChromeClient$FileChooserParams;

    .line 1148
    .line 1149
    new-instance v7, Lm2/h;

    .line 1150
    .line 1151
    const/4 v8, 0x3

    .line 1152
    invoke-direct {v7, v8, v2}, Lm2/h;-><init>(ILjava/lang/Object;)V

    .line 1153
    .line 1154
    .line 1155
    iget-object v8, v5, LI1/E;->h:Ljava/lang/Object;

    .line 1156
    .line 1157
    check-cast v8, Lm2/d;

    .line 1158
    .line 1159
    invoke-virtual {v8, v0}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 1160
    .line 1161
    .line 1162
    move-result v9

    .line 1163
    if-eqz v9, :cond_23

    .line 1164
    .line 1165
    goto/16 :goto_4

    .line 1166
    .line 1167
    :cond_23
    invoke-virtual {v8, v0}, Lm2/d;->b(Ljava/lang/Object;)J

    .line 1168
    .line 1169
    .line 1170
    move-result-wide v8

    .line 1171
    invoke-virtual {v0}, Landroid/webkit/WebChromeClient$FileChooserParams;->isCaptureEnabled()Z

    .line 1172
    .line 1173
    .line 1174
    move-result v10

    .line 1175
    invoke-virtual {v0}, Landroid/webkit/WebChromeClient$FileChooserParams;->getAcceptTypes()[Ljava/lang/String;

    .line 1176
    .line 1177
    .line 1178
    move-result-object v11

    .line 1179
    invoke-static {v11}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 1180
    .line 1181
    .line 1182
    move-result-object v11

    .line 1183
    invoke-virtual {v0}, Landroid/webkit/WebChromeClient$FileChooserParams;->getMode()I

    .line 1184
    .line 1185
    .line 1186
    move-result v12

    .line 1187
    if-eqz v12, :cond_26

    .line 1188
    .line 1189
    if-eq v12, v6, :cond_25

    .line 1190
    .line 1191
    if-eq v12, v3, :cond_24

    .line 1192
    .line 1193
    sget-object v3, Lm2/s;->j:Lm2/s;

    .line 1194
    .line 1195
    goto :goto_3

    .line 1196
    :cond_24
    sget-object v3, Lm2/s;->i:Lm2/s;

    .line 1197
    .line 1198
    goto :goto_3

    .line 1199
    :cond_25
    sget-object v3, Lm2/s;->h:Lm2/s;

    .line 1200
    .line 1201
    goto :goto_3

    .line 1202
    :cond_26
    sget-object v3, Lm2/s;->g:Lm2/s;

    .line 1203
    .line 1204
    :goto_3
    invoke-virtual {v0}, Landroid/webkit/WebChromeClient$FileChooserParams;->getFilenameHint()Ljava/lang/String;

    .line 1205
    .line 1206
    .line 1207
    move-result-object v0

    .line 1208
    invoke-virtual {v5}, LI1/E;->d()Lb2/l;

    .line 1209
    .line 1210
    .line 1211
    move-result-object v6

    .line 1212
    new-instance v12, LI1/C;

    .line 1213
    .line 1214
    iget-object v13, v5, LI1/E;->g:Ljava/lang/Object;

    .line 1215
    .line 1216
    check-cast v13, Lb2/g;

    .line 1217
    .line 1218
    const-string v14, "dev.flutter.pigeon.webview_flutter_android.FileChooserParams.pigeon_newInstance"

    .line 1219
    .line 1220
    invoke-direct {v12, v13, v14, v6, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 1221
    .line 1222
    .line 1223
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1224
    .line 1225
    .line 1226
    move-result-object v4

    .line 1227
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1228
    .line 1229
    .line 1230
    move-result-object v6

    .line 1231
    filled-new-array {v4, v6, v11, v3, v0}, [Ljava/lang/Object;

    .line 1232
    .line 1233
    .line 1234
    move-result-object v0

    .line 1235
    invoke-static {v0}, Lq2/e;->N([Ljava/lang/Object;)Ljava/util/List;

    .line 1236
    .line 1237
    .line 1238
    move-result-object v0

    .line 1239
    new-instance v3, LI1/q;

    .line 1240
    .line 1241
    const/16 v4, 0x1a

    .line 1242
    .line 1243
    invoke-direct {v3, v4, v7}, LI1/q;-><init>(ILjava/lang/Object;)V

    .line 1244
    .line 1245
    .line 1246
    invoke-virtual {v12, v0, v3}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 1247
    .line 1248
    .line 1249
    goto/16 :goto_4

    .line 1250
    .line 1251
    :cond_27
    instance-of v0, v2, Landroid/webkit/PermissionRequest;

    .line 1252
    .line 1253
    if-eqz v0, :cond_29

    .line 1254
    .line 1255
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1256
    .line 1257
    .line 1258
    move-object v0, v2

    .line 1259
    check-cast v0, Landroid/webkit/PermissionRequest;

    .line 1260
    .line 1261
    new-instance v3, Lm2/h;

    .line 1262
    .line 1263
    const/4 v6, 0x4

    .line 1264
    invoke-direct {v3, v6, v2}, Lm2/h;-><init>(ILjava/lang/Object;)V

    .line 1265
    .line 1266
    .line 1267
    iget-object v6, v5, LI1/E;->h:Ljava/lang/Object;

    .line 1268
    .line 1269
    check-cast v6, Lm2/d;

    .line 1270
    .line 1271
    invoke-virtual {v6, v0}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 1272
    .line 1273
    .line 1274
    move-result v7

    .line 1275
    if-eqz v7, :cond_28

    .line 1276
    .line 1277
    goto/16 :goto_4

    .line 1278
    .line 1279
    :cond_28
    invoke-virtual {v6, v0}, Lm2/d;->b(Ljava/lang/Object;)J

    .line 1280
    .line 1281
    .line 1282
    move-result-wide v6

    .line 1283
    invoke-virtual {v0}, Landroid/webkit/PermissionRequest;->getResources()[Ljava/lang/String;

    .line 1284
    .line 1285
    .line 1286
    move-result-object v0

    .line 1287
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 1288
    .line 1289
    .line 1290
    move-result-object v0

    .line 1291
    invoke-virtual {v5}, LI1/E;->d()Lb2/l;

    .line 1292
    .line 1293
    .line 1294
    move-result-object v8

    .line 1295
    new-instance v9, LI1/C;

    .line 1296
    .line 1297
    iget-object v10, v5, LI1/E;->g:Ljava/lang/Object;

    .line 1298
    .line 1299
    check-cast v10, Lb2/g;

    .line 1300
    .line 1301
    const-string v11, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.pigeon_newInstance"

    .line 1302
    .line 1303
    invoke-direct {v9, v10, v11, v8, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 1304
    .line 1305
    .line 1306
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1307
    .line 1308
    .line 1309
    move-result-object v4

    .line 1310
    filled-new-array {v4, v0}, [Ljava/lang/Object;

    .line 1311
    .line 1312
    .line 1313
    move-result-object v0

    .line 1314
    invoke-static {v0}, Lq2/e;->N([Ljava/lang/Object;)Ljava/util/List;

    .line 1315
    .line 1316
    .line 1317
    move-result-object v0

    .line 1318
    new-instance v4, Lm2/F;

    .line 1319
    .line 1320
    const/4 v6, 0x1

    .line 1321
    invoke-direct {v4, v6, v3}, Lm2/F;-><init>(ILjava/lang/Object;)V

    .line 1322
    .line 1323
    .line 1324
    invoke-virtual {v9, v0, v4}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 1325
    .line 1326
    .line 1327
    goto/16 :goto_4

    .line 1328
    .line 1329
    :cond_29
    instance-of v0, v2, Landroid/webkit/WebChromeClient$CustomViewCallback;

    .line 1330
    .line 1331
    if-eqz v0, :cond_2b

    .line 1332
    .line 1333
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1334
    .line 1335
    .line 1336
    move-object v0, v2

    .line 1337
    check-cast v0, Landroid/webkit/WebChromeClient$CustomViewCallback;

    .line 1338
    .line 1339
    new-instance v3, Lm2/h;

    .line 1340
    .line 1341
    const/4 v6, 0x5

    .line 1342
    invoke-direct {v3, v6, v2}, Lm2/h;-><init>(ILjava/lang/Object;)V

    .line 1343
    .line 1344
    .line 1345
    iget-object v6, v5, LI1/E;->h:Ljava/lang/Object;

    .line 1346
    .line 1347
    check-cast v6, Lm2/d;

    .line 1348
    .line 1349
    invoke-virtual {v6, v0}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 1350
    .line 1351
    .line 1352
    move-result v7

    .line 1353
    if-eqz v7, :cond_2a

    .line 1354
    .line 1355
    goto/16 :goto_4

    .line 1356
    .line 1357
    :cond_2a
    invoke-virtual {v6, v0}, Lm2/d;->b(Ljava/lang/Object;)J

    .line 1358
    .line 1359
    .line 1360
    move-result-wide v6

    .line 1361
    invoke-virtual {v5}, LI1/E;->d()Lb2/l;

    .line 1362
    .line 1363
    .line 1364
    move-result-object v0

    .line 1365
    new-instance v8, LI1/C;

    .line 1366
    .line 1367
    iget-object v9, v5, LI1/E;->g:Ljava/lang/Object;

    .line 1368
    .line 1369
    check-cast v9, Lb2/g;

    .line 1370
    .line 1371
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.CustomViewCallback.pigeon_newInstance"

    .line 1372
    .line 1373
    invoke-direct {v8, v9, v10, v0, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 1374
    .line 1375
    .line 1376
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1377
    .line 1378
    .line 1379
    move-result-object v0

    .line 1380
    invoke-static {v0}, LM0/a;->v(Ljava/lang/Object;)Ljava/util/List;

    .line 1381
    .line 1382
    .line 1383
    move-result-object v0

    .line 1384
    new-instance v4, LI1/q;

    .line 1385
    .line 1386
    const/16 v6, 0x18

    .line 1387
    .line 1388
    invoke-direct {v4, v6, v3}, LI1/q;-><init>(ILjava/lang/Object;)V

    .line 1389
    .line 1390
    .line 1391
    invoke-virtual {v8, v0, v4}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 1392
    .line 1393
    .line 1394
    goto/16 :goto_4

    .line 1395
    .line 1396
    :cond_2b
    instance-of v0, v2, Landroid/view/View;

    .line 1397
    .line 1398
    if-eqz v0, :cond_2d

    .line 1399
    .line 1400
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1401
    .line 1402
    .line 1403
    move-object v0, v2

    .line 1404
    check-cast v0, Landroid/view/View;

    .line 1405
    .line 1406
    new-instance v3, Lm2/h;

    .line 1407
    .line 1408
    const/4 v6, 0x6

    .line 1409
    invoke-direct {v3, v6, v2}, Lm2/h;-><init>(ILjava/lang/Object;)V

    .line 1410
    .line 1411
    .line 1412
    iget-object v6, v5, LI1/E;->h:Ljava/lang/Object;

    .line 1413
    .line 1414
    check-cast v6, Lm2/d;

    .line 1415
    .line 1416
    invoke-virtual {v6, v0}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 1417
    .line 1418
    .line 1419
    move-result v7

    .line 1420
    if-eqz v7, :cond_2c

    .line 1421
    .line 1422
    goto/16 :goto_4

    .line 1423
    .line 1424
    :cond_2c
    invoke-virtual {v6, v0}, Lm2/d;->b(Ljava/lang/Object;)J

    .line 1425
    .line 1426
    .line 1427
    move-result-wide v6

    .line 1428
    invoke-virtual {v5}, LI1/E;->d()Lb2/l;

    .line 1429
    .line 1430
    .line 1431
    move-result-object v0

    .line 1432
    new-instance v8, LI1/C;

    .line 1433
    .line 1434
    iget-object v9, v5, LI1/E;->g:Ljava/lang/Object;

    .line 1435
    .line 1436
    check-cast v9, Lb2/g;

    .line 1437
    .line 1438
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.View.pigeon_newInstance"

    .line 1439
    .line 1440
    invoke-direct {v8, v9, v10, v0, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 1441
    .line 1442
    .line 1443
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1444
    .line 1445
    .line 1446
    move-result-object v0

    .line 1447
    invoke-static {v0}, LM0/a;->v(Ljava/lang/Object;)Ljava/util/List;

    .line 1448
    .line 1449
    .line 1450
    move-result-object v0

    .line 1451
    new-instance v4, Lm2/F;

    .line 1452
    .line 1453
    const/16 v6, 0x8

    .line 1454
    .line 1455
    invoke-direct {v4, v6, v3}, Lm2/F;-><init>(ILjava/lang/Object;)V

    .line 1456
    .line 1457
    .line 1458
    invoke-virtual {v8, v0, v4}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 1459
    .line 1460
    .line 1461
    goto/16 :goto_4

    .line 1462
    .line 1463
    :cond_2d
    instance-of v0, v2, Landroid/webkit/GeolocationPermissions$Callback;

    .line 1464
    .line 1465
    if-eqz v0, :cond_2f

    .line 1466
    .line 1467
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1468
    .line 1469
    .line 1470
    move-object v0, v2

    .line 1471
    check-cast v0, Landroid/webkit/GeolocationPermissions$Callback;

    .line 1472
    .line 1473
    new-instance v3, Lm2/h;

    .line 1474
    .line 1475
    const/16 v6, 0x8

    .line 1476
    .line 1477
    invoke-direct {v3, v6, v2}, Lm2/h;-><init>(ILjava/lang/Object;)V

    .line 1478
    .line 1479
    .line 1480
    iget-object v6, v5, LI1/E;->h:Ljava/lang/Object;

    .line 1481
    .line 1482
    check-cast v6, Lm2/d;

    .line 1483
    .line 1484
    invoke-virtual {v6, v0}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 1485
    .line 1486
    .line 1487
    move-result v7

    .line 1488
    if-eqz v7, :cond_2e

    .line 1489
    .line 1490
    goto/16 :goto_4

    .line 1491
    .line 1492
    :cond_2e
    invoke-virtual {v6, v0}, Lm2/d;->b(Ljava/lang/Object;)J

    .line 1493
    .line 1494
    .line 1495
    move-result-wide v6

    .line 1496
    invoke-virtual {v5}, LI1/E;->d()Lb2/l;

    .line 1497
    .line 1498
    .line 1499
    move-result-object v0

    .line 1500
    new-instance v8, LI1/C;

    .line 1501
    .line 1502
    iget-object v9, v5, LI1/E;->g:Ljava/lang/Object;

    .line 1503
    .line 1504
    check-cast v9, Lb2/g;

    .line 1505
    .line 1506
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.pigeon_newInstance"

    .line 1507
    .line 1508
    invoke-direct {v8, v9, v10, v0, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 1509
    .line 1510
    .line 1511
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1512
    .line 1513
    .line 1514
    move-result-object v0

    .line 1515
    invoke-static {v0}, LM0/a;->v(Ljava/lang/Object;)Ljava/util/List;

    .line 1516
    .line 1517
    .line 1518
    move-result-object v0

    .line 1519
    new-instance v4, LI1/q;

    .line 1520
    .line 1521
    const/16 v6, 0x1c

    .line 1522
    .line 1523
    invoke-direct {v4, v6, v3}, LI1/q;-><init>(ILjava/lang/Object;)V

    .line 1524
    .line 1525
    .line 1526
    invoke-virtual {v8, v0, v4}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 1527
    .line 1528
    .line 1529
    goto/16 :goto_4

    .line 1530
    .line 1531
    :cond_2f
    instance-of v0, v2, Landroid/webkit/HttpAuthHandler;

    .line 1532
    .line 1533
    if-eqz v0, :cond_31

    .line 1534
    .line 1535
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1536
    .line 1537
    .line 1538
    move-object v0, v2

    .line 1539
    check-cast v0, Landroid/webkit/HttpAuthHandler;

    .line 1540
    .line 1541
    new-instance v3, Lm2/h;

    .line 1542
    .line 1543
    const/16 v6, 0x9

    .line 1544
    .line 1545
    invoke-direct {v3, v6, v2}, Lm2/h;-><init>(ILjava/lang/Object;)V

    .line 1546
    .line 1547
    .line 1548
    iget-object v6, v5, LI1/E;->h:Ljava/lang/Object;

    .line 1549
    .line 1550
    check-cast v6, Lm2/d;

    .line 1551
    .line 1552
    invoke-virtual {v6, v0}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 1553
    .line 1554
    .line 1555
    move-result v7

    .line 1556
    if-eqz v7, :cond_30

    .line 1557
    .line 1558
    goto/16 :goto_4

    .line 1559
    .line 1560
    :cond_30
    invoke-virtual {v6, v0}, Lm2/d;->b(Ljava/lang/Object;)J

    .line 1561
    .line 1562
    .line 1563
    move-result-wide v6

    .line 1564
    invoke-virtual {v5}, LI1/E;->d()Lb2/l;

    .line 1565
    .line 1566
    .line 1567
    move-result-object v0

    .line 1568
    new-instance v8, LI1/C;

    .line 1569
    .line 1570
    iget-object v9, v5, LI1/E;->g:Ljava/lang/Object;

    .line 1571
    .line 1572
    check-cast v9, Lb2/g;

    .line 1573
    .line 1574
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.pigeon_newInstance"

    .line 1575
    .line 1576
    invoke-direct {v8, v9, v10, v0, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 1577
    .line 1578
    .line 1579
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1580
    .line 1581
    .line 1582
    move-result-object v0

    .line 1583
    invoke-static {v0}, LM0/a;->v(Ljava/lang/Object;)Ljava/util/List;

    .line 1584
    .line 1585
    .line 1586
    move-result-object v0

    .line 1587
    new-instance v4, LI1/q;

    .line 1588
    .line 1589
    const/16 v6, 0x1d

    .line 1590
    .line 1591
    invoke-direct {v4, v6, v3}, LI1/q;-><init>(ILjava/lang/Object;)V

    .line 1592
    .line 1593
    .line 1594
    invoke-virtual {v8, v0, v4}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 1595
    .line 1596
    .line 1597
    goto/16 :goto_4

    .line 1598
    .line 1599
    :cond_31
    instance-of v0, v2, Landroid/os/Message;

    .line 1600
    .line 1601
    if-eqz v0, :cond_33

    .line 1602
    .line 1603
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1604
    .line 1605
    .line 1606
    move-object v0, v2

    .line 1607
    check-cast v0, Landroid/os/Message;

    .line 1608
    .line 1609
    new-instance v3, Lm2/h;

    .line 1610
    .line 1611
    const/16 v6, 0xa

    .line 1612
    .line 1613
    invoke-direct {v3, v6, v2}, Lm2/h;-><init>(ILjava/lang/Object;)V

    .line 1614
    .line 1615
    .line 1616
    iget-object v6, v5, LI1/E;->h:Ljava/lang/Object;

    .line 1617
    .line 1618
    check-cast v6, Lm2/d;

    .line 1619
    .line 1620
    invoke-virtual {v6, v0}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 1621
    .line 1622
    .line 1623
    move-result v7

    .line 1624
    if-eqz v7, :cond_32

    .line 1625
    .line 1626
    goto/16 :goto_4

    .line 1627
    .line 1628
    :cond_32
    invoke-virtual {v6, v0}, Lm2/d;->b(Ljava/lang/Object;)J

    .line 1629
    .line 1630
    .line 1631
    move-result-wide v6

    .line 1632
    invoke-virtual {v5}, LI1/E;->d()Lb2/l;

    .line 1633
    .line 1634
    .line 1635
    move-result-object v0

    .line 1636
    new-instance v8, LI1/C;

    .line 1637
    .line 1638
    iget-object v9, v5, LI1/E;->g:Ljava/lang/Object;

    .line 1639
    .line 1640
    check-cast v9, Lb2/g;

    .line 1641
    .line 1642
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.AndroidMessage.pigeon_newInstance"

    .line 1643
    .line 1644
    invoke-direct {v8, v9, v10, v0, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 1645
    .line 1646
    .line 1647
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1648
    .line 1649
    .line 1650
    move-result-object v0

    .line 1651
    invoke-static {v0}, LM0/a;->v(Ljava/lang/Object;)Ljava/util/List;

    .line 1652
    .line 1653
    .line 1654
    move-result-object v0

    .line 1655
    new-instance v4, LI1/q;

    .line 1656
    .line 1657
    const/16 v6, 0x13

    .line 1658
    .line 1659
    invoke-direct {v4, v6, v3}, LI1/q;-><init>(ILjava/lang/Object;)V

    .line 1660
    .line 1661
    .line 1662
    invoke-virtual {v8, v0, v4}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 1663
    .line 1664
    .line 1665
    goto/16 :goto_4

    .line 1666
    .line 1667
    :cond_33
    instance-of v0, v2, Landroid/webkit/ClientCertRequest;

    .line 1668
    .line 1669
    if-eqz v0, :cond_35

    .line 1670
    .line 1671
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1672
    .line 1673
    .line 1674
    move-object v0, v2

    .line 1675
    check-cast v0, Landroid/webkit/ClientCertRequest;

    .line 1676
    .line 1677
    new-instance v3, Lm2/h;

    .line 1678
    .line 1679
    const/16 v6, 0xb

    .line 1680
    .line 1681
    invoke-direct {v3, v6, v2}, Lm2/h;-><init>(ILjava/lang/Object;)V

    .line 1682
    .line 1683
    .line 1684
    iget-object v6, v5, LI1/E;->h:Ljava/lang/Object;

    .line 1685
    .line 1686
    check-cast v6, Lm2/d;

    .line 1687
    .line 1688
    invoke-virtual {v6, v0}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 1689
    .line 1690
    .line 1691
    move-result v7

    .line 1692
    if-eqz v7, :cond_34

    .line 1693
    .line 1694
    goto/16 :goto_4

    .line 1695
    .line 1696
    :cond_34
    invoke-virtual {v6, v0}, Lm2/d;->b(Ljava/lang/Object;)J

    .line 1697
    .line 1698
    .line 1699
    move-result-wide v6

    .line 1700
    invoke-virtual {v5}, LI1/E;->d()Lb2/l;

    .line 1701
    .line 1702
    .line 1703
    move-result-object v0

    .line 1704
    new-instance v8, LI1/C;

    .line 1705
    .line 1706
    iget-object v9, v5, LI1/E;->g:Ljava/lang/Object;

    .line 1707
    .line 1708
    check-cast v9, Lb2/g;

    .line 1709
    .line 1710
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.ClientCertRequest.pigeon_newInstance"

    .line 1711
    .line 1712
    invoke-direct {v8, v9, v10, v0, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 1713
    .line 1714
    .line 1715
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1716
    .line 1717
    .line 1718
    move-result-object v0

    .line 1719
    invoke-static {v0}, LM0/a;->v(Ljava/lang/Object;)Ljava/util/List;

    .line 1720
    .line 1721
    .line 1722
    move-result-object v0

    .line 1723
    new-instance v4, LI1/q;

    .line 1724
    .line 1725
    const/16 v6, 0x15

    .line 1726
    .line 1727
    invoke-direct {v4, v6, v3}, LI1/q;-><init>(ILjava/lang/Object;)V

    .line 1728
    .line 1729
    .line 1730
    invoke-virtual {v8, v0, v4}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 1731
    .line 1732
    .line 1733
    goto/16 :goto_4

    .line 1734
    .line 1735
    :cond_35
    instance-of v0, v2, Ljava/security/PrivateKey;

    .line 1736
    .line 1737
    if-eqz v0, :cond_37

    .line 1738
    .line 1739
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1740
    .line 1741
    .line 1742
    move-object v0, v2

    .line 1743
    check-cast v0, Ljava/security/PrivateKey;

    .line 1744
    .line 1745
    new-instance v3, Lm2/h;

    .line 1746
    .line 1747
    const/16 v6, 0xc

    .line 1748
    .line 1749
    invoke-direct {v3, v6, v2}, Lm2/h;-><init>(ILjava/lang/Object;)V

    .line 1750
    .line 1751
    .line 1752
    iget-object v6, v5, LI1/E;->h:Ljava/lang/Object;

    .line 1753
    .line 1754
    check-cast v6, Lm2/d;

    .line 1755
    .line 1756
    invoke-virtual {v6, v0}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 1757
    .line 1758
    .line 1759
    move-result v7

    .line 1760
    if-eqz v7, :cond_36

    .line 1761
    .line 1762
    goto/16 :goto_4

    .line 1763
    .line 1764
    :cond_36
    invoke-virtual {v6, v0}, Lm2/d;->b(Ljava/lang/Object;)J

    .line 1765
    .line 1766
    .line 1767
    move-result-wide v6

    .line 1768
    invoke-virtual {v5}, LI1/E;->d()Lb2/l;

    .line 1769
    .line 1770
    .line 1771
    move-result-object v0

    .line 1772
    new-instance v8, LI1/C;

    .line 1773
    .line 1774
    iget-object v9, v5, LI1/E;->g:Ljava/lang/Object;

    .line 1775
    .line 1776
    check-cast v9, Lb2/g;

    .line 1777
    .line 1778
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.PrivateKey.pigeon_newInstance"

    .line 1779
    .line 1780
    invoke-direct {v8, v9, v10, v0, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 1781
    .line 1782
    .line 1783
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1784
    .line 1785
    .line 1786
    move-result-object v0

    .line 1787
    invoke-static {v0}, LM0/a;->v(Ljava/lang/Object;)Ljava/util/List;

    .line 1788
    .line 1789
    .line 1790
    move-result-object v0

    .line 1791
    new-instance v4, Lm2/F;

    .line 1792
    .line 1793
    const/4 v6, 0x2

    .line 1794
    invoke-direct {v4, v6, v3}, Lm2/F;-><init>(ILjava/lang/Object;)V

    .line 1795
    .line 1796
    .line 1797
    invoke-virtual {v8, v0, v4}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 1798
    .line 1799
    .line 1800
    goto/16 :goto_4

    .line 1801
    .line 1802
    :cond_37
    instance-of v0, v2, Ljava/security/cert/X509Certificate;

    .line 1803
    .line 1804
    if-eqz v0, :cond_39

    .line 1805
    .line 1806
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1807
    .line 1808
    .line 1809
    move-object v0, v2

    .line 1810
    check-cast v0, Ljava/security/cert/X509Certificate;

    .line 1811
    .line 1812
    new-instance v3, Lm2/h;

    .line 1813
    .line 1814
    const/16 v6, 0xd

    .line 1815
    .line 1816
    invoke-direct {v3, v6, v2}, Lm2/h;-><init>(ILjava/lang/Object;)V

    .line 1817
    .line 1818
    .line 1819
    iget-object v6, v5, LI1/E;->h:Ljava/lang/Object;

    .line 1820
    .line 1821
    check-cast v6, Lm2/d;

    .line 1822
    .line 1823
    invoke-virtual {v6, v0}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 1824
    .line 1825
    .line 1826
    move-result v7

    .line 1827
    if-eqz v7, :cond_38

    .line 1828
    .line 1829
    goto/16 :goto_4

    .line 1830
    .line 1831
    :cond_38
    invoke-virtual {v6, v0}, Lm2/d;->b(Ljava/lang/Object;)J

    .line 1832
    .line 1833
    .line 1834
    move-result-wide v6

    .line 1835
    invoke-virtual {v5}, LI1/E;->d()Lb2/l;

    .line 1836
    .line 1837
    .line 1838
    move-result-object v0

    .line 1839
    new-instance v8, LI1/C;

    .line 1840
    .line 1841
    iget-object v9, v5, LI1/E;->g:Ljava/lang/Object;

    .line 1842
    .line 1843
    check-cast v9, Lb2/g;

    .line 1844
    .line 1845
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.X509Certificate.pigeon_newInstance"

    .line 1846
    .line 1847
    invoke-direct {v8, v9, v10, v0, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 1848
    .line 1849
    .line 1850
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1851
    .line 1852
    .line 1853
    move-result-object v0

    .line 1854
    invoke-static {v0}, LM0/a;->v(Ljava/lang/Object;)Ljava/util/List;

    .line 1855
    .line 1856
    .line 1857
    move-result-object v0

    .line 1858
    new-instance v4, Lm2/F;

    .line 1859
    .line 1860
    const/16 v6, 0x13

    .line 1861
    .line 1862
    invoke-direct {v4, v6, v3}, Lm2/F;-><init>(ILjava/lang/Object;)V

    .line 1863
    .line 1864
    .line 1865
    invoke-virtual {v8, v0, v4}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 1866
    .line 1867
    .line 1868
    goto/16 :goto_4

    .line 1869
    .line 1870
    :cond_39
    instance-of v0, v2, Landroid/webkit/SslErrorHandler;

    .line 1871
    .line 1872
    if-eqz v0, :cond_3b

    .line 1873
    .line 1874
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1875
    .line 1876
    .line 1877
    move-object v0, v2

    .line 1878
    check-cast v0, Landroid/webkit/SslErrorHandler;

    .line 1879
    .line 1880
    new-instance v3, Lm2/h;

    .line 1881
    .line 1882
    const/16 v6, 0xe

    .line 1883
    .line 1884
    invoke-direct {v3, v6, v2}, Lm2/h;-><init>(ILjava/lang/Object;)V

    .line 1885
    .line 1886
    .line 1887
    iget-object v6, v5, LI1/E;->h:Ljava/lang/Object;

    .line 1888
    .line 1889
    check-cast v6, Lm2/d;

    .line 1890
    .line 1891
    invoke-virtual {v6, v0}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 1892
    .line 1893
    .line 1894
    move-result v7

    .line 1895
    if-eqz v7, :cond_3a

    .line 1896
    .line 1897
    goto/16 :goto_4

    .line 1898
    .line 1899
    :cond_3a
    invoke-virtual {v6, v0}, Lm2/d;->b(Ljava/lang/Object;)J

    .line 1900
    .line 1901
    .line 1902
    move-result-wide v6

    .line 1903
    invoke-virtual {v5}, LI1/E;->d()Lb2/l;

    .line 1904
    .line 1905
    .line 1906
    move-result-object v0

    .line 1907
    new-instance v8, LI1/C;

    .line 1908
    .line 1909
    iget-object v9, v5, LI1/E;->g:Ljava/lang/Object;

    .line 1910
    .line 1911
    check-cast v9, Lb2/g;

    .line 1912
    .line 1913
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.pigeon_newInstance"

    .line 1914
    .line 1915
    invoke-direct {v8, v9, v10, v0, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 1916
    .line 1917
    .line 1918
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1919
    .line 1920
    .line 1921
    move-result-object v0

    .line 1922
    invoke-static {v0}, LM0/a;->v(Ljava/lang/Object;)Ljava/util/List;

    .line 1923
    .line 1924
    .line 1925
    move-result-object v0

    .line 1926
    new-instance v4, Lm2/F;

    .line 1927
    .line 1928
    const/4 v6, 0x7

    .line 1929
    invoke-direct {v4, v6, v3}, Lm2/F;-><init>(ILjava/lang/Object;)V

    .line 1930
    .line 1931
    .line 1932
    invoke-virtual {v8, v0, v4}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 1933
    .line 1934
    .line 1935
    goto/16 :goto_4

    .line 1936
    .line 1937
    :cond_3b
    instance-of v0, v2, Landroid/net/http/SslError;

    .line 1938
    .line 1939
    if-eqz v0, :cond_3d

    .line 1940
    .line 1941
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1942
    .line 1943
    .line 1944
    move-object v0, v2

    .line 1945
    check-cast v0, Landroid/net/http/SslError;

    .line 1946
    .line 1947
    new-instance v3, Lm2/h;

    .line 1948
    .line 1949
    const/16 v6, 0xf

    .line 1950
    .line 1951
    invoke-direct {v3, v6, v2}, Lm2/h;-><init>(ILjava/lang/Object;)V

    .line 1952
    .line 1953
    .line 1954
    iget-object v6, v5, LI1/E;->h:Ljava/lang/Object;

    .line 1955
    .line 1956
    check-cast v6, Lm2/d;

    .line 1957
    .line 1958
    invoke-virtual {v6, v0}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 1959
    .line 1960
    .line 1961
    move-result v7

    .line 1962
    if-eqz v7, :cond_3c

    .line 1963
    .line 1964
    goto/16 :goto_4

    .line 1965
    .line 1966
    :cond_3c
    invoke-virtual {v6, v0}, Lm2/d;->b(Ljava/lang/Object;)J

    .line 1967
    .line 1968
    .line 1969
    move-result-wide v6

    .line 1970
    invoke-virtual {v0}, Landroid/net/http/SslError;->getCertificate()Landroid/net/http/SslCertificate;

    .line 1971
    .line 1972
    .line 1973
    move-result-object v8

    .line 1974
    invoke-virtual {v0}, Landroid/net/http/SslError;->getUrl()Ljava/lang/String;

    .line 1975
    .line 1976
    .line 1977
    move-result-object v0

    .line 1978
    invoke-virtual {v5}, LI1/E;->d()Lb2/l;

    .line 1979
    .line 1980
    .line 1981
    move-result-object v9

    .line 1982
    new-instance v10, LI1/C;

    .line 1983
    .line 1984
    iget-object v11, v5, LI1/E;->g:Ljava/lang/Object;

    .line 1985
    .line 1986
    check-cast v11, Lb2/g;

    .line 1987
    .line 1988
    const-string v12, "dev.flutter.pigeon.webview_flutter_android.SslError.pigeon_newInstance"

    .line 1989
    .line 1990
    invoke-direct {v10, v11, v12, v9, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 1991
    .line 1992
    .line 1993
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1994
    .line 1995
    .line 1996
    move-result-object v4

    .line 1997
    filled-new-array {v4, v8, v0}, [Ljava/lang/Object;

    .line 1998
    .line 1999
    .line 2000
    move-result-object v0

    .line 2001
    invoke-static {v0}, Lq2/e;->N([Ljava/lang/Object;)Ljava/util/List;

    .line 2002
    .line 2003
    .line 2004
    move-result-object v0

    .line 2005
    new-instance v4, Lm2/F;

    .line 2006
    .line 2007
    const/4 v6, 0x5

    .line 2008
    invoke-direct {v4, v6, v3}, Lm2/F;-><init>(ILjava/lang/Object;)V

    .line 2009
    .line 2010
    .line 2011
    invoke-virtual {v10, v0, v4}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 2012
    .line 2013
    .line 2014
    goto/16 :goto_4

    .line 2015
    .line 2016
    :cond_3d
    instance-of v0, v2, Landroid/net/http/SslCertificate$DName;

    .line 2017
    .line 2018
    if-eqz v0, :cond_3f

    .line 2019
    .line 2020
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2021
    .line 2022
    .line 2023
    move-object v0, v2

    .line 2024
    check-cast v0, Landroid/net/http/SslCertificate$DName;

    .line 2025
    .line 2026
    new-instance v3, Lm2/h;

    .line 2027
    .line 2028
    const/16 v6, 0x10

    .line 2029
    .line 2030
    invoke-direct {v3, v6, v2}, Lm2/h;-><init>(ILjava/lang/Object;)V

    .line 2031
    .line 2032
    .line 2033
    iget-object v6, v5, LI1/E;->h:Ljava/lang/Object;

    .line 2034
    .line 2035
    check-cast v6, Lm2/d;

    .line 2036
    .line 2037
    invoke-virtual {v6, v0}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 2038
    .line 2039
    .line 2040
    move-result v7

    .line 2041
    if-eqz v7, :cond_3e

    .line 2042
    .line 2043
    goto/16 :goto_4

    .line 2044
    .line 2045
    :cond_3e
    invoke-virtual {v6, v0}, Lm2/d;->b(Ljava/lang/Object;)J

    .line 2046
    .line 2047
    .line 2048
    move-result-wide v6

    .line 2049
    invoke-virtual {v5}, LI1/E;->d()Lb2/l;

    .line 2050
    .line 2051
    .line 2052
    move-result-object v0

    .line 2053
    new-instance v8, LI1/C;

    .line 2054
    .line 2055
    iget-object v9, v5, LI1/E;->g:Ljava/lang/Object;

    .line 2056
    .line 2057
    check-cast v9, Lb2/g;

    .line 2058
    .line 2059
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.pigeon_newInstance"

    .line 2060
    .line 2061
    invoke-direct {v8, v9, v10, v0, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 2062
    .line 2063
    .line 2064
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 2065
    .line 2066
    .line 2067
    move-result-object v0

    .line 2068
    invoke-static {v0}, LM0/a;->v(Ljava/lang/Object;)Ljava/util/List;

    .line 2069
    .line 2070
    .line 2071
    move-result-object v0

    .line 2072
    new-instance v4, Lm2/F;

    .line 2073
    .line 2074
    const/4 v6, 0x4

    .line 2075
    invoke-direct {v4, v6, v3}, Lm2/F;-><init>(ILjava/lang/Object;)V

    .line 2076
    .line 2077
    .line 2078
    invoke-virtual {v8, v0, v4}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 2079
    .line 2080
    .line 2081
    goto/16 :goto_4

    .line 2082
    .line 2083
    :cond_3f
    instance-of v0, v2, Landroid/net/http/SslCertificate;

    .line 2084
    .line 2085
    if-eqz v0, :cond_41

    .line 2086
    .line 2087
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2088
    .line 2089
    .line 2090
    move-object v0, v2

    .line 2091
    check-cast v0, Landroid/net/http/SslCertificate;

    .line 2092
    .line 2093
    new-instance v3, Lm2/h;

    .line 2094
    .line 2095
    const/16 v6, 0x11

    .line 2096
    .line 2097
    invoke-direct {v3, v6, v2}, Lm2/h;-><init>(ILjava/lang/Object;)V

    .line 2098
    .line 2099
    .line 2100
    iget-object v6, v5, LI1/E;->h:Ljava/lang/Object;

    .line 2101
    .line 2102
    check-cast v6, Lm2/d;

    .line 2103
    .line 2104
    invoke-virtual {v6, v0}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 2105
    .line 2106
    .line 2107
    move-result v7

    .line 2108
    if-eqz v7, :cond_40

    .line 2109
    .line 2110
    goto :goto_4

    .line 2111
    :cond_40
    invoke-virtual {v6, v0}, Lm2/d;->b(Ljava/lang/Object;)J

    .line 2112
    .line 2113
    .line 2114
    move-result-wide v6

    .line 2115
    invoke-virtual {v5}, LI1/E;->d()Lb2/l;

    .line 2116
    .line 2117
    .line 2118
    move-result-object v0

    .line 2119
    new-instance v8, LI1/C;

    .line 2120
    .line 2121
    iget-object v9, v5, LI1/E;->g:Ljava/lang/Object;

    .line 2122
    .line 2123
    check-cast v9, Lb2/g;

    .line 2124
    .line 2125
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.pigeon_newInstance"

    .line 2126
    .line 2127
    invoke-direct {v8, v9, v10, v0, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 2128
    .line 2129
    .line 2130
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 2131
    .line 2132
    .line 2133
    move-result-object v0

    .line 2134
    invoke-static {v0}, LM0/a;->v(Ljava/lang/Object;)Ljava/util/List;

    .line 2135
    .line 2136
    .line 2137
    move-result-object v0

    .line 2138
    new-instance v4, Lm2/F;

    .line 2139
    .line 2140
    const/4 v6, 0x3

    .line 2141
    invoke-direct {v4, v6, v3}, Lm2/F;-><init>(ILjava/lang/Object;)V

    .line 2142
    .line 2143
    .line 2144
    invoke-virtual {v8, v0, v4}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 2145
    .line 2146
    .line 2147
    goto :goto_4

    .line 2148
    :cond_41
    instance-of v0, v2, Ljava/security/cert/Certificate;

    .line 2149
    .line 2150
    if-eqz v0, :cond_43

    .line 2151
    .line 2152
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2153
    .line 2154
    .line 2155
    move-object v0, v2

    .line 2156
    check-cast v0, Ljava/security/cert/Certificate;

    .line 2157
    .line 2158
    new-instance v3, Lm2/h;

    .line 2159
    .line 2160
    const/16 v6, 0x13

    .line 2161
    .line 2162
    invoke-direct {v3, v6, v2}, Lm2/h;-><init>(ILjava/lang/Object;)V

    .line 2163
    .line 2164
    .line 2165
    iget-object v6, v5, LI1/E;->h:Ljava/lang/Object;

    .line 2166
    .line 2167
    check-cast v6, Lm2/d;

    .line 2168
    .line 2169
    invoke-virtual {v6, v0}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 2170
    .line 2171
    .line 2172
    move-result v7

    .line 2173
    if-eqz v7, :cond_42

    .line 2174
    .line 2175
    goto :goto_4

    .line 2176
    :cond_42
    invoke-virtual {v6, v0}, Lm2/d;->b(Ljava/lang/Object;)J

    .line 2177
    .line 2178
    .line 2179
    move-result-wide v6

    .line 2180
    invoke-virtual {v5}, LI1/E;->d()Lb2/l;

    .line 2181
    .line 2182
    .line 2183
    move-result-object v0

    .line 2184
    new-instance v8, LI1/C;

    .line 2185
    .line 2186
    iget-object v9, v5, LI1/E;->g:Ljava/lang/Object;

    .line 2187
    .line 2188
    check-cast v9, Lb2/g;

    .line 2189
    .line 2190
    const-string v10, "dev.flutter.pigeon.webview_flutter_android.Certificate.pigeon_newInstance"

    .line 2191
    .line 2192
    invoke-direct {v8, v9, v10, v0, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 2193
    .line 2194
    .line 2195
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 2196
    .line 2197
    .line 2198
    move-result-object v0

    .line 2199
    invoke-static {v0}, LM0/a;->v(Ljava/lang/Object;)Ljava/util/List;

    .line 2200
    .line 2201
    .line 2202
    move-result-object v0

    .line 2203
    new-instance v4, LI1/q;

    .line 2204
    .line 2205
    const/16 v6, 0x14

    .line 2206
    .line 2207
    invoke-direct {v4, v6, v3}, LI1/q;-><init>(ILjava/lang/Object;)V

    .line 2208
    .line 2209
    .line 2210
    invoke-virtual {v8, v0, v4}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 2211
    .line 2212
    .line 2213
    :cond_43
    :goto_4
    iget-object v0, v5, LI1/E;->h:Ljava/lang/Object;

    .line 2214
    .line 2215
    check-cast v0, Lm2/d;

    .line 2216
    .line 2217
    invoke-virtual {v0, v2}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 2218
    .line 2219
    .line 2220
    move-result v0

    .line 2221
    if-eqz v0, :cond_45

    .line 2222
    .line 2223
    const/16 v0, 0x80

    .line 2224
    .line 2225
    invoke-virtual {v1, v0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 2226
    .line 2227
    .line 2228
    iget-object v0, v5, LI1/E;->h:Ljava/lang/Object;

    .line 2229
    .line 2230
    check-cast v0, Lm2/d;

    .line 2231
    .line 2232
    invoke-virtual {v0}, Lm2/d;->f()V

    .line 2233
    .line 2234
    .line 2235
    iget-object v3, v0, Lm2/d;->b:Ljava/util/WeakHashMap;

    .line 2236
    .line 2237
    new-instance v4, Lm2/c;

    .line 2238
    .line 2239
    invoke-direct {v4, v2}, Lm2/c;-><init>(Ljava/lang/Object;)V

    .line 2240
    .line 2241
    .line 2242
    invoke-virtual {v3, v4}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2243
    .line 2244
    .line 2245
    move-result-object v3

    .line 2246
    check-cast v3, Ljava/lang/Long;

    .line 2247
    .line 2248
    if-eqz v3, :cond_44

    .line 2249
    .line 2250
    iget-object v0, v0, Lm2/d;->d:Ljava/util/HashMap;

    .line 2251
    .line 2252
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2253
    .line 2254
    .line 2255
    :cond_44
    move-object/from16 v0, p0

    .line 2256
    .line 2257
    invoke-virtual {v0, v1, v3}, Lm2/i;->k(Lb2/q;Ljava/lang/Object;)V

    .line 2258
    .line 2259
    .line 2260
    return-void

    .line 2261
    :cond_45
    move-object/from16 v0, p0

    .line 2262
    .line 2263
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 2264
    .line 2265
    invoke-virtual/range {p2 .. p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2266
    .line 2267
    .line 2268
    move-result-object v3

    .line 2269
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 2270
    .line 2271
    .line 2272
    move-result-object v3

    .line 2273
    new-instance v4, Ljava/lang/StringBuilder;

    .line 2274
    .line 2275
    const-string v5, "Unsupported value: \'"

    .line 2276
    .line 2277
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2278
    .line 2279
    .line 2280
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 2281
    .line 2282
    .line 2283
    const-string v2, "\' of type \'"

    .line 2284
    .line 2285
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2286
    .line 2287
    .line 2288
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2289
    .line 2290
    .line 2291
    const-string v2, "\'"

    .line 2292
    .line 2293
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2294
    .line 2295
    .line 2296
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2297
    .line 2298
    .line 2299
    move-result-object v2

    .line 2300
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 2301
    .line 2302
    .line 2303
    throw v1

    .line 2304
    :cond_46
    :goto_5
    invoke-super/range {p0 .. p2}, Lm2/b;->k(Lb2/q;Ljava/lang/Object;)V

    .line 2305
    .line 2306
    .line 2307
    return-void
.end method
