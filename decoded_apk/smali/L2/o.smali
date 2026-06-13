.class public final LL2/o;
.super Lt2/b;
.source "SourceFile"


# instance fields
.field public i:LA2/q;

.field public j:LJ/y;

.field public synthetic k:Ljava/lang/Object;

.field public l:I


# virtual methods
.method public final l(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, LL2/o;->k:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LL2/o;->l:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LL2/o;->l:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    invoke-static {p1, p0}, LL2/r;->c(LL2/d;Lt2/b;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
