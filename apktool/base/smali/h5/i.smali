.class public final synthetic Lh5/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld4/j;


# instance fields
.field public final synthetic a:Lo5/k;

.field public final synthetic b:Lh5/j;


# direct methods
.method public synthetic constructor <init>(Lo5/k;Lh5/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh5/i;->a:Lo5/k;

    iput-object p2, p0, Lh5/i;->b:Lh5/j;

    return-void
.end method


# virtual methods
.method public final a(Ljava/io/OutputStream;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lh5/i;->a:Lo5/k;

    iget-object v1, p0, Lh5/i;->b:Lh5/j;

    invoke-static {v0, v1, p1}, Lh5/j;->a(Lo5/k;Lh5/j;Ljava/io/OutputStream;)V

    return-void
.end method
