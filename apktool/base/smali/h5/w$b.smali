.class Lh5/w$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ln4/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lh5/w;->x(Lh5/n$a;)Ln4/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lh5/n$a;

.field final synthetic b:Lh5/w;


# direct methods
.method constructor <init>(Lh5/w;Lh5/n$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lh5/w$b;->b:Lh5/w;

    .line 2
    .line 3
    iput-object p2, p0, Lh5/w$b;->a:Lh5/n$a;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lh5/w$b;->b:Lh5/w;

    .line 2
    .line 3
    iget-object v0, p0, Lh5/w$b;->a:Lh5/n$a;

    .line 4
    .line 5
    invoke-static {p1, v0}, Lh5/w;->i(Lh5/w;Lh5/n$a;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
