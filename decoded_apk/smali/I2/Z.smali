.class public final LI2/Z;
.super LN2/b;
.source "SourceFile"


# instance fields
.field public final b:LI2/V;

.field public c:LI2/b0;

.field public final synthetic d:LI2/a0;

.field public final synthetic e:LI2/M;


# direct methods
.method public constructor <init>(LI2/V;LI2/a0;LI2/M;)V
    .locals 0

    .line 1
    iput-object p2, p0, LI2/Z;->d:LI2/a0;

    .line 2
    .line 3
    iput-object p3, p0, LI2/Z;->e:LI2/M;

    .line 4
    .line 5
    invoke-direct {p0}, LN2/b;-><init>()V

    .line 6
    .line 7
    .line 8
    iput-object p1, p0, LI2/Z;->b:LI2/V;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p1, LN2/k;

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 p2, 0x0

    .line 8
    :goto_0
    iget-object v0, p0, LI2/Z;->b:LI2/V;

    .line 9
    .line 10
    if-eqz p2, :cond_1

    .line 11
    .line 12
    move-object v1, v0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    iget-object v1, p0, LI2/Z;->c:LI2/b0;

    .line 15
    .line 16
    :goto_1
    if-eqz v1, :cond_4

    .line 17
    .line 18
    sget-object v2, LN2/k;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 19
    .line 20
    :cond_2
    invoke-virtual {v2, p1, p0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_3

    .line 25
    .line 26
    if-eqz p2, :cond_4

    .line 27
    .line 28
    iget-object p1, p0, LI2/Z;->c:LI2/b0;

    .line 29
    .line 30
    invoke-static {p1}, LA2/i;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, p1}, LN2/k;->h(LN2/k;)V

    .line 34
    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_3
    invoke-virtual {v2, p1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    if-eq v3, p0, :cond_2

    .line 42
    .line 43
    :cond_4
    :goto_2
    return-void
.end method

.method public final c(Ljava/lang/Object;)LN2/w;
    .locals 1

    .line 1
    check-cast p1, LN2/k;

    .line 2
    .line 3
    iget-object p1, p0, LI2/Z;->d:LI2/a0;

    .line 4
    .line 5
    invoke-virtual {p1}, LI2/a0;->E()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object v0, p0, LI2/Z;->e:LI2/M;

    .line 10
    .line 11
    if-ne p1, v0, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    sget-object p1, LN2/a;->e:LN2/w;

    .line 16
    .line 17
    :goto_0
    return-object p1
.end method
