.class public Lcom/google/android/datatransport/cct/CctBackendFactory;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public create(Ls0/c;)Ls0/g;
    .locals 3

    .line 1
    new-instance v0, Lp0/c;

    .line 2
    .line 3
    check-cast p1, Ls0/b;

    .line 4
    .line 5
    iget-object v1, p1, Ls0/b;->a:Landroid/content/Context;

    .line 6
    .line 7
    iget-object v2, p1, Ls0/b;->b:LA0/a;

    .line 8
    .line 9
    iget-object p1, p1, Ls0/b;->c:LA0/a;

    .line 10
    .line 11
    invoke-direct {v0, v1, v2, p1}, Lp0/c;-><init>(Landroid/content/Context;LA0/a;LA0/a;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method
