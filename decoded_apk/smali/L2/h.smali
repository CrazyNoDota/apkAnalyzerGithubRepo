.class public final LL2/h;
.super Lt2/b;
.source "SourceFile"


# instance fields
.field public synthetic i:Ljava/lang/Object;

.field public j:I

.field public final synthetic k:LL2/i;

.field public l:Ljava/lang/Object;

.field public m:LL2/e;


# direct methods
.method public constructor <init>(LL2/i;Lr2/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LL2/h;->k:LL2/i;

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
    iput-object p1, p0, LL2/h;->i:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LL2/h;->j:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LL2/h;->j:I

    .line 9
    .line 10
    iget-object p1, p0, LL2/h;->k:LL2/i;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, LL2/i;->g(LL2/e;Lr2/d;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
