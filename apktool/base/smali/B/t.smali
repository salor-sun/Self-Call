.class final LB/t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm0/s;


# static fields
.field public static final a:LB/t;

.field private static final b:Lkotlin/jvm/functions/Function1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LB/t;

    .line 2
    .line 3
    invoke-direct {v0}, LB/t;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LB/t;->a:LB/t;

    .line 7
    .line 8
    new-instance v0, LB/s;

    .line 9
    .line 10
    invoke-direct {v0}, LB/s;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LB/t;->b:Lkotlin/jvm/functions/Function1;

    .line 14
    .line 15
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Landroidx/compose/ui/layout/m$a;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0}, LB/t;->b(Landroidx/compose/ui/layout/m$a;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method private static final b(Landroidx/compose/ui/layout/m$a;)LMa/D;
    .locals 0

    .line 1
    sget-object p0, LMa/D;->a:LMa/D;

    .line 2
    .line 3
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
    sget-object v4, LB/t;->b:Lkotlin/jvm/functions/Function1;

    .line 10
    .line 11
    const/4 v5, 0x4

    .line 12
    const/4 v6, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    move-object v0, p1

    .line 15
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/j;->k0(Landroidx/compose/ui/layout/j;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lm0/t;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method
