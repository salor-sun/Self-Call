.class public final synthetic Lf7/t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lf7/v;


# direct methods
.method public synthetic constructor <init>(Lf7/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf7/t;->q:Lf7/v;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lf7/t;->q:Lf7/v;

    invoke-static {v0}, Lf7/v;->b(Lf7/v;)V

    return-void
.end method
