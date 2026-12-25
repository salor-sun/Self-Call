.class public final Lcom/lalstef/SelfCall/MainApplication;
.super Landroid/app/Application;
.source "SourceFile"

# interfaces
.implements Lcom/facebook/react/w;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nR\u001a\u0010\u0010\u001a\u00020\u000b8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/lalstef/SelfCall/MainApplication;",
        "Landroid/app/Application;",
        "Lcom/facebook/react/w;",
        "<init>",
        "()V",
        "LMa/D;",
        "onCreate",
        "Landroid/content/res/Configuration;",
        "newConfig",
        "onConfigurationChanged",
        "(Landroid/content/res/Configuration;)V",
        "Lcom/facebook/react/O;",
        "q",
        "Lcom/facebook/react/O;",
        "a",
        "()Lcom/facebook/react/O;",
        "reactNativeHost",
        "Lcom/facebook/react/z;",
        "b",
        "()Lcom/facebook/react/z;",
        "reactHost",
        "app_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final q:Lcom/facebook/react/O;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroid/app/Application;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LR8/o;

    .line 5
    .line 6
    new-instance v1, Lcom/lalstef/SelfCall/MainApplication$a;

    .line 7
    .line 8
    invoke-direct {v1, p0}, Lcom/lalstef/SelfCall/MainApplication$a;-><init>(Lcom/lalstef/SelfCall/MainApplication;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {v0, p0, v1}, LR8/o;-><init>(Landroid/app/Application;Lcom/facebook/react/O;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/lalstef/SelfCall/MainApplication;->q:Lcom/facebook/react/O;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public a()Lcom/facebook/react/O;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/lalstef/SelfCall/MainApplication;->q:Lcom/facebook/react/O;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()Lcom/facebook/react/z;
    .locals 3

    .line 1
    sget-object v0, LR8/o;->f:LR8/o$a;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v2, "getApplicationContext(...)"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/lalstef/SelfCall/MainApplication;->a()Lcom/facebook/react/O;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v0, v1, v2}, LR8/o$a;->a(Landroid/content/Context;Lcom/facebook/react/O;)Lcom/facebook/react/z;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 1

    .line 1
    const-string v0, "newConfig"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/app/Application;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 7
    .line 8
    .line 9
    invoke-static {p0, p1}, LR8/a;->c(Landroid/app/Application;Landroid/content/res/Configuration;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onCreate()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/app/Application;->onCreate()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/facebook/react/defaults/a;->a:Lcom/facebook/react/defaults/a;

    .line 5
    .line 6
    :try_start_0
    const-string v1, "stable"

    .line 7
    .line 8
    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const-string v2, "toUpperCase(...)"

    .line 15
    .line 16
    invoke-static {v1, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-static {v1}, LE5/e;->valueOf(Ljava/lang/String;)LE5/e;

    .line 20
    .line 21
    .line 22
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    goto :goto_0

    .line 24
    :catch_0
    sget-object v1, LE5/e;->s:LE5/e;

    .line 25
    .line 26
    :goto_0
    invoke-virtual {v0, v1}, Lcom/facebook/react/defaults/a;->e(LE5/e;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p0}, Lcom/facebook/react/M;->a(Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    invoke-static {p0}, LR8/a;->b(Landroid/app/Application;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method
