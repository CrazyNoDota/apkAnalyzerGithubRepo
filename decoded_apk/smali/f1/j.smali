.class public final Lf1/j;
.super Lf1/n;
.source "SourceFile"


# instance fields
.field public final b:Lf1/k;

.field public final c:Ll1/a;


# direct methods
.method public constructor <init>(Lf1/k;Ll1/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lf1/j;->b:Lf1/k;

    .line 5
    .line 6
    iput-object p2, p0, Lf1/j;->c:Ll1/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final b()Ll1/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lf1/j;->c:Ll1/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()LY0/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lf1/j;->b:Lf1/k;

    .line 2
    .line 3
    return-object v0
.end method
