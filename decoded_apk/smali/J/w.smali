.class public final LJ/w;
.super Lt2/b;
.source "SourceFile"


# instance fields
.field public i:Ljava/lang/Object;

.field public j:LJ/O;

.field public k:LI2/l;

.field public synthetic l:Ljava/lang/Object;

.field public final synthetic m:LJ/O;

.field public n:I


# direct methods
.method public constructor <init>(LJ/O;Lt2/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ/w;->m:LJ/O;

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
    iput-object p1, p0, LJ/w;->l:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LJ/w;->n:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LJ/w;->n:I

    .line 9
    .line 10
    iget-object p1, p0, LJ/w;->m:LJ/O;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {p1, v0, p0}, LJ/O;->b(LJ/O;LJ/Q;Lt2/b;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
