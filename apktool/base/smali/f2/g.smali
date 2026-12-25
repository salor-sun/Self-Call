.class public final synthetic Lf2/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lf2/e$b;


# direct methods
.method public synthetic constructor <init>(Lf2/e$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf2/g;->q:Lf2/e$b;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lf2/g;->q:Lf2/e$b;

    invoke-static {v0}, Lf2/e$b;->e(Lf2/e$b;)V

    return-void
.end method
