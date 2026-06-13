.class public final Lr/m;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/util/ArrayList;

.field public final c:Ljava/util/ArrayList;

.field public final d:Ljava/util/ArrayList;

.field public e:Ljava/lang/CharSequence;

.field public f:Ljava/lang/CharSequence;

.field public g:Landroid/app/PendingIntent;

.field public h:Landroidx/core/graphics/drawable/IconCompat;

.field public i:I

.field public j:I

.field public k:Z

.field public l:LP/b;

.field public m:Z

.field public n:Landroid/os/Bundle;

.field public o:I

.field public p:I

.field public q:Ljava/lang/String;

.field public final r:Z

.field public final s:Landroid/app/Notification;

.field public final t:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lr/m;->b:Ljava/util/ArrayList;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lr/m;->c:Ljava/util/ArrayList;

    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lr/m;->d:Ljava/util/ArrayList;

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    iput-boolean v0, p0, Lr/m;->k:Z

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    iput-boolean v1, p0, Lr/m;->m:Z

    .line 30
    .line 31
    iput v1, p0, Lr/m;->o:I

    .line 32
    .line 33
    iput v1, p0, Lr/m;->p:I

    .line 34
    .line 35
    new-instance v2, Landroid/app/Notification;

    .line 36
    .line 37
    invoke-direct {v2}, Landroid/app/Notification;-><init>()V

    .line 38
    .line 39
    .line 40
    iput-object v2, p0, Lr/m;->s:Landroid/app/Notification;

    .line 41
    .line 42
    iput-object p1, p0, Lr/m;->a:Landroid/content/Context;

    .line 43
    .line 44
    iput-object p2, p0, Lr/m;->q:Ljava/lang/String;

    .line 45
    .line 46
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 47
    .line 48
    .line 49
    move-result-wide p1

    .line 50
    iput-wide p1, v2, Landroid/app/Notification;->when:J

    .line 51
    .line 52
    const/4 p1, -0x1

    .line 53
    iput p1, v2, Landroid/app/Notification;->audioStreamType:I

    .line 54
    .line 55
    iput v1, p0, Lr/m;->j:I

    .line 56
    .line 57
    new-instance p1, Ljava/util/ArrayList;

    .line 58
    .line 59
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 60
    .line 61
    .line 62
    iput-object p1, p0, Lr/m;->t:Ljava/util/ArrayList;

    .line 63
    .line 64
    iput-boolean v0, p0, Lr/m;->r:Z

    .line 65
    .line 66
    return-void
.end method

.method public static b(Ljava/lang/String;)Ljava/lang/CharSequence;
    .locals 2

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    return-object p0

    .line 4
    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/16 v1, 0x1400

    .line 9
    .line 10
    if-le v0, v1, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    :cond_1
    return-object p0
.end method


