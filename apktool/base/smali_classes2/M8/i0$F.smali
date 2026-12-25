.class final LM8/i0$F;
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
    iput-object p1, p0, LM8/i0$F;->x:LM8/i0;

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
    check-cast p1, LM8/i;

    .line 2
    .line 3
    check-cast p2, LM8/q;

    .line 4
    .line 5
    check-cast p3, LQa/e;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, LM8/i0$F;->z(LM8/i;LM8/q;LQa/e;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, LM8/i0$F;->v:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LM8/i;

    .line 4
    .line 5
    iget-object v1, p0, LM8/i0$F;->w:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, LM8/q;

    .line 8
    .line 9
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    iget v3, p0, LM8/i0$F;->u:I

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
    iget-object p1, p0, LM8/i0$F;->x:LM8/i0;

    .line 36
    .line 37
    invoke-static {v0}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    iput-object v3, p0, LM8/i0$F;->v:Ljava/lang/Object;

    .line 42
    .line 43
    invoke-static {v1}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    iput-object v3, p0, LM8/i0$F;->w:Ljava/lang/Object;

    .line 48
    .line 49
    iput v4, p0, LM8/i0$F;->u:I

    .line 50
    .line 51
    invoke-virtual {p1, v0, v1, p0}, LM8/i0;->l(LM8/i;LM8/q;LQa/e;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    if-ne p1, v2, :cond_2

    .line 56
    .line 57
    return-object v2

    .line 58
    :cond_2
    return-object p1
.end method

.method public final z(LM8/i;LM8/q;LQa/e;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, LM8/i0$F;

    .line 2
    .line 3
    iget-object v1, p0, LM8/i0$F;->x:LM8/i0;

    .line 4
    .line 5
    invoke-direct {v0, v1, p3}, LM8/i0$F;-><init>(LM8/i0;LQa/e;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, LM8/i0$F;->v:Ljava/lang/Object;

    .line 9
    .line 10
    iput-object p2, v0, LM8/i0$F;->w:Ljava/lang/Object;

    .line 11
    .line 12
    sget-object p1, LMa/D;->a:LMa/D;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, LM8/i0$F;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method
