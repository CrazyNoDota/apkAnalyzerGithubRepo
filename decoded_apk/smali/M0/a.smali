.class public abstract LM0/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static a:Landroid/content/Context; = null

.field public static b:Ljava/lang/Boolean; = null

.field public static c:Z = false

.field public static d:Ljava/lang/reflect/Method;

.field public static e:Landroid/content/Context;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static A(Lb2/g;Lm2/d;)V
    .locals 5

    .line 1
    const-string v0, "binaryMessenger"

    .line 2
    .line 3
    invoke-static {p0, v0}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LI1/C;

    .line 7
    .line 8
    sget-object v1, Lm2/g;->b:Lp2/f;

    .line 9
    .line 10
    invoke-virtual {v1}, Lp2/f;->a()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    check-cast v2, Lb2/l;

    .line 15
    .line 16
    const-string v3, "dev.flutter.pigeon.webview_flutter_android.PigeonInternalInstanceManager.removeStrongReference"

    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    invoke-direct {v0, p0, v3, v2, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 20
    .line 21
    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    new-instance v2, Lm2/e;

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    invoke-direct {v2, p1, v3}, Lm2/e;-><init>(Lm2/d;I)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v2}, LI1/C;->p(Lb2/c;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-virtual {v0, v4}, LI1/C;->p(Lb2/c;)V

    .line 35
    .line 36
    .line 37
    :goto_0
    new-instance v0, LI1/C;

    .line 38
    .line 39
    invoke-virtual {v1}, Lp2/f;->a()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Lb2/l;

    .line 44
    .line 45
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.PigeonInternalInstanceManager.clear"

    .line 46
    .line 47
    invoke-direct {v0, p0, v2, v1, v4}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 48
    .line 49
    .line 50
    if-eqz p1, :cond_1

    .line 51
    .line 52
    new-instance p0, Lm2/e;

    .line 53
    .line 54
    const/4 v1, 0x1

    .line 55
    invoke-direct {p0, p1, v1}, Lm2/e;-><init>(Lm2/d;I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, p0}, LI1/C;->p(Lb2/c;)V

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_1
    invoke-virtual {v0, v4}, LI1/C;->p(Lb2/c;)V

    .line 63
    .line 64
    .line 65
    :goto_1
    return-void
.end method

.method public static B(Lb2/g;Lm2/k;)V
    .locals 5

    .line 1
    const-string v0, "binaryMessenger"

    .line 2
    .line 3
    invoke-static {p0, v0}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object v0, p1, Lm2/k;->a:LI1/E;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, LI1/E;->d()Lb2/l;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance v0, Lm2/b;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 20
    .line 21
    .line 22
    :goto_0
    new-instance v1, LI1/C;

    .line 23
    .line 24
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.ClientCertRequest.cancel"

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 28
    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    new-instance v2, Lm2/z;

    .line 33
    .line 34
    const/4 v4, 0x0

    .line 35
    invoke-direct {v2, p1, v4}, Lm2/z;-><init>(Lm2/k;I)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v2}, LI1/C;->p(Lb2/c;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 43
    .line 44
    .line 45
    :goto_1
    new-instance v1, LI1/C;

    .line 46
    .line 47
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.ClientCertRequest.ignore"

    .line 48
    .line 49
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 50
    .line 51
    .line 52
    if-eqz p1, :cond_2

    .line 53
    .line 54
    new-instance v2, Lm2/z;

    .line 55
    .line 56
    const/4 v4, 0x1

    .line 57
    invoke-direct {v2, p1, v4}, Lm2/z;-><init>(Lm2/k;I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1, v2}, LI1/C;->p(Lb2/c;)V

    .line 61
    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_2
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 65
    .line 66
    .line 67
    :goto_2
    new-instance v1, LI1/C;

    .line 68
    .line 69
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.ClientCertRequest.proceed"

    .line 70
    .line 71
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 72
    .line 73
    .line 74
    if-eqz p1, :cond_3

    .line 75
    .line 76
    new-instance p0, Lm2/z;

    .line 77
    .line 78
    const/4 v0, 0x2

    .line 79
    invoke-direct {p0, p1, v0}, Lm2/z;-><init>(Lm2/k;I)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1, p0}, LI1/C;->p(Lb2/c;)V

    .line 83
    .line 84
    .line 85
    goto :goto_3

    .line 86
    :cond_3
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 87
    .line 88
    .line 89
    :goto_3
    return-void
.end method

.method public static C(Lb2/g;Lm2/o;)V
    .locals 5

    .line 1
    const-string v0, "binaryMessenger"

    .line 2
    .line 3
    invoke-static {p0, v0}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object v0, p1, Lm2/o;->a:LI1/E;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, LI1/E;->d()Lb2/l;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance v0, Lm2/b;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 20
    .line 21
    .line 22
    :goto_0
    new-instance v1, LI1/C;

    .line 23
    .line 24
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.View.scrollTo"

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 28
    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    new-instance v2, Lm2/I;

    .line 33
    .line 34
    const/4 v4, 0x0

    .line 35
    invoke-direct {v2, p1, v4}, Lm2/I;-><init>(Lm2/o;I)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v2}, LI1/C;->p(Lb2/c;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 43
    .line 44
    .line 45
    :goto_1
    new-instance v1, LI1/C;

    .line 46
    .line 47
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.View.scrollBy"

    .line 48
    .line 49
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 50
    .line 51
    .line 52
    if-eqz p1, :cond_2

    .line 53
    .line 54
    new-instance v2, Lm2/I;

    .line 55
    .line 56
    const/4 v4, 0x1

    .line 57
    invoke-direct {v2, p1, v4}, Lm2/I;-><init>(Lm2/o;I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1, v2}, LI1/C;->p(Lb2/c;)V

    .line 61
    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_2
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 65
    .line 66
    .line 67
    :goto_2
    new-instance v1, LI1/C;

    .line 68
    .line 69
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.View.getScrollPosition"

    .line 70
    .line 71
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 72
    .line 73
    .line 74
    if-eqz p1, :cond_3

    .line 75
    .line 76
    new-instance v2, Lm2/I;

    .line 77
    .line 78
    const/4 v4, 0x2

    .line 79
    invoke-direct {v2, p1, v4}, Lm2/I;-><init>(Lm2/o;I)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1, v2}, LI1/C;->p(Lb2/c;)V

    .line 83
    .line 84
    .line 85
    goto :goto_3

    .line 86
    :cond_3
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 87
    .line 88
    .line 89
    :goto_3
    new-instance v1, LI1/C;

    .line 90
    .line 91
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.View.setVerticalScrollBarEnabled"

    .line 92
    .line 93
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 94
    .line 95
    .line 96
    if-eqz p1, :cond_4

    .line 97
    .line 98
    new-instance v2, Lm2/I;

    .line 99
    .line 100
    const/4 v4, 0x3

    .line 101
    invoke-direct {v2, p1, v4}, Lm2/I;-><init>(Lm2/o;I)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v1, v2}, LI1/C;->p(Lb2/c;)V

    .line 105
    .line 106
    .line 107
    goto :goto_4

    .line 108
    :cond_4
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 109
    .line 110
    .line 111
    :goto_4
    new-instance v1, LI1/C;

    .line 112
    .line 113
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.View.setHorizontalScrollBarEnabled"

    .line 114
    .line 115
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 116
    .line 117
    .line 118
    if-eqz p1, :cond_5

    .line 119
    .line 120
    new-instance v2, Lm2/I;

    .line 121
    .line 122
    const/4 v4, 0x4

    .line 123
    invoke-direct {v2, p1, v4}, Lm2/I;-><init>(Lm2/o;I)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v1, v2}, LI1/C;->p(Lb2/c;)V

    .line 127
    .line 128
    .line 129
    goto :goto_5

    .line 130
    :cond_5
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 131
    .line 132
    .line 133
    :goto_5
    new-instance v1, LI1/C;

    .line 134
    .line 135
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.View.setOverScrollMode"

    .line 136
    .line 137
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 138
    .line 139
    .line 140
    if-eqz p1, :cond_6

    .line 141
    .line 142
    new-instance p0, Lm2/I;

    .line 143
    .line 144
    const/4 v0, 0x5

    .line 145
    invoke-direct {p0, p1, v0}, Lm2/I;-><init>(Lm2/o;I)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v1, p0}, LI1/C;->p(Lb2/c;)V

    .line 149
    .line 150
    .line 151
    goto :goto_6

    .line 152
    :cond_6
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 153
    .line 154
    .line 155
    :goto_6
    return-void
.end method

.method public static D(Lb2/g;Lm2/k;)V
    .locals 5

    .line 1
    const-string v0, "binaryMessenger"

    .line 2
    .line 3
    invoke-static {p0, v0}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object v0, p1, Lm2/k;->a:LI1/E;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, LI1/E;->d()Lb2/l;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance v0, Lm2/b;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 20
    .line 21
    .line 22
    :goto_0
    new-instance v1, LI1/C;

    .line 23
    .line 24
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.useHttpAuthUsernamePassword"

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 28
    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    new-instance v2, Lm2/E;

    .line 33
    .line 34
    const/4 v4, 0x0

    .line 35
    invoke-direct {v2, p1, v4}, Lm2/E;-><init>(Lm2/k;I)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v2}, LI1/C;->p(Lb2/c;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 43
    .line 44
    .line 45
    :goto_1
    new-instance v1, LI1/C;

    .line 46
    .line 47
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.cancel"

    .line 48
    .line 49
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 50
    .line 51
    .line 52
    if-eqz p1, :cond_2

    .line 53
    .line 54
    new-instance v2, Lm2/E;

    .line 55
    .line 56
    const/4 v4, 0x1

    .line 57
    invoke-direct {v2, p1, v4}, Lm2/E;-><init>(Lm2/k;I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1, v2}, LI1/C;->p(Lb2/c;)V

    .line 61
    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_2
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 65
    .line 66
    .line 67
    :goto_2
    new-instance v1, LI1/C;

    .line 68
    .line 69
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.proceed"

    .line 70
    .line 71
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 72
    .line 73
    .line 74
    if-eqz p1, :cond_3

    .line 75
    .line 76
    new-instance p0, Lm2/E;

    .line 77
    .line 78
    const/4 v0, 0x2

    .line 79
    invoke-direct {p0, p1, v0}, Lm2/E;-><init>(Lm2/k;I)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1, p0}, LI1/C;->p(Lb2/c;)V

    .line 83
    .line 84
    .line 85
    goto :goto_3

    .line 86
    :cond_3
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 87
    .line 88
    .line 89
    :goto_3
    return-void
