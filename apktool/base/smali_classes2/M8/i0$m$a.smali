.class final LM8/i0$m$a;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM8/i0$m;->t(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:Ljava/lang/Object;

.field v:Ljava/lang/Object;

.field w:I

.field final synthetic x:LM8/i0;

.field final synthetic y:Ljava/lang/String;


# direct methods
.method constructor <init>(LM8/i0;Ljava/lang/String;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM8/i0$m$a;->x:LM8/i0;

    .line 2
    .line 3
    iput-object p2, p0, LM8/i0$m$a;->y:Ljava/lang/String;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, LSa/m;-><init>(ILQa/e;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic A(LN8/f;Lcom/android/billingclient/api/e;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LM8/i0$m$a;->E(LN8/f;Lcom/android/billingclient/api/e;Ljava/lang/String;)V

    return-void
.end method

.method private static final D(Lcom/android/billingclient/api/a;Lx3/p;LN8/f;)LMa/D;
    .locals 1

    .line 1
    new-instance v0, LM8/o0;

    .line 2
    .line 3
    invoke-direct {v0, p2}, LM8/o0;-><init>(LN8/f;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/android/billingclient/api/a;->b(Lx3/p;Lx3/q;)V

    .line 7
    .line 8
    .line 9
    sget-object p0, LMa/D;->a:LMa/D;

    .line 10
    .line 11
    return-object p0
.end method

.method private static final E(LN8/f;Lcom/android/billingclient/api/e;Ljava/lang/String;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/android/billingclient/api/e;->c()I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    const/4 v0, 0x2

    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    sget-object p2, LM8/V;->a:LM8/V;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/android/billingclient/api/e;->a()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    new-instance v2, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v3, "Failed to consume purchase: "

    .line 21
    .line 22
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const-string v2, "OpenIapModule"

    .line 33
    .line 34
    invoke-virtual {p2, p1, v2}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 38
    .line 39
    invoke-static {p0, p1, v1, v0, v1}, LN8/f;->g(LN8/f;Ljava/lang/Object;Lab/a;ILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 44
    .line 45
    invoke-static {p0, p1, v1, v0, v1}, LN8/f;->g(LN8/f;Ljava/lang/Object;Lab/a;ILjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public static synthetic z(Lcom/android/billingclient/api/a;Lx3/p;LN8/f;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LM8/i0$m$a;->D(Lcom/android/billingclient/api/a;Lx3/p;LN8/f;)LMa/D;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final C(Lxc/N;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LM8/i0$m$a;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LM8/i0$m$a;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LM8/i0$m$a;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 2

    .line 1
    new-instance p1, LM8/i0$m$a;

    .line 2
    .line 3
    iget-object v0, p0, LM8/i0$m$a;->x:LM8/i0;

    .line 4
    .line 5
    iget-object v1, p0, LM8/i0$m$a;->y:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p1, v0, v1, p2}, LM8/i0$m$a;-><init>(LM8/i0;Ljava/lang/String;LQa/e;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, LM8/i0$m$a;->w:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, LM8/i0$m$a;->v:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lx3/p;

    .line 15
    .line 16
    iget-object v0, p0, LM8/i0$m$a;->u:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, Lcom/android/billingclient/api/a;

    .line 19
    .line 20
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-object p1

    .line 24
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 27
    .line 28
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p1

    .line 32
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, LM8/i0$m$a;->x:LM8/i0;

    .line 36
    .line 37
    invoke-static {p1}, LM8/i0;->V(LM8/i0;)Lcom/android/billingclient/api/a;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    if-eqz p1, :cond_3

    .line 42
    .line 43
    invoke-static {}, Lx3/p;->b()Lx3/p$a;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    iget-object v3, p0, LM8/i0$m$a;->y:Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {v1, v3}, Lx3/p$a;->b(Ljava/lang/String;)Lx3/p$a;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v1}, Lx3/p$a;->a()Lx3/p;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    const-string v3, "build(...)"

    .line 58
    .line 59
    invoke-static {v1, v3}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    iget-object v3, p0, LM8/i0$m$a;->x:LM8/i0;

    .line 63
    .line 64
    invoke-static {v3}, LM8/i0;->U(LM8/i0;)LN8/h;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    new-instance v4, LM8/n0;

    .line 69
    .line 70
    invoke-direct {v4, p1, v1}, LM8/n0;-><init>(Lcom/android/billingclient/api/a;Lx3/p;)V

    .line 71
    .line 72
    .line 73
    invoke-static {p1}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    iput-object v5, p0, LM8/i0$m$a;->u:Ljava/lang/Object;

    .line 78
    .line 79
    invoke-static {v1}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    iput-object v1, p0, LM8/i0$m$a;->v:Ljava/lang/Object;

    .line 84
    .line 85
    iput v2, p0, LM8/i0$m$a;->w:I

    .line 86
    .line 87
    invoke-virtual {v3, p1, v4, p0}, LN8/h;->f(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    if-ne p1, v0, :cond_2

    .line 92
    .line 93
    return-object v0

    .line 94
    :cond_2
    return-object p1

    .line 95
    :cond_3
    sget-object p1, LM8/T$o;->w:LM8/T$o;

    .line 96
    .line 97
    throw p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lxc/N;

    .line 2
    .line 3
    check-cast p2, LQa/e;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LM8/i0$m$a;->C(Lxc/N;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
