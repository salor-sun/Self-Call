.class public final synthetic LZ1/H;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/m;


# instance fields
.field public final synthetic a:LZ1/L$a;

.field public final synthetic b:LZ1/y;

.field public final synthetic c:LZ1/B;

.field public final synthetic d:Ljava/io/IOException;

.field public final synthetic e:Z


# direct methods
.method public synthetic constructor <init>(LZ1/L$a;LZ1/y;LZ1/B;Ljava/io/IOException;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LZ1/H;->a:LZ1/L$a;

    iput-object p2, p0, LZ1/H;->b:LZ1/y;

    iput-object p3, p0, LZ1/H;->c:LZ1/B;

    iput-object p4, p0, LZ1/H;->d:Ljava/io/IOException;

    iput-boolean p5, p0, LZ1/H;->e:Z

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 6

    .line 1
    iget-object v0, p0, LZ1/H;->a:LZ1/L$a;

    iget-object v1, p0, LZ1/H;->b:LZ1/y;

    iget-object v2, p0, LZ1/H;->c:LZ1/B;

    iget-object v3, p0, LZ1/H;->d:Ljava/io/IOException;

    iget-boolean v4, p0, LZ1/H;->e:Z

    move-object v5, p1

    check-cast v5, LZ1/L;

    invoke-static/range {v0 .. v5}, LZ1/L$a;->b(LZ1/L$a;LZ1/y;LZ1/B;Ljava/io/IOException;ZLZ1/L;)V

    return-void
.end method
