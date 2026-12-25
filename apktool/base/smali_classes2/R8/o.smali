.class public final LR8/o;
.super LR8/t;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LR8/o$a;
    }
.end annotation


# static fields
.field public static final f:LR8/o$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LR8/o$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LR8/o$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LR8/o;->f:LR8/o$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;Lcom/facebook/react/O;)V
    .locals 1

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "host"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1, p2}, LR8/t;-><init>(Landroid/app/Application;Lcom/facebook/react/O;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static synthetic w(Le9/j;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0}, LR8/o;->x(Le9/j;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private static final x(Le9/j;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-interface {p0}, Le9/j;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public d()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, LR8/t;->p()Lcom/facebook/react/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/facebook/react/O;->d()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public e()LE5/i;
    .locals 2

    .line 1
    invoke-virtual {p0}, LR8/t;->p()Lcom/facebook/react/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/facebook/react/O;->e()LE5/i;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "getSurfaceDelegateFactory(...)"

    .line 10
    .line 11
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method protected getDevSupportManagerFactory()Lcom/facebook/react/devsupport/S;
    .locals 2

    .line 1
    invoke-virtual {p0}, LR8/t;->s()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LNa/u;->Z(Ljava/lang/Iterable;)Luc/i;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, LR8/n;

    .line 10
    .line 11
    invoke-direct {v1}, LR8/n;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-static {v0, v1}, Luc/l;->K(Luc/i;Lkotlin/jvm/functions/Function1;)Luc/i;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Luc/l;->C(Luc/i;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lcom/facebook/react/devsupport/S;

    .line 23
    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    const-string v0, "getDevSupportManagerFactory"

    .line 27
    .line 28
    invoke-virtual {p0, v0}, LR8/t;->v(Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Lcom/facebook/react/devsupport/S;

    .line 33
    .line 34
    :cond_0
    return-object v0
.end method

.method protected getReactPackageTurboModuleManagerDelegateBuilder()Lcom/facebook/react/V$a;
    .locals 1

    .line 1
    const-string v0, "getReactPackageTurboModuleManagerDelegateBuilder"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LR8/t;->v(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/facebook/react/V$a;

    .line 8
    .line 9
    return-object v0
.end method

.method protected getRedBoxHandler()LM5/i;
    .locals 1

    .line 1
    const-string v0, "getRedBoxHandler"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LR8/t;->v(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    return-object v0
.end method

.method protected getUIManagerProvider()Lcom/facebook/react/bridge/UIManagerProvider;
    .locals 1

    .line 1
    const-string v0, "getUIManagerProvider"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LR8/t;->v(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/facebook/react/bridge/UIManagerProvider;

    .line 8
    .line 9
    return-object v0
.end method
