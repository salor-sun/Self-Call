.class final Landroidx/compose/ui/graphics/h$b;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/graphics/h;->d0(Landroidx/compose/ui/layout/j;Lm0/r;J)Lm0/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Landroidx/compose/ui/layout/m;

.field final synthetic s:Landroidx/compose/ui/graphics/h;


# direct methods
.method constructor <init>(Landroidx/compose/ui/layout/m;Landroidx/compose/ui/graphics/h;)V
    .locals 0

    iput-object p1, p0, Landroidx/compose/ui/graphics/h$b;->r:Landroidx/compose/ui/layout/m;

    iput-object p2, p0, Landroidx/compose/ui/graphics/h$b;->s:Landroidx/compose/ui/graphics/h;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/layout/m$a;)V
    .locals 8

    .line 1
    iget-object v1, p0, Landroidx/compose/ui/graphics/h$b;->r:Landroidx/compose/ui/layout/m;

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/compose/ui/graphics/h$b;->s:Landroidx/compose/ui/graphics/h;

    .line 4
    .line 5
    invoke-static {v0}, Landroidx/compose/ui/graphics/h;->M1(Landroidx/compose/ui/graphics/h;)Lkotlin/jvm/functions/Function1;

    .line 6
    .line 7
    .line 8
    move-result-object v5

    .line 9
    const/4 v6, 0x4

    .line 10
    const/4 v7, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    move-object v0, p1

    .line 15
    invoke-static/range {v0 .. v7}, Landroidx/compose/ui/layout/m$a;->Y(Landroidx/compose/ui/layout/m$a;Landroidx/compose/ui/layout/m;IIFLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroidx/compose/ui/layout/m$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/ui/graphics/h$b;->a(Landroidx/compose/ui/layout/m$a;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, LMa/D;->a:LMa/D;

    .line 7
    .line 8
    return-object p1
.end method
