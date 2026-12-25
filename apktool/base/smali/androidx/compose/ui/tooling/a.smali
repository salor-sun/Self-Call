.class public final synthetic Landroidx/compose/ui/tooling/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:LG/x0;

.field public final synthetic r:[Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LG/x0;[Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/compose/ui/tooling/a;->q:LG/x0;

    iput-object p2, p0, Landroidx/compose/ui/tooling/a;->r:[Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/tooling/a;->q:LG/x0;

    iget-object v1, p0, Landroidx/compose/ui/tooling/a;->r:[Ljava/lang/Object;

    invoke-static {v0, v1}, Landroidx/compose/ui/tooling/PreviewActivity$b$a;->a(LG/x0;[Ljava/lang/Object;)LMa/D;

    move-result-object v0

    return-object v0
.end method
