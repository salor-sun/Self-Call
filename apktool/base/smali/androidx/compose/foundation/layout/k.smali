.class public final synthetic Landroidx/compose/foundation/layout/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:Landroidx/compose/ui/layout/m;

.field public final synthetic r:I

.field public final synthetic s:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/layout/m;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/compose/foundation/layout/k;->q:Landroidx/compose/ui/layout/m;

    iput p2, p0, Landroidx/compose/foundation/layout/k;->r:I

    iput p3, p0, Landroidx/compose/foundation/layout/k;->s:I

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/k;->q:Landroidx/compose/ui/layout/m;

    iget v1, p0, Landroidx/compose/foundation/layout/k;->r:I

    iget v2, p0, Landroidx/compose/foundation/layout/k;->s:I

    check-cast p1, Landroidx/compose/ui/layout/m$a;

    invoke-static {v0, v1, v2, p1}, Landroidx/compose/foundation/layout/l;->M1(Landroidx/compose/ui/layout/m;IILandroidx/compose/ui/layout/m$a;)LMa/D;

    move-result-object p1

    return-object p1
.end method
