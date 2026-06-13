.class public final Lm2/w;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Lm2/o;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lm2/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm2/w;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lm2/w;->b:Lm2/o;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public postMessage(Ljava/lang/String;)V
    .locals 3
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    iget-object v0, p0, Lm2/w;->b:Lm2/o;

    .line 2
    .line 3
    new-instance v1, LI1/m;

    .line 4
    .line 5
    const/4 v2, 0x6

    .line 6
    invoke-direct {v1, p0, v2, p1}, LI1/m;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, v0, Lm2/o;->a:LI1/E;

    .line 10
    .line 11
    invoke-virtual {p1, v1}, LI1/E;->f(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
