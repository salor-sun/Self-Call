.class public abstract LN8/j;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(ZZLjava/lang/Object;Ljava/lang/Object;Z)Ljava/lang/Object;
    .locals 0

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    if-nez p1, :cond_1

    .line 4
    .line 5
    if-nez p3, :cond_0

    .line 6
    .line 7
    return-object p2

    .line 8
    :cond_0
    return-object p3

    .line 9
    :cond_1
    if-nez p0, :cond_2

    .line 10
    .line 11
    if-eqz p4, :cond_2

    .line 12
    .line 13
    return-object p3

    .line 14
    :cond_2
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method public static final b(LM8/T;Lkotlin/jvm/functions/Function1;)Ljava/lang/Void;
    .locals 1

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "emitError"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    throw p0
.end method

.method public static final c(LM8/d;Ljava/util/Set;)Z
    .locals 3

    .line 1
    const-string v0, "billingPrograms"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p0, :cond_0

    .line 7
    .line 8
    sget-object p0, LM8/d;->s:LM8/d;

    .line 9
    .line 10
    :cond_0
    sget-object v0, LM8/d;->s:LM8/d;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    if-ne p0, v0, :cond_1

    .line 14
    .line 15
    return v1

    .line 16
    :cond_1
    check-cast p1, Ljava/lang/Iterable;

    .line 17
    .line 18
    instance-of v0, p1, Ljava/util/Collection;

    .line 19
    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    move-object v0, p1

    .line 23
    check-cast v0, Ljava/util/Collection;

    .line 24
    .line 25
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    return v1

    .line 32
    :cond_2
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    :cond_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_5

    .line 41
    .line 42
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, LM8/i;

    .line 47
    .line 48
    sget-object v2, LM8/d;->t:LM8/d;

    .line 49
    .line 50
    if-ne p0, v2, :cond_4

    .line 51
    .line 52
    sget-object v2, LM8/i;->t:LM8/i;

    .line 53
    .line 54
    if-eq v0, v2, :cond_3

    .line 55
    .line 56
    :cond_4
    const/4 p0, 0x1

    .line 57
    return p0

    .line 58
    :cond_5
    return v1
.end method

