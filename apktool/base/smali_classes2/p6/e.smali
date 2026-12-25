.class public final synthetic Lp6/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lp6/g;


# direct methods
.method public synthetic constructor <init>(Lp6/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lp6/e;->q:Lp6/g;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lp6/e;->q:Lp6/g;

    invoke-static {v0}, Lp6/g;->e(Lp6/g;)V

    return-void
.end method
