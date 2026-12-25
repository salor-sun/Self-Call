.class public final synthetic LR2/G0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/u$a;


# instance fields
.field public final synthetic a:LR2/H6;

.field public final synthetic b:Ljava/lang/Integer;


# direct methods
.method public synthetic constructor <init>(LR2/H6;Ljava/lang/Integer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/G0;->a:LR2/H6;

    iput-object p2, p0, LR2/G0;->b:Ljava/lang/Integer;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/G0;->a:LR2/H6;

    iget-object v1, p0, LR2/G0;->b:Ljava/lang/Integer;

    check-cast p1, LD1/N$d;

    invoke-static {v0, v1, p1}, LR2/N1;->E2(LR2/H6;Ljava/lang/Integer;LD1/N$d;)V

    return-void
.end method
