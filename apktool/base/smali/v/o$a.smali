.class final Lv/o$a;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv/o;->f2(Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field private synthetic v:Ljava/lang/Object;

.field final synthetic w:Lkotlin/jvm/functions/Function2;

.field final synthetic x:Lv/o;


# direct methods
.method constructor <init>(Lkotlin/jvm/functions/Function2;Lv/o;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv/o$a;->w:Lkotlin/jvm/functions/Function2;

    .line 2
    .line 3
    iput-object p2, p0, Lv/o$a;->x:Lv/o;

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

.method private static final C(Lv/k;Lv/o;Lv/b$b;)LMa/D;
    .locals 2

    .line 1
    invoke-virtual {p2}, Lv/b$b;->a()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {p1, v0, v1}, Lv/o;->u2(Lv/o;J)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-static {p1}, Lv/o;->s2(Lv/o;)Lv/s;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {v0, v1, p1}, Lv/m;->d(JLv/s;)F

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-interface {p0, p1}, Lv/k;->a(F)V

    .line 18
    .line 19
    .line 20
    sget-object p0, LMa/D;->a:LMa/D;

    .line 21
    .line 22
    return-object p0
.end method

.method public static synthetic z(Lv/k;Lv/o;Lv/b$b;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lv/o$a;->C(Lv/k;Lv/o;Lv/b$b;)LMa/D;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final A(Lv/k;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lv/o$a;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lv/o$a;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lv/o$a;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 3

    .line 1
    new-instance v0, Lv/o$a;

    .line 2
    .line 3
    iget-object v1, p0, Lv/o$a;->w:Lkotlin/jvm/functions/Function2;

    .line 4
    .line 5
    iget-object v2, p0, Lv/o$a;->x:Lv/o;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p2}, Lv/o$a;-><init>(Lkotlin/jvm/functions/Function2;Lv/o;LQa/e;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lv/o$a;->v:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lv/o$a;->u:I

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
    goto :goto_0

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
    iget-object p1, p0, Lv/o$a;->v:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, Lv/k;

    .line 30
    .line 31
    iget-object v1, p0, Lv/o$a;->w:Lkotlin/jvm/functions/Function2;

    .line 32
    .line 33
    iget-object v3, p0, Lv/o$a;->x:Lv/o;

    .line 34
    .line 35
    new-instance v4, Lv/n;

    .line 36
    .line 37
    invoke-direct {v4, p1, v3}, Lv/n;-><init>(Lv/k;Lv/o;)V

    .line 38
    .line 39
    .line 40
    iput v2, p0, Lv/o$a;->u:I

    .line 41
    .line 42
    invoke-interface {v1, v4, p0}, Lkotlin/jvm/functions/Function2;->w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    if-ne p1, v0, :cond_2

    .line 47
    .line 48
    return-object v0

    .line 49
    :cond_2
    :goto_0
    sget-object p1, LMa/D;->a:LMa/D;

    .line 50
    .line 51
    return-object p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lv/k;

    .line 2
    .line 3
    check-cast p2, LQa/e;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lv/o$a;->A(Lv/k;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
