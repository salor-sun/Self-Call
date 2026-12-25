.class final Lu9/j$f;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lu9/j;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field final synthetic v:Lu9/j;

.field final synthetic w:LL9/s;


# direct methods
.method constructor <init>(Lu9/j;LL9/s;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu9/j$f;->v:Lu9/j;

    .line 2
    .line 3
    iput-object p2, p0, Lu9/j$f;->w:LL9/s;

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


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 2

    .line 1
    new-instance p1, Lu9/j$f;

    .line 2
    .line 3
    iget-object v0, p0, Lu9/j$f;->v:Lu9/j;

    .line 4
    .line 5
    iget-object v1, p0, Lu9/j$f;->w:LL9/s;

    .line 6
    .line 7
    invoke-direct {p1, v0, v1, p2}, Lu9/j$f;-><init>(Lu9/j;LL9/s;LQa/e;)V

    .line 8
    .line 9
    .line 10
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
    iget v1, p0, Lu9/j$f;->u:I

    .line 6
    .line 7
    const-string v2, "createAlternativeBillingTokenAndroid"

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    if-ne v1, v3, :cond_0

    .line 13
    .line 14
    :try_start_0
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catch_0
    move-exception p1

    .line 19
    goto :goto_3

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
    :try_start_1
    iget-object p1, p0, Lu9/j$f;->v:Lu9/j;

    .line 32
    .line 33
    invoke-static {p1}, Lu9/j;->u(Lu9/j;)LM8/i0;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iput v3, p0, Lu9/j$f;->u:I

    .line 38
    .line 39
    invoke-virtual {p1, p0}, LM8/i0;->R0(LQa/e;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    if-ne p1, v0, :cond_2

    .line 44
    .line 45
    return-object v0

    .line 46
    :cond_2
    :goto_0
    check-cast p1, Ljava/lang/String;

    .line 47
    .line 48
    sget-object v0, Lu9/g;->a:Lu9/g;

    .line 49
    .line 50
    if-eqz p1, :cond_4

    .line 51
    .line 52
    invoke-static {p1}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_3

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_3
    const-string v1, "<token>"

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_4
    :goto_1
    const-string v1, "<empty>"

    .line 63
    .line 64
    :goto_2
    invoke-virtual {v0, v2, v1}, Lu9/g;->d(Ljava/lang/String;Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iget-object v0, p0, Lu9/j$f;->w:LL9/s;

    .line 68
    .line 69
    invoke-interface {v0, p1}, LL9/s;->resolve(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 70
    .line 71
    .line 72
    goto :goto_4

    .line 73
    :goto_3
    sget-object v0, Lu9/g;->a:Lu9/g;

    .line 74
    .line 75
    invoke-virtual {v0, v2, p1}, Lu9/g;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, Lu9/j$f;->w:LL9/s;

    .line 79
    .line 80
    sget-object v1, LM8/T$z;->z:LM8/T$z$a;

    .line 81
    .line 82
    invoke-virtual {v1}, LM8/T$z$a;->a()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    const/4 v2, 0x0

    .line 91
    invoke-interface {v0, v1, p1, v2}, LL9/s;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 92
    .line 93
    .line 94
    :goto_4
    sget-object p1, LMa/D;->a:LMa/D;

    .line 95
    .line 96
    return-object p1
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
    invoke-virtual {p0, p1, p2}, Lu9/j$f;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lu9/j$f;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lu9/j$f;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lu9/j$f;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
