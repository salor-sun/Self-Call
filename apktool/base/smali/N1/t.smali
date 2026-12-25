.class public final synthetic LN1/t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LN1/y$a;

.field public final synthetic r:LD1/v;

.field public final synthetic s:LL1/c;


# direct methods
.method public synthetic constructor <init>(LN1/y$a;LD1/v;LL1/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN1/t;->q:LN1/y$a;

    iput-object p2, p0, LN1/t;->r:LD1/v;

    iput-object p3, p0, LN1/t;->s:LL1/c;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LN1/t;->q:LN1/y$a;

    iget-object v1, p0, LN1/t;->r:LD1/v;

    iget-object v2, p0, LN1/t;->s:LL1/c;

    invoke-static {v0, v1, v2}, LN1/y$a;->h(LN1/y$a;LD1/v;LL1/c;)V

    return-void
.end method
