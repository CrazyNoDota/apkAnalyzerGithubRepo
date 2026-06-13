.class public final LI2/j;
.super LI2/T;
.source "SourceFile"

# interfaces
.implements LI2/i;


# instance fields
.field public final j:LI2/a0;


# direct methods
.method public constructor <init>(LI2/a0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LN2/k;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI2/j;->j:LI2/a0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final e(Ljava/lang/Throwable;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/V;->n()LI2/a0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LI2/a0;->w(Ljava/lang/Throwable;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public final bridge synthetic j(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LI2/j;->o(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lp2/h;->a:Lp2/h;

    .line 7
    .line 8
    return-object p1
.end method

.method public final o(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/V;->n()LI2/a0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, LI2/j;->j:LI2/a0;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, LI2/a0;->s(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method
