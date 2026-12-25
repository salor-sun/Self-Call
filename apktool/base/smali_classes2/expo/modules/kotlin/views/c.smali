.class public Lexpo/modules/kotlin/views/c;
.super Lexpo/modules/kotlin/views/a;
.source "SourceFile"


# instance fields
.field private final c:Lkotlin/jvm/functions/Function2;

.field private final d:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Lca/b;Lkotlin/jvm/functions/Function2;)V
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "propType"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "setter"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0, p1, p2}, Lexpo/modules/kotlin/views/a;-><init>(Ljava/lang/String;Lca/b;)V

    .line 17
    .line 18
    .line 19
    iput-object p3, p0, Lexpo/modules/kotlin/views/c;->c:Lkotlin/jvm/functions/Function2;

    .line 20
    .line 21
    invoke-virtual {p2}, Lca/b;->g()Lib/n;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-interface {p1}, Lib/n;->f()Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    iput-boolean p1, p0, Lexpo/modules/kotlin/views/c;->d:Z

    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public c(Lcom/facebook/react/bridge/Dynamic;Landroid/view/View;LL9/c;)V
    .locals 7

    .line 1
    const-string v0, "prop"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onView"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    :try_start_0
    iget-object v0, p0, Lexpo/modules/kotlin/views/c;->c:Lkotlin/jvm/functions/Function2;

    .line 12
    .line 13
    invoke-virtual {p0}, Lexpo/modules/kotlin/views/a;->b()Lca/b;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const/4 v5, 0x4

    .line 18
    const/4 v6, 0x0

    .line 19
    const/4 v4, 0x0

    .line 20
    move-object v2, p1

    .line 21
    move-object v3, p3

    .line 22
    invoke-static/range {v1 .. v6}, Lca/b;->c(Lca/b;Ljava/lang/Object;LL9/c;ZILjava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-interface {v0, p2, p1}, Lkotlin/jvm/functions/Function2;->w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    sget-object p1, LMa/D;->a:LMa/D;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    return-void

    .line 32
    :catchall_0
    move-exception v0

    .line 33
    move-object p1, v0

    .line 34
    instance-of p3, p1, Lexpo/modules/kotlin/exception/CodedException;

    .line 35
    .line 36
    if-nez p3, :cond_1

    .line 37
    .line 38
    instance-of p3, p1, Ld9/a;

    .line 39
    .line 40
    if-eqz p3, :cond_0

    .line 41
    .line 42
    new-instance p3, Lexpo/modules/kotlin/exception/CodedException;

    .line 43
    .line 44
    check-cast p1, Ld9/a;

    .line 45
    .line 46
    invoke-virtual {p1}, Ld9/a;->a()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    const-string v1, "getCode(...)"

    .line 51
    .line 52
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-direct {p3, v0, v1, p1}, Lexpo/modules/kotlin/exception/CodedException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_0
    new-instance p3, Lexpo/modules/kotlin/exception/UnexpectedException;

    .line 68
    .line 69
    invoke-direct {p3, p1}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    move-object p3, p1

    .line 74
    check-cast p3, Lexpo/modules/kotlin/exception/CodedException;

    .line 75
    .line 76
    :goto_0
    new-instance p1, LT9/x;

    .line 77
    .line 78
    invoke-virtual {p0}, Lexpo/modules/kotlin/views/a;->a()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    invoke-static {p2}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    invoke-direct {p1, v0, p2, p3}, LT9/x;-><init>(Ljava/lang/String;Lib/d;Lexpo/modules/kotlin/exception/CodedException;)V

    .line 91
    .line 92
    .line 93
    throw p1
.end method
