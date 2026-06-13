.class public final Lk/s;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/widget/TextView;

.field public b:LU/e;

.field public c:LU/e;

.field public d:LU/e;

.field public e:LU/e;

.field public f:LU/e;

.field public g:LU/e;

.field public h:LU/e;

.field public final i:Lk/u;

.field public j:I

.field public k:I

.field public l:Landroid/graphics/Typeface;

.field public m:Z


# direct methods
.method public constructor <init>(Landroid/widget/TextView;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lk/s;->j:I

    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    iput v0, p0, Lk/s;->k:I

    .line 9
    .line 10
    iput-object p1, p0, Lk/s;->a:Landroid/widget/TextView;

    .line 11
    .line 12
    new-instance v0, Lk/u;

    .line 13
    .line 14
    invoke-direct {v0, p1}, Lk/u;-><init>(Landroid/widget/TextView;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lk/s;->i:Lk/u;

    .line 18
    .line 19
    return-void
.end method

.method public static c(Landroid/content/Context;Lk/o;I)LU/e;
    .locals 1

    .line 1
    monitor-enter p1

    .line 2
    :try_start_0
    iget-object v0, p1, Lk/o;->a:Lk/N;

    .line 3
    .line 4
    invoke-virtual {v0, p0, p2}, Lk/N;->f(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 5
    .line 6
    .line 7
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit p1

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    new-instance p1, LU/e;

    .line 12
    .line 13
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    const/4 p2, 0x1

    .line 17
    iput-boolean p2, p1, LU/e;->b:Z

    .line 18
    .line 19
    iput-object p0, p1, LU/e;->c:Ljava/lang/Object;

    .line 20
    .line 21
    return-object p1

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return-object p0

    .line 24
    :catchall_0
    move-exception p0

    .line 25
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    throw p0
.end method


# virtual methods
.method public final a(Landroid/graphics/drawable/Drawable;LU/e;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lk/s;->a:Landroid/widget/TextView;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getDrawableState()[I

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {p1, p2, v0}, Lk/o;->c(Landroid/graphics/drawable/Drawable;LU/e;[I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final b()V
    .locals 6

    .line 1
    iget-object v0, p0, Lk/s;->b:LU/e;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    iget-object v3, p0, Lk/s;->a:Landroid/widget/TextView;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lk/s;->c:LU/e;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lk/s;->d:LU/e;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lk/s;->e:LU/e;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    :cond_0
    invoke-virtual {v3}, Landroid/widget/TextView;->getCompoundDrawables()[Landroid/graphics/drawable/Drawable;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    aget-object v4, v0, v2

    .line 26
    .line 27
    iget-object v5, p0, Lk/s;->b:LU/e;

    .line 28
    .line 29
    invoke-virtual {p0, v4, v5}, Lk/s;->a(Landroid/graphics/drawable/Drawable;LU/e;)V

    .line 30
    .line 31
    .line 32
    const/4 v4, 0x1

    .line 33
    aget-object v4, v0, v4

    .line 34
    .line 35
    iget-object v5, p0, Lk/s;->c:LU/e;

    .line 36
    .line 37
    invoke-virtual {p0, v4, v5}, Lk/s;->a(Landroid/graphics/drawable/Drawable;LU/e;)V

    .line 38
    .line 39
    .line 40
    aget-object v4, v0, v1

    .line 41
    .line 42
    iget-object v5, p0, Lk/s;->d:LU/e;

    .line 43
    .line 44
    invoke-virtual {p0, v4, v5}, Lk/s;->a(Landroid/graphics/drawable/Drawable;LU/e;)V

    .line 45
    .line 46
    .line 47
    const/4 v4, 0x3

    .line 48
    aget-object v0, v0, v4

    .line 49
    .line 50
    iget-object v4, p0, Lk/s;->e:LU/e;

    .line 51
    .line 52
    invoke-virtual {p0, v0, v4}, Lk/s;->a(Landroid/graphics/drawable/Drawable;LU/e;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    iget-object v0, p0, Lk/s;->f:LU/e;

    .line 56
    .line 57
    if-nez v0, :cond_2

    .line 58
    .line 59
    iget-object v0, p0, Lk/s;->g:LU/e;

    .line 60
    .line 61
    if-eqz v0, :cond_3

    .line 62
    .line 63
    :cond_2
    invoke-virtual {v3}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    aget-object v2, v0, v2

    .line 68
    .line 69
    iget-object v3, p0, Lk/s;->f:LU/e;

    .line 70
    .line 71
    invoke-virtual {p0, v2, v3}, Lk/s;->a(Landroid/graphics/drawable/Drawable;LU/e;)V

    .line 72
    .line 73
    .line 74
    aget-object v0, v0, v1

    .line 75
    .line 76
    iget-object v1, p0, Lk/s;->g:LU/e;

    .line 77
    .line 78
    invoke-virtual {p0, v0, v1}, Lk/s;->a(Landroid/graphics/drawable/Drawable;LU/e;)V

    .line 79
    .line 80
    .line 81
    :cond_3
    return-void
.end method

.method public final d(Landroid/util/AttributeSet;I)V
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    iget-object v4, v1, Lk/s;->a:Landroid/widget/TextView;

    .line 9
    .line 10
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v5

    .line 14
    sget-object v6, Lk/o;->b:Landroid/graphics/PorterDuff$Mode;

    .line 15
    .line 16
    const-class v6, Lk/o;

    .line 17
    .line 18
    monitor-enter v6

    .line 19
    :try_start_0
    sget-object v7, Lk/o;->c:Lk/o;

    .line 20
    .line 21
    if-nez v7, :cond_0

    .line 22
    .line 23
    invoke-static {}, Lk/o;->b()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception v0

    .line 28
    goto/16 :goto_2a

    .line 29
    .line 30
    :cond_0
    :goto_0
    sget-object v7, Lk/o;->c:Lk/o;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    .line 32
    monitor-exit v6

    .line 33
    sget-object v6, Lf/a;->f:[I

    .line 34
    .line 35
    invoke-static {v5, v0, v6, v2}, LC0/d;->I(Landroid/content/Context;Landroid/util/AttributeSet;[II)LC0/d;

    .line 36
    .line 37
    .line 38
    move-result-object v6

    .line 39
    iget-object v8, v6, LC0/d;->g:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v8, Landroid/content/res/TypedArray;

    .line 42
    .line 43
    const/4 v9, 0x0

    .line 44
    const/4 v10, -0x1

    .line 45
    invoke-virtual {v8, v9, v10}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 46
    .line 47
    .line 48
    move-result v11

    .line 49
    const/4 v12, 0x3

    .line 50
    invoke-virtual {v8, v12}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 51
    .line 52
    .line 53
    move-result v13

    .line 54
    if-eqz v13, :cond_1

    .line 55
    .line 56
    invoke-virtual {v8, v12, v9}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 57
    .line 58
    .line 59
    move-result v13

    .line 60
    invoke-static {v5, v7, v13}, Lk/s;->c(Landroid/content/Context;Lk/o;I)LU/e;

    .line 61
    .line 62
    .line 63
    move-result-object v13

    .line 64
    iput-object v13, v1, Lk/s;->b:LU/e;

    .line 65
    .line 66
    :cond_1
    invoke-virtual {v8, v3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 67
    .line 68
    .line 69
    move-result v13

    .line 70
    if-eqz v13, :cond_2

    .line 71
    .line 72
    invoke-virtual {v8, v3, v9}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 73
    .line 74
    .line 75
    move-result v13

    .line 76
    invoke-static {v5, v7, v13}, Lk/s;->c(Landroid/content/Context;Lk/o;I)LU/e;

    .line 77
    .line 78
    .line 79
    move-result-object v13

    .line 80
    iput-object v13, v1, Lk/s;->c:LU/e;

    .line 81
    .line 82
    :cond_2
    const/4 v13, 0x4

    .line 83
    invoke-virtual {v8, v13}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 84
    .line 85
    .line 86
    move-result v14

    .line 87
    if-eqz v14, :cond_3

    .line 88
    .line 89
    invoke-virtual {v8, v13, v9}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 90
    .line 91
    .line 92
    move-result v14

    .line 93
    invoke-static {v5, v7, v14}, Lk/s;->c(Landroid/content/Context;Lk/o;I)LU/e;

    .line 94
    .line 95
    .line 96
    move-result-object v14

    .line 97
    iput-object v14, v1, Lk/s;->d:LU/e;

    .line 98
    .line 99
    :cond_3
    const/4 v14, 0x2

    .line 100
    invoke-virtual {v8, v14}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 101
    .line 102
    .line 103
    move-result v15

    .line 104
    if-eqz v15, :cond_4

    .line 105
    .line 106
    invoke-virtual {v8, v14, v9}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 107
    .line 108
    .line 109
    move-result v15

    .line 110
    invoke-static {v5, v7, v15}, Lk/s;->c(Landroid/content/Context;Lk/o;I)LU/e;

    .line 111
    .line 112
    .line 113
    move-result-object v15

    .line 114
    iput-object v15, v1, Lk/s;->e:LU/e;

    .line 115
    .line 116
    :cond_4
    sget v15, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 117
    .line 118
    const/4 v12, 0x5

    .line 119
    invoke-virtual {v8, v12}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 120
    .line 121
    .line 122
    move-result v17

    .line 123
    if-eqz v17, :cond_5

    .line 124
    .line 125
    invoke-virtual {v8, v12, v9}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 126
    .line 127
    .line 128
    move-result v3

    .line 129
    invoke-static {v5, v7, v3}, Lk/s;->c(Landroid/content/Context;Lk/o;I)LU/e;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    iput-object v3, v1, Lk/s;->f:LU/e;

    .line 134
    .line 135
    :cond_5
    const/4 v3, 0x6

    .line 136
    invoke-virtual {v8, v3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 137
    .line 138
    .line 139
    move-result v18

    .line 140
    if-eqz v18, :cond_6

    .line 141
    .line 142
    invoke-virtual {v8, v3, v9}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 143
    .line 144
    .line 145
    move-result v8

    .line 146
    invoke-static {v5, v7, v8}, Lk/s;->c(Landroid/content/Context;Lk/o;I)LU/e;

    .line 147
    .line 148
    .line 149
    move-result-object v8

    .line 150
    iput-object v8, v1, Lk/s;->g:LU/e;

    .line 151
    .line 152
    :cond_6
    invoke-virtual {v6}, LC0/d;->M()V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v4}, Landroid/widget/TextView;->getTransformationMethod()Landroid/text/method/TransformationMethod;

    .line 156
    .line 157
    .line 158
    move-result-object v6

    .line 159
    instance-of v6, v6, Landroid/text/method/PasswordTransformationMethod;

    .line 160
    .line 161
    sget-object v8, Lf/a;->s:[I

    .line 162
    .line 163
    const/16 v3, 0x1a

    .line 164
    .line 165
    const/16 v14, 0xf

    .line 166
    .line 167
    const/16 v13, 0xd

    .line 168
    .line 169
    const/16 v12, 0xe

    .line 170
    .line 171
    if-eq v11, v10, :cond_a

    .line 172
    .line 173
    new-instance v10, LC0/d;

    .line 174
    .line 175
    invoke-virtual {v5, v11, v8}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    .line 176
    .line 177
    .line 178
    move-result-object v11

    .line 179
    invoke-direct {v10, v5, v11}, LC0/d;-><init>(Landroid/content/Context;Landroid/content/res/TypedArray;)V

    .line 180
    .line 181
    .line 182
    if-nez v6, :cond_7

    .line 183
    .line 184
    invoke-virtual {v11, v12}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 185
    .line 186
    .line 187
    move-result v19

    .line 188
    if-eqz v19, :cond_7

    .line 189
    .line 190
    invoke-virtual {v11, v12, v9}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 191
    .line 192
    .line 193
    move-result v19

    .line 194
    move/from16 v20, v19

    .line 195
    .line 196
    const/16 v19, 0x1

    .line 197
    .line 198
    goto :goto_1

    .line 199
    :cond_7
    move/from16 v19, v9

    .line 200
    .line 201
    move/from16 v20, v19

    .line 202
    .line 203
    :goto_1
    invoke-virtual {v1, v5, v10}, Lk/s;->f(Landroid/content/Context;LC0/d;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v11, v14}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 207
    .line 208
    .line 209
    move-result v21

    .line 210
    if-eqz v21, :cond_8

    .line 211
    .line 212
    invoke-virtual {v11, v14}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v21

    .line 216
    goto :goto_2

    .line 217
    :cond_8
    const/16 v21, 0x0

    .line 218
    .line 219
    :goto_2
    if-lt v15, v3, :cond_9

    .line 220
    .line 221
    invoke-virtual {v11, v13}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 222
    .line 223
    .line 224
    move-result v22

    .line 225
    if-eqz v22, :cond_9

    .line 226
    .line 227
    invoke-virtual {v11, v13}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v11

    .line 231
    goto :goto_3

    .line 232
    :cond_9
    const/4 v11, 0x0

    .line 233
    :goto_3
    invoke-virtual {v10}, LC0/d;->M()V

    .line 234
    .line 235
    .line 236
    goto :goto_4

    .line 237
    :cond_a
    move/from16 v19, v9

    .line 238
    .line 239
    move/from16 v20, v19

    .line 240
    .line 241
    const/4 v11, 0x0

    .line 242
    const/16 v21, 0x0

    .line 243
    .line 244
    :goto_4
    new-instance v10, LC0/d;

    .line 245
    .line 246
    invoke-virtual {v5, v0, v8, v2, v9}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 247
    .line 248
    .line 249
    move-result-object v8

    .line 250
    invoke-direct {v10, v5, v8}, LC0/d;-><init>(Landroid/content/Context;Landroid/content/res/TypedArray;)V

    .line 251
    .line 252
    .line 253
    if-nez v6, :cond_b

    .line 254
    .line 255
    invoke-virtual {v8, v12}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 256
    .line 257
    .line 258
    move-result v22

    .line 259
    if-eqz v22, :cond_b

    .line 260
    .line 261
    invoke-virtual {v8, v12, v9}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 262
    .line 263
    .line 264
    move-result v20

    .line 265
    move/from16 v12, v20

    .line 266
    .line 267
    const/16 v19, 0x1

    .line 268
    .line 269
    goto :goto_5

    .line 270
    :cond_b
    move/from16 v12, v20

    .line 271
    .line 272
    :goto_5
    invoke-virtual {v8, v14}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 273
    .line 274
    .line 275
    move-result v22

    .line 276
    if-eqz v22, :cond_c

    .line 277
    .line 278
    invoke-virtual {v8, v14}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v21

    .line 282
    :cond_c
    if-lt v15, v3, :cond_d

    .line 283
    .line 284
    invoke-virtual {v8, v13}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 285
    .line 286
    .line 287
    move-result v3

    .line 288
    if-eqz v3, :cond_d

    .line 289
    .line 290
    invoke-virtual {v8, v13}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v11

    .line 294
    :cond_d
    const/16 v3, 0x1c

    .line 295
    .line 296
    if-lt v15, v3, :cond_e

    .line 297
    .line 298
    invoke-virtual {v8, v9}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 299
    .line 300
    .line 301
    move-result v3

    .line 302
    if-eqz v3, :cond_e

    .line 303
    .line 304
    const/4 v3, -0x1

    .line 305
    invoke-virtual {v8, v9, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 306
    .line 307
    .line 308
    move-result v8

    .line 309
    if-nez v8, :cond_e

    .line 310
    .line 311
    const/4 v3, 0x0

    .line 312
    invoke-virtual {v4, v9, v3}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 313
    .line 314
    .line 315
    :cond_e
    invoke-virtual {v1, v5, v10}, Lk/s;->f(Landroid/content/Context;LC0/d;)V

    .line 316
    .line 317
    .line 318
    invoke-virtual {v10}, LC0/d;->M()V

    .line 319
    .line 320
    .line 321
    if-nez v6, :cond_f

    .line 322
    .line 323
    if-eqz v19, :cond_f

    .line 324
    .line 325
    iget-object v3, v1, Lk/s;->a:Landroid/widget/TextView;

    .line 326
    .line 327
    invoke-virtual {v3, v12}, Landroid/widget/TextView;->setAllCaps(Z)V

    .line 328
    .line 329
    .line 330
    :cond_f
    iget-object v3, v1, Lk/s;->l:Landroid/graphics/Typeface;

    .line 331
    .line 332
    if-eqz v3, :cond_11

    .line 333
    .line 334
    iget v6, v1, Lk/s;->k:I

    .line 335
    .line 336
    const/4 v8, -0x1

    .line 337
    if-ne v6, v8, :cond_10

    .line 338
    .line 339
    iget v6, v1, Lk/s;->j:I

    .line 340
    .line 341
    invoke-virtual {v4, v3, v6}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    .line 342
    .line 343
    .line 344
    goto :goto_6

    .line 345
    :cond_10
    invoke-virtual {v4, v3}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 346
    .line 347
    .line 348
    :cond_11
    :goto_6
    if-eqz v11, :cond_12

    .line 349
    .line 350
    invoke-static {v4, v11}, Lio/flutter/plugin/editing/i;->z(Landroid/widget/TextView;Ljava/lang/String;)V

    .line 351
    .line 352
    .line 353
    :cond_12
    if-eqz v21, :cond_13

    .line 354
    .line 355
    invoke-static/range {v21 .. v21}, Landroid/os/LocaleList;->forLanguageTags(Ljava/lang/String;)Landroid/os/LocaleList;

    .line 356
    .line 357
    .line 358
    move-result-object v3

    .line 359
    invoke-virtual {v4, v3}, Landroid/widget/TextView;->setTextLocales(Landroid/os/LocaleList;)V

    .line 360
    .line 361
    .line 362
    :cond_13
    sget-object v3, Lf/a;->g:[I

    .line 363
    .line 364
    iget-object v6, v1, Lk/s;->i:Lk/u;

    .line 365
    .line 366
    iget-object v8, v6, Lk/u;->j:Landroid/content/Context;

    .line 367
    .line 368
    invoke-virtual {v8, v0, v3, v2, v9}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 369
    .line 370
    .line 371
    move-result-object v2

    .line 372
    const/4 v10, 0x5

    .line 373
    invoke-virtual {v2, v10}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 374
    .line 375
    .line 376
    move-result v11

    .line 377
    if-eqz v11, :cond_14

    .line 378
    .line 379
    invoke-virtual {v2, v10, v9}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 380
    .line 381
    .line 382
    move-result v10

    .line 383
    iput v10, v6, Lk/u;->a:I

    .line 384
    .line 385
    :cond_14
    const/4 v10, 0x4

    .line 386
    invoke-virtual {v2, v10}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 387
    .line 388
    .line 389
    move-result v11

    .line 390
    const/high16 v12, -0x40800000    # -1.0f

    .line 391
    .line 392
    if-eqz v11, :cond_15

    .line 393
    .line 394
    invoke-virtual {v2, v10, v12}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 395
    .line 396
    .line 397
    move-result v10

    .line 398
    :goto_7
    const/4 v11, 0x2

    .line 399
    goto :goto_8

    .line 400
    :cond_15
    move v10, v12

    .line 401
    goto :goto_7

    .line 402
    :goto_8
    invoke-virtual {v2, v11}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 403
    .line 404
    .line 405
    move-result v14

    .line 406
    if-eqz v14, :cond_16

    .line 407
    .line 408
    invoke-virtual {v2, v11, v12}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 409
    .line 410
    .line 411
    move-result v14

    .line 412
    :goto_9
    const/4 v11, 0x1

    .line 413
    goto :goto_a

    .line 414
    :cond_16
    move v14, v12

    .line 415
    goto :goto_9

    .line 416
    :goto_a
    invoke-virtual {v2, v11}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 417
    .line 418
    .line 419
    move-result v15

    .line 420
    if-eqz v15, :cond_17

    .line 421
    .line 422
    invoke-virtual {v2, v11, v12}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 423
    .line 424
    .line 425
    move-result v15

    .line 426
    :goto_b
    const/4 v11, 0x3

    .line 427
    goto :goto_c

    .line 428
    :cond_17
    move v15, v12

    .line 429
    goto :goto_b

    .line 430
    :goto_c
    invoke-virtual {v2, v11}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 431
    .line 432
    .line 433
    move-result v16

    .line 434
    if-eqz v16, :cond_1a

    .line 435
    .line 436
    invoke-virtual {v2, v11, v9}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 437
    .line 438
    .line 439
    move-result v13

    .line 440
    if-lez v13, :cond_1a

    .line 441
    .line 442
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->getResources()Landroid/content/res/Resources;

    .line 443
    .line 444
    .line 445
    move-result-object v11

    .line 446
    invoke-virtual {v11, v13}, Landroid/content/res/Resources;->obtainTypedArray(I)Landroid/content/res/TypedArray;

    .line 447
    .line 448
    .line 449
    move-result-object v11

    .line 450
    invoke-virtual {v11}, Landroid/content/res/TypedArray;->length()I

    .line 451
    .line 452
    .line 453
    move-result v13

    .line 454
    new-array v9, v13, [I

    .line 455
    .line 456
    if-lez v13, :cond_19

    .line 457
    .line 458
    const/4 v12, 0x0

    .line 459
    :goto_d
    if-ge v12, v13, :cond_18

    .line 460
    .line 461
    const/4 v1, -0x1

    .line 462
    invoke-virtual {v11, v12, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 463
    .line 464
    .line 465
    move-result v19

    .line 466
    aput v19, v9, v12

    .line 467
    .line 468
    const/4 v1, 0x1

    .line 469
    add-int/2addr v12, v1

    .line 470
    move-object/from16 v1, p0

    .line 471
    .line 472
    goto :goto_d

    .line 473
    :cond_18
    invoke-static {v9}, Lk/u;->b([I)[I

    .line 474
    .line 475
    .line 476
    move-result-object v1

    .line 477
    iput-object v1, v6, Lk/u;->f:[I

    .line 478
    .line 479
    invoke-virtual {v6}, Lk/u;->h()Z

    .line 480
    .line 481
    .line 482
    :cond_19
    invoke-virtual {v11}, Landroid/content/res/TypedArray;->recycle()V

    .line 483
    .line 484
    .line 485
    :cond_1a
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    .line 486
    .line 487
    .line 488
    iget v1, v6, Lk/u;->a:I

    .line 489
    .line 490
    const/high16 v2, 0x3f800000    # 1.0f

    .line 491
    .line 492
    const/4 v9, 0x1

    .line 493
    if-ne v1, v9, :cond_1f

    .line 494
    .line 495
    iget-boolean v1, v6, Lk/u;->g:Z

    .line 496
    .line 497
    if-nez v1, :cond_1e

    .line 498
    .line 499
    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 500
    .line 501
    .line 502
    move-result-object v1

    .line 503
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 504
    .line 505
    .line 506
    move-result-object v1

    .line 507
    const/high16 v8, -0x40800000    # -1.0f

    .line 508
    .line 509
    cmpl-float v9, v14, v8

    .line 510
    .line 511
    if-nez v9, :cond_1b

    .line 512
    .line 513
    const/high16 v9, 0x41400000    # 12.0f

    .line 514
    .line 515
    const/4 v11, 0x2

    .line 516
    invoke-static {v11, v9, v1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 517
    .line 518
    .line 519
    move-result v14

    .line 520
    goto :goto_e

    .line 521
    :cond_1b
    const/4 v11, 0x2

    .line 522
    :goto_e
    cmpl-float v9, v15, v8

    .line 523
    .line 524
    if-nez v9, :cond_1c

    .line 525
    .line 526
    const/high16 v9, 0x42e00000    # 112.0f

    .line 527
    .line 528
    invoke-static {v11, v9, v1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 529
    .line 530
    .line 531
    move-result v15

    .line 532
    :cond_1c
    cmpl-float v1, v10, v8

    .line 533
    .line 534
    if-nez v1, :cond_1d

    .line 535
    .line 536
    move v10, v2

    .line 537
    :cond_1d
    invoke-virtual {v6, v14, v15, v10}, Lk/u;->i(FFF)V

    .line 538
    .line 539
    .line 540
    :cond_1e
    invoke-virtual {v6}, Lk/u;->g()Z

    .line 541
    .line 542
    .line 543
    :cond_1f
    sget-boolean v1, LG/b;->a:Z

    .line 544
    .line 545
    if-eqz v1, :cond_21

    .line 546
    .line 547
    iget v1, v6, Lk/u;->a:I

    .line 548
    .line 549
    if-eqz v1, :cond_21

    .line 550
    .line 551
    iget-object v1, v6, Lk/u;->f:[I

    .line 552
    .line 553
    array-length v8, v1

    .line 554
    if-lez v8, :cond_21

    .line 555
    .line 556
    invoke-static {v4}, Lio/flutter/plugin/editing/i;->a(Landroid/widget/TextView;)I

    .line 557
    .line 558
    .line 559
    move-result v8

    .line 560
    int-to-float v8, v8

    .line 561
    const/high16 v9, -0x40800000    # -1.0f

    .line 562
    .line 563
    cmpl-float v8, v8, v9

    .line 564
    .line 565
    if-eqz v8, :cond_20

    .line 566
    .line 567
    iget v1, v6, Lk/u;->d:F

    .line 568
    .line 569
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 570
    .line 571
    .line 572
    move-result v1

    .line 573
    iget v8, v6, Lk/u;->e:F

    .line 574
    .line 575
    invoke-static {v8}, Ljava/lang/Math;->round(F)I

    .line 576
    .line 577
    .line 578
    move-result v8

    .line 579
    iget v6, v6, Lk/u;->c:F

    .line 580
    .line 581
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 582
    .line 583
    .line 584
    move-result v6

    .line 585
    invoke-static {v4, v1, v8, v6}, Lio/flutter/plugin/editing/i;->y(Landroid/widget/TextView;III)V

    .line 586
    .line 587
    .line 588
    goto :goto_f

    .line 589
    :cond_20
    invoke-static {v4, v1}, Lio/flutter/plugin/editing/i;->A(Landroid/widget/TextView;[I)V

    .line 590
    .line 591
    .line 592
    :cond_21
    :goto_f
    invoke-virtual {v5, v0, v3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 593
    .line 594
    .line 595
    move-result-object v0

    .line 596
    const/16 v1, 0x8

    .line 597
    .line 598
    const/4 v3, -0x1

    .line 599
    invoke-virtual {v0, v1, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 600
    .line 601
    .line 602
    move-result v1

    .line 603
    if-eq v1, v3, :cond_22

    .line 604
    .line 605
    invoke-virtual {v7, v5, v1}, Lk/o;->a(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 606
    .line 607
    .line 608
    move-result-object v1

    .line 609
    :goto_10
    const/16 v6, 0xd

    .line 610
    .line 611
    goto :goto_11

    .line 612
    :cond_22
    const/4 v1, 0x0

    .line 613
    goto :goto_10

    .line 614
    :goto_11
    invoke-virtual {v0, v6, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 615
    .line 616
    .line 617
    move-result v6

    .line 618
    if-eq v6, v3, :cond_23

    .line 619
    .line 620
    invoke-virtual {v7, v5, v6}, Lk/o;->a(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 621
    .line 622
    .line 623
    move-result-object v6

    .line 624
    goto :goto_12

    .line 625
    :cond_23
    const/4 v6, 0x0

    .line 626
    :goto_12
    const/16 v8, 0x9

    .line 627
    .line 628
    invoke-virtual {v0, v8, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 629
    .line 630
    .line 631
    move-result v8

    .line 632
    if-eq v8, v3, :cond_24

    .line 633
    .line 634
    invoke-virtual {v7, v5, v8}, Lk/o;->a(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 635
    .line 636
    .line 637
    move-result-object v8

    .line 638
    :goto_13
    const/4 v9, 0x6

    .line 639
    goto :goto_14

    .line 640
    :cond_24
    const/4 v8, 0x0

    .line 641
    goto :goto_13

    .line 642
    :goto_14
    invoke-virtual {v0, v9, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 643
    .line 644
    .line 645
    move-result v9

    .line 646
    if-eq v9, v3, :cond_25

    .line 647
    .line 648
    invoke-virtual {v7, v5, v9}, Lk/o;->a(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 649
    .line 650
    .line 651
    move-result-object v9

    .line 652
    goto :goto_15

    .line 653
    :cond_25
    const/4 v9, 0x0

    .line 654
    :goto_15
    const/16 v10, 0xa

    .line 655
    .line 656
    invoke-virtual {v0, v10, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 657
    .line 658
    .line 659
    move-result v10

    .line 660
    if-eq v10, v3, :cond_26

    .line 661
    .line 662
    invoke-virtual {v7, v5, v10}, Lk/o;->a(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 663
    .line 664
    .line 665
    move-result-object v10

    .line 666
    goto :goto_16

    .line 667
    :cond_26
    const/4 v10, 0x0

    .line 668
    :goto_16
    const/4 v11, 0x7

    .line 669
    invoke-virtual {v0, v11, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 670
    .line 671
    .line 672
    move-result v11

    .line 673
    if-eq v11, v3, :cond_27

    .line 674
    .line 675
    invoke-virtual {v7, v5, v11}, Lk/o;->a(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 676
    .line 677
    .line 678
    move-result-object v3

    .line 679
    goto :goto_17

    .line 680
    :cond_27
    const/4 v3, 0x0

    .line 681
    :goto_17
    if-nez v10, :cond_32

    .line 682
    .line 683
    if-eqz v3, :cond_28

    .line 684
    .line 685
    goto :goto_20

    .line 686
    :cond_28
    if-nez v1, :cond_29

    .line 687
    .line 688
    if-nez v6, :cond_29

    .line 689
    .line 690
    if-nez v8, :cond_29

    .line 691
    .line 692
    if-eqz v9, :cond_37

    .line 693
    .line 694
    :cond_29
    invoke-virtual {v4}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    .line 695
    .line 696
    .line 697
    move-result-object v3

    .line 698
    const/4 v7, 0x0

    .line 699
    aget-object v10, v3, v7

    .line 700
    .line 701
    if-nez v10, :cond_2f

    .line 702
    .line 703
    const/4 v11, 0x2

    .line 704
    aget-object v12, v3, v11

    .line 705
    .line 706
    if-eqz v12, :cond_2a

    .line 707
    .line 708
    goto :goto_1c

    .line 709
    :cond_2a
    invoke-virtual {v4}, Landroid/widget/TextView;->getCompoundDrawables()[Landroid/graphics/drawable/Drawable;

    .line 710
    .line 711
    .line 712
    move-result-object v3

    .line 713
    if-eqz v1, :cond_2b

    .line 714
    .line 715
    goto :goto_18

    .line 716
    :cond_2b
    aget-object v1, v3, v7

    .line 717
    .line 718
    :goto_18
    if-eqz v6, :cond_2c

    .line 719
    .line 720
    goto :goto_19

    .line 721
    :cond_2c
    const/4 v6, 0x1

    .line 722
    aget-object v6, v3, v6

    .line 723
    .line 724
    :goto_19
    if-eqz v8, :cond_2d

    .line 725
    .line 726
    goto :goto_1a

    .line 727
    :cond_2d
    const/4 v7, 0x2

    .line 728
    aget-object v8, v3, v7

    .line 729
    .line 730
    :goto_1a
    if-eqz v9, :cond_2e

    .line 731
    .line 732
    goto :goto_1b

    .line 733
    :cond_2e
    const/4 v7, 0x3

    .line 734
    aget-object v9, v3, v7

    .line 735
    .line 736
    :goto_1b
    invoke-virtual {v4, v1, v6, v8, v9}, Landroid/widget/TextView;->setCompoundDrawablesWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 737
    .line 738
    .line 739
    goto :goto_25

    .line 740
    :cond_2f
    :goto_1c
    if-eqz v6, :cond_30

    .line 741
    .line 742
    :goto_1d
    const/4 v1, 0x2

    .line 743
    goto :goto_1e

    .line 744
    :cond_30
    const/4 v1, 0x1

    .line 745
    aget-object v6, v3, v1

    .line 746
    .line 747
    goto :goto_1d

    .line 748
    :goto_1e
    aget-object v1, v3, v1

    .line 749
    .line 750
    if-eqz v9, :cond_31

    .line 751
    .line 752
    goto :goto_1f

    .line 753
    :cond_31
    const/4 v7, 0x3

    .line 754
    aget-object v9, v3, v7

    .line 755
    .line 756
    :goto_1f
    invoke-virtual {v4, v10, v6, v1, v9}, Landroid/widget/TextView;->setCompoundDrawablesRelativeWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 757
    .line 758
    .line 759
    goto :goto_25

    .line 760
    :cond_32
    :goto_20
    invoke-virtual {v4}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    .line 761
    .line 762
    .line 763
    move-result-object v1

    .line 764
    if-eqz v10, :cond_33

    .line 765
    .line 766
    goto :goto_21

    .line 767
    :cond_33
    const/4 v7, 0x0

    .line 768
    aget-object v10, v1, v7

    .line 769
    .line 770
    :goto_21
    if-eqz v6, :cond_34

    .line 771
    .line 772
    goto :goto_22

    .line 773
    :cond_34
    const/4 v6, 0x1

    .line 774
    aget-object v6, v1, v6

    .line 775
    .line 776
    :goto_22
    if-eqz v3, :cond_35

    .line 777
    .line 778
    goto :goto_23

    .line 779
    :cond_35
    const/4 v3, 0x2

    .line 780
    aget-object v3, v1, v3

    .line 781
    .line 782
    :goto_23
    if-eqz v9, :cond_36

    .line 783
    .line 784
    goto :goto_24

    .line 785
    :cond_36
    const/4 v7, 0x3

    .line 786
    aget-object v9, v1, v7

    .line 787
    .line 788
    :goto_24
    invoke-virtual {v4, v10, v6, v3, v9}, Landroid/widget/TextView;->setCompoundDrawablesRelativeWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 789
    .line 790
    .line 791
    :cond_37
    :goto_25
    const/16 v1, 0xb

    .line 792
    .line 793
    invoke-virtual {v0, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 794
    .line 795
    .line 796
    move-result v3

    .line 797
    if-eqz v3, :cond_39

    .line 798
    .line 799
    invoke-virtual {v0, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 800
    .line 801
    .line 802
    move-result v3

    .line 803
    if-eqz v3, :cond_38

    .line 804
    .line 805
    const/4 v3, 0x0

    .line 806
    invoke-virtual {v0, v1, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 807
    .line 808
    .line 809
    move-result v3

    .line 810
    if-eqz v3, :cond_38

    .line 811
    .line 812
    sget-object v6, Lg/a;->a:Ljava/lang/Object;

    .line 813
    .line 814
    invoke-virtual {v5, v3}, Landroid/content/Context;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 815
    .line 816
    .line 817
    move-result-object v3

    .line 818
    if-eqz v3, :cond_38

    .line 819
    .line 820
    goto :goto_26

    .line 821
    :cond_38
    invoke-virtual {v0, v1}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 822
    .line 823
    .line 824
    move-result-object v3

    .line 825
    :goto_26
    invoke-static {v4, v3}, LG/l;->f(Landroid/widget/TextView;Landroid/content/res/ColorStateList;)V

    .line 826
    .line 827
    .line 828
    :cond_39
    const/16 v1, 0xc

    .line 829
    .line 830
    invoke-virtual {v0, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 831
    .line 832
    .line 833
    move-result v3

    .line 834
    if-eqz v3, :cond_3a

    .line 835
    .line 836
    const/4 v3, -0x1

    .line 837
    invoke-virtual {v0, v1, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 838
    .line 839
    .line 840
    move-result v1

    .line 841
    const/4 v5, 0x0

    .line 842
    invoke-static {v1, v5}, Lk/x;->c(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    .line 843
    .line 844
    .line 845
    move-result-object v1

    .line 846
    invoke-static {v4, v1}, LG/l;->g(Landroid/widget/TextView;Landroid/graphics/PorterDuff$Mode;)V

    .line 847
    .line 848
    .line 849
    :goto_27
    const/16 v1, 0xe

    .line 850
    .line 851
    goto :goto_28

    .line 852
    :cond_3a
    const/4 v3, -0x1

    .line 853
    goto :goto_27

    .line 854
    :goto_28
    invoke-virtual {v0, v1, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 855
    .line 856
    .line 857
    move-result v1

    .line 858
    const/16 v5, 0x11

    .line 859
    .line 860
    invoke-virtual {v0, v5, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 861
    .line 862
    .line 863
    move-result v5

    .line 864
    const/16 v6, 0x12

    .line 865
    .line 866
    invoke-virtual {v0, v6, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 867
    .line 868
    .line 869
    move-result v6

    .line 870
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 871
    .line 872
    .line 873
    if-eq v1, v3, :cond_3b

    .line 874
    .line 875
    invoke-static {v4, v1}, La/a;->p0(Landroid/widget/TextView;I)V

    .line 876
    .line 877
    .line 878
    :cond_3b
    if-eq v5, v3, :cond_3c

    .line 879
    .line 880
    invoke-static {v4, v5}, La/a;->q0(Landroid/widget/TextView;I)V

    .line 881
    .line 882
    .line 883
    :cond_3c
    if-eq v6, v3, :cond_3e

    .line 884
    .line 885
    if-ltz v6, :cond_3d

    .line 886
    .line 887
    invoke-virtual {v4}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 888
    .line 889
    .line 890
    move-result-object v0

    .line 891
    const/4 v1, 0x0

    .line 892
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->getFontMetricsInt(Landroid/graphics/Paint$FontMetricsInt;)I

    .line 893
    .line 894
    .line 895
    move-result v0

    .line 896
    if-eq v6, v0, :cond_3e

    .line 897
    .line 898
    sub-int/2addr v6, v0

    .line 899
    int-to-float v0, v6

    .line 900
    invoke-virtual {v4, v0, v2}, Landroid/widget/TextView;->setLineSpacing(FF)V

    .line 901
    .line 902
    .line 903
    goto :goto_29

    .line 904
    :cond_3d
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 905
    .line 906
    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 907
    .line 908
    .line 909
    throw v0

    .line 910
    :cond_3e
    :goto_29
    return-void

    .line 911
    :goto_2a
    :try_start_1
    monitor-exit v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 912
    throw v0
.end method

.method public final e(Landroid/content/Context;I)V
    .locals 5

    .line 1
    sget-object v0, Lf/a;->s:[I

    .line 2
    .line 3
    new-instance v1, LC0/d;

    .line 4
    .line 5
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-direct {v1, p1, p2}, LC0/d;-><init>(Landroid/content/Context;Landroid/content/res/TypedArray;)V

    .line 10
    .line 11
    .line 12
    const/16 v0, 0xe

    .line 13
    .line 14
    invoke-virtual {p2, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    iget-object v3, p0, Lk/s;->a:Landroid/widget/TextView;

    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    invoke-virtual {p2, v0, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setAllCaps(Z)V

    .line 28
    .line 29
    .line 30
    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 31
    .line 32
    invoke-virtual {p2, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_1

    .line 37
    .line 38
    const/4 v2, -0x1

    .line 39
    invoke-virtual {p2, v4, v2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-nez v2, :cond_1

    .line 44
    .line 45
    const/4 v2, 0x0

    .line 46
    invoke-virtual {v3, v4, v2}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 47
    .line 48
    .line 49
    :cond_1
    invoke-virtual {p0, p1, v1}, Lk/s;->f(Landroid/content/Context;LC0/d;)V

    .line 50
    .line 51
    .line 52
    const/16 p1, 0x1a

    .line 53
    .line 54
    if-lt v0, p1, :cond_2

    .line 55
    .line 56
    const/16 p1, 0xd

    .line 57
    .line 58
    invoke-virtual {p2, p1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_2

    .line 63
    .line 64
    invoke-virtual {p2, p1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    if-eqz p1, :cond_2

    .line 69
    .line 70
    invoke-static {v3, p1}, Lio/flutter/plugin/editing/i;->z(Landroid/widget/TextView;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    :cond_2
    invoke-virtual {v1}, LC0/d;->M()V

    .line 74
    .line 75
    .line 76
    iget-object p1, p0, Lk/s;->l:Landroid/graphics/Typeface;

    .line 77
    .line 78
    if-eqz p1, :cond_3

    .line 79
    .line 80
    iget p2, p0, Lk/s;->j:I

    .line 81
    .line 82
    invoke-virtual {v3, p1, p2}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    .line 83
    .line 84
    .line 85
    :cond_3
    return-void
.end method

.method public final f(Landroid/content/Context;LC0/d;)V
    .locals 10

    .line 1
    iget v0, p0, Lk/s;->j:I

    .line 2
    .line 3
    iget-object v1, p2, LC0/d;->g:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Landroid/content/res/TypedArray;

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    invoke-virtual {v1, v2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iput v0, p0, Lk/s;->j:I

    .line 13
    .line 14
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 15
    .line 16
    const/16 v3, 0x1c

    .line 17
    .line 18
    const/4 v4, -0x1

    .line 19
    if-lt v0, v3, :cond_0

    .line 20
    .line 21
    const/16 v5, 0xb

    .line 22
    .line 23
    invoke-virtual {v1, v5, v4}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    iput v5, p0, Lk/s;->k:I

    .line 28
    .line 29
    if-eq v5, v4, :cond_0

    .line 30
    .line 31
    iget v5, p0, Lk/s;->j:I

    .line 32
    .line 33
    and-int/2addr v5, v2

    .line 34
    iput v5, p0, Lk/s;->j:I

    .line 35
    .line 36
    :cond_0
    const/16 v5, 0xa

    .line 37
    .line 38
    invoke-virtual {v1, v5}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 39
    .line 40
    .line 41
    move-result v6

    .line 42
    const/16 v7, 0xc

    .line 43
    .line 44
    const/4 v8, 0x0

    .line 45
    const/4 v9, 0x1

    .line 46
    if-nez v6, :cond_6

    .line 47
    .line 48
    invoke-virtual {v1, v7}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    if-eqz v6, :cond_1

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_1
    invoke-virtual {v1, v9}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-eqz p1, :cond_5

    .line 60
    .line 61
    iput-boolean v8, p0, Lk/s;->m:Z

    .line 62
    .line 63
    invoke-virtual {v1, v9, v9}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    if-eq p1, v9, :cond_4

    .line 68
    .line 69
    if-eq p1, v2, :cond_3

    .line 70
    .line 71
    const/4 p2, 0x3

    .line 72
    if-eq p1, p2, :cond_2

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_2
    sget-object p1, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    .line 76
    .line 77
    iput-object p1, p0, Lk/s;->l:Landroid/graphics/Typeface;

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_3
    sget-object p1, Landroid/graphics/Typeface;->SERIF:Landroid/graphics/Typeface;

    .line 81
    .line 82
    iput-object p1, p0, Lk/s;->l:Landroid/graphics/Typeface;

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_4
    sget-object p1, Landroid/graphics/Typeface;->SANS_SERIF:Landroid/graphics/Typeface;

    .line 86
    .line 87
    iput-object p1, p0, Lk/s;->l:Landroid/graphics/Typeface;

    .line 88
    .line 89
    :cond_5
    :goto_0
    return-void

    .line 90
    :cond_6
    :goto_1
    const/4 v6, 0x0

    .line 91
    iput-object v6, p0, Lk/s;->l:Landroid/graphics/Typeface;

    .line 92
    .line 93
    invoke-virtual {v1, v7}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 94
    .line 95
    .line 96
    move-result v6

    .line 97
    if-eqz v6, :cond_7

    .line 98
    .line 99
    move v5, v7

    .line 100
    :cond_7
    iget v6, p0, Lk/s;->k:I

    .line 101
    .line 102
    iget v7, p0, Lk/s;->j:I

    .line 103
    .line 104
    invoke-virtual {p1}, Landroid/content/Context;->isRestricted()Z

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    if-nez p1, :cond_c

    .line 109
    .line 110
    new-instance p1, LC0/q;

    .line 111
    .line 112
    invoke-direct {p1, p0, v6, v7}, LC0/q;-><init>(Lk/s;II)V

    .line 113
    .line 114
    .line 115
    :try_start_0
    iget v6, p0, Lk/s;->j:I

    .line 116
    .line 117
    invoke-virtual {p2, v5, v6, p1}, LC0/d;->w(IILC0/q;)Landroid/graphics/Typeface;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    if-eqz p1, :cond_a

    .line 122
    .line 123
    if-lt v0, v3, :cond_9

    .line 124
    .line 125
    iget p2, p0, Lk/s;->k:I

    .line 126
    .line 127
    if-eq p2, v4, :cond_9

    .line 128
    .line 129
    invoke-static {p1, v8}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    iget p2, p0, Lk/s;->k:I

    .line 134
    .line 135
    iget v0, p0, Lk/s;->j:I

    .line 136
    .line 137
    and-int/2addr v0, v2

    .line 138
    if-eqz v0, :cond_8

    .line 139
    .line 140
    move v0, v9

    .line 141
    goto :goto_2

    .line 142
    :cond_8
    move v0, v8

    .line 143
    :goto_2
    invoke-static {p1, p2, v0}, LB/e;->e(Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    iput-object p1, p0, Lk/s;->l:Landroid/graphics/Typeface;

    .line 148
    .line 149
    goto :goto_3

    .line 150
    :cond_9
    iput-object p1, p0, Lk/s;->l:Landroid/graphics/Typeface;

    .line 151
    .line 152
    :cond_a
    :goto_3
    iget-object p1, p0, Lk/s;->l:Landroid/graphics/Typeface;

    .line 153
    .line 154
    if-nez p1, :cond_b

    .line 155
    .line 156
    move p1, v9

    .line 157
    goto :goto_4

    .line 158
    :cond_b
    move p1, v8

    .line 159
    :goto_4
    iput-boolean p1, p0, Lk/s;->m:Z
    :try_end_0
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 160
    .line 161
    :catch_0
    :cond_c
    iget-object p1, p0, Lk/s;->l:Landroid/graphics/Typeface;

    .line 162
    .line 163
    if-nez p1, :cond_f

    .line 164
    .line 165
    invoke-virtual {v1, v5}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    if-eqz p1, :cond_f

    .line 170
    .line 171
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 172
    .line 173
    if-lt p2, v3, :cond_e

    .line 174
    .line 175
    iget p2, p0, Lk/s;->k:I

    .line 176
    .line 177
    if-eq p2, v4, :cond_e

    .line 178
    .line 179
    invoke-static {p1, v8}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    iget p2, p0, Lk/s;->k:I

    .line 184
    .line 185
    iget v0, p0, Lk/s;->j:I

    .line 186
    .line 187
    and-int/2addr v0, v2

    .line 188
    if-eqz v0, :cond_d

    .line 189
    .line 190
    move v8, v9

    .line 191
    :cond_d
    invoke-static {p1, p2, v8}, LB/e;->e(Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    iput-object p1, p0, Lk/s;->l:Landroid/graphics/Typeface;

    .line 196
    .line 197
    goto :goto_5

    .line 198
    :cond_e
    iget p2, p0, Lk/s;->j:I

    .line 199
    .line 200
    invoke-static {p1, p2}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    iput-object p1, p0, Lk/s;->l:Landroid/graphics/Typeface;

    .line 205
    .line 206
    :cond_f
    :goto_5
    return-void
.end method
