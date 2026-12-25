.class public final synthetic Lp6/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lp6/m;


# direct methods
.method public synthetic constructor <init>(Lp6/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lp6/k;->q:Lp6/m;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lp6/k;->q:Lp6/m;

    invoke-static {v0}, Lp6/m;->f(Lp6/m;)V

    return-void
.end method
