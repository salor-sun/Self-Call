.class final LM8/i0$Q$a;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM8/i0$Q;->t(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:Ljava/lang/Object;

.field v:I

.field final synthetic w:LM8/i0;


# direct methods
.method constructor <init>(LM8/i0;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM8/i0$Q$a;->w:LM8/i0;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, LSa/m;-><init>(ILQa/e;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 1

    .line 1
    new-instance p1, LM8/i0$Q$a;

    .line 2
    .line 3
    iget-object v0, p0, LM8/i0$Q$a;->w:LM8/i0;

    .line 4
    .line 5
    invoke-direct {p1, v0, p2}, LM8/i0$Q$a;-><init>(LM8/i0;LQa/e;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, LM8/i0$Q$a;->v:I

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
    iget-object v0, p0, LM8/i0$Q$a;->u:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lcom/android/billingclient/api/a;

    .line 15
    .line 16
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p1

    .line 28
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, LM8/i0$Q$a;->w:LM8/i0;

    .line 32
    .line 33
    invoke-static {p1}, LM8/i0;->V(LM8/i0;)Lcom/android/billingclient/api/a;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    if-eqz v3, :cond_3

    .line 38
    .line 39
    iget-object p1, p0, LM8/i0$Q$a;->w:LM8/i0;

    .line 40
    .line 41
    invoke-static {p1}, LM8/i0;->U(LM8/i0;)LN8/h;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    invoke-static {v3}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iput-object p1, p0, LM8/i0$Q$a;->u:Ljava/lang/Object;

    .line 50
    .line 51
    iput v2, p0, LM8/i0$Q$a;->v:I

    .line 52
    .line 53
    const/4 v5, 0x0

    .line 54
    const/4 v7, 0x4

    .line 55
    const/4 v8, 0x0

    .line 56
    move-object v6, p0

    .line 57
    invoke-static/range {v3 .. v8}, LN8/r;->n(Lcom/android/billingclient/api/a;LN8/h;ZLQa/e;ILjava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-ne p1, v0, :cond_2

    .line 62
    .line 63
    return-object v0

    .line 64
    :cond_2
    :goto_0
    sget-object p1, LMa/D;->a:LMa/D;

    .line 65
    .line 66
    return-object p1

    .line 67
    :cond_3
    sget-object p1, LM8/T$o;->w:LM8/T$o;

    .line 68
    .line 69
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
    invoke-virtual {p0, p1, p2}, LM8/i0$Q$a;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final z(Lxc/N;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LM8/i0$Q$a;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LM8/i0$Q$a;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LM8/i0$Q$a;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
