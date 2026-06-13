.class public final LL2/p;
.super Lt2/b;
.source "SourceFile"


# instance fields
.field public i:LL2/q;

.field public j:LL2/e;

.field public k:LL2/s;

.field public l:LI2/Q;

.field public m:Ljava/lang/Object;

.field public synthetic n:Ljava/lang/Object;

.field public final synthetic o:LL2/q;

.field public p:I


# direct methods
.method public constructor <init>(LL2/q;Lr2/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LL2/p;->o:LL2/q;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lt2/b;-><init>(Lr2/d;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final l(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, LL2/p;->n:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LL2/p;->p:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LL2/p;->p:I

    .line 9
    .line 10
    iget-object p1, p0, LL2/p;->o:LL2/q;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, LL2/q;->g(LL2/e;Lr2/d;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    sget-object p1, Ls2/a;->f:Ls2/a;

    .line 17
    .line 18
    return-object p1
.end method
