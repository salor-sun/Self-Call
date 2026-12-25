.class final LM8/i0$s$a$b;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM8/i0$s$a;->t(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field final synthetic v:Lcom/android/billingclient/api/a;

.field final synthetic w:LM8/i0;

.field final synthetic x:LM8/b1;


# direct methods
.method constructor <init>(Lcom/android/billingclient/api/a;LM8/i0;LM8/b1;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM8/i0$s$a$b;->v:Lcom/android/billingclient/api/a;

    .line 2
    .line 3
    iput-object p2, p0, LM8/i0$s$a$b;->w:LM8/i0;

    .line 4
    .line 5
    iput-object p3, p0, LM8/i0$s$a$b;->x:LM8/b1;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1, p4}, LSa/m;-><init>(ILQa/e;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final A(LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, LM8/i0$s$a$b;->z(LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LM8/i0$s$a$b;

    .line 6
    .line 7
    sget-object v0, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, LM8/i0$s$a$b;->t(Ljava/lang/Object;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1}, LM8/i0$s$a$b;->A(LQa/e;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, LM8/i0$s$a$b;->u:I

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
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-object p1

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, LM8/i0$s$a$b;->v:Lcom/android/billingclient/api/a;

    .line 28
    .line 29
    iget-object p1, p0, LM8/i0$s$a$b;->w:LM8/i0;

    .line 30
    .line 31
    invoke-static {p1}, LM8/i0;->f0(LM8/i0;)LN8/v;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iget-object v3, p0, LM8/i0$s$a$b;->w:LM8/i0;

    .line 36
    .line 37
    invoke-static {v3}, LM8/i0;->U(LM8/i0;)LN8/h;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    iget-object v4, p0, LM8/i0$s$a$b;->x:LM8/b1;

    .line 42
    .line 43
    invoke-virtual {v4}, LM8/b1;->a()Ljava/util/List;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    iput v2, p0, LM8/i0$s$a$b;->u:I

    .line 48
    .line 49
    const-string v5, "inapp"

    .line 50
    .line 51
    move-object v6, p0

    .line 52
    move-object v2, p1

    .line 53
    invoke-static/range {v1 .. v6}, LN8/r;->g(Lcom/android/billingclient/api/a;LN8/v;LN8/h;Ljava/util/List;Ljava/lang/String;LQa/e;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    if-ne p1, v0, :cond_2

    .line 58
    .line 59
    return-object v0

    .line 60
    :cond_2
    return-object p1
.end method

.method public final z(LQa/e;)LQa/e;
    .locals 4

    .line 1
    new-instance v0, LM8/i0$s$a$b;

    .line 2
    .line 3
    iget-object v1, p0, LM8/i0$s$a$b;->v:Lcom/android/billingclient/api/a;

    .line 4
    .line 5
    iget-object v2, p0, LM8/i0$s$a$b;->w:LM8/i0;

    .line 6
    .line 7
    iget-object v3, p0, LM8/i0$s$a$b;->x:LM8/b1;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3, p1}, LM8/i0$s$a$b;-><init>(Lcom/android/billingclient/api/a;LM8/i0;LM8/b1;LQa/e;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method
