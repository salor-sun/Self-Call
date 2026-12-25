.class public final synthetic LR2/d2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/u$a;


# instance fields
.field public final synthetic a:LR2/w2$d;

.field public final synthetic b:Ljava/lang/Integer;


# direct methods
.method public synthetic constructor <init>(LR2/w2$d;Ljava/lang/Integer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/d2;->a:LR2/w2$d;

    iput-object p2, p0, LR2/d2;->b:Ljava/lang/Integer;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/d2;->a:LR2/w2$d;

    iget-object v1, p0, LR2/d2;->b:Ljava/lang/Integer;

    check-cast p1, LD1/N$d;

    invoke-static {v0, v1, p1}, LR2/w2;->d1(LR2/w2$d;Ljava/lang/Integer;LD1/N$d;)V

    return-void
.end method
