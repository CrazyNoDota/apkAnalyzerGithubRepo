.class public final LS1/d;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Z

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;

.field public final e:Ljava/lang/Object;

.field public f:Ljava/lang/Object;

.field public g:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/content/Context;LS1/c;LV1/e;)V
    .locals 4

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LS1/d;->b:Ljava/lang/Object;

    .line 5
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LS1/d;->c:Ljava/lang/Object;

    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, LS1/d;->a:Z

    .line 7
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 8
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 9
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 10
    iput-object p2, p0, LS1/d;->d:Ljava/lang/Object;

    .line 11
    new-instance v0, LI1/C;

    .line 12
    iget-object v1, p2, LS1/c;->c:LT1/b;

    .line 13
    iget-object p2, p2, LS1/c;->s:Lio/flutter/plugin/platform/q;

    iget-object p2, p2, Lio/flutter/plugin/platform/q;->f:Lio/flutter/plugin/platform/n;

    .line 14
    new-instance v2, LK1/c;

    const/16 v3, 0xe

    invoke-direct {v2, v3, p3}, LK1/c;-><init>(ILjava/lang/Object;)V

    invoke-direct {v0, p1, v1, p2, v2}, LI1/C;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    iput-object v0, p0, LS1/d;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lb0/n;LI1/g;Lb2/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LS1/d;->b:Ljava/lang/Object;

    iput-object p2, p0, LS1/d;->c:Ljava/lang/Object;

    iput-object p3, p0, LS1/d;->d:Ljava/lang/Object;

    iput-object p4, p0, LS1/d;->e:Ljava/lang/Object;

    new-instance p1, Lm0/I;

    const/4 p2, 0x1

    invoke-direct {p1, p0, p2}, Lm0/I;-><init>(LS1/d;Z)V

    iput-object p1, p0, LS1/d;->f:Ljava/lang/Object;

    new-instance p1, Lm0/I;

    const/4 p2, 0x0

    .line 2
    invoke-direct {p1, p0, p2}, Lm0/I;-><init>(LS1/d;Z)V

    iput-object p1, p0, LS1/d;->g:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a(LX1/a;)V
    .locals 3

    .line 1
    const-string v0, "Attempted to register plugin ("

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "FlutterEngineConnectionRegistry#add "

    .line 12
    .line 13
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {v1}, Ln2/a;->b(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    iget-object v2, p0, LS1/d;->b:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v2, Ljava/util/HashMap;

    .line 27
    .line 28
    :try_start_1
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    const-string v1, "FlutterEngineCxnRegstry"

    .line 35
    .line 36
    new-instance v2, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string p1, ") but it was already registered with this FlutterEngine ("

    .line 45
    .line 46
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, LS1/d;->d:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p1, LS1/c;

    .line 52
    .line 53
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string p1, ")."

    .line 57
    .line 58
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-static {v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 66
    .line 67
    .line 68
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :catchall_0
    move-exception p1

    .line 73
    goto :goto_0

    .line 74
    :cond_0
    :try_start_2
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {v2, v0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    iget-object v0, p0, LS1/d;->e:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast v0, LI1/C;

    .line 87
    .line 88
    invoke-interface {p1, v0}, LX1/a;->g(LI1/C;)V

    .line 89
    .line 90
    .line 91
    instance-of v0, p1, LY1/a;

    .line 92
    .line 93
    if-eqz v0, :cond_1

    .line 94
    .line 95
    move-object v0, p1

    .line 96
    check-cast v0, LY1/a;

    .line 97
    .line 98
    iget-object v1, p0, LS1/d;->c:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v1, Ljava/util/HashMap;

    .line 101
    .line 102
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0}, LS1/d;->f()Z

    .line 110
    .line 111
    .line 112
    move-result p1

    .line 113
    if-eqz p1, :cond_1

    .line 114
    .line 115
    iget-object p1, p0, LS1/d;->g:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast p1, Le1/n;

    .line 118
    .line 119
    invoke-interface {v0, p1}, LY1/a;->e(Le1/n;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 120
    .line 121
    .line 122
    :cond_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 123
    .line 124
    .line 125
    return-void

    .line 126
    :goto_0
    :try_start_3
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 127
    .line 128
    .line 129
    goto :goto_1

    .line 130
    :catchall_1
    move-exception v0

    .line 131
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 132
    .line 133
    .line 134
    :goto_1
    throw p1
.end method

.method public b(LR1/d;Landroidx/lifecycle/m;)V
    .locals 6

    .line 1
    new-instance v0, Le1/n;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/util/HashSet;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v1, v0, Le1/n;->b:Ljava/lang/Object;

    .line 12
    .line 13
    new-instance v1, Ljava/util/HashSet;

    .line 14
    .line 15
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v1, v0, Le1/n;->c:Ljava/lang/Object;

    .line 19
    .line 20
    new-instance v1, Ljava/util/HashSet;

    .line 21
    .line 22
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v1, v0, Le1/n;->d:Ljava/lang/Object;

    .line 26
    .line 27
    new-instance v1, Ljava/util/HashSet;

    .line 28
    .line 29
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object v1, v0, Le1/n;->e:Ljava/lang/Object;

    .line 33
    .line 34
    new-instance v1, Ljava/util/HashSet;

    .line 35
    .line 36
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 37
    .line 38
    .line 39
    new-instance v1, Ljava/util/HashSet;

    .line 40
    .line 41
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object v1, v0, Le1/n;->f:Ljava/lang/Object;

    .line 45
    .line 46
    iput-object p1, v0, Le1/n;->a:Ljava/lang/Object;

    .line 47
    .line 48
    new-instance v1, Lio/flutter/embedding/engine/plugins/lifecycle/HiddenLifecycleReference;

    .line 49
    .line 50
    invoke-direct {v1, p2}, Lio/flutter/embedding/engine/plugins/lifecycle/HiddenLifecycleReference;-><init>(Landroidx/lifecycle/g;)V

    .line 51
    .line 52
    .line 53
    iput-object v0, p0, LS1/d;->g:Ljava/lang/Object;

    .line 54
    .line 55
    invoke-virtual {p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    const/4 v0, 0x0

    .line 60
    if-eqz p2, :cond_0

    .line 61
    .line 62
    invoke-virtual {p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    const-string v1, "enable-software-rendering"

    .line 67
    .line 68
    invoke-virtual {p2, v1, v0}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 69
    .line 70
    .line 71
    move-result p2

    .line 72
    goto :goto_0

    .line 73
    :cond_0
    move p2, v0

    .line 74
    :goto_0
    iget-object v1, p0, LS1/d;->d:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v1, LS1/c;

    .line 77
    .line 78
    iget-object v2, v1, LS1/c;->s:Lio/flutter/plugin/platform/q;

    .line 79
    .line 80
    iput-boolean p2, v2, Lio/flutter/plugin/platform/q;->A:Z

    .line 81
    .line 82
    iget-object p2, v1, LS1/c;->u:Lb2/a;

    .line 83
    .line 84
    iget-object v2, p2, Lb2/a;->g:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast v2, Lio/flutter/plugin/platform/q;

    .line 87
    .line 88
    iget-object v3, v2, Lio/flutter/plugin/platform/q;->h:Landroid/app/Activity;

    .line 89
    .line 90
    const-string v4, "A PlatformViewsController can only be attached to a single output target.\nattach was called while the PlatformViewsController was already attached."

    .line 91
    .line 92
    if-nez v3, :cond_4

    .line 93
    .line 94
    iput-object p1, v2, Lio/flutter/plugin/platform/q;->h:Landroid/app/Activity;

    .line 95
    .line 96
    iget-object v3, v1, LS1/c;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 97
    .line 98
    iput-object v3, v2, Lio/flutter/plugin/platform/q;->k:Lio/flutter/embedding/engine/renderer/j;

    .line 99
    .line 100
    new-instance v3, Lz1/g;

    .line 101
    .line 102
    iget-object v1, v1, LS1/c;->c:LT1/b;

    .line 103
    .line 104
    const/16 v5, 0x19

    .line 105
    .line 106
    invoke-direct {v3, v1, v5}, Lz1/g;-><init>(LT1/b;I)V

    .line 107
    .line 108
    .line 109
    iput-object v3, v2, Lio/flutter/plugin/platform/q;->m:Lz1/g;

    .line 110
    .line 111
    iget-object v3, p2, Lb2/a;->h:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v3, Lio/flutter/plugin/platform/p;

    .line 114
    .line 115
    iget-object v5, v3, Lio/flutter/plugin/platform/p;->h:Landroid/app/Activity;

    .line 116
    .line 117
    if-nez v5, :cond_3

    .line 118
    .line 119
    iput-object p1, v3, Lio/flutter/plugin/platform/p;->h:Landroid/app/Activity;

    .line 120
    .line 121
    new-instance p1, Lz1/g;

    .line 122
    .line 123
    const/16 v4, 0x18

    .line 124
    .line 125
    invoke-direct {p1, v1, v4}, Lz1/g;-><init>(LT1/b;I)V

    .line 126
    .line 127
    .line 128
    iput-object p1, v3, Lio/flutter/plugin/platform/p;->l:Lz1/g;

    .line 129
    .line 130
    iget-object v1, v3, Lio/flutter/plugin/platform/p;->u:Lio/flutter/plugin/platform/n;

    .line 131
    .line 132
    iput-object v1, p1, Lz1/g;->h:Ljava/lang/Object;

    .line 133
    .line 134
    iget-object p1, v2, Lio/flutter/plugin/platform/q;->m:Lz1/g;

    .line 135
    .line 136
    iput-object p2, p1, Lz1/g;->h:Ljava/lang/Object;

    .line 137
    .line 138
    iget-object p1, p0, LS1/d;->c:Ljava/lang/Object;

    .line 139
    .line 140
    check-cast p1, Ljava/util/HashMap;

    .line 141
    .line 142
    invoke-virtual {p1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 151
    .line 152
    .line 153
    move-result p2

    .line 154
    if-eqz p2, :cond_2

    .line 155
    .line 156
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object p2

    .line 160
    check-cast p2, LY1/a;

    .line 161
    .line 162
    iget-boolean v1, p0, LS1/d;->a:Z

    .line 163
    .line 164
    if-eqz v1, :cond_1

    .line 165
    .line 166
    iget-object v1, p0, LS1/d;->g:Ljava/lang/Object;

    .line 167
    .line 168
    check-cast v1, Le1/n;

    .line 169
    .line 170
    invoke-interface {p2, v1}, LY1/a;->f(Le1/n;)V

    .line 171
    .line 172
    .line 173
    goto :goto_1

    .line 174
    :cond_1
    iget-object v1, p0, LS1/d;->g:Ljava/lang/Object;

    .line 175
    .line 176
    check-cast v1, Le1/n;

    .line 177
    .line 178
    invoke-interface {p2, v1}, LY1/a;->e(Le1/n;)V

    .line 179
    .line 180
    .line 181
    goto :goto_1

    .line 182
    :cond_2
    iput-boolean v0, p0, LS1/d;->a:Z

    .line 183
    .line 184
    return-void

    .line 185
    :cond_3
    new-instance p1, Ljava/lang/AssertionError;

    .line 186
    .line 187
    invoke-direct {p1, v4}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    throw p1

    .line 191
    :cond_4
    new-instance p1, Ljava/lang/AssertionError;

    .line 192
    .line 193
    invoke-direct {p1, v4}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    throw p1
.end method

.method public c()V
    .locals 2

    .line 1
    invoke-virtual {p0}, LS1/d;->f()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    const-string v0, "FlutterEngineConnectionRegistry#detachFromActivity"

    .line 8
    .line 9
    invoke-static {v0}, Ln2/a;->b(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :try_start_0
    iget-object v0, p0, LS1/d;->c:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, LY1/a;

    .line 35
    .line 36
    invoke-interface {v1}, LY1/a;->b()V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catchall_0
    move-exception v0

    .line 41
    goto :goto_1

    .line 42
    :cond_0
    invoke-virtual {p0}, LS1/d;->d()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    .line 44
    .line 45
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 46
    .line 47
    .line 48
    goto :goto_3

    .line 49
    :goto_1
    :try_start_1
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 50
    .line 51
    .line 52
    goto :goto_2

    .line 53
    :catchall_1
    move-exception v1

    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    :goto_2
    throw v0

    .line 58
    :cond_1
    const-string v0, "FlutterEngineCxnRegstry"

    .line 59
    .line 60
    const-string v1, "Attempted to detach plugins from an Activity when no Activity was attached."

    .line 61
    .line 62
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 63
    .line 64
    .line 65
    :goto_3
    return-void
.end method

.method public d()V
    .locals 4

    .line 1
    iget-object v0, p0, LS1/d;->d:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LS1/c;

    .line 4
    .line 5
    iget-object v1, v0, LS1/c;->s:Lio/flutter/plugin/platform/q;

    .line 6
    .line 7
    iget-object v2, v1, Lio/flutter/plugin/platform/q;->m:Lz1/g;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    iput-object v3, v2, Lz1/g;->h:Ljava/lang/Object;

    .line 13
    .line 14
    :cond_0
    invoke-virtual {v1}, Lio/flutter/plugin/platform/q;->d()V

    .line 15
    .line 16
    .line 17
    iput-object v3, v1, Lio/flutter/plugin/platform/q;->m:Lz1/g;

    .line 18
    .line 19
    iput-object v3, v1, Lio/flutter/plugin/platform/q;->h:Landroid/app/Activity;

    .line 20
    .line 21
    iput-object v3, v1, Lio/flutter/plugin/platform/q;->k:Lio/flutter/embedding/engine/renderer/j;

    .line 22
    .line 23
    iget-object v0, v0, LS1/c;->t:Lio/flutter/plugin/platform/p;

    .line 24
    .line 25
    iget-object v1, v0, Lio/flutter/plugin/platform/p;->l:Lz1/g;

    .line 26
    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    iput-object v3, v1, Lz1/g;->h:Ljava/lang/Object;

    .line 30
    .line 31
    :cond_1
    iget-object v1, v0, Lio/flutter/plugin/platform/p;->s:Landroid/view/Surface;

    .line 32
    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    invoke-virtual {v1}, Landroid/view/Surface;->release()V

    .line 36
    .line 37
    .line 38
    iput-object v3, v0, Lio/flutter/plugin/platform/p;->s:Landroid/view/Surface;

    .line 39
    .line 40
    iput-object v3, v0, Lio/flutter/plugin/platform/p;->t:Landroid/view/SurfaceControl;

    .line 41
    .line 42
    :cond_2
    iput-object v3, v0, Lio/flutter/plugin/platform/p;->l:Lz1/g;

    .line 43
    .line 44
    iput-object v3, v0, Lio/flutter/plugin/platform/p;->h:Landroid/app/Activity;

    .line 45
    .line 46
    iput-object v3, p0, LS1/d;->f:Ljava/lang/Object;

    .line 47
    .line 48
    iput-object v3, p0, LS1/d;->g:Ljava/lang/Object;

    .line 49
    .line 50
    return-void
.end method

.method public e()V
    .locals 1

    .line 1
    invoke-virtual {p0}, LS1/d;->f()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LS1/d;->c()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public f()Z
    .locals 1

    .line 1
    iget-object v0, p0, LS1/d;->f:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LR1/g;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public g(Z)V
    .locals 6

    .line 1
    new-instance v0, Landroid/content/IntentFilter;

    .line 2
    .line 3
    const-string v1, "com.android.vending.billing.PURCHASES_UPDATED"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Landroid/content/IntentFilter;

    .line 9
    .line 10
    const-string v2, "com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED"

    .line 11
    .line 12
    invoke-direct {v1, v2}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v2, "com.android.vending.billing.ALTERNATIVE_BILLING"

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iput-boolean p1, p0, LS1/d;->a:Z

    .line 21
    .line 22
    iget-object p1, p0, LS1/d;->g:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p1, Lm0/I;

    .line 25
    .line 26
    iget-object v2, p0, LS1/d;->b:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v2, Landroid/content/Context;

    .line 29
    .line 30
    invoke-virtual {p1, v2, v1}, Lm0/I;->a(Landroid/content/Context;Landroid/content/IntentFilter;)V

    .line 31
    .line 32
    .line 33
    iget-boolean p1, p0, LS1/d;->a:Z

    .line 34
    .line 35
    if-eqz p1, :cond_3

    .line 36
    .line 37
    iget-object p1, p0, LS1/d;->f:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p1, Lm0/I;

    .line 40
    .line 41
    iget-object v1, p0, LS1/d;->b:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v1, Landroid/content/Context;

    .line 44
    .line 45
    monitor-enter p1

    .line 46
    :try_start_0
    iget-boolean v2, p1, Lm0/I;->a:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    if-eqz v2, :cond_0

    .line 49
    .line 50
    :goto_0
    monitor-exit p1

    .line 51
    goto :goto_3

    .line 52
    :cond_0
    :try_start_1
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 53
    .line 54
    const-string v3, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST"

    .line 55
    .line 56
    const/16 v4, 0x21

    .line 57
    .line 58
    const/4 v5, 0x1

    .line 59
    if-lt v2, v4, :cond_2

    .line 60
    .line 61
    iget-boolean v2, p1, Lm0/I;->b:Z

    .line 62
    .line 63
    if-eq v5, v2, :cond_1

    .line 64
    .line 65
    const/4 v2, 0x4

    .line 66
    goto :goto_1

    .line 67
    :cond_1
    const/4 v2, 0x2

    .line 68
    :goto_1
    invoke-static {v1, p1, v0, v2}, Lio/flutter/plugin/editing/i;->n(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;I)V

    .line 69
    .line 70
    .line 71
    goto :goto_2

    .line 72
    :catchall_0
    move-exception v0

    .line 73
    goto :goto_4

    .line 74
    :cond_2
    const/4 v2, 0x0

    .line 75
    invoke-virtual {v1, p1, v0, v3, v2}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Ljava/lang/String;Landroid/os/Handler;)Landroid/content/Intent;

    .line 76
    .line 77
    .line 78
    :goto_2
    iput-boolean v5, p1, Lm0/I;->a:Z

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :goto_3
    return-void

    .line 82
    :goto_4
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 83
    throw v0

    .line 84
    :cond_3
    iget-object p1, p0, LS1/d;->f:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast p1, Lm0/I;

    .line 87
    .line 88
    iget-object v1, p0, LS1/d;->b:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v1, Landroid/content/Context;

    .line 91
    .line 92
    invoke-virtual {p1, v1, v0}, Lm0/I;->a(Landroid/content/Context;Landroid/content/IntentFilter;)V

    .line 93
    .line 94
    .line 95
    return-void
.end method
