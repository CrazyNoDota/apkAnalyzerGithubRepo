.class public final Lm0/I;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# instance fields
.field public a:Z

.field public final b:Z

.field public final synthetic c:LS1/d;


# direct methods
.method public constructor <init>(LS1/d;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm0/I;->c:LS1/d;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-boolean p2, p0, Lm0/I;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final declared-synchronized a(Landroid/content/Context;Landroid/content/IntentFilter;)V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lm0/I;->a:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 9
    .line 10
    const/16 v1, 0x21

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    if-lt v0, v1, :cond_2

    .line 14
    .line 15
    iget-boolean v0, p0, Lm0/I;->b:Z

    .line 16
    .line 17
    if-eq v2, v0, :cond_1

    .line 18
    .line 19
    const/4 v0, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/4 v0, 0x2

    .line 22
    :goto_0
    invoke-static {p1, p0, p2, v0}, Lio/flutter/plugin/editing/i;->o(Landroid/content/Context;Lm0/I;Landroid/content/IntentFilter;I)V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_2

    .line 28
    :cond_2
    invoke-virtual {p1, p0, p2}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 29
    .line 30
    .line 31
    :goto_1
    iput-boolean v2, p0, Lm0/I;->a:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    .line 33
    monitor-exit p0

    .line 34
    return-void

    .line 35
    :goto_2
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 36
    throw p1
.end method

.method public final declared-synchronized b(Landroid/content/Context;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lm0/I;->a:Z

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p1, p0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 7
    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    iput-boolean p1, p0, Lm0/I;->a:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    monitor-exit p0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    :try_start_1
    const-string p1, "BillingBroadcastManager"

    .line 17
    .line 18
    const-string v0, "Receiver is not registered."

    .line 19
    .line 20
    invoke-static {p1, v0}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    .line 22
    .line 23
    monitor-exit p0

    .line 24
    return-void

    .line 25
    :goto_0
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 26
    throw p1
.end method

.method public final c(Landroid/os/Bundle;Lm0/h;I)V
    .locals 2

    .line 1
    :try_start_0
    const-string v0, "FAILURE_LOGGING_PAYLOAD"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getByteArray(Ljava/lang/String;)[B

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p2, p0, Lm0/I;->c:LS1/d;

    .line 10
    .line 11
    iget-object p2, p2, LS1/d;->e:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p2, Lb2/a;

    .line 14
    .line 15
    const-string p3, "FAILURE_LOGGING_PAYLOAD"

    .line 16
    .line 17
    invoke-virtual {p1, p3}, Landroid/os/Bundle;->getByteArray(Ljava/lang/String;)[B

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    sget p3, Lcom/google/android/gms/internal/play_billing/c1;->a:I

    .line 22
    .line 23
    const-class p3, Lcom/google/android/gms/internal/play_billing/c1;

    .line 24
    .line 25
    monitor-enter p3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 26
    :try_start_1
    sget v0, Lcom/google/android/gms/internal/play_billing/c1;->a:I

    .line 27
    .line 28
    sget-object v0, Lcom/google/android/gms/internal/play_billing/C1;->c:Lcom/google/android/gms/internal/play_billing/C1;

    .line 29
    .line 30
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/f1;->r()Lcom/google/android/gms/internal/play_billing/c1;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    sget v1, Lcom/google/android/gms/internal/play_billing/c1;->a:I

    .line 35
    .line 36
    monitor-exit p3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    :try_start_2
    invoke-static {p1, v0}, Lcom/google/android/gms/internal/play_billing/S1;->n([BLcom/google/android/gms/internal/play_billing/c1;)Lcom/google/android/gms/internal/play_billing/S1;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p2, p1}, Lb2/a;->A(Lcom/google/android/gms/internal/play_billing/S1;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :catchall_0
    move-exception p1

    .line 46
    :try_start_3
    monitor-exit p3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 47
    :try_start_4
    throw p1

    .line 48
    :cond_0
    iget-object p1, p0, Lm0/I;->c:LS1/d;

    .line 49
    .line 50
    iget-object p1, p1, LS1/d;->e:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast p1, Lb2/a;

    .line 53
    .line 54
    const/16 v0, 0x17

    .line 55
    .line 56
    invoke-static {v0, p3, p2}, Lm0/F;->b(IILm0/h;)Lcom/google/android/gms/internal/play_billing/S1;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    invoke-virtual {p1, p2}, Lb2/a;->A(Lcom/google/android/gms/internal/play_billing/S1;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :catchall_1
    const-string p1, "BillingBroadcastManager"

    .line 65
    .line 66
    const-string p2, "Failed parsing Api failure."

    .line 67
    .line 68
    invoke-static {p1, p2}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 11

    .line 1
    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x1

    .line 7
    const-string v2, "BillingBroadcastManager"

    .line 8
    .line 9
    iget-object v3, p0, Lm0/I;->c:LS1/d;

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    const-string p1, "Bundle is null."

    .line 14
    .line 15
    invoke-static {v2, p1}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object p1, v3, LS1/d;->e:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p1, Lb2/a;

    .line 21
    .line 22
    sget-object p2, Lm0/H;->i:Lm0/h;

    .line 23
    .line 24
    const/16 v2, 0xb

    .line 25
    .line 26
    invoke-static {v2, v1, p2}, Lm0/F;->b(IILm0/h;)Lcom/google/android/gms/internal/play_billing/S1;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {p1, v1}, Lb2/a;->A(Lcom/google/android/gms/internal/play_billing/S1;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, v3, LS1/d;->c:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p1, Lb0/n;

    .line 36
    .line 37
    if-eqz p1, :cond_9

    .line 38
    .line 39
    invoke-virtual {p1, p2, v0}, Lb0/n;->j(Lm0/h;Ljava/util/List;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    invoke-static {p2, v2}, Lcom/google/android/gms/internal/play_billing/q0;->d(Landroid/content/Intent;Ljava/lang/String;)Lm0/h;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    const-string v5, "INTENT_SOURCE"

    .line 52
    .line 53
    invoke-virtual {p1, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    const-string v6, "LAUNCH_BILLING_FLOW"

    .line 58
    .line 59
    invoke-static {v5, v6}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    if-eq v1, v5, :cond_1

    .line 64
    .line 65
    move v5, v1

    .line 66
    goto :goto_0

    .line 67
    :cond_1
    const/4 v5, 0x2

    .line 68
    :goto_0
    const-string v6, "com.android.vending.billing.PURCHASES_UPDATED"

    .line 69
    .line 70
    invoke-virtual {p2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v6

    .line 74
    const/4 v7, 0x0

    .line 75
    if-nez v6, :cond_a

    .line 76
    .line 77
    const-string v6, "com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED"

    .line 78
    .line 79
    invoke-virtual {p2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v6

    .line 83
    if-eqz v6, :cond_2

    .line 84
    .line 85
    goto/16 :goto_2

    .line 86
    .line 87
    :cond_2
    const-string v6, "com.android.vending.billing.ALTERNATIVE_BILLING"

    .line 88
    .line 89
    invoke-virtual {p2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result p2

    .line 93
    if-eqz p2, :cond_9

    .line 94
    .line 95
    iget p2, v4, Lm0/h;->a:I

    .line 96
    .line 97
    if-eqz p2, :cond_3

    .line 98
    .line 99
    invoke-virtual {p0, p1, v4, v5}, Lm0/I;->c(Landroid/os/Bundle;Lm0/h;I)V

    .line 100
    .line 101
    .line 102
    iget-object p1, v3, LS1/d;->c:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast p1, Lb0/n;

    .line 105
    .line 106
    sget-object p2, Lcom/google/android/gms/internal/play_billing/D;->g:Lcom/google/android/gms/internal/play_billing/A;

    .line 107
    .line 108
    sget-object p2, Lcom/google/android/gms/internal/play_billing/T;->j:Lcom/google/android/gms/internal/play_billing/T;

    .line 109
    .line 110
    invoke-virtual {p1, v4, p2}, Lb0/n;->j(Lm0/h;Ljava/util/List;)V

    .line 111
    .line 112
    .line 113
    return-void

    .line 114
    :cond_3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 115
    .line 116
    .line 117
    iget-object p2, v3, LS1/d;->c:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast p2, Lb0/n;

    .line 120
    .line 121
    iget-object v4, v3, LS1/d;->d:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast v4, LI1/g;

    .line 124
    .line 125
    iget-object v3, v3, LS1/d;->e:Ljava/lang/Object;

    .line 126
    .line 127
    check-cast v3, Lb2/a;

    .line 128
    .line 129
    if-eqz v4, :cond_8

    .line 130
    .line 131
    const-string v6, "ALTERNATIVE_BILLING_USER_CHOICE_DATA"

    .line 132
    .line 133
    invoke-virtual {p1, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    if-eqz p1, :cond_7

    .line 138
    .line 139
    if-eqz v4, :cond_4

    .line 140
    .line 141
    :try_start_0
    new-instance v0, Lb2/a;

    .line 142
    .line 143
    invoke-direct {v0, p1}, Lb2/a;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v4, v0}, LI1/g;->b(Lb2/a;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 147
    .line 148
    .line 149
    invoke-static {v5}, Lm0/F;->d(I)Lcom/google/android/gms/internal/play_billing/U1;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    invoke-virtual {v3, p1}, Lb2/a;->C(Lcom/google/android/gms/internal/play_billing/U1;)V

    .line 154
    .line 155
    .line 156
    return-void

    .line 157
    :cond_4
    :try_start_1
    new-instance v4, Lorg/json/JSONObject;

    .line 158
    .line 159
    invoke-direct {v4, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    const-string v6, "products"

    .line 163
    .line 164
    invoke-virtual {v4, v6}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    new-instance v6, Ljava/util/ArrayList;

    .line 169
    .line 170
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 171
    .line 172
    .line 173
    if-eqz v4, :cond_6

    .line 174
    .line 175
    :goto_1
    invoke-virtual {v4}, Lorg/json/JSONArray;->length()I

    .line 176
    .line 177
    .line 178
    move-result v8

    .line 179
    if-ge v7, v8, :cond_6

    .line 180
    .line 181
    invoke-virtual {v4, v7}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 182
    .line 183
    .line 184
    move-result-object v8

    .line 185
    if-eqz v8, :cond_5

    .line 186
    .line 187
    new-instance v9, Lm0/A;

    .line 188
    .line 189
    invoke-direct {v9, v8}, Lm0/A;-><init>(Lorg/json/JSONObject;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    .line 193
    .line 194
    .line 195
    :cond_5
    add-int/2addr v7, v1

    .line 196
    goto :goto_1

    .line 197
    :cond_6
    throw v0

    .line 198
    :catch_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 199
    .line 200
    const-string v1, "Error when parsing invalid user choice data: ["

    .line 201
    .line 202
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    const-string p1, "]"

    .line 209
    .line 210
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 211
    .line 212
    .line 213
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object p1

    .line 217
    invoke-static {v2, p1}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    sget-object p1, Lm0/H;->i:Lm0/h;

    .line 221
    .line 222
    const/16 v0, 0x11

    .line 223
    .line 224
    invoke-static {v0, v5, p1}, Lm0/F;->b(IILm0/h;)Lcom/google/android/gms/internal/play_billing/S1;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    invoke-virtual {v3, v0}, Lb2/a;->A(Lcom/google/android/gms/internal/play_billing/S1;)V

    .line 229
    .line 230
    .line 231
    sget-object v0, Lcom/google/android/gms/internal/play_billing/D;->g:Lcom/google/android/gms/internal/play_billing/A;

    .line 232
    .line 233
    sget-object v0, Lcom/google/android/gms/internal/play_billing/T;->j:Lcom/google/android/gms/internal/play_billing/T;

    .line 234
    .line 235
    invoke-virtual {p2, p1, v0}, Lb0/n;->j(Lm0/h;Ljava/util/List;)V

    .line 236
    .line 237
    .line 238
    return-void

    .line 239
    :cond_7
    const-string p1, "Couldn\'t find alternative billing user choice data in bundle."

    .line 240
    .line 241
    invoke-static {v2, p1}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    sget-object p1, Lm0/H;->i:Lm0/h;

    .line 245
    .line 246
    const/16 v0, 0x10

    .line 247
    .line 248
    invoke-static {v0, v5, p1}, Lm0/F;->b(IILm0/h;)Lcom/google/android/gms/internal/play_billing/S1;

    .line 249
    .line 250
    .line 251
    move-result-object v0

    .line 252
    invoke-virtual {v3, v0}, Lb2/a;->A(Lcom/google/android/gms/internal/play_billing/S1;)V

    .line 253
    .line 254
    .line 255
    sget-object v0, Lcom/google/android/gms/internal/play_billing/D;->g:Lcom/google/android/gms/internal/play_billing/A;

    .line 256
    .line 257
    sget-object v0, Lcom/google/android/gms/internal/play_billing/T;->j:Lcom/google/android/gms/internal/play_billing/T;

    .line 258
    .line 259
    invoke-virtual {p2, p1, v0}, Lb0/n;->j(Lm0/h;Ljava/util/List;)V

    .line 260
    .line 261
    .line 262
    return-void

    .line 263
    :cond_8
    const-string p1, "AlternativeBillingListener and UserChoiceBillingListener is null."

    .line 264
    .line 265
    invoke-static {v2, p1}, Lcom/google/android/gms/internal/play_billing/q0;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 266
    .line 267
    .line 268
    sget-object p1, Lm0/H;->i:Lm0/h;

    .line 269
    .line 270
    const/16 v0, 0x4d

    .line 271
    .line 272
    invoke-static {v0, v5, p1}, Lm0/F;->b(IILm0/h;)Lcom/google/android/gms/internal/play_billing/S1;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    invoke-virtual {v3, v0}, Lb2/a;->A(Lcom/google/android/gms/internal/play_billing/S1;)V

    .line 277
    .line 278
    .line 279
    sget-object v0, Lcom/google/android/gms/internal/play_billing/D;->g:Lcom/google/android/gms/internal/play_billing/A;

    .line 280
    .line 281
    sget-object v0, Lcom/google/android/gms/internal/play_billing/T;->j:Lcom/google/android/gms/internal/play_billing/T;

    .line 282
    .line 283
    invoke-virtual {p2, p1, v0}, Lb0/n;->j(Lm0/h;Ljava/util/List;)V

    .line 284
    .line 285
    .line 286
    :cond_9
    return-void

    .line 287
    :cond_a
    :goto_2
    const-string p2, "INAPP_PURCHASE_DATA_LIST"

    .line 288
    .line 289
    invoke-virtual {p1, p2}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 290
    .line 291
    .line 292
    move-result-object p2

    .line 293
    const-string v2, "INAPP_DATA_SIGNATURE_LIST"

    .line 294
    .line 295
    invoke-virtual {p1, v2}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 296
    .line 297
    .line 298
    move-result-object v2

    .line 299
    new-instance v6, Ljava/util/ArrayList;

    .line 300
    .line 301
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 302
    .line 303
    .line 304
    const-string v8, "BillingHelper"

    .line 305
    .line 306
    if-eqz p2, :cond_d

    .line 307
    .line 308
    if-nez v2, :cond_b

    .line 309
    .line 310
    goto :goto_4

    .line 311
    :cond_b
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 312
    .line 313
    .line 314
    move-result v0

    .line 315
    new-instance v9, Ljava/lang/StringBuilder;

    .line 316
    .line 317
    const-string v10, "Found purchase list of "

    .line 318
    .line 319
    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 323
    .line 324
    .line 325
    const-string v0, " items"

    .line 326
    .line 327
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 328
    .line 329
    .line 330
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    invoke-static {v8, v0}, Lcom/google/android/gms/internal/play_billing/q0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    :goto_3
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 338
    .line 339
    .line 340
    move-result v0

    .line 341
    if-ge v7, v0, :cond_f

    .line 342
    .line 343
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 344
    .line 345
    .line 346
    move-result v0

    .line 347
    if-ge v7, v0, :cond_f

    .line 348
    .line 349
    invoke-interface {p2, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    check-cast v0, Ljava/lang/String;

    .line 354
    .line 355
    invoke-interface {v2, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    move-result-object v8

    .line 359
    check-cast v8, Ljava/lang/String;

    .line 360
    .line 361
    invoke-static {v0, v8}, Lcom/google/android/gms/internal/play_billing/q0;->j(Ljava/lang/String;Ljava/lang/String;)Lcom/android/billingclient/api/Purchase;

    .line 362
    .line 363
    .line 364
    move-result-object v0

    .line 365
    if-eqz v0, :cond_c

    .line 366
    .line 367
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 368
    .line 369
    .line 370
    :cond_c
    add-int/2addr v7, v1

    .line 371
    goto :goto_3

    .line 372
    :cond_d
    :goto_4
    const-string p2, "INAPP_PURCHASE_DATA"

    .line 373
    .line 374
    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object p2

    .line 378
    const-string v1, "INAPP_DATA_SIGNATURE"

    .line 379
    .line 380
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 381
    .line 382
    .line 383
    move-result-object v1

    .line 384
    invoke-static {p2, v1}, Lcom/google/android/gms/internal/play_billing/q0;->j(Ljava/lang/String;Ljava/lang/String;)Lcom/android/billingclient/api/Purchase;

    .line 385
    .line 386
    .line 387
    move-result-object p2

    .line 388
    if-nez p2, :cond_e

    .line 389
    .line 390
    const-string p2, "Couldn\'t find single purchase data as well."

    .line 391
    .line 392
    invoke-static {v8, p2}, Lcom/google/android/gms/internal/play_billing/q0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 393
    .line 394
    .line 395
    goto :goto_5

    .line 396
    :cond_e
    invoke-virtual {v6, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 397
    .line 398
    .line 399
    :cond_f
    move-object v0, v6

    .line 400
    :goto_5
    iget p2, v4, Lm0/h;->a:I

    .line 401
    .line 402
    if-nez p2, :cond_10

    .line 403
    .line 404
    iget-object p1, v3, LS1/d;->e:Ljava/lang/Object;

    .line 405
    .line 406
    check-cast p1, Lb2/a;

    .line 407
    .line 408
    invoke-static {v5}, Lm0/F;->d(I)Lcom/google/android/gms/internal/play_billing/U1;

    .line 409
    .line 410
    .line 411
    move-result-object p2

    .line 412
    invoke-virtual {p1, p2}, Lb2/a;->C(Lcom/google/android/gms/internal/play_billing/U1;)V

    .line 413
    .line 414
    .line 415
    goto :goto_6

    .line 416
    :cond_10
    invoke-virtual {p0, p1, v4, v5}, Lm0/I;->c(Landroid/os/Bundle;Lm0/h;I)V

    .line 417
    .line 418
    .line 419
    :goto_6
    iget-object p1, v3, LS1/d;->c:Ljava/lang/Object;

    .line 420
    .line 421
    check-cast p1, Lb0/n;

    .line 422
    .line 423
    invoke-virtual {p1, v4, v0}, Lb0/n;->j(Lm0/h;Ljava/util/List;)V

    .line 424
    .line 425
    .line 426
    return-void
.end method
