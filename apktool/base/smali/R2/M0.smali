.class public final synthetic LR2/M0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/N1;


# direct methods
.method public synthetic constructor <init>(LR2/N1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/M0;->q:LR2/N1;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, LR2/M0;->q:LR2/N1;

    invoke-static {v0}, LR2/N1;->x1(LR2/N1;)V

    return-void
.end method
