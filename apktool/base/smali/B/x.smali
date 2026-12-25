.class final LB/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm0/s;


# instance fields
.field private final a:Lab/a;


# direct methods
.method public constructor <init>(Lab/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LB/x;->a:Lab/a;

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Ljava/util/List;LB/x;Landroidx/compose/ui/layout/m$a;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LB/x;->b(Ljava/util/List;LB/x;Landroidx/compose/ui/layout/m$a;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method private static final b(Ljava/util/List;LB/x;Landroidx/compose/ui/layout/m$a;)LMa/D;
    .locals 10

    .line 1
    iget-object p1, p1, LB/x;->a:Lab/a;

    .line 2
    .line 3
    invoke-static {p0, p1}, LB/o;->B(Ljava/util/List;Lab/a;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_1

    .line 8
    .line 9
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    const/4 v0, 0x0

    .line 14
    :goto_0
    if-ge v0, p1, :cond_1

    .line 15
    .line 16
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lkotlin/Pair;

    .line 21
    .line 22
    invoke-virtual {v1}, Lkotlin/Pair;->a()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    move-object v4, v2

    .line 27
    check-cast v4, Landroidx/compose/ui/layout/m;

    .line 28
    .line 29
    invoke-virtual {v1}, Lkotlin/Pair;->b()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Lab/a;

    .line 34
    .line 35
    if-eqz v1, :cond_0

    .line 36
    .line 37
    invoke-interface {v1}, Lab/a;->invoke()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, LK0/n;

    .line 42
    .line 43
    invoke-virtual {v1}, LK0/n;->m()J

    .line 44
    .line 45
    .line 46
    move-result-wide v1

    .line 47
    :goto_1
    move-wide v5, v1

    .line 48
    goto :goto_2

    .line 49
    :cond_0
    sget-object v1, LK0/n;->b:LK0/n$a;

    .line 50
    .line 51
    invoke-virtual {v1}, LK0/n$a;->b()J

    .line 52
    .line 53
    .line 54
    move-result-wide v1

    .line 55
    goto :goto_1

    .line 56
    :goto_2
    const/4 v8, 0x2

    .line 57
    const/4 v9, 0x0

    .line 58
    const/4 v7, 0x0

    .line 59
    move-object v3, p2

    .line 60
    invoke-static/range {v3 .. v9}, Landroidx/compose/ui/layout/m$a;->P(Landroidx/compose/ui/layout/m$a;Landroidx/compose/ui/layout/m;JFILjava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    add-int/lit8 v0, v0, 0x1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    sget-object p0, LMa/D;->a:LMa/D;

    .line 67
    .line 68
    return-object p0
.end method


# virtual methods
.method public d(Landroidx/compose/ui/layout/j;Ljava/util/List;J)Lm0/t;
    .locals 7

    .line 1
    invoke-static {p3, p4}, LK0/b;->l(J)I

    .line 2
    .line 3
    .line 4
    move-result v1

    .line 5
    invoke-static {p3, p4}, LK0/b;->k(J)I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    new-instance v4, LB/w;

    .line 10
    .line 11
    invoke-direct {v4, p2, p0}, LB/w;-><init>(Ljava/util/List;LB/x;)V

    .line 12
    .line 13
    .line 14
    const/4 v5, 0x4

    .line 15
    const/4 v6, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    move-object v0, p1

    .line 18
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/j;->k0(Landroidx/compose/ui/layout/j;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lm0/t;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method
