.class public final Lm2/f;
.super LA2/j;
.source "SourceFile"

# interfaces
.implements Lz2/a;


# static fields
.field public static final g:Lm2/f;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lm2/f;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LA2/j;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lm2/f;->g:Lm2/f;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Lm2/b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
