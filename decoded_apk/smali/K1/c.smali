.class public final LK1/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LL2/d;
.implements LJ/h;
.implements Landroidx/lifecycle/q;
.implements LR/e;
.implements LR1/E;
.implements LT/N;
.implements Lb2/g;
.implements Lb2/m;


# static fields
.field public static volatile h:LK1/c;


# instance fields
.field public final synthetic f:I

.field public g:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 1

    iput p1, p0, LK1/c;->f:I

    sparse-switch p1, :sswitch_data_0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance p1, Ljava/util/HashSet;

    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    iput-object p1, p0, LK1/c;->g:Ljava/lang/Object;

    return-void

    .line 4
    :sswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LK1/c;->g:Ljava/lang/Object;

    return-void

    .line 6
    :sswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    new-instance p1, Landroid/util/SparseIntArray;

    invoke-direct {p1}, Landroid/util/SparseIntArray;-><init>()V

    iput-object p1, p0, LK1/c;->g:Ljava/lang/Object;

    return-void

    .line 8
    :sswitch_2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, LK1/c;->g:Ljava/lang/Object;

    return-void

    .line 10
    :sswitch_3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void

    :sswitch_data_0
    .sparse-switch
        0x2 -> :sswitch_3
        0x7 -> :sswitch_2
        0xf -> :sswitch_1
        0x1d -> :sswitch_0
    .end sparse-switch
.end method

.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LK1/c;->f:I

    iput-object p2, p0, LK1/c;->g:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(LI1/D;)V
    .locals 0

    const/4 p1, 0x1

    iput p1, p0, LK1/c;->f:I

    .line 36
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 37
    new-instance p1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object p1, p0, LK1/c;->g:Ljava/lang/Object;

    .line 38
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    return-void
.end method

