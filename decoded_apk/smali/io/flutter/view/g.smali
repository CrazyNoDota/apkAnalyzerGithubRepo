.class public final Lio/flutter/view/g;
.super Landroid/view/accessibility/AccessibilityNodeProvider;
.source "SourceFile"


# static fields
.field public static final synthetic z:I


# instance fields
.field public final a:Landroid/view/View;

.field public final b:LC0/d;

.field public final c:Landroid/view/accessibility/AccessibilityManager;

.field public final d:Lio/flutter/view/AccessibilityViewEmbedder;

.field public final e:Lio/flutter/plugin/platform/j;

.field public final f:Landroid/content/ContentResolver;

.field public final g:Ljava/util/HashMap;

.field public final h:Ljava/util/HashMap;

.field public i:Lio/flutter/view/f;

.field public j:Ljava/lang/Integer;

.field public k:Ljava/lang/Integer;

.field public l:I

.field public m:Ljava/lang/String;

.field public n:Lio/flutter/view/f;

.field public o:Lio/flutter/view/f;

.field public p:Lio/flutter/view/f;

.field public final q:Ljava/util/ArrayList;

.field public r:I

.field public s:LC/k;

.field public t:Z

.field public u:Z

.field public final v:Lio/flutter/view/a;

.field public final w:Lio/flutter/view/b;

.field public final x:Lio/flutter/view/c;

.field public final y:LH/a;


# direct methods
.method public constructor <init>(Landroid/view/View;LC0/d;Landroid/view/accessibility/AccessibilityManager;Landroid/content/ContentResolver;Lio/flutter/plugin/platform/j;)V
    .locals 6

    .line 1
    new-instance v0, Lio/flutter/view/AccessibilityViewEmbedder;

    .line 2
    .line 3
    const/high16 v1, 0x10000

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, Lio/flutter/view/AccessibilityViewEmbedder;-><init>(Landroid/view/View;I)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Landroid/view/accessibility/AccessibilityNodeProvider;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v1, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, Lio/flutter/view/g;->g:Ljava/util/HashMap;

    .line 17
    .line 18
    new-instance v1, Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v1, p0, Lio/flutter/view/g;->h:Ljava/util/HashMap;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    iput v1, p0, Lio/flutter/view/g;->l:I

    .line 27
    .line 28
    new-instance v2, Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object v2, p0, Lio/flutter/view/g;->q:Ljava/util/ArrayList;

    .line 34
    .line 35
    iput v1, p0, Lio/flutter/view/g;->r:I

    .line 36
    .line 37
    iput-boolean v1, p0, Lio/flutter/view/g;->t:Z

    .line 38
    .line 39
    iput-boolean v1, p0, Lio/flutter/view/g;->u:Z

    .line 40
    .line 41
    new-instance v2, Lio/flutter/view/a;

    .line 42
    .line 43
    invoke-direct {v2, p0}, Lio/flutter/view/a;-><init>(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iput-object v2, p0, Lio/flutter/view/g;->v:Lio/flutter/view/a;

    .line 47
    .line 48
    new-instance v2, Lio/flutter/view/b;

    .line 49
    .line 50
    invoke-direct {v2, p0}, Lio/flutter/view/b;-><init>(Lio/flutter/view/g;)V

    .line 51
    .line 52
    .line 53
    iput-object v2, p0, Lio/flutter/view/g;->w:Lio/flutter/view/b;

    .line 54
    .line 55
    new-instance v3, LH/a;

    .line 56
    .line 57
    new-instance v4, Landroid/os/Handler;

    .line 58
    .line 59
    invoke-direct {v4}, Landroid/os/Handler;-><init>()V

    .line 60
    .line 61
    .line 62
    const/4 v5, 0x2

    .line 63
    invoke-direct {v3, p0, v4, v5}, LH/a;-><init>(Ljava/lang/Object;Landroid/os/Handler;I)V

    .line 64
    .line 65
    .line 66
    iput-object v3, p0, Lio/flutter/view/g;->y:LH/a;

    .line 67
    .line 68
    iput-object p1, p0, Lio/flutter/view/g;->a:Landroid/view/View;

    .line 69
    .line 70
    iput-object p2, p0, Lio/flutter/view/g;->b:LC0/d;

    .line 71
    .line 72
    iput-object p3, p0, Lio/flutter/view/g;->c:Landroid/view/accessibility/AccessibilityManager;

    .line 73
    .line 74
    iput-object p4, p0, Lio/flutter/view/g;->f:Landroid/content/ContentResolver;

    .line 75
    .line 76
    iput-object v0, p0, Lio/flutter/view/g;->d:Lio/flutter/view/AccessibilityViewEmbedder;

    .line 77
    .line 78
    iput-object p5, p0, Lio/flutter/view/g;->e:Lio/flutter/plugin/platform/j;

    .line 79
    .line 80
    invoke-virtual {p3}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    invoke-virtual {v2, v0}, Lio/flutter/view/b;->onAccessibilityStateChanged(Z)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p3, v2}, Landroid/view/accessibility/AccessibilityManager;->addAccessibilityStateChangeListener(Landroid/view/accessibility/AccessibilityManager$AccessibilityStateChangeListener;)Z

    .line 88
    .line 89
    .line 90
    new-instance v0, Lio/flutter/view/c;

    .line 91
    .line 92
    invoke-direct {v0, p0, p3}, Lio/flutter/view/c;-><init>(Lio/flutter/view/g;Landroid/view/accessibility/AccessibilityManager;)V

    .line 93
    .line 94
    .line 95
    iput-object v0, p0, Lio/flutter/view/g;->x:Lio/flutter/view/c;

    .line 96
    .line 97
    invoke-virtual {p3}, Landroid/view/accessibility/AccessibilityManager;->isTouchExplorationEnabled()Z

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    invoke-virtual {v0, v2}, Lio/flutter/view/c;->onTouchExplorationStateChanged(Z)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p3, v0}, Landroid/view/accessibility/AccessibilityManager;->addTouchExplorationStateChangeListener(Landroid/view/accessibility/AccessibilityManager$TouchExplorationStateChangeListener;)Z

    .line 105
    .line 106
    .line 107
    iget p3, p0, Lio/flutter/view/g;->l:I

    .line 108
    .line 109
    or-int/lit16 p3, p3, 0x80

    .line 110
    .line 111
    iput p3, p0, Lio/flutter/view/g;->l:I

    .line 112
    .line 113
    const/4 p3, 0x0

    .line 114
    invoke-virtual {v3, v1, p3}, LH/a;->onChange(ZLandroid/net/Uri;)V

    .line 115
    .line 116
    .line 117
    const-string p3, "transition_animation_scale"

    .line 118
    .line 119
    invoke-static {p3}, Landroid/provider/Settings$Global;->getUriFor(Ljava/lang/String;)Landroid/net/Uri;

    .line 120
    .line 121
    .line 122
    move-result-object p3

    .line 123
    invoke-virtual {p4, p3, v1, v3}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 124
    .line 125
    .line 126
    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 127
    .line 128
    const/16 p4, 0x1f

    .line 129
    .line 130
    if-lt p3, p4, :cond_2

    .line 131
    .line 132
    if-eqz p1, :cond_2

    .line 133
    .line 134
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 135
    .line 136
    .line 137
    move-result-object p3

    .line 138
    if-nez p3, :cond_0

    .line 139
    .line 140
    goto :goto_1

    .line 141
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    invoke-static {p1}, LG0/w;->a(Landroid/content/res/Configuration;)I

    .line 150
    .line 151
    .line 152
    move-result p1

    .line 153
    const p3, 0x7fffffff

    .line 154
    .line 155
    .line 156
    if-eq p1, p3, :cond_1

    .line 157
    .line 158
    const/16 p3, 0x12c

    .line 159
    .line 160
    if-lt p1, p3, :cond_1

    .line 161
    .line 162
    iget p1, p0, Lio/flutter/view/g;->l:I

    .line 163
    .line 164
    or-int/lit8 p1, p1, 0x8

    .line 165
    .line 166
    iput p1, p0, Lio/flutter/view/g;->l:I

    .line 167
    .line 168
    goto :goto_0

    .line 169
    :cond_1
    iget p1, p0, Lio/flutter/view/g;->l:I

    .line 170
    .line 171
    and-int/lit8 p1, p1, -0x9

    .line 172
    .line 173
    iput p1, p0, Lio/flutter/view/g;->l:I

    .line 174
    .line 175
    :goto_0
    iget p1, p0, Lio/flutter/view/g;->l:I

    .line 176
    .line 177
    iget-object p2, p2, LC0/d;->g:Ljava/lang/Object;

    .line 178
    .line 179
    check-cast p2, Lio/flutter/embedding/engine/FlutterJNI;

    .line 180
    .line 181
    invoke-virtual {p2, p1}, Lio/flutter/embedding/engine/FlutterJNI;->setAccessibilityFeatures(I)V

    .line 182
    .line 183
    .line 184
    :cond_2
    :goto_1
    invoke-interface {p5, p0}, Lio/flutter/plugin/platform/j;->e(Lio/flutter/view/g;)V

    .line 185
    .line 186
    .line 187
    return-void
.end method

