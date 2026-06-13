.class public final LI0/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final i:Lz1/g;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/lang/String;

.field public final c:Lz1/g;

.field public final d:LG0/i;

.field public final e:LF0/a;

.field public final f:I

.field public final g:LD0/g;

.field public final h:LF0/d;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Ly1/d;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Ly1/d;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, LI0/b;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    new-instance v2, Lz1/g;

    .line 13
    .line 14
    invoke-direct {v2, v1, v0}, Lz1/g;-><init>(LI0/b;Ly1/d;)V

    .line 15
    .line 16
    .line 17
    sput-object v2, LI0/c;->i:Lz1/g;

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lz1/g;LE0/b;)V
    .locals 4

    .line 1
    sget-object v0, LG0/i;->a:LG0/i;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Null context is not permitted."

    .line 7
    .line 8
    invoke-static {p1, v1}, LG0/o;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v1, "Api must not be null."

    .line 12
    .line 13
    invoke-static {p2, v1}, LG0/o;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v1, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead."

    .line 17
    .line 18
    invoke-static {p3, v1}, LG0/o;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-string v2, "The provided context did not have an application context."

    .line 26
    .line 27
    invoke-static {v1, v2}, LG0/o;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    iput-object v1, p0, LI0/c;->a:Landroid/content/Context;

    .line 31
    .line 32
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 33
    .line 34
    const/16 v3, 0x1e

    .line 35
    .line 36
    if-lt v2, v3, :cond_0

    .line 37
    .line 38
    invoke-static {p1}, LB/S;->l(Landroid/content/Context;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const/4 p1, 0x0

    .line 44
    :goto_0
    iput-object p1, p0, LI0/c;->b:Ljava/lang/String;

    .line 45
    .line 46
    iput-object p2, p0, LI0/c;->c:Lz1/g;

    .line 47
    .line 48
    iput-object v0, p0, LI0/c;->d:LG0/i;

    .line 49
    .line 50
    new-instance v0, LF0/a;

    .line 51
    .line 52
    invoke-direct {v0, p2, p1}, LF0/a;-><init>(Lz1/g;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    iput-object v0, p0, LI0/c;->e:LF0/a;

    .line 56
    .line 57
    new-instance p1, LF0/n;

    .line 58
    .line 59
    invoke-static {v1}, LF0/d;->d(Landroid/content/Context;)LF0/d;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iput-object p1, p0, LI0/c;->h:LF0/d;

    .line 64
    .line 65
    iget-object p2, p1, LF0/d;->h:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 66
    .line 67
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 68
    .line 69
    .line 70
    move-result p2

    .line 71
    iput p2, p0, LI0/c;->f:I

    .line 72
    .line 73
    iget-object p2, p3, LE0/b;->a:LD0/g;

    .line 74
    .line 75
    iput-object p2, p0, LI0/c;->g:LD0/g;

    .line 76
    .line 77
    iget-object p1, p1, LF0/d;->m:LO0/e;

    .line 78
    .line 79
    const/4 p2, 0x7

    .line 80
    invoke-virtual {p1, p2, p0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    invoke-virtual {p1, p2}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 85
    .line 86
    .line 87
    return-void
.end method


# virtual methods
.method public final a(LG0/h;)LW0/q;
    .locals 5

    .line 1
    new-instance v0, LK1/c;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, LK1/c;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sget-object v1, LO0/c;->a:LD0/c;

    .line 8
    .line 9
    filled-new-array {v1}, [LD0/c;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const/4 v2, 0x0

    .line 14
    new-instance v3, LC/k;

    .line 15
    .line 16
    const/4 v4, 0x3

    .line 17
    invoke-direct {v3, v4, p1}, LC/k;-><init>(ILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iput-object v3, v0, LK1/c;->g:Ljava/lang/Object;

    .line 21
    .line 22
    new-instance p1, LF0/u;

    .line 23
    .line 24
    invoke-direct {p1, v0, v1, v2}, LF0/u;-><init>(LK1/c;[LD0/c;Z)V

    .line 25
    .line 26
    .line 27
    new-instance v0, LW0/i;

    .line 28
    .line 29
    invoke-direct {v0}, LW0/i;-><init>()V

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, LI0/c;->h:LF0/d;

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    new-instance v2, LF0/v;

    .line 38
    .line 39
    iget-object v3, p0, LI0/c;->g:LD0/g;

    .line 40
    .line 41
    invoke-direct {v2, p1, v0, v3}, LF0/v;-><init>(LF0/u;LW0/i;LD0/g;)V

    .line 42
    .line 43
    .line 44
    iget-object p1, v1, LF0/d;->i:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 45
    .line 46
    new-instance v3, LF0/r;

    .line 47
    .line 48
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    invoke-direct {v3, v2, p1, p0}, LF0/r;-><init>(LF0/v;ILI0/c;)V

    .line 53
    .line 54
    .line 55
    iget-object p1, v1, LF0/d;->m:LO0/e;

    .line 56
    .line 57
    const/4 v1, 0x4

    .line 58
    invoke-virtual {p1, v1, v3}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {p1, v1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 63
    .line 64
    .line 65
    iget-object p1, v0, LW0/i;->a:LW0/q;

    .line 66
    .line 67
    return-object p1
.end method