.method public constructor <init>(LT1/b;I)V
    .locals 4

    iput p2, p0, LK1/c;->f:I

    packed-switch p2, :pswitch_data_0

    .line 11
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    new-instance p2, LG0/f;

    const/16 v0, 0xa

    .line 13
    invoke-direct {p2, v0}, LG0/f;-><init>(I)V

    .line 14
    new-instance v0, LC0/d;

    const-string v1, "flutter/backgesture"

    sget-object v2, Lb2/s;->a:Lb2/s;

    const/16 v3, 0x13

    invoke-direct {v0, p1, v1, v2, v3}, LC0/d;-><init>(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;I)V

    iput-object v0, p0, LK1/c;->g:Ljava/lang/Object;

    .line 15
    invoke-virtual {v0, p2}, LC0/d;->P(Lb2/m;)V

    return-void

    .line 16
    :pswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    new-instance p2, LC/k;

    const/16 v0, 0x1a

    invoke-direct {p2, v0, p0}, LC/k;-><init>(ILjava/lang/Object;)V

    .line 18
    new-instance v0, LC0/d;

    const-string v1, "flutter/spellcheck"

    sget-object v2, Lb2/s;->a:Lb2/s;

    const/16 v3, 0x13

    invoke-direct {v0, p1, v1, v2, v3}, LC0/d;-><init>(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;I)V

    .line 19
    invoke-virtual {v0, p2}, LC0/d;->P(Lb2/m;)V

    return-void

    .line 20
    :pswitch_2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 21
    new-instance p2, LC/k;

    const/16 v0, 0x19

    invoke-direct {p2, v0, p0}, LC/k;-><init>(ILjava/lang/Object;)V

    .line 22
    new-instance v0, LC0/d;

    const-string v1, "flutter/sensitivecontent"

    sget-object v2, Lb2/s;->a:Lb2/s;

    const/16 v3, 0x13

    invoke-direct {v0, p1, v1, v2, v3}, LC0/d;-><init>(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;I)V

    .line 23
    invoke-virtual {v0, p2}, LC0/d;->P(Lb2/m;)V

    return-void

    .line 24
    :pswitch_3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 25
    new-instance p2, LC/k;

    const/16 v0, 0x18

    invoke-direct {p2, v0, p0}, LC/k;-><init>(ILjava/lang/Object;)V

    .line 26
    new-instance v0, LC0/d;

    sget-object v1, Lb2/k;->a:Lb2/k;

    const-string v2, "flutter/scribe"

    const/16 v3, 0x13

    invoke-direct {v0, p1, v2, v1, v3}, LC0/d;-><init>(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;I)V

    .line 27
    invoke-virtual {v0, p2}, LC0/d;->P(Lb2/m;)V

    return-void

    .line 28
    :pswitch_4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 29
    new-instance p2, LC/k;

    const/16 v0, 0x14

    invoke-direct {p2, v0, p0}, LC/k;-><init>(ILjava/lang/Object;)V

    .line 30
    new-instance v0, LC0/d;

    const-string v1, "flutter/mousecursor"

    sget-object v2, Lb2/s;->a:Lb2/s;

    const/16 v3, 0x13

    invoke-direct {v0, p1, v1, v2, v3}, LC0/d;-><init>(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;I)V

    .line 31
    invoke-virtual {v0, p2}, LC0/d;->P(Lb2/m;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x15
        :pswitch_4
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public constructor <init>(Lb2/g;)V
    .locals 4

    const/16 v0, 0x13

    iput v0, p0, LK1/c;->f:I

    .line 32
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 33
    new-instance v0, LI1/C;

    sget-object v1, Lb2/j;->a:Lb2/j;

    const/4 v2, 0x0

    .line 34
    const-string v3, "flutter/keyevent"

    invoke-direct {v0, p1, v3, v1, v2}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 35
    iput-object v0, p0, LK1/c;->g:Ljava/lang/Object;

    return-void
.end method

.method public static v(Landroid/window/BackEvent;)Ljava/util/HashMap;
    .locals 4

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-static {p0}, La2/a;->a(Landroid/window/BackEvent;)F

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-static {p0}, La2/a;->d(Landroid/window/BackEvent;)F

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-nez v3, :cond_1

    .line 20
    .line 21
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    filled-new-array {v1, v2}, [Ljava/lang/Float;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    :goto_0
    const/4 v1, 0x0

    .line 46
    :goto_1
    const-string v2, "touchOffset"

    .line 47
    .line 48
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    invoke-static {p0}, La2/a;->e(Landroid/window/BackEvent;)F

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    const-string v2, "progress"

    .line 60
    .line 61
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    invoke-static {p0}, La2/a;->b(Landroid/window/BackEvent;)I

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    const-string v1, "swipeEdge"

    .line 73
    .line 74
    invoke-virtual {v0, v1, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    return-object v0
.end method

.method public static w(II)I
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    move v2, v1

    .line 4
    move v3, v2

    .line 5
    :goto_0
    const/4 v4, 0x1

    .line 6
    if-ge v1, p0, :cond_2

    .line 7
    .line 8
    add-int/lit8 v2, v2, 0x1

    .line 9
    .line 10
    if-ne v2, p1, :cond_0

    .line 11
    .line 12
    add-int/lit8 v3, v3, 0x1

    .line 13
    .line 14
    move v2, v0

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    if-le v2, p1, :cond_1

    .line 17
    .line 18
    add-int/lit8 v3, v3, 0x1

    .line 19
    .line 20
    move v2, v4

    .line 21
    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_2
    add-int/2addr v2, v4

    .line 25
    if-le v2, p1, :cond_3

    .line 26
    .line 27
    add-int/lit8 v3, v3, 0x1

    .line 28
    .line 29
    :cond_3
    return v3
.end method

.method private final x(Lb2/a;LM1/c;)V
    .locals 33

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const/4 v2, 0x5

    .line 6
    const/4 v3, 0x4

    .line 7
    const/4 v4, 0x3

    .line 8
    const/4 v5, 0x2

    .line 9
    const/4 v6, 0x1

    .line 10
    const/4 v7, 0x0

    .line 11
    move-object/from16 v8, p0

    .line 12
    .line 13
    iget-object v9, v8, LK1/c;->g:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v9, Lz1/g;

    .line 16
    .line 17
    iget-object v10, v9, Lz1/g;->h:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v10, Lio/flutter/plugin/platform/n;

    .line 20
    .line 21
    if-nez v10, :cond_0

    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    iget-object v10, v0, Lb2/a;->g:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v10, Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    const-string v11, "direction"

    .line 32
    .line 33
    const-string v12, "id"

    .line 34
    .line 35
    const-string v13, "error"

    .line 36
    .line 37
    const/4 v14, 0x0

    .line 38
    iget-object v0, v0, Lb2/a;->h:Ljava/lang/Object;

    .line 39
    .line 40
    invoke-virtual {v10}, Ljava/lang/String;->hashCode()I

    .line 41
    .line 42
    .line 43
    move-result v16

    .line 44
    sparse-switch v16, :sswitch_data_0

    .line 45
    .line 46
    .line 47
    :goto_0
    const/4 v15, -0x1

    .line 48
    goto :goto_1

    .line 49
    :sswitch_0
    const-string v15, "dispose"

    .line 50
    .line 51
    invoke-virtual {v10, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v10

    .line 55
    if-nez v10, :cond_1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    move v15, v2

    .line 59
    goto :goto_1

    .line 60
    :sswitch_1
    const-string v15, "isSurfaceControlEnabled"

    .line 61
    .line 62
    invoke-virtual {v10, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v10

    .line 66
    if-nez v10, :cond_2

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    move v15, v3

    .line 70
    goto :goto_1

    .line 71
    :sswitch_2
    const-string v15, "setDirection"

    .line 72
    .line 73
    invoke-virtual {v10, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v10

    .line 77
    if-nez v10, :cond_3

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_3
    move v15, v4

    .line 81
    goto :goto_1

    .line 82
    :sswitch_3
    const-string v15, "touch"

    .line 83
    .line 84
    invoke-virtual {v10, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v10

    .line 88
    if-nez v10, :cond_4

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_4
    move v15, v5

    .line 92
    goto :goto_1

    .line 93
    :sswitch_4
    const-string v15, "clearFocus"

    .line 94
    .line 95
    invoke-virtual {v10, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v10

    .line 99
    if-nez v10, :cond_5

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_5
    move v15, v6

    .line 103
    goto :goto_1

    .line 104
    :sswitch_5
    const-string v15, "create"

    .line 105
    .line 106
    invoke-virtual {v10, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v10

    .line 110
    if-nez v10, :cond_6

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_6
    move v15, v7

    .line 114
    :goto_1
    packed-switch v15, :pswitch_data_0

    .line 115
    .line 116
    .line 117
    invoke-virtual/range {p2 .. p2}, LM1/c;->c()V

    .line 118
    .line 119
    .line 120
    goto/16 :goto_6

    .line 121
    .line 122
    :pswitch_0
    check-cast v0, Ljava/util/Map;

    .line 123
    .line 124
    invoke-interface {v0, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    check-cast v0, Ljava/lang/Integer;

    .line 129
    .line 130
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    :try_start_0
    iget-object v2, v9, Lz1/g;->h:Ljava/lang/Object;

    .line 135
    .line 136
    check-cast v2, Lio/flutter/plugin/platform/n;

    .line 137
    .line 138
    invoke-virtual {v2, v0}, Lio/flutter/plugin/platform/n;->l(I)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v1, v14}, LM1/c;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 142
    .line 143
    .line 144
    goto/16 :goto_6

    .line 145
    .line 146
    :catch_0
    move-exception v0

    .line 147
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-virtual {v1, v13, v0, v14}, LM1/c;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    goto/16 :goto_6

    .line 155
    .line 156
    :pswitch_1
    iget-object v0, v9, Lz1/g;->h:Ljava/lang/Object;

    .line 157
    .line 158
    check-cast v0, Lio/flutter/plugin/platform/n;

    .line 159
    .line 160
    iget-object v0, v0, Lio/flutter/plugin/platform/n;->g:Ljava/lang/Object;

    .line 161
    .line 162
    check-cast v0, Lio/flutter/plugin/platform/p;

    .line 163
    .line 164
    iget-object v0, v0, Lio/flutter/plugin/platform/p;->j:Lio/flutter/embedding/engine/FlutterJNI;

    .line 165
    .line 166
    if-nez v0, :cond_7

    .line 167
    .line 168
    goto :goto_2

    .line 169
    :cond_7
    invoke-virtual {v0}, Lio/flutter/embedding/engine/FlutterJNI;->IsSurfaceControlEnabled()Z

    .line 170
    .line 171
    .line 172
    move-result v7

    .line 173
    :goto_2
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    invoke-virtual {v1, v0}, LM1/c;->b(Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    goto/16 :goto_6

    .line 181
    .line 182
    :pswitch_2
    check-cast v0, Ljava/util/Map;

    .line 183
    .line 184
    invoke-interface {v0, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    check-cast v2, Ljava/lang/Integer;

    .line 189
    .line 190
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 191
    .line 192
    .line 193
    move-result v2

    .line 194
    invoke-interface {v0, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    check-cast v0, Ljava/lang/Integer;

    .line 199
    .line 200
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 201
    .line 202
    .line 203
    move-result v0

    .line 204
    :try_start_1
    iget-object v3, v9, Lz1/g;->h:Ljava/lang/Object;

    .line 205
    .line 206
    check-cast v3, Lio/flutter/plugin/platform/n;

    .line 207
    .line 208
    invoke-virtual {v3, v2, v0}, Lio/flutter/plugin/platform/n;->j(II)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v1, v14}, LM1/c;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1

    .line 212
    .line 213
    .line 214
    goto/16 :goto_6

    .line 215
    .line 216
    :catch_1
    move-exception v0

    .line 217
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    invoke-virtual {v1, v13, v0, v14}, LM1/c;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 222
    .line 223
    .line 224
    goto/16 :goto_6

    .line 225
    .line 226
    :pswitch_3
    check-cast v0, Ljava/util/List;

    .line 227
    .line 228
    new-instance v10, La2/g;

    .line 229
    .line 230
    move-object v15, v10

    .line 231
    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v7

    .line 235
    check-cast v7, Ljava/lang/Integer;

    .line 236
    .line 237
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 238
    .line 239
    .line 240
    move-result v16

    .line 241
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object v6

    .line 245
    move-object/from16 v17, v6

    .line 246
    .line 247
    check-cast v17, Ljava/lang/Number;

    .line 248
    .line 249
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v5

    .line 253
    move-object/from16 v18, v5

    .line 254
    .line 255
    check-cast v18, Ljava/lang/Number;

    .line 256
    .line 257
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v4

    .line 261
    check-cast v4, Ljava/lang/Integer;

    .line 262
    .line 263
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 264
    .line 265
    .line 266
    move-result v19

    .line 267
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v3

    .line 271
    check-cast v3, Ljava/lang/Integer;

    .line 272
    .line 273
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 274
    .line 275
    .line 276
    move-result v20

    .line 277
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object v21

    .line 281
    const/4 v2, 0x6

    .line 282
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object v22

    .line 286
    const/4 v2, 0x7

    .line 287
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object v2

    .line 291
    check-cast v2, Ljava/lang/Integer;

    .line 292
    .line 293
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 294
    .line 295
    .line 296
    move-result v23

    .line 297
    const/16 v2, 0x8

    .line 298
    .line 299
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object v2

    .line 303
    check-cast v2, Ljava/lang/Integer;

    .line 304
    .line 305
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 306
    .line 307
    .line 308
    move-result v24

    .line 309
    const/16 v2, 0x9

    .line 310
    .line 311
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    move-result-object v2

    .line 315
    check-cast v2, Ljava/lang/Double;

    .line 316
    .line 317
    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    .line 318
    .line 319
    .line 320
    move-result-wide v2

    .line 321
    double-to-float v2, v2

    .line 322
    move/from16 v25, v2

    .line 323
    .line 324
    const/16 v2, 0xa

    .line 325
    .line 326
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 327
    .line 328
    .line 329
    move-result-object v2

    .line 330
    check-cast v2, Ljava/lang/Double;

    .line 331
    .line 332
    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    .line 333
    .line 334
    .line 335
    move-result-wide v2

    .line 336
    double-to-float v2, v2

    .line 337
    move/from16 v26, v2

    .line 338
    .line 339
    const/16 v2, 0xb

    .line 340
    .line 341
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 342
    .line 343
    .line 344
    move-result-object v2

    .line 345
    check-cast v2, Ljava/lang/Integer;

    .line 346
    .line 347
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 348
    .line 349
    .line 350
    move-result v27

    .line 351
    const/16 v2, 0xc

    .line 352
    .line 353
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    move-result-object v2

    .line 357
    check-cast v2, Ljava/lang/Integer;

    .line 358
    .line 359
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 360
    .line 361
    .line 362
    move-result v28

    .line 363
    const/16 v2, 0xd

    .line 364
    .line 365
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 366
    .line 367
    .line 368
    move-result-object v2

    .line 369
    check-cast v2, Ljava/lang/Integer;

    .line 370
    .line 371
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 372
    .line 373
    .line 374
    move-result v29

    .line 375
    const/16 v2, 0xe

    .line 376
    .line 377
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 378
    .line 379
    .line 380
    move-result-object v2

    .line 381
    check-cast v2, Ljava/lang/Integer;

    .line 382
    .line 383
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 384
    .line 385
    .line 386
    move-result v30

    .line 387
    const/16 v2, 0xf

    .line 388
    .line 389
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 390
    .line 391
    .line 392
    move-result-object v0

    .line 393
    check-cast v0, Ljava/lang/Number;

    .line 394
    .line 395
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 396
    .line 397
    .line 398
    move-result-wide v31

    .line 399
    invoke-direct/range {v15 .. v32}, La2/g;-><init>(ILjava/lang/Number;Ljava/lang/Number;IILjava/lang/Object;Ljava/lang/Object;IIFFIIIIJ)V

    .line 400
    .line 401
    .line 402
    :try_start_2
    iget-object v0, v9, Lz1/g;->h:Ljava/lang/Object;

    .line 403
    .line 404
    check-cast v0, Lio/flutter/plugin/platform/n;

    .line 405
    .line 406
    invoke-virtual {v0, v10}, Lio/flutter/plugin/platform/n;->o(La2/g;)V

    .line 407
    .line 408
    .line 409
    invoke-virtual {v1, v14}, LM1/c;->b(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/IllegalStateException; {:try_start_2 .. :try_end_2} :catch_2

    .line 410
    .line 411
    .line 412
    goto/16 :goto_6

    .line 413
    .line 414
    :catch_2
    move-exception v0

    .line 415
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 416
    .line 417
    .line 418
    move-result-object v0

    .line 419
    invoke-virtual {v1, v13, v0, v14}, LM1/c;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 420
    .line 421
    .line 422
    goto/16 :goto_6

    .line 423
    .line 424
    :pswitch_4
    check-cast v0, Ljava/lang/Integer;

    .line 425
    .line 426
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 427
    .line 428
    .line 429
    move-result v0

    .line 430
    :try_start_3
    iget-object v2, v9, Lz1/g;->h:Ljava/lang/Object;

    .line 431
    .line 432
    check-cast v2, Lio/flutter/plugin/platform/n;

    .line 433
    .line 434
    invoke-virtual {v2, v0}, Lio/flutter/plugin/platform/n;->a(I)V

    .line 435
    .line 436
    .line 437
    invoke-virtual {v1, v14}, LM1/c;->b(Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/lang/IllegalStateException; {:try_start_3 .. :try_end_3} :catch_3

    .line 438
    .line 439
    .line 440
    goto/16 :goto_6

    .line 441
    .line 442
    :catch_3
    move-exception v0

    .line 443
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 444
    .line 445
    .line 446
    move-result-object v0

    .line 447
    invoke-virtual {v1, v13, v0, v14}, LM1/c;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 448
    .line 449
    .line 450
    goto/16 :goto_6

    .line 451
    .line 452
    :pswitch_5
    check-cast v0, Ljava/util/Map;

    .line 453
    .line 454
    const-string v2, "params"

    .line 455
    .line 456
    invoke-interface {v0, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 457
    .line 458
    .line 459
    move-result v3

    .line 460
    if-eqz v3, :cond_8

    .line 461
    .line 462
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 463
    .line 464
    .line 465
    move-result-object v2

    .line 466
    check-cast v2, [B

    .line 467
    .line 468
    invoke-static {v2}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 469
    .line 470
    .line 471
    move-result-object v2

    .line 472
    goto :goto_3

    .line 473
    :cond_8
    move-object v2, v14

    .line 474
    :goto_3
    :try_start_4
    invoke-interface {v0, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 475
    .line 476
    .line 477
    move-result-object v3

    .line 478
    check-cast v3, Ljava/lang/Integer;

    .line 479
    .line 480
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 481
    .line 482
    .line 483
    move-result v3

    .line 484
    const-string v4, "viewType"

    .line 485
    .line 486
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 487
    .line 488
    .line 489
    move-result-object v4

    .line 490
    check-cast v4, Ljava/lang/String;

    .line 491
    .line 492
    invoke-interface {v0, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 493
    .line 494
    .line 495
    move-result-object v0

    .line 496
    check-cast v0, Ljava/lang/Integer;

    .line 497
    .line 498
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 499
    .line 500
    .line 501
    move-result v0

    .line 502
    iget-object v5, v9, Lz1/g;->h:Ljava/lang/Object;

    .line 503
    .line 504
    check-cast v5, Lio/flutter/plugin/platform/n;

    .line 505
    .line 506
    iget-object v5, v5, Lio/flutter/plugin/platform/n;->g:Ljava/lang/Object;

    .line 507
    .line 508
    check-cast v5, Lio/flutter/plugin/platform/p;

    .line 509
    .line 510
    iget-object v6, v5, Lio/flutter/plugin/platform/p;->f:Lio/flutter/plugin/platform/n;

    .line 511
    .line 512
    iget-object v6, v6, Lio/flutter/plugin/platform/n;->g:Ljava/lang/Object;

    .line 513
    .line 514
    check-cast v6, Ljava/util/HashMap;

    .line 515
    .line 516
    invoke-virtual {v6, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 517
    .line 518
    .line 519
    move-result-object v6

    .line 520
    check-cast v6, Lm2/v;

    .line 521
    .line 522
    if-eqz v6, :cond_b

    .line 523
    .line 524
    if-eqz v2, :cond_9

    .line 525
    .line 526
    iget-object v4, v6, Lm2/v;->a:Lb2/r;

    .line 527
    .line 528
    invoke-virtual {v4, v2}, Lb2/r;->a(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    .line 529
    .line 530
    .line 531
    move-result-object v2

    .line 532
    goto :goto_4

    .line 533
    :cond_9
    move-object v2, v14

    .line 534
    :goto_4
    invoke-virtual {v6, v2}, Lm2/v;->a(Ljava/lang/Object;)Lio/flutter/plugin/platform/g;

    .line 535
    .line 536
    .line 537
    move-result-object v2

    .line 538
    invoke-interface {v2}, Lio/flutter/plugin/platform/g;->getView()Landroid/view/View;

    .line 539
    .line 540
    .line 541
    move-result-object v4

    .line 542
    if-eqz v4, :cond_a

    .line 543
    .line 544
    invoke-virtual {v4, v0}, Landroid/view/View;->setLayoutDirection(I)V

    .line 545
    .line 546
    .line 547
    iget-object v0, v5, Lio/flutter/plugin/platform/p;->n:Landroid/util/SparseArray;

    .line 548
    .line 549
    invoke-virtual {v0, v3, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 550
    .line 551
    .line 552
    invoke-virtual {v1, v14}, LM1/c;->b(Ljava/lang/Object;)V

    .line 553
    .line 554
    .line 555
    goto :goto_6

    .line 556
    :catch_4
    move-exception v0

    .line 557
    goto :goto_5

    .line 558
    :cond_a
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 559
    .line 560
    const-string v2, "PlatformView#getView() returned null, but an Android view reference was expected."

    .line 561
    .line 562
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 563
    .line 564
    .line 565
    throw v0

    .line 566
    :cond_b
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 567
    .line 568
    new-instance v2, Ljava/lang/StringBuilder;

    .line 569
    .line 570
    const-string v3, "Trying to create a platform view of unregistered type: "

    .line 571
    .line 572
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 573
    .line 574
    .line 575
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 576
    .line 577
    .line 578
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 579
    .line 580
    .line 581
    move-result-object v2

    .line 582
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 583
    .line 584
    .line 585
    throw v0
    :try_end_4
    .catch Ljava/lang/IllegalStateException; {:try_start_4 .. :try_end_4} :catch_4

    .line 586
    :goto_5
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 587
    .line 588
    .line 589
    move-result-object v0

    .line 590
    invoke-virtual {v1, v13, v0, v14}, LM1/c;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 591
    .line 592
    .line 593
    :goto_6
    return-void

    .line 594
    nop

    .line 595
    :sswitch_data_0
    .sparse-switch
        -0x509a5f04 -> :sswitch_5
        -0x2d106975 -> :sswitch_4
        0x696df3f -> :sswitch_3
        0x2261393d -> :sswitch_2
        0x2cc8f227 -> :sswitch_1
        0x63a5261f -> :sswitch_0
    .end sparse-switch

    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private final y(Lb2/a;LM1/c;)V
    .locals 3

    .line 1
    iget-object v0, p1, Lb2/a;->g:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, LK1/c;->g:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, La2/j;

    .line 11
    .line 12
    const-string v2, "get"

    .line 13
    .line 14
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-nez v2, :cond_1

    .line 19
    .line 20
    const-string v2, "put"

    .line 21
    .line 22
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    invoke-virtual {p2}, LM1/c;->c()V

    .line 29
    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_0
    iget-object p1, p1, Lb2/a;->h:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p1, [B

    .line 35
    .line 36
    iput-object p1, v1, La2/j;->b:[B

    .line 37
    .line 38
    const/4 p1, 0x0

    .line 39
    invoke-virtual {p2, p1}, LM1/c;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    const/4 p1, 0x1

    .line 44
    iput-boolean p1, v1, La2/j;->f:Z

    .line 45
    .line 46
    iget-boolean p1, v1, La2/j;->e:Z

    .line 47
    .line 48
    if-nez p1, :cond_3

    .line 49
    .line 50
    iget-boolean p1, v1, La2/j;->a:Z

    .line 51
    .line 52
    if-nez p1, :cond_2

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    iput-object p2, v1, La2/j;->d:LM1/c;

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    :goto_0
    iget-object p1, v1, La2/j;->b:[B

    .line 59
    .line 60
    invoke-static {p1}, La2/j;->a([B)Ljava/util/HashMap;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {p2, p1}, LM1/c;->b(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    :goto_1
    return-void
.end method


# virtual methods
.method public a()V
    .locals 0

    .line 1
    return-void
.end method

.method public b(Ljava/lang/String;Lb2/e;LG0/f;)V
    .locals 1

    .line 1
    iget-object v0, p0, LK1/c;->g:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LT1/j;

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2, p3}, LT1/j;->b(Ljava/lang/String;Lb2/e;LG0/f;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public c(ILjava/io/Serializable;)V
    .locals 3

    .line 1
    packed-switch p1, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    :pswitch_0
    const-string v0, ""

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :pswitch_1
    const-string v0, "RESULT_DELETE_SKIP_FILE_SUCCESS"

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :pswitch_2
    const-string v0, "RESULT_INSTALL_SKIP_FILE_SUCCESS"

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :pswitch_3
    const-string v0, "RESULT_PARSE_EXCEPTION"

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :pswitch_4
    const-string v0, "RESULT_IO_EXCEPTION"

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :pswitch_5
    const-string v0, "RESULT_BASELINE_PROFILE_NOT_FOUND"

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :pswitch_6
    const-string v0, "RESULT_DESIRED_FORMAT_UNSUPPORTED"

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :pswitch_7
    const-string v0, "RESULT_NOT_WRITABLE"

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :pswitch_8
    const-string v0, "RESULT_UNSUPPORTED_ART_VERSION"

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :pswitch_9
    const-string v0, "RESULT_ALREADY_INSTALLED"

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :pswitch_a
    const-string v0, "RESULT_INSTALL_SUCCESS"

    .line 35
    .line 36
    :goto_0
    const/4 v1, 0x6

    .line 37
    const-string v2, "ProfileInstaller"

    .line 38
    .line 39
    if-eq p1, v1, :cond_0

    .line 40
    .line 41
    const/4 v1, 0x7

    .line 42
    if-eq p1, v1, :cond_0

    .line 43
    .line 44
    const/16 v1, 0x8

    .line 45
    .line 46
    if-eq p1, v1, :cond_0

    .line 47
    .line 48
    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_0
    check-cast p2, Ljava/lang/Throwable;

    .line 53
    .line 54
    invoke-static {v2, v0, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 55
    .line 56
    .line 57
    :goto_1
    iget-object p2, p0, LK1/c;->g:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast p2, Landroidx/profileinstaller/ProfileInstallReceiver;

    .line 60
    .line 61
    invoke-virtual {p2, p1}, Landroid/content/BroadcastReceiver;->setResultCode(I)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :pswitch_data_0
    .packed-switch 0x1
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

.method public e(Ljava/lang/String;Ljava/nio/ByteBuffer;)V
    .locals 2

    .line 1
    iget-object v0, p0, LK1/c;->g:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LT1/j;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, p1, p2, v1}, LT1/j;->s(Ljava/lang/String;Ljava/nio/ByteBuffer;Lb2/f;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public f()V
    .locals 2

    .line 1
    const-string v0, "ProfileInstaller"

    .line 2
    .line 3
    const-string v1, "DIAGNOSTIC_PROFILE_IS_COMPRESSED"

    .line 4
    .line 5
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public g(LL2/e;Lr2/d;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, LJ/s;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p1, v1}, LJ/s;-><init>(LL2/e;I)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, LK1/c;->g:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p1, Lz1/g;

    .line 10
    .line 11
    invoke-virtual {p1, v0, p2}, Lz1/g;->g(LL2/e;Lr2/d;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    sget-object p2, Ls2/a;->f:Ls2/a;

    .line 16
    .line 17
    if-ne p1, p2, :cond_0

    .line 18
    .line 19
    return-object p1

    .line 20
    :cond_0
    sget-object p1, Lp2/h;->a:Lp2/h;

    .line 21
    .line 22
    return-object p1
.end method

.method public getData()LL2/d;
    .locals 1

    .line 1
    iget-object v0, p0, LK1/c;->g:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LJ/h;

    .line 4
    .line 5
    invoke-interface {v0}, LJ/h;->getData()LL2/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public h(Lb2/a;LM1/c;)V
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const/16 v3, 0xb

    .line 8
    .line 9
    const/16 v9, 0x8

    .line 10
    .line 11
    const/4 v10, 0x2

    .line 12
    const-string v11, "error"

    .line 13
    .line 14
    const/4 v12, 0x0

    .line 15
    const/4 v13, 0x0

    .line 16
    const/4 v14, 0x3

    .line 17
    const/4 v4, 0x1

    .line 18
    iget v5, v1, LK1/c;->f:I

    .line 19
    .line 20
    packed-switch v5, :pswitch_data_0

    .line 21
    .line 22
    .line 23
    :pswitch_0
    const-string v5, "data"

    .line 24
    .line 25
    iget-object v6, v1, LK1/c;->g:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v6, Lz1/g;

    .line 28
    .line 29
    iget-object v7, v6, Lz1/g;->h:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v7, Lb0/o;

    .line 32
    .line 33
    if-nez v7, :cond_0

    .line 34
    .line 35
    goto/16 :goto_e

    .line 36
    .line 37
    :cond_0
    iget-object v7, v0, Lb2/a;->g:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v7, Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    const/16 v8, 0x1a

    .line 45
    .line 46
    iget-object v0, v0, Lb2/a;->h:Ljava/lang/Object;

    .line 47
    .line 48
    invoke-virtual {v7}, Ljava/lang/String;->hashCode()I

    .line 49
    .line 50
    .line 51
    move-result v21

    .line 52
    sparse-switch v21, :sswitch_data_0

    .line 53
    .line 54
    .line 55
    :goto_0
    const/16 v20, -0x1

    .line 56
    .line 57
    goto/16 :goto_1

    .line 58
    .line 59
    :sswitch_0
    const-string v15, "TextInput.requestAutofill"

    .line 60
    .line 61
    invoke-virtual {v7, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v7

    .line 65
    if-nez v7, :cond_1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    const/16 v20, 0x9

    .line 69
    .line 70
    goto/16 :goto_1

    .line 71
    .line 72
    :sswitch_1
    const-string v15, "TextInput.clearClient"

    .line 73
    .line 74
    invoke-virtual {v7, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v7

    .line 78
    if-nez v7, :cond_2

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_2
    move/from16 v20, v9

    .line 82
    .line 83
    goto/16 :goto_1

    .line 84
    .line 85
    :sswitch_2
    const-string v15, "TextInput.finishAutofillContext"

    .line 86
    .line 87
    invoke-virtual {v7, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v7

    .line 91
    if-nez v7, :cond_3

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_3
    const/16 v20, 0x7

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :sswitch_3
    const-string v15, "TextInput.setEditableSizeAndTransform"

    .line 98
    .line 99
    invoke-virtual {v7, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v7

    .line 103
    if-nez v7, :cond_4

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_4
    const/16 v20, 0x6

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :sswitch_4
    const-string v15, "TextInput.sendAppPrivateCommand"

    .line 110
    .line 111
    invoke-virtual {v7, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v7

    .line 115
    if-nez v7, :cond_5

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_5
    const/16 v20, 0x5

    .line 119
    .line 120
    goto :goto_1

    .line 121
    :sswitch_5
    const-string v15, "TextInput.show"

    .line 122
    .line 123
    invoke-virtual {v7, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v7

    .line 127
    if-nez v7, :cond_6

    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_6
    const/16 v20, 0x4

    .line 131
    .line 132
    goto :goto_1

    .line 133
    :sswitch_6
    const-string v15, "TextInput.hide"

    .line 134
    .line 135
    invoke-virtual {v7, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v7

    .line 139
    if-nez v7, :cond_7

    .line 140
    .line 141
    goto :goto_0

    .line 142
    :cond_7
    move/from16 v20, v14

    .line 143
    .line 144
    goto :goto_1

    .line 145
    :sswitch_7
    const-string v15, "TextInput.setClient"

    .line 146
    .line 147
    invoke-virtual {v7, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v7

    .line 151
    if-nez v7, :cond_8

    .line 152
    .line 153
    goto :goto_0

    .line 154
    :cond_8
    move/from16 v20, v10

    .line 155
    .line 156
    goto :goto_1

    .line 157
    :sswitch_8
    const-string v15, "TextInput.setEditingState"

    .line 158
    .line 159
    invoke-virtual {v7, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v7

    .line 163
    if-nez v7, :cond_9

    .line 164
    .line 165
    goto :goto_0

    .line 166
    :cond_9
    move/from16 v20, v4

    .line 167
    .line 168
    goto :goto_1

    .line 169
    :sswitch_9
    const-string v15, "TextInput.setPlatformViewClient"

    .line 170
    .line 171
    invoke-virtual {v7, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v7

    .line 175
    if-nez v7, :cond_a

    .line 176
    .line 177
    goto :goto_0

    .line 178
    :cond_a
    move/from16 v20, v12

    .line 179
    .line 180
    :goto_1
    packed-switch v20, :pswitch_data_1

    .line 181
    .line 182
    .line 183
    invoke-virtual/range {p2 .. p2}, LM1/c;->c()V

    .line 184
    .line 185
    .line 186
    goto/16 :goto_e

    .line 187
    .line 188
    :pswitch_1
    iget-object v0, v6, Lz1/g;->h:Ljava/lang/Object;

    .line 189
    .line 190
    check-cast v0, Lb0/o;

    .line 191
    .line 192
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 193
    .line 194
    iget-object v0, v0, Lb0/o;->g:Ljava/lang/Object;

    .line 195
    .line 196
    check-cast v0, Lio/flutter/plugin/editing/j;

    .line 197
    .line 198
    if-lt v3, v8, :cond_b

    .line 199
    .line 200
    iget-object v3, v0, Lio/flutter/plugin/editing/j;->c:Landroid/view/autofill/AutofillManager;

    .line 201
    .line 202
    if-eqz v3, :cond_c

    .line 203
    .line 204
    iget-object v3, v0, Lio/flutter/plugin/editing/j;->g:Landroid/util/SparseArray;

    .line 205
    .line 206
    if-eqz v3, :cond_c

    .line 207
    .line 208
    iget-object v3, v0, Lio/flutter/plugin/editing/j;->f:La2/m;

    .line 209
    .line 210
    iget-object v3, v3, La2/m;->j:LI1/C;

    .line 211
    .line 212
    iget-object v3, v3, LI1/C;->f:Ljava/lang/Object;

    .line 213
    .line 214
    check-cast v3, Ljava/lang/String;

    .line 215
    .line 216
    new-array v5, v10, [I

    .line 217
    .line 218
    iget-object v6, v0, Lio/flutter/plugin/editing/j;->a:Landroid/view/View;

    .line 219
    .line 220
    invoke-virtual {v6, v5}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 221
    .line 222
    .line 223
    new-instance v7, Landroid/graphics/Rect;

    .line 224
    .line 225
    iget-object v8, v0, Lio/flutter/plugin/editing/j;->m:Landroid/graphics/Rect;

    .line 226
    .line 227
    invoke-direct {v7, v8}, Landroid/graphics/Rect;-><init>(Landroid/graphics/Rect;)V

    .line 228
    .line 229
    .line 230
    aget v8, v5, v12

    .line 231
    .line 232
    aget v4, v5, v4

    .line 233
    .line 234
    invoke-virtual {v7, v8, v4}, Landroid/graphics/Rect;->offset(II)V

    .line 235
    .line 236
    .line 237
    iget-object v0, v0, Lio/flutter/plugin/editing/j;->c:Landroid/view/autofill/AutofillManager;

    .line 238
    .line 239
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 240
    .line 241
    .line 242
    move-result v3

    .line 243
    invoke-static {v0, v6, v3, v7}, Lio/flutter/plugin/editing/i;->w(Landroid/view/autofill/AutofillManager;Landroid/view/View;ILandroid/graphics/Rect;)V

    .line 244
    .line 245
    .line 246
    goto :goto_2

    .line 247
    :cond_b
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 248
    .line 249
    .line 250
    :cond_c
    :goto_2
    invoke-virtual {v2, v13}, LM1/c;->b(Ljava/lang/Object;)V

    .line 251
    .line 252
    .line 253
    goto/16 :goto_e

    .line 254
    .line 255
    :pswitch_2
    iget-object v0, v6, Lz1/g;->h:Ljava/lang/Object;

    .line 256
    .line 257
    check-cast v0, Lb0/o;

    .line 258
    .line 259
    iget-object v0, v0, Lb0/o;->g:Ljava/lang/Object;

    .line 260
    .line 261
    check-cast v0, Lio/flutter/plugin/editing/j;

    .line 262
    .line 263
    iget-object v3, v0, Lio/flutter/plugin/editing/j;->e:LB/l;

    .line 264
    .line 265
    iget v3, v3, LB/l;->b:I

    .line 266
    .line 267
    if-ne v3, v14, :cond_d

    .line 268
    .line 269
    goto :goto_3

    .line 270
    :cond_d
    iget-object v3, v0, Lio/flutter/plugin/editing/j;->h:Lio/flutter/plugin/editing/f;

    .line 271
    .line 272
    invoke-virtual {v3, v0}, Lio/flutter/plugin/editing/f;->e(Lio/flutter/plugin/editing/e;)V

    .line 273
    .line 274
    .line 275
    invoke-virtual {v0}, Lio/flutter/plugin/editing/j;->d()V

    .line 276
    .line 277
    .line 278
    iput-object v13, v0, Lio/flutter/plugin/editing/j;->f:La2/m;

    .line 279
    .line 280
    invoke-virtual {v0, v13}, Lio/flutter/plugin/editing/j;->e(La2/m;)V

    .line 281
    .line 282
    .line 283
    new-instance v3, LB/l;

    .line 284
    .line 285
    invoke-direct {v3, v4, v12}, LB/l;-><init>(II)V

    .line 286
    .line 287
    .line 288
    iput-object v3, v0, Lio/flutter/plugin/editing/j;->e:LB/l;

    .line 289
    .line 290
    iput-object v13, v0, Lio/flutter/plugin/editing/j;->m:Landroid/graphics/Rect;

    .line 291
    .line 292
    sget-object v3, LB/B;->a:Ljava/lang/reflect/Field;

    .line 293
    .line 294
    iget-object v3, v0, Lio/flutter/plugin/editing/j;->a:Landroid/view/View;

    .line 295
    .line 296
    invoke-static {v3}, LB/t;->a(Landroid/view/View;)LB/W;

    .line 297
    .line 298
    .line 299
    move-result-object v4

    .line 300
    if-eqz v4, :cond_e

    .line 301
    .line 302
    iget-object v4, v4, LB/W;->a:LB/U;

    .line 303
    .line 304
    invoke-virtual {v4, v9}, LB/U;->m(I)Z

    .line 305
    .line 306
    .line 307
    move-result v4

    .line 308
    if-nez v4, :cond_e

    .line 309
    .line 310
    iget-object v0, v0, Lio/flutter/plugin/editing/j;->b:Landroid/view/inputmethod/InputMethodManager;

    .line 311
    .line 312
    invoke-virtual {v0, v3}, Landroid/view/inputmethod/InputMethodManager;->restartInput(Landroid/view/View;)V

    .line 313
    .line 314
    .line 315
    :cond_e
    :goto_3
    invoke-virtual {v2, v13}, LM1/c;->b(Ljava/lang/Object;)V

    .line 316
    .line 317
    .line 318
    goto/16 :goto_e

    .line 319
    .line 320
    :pswitch_3
    iget-object v3, v6, Lz1/g;->h:Ljava/lang/Object;

    .line 321
    .line 322
    check-cast v3, Lb0/o;

    .line 323
    .line 324
    check-cast v0, Ljava/lang/Boolean;

    .line 325
    .line 326
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 327
    .line 328
    .line 329
    move-result v0

    .line 330
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 331
    .line 332
    if-lt v4, v8, :cond_11

    .line 333
    .line 334
    iget-object v3, v3, Lb0/o;->g:Ljava/lang/Object;

    .line 335
    .line 336
    check-cast v3, Lio/flutter/plugin/editing/j;

    .line 337
    .line 338
    iget-object v3, v3, Lio/flutter/plugin/editing/j;->c:Landroid/view/autofill/AutofillManager;

    .line 339
    .line 340
    if-nez v3, :cond_f

    .line 341
    .line 342
    goto :goto_4

    .line 343
    :cond_f
    if-eqz v0, :cond_10

    .line 344
    .line 345
    invoke-static {v3}, Lio/flutter/plugin/editing/i;->u(Landroid/view/autofill/AutofillManager;)V

    .line 346
    .line 347
    .line 348
    goto :goto_4

    .line 349
    :cond_10
    invoke-static {v3}, Lio/flutter/plugin/editing/i;->D(Landroid/view/autofill/AutofillManager;)V

    .line 350
    .line 351
    .line 352
    goto :goto_4

    .line 353
    :cond_11
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 354
    .line 355
    .line 356
    :goto_4
    invoke-virtual {v2, v13}, LM1/c;->b(Ljava/lang/Object;)V

    .line 357
    .line 358
    .line 359
    goto/16 :goto_e

    .line 360
    .line 361
    :pswitch_4
    :try_start_0
    check-cast v0, Lorg/json/JSONObject;

    .line 362
    .line 363
    const-string v3, "width"

    .line 364
    .line 365
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->getDouble(Ljava/lang/String;)D

    .line 366
    .line 367
    .line 368
    move-result-wide v15

    .line 369
    const-string v3, "height"

    .line 370
    .line 371
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->getDouble(Ljava/lang/String;)D

    .line 372
    .line 373
    .line 374
    move-result-wide v17

    .line 375
    const-string v3, "transform"

    .line 376
    .line 377
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 378
    .line 379
    .line 380
    move-result-object v0

    .line 381
    const/16 v3, 0x10

    .line 382
    .line 383
    new-array v5, v3, [D

    .line 384
    .line 385
    :goto_5
    if-ge v12, v3, :cond_12

    .line 386
    .line 387
    invoke-virtual {v0, v12}, Lorg/json/JSONArray;->getDouble(I)D

    .line 388
    .line 389
    .line 390
    move-result-wide v7

    .line 391
    aput-wide v7, v5, v12

    .line 392
    .line 393
    add-int/2addr v12, v4

    .line 394
    goto :goto_5

    .line 395
    :catch_0
    move-exception v0

    .line 396
    goto :goto_6

    .line 397
    :cond_12
    iget-object v0, v6, Lz1/g;->h:Ljava/lang/Object;

    .line 398
    .line 399
    move-object v14, v0

    .line 400
    check-cast v14, Lb0/o;

    .line 401
    .line 402
    move-object/from16 v19, v5

    .line 403
    .line 404
    invoke-virtual/range {v14 .. v19}, Lb0/o;->g(DD[D)V

    .line 405
    .line 406
    .line 407
    invoke-virtual {v2, v13}, LM1/c;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 408
    .line 409
    .line 410
    goto/16 :goto_e

    .line 411
    .line 412
    :goto_6
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 413
    .line 414
    .line 415
    move-result-object v0

    .line 416
    invoke-virtual {v2, v11, v0, v13}, LM1/c;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 417
    .line 418
    .line 419
    goto/16 :goto_e

    .line 420
    .line 421
    :pswitch_5
    :try_start_1
    check-cast v0, Lorg/json/JSONObject;

    .line 422
    .line 423
    const-string v3, "action"

    .line 424
    .line 425
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 426
    .line 427
    .line 428
    move-result-object v3

    .line 429
    invoke-virtual {v0, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 430
    .line 431
    .line 432
    move-result-object v0

    .line 433
    if-eqz v0, :cond_13

    .line 434
    .line 435
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 436
    .line 437
    .line 438
    move-result v4

    .line 439
    if-nez v4, :cond_13

    .line 440
    .line 441
    new-instance v4, Landroid/os/Bundle;

    .line 442
    .line 443
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 444
    .line 445
    .line 446
    invoke-virtual {v4, v5, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 447
    .line 448
    .line 449
    goto :goto_7

    .line 450
    :catch_1
    move-exception v0

    .line 451
    goto :goto_8

    .line 452
    :cond_13
    move-object v4, v13

    .line 453
    :goto_7
    iget-object v0, v6, Lz1/g;->h:Ljava/lang/Object;

    .line 454
    .line 455
    check-cast v0, Lb0/o;

    .line 456
    .line 457
    iget-object v0, v0, Lb0/o;->g:Ljava/lang/Object;

    .line 458
    .line 459
    check-cast v0, Lio/flutter/plugin/editing/j;

    .line 460
    .line 461
    iget-object v5, v0, Lio/flutter/plugin/editing/j;->b:Landroid/view/inputmethod/InputMethodManager;

    .line 462
    .line 463
    iget-object v0, v0, Lio/flutter/plugin/editing/j;->a:Landroid/view/View;

    .line 464
    .line 465
    invoke-virtual {v5, v0, v3, v4}, Landroid/view/inputmethod/InputMethodManager;->sendAppPrivateCommand(Landroid/view/View;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 466
    .line 467
    .line 468
    invoke-virtual {v2, v13}, LM1/c;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    .line 469
    .line 470
    .line 471
    goto/16 :goto_e

    .line 472
    .line 473
    :goto_8
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 474
    .line 475
    .line 476
    move-result-object v0

    .line 477
    invoke-virtual {v2, v11, v0, v13}, LM1/c;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 478
    .line 479
    .line 480
    goto/16 :goto_e

    .line 481
    .line 482
    :pswitch_6
    iget-object v0, v6, Lz1/g;->h:Ljava/lang/Object;

    .line 483
    .line 484
    check-cast v0, Lb0/o;

    .line 485
    .line 486
    iget-object v0, v0, Lb0/o;->g:Ljava/lang/Object;

    .line 487
    .line 488
    check-cast v0, Lio/flutter/plugin/editing/j;

    .line 489
    .line 490
    iget-object v4, v0, Lio/flutter/plugin/editing/j;->a:Landroid/view/View;

    .line 491
    .line 492
    iget-object v5, v0, Lio/flutter/plugin/editing/j;->f:La2/m;

    .line 493
    .line 494
    iget-object v6, v0, Lio/flutter/plugin/editing/j;->b:Landroid/view/inputmethod/InputMethodManager;

    .line 495
    .line 496
    if-eqz v5, :cond_15

    .line 497
    .line 498
    iget-object v5, v5, La2/m;->g:La2/n;

    .line 499
    .line 500
    iget v5, v5, La2/n;->a:I

    .line 501
    .line 502
    if-eq v5, v3, :cond_14

    .line 503
    .line 504
    goto :goto_9

    .line 505
    :cond_14
    invoke-virtual {v0}, Lio/flutter/plugin/editing/j;->d()V

    .line 506
    .line 507
    .line 508
    invoke-virtual {v4}, Landroid/view/View;->getApplicationWindowToken()Landroid/os/IBinder;

    .line 509
    .line 510
    .line 511
    move-result-object v0

    .line 512
    invoke-virtual {v6, v0, v12}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    .line 513
    .line 514
    .line 515
    goto :goto_a

    .line 516
    :cond_15
    :goto_9
    invoke-virtual {v4}, Landroid/view/View;->requestFocus()Z

    .line 517
    .line 518
    .line 519
    invoke-virtual {v6, v4, v12}, Landroid/view/inputmethod/InputMethodManager;->showSoftInput(Landroid/view/View;I)Z

    .line 520
    .line 521
    .line 522
    :goto_a
    invoke-virtual {v2, v13}, LM1/c;->b(Ljava/lang/Object;)V

    .line 523
    .line 524
    .line 525
    goto/16 :goto_e

    .line 526
    .line 527
    :pswitch_7
    iget-object v0, v6, Lz1/g;->h:Ljava/lang/Object;

    .line 528
    .line 529
    check-cast v0, Lb0/o;

    .line 530
    .line 531
    iget-object v0, v0, Lb0/o;->g:Ljava/lang/Object;

    .line 532
    .line 533
    check-cast v0, Lio/flutter/plugin/editing/j;

    .line 534
    .line 535
    iget-object v3, v0, Lio/flutter/plugin/editing/j;->e:LB/l;

    .line 536
    .line 537
    iget v3, v3, LB/l;->b:I

    .line 538
    .line 539
    const/4 v4, 0x4

    .line 540
    if-ne v3, v4, :cond_16

    .line 541
    .line 542
    invoke-virtual {v0}, Lio/flutter/plugin/editing/j;->d()V

    .line 543
    .line 544
    .line 545
    goto :goto_b

    .line 546
    :cond_16
    invoke-virtual {v0}, Lio/flutter/plugin/editing/j;->d()V

    .line 547
    .line 548
    .line 549
    iget-object v3, v0, Lio/flutter/plugin/editing/j;->a:Landroid/view/View;

    .line 550
    .line 551
    invoke-virtual {v3}, Landroid/view/View;->getApplicationWindowToken()Landroid/os/IBinder;

    .line 552
    .line 553
    .line 554
    move-result-object v3

    .line 555
    iget-object v0, v0, Lio/flutter/plugin/editing/j;->b:Landroid/view/inputmethod/InputMethodManager;

    .line 556
    .line 557
    invoke-virtual {v0, v3, v12}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    .line 558
    .line 559
    .line 560
    :goto_b
    invoke-virtual {v2, v13}, LM1/c;->b(Ljava/lang/Object;)V

    .line 561
    .line 562
    .line 563
    goto/16 :goto_e

    .line 564
    .line 565
    :pswitch_8
    :try_start_2
    check-cast v0, Lorg/json/JSONArray;

    .line 566
    .line 567
    invoke-virtual {v0, v12}, Lorg/json/JSONArray;->getInt(I)I

    .line 568
    .line 569
    .line 570
    move-result v3

    .line 571
    invoke-virtual {v0, v4}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 572
    .line 573
    .line 574
    move-result-object v0

    .line 575
    iget-object v4, v6, Lz1/g;->h:Ljava/lang/Object;

    .line 576
    .line 577
    check-cast v4, Lb0/o;

    .line 578
    .line 579
    invoke-static {v0}, La2/m;->a(Lorg/json/JSONObject;)La2/m;

    .line 580
    .line 581
    .line 582
    move-result-object v0

    .line 583
    invoke-virtual {v4, v3, v0}, Lb0/o;->f(ILa2/m;)V

    .line 584
    .line 585
    .line 586
    invoke-virtual {v2, v13}, LM1/c;->b(Ljava/lang/Object;)V
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/lang/NoSuchFieldException; {:try_start_2 .. :try_end_2} :catch_2

    .line 587
    .line 588
    .line 589
    goto :goto_e

    .line 590
    :catch_2
    move-exception v0

    .line 591
    goto :goto_c

    .line 592
    :catch_3
    move-exception v0

    .line 593
    :goto_c
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 594
    .line 595
    .line 596
    move-result-object v0

    .line 597
    invoke-virtual {v2, v11, v0, v13}, LM1/c;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 598
    .line 599
    .line 600
    goto :goto_e

    .line 601
    :pswitch_9
    :try_start_3
    check-cast v0, Lorg/json/JSONObject;

    .line 602
    .line 603
    iget-object v3, v6, Lz1/g;->h:Ljava/lang/Object;

    .line 604
    .line 605
    check-cast v3, Lb0/o;

    .line 606
    .line 607
    invoke-static {v0}, La2/o;->a(Lorg/json/JSONObject;)La2/o;

    .line 608
    .line 609
    .line 610
    move-result-object v0

    .line 611
    invoke-virtual {v3, v0}, Lb0/o;->i(La2/o;)V

    .line 612
    .line 613
    .line 614
    invoke-virtual {v2, v13}, LM1/c;->b(Ljava/lang/Object;)V
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_4

    .line 615
    .line 616
    .line 617
    goto :goto_e

    .line 618
    :catch_4
    move-exception v0

    .line 619
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 620
    .line 621
    .line 622
    move-result-object v0

    .line 623
    invoke-virtual {v2, v11, v0, v13}, LM1/c;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 624
    .line 625
    .line 626
    goto :goto_e

    .line 627
    :pswitch_a
    :try_start_4
    check-cast v0, Lorg/json/JSONObject;

    .line 628
    .line 629
    const-string v3, "platformViewId"

    .line 630
    .line 631
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 632
    .line 633
    .line 634
    move-result v3

    .line 635
    const-string v4, "usesVirtualDisplay"

    .line 636
    .line 637
    invoke-virtual {v0, v4, v12}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 638
    .line 639
    .line 640
    move-result v0

    .line 641
    iget-object v4, v6, Lz1/g;->h:Ljava/lang/Object;

    .line 642
    .line 643
    check-cast v4, Lb0/o;

    .line 644
    .line 645
    iget-object v4, v4, Lb0/o;->g:Ljava/lang/Object;

    .line 646
    .line 647
    check-cast v4, Lio/flutter/plugin/editing/j;

    .line 648
    .line 649
    if-eqz v0, :cond_17

    .line 650
    .line 651
    iget-object v0, v4, Lio/flutter/plugin/editing/j;->a:Landroid/view/View;

    .line 652
    .line 653
    invoke-virtual {v0}, Landroid/view/View;->requestFocus()Z

    .line 654
    .line 655
    .line 656
    new-instance v5, LB/l;

    .line 657
    .line 658
    invoke-direct {v5, v14, v3}, LB/l;-><init>(II)V

    .line 659
    .line 660
    .line 661
    iput-object v5, v4, Lio/flutter/plugin/editing/j;->e:LB/l;

    .line 662
    .line 663
    iget-object v3, v4, Lio/flutter/plugin/editing/j;->b:Landroid/view/inputmethod/InputMethodManager;

    .line 664
    .line 665
    invoke-virtual {v3, v0}, Landroid/view/inputmethod/InputMethodManager;->restartInput(Landroid/view/View;)V

    .line 666
    .line 667
    .line 668
    iput-boolean v12, v4, Lio/flutter/plugin/editing/j;->i:Z

    .line 669
    .line 670
    goto :goto_d

    .line 671
    :cond_17
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 672
    .line 673
    .line 674
    new-instance v0, LB/l;

    .line 675
    .line 676
    const/4 v5, 0x4

    .line 677
    invoke-direct {v0, v5, v3}, LB/l;-><init>(II)V

    .line 678
    .line 679
    .line 680
    iput-object v0, v4, Lio/flutter/plugin/editing/j;->e:LB/l;

    .line 681
    .line 682
    iput-object v13, v4, Lio/flutter/plugin/editing/j;->j:Landroid/view/inputmethod/InputConnection;

    .line 683
    .line 684
    :goto_d
    invoke-virtual {v2, v13}, LM1/c;->b(Ljava/lang/Object;)V
    :try_end_4
    .catch Lorg/json/JSONException; {:try_start_4 .. :try_end_4} :catch_5

    .line 685
    .line 686
    .line 687
    goto :goto_e

    .line 688
    :catch_5
    move-exception v0

    .line 689
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 690
    .line 691
    .line 692
    move-result-object v0

    .line 693
    invoke-virtual {v2, v11, v0, v13}, LM1/c;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 694
    .line 695
    .line 696
    :goto_e
    return-void

    .line 697
    :pswitch_b
    invoke-direct/range {p0 .. p2}, LK1/c;->y(Lb2/a;LM1/c;)V

    .line 698
    .line 699
    .line 700
    return-void

    .line 701
    :pswitch_c
    invoke-direct/range {p0 .. p2}, LK1/c;->x(Lb2/a;LM1/c;)V

    .line 702
    .line 703
    .line 704
    return-void

    .line 705
    :pswitch_d
    const-string v5, "No such clipboard content format: "

    .line 706
    .line 707
    iget-object v6, v1, LK1/c;->g:Ljava/lang/Object;

    .line 708
    .line 709
    check-cast v6, Lz1/g;

    .line 710
    .line 711
    iget-object v7, v6, Lz1/g;->h:Ljava/lang/Object;

    .line 712
    .line 713
    check-cast v7, Lio/flutter/plugin/platform/n;

    .line 714
    .line 715
    if-nez v7, :cond_18

    .line 716
    .line 717
    goto/16 :goto_1c

    .line 718
    .line 719
    :cond_18
    iget-object v7, v0, Lb2/a;->g:Ljava/lang/Object;

    .line 720
    .line 721
    check-cast v7, Ljava/lang/String;

    .line 722
    .line 723
    :try_start_5
    invoke-virtual {v7}, Ljava/lang/String;->hashCode()I

    .line 724
    .line 725
    .line 726
    move-result v8

    .line 727
    sparse-switch v8, :sswitch_data_1

    .line 728
    .line 729
    .line 730
    goto/16 :goto_f

    .line 731
    .line 732
    :sswitch_a
    const-string v3, "SystemChrome.setPreferredOrientations"

    .line 733
    .line 734
    invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 735
    .line 736
    .line 737
    move-result v3

    .line 738
    if-eqz v3, :cond_19

    .line 739
    .line 740
    move v3, v10

    .line 741
    goto/16 :goto_10

    .line 742
    .line 743
    :catch_6
    move-exception v0

    .line 744
    goto/16 :goto_1b

    .line 745
    .line 746
    :sswitch_b
    const-string v3, "SystemChrome.setEnabledSystemUIOverlays"

    .line 747
    .line 748
    invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 749
    .line 750
    .line 751
    move-result v3

    .line 752
    if-eqz v3, :cond_19

    .line 753
    .line 754
    const/4 v3, 0x4

    .line 755
    goto/16 :goto_10

    .line 756
    .line 757
    :sswitch_c
    const-string v8, "Clipboard.getData"

    .line 758
    .line 759
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 760
    .line 761
    .line 762
    move-result v7

    .line 763
    if-eqz v7, :cond_19

    .line 764
    .line 765
    goto/16 :goto_10

    .line 766
    .line 767
    :sswitch_d
    const-string v3, "SystemChrome.setSystemUIOverlayStyle"

    .line 768
    .line 769
    invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 770
    .line 771
    .line 772
    move-result v3

    .line 773
    if-eqz v3, :cond_19

    .line 774
    .line 775
    move v3, v9

    .line 776
    goto/16 :goto_10

    .line 777
    .line 778
    :sswitch_e
    const-string v3, "SystemChrome.setEnabledSystemUIMode"

    .line 779
    .line 780
    invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 781
    .line 782
    .line 783
    move-result v3

    .line 784
    if-eqz v3, :cond_19

    .line 785
    .line 786
    const/4 v3, 0x5

    .line 787
    goto/16 :goto_10

    .line 788
    .line 789
    :sswitch_f
    const-string v3, "Clipboard.hasStrings"

    .line 790
    .line 791
    invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 792
    .line 793
    .line 794
    move-result v3

    .line 795
    if-eqz v3, :cond_19

    .line 796
    .line 797
    const/16 v3, 0xd

    .line 798
    .line 799
    goto/16 :goto_10

    .line 800
    .line 801
    :sswitch_10
    const-string v3, "SystemChrome.restoreSystemUIOverlays"

    .line 802
    .line 803
    invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 804
    .line 805
    .line 806
    move-result v3

    .line 807
    if-eqz v3, :cond_19

    .line 808
    .line 809
    const/4 v3, 0x7

    .line 810
    goto :goto_10

    .line 811
    :sswitch_11
    const-string v3, "SystemSound.play"

    .line 812
    .line 813
    invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 814
    .line 815
    .line 816
    move-result v3

    .line 817
    if-eqz v3, :cond_19

    .line 818
    .line 819
    move v3, v12

    .line 820
    goto :goto_10

    .line 821
    :sswitch_12
    const-string v3, "HapticFeedback.vibrate"

    .line 822
    .line 823
    invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 824
    .line 825
    .line 826
    move-result v3

    .line 827
    if-eqz v3, :cond_19

    .line 828
    .line 829
    move v3, v4

    .line 830
    goto :goto_10

    .line 831
    :sswitch_13
    const-string v3, "SystemChrome.setApplicationSwitcherDescription"

    .line 832
    .line 833
    invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 834
    .line 835
    .line 836
    move-result v3

    .line 837
    if-eqz v3, :cond_19

    .line 838
    .line 839
    move v3, v14

    .line 840
    goto :goto_10

    .line 841
    :sswitch_14
    const-string v3, "SystemChrome.setSystemUIChangeListener"

    .line 842
    .line 843
    invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 844
    .line 845
    .line 846
    move-result v3

    .line 847
    if-eqz v3, :cond_19

    .line 848
    .line 849
    const/4 v3, 0x6

    .line 850
    goto :goto_10

    .line 851
    :sswitch_15
    const-string v3, "Clipboard.setData"

    .line 852
    .line 853
    invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 854
    .line 855
    .line 856
    move-result v3

    .line 857
    if-eqz v3, :cond_19

    .line 858
    .line 859
    const/16 v3, 0xc

    .line 860
    .line 861
    goto :goto_10

    .line 862
    :sswitch_16
    const-string v3, "SystemNavigator.pop"

    .line 863
    .line 864
    invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 865
    .line 866
    .line 867
    move-result v3

    .line 868
    if-eqz v3, :cond_19

    .line 869
    .line 870
    const/16 v3, 0xa

    .line 871
    .line 872
    goto :goto_10

    .line 873
    :sswitch_17
    const-string v3, "Share.invoke"

    .line 874
    .line 875
    invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 876
    .line 877
    .line 878
    move-result v3

    .line 879
    if-eqz v3, :cond_19

    .line 880
    .line 881
    const/16 v3, 0xe

    .line 882
    .line 883
    goto :goto_10

    .line 884
    :sswitch_18
    const-string v3, "SystemNavigator.setFrameworkHandlesBack"

    .line 885
    .line 886
    invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 887
    .line 888
    .line 889
    move-result v3
    :try_end_5
    .catch Lorg/json/JSONException; {:try_start_5 .. :try_end_5} :catch_6

    .line 890
    if-eqz v3, :cond_19

    .line 891
    .line 892
    const/16 v3, 0x9

    .line 893
    .line 894
    goto :goto_10

    .line 895
    :cond_19
    :goto_f
    const/4 v3, -0x1

    .line 896
    :goto_10
    const-string v7, "text"

    .line 897
    .line 898
    const-string v8, "clipboard"

    .line 899
    .line 900
    iget-object v0, v0, Lb2/a;->h:Ljava/lang/Object;

    .line 901
    .line 902
    packed-switch v3, :pswitch_data_2

    .line 903
    .line 904
    .line 905
    :try_start_6
    invoke-virtual/range {p2 .. p2}, LM1/c;->c()V

    .line 906
    .line 907
    .line 908
    goto/16 :goto_1c

    .line 909
    .line 910
    :pswitch_e
    check-cast v0, Ljava/lang/String;

    .line 911
    .line 912
    iget-object v3, v6, Lz1/g;->h:Ljava/lang/Object;

    .line 913
    .line 914
    check-cast v3, Lio/flutter/plugin/platform/n;

    .line 915
    .line 916
    iget-object v3, v3, Lio/flutter/plugin/platform/n;->g:Ljava/lang/Object;

    .line 917
    .line 918
    check-cast v3, Lio/flutter/plugin/platform/f;

    .line 919
    .line 920
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 921
    .line 922
    .line 923
    new-instance v4, Landroid/content/Intent;

    .line 924
    .line 925
    invoke-direct {v4}, Landroid/content/Intent;-><init>()V

    .line 926
    .line 927
    .line 928
    const-string v5, "android.intent.action.SEND"

    .line 929
    .line 930
    invoke-virtual {v4, v5}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 931
    .line 932
    .line 933
    const-string v5, "text/plain"

    .line 934
    .line 935
    invoke-virtual {v4, v5}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 936
    .line 937
    .line 938
    const-string v5, "android.intent.extra.TEXT"

    .line 939
    .line 940
    invoke-virtual {v4, v5, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 941
    .line 942
    .line 943
    invoke-static {v4, v13}, Landroid/content/Intent;->createChooser(Landroid/content/Intent;Ljava/lang/CharSequence;)Landroid/content/Intent;

    .line 944
    .line 945
    .line 946
    move-result-object v0

    .line 947
    iget-object v3, v3, Lio/flutter/plugin/platform/f;->a:LR1/d;

    .line 948
    .line 949
    invoke-virtual {v3, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 950
    .line 951
    .line 952
    invoke-virtual {v2, v13}, LM1/c;->b(Ljava/lang/Object;)V

    .line 953
    .line 954
    .line 955
    goto/16 :goto_1c

    .line 956
    .line 957
    :pswitch_f
    iget-object v0, v6, Lz1/g;->h:Ljava/lang/Object;

    .line 958
    .line 959
    check-cast v0, Lio/flutter/plugin/platform/n;

    .line 960
    .line 961
    iget-object v0, v0, Lio/flutter/plugin/platform/n;->g:Ljava/lang/Object;

    .line 962
    .line 963
    check-cast v0, Lio/flutter/plugin/platform/f;

    .line 964
    .line 965
    iget-object v0, v0, Lio/flutter/plugin/platform/f;->a:LR1/d;

    .line 966
    .line 967
    invoke-virtual {v0, v8}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 968
    .line 969
    .line 970
    move-result-object v0

    .line 971
    check-cast v0, Landroid/content/ClipboardManager;

    .line 972
    .line 973
    invoke-virtual {v0}, Landroid/content/ClipboardManager;->hasPrimaryClip()Z

    .line 974
    .line 975
    .line 976
    move-result v3

    .line 977
    if-nez v3, :cond_1a

    .line 978
    .line 979
    goto :goto_11

    .line 980
    :cond_1a
    invoke-virtual {v0}, Landroid/content/ClipboardManager;->getPrimaryClipDescription()Landroid/content/ClipDescription;

    .line 981
    .line 982
    .line 983
    move-result-object v0

    .line 984
    if-nez v0, :cond_1b

    .line 985
    .line 986
    goto :goto_11

    .line 987
    :cond_1b
    const-string v3, "text/*"

    .line 988
    .line 989
    invoke-virtual {v0, v3}, Landroid/content/ClipDescription;->hasMimeType(Ljava/lang/String;)Z

    .line 990
    .line 991
    .line 992
    move-result v12

    .line 993
    :goto_11
    new-instance v0, Lorg/json/JSONObject;

    .line 994
    .line 995
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 996
    .line 997
    .line 998
    const-string v3, "value"

    .line 999
    .line 1000
    invoke-virtual {v0, v3, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 1001
    .line 1002
    .line 1003
    invoke-virtual {v2, v0}, LM1/c;->b(Ljava/lang/Object;)V

    .line 1004
    .line 1005
    .line 1006
    goto/16 :goto_1c

    .line 1007
    .line 1008
    :pswitch_10
    check-cast v0, Lorg/json/JSONObject;

    .line 1009
    .line 1010
    invoke-virtual {v0, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1011
    .line 1012
    .line 1013
    move-result-object v0

    .line 1014
    iget-object v3, v6, Lz1/g;->h:Ljava/lang/Object;

    .line 1015
    .line 1016
    check-cast v3, Lio/flutter/plugin/platform/n;

    .line 1017
    .line 1018
    iget-object v3, v3, Lio/flutter/plugin/platform/n;->g:Ljava/lang/Object;

    .line 1019
    .line 1020
    check-cast v3, Lio/flutter/plugin/platform/f;

    .line 1021
    .line 1022
    iget-object v3, v3, Lio/flutter/plugin/platform/f;->a:LR1/d;

    .line 1023
    .line 1024
    invoke-virtual {v3, v8}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 1025
    .line 1026
    .line 1027
    move-result-object v3

    .line 1028
    check-cast v3, Landroid/content/ClipboardManager;

    .line 1029
    .line 1030
    const-string v4, "text label?"

    .line 1031
    .line 1032
    invoke-static {v4, v0}, Landroid/content/ClipData;->newPlainText(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Landroid/content/ClipData;

    .line 1033
    .line 1034
    .line 1035
    move-result-object v0

    .line 1036
    invoke-virtual {v3, v0}, Landroid/content/ClipboardManager;->setPrimaryClip(Landroid/content/ClipData;)V

    .line 1037
    .line 1038
    .line 1039
    invoke-virtual {v2, v13}, LM1/c;->b(Ljava/lang/Object;)V

    .line 1040
    .line 1041
    .line 1042
    goto/16 :goto_1c

    .line 1043
    .line 1044
    :pswitch_11
    check-cast v0, Ljava/lang/String;
    :try_end_6
    .catch Lorg/json/JSONException; {:try_start_6 .. :try_end_6} :catch_6

    .line 1045
    .line 1046
    if-eqz v0, :cond_1c

    .line 1047
    .line 1048
    :try_start_7
    invoke-static {v0}, La2/c;->a(Ljava/lang/String;)La2/c;

    .line 1049
    .line 1050
    .line 1051
    move-result-object v0
    :try_end_7
    .catch Ljava/lang/NoSuchFieldException; {:try_start_7 .. :try_end_7} :catch_7
    .catch Lorg/json/JSONException; {:try_start_7 .. :try_end_7} :catch_6

    .line 1052
    goto :goto_12

    .line 1053
    :catch_7
    :try_start_8
    invoke-virtual {v5, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1054
    .line 1055
    .line 1056
    move-result-object v0

    .line 1057
    invoke-virtual {v2, v11, v0, v13}, LM1/c;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1058
    .line 1059
    .line 1060
    :cond_1c
    move-object v0, v13

    .line 1061
    :goto_12
    iget-object v3, v6, Lz1/g;->h:Ljava/lang/Object;

    .line 1062
    .line 1063
    check-cast v3, Lio/flutter/plugin/platform/n;

    .line 1064
    .line 1065
    invoke-virtual {v3, v0}, Lio/flutter/plugin/platform/n;->f(La2/c;)Ljava/lang/CharSequence;

    .line 1066
    .line 1067
    .line 1068
    move-result-object v0

    .line 1069
    if-eqz v0, :cond_1d

    .line 1070
    .line 1071
    new-instance v3, Lorg/json/JSONObject;

    .line 1072
    .line 1073
    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    .line 1074
    .line 1075
    .line 1076
    invoke-virtual {v3, v7, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 1077
    .line 1078
    .line 1079
    invoke-virtual {v2, v3}, LM1/c;->b(Ljava/lang/Object;)V

    .line 1080
    .line 1081
    .line 1082
    goto/16 :goto_1c

    .line 1083
    .line 1084
    :cond_1d
    invoke-virtual {v2, v13}, LM1/c;->b(Ljava/lang/Object;)V

    .line 1085
    .line 1086
    .line 1087
    goto/16 :goto_1c

    .line 1088
    .line 1089
    :pswitch_12
    iget-object v0, v6, Lz1/g;->h:Ljava/lang/Object;

    .line 1090
    .line 1091
    check-cast v0, Lio/flutter/plugin/platform/n;

    .line 1092
    .line 1093
    iget-object v0, v0, Lio/flutter/plugin/platform/n;->g:Ljava/lang/Object;

    .line 1094
    .line 1095
    check-cast v0, Lio/flutter/plugin/platform/f;

    .line 1096
    .line 1097
    iget-object v3, v0, Lio/flutter/plugin/platform/f;->c:LR1/d;

    .line 1098
    .line 1099
    iget-object v0, v0, Lio/flutter/plugin/platform/f;->a:LR1/d;

    .line 1100
    .line 1101
    instance-of v3, v0, Lb/r;

    .line 1102
    .line 1103
    if-eqz v3, :cond_1e

    .line 1104
    .line 1105
    check-cast v0, Lb/r;

    .line 1106
    .line 1107
    invoke-interface {v0}, Lb/r;->b()LF0/m;

    .line 1108
    .line 1109
    .line 1110
    move-result-object v0

    .line 1111
    invoke-virtual {v0}, LF0/m;->a()V

    .line 1112
    .line 1113
    .line 1114
    goto :goto_13

    .line 1115
    :cond_1e
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 1116
    .line 1117
    .line 1118
    :goto_13
    invoke-virtual {v2, v13}, LM1/c;->b(Ljava/lang/Object;)V

    .line 1119
    .line 1120
    .line 1121
    goto/16 :goto_1c

    .line 1122
    .line 1123
    :pswitch_13
    check-cast v0, Ljava/lang/Boolean;

    .line 1124
    .line 1125
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1126
    .line 1127
    .line 1128
    move-result v0

    .line 1129
    iget-object v3, v6, Lz1/g;->h:Ljava/lang/Object;

    .line 1130
    .line 1131
    check-cast v3, Lio/flutter/plugin/platform/n;

    .line 1132
    .line 1133
    iget-object v3, v3, Lio/flutter/plugin/platform/n;->g:Ljava/lang/Object;

    .line 1134
    .line 1135
    check-cast v3, Lio/flutter/plugin/platform/f;

    .line 1136
    .line 1137
    iget-object v3, v3, Lio/flutter/plugin/platform/f;->c:LR1/d;

    .line 1138
    .line 1139
    if-eqz v3, :cond_1f

    .line 1140
    .line 1141
    invoke-virtual {v3, v0}, LR1/d;->j(Z)V

    .line 1142
    .line 1143
    .line 1144
    :cond_1f
    invoke-virtual {v2, v13}, LM1/c;->b(Ljava/lang/Object;)V
    :try_end_8
    .catch Lorg/json/JSONException; {:try_start_8 .. :try_end_8} :catch_6

    .line 1145
    .line 1146
    .line 1147
    goto/16 :goto_1c

    .line 1148
    .line 1149
    :pswitch_14
    :try_start_9
    check-cast v0, Lorg/json/JSONObject;

    .line 1150
    .line 1151
    invoke-static {v6, v0}, Lz1/g;->j(Lz1/g;Lorg/json/JSONObject;)La2/d;

    .line 1152
    .line 1153
    .line 1154
    move-result-object v0

    .line 1155
    iget-object v3, v6, Lz1/g;->h:Ljava/lang/Object;

    .line 1156
    .line 1157
    check-cast v3, Lio/flutter/plugin/platform/n;

    .line 1158
    .line 1159
    iget-object v3, v3, Lio/flutter/plugin/platform/n;->g:Ljava/lang/Object;

    .line 1160
    .line 1161
    check-cast v3, Lio/flutter/plugin/platform/f;

    .line 1162
    .line 1163
    invoke-virtual {v3, v0}, Lio/flutter/plugin/platform/f;->a(La2/d;)V

    .line 1164
    .line 1165
    .line 1166
    invoke-virtual {v2, v13}, LM1/c;->b(Ljava/lang/Object;)V
    :try_end_9
    .catch Lorg/json/JSONException; {:try_start_9 .. :try_end_9} :catch_9
    .catch Ljava/lang/NoSuchFieldException; {:try_start_9 .. :try_end_9} :catch_8

    .line 1167
    .line 1168
    .line 1169
    goto/16 :goto_1c

    .line 1170
    .line 1171
    :catch_8
    move-exception v0

    .line 1172
    goto :goto_14

    .line 1173
    :catch_9
    move-exception v0

    .line 1174
    :goto_14
    :try_start_a
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1175
    .line 1176
    .line 1177
    move-result-object v0

    .line 1178
    invoke-virtual {v2, v11, v0, v13}, LM1/c;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1179
    .line 1180
    .line 1181
    goto/16 :goto_1c

    .line 1182
    .line 1183
    :pswitch_15
    iget-object v0, v6, Lz1/g;->h:Ljava/lang/Object;

    .line 1184
    .line 1185
    check-cast v0, Lio/flutter/plugin/platform/n;

    .line 1186
    .line 1187
    iget-object v0, v0, Lio/flutter/plugin/platform/n;->g:Ljava/lang/Object;

    .line 1188
    .line 1189
    check-cast v0, Lio/flutter/plugin/platform/f;

    .line 1190
    .line 1191
    invoke-virtual {v0}, Lio/flutter/plugin/platform/f;->b()V

    .line 1192
    .line 1193
    .line 1194
    invoke-virtual {v2, v13}, LM1/c;->b(Ljava/lang/Object;)V

    .line 1195
    .line 1196
    .line 1197
    goto/16 :goto_1c

    .line 1198
    .line 1199
    :pswitch_16
    iget-object v0, v6, Lz1/g;->h:Ljava/lang/Object;

    .line 1200
    .line 1201
    check-cast v0, Lio/flutter/plugin/platform/n;

    .line 1202
    .line 1203
    iget-object v0, v0, Lio/flutter/plugin/platform/n;->g:Ljava/lang/Object;

    .line 1204
    .line 1205
    check-cast v0, Lio/flutter/plugin/platform/f;

    .line 1206
    .line 1207
    iget-object v3, v0, Lio/flutter/plugin/platform/f;->a:LR1/d;

    .line 1208
    .line 1209
    invoke-virtual {v3}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 1210
    .line 1211
    .line 1212
    move-result-object v3

    .line 1213
    invoke-virtual {v3}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 1214
    .line 1215
    .line 1216
    move-result-object v3

    .line 1217
    new-instance v4, Lio/flutter/plugin/platform/e;

    .line 1218
    .line 1219
    invoke-direct {v4, v0, v3}, Lio/flutter/plugin/platform/e;-><init>(Lio/flutter/plugin/platform/f;Landroid/view/View;)V

    .line 1220
    .line 1221
    .line 1222
    invoke-virtual {v3, v4}, Landroid/view/View;->setOnSystemUiVisibilityChangeListener(Landroid/view/View$OnSystemUiVisibilityChangeListener;)V

    .line 1223
    .line 1224
    .line 1225
    invoke-virtual {v2, v13}, LM1/c;->b(Ljava/lang/Object;)V
    :try_end_a
    .catch Lorg/json/JSONException; {:try_start_a .. :try_end_a} :catch_6

    .line 1226
    .line 1227
    .line 1228
    goto/16 :goto_1c

    .line 1229
    .line 1230
    :pswitch_17
    :try_start_b
    check-cast v0, Ljava/lang/String;

    .line 1231
    .line 1232
    invoke-static {v6, v0}, Lz1/g;->i(Lz1/g;Ljava/lang/String;)I

    .line 1233
    .line 1234
    .line 1235
    move-result v0

    .line 1236
    iget-object v3, v6, Lz1/g;->h:Ljava/lang/Object;

    .line 1237
    .line 1238
    check-cast v3, Lio/flutter/plugin/platform/n;

    .line 1239
    .line 1240
    iget-object v3, v3, Lio/flutter/plugin/platform/n;->g:Ljava/lang/Object;

    .line 1241
    .line 1242
    check-cast v3, Lio/flutter/plugin/platform/f;

    .line 1243
    .line 1244
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1245
    .line 1246
    .line 1247
    if-ne v0, v4, :cond_20

    .line 1248
    .line 1249
    const/16 v0, 0x706

    .line 1250
    .line 1251
    goto :goto_15

    .line 1252
    :cond_20
    if-ne v0, v10, :cond_21

    .line 1253
    .line 1254
    const/16 v0, 0xf06

    .line 1255
    .line 1256
    goto :goto_15

    .line 1257
    :cond_21
    if-ne v0, v14, :cond_22

    .line 1258
    .line 1259
    const/16 v0, 0x1706

    .line 1260
    .line 1261
    goto :goto_15

    .line 1262
    :cond_22
    const/4 v4, 0x4

    .line 1263
    if-ne v0, v4, :cond_23

    .line 1264
    .line 1265
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1266
    .line 1267
    const/16 v4, 0x1d

    .line 1268
    .line 1269
    if-lt v0, v4, :cond_23

    .line 1270
    .line 1271
    const/16 v0, 0x700

    .line 1272
    .line 1273
    :goto_15
    iput v0, v3, Lio/flutter/plugin/platform/f;->e:I

    .line 1274
    .line 1275
    invoke-virtual {v3}, Lio/flutter/plugin/platform/f;->b()V

    .line 1276
    .line 1277
    .line 1278
    :cond_23
    invoke-virtual {v2, v13}, LM1/c;->b(Ljava/lang/Object;)V
    :try_end_b
    .catch Lorg/json/JSONException; {:try_start_b .. :try_end_b} :catch_b
    .catch Ljava/lang/NoSuchFieldException; {:try_start_b .. :try_end_b} :catch_a

    .line 1279
    .line 1280
    .line 1281
    goto/16 :goto_1c

    .line 1282
    .line 1283
    :catch_a
    move-exception v0

    .line 1284
    goto :goto_16

    .line 1285
    :catch_b
    move-exception v0

    .line 1286
    :goto_16
    :try_start_c
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1287
    .line 1288
    .line 1289
    move-result-object v0

    .line 1290
    invoke-virtual {v2, v11, v0, v13}, LM1/c;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_c
    .catch Lorg/json/JSONException; {:try_start_c .. :try_end_c} :catch_6

    .line 1291
    .line 1292
    .line 1293
    goto/16 :goto_1c

    .line 1294
    .line 1295
    :pswitch_18
    :try_start_d
    check-cast v0, Lorg/json/JSONArray;

    .line 1296
    .line 1297
    invoke-static {v6, v0}, Lz1/g;->e(Lz1/g;Lorg/json/JSONArray;)Ljava/util/ArrayList;

    .line 1298
    .line 1299
    .line 1300
    move-result-object v0

    .line 1301
    iget-object v3, v6, Lz1/g;->h:Ljava/lang/Object;

    .line 1302
    .line 1303
    check-cast v3, Lio/flutter/plugin/platform/n;

    .line 1304
    .line 1305
    invoke-virtual {v3, v0}, Lio/flutter/plugin/platform/n;->k(Ljava/util/ArrayList;)V

    .line 1306
    .line 1307
    .line 1308
    invoke-virtual {v2, v13}, LM1/c;->b(Ljava/lang/Object;)V
    :try_end_d
    .catch Lorg/json/JSONException; {:try_start_d .. :try_end_d} :catch_d
    .catch Ljava/lang/NoSuchFieldException; {:try_start_d .. :try_end_d} :catch_c

    .line 1309
    .line 1310
    .line 1311
    goto/16 :goto_1c

    .line 1312
    .line 1313
    :catch_c
    move-exception v0

    .line 1314
    goto :goto_17

    .line 1315
    :catch_d
    move-exception v0

    .line 1316
    :goto_17
    :try_start_e
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1317
    .line 1318
    .line 1319
    move-result-object v0

    .line 1320
    invoke-virtual {v2, v11, v0, v13}, LM1/c;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_e
    .catch Lorg/json/JSONException; {:try_start_e .. :try_end_e} :catch_6

    .line 1321
    .line 1322
    .line 1323
    goto/16 :goto_1c

    .line 1324
    .line 1325
    :pswitch_19
    :try_start_f
    check-cast v0, Lorg/json/JSONObject;

    .line 1326
    .line 1327
    const-string v3, "primaryColor"

    .line 1328
    .line 1329
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 1330
    .line 1331
    .line 1332
    move-result v3

    .line 1333
    if-eqz v3, :cond_24

    .line 1334
    .line 1335
    const/high16 v4, -0x1000000

    .line 1336
    .line 1337
    or-int/2addr v3, v4

    .line 1338
    :cond_24
    const-string v4, "label"

    .line 1339
    .line 1340
    invoke-virtual {v0, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1341
    .line 1342
    .line 1343
    move-result-object v0

    .line 1344
    iget-object v4, v6, Lz1/g;->h:Ljava/lang/Object;

    .line 1345
    .line 1346
    check-cast v4, Lio/flutter/plugin/platform/n;

    .line 1347
    .line 1348
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1349
    .line 1350
    iget-object v4, v4, Lio/flutter/plugin/platform/n;->g:Ljava/lang/Object;

    .line 1351
    .line 1352
    check-cast v4, Lio/flutter/plugin/platform/f;

    .line 1353
    .line 1354
    iget-object v4, v4, Lio/flutter/plugin/platform/f;->a:LR1/d;

    .line 1355
    .line 1356
    const/16 v6, 0x1c

    .line 1357
    .line 1358
    if-ge v5, v6, :cond_25

    .line 1359
    .line 1360
    new-instance v5, Landroid/app/ActivityManager$TaskDescription;

    .line 1361
    .line 1362
    invoke-direct {v5, v0, v13, v3}, Landroid/app/ActivityManager$TaskDescription;-><init>(Ljava/lang/String;Landroid/graphics/Bitmap;I)V

    .line 1363
    .line 1364
    .line 1365
    invoke-virtual {v4, v5}, Landroid/app/Activity;->setTaskDescription(Landroid/app/ActivityManager$TaskDescription;)V

    .line 1366
    .line 1367
    .line 1368
    goto :goto_18

    .line 1369
    :cond_25
    new-instance v5, Landroid/app/ActivityManager$TaskDescription;

    .line 1370
    .line 1371
    invoke-static {v0, v3}, LB/e;->b(Ljava/lang/String;I)Landroid/app/ActivityManager$TaskDescription;

    .line 1372
    .line 1373
    .line 1374
    move-result-object v0

    .line 1375
    invoke-virtual {v4, v0}, Landroid/app/Activity;->setTaskDescription(Landroid/app/ActivityManager$TaskDescription;)V

    .line 1376
    .line 1377
    .line 1378
    :goto_18
    invoke-virtual {v2, v13}, LM1/c;->b(Ljava/lang/Object;)V
    :try_end_f
    .catch Lorg/json/JSONException; {:try_start_f .. :try_end_f} :catch_e

    .line 1379
    .line 1380
    .line 1381
    goto/16 :goto_1c

    .line 1382
    .line 1383
    :catch_e
    move-exception v0

    .line 1384
    :try_start_10
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1385
    .line 1386
    .line 1387
    move-result-object v0

    .line 1388
    invoke-virtual {v2, v11, v0, v13}, LM1/c;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_10
    .catch Lorg/json/JSONException; {:try_start_10 .. :try_end_10} :catch_6

    .line 1389
    .line 1390
    .line 1391
    goto/16 :goto_1c

    .line 1392
    .line 1393
    :pswitch_1a
    :try_start_11
    check-cast v0, Lorg/json/JSONArray;

    .line 1394
    .line 1395
    invoke-static {v6, v0}, Lz1/g;->b(Lz1/g;Lorg/json/JSONArray;)I

    .line 1396
    .line 1397
    .line 1398
    move-result v0

    .line 1399
    iget-object v3, v6, Lz1/g;->h:Ljava/lang/Object;

    .line 1400
    .line 1401
    check-cast v3, Lio/flutter/plugin/platform/n;

    .line 1402
    .line 1403
    iget-object v3, v3, Lio/flutter/plugin/platform/n;->g:Ljava/lang/Object;

    .line 1404
    .line 1405
    check-cast v3, Lio/flutter/plugin/platform/f;

    .line 1406
    .line 1407
    iget-object v3, v3, Lio/flutter/plugin/platform/f;->a:LR1/d;

    .line 1408
    .line 1409
    invoke-virtual {v3, v0}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 1410
    .line 1411
    .line 1412
    invoke-virtual {v2, v13}, LM1/c;->b(Ljava/lang/Object;)V
    :try_end_11
    .catch Lorg/json/JSONException; {:try_start_11 .. :try_end_11} :catch_10
    .catch Ljava/lang/NoSuchFieldException; {:try_start_11 .. :try_end_11} :catch_f

    .line 1413
    .line 1414
    .line 1415
    goto :goto_1c

    .line 1416
    :catch_f
    move-exception v0

    .line 1417
    goto :goto_19

    .line 1418
    :catch_10
    move-exception v0

    .line 1419
    :goto_19
    :try_start_12
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1420
    .line 1421
    .line 1422
    move-result-object v0

    .line 1423
    invoke-virtual {v2, v11, v0, v13}, LM1/c;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_12
    .catch Lorg/json/JSONException; {:try_start_12 .. :try_end_12} :catch_6

    .line 1424
    .line 1425
    .line 1426
    goto :goto_1c

    .line 1427
    :pswitch_1b
    :try_start_13
    check-cast v0, Ljava/lang/String;

    .line 1428
    .line 1429
    invoke-static {v0}, LA2/h;->b(Ljava/lang/String;)I

    .line 1430
    .line 1431
    .line 1432
    move-result v0

    .line 1433
    iget-object v3, v6, Lz1/g;->h:Ljava/lang/Object;

    .line 1434
    .line 1435
    check-cast v3, Lio/flutter/plugin/platform/n;

    .line 1436
    .line 1437
    invoke-virtual {v3, v0}, Lio/flutter/plugin/platform/n;->m(I)V

    .line 1438
    .line 1439
    .line 1440
    invoke-virtual {v2, v13}, LM1/c;->b(Ljava/lang/Object;)V
    :try_end_13
    .catch Ljava/lang/NoSuchFieldException; {:try_start_13 .. :try_end_13} :catch_11
    .catch Lorg/json/JSONException; {:try_start_13 .. :try_end_13} :catch_6

    .line 1441
    .line 1442
    .line 1443
    goto :goto_1c

    .line 1444
    :catch_11
    move-exception v0

    .line 1445
    :try_start_14
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1446
    .line 1447
    .line 1448
    move-result-object v0

    .line 1449
    invoke-virtual {v2, v11, v0, v13}, LM1/c;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_14
    .catch Lorg/json/JSONException; {:try_start_14 .. :try_end_14} :catch_6

    .line 1450
    .line 1451
    .line 1452
    goto :goto_1c

    .line 1453
    :pswitch_1c
    :try_start_15
    check-cast v0, Ljava/lang/String;

    .line 1454
    .line 1455
    invoke-static {v0}, LA2/h;->c(Ljava/lang/String;)I

    .line 1456
    .line 1457
    .line 1458
    move-result v0

    .line 1459
    iget-object v3, v6, Lz1/g;->h:Ljava/lang/Object;

    .line 1460
    .line 1461
    check-cast v3, Lio/flutter/plugin/platform/n;

    .line 1462
    .line 1463
    iget-object v3, v3, Lio/flutter/plugin/platform/n;->g:Ljava/lang/Object;

    .line 1464
    .line 1465
    check-cast v3, Lio/flutter/plugin/platform/f;

    .line 1466
    .line 1467
    if-ne v0, v4, :cond_26

    .line 1468
    .line 1469
    iget-object v0, v3, Lio/flutter/plugin/platform/f;->a:LR1/d;

    .line 1470
    .line 1471
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 1472
    .line 1473
    .line 1474
    move-result-object v0

    .line 1475
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 1476
    .line 1477
    .line 1478
    move-result-object v0

    .line 1479
    invoke-virtual {v0, v12}, Landroid/view/View;->playSoundEffect(I)V

    .line 1480
    .line 1481
    .line 1482
    goto :goto_1a

    .line 1483
    :cond_26
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1484
    .line 1485
    .line 1486
    :goto_1a
    invoke-virtual {v2, v13}, LM1/c;->b(Ljava/lang/Object;)V
    :try_end_15
    .catch Ljava/lang/NoSuchFieldException; {:try_start_15 .. :try_end_15} :catch_12
    .catch Lorg/json/JSONException; {:try_start_15 .. :try_end_15} :catch_6

    .line 1487
    .line 1488
    .line 1489
    goto :goto_1c

    .line 1490
    :catch_12
    move-exception v0

    .line 1491
    :try_start_16
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1492
    .line 1493
    .line 1494
    move-result-object v0

    .line 1495
    invoke-virtual {v2, v11, v0, v13}, LM1/c;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_16
    .catch Lorg/json/JSONException; {:try_start_16 .. :try_end_16} :catch_6

    .line 1496
    .line 1497
    .line 1498
    goto :goto_1c

    .line 1499
    :goto_1b
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1500
    .line 1501
    const-string v4, "JSON error: "

    .line 1502
    .line 1503
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1504
    .line 1505
    .line 1506
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1507
    .line 1508
    .line 1509
    move-result-object v0

    .line 1510
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1511
    .line 1512
    .line 1513
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1514
    .line 1515
    .line 1516
    move-result-object v0

    .line 1517
    invoke-virtual {v2, v11, v0, v13}, LM1/c;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1518
    .line 1519
    .line 1520
    :goto_1c
    return-void

    .line 1521
    :pswitch_1d
    const-string v3, "locale"

    .line 1522
    .line 1523
    iget-object v4, v1, LK1/c;->g:Ljava/lang/Object;

    .line 1524
    .line 1525
    check-cast v4, Lz1/g;

    .line 1526
    .line 1527
    iget-object v5, v4, Lz1/g;->h:Ljava/lang/Object;

    .line 1528
    .line 1529
    check-cast v5, Lb0/o;

    .line 1530
    .line 1531
    if-nez v5, :cond_27

    .line 1532
    .line 1533
    goto :goto_1f

    .line 1534
    :cond_27
    iget-object v5, v0, Lb2/a;->g:Ljava/lang/Object;

    .line 1535
    .line 1536
    check-cast v5, Ljava/lang/String;

    .line 1537
    .line 1538
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1539
    .line 1540
    .line 1541
    const-string v6, "Localization.getStringResource"

    .line 1542
    .line 1543
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1544
    .line 1545
    .line 1546
    move-result v5

    .line 1547
    if-nez v5, :cond_28

    .line 1548
    .line 1549
    invoke-virtual/range {p2 .. p2}, LM1/c;->c()V

    .line 1550
    .line 1551
    .line 1552
    goto :goto_1f

    .line 1553
    :cond_28
    iget-object v0, v0, Lb2/a;->h:Ljava/lang/Object;

    .line 1554
    .line 1555
    check-cast v0, Lorg/json/JSONObject;

    .line 1556
    .line 1557
    :try_start_17
    const-string v5, "key"

    .line 1558
    .line 1559
    invoke-virtual {v0, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1560
    .line 1561
    .line 1562
    move-result-object v5

    .line 1563
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 1564
    .line 1565
    .line 1566
    move-result v6

    .line 1567
    if-eqz v6, :cond_29

    .line 1568
    .line 1569
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1570
    .line 1571
    .line 1572
    move-result-object v0

    .line 1573
    goto :goto_1d

    .line 1574
    :catch_13
    move-exception v0

    .line 1575
    goto :goto_1e

    .line 1576
    :cond_29
    move-object v0, v13

    .line 1577
    :goto_1d
    iget-object v3, v4, Lz1/g;->h:Ljava/lang/Object;

    .line 1578
    .line 1579
    check-cast v3, Lb0/o;

    .line 1580
    .line 1581
    invoke-virtual {v3, v5, v0}, Lb0/o;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1582
    .line 1583
    .line 1584
    move-result-object v0

    .line 1585
    invoke-virtual {v2, v0}, LM1/c;->b(Ljava/lang/Object;)V
    :try_end_17
    .catch Lorg/json/JSONException; {:try_start_17 .. :try_end_17} :catch_13

    .line 1586
    .line 1587
    .line 1588
    goto :goto_1f

    .line 1589
    :goto_1e
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1590
    .line 1591
    .line 1592
    move-result-object v0

    .line 1593
    invoke-virtual {v2, v11, v0, v13}, LM1/c;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1594
    .line 1595
    .line 1596
    :goto_1f
    return-void

    .line 1597
    :pswitch_data_0
    .packed-switch 0x14
        :pswitch_1d
        :pswitch_0
        :pswitch_d
        :pswitch_c
        :pswitch_b
    .end packed-switch

    .line 1598
    .line 1599
    .line 1600
    .line 1601
    .line 1602
    .line 1603
    .line 1604
    .line 1605
    .line 1606
    .line 1607
    .line 1608
    .line 1609
    .line 1610
    .line 1611
    :sswitch_data_0
    .sparse-switch
        -0x6a0a6d0c -> :sswitch_9
        -0x3c861a16 -> :sswitch_8
        -0x23d2364 -> :sswitch_7
        0x101f2613 -> :sswitch_6
        0x102423ce -> :sswitch_5
        0x26b1e570 -> :sswitch_4
        0x47cf0f0b -> :sswitch_3
        0x66f8a3d9 -> :sswitch_2
        0x71834287 -> :sswitch_1
        0x7df775f0 -> :sswitch_0
    .end sparse-switch

    .line 1612
    .line 1613
    .line 1614
    .line 1615
    .line 1616
    .line 1617
    .line 1618
    .line 1619
    .line 1620
    .line 1621
    .line 1622
    .line 1623
    .line 1624
    .line 1625
    .line 1626
    .line 1627
    .line 1628
    .line 1629
    .line 1630
    .line 1631
    .line 1632
    .line 1633
    .line 1634
    .line 1635
    .line 1636
    .line 1637
    .line 1638
    .line 1639
    .line 1640
    .line 1641
    .line 1642
    .line 1643
    .line 1644
    .line 1645
    .line 1646
    .line 1647
    .line 1648
    .line 1649
    .line 1650
    .line 1651
    .line 1652
    .line 1653
    :pswitch_data_1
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
    .end packed-switch

    .line 1654
    .line 1655
    .line 1656
    .line 1657
    .line 1658
    .line 1659
    .line 1660
    .line 1661
    .line 1662
    .line 1663
    .line 1664
    .line 1665
    .line 1666
    .line 1667
    .line 1668
    .line 1669
    .line 1670
    .line 1671
    .line 1672
    .line 1673
    .line 1674
    .line 1675
    .line 1676
    .line 1677
    :sswitch_data_1
    .sparse-switch
        -0x59804db0 -> :sswitch_18
        -0x3789da79 -> :sswitch_17
        -0x2dad73d5 -> :sswitch_16
        -0x2af4a94c -> :sswitch_15
        -0x2267c49c -> :sswitch_14
        -0x20b0f718 -> :sswitch_13
        -0xebc6f23 -> :sswitch_12
        -0xcd4cf9e -> :sswitch_11
        0xe6a45af -> :sswitch_10
        0x3436a200 -> :sswitch_f
        0x4341194a -> :sswitch_e
        0x52e10221 -> :sswitch_d
        0x5a408fa8 -> :sswitch_c
        0x63cbfa4a -> :sswitch_b
        0x7e576127 -> :sswitch_a
    .end sparse-switch

    .line 1678
    .line 1679
    .line 1680
    .line 1681
    .line 1682
    .line 1683
    .line 1684
    .line 1685
    .line 1686
    .line 1687
    .line 1688
    .line 1689
    .line 1690
    .line 1691
    .line 1692
    .line 1693
    .line 1694
    .line 1695
    .line 1696
    .line 1697
    .line 1698
    .line 1699
    .line 1700
    .line 1701
    .line 1702
    .line 1703
    .line 1704
    .line 1705
    .line 1706
    .line 1707
    .line 1708
    .line 1709
    .line 1710
    .line 1711
    .line 1712
    .line 1713
    .line 1714
    .line 1715
    .line 1716
    .line 1717
    .line 1718
    .line 1719
    .line 1720
    .line 1721
    .line 1722
    .line 1723
    .line 1724
    .line 1725
    .line 1726
    .line 1727
    .line 1728
    .line 1729
    .line 1730
    .line 1731
    .line 1732
    .line 1733
    .line 1734
    .line 1735
    .line 1736
    .line 1737
    .line 1738
    .line 1739
    :pswitch_data_2
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
    .end packed-switch
.end method

.method public i(I)Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, LK1/c;->g:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LT/t;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LT/t;->o(I)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public j()I
    .locals 2

    .line 1
    iget-object v0, p0, LK1/c;->g:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LT/t;

    .line 4
    .line 5
    iget v1, v0, LT/t;->f:I

    .line 6
    .line 7
    invoke-virtual {v0}, LT/t;->t()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    sub-int/2addr v1, v0

    .line 12
    return v1
.end method

.method public k()I
    .locals 1

    .line 1
    iget-object v0, p0, LK1/c;->g:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LT/t;

    .line 4
    .line 5
    invoke-virtual {v0}, LT/t;->s()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public m(Lb2/k;)LG0/f;
    .locals 1

    .line 1
    iget-object v0, p0, LK1/c;->g:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LT1/j;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LT1/j;->m(Lb2/k;)LG0/f;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public n(Landroid/view/View;)I
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LT/u;

    .line 6
    .line 7
    iget-object v1, p0, LK1/c;->g:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, LT/t;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/view/View;->getRight()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, LT/u;

    .line 23
    .line 24
    iget-object p1, p1, LT/u;->a:Landroid/graphics/Rect;

    .line 25
    .line 26
    iget p1, p1, Landroid/graphics/Rect;->right:I

    .line 27
    .line 28
    add-int/2addr v1, p1

    .line 29
    iget p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 30
    .line 31
    add-int/2addr v1, p1

    .line 32
    return v1
.end method

.method public o(Lz2/p;Lt2/f;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, LN/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p1, v1}, LN/c;-><init>(Lz2/p;Lr2/d;)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, LK1/c;->g:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p1, LJ/h;

    .line 10
    .line 11
    invoke-interface {p1, v0, p2}, LJ/h;->o(Lz2/p;Lt2/f;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public p()V
    .locals 2

    .line 1
    iget-object v0, p0, LK1/c;->g:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LR1/F;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    iput-object v1, v0, LR1/F;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 7
    .line 8
    return-void
.end method

.method public q(Landroid/view/View;)I
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LT/u;

    .line 6
    .line 7
    iget-object v1, p0, LK1/c;->g:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, LT/t;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, LT/u;

    .line 23
    .line 24
    iget-object p1, p1, LT/u;->a:Landroid/graphics/Rect;

    .line 25
    .line 26
    iget p1, p1, Landroid/graphics/Rect;->left:I

    .line 27
    .line 28
    sub-int/2addr v1, p1

    .line 29
    iget p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 30
    .line 31
    sub-int/2addr v1, p1

    .line 32
    return v1
.end method

.method public r(Lio/flutter/embedding/engine/renderer/j;)V
    .locals 1

    .line 1
    iget-object v0, p0, LK1/c;->g:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LR1/F;

    .line 4
    .line 5
    iput-object p1, v0, LR1/F;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 6
    .line 7
    return-void
.end method

.method public s(Ljava/lang/String;Ljava/nio/ByteBuffer;Lb2/f;)V
    .locals 1

    .line 1
    iget-object v0, p0, LK1/c;->g:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LT1/j;

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2, p3}, LT1/j;->s(Ljava/lang/String;Ljava/nio/ByteBuffer;Lb2/f;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public t(Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, Landroidx/lifecycle/k;

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    iget-object p1, p0, LK1/c;->g:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p1, LO/f;

    .line 8
    .line 9
    iget-boolean v0, p1, LO/f;->q:Z

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 18
    .line 19
    new-instance v1, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    const-string v2, "Fragment "

    .line 22
    .line 23
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string p1, " did not return a View from onCreateView() or this was called before onCreateView()."

    .line 30
    .line 31
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw v0

    .line 42
    :cond_1
    :goto_0
    return-void
.end method

.method public u(Ljava/lang/String;Lb2/e;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LK1/c;->g:Ljava/lang/Object;

    .line 3
    .line 4
    check-cast v1, LT1/j;

    .line 5
    .line 6
    invoke-virtual {v1, p1, p2, v0}, LT1/j;->b(Ljava/lang/String;Lb2/e;LG0/f;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
