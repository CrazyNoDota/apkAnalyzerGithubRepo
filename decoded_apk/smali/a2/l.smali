.class public final La2/l;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final b:LC0/d;


# instance fields
.field public final a:LI1/C;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LC0/d;

    .line 2
    .line 3
    const/16 v1, 0x10

    .line 4
    .line 5
    invoke-direct {v0, v1}, LC0/d;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, La2/l;->b:LC0/d;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>(LT1/b;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LI1/C;

    .line 5
    .line 6
    sget-object v1, Lb2/j;->a:Lb2/j;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    const-string v3, "flutter/settings"

    .line 10
    .line 11
    invoke-direct {v0, p1, v3, v1, v2}, LI1/C;-><init>(Lb2/g;Ljava/lang/String;Lb2/l;LG0/f;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, La2/l;->a:LI1/C;

    .line 15
    .line 16
    return-void
.end method
