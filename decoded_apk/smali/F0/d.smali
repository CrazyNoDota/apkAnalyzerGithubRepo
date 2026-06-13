.class public final LF0/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# static fields
.field public static final o:Lcom/google/android/gms/common/api/Status;

.field public static final p:Lcom/google/android/gms/common/api/Status;

.field public static final q:Ljava/lang/Object;

.field public static r:LF0/d;


# instance fields
.field public a:J

.field public b:Z

.field public c:LG0/h;

.field public d:LI0/c;

.field public final e:Landroid/content/Context;

.field public final f:LD0/d;

.field public final g:Lz1/g;

.field public final h:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final i:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final j:Ljava/util/concurrent/ConcurrentHashMap;

.field public final k:Lo/c;

.field public final l:Lo/c;

.field public final m:LO0/e;

.field public volatile n:Z


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/google/android/gms/common/api/Status;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    const-string v2, "Sign-out occurred while this API call was in progress."

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-direct {v0, v1, v2, v3, v3}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;LD0/a;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, LF0/d;->o:Lcom/google/android/gms/common/api/Status;

    .line 11
    .line 12
    new-instance v0, Lcom/google/android/gms/common/api/Status;

    .line 13
    .line 14
    const-string v2, "The user must be signed in to make this API call."

    .line 15
    .line 16
    invoke-direct {v0, v1, v2, v3, v3}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;LD0/a;)V

    .line 17
    .line 18
    .line 19
    sput-object v0, LF0/d;->p:Lcom/google/android/gms/common/api/Status;

    .line 20
    .line 21
    new-instance v0, Ljava/lang/Object;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 24
    .line 25
    .line 26
    sput-object v0, LF0/d;->q:Ljava/lang/Object;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/os/Looper;)V
    .locals 6

    .line 1
    sget-object v0, LD0/d;->c:LD0/d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const-wide/16 v1, 0x2710

    .line 7
    .line 8
    iput-wide v1, p0, LF0/d;->a:J

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    iput-boolean v1, p0, LF0/d;->b:Z

    .line 12
    .line 13
    new-instance v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v2, v3}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 17
    .line 18
    .line 19
    iput-object v2, p0, LF0/d;->h:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 20
    .line 21
    new-instance v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 22
    .line 23
    invoke-direct {v2, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 24
    .line 25
    .line 26
    iput-object v2, p0, LF0/d;->i:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 27
    .line 28
    new-instance v2, Ljava/util/concurrent/ConcurrentHashMap;

    .line 29
    .line 30
    const/4 v4, 0x5

    .line 31
    const/high16 v5, 0x3f400000    # 0.75f

    .line 32
    .line 33
    invoke-direct {v2, v4, v5, v3}, Ljava/util/concurrent/ConcurrentHashMap;-><init>(IFI)V

    .line 34
    .line 35
    .line 36
    iput-object v2, p0, LF0/d;->j:Ljava/util/concurrent/ConcurrentHashMap;

    .line 37
    .line 38
    new-instance v2, Lo/c;

    .line 39
    .line 40
    invoke-direct {v2, v1}, Lo/c;-><init>(I)V

    .line 41
    .line 42
    .line 43
    iput-object v2, p0, LF0/d;->k:Lo/c;

    .line 44
    .line 45
    new-instance v2, Lo/c;

    .line 46
    .line 47
    invoke-direct {v2, v1}, Lo/c;-><init>(I)V

    .line 48
    .line 49
    .line 50
    iput-object v2, p0, LF0/d;->l:Lo/c;

    .line 51
    .line 52
    iput-boolean v3, p0, LF0/d;->n:Z

    .line 53
    .line 54
    iput-object p1, p0, LF0/d;->e:Landroid/content/Context;

    .line 55
    .line 56
    new-instance v2, LO0/e;

    .line 57
    .line 58
    invoke-direct {v2, p2, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 59
    .line 60
    .line 61
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 62
    .line 63
    .line 64
    iput-object v2, p0, LF0/d;->m:LO0/e;

    .line 65
    .line 66
    iput-object v0, p0, LF0/d;->f:LD0/d;

    .line 67
    .line 68
    new-instance p2, Lz1/g;

    .line 69
    .line 70
    const/16 v0, 0xb

    .line 71
    .line 72
    invoke-direct {p2, v0}, Lz1/g;-><init>(I)V

    .line 73
    .line 74
    .line 75
    iput-object p2, p0, LF0/d;->g:Lz1/g;

    .line 76
    .line 77
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    sget-object p2, LK0/b;->e:Ljava/lang/Boolean;

    .line 82
    .line 83
    if-nez p2, :cond_1

    .line 84
    .line 85
    invoke-static {}, LK0/b;->b()Z

    .line 86
    .line 87
    .line 88
    move-result p2

    .line 89
    if-eqz p2, :cond_0

    .line 90
    .line 91
    const-string p2, "android.hardware.type.automotive"

    .line 92
    .line 93
    invoke-virtual {p1, p2}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    if-eqz p1, :cond_0

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_0
    move v3, v1

    .line 101
    :goto_0
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    sput-object p1, LK0/b;->e:Ljava/lang/Boolean;

    .line 106
    .line 107
    :cond_1
    sget-object p1, LK0/b;->e:Ljava/lang/Boolean;

    .line 108
    .line 109
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 110
    .line 111
    .line 112
    move-result p1

    .line 113
    if-eqz p1, :cond_2

    .line 114
    .line 115
    iput-boolean v1, p0, LF0/d;->n:Z

    .line 116
    .line 117
    :cond_2
    const/4 p1, 0x6

    .line 118
    invoke-virtual {v2, p1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-virtual {v2, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 123
    .line 124
    .line 125
    return-void
.end method

.method public static b(LF0/a;LD0/a;)Lcom/google/android/gms/common/api/Status;
    .locals 4

    .line 1
    new-instance v0, Lcom/google/android/gms/common/api/Status;

    .line 2
    .line 3
    iget-object p0, p0, LF0/a;->b:Lz1/g;

    .line 4
    .line 5
    iget-object p0, p0, Lz1/g;->h:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    new-instance v2, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    const-string v3, "API: "

    .line 16
    .line 17
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string p0, " is not available on this device. Connection failed with: "

    .line 24
    .line 25
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    iget-object v1, p1, LD0/a;->c:Landroid/app/PendingIntent;

    .line 36
    .line 37
    const/16 v2, 0x11

    .line 38
    .line 39
    invoke-direct {v0, v2, p0, v1, p1}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;LD0/a;)V

    .line 40
    .line 41
    .line 42
    return-object v0
.end method

.method public static d(Landroid/content/Context;)LF0/d;
    .locals 5

    .line 1
    sget-object v0, LF0/d;->q:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, LF0/d;->r:LF0/d;

    .line 5
    .line 6
    if-nez v1, :cond_1

    .line 7
    .line 8
    sget-object v1, LG0/y;->g:Ljava/lang/Object;

    .line 9
    .line 10
    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 11
    :try_start_1
    sget-object v2, LG0/y;->i:Landroid/os/HandlerThread;

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    monitor-exit v1

    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception p0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    new-instance v2, Landroid/os/HandlerThread;

    .line 20
    .line 21
    const-string v3, "GoogleApiHandler"

    .line 22
    .line 23
    const/16 v4, 0x9

    .line 24
    .line 25
    invoke-direct {v2, v3, v4}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;I)V

    .line 26
    .line 27
    .line 28
    sput-object v2, LG0/y;->i:Landroid/os/HandlerThread;

    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/Thread;->start()V

    .line 31
    .line 32
    .line 33
    sget-object v2, LG0/y;->i:Landroid/os/HandlerThread;

    .line 34
    .line 35
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    :goto_0
    :try_start_2
    invoke-virtual {v2}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    new-instance v2, LF0/d;

    .line 41
    .line 42
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    sget-object v3, LD0/d;->b:Ljava/lang/Object;

    .line 47
    .line 48
    invoke-direct {v2, p0, v1}, LF0/d;-><init>(Landroid/content/Context;Landroid/os/Looper;)V

    .line 49
    .line 50
    .line 51
    sput-object v2, LF0/d;->r:LF0/d;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :catchall_1
    move-exception p0

    .line 55
    goto :goto_3

    .line 56
    :goto_1
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 57
    :try_start_4
    throw p0

    .line 58
    :cond_1
    :goto_2
    sget-object p0, LF0/d;->r:LF0/d;

    .line 59
    .line 60
    monitor-exit v0

    .line 61
    return-object p0

    .line 62
    :goto_3
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 63
    throw p0
.end method


# virtual methods
.method public final a(LD0/a;I)Z
    .locals 7

    .line 1
    iget-object v0, p0, LF0/d;->f:LD0/d;

    .line 2
    .line 3
    iget-object v1, p0, LF0/d;->e:Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    const-class v2, LM0/a;

    .line 9
    .line 10
    monitor-enter v2

    .line 11
    :try_start_0
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    sget-object v4, LM0/a;->a:Landroid/content/Context;

    .line 16
    .line 17
    const/4 v5, 0x0

    .line 18
    if-eqz v4, :cond_1

    .line 19
    .line 20
    sget-object v6, LM0/a;->b:Ljava/lang/Boolean;

    .line 21
    .line 22
    if-eqz v6, :cond_1

    .line 23
    .line 24
    if-eq v4, v3, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 28
    .line 29
    .line 30
    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    monitor-exit v2

    .line 32
    goto :goto_2

    .line 33
    :catchall_0
    move-exception p1

    .line 34
    goto/16 :goto_6

    .line 35
    .line 36
    :cond_1
    :goto_0
    :try_start_1
    sput-object v5, LM0/a;->b:Ljava/lang/Boolean;

    .line 37
    .line 38
    invoke-static {}, LK0/b;->b()Z

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    if-eqz v4, :cond_2

    .line 43
    .line 44
    invoke-virtual {v3}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    invoke-static {v4}, LC/d;->z(Landroid/content/pm/PackageManager;)Z

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    sput-object v4, LM0/a;->b:Ljava/lang/Boolean;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_2
    :try_start_2
    invoke-virtual {v1}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    const-string v6, "com.google.android.instantapps.supervisor.InstantAppsRuntime"

    .line 64
    .line 65
    invoke-virtual {v4, v6}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 69
    .line 70
    sput-object v4, LM0/a;->b:Ljava/lang/Boolean;
    :try_end_2
    .catch Ljava/lang/ClassNotFoundException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :catch_0
    :try_start_3
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 74
    .line 75
    sput-object v4, LM0/a;->b:Ljava/lang/Boolean;

    .line 76
    .line 77
    :goto_1
    sput-object v3, LM0/a;->a:Landroid/content/Context;

    .line 78
    .line 79
    sget-object v3, LM0/a;->b:Ljava/lang/Boolean;

    .line 80
    .line 81
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 82
    .line 83
    .line 84
    move-result v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 85
    monitor-exit v2

    .line 86
    :goto_2
    const/4 v2, 0x0

    .line 87
    if-eqz v3, :cond_3

    .line 88
    .line 89
    goto :goto_5

    .line 90
    :cond_3
    iget v3, p1, LD0/a;->b:I

    .line 91
    .line 92
    if-eqz v3, :cond_4

    .line 93
    .line 94
    iget-object v4, p1, LD0/a;->c:Landroid/app/PendingIntent;

    .line 95
    .line 96
    if-eqz v4, :cond_4

    .line 97
    .line 98
    goto :goto_4

    .line 99
    :cond_4
    invoke-virtual {v0, v3, v1, v5}, LD0/e;->a(ILandroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    if-nez v3, :cond_5

    .line 104
    .line 105
    goto :goto_3

    .line 106
    :cond_5
    const/high16 v4, 0xc000000

    .line 107
    .line 108
    invoke-static {v1, v2, v3, v4}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 109
    .line 110
    .line 111
    move-result-object v5

    .line 112
    :goto_3
    move-object v4, v5

    .line 113
    :goto_4
    if-eqz v4, :cond_6

    .line 114
    .line 115
    iget p1, p1, LD0/a;->b:I

    .line 116
    .line 117
    sget v3, Lcom/google/android/gms/common/api/GoogleApiActivity;->g:I

    .line 118
    .line 119
    new-instance v3, Landroid/content/Intent;

    .line 120
    .line 121
    const-class v5, Lcom/google/android/gms/common/api/GoogleApiActivity;

    .line 122
    .line 123
    invoke-direct {v3, v1, v5}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 124
    .line 125
    .line 126
    const-string v5, "pending_intent"

    .line 127
    .line 128
    invoke-virtual {v3, v5, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 129
    .line 130
    .line 131
    const-string v4, "failing_client_id"

    .line 132
    .line 133
    invoke-virtual {v3, v4, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 134
    .line 135
    .line 136
    const-string p2, "notify_manager"

    .line 137
    .line 138
    const/4 v4, 0x1

    .line 139
    invoke-virtual {v3, p2, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 140
    .line 141
    .line 142
    sget p2, LO0/d;->a:I

    .line 143
    .line 144
    const/high16 v5, 0x8000000

    .line 145
    .line 146
    or-int/2addr p2, v5

    .line 147
    invoke-static {v1, v2, v3, p2}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 148
    .line 149
    .line 150
    move-result-object p2

    .line 151
    invoke-virtual {v0, v1, p1, p2}, LD0/d;->f(Landroid/content/Context;ILandroid/app/PendingIntent;)V

    .line 152
    .line 153
    .line 154
    move v2, v4

    .line 155
    :cond_6
    :goto_5
    return v2

    .line 156
    :goto_6
    :try_start_4
    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 157
    throw p1
.end method

.method public final c(LI0/c;)LF0/k;
    .locals 3

    .line 1
    iget-object v0, p0, LF0/d;->j:Ljava/util/concurrent/ConcurrentHashMap;

    .line 2
    .line 3
    iget-object v1, p1, LI0/c;->e:LF0/a;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    check-cast v2, LF0/k;

    .line 10
    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    new-instance v2, LF0/k;

    .line 14
    .line 15
    invoke-direct {v2, p0, p1}, LF0/k;-><init>(LF0/d;LI0/c;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object p1, v2, LF0/k;->b:LE0/a;

    .line 22
    .line 23
    invoke-interface {p1}, LE0/a;->l()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    iget-object p1, p0, LF0/d;->l:Lo/c;

    .line 30
    .line 31
    invoke-virtual {p1, v1}, Lo/c;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    :cond_1
    invoke-virtual {v2}, LF0/k;->m()V

    .line 35
    .line 36
    .line 37
    return-object v2
.end method

.method public final e(LD0/a;I)V
    .locals 3

    .line 1
    invoke-virtual {p0, p1, p2}, LF0/d;->a(LD0/a;I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LF0/d;->m:LO0/e;

    .line 8
    .line 9
    const/4 v1, 0x5

    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-virtual {v0, v1, p2, v2, p1}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v0, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final handleMessage(Landroid/os/Message;)Z
    .locals 14

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    iget v2, p1, Landroid/os/Message;->what:I

    .line 4
    .line 5
    const-string v3, "GoogleApiManager"

    .line 6
    .line 7
    iget-object v4, p0, LF0/d;->m:LO0/e;

    .line 8
    .line 9
    iget-object v5, p0, LF0/d;->j:Ljava/util/concurrent/ConcurrentHashMap;

    .line 10
    .line 11
    const/4 v6, -0x1

    .line 12
    const v7, 0xc1fa340

    .line 13
    .line 14
    .line 15
    const-wide/32 v8, 0x493e0

    .line 16
    .line 17
    .line 18
    const/16 v10, 0x11

    .line 19
    .line 20
    const/4 v11, 0x0

    .line 21
    const/4 v12, 0x0

    .line 22
    const/4 v13, 0x1

    .line 23
    packed-switch v2, :pswitch_data_0

    .line 24
    .line 25
    .line 26
    new-instance p1, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    const-string v0, "Unknown message id: "

    .line 29
    .line 30
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-static {v3, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    return v11

    .line 44
    :pswitch_0
    iput-boolean v11, p0, LF0/d;->b:Z

    .line 45
    .line 46
    goto/16 :goto_14

    .line 47
    .line 48
    :pswitch_1
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p1, LF0/q;

    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    cmp-long p1, v0, v0

    .line 56
    .line 57
    if-nez p1, :cond_1

    .line 58
    .line 59
    new-instance p1, LG0/h;

    .line 60
    .line 61
    filled-new-array {v12}, [LG0/e;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-direct {p1, v11, v0}, LG0/h;-><init>(ILjava/util/List;)V

    .line 70
    .line 71
    .line 72
    iget-object v0, p0, LF0/d;->d:LI0/c;

    .line 73
    .line 74
    if-nez v0, :cond_0

    .line 75
    .line 76
    new-instance v0, LI0/c;

    .line 77
    .line 78
    sget-object v1, LE0/b;->b:LE0/b;

    .line 79
    .line 80
    iget-object v2, p0, LF0/d;->e:Landroid/content/Context;

    .line 81
    .line 82
    sget-object v3, LI0/c;->i:Lz1/g;

    .line 83
    .line 84
    invoke-direct {v0, v2, v3, v1}, LI0/c;-><init>(Landroid/content/Context;Lz1/g;LE0/b;)V

    .line 85
    .line 86
    .line 87
    iput-object v0, p0, LF0/d;->d:LI0/c;

    .line 88
    .line 89
    :cond_0
    iget-object v0, p0, LF0/d;->d:LI0/c;

    .line 90
    .line 91
    invoke-virtual {v0, p1}, LI0/c;->a(LG0/h;)LW0/q;

    .line 92
    .line 93
    .line 94
    goto/16 :goto_14

    .line 95
    .line 96
    :cond_1
    iget-object p1, p0, LF0/d;->c:LG0/h;

    .line 97
    .line 98
    if-eqz p1, :cond_a

    .line 99
    .line 100
    iget-object v2, p1, LG0/h;->b:Ljava/util/List;

    .line 101
    .line 102
    iget p1, p1, LG0/h;->a:I

    .line 103
    .line 104
    if-nez p1, :cond_4

    .line 105
    .line 106
    if-eqz v2, :cond_2

    .line 107
    .line 108
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    if-ltz p1, :cond_2

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_2
    iget-object p1, p0, LF0/d;->c:LG0/h;

    .line 116
    .line 117
    iget-object v2, p1, LG0/h;->b:Ljava/util/List;

    .line 118
    .line 119
    if-nez v2, :cond_3

    .line 120
    .line 121
    new-instance v2, Ljava/util/ArrayList;

    .line 122
    .line 123
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 124
    .line 125
    .line 126
    iput-object v2, p1, LG0/h;->b:Ljava/util/List;

    .line 127
    .line 128
    :cond_3
    iget-object p1, p1, LG0/h;->b:Ljava/util/List;

    .line 129
    .line 130
    invoke-interface {p1, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    goto :goto_5

    .line 134
    :cond_4
    :goto_0
    invoke-virtual {v4, v10}, Landroid/os/Handler;->removeMessages(I)V

    .line 135
    .line 136
    .line 137
    iget-object p1, p0, LF0/d;->c:LG0/h;

    .line 138
    .line 139
    if-eqz p1, :cond_a

    .line 140
    .line 141
    iget v2, p1, LG0/h;->a:I

    .line 142
    .line 143
    if-gtz v2, :cond_7

    .line 144
    .line 145
    iget-boolean v2, p0, LF0/d;->b:Z

    .line 146
    .line 147
    if-eqz v2, :cond_5

    .line 148
    .line 149
    goto :goto_4

    .line 150
    :cond_5
    const-class v2, LG0/f;

    .line 151
    .line 152
    monitor-enter v2

    .line 153
    :try_start_0
    sget-object v3, LG0/f;->g:LG0/f;

    .line 154
    .line 155
    if-nez v3, :cond_6

    .line 156
    .line 157
    new-instance v3, LG0/f;

    .line 158
    .line 159
    invoke-direct {v3, v11}, LG0/f;-><init>(I)V

    .line 160
    .line 161
    .line 162
    sput-object v3, LG0/f;->g:LG0/f;

    .line 163
    .line 164
    goto :goto_1

    .line 165
    :catchall_0
    move-exception p1

    .line 166
    goto :goto_2

    .line 167
    :cond_6
    :goto_1
    sget-object v3, LG0/f;->g:LG0/f;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 168
    .line 169
    monitor-exit v2

    .line 170
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 171
    .line 172
    .line 173
    iget-object v2, p0, LF0/d;->g:Lz1/g;

    .line 174
    .line 175
    iget-object v2, v2, Lz1/g;->g:Ljava/lang/Object;

    .line 176
    .line 177
    check-cast v2, Landroid/util/SparseIntArray;

    .line 178
    .line 179
    invoke-virtual {v2, v7, v6}, Landroid/util/SparseIntArray;->get(II)I

    .line 180
    .line 181
    .line 182
    move-result v2

    .line 183
    if-eq v2, v6, :cond_7

    .line 184
    .line 185
    if-nez v2, :cond_9

    .line 186
    .line 187
    goto :goto_3

    .line 188
    :goto_2
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 189
    throw p1

    .line 190
    :cond_7
    :goto_3
    iget-object v2, p0, LF0/d;->d:LI0/c;

    .line 191
    .line 192
    if-nez v2, :cond_8

    .line 193
    .line 194
    new-instance v2, LI0/c;

    .line 195
    .line 196
    sget-object v3, LE0/b;->b:LE0/b;

    .line 197
    .line 198
    iget-object v5, p0, LF0/d;->e:Landroid/content/Context;

    .line 199
    .line 200
    sget-object v6, LI0/c;->i:Lz1/g;

    .line 201
    .line 202
    invoke-direct {v2, v5, v6, v3}, LI0/c;-><init>(Landroid/content/Context;Lz1/g;LE0/b;)V

    .line 203
    .line 204
    .line 205
    iput-object v2, p0, LF0/d;->d:LI0/c;

    .line 206
    .line 207
    :cond_8
    iget-object v2, p0, LF0/d;->d:LI0/c;

    .line 208
    .line 209
    invoke-virtual {v2, p1}, LI0/c;->a(LG0/h;)LW0/q;

    .line 210
    .line 211
    .line 212
    :cond_9
    :goto_4
    iput-object v12, p0, LF0/d;->c:LG0/h;

    .line 213
    .line 214
    :cond_a
    :goto_5
    iget-object p1, p0, LF0/d;->c:LG0/h;

    .line 215
    .line 216
    if-nez p1, :cond_23

    .line 217
    .line 218
    new-instance p1, Ljava/util/ArrayList;

    .line 219
    .line 220
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 221
    .line 222
    .line 223
    invoke-virtual {p1, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    new-instance v2, LG0/h;

    .line 227
    .line 228
    invoke-direct {v2, v11, p1}, LG0/h;-><init>(ILjava/util/List;)V

    .line 229
    .line 230
    .line 231
    iput-object v2, p0, LF0/d;->c:LG0/h;

    .line 232
    .line 233
    invoke-virtual {v4, v10}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 234
    .line 235
    .line 236
    move-result-object p1

    .line 237
    invoke-virtual {v4, p1, v0, v1}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 238
    .line 239
    .line 240
    goto/16 :goto_14

    .line 241
    .line 242
    :pswitch_2
    iget-object p1, p0, LF0/d;->c:LG0/h;

    .line 243
    .line 244
    if-eqz p1, :cond_23

    .line 245
    .line 246
    iget v0, p1, LG0/h;->a:I

    .line 247
    .line 248
    if-gtz v0, :cond_d

    .line 249
    .line 250
    iget-boolean v0, p0, LF0/d;->b:Z

    .line 251
    .line 252
    if-eqz v0, :cond_b

    .line 253
    .line 254
    goto :goto_9

    .line 255
    :cond_b
    const-class v0, LG0/f;

    .line 256
    .line 257
    monitor-enter v0

    .line 258
    :try_start_2
    sget-object v1, LG0/f;->g:LG0/f;

    .line 259
    .line 260
    if-nez v1, :cond_c

    .line 261
    .line 262
    new-instance v1, LG0/f;

    .line 263
    .line 264
    invoke-direct {v1, v11}, LG0/f;-><init>(I)V

    .line 265
    .line 266
    .line 267
    sput-object v1, LG0/f;->g:LG0/f;

    .line 268
    .line 269
    goto :goto_6

    .line 270
    :catchall_1
    move-exception p1

    .line 271
    goto :goto_7

    .line 272
    :cond_c
    :goto_6
    sget-object v1, LG0/f;->g:LG0/f;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 273
    .line 274
    monitor-exit v0

    .line 275
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 276
    .line 277
    .line 278
    iget-object v0, p0, LF0/d;->g:Lz1/g;

    .line 279
    .line 280
    iget-object v0, v0, Lz1/g;->g:Ljava/lang/Object;

    .line 281
    .line 282
    check-cast v0, Landroid/util/SparseIntArray;

    .line 283
    .line 284
    invoke-virtual {v0, v7, v6}, Landroid/util/SparseIntArray;->get(II)I

    .line 285
    .line 286
    .line 287
    move-result v0

    .line 288
    if-eq v0, v6, :cond_d

    .line 289
    .line 290
    if-nez v0, :cond_f

    .line 291
    .line 292
    goto :goto_8

    .line 293
    :goto_7
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 294
    throw p1

    .line 295
    :cond_d
    :goto_8
    iget-object v0, p0, LF0/d;->d:LI0/c;

    .line 296
    .line 297
    if-nez v0, :cond_e

    .line 298
    .line 299
    new-instance v0, LI0/c;

    .line 300
    .line 301
    sget-object v1, LE0/b;->b:LE0/b;

    .line 302
    .line 303
    iget-object v2, p0, LF0/d;->e:Landroid/content/Context;

    .line 304
    .line 305
    sget-object v3, LI0/c;->i:Lz1/g;

    .line 306
    .line 307
    invoke-direct {v0, v2, v3, v1}, LI0/c;-><init>(Landroid/content/Context;Lz1/g;LE0/b;)V

    .line 308
    .line 309
    .line 310
    iput-object v0, p0, LF0/d;->d:LI0/c;

    .line 311
    .line 312
    :cond_e
    iget-object v0, p0, LF0/d;->d:LI0/c;

    .line 313
    .line 314
    invoke-virtual {v0, p1}, LI0/c;->a(LG0/h;)LW0/q;

    .line 315
    .line 316
    .line 317
    :cond_f
    :goto_9
    iput-object v12, p0, LF0/d;->c:LG0/h;

    .line 318
    .line 319
    goto/16 :goto_14

    .line 320
    .line 321
    :pswitch_3
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 322
    .line 323
    check-cast p1, LF0/l;

    .line 324
    .line 325
    iget-object v0, p1, LF0/l;->a:LF0/a;

    .line 326
    .line 327
    invoke-virtual {v5, v0}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 328
    .line 329
    .line 330
    move-result v0

    .line 331
    if-eqz v0, :cond_23

    .line 332
    .line 333
    iget-object v0, p1, LF0/l;->a:LF0/a;

    .line 334
    .line 335
    invoke-virtual {v5, v0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    move-result-object v0

    .line 339
    check-cast v0, LF0/k;

    .line 340
    .line 341
    iget-object v1, v0, LF0/k;->i:Ljava/util/ArrayList;

    .line 342
    .line 343
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 344
    .line 345
    .line 346
    move-result v1

    .line 347
    if-eqz v1, :cond_23

    .line 348
    .line 349
    iget-object v1, v0, LF0/k;->k:LF0/d;

    .line 350
    .line 351
    iget-object v2, v1, LF0/d;->m:LO0/e;

    .line 352
    .line 353
    const/16 v3, 0xf

    .line 354
    .line 355
    invoke-virtual {v2, v3, p1}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 356
    .line 357
    .line 358
    iget-object v1, v1, LF0/d;->m:LO0/e;

    .line 359
    .line 360
    const/16 v2, 0x10

    .line 361
    .line 362
    invoke-virtual {v1, v2, p1}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 363
    .line 364
    .line 365
    iget-object v1, v0, LF0/k;->a:Ljava/util/LinkedList;

    .line 366
    .line 367
    new-instance v2, Ljava/util/ArrayList;

    .line 368
    .line 369
    invoke-virtual {v1}, Ljava/util/LinkedList;->size()I

    .line 370
    .line 371
    .line 372
    move-result v3

    .line 373
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 374
    .line 375
    .line 376
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 377
    .line 378
    .line 379
    move-result-object v3

    .line 380
    :cond_10
    :goto_a
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 381
    .line 382
    .line 383
    move-result v4

    .line 384
    iget-object v5, p1, LF0/l;->b:LD0/c;

    .line 385
    .line 386
    if-eqz v4, :cond_12

    .line 387
    .line 388
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 389
    .line 390
    .line 391
    move-result-object v4

    .line 392
    check-cast v4, LF0/p;

    .line 393
    .line 394
    if-eqz v4, :cond_10

    .line 395
    .line 396
    invoke-virtual {v4, v0}, LF0/p;->b(LF0/k;)[LD0/c;

    .line 397
    .line 398
    .line 399
    move-result-object v6

    .line 400
    if-eqz v6, :cond_10

    .line 401
    .line 402
    array-length v7, v6

    .line 403
    move v8, v11

    .line 404
    :goto_b
    if-ge v8, v7, :cond_10

    .line 405
    .line 406
    aget-object v9, v6, v8

    .line 407
    .line 408
    invoke-static {v9, v5}, LG0/o;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 409
    .line 410
    .line 411
    move-result v9

    .line 412
    if-eqz v9, :cond_11

    .line 413
    .line 414
    if-ltz v8, :cond_10

    .line 415
    .line 416
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 417
    .line 418
    .line 419
    goto :goto_a

    .line 420
    :cond_11
    add-int/2addr v8, v13

    .line 421
    goto :goto_b

    .line 422
    :cond_12
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 423
    .line 424
    .line 425
    move-result p1

    .line 426
    :goto_c
    if-ge v11, p1, :cond_23

    .line 427
    .line 428
    invoke-virtual {v2, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 429
    .line 430
    .line 431
    move-result-object v0

    .line 432
    check-cast v0, LF0/p;

    .line 433
    .line 434
    invoke-virtual {v1, v0}, Ljava/util/LinkedList;->remove(Ljava/lang/Object;)Z

    .line 435
    .line 436
    .line 437
    new-instance v3, LE0/g;

    .line 438
    .line 439
    invoke-direct {v3, v5}, LE0/g;-><init>(LD0/c;)V

    .line 440
    .line 441
    .line 442
    invoke-virtual {v0, v3}, LF0/p;->d(Ljava/lang/RuntimeException;)V

    .line 443
    .line 444
    .line 445
    add-int/2addr v11, v13

    .line 446
    goto :goto_c

    .line 447
    :pswitch_4
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 448
    .line 449
    check-cast p1, LF0/l;

    .line 450
    .line 451
    iget-object v0, p1, LF0/l;->a:LF0/a;

    .line 452
    .line 453
    invoke-virtual {v5, v0}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 454
    .line 455
    .line 456
    move-result v0

    .line 457
    if-eqz v0, :cond_23

    .line 458
    .line 459
    iget-object v0, p1, LF0/l;->a:LF0/a;

    .line 460
    .line 461
    invoke-virtual {v5, v0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 462
    .line 463
    .line 464
    move-result-object v0

    .line 465
    check-cast v0, LF0/k;

    .line 466
    .line 467
    iget-object v1, v0, LF0/k;->i:Ljava/util/ArrayList;

    .line 468
    .line 469
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 470
    .line 471
    .line 472
    move-result p1

    .line 473
    if-nez p1, :cond_13

    .line 474
    .line 475
    goto/16 :goto_14

    .line 476
    .line 477
    :cond_13
    iget-boolean p1, v0, LF0/k;->h:Z

    .line 478
    .line 479
    if-nez p1, :cond_23

    .line 480
    .line 481
    iget-object p1, v0, LF0/k;->b:LE0/a;

    .line 482
    .line 483
    invoke-interface {p1}, LE0/a;->c()Z

    .line 484
    .line 485
    .line 486
    move-result p1

    .line 487
    if-nez p1, :cond_14

    .line 488
    .line 489
    invoke-virtual {v0}, LF0/k;->m()V

    .line 490
    .line 491
    .line 492
    goto/16 :goto_14

    .line 493
    .line 494
    :cond_14
    invoke-virtual {v0}, LF0/k;->g()V

    .line 495
    .line 496
    .line 497
    goto/16 :goto_14

    .line 498
    .line 499
    :pswitch_5
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 500
    .line 501
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 502
    .line 503
    .line 504
    new-instance p1, Ljava/lang/ClassCastException;

    .line 505
    .line 506
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 507
    .line 508
    .line 509
    throw p1

    .line 510
    :pswitch_6
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 511
    .line 512
    invoke-virtual {v5, v0}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 513
    .line 514
    .line 515
    move-result v0

    .line 516
    if-eqz v0, :cond_23

    .line 517
    .line 518
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 519
    .line 520
    invoke-virtual {v5, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 521
    .line 522
    .line 523
    move-result-object p1

    .line 524
    check-cast p1, LF0/k;

    .line 525
    .line 526
    iget-object v0, p1, LF0/k;->k:LF0/d;

    .line 527
    .line 528
    iget-object v0, v0, LF0/d;->m:LO0/e;

    .line 529
    .line 530
    invoke-static {v0}, LG0/o;->b(Landroid/os/Handler;)V

    .line 531
    .line 532
    .line 533
    iget-object v0, p1, LF0/k;->b:LE0/a;

    .line 534
    .line 535
    invoke-interface {v0}, LE0/a;->c()Z

    .line 536
    .line 537
    .line 538
    move-result v1

    .line 539
    if-eqz v1, :cond_23

    .line 540
    .line 541
    iget-object v1, p1, LF0/k;->f:Ljava/util/HashMap;

    .line 542
    .line 543
    invoke-virtual {v1}, Ljava/util/HashMap;->isEmpty()Z

    .line 544
    .line 545
    .line 546
    move-result v1

    .line 547
    if-eqz v1, :cond_23

    .line 548
    .line 549
    iget-object v1, p1, LF0/k;->d:Lz1/g;

    .line 550
    .line 551
    iget-object v2, v1, Lz1/g;->g:Ljava/lang/Object;

    .line 552
    .line 553
    check-cast v2, Ljava/util/Map;

    .line 554
    .line 555
    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    .line 556
    .line 557
    .line 558
    move-result v2

    .line 559
    if-eqz v2, :cond_16

    .line 560
    .line 561
    iget-object v1, v1, Lz1/g;->h:Ljava/lang/Object;

    .line 562
    .line 563
    check-cast v1, Ljava/util/Map;

    .line 564
    .line 565
    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    .line 566
    .line 567
    .line 568
    move-result v1

    .line 569
    if-nez v1, :cond_15

    .line 570
    .line 571
    goto :goto_d

    .line 572
    :cond_15
    const-string p1, "Timing out service connection."

    .line 573
    .line 574
    invoke-interface {v0, p1}, LE0/a;->k(Ljava/lang/String;)V

    .line 575
    .line 576
    .line 577
    goto/16 :goto_14

    .line 578
    .line 579
    :cond_16
    :goto_d
    invoke-virtual {p1}, LF0/k;->j()V

    .line 580
    .line 581
    .line 582
    goto/16 :goto_14

    .line 583
    .line 584
    :pswitch_7
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 585
    .line 586
    invoke-virtual {v5, v0}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 587
    .line 588
    .line 589
    move-result v0

    .line 590
    if-eqz v0, :cond_23

    .line 591
    .line 592
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 593
    .line 594
    invoke-virtual {v5, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 595
    .line 596
    .line 597
    move-result-object p1

    .line 598
    check-cast p1, LF0/k;

    .line 599
    .line 600
    iget-object v0, p1, LF0/k;->k:LF0/d;

    .line 601
    .line 602
    iget-object v1, v0, LF0/d;->m:LO0/e;

    .line 603
    .line 604
    invoke-static {v1}, LG0/o;->b(Landroid/os/Handler;)V

    .line 605
    .line 606
    .line 607
    iget-boolean v1, p1, LF0/k;->h:Z

    .line 608
    .line 609
    if-eqz v1, :cond_23

    .line 610
    .line 611
    if-eqz v1, :cond_17

    .line 612
    .line 613
    iget-object v1, p1, LF0/k;->k:LF0/d;

    .line 614
    .line 615
    iget-object v2, v1, LF0/d;->m:LO0/e;

    .line 616
    .line 617
    iget-object v3, p1, LF0/k;->c:LF0/a;

    .line 618
    .line 619
    const/16 v4, 0xb

    .line 620
    .line 621
    invoke-virtual {v2, v4, v3}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 622
    .line 623
    .line 624
    iget-object v1, v1, LF0/d;->m:LO0/e;

    .line 625
    .line 626
    const/16 v2, 0x9

    .line 627
    .line 628
    invoke-virtual {v1, v2, v3}, Landroid/os/Handler;->removeMessages(ILjava/lang/Object;)V

    .line 629
    .line 630
    .line 631
    iput-boolean v11, p1, LF0/k;->h:Z

    .line 632
    .line 633
    :cond_17
    sget v1, LD0/e;->a:I

    .line 634
    .line 635
    iget-object v2, v0, LF0/d;->e:Landroid/content/Context;

    .line 636
    .line 637
    iget-object v0, v0, LF0/d;->f:LD0/d;

    .line 638
    .line 639
    invoke-virtual {v0, v2, v1}, LD0/e;->b(Landroid/content/Context;I)I

    .line 640
    .line 641
    .line 642
    move-result v0

    .line 643
    const/16 v1, 0x12

    .line 644
    .line 645
    if-ne v0, v1, :cond_18

    .line 646
    .line 647
    new-instance v0, Lcom/google/android/gms/common/api/Status;

    .line 648
    .line 649
    const/16 v1, 0x15

    .line 650
    .line 651
    const-string v2, "Connection timed out waiting for Google Play services update to complete."

    .line 652
    .line 653
    invoke-direct {v0, v1, v2, v12, v12}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;LD0/a;)V

    .line 654
    .line 655
    .line 656
    goto :goto_e

    .line 657
    :cond_18
    new-instance v0, Lcom/google/android/gms/common/api/Status;

    .line 658
    .line 659
    const/16 v1, 0x16

    .line 660
    .line 661
    const-string v2, "API failed to connect while resuming due to an unknown error."

    .line 662
    .line 663
    invoke-direct {v0, v1, v2, v12, v12}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;LD0/a;)V

    .line 664
    .line 665
    .line 666
    :goto_e
    invoke-virtual {p1, v0}, LF0/k;->e(Lcom/google/android/gms/common/api/Status;)V

    .line 667
    .line 668
    .line 669
    iget-object p1, p1, LF0/k;->b:LE0/a;

    .line 670
    .line 671
    const-string v0, "Timing out connection while resuming."

    .line 672
    .line 673
    invoke-interface {p1, v0}, LE0/a;->k(Ljava/lang/String;)V

    .line 674
    .line 675
    .line 676
    goto/16 :goto_14

    .line 677
    .line 678
    :pswitch_8
    iget-object p1, p0, LF0/d;->l:Lo/c;

    .line 679
    .line 680
    invoke-virtual {p1}, Lo/c;->iterator()Ljava/util/Iterator;

    .line 681
    .line 682
    .line 683
    move-result-object v0

    .line 684
    :cond_19
    :goto_f
    move-object v1, v0

    .line 685
    check-cast v1, Lo/g;

    .line 686
    .line 687
    invoke-virtual {v1}, Lo/g;->hasNext()Z

    .line 688
    .line 689
    .line 690
    move-result v2

    .line 691
    if-eqz v2, :cond_1a

    .line 692
    .line 693
    invoke-virtual {v1}, Lo/g;->next()Ljava/lang/Object;

    .line 694
    .line 695
    .line 696
    move-result-object v1

    .line 697
    check-cast v1, LF0/a;

    .line 698
    .line 699
    invoke-virtual {v5, v1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 700
    .line 701
    .line 702
    move-result-object v1

    .line 703
    check-cast v1, LF0/k;

    .line 704
    .line 705
    if-eqz v1, :cond_19

    .line 706
    .line 707
    invoke-virtual {v1}, LF0/k;->p()V

    .line 708
    .line 709
    .line 710
    goto :goto_f

    .line 711
    :cond_1a
    invoke-virtual {p1}, Lo/c;->clear()V

    .line 712
    .line 713
    .line 714
    goto/16 :goto_14

    .line 715
    .line 716
    :pswitch_9
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 717
    .line 718
    invoke-virtual {v5, v0}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 719
    .line 720
    .line 721
    move-result v0

    .line 722
    if-eqz v0, :cond_23

    .line 723
    .line 724
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 725
    .line 726
    invoke-virtual {v5, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 727
    .line 728
    .line 729
    move-result-object p1

    .line 730
    check-cast p1, LF0/k;

    .line 731
    .line 732
    iget-object v0, p1, LF0/k;->k:LF0/d;

    .line 733
    .line 734
    iget-object v0, v0, LF0/d;->m:LO0/e;

    .line 735
    .line 736
    invoke-static {v0}, LG0/o;->b(Landroid/os/Handler;)V

    .line 737
    .line 738
    .line 739
    iget-boolean v0, p1, LF0/k;->h:Z

    .line 740
    .line 741
    if-eqz v0, :cond_23

    .line 742
    .line 743
    invoke-virtual {p1}, LF0/k;->m()V

    .line 744
    .line 745
    .line 746
    goto/16 :goto_14

    .line 747
    .line 748
    :pswitch_a
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 749
    .line 750
    check-cast p1, LI0/c;

    .line 751
    .line 752
    invoke-virtual {p0, p1}, LF0/d;->c(LI0/c;)LF0/k;

    .line 753
    .line 754
    .line 755
    goto/16 :goto_14

    .line 756
    .line 757
    :pswitch_b
    iget-object p1, p0, LF0/d;->e:Landroid/content/Context;

    .line 758
    .line 759
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 760
    .line 761
    .line 762
    move-result-object v0

    .line 763
    instance-of v0, v0, Landroid/app/Application;

    .line 764
    .line 765
    if-eqz v0, :cond_23

    .line 766
    .line 767
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 768
    .line 769
    .line 770
    move-result-object p1

    .line 771
    check-cast p1, Landroid/app/Application;

    .line 772
    .line 773
    invoke-static {p1}, LF0/c;->a(Landroid/app/Application;)V

    .line 774
    .line 775
    .line 776
    sget-object p1, LF0/c;->j:LF0/c;

    .line 777
    .line 778
    new-instance v0, LF0/i;

    .line 779
    .line 780
    invoke-direct {v0, p0}, LF0/i;-><init>(LF0/d;)V

    .line 781
    .line 782
    .line 783
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 784
    .line 785
    .line 786
    monitor-enter p1

    .line 787
    :try_start_4
    iget-object v1, p1, LF0/c;->h:Ljava/util/ArrayList;

    .line 788
    .line 789
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 790
    .line 791
    .line 792
    monitor-exit p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 793
    iget-object v0, p1, LF0/c;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 794
    .line 795
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 796
    .line 797
    .line 798
    move-result v1

    .line 799
    iget-object p1, p1, LF0/c;->f:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 800
    .line 801
    if-nez v1, :cond_1b

    .line 802
    .line 803
    new-instance v1, Landroid/app/ActivityManager$RunningAppProcessInfo;

    .line 804
    .line 805
    invoke-direct {v1}, Landroid/app/ActivityManager$RunningAppProcessInfo;-><init>()V

    .line 806
    .line 807
    .line 808
    invoke-static {v1}, Landroid/app/ActivityManager;->getMyMemoryState(Landroid/app/ActivityManager$RunningAppProcessInfo;)V

    .line 809
    .line 810
    .line 811
    invoke-virtual {v0, v13}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 812
    .line 813
    .line 814
    move-result v0

    .line 815
    if-nez v0, :cond_1b

    .line 816
    .line 817
    iget v0, v1, Landroid/app/ActivityManager$RunningAppProcessInfo;->importance:I

    .line 818
    .line 819
    const/16 v1, 0x64

    .line 820
    .line 821
    if-le v0, v1, :cond_1b

    .line 822
    .line 823
    invoke-virtual {p1, v13}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 824
    .line 825
    .line 826
    :cond_1b
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 827
    .line 828
    .line 829
    move-result p1

    .line 830
    if-nez p1, :cond_23

    .line 831
    .line 832
    iput-wide v8, p0, LF0/d;->a:J

    .line 833
    .line 834
    goto/16 :goto_14

    .line 835
    .line 836
    :catchall_2
    move-exception v0

    .line 837
    :try_start_5
    monitor-exit p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 838
    throw v0

    .line 839
    :pswitch_c
    iget v0, p1, Landroid/os/Message;->arg1:I

    .line 840
    .line 841
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 842
    .line 843
    check-cast p1, LD0/a;

    .line 844
    .line 845
    invoke-virtual {v5}, Ljava/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    .line 846
    .line 847
    .line 848
    move-result-object v1

    .line 849
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 850
    .line 851
    .line 852
    move-result-object v1

    .line 853
    :cond_1c
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 854
    .line 855
    .line 856
    move-result v2

    .line 857
    if-eqz v2, :cond_1d

    .line 858
    .line 859
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 860
    .line 861
    .line 862
    move-result-object v2

    .line 863
    check-cast v2, LF0/k;

    .line 864
    .line 865
    iget v4, v2, LF0/k;->g:I

    .line 866
    .line 867
    if-ne v4, v0, :cond_1c

    .line 868
    .line 869
    goto :goto_10

    .line 870
    :cond_1d
    move-object v2, v12

    .line 871
    :goto_10
    if-eqz v2, :cond_1f

    .line 872
    .line 873
    iget v0, p1, LD0/a;->b:I

    .line 874
    .line 875
    const/16 v1, 0xd

    .line 876
    .line 877
    if-ne v0, v1, :cond_1e

    .line 878
    .line 879
    new-instance v1, Lcom/google/android/gms/common/api/Status;

    .line 880
    .line 881
    iget-object v3, p0, LF0/d;->f:LD0/d;

    .line 882
    .line 883
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 884
    .line 885
    .line 886
    sget v3, LD0/f;->c:I

    .line 887
    .line 888
    invoke-static {v0}, LD0/a;->a(I)Ljava/lang/String;

    .line 889
    .line 890
    .line 891
    move-result-object v0

    .line 892
    new-instance v3, Ljava/lang/StringBuilder;

    .line 893
    .line 894
    const-string v4, "Error resolution was canceled by the user, original error message: "

    .line 895
    .line 896
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 897
    .line 898
    .line 899
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 900
    .line 901
    .line 902
    const-string v0, ": "

    .line 903
    .line 904
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 905
    .line 906
    .line 907
    iget-object p1, p1, LD0/a;->d:Ljava/lang/String;

    .line 908
    .line 909
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 910
    .line 911
    .line 912
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 913
    .line 914
    .line 915
    move-result-object p1

    .line 916
    invoke-direct {v1, v10, p1, v12, v12}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;LD0/a;)V

    .line 917
    .line 918
    .line 919
    invoke-virtual {v2, v1}, LF0/k;->e(Lcom/google/android/gms/common/api/Status;)V

    .line 920
    .line 921
    .line 922
    goto/16 :goto_14

    .line 923
    .line 924
    :cond_1e
    iget-object v0, v2, LF0/k;->c:LF0/a;

    .line 925
    .line 926
    invoke-static {v0, p1}, LF0/d;->b(LF0/a;LD0/a;)Lcom/google/android/gms/common/api/Status;

    .line 927
    .line 928
    .line 929
    move-result-object p1

    .line 930
    invoke-virtual {v2, p1}, LF0/k;->e(Lcom/google/android/gms/common/api/Status;)V

    .line 931
    .line 932
    .line 933
    goto/16 :goto_14

    .line 934
    .line 935
    :cond_1f
    const-string p1, "Could not find API instance "

    .line 936
    .line 937
    const-string v1, " while trying to fail enqueued calls."

    .line 938
    .line 939
    invoke-static {v0, p1, v1}, LA2/h;->i(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 940
    .line 941
    .line 942
    move-result-object p1

    .line 943
    new-instance v0, Ljava/lang/Exception;

    .line 944
    .line 945
    invoke-direct {v0}, Ljava/lang/Exception;-><init>()V

    .line 946
    .line 947
    .line 948
    invoke-static {v3, p1, v0}, Landroid/util/Log;->wtf(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 949
    .line 950
    .line 951
    goto/16 :goto_14

    .line 952
    .line 953
    :pswitch_d
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 954
    .line 955
    check-cast p1, LF0/r;

    .line 956
    .line 957
    iget-object v0, p1, LF0/r;->c:LI0/c;

    .line 958
    .line 959
    iget-object v0, v0, LI0/c;->e:LF0/a;

    .line 960
    .line 961
    invoke-virtual {v5, v0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 962
    .line 963
    .line 964
    move-result-object v0

    .line 965
    check-cast v0, LF0/k;

    .line 966
    .line 967
    if-nez v0, :cond_20

    .line 968
    .line 969
    iget-object v0, p1, LF0/r;->c:LI0/c;

    .line 970
    .line 971
    invoke-virtual {p0, v0}, LF0/d;->c(LI0/c;)LF0/k;

    .line 972
    .line 973
    .line 974
    move-result-object v0

    .line 975
    :cond_20
    iget-object v1, v0, LF0/k;->b:LE0/a;

    .line 976
    .line 977
    invoke-interface {v1}, LE0/a;->l()Z

    .line 978
    .line 979
    .line 980
    move-result v1

    .line 981
    iget-object v2, p1, LF0/r;->a:LF0/v;

    .line 982
    .line 983
    if-eqz v1, :cond_21

    .line 984
    .line 985
    iget-object v1, p0, LF0/d;->i:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 986
    .line 987
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 988
    .line 989
    .line 990
    move-result v1

    .line 991
    iget p1, p1, LF0/r;->b:I

    .line 992
    .line 993
    if-eq v1, p1, :cond_21

    .line 994
    .line 995
    sget-object p1, LF0/d;->o:Lcom/google/android/gms/common/api/Status;

    .line 996
    .line 997
    invoke-virtual {v2, p1}, LF0/v;->c(Lcom/google/android/gms/common/api/Status;)V

    .line 998
    .line 999
    .line 1000
    invoke-virtual {v0}, LF0/k;->p()V

    .line 1001
    .line 1002
    .line 1003
    goto :goto_14

    .line 1004
    :cond_21
    invoke-virtual {v0, v2}, LF0/k;->n(LF0/p;)V

    .line 1005
    .line 1006
    .line 1007
    goto :goto_14

    .line 1008
    :pswitch_e
    invoke-virtual {v5}, Ljava/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    .line 1009
    .line 1010
    .line 1011
    move-result-object p1

    .line 1012
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 1013
    .line 1014
    .line 1015
    move-result-object p1

    .line 1016
    :goto_11
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 1017
    .line 1018
    .line 1019
    move-result v0

    .line 1020
    if-eqz v0, :cond_23

    .line 1021
    .line 1022
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1023
    .line 1024
    .line 1025
    move-result-object v0

    .line 1026
    check-cast v0, LF0/k;

    .line 1027
    .line 1028
    iget-object v1, v0, LF0/k;->k:LF0/d;

    .line 1029
    .line 1030
    iget-object v1, v1, LF0/d;->m:LO0/e;

    .line 1031
    .line 1032
    invoke-static {v1}, LG0/o;->b(Landroid/os/Handler;)V

    .line 1033
    .line 1034
    .line 1035
    iput-object v12, v0, LF0/k;->j:LD0/a;

    .line 1036
    .line 1037
    invoke-virtual {v0}, LF0/k;->m()V

    .line 1038
    .line 1039
    .line 1040
    goto :goto_11

    .line 1041
    :pswitch_f
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1042
    .line 1043
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1044
    .line 1045
    .line 1046
    new-instance p1, Ljava/lang/ClassCastException;

    .line 1047
    .line 1048
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 1049
    .line 1050
    .line 1051
    throw p1

    .line 1052
    :pswitch_10
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 1053
    .line 1054
    check-cast p1, Ljava/lang/Boolean;

    .line 1055
    .line 1056
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1057
    .line 1058
    .line 1059
    move-result p1

    .line 1060
    if-eq v13, p1, :cond_22

    .line 1061
    .line 1062
    goto :goto_12

    .line 1063
    :cond_22
    const-wide/16 v8, 0x2710

    .line 1064
    .line 1065
    :goto_12
    iput-wide v8, p0, LF0/d;->a:J

    .line 1066
    .line 1067
    const/16 p1, 0xc

    .line 1068
    .line 1069
    invoke-virtual {v4, p1}, Landroid/os/Handler;->removeMessages(I)V

    .line 1070
    .line 1071
    .line 1072
    invoke-virtual {v5}, Ljava/util/concurrent/ConcurrentHashMap;->keySet()Ljava/util/Set;

    .line 1073
    .line 1074
    .line 1075
    move-result-object v0

    .line 1076
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 1077
    .line 1078
    .line 1079
    move-result-object v0

    .line 1080
    :goto_13
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1081
    .line 1082
    .line 1083
    move-result v1

    .line 1084
    if-eqz v1, :cond_23

    .line 1085
    .line 1086
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1087
    .line 1088
    .line 1089
    move-result-object v1

    .line 1090
    check-cast v1, LF0/a;

    .line 1091
    .line 1092
    invoke-virtual {v4, p1, v1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 1093
    .line 1094
    .line 1095
    move-result-object v1

    .line 1096
    iget-wide v2, p0, LF0/d;->a:J

    .line 1097
    .line 1098
    invoke-virtual {v4, v1, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 1099
    .line 1100
    .line 1101
    goto :goto_13

    .line 1102
    :cond_23
    :goto_14
    return v13

    .line 1103
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_d
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_d
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
