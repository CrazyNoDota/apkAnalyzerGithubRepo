.class public final synthetic Lq1/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lq1/g;

.field public final synthetic b:Ljava/util/concurrent/Callable;

.field public final synthetic c:Lb0/n;


# direct methods
.method public synthetic constructor <init>(Lq1/g;Ljava/util/concurrent/Callable;Lb0/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lq1/f;->a:Lq1/g;

    iput-object p2, p0, Lq1/f;->b:Ljava/util/concurrent/Callable;

    iput-object p3, p0, Lq1/f;->c:Lb0/n;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, Lq1/f;->a:Lq1/g;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v1, LI1/m;

    .line 7
    .line 8
    iget-object v2, p0, Lq1/f;->c:Lb0/n;

    .line 9
    .line 10
    iget-object v3, p0, Lq1/f;->b:Ljava/util/concurrent/Callable;

    .line 11
    .line 12
    const/16 v4, 0xa

    .line 13
    .line 14
    invoke-direct {v1, v3, v4, v2}, LI1/m;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, v0, Lq1/g;->f:Ljava/util/concurrent/ExecutorService;

    .line 18
    .line 19
    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    return-object v0
.end method
