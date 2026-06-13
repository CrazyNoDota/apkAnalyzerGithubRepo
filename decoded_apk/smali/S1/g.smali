.class public final LS1/g;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(LR1/d;[Ljava/lang/String;)V
    .locals 2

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
    iput-object v0, p0, LS1/g;->a:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-static {}, LC0/d;->F()LC0/d;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v0, v0, LC0/d;->h:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v0, LV1/e;

    .line 18
    .line 19
    iget-boolean v1, v0, LV1/e;->a:Z

    .line 20
    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, LV1/e;->c(Landroid/content/Context;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {v0, p1, p2}, LV1/e;->a(Landroid/content/Context;[Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method


# virtual methods
.method public final a(LS1/f;)LS1/c;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v1, LS1/f;->a:LR1/d;

    .line 6
    .line 7
    iget-object v3, v1, LS1/f;->b:LT1/a;

    .line 8
    .line 9
    iget-object v8, v1, LS1/f;->c:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v9, v1, LS1/f;->d:Ljava/util/List;

    .line 12
    .line 13
    new-instance v11, Lio/flutter/plugin/platform/q;

    .line 14
    .line 15
    invoke-direct {v11}, Lio/flutter/plugin/platform/q;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-boolean v12, v1, LS1/f;->e:Z

    .line 19
    .line 20
    iget-boolean v13, v1, LS1/f;->f:Z

    .line 21
    .line 22
    if-nez v3, :cond_0

    .line 23
    .line 24
    invoke-static {}, LC0/d;->F()LC0/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iget-object v1, v1, LC0/d;->h:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v1, LV1/e;

    .line 31
    .line 32
    iget-boolean v3, v1, LV1/e;->a:Z

    .line 33
    .line 34
    if-eqz v3, :cond_1

    .line 35
    .line 36
    new-instance v3, LT1/a;

    .line 37
    .line 38
    iget-object v1, v1, LV1/e;->d:LI1/v;

    .line 39
    .line 40
    iget-object v1, v1, LI1/v;->c:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v1, Ljava/lang/String;

    .line 43
    .line 44
    const-string v4, "main"

    .line 45
    .line 46
    invoke-direct {v3, v1, v4}, LT1/a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    :cond_0
    move-object v10, v3

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    new-instance v1, Ljava/lang/AssertionError;

    .line 52
    .line 53
    const-string v2, "DartEntrypoints can only be created once a FlutterEngine is created."

    .line 54
    .line 55
    invoke-direct {v1, v2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    throw v1

    .line 59
    :goto_0
    iget-object v14, v0, LS1/g;->a:Ljava/util/ArrayList;

    .line 60
    .line 61
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-nez v1, :cond_3

    .line 66
    .line 67
    new-instance v15, LS1/c;

    .line 68
    .line 69
    const/4 v5, 0x0

    .line 70
    const/4 v3, 0x0

    .line 71
    move-object v1, v15

    .line 72
    move-object v4, v11

    .line 73
    move v6, v12

    .line 74
    move v7, v13

    .line 75
    invoke-direct/range {v1 .. v7}, LS1/c;-><init>(Landroid/content/Context;Lio/flutter/embedding/engine/FlutterJNI;Lio/flutter/plugin/platform/q;[Ljava/lang/String;ZZ)V

    .line 76
    .line 77
    .line 78
    if-eqz v8, :cond_2

    .line 79
    .line 80
    iget-object v1, v15, LS1/c;->i:LC/k;

    .line 81
    .line 82
    iget-object v1, v1, LC/k;->g:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v1, LC0/d;

    .line 85
    .line 86
    const-string v2, "setInitialRoute"

    .line 87
    .line 88
    const/4 v3, 0x0

    .line 89
    invoke-virtual {v1, v2, v8, v3}, LC0/d;->G(Ljava/lang/String;Ljava/lang/Object;Lb2/n;)V

    .line 90
    .line 91
    .line 92
    :cond_2
    iget-object v1, v15, LS1/c;->c:LT1/b;

    .line 93
    .line 94
    invoke-virtual {v1, v10, v9}, LT1/b;->a(LT1/a;Ljava/util/List;)V

    .line 95
    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_3
    const/4 v1, 0x0

    .line 99
    invoke-virtual {v14, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    check-cast v1, LS1/c;

    .line 104
    .line 105
    iget-object v3, v1, LS1/c;->a:Lio/flutter/embedding/engine/FlutterJNI;

    .line 106
    .line 107
    invoke-virtual {v3}, Lio/flutter/embedding/engine/FlutterJNI;->isAttached()Z

    .line 108
    .line 109
    .line 110
    move-result v3

    .line 111
    if-eqz v3, :cond_4

    .line 112
    .line 113
    sget-wide v15, LS1/c;->y:J

    .line 114
    .line 115
    iget-object v5, v10, LT1/a;->c:Ljava/lang/String;

    .line 116
    .line 117
    iget-object v6, v10, LT1/a;->b:Ljava/lang/String;

    .line 118
    .line 119
    iget-object v4, v1, LS1/c;->a:Lio/flutter/embedding/engine/FlutterJNI;

    .line 120
    .line 121
    move-object v7, v8

    .line 122
    move-object v8, v9

    .line 123
    move-wide v9, v15

    .line 124
    invoke-virtual/range {v4 .. v10}, Lio/flutter/embedding/engine/FlutterJNI;->spawn(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;J)Lio/flutter/embedding/engine/FlutterJNI;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    new-instance v15, LS1/c;

    .line 129
    .line 130
    const/4 v5, 0x0

    .line 131
    move-object v1, v15

    .line 132
    move-object v4, v11

    .line 133
    move v6, v12

    .line 134
    move v7, v13

    .line 135
    invoke-direct/range {v1 .. v7}, LS1/c;-><init>(Landroid/content/Context;Lio/flutter/embedding/engine/FlutterJNI;Lio/flutter/plugin/platform/q;[Ljava/lang/String;ZZ)V

    .line 136
    .line 137
    .line 138
    :goto_1
    invoke-virtual {v14, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    new-instance v1, LS1/e;

    .line 142
    .line 143
    invoke-direct {v1, v0, v15}, LS1/e;-><init>(LS1/g;LS1/c;)V

    .line 144
    .line 145
    .line 146
    iget-object v2, v15, LS1/c;->v:Ljava/util/HashSet;

    .line 147
    .line 148
    invoke-virtual {v2, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    return-object v15

    .line 152
    :cond_4
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 153
    .line 154
    const-string v2, "Spawn can only be called on a fully constructed FlutterEngine"

    .line 155
    .line 156
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    throw v1
.end method
