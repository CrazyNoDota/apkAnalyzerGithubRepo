.class public final LR1/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final f:Landroid/graphics/Matrix;


# instance fields
.field public final a:Lio/flutter/embedding/engine/renderer/j;

.field public final b:Lz1/g;

.field public final c:Z

.field public final d:Ljava/util/HashMap;

.field public e:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Landroid/graphics/Matrix;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LR1/a;->f:Landroid/graphics/Matrix;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lio/flutter/embedding/engine/renderer/j;Z)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LR1/a;->d:Ljava/util/HashMap;

    .line 10
    .line 11
    iput-object p1, p0, LR1/a;->a:Lio/flutter/embedding/engine/renderer/j;

    .line 12
    .line 13
    sget-object p1, Lz1/g;->j:Lz1/g;

    .line 14
    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    new-instance p1, Lz1/g;

    .line 18
    .line 19
    const/16 v0, 0x12

    .line 20
    .line 21
    invoke-direct {p1, v0}, Lz1/g;-><init>(I)V

    .line 22
    .line 23
    .line 24
    sput-object p1, Lz1/g;->j:Lz1/g;

    .line 25
    .line 26
    :cond_0
    sget-object p1, Lz1/g;->j:Lz1/g;

    .line 27
    .line 28
    iput-object p1, p0, LR1/a;->b:Lz1/g;

    .line 29
    .line 30
    iput-boolean p2, p0, LR1/a;->c:Z

    .line 31
    .line 32
    return-void
.end method

.method public static b(I)I
    .locals 3

    .line 1
    const/4 v0, 0x4

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x1

    .line 6
    const/4 v2, 0x6

    .line 7
    if-ne p0, v1, :cond_1

    .line 8
    .line 9
    return v2

    .line 10
    :cond_1
    const/4 v1, 0x5

    .line 11
    if-ne p0, v1, :cond_2

    .line 12
    .line 13
    return v0

    .line 14
    :cond_2
    if-ne p0, v2, :cond_3

    .line 15
    .line 16
    return v2

    .line 17
    :cond_3
    const/4 v0, 0x2

    .line 18
    if-ne p0, v0, :cond_4

    .line 19
    .line 20
    return v1

    .line 21
    :cond_4
    const/4 v0, 0x7

    .line 22
    const/4 v1, 0x3

    .line 23
    if-ne p0, v0, :cond_5

    .line 24
    .line 25
    return v1

    .line 26
    :cond_5
    if-ne p0, v1, :cond_6

    .line 27
    .line 28
    const/4 p0, 0x0

    .line 29
    return p0

    .line 30
    :cond_6
    const/16 v0, 0x8

    .line 31
    .line 32
    if-ne p0, v0, :cond_7

    .line 33
    .line 34
    return v1

    .line 35
    :cond_7
    const/4 p0, -0x1

    .line 36
    return p0
.end method


