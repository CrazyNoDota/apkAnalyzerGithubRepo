.class public final LL/a;
.super Lt2/b;
.source "SourceFile"


# instance fields
.field public i:Ljava/lang/Object;

.field public j:LR2/p;

.field public synthetic k:Ljava/lang/Object;

.field public final synthetic l:LL/b;

.field public m:I


# direct methods
.method public constructor <init>(LL/b;Lt2/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LL/a;->l:LL/b;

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
    iput-object p1, p0, LL/a;->k:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LL/a;->m:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LL/a;->m:I

    .line 9
    .line 10
    iget-object p1, p0, LL/a;->l:LL/b;

    .line 11
    .line 12
    invoke-static {p1, p0}, LL/b;->a(LL/b;Lt2/b;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
