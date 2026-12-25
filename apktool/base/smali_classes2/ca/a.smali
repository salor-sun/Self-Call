.class public final synthetic Lca/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:Lca/b;


# direct methods
.method public synthetic constructor <init>(Lca/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lca/a;->q:Lca/b;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lca/a;->q:Lca/b;

    invoke-static {v0}, Lca/b;->a(Lca/b;)Lexpo/modules/kotlin/types/b;

    move-result-object v0

    return-object v0
.end method
