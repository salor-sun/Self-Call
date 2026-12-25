.class public final Ld1/s;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ld1/s$a;,
        Ld1/s$b;
    }
.end annotation


# instance fields
.field private final a:Ld1/s$a;


# direct methods
.method public constructor <init>(Landroid/app/Activity;)V
    .locals 2

    const-string v0, "ctx"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    if-lt v0, v1, :cond_0

    new-instance v0, Ld1/s$b;

    invoke-direct {v0, p1}, Ld1/s$b;-><init>(Landroid/app/Activity;)V

    goto :goto_0

    .line 3
    :cond_0
    new-instance v0, Ld1/s$a;

    invoke-direct {v0, p1}, Ld1/s$a;-><init>(Landroid/app/Activity;)V

    .line 4
    :goto_0
    invoke-virtual {v0}, Ld1/s$a;->a()V

    iput-object v0, p0, Ld1/s;->a:Ld1/s$a;

    return-void
.end method

.method public constructor <init>(Landroid/window/SplashScreenView;Landroid/app/Activity;)V
    .locals 1

    const-string v0, "platformView"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "ctx"

    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-direct {p0, p2}, Ld1/s;-><init>(Landroid/app/Activity;)V

    .line 6
    iget-object p2, p0, Ld1/s;->a:Ld1/s$a;

    const-string v0, "null cannot be cast to non-null type androidx.core.splashscreen.SplashScreenViewProvider.ViewImpl31"

    invoke-static {p2, v0}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p2, Ld1/s$b;

    invoke-virtual {p2, p1}, Ld1/s$b;->h(Landroid/window/SplashScreenView;)V

    return-void
.end method


# virtual methods
.method public final a()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Ld1/s;->a:Ld1/s$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ld1/s$a;->c()Landroid/view/ViewGroup;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final b()V
    .locals 1

    .line 1
    iget-object v0, p0, Ld1/s;->a:Ld1/s$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ld1/s$a;->e()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
