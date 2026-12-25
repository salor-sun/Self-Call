.class final LO8/g$a;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO8/g;-><init>(LM8/P0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field final synthetic v:LO8/g;


# direct methods
.method constructor <init>(LO8/g;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO8/g$a;->v:LO8/g;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1, p2}, LSa/m;-><init>(ILQa/e;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final A(LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, LO8/g$a;->z(LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LO8/g$a;

    .line 6
    .line 7
    sget-object v0, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, LO8/g$a;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LQa/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LO8/g$a;->A(LQa/e;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, LO8/g$a;->u:I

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
    :try_start_0
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catch_0
    move-exception p1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1

    .line 26
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, LO8/g$a;->v:LO8/g;

    .line 30
    .line 31
    invoke-static {p1}, LO8/g;->g(LO8/g;)Ldev/hyo/openiap/listener/OpenIapPurchaseUpdateListener;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {p1, v1}, LO8/g;->z(Ldev/hyo/openiap/listener/OpenIapPurchaseUpdateListener;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, LO8/g$a;->v:LO8/g;

    .line 39
    .line 40
    invoke-static {p1}, LO8/g;->f(LO8/g;)Ldev/hyo/openiap/listener/OpenIapPurchaseErrorListener;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {p1, v1}, LO8/g;->y(Ldev/hyo/openiap/listener/OpenIapPurchaseErrorListener;)V

    .line 45
    .line 46
    .line 47
    :try_start_1
    iget-object p1, p0, LO8/g$a;->v:LO8/g;

    .line 48
    .line 49
    invoke-static {p1}, LO8/g;->d(LO8/g;)LM8/P0;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-interface {p1}, LM8/P0;->p()Lkotlin/jvm/functions/Function1;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iput v2, p0, LO8/g$a;->u:I

    .line 58
    .line 59
    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    if-ne p1, v0, :cond_2

    .line 64
    .line 65
    return-object v0

    .line 66
    :cond_2
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 67
    .line 68
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    iget-object v0, p0, LO8/g$a;->v:LO8/g;

    .line 73
    .line 74
    invoke-static {v0}, LO8/g;->i(LO8/g;)LAc/t;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    const/4 v1, 0x0

    .line 79
    invoke-static {v1}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-interface {v0, v1}, LAc/t;->setValue(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    iget-object v0, p0, LO8/g$a;->v:LO8/g;

    .line 87
    .line 88
    invoke-virtual {v0}, LO8/g;->q()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 89
    .line 90
    .line 91
    invoke-static {p1}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    return-object p1

    .line 96
    :goto_1
    iget-object v0, p0, LO8/g$a;->v:LO8/g;

    .line 97
    .line 98
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    invoke-static {v0, v1}, LO8/g;->m(LO8/g;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    throw p1
.end method

.method public final z(LQa/e;)LQa/e;
    .locals 2

    .line 1
    new-instance v0, LO8/g$a;

    .line 2
    .line 3
    iget-object v1, p0, LO8/g$a;->v:LO8/g;

    .line 4
    .line 5
    invoke-direct {v0, v1, p1}, LO8/g$a;-><init>(LO8/g;LQa/e;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
