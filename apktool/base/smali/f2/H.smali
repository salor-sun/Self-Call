.class public final synthetic Lf2/H;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lf2/I$a;

.field public final synthetic r:LL1/b;


# direct methods
.method public synthetic constructor <init>(Lf2/I$a;LL1/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf2/H;->q:Lf2/I$a;

    iput-object p2, p0, Lf2/H;->r:LL1/b;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lf2/H;->q:Lf2/I$a;

    iget-object v1, p0, Lf2/H;->r:LL1/b;

    invoke-static {v0, v1}, Lf2/I$a;->d(Lf2/I$a;LL1/b;)V

    return-void
.end method
