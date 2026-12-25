.class abstract synthetic LAc/h;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(LAc/c;LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, LBc/o;->q:LBc/o;

    .line 2
    .line 3
    invoke-interface {p0, v0, p1}, LAc/c;->a(LAc/d;LQa/e;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-ne p0, p1, :cond_0

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    sget-object p0, LMa/D;->a:LMa/D;

    .line 15
    .line 16
    return-object p0
.end method

.method public static final b(LAc/c;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-static {p0, p1}, LAc/e;->n(LAc/c;Lkotlin/jvm/functions/Function2;)LAc/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 p1, 0x0

    .line 6
    const/4 v0, 0x2

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-static {p0, v1, p1, v0, p1}, LAc/e;->c(LAc/c;ILzc/a;ILjava/lang/Object;)LAc/c;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-static {p0, p2}, LAc/e;->d(LAc/c;LQa/e;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-ne p0, p1, :cond_0

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_0
    sget-object p0, LMa/D;->a:LMa/D;

    .line 24
    .line 25
    return-object p0
.end method

.method public static final c(LAc/c;Lxc/N;)Lxc/w0;
    .locals 6

    .line 1
    new-instance v3, LAc/h$a;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {v3, p0, v0}, LAc/h$a;-><init>(LAc/c;LQa/e;)V

    .line 5
    .line 6
    .line 7
    const/4 v4, 0x3

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    move-object v0, p1

    .line 12
    invoke-static/range {v0 .. v5}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
