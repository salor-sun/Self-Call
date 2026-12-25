.class public final synthetic LM1/Q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/u$a;


# instance fields
.field public final synthetic a:LM1/b$a;

.field public final synthetic b:LZ1/y;

.field public final synthetic c:LZ1/B;

.field public final synthetic d:Ljava/io/IOException;

.field public final synthetic e:Z


# direct methods
.method public synthetic constructor <init>(LM1/b$a;LZ1/y;LZ1/B;Ljava/io/IOException;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM1/Q;->a:LM1/b$a;

    iput-object p2, p0, LM1/Q;->b:LZ1/y;

    iput-object p3, p0, LM1/Q;->c:LZ1/B;

    iput-object p4, p0, LM1/Q;->d:Ljava/io/IOException;

    iput-boolean p5, p0, LM1/Q;->e:Z

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)V
    .locals 6

    .line 1
    iget-object v0, p0, LM1/Q;->a:LM1/b$a;

    iget-object v1, p0, LM1/Q;->b:LZ1/y;

    iget-object v2, p0, LM1/Q;->c:LZ1/B;

    iget-object v3, p0, LM1/Q;->d:Ljava/io/IOException;

    iget-boolean v4, p0, LM1/Q;->e:Z

    move-object v5, p1

    check-cast v5, LM1/b;

    invoke-static/range {v0 .. v5}, LM1/x0;->m1(LM1/b$a;LZ1/y;LZ1/B;Ljava/io/IOException;ZLM1/b;)V

    return-void
.end method
