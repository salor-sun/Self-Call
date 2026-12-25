.class public final synthetic Ly/K;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:[Landroidx/compose/ui/layout/m;

.field public final synthetic r:Ly/L;

.field public final synthetic s:I

.field public final synthetic t:I

.field public final synthetic u:[I


# direct methods
.method public synthetic constructor <init>([Landroidx/compose/ui/layout/m;Ly/L;II[I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ly/K;->q:[Landroidx/compose/ui/layout/m;

    iput-object p2, p0, Ly/K;->r:Ly/L;

    iput p3, p0, Ly/K;->s:I

    iput p4, p0, Ly/K;->t:I

    iput-object p5, p0, Ly/K;->u:[I

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v0, p0, Ly/K;->q:[Landroidx/compose/ui/layout/m;

    iget-object v1, p0, Ly/K;->r:Ly/L;

    iget v2, p0, Ly/K;->s:I

    iget v3, p0, Ly/K;->t:I

    iget-object v4, p0, Ly/K;->u:[I

    move-object v5, p1

    check-cast v5, Landroidx/compose/ui/layout/m$a;

    invoke-static/range {v0 .. v5}, Ly/L;->h([Landroidx/compose/ui/layout/m;Ly/L;II[ILandroidx/compose/ui/layout/m$a;)LMa/D;

    move-result-object p1

    return-object p1
.end method
