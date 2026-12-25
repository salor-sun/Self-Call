.class public final synthetic LM1/z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/u$a;


# instance fields
.field public final synthetic a:LM1/b$a;

.field public final synthetic b:I

.field public final synthetic c:LD1/N$e;

.field public final synthetic d:LD1/N$e;


# direct methods
.method public synthetic constructor <init>(LM1/b$a;ILD1/N$e;LD1/N$e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM1/z;->a:LM1/b$a;

    iput p2, p0, LM1/z;->b:I

    iput-object p3, p0, LM1/z;->c:LD1/N$e;

    iput-object p4, p0, LM1/z;->d:LD1/N$e;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget-object v0, p0, LM1/z;->a:LM1/b$a;

    iget v1, p0, LM1/z;->b:I

    iget-object v2, p0, LM1/z;->c:LD1/N$e;

    iget-object v3, p0, LM1/z;->d:LD1/N$e;

    check-cast p1, LM1/b;

    invoke-static {v0, v1, v2, v3, p1}, LM1/x0;->n1(LM1/b$a;ILD1/N$e;LD1/N$e;LM1/b;)V

    return-void
.end method
