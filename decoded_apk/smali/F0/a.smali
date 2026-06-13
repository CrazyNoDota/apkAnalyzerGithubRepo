.class public final LF0/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:I

.field public final b:Lz1/g;

.field public final c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lz1/g;Ljava/lang/String;)V
    .locals 1

    .line 1
    sget-object v0, LG0/i;->a:LG0/i;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LF0/a;->b:Lz1/g;

    .line 7
    .line 8
    iput-object p2, p0, LF0/a;->c:Ljava/lang/String;

    .line 9
    .line 10
    filled-new-array {p1, v0, p2}, [Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-static {p1}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    iput p1, p0, LF0/a;->a:I

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x1

    .line 6
    if-ne p1, p0, :cond_1

    .line 7
    .line 8
    return v1

    .line 9
    :cond_1
    instance-of v2, p1, LF0/a;

    .line 10
    .line 11
    if-nez v2, :cond_2

    .line 12
    .line 13
    return v0

    .line 14
    :cond_2
    check-cast p1, LF0/a;

    .line 15
    .line 16
    iget-object v2, p0, LF0/a;->b:Lz1/g;

    .line 17
    .line 18
    iget-object v3, p1, LF0/a;->b:Lz1/g;

    .line 19
    .line 20
    invoke-static {v2, v3}, LG0/o;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_3

    .line 25
    .line 26
    sget-object v2, LG0/i;->a:LG0/i;

    .line 27
    .line 28
    invoke-static {v2, v2}, LG0/o;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_3

    .line 33
    .line 34
    iget-object v2, p0, LF0/a;->c:Ljava/lang/String;

    .line 35
    .line 36
    iget-object p1, p1, LF0/a;->c:Ljava/lang/String;

    .line 37
    .line 38
    invoke-static {v2, p1}, LG0/o;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-eqz p1, :cond_3

    .line 43
    .line 44
    return v1

    .line 45
    :cond_3
    return v0
.end method

.method public final hashCode()I
    .locals 1

    .line 1
    iget v0, p0, LF0/a;->a:I

    .line 2
    .line 3
    return v0
.end method
