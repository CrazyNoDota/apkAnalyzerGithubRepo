.class public final LJ/E;
.super Lt2/b;
.source "SourceFile"


# instance fields
.field public i:Ljava/lang/Object;

.field public j:Ljava/lang/Object;

.field public k:Ljava/io/Serializable;

.field public l:LA2/q;

.field public m:Z

.field public n:I

.field public synthetic o:Ljava/lang/Object;

.field public final synthetic p:LJ/O;

.field public q:I


# direct methods
.method public constructor <init>(LJ/O;Lt2/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ/E;->p:LJ/O;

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
    iput-object p1, p0, LJ/E;->o:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LJ/E;->q:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LJ/E;->q:I

    .line 9
    .line 10
    iget-object p1, p0, LJ/E;->p:LJ/O;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {p1, v0, p0}, LJ/O;->e(LJ/O;ZLt2/b;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