.method public static d(Ljava/nio/ByteBuffer;[Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->getInt()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 v0, -0x1

    .line 6
    if-ne p0, v0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    aget-object p0, p1, p0

    .line 11
    .line 12
    :goto_0
    return-object p0
.end method


# virtual methods
.method public final a(Landroid/view/View;Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lio/flutter/view/g;->d:Lio/flutter/view/AccessibilityViewEmbedder;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lio/flutter/view/AccessibilityViewEmbedder;->requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez p2, :cond_0

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    invoke-virtual {v0, p1, p3}, Lio/flutter/view/AccessibilityViewEmbedder;->getRecordFlutterId(Landroid/view/View;Landroid/view/accessibility/AccessibilityRecord;)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-nez p1, :cond_1

    .line 16
    .line 17
    return v1

    .line 18
    :cond_1
    invoke-virtual {p3}, Landroid/view/accessibility/AccessibilityEvent;->getEventType()I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    const/16 p3, 0x8

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    if-eq p2, p3, :cond_5

    .line 26
    .line 27
    const/16 p3, 0x80

    .line 28
    .line 29
    if-eq p2, p3, :cond_4

    .line 30
    .line 31
    const p3, 0x8000

    .line 32
    .line 33
    .line 34
    if-eq p2, p3, :cond_3

    .line 35
    .line 36
    const/high16 p1, 0x10000

    .line 37
    .line 38
    if-eq p2, p1, :cond_2

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    iput-object v0, p0, Lio/flutter/view/g;->k:Ljava/lang/Integer;

    .line 42
    .line 43
    iput-object v0, p0, Lio/flutter/view/g;->j:Ljava/lang/Integer;

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_3
    iput-object p1, p0, Lio/flutter/view/g;->j:Ljava/lang/Integer;

    .line 47
    .line 48
    iput-object v0, p0, Lio/flutter/view/g;->i:Lio/flutter/view/f;

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_4
    iput-object v0, p0, Lio/flutter/view/g;->p:Lio/flutter/view/f;

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_5
    iput-object p1, p0, Lio/flutter/view/g;->k:Ljava/lang/Integer;

    .line 55
    .line 56
    iput-object v0, p0, Lio/flutter/view/g;->n:Lio/flutter/view/f;

    .line 57
    .line 58
    :goto_0
    const/4 p1, 0x1

    .line 59
    return p1
.end method

.method public final b(I)Lio/flutter/view/e;
    .locals 3

    .line 1
    iget-object v0, p0, Lio/flutter/view/g;->h:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Lio/flutter/view/e;

    .line 12
    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    new-instance v1, Lio/flutter/view/e;

    .line 16
    .line 17
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    const/4 v2, -0x1

    .line 21
    iput v2, v1, Lio/flutter/view/e;->c:I

    .line 22
    .line 23
    iput p1, v1, Lio/flutter/view/e;->b:I

    .line 24
    .line 25
    const v2, 0xff00001

    .line 26
    .line 27
    .line 28
    add-int/2addr v2, p1

    .line 29
    iput v2, v1, Lio/flutter/view/e;->a:I

    .line 30
    .line 31
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    :cond_0
    return-object v1
.end method

.method public final c(I)Lio/flutter/view/f;
    .locals 2

    .line 1
    iget-object v0, p0, Lio/flutter/view/g;->g:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Lio/flutter/view/f;

    .line 12
    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    new-instance v1, Lio/flutter/view/f;

    .line 16
    .line 17
    invoke-direct {v1, p0}, Lio/flutter/view/f;-><init>(Lio/flutter/view/g;)V

    .line 18
    .line 19
    .line 20
    iput p1, v1, Lio/flutter/view/f;->b:I

    .line 21
    .line 22
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    :cond_0
    return-object v1
.end method

.method public final createAccessibilityNodeInfo(I)Landroid/view/accessibility/AccessibilityNodeInfo;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-virtual {v0, v2}, Lio/flutter/view/g;->j(Z)V

    .line 7
    .line 8
    .line 9
    iget-object v3, v0, Lio/flutter/view/g;->d:Lio/flutter/view/AccessibilityViewEmbedder;

    .line 10
    .line 11
    const/high16 v4, 0x10000

    .line 12
    .line 13
    if-lt v1, v4, :cond_0

    .line 14
    .line 15
    invoke-virtual {v3, v1}, Lio/flutter/view/AccessibilityViewEmbedder;->createAccessibilityNodeInfo(I)Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    return-object v1

    .line 20
    :cond_0
    iget-object v5, v0, Lio/flutter/view/g;->g:Ljava/util/HashMap;

    .line 21
    .line 22
    const/4 v6, -0x1

    .line 23
    iget-object v7, v0, Lio/flutter/view/g;->a:Landroid/view/View;

    .line 24
    .line 25
    const/4 v8, 0x0

    .line 26
    if-ne v1, v6, :cond_2

    .line 27
    .line 28
    invoke-static {v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->obtain(Landroid/view/View;)Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v7, v1}, Landroid/view/View;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v5, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_1

    .line 44
    .line 45
    invoke-virtual {v1, v7, v8}, Landroid/view/accessibility/AccessibilityNodeInfo;->addChild(Landroid/view/View;I)V

    .line 46
    .line 47
    .line 48
    :cond_1
    invoke-virtual {v1, v8}, Landroid/view/accessibility/AccessibilityNodeInfo;->setImportantForAccessibility(Z)V

    .line 49
    .line 50
    .line 51
    return-object v1

    .line 52
    :cond_2
    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 53
    .line 54
    .line 55
    move-result-object v9

    .line 56
    invoke-virtual {v5, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    check-cast v5, Lio/flutter/view/f;

    .line 61
    .line 62
    const/4 v9, 0x0

    .line 63
    if-nez v5, :cond_3

    .line 64
    .line 65
    return-object v9

    .line 66
    :cond_3
    invoke-static {v5}, Lio/flutter/view/f;->c(Lio/flutter/view/f;)I

    .line 67
    .line 68
    .line 69
    move-result v10

    .line 70
    iget-object v11, v0, Lio/flutter/view/g;->e:Lio/flutter/plugin/platform/j;

    .line 71
    .line 72
    if-eq v10, v6, :cond_5

    .line 73
    .line 74
    invoke-static {v5}, Lio/flutter/view/f;->c(Lio/flutter/view/f;)I

    .line 75
    .line 76
    .line 77
    move-result v10

    .line 78
    invoke-interface {v11, v10}, Lio/flutter/plugin/platform/j;->k(I)Z

    .line 79
    .line 80
    .line 81
    move-result v10

    .line 82
    if-eqz v10, :cond_5

    .line 83
    .line 84
    invoke-static {v5}, Lio/flutter/view/f;->c(Lio/flutter/view/f;)I

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    invoke-interface {v11, v1}, Lio/flutter/plugin/platform/j;->n(I)Landroid/view/View;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    if-nez v1, :cond_4

    .line 93
    .line 94
    return-object v9

    .line 95
    :cond_4
    invoke-static {v5}, Lio/flutter/view/f;->d(Lio/flutter/view/f;)Landroid/graphics/Rect;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    invoke-static {v5}, Lio/flutter/view/f;->a(Lio/flutter/view/f;)I

    .line 100
    .line 101
    .line 102
    move-result v4

    .line 103
    invoke-virtual {v3, v1, v4, v2}, Lio/flutter/view/AccessibilityViewEmbedder;->getRootNode(Landroid/view/View;ILandroid/graphics/Rect;)Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    return-object v1

    .line 108
    :cond_5
    invoke-static {v7, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->obtain(Landroid/view/View;I)Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 113
    .line 114
    const/16 v10, 0xc

    .line 115
    .line 116
    invoke-virtual {v5, v10}, Lio/flutter/view/f;->D(I)Z

    .line 117
    .line 118
    .line 119
    move-result v12

    .line 120
    if-eqz v12, :cond_7

    .line 121
    .line 122
    :cond_6
    move v12, v8

    .line 123
    goto :goto_1

    .line 124
    :cond_7
    invoke-static {v5}, Lio/flutter/view/f;->t(Lio/flutter/view/f;)Ljava/lang/CharSequence;

    .line 125
    .line 126
    .line 127
    move-result-object v12

    .line 128
    if-eqz v12, :cond_8

    .line 129
    .line 130
    :goto_0
    move v12, v2

    .line 131
    goto :goto_1

    .line 132
    :cond_8
    iget v12, v5, Lio/flutter/view/f;->d:I

    .line 133
    .line 134
    if-eqz v12, :cond_6

    .line 135
    .line 136
    goto :goto_0

    .line 137
    :goto_1
    invoke-virtual {v3, v12}, Landroid/view/accessibility/AccessibilityNodeInfo;->setImportantForAccessibility(Z)V

    .line 138
    .line 139
    .line 140
    const-string v12, ""

    .line 141
    .line 142
    invoke-virtual {v3, v12}, Landroid/view/accessibility/AccessibilityNodeInfo;->setViewIdResourceName(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    invoke-static {v5}, Lio/flutter/view/f;->e(Lio/flutter/view/f;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v13

    .line 149
    if-eqz v13, :cond_9

    .line 150
    .line 151
    invoke-static {v5}, Lio/flutter/view/f;->e(Lio/flutter/view/f;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v13

    .line 155
    invoke-virtual {v3, v13}, Landroid/view/accessibility/AccessibilityNodeInfo;->setViewIdResourceName(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    :cond_9
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 159
    .line 160
    .line 161
    move-result-object v13

    .line 162
    invoke-virtual {v13}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v13

    .line 166
    invoke-virtual {v3, v13}, Landroid/view/accessibility/AccessibilityNodeInfo;->setPackageName(Ljava/lang/CharSequence;)V

    .line 167
    .line 168
    .line 169
    const-string v13, "android.view.View"

    .line 170
    .line 171
    invoke-virtual {v3, v13}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v3, v7, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setSource(Landroid/view/View;I)V

    .line 175
    .line 176
    .line 177
    invoke-static {v5}, Lio/flutter/view/f;->f(Lio/flutter/view/f;)Z

    .line 178
    .line 179
    .line 180
    move-result v13

    .line 181
    invoke-virtual {v3, v13}, Landroid/view/accessibility/AccessibilityNodeInfo;->setFocusable(Z)V

    .line 182
    .line 183
    .line 184
    iget-object v13, v0, Lio/flutter/view/g;->n:Lio/flutter/view/f;

    .line 185
    .line 186
    if-eqz v13, :cond_b

    .line 187
    .line 188
    invoke-static {v13}, Lio/flutter/view/f;->a(Lio/flutter/view/f;)I

    .line 189
    .line 190
    .line 191
    move-result v13

    .line 192
    if-ne v13, v1, :cond_a

    .line 193
    .line 194
    move v13, v2

    .line 195
    goto :goto_2

    .line 196
    :cond_a
    move v13, v8

    .line 197
    :goto_2
    invoke-virtual {v3, v13}, Landroid/view/accessibility/AccessibilityNodeInfo;->setFocused(Z)V

    .line 198
    .line 199
    .line 200
    :cond_b
    iget-object v13, v0, Lio/flutter/view/g;->i:Lio/flutter/view/f;

    .line 201
    .line 202
    if-eqz v13, :cond_d

    .line 203
    .line 204
    invoke-static {v13}, Lio/flutter/view/f;->a(Lio/flutter/view/f;)I

    .line 205
    .line 206
    .line 207
    move-result v13

    .line 208
    if-ne v13, v1, :cond_c

    .line 209
    .line 210
    move v13, v2

    .line 211
    goto :goto_3

    .line 212
    :cond_c
    move v13, v8

    .line 213
    :goto_3
    invoke-virtual {v3, v13}, Landroid/view/accessibility/AccessibilityNodeInfo;->setAccessibilityFocused(Z)V

    .line 214
    .line 215
    .line 216
    :cond_d
    const/4 v13, 0x5

    .line 217
    invoke-static {v5, v13}, Lio/flutter/view/f;->g(Lio/flutter/view/f;I)Z

    .line 218
    .line 219
    .line 220
    move-result v14

    .line 221
    if-eqz v14, :cond_16

    .line 222
    .line 223
    const/16 v14, 0xb

    .line 224
    .line 225
    invoke-static {v5, v14}, Lio/flutter/view/f;->g(Lio/flutter/view/f;I)Z

    .line 226
    .line 227
    .line 228
    move-result v14

    .line 229
    invoke-virtual {v3, v14}, Landroid/view/accessibility/AccessibilityNodeInfo;->setPassword(Z)V

    .line 230
    .line 231
    .line 232
    const/16 v14, 0x15

    .line 233
    .line 234
    invoke-static {v5, v14}, Lio/flutter/view/f;->g(Lio/flutter/view/f;I)Z

    .line 235
    .line 236
    .line 237
    move-result v15

    .line 238
    if-nez v15, :cond_e

    .line 239
    .line 240
    const-string v15, "android.widget.EditText"

    .line 241
    .line 242
    invoke-virtual {v3, v15}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 243
    .line 244
    .line 245
    :cond_e
    invoke-static {v5, v14}, Lio/flutter/view/f;->g(Lio/flutter/view/f;I)Z

    .line 246
    .line 247
    .line 248
    move-result v14

    .line 249
    xor-int/2addr v14, v2

    .line 250
    invoke-virtual {v3, v14}, Landroid/view/accessibility/AccessibilityNodeInfo;->setEditable(Z)V

    .line 251
    .line 252
    .line 253
    invoke-static {v5}, Lio/flutter/view/f;->h(Lio/flutter/view/f;)I

    .line 254
    .line 255
    .line 256
    move-result v14

    .line 257
    if-eq v14, v6, :cond_f

    .line 258
    .line 259
    invoke-static {v5}, Lio/flutter/view/f;->i(Lio/flutter/view/f;)I

    .line 260
    .line 261
    .line 262
    move-result v14

    .line 263
    if-eq v14, v6, :cond_f

    .line 264
    .line 265
    invoke-static {v5}, Lio/flutter/view/f;->h(Lio/flutter/view/f;)I

    .line 266
    .line 267
    .line 268
    move-result v14

    .line 269
    invoke-static {v5}, Lio/flutter/view/f;->i(Lio/flutter/view/f;)I

    .line 270
    .line 271
    .line 272
    move-result v15

    .line 273
    invoke-virtual {v3, v14, v15}, Landroid/view/accessibility/AccessibilityNodeInfo;->setTextSelection(II)V

    .line 274
    .line 275
    .line 276
    :cond_f
    iget-object v14, v0, Lio/flutter/view/g;->i:Lio/flutter/view/f;

    .line 277
    .line 278
    if-eqz v14, :cond_10

    .line 279
    .line 280
    invoke-static {v14}, Lio/flutter/view/f;->a(Lio/flutter/view/f;)I

    .line 281
    .line 282
    .line 283
    move-result v14

    .line 284
    if-ne v14, v1, :cond_10

    .line 285
    .line 286
    invoke-virtual {v3, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setLiveRegion(I)V

    .line 287
    .line 288
    .line 289
    :cond_10
    sget-object v14, Lio/flutter/view/d;->p:Lio/flutter/view/d;

    .line 290
    .line 291
    invoke-static {v5, v14}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 292
    .line 293
    .line 294
    move-result v14

    .line 295
    const/16 v15, 0x100

    .line 296
    .line 297
    if-eqz v14, :cond_11

    .line 298
    .line 299
    invoke-virtual {v3, v15}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(I)V

    .line 300
    .line 301
    .line 302
    move v14, v2

    .line 303
    goto :goto_4

    .line 304
    :cond_11
    move v14, v8

    .line 305
    :goto_4
    sget-object v10, Lio/flutter/view/d;->q:Lio/flutter/view/d;

    .line 306
    .line 307
    invoke-static {v5, v10}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 308
    .line 309
    .line 310
    move-result v10

    .line 311
    const/16 v13, 0x200

    .line 312
    .line 313
    if-eqz v10, :cond_12

    .line 314
    .line 315
    invoke-virtual {v3, v13}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(I)V

    .line 316
    .line 317
    .line 318
    move v14, v2

    .line 319
    :cond_12
    sget-object v10, Lio/flutter/view/d;->z:Lio/flutter/view/d;

    .line 320
    .line 321
    invoke-static {v5, v10}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 322
    .line 323
    .line 324
    move-result v10

    .line 325
    if-eqz v10, :cond_13

    .line 326
    .line 327
    invoke-virtual {v3, v15}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(I)V

    .line 328
    .line 329
    .line 330
    or-int/lit8 v14, v14, 0x2

    .line 331
    .line 332
    :cond_13
    sget-object v10, Lio/flutter/view/d;->A:Lio/flutter/view/d;

    .line 333
    .line 334
    invoke-static {v5, v10}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 335
    .line 336
    .line 337
    move-result v10

    .line 338
    if-eqz v10, :cond_14

    .line 339
    .line 340
    invoke-virtual {v3, v13}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(I)V

    .line 341
    .line 342
    .line 343
    or-int/lit8 v14, v14, 0x2

    .line 344
    .line 345
    :cond_14
    invoke-virtual {v3, v14}, Landroid/view/accessibility/AccessibilityNodeInfo;->setMovementGranularities(I)V

    .line 346
    .line 347
    .line 348
    invoke-static {v5}, Lio/flutter/view/f;->k(Lio/flutter/view/f;)I

    .line 349
    .line 350
    .line 351
    move-result v10

    .line 352
    if-ltz v10, :cond_16

    .line 353
    .line 354
    invoke-static {v5}, Lio/flutter/view/f;->l(Lio/flutter/view/f;)Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object v10

    .line 358
    if-nez v10, :cond_15

    .line 359
    .line 360
    move v10, v8

    .line 361
    goto :goto_5

    .line 362
    :cond_15
    invoke-static {v5}, Lio/flutter/view/f;->l(Lio/flutter/view/f;)Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v10

    .line 366
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 367
    .line 368
    .line 369
    move-result v10

    .line 370
    :goto_5
    invoke-static {v5}, Lio/flutter/view/f;->m(Lio/flutter/view/f;)I

    .line 371
    .line 372
    .line 373
    move-result v13

    .line 374
    sub-int/2addr v10, v13

    .line 375
    invoke-static {v5}, Lio/flutter/view/f;->k(Lio/flutter/view/f;)I

    .line 376
    .line 377
    .line 378
    move-result v13

    .line 379
    add-int/2addr v13, v10

    .line 380
    invoke-virtual {v3, v13}, Landroid/view/accessibility/AccessibilityNodeInfo;->setMaxTextLength(I)V

    .line 381
    .line 382
    .line 383
    :cond_16
    sget-object v10, Lio/flutter/view/d;->r:Lio/flutter/view/d;

    .line 384
    .line 385
    invoke-static {v5, v10}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 386
    .line 387
    .line 388
    move-result v10

    .line 389
    if-eqz v10, :cond_17

    .line 390
    .line 391
    const/high16 v10, 0x20000

    .line 392
    .line 393
    invoke-virtual {v3, v10}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(I)V

    .line 394
    .line 395
    .line 396
    :cond_17
    sget-object v10, Lio/flutter/view/d;->s:Lio/flutter/view/d;

    .line 397
    .line 398
    invoke-static {v5, v10}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 399
    .line 400
    .line 401
    move-result v10

    .line 402
    if-eqz v10, :cond_18

    .line 403
    .line 404
    const/16 v10, 0x4000

    .line 405
    .line 406
    invoke-virtual {v3, v10}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(I)V

    .line 407
    .line 408
    .line 409
    :cond_18
    sget-object v10, Lio/flutter/view/d;->t:Lio/flutter/view/d;

    .line 410
    .line 411
    invoke-static {v5, v10}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 412
    .line 413
    .line 414
    move-result v10

    .line 415
    if-eqz v10, :cond_19

    .line 416
    .line 417
    invoke-virtual {v3, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(I)V

    .line 418
    .line 419
    .line 420
    :cond_19
    sget-object v4, Lio/flutter/view/d;->u:Lio/flutter/view/d;

    .line 421
    .line 422
    invoke-static {v5, v4}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 423
    .line 424
    .line 425
    move-result v4

    .line 426
    if-eqz v4, :cond_1a

    .line 427
    .line 428
    const v4, 0x8000

    .line 429
    .line 430
    .line 431
    invoke-virtual {v3, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(I)V

    .line 432
    .line 433
    .line 434
    :cond_1a
    sget-object v4, Lio/flutter/view/d;->B:Lio/flutter/view/d;

    .line 435
    .line 436
    invoke-static {v5, v4}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 437
    .line 438
    .line 439
    move-result v4

    .line 440
    if-eqz v4, :cond_1b

    .line 441
    .line 442
    const/high16 v4, 0x200000

    .line 443
    .line 444
    invoke-virtual {v3, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(I)V

    .line 445
    .line 446
    .line 447
    :cond_1b
    const/4 v4, 0x4

    .line 448
    invoke-static {v5, v4}, Lio/flutter/view/f;->g(Lio/flutter/view/f;I)Z

    .line 449
    .line 450
    .line 451
    move-result v4

    .line 452
    if-eqz v4, :cond_1c

    .line 453
    .line 454
    const-string v4, "android.widget.Button"

    .line 455
    .line 456
    invoke-virtual {v3, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 457
    .line 458
    .line 459
    :cond_1c
    const/16 v4, 0xf

    .line 460
    .line 461
    invoke-static {v5, v4}, Lio/flutter/view/f;->g(Lio/flutter/view/f;I)Z

    .line 462
    .line 463
    .line 464
    move-result v4

    .line 465
    if-eqz v4, :cond_1d

    .line 466
    .line 467
    const-string v4, "android.widget.ImageView"

    .line 468
    .line 469
    invoke-virtual {v3, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 470
    .line 471
    .line 472
    :cond_1d
    sget-object v4, Lio/flutter/view/d;->y:Lio/flutter/view/d;

    .line 473
    .line 474
    invoke-static {v5, v4}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 475
    .line 476
    .line 477
    move-result v4

    .line 478
    if-eqz v4, :cond_1e

    .line 479
    .line 480
    invoke-virtual {v3, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setDismissable(Z)V

    .line 481
    .line 482
    .line 483
    const/high16 v4, 0x100000

    .line 484
    .line 485
    invoke-virtual {v3, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(I)V

    .line 486
    .line 487
    .line 488
    :cond_1e
    invoke-static {v5}, Lio/flutter/view/f;->n(Lio/flutter/view/f;)Lio/flutter/view/f;

    .line 489
    .line 490
    .line 491
    move-result-object v4

    .line 492
    if-eqz v4, :cond_1f

    .line 493
    .line 494
    invoke-static {v5}, Lio/flutter/view/f;->n(Lio/flutter/view/f;)Lio/flutter/view/f;

    .line 495
    .line 496
    .line 497
    move-result-object v4

    .line 498
    invoke-static {v4}, Lio/flutter/view/f;->a(Lio/flutter/view/f;)I

    .line 499
    .line 500
    .line 501
    move-result v4

    .line 502
    invoke-virtual {v3, v7, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setParent(Landroid/view/View;I)V

    .line 503
    .line 504
    .line 505
    goto :goto_6

    .line 506
    :cond_1f
    invoke-virtual {v3, v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->setParent(Landroid/view/View;)V

    .line 507
    .line 508
    .line 509
    :goto_6
    invoke-static {v5}, Lio/flutter/view/f;->o(Lio/flutter/view/f;)I

    .line 510
    .line 511
    .line 512
    move-result v4

    .line 513
    if-eq v4, v6, :cond_20

    .line 514
    .line 515
    invoke-static {v5}, Lio/flutter/view/f;->o(Lio/flutter/view/f;)I

    .line 516
    .line 517
    .line 518
    move-result v4

    .line 519
    invoke-virtual {v3, v7, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setTraversalAfter(Landroid/view/View;I)V

    .line 520
    .line 521
    .line 522
    :cond_20
    invoke-static {v5}, Lio/flutter/view/f;->d(Lio/flutter/view/f;)Landroid/graphics/Rect;

    .line 523
    .line 524
    .line 525
    move-result-object v4

    .line 526
    invoke-static {v5}, Lio/flutter/view/f;->n(Lio/flutter/view/f;)Lio/flutter/view/f;

    .line 527
    .line 528
    .line 529
    move-result-object v10

    .line 530
    if-eqz v10, :cond_21

    .line 531
    .line 532
    invoke-static {v5}, Lio/flutter/view/f;->n(Lio/flutter/view/f;)Lio/flutter/view/f;

    .line 533
    .line 534
    .line 535
    move-result-object v10

    .line 536
    invoke-static {v10}, Lio/flutter/view/f;->d(Lio/flutter/view/f;)Landroid/graphics/Rect;

    .line 537
    .line 538
    .line 539
    move-result-object v10

    .line 540
    new-instance v13, Landroid/graphics/Rect;

    .line 541
    .line 542
    invoke-direct {v13, v4}, Landroid/graphics/Rect;-><init>(Landroid/graphics/Rect;)V

    .line 543
    .line 544
    .line 545
    iget v14, v10, Landroid/graphics/Rect;->left:I

    .line 546
    .line 547
    neg-int v14, v14

    .line 548
    iget v10, v10, Landroid/graphics/Rect;->top:I

    .line 549
    .line 550
    neg-int v10, v10

    .line 551
    invoke-virtual {v13, v14, v10}, Landroid/graphics/Rect;->offset(II)V

    .line 552
    .line 553
    .line 554
    invoke-virtual {v3, v13}, Landroid/view/accessibility/AccessibilityNodeInfo;->setBoundsInParent(Landroid/graphics/Rect;)V

    .line 555
    .line 556
    .line 557
    goto :goto_7

    .line 558
    :cond_21
    invoke-virtual {v3, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setBoundsInParent(Landroid/graphics/Rect;)V

    .line 559
    .line 560
    .line 561
    :goto_7
    new-instance v10, Landroid/graphics/Rect;

    .line 562
    .line 563
    invoke-direct {v10, v4}, Landroid/graphics/Rect;-><init>(Landroid/graphics/Rect;)V

    .line 564
    .line 565
    .line 566
    const/4 v4, 0x2

    .line 567
    new-array v13, v4, [I

    .line 568
    .line 569
    invoke-virtual {v7, v13}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 570
    .line 571
    .line 572
    aget v14, v13, v8

    .line 573
    .line 574
    aget v13, v13, v2

    .line 575
    .line 576
    invoke-virtual {v10, v14, v13}, Landroid/graphics/Rect;->offset(II)V

    .line 577
    .line 578
    .line 579
    invoke-virtual {v3, v10}, Landroid/view/accessibility/AccessibilityNodeInfo;->setBoundsInScreen(Landroid/graphics/Rect;)V

    .line 580
    .line 581
    .line 582
    invoke-virtual {v3, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setVisibleToUser(Z)V

    .line 583
    .line 584
    .line 585
    const/4 v10, 0x7

    .line 586
    invoke-static {v5, v10}, Lio/flutter/view/f;->g(Lio/flutter/view/f;I)Z

    .line 587
    .line 588
    .line 589
    move-result v10

    .line 590
    if-eqz v10, :cond_23

    .line 591
    .line 592
    const/16 v10, 0x8

    .line 593
    .line 594
    invoke-static {v5, v10}, Lio/flutter/view/f;->g(Lio/flutter/view/f;I)Z

    .line 595
    .line 596
    .line 597
    move-result v10

    .line 598
    if-eqz v10, :cond_22

    .line 599
    .line 600
    goto :goto_8

    .line 601
    :cond_22
    move v10, v8

    .line 602
    goto :goto_9

    .line 603
    :cond_23
    :goto_8
    move v10, v2

    .line 604
    :goto_9
    invoke-virtual {v3, v10}, Landroid/view/accessibility/AccessibilityNodeInfo;->setEnabled(Z)V

    .line 605
    .line 606
    .line 607
    sget-object v10, Lio/flutter/view/d;->g:Lio/flutter/view/d;

    .line 608
    .line 609
    invoke-static {v5, v10}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 610
    .line 611
    .line 612
    move-result v10

    .line 613
    const/16 v13, 0x10

    .line 614
    .line 615
    if-eqz v10, :cond_25

    .line 616
    .line 617
    invoke-static {v5}, Lio/flutter/view/f;->p(Lio/flutter/view/f;)Lio/flutter/view/e;

    .line 618
    .line 619
    .line 620
    move-result-object v10

    .line 621
    if-eqz v10, :cond_24

    .line 622
    .line 623
    new-instance v10, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 624
    .line 625
    invoke-static {v5}, Lio/flutter/view/f;->p(Lio/flutter/view/f;)Lio/flutter/view/e;

    .line 626
    .line 627
    .line 628
    move-result-object v14

    .line 629
    invoke-static {v14}, Lio/flutter/view/e;->a(Lio/flutter/view/e;)Ljava/lang/String;

    .line 630
    .line 631
    .line 632
    move-result-object v14

    .line 633
    invoke-direct {v10, v13, v14}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    .line 634
    .line 635
    .line 636
    invoke-virtual {v3, v10}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;)V

    .line 637
    .line 638
    .line 639
    invoke-virtual {v3, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClickable(Z)V

    .line 640
    .line 641
    .line 642
    goto :goto_a

    .line 643
    :cond_24
    invoke-virtual {v3, v13}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(I)V

    .line 644
    .line 645
    .line 646
    invoke-virtual {v3, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClickable(Z)V

    .line 647
    .line 648
    .line 649
    goto :goto_a

    .line 650
    :cond_25
    const/16 v10, 0x18

    .line 651
    .line 652
    invoke-static {v5, v10}, Lio/flutter/view/f;->g(Lio/flutter/view/f;I)Z

    .line 653
    .line 654
    .line 655
    move-result v10

    .line 656
    if-eqz v10, :cond_26

    .line 657
    .line 658
    invoke-virtual {v3, v13}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(I)V

    .line 659
    .line 660
    .line 661
    invoke-virtual {v3, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClickable(Z)V

    .line 662
    .line 663
    .line 664
    :cond_26
    :goto_a
    sget-object v10, Lio/flutter/view/d;->h:Lio/flutter/view/d;

    .line 665
    .line 666
    invoke-static {v5, v10}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 667
    .line 668
    .line 669
    move-result v10

    .line 670
    if-eqz v10, :cond_28

    .line 671
    .line 672
    invoke-static {v5}, Lio/flutter/view/f;->q(Lio/flutter/view/f;)Lio/flutter/view/e;

    .line 673
    .line 674
    .line 675
    move-result-object v10

    .line 676
    const/16 v14, 0x20

    .line 677
    .line 678
    if-eqz v10, :cond_27

    .line 679
    .line 680
    new-instance v10, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 681
    .line 682
    invoke-static {v5}, Lio/flutter/view/f;->q(Lio/flutter/view/f;)Lio/flutter/view/e;

    .line 683
    .line 684
    .line 685
    move-result-object v15

    .line 686
    invoke-static {v15}, Lio/flutter/view/e;->a(Lio/flutter/view/e;)Ljava/lang/String;

    .line 687
    .line 688
    .line 689
    move-result-object v15

    .line 690
    invoke-direct {v10, v14, v15}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    .line 691
    .line 692
    .line 693
    invoke-virtual {v3, v10}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;)V

    .line 694
    .line 695
    .line 696
    invoke-virtual {v3, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setLongClickable(Z)V

    .line 697
    .line 698
    .line 699
    goto :goto_b

    .line 700
    :cond_27
    invoke-virtual {v3, v14}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(I)V

    .line 701
    .line 702
    .line 703
    invoke-virtual {v3, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setLongClickable(Z)V

    .line 704
    .line 705
    .line 706
    :cond_28
    :goto_b
    sget-object v10, Lio/flutter/view/d;->i:Lio/flutter/view/d;

    .line 707
    .line 708
    invoke-static {v5, v10}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 709
    .line 710
    .line 711
    move-result v14

    .line 712
    sget-object v15, Lio/flutter/view/d;->l:Lio/flutter/view/d;

    .line 713
    .line 714
    sget-object v6, Lio/flutter/view/d;->k:Lio/flutter/view/d;

    .line 715
    .line 716
    sget-object v4, Lio/flutter/view/d;->j:Lio/flutter/view/d;

    .line 717
    .line 718
    const/16 v13, 0x1000

    .line 719
    .line 720
    if-nez v14, :cond_29

    .line 721
    .line 722
    invoke-static {v5, v6}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 723
    .line 724
    .line 725
    move-result v14

    .line 726
    if-nez v14, :cond_29

    .line 727
    .line 728
    invoke-static {v5, v4}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 729
    .line 730
    .line 731
    move-result v14

    .line 732
    if-nez v14, :cond_29

    .line 733
    .line 734
    invoke-static {v5, v15}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 735
    .line 736
    .line 737
    move-result v14

    .line 738
    if-eqz v14, :cond_32

    .line 739
    .line 740
    :cond_29
    invoke-virtual {v3, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setScrollable(Z)V

    .line 741
    .line 742
    .line 743
    const/16 v14, 0x13

    .line 744
    .line 745
    invoke-static {v5, v14}, Lio/flutter/view/f;->g(Lio/flutter/view/f;I)Z

    .line 746
    .line 747
    .line 748
    move-result v14

    .line 749
    if-eqz v14, :cond_2e

    .line 750
    .line 751
    invoke-static {v5, v10}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 752
    .line 753
    .line 754
    move-result v14

    .line 755
    if-nez v14, :cond_2c

    .line 756
    .line 757
    invoke-static {v5, v4}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 758
    .line 759
    .line 760
    move-result v14

    .line 761
    if-eqz v14, :cond_2a

    .line 762
    .line 763
    goto :goto_c

    .line 764
    :cond_2a
    invoke-virtual {v0, v5}, Lio/flutter/view/g;->k(Lio/flutter/view/f;)Z

    .line 765
    .line 766
    .line 767
    move-result v14

    .line 768
    if-eqz v14, :cond_2b

    .line 769
    .line 770
    invoke-static {v5}, Lio/flutter/view/f;->b(Lio/flutter/view/f;)I

    .line 771
    .line 772
    .line 773
    move-result v14

    .line 774
    invoke-static {v14, v8, v8}, Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;->obtain(IIZ)Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;

    .line 775
    .line 776
    .line 777
    move-result-object v14

    .line 778
    invoke-virtual {v3, v14}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCollectionInfo(Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;)V

    .line 779
    .line 780
    .line 781
    goto :goto_d

    .line 782
    :cond_2b
    const-string v14, "android.widget.ScrollView"

    .line 783
    .line 784
    invoke-virtual {v3, v14}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 785
    .line 786
    .line 787
    goto :goto_d

    .line 788
    :cond_2c
    :goto_c
    invoke-virtual {v0, v5}, Lio/flutter/view/g;->k(Lio/flutter/view/f;)Z

    .line 789
    .line 790
    .line 791
    move-result v14

    .line 792
    if-eqz v14, :cond_2d

    .line 793
    .line 794
    invoke-static {v5}, Lio/flutter/view/f;->b(Lio/flutter/view/f;)I

    .line 795
    .line 796
    .line 797
    move-result v14

    .line 798
    invoke-static {v8, v14, v8}, Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;->obtain(IIZ)Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;

    .line 799
    .line 800
    .line 801
    move-result-object v14

    .line 802
    invoke-virtual {v3, v14}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCollectionInfo(Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;)V

    .line 803
    .line 804
    .line 805
    goto :goto_d

    .line 806
    :cond_2d
    const-string v14, "android.widget.HorizontalScrollView"

    .line 807
    .line 808
    invoke-virtual {v3, v14}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 809
    .line 810
    .line 811
    :cond_2e
    :goto_d
    invoke-static {v5, v10}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 812
    .line 813
    .line 814
    move-result v10

    .line 815
    if-nez v10, :cond_2f

    .line 816
    .line 817
    invoke-static {v5, v6}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 818
    .line 819
    .line 820
    move-result v6

    .line 821
    if-eqz v6, :cond_30

    .line 822
    .line 823
    :cond_2f
    invoke-virtual {v3, v13}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(I)V

    .line 824
    .line 825
    .line 826
    :cond_30
    invoke-static {v5, v4}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 827
    .line 828
    .line 829
    move-result v4

    .line 830
    if-nez v4, :cond_31

    .line 831
    .line 832
    invoke-static {v5, v15}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 833
    .line 834
    .line 835
    move-result v4

    .line 836
    if-eqz v4, :cond_32

    .line 837
    .line 838
    :cond_31
    const/16 v4, 0x2000

    .line 839
    .line 840
    invoke-virtual {v3, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(I)V

    .line 841
    .line 842
    .line 843
    :cond_32
    sget-object v4, Lio/flutter/view/d;->m:Lio/flutter/view/d;

    .line 844
    .line 845
    invoke-static {v5, v4}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 846
    .line 847
    .line 848
    move-result v6

    .line 849
    sget-object v10, Lio/flutter/view/d;->n:Lio/flutter/view/d;

    .line 850
    .line 851
    if-nez v6, :cond_34

    .line 852
    .line 853
    invoke-static {v5, v10}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 854
    .line 855
    .line 856
    move-result v6

    .line 857
    if-eqz v6, :cond_33

    .line 858
    .line 859
    goto :goto_f

    .line 860
    :cond_33
    :goto_e
    const/16 v4, 0x10

    .line 861
    .line 862
    goto :goto_10

    .line 863
    :cond_34
    :goto_f
    const-string v6, "android.widget.SeekBar"

    .line 864
    .line 865
    invoke-virtual {v3, v6}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 866
    .line 867
    .line 868
    invoke-static {v5, v4}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 869
    .line 870
    .line 871
    move-result v4

    .line 872
    if-eqz v4, :cond_35

    .line 873
    .line 874
    invoke-virtual {v3, v13}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(I)V

    .line 875
    .line 876
    .line 877
    :cond_35
    invoke-static {v5, v10}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 878
    .line 879
    .line 880
    move-result v4

    .line 881
    if-eqz v4, :cond_33

    .line 882
    .line 883
    const/16 v4, 0x2000

    .line 884
    .line 885
    invoke-virtual {v3, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(I)V

    .line 886
    .line 887
    .line 888
    goto :goto_e

    .line 889
    :goto_10
    invoke-static {v5, v4}, Lio/flutter/view/f;->g(Lio/flutter/view/f;I)Z

    .line 890
    .line 891
    .line 892
    move-result v4

    .line 893
    if-eqz v4, :cond_36

    .line 894
    .line 895
    invoke-virtual {v3, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setLiveRegion(I)V

    .line 896
    .line 897
    .line 898
    :cond_36
    const/4 v4, 0x5

    .line 899
    invoke-static {v5, v4}, Lio/flutter/view/f;->g(Lio/flutter/view/f;I)Z

    .line 900
    .line 901
    .line 902
    move-result v4

    .line 903
    const/16 v6, 0x1c

    .line 904
    .line 905
    if-eqz v4, :cond_37

    .line 906
    .line 907
    invoke-static {v5}, Lio/flutter/view/f;->r(Lio/flutter/view/f;)Landroid/text/SpannableString;

    .line 908
    .line 909
    .line 910
    move-result-object v4

    .line 911
    invoke-virtual {v3, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setText(Ljava/lang/CharSequence;)V

    .line 912
    .line 913
    .line 914
    if-lt v9, v6, :cond_3a

    .line 915
    .line 916
    invoke-static {v5}, Lio/flutter/view/f;->s(Lio/flutter/view/f;)Ljava/lang/CharSequence;

    .line 917
    .line 918
    .line 919
    move-result-object v4

    .line 920
    invoke-static {v3, v4}, Lio/flutter/plugin/editing/i;->r(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/CharSequence;)V

    .line 921
    .line 922
    .line 923
    goto :goto_11

    .line 924
    :cond_37
    const/16 v4, 0xc

    .line 925
    .line 926
    invoke-static {v5, v4}, Lio/flutter/view/f;->g(Lio/flutter/view/f;I)Z

    .line 927
    .line 928
    .line 929
    move-result v4

    .line 930
    if-nez v4, :cond_3a

    .line 931
    .line 932
    invoke-static {v5}, Lio/flutter/view/f;->t(Lio/flutter/view/f;)Ljava/lang/CharSequence;

    .line 933
    .line 934
    .line 935
    move-result-object v4

    .line 936
    if-ge v9, v6, :cond_39

    .line 937
    .line 938
    invoke-static {v5}, Lio/flutter/view/f;->u(Lio/flutter/view/f;)Ljava/lang/String;

    .line 939
    .line 940
    .line 941
    move-result-object v10

    .line 942
    if-eqz v10, :cond_39

    .line 943
    .line 944
    if-eqz v4, :cond_38

    .line 945
    .line 946
    move-object v12, v4

    .line 947
    :cond_38
    new-instance v4, Ljava/lang/StringBuilder;

    .line 948
    .line 949
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 950
    .line 951
    .line 952
    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 953
    .line 954
    .line 955
    const-string v10, "\n"

    .line 956
    .line 957
    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 958
    .line 959
    .line 960
    invoke-static {v5}, Lio/flutter/view/f;->u(Lio/flutter/view/f;)Ljava/lang/String;

    .line 961
    .line 962
    .line 963
    move-result-object v10

    .line 964
    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 965
    .line 966
    .line 967
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 968
    .line 969
    .line 970
    move-result-object v4

    .line 971
    :cond_39
    if-eqz v4, :cond_3a

    .line 972
    .line 973
    invoke-virtual {v3, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 974
    .line 975
    .line 976
    :cond_3a
    :goto_11
    if-lt v9, v6, :cond_3b

    .line 977
    .line 978
    invoke-static {v5}, Lio/flutter/view/f;->u(Lio/flutter/view/f;)Ljava/lang/String;

    .line 979
    .line 980
    .line 981
    move-result-object v4

    .line 982
    if-eqz v4, :cond_3b

    .line 983
    .line 984
    invoke-static {v5}, Lio/flutter/view/f;->u(Lio/flutter/view/f;)Ljava/lang/String;

    .line 985
    .line 986
    .line 987
    move-result-object v4

    .line 988
    invoke-static {v3, v4}, LB/e;->v(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;)V

    .line 989
    .line 990
    .line 991
    invoke-static {v5}, Lio/flutter/view/f;->t(Lio/flutter/view/f;)Ljava/lang/CharSequence;

    .line 992
    .line 993
    .line 994
    move-result-object v4

    .line 995
    if-nez v4, :cond_3b

    .line 996
    .line 997
    invoke-static {v5}, Lio/flutter/view/f;->u(Lio/flutter/view/f;)Ljava/lang/String;

    .line 998
    .line 999
    .line 1000
    move-result-object v4

    .line 1001
    invoke-virtual {v3, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 1002
    .line 1003
    .line 1004
    :cond_3b
    invoke-static {v5, v2}, Lio/flutter/view/f;->g(Lio/flutter/view/f;I)Z

    .line 1005
    .line 1006
    .line 1007
    move-result v4

    .line 1008
    const/16 v10, 0x11

    .line 1009
    .line 1010
    invoke-static {v5, v10}, Lio/flutter/view/f;->g(Lio/flutter/view/f;I)Z

    .line 1011
    .line 1012
    .line 1013
    move-result v10

    .line 1014
    if-nez v4, :cond_3d

    .line 1015
    .line 1016
    if-eqz v10, :cond_3c

    .line 1017
    .line 1018
    goto :goto_12

    .line 1019
    :cond_3c
    move v12, v8

    .line 1020
    goto :goto_13

    .line 1021
    :cond_3d
    :goto_12
    move v12, v2

    .line 1022
    :goto_13
    invoke-virtual {v3, v12}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCheckable(Z)V

    .line 1023
    .line 1024
    .line 1025
    if-eqz v4, :cond_3f

    .line 1026
    .line 1027
    const/4 v4, 0x2

    .line 1028
    invoke-static {v5, v4}, Lio/flutter/view/f;->g(Lio/flutter/view/f;I)Z

    .line 1029
    .line 1030
    .line 1031
    move-result v4

    .line 1032
    invoke-virtual {v3, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setChecked(Z)V

    .line 1033
    .line 1034
    .line 1035
    const/16 v4, 0x9

    .line 1036
    .line 1037
    invoke-static {v5, v4}, Lio/flutter/view/f;->g(Lio/flutter/view/f;I)Z

    .line 1038
    .line 1039
    .line 1040
    move-result v4

    .line 1041
    if-eqz v4, :cond_3e

    .line 1042
    .line 1043
    const-string v4, "android.widget.RadioButton"

    .line 1044
    .line 1045
    invoke-virtual {v3, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 1046
    .line 1047
    .line 1048
    goto :goto_14

    .line 1049
    :cond_3e
    const-string v4, "android.widget.CheckBox"

    .line 1050
    .line 1051
    invoke-virtual {v3, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 1052
    .line 1053
    .line 1054
    goto :goto_14

    .line 1055
    :cond_3f
    if-eqz v10, :cond_40

    .line 1056
    .line 1057
    const/16 v4, 0x12

    .line 1058
    .line 1059
    invoke-static {v5, v4}, Lio/flutter/view/f;->g(Lio/flutter/view/f;I)Z

    .line 1060
    .line 1061
    .line 1062
    move-result v4

    .line 1063
    invoke-virtual {v3, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setChecked(Z)V

    .line 1064
    .line 1065
    .line 1066
    const-string v4, "android.widget.Switch"

    .line 1067
    .line 1068
    invoke-virtual {v3, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 1069
    .line 1070
    .line 1071
    :cond_40
    :goto_14
    const/4 v4, 0x3

    .line 1072
    invoke-static {v5, v4}, Lio/flutter/view/f;->g(Lio/flutter/view/f;I)Z

    .line 1073
    .line 1074
    .line 1075
    move-result v10

    .line 1076
    invoke-virtual {v3, v10}, Landroid/view/accessibility/AccessibilityNodeInfo;->setSelected(Z)V

    .line 1077
    .line 1078
    .line 1079
    const/16 v10, 0x24

    .line 1080
    .line 1081
    if-lt v9, v10, :cond_43

    .line 1082
    .line 1083
    const/16 v10, 0x1b

    .line 1084
    .line 1085
    invoke-static {v5, v10}, Lio/flutter/view/f;->g(Lio/flutter/view/f;I)Z

    .line 1086
    .line 1087
    .line 1088
    move-result v10

    .line 1089
    if-eqz v10, :cond_43

    .line 1090
    .line 1091
    invoke-static {v5, v6}, Lio/flutter/view/f;->g(Lio/flutter/view/f;I)Z

    .line 1092
    .line 1093
    .line 1094
    move-result v10

    .line 1095
    if-eqz v10, :cond_41

    .line 1096
    .line 1097
    goto :goto_15

    .line 1098
    :cond_41
    move v4, v2

    .line 1099
    :goto_15
    invoke-virtual {v3, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setExpandedState(I)V

    .line 1100
    .line 1101
    .line 1102
    sget-object v4, Lio/flutter/view/d;->C:Lio/flutter/view/d;

    .line 1103
    .line 1104
    invoke-static {v5, v4}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 1105
    .line 1106
    .line 1107
    move-result v4

    .line 1108
    if-eqz v4, :cond_42

    .line 1109
    .line 1110
    const/high16 v4, 0x40000

    .line 1111
    .line 1112
    invoke-virtual {v3, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(I)V

    .line 1113
    .line 1114
    .line 1115
    :cond_42
    sget-object v4, Lio/flutter/view/d;->D:Lio/flutter/view/d;

    .line 1116
    .line 1117
    invoke-static {v5, v4}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 1118
    .line 1119
    .line 1120
    move-result v4

    .line 1121
    if-eqz v4, :cond_43

    .line 1122
    .line 1123
    const/high16 v4, 0x80000

    .line 1124
    .line 1125
    invoke-virtual {v3, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(I)V

    .line 1126
    .line 1127
    .line 1128
    :cond_43
    if-lt v9, v6, :cond_45

    .line 1129
    .line 1130
    invoke-static {v5}, Lio/flutter/view/f;->v(Lio/flutter/view/f;)I

    .line 1131
    .line 1132
    .line 1133
    move-result v4

    .line 1134
    if-lez v4, :cond_44

    .line 1135
    .line 1136
    goto :goto_16

    .line 1137
    :cond_44
    move v2, v8

    .line 1138
    :goto_16
    invoke-static {v3, v2}, LB/e;->A(Landroid/view/accessibility/AccessibilityNodeInfo;Z)V

    .line 1139
    .line 1140
    .line 1141
    :cond_45
    iget-object v2, v0, Lio/flutter/view/g;->i:Lio/flutter/view/f;

    .line 1142
    .line 1143
    if-eqz v2, :cond_46

    .line 1144
    .line 1145
    invoke-static {v2}, Lio/flutter/view/f;->a(Lio/flutter/view/f;)I

    .line 1146
    .line 1147
    .line 1148
    move-result v2

    .line 1149
    if-ne v2, v1, :cond_46

    .line 1150
    .line 1151
    const/16 v1, 0x80

    .line 1152
    .line 1153
    invoke-virtual {v3, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(I)V

    .line 1154
    .line 1155
    .line 1156
    goto :goto_17

    .line 1157
    :cond_46
    const/16 v1, 0x40

    .line 1158
    .line 1159
    invoke-virtual {v3, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(I)V

    .line 1160
    .line 1161
    .line 1162
    :goto_17
    invoke-static {v5}, Lio/flutter/view/f;->w(Lio/flutter/view/f;)Ljava/util/ArrayList;

    .line 1163
    .line 1164
    .line 1165
    move-result-object v1

    .line 1166
    if-eqz v1, :cond_47

    .line 1167
    .line 1168
    invoke-static {v5}, Lio/flutter/view/f;->w(Lio/flutter/view/f;)Ljava/util/ArrayList;

    .line 1169
    .line 1170
    .line 1171
    move-result-object v1

    .line 1172
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 1173
    .line 1174
    .line 1175
    move-result-object v1

    .line 1176
    :goto_18
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1177
    .line 1178
    .line 1179
    move-result v2

    .line 1180
    if-eqz v2, :cond_47

    .line 1181
    .line 1182
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1183
    .line 1184
    .line 1185
    move-result-object v2

    .line 1186
    check-cast v2, Lio/flutter/view/e;

    .line 1187
    .line 1188
    new-instance v4, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 1189
    .line 1190
    invoke-static {v2}, Lio/flutter/view/e;->b(Lio/flutter/view/e;)I

    .line 1191
    .line 1192
    .line 1193
    move-result v6

    .line 1194
    invoke-static {v2}, Lio/flutter/view/e;->c(Lio/flutter/view/e;)Ljava/lang/String;

    .line 1195
    .line 1196
    .line 1197
    move-result-object v2

    .line 1198
    invoke-direct {v4, v6, v2}, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;-><init>(ILjava/lang/CharSequence;)V

    .line 1199
    .line 1200
    .line 1201
    invoke-virtual {v3, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;)V

    .line 1202
    .line 1203
    .line 1204
    goto :goto_18

    .line 1205
    :cond_47
    invoke-static {v5}, Lio/flutter/view/f;->x(Lio/flutter/view/f;)Ljava/util/ArrayList;

    .line 1206
    .line 1207
    .line 1208
    move-result-object v1

    .line 1209
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 1210
    .line 1211
    .line 1212
    move-result-object v1

    .line 1213
    :goto_19
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1214
    .line 1215
    .line 1216
    move-result v2

    .line 1217
    if-eqz v2, :cond_4a

    .line 1218
    .line 1219
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1220
    .line 1221
    .line 1222
    move-result-object v2

    .line 1223
    check-cast v2, Lio/flutter/view/f;

    .line 1224
    .line 1225
    const/16 v4, 0xe

    .line 1226
    .line 1227
    invoke-static {v2, v4}, Lio/flutter/view/f;->g(Lio/flutter/view/f;I)Z

    .line 1228
    .line 1229
    .line 1230
    move-result v4

    .line 1231
    if-eqz v4, :cond_48

    .line 1232
    .line 1233
    goto :goto_19

    .line 1234
    :cond_48
    invoke-static {v2}, Lio/flutter/view/f;->c(Lio/flutter/view/f;)I

    .line 1235
    .line 1236
    .line 1237
    move-result v4

    .line 1238
    const/4 v5, -0x1

    .line 1239
    if-eq v4, v5, :cond_49

    .line 1240
    .line 1241
    invoke-static {v2}, Lio/flutter/view/f;->c(Lio/flutter/view/f;)I

    .line 1242
    .line 1243
    .line 1244
    move-result v4

    .line 1245
    invoke-interface {v11, v4}, Lio/flutter/plugin/platform/j;->n(I)Landroid/view/View;

    .line 1246
    .line 1247
    .line 1248
    move-result-object v4

    .line 1249
    invoke-static {v2}, Lio/flutter/view/f;->c(Lio/flutter/view/f;)I

    .line 1250
    .line 1251
    .line 1252
    move-result v6

    .line 1253
    invoke-interface {v11, v6}, Lio/flutter/plugin/platform/j;->k(I)Z

    .line 1254
    .line 1255
    .line 1256
    move-result v6

    .line 1257
    if-nez v6, :cond_49

    .line 1258
    .line 1259
    invoke-virtual {v4, v8}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 1260
    .line 1261
    .line 1262
    invoke-virtual {v3, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->addChild(Landroid/view/View;)V

    .line 1263
    .line 1264
    .line 1265
    goto :goto_19

    .line 1266
    :cond_49
    invoke-static {v2}, Lio/flutter/view/f;->a(Lio/flutter/view/f;)I

    .line 1267
    .line 1268
    .line 1269
    move-result v2

    .line 1270
    invoke-virtual {v3, v7, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->addChild(Landroid/view/View;I)V

    .line 1271
    .line 1272
    .line 1273
    goto :goto_19

    .line 1274
    :cond_4a
    return-object v3
.end method

.method public final e(II)Landroid/view/accessibility/AccessibilityEvent;
    .locals 2

    .line 1
    invoke-static {p2}, Landroid/view/accessibility/AccessibilityEvent;->obtain(I)Landroid/view/accessibility/AccessibilityEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    iget-object v0, p0, Lio/flutter/view/g;->a:Landroid/view/View;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {p2, v1}, Landroid/view/accessibility/AccessibilityEvent;->setPackageName(Ljava/lang/CharSequence;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p2, v0, p1}, Landroid/view/accessibility/AccessibilityRecord;->setSource(Landroid/view/View;I)V

    .line 19
    .line 20
    .line 21
    return-object p2
.end method

.method public final f(Landroid/view/MotionEvent;Z)Z
    .locals 13

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x4

    .line 4
    const/4 v3, 0x1

    .line 5
    iget-object v4, p0, Lio/flutter/view/g;->c:Landroid/view/accessibility/AccessibilityManager;

    .line 6
    .line 7
    invoke-virtual {v4}, Landroid/view/accessibility/AccessibilityManager;->isTouchExplorationEnabled()Z

    .line 8
    .line 9
    .line 10
    move-result v4

    .line 11
    const/4 v5, 0x0

    .line 12
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object v6

    .line 16
    if-nez v4, :cond_0

    .line 17
    .line 18
    return v5

    .line 19
    :cond_0
    iget-object v4, p0, Lio/flutter/view/g;->g:Ljava/util/HashMap;

    .line 20
    .line 21
    invoke-virtual {v4}, Ljava/util/HashMap;->isEmpty()Z

    .line 22
    .line 23
    .line 24
    move-result v7

    .line 25
    if-eqz v7, :cond_1

    .line 26
    .line 27
    return v5

    .line 28
    :cond_1
    invoke-virtual {v4, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v7

    .line 32
    check-cast v7, Lio/flutter/view/f;

    .line 33
    .line 34
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 35
    .line 36
    .line 37
    move-result v8

    .line 38
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 39
    .line 40
    .line 41
    move-result v9

    .line 42
    const/4 v10, 0x0

    .line 43
    const/high16 v11, 0x3f800000    # 1.0f

    .line 44
    .line 45
    new-array v12, v2, [F

    .line 46
    .line 47
    aput v8, v12, v5

    .line 48
    .line 49
    aput v9, v12, v3

    .line 50
    .line 51
    aput v10, v12, v1

    .line 52
    .line 53
    aput v11, v12, v0

    .line 54
    .line 55
    invoke-virtual {v7, v12, p2}, Lio/flutter/view/f;->E([FZ)Lio/flutter/view/f;

    .line 56
    .line 57
    .line 58
    move-result-object v7

    .line 59
    if-eqz v7, :cond_3

    .line 60
    .line 61
    iget v8, v7, Lio/flutter/view/f;->i:I

    .line 62
    .line 63
    const/4 v9, -0x1

    .line 64
    if-eq v8, v9, :cond_3

    .line 65
    .line 66
    if-eqz p2, :cond_2

    .line 67
    .line 68
    return v5

    .line 69
    :cond_2
    iget p2, v7, Lio/flutter/view/f;->b:I

    .line 70
    .line 71
    iget-object v0, p0, Lio/flutter/view/g;->d:Lio/flutter/view/AccessibilityViewEmbedder;

    .line 72
    .line 73
    invoke-virtual {v0, p2, p1}, Lio/flutter/view/AccessibilityViewEmbedder;->onAccessibilityHoverEvent(ILandroid/view/MotionEvent;)Z

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    return p1

    .line 78
    :cond_3
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 79
    .line 80
    .line 81
    move-result v7

    .line 82
    const/16 v8, 0x9

    .line 83
    .line 84
    const/16 v9, 0x100

    .line 85
    .line 86
    if-eq v7, v8, :cond_6

    .line 87
    .line 88
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 89
    .line 90
    .line 91
    move-result v7

    .line 92
    const/4 v8, 0x7

    .line 93
    if-ne v7, v8, :cond_4

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_4
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 97
    .line 98
    .line 99
    move-result p2

    .line 100
    const/16 v0, 0xa

    .line 101
    .line 102
    if-ne p2, v0, :cond_5

    .line 103
    .line 104
    iget-object p1, p0, Lio/flutter/view/g;->p:Lio/flutter/view/f;

    .line 105
    .line 106
    if-eqz p1, :cond_a

    .line 107
    .line 108
    iget p1, p1, Lio/flutter/view/f;->b:I

    .line 109
    .line 110
    invoke-virtual {p0, p1, v9}, Lio/flutter/view/g;->h(II)V

    .line 111
    .line 112
    .line 113
    const/4 p1, 0x0

    .line 114
    iput-object p1, p0, Lio/flutter/view/g;->p:Lio/flutter/view/f;

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_5
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    return v5

    .line 121
    :cond_6
    :goto_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 122
    .line 123
    .line 124
    move-result v7

    .line 125
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 126
    .line 127
    .line 128
    move-result p1

    .line 129
    invoke-virtual {v4}, Ljava/util/HashMap;->isEmpty()Z

    .line 130
    .line 131
    .line 132
    move-result v8

    .line 133
    if-eqz v8, :cond_7

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_7
    invoke-virtual {v4, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v4

    .line 140
    check-cast v4, Lio/flutter/view/f;

    .line 141
    .line 142
    new-array v2, v2, [F

    .line 143
    .line 144
    aput v7, v2, v5

    .line 145
    .line 146
    aput p1, v2, v3

    .line 147
    .line 148
    aput v10, v2, v1

    .line 149
    .line 150
    aput v11, v2, v0

    .line 151
    .line 152
    invoke-virtual {v4, v2, p2}, Lio/flutter/view/f;->E([FZ)Lio/flutter/view/f;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    iget-object p2, p0, Lio/flutter/view/g;->p:Lio/flutter/view/f;

    .line 157
    .line 158
    if-eq p1, p2, :cond_a

    .line 159
    .line 160
    if-eqz p1, :cond_8

    .line 161
    .line 162
    iget p2, p1, Lio/flutter/view/f;->b:I

    .line 163
    .line 164
    const/16 v0, 0x80

    .line 165
    .line 166
    invoke-virtual {p0, p2, v0}, Lio/flutter/view/g;->h(II)V

    .line 167
    .line 168
    .line 169
    :cond_8
    iget-object p2, p0, Lio/flutter/view/g;->p:Lio/flutter/view/f;

    .line 170
    .line 171
    if-eqz p2, :cond_9

    .line 172
    .line 173
    iget p2, p2, Lio/flutter/view/f;->b:I

    .line 174
    .line 175
    invoke-virtual {p0, p2, v9}, Lio/flutter/view/g;->h(II)V

    .line 176
    .line 177
    .line 178
    :cond_9
    iput-object p1, p0, Lio/flutter/view/g;->p:Lio/flutter/view/f;

    .line 179
    .line 180
    :cond_a
    :goto_1
    return v3
.end method

.method public final findFocus(I)Landroid/view/accessibility/AccessibilityNodeInfo;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p1, v0, :cond_0

    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p1, v0, :cond_2

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object p1, p0, Lio/flutter/view/g;->n:Lio/flutter/view/f;

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    iget p1, p1, Lio/flutter/view/f;->b:I

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lio/flutter/view/g;->createAccessibilityNodeInfo(I)Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1

    .line 19
    :cond_1
    iget-object p1, p0, Lio/flutter/view/g;->k:Ljava/lang/Integer;

    .line 20
    .line 21
    if-eqz p1, :cond_2

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    invoke-virtual {p0, p1}, Lio/flutter/view/g;->createAccessibilityNodeInfo(I)Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    return-object p1

    .line 32
    :cond_2
    iget-object p1, p0, Lio/flutter/view/g;->i:Lio/flutter/view/f;

    .line 33
    .line 34
    if-eqz p1, :cond_3

    .line 35
    .line 36
    iget p1, p1, Lio/flutter/view/f;->b:I

    .line 37
    .line 38
    invoke-virtual {p0, p1}, Lio/flutter/view/g;->createAccessibilityNodeInfo(I)Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    return-object p1

    .line 43
    :cond_3
    iget-object p1, p0, Lio/flutter/view/g;->j:Ljava/lang/Integer;

    .line 44
    .line 45
    if-eqz p1, :cond_4

    .line 46
    .line 47
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    invoke-virtual {p0, p1}, Lio/flutter/view/g;->createAccessibilityNodeInfo(I)Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    return-object p1

    .line 56
    :cond_4
    :goto_0
    const/4 p1, 0x0

    .line 57
    return-object p1
.end method

.method public final g(Lio/flutter/view/f;ILandroid/os/Bundle;Z)Z
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    const-string v4, "ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT"

    .line 10
    .line 11
    invoke-virtual {v3, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    const-string v5, "ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN"

    .line 16
    .line 17
    invoke-virtual {v3, v5}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    iget v5, v1, Lio/flutter/view/f;->g:I

    .line 22
    .line 23
    iget v6, v1, Lio/flutter/view/f;->h:I

    .line 24
    .line 25
    const/16 v7, 0x10

    .line 26
    .line 27
    const/16 v8, 0x8

    .line 28
    .line 29
    const/4 v9, 0x4

    .line 30
    const/4 v10, 0x0

    .line 31
    const/4 v11, 0x2

    .line 32
    const/4 v12, 0x1

    .line 33
    if-ltz v6, :cond_d

    .line 34
    .line 35
    if-gez v5, :cond_0

    .line 36
    .line 37
    goto/16 :goto_1

    .line 38
    .line 39
    :cond_0
    if-eq v4, v12, :cond_a

    .line 40
    .line 41
    if-eq v4, v11, :cond_7

    .line 42
    .line 43
    if-eq v4, v9, :cond_3

    .line 44
    .line 45
    if-eq v4, v8, :cond_1

    .line 46
    .line 47
    if-eq v4, v7, :cond_1

    .line 48
    .line 49
    goto/16 :goto_0

    .line 50
    .line 51
    :cond_1
    if-eqz p4, :cond_2

    .line 52
    .line 53
    iget-object v13, v1, Lio/flutter/view/f;->r:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    .line 56
    .line 57
    .line 58
    move-result v13

    .line 59
    iput v13, v1, Lio/flutter/view/f;->h:I

    .line 60
    .line 61
    goto/16 :goto_0

    .line 62
    .line 63
    :cond_2
    iput v10, v1, Lio/flutter/view/f;->h:I

    .line 64
    .line 65
    goto/16 :goto_0

    .line 66
    .line 67
    :cond_3
    if-eqz p4, :cond_5

    .line 68
    .line 69
    iget-object v13, v1, Lio/flutter/view/f;->r:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    .line 72
    .line 73
    .line 74
    move-result v13

    .line 75
    if-ge v6, v13, :cond_5

    .line 76
    .line 77
    const-string v13, "(?!^)(\\n)"

    .line 78
    .line 79
    invoke-static {v13}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 80
    .line 81
    .line 82
    move-result-object v13

    .line 83
    iget-object v14, v1, Lio/flutter/view/f;->r:Ljava/lang/String;

    .line 84
    .line 85
    iget v15, v1, Lio/flutter/view/f;->h:I

    .line 86
    .line 87
    invoke-virtual {v14, v15}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v14

    .line 91
    invoke-virtual {v13, v14}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 92
    .line 93
    .line 94
    move-result-object v13

    .line 95
    invoke-virtual {v13}, Ljava/util/regex/Matcher;->find()Z

    .line 96
    .line 97
    .line 98
    move-result v14

    .line 99
    if-eqz v14, :cond_4

    .line 100
    .line 101
    invoke-virtual {v13, v12}, Ljava/util/regex/Matcher;->start(I)I

    .line 102
    .line 103
    .line 104
    move-result v13

    .line 105
    iget v14, v1, Lio/flutter/view/f;->h:I

    .line 106
    .line 107
    add-int/2addr v14, v13

    .line 108
    iput v14, v1, Lio/flutter/view/f;->h:I

    .line 109
    .line 110
    goto/16 :goto_0

    .line 111
    .line 112
    :cond_4
    iget-object v13, v1, Lio/flutter/view/f;->r:Ljava/lang/String;

    .line 113
    .line 114
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    .line 115
    .line 116
    .line 117
    move-result v13

    .line 118
    iput v13, v1, Lio/flutter/view/f;->h:I

    .line 119
    .line 120
    goto/16 :goto_0

    .line 121
    .line 122
    :cond_5
    if-nez p4, :cond_c

    .line 123
    .line 124
    iget v13, v1, Lio/flutter/view/f;->h:I

    .line 125
    .line 126
    if-lez v13, :cond_c

    .line 127
    .line 128
    const-string v13, "(?s:.*)(\\n)"

    .line 129
    .line 130
    invoke-static {v13}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 131
    .line 132
    .line 133
    move-result-object v13

    .line 134
    iget-object v14, v1, Lio/flutter/view/f;->r:Ljava/lang/String;

    .line 135
    .line 136
    iget v15, v1, Lio/flutter/view/f;->h:I

    .line 137
    .line 138
    invoke-virtual {v14, v10, v15}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v14

    .line 142
    invoke-virtual {v13, v14}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 143
    .line 144
    .line 145
    move-result-object v13

    .line 146
    invoke-virtual {v13}, Ljava/util/regex/Matcher;->find()Z

    .line 147
    .line 148
    .line 149
    move-result v14

    .line 150
    if-eqz v14, :cond_6

    .line 151
    .line 152
    invoke-virtual {v13, v12}, Ljava/util/regex/Matcher;->start(I)I

    .line 153
    .line 154
    .line 155
    move-result v13

    .line 156
    iput v13, v1, Lio/flutter/view/f;->h:I

    .line 157
    .line 158
    goto/16 :goto_0

    .line 159
    .line 160
    :cond_6
    iput v10, v1, Lio/flutter/view/f;->h:I

    .line 161
    .line 162
    goto/16 :goto_0

    .line 163
    .line 164
    :cond_7
    if-eqz p4, :cond_9

    .line 165
    .line 166
    iget-object v13, v1, Lio/flutter/view/f;->r:Ljava/lang/String;

    .line 167
    .line 168
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    .line 169
    .line 170
    .line 171
    move-result v13

    .line 172
    if-ge v6, v13, :cond_9

    .line 173
    .line 174
    const-string v13, "\\p{L}(\\b)"

    .line 175
    .line 176
    invoke-static {v13}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 177
    .line 178
    .line 179
    move-result-object v13

    .line 180
    iget-object v14, v1, Lio/flutter/view/f;->r:Ljava/lang/String;

    .line 181
    .line 182
    iget v15, v1, Lio/flutter/view/f;->h:I

    .line 183
    .line 184
    invoke-virtual {v14, v15}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v14

    .line 188
    invoke-virtual {v13, v14}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 189
    .line 190
    .line 191
    move-result-object v13

    .line 192
    invoke-virtual {v13}, Ljava/util/regex/Matcher;->find()Z

    .line 193
    .line 194
    .line 195
    invoke-virtual {v13}, Ljava/util/regex/Matcher;->find()Z

    .line 196
    .line 197
    .line 198
    move-result v14

    .line 199
    if-eqz v14, :cond_8

    .line 200
    .line 201
    invoke-virtual {v13, v12}, Ljava/util/regex/Matcher;->start(I)I

    .line 202
    .line 203
    .line 204
    move-result v13

    .line 205
    iget v14, v1, Lio/flutter/view/f;->h:I

    .line 206
    .line 207
    add-int/2addr v14, v13

    .line 208
    iput v14, v1, Lio/flutter/view/f;->h:I

    .line 209
    .line 210
    goto :goto_0

    .line 211
    :cond_8
    iget-object v13, v1, Lio/flutter/view/f;->r:Ljava/lang/String;

    .line 212
    .line 213
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    .line 214
    .line 215
    .line 216
    move-result v13

    .line 217
    iput v13, v1, Lio/flutter/view/f;->h:I

    .line 218
    .line 219
    goto :goto_0

    .line 220
    :cond_9
    if-nez p4, :cond_c

    .line 221
    .line 222
    iget v13, v1, Lio/flutter/view/f;->h:I

    .line 223
    .line 224
    if-lez v13, :cond_c

    .line 225
    .line 226
    const-string v13, "(?s:.*)(\\b)\\p{L}"

    .line 227
    .line 228
    invoke-static {v13}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 229
    .line 230
    .line 231
    move-result-object v13

    .line 232
    iget-object v14, v1, Lio/flutter/view/f;->r:Ljava/lang/String;

    .line 233
    .line 234
    iget v15, v1, Lio/flutter/view/f;->h:I

    .line 235
    .line 236
    invoke-virtual {v14, v10, v15}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v14

    .line 240
    invoke-virtual {v13, v14}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 241
    .line 242
    .line 243
    move-result-object v13

    .line 244
    invoke-virtual {v13}, Ljava/util/regex/Matcher;->find()Z

    .line 245
    .line 246
    .line 247
    move-result v14

    .line 248
    if-eqz v14, :cond_c

    .line 249
    .line 250
    invoke-virtual {v13, v12}, Ljava/util/regex/Matcher;->start(I)I

    .line 251
    .line 252
    .line 253
    move-result v13

    .line 254
    iput v13, v1, Lio/flutter/view/f;->h:I

    .line 255
    .line 256
    goto :goto_0

    .line 257
    :cond_a
    if-eqz p4, :cond_b

    .line 258
    .line 259
    iget-object v13, v1, Lio/flutter/view/f;->r:Ljava/lang/String;

    .line 260
    .line 261
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    .line 262
    .line 263
    .line 264
    move-result v13

    .line 265
    if-ge v6, v13, :cond_b

    .line 266
    .line 267
    iget v13, v1, Lio/flutter/view/f;->h:I

    .line 268
    .line 269
    add-int/2addr v13, v12

    .line 270
    iput v13, v1, Lio/flutter/view/f;->h:I

    .line 271
    .line 272
    goto :goto_0

    .line 273
    :cond_b
    if-nez p4, :cond_c

    .line 274
    .line 275
    iget v13, v1, Lio/flutter/view/f;->h:I

    .line 276
    .line 277
    if-lez v13, :cond_c

    .line 278
    .line 279
    sub-int/2addr v13, v12

    .line 280
    iput v13, v1, Lio/flutter/view/f;->h:I

    .line 281
    .line 282
    :cond_c
    :goto_0
    if-nez v3, :cond_d

    .line 283
    .line 284
    iget v13, v1, Lio/flutter/view/f;->h:I

    .line 285
    .line 286
    iput v13, v1, Lio/flutter/view/f;->g:I

    .line 287
    .line 288
    :cond_d
    :goto_1
    iget v13, v1, Lio/flutter/view/f;->g:I

    .line 289
    .line 290
    if-ne v5, v13, :cond_e

    .line 291
    .line 292
    iget v5, v1, Lio/flutter/view/f;->h:I

    .line 293
    .line 294
    if-eq v6, v5, :cond_10

    .line 295
    .line 296
    :cond_e
    iget-object v5, v1, Lio/flutter/view/f;->r:Ljava/lang/String;

    .line 297
    .line 298
    if-eqz v5, :cond_f

    .line 299
    .line 300
    goto :goto_2

    .line 301
    :cond_f
    const-string v5, ""

    .line 302
    .line 303
    :goto_2
    iget v6, v1, Lio/flutter/view/f;->b:I

    .line 304
    .line 305
    const/16 v13, 0x2000

    .line 306
    .line 307
    invoke-virtual {v0, v6, v13}, Lio/flutter/view/g;->e(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 308
    .line 309
    .line 310
    move-result-object v6

    .line 311
    invoke-virtual {v6}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 312
    .line 313
    .line 314
    move-result-object v13

    .line 315
    invoke-interface {v13, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    iget v13, v1, Lio/flutter/view/f;->g:I

    .line 319
    .line 320
    invoke-virtual {v6, v13}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    .line 321
    .line 322
    .line 323
    iget v13, v1, Lio/flutter/view/f;->h:I

    .line 324
    .line 325
    invoke-virtual {v6, v13}, Landroid/view/accessibility/AccessibilityRecord;->setToIndex(I)V

    .line 326
    .line 327
    .line 328
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 329
    .line 330
    .line 331
    move-result v5

    .line 332
    invoke-virtual {v6, v5}, Landroid/view/accessibility/AccessibilityRecord;->setItemCount(I)V

    .line 333
    .line 334
    .line 335
    invoke-virtual {v0, v6}, Lio/flutter/view/g;->i(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 336
    .line 337
    .line 338
    :cond_10
    iget-object v5, v0, Lio/flutter/view/g;->b:LC0/d;

    .line 339
    .line 340
    if-eq v4, v12, :cond_14

    .line 341
    .line 342
    if-eq v4, v11, :cond_12

    .line 343
    .line 344
    if-eq v4, v9, :cond_11

    .line 345
    .line 346
    if-eq v4, v8, :cond_11

    .line 347
    .line 348
    if-eq v4, v7, :cond_11

    .line 349
    .line 350
    goto :goto_3

    .line 351
    :cond_11
    return v12

    .line 352
    :cond_12
    if-eqz p4, :cond_13

    .line 353
    .line 354
    sget-object v4, Lio/flutter/view/d;->z:Lio/flutter/view/d;

    .line 355
    .line 356
    invoke-static {v1, v4}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 357
    .line 358
    .line 359
    move-result v6

    .line 360
    if-eqz v6, :cond_13

    .line 361
    .line 362
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 363
    .line 364
    .line 365
    move-result-object v1

    .line 366
    invoke-virtual {v5, v2, v4, v1}, LC0/d;->n(ILio/flutter/view/d;Ljava/io/Serializable;)V

    .line 367
    .line 368
    .line 369
    return v12

    .line 370
    :cond_13
    if-nez p4, :cond_16

    .line 371
    .line 372
    sget-object v4, Lio/flutter/view/d;->A:Lio/flutter/view/d;

    .line 373
    .line 374
    invoke-static {v1, v4}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 375
    .line 376
    .line 377
    move-result v1

    .line 378
    if-eqz v1, :cond_16

    .line 379
    .line 380
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 381
    .line 382
    .line 383
    move-result-object v1

    .line 384
    invoke-virtual {v5, v2, v4, v1}, LC0/d;->n(ILio/flutter/view/d;Ljava/io/Serializable;)V

    .line 385
    .line 386
    .line 387
    return v12

    .line 388
    :cond_14
    if-eqz p4, :cond_15

    .line 389
    .line 390
    sget-object v4, Lio/flutter/view/d;->p:Lio/flutter/view/d;

    .line 391
    .line 392
    invoke-static {v1, v4}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 393
    .line 394
    .line 395
    move-result v6

    .line 396
    if-eqz v6, :cond_15

    .line 397
    .line 398
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 399
    .line 400
    .line 401
    move-result-object v1

    .line 402
    invoke-virtual {v5, v2, v4, v1}, LC0/d;->n(ILio/flutter/view/d;Ljava/io/Serializable;)V

    .line 403
    .line 404
    .line 405
    return v12

    .line 406
    :cond_15
    if-nez p4, :cond_16

    .line 407
    .line 408
    sget-object v4, Lio/flutter/view/d;->q:Lio/flutter/view/d;

    .line 409
    .line 410
    invoke-static {v1, v4}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 411
    .line 412
    .line 413
    move-result v1

    .line 414
    if-eqz v1, :cond_16

    .line 415
    .line 416
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 417
    .line 418
    .line 419
    move-result-object v1

    .line 420
    invoke-virtual {v5, v2, v4, v1}, LC0/d;->n(ILio/flutter/view/d;Ljava/io/Serializable;)V

    .line 421
    .line 422
    .line 423
    return v12

    .line 424
    :cond_16
    :goto_3
    return v10
.end method

.method public final h(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/flutter/view/g;->c:Landroid/view/accessibility/AccessibilityManager;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {p0, p1, p2}, Lio/flutter/view/g;->e(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, p1}, Lio/flutter/view/g;->i(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final i(Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lio/flutter/view/g;->c:Landroid/view/accessibility/AccessibilityManager;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lio/flutter/view/g;->a:Landroid/view/View;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-interface {v1, v0, p1}, Landroid/view/ViewParent;->requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final j(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lio/flutter/view/g;->t:Z

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput-boolean p1, p0, Lio/flutter/view/g;->t:Z

    .line 7
    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    iget p1, p0, Lio/flutter/view/g;->l:I

    .line 11
    .line 12
    or-int/lit8 p1, p1, 0x1

    .line 13
    .line 14
    iput p1, p0, Lio/flutter/view/g;->l:I

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    iget p1, p0, Lio/flutter/view/g;->l:I

    .line 18
    .line 19
    and-int/lit8 p1, p1, -0x2

    .line 20
    .line 21
    iput p1, p0, Lio/flutter/view/g;->l:I

    .line 22
    .line 23
    :goto_0
    iget p1, p0, Lio/flutter/view/g;->l:I

    .line 24
    .line 25
    iget-object v0, p0, Lio/flutter/view/g;->b:LC0/d;

    .line 26
    .line 27
    iget-object v0, v0, LC0/d;->g:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v0, Lio/flutter/embedding/engine/FlutterJNI;

    .line 30
    .line 31
    invoke-virtual {v0, p1}, Lio/flutter/embedding/engine/FlutterJNI;->setAccessibilityFeatures(I)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final k(Lio/flutter/view/f;)Z
    .locals 2

    .line 1
    iget v0, p1, Lio/flutter/view/f;->j:I

    .line 2
    .line 3
    if-lez v0, :cond_6

    .line 4
    .line 5
    iget-object v0, p0, Lio/flutter/view/g;->i:Lio/flutter/view/f;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    iget-object v0, v0, Lio/flutter/view/f;->R:Lio/flutter/view/f;

    .line 11
    .line 12
    :goto_0
    if-eqz v0, :cond_1

    .line 13
    .line 14
    if-ne v0, p1, :cond_0

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_0
    iget-object v0, v0, Lio/flutter/view/f;->R:Lio/flutter/view/f;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    move-object v0, v1

    .line 21
    :goto_1
    if-eqz v0, :cond_2

    .line 22
    .line 23
    goto :goto_4

    .line 24
    :cond_2
    iget-object p1, p0, Lio/flutter/view/g;->i:Lio/flutter/view/f;

    .line 25
    .line 26
    if-eqz p1, :cond_5

    .line 27
    .line 28
    iget-object p1, p1, Lio/flutter/view/f;->R:Lio/flutter/view/f;

    .line 29
    .line 30
    :goto_2
    if-eqz p1, :cond_4

    .line 31
    .line 32
    const/16 v0, 0x13

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Lio/flutter/view/f;->D(I)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    move-object v1, p1

    .line 41
    goto :goto_3

    .line 42
    :cond_3
    iget-object p1, p1, Lio/flutter/view/f;->R:Lio/flutter/view/f;

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_4
    :goto_3
    if-eqz v1, :cond_5

    .line 46
    .line 47
    goto :goto_5

    .line 48
    :cond_5
    :goto_4
    const/4 p1, 0x1

    .line 49
    goto :goto_6

    .line 50
    :cond_6
    :goto_5
    const/4 p1, 0x0

    .line 51
    :goto_6
    return p1
.end method

.method public final performAction(IILandroid/os/Bundle;)Z
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    const/high16 v1, 0x10000

    .line 3
    .line 4
    if-lt p1, v1, :cond_1

    .line 5
    .line 6
    iget-object v1, p0, Lio/flutter/view/g;->d:Lio/flutter/view/AccessibilityViewEmbedder;

    .line 7
    .line 8
    invoke-virtual {v1, p1, p2, p3}, Lio/flutter/view/AccessibilityViewEmbedder;->performAction(IILandroid/os/Bundle;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/16 p3, 0x80

    .line 15
    .line 16
    if-ne p2, p3, :cond_0

    .line 17
    .line 18
    iput-object v0, p0, Lio/flutter/view/g;->j:Ljava/lang/Integer;

    .line 19
    .line 20
    :cond_0
    return p1

    .line 21
    :cond_1
    iget-object v2, p0, Lio/flutter/view/g;->g:Ljava/util/HashMap;

    .line 22
    .line 23
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    check-cast v3, Lio/flutter/view/f;

    .line 32
    .line 33
    const/4 v4, 0x0

    .line 34
    if-nez v3, :cond_2

    .line 35
    .line 36
    return v4

    .line 37
    :cond_2
    sget-object v5, Lio/flutter/view/d;->m:Lio/flutter/view/d;

    .line 38
    .line 39
    sget-object v6, Lio/flutter/view/d;->n:Lio/flutter/view/d;

    .line 40
    .line 41
    const/4 v7, 0x4

    .line 42
    const/4 v8, 0x1

    .line 43
    iget-object v9, p0, Lio/flutter/view/g;->b:LC0/d;

    .line 44
    .line 45
    sparse-switch p2, :sswitch_data_0

    .line 46
    .line 47
    .line 48
    const p3, 0xff00001

    .line 49
    .line 50
    .line 51
    sub-int/2addr p2, p3

    .line 52
    iget-object p3, p0, Lio/flutter/view/g;->h:Ljava/util/HashMap;

    .line 53
    .line 54
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    invoke-virtual {p3, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    check-cast p2, Lio/flutter/view/e;

    .line 63
    .line 64
    if-eqz p2, :cond_3

    .line 65
    .line 66
    sget-object p3, Lio/flutter/view/d;->x:Lio/flutter/view/d;

    .line 67
    .line 68
    iget p2, p2, Lio/flutter/view/e;->b:I

    .line 69
    .line 70
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    invoke-virtual {v9, p1, p3, p2}, LC0/d;->n(ILio/flutter/view/d;Ljava/io/Serializable;)V

    .line 75
    .line 76
    .line 77
    return v8

    .line 78
    :cond_3
    return v4

    .line 79
    :sswitch_0
    sget-object p2, Lio/flutter/view/d;->o:Lio/flutter/view/d;

    .line 80
    .line 81
    invoke-virtual {v9, p1, p2}, LC0/d;->m(ILio/flutter/view/d;)V

    .line 82
    .line 83
    .line 84
    return v8

    .line 85
    :sswitch_1
    if-eqz p3, :cond_4

    .line 86
    .line 87
    const-string p2, "ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE"

    .line 88
    .line 89
    invoke-virtual {p3, p2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    if-eqz v1, :cond_4

    .line 94
    .line 95
    invoke-virtual {p3, p2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    goto :goto_0

    .line 100
    :cond_4
    const-string p2, ""

    .line 101
    .line 102
    :goto_0
    sget-object p3, Lio/flutter/view/d;->B:Lio/flutter/view/d;

    .line 103
    .line 104
    invoke-virtual {v9, p1, p3, p2}, LC0/d;->n(ILio/flutter/view/d;Ljava/io/Serializable;)V

    .line 105
    .line 106
    .line 107
    iput-object p2, v3, Lio/flutter/view/f;->r:Ljava/lang/String;

    .line 108
    .line 109
    iput-object v0, v3, Lio/flutter/view/f;->s:Ljava/util/ArrayList;

    .line 110
    .line 111
    return v8

    .line 112
    :sswitch_2
    sget-object p2, Lio/flutter/view/d;->y:Lio/flutter/view/d;

    .line 113
    .line 114
    invoke-virtual {v9, p1, p2}, LC0/d;->m(ILio/flutter/view/d;)V

    .line 115
    .line 116
    .line 117
    return v8

    .line 118
    :sswitch_3
    sget-object p2, Lio/flutter/view/d;->D:Lio/flutter/view/d;

    .line 119
    .line 120
    invoke-virtual {v9, p1, p2}, LC0/d;->m(ILio/flutter/view/d;)V

    .line 121
    .line 122
    .line 123
    return v8

    .line 124
    :sswitch_4
    sget-object p2, Lio/flutter/view/d;->C:Lio/flutter/view/d;

    .line 125
    .line 126
    invoke-virtual {v9, p1, p2}, LC0/d;->m(ILio/flutter/view/d;)V

    .line 127
    .line 128
    .line 129
    return v8

    .line 130
    :sswitch_5
    new-instance p2, Ljava/util/HashMap;

    .line 131
    .line 132
    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    .line 133
    .line 134
    .line 135
    const-string v0, "extent"

    .line 136
    .line 137
    const-string v1, "base"

    .line 138
    .line 139
    if-eqz p3, :cond_5

    .line 140
    .line 141
    const-string v4, "ACTION_ARGUMENT_SELECTION_START_INT"

    .line 142
    .line 143
    invoke-virtual {p3, v4}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 144
    .line 145
    .line 146
    move-result v5

    .line 147
    if-eqz v5, :cond_5

    .line 148
    .line 149
    const-string v5, "ACTION_ARGUMENT_SELECTION_END_INT"

    .line 150
    .line 151
    invoke-virtual {p3, v5}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 152
    .line 153
    .line 154
    move-result v6

    .line 155
    if-eqz v6, :cond_5

    .line 156
    .line 157
    invoke-virtual {p3, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 158
    .line 159
    .line 160
    move-result v3

    .line 161
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    invoke-virtual {p2, v1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    invoke-virtual {p3, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 169
    .line 170
    .line 171
    move-result p3

    .line 172
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 173
    .line 174
    .line 175
    move-result-object p3

    .line 176
    invoke-virtual {p2, v0, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    goto :goto_1

    .line 180
    :cond_5
    iget p3, v3, Lio/flutter/view/f;->h:I

    .line 181
    .line 182
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 183
    .line 184
    .line 185
    move-result-object p3

    .line 186
    invoke-virtual {p2, v1, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    iget p3, v3, Lio/flutter/view/f;->h:I

    .line 190
    .line 191
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 192
    .line 193
    .line 194
    move-result-object p3

    .line 195
    invoke-virtual {p2, v0, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    :goto_1
    sget-object p3, Lio/flutter/view/d;->r:Lio/flutter/view/d;

    .line 199
    .line 200
    invoke-virtual {v9, p1, p3, p2}, LC0/d;->n(ILio/flutter/view/d;Ljava/io/Serializable;)V

    .line 201
    .line 202
    .line 203
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    invoke-virtual {v2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    check-cast p1, Lio/flutter/view/f;

    .line 212
    .line 213
    invoke-virtual {p2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object p3

    .line 217
    check-cast p3, Ljava/lang/Integer;

    .line 218
    .line 219
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 220
    .line 221
    .line 222
    move-result p3

    .line 223
    iput p3, p1, Lio/flutter/view/f;->g:I

    .line 224
    .line 225
    invoke-virtual {p2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object p2

    .line 229
    check-cast p2, Ljava/lang/Integer;

    .line 230
    .line 231
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 232
    .line 233
    .line 234
    move-result p2

    .line 235
    iput p2, p1, Lio/flutter/view/f;->h:I

    .line 236
    .line 237
    return v8

    .line 238
    :sswitch_6
    sget-object p2, Lio/flutter/view/d;->t:Lio/flutter/view/d;

    .line 239
    .line 240
    invoke-virtual {v9, p1, p2}, LC0/d;->m(ILio/flutter/view/d;)V

    .line 241
    .line 242
    .line 243
    return v8

    .line 244
    :sswitch_7
    sget-object p2, Lio/flutter/view/d;->u:Lio/flutter/view/d;

    .line 245
    .line 246
    invoke-virtual {v9, p1, p2}, LC0/d;->m(ILio/flutter/view/d;)V

    .line 247
    .line 248
    .line 249
    return v8

    .line 250
    :sswitch_8
    sget-object p2, Lio/flutter/view/d;->s:Lio/flutter/view/d;

    .line 251
    .line 252
    invoke-virtual {v9, p1, p2}, LC0/d;->m(ILio/flutter/view/d;)V

    .line 253
    .line 254
    .line 255
    return v8

    .line 256
    :sswitch_9
    sget-object p2, Lio/flutter/view/d;->l:Lio/flutter/view/d;

    .line 257
    .line 258
    invoke-static {v3, p2}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 259
    .line 260
    .line 261
    move-result p3

    .line 262
    if-eqz p3, :cond_6

    .line 263
    .line 264
    invoke-virtual {v9, p1, p2}, LC0/d;->m(ILio/flutter/view/d;)V

    .line 265
    .line 266
    .line 267
    goto :goto_2

    .line 268
    :cond_6
    sget-object p2, Lio/flutter/view/d;->j:Lio/flutter/view/d;

    .line 269
    .line 270
    invoke-static {v3, p2}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 271
    .line 272
    .line 273
    move-result p3

    .line 274
    if-eqz p3, :cond_7

    .line 275
    .line 276
    invoke-virtual {v9, p1, p2}, LC0/d;->m(ILio/flutter/view/d;)V

    .line 277
    .line 278
    .line 279
    goto :goto_2

    .line 280
    :cond_7
    invoke-static {v3, v6}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 281
    .line 282
    .line 283
    move-result p2

    .line 284
    if-eqz p2, :cond_8

    .line 285
    .line 286
    iget-object p2, v3, Lio/flutter/view/f;->v:Ljava/lang/String;

    .line 287
    .line 288
    iput-object p2, v3, Lio/flutter/view/f;->r:Ljava/lang/String;

    .line 289
    .line 290
    iget-object p2, v3, Lio/flutter/view/f;->w:Ljava/util/ArrayList;

    .line 291
    .line 292
    iput-object p2, v3, Lio/flutter/view/f;->s:Ljava/util/ArrayList;

    .line 293
    .line 294
    invoke-virtual {p0, p1, v7}, Lio/flutter/view/g;->h(II)V

    .line 295
    .line 296
    .line 297
    invoke-virtual {v9, p1, v6}, LC0/d;->m(ILio/flutter/view/d;)V

    .line 298
    .line 299
    .line 300
    :goto_2
    return v8

    .line 301
    :cond_8
    return v4

    .line 302
    :sswitch_a
    sget-object p2, Lio/flutter/view/d;->k:Lio/flutter/view/d;

    .line 303
    .line 304
    invoke-static {v3, p2}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 305
    .line 306
    .line 307
    move-result p3

    .line 308
    if-eqz p3, :cond_9

    .line 309
    .line 310
    invoke-virtual {v9, p1, p2}, LC0/d;->m(ILio/flutter/view/d;)V

    .line 311
    .line 312
    .line 313
    goto :goto_3

    .line 314
    :cond_9
    sget-object p2, Lio/flutter/view/d;->i:Lio/flutter/view/d;

    .line 315
    .line 316
    invoke-static {v3, p2}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 317
    .line 318
    .line 319
    move-result p3

    .line 320
    if-eqz p3, :cond_a

    .line 321
    .line 322
    invoke-virtual {v9, p1, p2}, LC0/d;->m(ILio/flutter/view/d;)V

    .line 323
    .line 324
    .line 325
    goto :goto_3

    .line 326
    :cond_a
    invoke-static {v3, v5}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 327
    .line 328
    .line 329
    move-result p2

    .line 330
    if-eqz p2, :cond_b

    .line 331
    .line 332
    iget-object p2, v3, Lio/flutter/view/f;->t:Ljava/lang/String;

    .line 333
    .line 334
    iput-object p2, v3, Lio/flutter/view/f;->r:Ljava/lang/String;

    .line 335
    .line 336
    iget-object p2, v3, Lio/flutter/view/f;->u:Ljava/util/ArrayList;

    .line 337
    .line 338
    iput-object p2, v3, Lio/flutter/view/f;->s:Ljava/util/ArrayList;

    .line 339
    .line 340
    invoke-virtual {p0, p1, v7}, Lio/flutter/view/g;->h(II)V

    .line 341
    .line 342
    .line 343
    invoke-virtual {v9, p1, v5}, LC0/d;->m(ILio/flutter/view/d;)V

    .line 344
    .line 345
    .line 346
    :goto_3
    return v8

    .line 347
    :cond_b
    return v4

    .line 348
    :sswitch_b
    invoke-virtual {p0, v3, p1, p3, v4}, Lio/flutter/view/g;->g(Lio/flutter/view/f;ILandroid/os/Bundle;Z)Z

    .line 349
    .line 350
    .line 351
    move-result p1

    .line 352
    return p1

    .line 353
    :sswitch_c
    invoke-virtual {p0, v3, p1, p3, v8}, Lio/flutter/view/g;->g(Lio/flutter/view/f;ILandroid/os/Bundle;Z)Z

    .line 354
    .line 355
    .line 356
    move-result p1

    .line 357
    return p1

    .line 358
    :sswitch_d
    iget-object p2, p0, Lio/flutter/view/g;->i:Lio/flutter/view/f;

    .line 359
    .line 360
    if-eqz p2, :cond_c

    .line 361
    .line 362
    iget p2, p2, Lio/flutter/view/f;->b:I

    .line 363
    .line 364
    if-ne p2, p1, :cond_c

    .line 365
    .line 366
    iput-object v0, p0, Lio/flutter/view/g;->i:Lio/flutter/view/f;

    .line 367
    .line 368
    :cond_c
    iget-object p2, p0, Lio/flutter/view/g;->j:Ljava/lang/Integer;

    .line 369
    .line 370
    if-eqz p2, :cond_d

    .line 371
    .line 372
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 373
    .line 374
    .line 375
    move-result p2

    .line 376
    if-ne p2, p1, :cond_d

    .line 377
    .line 378
    iput-object v0, p0, Lio/flutter/view/g;->j:Ljava/lang/Integer;

    .line 379
    .line 380
    :cond_d
    sget-object p2, Lio/flutter/view/d;->w:Lio/flutter/view/d;

    .line 381
    .line 382
    invoke-virtual {v9, p1, p2}, LC0/d;->m(ILio/flutter/view/d;)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {p0, p1, v1}, Lio/flutter/view/g;->h(II)V

    .line 386
    .line 387
    .line 388
    return v8

    .line 389
    :sswitch_e
    iget-object p2, p0, Lio/flutter/view/g;->i:Lio/flutter/view/f;

    .line 390
    .line 391
    if-nez p2, :cond_e

    .line 392
    .line 393
    iget-object p2, p0, Lio/flutter/view/g;->a:Landroid/view/View;

    .line 394
    .line 395
    invoke-virtual {p2}, Landroid/view/View;->invalidate()V

    .line 396
    .line 397
    .line 398
    :cond_e
    iput-object v3, p0, Lio/flutter/view/g;->i:Lio/flutter/view/f;

    .line 399
    .line 400
    sget-object p2, Lio/flutter/view/d;->v:Lio/flutter/view/d;

    .line 401
    .line 402
    invoke-virtual {v9, p1, p2}, LC0/d;->m(ILio/flutter/view/d;)V

    .line 403
    .line 404
    .line 405
    new-instance p2, Ljava/util/HashMap;

    .line 406
    .line 407
    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    .line 408
    .line 409
    .line 410
    const-string p3, "type"

    .line 411
    .line 412
    const-string v1, "didGainFocus"

    .line 413
    .line 414
    invoke-virtual {p2, p3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 415
    .line 416
    .line 417
    iget p3, v3, Lio/flutter/view/f;->b:I

    .line 418
    .line 419
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 420
    .line 421
    .line 422
    move-result-object p3

    .line 423
    const-string v1, "nodeId"

    .line 424
    .line 425
    invoke-virtual {p2, v1, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 426
    .line 427
    .line 428
    iget-object p3, v9, LC0/d;->h:Ljava/lang/Object;

    .line 429
    .line 430
    check-cast p3, LI1/C;

    .line 431
    .line 432
    invoke-virtual {p3, p2, v0}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 433
    .line 434
    .line 435
    const p2, 0x8000

    .line 436
    .line 437
    .line 438
    invoke-virtual {p0, p1, p2}, Lio/flutter/view/g;->h(II)V

    .line 439
    .line 440
    .line 441
    invoke-static {v3, v5}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 442
    .line 443
    .line 444
    move-result p2

    .line 445
    if-nez p2, :cond_f

    .line 446
    .line 447
    invoke-static {v3, v6}, Lio/flutter/view/f;->j(Lio/flutter/view/f;Lio/flutter/view/d;)Z

    .line 448
    .line 449
    .line 450
    move-result p2

    .line 451
    if-eqz p2, :cond_10

    .line 452
    .line 453
    :cond_f
    invoke-virtual {p0, p1, v7}, Lio/flutter/view/g;->h(II)V

    .line 454
    .line 455
    .line 456
    :cond_10
    return v8

    .line 457
    :sswitch_f
    sget-object p2, Lio/flutter/view/d;->h:Lio/flutter/view/d;

    .line 458
    .line 459
    invoke-virtual {v9, p1, p2}, LC0/d;->m(ILio/flutter/view/d;)V

    .line 460
    .line 461
    .line 462
    return v8

    .line 463
    :sswitch_10
    sget-object p2, Lio/flutter/view/d;->g:Lio/flutter/view/d;

    .line 464
    .line 465
    invoke-virtual {v9, p1, p2}, LC0/d;->m(ILio/flutter/view/d;)V

    .line 466
    .line 467
    .line 468
    return v8

    .line 469
    :sswitch_data_0
    .sparse-switch
        0x10 -> :sswitch_10
        0x20 -> :sswitch_f
        0x40 -> :sswitch_e
        0x80 -> :sswitch_d
        0x100 -> :sswitch_c
        0x200 -> :sswitch_b
        0x1000 -> :sswitch_a
        0x2000 -> :sswitch_9
        0x4000 -> :sswitch_8
        0x8000 -> :sswitch_7
        0x10000 -> :sswitch_6
        0x20000 -> :sswitch_5
        0x40000 -> :sswitch_4
        0x80000 -> :sswitch_3
        0x100000 -> :sswitch_2
        0x200000 -> :sswitch_1
        0x1020036 -> :sswitch_0
    .end sparse-switch
.end method
