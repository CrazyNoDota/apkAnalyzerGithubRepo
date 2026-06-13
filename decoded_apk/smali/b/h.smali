.class public final Lb/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/j;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lb/l;


# direct methods
.method public synthetic constructor <init>(Lb/l;I)V
    .locals 0

    .line 1
    iput p2, p0, Lb/h;->a:I

    iput-object p1, p0, Lb/h;->b:Lb/l;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Landroidx/lifecycle/k;Landroidx/lifecycle/e;)V
    .locals 5

    .line 1
    iget v0, p0, Lb/h;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget-object v0, Landroidx/lifecycle/e;->ON_CREATE:Landroidx/lifecycle/e;

    .line 7
    .line 8
    if-ne p2, v0, :cond_0

    .line 9
    .line 10
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 11
    .line 12
    const/16 v0, 0x21

    .line 13
    .line 14
    if-lt p2, v0, :cond_0

    .line 15
    .line 16
    iget-object p2, p0, Lb/h;->b:Lb/l;

    .line 17
    .line 18
    iget-object p2, p2, Lb/l;->l:LF0/m;

    .line 19
    .line 20
    check-cast p1, Lb/l;

    .line 21
    .line 22
    invoke-static {p1}, Lb/i;->a(Landroid/app/Activity;)Landroid/window/OnBackInvokedDispatcher;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    const-string v0, "invoker"

    .line 30
    .line 31
    invoke-static {p1, v0}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iput-object p1, p2, LF0/m;->f:Ljava/lang/Object;

    .line 35
    .line 36
    iget-object p1, p2, LF0/m;->f:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p1, Landroid/window/OnBackInvokedDispatcher;

    .line 39
    .line 40
    iget-object v0, p2, LF0/m;->e:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v0, Landroid/window/OnBackInvokedCallback;

    .line 43
    .line 44
    if-eqz p1, :cond_0

    .line 45
    .line 46
    if-eqz v0, :cond_0

    .line 47
    .line 48
    sget-object v1, Lb/o;->a:Lb/o;

    .line 49
    .line 50
    const/4 v2, 0x0

    .line 51
    iget-boolean v3, p2, LF0/m;->a:Z

    .line 52
    .line 53
    if-eqz v3, :cond_0

    .line 54
    .line 55
    invoke-virtual {v1, p1, v0}, Lb/o;->c(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    iput-boolean v2, p2, LF0/m;->a:Z

    .line 59
    .line 60
    :cond_0
    return-void

    .line 61
    :pswitch_0
    iget-object p1, p0, Lb/h;->b:Lb/l;

    .line 62
    .line 63
    iget-object p2, p1, Lb/l;->k:LK1/c;

    .line 64
    .line 65
    if-nez p2, :cond_2

    .line 66
    .line 67
    invoke-virtual {p1}, Landroid/app/Activity;->getLastNonConfigurationInstance()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    check-cast p2, Lb/j;

    .line 72
    .line 73
    if-eqz p2, :cond_1

    .line 74
    .line 75
    iget-object p2, p2, Lb/j;->a:LK1/c;

    .line 76
    .line 77
    iput-object p2, p1, Lb/l;->k:LK1/c;

    .line 78
    .line 79
    :cond_1
    iget-object p2, p1, Lb/l;->k:LK1/c;

    .line 80
    .line 81
    if-nez p2, :cond_2

    .line 82
    .line 83
    new-instance p2, LK1/c;

    .line 84
    .line 85
    const/16 v0, 0x1d

    .line 86
    .line 87
    invoke-direct {p2, v0}, LK1/c;-><init>(I)V

    .line 88
    .line 89
    .line 90
    iput-object p2, p1, Lb/l;->k:LK1/c;

    .line 91
    .line 92
    :cond_2
    iget-object p1, p1, Lb/l;->i:Landroidx/lifecycle/m;

    .line 93
    .line 94
    invoke-virtual {p1, p0}, Landroidx/lifecycle/m;->b(Landroidx/lifecycle/j;)V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :pswitch_1
    sget-object p1, Landroidx/lifecycle/e;->ON_DESTROY:Landroidx/lifecycle/e;

    .line 99
    .line 100
    if-ne p2, p1, :cond_b

    .line 101
    .line 102
    iget-object p1, p0, Lb/h;->b:Lb/l;

    .line 103
    .line 104
    iget-object p1, p1, Lb/l;->g:Lc/a;

    .line 105
    .line 106
    const/4 p2, 0x0

    .line 107
    iput-object p2, p1, Lc/a;->b:Lb/l;

    .line 108
    .line 109
    iget-object p1, p0, Lb/h;->b:Lb/l;

    .line 110
    .line 111
    invoke-virtual {p1}, Landroid/app/Activity;->isChangingConfigurations()Z

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    if-nez p1, :cond_a

    .line 116
    .line 117
    iget-object p1, p0, Lb/h;->b:Lb/l;

    .line 118
    .line 119
    invoke-virtual {p1}, Lb/l;->d()LK1/c;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    iget-object p2, p1, LK1/c;->g:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast p2, Ljava/util/LinkedHashMap;

    .line 126
    .line 127
    invoke-virtual {p2}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 128
    .line 129
    .line 130
    move-result-object p2

    .line 131
    invoke-interface {p2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    if-eqz v0, :cond_9

    .line 140
    .line 141
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    check-cast v0, Landroidx/lifecycle/z;

    .line 146
    .line 147
    iget-object v1, v0, Landroidx/lifecycle/z;->a:Ljava/util/HashMap;

    .line 148
    .line 149
    if-eqz v1, :cond_5

    .line 150
    .line 151
    monitor-enter v1

    .line 152
    :try_start_0
    iget-object v2, v0, Landroidx/lifecycle/z;->a:Ljava/util/HashMap;

    .line 153
    .line 154
    invoke-virtual {v2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    :cond_3
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 163
    .line 164
    .line 165
    move-result v3

    .line 166
    if-eqz v3, :cond_4

    .line 167
    .line 168
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    instance-of v4, v3, Ljava/io/Closeable;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 173
    .line 174
    if-eqz v4, :cond_3

    .line 175
    .line 176
    :try_start_1
    check-cast v3, Ljava/io/Closeable;

    .line 177
    .line 178
    invoke-interface {v3}, Ljava/io/Closeable;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 179
    .line 180
    .line 181
    goto :goto_1

    .line 182
    :catch_0
    move-exception p1

    .line 183
    :try_start_2
    new-instance p2, Ljava/lang/RuntimeException;

    .line 184
    .line 185
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 186
    .line 187
    .line 188
    throw p2

    .line 189
    :catchall_0
    move-exception p1

    .line 190
    goto :goto_2

    .line 191
    :cond_4
    monitor-exit v1

    .line 192
    goto :goto_3

    .line 193
    :goto_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 194
    throw p1

    .line 195
    :cond_5
    :goto_3
    iget-object v1, v0, Landroidx/lifecycle/z;->b:Ljava/util/LinkedHashSet;

    .line 196
    .line 197
    if-eqz v1, :cond_8

    .line 198
    .line 199
    monitor-enter v1

    .line 200
    :try_start_3
    iget-object v2, v0, Landroidx/lifecycle/z;->b:Ljava/util/LinkedHashSet;

    .line 201
    .line 202
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    :cond_6
    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 207
    .line 208
    .line 209
    move-result v3

    .line 210
    if-eqz v3, :cond_7

    .line 211
    .line 212
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v3

    .line 216
    check-cast v3, Ljava/io/Closeable;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 217
    .line 218
    if-eqz v3, :cond_6

    .line 219
    .line 220
    :try_start_4
    invoke-interface {v3}, Ljava/io/Closeable;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 221
    .line 222
    .line 223
    goto :goto_4

    .line 224
    :catch_1
    move-exception p1

    .line 225
    :try_start_5
    new-instance p2, Ljava/lang/RuntimeException;

    .line 226
    .line 227
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 228
    .line 229
    .line 230
    throw p2

    .line 231
    :catchall_1
    move-exception p1

    .line 232
    goto :goto_5

    .line 233
    :cond_7
    monitor-exit v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 234
    iget-object v1, v0, Landroidx/lifecycle/z;->b:Ljava/util/LinkedHashSet;

    .line 235
    .line 236
    invoke-interface {v1}, Ljava/util/Set;->clear()V

    .line 237
    .line 238
    .line 239
    goto :goto_6

    .line 240
    :goto_5
    :try_start_6
    monitor-exit v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 241
    throw p1

    .line 242
    :cond_8
    :goto_6
    invoke-virtual {v0}, Landroidx/lifecycle/z;->a()V

    .line 243
    .line 244
    .line 245
    goto :goto_0

    .line 246
    :cond_9
    iget-object p1, p1, LK1/c;->g:Ljava/lang/Object;

    .line 247
    .line 248
    check-cast p1, Ljava/util/LinkedHashMap;

    .line 249
    .line 250
    invoke-virtual {p1}, Ljava/util/LinkedHashMap;->clear()V

    .line 251
    .line 252
    .line 253
    :cond_a
    iget-object p1, p0, Lb/h;->b:Lb/l;

    .line 254
    .line 255
    iget-object p1, p1, Lb/l;->m:Lb/k;

    .line 256
    .line 257
    iget-object p2, p1, Lb/k;->i:Lb/l;

    .line 258
    .line 259
    invoke-virtual {p2}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    invoke-virtual {v0, p1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 268
    .line 269
    .line 270
    invoke-virtual {p2}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 271
    .line 272
    .line 273
    move-result-object p2

    .line 274
    invoke-virtual {p2}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 275
    .line 276
    .line 277
    move-result-object p2

    .line 278
    invoke-virtual {p2}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 279
    .line 280
    .line 281
    move-result-object p2

    .line 282
    invoke-virtual {p2, p1}, Landroid/view/ViewTreeObserver;->removeOnDrawListener(Landroid/view/ViewTreeObserver$OnDrawListener;)V

    .line 283
    .line 284
    .line 285
    :cond_b
    return-void

    .line 286
    :pswitch_2
    sget-object p1, Landroidx/lifecycle/e;->ON_STOP:Landroidx/lifecycle/e;

    .line 287
    .line 288
    if-ne p2, p1, :cond_d

    .line 289
    .line 290
    iget-object p1, p0, Lb/h;->b:Lb/l;

    .line 291
    .line 292
    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 293
    .line 294
    .line 295
    move-result-object p1

    .line 296
    if-eqz p1, :cond_c

    .line 297
    .line 298
    invoke-virtual {p1}, Landroid/view/Window;->peekDecorView()Landroid/view/View;

    .line 299
    .line 300
    .line 301
    move-result-object p1

    .line 302
    goto :goto_7

    .line 303
    :cond_c
    const/4 p1, 0x0

    .line 304
    :goto_7
    if-eqz p1, :cond_d

    .line 305
    .line 306
    invoke-virtual {p1}, Landroid/view/View;->cancelPendingInputEvents()V

    .line 307
    .line 308
    .line 309
    :cond_d
    return-void

    .line 310
    nop

    .line 311
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
