.class public final synthetic Lf2/G;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lf2/I$a;

.field public final synthetic r:LD1/v;

.field public final synthetic s:LL1/c;


# direct methods
.method public synthetic constructor <init>(Lf2/I$a;LD1/v;LL1/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf2/G;->q:Lf2/I$a;

    iput-object p2, p0, Lf2/G;->r:LD1/v;

    iput-object p3, p0, Lf2/G;->s:LL1/c;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lf2/G;->q:Lf2/I$a;

    iget-object v1, p0, Lf2/G;->r:LD1/v;

    iget-object v2, p0, Lf2/G;->s:LL1/c;

    invoke-static {v0, v1, v2}, Lf2/I$a;->h(Lf2/I$a;LD1/v;LL1/c;)V

    return-void
.end method
