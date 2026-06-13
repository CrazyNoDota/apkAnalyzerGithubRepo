.class public final Lm0/e;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lm0/m;

.field public final b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lb2/a;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lb2/a;->g:Ljava/lang/Object;

    .line 5
    .line 6
    check-cast v0, Lm0/m;

    .line 7
    .line 8
    iput-object v0, p0, Lm0/e;->a:Lm0/m;

    .line 9
    .line 10
    iget-object p1, p1, Lb2/a;->h:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p1, Ljava/lang/String;

    .line 13
    .line 14
    iput-object p1, p0, Lm0/e;->b:Ljava/lang/String;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final a()Lm0/m;
    .locals 1

    .line 1
    iget-object v0, p0, Lm0/e;->a:Lm0/m;

    .line 2
    .line 3
    return-object v0
.end method
