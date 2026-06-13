.class public final LJ/i;
.super Lt2/b;
.source "SourceFile"


# instance fields
.field public i:LI1/C;

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:LI1/C;

.field public l:I


# direct methods
.method public constructor <init>(LI1/C;Lt2/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ/i;->k:LI1/C;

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
    iput-object p1, p0, LJ/i;->j:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LJ/i;->l:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LJ/i;->l:I

    .line 9
    .line 10
    iget-object p1, p0, LJ/i;->k:LI1/C;

    .line 11
    .line 12
    invoke-virtual {p1, p0}, LI1/C;->d(Lt2/b;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
