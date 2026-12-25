.class abstract synthetic Lxc/j;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(LQa/i;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    .locals 4

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LQa/f;->c:LQa/f$b;

    .line 6
    .line 7
    invoke-interface {p0, v1}, LQa/i;->m(LQa/i$c;)LQa/i$b;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, LQa/f;

    .line 12
    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    sget-object v1, Lxc/S0;->a:Lxc/S0;

    .line 16
    .line 17
    invoke-virtual {v1}, Lxc/S0;->b()Lxc/h0;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    sget-object v2, Lxc/p0;->q:Lxc/p0;

    .line 22
    .line 23
    invoke-interface {p0, v1}, LQa/i;->R0(LQa/i;)LQa/i;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-static {v2, p0}, Lxc/H;->k(Lxc/N;LQa/i;)LQa/i;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    goto :goto_3

    .line 32
    :cond_0
    instance-of v2, v1, Lxc/h0;

    .line 33
    .line 34
    const/4 v3, 0x0

    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    check-cast v1, Lxc/h0;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    move-object v1, v3

    .line 41
    :goto_0
    if-eqz v1, :cond_4

    .line 42
    .line 43
    invoke-virtual {v1}, Lxc/h0;->k1()Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_2

    .line 48
    .line 49
    move-object v3, v1

    .line 50
    :cond_2
    if-nez v3, :cond_3

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_3
    move-object v1, v3

    .line 54
    goto :goto_2

    .line 55
    :cond_4
    :goto_1
    sget-object v1, Lxc/S0;->a:Lxc/S0;

    .line 56
    .line 57
    invoke-virtual {v1}, Lxc/S0;->a()Lxc/h0;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    :goto_2
    sget-object v2, Lxc/p0;->q:Lxc/p0;

    .line 62
    .line 63
    invoke-static {v2, p0}, Lxc/H;->k(Lxc/N;LQa/i;)LQa/i;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    :goto_3
    new-instance v2, Lxc/g;

    .line 68
    .line 69
    invoke-direct {v2, p0, v0, v1}, Lxc/g;-><init>(LQa/i;Ljava/lang/Thread;Lxc/h0;)V

    .line 70
    .line 71
    .line 72
    sget-object p0, Lxc/P;->q:Lxc/P;

    .line 73
    .line 74
    invoke-virtual {v2, p0, v2, p1}, Lxc/a;->a1(Lxc/P;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v2}, Lxc/g;->b1()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    return-object p0
.end method