.end method

.method public static E(Lb2/g;Lm2/k;)V
    .locals 5

    .line 1
    const-string v0, "binaryMessenger"

    .line 2
    .line 3
    invoke-static {p0, v0}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object v0, p1, Lm2/k;->a:LI1/E;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, LI1/E;->d()Lb2/l;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance v0, Lm2/b;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 20
    .line 21
    .line 22
    :goto_0
    new-instance v1, LI1/C;

    .line 23
    .line 24
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.WebView.pigeon_defaultConstructor"

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 28
    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    new-instance v2, Lm2/M;

    .line 33
    .line 34
    const/4 v4, 0x0

    .line 35
    invoke-direct {v2, p1, v4}, Lm2/M;-><init>(Lm2/k;I)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v2}, LI1/C;->p(Lb2/c;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 43
    .line 44
    .line 45
    :goto_1
    new-instance v1, LI1/C;

    .line 46
    .line 47
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.WebView.settings"

    .line 48
    .line 49
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 50
    .line 51
    .line 52
    if-eqz p1, :cond_2

    .line 53
    .line 54
    new-instance v2, Lm2/M;

    .line 55
    .line 56
    const/4 v4, 0x2

    .line 57
    invoke-direct {v2, p1, v4}, Lm2/M;-><init>(Lm2/k;I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1, v2}, LI1/C;->p(Lb2/c;)V

    .line 61
    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_2
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 65
    .line 66
    .line 67
    :goto_2
    new-instance v1, LI1/C;

    .line 68
    .line 69
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.WebView.loadData"

    .line 70
    .line 71
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 72
    .line 73
    .line 74
    if-eqz p1, :cond_3

    .line 75
    .line 76
    new-instance v2, Lm2/M;

    .line 77
    .line 78
    const/4 v4, 0x6

    .line 79
    invoke-direct {v2, p1, v4}, Lm2/M;-><init>(Lm2/k;I)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1, v2}, LI1/C;->p(Lb2/c;)V

    .line 83
    .line 84
    .line 85
    goto :goto_3

    .line 86
    :cond_3
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 87
    .line 88
    .line 89
    :goto_3
    new-instance v1, LI1/C;

    .line 90
    .line 91
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.WebView.loadDataWithBaseUrl"

    .line 92
    .line 93
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 94
    .line 95
    .line 96
    if-eqz p1, :cond_4

    .line 97
    .line 98
    new-instance v2, Lm2/M;

    .line 99
    .line 100
    const/4 v4, 0x7

    .line 101
    invoke-direct {v2, p1, v4}, Lm2/M;-><init>(Lm2/k;I)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v1, v2}, LI1/C;->p(Lb2/c;)V

    .line 105
    .line 106
    .line 107
    goto :goto_4

    .line 108
    :cond_4
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 109
    .line 110
    .line 111
    :goto_4
    new-instance v1, LI1/C;

    .line 112
    .line 113
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.WebView.loadUrl"

    .line 114
    .line 115
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 116
    .line 117
    .line 118
    if-eqz p1, :cond_5

    .line 119
    .line 120
    new-instance v2, Lm2/M;

    .line 121
    .line 122
    const/16 v4, 0x8

    .line 123
    .line 124
    invoke-direct {v2, p1, v4}, Lm2/M;-><init>(Lm2/k;I)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v1, v2}, LI1/C;->p(Lb2/c;)V

    .line 128
    .line 129
    .line 130
    goto :goto_5

    .line 131
    :cond_5
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 132
    .line 133
    .line 134
    :goto_5
    new-instance v1, LI1/C;

    .line 135
    .line 136
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.WebView.postUrl"

    .line 137
    .line 138
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 139
    .line 140
    .line 141
    if-eqz p1, :cond_6

    .line 142
    .line 143
    new-instance v2, Lm2/M;

    .line 144
    .line 145
    const/16 v4, 0x9

    .line 146
    .line 147
    invoke-direct {v2, p1, v4}, Lm2/M;-><init>(Lm2/k;I)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v1, v2}, LI1/C;->p(Lb2/c;)V

    .line 151
    .line 152
    .line 153
    goto :goto_6

    .line 154
    :cond_6
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 155
    .line 156
    .line 157
    :goto_6
    new-instance v1, LI1/C;

    .line 158
    .line 159
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.WebView.getUrl"

    .line 160
    .line 161
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 162
    .line 163
    .line 164
    if-eqz p1, :cond_7

    .line 165
    .line 166
    new-instance v2, Lm2/M;

    .line 167
    .line 168
    const/16 v4, 0xa

    .line 169
    .line 170
    invoke-direct {v2, p1, v4}, Lm2/M;-><init>(Lm2/k;I)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v1, v2}, LI1/C;->p(Lb2/c;)V

    .line 174
    .line 175
    .line 176
    goto :goto_7

    .line 177
    :cond_7
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 178
    .line 179
    .line 180
    :goto_7
    new-instance v1, LI1/C;

    .line 181
    .line 182
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.WebView.canGoBack"

    .line 183
    .line 184
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 185
    .line 186
    .line 187
    if-eqz p1, :cond_8

    .line 188
    .line 189
    new-instance v2, Lm2/M;

    .line 190
    .line 191
    const/16 v4, 0xc

    .line 192
    .line 193
    invoke-direct {v2, p1, v4}, Lm2/M;-><init>(Lm2/k;I)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v1, v2}, LI1/C;->p(Lb2/c;)V

    .line 197
    .line 198
    .line 199
    goto :goto_8

    .line 200
    :cond_8
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 201
    .line 202
    .line 203
    :goto_8
    new-instance v1, LI1/C;

    .line 204
    .line 205
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.WebView.canGoForward"

    .line 206
    .line 207
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 208
    .line 209
    .line 210
    if-eqz p1, :cond_9

    .line 211
    .line 212
    new-instance v2, Lm2/M;

    .line 213
    .line 214
    const/16 v4, 0xd

    .line 215
    .line 216
    invoke-direct {v2, p1, v4}, Lm2/M;-><init>(Lm2/k;I)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v1, v2}, LI1/C;->p(Lb2/c;)V

    .line 220
    .line 221
    .line 222
    goto :goto_9

    .line 223
    :cond_9
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 224
    .line 225
    .line 226
    :goto_9
    new-instance v1, LI1/C;

    .line 227
    .line 228
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.WebView.goBack"

    .line 229
    .line 230
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 231
    .line 232
    .line 233
    if-eqz p1, :cond_a

    .line 234
    .line 235
    new-instance v2, Lm2/M;

    .line 236
    .line 237
    const/16 v4, 0xe

    .line 238
    .line 239
    invoke-direct {v2, p1, v4}, Lm2/M;-><init>(Lm2/k;I)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {v1, v2}, LI1/C;->p(Lb2/c;)V

    .line 243
    .line 244
    .line 245
    goto :goto_a

    .line 246
    :cond_a
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 247
    .line 248
    .line 249
    :goto_a
    new-instance v1, LI1/C;

    .line 250
    .line 251
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.WebView.goForward"

    .line 252
    .line 253
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 254
    .line 255
    .line 256
    if-eqz p1, :cond_b

    .line 257
    .line 258
    new-instance v2, Lm2/M;

    .line 259
    .line 260
    const/16 v4, 0xb

    .line 261
    .line 262
    invoke-direct {v2, p1, v4}, Lm2/M;-><init>(Lm2/k;I)V

    .line 263
    .line 264
    .line 265
    invoke-virtual {v1, v2}, LI1/C;->p(Lb2/c;)V

    .line 266
    .line 267
    .line 268
    goto :goto_b

    .line 269
    :cond_b
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 270
    .line 271
    .line 272
    :goto_b
    new-instance v1, LI1/C;

    .line 273
    .line 274
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.WebView.reload"

    .line 275
    .line 276
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 277
    .line 278
    .line 279
    if-eqz p1, :cond_c

    .line 280
    .line 281
    new-instance v2, Lm2/M;

    .line 282
    .line 283
    const/16 v4, 0xf

    .line 284
    .line 285
    invoke-direct {v2, p1, v4}, Lm2/M;-><init>(Lm2/k;I)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v1, v2}, LI1/C;->p(Lb2/c;)V

    .line 289
    .line 290
    .line 291
    goto :goto_c

    .line 292
    :cond_c
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 293
    .line 294
    .line 295
    :goto_c
    new-instance v1, LI1/C;

    .line 296
    .line 297
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.WebView.clearCache"

    .line 298
    .line 299
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 300
    .line 301
    .line 302
    if-eqz p1, :cond_d

    .line 303
    .line 304
    new-instance v2, Lm2/M;

    .line 305
    .line 306
    const/16 v4, 0x10

    .line 307
    .line 308
    invoke-direct {v2, p1, v4}, Lm2/M;-><init>(Lm2/k;I)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {v1, v2}, LI1/C;->p(Lb2/c;)V

    .line 312
    .line 313
    .line 314
    goto :goto_d

    .line 315
    :cond_d
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 316
    .line 317
    .line 318
    :goto_d
    new-instance v1, LI1/C;

    .line 319
    .line 320
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.WebView.evaluateJavascript"

    .line 321
    .line 322
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 323
    .line 324
    .line 325
    if-eqz p1, :cond_e

    .line 326
    .line 327
    new-instance v2, Lm2/M;

    .line 328
    .line 329
    const/16 v4, 0x11

    .line 330
    .line 331
    invoke-direct {v2, p1, v4}, Lm2/M;-><init>(Lm2/k;I)V

    .line 332
    .line 333
    .line 334
    invoke-virtual {v1, v2}, LI1/C;->p(Lb2/c;)V

    .line 335
    .line 336
    .line 337
    goto :goto_e

    .line 338
    :cond_e
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 339
    .line 340
    .line 341
    :goto_e
    new-instance v1, LI1/C;

    .line 342
    .line 343
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.WebView.getTitle"

    .line 344
    .line 345
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 346
    .line 347
    .line 348
    if-eqz p1, :cond_f

    .line 349
    .line 350
    new-instance v2, Lm2/M;

    .line 351
    .line 352
    const/16 v4, 0x12

    .line 353
    .line 354
    invoke-direct {v2, p1, v4}, Lm2/M;-><init>(Lm2/k;I)V

    .line 355
    .line 356
    .line 357
    invoke-virtual {v1, v2}, LI1/C;->p(Lb2/c;)V

    .line 358
    .line 359
    .line 360
    goto :goto_f

    .line 361
    :cond_f
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 362
    .line 363
    .line 364
    :goto_f
    new-instance v1, LI1/C;

    .line 365
    .line 366
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.WebView.setWebContentsDebuggingEnabled"

    .line 367
    .line 368
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 369
    .line 370
    .line 371
    if-eqz p1, :cond_10

    .line 372
    .line 373
    new-instance v2, Lm2/M;

    .line 374
    .line 375
    const/16 v4, 0x13

    .line 376
    .line 377
    invoke-direct {v2, p1, v4}, Lm2/M;-><init>(Lm2/k;I)V

    .line 378
    .line 379
    .line 380
    invoke-virtual {v1, v2}, LI1/C;->p(Lb2/c;)V

    .line 381
    .line 382
    .line 383
    goto :goto_10

    .line 384
    :cond_10
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 385
    .line 386
    .line 387
    :goto_10
    new-instance v1, LI1/C;

    .line 388
    .line 389
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.WebView.setWebViewClient"

    .line 390
    .line 391
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 392
    .line 393
    .line 394
    if-eqz p1, :cond_11

    .line 395
    .line 396
    new-instance v2, Lm2/M;

    .line 397
    .line 398
    const/16 v4, 0x14

    .line 399
    .line 400
    invoke-direct {v2, p1, v4}, Lm2/M;-><init>(Lm2/k;I)V

    .line 401
    .line 402
    .line 403
    invoke-virtual {v1, v2}, LI1/C;->p(Lb2/c;)V

    .line 404
    .line 405
    .line 406
    goto :goto_11

    .line 407
    :cond_11
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 408
    .line 409
    .line 410
    :goto_11
    new-instance v1, LI1/C;

    .line 411
    .line 412
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.WebView.addJavaScriptChannel"

    .line 413
    .line 414
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 415
    .line 416
    .line 417
    if-eqz p1, :cond_12

    .line 418
    .line 419
    new-instance v2, Lm2/M;

    .line 420
    .line 421
    const/16 v4, 0x15

    .line 422
    .line 423
    invoke-direct {v2, p1, v4}, Lm2/M;-><init>(Lm2/k;I)V

    .line 424
    .line 425
    .line 426
    invoke-virtual {v1, v2}, LI1/C;->p(Lb2/c;)V

    .line 427
    .line 428
    .line 429
    goto :goto_12

    .line 430
    :cond_12
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 431
    .line 432
    .line 433
    :goto_12
    new-instance v1, LI1/C;

    .line 434
    .line 435
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.WebView.removeJavaScriptChannel"

    .line 436
    .line 437
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 438
    .line 439
    .line 440
    if-eqz p1, :cond_13

    .line 441
    .line 442
    new-instance v2, Lm2/M;

    .line 443
    .line 444
    const/16 v4, 0x16

    .line 445
    .line 446
    invoke-direct {v2, p1, v4}, Lm2/M;-><init>(Lm2/k;I)V

    .line 447
    .line 448
    .line 449
    invoke-virtual {v1, v2}, LI1/C;->p(Lb2/c;)V

    .line 450
    .line 451
    .line 452
    goto :goto_13

    .line 453
    :cond_13
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 454
    .line 455
    .line 456
    :goto_13
    new-instance v1, LI1/C;

    .line 457
    .line 458
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.WebView.setDownloadListener"

    .line 459
    .line 460
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 461
    .line 462
    .line 463
    if-eqz p1, :cond_14

    .line 464
    .line 465
    new-instance v2, Lm2/M;

    .line 466
    .line 467
    const/4 v4, 0x1

    .line 468
    invoke-direct {v2, p1, v4}, Lm2/M;-><init>(Lm2/k;I)V

    .line 469
    .line 470
    .line 471
    invoke-virtual {v1, v2}, LI1/C;->p(Lb2/c;)V

    .line 472
    .line 473
    .line 474
    goto :goto_14

    .line 475
    :cond_14
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 476
    .line 477
    .line 478
    :goto_14
    new-instance v1, LI1/C;

    .line 479
    .line 480
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.WebView.setWebChromeClient"

    .line 481
    .line 482
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 483
    .line 484
    .line 485
    if-eqz p1, :cond_15

    .line 486
    .line 487
    new-instance v2, Lm2/M;

    .line 488
    .line 489
    const/4 v4, 0x3

    .line 490
    invoke-direct {v2, p1, v4}, Lm2/M;-><init>(Lm2/k;I)V

    .line 491
    .line 492
    .line 493
    invoke-virtual {v1, v2}, LI1/C;->p(Lb2/c;)V

    .line 494
    .line 495
    .line 496
    goto :goto_15

    .line 497
    :cond_15
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 498
    .line 499
    .line 500
    :goto_15
    new-instance v1, LI1/C;

    .line 501
    .line 502
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.WebView.setBackgroundColor"

    .line 503
    .line 504
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 505
    .line 506
    .line 507
    if-eqz p1, :cond_16

    .line 508
    .line 509
    new-instance v2, Lm2/M;

    .line 510
    .line 511
    const/4 v4, 0x4

    .line 512
    invoke-direct {v2, p1, v4}, Lm2/M;-><init>(Lm2/k;I)V

    .line 513
    .line 514
    .line 515
    invoke-virtual {v1, v2}, LI1/C;->p(Lb2/c;)V

    .line 516
    .line 517
    .line 518
    goto :goto_16

    .line 519
    :cond_16
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 520
    .line 521
    .line 522
    :goto_16
    new-instance v1, LI1/C;

    .line 523
    .line 524
    const-string v2, "dev.flutter.pigeon.webview_flutter_android.WebView.destroy"

    .line 525
    .line 526
    invoke-direct {v1, p0, v2, v0, v3}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 527
    .line 528
    .line 529
    if-eqz p1, :cond_17

    .line 530
    .line 531
    new-instance p0, Lm2/M;

    .line 532
    .line 533
    const/4 v0, 0x5

    .line 534
    invoke-direct {p0, p1, v0}, Lm2/M;-><init>(Lm2/k;I)V

    .line 535
    .line 536
    .line 537
    invoke-virtual {v1, p0}, LI1/C;->p(Lb2/c;)V

    .line 538
    .line 539
    .line 540
    goto :goto_17

    .line 541
    :cond_17
    invoke-virtual {v1, v3}, LI1/C;->p(Lb2/c;)V

    .line 542
    .line 543
    .line 544
    :goto_17
    return-void
