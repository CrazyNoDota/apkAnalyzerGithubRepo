.class public final synthetic Lm2/X;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic f:I

.field public final synthetic g:Lm2/a0;

.field public final synthetic h:Landroid/webkit/WebView;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lm2/a0;Landroid/webkit/WebView;Landroid/webkit/HttpAuthHandler;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, Lm2/X;->f:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lm2/X;->g:Lm2/a0;

    iput-object p2, p0, Lm2/X;->h:Landroid/webkit/WebView;

    iput-object p3, p0, Lm2/X;->k:Ljava/lang/Object;

    iput-object p4, p0, Lm2/X;->i:Ljava/lang/String;

    iput-object p5, p0, Lm2/X;->j:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Lm2/a0;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, Lm2/X;->f:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lm2/X;->g:Lm2/a0;

    iput-object p2, p0, Lm2/X;->h:Landroid/webkit/WebView;

    iput-object p3, p0, Lm2/X;->i:Ljava/lang/String;

    iput-object p4, p0, Lm2/X;->j:Ljava/lang/String;

    iput-object p5, p0, Lm2/X;->k:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 11

    .line 1
    iget v0, p0, Lm2/X;->f:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Lm2/q;

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    invoke-direct {v0, v1}, Lm2/q;-><init>(I)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lm2/X;->g:Lm2/a0;

    .line 13
    .line 14
    iget-object v2, v1, Lm2/a0;->a:Lm2/o;

    .line 15
    .line 16
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    iget-object v3, p0, Lm2/X;->h:Landroid/webkit/WebView;

    .line 20
    .line 21
    const-string v4, "webViewArg"

    .line 22
    .line 23
    invoke-static {v3, v4}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object v4, p0, Lm2/X;->k:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v4, Landroid/webkit/HttpAuthHandler;

    .line 29
    .line 30
    const-string v5, "handlerArg"

    .line 31
    .line 32
    invoke-static {v4, v5}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object v5, p0, Lm2/X;->i:Ljava/lang/String;

    .line 36
    .line 37
    const-string v6, "hostArg"

    .line 38
    .line 39
    invoke-static {v5, v6}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    iget-object v6, p0, Lm2/X;->j:Ljava/lang/String;

    .line 43
    .line 44
    const-string v7, "realmArg"

    .line 45
    .line 46
    invoke-static {v6, v7}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    iget-object v2, v2, Lm2/o;->a:LI1/E;

    .line 50
    .line 51
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    iget-object v7, v2, LI1/E;->h:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v7, Lm2/d;

    .line 57
    .line 58
    invoke-virtual {v7, v1}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v7

    .line 62
    if-nez v7, :cond_0

    .line 63
    .line 64
    const-string v0, ""

    .line 65
    .line 66
    const-string v1, "missing-instance-error"

    .line 67
    .line 68
    const-string v2, "Callback to `WebViewClient.onReceivedHttpAuthRequest` failed because native instance was not in the instance manager."

    .line 69
    .line 70
    invoke-static {v1, v2, v0}, Lk/d0;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_0
    invoke-virtual {v2}, LI1/E;->d()Lb2/l;

    .line 75
    .line 76
    .line 77
    move-result-object v7

    .line 78
    new-instance v8, LI1/C;

    .line 79
    .line 80
    const-string v9, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpAuthRequest"

    .line 81
    .line 82
    const/4 v10, 0x0

    .line 83
    iget-object v2, v2, LI1/E;->g:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v2, Lb2/g;

    .line 86
    .line 87
    invoke-direct {v8, v2, v9, v7, v10}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 88
    .line 89
    .line 90
    filled-new-array {v1, v3, v4, v5, v6}, [Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    invoke-static {v1}, Lq2/e;->N([Ljava/lang/Object;)Ljava/util/List;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    new-instance v2, Lm2/C;

    .line 99
    .line 100
    const/16 v3, 0x1c

    .line 101
    .line 102
    invoke-direct {v2, v3, v0}, Lm2/C;-><init>(ILjava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v8, v1, v2}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 106
    .line 107
    .line 108
    :goto_0
    return-void

    .line 109
    :pswitch_0
    new-instance v0, Lm2/q;

    .line 110
    .line 111
    const/4 v1, 0x2

    .line 112
    invoke-direct {v0, v1}, Lm2/q;-><init>(I)V

    .line 113
    .line 114
    .line 115
    iget-object v1, p0, Lm2/X;->g:Lm2/a0;

    .line 116
    .line 117
    iget-object v2, v1, Lm2/a0;->a:Lm2/o;

    .line 118
    .line 119
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 120
    .line 121
    .line 122
    iget-object v3, p0, Lm2/X;->h:Landroid/webkit/WebView;

    .line 123
    .line 124
    const-string v4, "viewArg"

    .line 125
    .line 126
    invoke-static {v3, v4}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    iget-object v4, p0, Lm2/X;->i:Ljava/lang/String;

    .line 130
    .line 131
    const-string v5, "realmArg"

    .line 132
    .line 133
    invoke-static {v4, v5}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    iget-object v5, p0, Lm2/X;->k:Ljava/lang/Object;

    .line 137
    .line 138
    check-cast v5, Ljava/lang/String;

    .line 139
    .line 140
    const-string v6, "argsArg"

    .line 141
    .line 142
    invoke-static {v5, v6}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    iget-object v2, v2, Lm2/o;->a:LI1/E;

    .line 146
    .line 147
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 148
    .line 149
    .line 150
    iget-object v6, v2, LI1/E;->h:Ljava/lang/Object;

    .line 151
    .line 152
    check-cast v6, Lm2/d;

    .line 153
    .line 154
    invoke-virtual {v6, v1}, Lm2/d;->d(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v6

    .line 158
    if-nez v6, :cond_1

    .line 159
    .line 160
    const-string v0, ""

    .line 161
    .line 162
    const-string v1, "missing-instance-error"

    .line 163
    .line 164
    const-string v2, "Callback to `WebViewClient.onReceivedLoginRequest` failed because native instance was not in the instance manager."

    .line 165
    .line 166
    invoke-static {v1, v2, v0}, Lk/d0;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    goto :goto_1

    .line 170
    :cond_1
    invoke-virtual {v2}, LI1/E;->d()Lb2/l;

    .line 171
    .line 172
    .line 173
    move-result-object v6

    .line 174
    new-instance v7, LI1/C;

    .line 175
    .line 176
    const-string v8, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedLoginRequest"

    .line 177
    .line 178
    const/4 v9, 0x0

    .line 179
    iget-object v2, v2, LI1/E;->g:Ljava/lang/Object;

    .line 180
    .line 181
    check-cast v2, Lb2/g;

    .line 182
    .line 183
    invoke-direct {v7, v2, v8, v6, v9}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 184
    .line 185
    .line 186
    iget-object v2, p0, Lm2/X;->j:Ljava/lang/String;

    .line 187
    .line 188
    filled-new-array {v1, v3, v4, v2, v5}, [Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    invoke-static {v1}, Lq2/e;->N([Ljava/lang/Object;)Ljava/util/List;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    new-instance v2, Lm2/C;

    .line 197
    .line 198
    const/16 v3, 0x15

    .line 199
    .line 200
    invoke-direct {v2, v3, v0}, Lm2/C;-><init>(ILjava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v7, v1, v2}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 204
    .line 205
    .line 206
    :goto_1
    return-void

    .line 207
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
