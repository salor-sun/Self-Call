.class public final synthetic Ld2/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/A$c;


# instance fields
.field public final synthetic a:Ld2/i;


# direct methods
.method public synthetic constructor <init>(Ld2/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ld2/h;->a:Ld2/i;

    return-void
.end method


# virtual methods
.method public final a(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Ld2/h;->a:Ld2/i;

    invoke-static {v0, p1}, Ld2/i;->j(Ld2/i;I)V

    return-void
.end method
