.class public abstract LR8/t;
.super Lcom/facebook/react/defaults/d;
.source "SourceFile"


# instance fields
.field private final c:Lcom/facebook/react/O;

.field private final d:Ljava/util/List;

.field private final e:Lq/a;


# direct methods
.method public constructor <init>(Landroid/app/Application;Lcom/facebook/react/O;)V
    .locals 3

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
    invoke-direct {p0, p1}, Lcom/facebook/react/defaults/d;-><init>(Landroid/app/Application;)V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, LR8/t;->c:Lcom/facebook/react/O;

    .line 15
    .line 16
    sget-object p2, LR8/c;->b:LR8/c$a;

    .line 17
    .line 18
    invoke-virtual {p2}, LR8/c$a;->a()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    new-instance v0, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_0

    .line 36
    .line 37
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Le9/g;

    .line 42
    .line 43
    invoke-interface {v1, p1}, Le9/g;->a(Landroid/content/Context;)Ljava/util/List;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    const-string v2, "createReactNativeHostHandlers(...)"

    .line 48
    .line 49
    invoke-static {v1, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-static {v0, v1}, LNa/u;->B(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    iput-object v0, p0, LR8/t;->d:Ljava/util/List;

    .line 57
    .line 58
    new-instance p1, Lq/a;

    .line 59
    .line 60
    invoke-direct {p1}, Lq/a;-><init>()V

    .line 61
    .line 62
    .line 63
    iput-object p1, p0, LR8/t;->e:Lq/a;

    .line 64
    .line 65
    return-void
.end method

.method public static synthetic k(LR8/t;Le9/j;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LR8/t;->q(LR8/t;Le9/j;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic l(Le9/j;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    invoke-static {p0}, LR8/t;->t(Le9/j;)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic m(Le9/j;)Lcom/facebook/react/bridge/JavaScriptExecutorFactory;
    .locals 0

    .line 1
    invoke-static {p0}, LR8/t;->r(Le9/j;)Lcom/facebook/react/bridge/JavaScriptExecutorFactory;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic n(LR8/t;Le9/j;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LR8/t;->o(LR8/t;Le9/j;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static final o(LR8/t;Le9/j;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, LR8/t;->f()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-interface {p1, p0}, Le9/j;->a(Z)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method private static final q(LR8/t;Le9/j;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, LR8/t;->f()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-interface {p1, p0}, Le9/j;->b(Z)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method private static final r(Le9/j;)Lcom/facebook/react/bridge/JavaScriptExecutorFactory;
    .locals 0

    .line 1
    invoke-interface {p0}, Le9/j;->c()Lcom/facebook/react/bridge/JavaScriptExecutorFactory;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final t(Le9/j;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    invoke-interface {p0}, Le9/j;->d()Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final u(Lcom/facebook/react/I;)V
    .locals 2

    .line 1
    const-class v0, Lcom/facebook/react/O;

    .line 2
    .line 3
    const-string v1, "b"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, LR8/t;->c:Lcom/facebook/react/O;

    .line 14
    .line 15
    invoke-virtual {v0, v1, p1}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method protected createReactInstanceManager()Lcom/facebook/react/I;
    .locals 5

    .line 1
    invoke-virtual {p0}, LR8/t;->f()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, LR8/t;->d:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    const/4 v3, 0x0

    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    invoke-super {p0}, Lcom/facebook/react/O;->createReactInstanceManager()Lcom/facebook/react/I;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const-string v2, "createReactInstanceManager(...)"

    .line 23
    .line 24
    invoke-static {v1, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object v2, p0, LR8/t;->d:Ljava/util/List;

    .line 28
    .line 29
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-nez v4, :cond_0

    .line 38
    .line 39
    new-instance v2, LR8/t$a;

    .line 40
    .line 41
    invoke-direct {v2, p0, v0}, LR8/t$a;-><init>(LR8/t;Z)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v2}, Lcom/facebook/react/I;->s(Lcom/facebook/react/A;)V

    .line 45
    .line 46
    .line 47
    invoke-direct {p0, v1}, LR8/t;->u(Lcom/facebook/react/I;)V

    .line 48
    .line 49
    .line 50
    return-object v1

    .line 51
    :cond_0
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-static {v0}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1}, Lcom/facebook/react/I;->E()LM5/e;

    .line 59
    .line 60
    .line 61
    throw v3

    .line 62
    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-static {v0}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    throw v3
.end method

.method public f()Z
    .locals 2

    .line 1
    iget-object v0, p0, LR8/t;->d:Ljava/util/List;

    .line 2
    .line 3
    invoke-static {v0}, LNa/u;->Z(Ljava/lang/Iterable;)Luc/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LR8/p;

    .line 8
    .line 9
    invoke-direct {v1}, LR8/p;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-static {v0, v1}, Luc/l;->K(Luc/i;Lkotlin/jvm/functions/Function1;)Luc/i;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, Luc/l;->C(Luc/i;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Ljava/lang/Boolean;

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    return v0

    .line 29
    :cond_0
    iget-object v0, p0, LR8/t;->c:Lcom/facebook/react/O;

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/facebook/react/O;->f()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    return v0
.end method

.method public getBundleAssetName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, LR8/t;->d:Ljava/util/List;

    .line 2
    .line 3
    invoke-static {v0}, LNa/u;->Z(Ljava/lang/Iterable;)Luc/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LR8/s;

    .line 8
    .line 9
    invoke-direct {v1, p0}, LR8/s;-><init>(LR8/t;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0, v1}, Luc/l;->K(Luc/i;Lkotlin/jvm/functions/Function1;)Luc/i;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, Luc/l;->C(Luc/i;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Ljava/lang/String;

    .line 21
    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    const-string v0, "getBundleAssetName"

    .line 25
    .line 26
    invoke-virtual {p0, v0}, LR8/t;->v(Ljava/lang/String;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Ljava/lang/String;

    .line 31
    .line 32
    :cond_0
    return-object v0
.end method

.method public getJSBundleFile()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, LR8/t;->d:Ljava/util/List;

    .line 2
    .line 3
    invoke-static {v0}, LNa/u;->Z(Ljava/lang/Iterable;)Luc/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LR8/q;

    .line 8
    .line 9
    invoke-direct {v1, p0}, LR8/q;-><init>(LR8/t;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0, v1}, Luc/l;->K(Luc/i;Lkotlin/jvm/functions/Function1;)Luc/i;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, Luc/l;->C(Luc/i;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Ljava/lang/String;

    .line 21
    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    const-string v0, "getJSBundleFile"

    .line 25
    .line 26
    invoke-virtual {p0, v0}, LR8/t;->v(Ljava/lang/String;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Ljava/lang/String;

    .line 31
    .line 32
    :cond_0
    return-object v0
.end method

.method public getJSMainModuleName()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "getJSMainModuleName"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LR8/t;->v(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    return-object v0
.end method

.method protected getJavaScriptExecutorFactory()Lcom/facebook/react/bridge/JavaScriptExecutorFactory;
    .locals 2

    .line 1
    iget-object v0, p0, LR8/t;->d:Ljava/util/List;

    .line 2
    .line 3
    invoke-static {v0}, LNa/u;->Z(Ljava/lang/Iterable;)Luc/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LR8/r;

    .line 8
    .line 9
    invoke-direct {v1}, LR8/r;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-static {v0, v1}, Luc/l;->K(Luc/i;Lkotlin/jvm/functions/Function1;)Luc/i;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, Luc/l;->C(Luc/i;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/facebook/react/bridge/JavaScriptExecutorFactory;

    .line 21
    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    const-string v0, "getJavaScriptExecutorFactory"

    .line 25
    .line 26
    invoke-virtual {p0, v0}, LR8/t;->v(Ljava/lang/String;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Lcom/facebook/react/bridge/JavaScriptExecutorFactory;

    .line 31
    .line 32
    :cond_0
    return-object v0
.end method

.method public getPackages()Ljava/util/List;
    .locals 1

    .line 1
    const-string v0, "getPackages"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LR8/t;->v(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/List;

    .line 8
    .line 9
    return-object v0
.end method

.method protected final p()Lcom/facebook/react/O;
    .locals 1

    .line 1
    iget-object v0, p0, LR8/t;->c:Lcom/facebook/react/O;

    .line 2
    .line 3
    return-object v0
.end method

.method public final s()Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, LR8/t;->d:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public final v(Ljava/lang/String;)Ljava/lang/Object;
    .locals 3

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LR8/t;->e:Lq/a;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lq/a;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/lang/reflect/Method;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const-class v0, Lcom/facebook/react/O;

    .line 18
    .line 19
    invoke-virtual {v0, p1, v1}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const/4 v2, 0x1

    .line 24
    invoke-virtual {v0, v2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 25
    .line 26
    .line 27
    iget-object v2, p0, LR8/t;->e:Lq/a;

    .line 28
    .line 29
    invoke-interface {v2, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    :cond_0
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, LR8/t;->c:Lcom/facebook/react/O;

    .line 36
    .line 37
    invoke-virtual {v0, p1, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    return-object p1
.end method
