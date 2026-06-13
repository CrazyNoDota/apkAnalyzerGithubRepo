.class public final LJ/Q;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lt2/f;

.field public final b:LI2/l;

.field public final c:LJ/Z;

.field public final d:Lr2/i;


# direct methods
.method public constructor <init>(Lz2/p;LI2/l;LJ/Z;Lr2/i;)V
    .locals 1

    .line 1
    const-string v0, "callerContext"

    .line 2
    .line 3
    invoke-static {p4, v0}, LA2/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    check-cast p1, Lt2/f;

    .line 10
    .line 11
    iput-object p1, p0, LJ/Q;->a:Lt2/f;

    .line 12
    .line 13
    iput-object p2, p0, LJ/Q;->b:LI2/l;

    .line 14
    .line 15
    iput-object p3, p0, LJ/Q;->c:LJ/Z;

    .line 16
    .line 17
    iput-object p4, p0, LJ/Q;->d:Lr2/i;

    .line 18
    .line 19
    return-void
.end method
