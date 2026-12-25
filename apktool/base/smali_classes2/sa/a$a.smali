.class public final Lsa/a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Iterable;
.implements Lcb/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lsa/a;->a(Landroid/database/Cursor;)Ljava/lang/Iterable;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic q:Landroid/database/Cursor;


# direct methods
.method constructor <init>(Landroid/database/Cursor;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lsa/a$a;->q:Landroid/database/Cursor;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public iterator()Ljava/util/Iterator;
    .locals 2

    .line 1
    new-instance v0, Lsa/a$a$a;

    .line 2
    .line 3
    iget-object v1, p0, Lsa/a$a;->q:Landroid/database/Cursor;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lsa/a$a$a;-><init>(Landroid/database/Cursor;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
