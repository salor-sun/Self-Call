.class public final synthetic Lj5/F;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:Lj5/W;


# direct methods
.method public synthetic constructor <init>(Lj5/W;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj5/F;->q:Lj5/W;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lj5/F;->q:Lj5/W;

    invoke-static {v0}, Lj5/W;->r(Lj5/W;)Lcom/facebook/imagepipeline/producers/d0;

    move-result-object v0

    return-object v0
.end method