.method public static final d(JJZZ)Z
    .locals 0

    .line 1
    cmp-long p0, p0, p2

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    if-eqz p4, :cond_0

    .line 6
    .line 7
    if-eqz p5, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public static final e(DLjava/util/Collection;Ljava/util/Set;D)Z
    .locals 1

    .line 1
    const-string v0, "productIds"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "requestedSkus"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    cmpl-double p0, p0, p4

    .line 12
    .line 13
    if-ltz p0, :cond_2

    .line 14
    .line 15
    check-cast p2, Ljava/lang/Iterable;

    .line 16
    .line 17
    move-object p0, p2

    .line 18
    check-cast p0, Ljava/util/Collection;

    .line 19
    .line 20
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_2

    .line 36
    .line 37
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Ljava/lang/String;

    .line 42
    .line 43
    invoke-interface {p3, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_1

    .line 48
    .line 49
    const/4 p0, 0x1

    .line 50
    return p0

    .line 51
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 52
    return p0
.end method

.method public static final f(IZ)Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    if-ne p0, v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0

    .line 9
    :cond_1
    :goto_0
    return v0
.end method

.method public static final g(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;
    .locals 5

    .line 1
    new-instance v0, Lxc/o;

    .line 2
    .line 3
    invoke-static {p2}, LRa/b;->c(LQa/e;)LQa/e;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-direct {v0, v1, v2}, Lxc/o;-><init>(LQa/e;I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lxc/o;->D()V

    .line 12
    .line 13
    .line 14
    new-instance v1, Lbb/D;

    .line 15
    .line 16
    invoke-direct {v1}, Lbb/D;-><init>()V

    .line 17
    .line 18
    .line 19
    new-instance v2, Lbb/D;

    .line 20
    .line 21
    invoke-direct {v2}, Lbb/D;-><init>()V

    .line 22
    .line 23
    .line 24
    new-instance v3, LN8/j$a;

    .line 25
    .line 26
    invoke-direct {v3, p1, v2, v1}, LN8/j$a;-><init>(Lkotlin/jvm/functions/Function1;Lbb/D;Lbb/D;)V

    .line 27
    .line 28
    .line 29
    iput-object v3, v2, Lbb/D;->q:Ljava/lang/Object;

    .line 30
    .line 31
    new-instance v3, LN8/j$b;

    .line 32
    .line 33
    invoke-direct {v3, p1, v2}, LN8/j$b;-><init>(Lkotlin/jvm/functions/Function1;Lbb/D;)V

    .line 34
    .line 35
    .line 36
    invoke-static {v0, v3}, LN8/n;->a(Lxc/m;Lab/a;)LN8/m;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    iput-object v3, v1, Lbb/D;->q:Ljava/lang/Object;

    .line 41
    .line 42
    iget-object v1, v2, Lbb/D;->q:Ljava/lang/Object;

    .line 43
    .line 44
    const/4 v3, 0x0

    .line 45
    const-string v4, "listener"

    .line 46
    .line 47
    if-nez v1, :cond_0

    .line 48
    .line 49
    invoke-static {v4}, Lbb/n;->t(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    move-object v1, v3

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    check-cast v1, Ldev/hyo/openiap/listener/OpenIapDeveloperProvidedBillingListener;

    .line 55
    .line 56
    :goto_0
    invoke-interface {p0, v1}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    invoke-interface {v0}, Lxc/m;->b()Z

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    if-nez p0, :cond_2

    .line 64
    .line 65
    iget-object p0, v2, Lbb/D;->q:Ljava/lang/Object;

    .line 66
    .line 67
    if-nez p0, :cond_1

    .line 68
    .line 69
    invoke-static {v4}, Lbb/n;->t(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_1
    move-object v3, p0

    .line 74
    check-cast v3, Ldev/hyo/openiap/listener/OpenIapDeveloperProvidedBillingListener;

    .line 75
    .line 76
    :goto_1
    invoke-interface {p1, v3}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    :cond_2
    invoke-virtual {v0}, Lxc/o;->w()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    if-ne p0, p1, :cond_3

    .line 88
    .line 89
    invoke-static {p2}, LSa/h;->c(LQa/e;)V

    .line 90
    .line 91
    .line 92
    :cond_3
    return-object p0
.end method

.method public static final h(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;
    .locals 4

    .line 1
    new-instance v0, Lxc/o;

    .line 2
    .line 3
    invoke-static {p2}, LRa/b;->c(LQa/e;)LQa/e;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-direct {v0, v1, v2}, Lxc/o;-><init>(LQa/e;I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lxc/o;->D()V

    .line 12
    .line 13
    .line 14
    new-instance v1, Lbb/D;

    .line 15
    .line 16
    invoke-direct {v1}, Lbb/D;-><init>()V

    .line 17
    .line 18
    .line 19
    new-instance v2, LN8/j$d;

    .line 20
    .line 21
    invoke-direct {v2, p1, v1}, LN8/j$d;-><init>(Lkotlin/jvm/functions/Function1;Lbb/D;)V

    .line 22
    .line 23
    .line 24
    new-instance v3, LN8/j$c;

    .line 25
    .line 26
    invoke-direct {v3, p1, v2}, LN8/j$c;-><init>(Lkotlin/jvm/functions/Function1;LN8/j$d;)V

    .line 27
    .line 28
    .line 29
    invoke-static {v0, v3}, LN8/n;->a(Lxc/m;Lab/a;)LN8/m;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    iput-object v3, v1, Lbb/D;->q:Ljava/lang/Object;

    .line 34
    .line 35
    invoke-interface {p0, v2}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    invoke-interface {v0}, Lxc/m;->b()Z

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    if-nez p0, :cond_0

    .line 43
    .line 44
    invoke-interface {p1, v2}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    :cond_0
    invoke-virtual {v0}, Lxc/o;->w()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    if-ne p0, p1, :cond_1

    .line 56
    .line 57
    invoke-static {p2}, LSa/h;->c(LQa/e;)V

    .line 58
    .line 59
    .line 60
    :cond_1
    return-object p0
.end method

.method public static final i(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;
    .locals 4

    .line 1
    new-instance v0, Lxc/o;

    .line 2
    .line 3
    invoke-static {p2}, LRa/b;->c(LQa/e;)LQa/e;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-direct {v0, v1, v2}, Lxc/o;-><init>(LQa/e;I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lxc/o;->D()V

    .line 12
    .line 13
    .line 14
    new-instance v1, Lbb/D;

    .line 15
    .line 16
    invoke-direct {v1}, Lbb/D;-><init>()V

    .line 17
    .line 18
    .line 19
    new-instance v2, LN8/j$f;

    .line 20
    .line 21
    invoke-direct {v2, p1, v1}, LN8/j$f;-><init>(Lkotlin/jvm/functions/Function1;Lbb/D;)V

    .line 22
    .line 23
    .line 24
    new-instance v3, LN8/j$e;

    .line 25
    .line 26
    invoke-direct {v3, p1, v2}, LN8/j$e;-><init>(Lkotlin/jvm/functions/Function1;LN8/j$f;)V

    .line 27
    .line 28
    .line 29
    invoke-static {v0, v3}, LN8/n;->a(Lxc/m;Lab/a;)LN8/m;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    iput-object v3, v1, Lbb/D;->q:Ljava/lang/Object;

    .line 34
    .line 35
    invoke-interface {p0, v2}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    invoke-interface {v0}, Lxc/m;->b()Z

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    if-nez p0, :cond_0

    .line 43
    .line 44
    invoke-interface {p1, v2}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    :cond_0
    invoke-virtual {v0}, Lxc/o;->w()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    if-ne p0, p1, :cond_1

    .line 56
    .line 57
    invoke-static {p2}, LSa/h;->c(LQa/e;)V

    .line 58
    .line 59
    .line 60
    :cond_1
    return-object p0
.end method

.method public static final j(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;
    .locals 4

    .line 1
    new-instance v0, Lxc/o;

    .line 2
    .line 3
    invoke-static {p2}, LRa/b;->c(LQa/e;)LQa/e;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-direct {v0, v1, v2}, Lxc/o;-><init>(LQa/e;I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lxc/o;->D()V

    .line 12
    .line 13
    .line 14
    new-instance v1, Lbb/D;

    .line 15
    .line 16
    invoke-direct {v1}, Lbb/D;-><init>()V

    .line 17
    .line 18
    .line 19
    new-instance v2, LN8/j$h;

    .line 20
    .line 21
    invoke-direct {v2, p1, v1}, LN8/j$h;-><init>(Lkotlin/jvm/functions/Function1;Lbb/D;)V

    .line 22
    .line 23
    .line 24
    new-instance v3, LN8/j$g;

    .line 25
    .line 26
    invoke-direct {v3, p1, v2}, LN8/j$g;-><init>(Lkotlin/jvm/functions/Function1;LN8/j$h;)V

    .line 27
    .line 28
    .line 29
    invoke-static {v0, v3}, LN8/n;->a(Lxc/m;Lab/a;)LN8/m;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    iput-object v3, v1, Lbb/D;->q:Ljava/lang/Object;

    .line 34
    .line 35
    invoke-interface {p0, v2}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    invoke-interface {v0}, Lxc/m;->b()Z

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    if-nez p0, :cond_0

    .line 43
    .line 44
    invoke-interface {p1, v2}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    :cond_0
    invoke-virtual {v0}, Lxc/o;->w()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    if-ne p0, p1, :cond_1

    .line 56
    .line 57
    invoke-static {p2}, LSa/h;->c(LQa/e;)V

    .line 58
    .line 59
    .line 60
    :cond_1
    return-object p0
.end method

.method public static final k(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;
    .locals 5

    .line 1
    new-instance v0, Lxc/o;

    .line 2
    .line 3
    invoke-static {p2}, LRa/b;->c(LQa/e;)LQa/e;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-direct {v0, v1, v2}, Lxc/o;-><init>(LQa/e;I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lxc/o;->D()V

    .line 12
    .line 13
    .line 14
    new-instance v1, Lbb/D;

    .line 15
    .line 16
    invoke-direct {v1}, Lbb/D;-><init>()V

    .line 17
    .line 18
    .line 19
    new-instance v2, Lbb/D;

    .line 20
    .line 21
    invoke-direct {v2}, Lbb/D;-><init>()V

    .line 22
    .line 23
    .line 24
    new-instance v3, LN8/j$i;

    .line 25
    .line 26
    invoke-direct {v3, p1, v2, v1}, LN8/j$i;-><init>(Lkotlin/jvm/functions/Function1;Lbb/D;Lbb/D;)V

    .line 27
    .line 28
    .line 29
    iput-object v3, v2, Lbb/D;->q:Ljava/lang/Object;

    .line 30
    .line 31
    new-instance v3, LN8/j$j;

    .line 32
    .line 33
    invoke-direct {v3, p1, v2}, LN8/j$j;-><init>(Lkotlin/jvm/functions/Function1;Lbb/D;)V

    .line 34
    .line 35
    .line 36
    invoke-static {v0, v3}, LN8/n;->a(Lxc/m;Lab/a;)LN8/m;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    iput-object v3, v1, Lbb/D;->q:Ljava/lang/Object;

    .line 41
    .line 42
    iget-object v1, v2, Lbb/D;->q:Ljava/lang/Object;

    .line 43
    .line 44
    const/4 v3, 0x0

    .line 45
    const-string v4, "listener"

    .line 46
    .line 47
    if-nez v1, :cond_0

    .line 48
    .line 49
    invoke-static {v4}, Lbb/n;->t(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    move-object v1, v3

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    check-cast v1, Ldev/hyo/openiap/listener/OpenIapUserChoiceBillingListener;

    .line 55
    .line 56
    :goto_0
    invoke-interface {p0, v1}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    invoke-interface {v0}, Lxc/m;->b()Z

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    if-nez p0, :cond_2

    .line 64
    .line 65
    iget-object p0, v2, Lbb/D;->q:Ljava/lang/Object;

    .line 66
    .line 67
    if-nez p0, :cond_1

    .line 68
    .line 69
    invoke-static {v4}, Lbb/n;->t(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_1
    move-object v3, p0

    .line 74
    check-cast v3, Ldev/hyo/openiap/listener/OpenIapUserChoiceBillingListener;

    .line 75
    .line 76
    :goto_1
    invoke-interface {p1, v3}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    :cond_2
    invoke-virtual {v0}, Lxc/o;->w()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    if-ne p0, p1, :cond_3

    .line 88
    .line 89
    invoke-static {p2}, LSa/h;->c(LQa/e;)V

    .line 90
    .line 91
    .line 92
    :cond_3
    return-object p0
.end method

.method public static final l(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    invoke-static {p0}, Lvc/q;->f1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_1

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-lez v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    :goto_0
    if-eqz p0, :cond_1

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_1
    new-instance p0, LM8/T$C;

    .line 25
    .line 26
    const-string v0, "Store returned no authoritative storefront country code"

    .line 27
    .line 28
    invoke-direct {p0, v0}, LM8/T$C;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p0
.end method

.method public static final m(Ljava/util/Set;LM8/i;)Ljava/util/Set;
    .locals 5

    .line 1
    const-string v0, "pendingPrograms"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LNa/X;->b()Ljava/util/Set;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast p0, Ljava/lang/Iterable;

    .line 11
    .line 12
    new-instance v1, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    move-object v3, v2

    .line 32
    check-cast v3, LM8/i;

    .line 33
    .line 34
    sget-object v4, LM8/i;->s:LM8/i;

    .line 35
    .line 36
    if-ne v3, v4, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    invoke-interface {v0, v1}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 44
    .line 45
    .line 46
    if-eqz p1, :cond_3

    .line 47
    .line 48
    sget-object p0, LM8/i;->s:LM8/i;

    .line 49
    .line 50
    if-ne p1, p0, :cond_2

    .line 51
    .line 52
    const/4 p1, 0x0

    .line 53
    :cond_2
    if-eqz p1, :cond_3

    .line 54
    .line 55
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    :cond_3
    invoke-static {v0}, LNa/X;->a(Ljava/util/Set;)Ljava/util/Set;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0
.end method

.method public static final n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Z)Ljava/lang/Integer;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p3, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    if-nez p2, :cond_4

    .line 6
    .line 7
    const/4 p2, 0x5

    .line 8
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    if-eqz p0, :cond_3

    .line 13
    .line 14
    invoke-static {p0}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-eqz p0, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    if-eqz p1, :cond_2

    .line 22
    .line 23
    invoke-static {p1}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-eqz p0, :cond_3

    .line 28
    .line 29
    :cond_2
    return-object p2

    .line 30
    :cond_3
    :goto_0
    return-object v0

    .line 31
    :cond_4
    return-object p2
.end method

.method public static final o(Ljava/lang/String;Ljava/lang/String;)I
    .locals 2

    .line 1
    filled-new-array {p0, p1}, [Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, LNa/u;->o([Ljava/lang/Object;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const/4 p1, 0x0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    return p1

    .line 19
    :cond_0
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    move v0, p1

    .line 24
    :cond_1
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_4

    .line 29
    .line 30
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Ljava/lang/String;

    .line 35
    .line 36
    if-eqz v1, :cond_3

    .line 37
    .line 38
    invoke-static {v1}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_2

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    move v1, p1

    .line 46
    goto :goto_2

    .line 47
    :cond_3
    :goto_1
    const/4 v1, 0x1

    .line 48
    :goto_2
    if-nez v1, :cond_1

    .line 49
    .line 50
    add-int/lit8 v0, v0, 0x1

    .line 51
    .line 52
    if-gez v0, :cond_1

    .line 53
    .line 54
    invoke-static {}, LNa/u;->u()V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_4
    return v0
.end method

.method public static final p(LM8/u1;)LN8/i;
    .locals 17

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    move-object/from16 v1, p0

    .line 4
    .line 5
    invoke-static {v1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v1}, LM8/u1;->a()LM8/u1$b;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    instance-of v2, v0, LM8/u1$b$a;

    .line 13
    .line 14
    if-eqz v2, :cond_2

    .line 15
    .line 16
    check-cast v0, LM8/u1$b$a;

    .line 17
    .line 18
    invoke-virtual {v0}, LM8/u1$b$a;->a()LM8/v1;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v2}, LM8/v1;->b()LM8/s1;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    if-nez v2, :cond_1

    .line 27
    .line 28
    invoke-virtual {v0}, LM8/u1$b$a;->a()LM8/v1;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, LM8/v1;->a()LM8/s1;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    if-eqz v2, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 40
    .line 41
    const-string v1, "Google purchase parameters are required (use \'google\' field)"

    .line 42
    .line 43
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw v0

    .line 47
    :cond_1
    :goto_0
    new-instance v3, LN8/i;

    .line 48
    .line 49
    invoke-virtual {v2}, LM8/s1;->e()Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-virtual {v2}, LM8/s1;->f()Ljava/lang/Boolean;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    invoke-virtual {v2}, LM8/s1;->b()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    invoke-virtual {v2}, LM8/s1;->c()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v7

    .line 65
    invoke-virtual {v2}, LM8/s1;->d()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v8

    .line 69
    invoke-virtual {v2}, LM8/s1;->a()LM8/p;

    .line 70
    .line 71
    .line 72
    move-result-object v14

    .line 73
    invoke-virtual {v1}, LM8/u1;->b()LM8/a1;

    .line 74
    .line 75
    .line 76
    move-result-object v15

    .line 77
    invoke-virtual {v1}, LM8/u1;->c()Ljava/lang/Boolean;

    .line 78
    .line 79
    .line 80
    move-result-object v16

    .line 81
    const/4 v9, 0x0

    .line 82
    const/4 v10, 0x0

    .line 83
    const/4 v11, 0x0

    .line 84
    const/4 v12, 0x0

    .line 85
    const/4 v13, 0x0

    .line 86
    invoke-direct/range {v3 .. v16}, LN8/i;-><init>(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;LM8/L1;LM8/p;LM8/a1;Ljava/lang/Boolean;)V

    .line 87
    .line 88
    .line 89
    return-object v3

    .line 90
    :cond_2
    instance-of v2, v0, LM8/u1$b$b;

    .line 91
    .line 92
    if-eqz v2, :cond_5

    .line 93
    .line 94
    check-cast v0, LM8/u1$b$b;

    .line 95
    .line 96
    invoke-virtual {v0}, LM8/u1$b$b;->a()LM8/A1;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    invoke-virtual {v2}, LM8/A1;->b()LM8/y1;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    if-nez v2, :cond_4

    .line 105
    .line 106
    invoke-virtual {v0}, LM8/u1$b$b;->a()LM8/A1;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {v0}, LM8/A1;->a()LM8/y1;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    if-eqz v2, :cond_3

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 118
    .line 119
    const-string v1, "Google subscription parameters are required (use \'google\' field)"

    .line 120
    .line 121
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    throw v0

    .line 125
    :cond_4
    :goto_1
    new-instance v3, LN8/i;

    .line 126
    .line 127
    invoke-virtual {v2}, LM8/y1;->g()Ljava/util/List;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    invoke-virtual {v2}, LM8/y1;->j()Ljava/lang/Boolean;

    .line 132
    .line 133
    .line 134
    move-result-object v5

    .line 135
    invoke-virtual {v2}, LM8/y1;->b()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v6

    .line 139
    invoke-virtual {v2}, LM8/y1;->c()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v7

    .line 143
    invoke-virtual {v2}, LM8/y1;->e()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v9

    .line 147
    invoke-virtual {v2}, LM8/y1;->d()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v10

    .line 151
    invoke-virtual {v2}, LM8/y1;->f()Ljava/lang/Integer;

    .line 152
    .line 153
    .line 154
    move-result-object v11

    .line 155
    invoke-virtual {v2}, LM8/y1;->h()Ljava/util/List;

    .line 156
    .line 157
    .line 158
    move-result-object v12

    .line 159
    invoke-virtual {v2}, LM8/y1;->i()LM8/L1;

    .line 160
    .line 161
    .line 162
    move-result-object v13

    .line 163
    invoke-virtual {v2}, LM8/y1;->a()LM8/p;

    .line 164
    .line 165
    .line 166
    move-result-object v14

    .line 167
    invoke-virtual {v1}, LM8/u1;->b()LM8/a1;

    .line 168
    .line 169
    .line 170
    move-result-object v15

    .line 171
    invoke-virtual {v1}, LM8/u1;->c()Ljava/lang/Boolean;

    .line 172
    .line 173
    .line 174
    move-result-object v16

    .line 175
    const/4 v8, 0x0

    .line 176
    invoke-direct/range {v3 .. v16}, LN8/i;-><init>(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;LM8/L1;LM8/p;LM8/a1;Ljava/lang/Boolean;)V

    .line 177
    .line 178
    .line 179
    return-object v3

    .line 180
    :cond_5
    new-instance v0, LMa/n;

    .line 181
    .line 182
    invoke-direct {v0}, LMa/n;-><init>()V

    .line 183
    .line 184
    .line 185
    throw v0
.end method

.method public static final q(LM8/T;)LM8/k1;
    .locals 11

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    sget-object v0, LMa/q;->r:LMa/q$a;

    .line 7
    .line 8
    sget-object v0, LM8/x;->r:LM8/x$a;

    .line 9
    .line 10
    invoke-virtual {p0}, LM8/T;->d()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, LM8/x$a;->a(Ljava/lang/String;)LM8/x;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception v0

    .line 24
    sget-object v1, LMa/q;->r:LMa/q$a;

    .line 25
    .line 26
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    :goto_0
    invoke-static {v0}, LMa/q;->d(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    if-nez v1, :cond_0

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_0
    sget-object v0, LM8/x;->s:LM8/x;

    .line 42
    .line 43
    :goto_1
    move-object v2, v0

    .line 44
    check-cast v2, LM8/x;

    .line 45
    .line 46
    instance-of v0, p0, LM8/T$v;

    .line 47
    .line 48
    const/4 v1, 0x0

    .line 49
    if-eqz v0, :cond_1

    .line 50
    .line 51
    move-object v0, p0

    .line 52
    check-cast v0, LM8/T$v;

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_1
    move-object v0, v1

    .line 56
    :goto_2
    instance-of v3, p0, LM8/T$A;

    .line 57
    .line 58
    if-eqz v3, :cond_2

    .line 59
    .line 60
    move-object v3, p0

    .line 61
    check-cast v3, LM8/T$A;

    .line 62
    .line 63
    invoke-virtual {v3}, LM8/T$A;->l()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    :goto_3
    move-object v6, v3

    .line 68
    goto :goto_4

    .line 69
    :cond_2
    invoke-virtual {p0}, LM8/T;->f()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    goto :goto_3

    .line 74
    :goto_4
    invoke-virtual {p0}, LM8/T;->e()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-virtual {p0}, LM8/T;->getMessage()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    if-eqz v0, :cond_3

    .line 83
    .line 84
    invoke-virtual {v0}, LM8/T$v;->n()Ljava/lang/Integer;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    move-object v9, v4

    .line 89
    goto :goto_5

    .line 90
    :cond_3
    move-object v9, v1

    .line 91
    :goto_5
    if-eqz v0, :cond_4

    .line 92
    .line 93
    invoke-virtual {v0}, LM8/T$v;->l()Ljava/util/List;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    move-object v7, v4

    .line 98
    goto :goto_6

    .line 99
    :cond_4
    move-object v7, v1

    .line 100
    :goto_6
    if-eqz v0, :cond_5

    .line 101
    .line 102
    invoke-virtual {v0}, LM8/T$v;->m()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    move-object v8, v4

    .line 107
    goto :goto_7

    .line 108
    :cond_5
    move-object v8, v1

    .line 109
    :goto_7
    if-eqz v0, :cond_6

    .line 110
    .line 111
    invoke-virtual {v0}, LM8/T$v;->o()Ljava/lang/Boolean;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    :cond_6
    move-object v4, v1

    .line 116
    invoke-virtual {p0}, LM8/T;->g()LM8/G1;

    .line 117
    .line 118
    .line 119
    move-result-object v10

    .line 120
    new-instance v1, LM8/k1;

    .line 121
    .line 122
    invoke-direct/range {v1 .. v10}, LM8/k1;-><init>(LM8/x;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;LM8/G1;)V

    .line 123
    .line 124
    .line 125
    return-object v1
.end method
