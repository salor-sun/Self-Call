.class final Ly/f$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm0/s;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ly/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# static fields
.field public static final a:Ly/f$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ly/f$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ly/f$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ly/f$a;->a:Ly/f$a;

    .line 7
    .line 8
    return-void
.end method

.method constructor <init>()V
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
    invoke-static {p0}, Ly/f$a;->b(Landroidx/compose/ui/layout/m$a;)LMa/D;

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
.method public final d(Landroidx/compose/ui/layout/j;Ljava/util/List;J)Lm0/t;
    .locals 7

    .line 1
    invoke-static {p3, p4}, LK0/b;->n(J)I

    .line 2
    .line 3
    .line 4
    move-result v1

    .line 5
    invoke-static {p3, p4}, LK0/b;->m(J)I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    new-instance v4, Ly/e;

    .line 10
    .line 11
    invoke-direct {v4}, Ly/e;-><init>()V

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
