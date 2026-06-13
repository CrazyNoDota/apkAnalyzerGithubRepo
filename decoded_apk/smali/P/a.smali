.class public final LP/a;
.super LP/b;
.source "SourceFile"


# static fields
.field public static final b:LP/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LP/a;

    .line 2
    .line 3
    invoke-direct {v0}, LP/b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LP/a;->b:LP/a;

    .line 7
    .line 8
    return-void
.end method
