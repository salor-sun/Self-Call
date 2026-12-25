.class public final synthetic Landroidx/compose/foundation/layout/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:Landroidx/compose/foundation/layout/j;

.field public final synthetic r:Landroidx/compose/ui/layout/m;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/layout/j;Landroidx/compose/ui/layout/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/compose/foundation/layout/i;->q:Landroidx/compose/foundation/layout/j;

    iput-object p2, p0, Landroidx/compose/foundation/layout/i;->r:Landroidx/compose/ui/layout/m;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/i;->q:Landroidx/compose/foundation/layout/j;

    iget-object v1, p0, Landroidx/compose/foundation/layout/i;->r:Landroidx/compose/ui/layout/m;

    check-cast p1, Landroidx/compose/ui/layout/m$a;

    invoke-static {v0, v1, p1}, Landroidx/compose/foundation/layout/j;->M1(Landroidx/compose/foundation/layout/j;Landroidx/compose/ui/layout/m;Landroidx/compose/ui/layout/m$a;)LMa/D;

    move-result-object p1

    return-object p1
.end method
