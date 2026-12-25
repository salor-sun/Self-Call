.class public final Lla/n$p;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lab/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lla/n;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field u:I

.field synthetic v:Ljava/lang/Object;

.field final synthetic w:Lla/n;

.field x:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LQa/e;Lla/n;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lla/n$p;->w:Lla/n;

    .line 2
    .line 3
    const/4 p2, 0x3

    .line 4
    invoke-direct {p0, p2, p1}, LSa/m;-><init>(ILQa/e;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lxc/N;

    .line 2
    .line 3
    check-cast p2, [Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p3, LQa/e;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lla/n$p;->z(Lxc/N;[Ljava/lang/Object;LQa/e;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lla/n$p;->u:I

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x1

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    if-eq v1, v4, :cond_1

    .line 13
    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    move-object v9, p0

    .line 20
    goto :goto_2

    .line 21
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    .line 25
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p1

    .line 29
    :cond_1
    iget-object v1, p0, Lla/n$p;->x:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v1, [Ljava/lang/String;

    .line 32
    .line 33
    iget-object v4, p0, Lla/n$p;->v:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v4, Ljava/lang/String;

    .line 36
    .line 37
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    move-object v9, p0

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lla/n$p;->v:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p1, [Ljava/lang/Object;

    .line 48
    .line 49
    const/4 v1, 0x0

    .line 50
    aget-object v5, p1, v1

    .line 51
    .line 52
    aget-object p1, p1, v4

    .line 53
    .line 54
    check-cast p1, Ljava/lang/String;

    .line 55
    .line 56
    move-object v7, v5

    .line 57
    check-cast v7, [Ljava/lang/String;

    .line 58
    .line 59
    iget-object v5, p0, Lla/n$p;->w:Lla/n;

    .line 60
    .line 61
    invoke-static {v5, v1, v4, v3}, Lla/n;->T(Lla/n;ZILjava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    iget-object v6, p0, Lla/n$p;->w:Lla/n;

    .line 65
    .line 66
    iput-object p1, p0, Lla/n$p;->v:Ljava/lang/Object;

    .line 67
    .line 68
    iput-object v7, p0, Lla/n$p;->x:Ljava/lang/Object;

    .line 69
    .line 70
    iput v4, p0, Lla/n$p;->u:I

    .line 71
    .line 72
    const/4 v8, 0x0

    .line 73
    const/4 v10, 0x2

    .line 74
    const/4 v11, 0x0

    .line 75
    move-object v9, p0

    .line 76
    invoke-static/range {v6 .. v11}, Lla/n;->R(Lla/n;[Ljava/lang/String;ZLQa/e;ILjava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    if-ne v1, v0, :cond_3

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_3
    move-object v4, p1

    .line 84
    move-object v1, v7

    .line 85
    :goto_0
    iget-object p1, v9, Lla/n$p;->w:Lla/n;

    .line 86
    .line 87
    invoke-static {p1}, Lla/n;->q(Lla/n;)Landroid/content/Context;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    iput-object v3, v9, Lla/n$p;->v:Ljava/lang/Object;

    .line 92
    .line 93
    iput-object v3, v9, Lla/n$p;->x:Ljava/lang/Object;

    .line 94
    .line 95
    iput v2, v9, Lla/n$p;->u:I

    .line 96
    .line 97
    invoke-static {p1, v1, v4, p0}, Lma/l;->a(Landroid/content/Context;[Ljava/lang/String;Ljava/lang/String;LQa/e;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    if-ne p1, v0, :cond_4

    .line 102
    .line 103
    :goto_1
    return-object v0

    .line 104
    :cond_4
    :goto_2
    sget-object p1, LMa/D;->a:LMa/D;

    .line 105
    .line 106
    return-object p1
.end method

.method public final z(Lxc/N;[Ljava/lang/Object;LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance p1, Lla/n$p;

    .line 2
    .line 3
    iget-object v0, p0, Lla/n$p;->w:Lla/n;

    .line 4
    .line 5
    invoke-direct {p1, p3, v0}, Lla/n$p;-><init>(LQa/e;Lla/n;)V

    .line 6
    .line 7
    .line 8
    iput-object p2, p1, Lla/n$p;->v:Ljava/lang/Object;

    .line 9
    .line 10
    sget-object p2, LMa/D;->a:LMa/D;

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Lla/n$p;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
