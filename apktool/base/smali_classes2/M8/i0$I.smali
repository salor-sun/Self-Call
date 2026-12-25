.class final LM8/i0$I;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM8/i0;-><init>(Landroid/content/Context;LM8/c;Ldev/hyo/openiap/listener/UserChoiceBillingListener;Ldev/hyo/openiap/listener/DeveloperProvidedBillingListener;)V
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
    iput-object p1, p0, LM8/i0$I;->w:LM8/i0;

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
    invoke-virtual {p0, p1}, LM8/i0$I;->z(LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LM8/i0$I;

    .line 6
    .line 7
    sget-object v0, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, LM8/i0$I;->t(Ljava/lang/Object;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1}, LM8/i0$I;->A(LQa/e;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, LM8/i0$I;->v:I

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
    iget-object v0, p0, LM8/i0$I;->u:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Landroid/app/Activity;

    .line 15
    .line 16
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-object p1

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
    iget-object p1, p0, LM8/i0$I;->w:LM8/i0;

    .line 32
    .line 33
    invoke-static {p1}, LM8/i0;->a0(LM8/i0;)Ljava/lang/ref/WeakReference;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    if-eqz p1, :cond_2

    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Landroid/app/Activity;

    .line 44
    .line 45
    if-nez p1, :cond_3

    .line 46
    .line 47
    :cond_2
    iget-object p1, p0, LM8/i0$I;->w:LM8/i0;

    .line 48
    .line 49
    invoke-static {p1}, LM8/i0;->c0(LM8/i0;)Landroid/app/Activity;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    if-eqz p1, :cond_5

    .line 54
    .line 55
    :cond_3
    iget-object v1, p0, LM8/i0$I;->w:LM8/i0;

    .line 56
    .line 57
    invoke-static {p1}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    iput-object v3, p0, LM8/i0$I;->u:Ljava/lang/Object;

    .line 62
    .line 63
    iput v2, p0, LM8/i0$I;->v:I

    .line 64
    .line 65
    invoke-virtual {v1, p1, p0}, LM8/i0;->K1(Landroid/app/Activity;LQa/e;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-ne p1, v0, :cond_4

    .line 70
    .line 71
    return-object v0

    .line 72
    :cond_4
    return-object p1

    .line 73
    :cond_5
    sget-object p1, LM8/T$l;->w:LM8/T$l;

    .line 74
    .line 75
    throw p1
.end method

.method public final z(LQa/e;)LQa/e;
    .locals 2

    .line 1
    new-instance v0, LM8/i0$I;

    .line 2
    .line 3
    iget-object v1, p0, LM8/i0$I;->w:LM8/i0;

    .line 4
    .line 5
    invoke-direct {v0, v1, p1}, LM8/i0$I;-><init>(LM8/i0;LQa/e;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
