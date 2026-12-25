.class public final synthetic Lf2/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lf2/q;


# direct methods
.method public synthetic constructor <init>(Lf2/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf2/n;->q:Lf2/q;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lf2/n;->q:Lf2/q;

    invoke-static {v0}, Lf2/q;->b(Lf2/q;)V

    return-void
.end method
