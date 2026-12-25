.class public final synthetic Landroidx/compose/foundation/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:Landroidx/compose/foundation/i;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/compose/foundation/h;->q:Landroidx/compose/foundation/i;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/h;->q:Landroidx/compose/foundation/i;

    invoke-static {v0}, Landroidx/compose/foundation/i;->z2(Landroidx/compose/foundation/i;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
