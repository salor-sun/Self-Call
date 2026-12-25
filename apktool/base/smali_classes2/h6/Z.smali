.class public final synthetic Lh6/Z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lh6/a0;


# direct methods
.method public synthetic constructor <init>(Lh6/a0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh6/Z;->q:Lh6/a0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lh6/Z;->q:Lh6/a0;

    invoke-static {v0}, Lh6/a0;->b(Lh6/a0;)V

    return-void
.end method
