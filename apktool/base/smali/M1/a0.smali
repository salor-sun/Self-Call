.class public final synthetic LM1/a0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/u$a;


# instance fields
.field public final synthetic a:LM1/b$a;

.field public final synthetic b:LZ1/y;

.field public final synthetic c:LZ1/B;


# direct methods
.method public synthetic constructor <init>(LM1/b$a;LZ1/y;LZ1/B;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM1/a0;->a:LM1/b$a;

    iput-object p2, p0, LM1/a0;->b:LZ1/y;

    iput-object p3, p0, LM1/a0;->c:LZ1/B;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, LM1/a0;->a:LM1/b$a;

    iget-object v1, p0, LM1/a0;->b:LZ1/y;

    iget-object v2, p0, LM1/a0;->c:LZ1/B;

    check-cast p1, LM1/b;

    invoke-static {v0, v1, v2, p1}, LM1/x0;->y1(LM1/b$a;LZ1/y;LZ1/B;LM1/b;)V

    return-void
.end method
