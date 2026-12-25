.class final Landroidx/compose/ui/platform/O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT/i;


# instance fields
.field private final q:LG/w0;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/high16 v0, 0x3f800000    # 1.0f

    .line 5
    .line 6
    invoke-static {v0}, LG/T0;->a(F)LG/w0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Landroidx/compose/ui/platform/O0;->q:LG/w0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public M()F
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/O0;->q:LG/w0;

    .line 2
    .line 3
    invoke-interface {v0}, LG/c0;->a()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public M0(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LT/i$a;->a(LT/i;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public R0(LQa/i;)LQa/i;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LT/i$a;->d(LT/i;LQa/i;)LQa/i;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public a(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/O0;->q:LG/w0;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LG/w0;->j(F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public m(LQa/i$c;)LQa/i$b;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LT/i$a;->b(LT/i;LQa/i$c;)LQa/i$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public p0(LQa/i$c;)LQa/i;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LT/i$a;->c(LT/i;LQa/i$c;)LQa/i;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
