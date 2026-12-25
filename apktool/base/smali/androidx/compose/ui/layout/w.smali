.class public final Landroidx/compose/ui/layout/w;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/layout/w$a;
    }
.end annotation


# instance fields
.field private final a:Landroidx/compose/ui/layout/x;

.field private b:Landroidx/compose/ui/layout/h;

.field private final c:Lkotlin/jvm/functions/Function2;

.field private final d:Lkotlin/jvm/functions/Function2;

.field private final e:Lkotlin/jvm/functions/Function2;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 5
    sget-object v0, Landroidx/compose/ui/layout/k;->a:Landroidx/compose/ui/layout/k;

    invoke-direct {p0, v0}, Landroidx/compose/ui/layout/w;-><init>(Landroidx/compose/ui/layout/x;)V

    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/layout/x;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/compose/ui/layout/w;->a:Landroidx/compose/ui/layout/x;

    .line 2
    new-instance p1, Landroidx/compose/ui/layout/w$d;

    invoke-direct {p1, p0}, Landroidx/compose/ui/layout/w$d;-><init>(Landroidx/compose/ui/layout/w;)V

    iput-object p1, p0, Landroidx/compose/ui/layout/w;->c:Lkotlin/jvm/functions/Function2;

    .line 3
    new-instance p1, Landroidx/compose/ui/layout/w$b;

    invoke-direct {p1, p0}, Landroidx/compose/ui/layout/w$b;-><init>(Landroidx/compose/ui/layout/w;)V

    iput-object p1, p0, Landroidx/compose/ui/layout/w;->d:Lkotlin/jvm/functions/Function2;

    .line 4
    new-instance p1, Landroidx/compose/ui/layout/w$c;

    invoke-direct {p1, p0}, Landroidx/compose/ui/layout/w$c;-><init>(Landroidx/compose/ui/layout/w;)V

    iput-object p1, p0, Landroidx/compose/ui/layout/w;->e:Lkotlin/jvm/functions/Function2;

    return-void
.end method

.method public static final synthetic a(Landroidx/compose/ui/layout/w;)Landroidx/compose/ui/layout/x;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/compose/ui/layout/w;->a:Landroidx/compose/ui/layout/x;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic b(Landroidx/compose/ui/layout/w;)Landroidx/compose/ui/layout/h;
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/layout/w;->h()Landroidx/compose/ui/layout/h;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic c(Landroidx/compose/ui/layout/w;Landroidx/compose/ui/layout/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/compose/ui/layout/w;->b:Landroidx/compose/ui/layout/h;

    .line 2
    .line 3
    return-void
.end method

.method private final h()Landroidx/compose/ui/layout/h;
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/w;->b:Landroidx/compose/ui/layout/h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 7
    .line 8
    const-string v1, "SubcomposeLayoutState is not attached to SubcomposeLayout"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method


# virtual methods
.method public final d()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/layout/w;->h()Landroidx/compose/ui/layout/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/layout/h;->A()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final e()Lkotlin/jvm/functions/Function2;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/w;->d:Lkotlin/jvm/functions/Function2;

    .line 2
    .line 3
    return-object v0
.end method

.method public final f()Lkotlin/jvm/functions/Function2;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/w;->e:Lkotlin/jvm/functions/Function2;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g()Lkotlin/jvm/functions/Function2;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/w;->c:Lkotlin/jvm/functions/Function2;

    .line 2
    .line 3
    return-object v0
.end method
