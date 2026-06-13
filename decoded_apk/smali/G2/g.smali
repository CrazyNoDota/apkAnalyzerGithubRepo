.class public final LG2/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG2/b;


# instance fields
.field public final a:LH2/c;

.field public final b:LH2/k;


# direct methods
.method public constructor <init>(LH2/c;LH2/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LG2/g;->a:LH2/c;

    .line 5
    .line 6
    iput-object p2, p0, LG2/g;->b:LH2/k;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 1

    .line 1
    new-instance v0, LG2/f;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LG2/f;-><init>(LG2/g;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
