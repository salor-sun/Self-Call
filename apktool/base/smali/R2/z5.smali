.class public final synthetic LR2/z5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/D6;

.field public final synthetic r:LR2/c3$g;


# direct methods
.method public synthetic constructor <init>(LR2/D6;LR2/c3$g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/z5;->q:LR2/D6;

    iput-object p2, p0, LR2/z5;->r:LR2/c3$g;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/z5;->q:LR2/D6;

    iget-object v1, p0, LR2/z5;->r:LR2/c3$g;

    invoke-static {v0, v1}, LR2/D6;->h3(LR2/D6;LR2/c3$g;)V

    return-void
.end method
