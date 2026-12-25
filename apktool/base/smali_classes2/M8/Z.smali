.class public final synthetic LM8/Z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:Ljava/util/List;

.field public final synthetic r:LM8/i0;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;LM8/i0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM8/Z;->q:Ljava/util/List;

    iput-object p2, p0, LM8/Z;->r:LM8/i0;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LM8/Z;->q:Ljava/util/List;

    iget-object v1, p0, LM8/Z;->r:LM8/i0;

    invoke-static {v0, v1}, LM8/i0;->q(Ljava/util/List;LM8/i0;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
