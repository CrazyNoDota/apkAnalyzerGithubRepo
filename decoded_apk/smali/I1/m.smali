.class public final synthetic LI1/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic f:I

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Intent;Ljava/util/concurrent/CountDownLatch;)V
    .locals 1

    .line 1
    const/4 v0, 0x5

    iput v0, p0, LI1/m;->f:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LI1/m;->h:Ljava/lang/Object;

    iput-object p2, p0, LI1/m;->g:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 2
    iput p2, p0, LI1/m;->f:I

    iput-object p1, p0, LI1/m;->g:Ljava/lang/Object;

    iput-object p3, p0, LI1/m;->h:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    iget v2, p0, LI1/m;->f:I

    .line 4
    .line 5
    packed-switch v2, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget v1, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/JobInfoSchedulerService;->f:I

    .line 9
    .line 10
    iget-object v1, p0, LI1/m;->g:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/JobInfoSchedulerService;

    .line 13
    .line 14
    iget-object v2, p0, LI1/m;->h:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v2, Landroid/app/job/JobParameters;

    .line 17
    .line 18
    invoke-virtual {v1, v2, v0}, Landroid/app/job/JobService;->jobFinished(Landroid/app/job/JobParameters;Z)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_0
    iget-object v0, p0, LI1/m;->g:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, LC0/q;

    .line 25
    .line 26
    iget-object v1, p0, LI1/m;->h:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v1, Landroid/graphics/Typeface;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, LC0/q;->b(Landroid/graphics/Typeface;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :pswitch_1
    iget-object v0, p0, LI1/m;->g:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v0, Ljava/util/concurrent/Callable;

    .line 37
    .line 38
    iget-object v2, p0, LI1/m;->h:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v2, Lb0/n;

    .line 41
    .line 42
    :try_start_0
    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iget-object v3, v2, Lb0/n;->f:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v3, Lq1/i;

    .line 49
    .line 50
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    if-nez v0, :cond_0

    .line 54
    .line 55
    sget-object v0, Lp/g;->l:Ljava/lang/Object;

    .line 56
    .line 57
    :cond_0
    sget-object v4, Lp/g;->k:La/a;

    .line 58
    .line 59
    invoke-virtual {v4, v3, v1, v0}, La/a;->c(Lp/g;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_1

    .line 64
    .line 65
    invoke-static {v3}, Lp/g;->d(Lp/g;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :catch_0
    move-exception v0

    .line 70
    invoke-virtual {v2, v0}, Lb0/n;->k(Ljava/lang/Exception;)V

    .line 71
    .line 72
    .line 73
    :cond_1
    :goto_0
    return-void

    .line 74
    :pswitch_2
    iget-object v0, p0, LI1/m;->g:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v0, Lq1/a;

    .line 77
    .line 78
    iget v1, v0, Lq1/a;->c:I

    .line 79
    .line 80
    invoke-static {v1}, Landroid/os/Process;->setThreadPriority(I)V

    .line 81
    .line 82
    .line 83
    iget-object v0, v0, Lq1/a;->d:Landroid/os/StrictMode$ThreadPolicy;

    .line 84
    .line 85
    if-eqz v0, :cond_2

    .line 86
    .line 87
    invoke-static {v0}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 88
    .line 89
    .line 90
    :cond_2
    iget-object v0, p0, LI1/m;->h:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v0, Ljava/lang/Runnable;

    .line 93
    .line 94
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :pswitch_3
    iget-object v0, p0, LI1/m;->g:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v0, Lp1/m;

    .line 101
    .line 102
    iget-object v1, p0, LI1/m;->h:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast v1, LB1/a;

    .line 105
    .line 106
    monitor-enter v0

    .line 107
    :try_start_1
    iget-object v2, v0, Lp1/m;->b:Ljava/util/Set;

    .line 108
    .line 109
    if-nez v2, :cond_3

    .line 110
    .line 111
    iget-object v2, v0, Lp1/m;->a:Ljava/util/Set;

    .line 112
    .line 113
    invoke-interface {v2, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    goto :goto_1

    .line 117
    :catchall_0
    move-exception v1

    .line 118
    goto :goto_2

    .line 119
    :cond_3
    iget-object v2, v0, Lp1/m;->b:Ljava/util/Set;

    .line 120
    .line 121
    invoke-interface {v1}, LB1/a;->get()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-interface {v2, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 126
    .line 127
    .line 128
    :goto_1
    monitor-exit v0

    .line 129
    return-void

    .line 130
    :goto_2
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 131
    throw v1

    .line 132
    :pswitch_4
    iget-object v0, p0, LI1/m;->g:Ljava/lang/Object;

    .line 133
    .line 134
    check-cast v0, Lp1/n;

    .line 135
    .line 136
    iget-object v2, p0, LI1/m;->h:Ljava/lang/Object;

    .line 137
    .line 138
    check-cast v2, LB1/a;

    .line 139
    .line 140
    iget-object v3, v0, Lp1/n;->b:LB1/a;

    .line 141
    .line 142
    sget-object v4, Lp1/n;->d:Lp1/d;

    .line 143
    .line 144
    if-ne v3, v4, :cond_4

    .line 145
    .line 146
    monitor-enter v0

    .line 147
    :try_start_3
    iget-object v3, v0, Lp1/n;->a:Lm2/N;

    .line 148
    .line 149
    iput-object v1, v0, Lp1/n;->a:Lm2/N;

    .line 150
    .line 151
    iput-object v2, v0, Lp1/n;->b:LB1/a;

    .line 152
    .line 153
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 154
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 155
    .line 156
    .line 157
    return-void

    .line 158
    :catchall_1
    move-exception v1

    .line 159
    :try_start_4
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 160
    throw v1

    .line 161
    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 162
    .line 163
    const-string v1, "provide() can be called only once."

    .line 164
    .line 165
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    throw v0

    .line 169
    :pswitch_5
    new-instance v2, Lm2/q;

    .line 170
    .line 171
    invoke-direct {v2, v0}, Lm2/q;-><init>(I)V

    .line 172
    .line 173
    .line 174
    iget-object v0, p0, LI1/m;->g:Ljava/lang/Object;

    .line 175
    .line 176
    check-cast v0, Lm2/w;

    .line 177
    .line 178
    iget-object v3, v0, Lm2/w;->b:Lm2/o;

    .line 179
    .line 180
    iget-object v4, p0, LI1/m;->h:Ljava/lang/Object;

    .line 181
    .line 182
    check-cast v4, Ljava/lang/String;

    .line 183
    .line 184
    const-string v5, "messageArg"

    .line 185
    .line 186
    invoke-static {v4, v5}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    iget-object v3, v3, Lm2/o;->a:LI1/E;

    .line 190
    .line 191
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 192
    .line 193
    .line 194
    iget-object v5, v3, LI1/E;->h:Ljava/lang/Object;

    .line 195
    .line 196
    check-cast v5, Lm2/d;

    .line 197
    .line 198
    invoke-virtual {v5, v0}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    move-result v5

    .line 202
    if-nez v5, :cond_5

    .line 203
    .line 204
    const-string v0, ""

    .line 205
    .line 206
    const-string v1, "missing-instance-error"

    .line 207
    .line 208
    const-string v2, "Callback to `JavaScriptChannel.postMessage` failed because native instance was not in the instance manager."

    .line 209
    .line 210
    invoke-static {v1, v2, v0}, Lk/d0;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    goto :goto_3

    .line 214
    :cond_5
    invoke-virtual {v3}, LI1/E;->d()Lb2/l;

    .line 215
    .line 216
    .line 217
    move-result-object v5

    .line 218
    new-instance v6, LI1/C;

    .line 219
    .line 220
    const-string v7, "dev.flutter.pigeon.webview_flutter_android.JavaScriptChannel.postMessage"

    .line 221
    .line 222
    iget-object v3, v3, LI1/E;->g:Ljava/lang/Object;

    .line 223
    .line 224
    check-cast v3, Lb2/g;

    .line 225
    .line 226
    invoke-direct {v6, v3, v7, v5, v1}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 227
    .line 228
    .line 229
    filled-new-array {v0, v4}, [Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    invoke-static {v0}, Lq2/e;->N([Ljava/lang/Object;)Ljava/util/List;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    new-instance v1, Lm2/C;

    .line 238
    .line 239
    const/4 v3, 0x3

    .line 240
    invoke-direct {v1, v3, v2}, Lm2/C;-><init>(ILjava/lang/Object;)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v6, v0, v1}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 244
    .line 245
    .line 246
    :goto_3
    return-void

    .line 247
    :pswitch_6
    sget-object v0, Lio/flutter/plugins/firebase/messaging/FlutterFirebaseMessagingBackgroundService;->n:LC0/d;

    .line 248
    .line 249
    iget-object v1, p0, LI1/m;->h:Ljava/lang/Object;

    .line 250
    .line 251
    check-cast v1, Landroid/content/Intent;

    .line 252
    .line 253
    iget-object v2, p0, LI1/m;->g:Ljava/lang/Object;

    .line 254
    .line 255
    check-cast v2, Ljava/util/concurrent/CountDownLatch;

    .line 256
    .line 257
    invoke-virtual {v0, v1, v2}, LC0/d;->p(Landroid/content/Intent;Ljava/util/concurrent/CountDownLatch;)V

    .line 258
    .line 259
    .line 260
    return-void

    .line 261
    :pswitch_7
    iget-object v0, p0, LI1/m;->g:Ljava/lang/Object;

    .line 262
    .line 263
    check-cast v0, Ljava/lang/String;

    .line 264
    .line 265
    iget-object v2, p0, LI1/m;->h:Ljava/lang/Object;

    .line 266
    .line 267
    check-cast v2, LW0/i;

    .line 268
    .line 269
    sget-object v3, Lg2/c;->h:Ljava/util/HashMap;

    .line 270
    .line 271
    :try_start_5
    invoke-static {v0}, Lm1/g;->e(Ljava/lang/String;)Lm1/g;

    .line 272
    .line 273
    .line 274
    move-result-object v0
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1

    .line 275
    :try_start_6
    invoke-virtual {v0}, Lm1/g;->b()V
    :try_end_6
    .catch Ljava/lang/IllegalStateException; {:try_start_6 .. :try_end_6} :catch_2
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_1

    .line 276
    .line 277
    .line 278
    goto :goto_4

    .line 279
    :catch_1
    move-exception v0

    .line 280
    goto :goto_5

    .line 281
    :catch_2
    :goto_4
    :try_start_7
    invoke-virtual {v2, v1}, LW0/i;->b(Ljava/lang/Object;)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_1

    .line 282
    .line 283
    .line 284
    goto :goto_6

    .line 285
    :goto_5
    invoke-virtual {v2, v0}, LW0/i;->a(Ljava/lang/Exception;)V

    .line 286
    .line 287
    .line 288
    :goto_6
    return-void

    .line 289
    :pswitch_8
    iget-object v1, p0, LI1/m;->g:Ljava/lang/Object;

    .line 290
    .line 291
    check-cast v1, Landroidx/profileinstaller/ProfileInstallerInitializer;

    .line 292
    .line 293
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 294
    .line 295
    .line 296
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 297
    .line 298
    const/16 v2, 0x1c

    .line 299
    .line 300
    if-lt v1, v2, :cond_6

    .line 301
    .line 302
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 303
    .line 304
    .line 305
    move-result-object v1

    .line 306
    invoke-static {v1}, LR/j;->a(Landroid/os/Looper;)Landroid/os/Handler;

    .line 307
    .line 308
    .line 309
    move-result-object v1

    .line 310
    goto :goto_7

    .line 311
    :cond_6
    new-instance v1, Landroid/os/Handler;

    .line 312
    .line 313
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 314
    .line 315
    .line 316
    move-result-object v2

    .line 317
    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 318
    .line 319
    .line 320
    :goto_7
    new-instance v2, Ljava/util/Random;

    .line 321
    .line 322
    invoke-direct {v2}, Ljava/util/Random;-><init>()V

    .line 323
    .line 324
    .line 325
    const/16 v3, 0x3e8

    .line 326
    .line 327
    const/4 v4, 0x1

    .line 328
    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    .line 329
    .line 330
    .line 331
    move-result v3

    .line 332
    invoke-virtual {v2, v3}, Ljava/util/Random;->nextInt(I)I

    .line 333
    .line 334
    .line 335
    move-result v2

    .line 336
    new-instance v3, LR/g;

    .line 337
    .line 338
    iget-object v4, p0, LI1/m;->h:Ljava/lang/Object;

    .line 339
    .line 340
    check-cast v4, Landroid/content/Context;

    .line 341
    .line 342
    invoke-direct {v3, v4, v0}, LR/g;-><init>(Landroid/content/Context;I)V

    .line 343
    .line 344
    .line 345
    add-int/lit16 v2, v2, 0x1388

    .line 346
    .line 347
    int-to-long v4, v2

    .line 348
    invoke-virtual {v1, v3, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 349
    .line 350
    .line 351
    return-void

    .line 352
    :pswitch_9
    iget-object v0, p0, LI1/m;->g:Ljava/lang/Object;

    .line 353
    .line 354
    check-cast v0, LM1/c;

    .line 355
    .line 356
    iget-object v0, v0, LM1/c;->b:Ljava/lang/Object;

    .line 357
    .line 358
    check-cast v0, LM1/c;

    .line 359
    .line 360
    iget-object v1, p0, LI1/m;->h:Ljava/lang/Object;

    .line 361
    .line 362
    invoke-virtual {v0, v1}, LM1/c;->b(Ljava/lang/Object;)V

    .line 363
    .line 364
    .line 365
    return-void

    .line 366
    :pswitch_a
    iget-object v0, p0, LI1/m;->h:Ljava/lang/Object;

    .line 367
    .line 368
    check-cast v0, LW0/i;

    .line 369
    .line 370
    iget-object v1, p0, LI1/m;->g:Ljava/lang/Object;

    .line 371
    .line 372
    check-cast v1, LI1/w;

    .line 373
    .line 374
    :try_start_8
    invoke-virtual {v1}, LI1/w;->a()Landroid/graphics/Bitmap;

    .line 375
    .line 376
    .line 377
    move-result-object v1

    .line 378
    invoke-virtual {v0, v1}, LW0/i;->b(Ljava/lang/Object;)V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_3

    .line 379
    .line 380
    .line 381
    goto :goto_8

    .line 382
    :catch_3
    move-exception v1

    .line 383
    invoke-virtual {v0, v1}, LW0/i;->a(Ljava/lang/Exception;)V

    .line 384
    .line 385
    .line 386
    :goto_8
    return-void

    .line 387
    :pswitch_b
    iget-object v0, p0, LI1/m;->h:Ljava/lang/Object;

    .line 388
    .line 389
    check-cast v0, Landroid/content/Intent;

    .line 390
    .line 391
    iget-object v1, p0, LI1/m;->g:Ljava/lang/Object;

    .line 392
    .line 393
    check-cast v1, LI1/n;

    .line 394
    .line 395
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 396
    .line 397
    .line 398
    invoke-static {v0}, LI1/n;->a(Landroid/content/Intent;)V

    .line 399
    .line 400
    .line 401
    return-void

    .line 402
    nop

    .line 403
    :pswitch_data_0
    .packed-switch 0x0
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
