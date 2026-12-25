.class public final LBc/h;
.super LBc/g;
.source "SourceFile"


# direct methods
.method public constructor <init>(LAc/c;LQa/i;ILzc/a;)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, LBc/g;-><init>(LAc/c;LQa/i;ILzc/a;)V

    return-void
.end method

.method public synthetic constructor <init>(LAc/c;LQa/i;ILzc/a;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_0

    .line 1
    sget-object p2, LQa/j;->q:LQa/j;

    :cond_0
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_1

    const/4 p3, -0x3

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    .line 2
    sget-object p4, Lzc/a;->q:Lzc/a;

    .line 3
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, LBc/h;-><init>(LAc/c;LQa/i;ILzc/a;)V

    return-void
.end method


# virtual methods
.method protected h(LQa/i;ILzc/a;)LBc/e;
    .locals 2

    .line 1
    new-instance v0, LBc/h;

    .line 2
    .line 3
    iget-object v1, p0, LBc/g;->t:LAc/c;

    .line 4
    .line 5
    invoke-direct {v0, v1, p1, p2, p3}, LBc/h;-><init>(LAc/c;LQa/i;ILzc/a;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public j()LAc/c;
    .locals 1

    .line 1
    iget-object v0, p0, LBc/g;->t:LAc/c;

    .line 2
    .line 3
    return-object v0
.end method

.method protected s(LAc/d;LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LBc/g;->t:LAc/c;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, LAc/c;->a(LAc/d;LQa/e;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    if-ne p1, p2, :cond_0

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    sget-object p1, LMa/D;->a:LMa/D;

    .line 15
    .line 16
    return-object p1
.end method
