.class final LM8/i0$t;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lab/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM8/i0;-><init>(Landroid/content/Context;LM8/c;Ldev/hyo/openiap/listener/UserChoiceBillingListener;Ldev/hyo/openiap/listener/DeveloperProvidedBillingListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field synthetic v:Ljava/lang/Object;

.field synthetic w:Ljava/lang/Object;

.field final synthetic x:LM8/i0;


# direct methods
.method constructor <init>(LM8/i0;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM8/i0$t;->x:LM8/i0;

    .line 2
    .line 3
    const/4 p1, 0x3

    .line 4
    invoke-direct {p0, p1, p2}, LSa/m;-><init>(ILQa/e;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LM8/h1;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Boolean;

    .line 4
    .line 5
    check-cast p3, LQa/e;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, LM8/i0$t;->z(LM8/h1;Ljava/lang/Boolean;LQa/e;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, LM8/i0$t;->v:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LM8/h1;

    .line 4
    .line 5
    iget-object v1, p0, LM8/i0$t;->w:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    iget v3, p0, LM8/i0$t;->u:I

    .line 14
    .line 15
    const/4 v4, 0x1

    .line 16
    if-eqz v3, :cond_1

    .line 17
    .line 18
    if-ne v3, v4, :cond_0

    .line 19
    .line 20
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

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
    invoke-static {}, Lxc/c0;->b()Lxc/J;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    new-instance v3, LM8/i0$t$a;

    .line 40
    .line 41
    iget-object v5, p0, LM8/i0$t;->x:LM8/i0;

    .line 42
    .line 43
    const/4 v6, 0x0

    .line 44
    invoke-direct {v3, v5, v0, v1, v6}, LM8/i0$t$a;-><init>(LM8/i0;LM8/h1;Ljava/lang/Boolean;LQa/e;)V

    .line 45
    .line 46
    .line 47
    invoke-static {v0}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iput-object v0, p0, LM8/i0$t;->v:Ljava/lang/Object;

    .line 52
    .line 53
    invoke-static {v1}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iput-object v0, p0, LM8/i0$t;->w:Ljava/lang/Object;

    .line 58
    .line 59
    iput v4, p0, LM8/i0$t;->u:I

    .line 60
    .line 61
    invoke-static {p1, v3, p0}, Lxc/i;->f(LQa/i;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    if-ne p1, v2, :cond_2

    .line 66
    .line 67
    return-object v2

    .line 68
    :cond_2
    :goto_0
    sget-object p1, LMa/D;->a:LMa/D;

    .line 69
    .line 70
    return-object p1
.end method

.method public final z(LM8/h1;Ljava/lang/Boolean;LQa/e;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, LM8/i0$t;

    .line 2
    .line 3
    iget-object v1, p0, LM8/i0$t;->x:LM8/i0;

    .line 4
    .line 5
    invoke-direct {v0, v1, p3}, LM8/i0$t;-><init>(LM8/i0;LQa/e;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, LM8/i0$t;->v:Ljava/lang/Object;

    .line 9
    .line 10
    iput-object p2, v0, LM8/i0$t;->w:Ljava/lang/Object;

    .line 11
    .line 12
    sget-object p1, LMa/D;->a:LMa/D;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, LM8/i0$t;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method