# virtual methods
.method public final a()Landroid/app/Notification;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, LI1/C;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    new-instance v2, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    new-instance v2, Landroid/os/Bundle;

    .line 14
    .line 15
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v2, v1, LI1/C;->i:Ljava/lang/Object;

    .line 19
    .line 20
    iput-object v0, v1, LI1/C;->h:Ljava/lang/Object;

    .line 21
    .line 22
    iget-object v2, v0, Lr/m;->a:Landroid/content/Context;

    .line 23
    .line 24
    iput-object v2, v1, LI1/C;->f:Ljava/lang/Object;

    .line 25
    .line 26
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 27
    .line 28
    const/16 v4, 0x1a

    .line 29
    .line 30
    if-lt v3, v4, :cond_0

    .line 31
    .line 32
    iget-object v3, v0, Lr/m;->q:Ljava/lang/String;

    .line 33
    .line 34
    invoke-static {v2, v3}, Lr/r;->a(Landroid/content/Context;Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    iput-object v3, v1, LI1/C;->g:Ljava/lang/Object;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    new-instance v3, Landroid/app/Notification$Builder;

    .line 42
    .line 43
    iget-object v5, v0, Lr/m;->a:Landroid/content/Context;

    .line 44
    .line 45
    invoke-direct {v3, v5}, Landroid/app/Notification$Builder;-><init>(Landroid/content/Context;)V

    .line 46
    .line 47
    .line 48
    iput-object v3, v1, LI1/C;->g:Ljava/lang/Object;

    .line 49
    .line 50
    :goto_0
    iget-object v3, v0, Lr/m;->s:Landroid/app/Notification;

    .line 51
    .line 52
    iget-object v5, v1, LI1/C;->g:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v5, Landroid/app/Notification$Builder;

    .line 55
    .line 56
    iget-wide v6, v3, Landroid/app/Notification;->when:J

    .line 57
    .line 58
    invoke-virtual {v5, v6, v7}, Landroid/app/Notification$Builder;->setWhen(J)Landroid/app/Notification$Builder;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    iget v6, v3, Landroid/app/Notification;->icon:I

    .line 63
    .line 64
    iget v7, v3, Landroid/app/Notification;->iconLevel:I

    .line 65
    .line 66
    invoke-virtual {v5, v6, v7}, Landroid/app/Notification$Builder;->setSmallIcon(II)Landroid/app/Notification$Builder;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    iget-object v6, v3, Landroid/app/Notification;->contentView:Landroid/widget/RemoteViews;

    .line 71
    .line 72
    invoke-virtual {v5, v6}, Landroid/app/Notification$Builder;->setContent(Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    iget-object v6, v3, Landroid/app/Notification;->tickerText:Ljava/lang/CharSequence;

    .line 77
    .line 78
    const/4 v7, 0x0

    .line 79
    invoke-virtual {v5, v6, v7}, Landroid/app/Notification$Builder;->setTicker(Ljava/lang/CharSequence;Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    iget-object v6, v3, Landroid/app/Notification;->vibrate:[J

    .line 84
    .line 85
    invoke-virtual {v5, v6}, Landroid/app/Notification$Builder;->setVibrate([J)Landroid/app/Notification$Builder;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    iget v6, v3, Landroid/app/Notification;->ledARGB:I

    .line 90
    .line 91
    iget v8, v3, Landroid/app/Notification;->ledOnMS:I

    .line 92
    .line 93
    iget v9, v3, Landroid/app/Notification;->ledOffMS:I

    .line 94
    .line 95
    invoke-virtual {v5, v6, v8, v9}, Landroid/app/Notification$Builder;->setLights(III)Landroid/app/Notification$Builder;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    iget v6, v3, Landroid/app/Notification;->flags:I

    .line 100
    .line 101
    and-int/lit8 v6, v6, 0x2

    .line 102
    .line 103
    const/4 v8, 0x0

    .line 104
    const/4 v9, 0x1

    .line 105
    if-eqz v6, :cond_1

    .line 106
    .line 107
    move v6, v9

    .line 108
    goto :goto_1

    .line 109
    :cond_1
    move v6, v8

    .line 110
    :goto_1
    invoke-virtual {v5, v6}, Landroid/app/Notification$Builder;->setOngoing(Z)Landroid/app/Notification$Builder;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    iget v6, v3, Landroid/app/Notification;->flags:I

    .line 115
    .line 116
    and-int/lit8 v6, v6, 0x8

    .line 117
    .line 118
    if-eqz v6, :cond_2

    .line 119
    .line 120
    move v6, v9

    .line 121
    goto :goto_2

    .line 122
    :cond_2
    move v6, v8

    .line 123
    :goto_2
    invoke-virtual {v5, v6}, Landroid/app/Notification$Builder;->setOnlyAlertOnce(Z)Landroid/app/Notification$Builder;

    .line 124
    .line 125
    .line 126
    move-result-object v5

    .line 127
    iget v6, v3, Landroid/app/Notification;->flags:I

    .line 128
    .line 129
    and-int/lit8 v6, v6, 0x10

    .line 130
    .line 131
    if-eqz v6, :cond_3

    .line 132
    .line 133
    move v6, v9

    .line 134
    goto :goto_3

    .line 135
    :cond_3
    move v6, v8

    .line 136
    :goto_3
    invoke-virtual {v5, v6}, Landroid/app/Notification$Builder;->setAutoCancel(Z)Landroid/app/Notification$Builder;

    .line 137
    .line 138
    .line 139
    move-result-object v5

    .line 140
    iget v6, v3, Landroid/app/Notification;->defaults:I

    .line 141
    .line 142
    invoke-virtual {v5, v6}, Landroid/app/Notification$Builder;->setDefaults(I)Landroid/app/Notification$Builder;

    .line 143
    .line 144
    .line 145
    move-result-object v5

    .line 146
    iget-object v6, v0, Lr/m;->e:Ljava/lang/CharSequence;

    .line 147
    .line 148
    invoke-virtual {v5, v6}, Landroid/app/Notification$Builder;->setContentTitle(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 149
    .line 150
    .line 151
    move-result-object v5

    .line 152
    iget-object v6, v0, Lr/m;->f:Ljava/lang/CharSequence;

    .line 153
    .line 154
    invoke-virtual {v5, v6}, Landroid/app/Notification$Builder;->setContentText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 155
    .line 156
    .line 157
    move-result-object v5

    .line 158
    invoke-virtual {v5, v7}, Landroid/app/Notification$Builder;->setContentInfo(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 159
    .line 160
    .line 161
    move-result-object v5

    .line 162
    iget-object v6, v0, Lr/m;->g:Landroid/app/PendingIntent;

    .line 163
    .line 164
    invoke-virtual {v5, v6}, Landroid/app/Notification$Builder;->setContentIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    .line 165
    .line 166
    .line 167
    move-result-object v5

    .line 168
    iget-object v6, v3, Landroid/app/Notification;->deleteIntent:Landroid/app/PendingIntent;

    .line 169
    .line 170
    invoke-virtual {v5, v6}, Landroid/app/Notification$Builder;->setDeleteIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    .line 171
    .line 172
    .line 173
    move-result-object v5

    .line 174
    iget v6, v3, Landroid/app/Notification;->flags:I

    .line 175
    .line 176
    and-int/lit16 v6, v6, 0x80

    .line 177
    .line 178
    if-eqz v6, :cond_4

    .line 179
    .line 180
    goto :goto_4

    .line 181
    :cond_4
    move v9, v8

    .line 182
    :goto_4
    invoke-virtual {v5, v7, v9}, Landroid/app/Notification$Builder;->setFullScreenIntent(Landroid/app/PendingIntent;Z)Landroid/app/Notification$Builder;

    .line 183
    .line 184
    .line 185
    move-result-object v5

    .line 186
    iget v6, v0, Lr/m;->i:I

    .line 187
    .line 188
    invoke-virtual {v5, v6}, Landroid/app/Notification$Builder;->setNumber(I)Landroid/app/Notification$Builder;

    .line 189
    .line 190
    .line 191
    move-result-object v5

    .line 192
    invoke-virtual {v5, v8, v8, v8}, Landroid/app/Notification$Builder;->setProgress(IIZ)Landroid/app/Notification$Builder;

    .line 193
    .line 194
    .line 195
    iget-object v5, v1, LI1/C;->g:Ljava/lang/Object;

    .line 196
    .line 197
    check-cast v5, Landroid/app/Notification$Builder;

    .line 198
    .line 199
    iget-object v6, v0, Lr/m;->h:Landroidx/core/graphics/drawable/IconCompat;

    .line 200
    .line 201
    if-nez v6, :cond_5

    .line 202
    .line 203
    move-object v2, v7

    .line 204
    goto :goto_5

    .line 205
    :cond_5
    invoke-static {v6, v2}, Lv/b;->c(Landroidx/core/graphics/drawable/IconCompat;Landroid/content/Context;)Landroid/graphics/drawable/Icon;

    .line 206
    .line 207
    .line 208
    move-result-object v2

    .line 209
    :goto_5
    invoke-static {v5, v2}, Lr/p;->b(Landroid/app/Notification$Builder;Landroid/graphics/drawable/Icon;)Landroid/app/Notification$Builder;

    .line 210
    .line 211
    .line 212
    iget-object v2, v1, LI1/C;->g:Ljava/lang/Object;

    .line 213
    .line 214
    check-cast v2, Landroid/app/Notification$Builder;

    .line 215
    .line 216
    invoke-virtual {v2, v7}, Landroid/app/Notification$Builder;->setSubText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    invoke-virtual {v2, v8}, Landroid/app/Notification$Builder;->setUsesChronometer(Z)Landroid/app/Notification$Builder;

    .line 221
    .line 222
    .line 223
    move-result-object v2

    .line 224
    iget v5, v0, Lr/m;->j:I

    .line 225
    .line 226
    invoke-virtual {v2, v5}, Landroid/app/Notification$Builder;->setPriority(I)Landroid/app/Notification$Builder;

    .line 227
    .line 228
    .line 229
    iget-object v2, v0, Lr/m;->b:Ljava/util/ArrayList;

    .line 230
    .line 231
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    :goto_6
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 236
    .line 237
    .line 238
    move-result v5

    .line 239
    const/16 v6, 0x1d

    .line 240
    .line 241
    const/16 v9, 0x1c

    .line 242
    .line 243
    const-string v10, "android.support.allowGeneratedReplies"

    .line 244
    .line 245
    if-eqz v5, :cond_c

    .line 246
    .line 247
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v5

    .line 251
    check-cast v5, Lr/g;

    .line 252
    .line 253
    iget-object v11, v5, Lr/g;->b:Landroidx/core/graphics/drawable/IconCompat;

    .line 254
    .line 255
    if-nez v11, :cond_6

    .line 256
    .line 257
    iget v11, v5, Lr/g;->e:I

    .line 258
    .line 259
    if-eqz v11, :cond_6

    .line 260
    .line 261
    invoke-static {v11}, Landroidx/core/graphics/drawable/IconCompat;->b(I)Landroidx/core/graphics/drawable/IconCompat;

    .line 262
    .line 263
    .line 264
    move-result-object v11

    .line 265
    iput-object v11, v5, Lr/g;->b:Landroidx/core/graphics/drawable/IconCompat;

    .line 266
    .line 267
    :cond_6
    iget-object v11, v5, Lr/g;->b:Landroidx/core/graphics/drawable/IconCompat;

    .line 268
    .line 269
    if-eqz v11, :cond_7

    .line 270
    .line 271
    invoke-static {v11, v7}, Lv/b;->c(Landroidx/core/graphics/drawable/IconCompat;Landroid/content/Context;)Landroid/graphics/drawable/Icon;

    .line 272
    .line 273
    .line 274
    move-result-object v11

    .line 275
    goto :goto_7

    .line 276
    :cond_7
    move-object v11, v7

    .line 277
    :goto_7
    iget-object v12, v5, Lr/g;->f:Ljava/lang/CharSequence;

    .line 278
    .line 279
    iget-object v13, v5, Lr/g;->g:Landroid/app/PendingIntent;

    .line 280
    .line 281
    invoke-static {v11, v12, v13}, Lr/p;->a(Landroid/graphics/drawable/Icon;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)Landroid/app/Notification$Action$Builder;

    .line 282
    .line 283
    .line 284
    move-result-object v11

    .line 285
    iget-object v12, v5, Lr/g;->a:Landroid/os/Bundle;

    .line 286
    .line 287
    if-eqz v12, :cond_8

    .line 288
    .line 289
    new-instance v13, Landroid/os/Bundle;

    .line 290
    .line 291
    invoke-direct {v13, v12}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 292
    .line 293
    .line 294
    goto :goto_8

    .line 295
    :cond_8
    new-instance v13, Landroid/os/Bundle;

    .line 296
    .line 297
    invoke-direct {v13}, Landroid/os/Bundle;-><init>()V

    .line 298
    .line 299
    .line 300
    :goto_8
    iget-boolean v12, v5, Lr/g;->c:Z

    .line 301
    .line 302
    invoke-virtual {v13, v10, v12}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 303
    .line 304
    .line 305
    sget v10, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 306
    .line 307
    invoke-static {v11, v12}, Lr/q;->a(Landroid/app/Notification$Action$Builder;Z)Landroid/app/Notification$Action$Builder;

    .line 308
    .line 309
    .line 310
    const-string v12, "android.support.action.semanticAction"

    .line 311
    .line 312
    invoke-virtual {v13, v12, v8}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 313
    .line 314
    .line 315
    if-lt v10, v9, :cond_9

    .line 316
    .line 317
    invoke-static {v11, v8}, Lr/s;->b(Landroid/app/Notification$Action$Builder;I)Landroid/app/Notification$Action$Builder;

    .line 318
    .line 319
    .line 320
    :cond_9
    if-lt v10, v6, :cond_a

    .line 321
    .line 322
    invoke-static {v11, v8}, Lr/t;->c(Landroid/app/Notification$Action$Builder;Z)Landroid/app/Notification$Action$Builder;

    .line 323
    .line 324
    .line 325
    :cond_a
    const/16 v6, 0x1f

    .line 326
    .line 327
    if-lt v10, v6, :cond_b

    .line 328
    .line 329
    invoke-static {v11, v8}, Lr/u;->a(Landroid/app/Notification$Action$Builder;Z)Landroid/app/Notification$Action$Builder;

    .line 330
    .line 331
    .line 332
    :cond_b
    const-string v6, "android.support.action.showsUserInterface"

    .line 333
    .line 334
    iget-boolean v5, v5, Lr/g;->d:Z

    .line 335
    .line 336
    invoke-virtual {v13, v6, v5}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 337
    .line 338
    .line 339
    invoke-static {v11, v13}, Lr/n;->b(Landroid/app/Notification$Action$Builder;Landroid/os/Bundle;)Landroid/app/Notification$Action$Builder;

    .line 340
    .line 341
    .line 342
    iget-object v5, v1, LI1/C;->g:Ljava/lang/Object;

    .line 343
    .line 344
    check-cast v5, Landroid/app/Notification$Builder;

    .line 345
    .line 346
    invoke-static {v11}, Lr/n;->d(Landroid/app/Notification$Action$Builder;)Landroid/app/Notification$Action;

    .line 347
    .line 348
    .line 349
    move-result-object v6

    .line 350
    invoke-static {v5, v6}, Lr/n;->a(Landroid/app/Notification$Builder;Landroid/app/Notification$Action;)Landroid/app/Notification$Builder;

    .line 351
    .line 352
    .line 353
    goto :goto_6

    .line 354
    :cond_c
    iget-object v2, v0, Lr/m;->n:Landroid/os/Bundle;

    .line 355
    .line 356
    if-eqz v2, :cond_d

    .line 357
    .line 358
    iget-object v5, v1, LI1/C;->i:Ljava/lang/Object;

    .line 359
    .line 360
    check-cast v5, Landroid/os/Bundle;

    .line 361
    .line 362
    invoke-virtual {v5, v2}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 363
    .line 364
    .line 365
    :cond_d
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 366
    .line 367
    iget-object v5, v1, LI1/C;->g:Ljava/lang/Object;

    .line 368
    .line 369
    check-cast v5, Landroid/app/Notification$Builder;

    .line 370
    .line 371
    iget-boolean v11, v0, Lr/m;->k:Z

    .line 372
    .line 373
    invoke-virtual {v5, v11}, Landroid/app/Notification$Builder;->setShowWhen(Z)Landroid/app/Notification$Builder;

    .line 374
    .line 375
    .line 376
    iget-object v5, v1, LI1/C;->g:Ljava/lang/Object;

    .line 377
    .line 378
    check-cast v5, Landroid/app/Notification$Builder;

    .line 379
    .line 380
    iget-boolean v11, v0, Lr/m;->m:Z

    .line 381
    .line 382
    invoke-static {v5, v11}, Lr/n;->i(Landroid/app/Notification$Builder;Z)Landroid/app/Notification$Builder;

    .line 383
    .line 384
    .line 385
    iget-object v5, v1, LI1/C;->g:Ljava/lang/Object;

    .line 386
    .line 387
    check-cast v5, Landroid/app/Notification$Builder;

    .line 388
    .line 389
    invoke-static {v5, v7}, Lr/n;->g(Landroid/app/Notification$Builder;Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 390
    .line 391
    .line 392
    iget-object v5, v1, LI1/C;->g:Ljava/lang/Object;

    .line 393
    .line 394
    check-cast v5, Landroid/app/Notification$Builder;

    .line 395
    .line 396
    invoke-static {v5, v7}, Lr/n;->j(Landroid/app/Notification$Builder;Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 397
    .line 398
    .line 399
    iget-object v5, v1, LI1/C;->g:Ljava/lang/Object;

    .line 400
    .line 401
    check-cast v5, Landroid/app/Notification$Builder;

    .line 402
    .line 403
    invoke-static {v5, v8}, Lr/n;->h(Landroid/app/Notification$Builder;Z)Landroid/app/Notification$Builder;

    .line 404
    .line 405
    .line 406
    iget-object v5, v1, LI1/C;->g:Ljava/lang/Object;

    .line 407
    .line 408
    check-cast v5, Landroid/app/Notification$Builder;

    .line 409
    .line 410
    invoke-static {v5, v7}, Lr/o;->b(Landroid/app/Notification$Builder;Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 411
    .line 412
    .line 413
    iget-object v5, v1, LI1/C;->g:Ljava/lang/Object;

    .line 414
    .line 415
    check-cast v5, Landroid/app/Notification$Builder;

    .line 416
    .line 417
    iget v11, v0, Lr/m;->o:I

    .line 418
    .line 419
    invoke-static {v5, v11}, Lr/o;->c(Landroid/app/Notification$Builder;I)Landroid/app/Notification$Builder;

    .line 420
    .line 421
    .line 422
    iget-object v5, v1, LI1/C;->g:Ljava/lang/Object;

    .line 423
    .line 424
    check-cast v5, Landroid/app/Notification$Builder;

    .line 425
    .line 426
    iget v11, v0, Lr/m;->p:I

    .line 427
    .line 428
    invoke-static {v5, v11}, Lr/o;->f(Landroid/app/Notification$Builder;I)Landroid/app/Notification$Builder;

    .line 429
    .line 430
    .line 431
    iget-object v5, v1, LI1/C;->g:Ljava/lang/Object;

    .line 432
    .line 433
    check-cast v5, Landroid/app/Notification$Builder;

    .line 434
    .line 435
    invoke-static {v5, v7}, Lr/o;->d(Landroid/app/Notification$Builder;Landroid/app/Notification;)Landroid/app/Notification$Builder;

    .line 436
    .line 437
    .line 438
    iget-object v5, v1, LI1/C;->g:Ljava/lang/Object;

    .line 439
    .line 440
    check-cast v5, Landroid/app/Notification$Builder;

    .line 441
    .line 442
    iget-object v11, v3, Landroid/app/Notification;->sound:Landroid/net/Uri;

    .line 443
    .line 444
    iget-object v3, v3, Landroid/app/Notification;->audioAttributes:Landroid/media/AudioAttributes;

    .line 445
    .line 446
    invoke-static {v5, v11, v3}, Lr/o;->e(Landroid/app/Notification$Builder;Landroid/net/Uri;Ljava/lang/Object;)Landroid/app/Notification$Builder;

    .line 447
    .line 448
    .line 449
    iget-object v3, v0, Lr/m;->t:Ljava/util/ArrayList;

    .line 450
    .line 451
    iget-object v5, v0, Lr/m;->c:Ljava/util/ArrayList;

    .line 452
    .line 453
    if-ge v2, v9, :cond_12

    .line 454
    .line 455
    if-nez v5, :cond_e

    .line 456
    .line 457
    move-object v2, v7

    .line 458
    goto :goto_9

    .line 459
    :cond_e
    new-instance v2, Ljava/util/ArrayList;

    .line 460
    .line 461
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 462
    .line 463
    .line 464
    move-result v11

    .line 465
    invoke-direct {v2, v11}, Ljava/util/ArrayList;-><init>(I)V

    .line 466
    .line 467
    .line 468
    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 469
    .line 470
    .line 471
    move-result-object v11

    .line 472
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 473
    .line 474
    .line 475
    move-result v12

    .line 476
    if-nez v12, :cond_11

    .line 477
    .line 478
    :goto_9
    if-nez v2, :cond_f

    .line 479
    .line 480
    goto :goto_a

    .line 481
    :cond_f
    if-nez v3, :cond_10

    .line 482
    .line 483
    move-object v3, v2

    .line 484
    goto :goto_a

    .line 485
    :cond_10
    new-instance v11, Lo/c;

    .line 486
    .line 487
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 488
    .line 489
    .line 490
    move-result v12

    .line 491
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 492
    .line 493
    .line 494
    move-result v13

    .line 495
    add-int/2addr v13, v12

    .line 496
    invoke-direct {v11, v13}, Lo/c;-><init>(I)V

    .line 497
    .line 498
    .line 499
    invoke-virtual {v11, v2}, Lo/c;->addAll(Ljava/util/Collection;)Z

    .line 500
    .line 501
    .line 502
    invoke-virtual {v11, v3}, Lo/c;->addAll(Ljava/util/Collection;)Z

    .line 503
    .line 504
    .line 505
    new-instance v3, Ljava/util/ArrayList;

    .line 506
    .line 507
    invoke-direct {v3, v11}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 508
    .line 509
    .line 510
    goto :goto_a

    .line 511
    :cond_11
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 512
    .line 513
    .line 514
    move-result-object v1

    .line 515
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 516
    .line 517
    .line 518
    new-instance v1, Ljava/lang/ClassCastException;

    .line 519
    .line 520
    invoke-direct {v1}, Ljava/lang/ClassCastException;-><init>()V

    .line 521
    .line 522
    .line 523
    throw v1

    .line 524
    :cond_12
    :goto_a
    if-eqz v3, :cond_13

    .line 525
    .line 526
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 527
    .line 528
    .line 529
    move-result v2

    .line 530
    if-nez v2, :cond_13

    .line 531
    .line 532
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 533
    .line 534
    .line 535
    move-result-object v2

    .line 536
    :goto_b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 537
    .line 538
    .line 539
    move-result v3

    .line 540
    if-eqz v3, :cond_13

    .line 541
    .line 542
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 543
    .line 544
    .line 545
    move-result-object v3

    .line 546
    check-cast v3, Ljava/lang/String;

    .line 547
    .line 548
    iget-object v11, v1, LI1/C;->g:Ljava/lang/Object;

    .line 549
    .line 550
    check-cast v11, Landroid/app/Notification$Builder;

    .line 551
    .line 552
    invoke-static {v11, v3}, Lr/o;->a(Landroid/app/Notification$Builder;Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 553
    .line 554
    .line 555
    goto :goto_b

    .line 556
    :cond_13
    iget-object v2, v0, Lr/m;->d:Ljava/util/ArrayList;

    .line 557
    .line 558
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 559
    .line 560
    .line 561
    move-result v3

    .line 562
    if-lez v3, :cond_1b

    .line 563
    .line 564
    iget-object v3, v0, Lr/m;->n:Landroid/os/Bundle;

    .line 565
    .line 566
    if-nez v3, :cond_14

    .line 567
    .line 568
    new-instance v3, Landroid/os/Bundle;

    .line 569
    .line 570
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 571
    .line 572
    .line 573
    iput-object v3, v0, Lr/m;->n:Landroid/os/Bundle;

    .line 574
    .line 575
    :cond_14
    iget-object v3, v0, Lr/m;->n:Landroid/os/Bundle;

    .line 576
    .line 577
    const-string v11, "android.car.EXTENSIONS"

    .line 578
    .line 579
    invoke-virtual {v3, v11}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 580
    .line 581
    .line 582
    move-result-object v3

    .line 583
    if-nez v3, :cond_15

    .line 584
    .line 585
    new-instance v3, Landroid/os/Bundle;

    .line 586
    .line 587
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 588
    .line 589
    .line 590
    :cond_15
    new-instance v12, Landroid/os/Bundle;

    .line 591
    .line 592
    invoke-direct {v12, v3}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 593
    .line 594
    .line 595
    new-instance v13, Landroid/os/Bundle;

    .line 596
    .line 597
    invoke-direct {v13}, Landroid/os/Bundle;-><init>()V

    .line 598
    .line 599
    .line 600
    move v14, v8

    .line 601
    :goto_c
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 602
    .line 603
    .line 604
    move-result v15

    .line 605
    if-ge v14, v15, :cond_19

    .line 606
    .line 607
    invoke-static {v14}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 608
    .line 609
    .line 610
    move-result-object v15

    .line 611
    invoke-virtual {v2, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 612
    .line 613
    .line 614
    move-result-object v16

    .line 615
    move-object/from16 v6, v16

    .line 616
    .line 617
    check-cast v6, Lr/g;

    .line 618
    .line 619
    new-instance v9, Landroid/os/Bundle;

    .line 620
    .line 621
    invoke-direct {v9}, Landroid/os/Bundle;-><init>()V

    .line 622
    .line 623
    .line 624
    iget-object v4, v6, Lr/g;->b:Landroidx/core/graphics/drawable/IconCompat;

    .line 625
    .line 626
    if-nez v4, :cond_16

    .line 627
    .line 628
    iget v4, v6, Lr/g;->e:I

    .line 629
    .line 630
    if-eqz v4, :cond_16

    .line 631
    .line 632
    invoke-static {v4}, Landroidx/core/graphics/drawable/IconCompat;->b(I)Landroidx/core/graphics/drawable/IconCompat;

    .line 633
    .line 634
    .line 635
    move-result-object v4

    .line 636
    iput-object v4, v6, Lr/g;->b:Landroidx/core/graphics/drawable/IconCompat;

    .line 637
    .line 638
    :cond_16
    iget-object v4, v6, Lr/g;->b:Landroidx/core/graphics/drawable/IconCompat;

    .line 639
    .line 640
    if-eqz v4, :cond_17

    .line 641
    .line 642
    invoke-virtual {v4}, Landroidx/core/graphics/drawable/IconCompat;->c()I

    .line 643
    .line 644
    .line 645
    move-result v4

    .line 646
    goto :goto_d

    .line 647
    :cond_17
    move v4, v8

    .line 648
    :goto_d
    const-string v8, "icon"

    .line 649
    .line 650
    invoke-virtual {v9, v8, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 651
    .line 652
    .line 653
    const-string v4, "title"

    .line 654
    .line 655
    iget-object v8, v6, Lr/g;->f:Ljava/lang/CharSequence;

    .line 656
    .line 657
    invoke-virtual {v9, v4, v8}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 658
    .line 659
    .line 660
    const-string v4, "actionIntent"

    .line 661
    .line 662
    iget-object v8, v6, Lr/g;->g:Landroid/app/PendingIntent;

    .line 663
    .line 664
    invoke-virtual {v9, v4, v8}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 665
    .line 666
    .line 667
    iget-object v4, v6, Lr/g;->a:Landroid/os/Bundle;

    .line 668
    .line 669
    if-eqz v4, :cond_18

    .line 670
    .line 671
    new-instance v8, Landroid/os/Bundle;

    .line 672
    .line 673
    invoke-direct {v8, v4}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 674
    .line 675
    .line 676
    goto :goto_e

    .line 677
    :cond_18
    new-instance v8, Landroid/os/Bundle;

    .line 678
    .line 679
    invoke-direct {v8}, Landroid/os/Bundle;-><init>()V

    .line 680
    .line 681
    .line 682
    :goto_e
    iget-boolean v4, v6, Lr/g;->c:Z

    .line 683
    .line 684
    invoke-virtual {v8, v10, v4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 685
    .line 686
    .line 687
    const-string v4, "extras"

    .line 688
    .line 689
    invoke-virtual {v9, v4, v8}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 690
    .line 691
    .line 692
    const-string v4, "remoteInputs"

    .line 693
    .line 694
    invoke-virtual {v9, v4, v7}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    .line 695
    .line 696
    .line 697
    const-string v4, "showsUserInterface"

    .line 698
    .line 699
    iget-boolean v6, v6, Lr/g;->d:Z

    .line 700
    .line 701
    invoke-virtual {v9, v4, v6}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 702
    .line 703
    .line 704
    const-string v4, "semanticAction"

    .line 705
    .line 706
    const/4 v6, 0x0

    .line 707
    invoke-virtual {v9, v4, v6}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 708
    .line 709
    .line 710
    invoke-virtual {v13, v15, v9}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 711
    .line 712
    .line 713
    add-int/lit8 v14, v14, 0x1

    .line 714
    .line 715
    const/16 v4, 0x1a

    .line 716
    .line 717
    const/16 v6, 0x1d

    .line 718
    .line 719
    const/4 v8, 0x0

    .line 720
    const/16 v9, 0x1c

    .line 721
    .line 722
    goto :goto_c

    .line 723
    :cond_19
    const-string v2, "invisible_actions"

    .line 724
    .line 725
    invoke-virtual {v3, v2, v13}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 726
    .line 727
    .line 728
    invoke-virtual {v12, v2, v13}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 729
    .line 730
    .line 731
    iget-object v2, v0, Lr/m;->n:Landroid/os/Bundle;

    .line 732
    .line 733
    if-nez v2, :cond_1a

    .line 734
    .line 735
    new-instance v2, Landroid/os/Bundle;

    .line 736
    .line 737
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 738
    .line 739
    .line 740
    iput-object v2, v0, Lr/m;->n:Landroid/os/Bundle;

    .line 741
    .line 742
    :cond_1a
    iget-object v2, v0, Lr/m;->n:Landroid/os/Bundle;

    .line 743
    .line 744
    invoke-virtual {v2, v11, v3}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 745
    .line 746
    .line 747
    iget-object v2, v1, LI1/C;->i:Ljava/lang/Object;

    .line 748
    .line 749
    check-cast v2, Landroid/os/Bundle;

    .line 750
    .line 751
    invoke-virtual {v2, v11, v12}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 752
    .line 753
    .line 754
    :cond_1b
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 755
    .line 756
    iget-object v3, v1, LI1/C;->g:Ljava/lang/Object;

    .line 757
    .line 758
    check-cast v3, Landroid/app/Notification$Builder;

    .line 759
    .line 760
    iget-object v4, v0, Lr/m;->n:Landroid/os/Bundle;

    .line 761
    .line 762
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setExtras(Landroid/os/Bundle;)Landroid/app/Notification$Builder;

    .line 763
    .line 764
    .line 765
    iget-object v3, v1, LI1/C;->g:Ljava/lang/Object;

    .line 766
    .line 767
    check-cast v3, Landroid/app/Notification$Builder;

    .line 768
    .line 769
    invoke-static {v3, v7}, Lr/q;->e(Landroid/app/Notification$Builder;[Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 770
    .line 771
    .line 772
    const/16 v3, 0x1a

    .line 773
    .line 774
    if-lt v2, v3, :cond_1c

    .line 775
    .line 776
    iget-object v3, v1, LI1/C;->g:Ljava/lang/Object;

    .line 777
    .line 778
    check-cast v3, Landroid/app/Notification$Builder;

    .line 779
    .line 780
    const/4 v4, 0x0

    .line 781
    invoke-static {v3, v4}, Lr/r;->b(Landroid/app/Notification$Builder;I)Landroid/app/Notification$Builder;

    .line 782
    .line 783
    .line 784
    iget-object v3, v1, LI1/C;->g:Ljava/lang/Object;

    .line 785
    .line 786
    check-cast v3, Landroid/app/Notification$Builder;

    .line 787
    .line 788
    invoke-static {v3, v7}, Lr/r;->e(Landroid/app/Notification$Builder;Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    .line 789
    .line 790
    .line 791
    iget-object v3, v1, LI1/C;->g:Ljava/lang/Object;

    .line 792
    .line 793
    check-cast v3, Landroid/app/Notification$Builder;

    .line 794
    .line 795
    invoke-static {v3, v7}, Lr/r;->f(Landroid/app/Notification$Builder;Ljava/lang/String;)Landroid/app/Notification$Builder;

    .line 796
    .line 797
    .line 798
    iget-object v3, v1, LI1/C;->g:Ljava/lang/Object;

    .line 799
    .line 800
    check-cast v3, Landroid/app/Notification$Builder;

    .line 801
    .line 802
    const-wide/16 v8, 0x0

    .line 803
    .line 804
    invoke-static {v3, v8, v9}, Lr/r;->g(Landroid/app/Notification$Builder;J)Landroid/app/Notification$Builder;

    .line 805
    .line 806
    .line 807
    iget-object v3, v1, LI1/C;->g:Ljava/lang/Object;

    .line 808
    .line 809
    check-cast v3, Landroid/app/Notification$Builder;

    .line 810
    .line 811
    const/4 v4, 0x0

    .line 812
    invoke-static {v3, v4}, Lr/r;->d(Landroid/app/Notification$Builder;I)Landroid/app/Notification$Builder;

    .line 813
    .line 814
    .line 815
    iget-object v3, v0, Lr/m;->q:Ljava/lang/String;

    .line 816
    .line 817
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 818
    .line 819
    .line 820
    move-result v3

    .line 821
    if-nez v3, :cond_1c

    .line 822
    .line 823
    iget-object v3, v1, LI1/C;->g:Ljava/lang/Object;

    .line 824
    .line 825
    check-cast v3, Landroid/app/Notification$Builder;

    .line 826
    .line 827
    invoke-virtual {v3, v7}, Landroid/app/Notification$Builder;->setSound(Landroid/net/Uri;)Landroid/app/Notification$Builder;

    .line 828
    .line 829
    .line 830
    move-result-object v3

    .line 831
    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setDefaults(I)Landroid/app/Notification$Builder;

    .line 832
    .line 833
    .line 834
    move-result-object v3

    .line 835
    invoke-virtual {v3, v4, v4, v4}, Landroid/app/Notification$Builder;->setLights(III)Landroid/app/Notification$Builder;

    .line 836
    .line 837
    .line 838
    move-result-object v3

    .line 839
    invoke-virtual {v3, v7}, Landroid/app/Notification$Builder;->setVibrate([J)Landroid/app/Notification$Builder;

    .line 840
    .line 841
    .line 842
    :cond_1c
    const/16 v3, 0x1c

    .line 843
    .line 844
    if-lt v2, v3, :cond_1d

    .line 845
    .line 846
    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 847
    .line 848
    .line 849
    move-result-object v3

    .line 850
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 851
    .line 852
    .line 853
    move-result v4

    .line 854
    if-nez v4, :cond_1e

    .line 855
    .line 856
    :cond_1d
    const/16 v3, 0x1d

    .line 857
    .line 858
    goto :goto_f

    .line 859
    :cond_1e
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 860
    .line 861
    .line 862
    move-result-object v1

    .line 863
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 864
    .line 865
    .line 866
    new-instance v1, Ljava/lang/ClassCastException;

    .line 867
    .line 868
    invoke-direct {v1}, Ljava/lang/ClassCastException;-><init>()V

    .line 869
    .line 870
    .line 871
    throw v1

    .line 872
    :goto_f
    if-lt v2, v3, :cond_1f

    .line 873
    .line 874
    iget-object v2, v1, LI1/C;->g:Ljava/lang/Object;

    .line 875
    .line 876
    check-cast v2, Landroid/app/Notification$Builder;

    .line 877
    .line 878
    iget-boolean v3, v0, Lr/m;->r:Z

    .line 879
    .line 880
    invoke-static {v2, v3}, Lr/t;->a(Landroid/app/Notification$Builder;Z)Landroid/app/Notification$Builder;

    .line 881
    .line 882
    .line 883
    iget-object v2, v1, LI1/C;->g:Ljava/lang/Object;

    .line 884
    .line 885
    check-cast v2, Landroid/app/Notification$Builder;

    .line 886
    .line 887
    invoke-static {v2, v7}, Lr/t;->b(Landroid/app/Notification$Builder;Landroid/app/Notification$BubbleMetadata;)Landroid/app/Notification$Builder;

    .line 888
    .line 889
    .line 890
    :cond_1f
    iget-object v2, v1, LI1/C;->h:Ljava/lang/Object;

    .line 891
    .line 892
    check-cast v2, Lr/m;

    .line 893
    .line 894
    iget-object v3, v2, Lr/m;->l:LP/b;

    .line 895
    .line 896
    if-eqz v3, :cond_20

    .line 897
    .line 898
    invoke-virtual {v3, v1}, LP/b;->a(LI1/C;)V

    .line 899
    .line 900
    .line 901
    :cond_20
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 902
    .line 903
    const/16 v5, 0x1a

    .line 904
    .line 905
    iget-object v1, v1, LI1/C;->g:Ljava/lang/Object;

    .line 906
    .line 907
    check-cast v1, Landroid/app/Notification$Builder;

    .line 908
    .line 909
    if-lt v4, v5, :cond_21

    .line 910
    .line 911
    invoke-virtual {v1}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 912
    .line 913
    .line 914
    move-result-object v1

    .line 915
    goto :goto_10

    .line 916
    :cond_21
    invoke-virtual {v1}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 917
    .line 918
    .line 919
    move-result-object v1

    .line 920
    :goto_10
    if-eqz v3, :cond_22

    .line 921
    .line 922
    iget-object v2, v2, Lr/m;->l:LP/b;

    .line 923
    .line 924
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 925
    .line 926
    .line 927
    :cond_22
    if-eqz v3, :cond_23

    .line 928
    .line 929
    iget-object v2, v1, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    .line 930
    .line 931
    if-eqz v2, :cond_23

    .line 932
    .line 933
    invoke-virtual {v3}, LP/b;->d()Ljava/lang/String;

    .line 934
    .line 935
    .line 936
    move-result-object v3

    .line 937
    const-string v4, "androidx.core.app.extra.COMPAT_TEMPLATE"

    .line 938
    .line 939
    invoke-virtual {v2, v4, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 940
    .line 941
    .line 942
    :cond_23
    return-object v1
.end method

.method public final c(Landroid/graphics/Bitmap;)V
    .locals 7

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    goto :goto_1

    .line 5
    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    .line 7
    const/16 v1, 0x1b

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-lt v0, v1, :cond_1

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_1
    iget-object v0, p0, Lr/m;->a:Landroid/content/Context;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const v1, 0x7f060056

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    const v3, 0x7f060055

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-gt v3, v1, :cond_2

    .line 38
    .line 39
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-gt v3, v0, :cond_2

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    int-to-double v3, v1

    .line 47
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    int-to-double v5, v1

    .line 56
    div-double/2addr v3, v5

    .line 57
    int-to-double v0, v0

    .line 58
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    invoke-static {v2, v5}, Ljava/lang/Math;->max(II)I

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    int-to-double v5, v5

    .line 67
    div-double/2addr v0, v5

    .line 68
    invoke-static {v3, v4, v0, v1}, Ljava/lang/Math;->min(DD)D

    .line 69
    .line 70
    .line 71
    move-result-wide v0

    .line 72
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    int-to-double v3, v3

    .line 77
    mul-double/2addr v3, v0

    .line 78
    invoke-static {v3, v4}, Ljava/lang/Math;->ceil(D)D

    .line 79
    .line 80
    .line 81
    move-result-wide v3

    .line 82
    double-to-int v3, v3

    .line 83
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 84
    .line 85
    .line 86
    move-result v4

    .line 87
    int-to-double v4, v4

    .line 88
    mul-double/2addr v4, v0

    .line 89
    invoke-static {v4, v5}, Ljava/lang/Math;->ceil(D)D

    .line 90
    .line 91
    .line 92
    move-result-wide v0

    .line 93
    double-to-int v0, v0

    .line 94
    invoke-static {p1, v3, v0, v2}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    :goto_0
    sget-object v0, Landroidx/core/graphics/drawable/IconCompat;->k:Landroid/graphics/PorterDuff$Mode;

    .line 99
    .line 100
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    .line 102
    .line 103
    new-instance v0, Landroidx/core/graphics/drawable/IconCompat;

    .line 104
    .line 105
    invoke-direct {v0, v2}, Landroidx/core/graphics/drawable/IconCompat;-><init>(I)V

    .line 106
    .line 107
    .line 108
    iput-object p1, v0, Landroidx/core/graphics/drawable/IconCompat;->b:Ljava/lang/Object;

    .line 109
    .line 110
    move-object p1, v0

    .line 111
    :goto_1
    iput-object p1, p0, Lr/m;->h:Landroidx/core/graphics/drawable/IconCompat;

    .line 112
    .line 113
    return-void
.end method

.method public final d(LP/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lr/m;->l:LP/b;

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, Lr/m;->l:LP/b;

    .line 6
    .line 7
    iget-object v0, p1, LP/b;->a:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Lr/m;

    .line 10
    .line 11
    if-eq v0, p0, :cond_0

    .line 12
    .line 13
    iput-object p0, p1, LP/b;->a:Ljava/lang/Object;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lr/m;->d(LP/b;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method
