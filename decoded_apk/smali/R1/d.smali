.class public abstract LR1/d;
.super Landroid/app/Activity;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/k;


# static fields
.field public static final j:I


# instance fields
.field public f:Z

.field public g:LR1/g;

.field public final h:Landroidx/lifecycle/m;

.field public final i:Landroid/window/OnBackInvokedCallback;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Landroid/view/View;->generateViewId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sput v0, LR1/d;->j:I

    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, LR1/d;->f:Z

    .line 6
    .line 7
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 8
    .line 9
    const/16 v1, 0x21

    .line 10
    .line 11
    if-ge v0, v1, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/16 v1, 0x22

    .line 16
    .line 17
    if-lt v0, v1, :cond_1

    .line 18
    .line 19
    new-instance v0, LR1/c;

    .line 20
    .line 21
    invoke-direct {v0, p0}, LR1/c;-><init>(LR1/d;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    new-instance v0, LR1/b;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-direct {v0, v1, p0}, LR1/b;-><init>(ILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    iput-object v0, p0, LR1/d;->i:Landroid/window/OnBackInvokedCallback;

    .line 32
    .line 33
    new-instance v0, Landroidx/lifecycle/m;

    .line 34
    .line 35
    invoke-direct {v0, p0}, Landroidx/lifecycle/m;-><init>(Landroidx/lifecycle/k;)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, LR1/d;->h:Landroidx/lifecycle/m;

    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v0, v0, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 6
    .line 7
    and-int/lit8 v0, v0, 0x2

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v1, "android.intent.action.RUN"

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Landroid/content/Intent;->getDataString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    return-object v0

    .line 38
    :cond_0
    const/4 v0, 0x0

    .line 39
    return-object v0
.end method

.method public final d()I
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "background_mode"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_3

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    const-string v1, "opaque"

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    const/4 v0, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const-string v1, "transparent"

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    const/4 v0, 0x2

    .line 42
    :goto_0
    return v0

    .line 43
    :cond_1
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 44
    .line 45
    const-string v2, "No enum constant io.flutter.embedding.android.FlutterActivityLaunchConfigs.BackgroundMode."

    .line 46
    .line 47
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw v1

    .line 55
    :cond_2
    new-instance v0, Ljava/lang/NullPointerException;

    .line 56
    .line 57
    const-string v1, "Name is null"

    .line 58
    .line 59
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw v0

    .line 63
    :cond_3
    const/4 v0, 0x1

    .line 64
    return v0
.end method

.method public final e()Landroidx/lifecycle/m;
    .locals 1

    .line 1
    iget-object v0, p0, LR1/d;->h:Landroidx/lifecycle/m;

    .line 2
    .line 3
    return-object v0
.end method

.method public final f()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "cached_engine_id"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final g()Ljava/lang/String;
    .locals 3

    .line 1
    const-string v0, "main"

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v2, "dart_entrypoint"

    .line 8
    .line 9
    invoke-virtual {v1, v2}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    return-object v0

    .line 24
    :cond_0
    :try_start_0
    invoke-virtual {p0}, LR1/d;->i()Landroid/os/Bundle;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    const-string v2, "io.flutter.Entrypoint"

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v1, 0x0

    .line 38
    :goto_0
    if-eqz v1, :cond_2

    .line 39
    .line 40
    move-object v0, v1

    .line 41
    :catch_0
    :cond_2
    return-object v0
.end method

.method public final h()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "route"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    :try_start_0
    invoke-virtual {p0}, LR1/d;->i()Landroid/os/Bundle;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    const-string v2, "io.flutter.InitialRoute"

    .line 30
    .line 31
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    :catch_0
    :cond_1
    return-object v0
.end method

.method public final i()Landroid/os/Bundle;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroid/app/Activity;->getComponentName()Landroid/content/ComponentName;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/16 v2, 0x80

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Landroid/content/pm/PackageManager;->getActivityInfo(Landroid/content/ComponentName;I)Landroid/content/pm/ActivityInfo;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v0, v0, Landroid/content/pm/ActivityInfo;->metaData:Landroid/os/Bundle;

    .line 16
    .line 17
    return-object v0
.end method

.method public final j(Z)V
    .locals 2

    .line 1
    const/16 v0, 0x21

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-boolean v1, p0, LR1/d;->f:Z

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 10
    .line 11
    if-lt p1, v0, :cond_1

    .line 12
    .line 13
    invoke-static {p0}, LC/c;->f(LR1/d;)Landroid/window/OnBackInvokedDispatcher;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object v0, p0, LR1/d;->i:Landroid/window/OnBackInvokedCallback;

    .line 18
    .line 19
    invoke-static {p1, v0}, LC/c;->p(Landroid/window/OnBackInvokedDispatcher;Landroid/window/OnBackInvokedCallback;)V

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    iput-boolean p1, p0, LR1/d;->f:Z

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    if-nez p1, :cond_1

    .line 27
    .line 28
    iget-boolean p1, p0, LR1/d;->f:Z

    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 33
    .line 34
    if-lt p1, v0, :cond_1

    .line 35
    .line 36
    invoke-static {p0}, LC/c;->f(LR1/d;)Landroid/window/OnBackInvokedDispatcher;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iget-object v0, p0, LR1/d;->i:Landroid/window/OnBackInvokedCallback;

    .line 41
    .line 42
    invoke-static {p1, v0}, LC/c;->n(Landroid/window/OnBackInvokedDispatcher;Landroid/window/OnBackInvokedCallback;)V

    .line 43
    .line 44
    .line 45
    const/4 p1, 0x0

    .line 46
    iput-boolean p1, p0, LR1/d;->f:Z

    .line 47
    .line 48
    :cond_1
    :goto_0
    return-void
.end method

.method public final k()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "destroy_engine_with_activity"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-virtual {p0}, LR1/d;->f()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    iget-object v2, p0, LR1/d;->g:LR1/g;

    .line 19
    .line 20
    iget-boolean v2, v2, LR1/g;->g:Z

    .line 21
    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const/4 v2, 0x1

    .line 30
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    :cond_1
    :goto_0
    return v0
.end method

.method public final l()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "enable_state_restoration"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    return v0

    .line 23
    :cond_0
    invoke-virtual {p0}, LR1/d;->f()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    return v2

    .line 30
    :cond_1
    const/4 v0, 0x1

    .line 31
    return v0
.end method

.method public final m(Ljava/lang/String;)Z
    .locals 5

    .line 1
    iget-object v0, p0, LR1/d;->g:LR1/g;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, " "

    .line 5
    .line 6
    const-string v3, "FlutterActivity "

    .line 7
    .line 8
    const-string v4, "FlutterActivity"

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    new-instance v0, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string p1, " called after release."

    .line 31
    .line 32
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-static {v4, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 40
    .line 41
    .line 42
    return v1

    .line 43
    :cond_0
    iget-boolean v0, v0, LR1/g;->j:Z

    .line 44
    .line 45
    if-nez v0, :cond_1

    .line 46
    .line 47
    new-instance v0, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string p1, " called after detach."

    .line 66
    .line 67
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-static {v4, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 75
    .line 76
    .line 77
    return v1

    .line 78
    :cond_1
    const/4 p1, 0x1

    .line 79
    return p1
.end method

.method public final onActivityResult(IILandroid/content/Intent;)V
    .locals 2

    .line 1
    const-string v0, "onActivityResult"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LR1/d;->m(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    iget-object v0, p0, LR1/d;->g:LR1/g;

    .line 10
    .line 11
    invoke-virtual {v0}, LR1/g;->c()V

    .line 12
    .line 13
    .line 14
    iget-object v1, v0, LR1/g;->b:LS1/c;

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-static {p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    iget-object v0, v0, LR1/g;->b:LS1/c;

    .line 22
    .line 23
    iget-object v0, v0, LS1/c;->d:LS1/d;

    .line 24
    .line 25
    invoke-virtual {v0}, LS1/d;->f()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    const-string v1, "FlutterEngineConnectionRegistry#onActivityResult"

    .line 32
    .line 33
    invoke-static {v1}, Ln2/a;->b(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :try_start_0
    iget-object v0, v0, LS1/d;->g:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v0, Le1/n;

    .line 39
    .line 40
    invoke-virtual {v0, p1, p2, p3}, Le1/n;->n(IILandroid/content/Intent;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    .line 42
    .line 43
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :catchall_0
    move-exception p1

    .line 48
    :try_start_1
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :catchall_1
    move-exception p2

    .line 53
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 54
    .line 55
    .line 56
    :goto_0
    throw p1

    .line 57
    :cond_0
    const-string p1, "FlutterEngineCxnRegstry"

    .line 58
    .line 59
    const-string p2, "Attempted to notify ActivityAware plugins of onActivityResult, but no Activity was attached."

    .line 60
    .line 61
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_1
    const-string p1, "FlutterActivityAndFragmentDelegate"

    .line 66
    .line 67
    const-string p2, "onActivityResult() invoked before FlutterFragment was attached to an Activity."

    .line 68
    .line 69
    invoke-static {p1, p2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 70
    .line 71
    .line 72
    :cond_2
    :goto_1
    return-void
.end method

.method public final onBackPressed()V
    .locals 3

    .line 1
    const-string v0, "onBackPressed"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LR1/d;->m(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, LR1/d;->g:LR1/g;

    .line 10
    .line 11
    invoke-virtual {v0}, LR1/g;->c()V

    .line 12
    .line 13
    .line 14
    iget-object v0, v0, LR1/g;->b:LS1/c;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object v0, v0, LS1/c;->i:LC/k;

    .line 19
    .line 20
    iget-object v0, v0, LC/k;->g:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v0, LC0/d;

    .line 23
    .line 24
    const-string v1, "popRoute"

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-virtual {v0, v1, v2, v2}, LC0/d;->G(Ljava/lang/String;Ljava/lang/Object;Lb2/n;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const-string v0, "FlutterActivityAndFragmentDelegate"

    .line 32
    .line 33
    const-string v1, "Invoked onBackPressed() before FlutterFragment was attached to an Activity."

    .line 34
    .line 35
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 36
    .line 37
    .line 38
    :cond_1
    :goto_0
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 13

    .line 1
    :try_start_0
    invoke-virtual {p0}, LR1/d;->i()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v1, "io.flutter.embedding.android.NormalTheme"

    .line 8
    .line 9
    const/4 v2, -0x1

    .line 10
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eq v0, v2, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroid/content/Context;->setTheme(I)V
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catch_0
    const-string v0, "FlutterActivity"

    .line 21
    .line 22
    const-string v1, "Could not read meta-data for FlutterActivity. Using the launch theme as normal theme."

    .line 23
    .line 24
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 25
    .line 26
    .line 27
    :cond_0
    :goto_0
    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    .line 28
    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    const-string v0, "enableOnBackInvokedCallbackState"

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    invoke-virtual {p0, v0}, LR1/d;->j(Z)V

    .line 39
    .line 40
    .line 41
    :cond_1
    new-instance v0, LR1/g;

    .line 42
    .line 43
    invoke-direct {v0, p0}, LR1/g;-><init>(LR1/d;)V

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, LR1/d;->g:LR1/g;

    .line 47
    .line 48
    invoke-virtual {v0}, LR1/g;->c()V

    .line 49
    .line 50
    .line 51
    iget-object v1, v0, LR1/g;->b:LS1/c;

    .line 52
    .line 53
    const/4 v2, 0x0

    .line 54
    const/4 v3, 0x1

    .line 55
    const/4 v4, 0x0

    .line 56
    if-nez v1, :cond_9

    .line 57
    .line 58
    iget-object v1, v0, LR1/g;->a:LR1/d;

    .line 59
    .line 60
    invoke-virtual {v1}, LR1/d;->f()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    if-eqz v1, :cond_4

    .line 65
    .line 66
    sget-object v5, LS1/h;->c:LS1/h;

    .line 67
    .line 68
    if-nez v5, :cond_2

    .line 69
    .line 70
    new-instance v5, LS1/h;

    .line 71
    .line 72
    const/4 v6, 0x1

    .line 73
    invoke-direct {v5, v6}, LS1/h;-><init>(I)V

    .line 74
    .line 75
    .line 76
    sput-object v5, LS1/h;->c:LS1/h;

    .line 77
    .line 78
    :cond_2
    sget-object v5, LS1/h;->c:LS1/h;

    .line 79
    .line 80
    iget-object v5, v5, LS1/h;->a:Ljava/util/HashMap;

    .line 81
    .line 82
    invoke-virtual {v5, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    check-cast v5, LS1/c;

    .line 87
    .line 88
    iput-object v5, v0, LR1/g;->b:LS1/c;

    .line 89
    .line 90
    iput-boolean v3, v0, LR1/g;->g:Z

    .line 91
    .line 92
    if-eqz v5, :cond_3

    .line 93
    .line 94
    goto/16 :goto_4

    .line 95
    .line 96
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 97
    .line 98
    const-string v0, "The requested cached FlutterEngine did not exist in the FlutterEngineCache: \'"

    .line 99
    .line 100
    const-string v2, "\'"

    .line 101
    .line 102
    invoke-static {v0, v1, v2}, Lk/d0;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    throw p1

    .line 110
    :cond_4
    iget-object v1, v0, LR1/g;->a:LR1/d;

    .line 111
    .line 112
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 113
    .line 114
    .line 115
    iput-object v4, v0, LR1/g;->b:LS1/c;

    .line 116
    .line 117
    iget-object v1, v0, LR1/g;->a:LR1/d;

    .line 118
    .line 119
    invoke-virtual {v1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    const-string v5, "cached_engine_group_id"

    .line 124
    .line 125
    invoke-virtual {v1, v5}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    if-eqz v1, :cond_8

    .line 130
    .line 131
    sget-object v5, LS1/h;->b:LS1/h;

    .line 132
    .line 133
    if-nez v5, :cond_6

    .line 134
    .line 135
    const-class v5, LS1/h;

    .line 136
    .line 137
    monitor-enter v5

    .line 138
    :try_start_1
    sget-object v6, LS1/h;->b:LS1/h;

    .line 139
    .line 140
    if-nez v6, :cond_5

    .line 141
    .line 142
    new-instance v6, LS1/h;

    .line 143
    .line 144
    const/4 v7, 0x0

    .line 145
    invoke-direct {v6, v7}, LS1/h;-><init>(I)V

    .line 146
    .line 147
    .line 148
    sput-object v6, LS1/h;->b:LS1/h;

    .line 149
    .line 150
    goto :goto_1

    .line 151
    :catchall_0
    move-exception p1

    .line 152
    goto :goto_2

    .line 153
    :cond_5
    :goto_1
    monitor-exit v5

    .line 154
    goto :goto_3

    .line 155
    :goto_2
    monitor-exit v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 156
    throw p1

    .line 157
    :cond_6
    :goto_3
    sget-object v5, LS1/h;->b:LS1/h;

    .line 158
    .line 159
    iget-object v5, v5, LS1/h;->a:Ljava/util/HashMap;

    .line 160
    .line 161
    invoke-virtual {v5, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v5

    .line 165
    check-cast v5, LS1/g;

    .line 166
    .line 167
    if-eqz v5, :cond_7

    .line 168
    .line 169
    new-instance v1, LS1/f;

    .line 170
    .line 171
    iget-object v6, v0, LR1/g;->a:LR1/d;

    .line 172
    .line 173
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 174
    .line 175
    .line 176
    invoke-direct {v1, v6}, LS1/f;-><init>(LR1/d;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v0, v1}, LR1/g;->a(LS1/f;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v5, v1}, LS1/g;->a(LS1/f;)LS1/c;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    iput-object v1, v0, LR1/g;->b:LS1/c;

    .line 187
    .line 188
    iput-boolean v2, v0, LR1/g;->g:Z

    .line 189
    .line 190
    goto :goto_4

    .line 191
    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 192
    .line 193
    const-string v0, "The requested cached FlutterEngineGroup did not exist in the FlutterEngineGroupCache: \'"

    .line 194
    .line 195
    const-string v2, "\'"

    .line 196
    .line 197
    invoke-static {v0, v1, v2}, Lk/d0;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    throw p1

    .line 205
    :cond_8
    new-instance v1, LS1/g;

    .line 206
    .line 207
    iget-object v5, v0, LR1/g;->a:LR1/d;

    .line 208
    .line 209
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 210
    .line 211
    .line 212
    iget-object v6, v0, LR1/g;->a:LR1/d;

    .line 213
    .line 214
    invoke-virtual {v6}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 215
    .line 216
    .line 217
    move-result-object v6

    .line 218
    invoke-static {v6}, LC/k;->c(Landroid/content/Intent;)LC/k;

    .line 219
    .line 220
    .line 221
    move-result-object v6

    .line 222
    invoke-virtual {v6}, LC/k;->C()[Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v6

    .line 226
    invoke-direct {v1, v5, v6}, LS1/g;-><init>(LR1/d;[Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    new-instance v5, LS1/f;

    .line 230
    .line 231
    iget-object v6, v0, LR1/g;->a:LR1/d;

    .line 232
    .line 233
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 234
    .line 235
    .line 236
    invoke-direct {v5, v6}, LS1/f;-><init>(LR1/d;)V

    .line 237
    .line 238
    .line 239
    iput-boolean v2, v5, LS1/f;->e:Z

    .line 240
    .line 241
    iget-object v6, v0, LR1/g;->a:LR1/d;

    .line 242
    .line 243
    invoke-virtual {v6}, LR1/d;->l()Z

    .line 244
    .line 245
    .line 246
    move-result v6

    .line 247
    iput-boolean v6, v5, LS1/f;->f:Z

    .line 248
    .line 249
    invoke-virtual {v0, v5}, LR1/g;->a(LS1/f;)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {v1, v5}, LS1/g;->a(LS1/f;)LS1/c;

    .line 253
    .line 254
    .line 255
    move-result-object v1

    .line 256
    iput-object v1, v0, LR1/g;->b:LS1/c;

    .line 257
    .line 258
    iput-boolean v2, v0, LR1/g;->g:Z

    .line 259
    .line 260
    :cond_9
    :goto_4
    iget-object v1, v0, LR1/g;->a:LR1/d;

    .line 261
    .line 262
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 263
    .line 264
    .line 265
    iget-object v1, v0, LR1/g;->b:LS1/c;

    .line 266
    .line 267
    iget-object v1, v1, LS1/c;->d:LS1/d;

    .line 268
    .line 269
    iget-object v5, v0, LR1/g;->a:LR1/d;

    .line 270
    .line 271
    iget-object v5, v5, LR1/d;->h:Landroidx/lifecycle/m;

    .line 272
    .line 273
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 274
    .line 275
    .line 276
    const-string v6, "FlutterEngineConnectionRegistry#attachToActivity"

    .line 277
    .line 278
    invoke-static {v6}, Ln2/a;->b(Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    :try_start_2
    iget-object v6, v1, LS1/d;->f:Ljava/lang/Object;

    .line 282
    .line 283
    check-cast v6, LR1/g;

    .line 284
    .line 285
    if-eqz v6, :cond_a

    .line 286
    .line 287
    invoke-virtual {v6}, LR1/g;->b()V

    .line 288
    .line 289
    .line 290
    goto :goto_5

    .line 291
    :catchall_1
    move-exception p1

    .line 292
    goto/16 :goto_1a

    .line 293
    .line 294
    :cond_a
    :goto_5
    invoke-virtual {v1}, LS1/d;->e()V

    .line 295
    .line 296
    .line 297
    iput-object v0, v1, LS1/d;->f:Ljava/lang/Object;

    .line 298
    .line 299
    iget-object v6, v0, LR1/g;->a:LR1/d;

    .line 300
    .line 301
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 302
    .line 303
    .line 304
    invoke-virtual {v1, v6, v5}, LS1/d;->b(LR1/d;Landroidx/lifecycle/m;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 305
    .line 306
    .line 307
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 308
    .line 309
    .line 310
    iget-object v1, v0, LR1/g;->a:LR1/d;

    .line 311
    .line 312
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 313
    .line 314
    .line 315
    iget-object v5, v0, LR1/g;->a:LR1/d;

    .line 316
    .line 317
    iget-object v6, v0, LR1/g;->b:LS1/c;

    .line 318
    .line 319
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 320
    .line 321
    .line 322
    new-instance v7, Lio/flutter/plugin/platform/f;

    .line 323
    .line 324
    iget-object v6, v6, LS1/c;->l:Lz1/g;

    .line 325
    .line 326
    invoke-direct {v7, v5, v6, v5}, Lio/flutter/plugin/platform/f;-><init>(LR1/d;Lz1/g;LR1/d;)V

    .line 327
    .line 328
    .line 329
    iput-object v7, v0, LR1/g;->d:Lio/flutter/plugin/platform/f;

    .line 330
    .line 331
    iget-object v5, v0, LR1/g;->a:LR1/d;

    .line 332
    .line 333
    iget-object v6, v0, LR1/g;->b:LS1/c;

    .line 334
    .line 335
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 336
    .line 337
    .line 338
    new-instance v5, LE1/b;

    .line 339
    .line 340
    iget-object v6, v6, LS1/c;->n:LK1/c;

    .line 341
    .line 342
    sget v7, LR1/d;->j:I

    .line 343
    .line 344
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 345
    .line 346
    .line 347
    iput-object v1, v5, LE1/b;->b:Ljava/lang/Object;

    .line 348
    .line 349
    iput v7, v5, LE1/b;->a:I

    .line 350
    .line 351
    iput-object v6, v5, LE1/b;->c:Ljava/lang/Object;

    .line 352
    .line 353
    iput-object v5, v6, LK1/c;->g:Ljava/lang/Object;

    .line 354
    .line 355
    iput-object v5, v0, LR1/g;->e:LE1/b;

    .line 356
    .line 357
    iget-object v1, v0, LR1/g;->a:LR1/d;

    .line 358
    .line 359
    iget-object v5, v0, LR1/g;->b:LS1/c;

    .line 360
    .line 361
    iget-object v1, v1, LR1/d;->g:LR1/g;

    .line 362
    .line 363
    iget-boolean v1, v1, LR1/g;->g:Z

    .line 364
    .line 365
    if-eqz v1, :cond_b

    .line 366
    .line 367
    goto :goto_6

    .line 368
    :cond_b
    invoke-static {v5}, LM0/a;->z(LS1/c;)V

    .line 369
    .line 370
    .line 371
    :goto_6
    iput-boolean v3, v0, LR1/g;->j:Z

    .line 372
    .line 373
    iget-object v0, p0, LR1/d;->g:LR1/g;

    .line 374
    .line 375
    invoke-virtual {v0}, LR1/g;->c()V

    .line 376
    .line 377
    .line 378
    if-eqz p1, :cond_c

    .line 379
    .line 380
    const-string v1, "plugins"

    .line 381
    .line 382
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 383
    .line 384
    .line 385
    const-string v1, "framework"

    .line 386
    .line 387
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getByteArray(Ljava/lang/String;)[B

    .line 388
    .line 389
    .line 390
    move-result-object p1

    .line 391
    goto :goto_7

    .line 392
    :cond_c
    move-object p1, v4

    .line 393
    :goto_7
    iget-object v1, v0, LR1/g;->a:LR1/d;

    .line 394
    .line 395
    invoke-virtual {v1}, LR1/d;->l()Z

    .line 396
    .line 397
    .line 398
    move-result v1

    .line 399
    if-eqz v1, :cond_f

    .line 400
    .line 401
    iget-object v1, v0, LR1/g;->b:LS1/c;

    .line 402
    .line 403
    iget-object v1, v1, LS1/c;->k:La2/j;

    .line 404
    .line 405
    iput-boolean v3, v1, La2/j;->e:Z

    .line 406
    .line 407
    iget-object v5, v1, La2/j;->d:LM1/c;

    .line 408
    .line 409
    if-eqz v5, :cond_d

    .line 410
    .line 411
    invoke-static {p1}, La2/j;->a([B)Ljava/util/HashMap;

    .line 412
    .line 413
    .line 414
    move-result-object v6

    .line 415
    invoke-virtual {v5, v6}, LM1/c;->b(Ljava/lang/Object;)V

    .line 416
    .line 417
    .line 418
    iput-object v4, v1, La2/j;->d:LM1/c;

    .line 419
    .line 420
    iput-object p1, v1, La2/j;->b:[B

    .line 421
    .line 422
    goto :goto_8

    .line 423
    :cond_d
    iget-boolean v5, v1, La2/j;->f:Z

    .line 424
    .line 425
    if-eqz v5, :cond_e

    .line 426
    .line 427
    invoke-static {p1}, La2/j;->a([B)Ljava/util/HashMap;

    .line 428
    .line 429
    .line 430
    move-result-object v5

    .line 431
    new-instance v6, LM1/c;

    .line 432
    .line 433
    const/4 v7, 0x1

    .line 434
    invoke-direct {v6, v1, v7, p1}, LM1/c;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 435
    .line 436
    .line 437
    iget-object p1, v1, La2/j;->c:LC0/d;

    .line 438
    .line 439
    const-string v1, "push"

    .line 440
    .line 441
    invoke-virtual {p1, v1, v5, v6}, LC0/d;->G(Ljava/lang/String;Ljava/lang/Object;Lb2/n;)V

    .line 442
    .line 443
    .line 444
    goto :goto_8

    .line 445
    :cond_e
    iput-object p1, v1, La2/j;->b:[B

    .line 446
    .line 447
    :cond_f
    :goto_8
    iget-object p1, v0, LR1/g;->a:LR1/d;

    .line 448
    .line 449
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 450
    .line 451
    .line 452
    iget-object p1, v0, LR1/g;->b:LS1/c;

    .line 453
    .line 454
    iget-object p1, p1, LS1/c;->d:LS1/d;

    .line 455
    .line 456
    invoke-virtual {p1}, LS1/d;->f()Z

    .line 457
    .line 458
    .line 459
    move-result v0

    .line 460
    if-eqz v0, :cond_12

    .line 461
    .line 462
    const-string v0, "FlutterEngineConnectionRegistry#onRestoreInstanceState"

    .line 463
    .line 464
    invoke-static {v0}, Ln2/a;->b(Ljava/lang/String;)V

    .line 465
    .line 466
    .line 467
    :try_start_3
    iget-object p1, p1, LS1/d;->g:Ljava/lang/Object;

    .line 468
    .line 469
    check-cast p1, Le1/n;

    .line 470
    .line 471
    iget-object p1, p1, Le1/n;->f:Ljava/lang/Object;

    .line 472
    .line 473
    check-cast p1, Ljava/util/HashSet;

    .line 474
    .line 475
    invoke-virtual {p1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 476
    .line 477
    .line 478
    move-result-object p1

    .line 479
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 480
    .line 481
    .line 482
    move-result v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 483
    if-nez v0, :cond_10

    .line 484
    .line 485
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 486
    .line 487
    .line 488
    goto :goto_b

    .line 489
    :cond_10
    :try_start_4
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 490
    .line 491
    .line 492
    move-result-object p1

    .line 493
    if-nez p1, :cond_11

    .line 494
    .line 495
    throw v4

    .line 496
    :catchall_2
    move-exception p1

    .line 497
    goto :goto_9

    .line 498
    :cond_11
    new-instance p1, Ljava/lang/ClassCastException;

    .line 499
    .line 500
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 501
    .line 502
    .line 503
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 504
    :goto_9
    :try_start_5
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 505
    .line 506
    .line 507
    goto :goto_a

    .line 508
    :catchall_3
    move-exception v0

    .line 509
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 510
    .line 511
    .line 512
    :goto_a
    throw p1

    .line 513
    :cond_12
    const-string p1, "FlutterEngineCxnRegstry"

    .line 514
    .line 515
    const-string v0, "Attempted to notify ActivityAware plugins of onRestoreInstanceState, but no Activity was attached."

    .line 516
    .line 517
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 518
    .line 519
    .line 520
    :goto_b
    iget-object p1, p0, LR1/d;->h:Landroidx/lifecycle/m;

    .line 521
    .line 522
    sget-object v0, Landroidx/lifecycle/e;->ON_CREATE:Landroidx/lifecycle/e;

    .line 523
    .line 524
    invoke-virtual {p1, v0}, Landroidx/lifecycle/m;->e(Landroidx/lifecycle/e;)V

    .line 525
    .line 526
    .line 527
    invoke-virtual {p0}, LR1/d;->d()I

    .line 528
    .line 529
    .line 530
    move-result p1

    .line 531
    const/4 v0, 0x2

    .line 532
    if-ne p1, v0, :cond_13

    .line 533
    .line 534
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 535
    .line 536
    .line 537
    move-result-object p1

    .line 538
    new-instance v1, Landroid/graphics/drawable/ColorDrawable;

    .line 539
    .line 540
    invoke-direct {v1, v2}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 541
    .line 542
    .line 543
    invoke-virtual {p1, v1}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 544
    .line 545
    .line 546
    :cond_13
    iget-object p1, p0, LR1/d;->g:LR1/g;

    .line 547
    .line 548
    invoke-virtual {p0}, LR1/d;->d()I

    .line 549
    .line 550
    .line 551
    move-result v1

    .line 552
    if-ne v1, v3, :cond_14

    .line 553
    .line 554
    move v0, v3

    .line 555
    :cond_14
    if-ne v0, v3, :cond_15

    .line 556
    .line 557
    move v0, v3

    .line 558
    goto :goto_c

    .line 559
    :cond_15
    move v0, v2

    .line 560
    :goto_c
    invoke-virtual {p1}, LR1/g;->c()V

    .line 561
    .line 562
    .line 563
    iget-object v1, p1, LR1/g;->a:LR1/d;

    .line 564
    .line 565
    invoke-virtual {v1}, LR1/d;->d()I

    .line 566
    .line 567
    .line 568
    move-result v1

    .line 569
    if-ne v1, v3, :cond_17

    .line 570
    .line 571
    new-instance v1, LR1/j;

    .line 572
    .line 573
    iget-object v4, p1, LR1/g;->a:LR1/d;

    .line 574
    .line 575
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 576
    .line 577
    .line 578
    iget-object v5, p1, LR1/g;->a:LR1/d;

    .line 579
    .line 580
    invoke-virtual {v5}, LR1/d;->d()I

    .line 581
    .line 582
    .line 583
    move-result v5

    .line 584
    if-ne v5, v3, :cond_16

    .line 585
    .line 586
    move v5, v2

    .line 587
    goto :goto_d

    .line 588
    :cond_16
    move v5, v3

    .line 589
    :goto_d
    invoke-direct {v1, v4, v5}, LR1/j;-><init>(LR1/d;Z)V

    .line 590
    .line 591
    .line 592
    iget-object v4, p1, LR1/g;->a:LR1/d;

    .line 593
    .line 594
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 595
    .line 596
    .line 597
    new-instance v4, LR1/o;

    .line 598
    .line 599
    iget-object v5, p1, LR1/g;->a:LR1/d;

    .line 600
    .line 601
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 602
    .line 603
    .line 604
    invoke-direct {v4, v5, v1}, LR1/o;-><init>(LR1/d;LR1/j;)V

    .line 605
    .line 606
    .line 607
    iput-object v4, p1, LR1/g;->c:LR1/o;

    .line 608
    .line 609
    goto :goto_f

    .line 610
    :cond_17
    new-instance v1, LR1/l;

    .line 611
    .line 612
    iget-object v4, p1, LR1/g;->a:LR1/d;

    .line 613
    .line 614
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 615
    .line 616
    .line 617
    const/4 v5, 0x0

    .line 618
    invoke-direct {v1, v4, v5}, Landroid/view/TextureView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 619
    .line 620
    .line 621
    const/4 v4, 0x0

    .line 622
    iput-boolean v4, v1, LR1/l;->f:Z

    .line 623
    .line 624
    iput-boolean v4, v1, LR1/l;->g:Z

    .line 625
    .line 626
    new-instance v4, LR1/k;

    .line 627
    .line 628
    invoke-direct {v4, v1}, LR1/k;-><init>(LR1/l;)V

    .line 629
    .line 630
    .line 631
    invoke-virtual {v1, v4}, Landroid/view/TextureView;->setSurfaceTextureListener(Landroid/view/TextureView$SurfaceTextureListener;)V

    .line 632
    .line 633
    .line 634
    iget-object v4, p1, LR1/g;->a:LR1/d;

    .line 635
    .line 636
    invoke-virtual {v4}, LR1/d;->d()I

    .line 637
    .line 638
    .line 639
    move-result v4

    .line 640
    if-ne v4, v3, :cond_18

    .line 641
    .line 642
    move v4, v3

    .line 643
    goto :goto_e

    .line 644
    :cond_18
    move v4, v2

    .line 645
    :goto_e
    invoke-virtual {v1, v4}, Landroid/view/TextureView;->setOpaque(Z)V

    .line 646
    .line 647
    .line 648
    iget-object v4, p1, LR1/g;->a:LR1/d;

    .line 649
    .line 650
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 651
    .line 652
    .line 653
    new-instance v4, LR1/o;

    .line 654
    .line 655
    iget-object v5, p1, LR1/g;->a:LR1/d;

    .line 656
    .line 657
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 658
    .line 659
    .line 660
    invoke-direct {v4, v5, v1}, LR1/o;-><init>(LR1/d;LR1/l;)V

    .line 661
    .line 662
    .line 663
    iput-object v4, p1, LR1/g;->c:LR1/o;

    .line 664
    .line 665
    :goto_f
    iget-object v1, p1, LR1/g;->c:LR1/o;

    .line 666
    .line 667
    iget-object v4, p1, LR1/g;->l:LR1/e;

    .line 668
    .line 669
    iget-object v1, v1, LR1/o;->k:Ljava/util/HashSet;

    .line 670
    .line 671
    invoke-virtual {v1, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 672
    .line 673
    .line 674
    iget-object v1, p1, LR1/g;->a:LR1/d;

    .line 675
    .line 676
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 677
    .line 678
    .line 679
    iget-object v1, p1, LR1/g;->c:LR1/o;

    .line 680
    .line 681
    iget-object v10, p1, LR1/g;->b:LS1/c;

    .line 682
    .line 683
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 684
    .line 685
    .line 686
    invoke-static {v10}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 687
    .line 688
    .line 689
    invoke-virtual {v1}, LR1/o;->c()Z

    .line 690
    .line 691
    .line 692
    move-result v4

    .line 693
    if-eqz v4, :cond_1a

    .line 694
    .line 695
    iget-object v4, v1, LR1/o;->m:LS1/c;

    .line 696
    .line 697
    if-ne v10, v4, :cond_19

    .line 698
    .line 699
    goto/16 :goto_18

    .line 700
    .line 701
    :cond_19
    invoke-virtual {v1}, LR1/o;->a()V

    .line 702
    .line 703
    .line 704
    :cond_1a
    iput-object v10, v1, LR1/o;->m:LS1/c;

    .line 705
    .line 706
    iget-object v4, v10, LS1/c;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 707
    .line 708
    iget-boolean v5, v4, Lio/flutter/embedding/engine/renderer/j;->d:Z

    .line 709
    .line 710
    iput-boolean v5, v1, LR1/o;->l:Z

    .line 711
    .line 712
    iget-object v5, v1, LR1/o;->i:Landroid/view/View;

    .line 713
    .line 714
    invoke-interface {v5, v4}, Lio/flutter/embedding/engine/renderer/l;->a(Lio/flutter/embedding/engine/renderer/j;)V

    .line 715
    .line 716
    .line 717
    iget-object v11, v1, LR1/o;->A:LR1/e;

    .line 718
    .line 719
    invoke-virtual {v4, v11}, Lio/flutter/embedding/engine/renderer/j;->a(Lio/flutter/embedding/engine/renderer/k;)V

    .line 720
    .line 721
    .line 722
    new-instance v4, Lb2/a;

    .line 723
    .line 724
    iget-object v5, v1, LR1/o;->m:LS1/c;

    .line 725
    .line 726
    iget-object v5, v5, LS1/c;->h:LK1/c;

    .line 727
    .line 728
    invoke-direct {v4, v1, v5}, Lb2/a;-><init>(Ld2/a;LK1/c;)V

    .line 729
    .line 730
    .line 731
    iput-object v4, v1, LR1/o;->o:Lb2/a;

    .line 732
    .line 733
    new-instance v12, Lio/flutter/plugin/editing/j;

    .line 734
    .line 735
    iget-object v4, v1, LR1/o;->m:LS1/c;

    .line 736
    .line 737
    iget-object v6, v4, LS1/c;->r:Lz1/g;

    .line 738
    .line 739
    iget-object v8, v4, LS1/c;->s:Lio/flutter/plugin/platform/q;

    .line 740
    .line 741
    iget-object v9, v4, LS1/c;->t:Lio/flutter/plugin/platform/p;

    .line 742
    .line 743
    iget-object v7, v4, LS1/c;->m:LK1/c;

    .line 744
    .line 745
    move-object v4, v12

    .line 746
    move-object v5, v1

    .line 747
    invoke-direct/range {v4 .. v9}, Lio/flutter/plugin/editing/j;-><init>(Landroid/view/View;Lz1/g;LK1/c;Lio/flutter/plugin/platform/q;Lio/flutter/plugin/platform/p;)V

    .line 748
    .line 749
    .line 750
    iput-object v12, v1, LR1/o;->p:Lio/flutter/plugin/editing/j;

    .line 751
    .line 752
    :try_start_6
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 753
    .line 754
    .line 755
    move-result-object v4

    .line 756
    const-string v5, "textservices"

    .line 757
    .line 758
    invoke-virtual {v4, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 759
    .line 760
    .line 761
    move-result-object v4

    .line 762
    check-cast v4, Landroid/view/textservice/TextServicesManager;

    .line 763
    .line 764
    iput-object v4, v1, LR1/o;->v:Landroid/view/textservice/TextServicesManager;

    .line 765
    .line 766
    new-instance v5, Lio/flutter/plugin/editing/g;

    .line 767
    .line 768
    iget-object v6, v1, LR1/o;->m:LS1/c;

    .line 769
    .line 770
    iget-object v6, v6, LS1/c;->p:LK1/c;

    .line 771
    .line 772
    invoke-direct {v5, v4, v6}, Lio/flutter/plugin/editing/g;-><init>(Landroid/view/textservice/TextServicesManager;LK1/c;)V

    .line 773
    .line 774
    .line 775
    iput-object v5, v1, LR1/o;->q:Lio/flutter/plugin/editing/g;
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_1

    .line 776
    .line 777
    goto :goto_10

    .line 778
    :catch_1
    const-string v4, "FlutterView"

    .line 779
    .line 780
    const-string v5, "TextServicesManager not supported by device, spell check disabled."

    .line 781
    .line 782
    invoke-static {v4, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 783
    .line 784
    .line 785
    :goto_10
    new-instance v4, Lb2/a;

    .line 786
    .line 787
    iget-object v5, v1, LR1/o;->p:Lio/flutter/plugin/editing/j;

    .line 788
    .line 789
    iget-object v5, v5, Lio/flutter/plugin/editing/j;->b:Landroid/view/inputmethod/InputMethodManager;

    .line 790
    .line 791
    iget-object v6, v1, LR1/o;->m:LS1/c;

    .line 792
    .line 793
    iget-object v6, v6, LS1/c;->m:LK1/c;

    .line 794
    .line 795
    invoke-direct {v4, v1, v5, v6}, Lb2/a;-><init>(Landroid/view/View;Landroid/view/inputmethod/InputMethodManager;LK1/c;)V

    .line 796
    .line 797
    .line 798
    iget-object v4, v1, LR1/o;->m:LS1/c;

    .line 799
    .line 800
    iget-object v4, v4, LS1/c;->e:Lc2/a;

    .line 801
    .line 802
    iput-object v4, v1, LR1/o;->r:Lc2/a;

    .line 803
    .line 804
    new-instance v4, LC0/d;

    .line 805
    .line 806
    invoke-direct {v4, v1}, LC0/d;-><init>(LR1/x;)V

    .line 807
    .line 808
    .line 809
    iput-object v4, v1, LR1/o;->s:LC0/d;

    .line 810
    .line 811
    new-instance v4, LR1/a;

    .line 812
    .line 813
    iget-object v5, v1, LR1/o;->m:LS1/c;

    .line 814
    .line 815
    iget-object v5, v5, LS1/c;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 816
    .line 817
    invoke-direct {v4, v5, v2}, LR1/a;-><init>(Lio/flutter/embedding/engine/renderer/j;Z)V

    .line 818
    .line 819
    .line 820
    iput-object v4, v1, LR1/o;->t:LR1/a;

    .line 821
    .line 822
    new-instance v12, Lio/flutter/view/g;

    .line 823
    .line 824
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 825
    .line 826
    .line 827
    move-result-object v4

    .line 828
    const-string v5, "accessibility"

    .line 829
    .line 830
    invoke-virtual {v4, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 831
    .line 832
    .line 833
    move-result-object v4

    .line 834
    move-object v7, v4

    .line 835
    check-cast v7, Landroid/view/accessibility/AccessibilityManager;

    .line 836
    .line 837
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 838
    .line 839
    .line 840
    move-result-object v4

    .line 841
    invoke-virtual {v4}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 842
    .line 843
    .line 844
    move-result-object v8

    .line 845
    iget-object v9, v10, LS1/c;->u:Lb2/a;

    .line 846
    .line 847
    iget-object v6, v10, LS1/c;->f:LC0/d;

    .line 848
    .line 849
    move-object v4, v12

    .line 850
    move-object v5, v1

    .line 851
    invoke-direct/range {v4 .. v9}, Lio/flutter/view/g;-><init>(Landroid/view/View;LC0/d;Landroid/view/accessibility/AccessibilityManager;Landroid/content/ContentResolver;Lio/flutter/plugin/platform/j;)V

    .line 852
    .line 853
    .line 854
    iput-object v12, v1, LR1/o;->u:Lio/flutter/view/g;

    .line 855
    .line 856
    iget-object v4, v1, LR1/o;->y:LC/k;

    .line 857
    .line 858
    iput-object v4, v12, Lio/flutter/view/g;->s:LC/k;

    .line 859
    .line 860
    iget-object v4, v12, Lio/flutter/view/g;->c:Landroid/view/accessibility/AccessibilityManager;

    .line 861
    .line 862
    invoke-virtual {v4}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 863
    .line 864
    .line 865
    move-result v4

    .line 866
    iget-object v5, v1, LR1/o;->u:Lio/flutter/view/g;

    .line 867
    .line 868
    iget-object v5, v5, Lio/flutter/view/g;->c:Landroid/view/accessibility/AccessibilityManager;

    .line 869
    .line 870
    invoke-virtual {v5}, Landroid/view/accessibility/AccessibilityManager;->isTouchExplorationEnabled()Z

    .line 871
    .line 872
    .line 873
    move-result v5

    .line 874
    iget-object v6, v1, LR1/o;->m:LS1/c;

    .line 875
    .line 876
    iget-object v6, v6, LS1/c;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 877
    .line 878
    iget-object v6, v6, Lio/flutter/embedding/engine/renderer/j;->a:Lio/flutter/embedding/engine/FlutterJNI;

    .line 879
    .line 880
    invoke-virtual {v6}, Lio/flutter/embedding/engine/FlutterJNI;->getIsSoftwareRenderingEnabled()Z

    .line 881
    .line 882
    .line 883
    move-result v6

    .line 884
    if-nez v6, :cond_1c

    .line 885
    .line 886
    if-nez v4, :cond_1b

    .line 887
    .line 888
    if-nez v5, :cond_1b

    .line 889
    .line 890
    move v4, v3

    .line 891
    goto :goto_11

    .line 892
    :cond_1b
    move v4, v2

    .line 893
    :goto_11
    invoke-virtual {v1, v4}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 894
    .line 895
    .line 896
    goto :goto_12

    .line 897
    :cond_1c
    invoke-virtual {v1, v2}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 898
    .line 899
    .line 900
    :goto_12
    iget-object v4, v1, LR1/o;->m:LS1/c;

    .line 901
    .line 902
    iget-object v5, v4, LS1/c;->s:Lio/flutter/plugin/platform/q;

    .line 903
    .line 904
    iget-object v6, v1, LR1/o;->u:Lio/flutter/view/g;

    .line 905
    .line 906
    iget-object v7, v5, Lio/flutter/plugin/platform/q;->n:Lio/flutter/plugin/platform/a;

    .line 907
    .line 908
    iput-object v6, v7, Lio/flutter/plugin/platform/a;->a:Lio/flutter/view/g;

    .line 909
    .line 910
    new-instance v6, LR1/a;

    .line 911
    .line 912
    iget-object v4, v4, LS1/c;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 913
    .line 914
    invoke-direct {v6, v4, v3}, LR1/a;-><init>(Lio/flutter/embedding/engine/renderer/j;Z)V

    .line 915
    .line 916
    .line 917
    iput-object v6, v5, Lio/flutter/plugin/platform/q;->g:LR1/a;

    .line 918
    .line 919
    iget-object v4, v1, LR1/o;->m:LS1/c;

    .line 920
    .line 921
    iget-object v5, v4, LS1/c;->t:Lio/flutter/plugin/platform/p;

    .line 922
    .line 923
    iget-object v6, v1, LR1/o;->u:Lio/flutter/view/g;

    .line 924
    .line 925
    iget-object v7, v5, Lio/flutter/plugin/platform/p;->m:Lio/flutter/plugin/platform/a;

    .line 926
    .line 927
    iput-object v6, v7, Lio/flutter/plugin/platform/a;->a:Lio/flutter/view/g;

    .line 928
    .line 929
    new-instance v6, LR1/a;

    .line 930
    .line 931
    iget-object v4, v4, LS1/c;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 932
    .line 933
    invoke-direct {v6, v4, v3}, LR1/a;-><init>(Lio/flutter/embedding/engine/renderer/j;Z)V

    .line 934
    .line 935
    .line 936
    iput-object v6, v5, Lio/flutter/plugin/platform/p;->g:LR1/a;

    .line 937
    .line 938
    iget-object v4, v1, LR1/o;->p:Lio/flutter/plugin/editing/j;

    .line 939
    .line 940
    iget-object v4, v4, Lio/flutter/plugin/editing/j;->b:Landroid/view/inputmethod/InputMethodManager;

    .line 941
    .line 942
    invoke-virtual {v4, v1}, Landroid/view/inputmethod/InputMethodManager;->restartInput(Landroid/view/View;)V

    .line 943
    .line 944
    .line 945
    invoke-virtual {v1}, LR1/o;->d()V

    .line 946
    .line 947
    .line 948
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 949
    .line 950
    .line 951
    move-result-object v4

    .line 952
    invoke-virtual {v4}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 953
    .line 954
    .line 955
    move-result-object v4

    .line 956
    const-string v5, "show_password"

    .line 957
    .line 958
    invoke-static {v5}, Landroid/provider/Settings$System;->getUriFor(Ljava/lang/String;)Landroid/net/Uri;

    .line 959
    .line 960
    .line 961
    move-result-object v5

    .line 962
    iget-object v6, v1, LR1/o;->z:LH/a;

    .line 963
    .line 964
    invoke-virtual {v4, v5, v2, v6}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 965
    .line 966
    .line 967
    invoke-virtual {v1}, LR1/o;->e()V

    .line 968
    .line 969
    .line 970
    iget-object v4, v10, LS1/c;->s:Lio/flutter/plugin/platform/q;

    .line 971
    .line 972
    iput-object v1, v4, Lio/flutter/plugin/platform/q;->i:LR1/o;

    .line 973
    .line 974
    move v5, v2

    .line 975
    :goto_13
    iget-object v6, v4, Lio/flutter/plugin/platform/q;->t:Landroid/util/SparseArray;

    .line 976
    .line 977
    invoke-virtual {v6}, Landroid/util/SparseArray;->size()I

    .line 978
    .line 979
    .line 980
    move-result v7

    .line 981
    if-ge v5, v7, :cond_1d

    .line 982
    .line 983
    invoke-virtual {v6, v5}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 984
    .line 985
    .line 986
    move-result-object v6

    .line 987
    check-cast v6, Lio/flutter/plugin/platform/i;

    .line 988
    .line 989
    iget-object v7, v4, Lio/flutter/plugin/platform/q;->i:LR1/o;

    .line 990
    .line 991
    invoke-virtual {v7, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 992
    .line 993
    .line 994
    add-int/lit8 v5, v5, 0x1

    .line 995
    .line 996
    goto :goto_13

    .line 997
    :cond_1d
    move v5, v2

    .line 998
    :goto_14
    iget-object v6, v4, Lio/flutter/plugin/platform/q;->r:Landroid/util/SparseArray;

    .line 999
    .line 1000
    invoke-virtual {v6}, Landroid/util/SparseArray;->size()I

    .line 1001
    .line 1002
    .line 1003
    move-result v7

    .line 1004
    if-ge v5, v7, :cond_1e

    .line 1005
    .line 1006
    invoke-virtual {v6, v5}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 1007
    .line 1008
    .line 1009
    move-result-object v6

    .line 1010
    check-cast v6, LW1/b;

    .line 1011
    .line 1012
    iget-object v7, v4, Lio/flutter/plugin/platform/q;->i:LR1/o;

    .line 1013
    .line 1014
    invoke-virtual {v7, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 1015
    .line 1016
    .line 1017
    add-int/lit8 v5, v5, 0x1

    .line 1018
    .line 1019
    goto :goto_14

    .line 1020
    :cond_1e
    move v5, v2

    .line 1021
    :goto_15
    iget-object v6, v4, Lio/flutter/plugin/platform/q;->q:Landroid/util/SparseArray;

    .line 1022
    .line 1023
    invoke-virtual {v6}, Landroid/util/SparseArray;->size()I

    .line 1024
    .line 1025
    .line 1026
    move-result v7

    .line 1027
    if-ge v5, v7, :cond_1f

    .line 1028
    .line 1029
    invoke-virtual {v6, v5}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 1030
    .line 1031
    .line 1032
    move-result-object v6

    .line 1033
    check-cast v6, Lio/flutter/plugin/platform/g;

    .line 1034
    .line 1035
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1036
    .line 1037
    .line 1038
    add-int/lit8 v5, v5, 0x1

    .line 1039
    .line 1040
    goto :goto_15

    .line 1041
    :cond_1f
    iget-object v4, v10, LS1/c;->t:Lio/flutter/plugin/platform/p;

    .line 1042
    .line 1043
    iput-object v1, v4, Lio/flutter/plugin/platform/p;->i:LR1/o;

    .line 1044
    .line 1045
    move v5, v2

    .line 1046
    :goto_16
    iget-object v6, v4, Lio/flutter/plugin/platform/p;->o:Landroid/util/SparseArray;

    .line 1047
    .line 1048
    invoke-virtual {v6}, Landroid/util/SparseArray;->size()I

    .line 1049
    .line 1050
    .line 1051
    move-result v7

    .line 1052
    if-ge v5, v7, :cond_20

    .line 1053
    .line 1054
    invoke-virtual {v6, v5}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 1055
    .line 1056
    .line 1057
    move-result-object v6

    .line 1058
    check-cast v6, LW1/b;

    .line 1059
    .line 1060
    iget-object v7, v4, Lio/flutter/plugin/platform/p;->i:LR1/o;

    .line 1061
    .line 1062
    invoke-virtual {v7, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 1063
    .line 1064
    .line 1065
    add-int/lit8 v5, v5, 0x1

    .line 1066
    .line 1067
    goto :goto_16

    .line 1068
    :cond_20
    :goto_17
    iget-object v5, v4, Lio/flutter/plugin/platform/p;->n:Landroid/util/SparseArray;

    .line 1069
    .line 1070
    invoke-virtual {v5}, Landroid/util/SparseArray;->size()I

    .line 1071
    .line 1072
    .line 1073
    move-result v6

    .line 1074
    if-ge v2, v6, :cond_21

    .line 1075
    .line 1076
    invoke-virtual {v5, v2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 1077
    .line 1078
    .line 1079
    move-result-object v5

    .line 1080
    check-cast v5, Lio/flutter/plugin/platform/g;

    .line 1081
    .line 1082
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1083
    .line 1084
    .line 1085
    add-int/lit8 v2, v2, 0x1

    .line 1086
    .line 1087
    goto :goto_17

    .line 1088
    :cond_21
    iget-object v2, v1, LR1/o;->n:Ljava/util/HashSet;

    .line 1089
    .line 1090
    invoke-virtual {v2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 1091
    .line 1092
    .line 1093
    move-result-object v2

    .line 1094
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 1095
    .line 1096
    .line 1097
    move-result v4

    .line 1098
    if-nez v4, :cond_27

    .line 1099
    .line 1100
    iget-boolean v1, v1, LR1/o;->l:Z

    .line 1101
    .line 1102
    if-eqz v1, :cond_22

    .line 1103
    .line 1104
    invoke-virtual {v11}, LR1/e;->b()V

    .line 1105
    .line 1106
    .line 1107
    :cond_22
    :goto_18
    iget-object v1, p1, LR1/g;->c:LR1/o;

    .line 1108
    .line 1109
    sget v2, LR1/d;->j:I

    .line 1110
    .line 1111
    invoke-virtual {v1, v2}, Landroid/view/View;->setId(I)V

    .line 1112
    .line 1113
    .line 1114
    if-eqz v0, :cond_25

    .line 1115
    .line 1116
    iget-object v0, p1, LR1/g;->c:LR1/o;

    .line 1117
    .line 1118
    iget-object v1, p1, LR1/g;->a:LR1/d;

    .line 1119
    .line 1120
    invoke-virtual {v1}, LR1/d;->d()I

    .line 1121
    .line 1122
    .line 1123
    move-result v1

    .line 1124
    if-ne v1, v3, :cond_24

    .line 1125
    .line 1126
    iget-object v1, p1, LR1/g;->f:LR1/f;

    .line 1127
    .line 1128
    if-eqz v1, :cond_23

    .line 1129
    .line 1130
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 1131
    .line 1132
    .line 1133
    move-result-object v1

    .line 1134
    iget-object v2, p1, LR1/g;->f:LR1/f;

    .line 1135
    .line 1136
    invoke-virtual {v1, v2}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 1137
    .line 1138
    .line 1139
    :cond_23
    new-instance v1, LR1/f;

    .line 1140
    .line 1141
    invoke-direct {v1, p1, v0}, LR1/f;-><init>(LR1/g;LR1/o;)V

    .line 1142
    .line 1143
    .line 1144
    iput-object v1, p1, LR1/g;->f:LR1/f;

    .line 1145
    .line 1146
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 1147
    .line 1148
    .line 1149
    move-result-object v0

    .line 1150
    iget-object v1, p1, LR1/g;->f:LR1/f;

    .line 1151
    .line 1152
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 1153
    .line 1154
    .line 1155
    goto :goto_19

    .line 1156
    :cond_24
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 1157
    .line 1158
    const-string v0, "Cannot delay the first Android view draw when the render mode is not set to `RenderMode.surface`."

    .line 1159
    .line 1160
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1161
    .line 1162
    .line 1163
    throw p1

    .line 1164
    :cond_25
    :goto_19
    iget-object p1, p1, LR1/g;->c:LR1/o;

    .line 1165
    .line 1166
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setContentView(Landroid/view/View;)V

    .line 1167
    .line 1168
    .line 1169
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 1170
    .line 1171
    .line 1172
    move-result-object p1

    .line 1173
    const/high16 v0, -0x80000000

    .line 1174
    .line 1175
    invoke-virtual {p1, v0}, Landroid/view/Window;->addFlags(I)V

    .line 1176
    .line 1177
    .line 1178
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1179
    .line 1180
    const/16 v1, 0x23

    .line 1181
    .line 1182
    if-ge v0, v1, :cond_26

    .line 1183
    .line 1184
    const/high16 v0, 0x40000000    # 2.0f

    .line 1185
    .line 1186
    invoke-virtual {p1, v0}, Landroid/view/Window;->setStatusBarColor(I)V

    .line 1187
    .line 1188
    .line 1189
    :cond_26
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 1190
    .line 1191
    .line 1192
    move-result-object p1

    .line 1193
    const/16 v0, 0x500

    .line 1194
    .line 1195
    invoke-virtual {p1, v0}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 1196
    .line 1197
    .line 1198
    return-void

    .line 1199
    :cond_27
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1200
    .line 1201
    .line 1202
    move-result-object p1

    .line 1203
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1204
    .line 1205
    .line 1206
    new-instance p1, Ljava/lang/ClassCastException;

    .line 1207
    .line 1208
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 1209
    .line 1210
    .line 1211
    throw p1

    .line 1212
    :goto_1a
    :try_start_7
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 1213
    .line 1214
    .line 1215
    goto :goto_1b

    .line 1216
    :catchall_4
    move-exception v0

    .line 1217
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 1218
    .line 1219
    .line 1220
    :goto_1b
    throw p1
.end method

.method public final onDestroy()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onDestroy()V

    .line 2
    .line 3
    .line 4
    const-string v0, "onDestroy"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, LR1/d;->m(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, LR1/d;->g:LR1/g;

    .line 13
    .line 14
    invoke-virtual {v0}, LR1/g;->e()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, LR1/d;->g:LR1/g;

    .line 18
    .line 19
    invoke-virtual {v0}, LR1/g;->f()V

    .line 20
    .line 21
    .line 22
    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 23
    .line 24
    const/16 v1, 0x21

    .line 25
    .line 26
    if-lt v0, v1, :cond_1

    .line 27
    .line 28
    invoke-static {p0}, LC/c;->f(LR1/d;)Landroid/window/OnBackInvokedDispatcher;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v1, p0, LR1/d;->i:Landroid/window/OnBackInvokedCallback;

    .line 33
    .line 34
    invoke-static {v0, v1}, LC/c;->n(Landroid/window/OnBackInvokedDispatcher;Landroid/window/OnBackInvokedCallback;)V

    .line 35
    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    iput-boolean v0, p0, LR1/d;->f:Z

    .line 39
    .line 40
    :cond_1
    iget-object v0, p0, LR1/d;->g:LR1/g;

    .line 41
    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    const/4 v1, 0x0

    .line 45
    iput-object v1, v0, LR1/g;->a:LR1/d;

    .line 46
    .line 47
    iput-object v1, v0, LR1/g;->b:LS1/c;

    .line 48
    .line 49
    iput-object v1, v0, LR1/g;->c:LR1/o;

    .line 50
    .line 51
    iput-object v1, v0, LR1/g;->d:Lio/flutter/plugin/platform/f;

    .line 52
    .line 53
    iput-object v1, v0, LR1/g;->e:LE1/b;

    .line 54
    .line 55
    iput-object v1, p0, LR1/d;->g:LR1/g;

    .line 56
    .line 57
    :cond_2
    iget-object v0, p0, LR1/d;->h:Landroidx/lifecycle/m;

    .line 58
    .line 59
    sget-object v1, Landroidx/lifecycle/e;->ON_DESTROY:Landroidx/lifecycle/e;

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Landroidx/lifecycle/m;->e(Landroidx/lifecycle/e;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public onNewIntent(Landroid/content/Intent;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onNewIntent(Landroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "onNewIntent"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, LR1/d;->m(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_3

    .line 11
    .line 12
    iget-object v0, p0, LR1/d;->g:LR1/g;

    .line 13
    .line 14
    invoke-virtual {v0}, LR1/g;->c()V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, LR1/g;->b:LS1/c;

    .line 18
    .line 19
    if-eqz v1, :cond_2

    .line 20
    .line 21
    iget-object v1, v1, LS1/c;->d:LS1/d;

    .line 22
    .line 23
    invoke-virtual {v1}, LS1/d;->f()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    const-string v2, "FlutterEngineConnectionRegistry#onNewIntent"

    .line 30
    .line 31
    invoke-static {v2}, Ln2/a;->b(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    :try_start_0
    iget-object v1, v1, LS1/d;->g:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v1, Le1/n;

    .line 37
    .line 38
    iget-object v1, v1, Le1/n;->d:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v1, Ljava/util/HashSet;

    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_0

    .line 51
    .line 52
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    check-cast v2, Lb2/p;

    .line 57
    .line 58
    invoke-interface {v2, p1}, Lb2/p;->a(Landroid/content/Intent;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :catchall_0
    move-exception p1

    .line 63
    goto :goto_1

    .line 64
    :cond_0
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 65
    .line 66
    .line 67
    goto :goto_3

    .line 68
    :goto_1
    :try_start_1
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 69
    .line 70
    .line 71
    goto :goto_2

    .line 72
    :catchall_1
    move-exception v0

    .line 73
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 74
    .line 75
    .line 76
    :goto_2
    throw p1

    .line 77
    :cond_1
    const-string v1, "FlutterEngineCxnRegstry"

    .line 78
    .line 79
    const-string v2, "Attempted to notify ActivityAware plugins of onNewIntent, but no Activity was attached."

    .line 80
    .line 81
    invoke-static {v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 82
    .line 83
    .line 84
    :goto_3
    invoke-virtual {v0, p1}, LR1/g;->d(Landroid/content/Intent;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    if-eqz p1, :cond_3

    .line 89
    .line 90
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-nez v1, :cond_3

    .line 95
    .line 96
    iget-object v0, v0, LR1/g;->b:LS1/c;

    .line 97
    .line 98
    iget-object v0, v0, LS1/c;->i:LC/k;

    .line 99
    .line 100
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    .line 102
    .line 103
    new-instance v1, Ljava/util/HashMap;

    .line 104
    .line 105
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 106
    .line 107
    .line 108
    const-string v2, "location"

    .line 109
    .line 110
    invoke-virtual {v1, v2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    iget-object p1, v0, LC/k;->g:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast p1, LC0/d;

    .line 116
    .line 117
    const-string v0, "pushRouteInformation"

    .line 118
    .line 119
    const/4 v2, 0x0

    .line 120
    invoke-virtual {p1, v0, v1, v2}, LC0/d;->G(Ljava/lang/String;Ljava/lang/Object;Lb2/n;)V

    .line 121
    .line 122
    .line 123
    goto :goto_4

    .line 124
    :cond_2
    const-string p1, "FlutterActivityAndFragmentDelegate"

    .line 125
    .line 126
    const-string v0, "onNewIntent() invoked before FlutterFragment was attached to an Activity."

    .line 127
    .line 128
    invoke-static {p1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 129
    .line 130
    .line 131
    :cond_3
    :goto_4
    return-void
.end method

.method public final onPause()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onPause()V

    .line 2
    .line 3
    .line 4
    const-string v0, "onPause"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, LR1/d;->m(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, LR1/d;->g:LR1/g;

    .line 13
    .line 14
    invoke-virtual {v0}, LR1/g;->c()V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, LR1/g;->a:LR1/d;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    iget-object v0, v0, LR1/g;->b:LS1/c;

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    iget-object v0, v0, LS1/c;->g:La2/b;

    .line 27
    .line 28
    iget-boolean v1, v0, La2/b;->c:Z

    .line 29
    .line 30
    const/4 v2, 0x3

    .line 31
    invoke-virtual {v0, v2, v1}, La2/b;->a(IZ)V

    .line 32
    .line 33
    .line 34
    :cond_0
    iget-object v0, p0, LR1/d;->h:Landroidx/lifecycle/m;

    .line 35
    .line 36
    sget-object v1, Landroidx/lifecycle/e;->ON_PAUSE:Landroidx/lifecycle/e;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroidx/lifecycle/m;->e(Landroidx/lifecycle/e;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final onPostResume()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onPostResume()V

    .line 2
    .line 3
    .line 4
    const-string v0, "onPostResume"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, LR1/d;->m(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    iget-object v0, p0, LR1/d;->g:LR1/g;

    .line 13
    .line 14
    invoke-virtual {v0}, LR1/g;->c()V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, LR1/g;->b:LS1/c;

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    iget-object v1, v0, LR1/g;->d:Lio/flutter/plugin/platform/f;

    .line 22
    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-virtual {v1}, Lio/flutter/plugin/platform/f;->b()V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget-object v0, v0, LR1/g;->b:LS1/c;

    .line 29
    .line 30
    iget-object v0, v0, LS1/c;->s:Lio/flutter/plugin/platform/q;

    .line 31
    .line 32
    invoke-virtual {v0}, Lio/flutter/plugin/platform/q;->l()V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const-string v0, "FlutterActivityAndFragmentDelegate"

    .line 37
    .line 38
    const-string v1, "onPostResume() invoked before FlutterFragment was attached to an Activity."

    .line 39
    .line 40
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    :cond_2
    :goto_0
    return-void
.end method

.method public final onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 2

    .line 1
    const-string v0, "onRequestPermissionsResult"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LR1/d;->m(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    iget-object v0, p0, LR1/d;->g:LR1/g;

    .line 10
    .line 11
    invoke-virtual {v0}, LR1/g;->c()V

    .line 12
    .line 13
    .line 14
    iget-object v1, v0, LR1/g;->b:LS1/c;

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-static {p2}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    invoke-static {p3}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    iget-object p2, v0, LR1/g;->b:LS1/c;

    .line 25
    .line 26
    iget-object p2, p2, LS1/c;->d:LS1/d;

    .line 27
    .line 28
    invoke-virtual {p2}, LS1/d;->f()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    const-string v0, "FlutterEngineConnectionRegistry#onRequestPermissionsResult"

    .line 35
    .line 36
    invoke-static {v0}, Ln2/a;->b(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    :try_start_0
    iget-object p2, p2, LS1/d;->g:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p2, Le1/n;

    .line 42
    .line 43
    invoke-virtual {p2, p3, p1}, Le1/n;->o([II)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    .line 45
    .line 46
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :catchall_0
    move-exception p1

    .line 51
    :try_start_1
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :catchall_1
    move-exception p2

    .line 56
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 57
    .line 58
    .line 59
    :goto_0
    throw p1

    .line 60
    :cond_0
    const-string p1, "FlutterEngineCxnRegstry"

    .line 61
    .line 62
    const-string p2, "Attempted to notify ActivityAware plugins of onRequestPermissionsResult, but no Activity was attached."

    .line 63
    .line 64
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_1
    const-string p1, "FlutterActivityAndFragmentDelegate"

    .line 69
    .line 70
    const-string p2, "onRequestPermissionResult() invoked before FlutterFragment was attached to an Activity."

    .line 71
    .line 72
    invoke-static {p1, p2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 73
    .line 74
    .line 75
    :cond_2
    :goto_1
    return-void
.end method

.method public final onResume()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LR1/d;->h:Landroidx/lifecycle/m;

    .line 5
    .line 6
    sget-object v1, Landroidx/lifecycle/e;->ON_RESUME:Landroidx/lifecycle/e;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroidx/lifecycle/m;->e(Landroidx/lifecycle/e;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "onResume"

    .line 12
    .line 13
    invoke-virtual {p0, v0}, LR1/d;->m(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, LR1/d;->g:LR1/g;

    .line 20
    .line 21
    invoke-virtual {v0}, LR1/g;->c()V

    .line 22
    .line 23
    .line 24
    iget-object v1, v0, LR1/g;->b:LS1/c;

    .line 25
    .line 26
    iget-object v1, v1, LS1/c;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 27
    .line 28
    invoke-virtual {v1}, Lio/flutter/embedding/engine/renderer/j;->i()V

    .line 29
    .line 30
    .line 31
    iget-object v1, v0, LR1/g;->a:LR1/d;

    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    iget-object v0, v0, LR1/g;->b:LS1/c;

    .line 37
    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    iget-object v0, v0, LS1/c;->g:La2/b;

    .line 41
    .line 42
    iget-boolean v1, v0, La2/b;->c:Z

    .line 43
    .line 44
    const/4 v2, 0x2

    .line 45
    invoke-virtual {v0, v2, v1}, La2/b;->a(IZ)V

    .line 46
    .line 47
    .line 48
    :cond_0
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "onSaveInstanceState"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, LR1/d;->m(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_4

    .line 11
    .line 12
    iget-object v0, p0, LR1/d;->g:LR1/g;

    .line 13
    .line 14
    invoke-virtual {v0}, LR1/g;->c()V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, LR1/g;->a:LR1/d;

    .line 18
    .line 19
    invoke-virtual {v1}, LR1/d;->l()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    iget-object v1, v0, LR1/g;->b:LS1/c;

    .line 26
    .line 27
    iget-object v1, v1, LS1/c;->k:La2/j;

    .line 28
    .line 29
    iget-object v1, v1, La2/j;->b:[B

    .line 30
    .line 31
    const-string v2, "framework"

    .line 32
    .line 33
    invoke-virtual {p1, v2, v1}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    .line 34
    .line 35
    .line 36
    :cond_0
    iget-object v1, v0, LR1/g;->a:LR1/d;

    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    new-instance v1, Landroid/os/Bundle;

    .line 42
    .line 43
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 44
    .line 45
    .line 46
    iget-object v2, v0, LR1/g;->b:LS1/c;

    .line 47
    .line 48
    iget-object v2, v2, LS1/c;->d:LS1/d;

    .line 49
    .line 50
    invoke-virtual {v2}, LS1/d;->f()Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-eqz v3, :cond_3

    .line 55
    .line 56
    const-string v3, "FlutterEngineConnectionRegistry#onSaveInstanceState"

    .line 57
    .line 58
    invoke-static {v3}, Ln2/a;->b(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    :try_start_0
    iget-object v2, v2, LS1/d;->g:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v2, Le1/n;

    .line 64
    .line 65
    iget-object v2, v2, Le1/n;->f:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v2, Ljava/util/HashSet;

    .line 68
    .line 69
    invoke-virtual {v2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 74
    .line 75
    .line 76
    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 77
    if-nez v3, :cond_1

    .line 78
    .line 79
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 80
    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_1
    :try_start_1
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    if-nez p1, :cond_2

    .line 88
    .line 89
    const/4 p1, 0x0

    .line 90
    throw p1

    .line 91
    :catchall_0
    move-exception p1

    .line 92
    goto :goto_0

    .line 93
    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    .line 94
    .line 95
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 96
    .line 97
    .line 98
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 99
    :goto_0
    :try_start_2
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 100
    .line 101
    .line 102
    goto :goto_1

    .line 103
    :catchall_1
    move-exception v0

    .line 104
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 105
    .line 106
    .line 107
    :goto_1
    throw p1

    .line 108
    :cond_3
    const-string v2, "FlutterEngineCxnRegstry"

    .line 109
    .line 110
    const-string v3, "Attempted to notify ActivityAware plugins of onSaveInstanceState, but no Activity was attached."

    .line 111
    .line 112
    invoke-static {v2, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 113
    .line 114
    .line 115
    :goto_2
    const-string v2, "plugins"

    .line 116
    .line 117
    invoke-virtual {p1, v2, v1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 118
    .line 119
    .line 120
    iget-object v1, v0, LR1/g;->a:LR1/d;

    .line 121
    .line 122
    invoke-virtual {v1}, LR1/d;->f()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    if-eqz v1, :cond_4

    .line 127
    .line 128
    iget-object v1, v0, LR1/g;->a:LR1/d;

    .line 129
    .line 130
    invoke-virtual {v1}, LR1/d;->k()Z

    .line 131
    .line 132
    .line 133
    move-result v1

    .line 134
    if-nez v1, :cond_4

    .line 135
    .line 136
    iget-object v0, v0, LR1/g;->a:LR1/d;

    .line 137
    .line 138
    iget-boolean v0, v0, LR1/d;->f:Z

    .line 139
    .line 140
    const-string v1, "enableOnBackInvokedCallbackState"

    .line 141
    .line 142
    invoke-virtual {p1, v1, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 143
    .line 144
    .line 145
    :cond_4
    return-void
.end method

.method public final onStart()V
    .locals 6

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LR1/d;->h:Landroidx/lifecycle/m;

    .line 5
    .line 6
    sget-object v1, Landroidx/lifecycle/e;->ON_START:Landroidx/lifecycle/e;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroidx/lifecycle/m;->e(Landroidx/lifecycle/e;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "onStart"

    .line 12
    .line 13
    invoke-virtual {p0, v0}, LR1/d;->m(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_7

    .line 18
    .line 19
    iget-object v0, p0, LR1/d;->g:LR1/g;

    .line 20
    .line 21
    invoke-virtual {v0}, LR1/g;->c()V

    .line 22
    .line 23
    .line 24
    iget-object v1, v0, LR1/g;->a:LR1/d;

    .line 25
    .line 26
    invoke-virtual {v1}, LR1/d;->f()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    goto/16 :goto_2

    .line 33
    .line 34
    :cond_0
    iget-object v1, v0, LR1/g;->b:LS1/c;

    .line 35
    .line 36
    iget-object v1, v1, LS1/c;->c:LT1/b;

    .line 37
    .line 38
    iget-boolean v1, v1, LT1/b;->k:Z

    .line 39
    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    goto/16 :goto_2

    .line 43
    .line 44
    :cond_1
    iget-object v1, v0, LR1/g;->a:LR1/d;

    .line 45
    .line 46
    invoke-virtual {v1}, LR1/d;->h()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    if-nez v1, :cond_2

    .line 51
    .line 52
    iget-object v1, v0, LR1/g;->a:LR1/d;

    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v0, v1}, LR1/g;->d(Landroid/content/Intent;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    if-nez v1, :cond_2

    .line 66
    .line 67
    const-string v1, "/"

    .line 68
    .line 69
    :cond_2
    iget-object v2, v0, LR1/g;->a:LR1/d;

    .line 70
    .line 71
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    const/4 v3, 0x0

    .line 75
    :try_start_0
    invoke-virtual {v2}, LR1/d;->i()Landroid/os/Bundle;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    if-eqz v2, :cond_3

    .line 80
    .line 81
    const-string v4, "io.flutter.EntrypointUri"

    .line 82
    .line 83
    invoke-virtual {v2, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v2
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 87
    goto :goto_0

    .line 88
    :catch_0
    :cond_3
    move-object v2, v3

    .line 89
    :goto_0
    iget-object v4, v0, LR1/g;->a:LR1/d;

    .line 90
    .line 91
    invoke-virtual {v4}, LR1/d;->g()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    iget-object v4, v0, LR1/g;->b:LS1/c;

    .line 95
    .line 96
    iget-object v4, v4, LS1/c;->i:LC/k;

    .line 97
    .line 98
    iget-object v4, v4, LC/k;->g:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v4, LC0/d;

    .line 101
    .line 102
    const-string v5, "setInitialRoute"

    .line 103
    .line 104
    invoke-virtual {v4, v5, v1, v3}, LC0/d;->G(Ljava/lang/String;Ljava/lang/Object;Lb2/n;)V

    .line 105
    .line 106
    .line 107
    iget-object v1, v0, LR1/g;->a:LR1/d;

    .line 108
    .line 109
    invoke-virtual {v1}, LR1/d;->a()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    if-eqz v1, :cond_4

    .line 114
    .line 115
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 116
    .line 117
    .line 118
    move-result v3

    .line 119
    if-eqz v3, :cond_5

    .line 120
    .line 121
    :cond_4
    invoke-static {}, LC0/d;->F()LC0/d;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    iget-object v1, v1, LC0/d;->h:Ljava/lang/Object;

    .line 126
    .line 127
    check-cast v1, LV1/e;

    .line 128
    .line 129
    iget-object v1, v1, LV1/e;->d:LI1/v;

    .line 130
    .line 131
    iget-object v1, v1, LI1/v;->c:Ljava/lang/Object;

    .line 132
    .line 133
    check-cast v1, Ljava/lang/String;

    .line 134
    .line 135
    :cond_5
    if-nez v2, :cond_6

    .line 136
    .line 137
    new-instance v2, LT1/a;

    .line 138
    .line 139
    iget-object v3, v0, LR1/g;->a:LR1/d;

    .line 140
    .line 141
    invoke-virtual {v3}, LR1/d;->g()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    invoke-direct {v2, v1, v3}, LT1/a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    goto :goto_1

    .line 149
    :cond_6
    new-instance v3, LT1/a;

    .line 150
    .line 151
    iget-object v4, v0, LR1/g;->a:LR1/d;

    .line 152
    .line 153
    invoke-virtual {v4}, LR1/d;->g()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v4

    .line 157
    invoke-direct {v3, v1, v2, v4}, LT1/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    move-object v2, v3

    .line 161
    :goto_1
    iget-object v1, v0, LR1/g;->b:LS1/c;

    .line 162
    .line 163
    iget-object v1, v1, LS1/c;->c:LT1/b;

    .line 164
    .line 165
    iget-object v3, v0, LR1/g;->a:LR1/d;

    .line 166
    .line 167
    invoke-virtual {v3}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 168
    .line 169
    .line 170
    move-result-object v3

    .line 171
    const-string v4, "dart_entrypoint_args"

    .line 172
    .line 173
    invoke-virtual {v3, v4}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    .line 174
    .line 175
    .line 176
    move-result-object v3

    .line 177
    check-cast v3, Ljava/util/List;

    .line 178
    .line 179
    invoke-virtual {v1, v2, v3}, LT1/b;->a(LT1/a;Ljava/util/List;)V

    .line 180
    .line 181
    .line 182
    :goto_2
    iget-object v1, v0, LR1/g;->k:Ljava/lang/Integer;

    .line 183
    .line 184
    if-eqz v1, :cond_7

    .line 185
    .line 186
    iget-object v0, v0, LR1/g;->c:LR1/o;

    .line 187
    .line 188
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 189
    .line 190
    .line 191
    move-result v1

    .line 192
    invoke-virtual {v0, v1}, LR1/o;->setVisibility(I)V

    .line 193
    .line 194
    .line 195
    :cond_7
    return-void
.end method

.method public final onStop()V
    .locals 4

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onStop()V

    .line 2
    .line 3
    .line 4
    const-string v0, "onStop"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, LR1/d;->m(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, LR1/d;->g:LR1/g;

    .line 13
    .line 14
    invoke-virtual {v0}, LR1/g;->c()V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, LR1/g;->a:LR1/d;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    iget-object v1, v0, LR1/g;->b:LS1/c;

    .line 23
    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    iget-object v1, v1, LS1/c;->g:La2/b;

    .line 27
    .line 28
    iget-boolean v2, v1, La2/b;->c:Z

    .line 29
    .line 30
    const/4 v3, 0x5

    .line 31
    invoke-virtual {v1, v3, v2}, La2/b;->a(IZ)V

    .line 32
    .line 33
    .line 34
    :cond_0
    iget-object v1, v0, LR1/g;->c:LR1/o;

    .line 35
    .line 36
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    iput-object v1, v0, LR1/g;->k:Ljava/lang/Integer;

    .line 45
    .line 46
    iget-object v1, v0, LR1/g;->c:LR1/o;

    .line 47
    .line 48
    const/16 v2, 0x8

    .line 49
    .line 50
    invoke-virtual {v1, v2}, LR1/o;->setVisibility(I)V

    .line 51
    .line 52
    .line 53
    iget-object v0, v0, LR1/g;->b:LS1/c;

    .line 54
    .line 55
    if-eqz v0, :cond_1

    .line 56
    .line 57
    const/16 v1, 0x28

    .line 58
    .line 59
    iget-object v0, v0, LS1/c;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Lio/flutter/embedding/engine/renderer/j;->f(I)V

    .line 62
    .line 63
    .line 64
    :cond_1
    iget-object v0, p0, LR1/d;->h:Landroidx/lifecycle/m;

    .line 65
    .line 66
    sget-object v1, Landroidx/lifecycle/e;->ON_STOP:Landroidx/lifecycle/e;

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Landroidx/lifecycle/m;->e(Landroidx/lifecycle/e;)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public final onTrimMemory(I)V
    .locals 6

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onTrimMemory(I)V

    .line 2
    .line 3
    .line 4
    const-string v0, "onTrimMemory"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, LR1/d;->m(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_3

    .line 11
    .line 12
    iget-object v0, p0, LR1/d;->g:LR1/g;

    .line 13
    .line 14
    invoke-virtual {v0}, LR1/g;->c()V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, LR1/g;->b:LS1/c;

    .line 18
    .line 19
    if-eqz v1, :cond_3

    .line 20
    .line 21
    iget-boolean v2, v0, LR1/g;->i:Z

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    const/16 v2, 0xa

    .line 27
    .line 28
    if-lt p1, v2, :cond_1

    .line 29
    .line 30
    iget-object v1, v1, LS1/c;->c:LT1/b;

    .line 31
    .line 32
    iget-object v1, v1, LT1/b;->f:Lio/flutter/embedding/engine/FlutterJNI;

    .line 33
    .line 34
    invoke-virtual {v1}, Lio/flutter/embedding/engine/FlutterJNI;->isAttached()Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_0

    .line 39
    .line 40
    invoke-virtual {v1}, Lio/flutter/embedding/engine/FlutterJNI;->notifyLowMemoryWarning()V

    .line 41
    .line 42
    .line 43
    :cond_0
    iget-object v1, v0, LR1/g;->b:LS1/c;

    .line 44
    .line 45
    iget-object v1, v1, LS1/c;->q:LC/k;

    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    new-instance v2, Ljava/util/HashMap;

    .line 51
    .line 52
    const/4 v4, 0x1

    .line 53
    invoke-direct {v2, v4}, Ljava/util/HashMap;-><init>(I)V

    .line 54
    .line 55
    .line 56
    const-string v4, "type"

    .line 57
    .line 58
    const-string v5, "memoryPressure"

    .line 59
    .line 60
    invoke-virtual {v2, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    iget-object v1, v1, LC/k;->g:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v1, LI1/C;

    .line 66
    .line 67
    invoke-virtual {v1, v2, v3}, LI1/C;->o(Ljava/lang/Object;Lb2/d;)V

    .line 68
    .line 69
    .line 70
    :cond_1
    iget-object v1, v0, LR1/g;->b:LS1/c;

    .line 71
    .line 72
    iget-object v1, v1, LS1/c;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 73
    .line 74
    invoke-virtual {v1, p1}, Lio/flutter/embedding/engine/renderer/j;->f(I)V

    .line 75
    .line 76
    .line 77
    iget-object v0, v0, LR1/g;->b:LS1/c;

    .line 78
    .line 79
    iget-object v0, v0, LS1/c;->s:Lio/flutter/plugin/platform/q;

    .line 80
    .line 81
    const/16 v1, 0x28

    .line 82
    .line 83
    if-ge p1, v1, :cond_2

    .line 84
    .line 85
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_2
    iget-object p1, v0, Lio/flutter/plugin/platform/q;->o:Ljava/util/HashMap;

    .line 90
    .line 91
    invoke-virtual {p1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-eqz v0, :cond_3

    .line 104
    .line 105
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    check-cast v0, Lio/flutter/plugin/platform/C;

    .line 110
    .line 111
    iget-object v0, v0, Lio/flutter/plugin/platform/C;->h:Landroid/hardware/display/VirtualDisplay;

    .line 112
    .line 113
    invoke-virtual {v0, v3}, Landroid/hardware/display/VirtualDisplay;->setSurface(Landroid/view/Surface;)V

    .line 114
    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_3
    :goto_1
    return-void
.end method

.method public final onUserLeaveHint()V
    .locals 2

    .line 1
    const-string v0, "onUserLeaveHint"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LR1/d;->m(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_4

    .line 8
    .line 9
    iget-object v0, p0, LR1/d;->g:LR1/g;

    .line 10
    .line 11
    invoke-virtual {v0}, LR1/g;->c()V

    .line 12
    .line 13
    .line 14
    iget-object v0, v0, LR1/g;->b:LS1/c;

    .line 15
    .line 16
    if-eqz v0, :cond_3

    .line 17
    .line 18
    iget-object v0, v0, LS1/c;->d:LS1/d;

    .line 19
    .line 20
    invoke-virtual {v0}, LS1/d;->f()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    const-string v1, "FlutterEngineConnectionRegistry#onUserLeaveHint"

    .line 27
    .line 28
    invoke-static {v1}, Ln2/a;->b(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    :try_start_0
    iget-object v0, v0, LS1/d;->g:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v0, Le1/n;

    .line 34
    .line 35
    iget-object v0, v0, Le1/n;->e:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v0, Ljava/util/HashSet;

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    if-nez v1, :cond_0

    .line 48
    .line 49
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 50
    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_0
    :try_start_1
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    if-nez v0, :cond_1

    .line 58
    .line 59
    const/4 v0, 0x0

    .line 60
    throw v0

    .line 61
    :catchall_0
    move-exception v0

    .line 62
    goto :goto_0

    .line 63
    :cond_1
    new-instance v0, Ljava/lang/ClassCastException;

    .line 64
    .line 65
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 66
    .line 67
    .line 68
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 69
    :goto_0
    :try_start_2
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :catchall_1
    move-exception v1

    .line 74
    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 75
    .line 76
    .line 77
    :goto_1
    throw v0

    .line 78
    :cond_2
    const-string v0, "FlutterEngineCxnRegstry"

    .line 79
    .line 80
    const-string v1, "Attempted to notify ActivityAware plugins of onUserLeaveHint, but no Activity was attached."

    .line 81
    .line 82
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 83
    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_3
    const-string v0, "FlutterActivityAndFragmentDelegate"

    .line 87
    .line 88
    const-string v1, "onUserLeaveHint() invoked before FlutterFragment was attached to an Activity."

    .line 89
    .line 90
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 91
    .line 92
    .line 93
    :cond_4
    :goto_2
    return-void
.end method

.method public final onWindowFocusChanged(Z)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onWindowFocusChanged(Z)V

    .line 2
    .line 3
    .line 4
    const-string v0, "onWindowFocusChanged"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, LR1/d;->m(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, LR1/d;->g:LR1/g;

    .line 13
    .line 14
    invoke-virtual {v0}, LR1/g;->c()V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, LR1/g;->a:LR1/d;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    iget-object v0, v0, LR1/g;->b:LS1/c;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-object v0, v0, LS1/c;->g:La2/b;

    .line 27
    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    iget p1, v0, La2/b;->a:I

    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    invoke-virtual {v0, p1, v1}, La2/b;->a(IZ)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget p1, v0, La2/b;->a:I

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    invoke-virtual {v0, p1, v1}, La2/b;->a(IZ)V

    .line 41
    .line 42
    .line 43
    :cond_1
    :goto_0
    return-void
.end method
