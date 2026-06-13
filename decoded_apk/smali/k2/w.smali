.class public final Lk2/w;
.super Lt2/b;
.source "SourceFile"


# instance fields
.field public i:Lk2/K;

.field public j:Ljava/util/Set;

.field public k:Ljava/util/Map;

.field public l:Ljava/util/Iterator;

.field public m:LN/e;

.field public synthetic n:Ljava/lang/Object;

.field public final synthetic o:Lk2/K;

.field public p:I


# direct methods
.method public constructor <init>(Lk2/K;Lt2/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lk2/w;->o:Lk2/K;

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
    iput-object p1, p0, Lk2/w;->n:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lk2/w;->p:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lk2/w;->p:I

    .line 9
    .line 10
    iget-object p1, p0, Lk2/w;->o:Lk2/K;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {p1, v0, p0}, Lk2/K;->s(Lk2/K;Ljava/util/List;Lt2/b;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
