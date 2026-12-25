.class public final synthetic LM1/K;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/u$a;


# instance fields
.field public final synthetic a:LM1/b$a;

.field public final synthetic b:LZ1/y;

.field public final synthetic c:LZ1/B;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(LM1/b$a;LZ1/y;LZ1/B;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM1/K;->a:LM1/b$a;

    iput-object p2, p0, LM1/K;->b:LZ1/y;

    iput-object p3, p0, LM1/K;->c:LZ1/B;

    iput p4, p0, LM1/K;->d:I

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget-object v0, p0, LM1/K;->a:LM1/b$a;

    iget-object v1, p0, LM1/K;->b:LZ1/y;

    iget-object v2, p0, LM1/K;->c:LZ1/B;

    iget v3, p0, LM1/K;->d:I

    check-cast p1, LM1/b;

    invoke-static {v0, v1, v2, v3, p1}, LM1/x0;->N0(LM1/b$a;LZ1/y;LZ1/B;ILM1/b;)V

    return-void
.end method