.end method

.method public static F(Landroid/content/Intent;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_2

    .line 3
    .line 4
    const-string v1, "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT"

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    if-nez p0, :cond_1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const-string v0, "google.c.a.e"

    .line 25
    .line 26
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    const-string v0, "1"

    .line 31
    .line 32
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    :cond_2
    :goto_0
    return v0
.end method

.method public static G(Lz2/p;LI2/a;LI2/a;)V
    .locals 1

    .line 1
    :try_start_0
    check-cast p0, Lt2/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lt2/b;->c(Ljava/lang/Object;Lr2/d;)Lr2/d;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, LM0/a;->u(Lr2/d;)Lr2/d;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    sget-object p1, Lp2/h;->a:Lp2/h;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-static {p0, p1, v0}, LN2/a;->h(Lr2/d;Ljava/lang/Object;Lz2/l;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception p0

    .line 19
    invoke-static {p0}, LT2/a;->l(Ljava/lang/Throwable;)Lp2/d;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p2, p1}, LI2/a;->m(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    throw p0
.end method

.method public static H(Ljava/lang/String;)Li2/t;
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x360a33

    .line 6
    .line 7
    .line 8
    if-eq v0, v1, :cond_1

    .line 9
    .line 10
    const v1, 0x5fb1edc

    .line 11
    .line 12
    .line 13
    if-eq v0, v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const-string v0, "inapp"

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const-string v0, "subs"

    .line 23
    .line 24
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    if-eqz p0, :cond_2

    .line 29
    .line 30
    sget-object p0, Li2/t;->h:Li2/t;

    .line 31
    .line 32
    return-object p0

    .line 33
    :cond_2
    :goto_0
    sget-object p0, Li2/t;->g:Li2/t;

    .line 34
    .line 35
    return-object p0
.end method

.method public static I(Ljava/util/List;)Ljava/util/ArrayList;
    .locals 4

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_3

    .line 15
    .line 16
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Li2/z;

    .line 21
    .line 22
    new-instance v2, Lm0/a;

    .line 23
    .line 24
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    iget-object v3, v1, Li2/z;->a:Ljava/lang/String;

    .line 28
    .line 29
    iput-object v3, v2, Lm0/a;->a:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v1, v1, Li2/z;->b:Li2/t;

    .line 32
    .line 33
    invoke-static {v1}, LM0/a;->J(Li2/t;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iput-object v1, v2, Lm0/a;->b:Ljava/lang/String;

    .line 38
    .line 39
    const-string v3, "first_party"

    .line 40
    .line 41
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-nez v1, :cond_2

    .line 46
    .line 47
    iget-object v1, v2, Lm0/a;->a:Ljava/lang/String;

    .line 48
    .line 49
    if-eqz v1, :cond_1

    .line 50
    .line 51
    iget-object v1, v2, Lm0/a;->b:Ljava/lang/String;

    .line 52
    .line 53
    if-eqz v1, :cond_0

    .line 54
    .line 55
    new-instance v1, Lm0/n;

    .line 56
    .line 57
    invoke-direct {v1, v2}, Lm0/n;-><init>(Lm0/a;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 65
    .line 66
    const-string v0, "Product type must be provided."

    .line 67
    .line 68
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw p0

    .line 72
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 73
    .line 74
    const-string v0, "Product id must be provided."

    .line 75
    .line 76
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    throw p0

    .line 80
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 81
    .line 82
    const-string v0, "Serialized doc id must be provided for first party products."

    .line 83
    .line 84
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    throw p0

    .line 88
    :cond_3
    return-object v0
.end method

.method public static J(Li2/t;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    const-string p0, "subs"

    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    new-instance v0, Li2/b;

    .line 14
    .line 15
    new-instance v1, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    const-string v2, "Unknown product type: "

    .line 18
    .line 19
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    const/4 v1, 0x0

    .line 30
    const-string v2, "UNKNOWN_TYPE"

    .line 31
    .line 32
    invoke-direct {v0, v2, p0, v1}, Li2/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    throw v0

    .line 36
    :cond_1
    const-string p0, "inapp"

    .line 37
    .line 38
    return-object p0
.end method

.method public static final K(Ljava/lang/String;Lz2/a;)Z
    .locals 3

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    const-string v1, "ReflectionGuard"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    :try_start_0
    invoke-interface {p1}, Lz2/a;->a()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Ljava/lang/Boolean;

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    invoke-static {v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    :cond_0
    move v2, p1

    .line 24
    goto :goto_0

    .line 25
    :catch_0
    if-nez p0, :cond_1

    .line 26
    .line 27
    move-object p0, v0

    .line 28
    :cond_1
    const-string p1, "NoSuchMethod: "

    .line 29
    .line 30
    invoke-virtual {p1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-static {v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :catch_1
    if-nez p0, :cond_2

    .line 39
    .line 40
    move-object p0, v0

    .line 41
    :cond_2
    const-string p1, "ClassNotFound: "

    .line 42
    .line 43
    invoke-virtual {p1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-static {v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 48
    .line 49
    .line 50
    :goto_0
    return v2
.end method

.method public static L(Ljava/lang/Throwable;)Ljava/util/ArrayList;
    .locals 3

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    new-instance v1, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    const-string v2, "Cause: "

    .line 28
    .line 29
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v2, ", Stacktrace: "

    .line 40
    .line 41
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-static {p0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    return-object v0
.end method

.method public static M(LW0/h;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LW0/h;->f()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LW0/h;->c()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    move-object v0, p0

    .line 13
    check-cast v0, LW0/q;

    .line 14
    .line 15
    iget-boolean v0, v0, LW0/q;->d:Z

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    new-instance p0, Ljava/util/concurrent/CancellationException;

    .line 20
    .line 21
    const-string v0, "Task is already canceled"

    .line 22
    .line 23
    invoke-direct {p0, v0}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0

    .line 27
    :cond_1
    new-instance v0, Ljava/util/concurrent/ExecutionException;

    .line 28
    .line 29
    invoke-virtual {p0}, LW0/h;->b()Ljava/lang/Exception;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-direct {v0, p0}, Ljava/util/concurrent/ExecutionException;-><init>(Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    throw v0
.end method

.method public static a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "exception"

    .line 7
    .line 8
    invoke-static {p1, v0}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    if-eq p0, p1, :cond_2

    .line 12
    .line 13
    sget-object v0, Lv2/a;->a:Ljava/lang/Integer;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/16 v1, 0x13

    .line 22
    .line 23
    if-lt v0, v1, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object v0, Lu2/a;->a:Ljava/lang/reflect/Method;

    .line 27
    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {v0, p0, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    :goto_0
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 39
    .line 40
    .line 41
    :cond_2
    :goto_1
    return-void
.end method

.method public static b(LW0/h;)Ljava/lang/Object;
    .locals 5

    .line 1
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eq v0, v1, :cond_1

    .line 10
    .line 11
    invoke-static {}, LG0/o;->e()V

    .line 12
    .line 13
    .line 14
    const-string v0, "Task must not be null"

    .line 15
    .line 16
    invoke-static {p0, v0}, LG0/o;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, LW0/h;->e()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-static {p0}, LM0/a;->M(LW0/h;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0

    .line 30
    :cond_0
    new-instance v0, LW0/k;

    .line 31
    .line 32
    invoke-direct {v0}, LW0/k;-><init>()V

    .line 33
    .line 34
    .line 35
    sget-object v1, LW0/j;->b:LW0/o;

    .line 36
    .line 37
    invoke-virtual {p0, v1, v0}, LW0/h;->a(Ljava/util/concurrent/Executor;LW0/e;)LW0/q;

    .line 38
    .line 39
    .line 40
    move-object v2, p0

    .line 41
    check-cast v2, LW0/q;

    .line 42
    .line 43
    new-instance v3, LW0/m;

    .line 44
    .line 45
    invoke-direct {v3, v1, v0}, LW0/m;-><init>(LW0/o;LW0/d;)V

    .line 46
    .line 47
    .line 48
    iget-object v4, v2, LW0/q;->b:LF0/u;

    .line 49
    .line 50
    invoke-virtual {v4, v3}, LF0/u;->e(LW0/n;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2}, LW0/q;->p()V

    .line 54
    .line 55
    .line 56
    new-instance v3, LW0/m;

    .line 57
    .line 58
    invoke-direct {v3, v1, v0}, LW0/m;-><init>(LW0/o;LW0/b;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v4, v3}, LF0/u;->e(LW0/n;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v2}, LW0/q;->p()V

    .line 65
    .line 66
    .line 67
    iget-object v0, v0, LW0/k;->f:Ljava/util/concurrent/CountDownLatch;

    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->await()V

    .line 70
    .line 71
    .line 72
    invoke-static {p0}, LM0/a;->M(LW0/h;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    return-object p0

    .line 77
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 78
    .line 79
    const-string v0, "Must not be called on the main application thread"

    .line 80
    .line 81
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw p0
.end method

.method public static c(LW0/q;JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;
    .locals 4

    .line 1
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eq v0, v1, :cond_2

    .line 10
    .line 11
    invoke-static {}, LG0/o;->e()V

    .line 12
    .line 13
    .line 14
    const-string v0, "Task must not be null"

    .line 15
    .line 16
    invoke-static {p0, v0}, LG0/o;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v0, "TimeUnit must not be null"

    .line 20
    .line 21
    invoke-static {p3, v0}, LG0/o;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, LW0/q;->e()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    invoke-static {p0}, LM0/a;->M(LW0/h;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0

    .line 35
    :cond_0
    new-instance v0, LW0/k;

    .line 36
    .line 37
    invoke-direct {v0}, LW0/k;-><init>()V

    .line 38
    .line 39
    .line 40
    sget-object v1, LW0/j;->b:LW0/o;

    .line 41
    .line 42
    invoke-virtual {p0, v1, v0}, LW0/q;->a(Ljava/util/concurrent/Executor;LW0/e;)LW0/q;

    .line 43
    .line 44
    .line 45
    new-instance v2, LW0/m;

    .line 46
    .line 47
    invoke-direct {v2, v1, v0}, LW0/m;-><init>(LW0/o;LW0/d;)V

    .line 48
    .line 49
    .line 50
    iget-object v3, p0, LW0/q;->b:LF0/u;

    .line 51
    .line 52
    invoke-virtual {v3, v2}, LF0/u;->e(LW0/n;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, LW0/q;->p()V

    .line 56
    .line 57
    .line 58
    new-instance v2, LW0/m;

    .line 59
    .line 60
    invoke-direct {v2, v1, v0}, LW0/m;-><init>(LW0/o;LW0/b;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v3, v2}, LF0/u;->e(LW0/n;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0}, LW0/q;->p()V

    .line 67
    .line 68
    .line 69
    iget-object v0, v0, LW0/k;->f:Ljava/util/concurrent/CountDownLatch;

    .line 70
    .line 71
    invoke-virtual {v0, p1, p2, p3}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    if-eqz p1, :cond_1

    .line 76
    .line 77
    invoke-static {p0}, LM0/a;->M(LW0/h;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    return-object p0

    .line 82
    :cond_1
    new-instance p0, Ljava/util/concurrent/TimeoutException;

    .line 83
    .line 84
    const-string p1, "Timed out waiting for Task"

    .line 85
    .line 86
    invoke-direct {p0, p1}, Ljava/util/concurrent/TimeoutException;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    throw p0

    .line 90
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 91
    .line 92
    const-string p1, "Must not be called on the main application thread"

    .line 93
    .line 94
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    throw p0
.end method

.method public static d(Ljava/util/concurrent/Executor;Ljava/util/concurrent/Callable;)LW0/q;
    .locals 3

    .line 1
    const-string v0, "Executor must not be null"

    .line 2
    .line 3
    invoke-static {p0, v0}, LG0/o;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LW0/q;

    .line 7
    .line 8
    invoke-direct {v0}, LW0/q;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v1, LC0/j;

    .line 12
    .line 13
    const/16 v2, 0x9

    .line 14
    .line 15
    invoke-direct {v1, v0, v2, p1}, LC0/j;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public static e(I)V
    .locals 6

    .line 1
    new-instance v0, LE2/c;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/16 v2, 0x24

    .line 5
    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, LE2/a;-><init>(III)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p0}, LE2/c;->g(I)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 18
    .line 19
    const-string v4, "radix "

    .line 20
    .line 21
    const-string v5, " was not in valid range "

    .line 22
    .line 23
    invoke-static {p0, v4, v5}, Lk/d0;->d(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    new-instance v4, LE2/c;

    .line 28
    .line 29
    invoke-direct {v4, v1, v2, v3}, LE2/a;-><init>(III)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw v0
.end method

.method public static k(Landroid/view/View;Landroid/view/KeyEvent;)Z
    .locals 4

    .line 1
    sget-object v0, LB/B;->a:Ljava/lang/reflect/Field;

    .line 2
    .line 3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 4
    .line 5
    const/16 v1, 0x1c

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-lt v0, v1, :cond_0

    .line 9
    .line 10
    goto/16 :goto_1

    .line 11
    .line 12
    :cond_0
    sget-object v0, LB/A;->d:Ljava/util/ArrayList;

    .line 13
    .line 14
    const v0, 0x7f0800ca

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, LB/A;

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    new-instance v1, LB/A;

    .line 27
    .line 28
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object v3, v1, LB/A;->a:Ljava/util/WeakHashMap;

    .line 32
    .line 33
    iput-object v3, v1, LB/A;->b:Landroid/util/SparseArray;

    .line 34
    .line 35
    iput-object v3, v1, LB/A;->c:Ljava/lang/ref/WeakReference;

    .line 36
    .line 37
    invoke-virtual {p0, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    iget-object p0, v1, LB/A;->c:Ljava/lang/ref/WeakReference;

    .line 41
    .line 42
    if-eqz p0, :cond_2

    .line 43
    .line 44
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    if-ne p0, p1, :cond_2

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    new-instance p0, Ljava/lang/ref/WeakReference;

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iput-object p0, v1, LB/A;->c:Ljava/lang/ref/WeakReference;

    .line 57
    .line 58
    iget-object p0, v1, LB/A;->b:Landroid/util/SparseArray;

    .line 59
    .line 60
    if-nez p0, :cond_3

    .line 61
    .line 62
    new-instance p0, Landroid/util/SparseArray;

    .line 63
    .line 64
    invoke-direct {p0}, Landroid/util/SparseArray;-><init>()V

    .line 65
    .line 66
    .line 67
    iput-object p0, v1, LB/A;->b:Landroid/util/SparseArray;

    .line 68
    .line 69
    :cond_3
    iget-object p0, v1, LB/A;->b:Landroid/util/SparseArray;

    .line 70
    .line 71
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getAction()I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    const/4 v1, 0x1

    .line 76
    if-ne v0, v1, :cond_4

    .line 77
    .line 78
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    invoke-virtual {p0, v0}, Landroid/util/SparseArray;->indexOfKey(I)I

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-ltz v0, :cond_4

    .line 87
    .line 88
    invoke-virtual {p0, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    check-cast v3, Ljava/lang/ref/WeakReference;

    .line 93
    .line 94
    invoke-virtual {p0, v0}, Landroid/util/SparseArray;->removeAt(I)V

    .line 95
    .line 96
    .line 97
    :cond_4
    if-nez v3, :cond_5

    .line 98
    .line 99
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    invoke-virtual {p0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    move-object v3, p0

    .line 108
    check-cast v3, Ljava/lang/ref/WeakReference;

    .line 109
    .line 110
    :cond_5
    if-eqz v3, :cond_8

    .line 111
    .line 112
    invoke-virtual {v3}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    check-cast p0, Landroid/view/View;

    .line 117
    .line 118
    if-eqz p0, :cond_7

    .line 119
    .line 120
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    if-eqz p1, :cond_7

    .line 125
    .line 126
    const p1, 0x7f0800cb

    .line 127
    .line 128
    .line 129
    invoke-virtual {p0, p1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    check-cast p0, Ljava/util/ArrayList;

    .line 134
    .line 135
    if-eqz p0, :cond_7

    .line 136
    .line 137
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 138
    .line 139
    .line 140
    move-result p1

    .line 141
    sub-int/2addr p1, v1

    .line 142
    if-gez p1, :cond_6

    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_6
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 150
    .line 151
    .line 152
    new-instance p0, Ljava/lang/ClassCastException;

    .line 153
    .line 154
    invoke-direct {p0}, Ljava/lang/ClassCastException;-><init>()V

    .line 155
    .line 156
    .line 157
    throw p0

    .line 158
    :cond_7
    :goto_0
    move v2, v1

    .line 159
    :cond_8
    :goto_1
    return v2
.end method

.method public static l(Ljava/lang/reflect/Method;LA2/e;)Z
    .locals 1

    .line 1
    invoke-interface {p1}, LA2/d;->a()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>"

    .line 6
    .line 7
    invoke-static {p1, v0}, LA2/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method public static n(Ljava/lang/String;)LR2/b;
    .locals 3

    .line 1
    new-instance v0, LR2/b;

    .line 2
    .line 3
    sget-object v1, LH2/a;->a:Ljava/nio/charset/Charset;

    .line 4
    .line 5
    invoke-virtual {p0, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "this as java.lang.String).getBytes(charset)"

    .line 10
    .line 11
    invoke-static {v1, v2}, LA2/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, v1}, LR2/b;-><init>([B)V

    .line 15
    .line 16
    .line 17
    iput-object p0, v0, LR2/b;->h:Ljava/lang/String;

    .line 18
    .line 19
    return-object v0
.end method

.method public static o(Landroidx/datastore/preferences/protobuf/g;)Ljava/lang/String;
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/datastore/preferences/protobuf/g;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    invoke-virtual {p0}, Landroidx/datastore/preferences/protobuf/g;->size()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-ge v1, v2, :cond_4

    .line 16
    .line 17
    invoke-virtual {p0, v1}, Landroidx/datastore/preferences/protobuf/g;->g(I)B

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const/16 v3, 0x22

    .line 22
    .line 23
    if-eq v2, v3, :cond_3

    .line 24
    .line 25
    const/16 v3, 0x27

    .line 26
    .line 27
    if-eq v2, v3, :cond_2

    .line 28
    .line 29
    const/16 v3, 0x5c

    .line 30
    .line 31
    if-eq v2, v3, :cond_1

    .line 32
    .line 33
    packed-switch v2, :pswitch_data_0

    .line 34
    .line 35
    .line 36
    const/16 v4, 0x20

    .line 37
    .line 38
    if-lt v2, v4, :cond_0

    .line 39
    .line 40
    const/16 v4, 0x7e

    .line 41
    .line 42
    if-gt v2, v4, :cond_0

    .line 43
    .line 44
    int-to-char v2, v2

    .line 45
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_0
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    ushr-int/lit8 v3, v2, 0x6

    .line 53
    .line 54
    and-int/lit8 v3, v3, 0x3

    .line 55
    .line 56
    add-int/lit8 v3, v3, 0x30

    .line 57
    .line 58
    int-to-char v3, v3

    .line 59
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    ushr-int/lit8 v3, v2, 0x3

    .line 63
    .line 64
    and-int/lit8 v3, v3, 0x7

    .line 65
    .line 66
    add-int/lit8 v3, v3, 0x30

    .line 67
    .line 68
    int-to-char v3, v3

    .line 69
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    and-int/lit8 v2, v2, 0x7

    .line 73
    .line 74
    add-int/lit8 v2, v2, 0x30

    .line 75
    .line 76
    int-to-char v2, v2

    .line 77
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :pswitch_0
    const-string v2, "\\r"

    .line 82
    .line 83
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :pswitch_1
    const-string v2, "\\f"

    .line 88
    .line 89
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    goto :goto_1

    .line 93
    :pswitch_2
    const-string v2, "\\v"

    .line 94
    .line 95
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :pswitch_3
    const-string v2, "\\n"

    .line 100
    .line 101
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :pswitch_4
    const-string v2, "\\t"

    .line 106
    .line 107
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    goto :goto_1

    .line 111
    :pswitch_5
    const-string v2, "\\b"

    .line 112
    .line 113
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    goto :goto_1

    .line 117
    :pswitch_6
    const-string v2, "\\a"

    .line 118
    .line 119
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_1
    const-string v2, "\\\\"

    .line 124
    .line 125
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_2
    const-string v2, "\\\'"

    .line 130
    .line 131
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    goto :goto_1

    .line 135
    :cond_3
    const-string v2, "\\\""

    .line 136
    .line 137
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 141
    .line 142
    goto/16 :goto_0

    .line 143
    .line 144
    :cond_4
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    return-object p0

    .line 149
    :pswitch_data_0
    .packed-switch 0x7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static p()Ljava/lang/reflect/InvocationHandler;
    .locals 4

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1c

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    invoke-static {}, LB/e;->n()Ljava/lang/ClassLoader;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    :try_start_0
    const-class v0, Landroid/webkit/WebView;

    .line 14
    .line 15
    const-string v1, "getFactory"

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const/4 v1, 0x1

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v2, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    :goto_0
    const-string v1, "org.chromium.support_lib_glue.SupportLibReflectionUtil"

    .line 38
    .line 39
    const/4 v3, 0x0

    .line 40
    invoke-static {v1, v3, v0}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const-string v1, "createWebViewProviderFactory"

    .line 45
    .line 46
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0, v2, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    check-cast v0, Ljava/lang/reflect/InvocationHandler;

    .line 55
    .line 56
    return-object v0

    .line 57
    :catch_0
    move-exception v0

    .line 58
    goto :goto_1

    .line 59
    :catch_1
    move-exception v0

    .line 60
    goto :goto_1

    .line 61
    :catch_2
    move-exception v0

    .line 62
    :goto_1
    new-instance v1, Ljava/lang/RuntimeException;

    .line 63
    .line 64
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 65
    .line 66
    .line 67
    throw v1
.end method

.method public static r(Ljava/lang/Object;)LW0/q;
    .locals 1

    .line 1
    new-instance v0, LW0/q;

    .line 2
    .line 3
    invoke-direct {v0}, LW0/q;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, LW0/q;->m(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public static s(Lm0/h;)Li2/l;
    .locals 2

    .line 1
    iget v0, p0, Lm0/h;->a:I

    .line 2
    .line 3
    const/16 v1, 0xc

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    sget-object v1, Li2/k;->o:Li2/k;

    .line 8
    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    :pswitch_0
    goto :goto_0

    .line 13
    :pswitch_1
    sget-object v1, Li2/k;->q:Li2/k;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :pswitch_2
    sget-object v1, Li2/k;->p:Li2/k;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :pswitch_3
    sget-object v1, Li2/k;->n:Li2/k;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :pswitch_4
    sget-object v1, Li2/k;->m:Li2/k;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :pswitch_5
    sget-object v1, Li2/k;->l:Li2/k;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :pswitch_6
    sget-object v1, Li2/k;->k:Li2/k;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :pswitch_7
    sget-object v1, Li2/k;->j:Li2/k;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :pswitch_8
    sget-object v1, Li2/k;->i:Li2/k;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :pswitch_9
    sget-object v1, Li2/k;->h:Li2/k;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :pswitch_a
    sget-object v1, Li2/k;->g:Li2/k;

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    sget-object v1, Li2/k;->r:Li2/k;

    .line 44
    .line 45
    :goto_0
    iget-object p0, p0, Lm0/h;->b:Ljava/lang/String;

    .line 46
    .line 47
    new-instance v0, Li2/l;

    .line 48
    .line 49
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object v1, v0, Li2/l;->a:Li2/k;

    .line 53
    .line 54
    if-eqz p0, :cond_1

    .line 55
    .line 56
    iput-object p0, v0, Li2/l;->b:Ljava/lang/String;

    .line 57
    .line 58
    return-object v0

    .line 59
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 60
    .line 61
    const-string v0, "Nonnull field \"debugMessage\" is null."

    .line 62
    .line 63
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw p0

    .line 67
    :pswitch_data_0
    .packed-switch -0x2
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_0
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public static t(Ljava/util/List;)Ljava/util/List;
    .locals 21

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0

    .line 8
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-interface/range {p0 .. p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_14

    .line 22
    .line 23
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Lcom/android/billingclient/api/Purchase;

    .line 28
    .line 29
    iget-object v3, v2, Lcom/android/billingclient/api/Purchase;->c:Lorg/json/JSONObject;

    .line 30
    .line 31
    const-string v4, "orderId"

    .line 32
    .line 33
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-eqz v4, :cond_1

    .line 42
    .line 43
    const/4 v3, 0x0

    .line 44
    :cond_1
    iget-object v4, v2, Lcom/android/billingclient/api/Purchase;->c:Lorg/json/JSONObject;

    .line 45
    .line 46
    const-string v6, "packageName"

    .line 47
    .line 48
    invoke-virtual {v4, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    const-string v7, "purchaseTime"

    .line 53
    .line 54
    invoke-virtual {v4, v7}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;)J

    .line 55
    .line 56
    .line 57
    move-result-wide v7

    .line 58
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 59
    .line 60
    .line 61
    move-result-object v7

    .line 62
    const-string v8, "purchaseToken"

    .line 63
    .line 64
    invoke-virtual {v4, v8}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v9

    .line 68
    const-string v10, "token"

    .line 69
    .line 70
    invoke-virtual {v4, v10, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v9

    .line 74
    new-instance v10, Ljava/util/ArrayList;

    .line 75
    .line 76
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 77
    .line 78
    .line 79
    const-string v11, "productIds"

    .line 80
    .line 81
    invoke-virtual {v4, v11}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 82
    .line 83
    .line 84
    move-result v12

    .line 85
    if-eqz v12, :cond_2

    .line 86
    .line 87
    invoke-virtual {v4, v11}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 88
    .line 89
    .line 90
    move-result-object v12

    .line 91
    if-eqz v12, :cond_3

    .line 92
    .line 93
    const/4 v14, 0x0

    .line 94
    :goto_1
    invoke-virtual {v12}, Lorg/json/JSONArray;->length()I

    .line 95
    .line 96
    .line 97
    move-result v15

    .line 98
    if-ge v14, v15, :cond_3

    .line 99
    .line 100
    invoke-virtual {v12, v14}, Lorg/json/JSONArray;->optString(I)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v15

    .line 104
    invoke-virtual {v10, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    add-int/lit8 v14, v14, 0x1

    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_2
    const-string v12, "productId"

    .line 111
    .line 112
    invoke-virtual {v4, v12}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 113
    .line 114
    .line 115
    move-result v14

    .line 116
    if-eqz v14, :cond_3

    .line 117
    .line 118
    invoke-virtual {v4, v12}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v12

    .line 122
    invoke-virtual {v10, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    :cond_3
    const-string v12, "autoRenewing"

    .line 126
    .line 127
    invoke-virtual {v4, v12}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 128
    .line 129
    .line 130
    move-result v12

    .line 131
    invoke-static {v12}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 132
    .line 133
    .line 134
    move-result-object v12

    .line 135
    const-string v14, "developerPayload"

    .line 136
    .line 137
    invoke-virtual {v4, v14}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v14

    .line 141
    const-string v15, "acknowledged"

    .line 142
    .line 143
    const/4 v5, 0x1

    .line 144
    invoke-virtual {v4, v15, v5}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 145
    .line 146
    .line 147
    move-result v15

    .line 148
    invoke-static {v15}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 149
    .line 150
    .line 151
    move-result-object v15

    .line 152
    const-string v13, "purchaseState"

    .line 153
    .line 154
    invoke-virtual {v4, v13, v5}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 155
    .line 156
    .line 157
    move-result v13

    .line 158
    const/4 v5, 0x4

    .line 159
    move-object/from16 v18, v1

    .line 160
    .line 161
    const/4 v1, 0x2

    .line 162
    if-eq v13, v5, :cond_4

    .line 163
    .line 164
    const/4 v5, 0x1

    .line 165
    goto :goto_2

    .line 166
    :cond_4
    move v5, v1

    .line 167
    :goto_2
    sget-object v13, Li2/x;->g:Li2/x;

    .line 168
    .line 169
    if-eqz v5, :cond_7

    .line 170
    .line 171
    move-object/from16 v19, v13

    .line 172
    .line 173
    const/4 v13, 0x1

    .line 174
    if-eq v5, v13, :cond_6

    .line 175
    .line 176
    if-eq v5, v1, :cond_5

    .line 177
    .line 178
    :goto_3
    move-object/from16 v1, v19

    .line 179
    .line 180
    goto :goto_4

    .line 181
    :cond_5
    sget-object v1, Li2/x;->i:Li2/x;

    .line 182
    .line 183
    goto :goto_4

    .line 184
    :cond_6
    sget-object v1, Li2/x;->h:Li2/x;

    .line 185
    .line 186
    goto :goto_4

    .line 187
    :cond_7
    move-object/from16 v19, v13

    .line 188
    .line 189
    const/4 v13, 0x1

    .line 190
    goto :goto_3

    .line 191
    :goto_4
    const-string v5, "quantity"

    .line 192
    .line 193
    invoke-virtual {v4, v5, v13}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 194
    .line 195
    .line 196
    move-result v5

    .line 197
    move-object v13, v0

    .line 198
    move-object/from16 v17, v1

    .line 199
    .line 200
    int-to-long v0, v5

    .line 201
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    const-string v1, "obfuscatedAccountId"

    .line 206
    .line 207
    invoke-virtual {v4, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    const-string v5, "obfuscatedProfileId"

    .line 212
    .line 213
    invoke-virtual {v4, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v5

    .line 217
    if-nez v1, :cond_8

    .line 218
    .line 219
    if-nez v5, :cond_8

    .line 220
    .line 221
    move-object/from16 v19, v13

    .line 222
    .line 223
    const/4 v13, 0x0

    .line 224
    goto :goto_5

    .line 225
    :cond_8
    move-object/from16 v19, v13

    .line 226
    .line 227
    new-instance v13, Lm0/a;

    .line 228
    .line 229
    invoke-direct {v13}, Ljava/lang/Object;-><init>()V

    .line 230
    .line 231
    .line 232
    iput-object v1, v13, Lm0/a;->a:Ljava/lang/String;

    .line 233
    .line 234
    iput-object v5, v13, Lm0/a;->b:Ljava/lang/String;

    .line 235
    .line 236
    :goto_5
    if-eqz v13, :cond_9

    .line 237
    .line 238
    new-instance v1, Li2/e;

    .line 239
    .line 240
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 241
    .line 242
    .line 243
    iget-object v5, v13, Lm0/a;->a:Ljava/lang/String;

    .line 244
    .line 245
    iput-object v5, v1, Li2/e;->a:Ljava/lang/String;

    .line 246
    .line 247
    iget-object v5, v13, Lm0/a;->b:Ljava/lang/String;

    .line 248
    .line 249
    iput-object v5, v1, Li2/e;->b:Ljava/lang/String;

    .line 250
    .line 251
    goto :goto_6

    .line 252
    :cond_9
    const/4 v1, 0x0

    .line 253
    :goto_6
    const-string v5, "pendingPurchaseUpdate"

    .line 254
    .line 255
    invoke-virtual {v4, v5}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 256
    .line 257
    .line 258
    move-result-object v4

    .line 259
    if-nez v4, :cond_a

    .line 260
    .line 261
    const/4 v5, 0x0

    .line 262
    goto :goto_7

    .line 263
    :cond_a
    new-instance v5, Lb0/o;

    .line 264
    .line 265
    const/16 v13, 0x9

    .line 266
    .line 267
    invoke-direct {v5, v13, v4}, Lb0/o;-><init>(ILjava/lang/Object;)V

    .line 268
    .line 269
    .line 270
    :goto_7
    const-string v4, "Nonnull field \"purchaseToken\" is null."

    .line 271
    .line 272
    if-eqz v5, :cond_e

    .line 273
    .line 274
    iget-object v5, v5, Lb0/o;->g:Ljava/lang/Object;

    .line 275
    .line 276
    check-cast v5, Lorg/json/JSONObject;

    .line 277
    .line 278
    invoke-virtual {v5, v8}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v8

    .line 282
    new-instance v13, Ljava/util/ArrayList;

    .line 283
    .line 284
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v5, v11}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 288
    .line 289
    .line 290
    move-result v20

    .line 291
    if-eqz v20, :cond_b

    .line 292
    .line 293
    invoke-virtual {v5, v11}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 294
    .line 295
    .line 296
    move-result-object v5

    .line 297
    if-eqz v5, :cond_b

    .line 298
    .line 299
    move-object/from16 v16, v1

    .line 300
    .line 301
    const/4 v11, 0x0

    .line 302
    :goto_8
    invoke-virtual {v5}, Lorg/json/JSONArray;->length()I

    .line 303
    .line 304
    .line 305
    move-result v1

    .line 306
    if-ge v11, v1, :cond_c

    .line 307
    .line 308
    invoke-virtual {v5, v11}, Lorg/json/JSONArray;->optString(I)Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object v1

    .line 312
    invoke-virtual {v13, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 313
    .line 314
    .line 315
    add-int/lit8 v11, v11, 0x1

    .line 316
    .line 317
    goto :goto_8

    .line 318
    :cond_b
    move-object/from16 v16, v1

    .line 319
    .line 320
    :cond_c
    new-instance v5, Li2/o;

    .line 321
    .line 322
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 323
    .line 324
    .line 325
    iput-object v13, v5, Li2/o;->a:Ljava/util/List;

    .line 326
    .line 327
    if-eqz v8, :cond_d

    .line 328
    .line 329
    iput-object v8, v5, Li2/o;->b:Ljava/lang/String;

    .line 330
    .line 331
    goto :goto_9

    .line 332
    :cond_d
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 333
    .line 334
    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    throw v0

    .line 338
    :cond_e
    move-object/from16 v16, v1

    .line 339
    .line 340
    const/4 v5, 0x0

    .line 341
    :goto_9
    new-instance v1, Li2/u;

    .line 342
    .line 343
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 344
    .line 345
    .line 346
    iput-object v3, v1, Li2/u;->a:Ljava/lang/String;

    .line 347
    .line 348
    if-eqz v6, :cond_13

    .line 349
    .line 350
    iput-object v6, v1, Li2/u;->b:Ljava/lang/String;

    .line 351
    .line 352
    iput-object v7, v1, Li2/u;->c:Ljava/lang/Long;

    .line 353
    .line 354
    if-eqz v9, :cond_12

    .line 355
    .line 356
    iput-object v9, v1, Li2/u;->d:Ljava/lang/String;

    .line 357
    .line 358
    iget-object v3, v2, Lcom/android/billingclient/api/Purchase;->b:Ljava/lang/String;

    .line 359
    .line 360
    if-eqz v3, :cond_11

    .line 361
    .line 362
    iput-object v3, v1, Li2/u;->e:Ljava/lang/String;

    .line 363
    .line 364
    iput-object v10, v1, Li2/u;->f:Ljava/util/List;

    .line 365
    .line 366
    iput-object v12, v1, Li2/u;->g:Ljava/lang/Boolean;

    .line 367
    .line 368
    iget-object v2, v2, Lcom/android/billingclient/api/Purchase;->a:Ljava/lang/String;

    .line 369
    .line 370
    if-eqz v2, :cond_10

    .line 371
    .line 372
    iput-object v2, v1, Li2/u;->h:Ljava/lang/String;

    .line 373
    .line 374
    if-eqz v14, :cond_f

    .line 375
    .line 376
    iput-object v14, v1, Li2/u;->i:Ljava/lang/String;

    .line 377
    .line 378
    iput-object v15, v1, Li2/u;->j:Ljava/lang/Boolean;

    .line 379
    .line 380
    iput-object v0, v1, Li2/u;->k:Ljava/lang/Long;

    .line 381
    .line 382
    move-object/from16 v0, v17

    .line 383
    .line 384
    iput-object v0, v1, Li2/u;->l:Li2/x;

    .line 385
    .line 386
    move-object/from16 v0, v16

    .line 387
    .line 388
    iput-object v0, v1, Li2/u;->m:Li2/e;

    .line 389
    .line 390
    iput-object v5, v1, Li2/u;->n:Li2/o;

    .line 391
    .line 392
    move-object/from16 v0, v19

    .line 393
    .line 394
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 395
    .line 396
    .line 397
    move-object/from16 v1, v18

    .line 398
    .line 399
    goto/16 :goto_0

    .line 400
    .line 401
    :cond_f
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 402
    .line 403
    const-string v1, "Nonnull field \"developerPayload\" is null."

    .line 404
    .line 405
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 406
    .line 407
    .line 408
    throw v0

    .line 409
    :cond_10
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 410
    .line 411
    const-string v1, "Nonnull field \"originalJson\" is null."

    .line 412
    .line 413
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 414
    .line 415
    .line 416
    throw v0

    .line 417
    :cond_11
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 418
    .line 419
    const-string v1, "Nonnull field \"signature\" is null."

    .line 420
    .line 421
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 422
    .line 423
    .line 424
    throw v0

    .line 425
    :cond_12
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 426
    .line 427
    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 428
    .line 429
    .line 430
    throw v0

    .line 431
    :cond_13
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 432
    .line 433
    const-string v1, "Nonnull field \"packageName\" is null."

    .line 434
    .line 435
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 436
    .line 437
    .line 438
    throw v0

    .line 439
    :cond_14
    return-object v0
.end method

.method public static u(Lr2/d;)Lr2/d;
    .locals 2

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p0, Lt2/b;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    move-object v0, p0

    .line 11
    check-cast v0, Lt2/b;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    if-eqz v0, :cond_2

    .line 16
    .line 17
    iget-object p0, v0, Lt2/b;->h:Lr2/d;

    .line 18
    .line 19
    if-nez p0, :cond_2

    .line 20
    .line 21
    invoke-virtual {v0}, Lt2/b;->h()Lr2/i;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    sget-object v1, Lr2/e;->f:Lr2/e;

    .line 26
    .line 27
    invoke-interface {p0, v1}, Lr2/i;->n(Lr2/h;)Lr2/g;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Lr2/f;

    .line 32
    .line 33
    if-eqz p0, :cond_1

    .line 34
    .line 35
    check-cast p0, LI2/s;

    .line 36
    .line 37
    new-instance v1, LN2/h;

    .line 38
    .line 39
    invoke-direct {v1, p0, v0}, LN2/h;-><init>(LI2/s;Lt2/b;)V

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    move-object v1, v0

    .line 44
    :goto_1
    iput-object v1, v0, Lt2/b;->h:Lr2/d;

    .line 45
    .line 46
    move-object p0, v1

    .line 47
    :cond_2
    return-object p0
.end method

.method public static v(Ljava/lang/Object;)Ljava/util/List;
    .locals 1

    .line 1
    invoke-static {p0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "singletonList(...)"

    .line 6
    .line 7
    invoke-static {p0, v0}, LA2/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public static w(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 5

    .line 1
    const-string v0, "FirebaseMessaging"

    .line 2
    .line 3
    :try_start_0
    invoke-static {}, Lm1/g;->d()Lm1/g;
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_2

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    new-instance p1, Landroid/os/Bundle;

    .line 9
    .line 10
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 11
    .line 12
    .line 13
    :cond_0
    new-instance v1, Landroid/os/Bundle;

    .line 14
    .line 15
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v2, "google.c.a.c_id"

    .line 19
    .line 20
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    const-string v3, "_nmid"

    .line 27
    .line 28
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    const-string v2, "google.c.a.c_l"

    .line 32
    .line 33
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    if-eqz v2, :cond_2

    .line 38
    .line 39
    const-string v3, "_nmn"

    .line 40
    .line 41
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    :cond_2
    const-string v2, "google.c.a.m_l"

    .line 45
    .line 46
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-nez v3, :cond_3

    .line 55
    .line 56
    const-string v3, "label"

    .line 57
    .line 58
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    :cond_3
    const-string v2, "google.c.a.m_c"

    .line 62
    .line 63
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    if-nez v3, :cond_4

    .line 72
    .line 73
    const-string v3, "message_channel"

    .line 74
    .line 75
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    :cond_4
    const-string v2, "from"

    .line 79
    .line 80
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    const/4 v3, 0x0

    .line 85
    if-eqz v2, :cond_5

    .line 86
    .line 87
    const-string v4, "/topics/"

    .line 88
    .line 89
    invoke-virtual {v2, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    if-eqz v4, :cond_5

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_5
    move-object v2, v3

    .line 97
    :goto_0
    if-eqz v2, :cond_6

    .line 98
    .line 99
    const-string v4, "_nt"

    .line 100
    .line 101
    invoke-virtual {v1, v4, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    :cond_6
    const-string v2, "google.c.a.ts"

    .line 105
    .line 106
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    if-eqz v2, :cond_7

    .line 111
    .line 112
    :try_start_1
    const-string v4, "_nmt"

    .line 113
    .line 114
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 115
    .line 116
    .line 117
    move-result v2

    .line 118
    invoke-virtual {v1, v4, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_0

    .line 119
    .line 120
    .line 121
    goto :goto_1

    .line 122
    :catch_0
    move-exception v2

    .line 123
    const-string v4, "Error while parsing timestamp in GCM event"

    .line 124
    .line 125
    invoke-static {v0, v4, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 126
    .line 127
    .line 128
    :cond_7
    :goto_1
    const-string v2, "google.c.a.udt"

    .line 129
    .line 130
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 131
    .line 132
    .line 133
    move-result v4

    .line 134
    if-eqz v4, :cond_8

    .line 135
    .line 136
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    :cond_8
    if-eqz v3, :cond_9

    .line 141
    .line 142
    :try_start_2
    const-string v2, "_ndt"

    .line 143
    .line 144
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 145
    .line 146
    .line 147
    move-result v3

    .line 148
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_1

    .line 149
    .line 150
    .line 151
    goto :goto_2

    .line 152
    :catch_1
    move-exception v2

    .line 153
    const-string v3, "Error while parsing use_device_time in GCM event"

    .line 154
    .line 155
    invoke-static {v0, v3, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 156
    .line 157
    .line 158
    :cond_9
    :goto_2
    invoke-static {p1}, LC/k;->z(Landroid/os/Bundle;)Z

    .line 159
    .line 160
    .line 161
    move-result p1

    .line 162
    if-eqz p1, :cond_a

    .line 163
    .line 164
    const-string p1, "display"

    .line 165
    .line 166
    goto :goto_3

    .line 167
    :cond_a
    const-string p1, "data"

    .line 168
    .line 169
    :goto_3
    const-string v2, "_nr"

    .line 170
    .line 171
    invoke-virtual {v2, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v2

    .line 175
    if-nez v2, :cond_b

    .line 176
    .line 177
    const-string v2, "_nf"

    .line 178
    .line 179
    invoke-virtual {v2, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v2

    .line 183
    if-eqz v2, :cond_c

    .line 184
    .line 185
    :cond_b
    const-string v2, "_nmc"

    .line 186
    .line 187
    invoke-virtual {v1, v2, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    :cond_c
    const/4 p1, 0x3

    .line 191
    invoke-static {v0, p1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 192
    .line 193
    .line 194
    move-result p1

    .line 195
    if-eqz p1, :cond_d

    .line 196
    .line 197
    new-instance p1, Ljava/lang/StringBuilder;

    .line 198
    .line 199
    const-string v2, "Logging to scion event="

    .line 200
    .line 201
    invoke-direct {p1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    const-string p0, " scionPayload="

    .line 208
    .line 209
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object p0

    .line 219
    invoke-static {v0, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 220
    .line 221
    .line 222
    :cond_d
    invoke-static {}, Lm1/g;->d()Lm1/g;

    .line 223
    .line 224
    .line 225
    move-result-object p0

    .line 226
    invoke-virtual {p0}, Lm1/g;->a()V

    .line 227
    .line 228
    .line 229
    iget-object p0, p0, Lm1/g;->d:Lp1/e;

    .line 230
    .line 231
    const-class p1, Ln1/a;

    .line 232
    .line 233
    invoke-interface {p0, p1}, Lp1/b;->a(Ljava/lang/Class;)Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object p0

    .line 237
    if-nez p0, :cond_e

    .line 238
    .line 239
    const-string p0, "Unable to log event: analytics library is missing"

    .line 240
    .line 241
    invoke-static {v0, p0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 242
    .line 243
    .line 244
    return-void

    .line 245
    :cond_e
    new-instance p0, Ljava/lang/ClassCastException;

    .line 246
    .line 247
    invoke-direct {p0}, Ljava/lang/ClassCastException;-><init>()V

    .line 248
    .line 249
    .line 250
    throw p0

    .line 251
    :catch_2
    const-string p0, "Default FirebaseApp has not been initialized. Skip logging event to GA."

    .line 252
    .line 253
    invoke-static {v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 254
    .line 255
    .line 256
    return-void
.end method

.method public static x(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    sub-int/2addr v0, v1

    .line 10
    if-ltz v0, :cond_2

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    if-gt v0, v1, :cond_2

    .line 14
    .line 15
    new-instance v0, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    add-int/2addr v2, v1

    .line 26
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 27
    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-ge v1, v2, :cond_1

    .line 35
    .line 36
    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-le v2, v1, :cond_0

    .line 48
    .line 49
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    return-object p0

    .line 64
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 65
    .line 66
    const-string p1, "Invalid input received"

    .line 67
    .line 68
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw p0
.end method

.method public static z(LS1/c;)V
    .locals 3

    .line 1
    :try_start_0
    const-class v0, Lio/flutter/plugins/GeneratedPluginRegistrant;

    .line 2
    .line 3
    const-string v1, "registerWith"

    .line 4
    .line 5
    const-class v2, LS1/c;

    .line 6
    .line 7
    filled-new-array {v2}, [Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-virtual {v0, v2, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catch_0
    move-exception v0

    .line 25
    new-instance v1, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    const-string v2, "Tried to automatically register plugins with FlutterEngine ("

    .line 28
    .line 29
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string p0, ") but could not find or invoke the GeneratedPluginRegistrant."

    .line 36
    .line 37
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    const-string v1, "GeneratedPluginsRegister"

    .line 45
    .line 46
    invoke-static {v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 47
    .line 48
    .line 49
    const-string p0, "Received exception while registering"

    .line 50
    .line 51
    invoke-static {v1, p0, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 52
    .line 53
    .line 54
    :goto_0
    return-void
.end method


# virtual methods
.method public abstract f(Landroid/content/Context;Lt/c;Landroid/content/res/Resources;I)Landroid/graphics/Typeface;
.end method

.method public abstract g(Landroid/content/Context;[Ly/g;I)Landroid/graphics/Typeface;
.end method

.method public h(Landroid/content/Context;Ljava/io/InputStream;)Landroid/graphics/Typeface;
    .locals 1

    .line 1
    invoke-static {p1}, LT2/a;->w(Landroid/content/Context;)Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    return-object v0

    .line 9
    :cond_0
    :try_start_0
    invoke-static {p1, p2}, LT2/a;->j(Ljava/io/File;Ljava/io/InputStream;)Z

    .line 10
    .line 11
    .line 12
    move-result p2
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    if-nez p2, :cond_1

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    .line 16
    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_1
    :try_start_1
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-static {p2}, Landroid/graphics/Typeface;->createFromFile(Ljava/lang/String;)Landroid/graphics/Typeface;

    .line 24
    .line 25
    .line 26
    move-result-object p2
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    .line 28
    .line 29
    .line 30
    return-object p2

    .line 31
    :catchall_0
    move-exception p2

    .line 32
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    .line 33
    .line 34
    .line 35
    throw p2

    .line 36
    :catch_0
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    .line 37
    .line 38
    .line 39
    return-object v0
.end method

.method public i(Landroid/content/Context;Landroid/content/res/Resources;ILjava/lang/String;I)Landroid/graphics/Typeface;
    .locals 0

    .line 1
    invoke-static {p1}, LT2/a;->w(Landroid/content/Context;)Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 p4, 0x0

    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    return-object p4

    .line 9
    :cond_0
    :try_start_0
    invoke-static {p1, p2, p3}, LT2/a;->i(Ljava/io/File;Landroid/content/res/Resources;I)Z

    .line 10
    .line 11
    .line 12
    move-result p2
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    if-nez p2, :cond_1

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    .line 16
    .line 17
    .line 18
    return-object p4

    .line 19
    :cond_1
    :try_start_1
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-static {p2}, Landroid/graphics/Typeface;->createFromFile(Ljava/lang/String;)Landroid/graphics/Typeface;

    .line 24
    .line 25
    .line 26
    move-result-object p2
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    .line 28
    .line 29
    .line 30
    return-object p2

    .line 31
    :catchall_0
    move-exception p2

    .line 32
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    .line 33
    .line 34
    .line 35
    throw p2

    .line 36
    :catch_0
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    .line 37
    .line 38
    .line 39
    return-object p4
.end method

.method public abstract j([BII)Ljava/lang/String;
.end method

.method public abstract m(Ljava/lang/String;[BII)I
.end method

.method public q([Ly/g;I)Ly/g;
    .locals 10

    .line 1
    new-instance v0, LG0/f;

    .line 2
    .line 3
    const/16 v1, 0x15

    .line 4
    .line 5
    invoke-direct {v0, v1}, LG0/f;-><init>(I)V

    .line 6
    .line 7
    .line 8
    and-int/lit8 v0, p2, 0x1

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const/16 v0, 0x190

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/16 v0, 0x2bc

    .line 16
    .line 17
    :goto_0
    and-int/lit8 p2, p2, 0x2

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    const/4 v2, 0x0

    .line 21
    if-eqz p2, :cond_1

    .line 22
    .line 23
    move p2, v1

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move p2, v2

    .line 26
    :goto_1
    array-length v3, p1

    .line 27
    const/4 v4, 0x0

    .line 28
    const v5, 0x7fffffff

    .line 29
    .line 30
    .line 31
    move v6, v2

    .line 32
    :goto_2
    if-ge v6, v3, :cond_5

    .line 33
    .line 34
    aget-object v7, p1, v6

    .line 35
    .line 36
    iget v8, v7, Ly/g;->c:I

    .line 37
    .line 38
    sub-int/2addr v8, v0

    .line 39
    invoke-static {v8}, Ljava/lang/Math;->abs(I)I

    .line 40
    .line 41
    .line 42
    move-result v8

    .line 43
    mul-int/lit8 v8, v8, 0x2

    .line 44
    .line 45
    iget-boolean v9, v7, Ly/g;->d:Z

    .line 46
    .line 47
    if-ne v9, p2, :cond_2

    .line 48
    .line 49
    move v9, v2

    .line 50
    goto :goto_3

    .line 51
    :cond_2
    move v9, v1

    .line 52
    :goto_3
    add-int/2addr v8, v9

    .line 53
    if-eqz v4, :cond_3

    .line 54
    .line 55
    if-le v5, v8, :cond_4

    .line 56
    .line 57
    :cond_3
    move-object v4, v7

    .line 58
    move v5, v8

    .line 59
    :cond_4
    add-int/lit8 v6, v6, 0x1

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_5
    return-object v4
.end method

.method public abstract y([BII)I
.end method
