.class public final LI2/l0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr2/g;
.implements Lr2/h;


# static fields
.field public static final f:LI2/l0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LI2/l0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LI2/l0;->f:LI2/l0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final c(Lr2/h;)Lr2/i;
    .locals 0

    .line 1
    invoke-static {p0, p1}, La/a;->m0(Lr2/g;Lr2/h;)Lr2/i;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final d(Lr2/i;)Lr2/i;
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lr2/j;->f:Lr2/j;

    .line 7
    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    move-object p1, p0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object v0, Lr2/b;->i:Lr2/b;

    .line 13
    .line 14
    invoke-interface {p1, p0, v0}, Lr2/i;->e(Ljava/lang/Object;Lz2/p;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lr2/i;

    .line 19
    .line 20
    :goto_0
    return-object p1
.end method

.method public final e(Ljava/lang/Object;Lz2/p;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-interface {p2, p1, p0}, Lz2/p;->i(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final getKey()Lr2/h;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final n(Lr2/h;)Lr2/g;
    .locals 0

    .line 1
    invoke-static {p0, p1}, La/a;->c0(Lr2/g;Lr2/h;)Lr2/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
