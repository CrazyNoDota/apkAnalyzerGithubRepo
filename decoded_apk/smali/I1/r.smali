.class public final synthetic LI1/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LW0/g;
.implements Lz0/b;
.implements Ly0/f;


# instance fields
.field public final synthetic f:I

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LI1/r;->f:I

    iput-object p1, p0, LI1/r;->g:Ljava/lang/Object;

    iput-object p2, p0, LI1/r;->h:Ljava/lang/Object;

    iput-object p3, p0, LI1/r;->i:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)LW0/q;
    .locals 8

    .line 1
    iget-object v0, p0, LI1/r;->g:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 4
    .line 5
    iget-object v1, p0, LI1/r;->h:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, p0, LI1/r;->i:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v2, LI1/F;

    .line 12
    .line 13
    check-cast p1, Ljava/lang/String;

    .line 14
    .line 15
    iget-object v3, v0, Lcom/google/firebase/messaging/FirebaseMessaging;->c:Landroid/content/Context;

    .line 16
    .line 17
    invoke-static {v3}, Lcom/google/firebase/messaging/FirebaseMessaging;->e(Landroid/content/Context;)LI1/G;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-virtual {v0}, Lcom/google/firebase/messaging/FirebaseMessaging;->f()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    iget-object v5, v0, Lcom/google/firebase/messaging/FirebaseMessaging;->j:LI1/x;

    .line 26
    .line 27
    invoke-virtual {v5}, LI1/x;->a()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    monitor-enter v3

    .line 32
    :try_start_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 33
    .line 34
    .line 35
    move-result-wide v6

    .line 36
    invoke-static {p1, v5, v6, v7}, LI1/F;->a(Ljava/lang/String;Ljava/lang/String;J)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    if-nez v5, :cond_0

    .line 41
    .line 42
    monitor-exit v3

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    :try_start_1
    iget-object v6, v3, LI1/G;->a:Landroid/content/SharedPreferences;

    .line 45
    .line 46
    invoke-interface {v6}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    invoke-static {v4, v1}, LI1/G;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-interface {v6, v1, v5}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 55
    .line 56
    .line 57
    invoke-interface {v6}, Landroid/content/SharedPreferences$Editor;->commit()Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 58
    .line 59
    .line 60
    monitor-exit v3

    .line 61
    :goto_0
    if-eqz v2, :cond_1

    .line 62
    .line 63
    iget-object v1, v2, LI1/F;->a:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    if-nez v1, :cond_2

    .line 70
    .line 71
    :cond_1
    invoke-virtual {v0, p1}, Lcom/google/firebase/messaging/FirebaseMessaging;->h(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    :cond_2
    invoke-static {p1}, LM0/a;->r(Ljava/lang/Object;)LW0/q;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    return-object p1

    .line 79
    :catchall_0
    move-exception p1

    .line 80
    :try_start_2
    monitor-exit v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 81
    throw p1
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 25

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v0, "bytes"

    .line 4
    .line 5
    const-string v3, "PRAGMA page_size"

    .line 6
    .line 7
    const-string v4, "PRAGMA page_count"

    .line 8
    .line 9
    const/4 v6, 0x5

    .line 10
    const/4 v7, 0x4

    .line 11
    const/4 v8, 0x3

    .line 12
    sget-object v9, Lu0/c;->i:Lu0/c;

    .line 13
    .line 14
    const/4 v10, 0x2

    .line 15
    iget-object v11, v1, LI1/r;->i:Ljava/lang/Object;

    .line 16
    .line 17
    const/4 v12, 0x0

    .line 18
    iget-object v13, v1, LI1/r;->h:Ljava/lang/Object;

    .line 19
    .line 20
    iget-object v14, v1, LI1/r;->g:Ljava/lang/Object;

    .line 21
    .line 22
    const/4 v15, 0x1

    .line 23
    iget v2, v1, LI1/r;->f:I

    .line 24
    .line 25
    packed-switch v2, :pswitch_data_0

    .line 26
    .line 27
    .line 28
    move-object/from16 v0, p1

    .line 29
    .line 30
    check-cast v0, Landroid/database/Cursor;

    .line 31
    .line 32
    check-cast v14, Ly0/h;

    .line 33
    .line 34
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    :goto_0
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    move-object v5, v13

    .line 42
    check-cast v5, Ljava/util/HashMap;

    .line 43
    .line 44
    if-eqz v2, :cond_8

    .line 45
    .line 46
    invoke-interface {v0, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-interface {v0, v15}, Landroid/database/Cursor;->getInt(I)I

    .line 51
    .line 52
    .line 53
    move-result v12

    .line 54
    sget-object v16, Lu0/c;->g:Lu0/c;

    .line 55
    .line 56
    if-nez v12, :cond_0

    .line 57
    .line 58
    :goto_1
    move-object v12, v9

    .line 59
    move-object/from16 v6, v16

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_0
    if-ne v12, v15, :cond_1

    .line 63
    .line 64
    sget-object v16, Lu0/c;->h:Lu0/c;

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_1
    if-ne v12, v10, :cond_2

    .line 68
    .line 69
    move-object v6, v9

    .line 70
    move-object v12, v6

    .line 71
    goto :goto_2

    .line 72
    :cond_2
    if-ne v12, v8, :cond_3

    .line 73
    .line 74
    sget-object v16, Lu0/c;->j:Lu0/c;

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_3
    if-ne v12, v7, :cond_4

    .line 78
    .line 79
    sget-object v16, Lu0/c;->k:Lu0/c;

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_4
    if-ne v12, v6, :cond_5

    .line 83
    .line 84
    sget-object v16, Lu0/c;->l:Lu0/c;

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_5
    const/4 v6, 0x6

    .line 88
    if-ne v12, v6, :cond_6

    .line 89
    .line 90
    sget-object v16, Lu0/c;->m:Lu0/c;

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_6
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 94
    .line 95
    .line 96
    move-result-object v6

    .line 97
    const-string v12, "SQLiteEventStore"

    .line 98
    .line 99
    const-string v7, "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN"

    .line 100
    .line 101
    invoke-static {v12, v7, v6}, La/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :goto_2
    invoke-interface {v0, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 106
    .line 107
    .line 108
    move-result-wide v8

    .line 109
    invoke-virtual {v5, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v16

    .line 113
    if-nez v16, :cond_7

    .line 114
    .line 115
    new-instance v7, Ljava/util/ArrayList;

    .line 116
    .line 117
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v5, v2, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    :cond_7
    invoke-virtual {v5, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    check-cast v2, Ljava/util/List;

    .line 128
    .line 129
    new-instance v5, Lu0/d;

    .line 130
    .line 131
    invoke-direct {v5, v8, v9, v6}, Lu0/d;-><init>(JLu0/c;)V

    .line 132
    .line 133
    .line 134
    invoke-interface {v2, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-object v9, v12

    .line 138
    const/4 v6, 0x5

    .line 139
    const/4 v7, 0x4

    .line 140
    const/4 v8, 0x3

    .line 141
    const/4 v12, 0x0

    .line 142
    goto :goto_0

    .line 143
    :cond_8
    invoke-virtual {v5}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 152
    .line 153
    .line 154
    move-result v2

    .line 155
    move-object v5, v11

    .line 156
    check-cast v5, LI1/C;

    .line 157
    .line 158
    if-eqz v2, :cond_9

    .line 159
    .line 160
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    check-cast v2, Ljava/util/Map$Entry;

    .line 165
    .line 166
    sget v6, Lu0/e;->c:I

    .line 167
    .line 168
    new-instance v6, Ljava/util/ArrayList;

    .line 169
    .line 170
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 171
    .line 172
    .line 173
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v6

    .line 177
    check-cast v6, Ljava/lang/String;

    .line 178
    .line 179
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    check-cast v2, Ljava/util/List;

    .line 184
    .line 185
    new-instance v7, Lu0/e;

    .line 186
    .line 187
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    invoke-direct {v7, v6, v2}, Lu0/e;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 192
    .line 193
    .line 194
    iget-object v2, v5, LI1/C;->h:Ljava/lang/Object;

    .line 195
    .line 196
    check-cast v2, Ljava/util/ArrayList;

    .line 197
    .line 198
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    goto :goto_3

    .line 202
    :cond_9
    iget-object v0, v14, Ly0/h;->g:LA0/a;

    .line 203
    .line 204
    invoke-interface {v0}, LA0/a;->a()J

    .line 205
    .line 206
    .line 207
    move-result-wide v6

    .line 208
    invoke-virtual {v14}, Ly0/h;->a()Landroid/database/sqlite/SQLiteDatabase;

    .line 209
    .line 210
    .line 211
    move-result-object v2

    .line 212
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 213
    .line 214
    .line 215
    const/4 v0, 0x0

    .line 216
    :try_start_0
    new-array v8, v0, [Ljava/lang/String;

    .line 217
    .line 218
    const-string v9, "SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1"

    .line 219
    .line 220
    invoke-virtual {v2, v9, v8}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 221
    .line 222
    .line 223
    move-result-object v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 224
    :try_start_1
    invoke-interface {v8}, Landroid/database/Cursor;->moveToNext()Z

    .line 225
    .line 226
    .line 227
    invoke-interface {v8, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 228
    .line 229
    .line 230
    move-result-wide v9

    .line 231
    new-instance v0, Lu0/g;

    .line 232
    .line 233
    invoke-direct {v0, v9, v10, v6, v7}, Lu0/g;-><init>(JJ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 234
    .line 235
    .line 236
    :try_start_2
    invoke-interface {v8}, Landroid/database/Cursor;->close()V

    .line 237
    .line 238
    .line 239
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 240
    .line 241
    .line 242
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 243
    .line 244
    .line 245
    iput-object v0, v5, LI1/C;->g:Ljava/lang/Object;

    .line 246
    .line 247
    invoke-virtual {v14}, Ly0/h;->a()Landroid/database/sqlite/SQLiteDatabase;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    invoke-virtual {v0, v4}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 256
    .line 257
    .line 258
    move-result-wide v6

    .line 259
    invoke-virtual {v14}, Ly0/h;->a()Landroid/database/sqlite/SQLiteDatabase;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    invoke-virtual {v0, v3}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 268
    .line 269
    .line 270
    move-result-wide v2

    .line 271
    mul-long/2addr v2, v6

    .line 272
    sget-object v0, Ly0/a;->f:Ly0/a;

    .line 273
    .line 274
    new-instance v4, Lu0/f;

    .line 275
    .line 276
    iget-wide v6, v0, Ly0/a;->a:J

    .line 277
    .line 278
    invoke-direct {v4, v2, v3, v6, v7}, Lu0/f;-><init>(JJ)V

    .line 279
    .line 280
    .line 281
    new-instance v0, Lu0/b;

    .line 282
    .line 283
    invoke-direct {v0, v4}, Lu0/b;-><init>(Lu0/f;)V

    .line 284
    .line 285
    .line 286
    iput-object v0, v5, LI1/C;->i:Ljava/lang/Object;

    .line 287
    .line 288
    iget-object v0, v14, Ly0/h;->j:Lo2/a;

    .line 289
    .line 290
    invoke-interface {v0}, Lo2/a;->get()Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    check-cast v0, Ljava/lang/String;

    .line 295
    .line 296
    iput-object v0, v5, LI1/C;->f:Ljava/lang/Object;

    .line 297
    .line 298
    new-instance v0, Lu0/a;

    .line 299
    .line 300
    iget-object v2, v5, LI1/C;->g:Ljava/lang/Object;

    .line 301
    .line 302
    check-cast v2, Lu0/g;

    .line 303
    .line 304
    iget-object v3, v5, LI1/C;->h:Ljava/lang/Object;

    .line 305
    .line 306
    check-cast v3, Ljava/util/ArrayList;

    .line 307
    .line 308
    invoke-static {v3}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 309
    .line 310
    .line 311
    move-result-object v3

    .line 312
    iget-object v4, v5, LI1/C;->i:Ljava/lang/Object;

    .line 313
    .line 314
    check-cast v4, Lu0/b;

    .line 315
    .line 316
    iget-object v5, v5, LI1/C;->f:Ljava/lang/Object;

    .line 317
    .line 318
    check-cast v5, Ljava/lang/String;

    .line 319
    .line 320
    invoke-direct {v0, v2, v3, v4, v5}, Lu0/a;-><init>(Lu0/g;Ljava/util/List;Lu0/b;Ljava/lang/String;)V

    .line 321
    .line 322
    .line 323
    return-object v0

    .line 324
    :catchall_0
    move-exception v0

    .line 325
    goto :goto_4

    .line 326
    :catchall_1
    move-exception v0

    .line 327
    :try_start_3
    invoke-interface {v8}, Landroid/database/Cursor;->close()V

    .line 328
    .line 329
    .line 330
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 331
    :goto_4
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 332
    .line 333
    .line 334
    throw v0

    .line 335
    :pswitch_0
    move-object v12, v9

    .line 336
    move-object/from16 v2, p1

    .line 337
    .line 338
    check-cast v2, Landroid/database/sqlite/SQLiteDatabase;

    .line 339
    .line 340
    check-cast v14, Ly0/h;

    .line 341
    .line 342
    invoke-virtual {v14}, Ly0/h;->a()Landroid/database/sqlite/SQLiteDatabase;

    .line 343
    .line 344
    .line 345
    move-result-object v5

    .line 346
    invoke-virtual {v5, v4}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 347
    .line 348
    .line 349
    move-result-object v4

    .line 350
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 351
    .line 352
    .line 353
    move-result-wide v4

    .line 354
    invoke-virtual {v14}, Ly0/h;->a()Landroid/database/sqlite/SQLiteDatabase;

    .line 355
    .line 356
    .line 357
    move-result-object v6

    .line 358
    invoke-virtual {v6, v3}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 359
    .line 360
    .line 361
    move-result-object v3

    .line 362
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 363
    .line 364
    .line 365
    move-result-wide v6

    .line 366
    mul-long/2addr v6, v4

    .line 367
    iget-object v3, v14, Ly0/h;->i:Ly0/a;

    .line 368
    .line 369
    iget-wide v4, v3, Ly0/a;->a:J

    .line 370
    .line 371
    cmp-long v4, v6, v4

    .line 372
    .line 373
    check-cast v13, Lr0/h;

    .line 374
    .line 375
    iget-object v5, v13, Lr0/h;->a:Ljava/lang/String;

    .line 376
    .line 377
    if-ltz v4, :cond_a

    .line 378
    .line 379
    const-wide/16 v2, 0x1

    .line 380
    .line 381
    invoke-virtual {v14, v2, v3, v12, v5}, Ly0/h;->e(JLu0/c;Ljava/lang/String;)V

    .line 382
    .line 383
    .line 384
    const-wide/16 v2, -0x1

    .line 385
    .line 386
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 387
    .line 388
    .line 389
    move-result-object v0

    .line 390
    goto/16 :goto_a

    .line 391
    .line 392
    :cond_a
    check-cast v11, Lr0/i;

    .line 393
    .line 394
    invoke-static {v2, v11}, Ly0/h;->b(Landroid/database/sqlite/SQLiteDatabase;Lr0/i;)Ljava/lang/Long;

    .line 395
    .line 396
    .line 397
    move-result-object v4

    .line 398
    if-eqz v4, :cond_b

    .line 399
    .line 400
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 401
    .line 402
    .line 403
    move-result-wide v6

    .line 404
    goto :goto_5

    .line 405
    :cond_b
    new-instance v4, Landroid/content/ContentValues;

    .line 406
    .line 407
    invoke-direct {v4}, Landroid/content/ContentValues;-><init>()V

    .line 408
    .line 409
    .line 410
    const-string v6, "backend_name"

    .line 411
    .line 412
    iget-object v7, v11, Lr0/i;->a:Ljava/lang/String;

    .line 413
    .line 414
    invoke-virtual {v4, v6, v7}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 415
    .line 416
    .line 417
    iget-object v6, v11, Lr0/i;->c:Lo0/d;

    .line 418
    .line 419
    invoke-static {v6}, LB0/a;->a(Lo0/d;)I

    .line 420
    .line 421
    .line 422
    move-result v6

    .line 423
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 424
    .line 425
    .line 426
    move-result-object v6

    .line 427
    const-string v7, "priority"

    .line 428
    .line 429
    invoke-virtual {v4, v7, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 430
    .line 431
    .line 432
    const/4 v6, 0x0

    .line 433
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 434
    .line 435
    .line 436
    move-result-object v7

    .line 437
    const-string v8, "next_request_ms"

    .line 438
    .line 439
    invoke-virtual {v4, v8, v7}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 440
    .line 441
    .line 442
    iget-object v7, v11, Lr0/i;->b:[B

    .line 443
    .line 444
    if-eqz v7, :cond_c

    .line 445
    .line 446
    invoke-static {v7, v6}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 447
    .line 448
    .line 449
    move-result-object v7

    .line 450
    const-string v6, "extras"

    .line 451
    .line 452
    invoke-virtual {v4, v6, v7}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 453
    .line 454
    .line 455
    :cond_c
    const-string v6, "transport_contexts"

    .line 456
    .line 457
    const/4 v7, 0x0

    .line 458
    invoke-virtual {v2, v6, v7, v4}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 459
    .line 460
    .line 461
    move-result-wide v8

    .line 462
    move-wide v6, v8

    .line 463
    :goto_5
    iget-object v4, v13, Lr0/h;->c:Lr0/k;

    .line 464
    .line 465
    iget-object v8, v4, Lr0/k;->b:[B

    .line 466
    .line 467
    array-length v9, v8

    .line 468
    iget v3, v3, Ly0/a;->e:I

    .line 469
    .line 470
    if-gt v9, v3, :cond_d

    .line 471
    .line 472
    move v9, v15

    .line 473
    goto :goto_6

    .line 474
    :cond_d
    const/4 v9, 0x0

    .line 475
    :goto_6
    new-instance v10, Landroid/content/ContentValues;

    .line 476
    .line 477
    invoke-direct {v10}, Landroid/content/ContentValues;-><init>()V

    .line 478
    .line 479
    .line 480
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 481
    .line 482
    .line 483
    move-result-object v6

    .line 484
    const-string v7, "context_id"

    .line 485
    .line 486
    invoke-virtual {v10, v7, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 487
    .line 488
    .line 489
    const-string v6, "transport_name"

    .line 490
    .line 491
    invoke-virtual {v10, v6, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 492
    .line 493
    .line 494
    iget-wide v5, v13, Lr0/h;->d:J

    .line 495
    .line 496
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 497
    .line 498
    .line 499
    move-result-object v5

    .line 500
    const-string v6, "timestamp_ms"

    .line 501
    .line 502
    invoke-virtual {v10, v6, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 503
    .line 504
    .line 505
    iget-wide v5, v13, Lr0/h;->e:J

    .line 506
    .line 507
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 508
    .line 509
    .line 510
    move-result-object v5

    .line 511
    const-string v6, "uptime_ms"

    .line 512
    .line 513
    invoke-virtual {v10, v6, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 514
    .line 515
    .line 516
    iget-object v4, v4, Lr0/k;->a:Lo0/c;

    .line 517
    .line 518
    iget-object v4, v4, Lo0/c;->a:Ljava/lang/String;

    .line 519
    .line 520
    const-string v5, "payload_encoding"

    .line 521
    .line 522
    invoke-virtual {v10, v5, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 523
    .line 524
    .line 525
    const-string v4, "code"

    .line 526
    .line 527
    iget-object v5, v13, Lr0/h;->b:Ljava/lang/Integer;

    .line 528
    .line 529
    invoke-virtual {v10, v4, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 530
    .line 531
    .line 532
    const/4 v4, 0x0

    .line 533
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 534
    .line 535
    .line 536
    move-result-object v5

    .line 537
    const-string v6, "num_attempts"

    .line 538
    .line 539
    invoke-virtual {v10, v6, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 540
    .line 541
    .line 542
    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 543
    .line 544
    .line 545
    move-result-object v5

    .line 546
    const-string v6, "inline"

    .line 547
    .line 548
    invoke-virtual {v10, v6, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 549
    .line 550
    .line 551
    if-eqz v9, :cond_e

    .line 552
    .line 553
    move-object v4, v8

    .line 554
    goto :goto_7

    .line 555
    :cond_e
    new-array v4, v4, [B

    .line 556
    .line 557
    :goto_7
    const-string v5, "payload"

    .line 558
    .line 559
    invoke-virtual {v10, v5, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 560
    .line 561
    .line 562
    const-string v4, "events"

    .line 563
    .line 564
    const/4 v5, 0x0

    .line 565
    invoke-virtual {v2, v4, v5, v10}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 566
    .line 567
    .line 568
    move-result-wide v6

    .line 569
    const-string v4, "event_id"

    .line 570
    .line 571
    if-nez v9, :cond_f

    .line 572
    .line 573
    array-length v5, v8

    .line 574
    int-to-double v9, v5

    .line 575
    int-to-double v11, v3

    .line 576
    div-double/2addr v9, v11

    .line 577
    invoke-static {v9, v10}, Ljava/lang/Math;->ceil(D)D

    .line 578
    .line 579
    .line 580
    move-result-wide v9

    .line 581
    double-to-int v5, v9

    .line 582
    move v9, v15

    .line 583
    :goto_8
    if-gt v9, v5, :cond_f

    .line 584
    .line 585
    add-int/lit8 v10, v9, -0x1

    .line 586
    .line 587
    mul-int/2addr v10, v3

    .line 588
    mul-int v11, v9, v3

    .line 589
    .line 590
    array-length v12, v8

    .line 591
    invoke-static {v11, v12}, Ljava/lang/Math;->min(II)I

    .line 592
    .line 593
    .line 594
    move-result v11

    .line 595
    invoke-static {v8, v10, v11}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 596
    .line 597
    .line 598
    move-result-object v10

    .line 599
    new-instance v11, Landroid/content/ContentValues;

    .line 600
    .line 601
    invoke-direct {v11}, Landroid/content/ContentValues;-><init>()V

    .line 602
    .line 603
    .line 604
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 605
    .line 606
    .line 607
    move-result-object v12

    .line 608
    invoke-virtual {v11, v4, v12}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 609
    .line 610
    .line 611
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 612
    .line 613
    .line 614
    move-result-object v12

    .line 615
    const-string v14, "sequence_num"

    .line 616
    .line 617
    invoke-virtual {v11, v14, v12}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 618
    .line 619
    .line 620
    invoke-virtual {v11, v0, v10}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 621
    .line 622
    .line 623
    const-string v10, "event_payloads"

    .line 624
    .line 625
    const/4 v12, 0x0

    .line 626
    invoke-virtual {v2, v10, v12, v11}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 627
    .line 628
    .line 629
    add-int/2addr v9, v15

    .line 630
    goto :goto_8

    .line 631
    :cond_f
    iget-object v0, v13, Lr0/h;->f:Ljava/util/HashMap;

    .line 632
    .line 633
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 634
    .line 635
    .line 636
    move-result-object v0

    .line 637
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 638
    .line 639
    .line 640
    move-result-object v0

    .line 641
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 642
    .line 643
    .line 644
    move-result-object v0

    .line 645
    :goto_9
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 646
    .line 647
    .line 648
    move-result v3

    .line 649
    if-eqz v3, :cond_10

    .line 650
    .line 651
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 652
    .line 653
    .line 654
    move-result-object v3

    .line 655
    check-cast v3, Ljava/util/Map$Entry;

    .line 656
    .line 657
    new-instance v5, Landroid/content/ContentValues;

    .line 658
    .line 659
    invoke-direct {v5}, Landroid/content/ContentValues;-><init>()V

    .line 660
    .line 661
    .line 662
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 663
    .line 664
    .line 665
    move-result-object v8

    .line 666
    invoke-virtual {v5, v4, v8}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 667
    .line 668
    .line 669
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 670
    .line 671
    .line 672
    move-result-object v8

    .line 673
    check-cast v8, Ljava/lang/String;

    .line 674
    .line 675
    const-string v9, "name"

    .line 676
    .line 677
    invoke-virtual {v5, v9, v8}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 678
    .line 679
    .line 680
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 681
    .line 682
    .line 683
    move-result-object v3

    .line 684
    check-cast v3, Ljava/lang/String;

    .line 685
    .line 686
    const-string v8, "value"

    .line 687
    .line 688
    invoke-virtual {v5, v8, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 689
    .line 690
    .line 691
    const-string v3, "event_metadata"

    .line 692
    .line 693
    const/4 v8, 0x0

    .line 694
    invoke-virtual {v2, v3, v8, v5}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 695
    .line 696
    .line 697
    goto :goto_9

    .line 698
    :cond_10
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 699
    .line 700
    .line 701
    move-result-object v0

    .line 702
    :goto_a
    return-object v0

    .line 703
    :pswitch_1
    move-object/from16 v2, p1

    .line 704
    .line 705
    check-cast v2, Landroid/database/Cursor;

    .line 706
    .line 707
    check-cast v14, Ly0/h;

    .line 708
    .line 709
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 710
    .line 711
    .line 712
    :goto_b
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 713
    .line 714
    .line 715
    move-result v3

    .line 716
    if-eqz v3, :cond_19

    .line 717
    .line 718
    const/4 v3, 0x0

    .line 719
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 720
    .line 721
    .line 722
    move-result-wide v4

    .line 723
    const/4 v3, 0x7

    .line 724
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 725
    .line 726
    .line 727
    move-result v3

    .line 728
    if-eqz v3, :cond_11

    .line 729
    .line 730
    move v3, v15

    .line 731
    goto :goto_c

    .line 732
    :cond_11
    const/4 v3, 0x0

    .line 733
    :goto_c
    new-instance v6, Le1/n;

    .line 734
    .line 735
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 736
    .line 737
    .line 738
    new-instance v7, Ljava/util/HashMap;

    .line 739
    .line 740
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 741
    .line 742
    .line 743
    iput-object v7, v6, Le1/n;->e:Ljava/lang/Object;

    .line 744
    .line 745
    invoke-interface {v2, v15}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 746
    .line 747
    .line 748
    move-result-object v7

    .line 749
    if-eqz v7, :cond_18

    .line 750
    .line 751
    iput-object v7, v6, Le1/n;->a:Ljava/lang/Object;

    .line 752
    .line 753
    invoke-interface {v2, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 754
    .line 755
    .line 756
    move-result-wide v7

    .line 757
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 758
    .line 759
    .line 760
    move-result-object v7

    .line 761
    iput-object v7, v6, Le1/n;->c:Ljava/lang/Object;

    .line 762
    .line 763
    const/4 v7, 0x3

    .line 764
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 765
    .line 766
    .line 767
    move-result-wide v8

    .line 768
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 769
    .line 770
    .line 771
    move-result-object v8

    .line 772
    iput-object v8, v6, Le1/n;->d:Ljava/lang/Object;

    .line 773
    .line 774
    if-eqz v3, :cond_13

    .line 775
    .line 776
    new-instance v3, Lr0/k;

    .line 777
    .line 778
    const/4 v8, 0x4

    .line 779
    invoke-interface {v2, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 780
    .line 781
    .line 782
    move-result-object v9

    .line 783
    if-nez v9, :cond_12

    .line 784
    .line 785
    sget-object v8, Ly0/h;->k:Lo0/c;

    .line 786
    .line 787
    :goto_d
    const/4 v9, 0x5

    .line 788
    goto :goto_e

    .line 789
    :cond_12
    new-instance v8, Lo0/c;

    .line 790
    .line 791
    invoke-direct {v8, v9}, Lo0/c;-><init>(Ljava/lang/String;)V

    .line 792
    .line 793
    .line 794
    goto :goto_d

    .line 795
    :goto_e
    invoke-interface {v2, v9}, Landroid/database/Cursor;->getBlob(I)[B

    .line 796
    .line 797
    .line 798
    move-result-object v12

    .line 799
    invoke-direct {v3, v8, v12}, Lr0/k;-><init>(Lo0/c;[B)V

    .line 800
    .line 801
    .line 802
    iput-object v3, v6, Le1/n;->b:Ljava/lang/Object;

    .line 803
    .line 804
    move-object/from16 v19, v0

    .line 805
    .line 806
    move v0, v15

    .line 807
    const/4 v1, 0x6

    .line 808
    const/4 v8, 0x0

    .line 809
    goto/16 :goto_12

    .line 810
    .line 811
    :cond_13
    const/4 v9, 0x5

    .line 812
    new-instance v3, Lr0/k;

    .line 813
    .line 814
    const/4 v8, 0x4

    .line 815
    invoke-interface {v2, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 816
    .line 817
    .line 818
    move-result-object v12

    .line 819
    if-nez v12, :cond_14

    .line 820
    .line 821
    sget-object v12, Ly0/h;->k:Lo0/c;

    .line 822
    .line 823
    goto :goto_f

    .line 824
    :cond_14
    new-instance v7, Lo0/c;

    .line 825
    .line 826
    invoke-direct {v7, v12}, Lo0/c;-><init>(Ljava/lang/String;)V

    .line 827
    .line 828
    .line 829
    move-object v12, v7

    .line 830
    :goto_f
    invoke-virtual {v14}, Ly0/h;->a()Landroid/database/sqlite/SQLiteDatabase;

    .line 831
    .line 832
    .line 833
    move-result-object v17

    .line 834
    filled-new-array {v0}, [Ljava/lang/String;

    .line 835
    .line 836
    .line 837
    move-result-object v19

    .line 838
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 839
    .line 840
    .line 841
    move-result-object v7

    .line 842
    filled-new-array {v7}, [Ljava/lang/String;

    .line 843
    .line 844
    .line 845
    move-result-object v21

    .line 846
    const/16 v23, 0x0

    .line 847
    .line 848
    const-string v24, "sequence_num"

    .line 849
    .line 850
    const-string v18, "event_payloads"

    .line 851
    .line 852
    const-string v20, "event_id = ?"

    .line 853
    .line 854
    const/16 v22, 0x0

    .line 855
    .line 856
    invoke-virtual/range {v17 .. v24}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 857
    .line 858
    .line 859
    move-result-object v7

    .line 860
    :try_start_4
    new-instance v8, Ljava/util/ArrayList;

    .line 861
    .line 862
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 863
    .line 864
    .line 865
    const/4 v9, 0x0

    .line 866
    :goto_10
    invoke-interface {v7}, Landroid/database/Cursor;->moveToNext()Z

    .line 867
    .line 868
    .line 869
    move-result v17

    .line 870
    if-eqz v17, :cond_15

    .line 871
    .line 872
    const/4 v10, 0x0

    .line 873
    invoke-interface {v7, v10}, Landroid/database/Cursor;->getBlob(I)[B

    .line 874
    .line 875
    .line 876
    move-result-object v15

    .line 877
    invoke-virtual {v8, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 878
    .line 879
    .line 880
    array-length v10, v15

    .line 881
    add-int/2addr v9, v10

    .line 882
    const/4 v10, 0x2

    .line 883
    const/4 v15, 0x1

    .line 884
    goto :goto_10

    .line 885
    :cond_15
    new-array v9, v9, [B

    .line 886
    .line 887
    move-object/from16 v19, v0

    .line 888
    .line 889
    const/4 v10, 0x0

    .line 890
    const/4 v15, 0x0

    .line 891
    :goto_11
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 892
    .line 893
    .line 894
    move-result v0

    .line 895
    if-ge v10, v0, :cond_16

    .line 896
    .line 897
    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 898
    .line 899
    .line 900
    move-result-object v0

    .line 901
    check-cast v0, [B

    .line 902
    .line 903
    array-length v1, v0

    .line 904
    move-object/from16 p1, v8

    .line 905
    .line 906
    const/4 v8, 0x0

    .line 907
    invoke-static {v0, v8, v9, v15, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 908
    .line 909
    .line 910
    array-length v0, v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 911
    add-int/2addr v15, v0

    .line 912
    const/4 v0, 0x1

    .line 913
    add-int/2addr v10, v0

    .line 914
    move-object/from16 v1, p0

    .line 915
    .line 916
    move-object/from16 v8, p1

    .line 917
    .line 918
    goto :goto_11

    .line 919
    :cond_16
    const/4 v0, 0x1

    .line 920
    const/4 v8, 0x0

    .line 921
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    .line 922
    .line 923
    .line 924
    invoke-direct {v3, v12, v9}, Lr0/k;-><init>(Lo0/c;[B)V

    .line 925
    .line 926
    .line 927
    iput-object v3, v6, Le1/n;->b:Ljava/lang/Object;

    .line 928
    .line 929
    const/4 v1, 0x6

    .line 930
    :goto_12
    invoke-interface {v2, v1}, Landroid/database/Cursor;->isNull(I)Z

    .line 931
    .line 932
    .line 933
    move-result v3

    .line 934
    if-nez v3, :cond_17

    .line 935
    .line 936
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 937
    .line 938
    .line 939
    move-result v3

    .line 940
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 941
    .line 942
    .line 943
    move-result-object v3

    .line 944
    iput-object v3, v6, Le1/n;->f:Ljava/lang/Object;

    .line 945
    .line 946
    :cond_17
    invoke-virtual {v6}, Le1/n;->i()Lr0/h;

    .line 947
    .line 948
    .line 949
    move-result-object v3

    .line 950
    new-instance v6, Ly0/b;

    .line 951
    .line 952
    move-object v7, v11

    .line 953
    check-cast v7, Lr0/i;

    .line 954
    .line 955
    invoke-direct {v6, v4, v5, v7, v3}, Ly0/b;-><init>(JLr0/i;Lr0/h;)V

    .line 956
    .line 957
    .line 958
    move-object v3, v13

    .line 959
    check-cast v3, Ljava/util/ArrayList;

    .line 960
    .line 961
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 962
    .line 963
    .line 964
    move-object/from16 v1, p0

    .line 965
    .line 966
    move v15, v0

    .line 967
    move-object/from16 v0, v19

    .line 968
    .line 969
    const/4 v10, 0x2

    .line 970
    goto/16 :goto_b

    .line 971
    .line 972
    :catchall_2
    move-exception v0

    .line 973
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    .line 974
    .line 975
    .line 976
    throw v0

    .line 977
    :cond_18
    new-instance v0, Ljava/lang/NullPointerException;

    .line 978
    .line 979
    const-string v1, "Null transportName"

    .line 980
    .line 981
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 982
    .line 983
    .line 984
    throw v0

    .line 985
    :cond_19
    const/4 v0, 0x0

    .line 986
    return-object v0

    .line 987
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public e()Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, LI1/r;->g:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lw0/a;

    .line 4
    .line 5
    iget-object v1, v0, Lw0/a;->d:Ly0/d;

    .line 6
    .line 7
    check-cast v1, Ly0/h;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    iget-object v2, p0, LI1/r;->h:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v2, Lr0/i;

    .line 15
    .line 16
    iget-object v3, p0, LI1/r;->i:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v3, Lr0/h;

    .line 19
    .line 20
    const-string v4, "SQLiteEventStore"

    .line 21
    .line 22
    invoke-static {v4}, La/a;->g0(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    const/4 v5, 0x3

    .line 27
    invoke-static {v4, v5}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    if-eqz v5, :cond_0

    .line 32
    .line 33
    new-instance v5, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    const-string v6, "Storing event with priority="

    .line 36
    .line 37
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    iget-object v6, v2, Lr0/i;->c:Lo0/d;

    .line 41
    .line 42
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v6, ", name="

    .line 46
    .line 47
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    iget-object v6, v3, Lr0/h;->a:Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v6, " for destination "

    .line 56
    .line 57
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    iget-object v6, v2, Lr0/i;->a:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    invoke-static {v4, v5}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 70
    .line 71
    .line 72
    :cond_0
    new-instance v4, LI1/r;

    .line 73
    .line 74
    const/4 v5, 0x3

    .line 75
    invoke-direct {v4, v1, v3, v2, v5}, LI1/r;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1, v4}, Ly0/h;->c(Ly0/f;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    check-cast v1, Ljava/lang/Long;

    .line 83
    .line 84
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    iget-object v0, v0, Lw0/a;->a:Lx0/d;

    .line 88
    .line 89
    const/4 v1, 0x0

    .line 90
    const/4 v3, 0x1

    .line 91
    invoke-virtual {v0, v2, v3, v1}, Lx0/d;->a(Lr0/i;IZ)V

    .line 92
    .line 93
    .line 94
    const/4 v0, 0x0

    .line 95
    return-object v0
.end method
