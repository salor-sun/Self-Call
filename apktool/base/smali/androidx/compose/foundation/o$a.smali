.class final Landroidx/compose/foundation/o$a;
.super LSa/d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/o;->O1(LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field t:Ljava/lang/Object;

.field synthetic u:Ljava/lang/Object;

.field final synthetic v:Landroidx/compose/foundation/o;

.field w:I


# direct methods
.method constructor <init>(Landroidx/compose/foundation/o;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/o$a;->v:Landroidx/compose/foundation/o;

    .line 2
    .line 3
    invoke-direct {p0, p2}, LSa/d;-><init>(LQa/e;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/o$a;->u:Ljava/lang/Object;

    iget p1, p0, Landroidx/compose/foundation/o$a;->w:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Landroidx/compose/foundation/o$a;->w:I

    iget-object p1, p0, Landroidx/compose/foundation/o$a;->v:Landroidx/compose/foundation/o;

    invoke-static {p1, p0}, Landroidx/compose/foundation/o;->M1(Landroidx/compose/foundation/o;LQa/e;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
