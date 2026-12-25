.class public final synthetic LZ1/V;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LZ1/W;

.field public final synthetic r:Lh2/J;


# direct methods
.method public synthetic constructor <init>(LZ1/W;Lh2/J;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LZ1/V;->q:LZ1/W;

    iput-object p2, p0, LZ1/V;->r:Lh2/J;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LZ1/V;->q:LZ1/W;

    iget-object v1, p0, LZ1/V;->r:Lh2/J;

    invoke-static {v0, v1}, LZ1/W;->s(LZ1/W;Lh2/J;)V

    return-void
.end method
