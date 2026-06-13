.class public final synthetic LI1/D;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic f:I

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LI1/D;->f:I

    iput-object p2, p0, LI1/D;->g:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/Map$Entry;Lx1/a;)V
    .locals 0

    .line 2
    const/16 p2, 0x9

    iput p2, p0, LI1/D;->f:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LI1/D;->g:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    iget v1, p0, LI1/D;->f:I

    .line 3
    .line 4
    packed-switch v1, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LI1/D;->g:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Lx0/k;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    new-instance v1, Lm2/F;

    .line 15
    .line 16
    const/16 v2, 0x1a

    .line 17
    .line 18
    invoke-direct {v1, v2, v0}, Lm2/F;-><init>(ILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, v0, Lx0/k;->d:Lz0/c;

    .line 22
    .line 23
    check-cast v0, Ly0/h;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ly0/h;->g(Lz0/b;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :pswitch_0
    iget-object v0, p0, LI1/D;->g:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v0, LC0/q;

    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :pswitch_1
    iget-object v0, p0, LI1/D;->g:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v0, Ljava/util/Map$Entry;

    .line 40
    .line 41
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, LI1/u;

    .line 46
    .line 47
    iget-object v0, v0, LI1/u;->a:LI1/v;

    .line 48
    .line 49
    invoke-virtual {v0}, LI1/v;->b()Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_0

    .line 54
    .line 55
    sget-object v1, Lcom/google/firebase/messaging/FirebaseMessaging;->m:LI1/G;

    .line 56
    .line 57
    iget-object v0, v0, LI1/v;->e:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v0, Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 60
    .line 61
    invoke-virtual {v0}, Lcom/google/firebase/messaging/FirebaseMessaging;->k()V

    .line 62
    .line 63
    .line 64
    :cond_0
    return-void

    .line 65
    :pswitch_2
    iget-object v1, p0, LI1/D;->g:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v1, Lm2/d;

    .line 68
    .line 69
    const-string v2, "this$0"

    .line 70
    .line 71
    invoke-static {v1, v2}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    iget-boolean v2, v1, Lm2/d;->j:Z

    .line 75
    .line 76
    if-eqz v2, :cond_1

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_1
    :goto_0
    iget-object v2, v1, Lm2/d;->e:Ljava/lang/ref/ReferenceQueue;

    .line 80
    .line 81
    invoke-virtual {v2}, Ljava/lang/ref/ReferenceQueue;->poll()Ljava/lang/ref/Reference;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    check-cast v2, Lm2/c;

    .line 86
    .line 87
    if-eqz v2, :cond_3

    .line 88
    .line 89
    iget-object v3, v1, Lm2/d;->f:Ljava/util/HashMap;

    .line 90
    .line 91
    instance-of v4, v3, LB2/a;

    .line 92
    .line 93
    if-nez v4, :cond_2

    .line 94
    .line 95
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    check-cast v2, Ljava/lang/Long;

    .line 100
    .line 101
    if-eqz v2, :cond_1

    .line 102
    .line 103
    iget-object v3, v1, Lm2/d;->c:Ljava/util/HashMap;

    .line 104
    .line 105
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    iget-object v3, v1, Lm2/d;->d:Ljava/util/HashMap;

    .line 109
    .line 110
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 114
    .line 115
    .line 116
    move-result-wide v3

    .line 117
    iget-object v5, v1, Lm2/d;->a:Lb0/n;

    .line 118
    .line 119
    new-instance v6, Lm2/j;

    .line 120
    .line 121
    invoke-direct {v6, v3, v4}, Lm2/j;-><init>(J)V

    .line 122
    .line 123
    .line 124
    iget-object v3, v5, Lb0/n;->f:Ljava/lang/Object;

    .line 125
    .line 126
    check-cast v3, Lm2/g;

    .line 127
    .line 128
    new-instance v4, LI1/C;

    .line 129
    .line 130
    sget-object v5, Lm2/g;->b:Lp2/f;

    .line 131
    .line 132
    invoke-virtual {v5}, Lp2/f;->a()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v5

    .line 136
    check-cast v5, Lb2/l;

    .line 137
    .line 138
    iget-object v3, v3, Lm2/g;->a:Lb2/g;

    .line 139
    .line 140
    const-string v7, "dev.flutter.pigeon.webview_flutter_android.PigeonInternalInstanceManager.removeStrongReference"

    .line 141
    .line 142
    invoke-direct {v4, v3, v7, v5, v0}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 143
    .line 144
    .line 145
    invoke-static {v2}, LM0/a;->v(Ljava/lang/Object;)Ljava/util/List;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    new-instance v3, LI1/q;

    .line 150
    .line 151
    const/16 v5, 0x12

    .line 152
    .line 153
    invoke-direct {v3, v5, v6}, LI1/q;-><init>(ILjava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v4, v2, v3}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 157
    .line 158
    .line 159
    goto :goto_0

    .line 160
    :cond_2
    const-string v1, "kotlin.collections.MutableMap"

    .line 161
    .line 162
    invoke-static {v3, v1}, LA2/t;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    throw v0

    .line 166
    :cond_3
    iget-object v0, v1, Lm2/d;->g:Landroid/os/Handler;

    .line 167
    .line 168
    iget-object v2, v1, Lm2/d;->h:LI1/D;

    .line 169
    .line 170
    iget-wide v3, v1, Lm2/d;->k:J

    .line 171
    .line 172
    invoke-virtual {v0, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 173
    .line 174
    .line 175
    :goto_1
    return-void

    .line 176
    :pswitch_3
    const/4 v0, 0x0

    .line 177
    iget-object v1, p0, LI1/D;->g:Ljava/lang/Object;

    .line 178
    .line 179
    check-cast v1, Lio/flutter/plugin/platform/q;

    .line 180
    .line 181
    invoke-virtual {v1, v0}, Lio/flutter/plugin/platform/q;->g(Z)V

    .line 182
    .line 183
    .line 184
    return-void

    .line 185
    :pswitch_4
    iget-object v1, p0, LI1/D;->g:Ljava/lang/Object;

    .line 186
    .line 187
    check-cast v1, Lb/k;

    .line 188
    .line 189
    iget-object v2, v1, Lb/k;->g:Ljava/lang/Runnable;

    .line 190
    .line 191
    if-eqz v2, :cond_4

    .line 192
    .line 193
    invoke-interface {v2}, Ljava/lang/Runnable;->run()V

    .line 194
    .line 195
    .line 196
    iput-object v0, v1, Lb/k;->g:Ljava/lang/Runnable;

    .line 197
    .line 198
    :cond_4
    return-void

    .line 199
    :pswitch_5
    iget-object v0, p0, LI1/D;->g:Ljava/lang/Object;

    .line 200
    .line 201
    check-cast v0, Lb/l;

    .line 202
    .line 203
    invoke-virtual {v0}, Landroid/app/Activity;->invalidateOptionsMenu()V

    .line 204
    .line 205
    .line 206
    return-void

    .line 207
    :pswitch_6
    iget-object v0, p0, LI1/D;->g:Ljava/lang/Object;

    .line 208
    .line 209
    check-cast v0, Landroidx/lifecycle/t;

    .line 210
    .line 211
    const-string v1, "this$0"

    .line 212
    .line 213
    invoke-static {v0, v1}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    iget v1, v0, Landroidx/lifecycle/t;->g:I

    .line 217
    .line 218
    const/4 v2, 0x1

    .line 219
    iget-object v3, v0, Landroidx/lifecycle/t;->k:Landroidx/lifecycle/m;

    .line 220
    .line 221
    if-nez v1, :cond_5

    .line 222
    .line 223
    iput-boolean v2, v0, Landroidx/lifecycle/t;->h:Z

    .line 224
    .line 225
    sget-object v1, Landroidx/lifecycle/e;->ON_PAUSE:Landroidx/lifecycle/e;

    .line 226
    .line 227
    invoke-virtual {v3, v1}, Landroidx/lifecycle/m;->e(Landroidx/lifecycle/e;)V

    .line 228
    .line 229
    .line 230
    :cond_5
    iget v1, v0, Landroidx/lifecycle/t;->f:I

    .line 231
    .line 232
    if-nez v1, :cond_6

    .line 233
    .line 234
    iget-boolean v1, v0, Landroidx/lifecycle/t;->h:Z

    .line 235
    .line 236
    if-eqz v1, :cond_6

    .line 237
    .line 238
    sget-object v1, Landroidx/lifecycle/e;->ON_STOP:Landroidx/lifecycle/e;

    .line 239
    .line 240
    invoke-virtual {v3, v1}, Landroidx/lifecycle/m;->e(Landroidx/lifecycle/e;)V

    .line 241
    .line 242
    .line 243
    iput-boolean v2, v0, Landroidx/lifecycle/t;->i:Z

    .line 244
    .line 245
    :cond_6
    return-void

    .line 246
    :pswitch_7
    iget-object v0, p0, LI1/D;->g:Ljava/lang/Object;

    .line 247
    .line 248
    check-cast v0, LV1/c;

    .line 249
    .line 250
    iget-object v0, v0, LV1/c;->c:Ljava/lang/Object;

    .line 251
    .line 252
    check-cast v0, LV1/e;

    .line 253
    .line 254
    iget-object v0, v0, LV1/e;->e:Lio/flutter/embedding/engine/FlutterJNI;

    .line 255
    .line 256
    invoke-virtual {v0}, Lio/flutter/embedding/engine/FlutterJNI;->prefetchDefaultFontManager()V

    .line 257
    .line 258
    .line 259
    return-void

    .line 260
    :pswitch_8
    iget-object v0, p0, LI1/D;->g:Ljava/lang/Object;

    .line 261
    .line 262
    check-cast v0, LM1/c;

    .line 263
    .line 264
    invoke-virtual {v0}, LM1/c;->c()V

    .line 265
    .line 266
    .line 267
    return-void

    .line 268
    :pswitch_9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 269
    .line 270
    const-string v2, "Service took too long to process intent: "

    .line 271
    .line 272
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 273
    .line 274
    .line 275
    iget-object v2, p0, LI1/D;->g:Ljava/lang/Object;

    .line 276
    .line 277
    check-cast v2, LI1/S;

    .line 278
    .line 279
    iget-object v3, v2, LI1/S;->a:Landroid/content/Intent;

    .line 280
    .line 281
    invoke-virtual {v3}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v3

    .line 285
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    const-string v3, " finishing."

    .line 289
    .line 290
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 291
    .line 292
    .line 293
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v1

    .line 297
    const-string v3, "FirebaseMessaging"

    .line 298
    .line 299
    invoke-static {v3, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 300
    .line 301
    .line 302
    iget-object v1, v2, LI1/S;->b:LW0/i;

    .line 303
    .line 304
    invoke-virtual {v1, v0}, LW0/i;->d(Ljava/lang/Object;)V

    .line 305
    .line 306
    .line 307
    return-void

    .line 308
    :pswitch_a
    iget-object v0, p0, LI1/D;->g:Ljava/lang/Object;

    .line 309
    .line 310
    check-cast v0, LI1/E;

    .line 311
    .line 312
    iget-object v1, v0, LI1/E;->j:Ljava/lang/Object;

    .line 313
    .line 314
    check-cast v1, Ljava/util/ArrayDeque;

    .line 315
    .line 316
    monitor-enter v1

    .line 317
    :try_start_0
    iget-object v2, v0, LI1/E;->g:Ljava/lang/Object;

    .line 318
    .line 319
    check-cast v2, Landroid/content/SharedPreferences;

    .line 320
    .line 321
    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 322
    .line 323
    .line 324
    move-result-object v2

    .line 325
    iget-object v3, v0, LI1/E;->h:Ljava/lang/Object;

    .line 326
    .line 327
    check-cast v3, Ljava/lang/String;

    .line 328
    .line 329
    new-instance v4, Ljava/lang/StringBuilder;

    .line 330
    .line 331
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 332
    .line 333
    .line 334
    iget-object v5, v0, LI1/E;->j:Ljava/lang/Object;

    .line 335
    .line 336
    check-cast v5, Ljava/util/ArrayDeque;

    .line 337
    .line 338
    invoke-virtual {v5}, Ljava/util/ArrayDeque;->iterator()Ljava/util/Iterator;

    .line 339
    .line 340
    .line 341
    move-result-object v5

    .line 342
    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 343
    .line 344
    .line 345
    move-result v6

    .line 346
    if-eqz v6, :cond_7

    .line 347
    .line 348
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 349
    .line 350
    .line 351
    move-result-object v6

    .line 352
    check-cast v6, Ljava/lang/String;

    .line 353
    .line 354
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 355
    .line 356
    .line 357
    iget-object v6, v0, LI1/E;->i:Ljava/lang/Object;

    .line 358
    .line 359
    check-cast v6, Ljava/lang/String;

    .line 360
    .line 361
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 362
    .line 363
    .line 364
    goto :goto_2

    .line 365
    :cond_7
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object v0

    .line 369
    invoke-interface {v2, v3, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 370
    .line 371
    .line 372
    move-result-object v0

    .line 373
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 374
    .line 375
    .line 376
    monitor-exit v1

    .line 377
    return-void

    .line 378
    :catchall_0
    move-exception v0

    .line 379
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 380
    throw v0

    .line 381
    :pswitch_data_0
    .packed-switch 0x0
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
