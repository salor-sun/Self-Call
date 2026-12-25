.class public abstract Landroidx/compose/foundation/p;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:LG/W0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lu/o;

    .line 2
    .line 3
    invoke-direct {v0}, Lu/o;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-static {v2, v0, v1, v2}, LG/H;->h(LG/P1;Lab/a;ILjava/lang/Object;)LG/W0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sput-object v0, Landroidx/compose/foundation/p;->a:LG/W0;

    .line 13
    .line 14
    return-void
.end method

.method public static synthetic a()Lu/m;
    .locals 1

    .line 1
    invoke-static {}, Landroidx/compose/foundation/p;->b()Lu/m;

    move-result-object v0

    return-object v0
.end method

.method private static final b()Lu/m;
    .locals 1

    .line 1
    sget-object v0, Landroidx/compose/foundation/m;->a:Landroidx/compose/foundation/m;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final c()LG/W0;
    .locals 1

    .line 1
    sget-object v0, Landroidx/compose/foundation/p;->a:LG/W0;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final d(Landroidx/compose/ui/e;Lw/i;Lu/m;)Landroidx/compose/ui/e;
    .locals 2

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    return-object p0

    .line 4
    :cond_0
    instance-of v0, p2, Lu/p;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    new-instance v0, Landroidx/compose/foundation/IndicationModifierElement;

    .line 9
    .line 10
    check-cast p2, Lu/p;

    .line 11
    .line 12
    invoke-direct {v0, p1, p2}, Landroidx/compose/foundation/IndicationModifierElement;-><init>(Lw/i;Lu/p;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p0, v0}, Landroidx/compose/ui/e;->c(Landroidx/compose/ui/e;)Landroidx/compose/ui/e;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_1
    invoke-static {}, Landroidx/compose/ui/platform/I0;->b()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    new-instance v0, Landroidx/compose/foundation/p$a;

    .line 27
    .line 28
    invoke-direct {v0, p1, p2}, Landroidx/compose/foundation/p$a;-><init>(Lw/i;Lu/m;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    invoke-static {}, Landroidx/compose/ui/platform/I0;->a()Lkotlin/jvm/functions/Function1;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    :goto_0
    new-instance v1, Landroidx/compose/foundation/p$b;

    .line 37
    .line 38
    invoke-direct {v1, p2, p1}, Landroidx/compose/foundation/p$b;-><init>(Lu/m;Lw/i;)V

    .line 39
    .line 40
    .line 41
    invoke-static {p0, v0, v1}, Landroidx/compose/ui/c;->b(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;Lab/o;)Landroidx/compose/ui/e;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0
.end method