# virtual methods
.method public final a(Landroid/view/MotionEvent;IIILandroid/graphics/Matrix;Ljava/nio/ByteBuffer;Landroid/content/Context;)V
    .locals 23

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v2, p2

    move/from16 v3, p3

    move-object/from16 v4, p6

    move-object/from16 v5, p7

    const/4 v6, 0x1

    const/4 v7, 0x2

    const/4 v8, 0x0

    const/4 v9, -0x1

    if-ne v3, v9, :cond_0

    return-void

    .line 1
    :cond_0
    invoke-virtual/range {p1 .. p2}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v10

    const/4 v11, 0x3

    shl-int/2addr v10, v11

    .line 2
    invoke-virtual/range {p1 .. p2}, Landroid/view/MotionEvent;->getToolType(I)I

    move-result v12

    const/4 v13, 0x7

    and-int/2addr v12, v13

    or-int/2addr v10, v12

    .line 3
    invoke-virtual/range {p1 .. p2}, Landroid/view/MotionEvent;->getToolType(I)I

    move-result v12

    const/4 v15, 0x4

    if-eq v12, v6, :cond_3

    if-eq v12, v7, :cond_2

    if-eq v12, v11, :cond_1

    if-eq v12, v15, :cond_4

    const/4 v11, 0x5

    goto :goto_0

    :cond_1
    move v11, v6

    goto :goto_0

    :cond_2
    move v11, v7

    goto :goto_0

    :cond_3
    move v11, v8

    .line 4
    :cond_4
    :goto_0
    invoke-virtual/range {p1 .. p2}, Landroid/view/MotionEvent;->getX(I)F

    move-result v12

    invoke-virtual/range {p1 .. p2}, Landroid/view/MotionEvent;->getY(I)F

    move-result v16

    new-array v13, v7, [F

    aput v12, v13, v8

    aput v16, v13, v6

    move-object/from16 v12, p5

    .line 5
    invoke-virtual {v12, v13}, Landroid/graphics/Matrix;->mapPoints([F)V

    .line 6
    iget-object v12, v0, LR1/a;->d:Ljava/util/HashMap;

    const-wide/16 v8, 0x0

    if-ne v11, v6, :cond_6

    .line 7
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getButtonState()I

    move-result v18

    and-int/lit8 v6, v18, 0x1f

    int-to-long v14, v6

    cmp-long v6, v14, v8

    if-nez v6, :cond_5

    .line 8
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getSource()I

    move-result v6

    const/16 v8, 0x2002

    if-ne v6, v8, :cond_5

    const/4 v6, 0x4

    if-ne v3, v6, :cond_8

    .line 9
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v12, v8, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_5
    const/4 v6, 0x4

    goto :goto_1

    :cond_6
    move v6, v15

    if-ne v11, v7, :cond_7

    .line 10
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getButtonState()I

    move-result v8

    shr-int/2addr v8, v6

    and-int/lit8 v8, v8, 0xf

    int-to-long v14, v8

    goto :goto_1

    :cond_7
    const-wide/16 v14, 0x0

    .line 11
    :cond_8
    :goto_1
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v12, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_d

    if-ne v3, v6, :cond_9

    const/4 v6, 0x7

    :goto_2
    const/4 v7, -0x1

    goto :goto_4

    :cond_9
    const/4 v6, 0x5

    if-ne v3, v6, :cond_a

    const/16 v6, 0x8

    goto :goto_2

    :cond_a
    const/4 v6, 0x6

    if-eq v3, v6, :cond_c

    if-nez v3, :cond_b

    goto :goto_3

    :cond_b
    const/4 v6, -0x1

    goto :goto_2

    :cond_c
    :goto_3
    const/16 v6, 0x9

    goto :goto_2

    :goto_4
    if-ne v6, v7, :cond_e

    return-void

    :cond_d
    const/4 v7, -0x1

    move v6, v7

    .line 12
    :cond_e
    iget-boolean v7, v0, LR1/a;->c:Z

    if-eqz v7, :cond_f

    .line 13
    iget-object v7, v0, LR1/a;->b:Lz1/g;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    sget-object v17, LR1/C;->b:Ljava/util/concurrent/atomic/AtomicLong;

    move/from16 v18, v10

    invoke-virtual/range {v17 .. v17}, Ljava/util/concurrent/atomic/AtomicLong;->incrementAndGet()J

    move-result-wide v9

    .line 15
    new-instance v17, LR1/C;

    .line 16
    invoke-static/range {p1 .. p1}, Landroid/view/MotionEvent;->obtain(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    move-result-object v0

    .line 17
    iget-object v5, v7, Lz1/g;->g:Ljava/lang/Object;

    check-cast v5, Landroid/util/LongSparseArray;

    invoke-virtual {v5, v9, v10, v0}, Landroid/util/LongSparseArray;->put(JLjava/lang/Object;)V

    .line 18
    iget-object v0, v7, Lz1/g;->h:Ljava/lang/Object;

    check-cast v0, Ljava/util/PriorityQueue;

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    invoke-virtual {v0, v5}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_f
    move/from16 v18, v10

    const-wide/16 v9, 0x0

    .line 19
    :goto_5
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    const/16 v5, 0x8

    if-ne v0, v5, :cond_10

    const/4 v0, 0x1

    goto :goto_6

    :cond_10
    const/4 v0, 0x0

    .line 20
    :goto_6
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getEventTime()J

    move-result-wide v19

    const-wide/16 v21, 0x3e8

    mul-long v1, v19, v21

    .line 21
    invoke-virtual {v4, v9, v10}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    .line 22
    invoke-virtual {v4, v1, v2}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    if-eqz v8, :cond_11

    int-to-long v1, v6

    .line 23
    invoke-virtual {v4, v1, v2}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    const-wide/16 v1, 0x4

    .line 24
    invoke-virtual {v4, v1, v2}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    goto :goto_7

    :cond_11
    int-to-long v1, v3

    .line 25
    invoke-virtual {v4, v1, v2}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    int-to-long v1, v11

    .line 26
    invoke-virtual {v4, v1, v2}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    :goto_7
    int-to-long v1, v0

    .line 27
    invoke-virtual {v4, v1, v2}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    move/from16 v1, v18

    int-to-long v2, v1

    .line 28
    invoke-virtual {v4, v2, v3}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    const-wide/16 v2, 0x0

    .line 29
    invoke-virtual {v4, v2, v3}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    if-eqz v8, :cond_12

    .line 30
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v12, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [F

    const/4 v3, 0x0

    .line 31
    aget v5, v2, v3

    float-to-double v9, v5

    invoke-virtual {v4, v9, v10}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    const/4 v5, 0x1

    .line 32
    aget v2, v2, v5

    float-to-double v9, v2

    invoke-virtual {v4, v9, v10}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    goto :goto_8

    :cond_12
    const/4 v3, 0x0

    const/4 v5, 0x1

    .line 33
    aget v2, v13, v3

    float-to-double v2, v2

    invoke-virtual {v4, v2, v3}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    .line 34
    aget v2, v13, v5

    float-to-double v2, v2

    invoke-virtual {v4, v2, v3}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    :goto_8
    const-wide/16 v2, 0x0

    .line 35
    invoke-virtual {v4, v2, v3}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    .line 36
    invoke-virtual {v4, v2, v3}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    .line 37
    invoke-virtual {v4, v14, v15}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    const-wide/16 v9, 0x0

    .line 38
    invoke-virtual {v4, v9, v10}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    .line 39
    invoke-virtual {v4, v9, v10}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    .line 40
    invoke-virtual/range {p1 .. p2}, Landroid/view/MotionEvent;->getPressure(I)F

    move-result v5

    float-to-double v9, v5

    invoke-virtual {v4, v9, v10}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    .line 41
    invoke-virtual/range {p1 .. p1}, Landroid/view/InputEvent;->getDevice()Landroid/view/InputDevice;

    move-result-object v5

    if-eqz v5, :cond_13

    .line 42
    invoke-virtual/range {p1 .. p1}, Landroid/view/InputEvent;->getDevice()Landroid/view/InputDevice;

    move-result-object v5

    const/4 v7, 0x2

    invoke-virtual {v5, v7}, Landroid/view/InputDevice;->getMotionRange(I)Landroid/view/InputDevice$MotionRange;

    move-result-object v5

    if-eqz v5, :cond_13

    .line 43
    invoke-virtual {v5}, Landroid/view/InputDevice$MotionRange;->getMin()F

    move-result v7

    float-to-double v14, v7

    .line 44
    invoke-virtual {v5}, Landroid/view/InputDevice$MotionRange;->getMax()F

    move-result v5

    float-to-double v9, v5

    goto :goto_9

    :cond_13
    move-wide v14, v2

    const-wide/high16 v9, 0x3ff0000000000000L    # 1.0

    .line 45
    :goto_9
    invoke-virtual {v4, v14, v15}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    .line 46
    invoke-virtual {v4, v9, v10}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    const/4 v5, 0x2

    if-ne v11, v5, :cond_14

    const/16 v5, 0x18

    move-object/from16 v7, p1

    move/from16 v9, p2

    .line 47
    invoke-virtual {v7, v5, v9}, Landroid/view/MotionEvent;->getAxisValue(II)F

    move-result v5

    float-to-double v14, v5

    invoke-virtual {v4, v14, v15}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    .line 48
    invoke-virtual {v4, v2, v3}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    goto :goto_a

    :cond_14
    move-object/from16 v7, p1

    move/from16 v9, p2

    .line 49
    invoke-virtual {v4, v2, v3}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    .line 50
    invoke-virtual {v4, v2, v3}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    .line 51
    :goto_a
    invoke-virtual/range {p1 .. p2}, Landroid/view/MotionEvent;->getSize(I)F

    move-result v5

    float-to-double v14, v5

    invoke-virtual {v4, v14, v15}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    .line 52
    invoke-virtual/range {p1 .. p2}, Landroid/view/MotionEvent;->getToolMajor(I)F

    move-result v5

    float-to-double v14, v5

    invoke-virtual {v4, v14, v15}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    .line 53
    invoke-virtual/range {p1 .. p2}, Landroid/view/MotionEvent;->getToolMinor(I)F

    move-result v5

    float-to-double v14, v5

    invoke-virtual {v4, v14, v15}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    .line 54
    invoke-virtual {v4, v2, v3}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    .line 55
    invoke-virtual {v4, v2, v3}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    const/16 v5, 0x8

    .line 56
    invoke-virtual {v7, v5, v9}, Landroid/view/MotionEvent;->getAxisValue(II)F

    move-result v5

    float-to-double v14, v5

    invoke-virtual {v4, v14, v15}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    const/4 v5, 0x2

    if-ne v11, v5, :cond_15

    const/16 v5, 0x19

    .line 57
    invoke-virtual {v7, v5, v9}, Landroid/view/MotionEvent;->getAxisValue(II)F

    move-result v5

    float-to-double v10, v5

    invoke-virtual {v4, v10, v11}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    :goto_b
    move/from16 v5, p4

    goto :goto_c

    .line 58
    :cond_15
    invoke-virtual {v4, v2, v3}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    goto :goto_b

    :goto_c
    int-to-long v10, v5

    .line 59
    invoke-virtual {v4, v10, v11}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    const/4 v5, 0x1

    if-ne v0, v5, :cond_19

    move-object/from16 v0, p7

    if-eqz v0, :cond_18

    .line 60
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v10, 0x1a

    if-lt v5, v10, :cond_16

    .line 61
    invoke-static/range {p7 .. p7}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object v11

    invoke-static {v11}, LC/d;->B(Landroid/view/ViewConfiguration;)F

    move-result v11

    move v14, v11

    move-object/from16 v11, p0

    goto :goto_d

    :cond_16
    move-object/from16 v11, p0

    .line 62
    invoke-virtual {v11, v0}, LR1/a;->c(Landroid/content/Context;)I

    move-result v14

    int-to-float v14, v14

    :goto_d
    float-to-double v14, v14

    if-lt v5, v10, :cond_17

    .line 63
    invoke-static/range {p7 .. p7}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object v0

    invoke-static {v0}, LC/d;->a(Landroid/view/ViewConfiguration;)F

    move-result v0

    goto :goto_e

    .line 64
    :cond_17
    invoke-virtual {v11, v0}, LR1/a;->c(Landroid/content/Context;)I

    move-result v0

    int-to-float v0, v0

    :goto_e
    float-to-double v2, v0

    goto :goto_f

    :cond_18
    move-object/from16 v11, p0

    const-wide/high16 v14, 0x4048000000000000L    # 48.0

    move-wide v2, v14

    :goto_f
    const/16 v0, 0xa

    .line 65
    invoke-virtual {v7, v0, v9}, Landroid/view/MotionEvent;->getAxisValue(II)F

    move-result v0

    neg-float v0, v0

    float-to-double v10, v0

    mul-double/2addr v14, v10

    const/16 v0, 0x9

    .line 66
    invoke-virtual {v7, v0, v9}, Landroid/view/MotionEvent;->getAxisValue(II)F

    move-result v5

    neg-float v0, v5

    float-to-double v9, v0

    mul-double/2addr v2, v9

    .line 67
    invoke-virtual {v4, v14, v15}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    .line 68
    invoke-virtual {v4, v2, v3}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    goto :goto_10

    .line 69
    :cond_19
    invoke-virtual {v4, v2, v3}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    .line 70
    invoke-virtual {v4, v2, v3}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    :goto_10
    if-eqz v8, :cond_1a

    .line 71
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v12, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [F

    const/4 v2, 0x0

    .line 72
    aget v3, v13, v2

    aget v2, v0, v2

    sub-float/2addr v3, v2

    float-to-double v2, v3

    invoke-virtual {v4, v2, v3}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    const/4 v2, 0x1

    .line 73
    aget v3, v13, v2

    aget v0, v0, v2

    sub-float/2addr v3, v0

    float-to-double v2, v3

    invoke-virtual {v4, v2, v3}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    const-wide/16 v2, 0x0

    goto :goto_11

    :cond_1a
    const-wide/16 v2, 0x0

    .line 74
    invoke-virtual {v4, v2, v3}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    .line 75
    invoke-virtual {v4, v2, v3}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    .line 76
    :goto_11
    invoke-virtual {v4, v2, v3}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    .line 77
    invoke-virtual {v4, v2, v3}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    const-wide/high16 v9, 0x3ff0000000000000L    # 1.0

    .line 78
    invoke-virtual {v4, v9, v10}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    .line 79
    invoke-virtual {v4, v2, v3}, Ljava/nio/ByteBuffer;->putDouble(D)Ljava/nio/ByteBuffer;

    const-wide/16 v2, 0x0

    .line 80
    invoke-virtual {v4, v2, v3}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    if-eqz v8, :cond_1b

    const/16 v0, 0x9

    if-ne v6, v0, :cond_1b

    .line 81
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v12, v0}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1b
    return-void
.end method

.method public final c(Landroid/content/Context;)I
    .locals 4

    .line 1
    iget v0, p0, LR1/a;->e:I

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Landroid/util/TypedValue;

    .line 6
    .line 7
    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const v2, 0x101004d

    .line 15
    .line 16
    .line 17
    const/4 v3, 0x1

    .line 18
    invoke-virtual {v1, v2, v0, v3}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    const/16 p1, 0x30

    .line 25
    .line 26
    return p1

    .line 27
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {v0, p1}, Landroid/util/TypedValue;->getDimension(Landroid/util/DisplayMetrics;)F

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    float-to-int p1, p1

    .line 40
    iput p1, p0, LR1/a;->e:I

    .line 41
    .line 42
    :cond_1
    iget p1, p0, LR1/a;->e:I

    .line 43
    .line 44
    return p1
.end method

.method public final d(Landroid/view/MotionEvent;Landroid/graphics/Matrix;)V
    .locals 15

    .line 1
    move-object/from16 v8, p1

    .line 2
    .line 3
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-static {v1}, LR1/a;->b(I)I

    .line 12
    .line 13
    .line 14
    move-result v9

    .line 15
    const/4 v1, 0x5

    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v10, 0x1

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    if-ne v0, v1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move v3, v2

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    :goto_0
    move v3, v10

    .line 26
    :goto_1
    if-nez v3, :cond_3

    .line 27
    .line 28
    if-eq v0, v10, :cond_2

    .line 29
    .line 30
    const/4 v4, 0x6

    .line 31
    if-ne v0, v4, :cond_3

    .line 32
    .line 33
    :cond_2
    move v0, v10

    .line 34
    goto :goto_2

    .line 35
    :cond_3
    move v0, v2

    .line 36
    :goto_2
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    invoke-virtual {v8, v4}, Landroid/view/MotionEvent;->getToolType(I)I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    if-eq v4, v10, :cond_6

    .line 45
    .line 46
    const/4 v5, 0x2

    .line 47
    if-eq v4, v5, :cond_4

    .line 48
    .line 49
    const/4 v5, 0x3

    .line 50
    if-eq v4, v5, :cond_5

    .line 51
    .line 52
    const/4 v6, 0x4

    .line 53
    if-eq v4, v6, :cond_4

    .line 54
    .line 55
    goto :goto_3

    .line 56
    :cond_4
    move v1, v5

    .line 57
    goto :goto_3

    .line 58
    :cond_5
    move v1, v10

    .line 59
    goto :goto_3

    .line 60
    :cond_6
    move v1, v2

    .line 61
    :goto_3
    if-eqz v0, :cond_7

    .line 62
    .line 63
    if-nez v1, :cond_7

    .line 64
    .line 65
    move v11, v10

    .line 66
    goto :goto_4

    .line 67
    :cond_7
    move v11, v2

    .line 68
    :goto_4
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getPointerCount()I

    .line 69
    .line 70
    .line 71
    move-result v12

    .line 72
    add-int v1, v12, v11

    .line 73
    .line 74
    mul-int/lit16 v1, v1, 0x120

    .line 75
    .line 76
    invoke-static {v1}, Ljava/nio/ByteBuffer;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 77
    .line 78
    .line 79
    move-result-object v13

    .line 80
    sget-object v1, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 81
    .line 82
    invoke-virtual {v13, v1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 83
    .line 84
    .line 85
    if-eqz v3, :cond_8

    .line 86
    .line 87
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    const/4 v7, 0x0

    .line 92
    const/4 v4, 0x0

    .line 93
    move-object v0, p0

    .line 94
    move-object/from16 v1, p1

    .line 95
    .line 96
    move v3, v9

    .line 97
    move-object/from16 v5, p2

    .line 98
    .line 99
    move-object v6, v13

    .line 100
    invoke-virtual/range {v0 .. v7}, LR1/a;->a(Landroid/view/MotionEvent;IIILandroid/graphics/Matrix;Ljava/nio/ByteBuffer;Landroid/content/Context;)V

    .line 101
    .line 102
    .line 103
    goto/16 :goto_7

    .line 104
    .line 105
    :cond_8
    if-eqz v0, :cond_b

    .line 106
    .line 107
    move v14, v2

    .line 108
    :goto_5
    if-ge v14, v12, :cond_a

    .line 109
    .line 110
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    if-eq v14, v0, :cond_9

    .line 115
    .line 116
    invoke-virtual {v8, v14}, Landroid/view/MotionEvent;->getToolType(I)I

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-ne v0, v10, :cond_9

    .line 121
    .line 122
    const/4 v3, 0x5

    .line 123
    const/4 v4, 0x1

    .line 124
    const/4 v7, 0x0

    .line 125
    move-object v0, p0

    .line 126
    move-object/from16 v1, p1

    .line 127
    .line 128
    move v2, v14

    .line 129
    move-object/from16 v5, p2

    .line 130
    .line 131
    move-object v6, v13

    .line 132
    invoke-virtual/range {v0 .. v7}, LR1/a;->a(Landroid/view/MotionEvent;IIILandroid/graphics/Matrix;Ljava/nio/ByteBuffer;Landroid/content/Context;)V

    .line 133
    .line 134
    .line 135
    :cond_9
    add-int/lit8 v14, v14, 0x1

    .line 136
    .line 137
    goto :goto_5

    .line 138
    :cond_a
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 139
    .line 140
    .line 141
    move-result v2

    .line 142
    const/4 v7, 0x0

    .line 143
    const/4 v4, 0x0

    .line 144
    move-object v0, p0

    .line 145
    move-object/from16 v1, p1

    .line 146
    .line 147
    move v3, v9

    .line 148
    move-object/from16 v5, p2

    .line 149
    .line 150
    move-object v6, v13

    .line 151
    invoke-virtual/range {v0 .. v7}, LR1/a;->a(Landroid/view/MotionEvent;IIILandroid/graphics/Matrix;Ljava/nio/ByteBuffer;Landroid/content/Context;)V

    .line 152
    .line 153
    .line 154
    if-eqz v11, :cond_c

    .line 155
    .line 156
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 157
    .line 158
    .line 159
    move-result v2

    .line 160
    const/4 v3, 0x2

    .line 161
    const/4 v4, 0x0

    .line 162
    const/4 v7, 0x0

    .line 163
    move-object v0, p0

    .line 164
    move-object/from16 v1, p1

    .line 165
    .line 166
    move-object/from16 v5, p2

    .line 167
    .line 168
    move-object v6, v13

    .line 169
    invoke-virtual/range {v0 .. v7}, LR1/a;->a(Landroid/view/MotionEvent;IIILandroid/graphics/Matrix;Ljava/nio/ByteBuffer;Landroid/content/Context;)V

    .line 170
    .line 171
    .line 172
    goto :goto_7

    .line 173
    :cond_b
    move v10, v2

    .line 174
    :goto_6
    if-ge v10, v12, :cond_c

    .line 175
    .line 176
    const/4 v7, 0x0

    .line 177
    const/4 v4, 0x0

    .line 178
    move-object v0, p0

    .line 179
    move-object/from16 v1, p1

    .line 180
    .line 181
    move v2, v10

    .line 182
    move v3, v9

    .line 183
    move-object/from16 v5, p2

    .line 184
    .line 185
    move-object v6, v13

    .line 186
    invoke-virtual/range {v0 .. v7}, LR1/a;->a(Landroid/view/MotionEvent;IIILandroid/graphics/Matrix;Ljava/nio/ByteBuffer;Landroid/content/Context;)V

    .line 187
    .line 188
    .line 189
    add-int/lit8 v10, v10, 0x1

    .line 190
    .line 191
    goto :goto_6

    .line 192
    :cond_c
    :goto_7
    invoke-virtual {v13}, Ljava/nio/Buffer;->position()I

    .line 193
    .line 194
    .line 195
    move-result v0

    .line 196
    rem-int/lit16 v0, v0, 0x120

    .line 197
    .line 198
    if-nez v0, :cond_d

    .line 199
    .line 200
    invoke-virtual {v13}, Ljava/nio/Buffer;->position()I

    .line 201
    .line 202
    .line 203
    move-result v0

    .line 204
    move-object v1, p0

    .line 205
    iget-object v2, v1, LR1/a;->a:Lio/flutter/embedding/engine/renderer/j;

    .line 206
    .line 207
    iget-object v2, v2, Lio/flutter/embedding/engine/renderer/j;->a:Lio/flutter/embedding/engine/FlutterJNI;

    .line 208
    .line 209
    invoke-virtual {v2, v13, v0}, Lio/flutter/embedding/engine/FlutterJNI;->dispatchPointerDataPacket(Ljava/nio/ByteBuffer;I)V

    .line 210
    .line 211
    .line 212
    return-void

    .line 213
    :cond_d
    move-object v1, p0

    .line 214
    new-instance v0, Ljava/lang/AssertionError;

    .line 215
    .line 216
    const-string v2, "Packet position is not on field boundary"

    .line 217
    .line 218
    invoke-direct {v0, v2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 219
    .line 220
    .line 221
    throw v0
.end method
