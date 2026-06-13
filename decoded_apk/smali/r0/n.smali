.class public final Lr0/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo0/f;


# instance fields
.field public final a:Ljava/util/Set;

.field public final b:Lr0/i;

.field public final c:Lr0/o;


# direct methods
.method public constructor <init>(Ljava/util/Set;Lr0/i;Lr0/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lr0/n;->a:Ljava/util/Set;

    .line 5
    .line 6
    iput-object p2, p0, Lr0/n;->b:Lr0/i;

    .line 7
    .line 8
    iput-object p3, p0, Lr0/n;->c:Lr0/o;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Lo0/c;Lo0/e;)LI1/E;
    .locals 9

    .line 1
    iget-object v0, p0, Lr0/n;->a:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {v0, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    new-instance v0, LI1/E;

    .line 10
    .line 11
    iget-object v3, p0, Lr0/n;->b:Lr0/i;

    .line 12
    .line 13
    iget-object v7, p0, Lr0/n;->c:Lr0/o;

    .line 14
    .line 15
    const/4 v8, 0x4

    .line 16
    move-object v2, v0

    .line 17
    move-object v4, p1

    .line 18
    move-object v5, p2

    .line 19
    move-object v6, p3

    .line 20
    invoke-direct/range {v2 .. v8}, LI1/E;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 21
    .line 22
    .line 23
    return-object v0

    .line 24
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 25
    .line 26
    const-string p3, "%s is not supported byt this factory. Supported encodings are: %s."

    .line 27
    .line 28
    filled-new-array {p2, v0}, [Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    invoke-static {p3, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw p1
.end method
