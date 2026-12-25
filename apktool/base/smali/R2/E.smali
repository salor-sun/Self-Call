.class public final synthetic LR2/E;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/A;


# direct methods
.method public synthetic constructor <init>(LR2/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/E;->q:LR2/A;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, LR2/E;->q:LR2/A;

    invoke-virtual {v0}, LR2/A;->a()V

    return-void
.end method
