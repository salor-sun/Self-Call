.class public final synthetic Landroidx/compose/foundation/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:Landroidx/compose/foundation/d;

.field public final synthetic r:Lc0/c;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/d;Lc0/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/compose/foundation/c;->q:Landroidx/compose/foundation/d;

    iput-object p2, p0, Landroidx/compose/foundation/c;->r:Lc0/c;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/c;->q:Landroidx/compose/foundation/d;

    iget-object v1, p0, Landroidx/compose/foundation/c;->r:Lc0/c;

    invoke-static {v0, v1}, Landroidx/compose/foundation/d;->M1(Landroidx/compose/foundation/d;Lc0/c;)LMa/D;

    move-result-object v0

    return-object v0
.end method
