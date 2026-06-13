.class public abstract Lc1/e;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, LY0/g;

    .line 2
    .line 3
    const-class v1, LX0/c;

    .line 4
    .line 5
    const/16 v2, 0x9

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, LY0/g;-><init>(Ljava/lang/Class;I)V

    .line 8
    .line 9
    .line 10
    filled-new-array {v0}, [LY0/g;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 17
    .line 18
    .line 19
    array-length v2, v0

    .line 20
    const/4 v3, 0x0

    .line 21
    move v4, v3

    .line 22
    :goto_0
    if-ge v4, v2, :cond_1

    .line 23
    .line 24
    aget-object v5, v0, v4

    .line 25
    .line 26
    iget-object v6, v5, LY0/g;->a:Ljava/lang/Class;

    .line 27
    .line 28
    invoke-virtual {v1, v6}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v6

    .line 32
    iget-object v7, v5, LY0/g;->a:Ljava/lang/Class;

    .line 33
    .line 34
    if-nez v6, :cond_0

    .line 35
    .line 36
    invoke-virtual {v1, v7, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    add-int/lit8 v4, v4, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 43
    .line 44
    new-instance v1, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    const-string v2, "KeyTypeManager constructed with duplicate factories for primitive "

    .line 47
    .line 48
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v7}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw v0

    .line 66
    :cond_1
    array-length v2, v0

    .line 67
    if-lez v2, :cond_2

    .line 68
    .line 69
    aget-object v0, v0, v3

    .line 70
    .line 71
    iget-object v0, v0, LY0/g;->a:Ljava/lang/Class;

    .line 72
    .line 73
    :cond_2
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 74
    .line 75
    .line 76
    sget v0, Lj1/s0;->CONFIG_NAME_FIELD_NUMBER:I

    .line 77
    .line 78
    :try_start_0
    invoke-static {}, Lc1/e;->a()V
    :try_end_0
    .catch Ljava/security/GeneralSecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 79
    .line 80
    .line 81
    return-void

    .line 82
    :catch_0
    move-exception v0

    .line 83
    new-instance v1, Ljava/lang/ExceptionInInitializerError;

    .line 84
    .line 85
    invoke-direct {v1, v0}, Ljava/lang/ExceptionInInitializerError;-><init>(Ljava/lang/Throwable;)V

    .line 86
    .line 87
    .line 88
    throw v1
.end method

.method public static a()V
    .locals 4

    .line 1
    sget-object v0, Lc1/g;->b:Lc1/g;

    .line 2
    .line 3
    invoke-static {v0}, LX0/n;->h(LX0/m;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lb1/a;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    new-instance v0, LY0/i;

    .line 16
    .line 17
    new-instance v1, LY0/g;

    .line 18
    .line 19
    const-class v2, LX0/c;

    .line 20
    .line 21
    const/16 v3, 0x9

    .line 22
    .line 23
    invoke-direct {v1, v2, v3}, LY0/g;-><init>(Ljava/lang/Class;I)V

    .line 24
    .line 25
    .line 26
    filled-new-array {v1}, [LY0/g;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    const-class v2, Lj1/F;

    .line 31
    .line 32
    const/16 v3, 0x8

    .line 33
    .line 34
    invoke-direct {v0, v2, v1, v3}, LY0/i;-><init>(Ljava/lang/Class;[LY0/g;I)V

    .line 35
    .line 36
    .line 37
    const/4 v1, 0x1

    .line 38
    invoke-static {v0, v1}, LX0/n;->f(Le1/d;Z)V

    .line 39
    .line 40
    .line 41
    sget-object v0, Lc1/d;->a:Le1/j;

    .line 42
    .line 43
    sget-object v0, Le1/h;->b:Le1/h;

    .line 44
    .line 45
    sget-object v1, Lc1/d;->a:Le1/j;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Le1/h;->e(Le1/j;)V

    .line 48
    .line 49
    .line 50
    sget-object v1, Lc1/d;->b:Le1/i;

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Le1/h;->d(Le1/i;)V

    .line 53
    .line 54
    .line 55
    sget-object v1, Lc1/d;->c:Le1/b;

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Le1/h;->c(Le1/b;)V

    .line 58
    .line 59
    .line 60
    sget-object v1, Lc1/d;->d:Le1/a;

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Le1/h;->b(Le1/a;)V

    .line 63
    .line 64
    .line 65
    return-void
.end method
