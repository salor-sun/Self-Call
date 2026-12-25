.class public final LZ8/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private A:Ljava/util/List;

.field private B:Ljava/util/List;

.field private C:Ljava/util/List;

.field private D:Z

.field private a:Ljava/lang/String;

.field private b:LL9/c;

.field private c:Ljava/lang/String;

.field private d:Ljava/lang/String;

.field private e:Ljava/lang/String;

.field private f:Z

.field private g:Ljava/lang/String;

.field private h:Ljava/lang/String;

.field private i:Ljava/lang/String;

.field private j:Ljava/lang/String;

.field private k:Ljava/lang/String;

.field private l:Ljava/lang/String;

.field private m:Ljava/lang/String;

.field private n:Ljava/lang/String;

.field private o:Ljava/lang/String;

.field private p:Ljava/lang/String;

.field private q:Ljava/lang/String;

.field private r:Ljava/lang/String;

.field private s:Ljava/lang/String;

.field private t:Ljava/lang/String;

.field private u:Ljava/lang/String;

.field private v:Ljava/util/List;

.field private w:Ljava/util/List;

.field private x:Ljava/util/List;

.field private y:Ljava/util/List;

.field private z:Ljava/util/List;


# direct methods
.method public constructor <init>(Ljava/lang/String;LL9/c;)V
    .locals 1

    .line 1
    const-string v0, "contactId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "appContext"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LZ8/c;->a:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p2, p0, LZ8/c;->b:LL9/c;

    .line 17
    .line 18
    const-string p1, "person"

    .line 19
    .line 20
    iput-object p1, p0, LZ8/c;->i:Ljava/lang/String;

    .line 21
    .line 22
    const-string p1, ""

    .line 23
    .line 24
    iput-object p1, p0, LZ8/c;->j:Ljava/lang/String;

    .line 25
    .line 26
    iput-object p1, p0, LZ8/c;->k:Ljava/lang/String;

    .line 27
    .line 28
    iput-object p1, p0, LZ8/c;->l:Ljava/lang/String;

    .line 29
    .line 30
    iput-object p1, p0, LZ8/c;->m:Ljava/lang/String;

    .line 31
    .line 32
    iput-object p1, p0, LZ8/c;->n:Ljava/lang/String;

    .line 33
    .line 34
    iput-object p1, p0, LZ8/c;->o:Ljava/lang/String;

    .line 35
    .line 36
    iput-object p1, p0, LZ8/c;->p:Ljava/lang/String;

    .line 37
    .line 38
    iput-object p1, p0, LZ8/c;->q:Ljava/lang/String;

    .line 39
    .line 40
    iput-object p1, p0, LZ8/c;->r:Ljava/lang/String;

    .line 41
    .line 42
    iput-object p1, p0, LZ8/c;->s:Ljava/lang/String;

    .line 43
    .line 44
    iput-object p1, p0, LZ8/c;->t:Ljava/lang/String;

    .line 45
    .line 46
    new-instance p1, Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 49
    .line 50
    .line 51
    iput-object p1, p0, LZ8/c;->v:Ljava/util/List;

    .line 52
    .line 53
    new-instance p1, Ljava/util/ArrayList;

    .line 54
    .line 55
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 56
    .line 57
    .line 58
    iput-object p1, p0, LZ8/c;->w:Ljava/util/List;

    .line 59
    .line 60
    new-instance p1, Ljava/util/ArrayList;

    .line 61
    .line 62
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 63
    .line 64
    .line 65
    iput-object p1, p0, LZ8/c;->x:Ljava/util/List;

    .line 66
    .line 67
    new-instance p1, Ljava/util/ArrayList;

    .line 68
    .line 69
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 70
    .line 71
    .line 72
    iput-object p1, p0, LZ8/c;->y:Ljava/util/List;

    .line 73
    .line 74
    new-instance p1, Ljava/util/ArrayList;

    .line 75
    .line 76
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 77
    .line 78
    .line 79
    iput-object p1, p0, LZ8/c;->z:Ljava/util/List;

    .line 80
    .line 81
    new-instance p1, Ljava/util/ArrayList;

    .line 82
    .line 83
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 84
    .line 85
    .line 86
    iput-object p1, p0, LZ8/c;->A:Ljava/util/List;

    .line 87
    .line 88
    new-instance p1, Ljava/util/ArrayList;

    .line 89
    .line 90
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 91
    .line 92
    .line 93
    iput-object p1, p0, LZ8/c;->B:Ljava/util/List;

    .line 94
    .line 95
    new-instance p1, Ljava/util/ArrayList;

    .line 96
    .line 97
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 98
    .line 99
    .line 100
    iput-object p1, p0, LZ8/c;->C:Ljava/util/List;

    .line 101
    .line 102
    return-void
.end method

.method private final J(Landroid/graphics/Bitmap;)[B
    .locals 3

    .line 1
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Landroid/graphics/Bitmap$CompressFormat;->JPEG:Landroid/graphics/Bitmap$CompressFormat;

    .line 7
    .line 8
    const/16 v2, 0x50

    .line 9
    .line 10
    invoke-virtual {p1, v1, v2, v0}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const-string v0, "toByteArray(...)"

    .line 18
    .line 19
    invoke-static {p1, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-object p1
.end method

.method private final b()[Ljava/util/List;
    .locals 10

    .line 1
    iget-object v0, p0, LZ8/c;->v:Ljava/util/List;

    .line 2
    .line 3
    iget-object v1, p0, LZ8/c;->w:Ljava/util/List;

    .line 4
    .line 5
    iget-object v2, p0, LZ8/c;->x:Ljava/util/List;

    .line 6
    .line 7
    iget-object v3, p0, LZ8/c;->y:Ljava/util/List;

    .line 8
    .line 9
    iget-object v4, p0, LZ8/c;->z:Ljava/util/List;

    .line 10
    .line 11
    iget-object v5, p0, LZ8/c;->A:Ljava/util/List;

    .line 12
    .line 13
    iget-object v6, p0, LZ8/c;->B:Ljava/util/List;

    .line 14
    .line 15
    iget-object v7, p0, LZ8/c;->C:Ljava/util/List;

    .line 16
    .line 17
    const/16 v8, 0x8

    .line 18
    .line 19
    new-array v8, v8, [Ljava/util/List;

    .line 20
    .line 21
    const/4 v9, 0x0

    .line 22
    aput-object v0, v8, v9

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    aput-object v1, v8, v0

    .line 26
    .line 27
    const/4 v0, 0x2

    .line 28
    aput-object v2, v8, v0

    .line 29
    .line 30
    const/4 v0, 0x3

    .line 31
    aput-object v3, v8, v0

    .line 32
    .line 33
    const/4 v0, 0x4

    .line 34
    aput-object v4, v8, v0

    .line 35
    .line 36
    const/4 v0, 0x5

    .line 37
    aput-object v5, v8, v0

    .line 38
    .line 39
    const/4 v0, 0x6

    .line 40
    aput-object v6, v8, v0

    .line 41
    .line 42
    const/4 v0, 0x7

    .line 43
    aput-object v7, v8, v0

    .line 44
    .line 45
    return-object v8
.end method

.method private final c()[Ljava/lang/String;
    .locals 8

    .line 1
    const-string v6, "vnd.android.cursor.item/website"

    .line 2
    .line 3
    const-string v7, "vnd.android.cursor.item/nickname"

    .line 4
    .line 5
    const-string v0, "vnd.android.cursor.item/contact_event"

    .line 6
    .line 7
    const-string v1, "vnd.android.cursor.item/email_v2"

    .line 8
    .line 9
    const-string v2, "vnd.android.cursor.item/im"

    .line 10
    .line 11
    const-string v3, "vnd.android.cursor.item/phone_v2"

    .line 12
    .line 13
    const-string v4, "vnd.android.cursor.item/postal-address_v2"

    .line 14
    .line 15
    const-string v5, "vnd.android.cursor.item/relation"

    .line 16
    .line 17
    filled-new-array/range {v0 .. v7}, [Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method

.method private final j(Ljava/lang/String;Ljava/lang/String;)Landroid/content/ContentProviderOperation;
    .locals 2

    .line 1
    sget-object v0, Landroid/provider/ContactsContract$Data;->CONTENT_URI:Landroid/net/Uri;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/content/ContentProviderOperation;->newDelete(Landroid/net/Uri;)Landroid/content/ContentProviderOperation$Builder;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "mimetype=? AND raw_contact_id=?"

    .line 8
    .line 9
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {v0, v1, p1}, Landroid/content/ContentProviderOperation$Builder;->withSelection(Ljava/lang/String;[Ljava/lang/String;)Landroid/content/ContentProviderOperation$Builder;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Landroid/content/ContentProviderOperation$Builder;->build()Landroid/content/ContentProviderOperation;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const-string p2, "build(...)"

    .line 22
    .line 23
    invoke-static {p1, p2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    return-object p1
.end method

.method private final l(Ljava/lang/String;)Landroid/graphics/Bitmap;
    .locals 2

    .line 1
    iget-object v0, p0, LZ8/c;->b:LL9/c;

    .line 2
    .line 3
    invoke-virtual {v0}, LL9/c;->y()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, p1}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    :try_start_0
    invoke-static {p1}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;)Landroid/graphics/Bitmap;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v1, "decodeStream(...)"

    .line 26
    .line 27
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    invoke-static {p1, v1}, LXa/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 32
    .line 33
    .line 34
    return-object v0

    .line 35
    :catchall_0
    move-exception v0

    .line 36
    :try_start_1
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 37
    :catchall_1
    move-exception v1

    .line 38
    invoke-static {p1, v0}, LXa/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 39
    .line 40
    .line 41
    throw v1

    .line 42
    :cond_0
    new-instance p1, LT9/k;

    .line 43
    .line 44
    invoke-direct {p1}, LT9/k;-><init>()V

    .line 45
    .line 46
    .line 47
    throw p1
.end method


# virtual methods
.method public final A(Ljava/util/List;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LZ8/c;->y:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method

.method public final B(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ8/c;->o:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final C(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ8/c;->q:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final D(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ8/c;->p:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final E(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ8/c;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final F(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ8/c;->m:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final G(Ljava/util/List;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LZ8/c;->A:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method

.method public final H(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ8/c;->n:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final I(Ljava/util/List;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LZ8/c;->B:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method

.method public final K()Ljava/util/ArrayList;
    .locals 12

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Landroid/provider/ContactsContract$RawContacts;->CONTENT_URI:Landroid/net/Uri;

    .line 7
    .line 8
    invoke-static {v1}, Landroid/content/ContentProviderOperation;->newInsert(Landroid/net/Uri;)Landroid/content/ContentProviderOperation$Builder;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "account_type"

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-virtual {v1, v2, v3}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const-string v2, "account_name"

    .line 20
    .line 21
    invoke-virtual {v1, v2, v3}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-boolean v2, p0, LZ8/c;->D:Z

    .line 26
    .line 27
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    const-string v3, "starred"

    .line 32
    .line 33
    invoke-virtual {v1, v3, v2}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const-string v2, "withValue(...)"

    .line 38
    .line 39
    invoke-static {v1, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1}, Landroid/content/ContentProviderOperation$Builder;->build()Landroid/content/ContentProviderOperation;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    sget-object v1, Landroid/provider/ContactsContract$Data;->CONTENT_URI:Landroid/net/Uri;

    .line 50
    .line 51
    invoke-static {v1}, Landroid/content/ContentProviderOperation;->newInsert(Landroid/net/Uri;)Landroid/content/ContentProviderOperation$Builder;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    const-string v4, "raw_contact_id"

    .line 56
    .line 57
    const/4 v5, 0x0

    .line 58
    invoke-virtual {v3, v4, v5}, Landroid/content/ContentProviderOperation$Builder;->withValueBackReference(Ljava/lang/String;I)Landroid/content/ContentProviderOperation$Builder;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    const-string v6, "vnd.android.cursor.item/name"

    .line 63
    .line 64
    const-string v7, "mimetype"

    .line 65
    .line 66
    invoke-virtual {v3, v7, v6}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    iget-object v6, p0, LZ8/c;->e:Ljava/lang/String;

    .line 71
    .line 72
    const-string v8, "data1"

    .line 73
    .line 74
    invoke-virtual {v3, v8, v6}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    const-string v6, "data2"

    .line 79
    .line 80
    iget-object v9, p0, LZ8/c;->j:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {v3, v6, v9}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    iget-object v6, p0, LZ8/c;->k:Ljava/lang/String;

    .line 87
    .line 88
    const-string v9, "data5"

    .line 89
    .line 90
    invoke-virtual {v3, v9, v6}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    const-string v6, "data3"

    .line 95
    .line 96
    iget-object v10, p0, LZ8/c;->l:Ljava/lang/String;

    .line 97
    .line 98
    invoke-virtual {v3, v6, v10}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    const-string v6, "data7"

    .line 103
    .line 104
    iget-object v10, p0, LZ8/c;->o:Ljava/lang/String;

    .line 105
    .line 106
    invoke-virtual {v3, v6, v10}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    const-string v6, "data8"

    .line 111
    .line 112
    iget-object v10, p0, LZ8/c;->p:Ljava/lang/String;

    .line 113
    .line 114
    invoke-virtual {v3, v6, v10}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    const-string v6, "data9"

    .line 119
    .line 120
    iget-object v10, p0, LZ8/c;->q:Ljava/lang/String;

    .line 121
    .line 122
    invoke-virtual {v3, v6, v10}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    iget-object v6, p0, LZ8/c;->m:Ljava/lang/String;

    .line 127
    .line 128
    const-string v10, "data4"

    .line 129
    .line 130
    invoke-virtual {v3, v10, v6}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    const-string v6, "data6"

    .line 135
    .line 136
    iget-object v11, p0, LZ8/c;->n:Ljava/lang/String;

    .line 137
    .line 138
    invoke-virtual {v3, v6, v11}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    invoke-static {v3, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v3}, Landroid/content/ContentProviderOperation$Builder;->build()Landroid/content/ContentProviderOperation;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    invoke-static {v1}, Landroid/content/ContentProviderOperation;->newInsert(Landroid/net/Uri;)Landroid/content/ContentProviderOperation$Builder;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    invoke-virtual {v3, v4, v5}, Landroid/content/ContentProviderOperation$Builder;->withValueBackReference(Ljava/lang/String;I)Landroid/content/ContentProviderOperation$Builder;

    .line 157
    .line 158
    .line 159
    move-result-object v3

    .line 160
    const-string v6, "vnd.android.cursor.item/organization"

    .line 161
    .line 162
    invoke-virtual {v3, v7, v6}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    iget-object v6, p0, LZ8/c;->r:Ljava/lang/String;

    .line 167
    .line 168
    invoke-virtual {v3, v8, v6}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    iget-object v6, p0, LZ8/c;->t:Ljava/lang/String;

    .line 173
    .line 174
    invoke-virtual {v3, v10, v6}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    iget-object v6, p0, LZ8/c;->s:Ljava/lang/String;

    .line 179
    .line 180
    invoke-virtual {v3, v9, v6}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 181
    .line 182
    .line 183
    move-result-object v3

    .line 184
    invoke-static {v3, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v3}, Landroid/content/ContentProviderOperation$Builder;->build()Landroid/content/ContentProviderOperation;

    .line 188
    .line 189
    .line 190
    move-result-object v3

    .line 191
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    invoke-static {v1}, Landroid/content/ContentProviderOperation;->newInsert(Landroid/net/Uri;)Landroid/content/ContentProviderOperation$Builder;

    .line 195
    .line 196
    .line 197
    move-result-object v3

    .line 198
    invoke-virtual {v3, v4, v5}, Landroid/content/ContentProviderOperation$Builder;->withValueBackReference(Ljava/lang/String;I)Landroid/content/ContentProviderOperation$Builder;

    .line 199
    .line 200
    .line 201
    move-result-object v3

    .line 202
    const-string v6, "vnd.android.cursor.item/note"

    .line 203
    .line 204
    invoke-virtual {v3, v7, v6}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 205
    .line 206
    .line 207
    move-result-object v3

    .line 208
    iget-object v6, p0, LZ8/c;->u:Ljava/lang/String;

    .line 209
    .line 210
    invoke-virtual {v3, v8, v6}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 211
    .line 212
    .line 213
    move-result-object v3

    .line 214
    invoke-static {v3, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v3}, Landroid/content/ContentProviderOperation$Builder;->build()Landroid/content/ContentProviderOperation;

    .line 218
    .line 219
    .line 220
    move-result-object v2

    .line 221
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    const/4 v2, 0x1

    .line 225
    invoke-virtual {v3, v2}, Landroid/content/ContentProviderOperation$Builder;->withYieldAllowed(Z)Landroid/content/ContentProviderOperation$Builder;

    .line 226
    .line 227
    .line 228
    iget-object v2, p0, LZ8/c;->h:Ljava/lang/String;

    .line 229
    .line 230
    if-nez v2, :cond_0

    .line 231
    .line 232
    iget-object v2, p0, LZ8/c;->g:Ljava/lang/String;

    .line 233
    .line 234
    :cond_0
    if-eqz v2, :cond_2

    .line 235
    .line 236
    invoke-static {v2}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 237
    .line 238
    .line 239
    move-result v3

    .line 240
    if-eqz v3, :cond_1

    .line 241
    .line 242
    goto :goto_0

    .line 243
    :cond_1
    invoke-direct {p0, v2}, LZ8/c;->l(Ljava/lang/String;)Landroid/graphics/Bitmap;

    .line 244
    .line 245
    .line 246
    move-result-object v2

    .line 247
    invoke-static {v1}, Landroid/content/ContentProviderOperation;->newInsert(Landroid/net/Uri;)Landroid/content/ContentProviderOperation$Builder;

    .line 248
    .line 249
    .line 250
    move-result-object v1

    .line 251
    invoke-virtual {v1, v4, v5}, Landroid/content/ContentProviderOperation$Builder;->withValueBackReference(Ljava/lang/String;I)Landroid/content/ContentProviderOperation$Builder;

    .line 252
    .line 253
    .line 254
    move-result-object v1

    .line 255
    const-string v3, "vnd.android.cursor.item/photo"

    .line 256
    .line 257
    invoke-virtual {v1, v7, v3}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 258
    .line 259
    .line 260
    move-result-object v1

    .line 261
    const-string v3, "data15"

    .line 262
    .line 263
    invoke-direct {p0, v2}, LZ8/c;->J(Landroid/graphics/Bitmap;)[B

    .line 264
    .line 265
    .line 266
    move-result-object v2

    .line 267
    invoke-virtual {v1, v3, v2}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 268
    .line 269
    .line 270
    move-result-object v1

    .line 271
    invoke-virtual {v1}, Landroid/content/ContentProviderOperation$Builder;->build()Landroid/content/ContentProviderOperation;

    .line 272
    .line 273
    .line 274
    move-result-object v1

    .line 275
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    :cond_2
    :goto_0
    invoke-direct {p0}, LZ8/c;->b()[Ljava/util/List;

    .line 279
    .line 280
    .line 281
    move-result-object v1

    .line 282
    array-length v2, v1

    .line 283
    :goto_1
    if-ge v5, v2, :cond_4

    .line 284
    .line 285
    aget-object v3, v1, v5

    .line 286
    .line 287
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 288
    .line 289
    .line 290
    move-result-object v3

    .line 291
    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 292
    .line 293
    .line 294
    move-result v4

    .line 295
    if-eqz v4, :cond_3

    .line 296
    .line 297
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object v4

    .line 301
    check-cast v4, La9/a;

    .line 302
    .line 303
    invoke-virtual {v4}, La9/a;->i()Landroid/content/ContentProviderOperation;

    .line 304
    .line 305
    .line 306
    move-result-object v4

    .line 307
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 308
    .line 309
    .line 310
    goto :goto_2

    .line 311
    :cond_3
    add-int/lit8 v5, v5, 0x1

    .line 312
    .line 313
    goto :goto_1

    .line 314
    :cond_4
    return-object v0
.end method

.method public final L(Ljava/util/Set;)Landroid/os/Bundle;
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    const-string v2, "fieldSet"

    .line 6
    .line 7
    invoke-static {v0, v2}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Landroid/os/Bundle;

    .line 11
    .line 12
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v3, "lookupKey"

    .line 16
    .line 17
    iget-object v4, v1, LZ8/c;->d:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {v2, v3, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v3, "id"

    .line 23
    .line 24
    iget-object v4, v1, LZ8/c;->a:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {v2, v3, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object v3, v1, LZ8/c;->e:Ljava/lang/String;

    .line 30
    .line 31
    if-eqz v3, :cond_1

    .line 32
    .line 33
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-nez v3, :cond_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    iget-object v3, v1, LZ8/c;->e:Ljava/lang/String;

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    :goto_0
    iget-object v3, v1, LZ8/c;->j:Ljava/lang/String;

    .line 44
    .line 45
    iget-object v4, v1, LZ8/c;->l:Ljava/lang/String;

    .line 46
    .line 47
    new-instance v5, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v3, " "

    .line 56
    .line 57
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    :goto_1
    const-string v4, "name"

    .line 68
    .line 69
    invoke-virtual {v2, v4, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    iget-object v3, v1, LZ8/c;->j:Ljava/lang/String;

    .line 73
    .line 74
    if-eqz v3, :cond_3

    .line 75
    .line 76
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 77
    .line 78
    .line 79
    move-result v5

    .line 80
    if-lez v5, :cond_2

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_2
    const/4 v3, 0x0

    .line 84
    :goto_2
    if-eqz v3, :cond_3

    .line 85
    .line 86
    const-string v5, "firstName"

    .line 87
    .line 88
    invoke-virtual {v2, v5, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    sget-object v3, LMa/D;->a:LMa/D;

    .line 92
    .line 93
    :cond_3
    iget-object v3, v1, LZ8/c;->k:Ljava/lang/String;

    .line 94
    .line 95
    if-eqz v3, :cond_5

    .line 96
    .line 97
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 98
    .line 99
    .line 100
    move-result v5

    .line 101
    if-lez v5, :cond_4

    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_4
    const/4 v3, 0x0

    .line 105
    :goto_3
    if-eqz v3, :cond_5

    .line 106
    .line 107
    const-string v5, "middleName"

    .line 108
    .line 109
    invoke-virtual {v2, v5, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    sget-object v3, LMa/D;->a:LMa/D;

    .line 113
    .line 114
    :cond_5
    iget-object v3, v1, LZ8/c;->l:Ljava/lang/String;

    .line 115
    .line 116
    if-eqz v3, :cond_7

    .line 117
    .line 118
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 119
    .line 120
    .line 121
    move-result v5

    .line 122
    if-lez v5, :cond_6

    .line 123
    .line 124
    goto :goto_4

    .line 125
    :cond_6
    const/4 v3, 0x0

    .line 126
    :goto_4
    if-eqz v3, :cond_7

    .line 127
    .line 128
    const-string v5, "lastName"

    .line 129
    .line 130
    invoke-virtual {v2, v5, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    sget-object v3, LMa/D;->a:LMa/D;

    .line 134
    .line 135
    :cond_7
    iget-object v3, v1, LZ8/c;->n:Ljava/lang/String;

    .line 136
    .line 137
    if-eqz v3, :cond_9

    .line 138
    .line 139
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 140
    .line 141
    .line 142
    move-result v5

    .line 143
    if-lez v5, :cond_8

    .line 144
    .line 145
    goto :goto_5

    .line 146
    :cond_8
    const/4 v3, 0x0

    .line 147
    :goto_5
    if-eqz v3, :cond_9

    .line 148
    .line 149
    const-string v5, "nameSuffix"

    .line 150
    .line 151
    invoke-virtual {v2, v5, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    sget-object v3, LMa/D;->a:LMa/D;

    .line 155
    .line 156
    :cond_9
    iget-object v3, v1, LZ8/c;->m:Ljava/lang/String;

    .line 157
    .line 158
    if-eqz v3, :cond_b

    .line 159
    .line 160
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 161
    .line 162
    .line 163
    move-result v5

    .line 164
    if-lez v5, :cond_a

    .line 165
    .line 166
    goto :goto_6

    .line 167
    :cond_a
    const/4 v3, 0x0

    .line 168
    :goto_6
    if-eqz v3, :cond_b

    .line 169
    .line 170
    const-string v5, "namePrefix"

    .line 171
    .line 172
    invoke-virtual {v2, v5, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    sget-object v3, LMa/D;->a:LMa/D;

    .line 176
    .line 177
    :cond_b
    iget-object v3, v1, LZ8/c;->o:Ljava/lang/String;

    .line 178
    .line 179
    if-eqz v3, :cond_d

    .line 180
    .line 181
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 182
    .line 183
    .line 184
    move-result v5

    .line 185
    if-lez v5, :cond_c

    .line 186
    .line 187
    goto :goto_7

    .line 188
    :cond_c
    const/4 v3, 0x0

    .line 189
    :goto_7
    if-eqz v3, :cond_d

    .line 190
    .line 191
    const-string v5, "phoneticFirstName"

    .line 192
    .line 193
    invoke-virtual {v2, v5, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    sget-object v3, LMa/D;->a:LMa/D;

    .line 197
    .line 198
    :cond_d
    iget-object v3, v1, LZ8/c;->q:Ljava/lang/String;

    .line 199
    .line 200
    if-eqz v3, :cond_f

    .line 201
    .line 202
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 203
    .line 204
    .line 205
    move-result v5

    .line 206
    if-lez v5, :cond_e

    .line 207
    .line 208
    goto :goto_8

    .line 209
    :cond_e
    const/4 v3, 0x0

    .line 210
    :goto_8
    if-eqz v3, :cond_f

    .line 211
    .line 212
    const-string v5, "phoneticLastName"

    .line 213
    .line 214
    invoke-virtual {v2, v5, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    sget-object v3, LMa/D;->a:LMa/D;

    .line 218
    .line 219
    :cond_f
    iget-object v3, v1, LZ8/c;->p:Ljava/lang/String;

    .line 220
    .line 221
    if-eqz v3, :cond_11

    .line 222
    .line 223
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 224
    .line 225
    .line 226
    move-result v5

    .line 227
    if-lez v5, :cond_10

    .line 228
    .line 229
    goto :goto_9

    .line 230
    :cond_10
    const/4 v3, 0x0

    .line 231
    :goto_9
    if-eqz v3, :cond_11

    .line 232
    .line 233
    const-string v5, "phoneticMiddleName"

    .line 234
    .line 235
    invoke-virtual {v2, v5, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    sget-object v3, LMa/D;->a:LMa/D;

    .line 239
    .line 240
    :cond_11
    const-string v3, "contactType"

    .line 241
    .line 242
    iget-object v5, v1, LZ8/c;->i:Ljava/lang/String;

    .line 243
    .line 244
    invoke-virtual {v2, v3, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    iget-object v3, v1, LZ8/c;->r:Ljava/lang/String;

    .line 248
    .line 249
    if-eqz v3, :cond_13

    .line 250
    .line 251
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 252
    .line 253
    .line 254
    move-result v5

    .line 255
    if-lez v5, :cond_12

    .line 256
    .line 257
    goto :goto_a

    .line 258
    :cond_12
    const/4 v3, 0x0

    .line 259
    :goto_a
    if-eqz v3, :cond_13

    .line 260
    .line 261
    const-string v5, "company"

    .line 262
    .line 263
    invoke-virtual {v2, v5, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 264
    .line 265
    .line 266
    sget-object v3, LMa/D;->a:LMa/D;

    .line 267
    .line 268
    :cond_13
    iget-object v3, v1, LZ8/c;->t:Ljava/lang/String;

    .line 269
    .line 270
    if-eqz v3, :cond_15

    .line 271
    .line 272
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 273
    .line 274
    .line 275
    move-result v5

    .line 276
    if-lez v5, :cond_14

    .line 277
    .line 278
    goto :goto_b

    .line 279
    :cond_14
    const/4 v3, 0x0

    .line 280
    :goto_b
    if-eqz v3, :cond_15

    .line 281
    .line 282
    const-string v5, "jobTitle"

    .line 283
    .line 284
    invoke-virtual {v2, v5, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    sget-object v3, LMa/D;->a:LMa/D;

    .line 288
    .line 289
    :cond_15
    iget-object v3, v1, LZ8/c;->s:Ljava/lang/String;

    .line 290
    .line 291
    if-eqz v3, :cond_17

    .line 292
    .line 293
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 294
    .line 295
    .line 296
    move-result v5

    .line 297
    if-lez v5, :cond_16

    .line 298
    .line 299
    goto :goto_c

    .line 300
    :cond_16
    const/4 v3, 0x0

    .line 301
    :goto_c
    if-eqz v3, :cond_17

    .line 302
    .line 303
    const-string v5, "department"

    .line 304
    .line 305
    invoke-virtual {v2, v5, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 306
    .line 307
    .line 308
    sget-object v3, LMa/D;->a:LMa/D;

    .line 309
    .line 310
    :cond_17
    const-string v3, "imageAvailable"

    .line 311
    .line 312
    iget-boolean v5, v1, LZ8/c;->f:Z

    .line 313
    .line 314
    invoke-virtual {v2, v3, v5}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 315
    .line 316
    .line 317
    const-string v3, "isFavorite"

    .line 318
    .line 319
    iget-boolean v5, v1, LZ8/c;->D:Z

    .line 320
    .line 321
    invoke-virtual {v2, v3, v5}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 322
    .line 323
    .line 324
    const-string v3, "image"

    .line 325
    .line 326
    invoke-interface {v0, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 327
    .line 328
    .line 329
    move-result v5

    .line 330
    const-string v6, "uri"

    .line 331
    .line 332
    if-eqz v5, :cond_18

    .line 333
    .line 334
    iget-object v5, v1, LZ8/c;->g:Ljava/lang/String;

    .line 335
    .line 336
    if-eqz v5, :cond_18

    .line 337
    .line 338
    new-instance v5, Landroid/os/Bundle;

    .line 339
    .line 340
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 341
    .line 342
    .line 343
    iget-object v7, v1, LZ8/c;->g:Ljava/lang/String;

    .line 344
    .line 345
    invoke-virtual {v5, v6, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 346
    .line 347
    .line 348
    sget-object v7, LMa/D;->a:LMa/D;

    .line 349
    .line 350
    invoke-virtual {v2, v3, v5}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 351
    .line 352
    .line 353
    :cond_18
    const-string v5, "rawImage"

    .line 354
    .line 355
    invoke-interface {v0, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 356
    .line 357
    .line 358
    move-result v5

    .line 359
    if-eqz v5, :cond_19

    .line 360
    .line 361
    iget-object v5, v1, LZ8/c;->h:Ljava/lang/String;

    .line 362
    .line 363
    if-eqz v5, :cond_19

    .line 364
    .line 365
    new-instance v5, Landroid/os/Bundle;

    .line 366
    .line 367
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 368
    .line 369
    .line 370
    iget-object v7, v1, LZ8/c;->h:Ljava/lang/String;

    .line 371
    .line 372
    invoke-virtual {v5, v6, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 373
    .line 374
    .line 375
    sget-object v6, LMa/D;->a:LMa/D;

    .line 376
    .line 377
    invoke-virtual {v2, v3, v5}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 378
    .line 379
    .line 380
    :cond_19
    const-string v3, "note"

    .line 381
    .line 382
    invoke-interface {v0, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 383
    .line 384
    .line 385
    move-result v5

    .line 386
    if-eqz v5, :cond_1a

    .line 387
    .line 388
    iget-object v5, v1, LZ8/c;->u:Ljava/lang/String;

    .line 389
    .line 390
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 391
    .line 392
    .line 393
    move-result v5

    .line 394
    if-nez v5, :cond_1a

    .line 395
    .line 396
    iget-object v5, v1, LZ8/c;->u:Ljava/lang/String;

    .line 397
    .line 398
    invoke-virtual {v2, v3, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 399
    .line 400
    .line 401
    :cond_1a
    const-string v3, "phoneNumbers"

    .line 402
    .line 403
    invoke-interface {v0, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 404
    .line 405
    .line 406
    move-result v5

    .line 407
    const/16 v6, 0xa

    .line 408
    .line 409
    if-eqz v5, :cond_1c

    .line 410
    .line 411
    iget-object v5, v1, LZ8/c;->y:Ljava/util/List;

    .line 412
    .line 413
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 414
    .line 415
    .line 416
    move-result v5

    .line 417
    if-lez v5, :cond_1c

    .line 418
    .line 419
    iget-object v5, v1, LZ8/c;->y:Ljava/util/List;

    .line 420
    .line 421
    new-instance v7, Ljava/util/ArrayList;

    .line 422
    .line 423
    invoke-static {v5, v6}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 424
    .line 425
    .line 426
    move-result v8

    .line 427
    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 428
    .line 429
    .line 430
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 431
    .line 432
    .line 433
    move-result-object v5

    .line 434
    :goto_d
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 435
    .line 436
    .line 437
    move-result v8

    .line 438
    if-eqz v8, :cond_1b

    .line 439
    .line 440
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 441
    .line 442
    .line 443
    move-result-object v8

    .line 444
    check-cast v8, La9/g;

    .line 445
    .line 446
    invoke-virtual {v8}, La9/a;->n()Landroid/os/Bundle;

    .line 447
    .line 448
    .line 449
    move-result-object v8

    .line 450
    invoke-interface {v7, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 451
    .line 452
    .line 453
    goto :goto_d

    .line 454
    :cond_1b
    new-instance v5, Ljava/util/ArrayList;

    .line 455
    .line 456
    invoke-direct {v5, v7}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 457
    .line 458
    .line 459
    invoke-virtual {v2, v3, v5}, Landroid/os/Bundle;->putParcelableArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 460
    .line 461
    .line 462
    :cond_1c
    const-string v3, "emails"

    .line 463
    .line 464
    invoke-interface {v0, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 465
    .line 466
    .line 467
    move-result v5

    .line 468
    if-eqz v5, :cond_1e

    .line 469
    .line 470
    iget-object v5, v1, LZ8/c;->w:Ljava/util/List;

    .line 471
    .line 472
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 473
    .line 474
    .line 475
    move-result v5

    .line 476
    if-lez v5, :cond_1e

    .line 477
    .line 478
    iget-object v5, v1, LZ8/c;->w:Ljava/util/List;

    .line 479
    .line 480
    new-instance v7, Ljava/util/ArrayList;

    .line 481
    .line 482
    invoke-static {v5, v6}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 483
    .line 484
    .line 485
    move-result v8

    .line 486
    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 487
    .line 488
    .line 489
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 490
    .line 491
    .line 492
    move-result-object v5

    .line 493
    :goto_e
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 494
    .line 495
    .line 496
    move-result v8

    .line 497
    if-eqz v8, :cond_1d

    .line 498
    .line 499
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 500
    .line 501
    .line 502
    move-result-object v8

    .line 503
    check-cast v8, La9/d;

    .line 504
    .line 505
    invoke-virtual {v8}, La9/a;->n()Landroid/os/Bundle;

    .line 506
    .line 507
    .line 508
    move-result-object v8

    .line 509
    invoke-interface {v7, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 510
    .line 511
    .line 512
    goto :goto_e

    .line 513
    :cond_1d
    new-instance v5, Ljava/util/ArrayList;

    .line 514
    .line 515
    invoke-direct {v5, v7}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 516
    .line 517
    .line 518
    invoke-virtual {v2, v3, v5}, Landroid/os/Bundle;->putParcelableArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 519
    .line 520
    .line 521
    :cond_1e
    const-string v3, "addresses"

    .line 522
    .line 523
    invoke-interface {v0, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 524
    .line 525
    .line 526
    move-result v5

    .line 527
    if-eqz v5, :cond_20

    .line 528
    .line 529
    iget-object v5, v1, LZ8/c;->z:Ljava/util/List;

    .line 530
    .line 531
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 532
    .line 533
    .line 534
    move-result v5

    .line 535
    if-lez v5, :cond_20

    .line 536
    .line 537
    iget-object v5, v1, LZ8/c;->z:Ljava/util/List;

    .line 538
    .line 539
    new-instance v7, Ljava/util/ArrayList;

    .line 540
    .line 541
    invoke-static {v5, v6}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 542
    .line 543
    .line 544
    move-result v8

    .line 545
    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 546
    .line 547
    .line 548
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 549
    .line 550
    .line 551
    move-result-object v5

    .line 552
    :goto_f
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 553
    .line 554
    .line 555
    move-result v8

    .line 556
    if-eqz v8, :cond_1f

    .line 557
    .line 558
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 559
    .line 560
    .line 561
    move-result-object v8

    .line 562
    check-cast v8, La9/h;

    .line 563
    .line 564
    invoke-virtual {v8}, La9/a;->n()Landroid/os/Bundle;

    .line 565
    .line 566
    .line 567
    move-result-object v8

    .line 568
    invoke-interface {v7, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 569
    .line 570
    .line 571
    goto :goto_f

    .line 572
    :cond_1f
    new-instance v5, Ljava/util/ArrayList;

    .line 573
    .line 574
    invoke-direct {v5, v7}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 575
    .line 576
    .line 577
    invoke-virtual {v2, v3, v5}, Landroid/os/Bundle;->putParcelableArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 578
    .line 579
    .line 580
    :cond_20
    const-string v3, "instantMessageAddresses"

    .line 581
    .line 582
    invoke-interface {v0, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 583
    .line 584
    .line 585
    move-result v5

    .line 586
    if-eqz v5, :cond_22

    .line 587
    .line 588
    iget-object v5, v1, LZ8/c;->x:Ljava/util/List;

    .line 589
    .line 590
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 591
    .line 592
    .line 593
    move-result v5

    .line 594
    if-lez v5, :cond_22

    .line 595
    .line 596
    iget-object v5, v1, LZ8/c;->x:Ljava/util/List;

    .line 597
    .line 598
    new-instance v7, Ljava/util/ArrayList;

    .line 599
    .line 600
    invoke-static {v5, v6}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 601
    .line 602
    .line 603
    move-result v8

    .line 604
    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 605
    .line 606
    .line 607
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 608
    .line 609
    .line 610
    move-result-object v5

    .line 611
    :goto_10
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 612
    .line 613
    .line 614
    move-result v8

    .line 615
    if-eqz v8, :cond_21

    .line 616
    .line 617
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 618
    .line 619
    .line 620
    move-result-object v8

    .line 621
    check-cast v8, La9/f;

    .line 622
    .line 623
    invoke-virtual {v8}, La9/a;->n()Landroid/os/Bundle;

    .line 624
    .line 625
    .line 626
    move-result-object v8

    .line 627
    invoke-interface {v7, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 628
    .line 629
    .line 630
    goto :goto_10

    .line 631
    :cond_21
    new-instance v5, Ljava/util/ArrayList;

    .line 632
    .line 633
    invoke-direct {v5, v7}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 634
    .line 635
    .line 636
    invoke-virtual {v2, v3, v5}, Landroid/os/Bundle;->putParcelableArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 637
    .line 638
    .line 639
    :cond_22
    const-string v3, "urlAddresses"

    .line 640
    .line 641
    invoke-interface {v0, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 642
    .line 643
    .line 644
    move-result v5

    .line 645
    if-eqz v5, :cond_24

    .line 646
    .line 647
    iget-object v5, v1, LZ8/c;->B:Ljava/util/List;

    .line 648
    .line 649
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 650
    .line 651
    .line 652
    move-result v5

    .line 653
    if-lez v5, :cond_24

    .line 654
    .line 655
    iget-object v5, v1, LZ8/c;->B:Ljava/util/List;

    .line 656
    .line 657
    new-instance v7, Ljava/util/ArrayList;

    .line 658
    .line 659
    invoke-static {v5, v6}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 660
    .line 661
    .line 662
    move-result v8

    .line 663
    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 664
    .line 665
    .line 666
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 667
    .line 668
    .line 669
    move-result-object v5

    .line 670
    :goto_11
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 671
    .line 672
    .line 673
    move-result v8

    .line 674
    if-eqz v8, :cond_23

    .line 675
    .line 676
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 677
    .line 678
    .line 679
    move-result-object v8

    .line 680
    check-cast v8, La9/j;

    .line 681
    .line 682
    invoke-virtual {v8}, La9/a;->n()Landroid/os/Bundle;

    .line 683
    .line 684
    .line 685
    move-result-object v8

    .line 686
    invoke-interface {v7, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 687
    .line 688
    .line 689
    goto :goto_11

    .line 690
    :cond_23
    new-instance v5, Ljava/util/ArrayList;

    .line 691
    .line 692
    invoke-direct {v5, v7}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 693
    .line 694
    .line 695
    invoke-virtual {v2, v3, v5}, Landroid/os/Bundle;->putParcelableArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 696
    .line 697
    .line 698
    :cond_24
    const-string v3, "relationships"

    .line 699
    .line 700
    invoke-interface {v0, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 701
    .line 702
    .line 703
    move-result v5

    .line 704
    if-eqz v5, :cond_26

    .line 705
    .line 706
    iget-object v5, v1, LZ8/c;->A:Ljava/util/List;

    .line 707
    .line 708
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 709
    .line 710
    .line 711
    move-result v5

    .line 712
    if-lez v5, :cond_26

    .line 713
    .line 714
    iget-object v5, v1, LZ8/c;->A:Ljava/util/List;

    .line 715
    .line 716
    new-instance v7, Ljava/util/ArrayList;

    .line 717
    .line 718
    invoke-static {v5, v6}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 719
    .line 720
    .line 721
    move-result v6

    .line 722
    invoke-direct {v7, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 723
    .line 724
    .line 725
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 726
    .line 727
    .line 728
    move-result-object v5

    .line 729
    :goto_12
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 730
    .line 731
    .line 732
    move-result v6

    .line 733
    if-eqz v6, :cond_25

    .line 734
    .line 735
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 736
    .line 737
    .line 738
    move-result-object v6

    .line 739
    check-cast v6, La9/i;

    .line 740
    .line 741
    invoke-virtual {v6}, La9/a;->n()Landroid/os/Bundle;

    .line 742
    .line 743
    .line 744
    move-result-object v6

    .line 745
    invoke-interface {v7, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 746
    .line 747
    .line 748
    goto :goto_12

    .line 749
    :cond_25
    new-instance v5, Ljava/util/ArrayList;

    .line 750
    .line 751
    invoke-direct {v5, v7}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 752
    .line 753
    .line 754
    invoke-virtual {v2, v3, v5}, Landroid/os/Bundle;->putParcelableArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 755
    .line 756
    .line 757
    :cond_26
    iget-object v3, v1, LZ8/c;->C:Ljava/util/List;

    .line 758
    .line 759
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 760
    .line 761
    .line 762
    move-result v3

    .line 763
    const/4 v5, 0x0

    .line 764
    if-lez v3, :cond_29

    .line 765
    .line 766
    const-string v3, "nickname"

    .line 767
    .line 768
    invoke-interface {v0, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 769
    .line 770
    .line 771
    move-result v6

    .line 772
    const-string v7, "maidenName"

    .line 773
    .line 774
    invoke-interface {v0, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 775
    .line 776
    .line 777
    move-result v8

    .line 778
    iget-object v9, v1, LZ8/c;->C:Ljava/util/List;

    .line 779
    .line 780
    invoke-interface {v9}, Ljava/util/Collection;->size()I

    .line 781
    .line 782
    .line 783
    move-result v9

    .line 784
    move v10, v5

    .line 785
    :goto_13
    if-ge v10, v9, :cond_29

    .line 786
    .line 787
    iget-object v11, v1, LZ8/c;->C:Ljava/util/List;

    .line 788
    .line 789
    invoke-interface {v11, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 790
    .line 791
    .line 792
    move-result-object v11

    .line 793
    check-cast v11, La9/e;

    .line 794
    .line 795
    invoke-virtual {v11}, La9/a;->e()Ljava/lang/String;

    .line 796
    .line 797
    .line 798
    move-result-object v12

    .line 799
    invoke-virtual {v11}, La9/a;->k()Ljava/lang/String;

    .line 800
    .line 801
    .line 802
    move-result-object v11

    .line 803
    if-eqz v8, :cond_27

    .line 804
    .line 805
    if-eqz v11, :cond_27

    .line 806
    .line 807
    invoke-static {v11, v7}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 808
    .line 809
    .line 810
    move-result v13

    .line 811
    if-eqz v13, :cond_27

    .line 812
    .line 813
    invoke-static {v12}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 814
    .line 815
    .line 816
    move-result v13

    .line 817
    if-nez v13, :cond_27

    .line 818
    .line 819
    invoke-virtual {v2, v11, v12}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 820
    .line 821
    .line 822
    :cond_27
    if-eqz v6, :cond_28

    .line 823
    .line 824
    if-eqz v11, :cond_28

    .line 825
    .line 826
    invoke-static {v11, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 827
    .line 828
    .line 829
    move-result v13

    .line 830
    if-eqz v13, :cond_28

    .line 831
    .line 832
    invoke-static {v12}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 833
    .line 834
    .line 835
    move-result v13

    .line 836
    if-nez v13, :cond_28

    .line 837
    .line 838
    invoke-virtual {v2, v11, v12}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 839
    .line 840
    .line 841
    :cond_28
    add-int/lit8 v10, v10, 0x1

    .line 842
    .line 843
    goto :goto_13

    .line 844
    :cond_29
    const-string v3, "birthday"

    .line 845
    .line 846
    invoke-interface {v0, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 847
    .line 848
    .line 849
    move-result v6

    .line 850
    const-string v7, "dates"

    .line 851
    .line 852
    invoke-interface {v0, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 853
    .line 854
    .line 855
    move-result v8

    .line 856
    if-nez v8, :cond_2a

    .line 857
    .line 858
    if-eqz v6, :cond_30

    .line 859
    .line 860
    :cond_2a
    new-instance v9, Ljava/util/ArrayList;

    .line 861
    .line 862
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 863
    .line 864
    .line 865
    new-instance v10, Ljava/util/ArrayList;

    .line 866
    .line 867
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 868
    .line 869
    .line 870
    iget-object v0, v1, LZ8/c;->v:Ljava/util/List;

    .line 871
    .line 872
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 873
    .line 874
    .line 875
    move-result-object v11

    .line 876
    :goto_14
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 877
    .line 878
    .line 879
    move-result v0

    .line 880
    if-eqz v0, :cond_2e

    .line 881
    .line 882
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 883
    .line 884
    .line 885
    move-result-object v0

    .line 886
    check-cast v0, La9/c;

    .line 887
    .line 888
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 889
    .line 890
    .line 891
    move-result-object v12

    .line 892
    new-instance v13, Landroid/os/Bundle;

    .line 893
    .line 894
    invoke-direct {v13}, Landroid/os/Bundle;-><init>()V

    .line 895
    .line 896
    .line 897
    invoke-virtual {v0}, La9/a;->e()Ljava/lang/String;

    .line 898
    .line 899
    .line 900
    move-result-object v14

    .line 901
    invoke-virtual {v0}, La9/a;->k()Ljava/lang/String;

    .line 902
    .line 903
    .line 904
    move-result-object v0

    .line 905
    new-instance v15, Landroid/os/Bundle;

    .line 906
    .line 907
    invoke-direct {v15}, Landroid/os/Bundle;-><init>()V

    .line 908
    .line 909
    .line 910
    const-string v4, "type"

    .line 911
    .line 912
    invoke-virtual {v15, v4, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 913
    .line 914
    .line 915
    const-string v4, "value"

    .line 916
    .line 917
    invoke-virtual {v15, v4, v14}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 918
    .line 919
    .line 920
    invoke-virtual {v9, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 921
    .line 922
    .line 923
    :try_start_0
    invoke-static {v14}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 924
    .line 925
    .line 926
    const-string v4, "--"

    .line 927
    .line 928
    const/4 v15, 0x2

    .line 929
    const/4 v1, 0x0

    .line 930
    invoke-static {v14, v4, v5, v15, v1}, Lvc/q;->N(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 931
    .line 932
    .line 933
    move-result v4

    .line 934
    if-nez v4, :cond_2b

    .line 935
    .line 936
    new-instance v1, Ljava/text/SimpleDateFormat;

    .line 937
    .line 938
    const-string v5, "yyyy-MM-dd"

    .line 939
    .line 940
    sget-object v15, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 941
    .line 942
    invoke-direct {v1, v5, v15}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 943
    .line 944
    .line 945
    invoke-virtual {v1, v14}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    .line 946
    .line 947
    .line 948
    move-result-object v1

    .line 949
    invoke-static {v1}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 950
    .line 951
    .line 952
    invoke-virtual {v12, v1}, Ljava/util/Calendar;->setTime(Ljava/util/Date;)V

    .line 953
    .line 954
    .line 955
    goto :goto_15

    .line 956
    :catch_0
    move-exception v0

    .line 957
    goto :goto_17

    .line 958
    :cond_2b
    new-instance v1, Ljava/text/SimpleDateFormat;

    .line 959
    .line 960
    const-string v5, "--MM-dd"

    .line 961
    .line 962
    sget-object v15, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 963
    .line 964
    invoke-direct {v1, v5, v15}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 965
    .line 966
    .line 967
    invoke-virtual {v1, v14}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    .line 968
    .line 969
    .line 970
    move-result-object v1

    .line 971
    invoke-static {v1}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 972
    .line 973
    .line 974
    invoke-virtual {v12, v1}, Ljava/util/Calendar;->setTime(Ljava/util/Date;)V

    .line 975
    .line 976
    .line 977
    :goto_15
    if-nez v4, :cond_2c

    .line 978
    .line 979
    const-string v1, "year"

    .line 980
    .line 981
    const/4 v4, 0x1

    .line 982
    invoke-virtual {v12, v4}, Ljava/util/Calendar;->get(I)I

    .line 983
    .line 984
    .line 985
    move-result v4

    .line 986
    invoke-virtual {v13, v1, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 987
    .line 988
    .line 989
    :cond_2c
    const-string v1, "month"

    .line 990
    .line 991
    const/4 v4, 0x2

    .line 992
    invoke-virtual {v12, v4}, Ljava/util/Calendar;->get(I)I

    .line 993
    .line 994
    .line 995
    move-result v4

    .line 996
    invoke-virtual {v13, v1, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 997
    .line 998
    .line 999
    const-string v1, "day"

    .line 1000
    .line 1001
    const/4 v4, 0x5

    .line 1002
    invoke-virtual {v12, v4}, Ljava/util/Calendar;->get(I)I

    .line 1003
    .line 1004
    .line 1005
    move-result v4

    .line 1006
    invoke-virtual {v13, v1, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 1007
    .line 1008
    .line 1009
    const-string v1, "format"

    .line 1010
    .line 1011
    const-string v4, "gregorian"

    .line 1012
    .line 1013
    invoke-virtual {v13, v1, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1014
    .line 1015
    .line 1016
    if-eqz v6, :cond_2d

    .line 1017
    .line 1018
    if-eqz v0, :cond_2d

    .line 1019
    .line 1020
    invoke-static {v0, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1021
    .line 1022
    .line 1023
    move-result v1

    .line 1024
    if-eqz v1, :cond_2d

    .line 1025
    .line 1026
    invoke-virtual {v2, v3, v13}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 1027
    .line 1028
    .line 1029
    sget-object v0, LMa/D;->a:LMa/D;

    .line 1030
    .line 1031
    goto :goto_16

    .line 1032
    :cond_2d
    const-string v1, "label"

    .line 1033
    .line 1034
    invoke-virtual {v13, v1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1035
    .line 1036
    .line 1037
    invoke-virtual {v10, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 1038
    .line 1039
    .line 1040
    :goto_16
    move-object/from16 v1, p0

    .line 1041
    .line 1042
    const/4 v5, 0x0

    .line 1043
    goto/16 :goto_14

    .line 1044
    .line 1045
    :goto_17
    const-string v1, "Contact"

    .line 1046
    .line 1047
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1048
    .line 1049
    .line 1050
    move-result-object v0

    .line 1051
    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 1052
    .line 1053
    .line 1054
    goto :goto_16

    .line 1055
    :cond_2e
    if-eqz v8, :cond_2f

    .line 1056
    .line 1057
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 1058
    .line 1059
    .line 1060
    move-result v0

    .line 1061
    if-lez v0, :cond_2f

    .line 1062
    .line 1063
    invoke-virtual {v2, v7, v10}, Landroid/os/Bundle;->putParcelableArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1064
    .line 1065
    .line 1066
    :cond_2f
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 1067
    .line 1068
    .line 1069
    move-result v0

    .line 1070
    if-lez v0, :cond_30

    .line 1071
    .line 1072
    const-string v0, "rawDates"

    .line 1073
    .line 1074
    invoke-virtual {v2, v0, v9}, Landroid/os/Bundle;->putParcelableArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 1075
    .line 1076
    .line 1077
    :cond_30
    return-object v2
.end method

.method public final M()Ljava/util/ArrayList;
    .locals 11

    .line 1
    sget-object v0, Lbb/I;->a:Lbb/I;

    .line 2
    .line 3
    const-string v0, "contact_id"

    .line 4
    .line 5
    const-string v1, "mimetype"

    .line 6
    .line 7
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v2, 0x2

    .line 12
    invoke-static {v0, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v2, "%s=? AND %s=?"

    .line 17
    .line 18
    invoke-static {v2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v2, "format(...)"

    .line 23
    .line 24
    invoke-static {v0, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object v2, p0, LZ8/c;->a:Ljava/lang/String;

    .line 28
    .line 29
    const-string v3, "vnd.android.cursor.item/name"

    .line 30
    .line 31
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    new-instance v3, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 38
    .line 39
    .line 40
    sget-object v4, Landroid/provider/ContactsContract$Data;->CONTENT_URI:Landroid/net/Uri;

    .line 41
    .line 42
    invoke-static {v4}, Landroid/content/ContentProviderOperation;->newUpdate(Landroid/net/Uri;)Landroid/content/ContentProviderOperation$Builder;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    invoke-virtual {v5, v0, v2}, Landroid/content/ContentProviderOperation$Builder;->withSelection(Ljava/lang/String;[Ljava/lang/String;)Landroid/content/ContentProviderOperation$Builder;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    iget-object v6, p0, LZ8/c;->e:Ljava/lang/String;

    .line 51
    .line 52
    const-string v7, "data1"

    .line 53
    .line 54
    invoke-virtual {v5, v7, v6}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    const-string v6, "data2"

    .line 59
    .line 60
    iget-object v8, p0, LZ8/c;->j:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {v5, v6, v8}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    iget-object v6, p0, LZ8/c;->k:Ljava/lang/String;

    .line 67
    .line 68
    const-string v8, "data5"

    .line 69
    .line 70
    invoke-virtual {v5, v8, v6}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    const-string v6, "data3"

    .line 75
    .line 76
    iget-object v9, p0, LZ8/c;->l:Ljava/lang/String;

    .line 77
    .line 78
    invoke-virtual {v5, v6, v9}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    const-string v6, "data7"

    .line 83
    .line 84
    iget-object v9, p0, LZ8/c;->o:Ljava/lang/String;

    .line 85
    .line 86
    invoke-virtual {v5, v6, v9}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    const-string v6, "data8"

    .line 91
    .line 92
    iget-object v9, p0, LZ8/c;->p:Ljava/lang/String;

    .line 93
    .line 94
    invoke-virtual {v5, v6, v9}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    const-string v6, "data9"

    .line 99
    .line 100
    iget-object v9, p0, LZ8/c;->q:Ljava/lang/String;

    .line 101
    .line 102
    invoke-virtual {v5, v6, v9}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    iget-object v6, p0, LZ8/c;->m:Ljava/lang/String;

    .line 107
    .line 108
    const-string v9, "data4"

    .line 109
    .line 110
    invoke-virtual {v5, v9, v6}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    const-string v6, "data6"

    .line 115
    .line 116
    iget-object v10, p0, LZ8/c;->n:Ljava/lang/String;

    .line 117
    .line 118
    invoke-virtual {v5, v6, v10}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 119
    .line 120
    .line 121
    move-result-object v5

    .line 122
    const-string v6, "withValue(...)"

    .line 123
    .line 124
    invoke-static {v5, v6}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v5}, Landroid/content/ContentProviderOperation$Builder;->build()Landroid/content/ContentProviderOperation;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    invoke-static {v4}, Landroid/content/ContentProviderOperation;->newUpdate(Landroid/net/Uri;)Landroid/content/ContentProviderOperation$Builder;

    .line 135
    .line 136
    .line 137
    move-result-object v5

    .line 138
    invoke-virtual {v5, v0, v2}, Landroid/content/ContentProviderOperation$Builder;->withSelection(Ljava/lang/String;[Ljava/lang/String;)Landroid/content/ContentProviderOperation$Builder;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    iget-object v5, p0, LZ8/c;->r:Ljava/lang/String;

    .line 143
    .line 144
    invoke-virtual {v2, v7, v5}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    iget-object v5, p0, LZ8/c;->t:Ljava/lang/String;

    .line 149
    .line 150
    invoke-virtual {v2, v9, v5}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    iget-object v5, p0, LZ8/c;->s:Ljava/lang/String;

    .line 155
    .line 156
    invoke-virtual {v2, v8, v5}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    invoke-static {v2, v6}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v2}, Landroid/content/ContentProviderOperation$Builder;->build()Landroid/content/ContentProviderOperation;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    invoke-static {v4}, Landroid/content/ContentProviderOperation;->newUpdate(Landroid/net/Uri;)Landroid/content/ContentProviderOperation$Builder;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    iget-object v5, p0, LZ8/c;->a:Ljava/lang/String;

    .line 175
    .line 176
    const-string v8, "vnd.android.cursor.item/note"

    .line 177
    .line 178
    filled-new-array {v5, v8}, [Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v5

    .line 182
    invoke-virtual {v2, v0, v5}, Landroid/content/ContentProviderOperation$Builder;->withSelection(Ljava/lang/String;[Ljava/lang/String;)Landroid/content/ContentProviderOperation$Builder;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    iget-object v5, p0, LZ8/c;->u:Ljava/lang/String;

    .line 187
    .line 188
    invoke-virtual {v2, v7, v5}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    invoke-static {v2, v6}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v2}, Landroid/content/ContentProviderOperation$Builder;->build()Landroid/content/ContentProviderOperation;

    .line 196
    .line 197
    .line 198
    move-result-object v5

    .line 199
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    const/4 v5, 0x1

    .line 203
    invoke-virtual {v2, v5}, Landroid/content/ContentProviderOperation$Builder;->withYieldAllowed(Z)Landroid/content/ContentProviderOperation$Builder;

    .line 204
    .line 205
    .line 206
    iget-object v2, p0, LZ8/c;->h:Ljava/lang/String;

    .line 207
    .line 208
    if-nez v2, :cond_0

    .line 209
    .line 210
    iget-object v2, p0, LZ8/c;->g:Ljava/lang/String;

    .line 211
    .line 212
    :cond_0
    if-eqz v2, :cond_2

    .line 213
    .line 214
    invoke-static {v2}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 215
    .line 216
    .line 217
    move-result v5

    .line 218
    if-eqz v5, :cond_1

    .line 219
    .line 220
    goto :goto_0

    .line 221
    :cond_1
    invoke-direct {p0, v2}, LZ8/c;->l(Ljava/lang/String;)Landroid/graphics/Bitmap;

    .line 222
    .line 223
    .line 224
    move-result-object v2

    .line 225
    invoke-static {v4}, Landroid/content/ContentProviderOperation;->newDelete(Landroid/net/Uri;)Landroid/content/ContentProviderOperation$Builder;

    .line 226
    .line 227
    .line 228
    move-result-object v5

    .line 229
    iget-object v7, p0, LZ8/c;->c:Ljava/lang/String;

    .line 230
    .line 231
    const-string v8, "vnd.android.cursor.item/photo"

    .line 232
    .line 233
    filled-new-array {v7, v8}, [Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v7

    .line 237
    invoke-virtual {v5, v0, v7}, Landroid/content/ContentProviderOperation$Builder;->withSelection(Ljava/lang/String;[Ljava/lang/String;)Landroid/content/ContentProviderOperation$Builder;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    invoke-virtual {v0}, Landroid/content/ContentProviderOperation$Builder;->build()Landroid/content/ContentProviderOperation;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    invoke-static {v4}, Landroid/content/ContentProviderOperation;->newInsert(Landroid/net/Uri;)Landroid/content/ContentProviderOperation$Builder;

    .line 249
    .line 250
    .line 251
    move-result-object v0

    .line 252
    const-string v4, "raw_contact_id"

    .line 253
    .line 254
    iget-object v5, p0, LZ8/c;->c:Ljava/lang/String;

    .line 255
    .line 256
    invoke-virtual {v0, v4, v5}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    invoke-virtual {v0, v1, v8}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    const-string v1, "data15"

    .line 265
    .line 266
    invoke-direct {p0, v2}, LZ8/c;->J(Landroid/graphics/Bitmap;)[B

    .line 267
    .line 268
    .line 269
    move-result-object v2

    .line 270
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    invoke-virtual {v0}, Landroid/content/ContentProviderOperation$Builder;->build()Landroid/content/ContentProviderOperation;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    :cond_2
    :goto_0
    sget-object v0, Landroid/provider/ContactsContract$Contacts;->CONTENT_URI:Landroid/net/Uri;

    .line 282
    .line 283
    invoke-static {v0}, Landroid/content/ContentProviderOperation;->newUpdate(Landroid/net/Uri;)Landroid/content/ContentProviderOperation$Builder;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    iget-object v1, p0, LZ8/c;->a:Ljava/lang/String;

    .line 288
    .line 289
    filled-new-array {v1}, [Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v1

    .line 293
    const-string v2, "_id=?"

    .line 294
    .line 295
    invoke-virtual {v0, v2, v1}, Landroid/content/ContentProviderOperation$Builder;->withSelection(Ljava/lang/String;[Ljava/lang/String;)Landroid/content/ContentProviderOperation$Builder;

    .line 296
    .line 297
    .line 298
    move-result-object v0

    .line 299
    iget-boolean v1, p0, LZ8/c;->D:Z

    .line 300
    .line 301
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 302
    .line 303
    .line 304
    move-result-object v1

    .line 305
    const-string v2, "starred"

    .line 306
    .line 307
    invoke-virtual {v0, v2, v1}, Landroid/content/ContentProviderOperation$Builder;->withValue(Ljava/lang/String;Ljava/lang/Object;)Landroid/content/ContentProviderOperation$Builder;

    .line 308
    .line 309
    .line 310
    move-result-object v0

    .line 311
    invoke-static {v0, v6}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 312
    .line 313
    .line 314
    invoke-virtual {v0}, Landroid/content/ContentProviderOperation$Builder;->build()Landroid/content/ContentProviderOperation;

    .line 315
    .line 316
    .line 317
    move-result-object v0

    .line 318
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 319
    .line 320
    .line 321
    iget-object v0, p0, LZ8/c;->c:Ljava/lang/String;

    .line 322
    .line 323
    const/4 v1, 0x0

    .line 324
    if-eqz v0, :cond_3

    .line 325
    .line 326
    invoke-direct {p0}, LZ8/c;->c()[Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v2

    .line 330
    array-length v4, v2

    .line 331
    move v5, v1

    .line 332
    :goto_1
    if-ge v5, v4, :cond_3

    .line 333
    .line 334
    aget-object v6, v2, v5

    .line 335
    .line 336
    invoke-direct {p0, v6, v0}, LZ8/c;->j(Ljava/lang/String;Ljava/lang/String;)Landroid/content/ContentProviderOperation;

    .line 337
    .line 338
    .line 339
    move-result-object v6

    .line 340
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 341
    .line 342
    .line 343
    add-int/lit8 v5, v5, 0x1

    .line 344
    .line 345
    goto :goto_1

    .line 346
    :cond_3
    invoke-direct {p0}, LZ8/c;->b()[Ljava/util/List;

    .line 347
    .line 348
    .line 349
    move-result-object v0

    .line 350
    array-length v2, v0

    .line 351
    :goto_2
    if-ge v1, v2, :cond_5

    .line 352
    .line 353
    aget-object v4, v0, v1

    .line 354
    .line 355
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 356
    .line 357
    .line 358
    move-result-object v4

    .line 359
    :goto_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 360
    .line 361
    .line 362
    move-result v5

    .line 363
    if-eqz v5, :cond_4

    .line 364
    .line 365
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 366
    .line 367
    .line 368
    move-result-object v5

    .line 369
    check-cast v5, La9/a;

    .line 370
    .line 371
    iget-object v6, p0, LZ8/c;->c:Ljava/lang/String;

    .line 372
    .line 373
    invoke-virtual {v5, v6}, La9/a;->j(Ljava/lang/String;)Landroid/content/ContentProviderOperation;

    .line 374
    .line 375
    .line 376
    move-result-object v5

    .line 377
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 378
    .line 379
    .line 380
    goto :goto_3

    .line 381
    :cond_4
    add-int/lit8 v1, v1, 0x1

    .line 382
    .line 383
    goto :goto_2

    .line 384
    :cond_5
    return-object v3
.end method

.method public final a(Landroid/database/Cursor;)V
    .locals 7

    .line 1
    const-string v0, "cursor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "raw_contact_id"

    .line 7
    .line 8
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, LZ8/c;->c:Ljava/lang/String;

    .line 17
    .line 18
    const-string v0, "mimetype"

    .line 19
    .line 20
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const-string v1, "display_name"

    .line 29
    .line 30
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const-string v2, "starred"

    .line 39
    .line 40
    invoke-interface {p1, v2}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    invoke-interface {p1, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    const/4 v3, 0x0

    .line 49
    const/4 v4, 0x1

    .line 50
    if-ne v2, v4, :cond_0

    .line 51
    .line 52
    move v2, v4

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    move v2, v3

    .line 55
    :goto_0
    iput-boolean v2, p0, LZ8/c;->D:Z

    .line 56
    .line 57
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-nez v2, :cond_1

    .line 62
    .line 63
    iget-object v2, p0, LZ8/c;->e:Ljava/lang/String;

    .line 64
    .line 65
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    if-eqz v2, :cond_1

    .line 70
    .line 71
    iput-object v1, p0, LZ8/c;->e:Ljava/lang/String;

    .line 72
    .line 73
    :cond_1
    iget-object v1, p0, LZ8/c;->h:Ljava/lang/String;

    .line 74
    .line 75
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-eqz v1, :cond_2

    .line 80
    .line 81
    const-string v1, "photo_uri"

    .line 82
    .line 83
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    if-nez v2, :cond_2

    .line 96
    .line 97
    iput-boolean v4, p0, LZ8/c;->f:Z

    .line 98
    .line 99
    iput-object v1, p0, LZ8/c;->h:Ljava/lang/String;

    .line 100
    .line 101
    :cond_2
    iget-object v1, p0, LZ8/c;->g:Ljava/lang/String;

    .line 102
    .line 103
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    if-eqz v1, :cond_3

    .line 108
    .line 109
    const-string v1, "photo_thumb_uri"

    .line 110
    .line 111
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 120
    .line 121
    .line 122
    move-result v2

    .line 123
    if-nez v2, :cond_3

    .line 124
    .line 125
    iput-boolean v4, p0, LZ8/c;->f:Z

    .line 126
    .line 127
    iput-object v1, p0, LZ8/c;->g:Ljava/lang/String;

    .line 128
    .line 129
    :cond_3
    if-eqz v0, :cond_f

    .line 130
    .line 131
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    const-string v2, "data5"

    .line 136
    .line 137
    const-string v5, "data4"

    .line 138
    .line 139
    const-string v6, "data1"

    .line 140
    .line 141
    sparse-switch v1, :sswitch_data_0

    .line 142
    .line 143
    .line 144
    goto/16 :goto_1

    .line 145
    .line 146
    :sswitch_0
    const-string v1, "vnd.android.cursor.item/nickname"

    .line 147
    .line 148
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    if-nez v0, :cond_4

    .line 153
    .line 154
    goto/16 :goto_1

    .line 155
    .line 156
    :cond_4
    new-instance v0, La9/e;

    .line 157
    .line 158
    invoke-direct {v0}, La9/e;-><init>()V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v0, p1}, La9/a;->a(Landroid/database/Cursor;)V

    .line 162
    .line 163
    .line 164
    iget-object p1, p0, LZ8/c;->C:Ljava/util/List;

    .line 165
    .line 166
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    goto/16 :goto_1

    .line 170
    .line 171
    :sswitch_1
    const-string v1, "vnd.android.cursor.item/relation"

    .line 172
    .line 173
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    if-nez v0, :cond_5

    .line 178
    .line 179
    goto/16 :goto_1

    .line 180
    .line 181
    :cond_5
    new-instance v0, La9/i;

    .line 182
    .line 183
    invoke-direct {v0}, La9/i;-><init>()V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v0, p1}, La9/a;->a(Landroid/database/Cursor;)V

    .line 187
    .line 188
    .line 189
    iget-object p1, p0, LZ8/c;->A:Ljava/util/List;

    .line 190
    .line 191
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    goto/16 :goto_1

    .line 195
    .line 196
    :sswitch_2
    const-string v1, "vnd.android.cursor.item/im"

    .line 197
    .line 198
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    move-result v0

    .line 202
    if-nez v0, :cond_6

    .line 203
    .line 204
    goto/16 :goto_1

    .line 205
    .line 206
    :cond_6
    new-instance v0, La9/f;

    .line 207
    .line 208
    invoke-direct {v0}, La9/f;-><init>()V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v0, p1}, La9/f;->a(Landroid/database/Cursor;)V

    .line 212
    .line 213
    .line 214
    iget-object p1, p0, LZ8/c;->x:Ljava/util/List;

    .line 215
    .line 216
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    goto/16 :goto_1

    .line 220
    .line 221
    :sswitch_3
    const-string v1, "vnd.android.cursor.item/organization"

    .line 222
    .line 223
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    move-result v0

    .line 227
    if-nez v0, :cond_7

    .line 228
    .line 229
    goto/16 :goto_1

    .line 230
    .line 231
    :cond_7
    invoke-interface {p1, v6}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 232
    .line 233
    .line 234
    move-result v0

    .line 235
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    iput-object v0, p0, LZ8/c;->r:Ljava/lang/String;

    .line 240
    .line 241
    invoke-interface {p1, v5}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 242
    .line 243
    .line 244
    move-result v0

    .line 245
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    iput-object v0, p0, LZ8/c;->t:Ljava/lang/String;

    .line 250
    .line 251
    invoke-interface {p1, v2}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 252
    .line 253
    .line 254
    move-result v0

    .line 255
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object p1

    .line 259
    iput-object p1, p0, LZ8/c;->s:Ljava/lang/String;

    .line 260
    .line 261
    goto/16 :goto_1

    .line 262
    .line 263
    :sswitch_4
    const-string v1, "vnd.android.cursor.item/phone_v2"

    .line 264
    .line 265
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    move-result v0

    .line 269
    if-nez v0, :cond_8

    .line 270
    .line 271
    goto/16 :goto_1

    .line 272
    .line 273
    :cond_8
    new-instance v0, La9/g;

    .line 274
    .line 275
    invoke-direct {v0}, La9/g;-><init>()V

    .line 276
    .line 277
    .line 278
    invoke-virtual {v0, p1}, La9/a;->a(Landroid/database/Cursor;)V

    .line 279
    .line 280
    .line 281
    iget-object p1, p0, LZ8/c;->y:Ljava/util/List;

    .line 282
    .line 283
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 284
    .line 285
    .line 286
    goto/16 :goto_1

    .line 287
    .line 288
    :sswitch_5
    const-string v1, "vnd.android.cursor.item/website"

    .line 289
    .line 290
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 291
    .line 292
    .line 293
    move-result v0

    .line 294
    if-nez v0, :cond_9

    .line 295
    .line 296
    goto/16 :goto_1

    .line 297
    .line 298
    :cond_9
    new-instance v0, La9/j;

    .line 299
    .line 300
    invoke-direct {v0}, La9/j;-><init>()V

    .line 301
    .line 302
    .line 303
    invoke-virtual {v0, p1}, La9/a;->a(Landroid/database/Cursor;)V

    .line 304
    .line 305
    .line 306
    iget-object p1, p0, LZ8/c;->B:Ljava/util/List;

    .line 307
    .line 308
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 309
    .line 310
    .line 311
    goto/16 :goto_1

    .line 312
    .line 313
    :sswitch_6
    const-string v1, "vnd.android.cursor.item/postal-address_v2"

    .line 314
    .line 315
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    move-result v0

    .line 319
    if-nez v0, :cond_a

    .line 320
    .line 321
    goto/16 :goto_1

    .line 322
    .line 323
    :cond_a
    new-instance v0, La9/h;

    .line 324
    .line 325
    invoke-direct {v0}, La9/h;-><init>()V

    .line 326
    .line 327
    .line 328
    invoke-virtual {v0, p1}, La9/h;->a(Landroid/database/Cursor;)V

    .line 329
    .line 330
    .line 331
    iget-object p1, p0, LZ8/c;->z:Ljava/util/List;

    .line 332
    .line 333
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 334
    .line 335
    .line 336
    goto/16 :goto_1

    .line 337
    .line 338
    :sswitch_7
    const-string v1, "vnd.android.cursor.item/note"

    .line 339
    .line 340
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 341
    .line 342
    .line 343
    move-result v0

    .line 344
    if-nez v0, :cond_b

    .line 345
    .line 346
    goto/16 :goto_1

    .line 347
    .line 348
    :cond_b
    invoke-interface {p1, v6}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 349
    .line 350
    .line 351
    move-result v0

    .line 352
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object p1

    .line 356
    iput-object p1, p0, LZ8/c;->u:Ljava/lang/String;

    .line 357
    .line 358
    goto/16 :goto_1

    .line 359
    .line 360
    :sswitch_8
    const-string v1, "vnd.android.cursor.item/name"

    .line 361
    .line 362
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 363
    .line 364
    .line 365
    move-result v0

    .line 366
    if-nez v0, :cond_c

    .line 367
    .line 368
    goto/16 :goto_1

    .line 369
    .line 370
    :cond_c
    const-string v0, "lookup"

    .line 371
    .line 372
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 373
    .line 374
    .line 375
    move-result v0

    .line 376
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object v0

    .line 380
    iput-object v0, p0, LZ8/c;->d:Ljava/lang/String;

    .line 381
    .line 382
    const-string v0, "data2"

    .line 383
    .line 384
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 385
    .line 386
    .line 387
    move-result v0

    .line 388
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 389
    .line 390
    .line 391
    move-result-object v0

    .line 392
    iput-object v0, p0, LZ8/c;->j:Ljava/lang/String;

    .line 393
    .line 394
    invoke-interface {p1, v2}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 395
    .line 396
    .line 397
    move-result v0

    .line 398
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 399
    .line 400
    .line 401
    move-result-object v0

    .line 402
    iput-object v0, p0, LZ8/c;->k:Ljava/lang/String;

    .line 403
    .line 404
    const-string v0, "data3"

    .line 405
    .line 406
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 407
    .line 408
    .line 409
    move-result v0

    .line 410
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    move-result-object v0

    .line 414
    iput-object v0, p0, LZ8/c;->l:Ljava/lang/String;

    .line 415
    .line 416
    invoke-interface {p1, v5}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 417
    .line 418
    .line 419
    move-result v0

    .line 420
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 421
    .line 422
    .line 423
    move-result-object v0

    .line 424
    iput-object v0, p0, LZ8/c;->m:Ljava/lang/String;

    .line 425
    .line 426
    const-string v0, "data6"

    .line 427
    .line 428
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 429
    .line 430
    .line 431
    move-result v0

    .line 432
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 433
    .line 434
    .line 435
    move-result-object v0

    .line 436
    iput-object v0, p0, LZ8/c;->n:Ljava/lang/String;

    .line 437
    .line 438
    const-string v0, "data7"

    .line 439
    .line 440
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 441
    .line 442
    .line 443
    move-result v0

    .line 444
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 445
    .line 446
    .line 447
    move-result-object v0

    .line 448
    iput-object v0, p0, LZ8/c;->o:Ljava/lang/String;

    .line 449
    .line 450
    const-string v0, "data8"

    .line 451
    .line 452
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 453
    .line 454
    .line 455
    move-result v0

    .line 456
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 457
    .line 458
    .line 459
    move-result-object v0

    .line 460
    iput-object v0, p0, LZ8/c;->p:Ljava/lang/String;

    .line 461
    .line 462
    const-string v0, "data9"

    .line 463
    .line 464
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 465
    .line 466
    .line 467
    move-result v0

    .line 468
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 469
    .line 470
    .line 471
    move-result-object p1

    .line 472
    iput-object p1, p0, LZ8/c;->q:Ljava/lang/String;

    .line 473
    .line 474
    goto :goto_1

    .line 475
    :sswitch_9
    const-string v1, "vnd.android.cursor.item/contact_event"

    .line 476
    .line 477
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 478
    .line 479
    .line 480
    move-result v0

    .line 481
    if-nez v0, :cond_d

    .line 482
    .line 483
    goto :goto_1

    .line 484
    :cond_d
    new-instance v0, La9/c;

    .line 485
    .line 486
    invoke-direct {v0}, La9/c;-><init>()V

    .line 487
    .line 488
    .line 489
    invoke-virtual {v0, p1}, La9/a;->a(Landroid/database/Cursor;)V

    .line 490
    .line 491
    .line 492
    iget-object p1, p0, LZ8/c;->v:Ljava/util/List;

    .line 493
    .line 494
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 495
    .line 496
    .line 497
    goto :goto_1

    .line 498
    :sswitch_a
    const-string v1, "vnd.android.cursor.item/email_v2"

    .line 499
    .line 500
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 501
    .line 502
    .line 503
    move-result v0

    .line 504
    if-nez v0, :cond_e

    .line 505
    .line 506
    goto :goto_1

    .line 507
    :cond_e
    new-instance v0, La9/d;

    .line 508
    .line 509
    invoke-direct {v0}, La9/d;-><init>()V

    .line 510
    .line 511
    .line 512
    invoke-virtual {v0, p1}, La9/a;->a(Landroid/database/Cursor;)V

    .line 513
    .line 514
    .line 515
    iget-object p1, p0, LZ8/c;->w:Ljava/util/List;

    .line 516
    .line 517
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 518
    .line 519
    .line 520
    :cond_f
    :goto_1
    iget-object p1, p0, LZ8/c;->r:Ljava/lang/String;

    .line 521
    .line 522
    const-string v0, "person"

    .line 523
    .line 524
    if-eqz p1, :cond_13

    .line 525
    .line 526
    const-string v1, ""

    .line 527
    .line 528
    invoke-static {p1, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 529
    .line 530
    .line 531
    move-result p1

    .line 532
    if-nez p1, :cond_13

    .line 533
    .line 534
    iget-object p1, p0, LZ8/c;->j:Ljava/lang/String;

    .line 535
    .line 536
    if-eqz p1, :cond_10

    .line 537
    .line 538
    invoke-static {p1, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 539
    .line 540
    .line 541
    move-result p1

    .line 542
    if-nez p1, :cond_10

    .line 543
    .line 544
    move p1, v4

    .line 545
    goto :goto_2

    .line 546
    :cond_10
    move p1, v3

    .line 547
    :goto_2
    iget-object v2, p0, LZ8/c;->k:Ljava/lang/String;

    .line 548
    .line 549
    if-eqz v2, :cond_11

    .line 550
    .line 551
    invoke-static {v2, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 552
    .line 553
    .line 554
    move-result v2

    .line 555
    if-nez v2, :cond_11

    .line 556
    .line 557
    move v2, v4

    .line 558
    goto :goto_3

    .line 559
    :cond_11
    move v2, v3

    .line 560
    :goto_3
    iget-object v5, p0, LZ8/c;->l:Ljava/lang/String;

    .line 561
    .line 562
    if-eqz v5, :cond_12

    .line 563
    .line 564
    invoke-static {v5, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 565
    .line 566
    .line 567
    move-result v1

    .line 568
    if-nez v1, :cond_12

    .line 569
    .line 570
    move v3, v4

    .line 571
    :cond_12
    if-nez p1, :cond_13

    .line 572
    .line 573
    if-nez v2, :cond_13

    .line 574
    .line 575
    if-nez v3, :cond_13

    .line 576
    .line 577
    const-string v0, "company"

    .line 578
    .line 579
    :cond_13
    iput-object v0, p0, LZ8/c;->i:Ljava/lang/String;

    .line 580
    .line 581
    return-void

    .line 582
    nop

    .line 583
    :sswitch_data_0
    .sparse-switch
        -0x5d8d3afc -> :sswitch_a
        -0x4f32162a -> :sswitch_9
        -0x4053a7f0 -> :sswitch_8
        -0x40537289 -> :sswitch_7
        -0x23d6087c -> :sswitch_6
        0x1b3458f6 -> :sswitch_5
        0x28c7a9f2 -> :sswitch_4
        0x291e75b8 -> :sswitch_3
        0x38ac87e9 -> :sswitch_2
        0x54088d01 -> :sswitch_1
        0x794b3b73 -> :sswitch_0
    .end sparse-switch
.end method

.method public final d()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LZ8/c;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e()Ljava/util/ArrayList;
    .locals 7

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Landroid/content/ContentValues;

    .line 7
    .line 8
    invoke-direct {v1}, Landroid/content/ContentValues;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v2, "vnd.android.cursor.item/identity"

    .line 12
    .line 13
    const-string v3, "mimetype"

    .line 14
    .line 15
    invoke-virtual {v1, v3, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v2, "data2"

    .line 19
    .line 20
    iget-object v4, p0, LZ8/c;->j:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {v1, v2, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-object v2, p0, LZ8/c;->k:Ljava/lang/String;

    .line 26
    .line 27
    const-string v4, "data5"

    .line 28
    .line 29
    invoke-virtual {v1, v4, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string v2, "data3"

    .line 33
    .line 34
    iget-object v5, p0, LZ8/c;->l:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {v1, v2, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    iget-object v2, p0, LZ8/c;->m:Ljava/lang/String;

    .line 40
    .line 41
    const-string v5, "data4"

    .line 42
    .line 43
    invoke-virtual {v1, v5, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const-string v2, "data6"

    .line 47
    .line 48
    iget-object v6, p0, LZ8/c;->n:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {v1, v2, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    const-string v2, "data7"

    .line 54
    .line 55
    iget-object v6, p0, LZ8/c;->o:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {v1, v2, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    const-string v2, "data8"

    .line 61
    .line 62
    iget-object v6, p0, LZ8/c;->p:Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {v1, v2, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    const-string v2, "data9"

    .line 68
    .line 69
    iget-object v6, p0, LZ8/c;->q:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {v1, v2, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    new-instance v1, Landroid/content/ContentValues;

    .line 78
    .line 79
    invoke-direct {v1}, Landroid/content/ContentValues;-><init>()V

    .line 80
    .line 81
    .line 82
    const-string v2, "vnd.android.cursor.item/organization"

    .line 83
    .line 84
    invoke-virtual {v1, v3, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    iget-object v2, p0, LZ8/c;->r:Ljava/lang/String;

    .line 88
    .line 89
    const-string v6, "data1"

    .line 90
    .line 91
    invoke-virtual {v1, v6, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    iget-object v2, p0, LZ8/c;->t:Ljava/lang/String;

    .line 95
    .line 96
    invoke-virtual {v1, v5, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    iget-object v2, p0, LZ8/c;->s:Ljava/lang/String;

    .line 100
    .line 101
    invoke-virtual {v1, v4, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    new-instance v1, Landroid/content/ContentValues;

    .line 108
    .line 109
    invoke-direct {v1}, Landroid/content/ContentValues;-><init>()V

    .line 110
    .line 111
    .line 112
    const-string v2, "vnd.android.cursor.item/note"

    .line 113
    .line 114
    invoke-virtual {v1, v3, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    iget-object v2, p0, LZ8/c;->u:Ljava/lang/String;

    .line 118
    .line 119
    invoke-virtual {v1, v6, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    iget-object v1, p0, LZ8/c;->g:Ljava/lang/String;

    .line 126
    .line 127
    const-string v2, "data15"

    .line 128
    .line 129
    const-string v4, "vnd.android.cursor.item/photo"

    .line 130
    .line 131
    if-eqz v1, :cond_1

    .line 132
    .line 133
    invoke-static {v1}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 134
    .line 135
    .line 136
    move-result v5

    .line 137
    if-eqz v5, :cond_0

    .line 138
    .line 139
    goto :goto_0

    .line 140
    :cond_0
    invoke-direct {p0, v1}, LZ8/c;->l(Ljava/lang/String;)Landroid/graphics/Bitmap;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    new-instance v5, Landroid/content/ContentValues;

    .line 145
    .line 146
    invoke-direct {v5}, Landroid/content/ContentValues;-><init>()V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v5, v3, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    invoke-direct {p0, v1}, LZ8/c;->J(Landroid/graphics/Bitmap;)[B

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    invoke-virtual {v5, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    :cond_1
    :goto_0
    iget-object v1, p0, LZ8/c;->h:Ljava/lang/String;

    .line 163
    .line 164
    if-eqz v1, :cond_3

    .line 165
    .line 166
    invoke-static {v1}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 167
    .line 168
    .line 169
    move-result v5

    .line 170
    if-eqz v5, :cond_2

    .line 171
    .line 172
    goto :goto_1

    .line 173
    :cond_2
    invoke-direct {p0, v1}, LZ8/c;->l(Ljava/lang/String;)Landroid/graphics/Bitmap;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    new-instance v5, Landroid/content/ContentValues;

    .line 178
    .line 179
    invoke-direct {v5}, Landroid/content/ContentValues;-><init>()V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v5, v3, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    invoke-direct {p0, v1}, LZ8/c;->J(Landroid/graphics/Bitmap;)[B

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    invoke-virtual {v5, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    :cond_3
    :goto_1
    new-instance v1, Landroid/content/ContentValues;

    .line 196
    .line 197
    invoke-direct {v1}, Landroid/content/ContentValues;-><init>()V

    .line 198
    .line 199
    .line 200
    iget-boolean v2, p0, LZ8/c;->D:Z

    .line 201
    .line 202
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    const-string v3, "isFavorite"

    .line 207
    .line 208
    invoke-virtual {v1, v3, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    invoke-direct {p0}, LZ8/c;->b()[Ljava/util/List;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    array-length v2, v1

    .line 219
    const/4 v3, 0x0

    .line 220
    :goto_2
    if-ge v3, v2, :cond_5

    .line 221
    .line 222
    aget-object v4, v1, v3

    .line 223
    .line 224
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 225
    .line 226
    .line 227
    move-result-object v4

    .line 228
    :goto_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 229
    .line 230
    .line 231
    move-result v5

    .line 232
    if-eqz v5, :cond_4

    .line 233
    .line 234
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v5

    .line 238
    check-cast v5, La9/a;

    .line 239
    .line 240
    invoke-virtual {v5}, La9/a;->d()Landroid/content/ContentValues;

    .line 241
    .line 242
    .line 243
    move-result-object v5

    .line 244
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 245
    .line 246
    .line 247
    goto :goto_3

    .line 248
    :cond_4
    add-int/lit8 v3, v3, 0x1

    .line 249
    .line 250
    goto :goto_2

    .line 251
    :cond_5
    return-object v0
.end method

.method public final f()Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, LZ8/c;->v:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g()Ljava/lang/String;
    .locals 8

    .line 1
    iget-object v0, p0, LZ8/c;->e:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_7

    .line 4
    .line 5
    iget-object v1, p0, LZ8/c;->j:Ljava/lang/String;

    .line 6
    .line 7
    if-eqz v1, :cond_7

    .line 8
    .line 9
    iget-object v0, p0, LZ8/c;->l:Ljava/lang/String;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    return-object v1

    .line 14
    :cond_0
    sget-object v2, Lbb/I;->a:Lbb/I;

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    filled-new-array {v1, v0}, [Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v1, "%s %s"

    .line 26
    .line 27
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const-string v1, "format(...)"

    .line 32
    .line 33
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    const/4 v2, 0x1

    .line 41
    sub-int/2addr v1, v2

    .line 42
    const/4 v3, 0x0

    .line 43
    move v4, v3

    .line 44
    move v5, v4

    .line 45
    :goto_0
    if-gt v4, v1, :cond_6

    .line 46
    .line 47
    if-nez v5, :cond_1

    .line 48
    .line 49
    move v6, v4

    .line 50
    goto :goto_1

    .line 51
    :cond_1
    move v6, v1

    .line 52
    :goto_1
    invoke-interface {v0, v6}, Ljava/lang/CharSequence;->charAt(I)C

    .line 53
    .line 54
    .line 55
    move-result v6

    .line 56
    const/16 v7, 0x20

    .line 57
    .line 58
    invoke-static {v6, v7}, Lbb/n;->h(II)I

    .line 59
    .line 60
    .line 61
    move-result v6

    .line 62
    if-gtz v6, :cond_2

    .line 63
    .line 64
    move v6, v2

    .line 65
    goto :goto_2

    .line 66
    :cond_2
    move v6, v3

    .line 67
    :goto_2
    if-nez v5, :cond_4

    .line 68
    .line 69
    if-nez v6, :cond_3

    .line 70
    .line 71
    move v5, v2

    .line 72
    goto :goto_0

    .line 73
    :cond_3
    add-int/lit8 v4, v4, 0x1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_4
    if-nez v6, :cond_5

    .line 77
    .line 78
    goto :goto_3

    .line 79
    :cond_5
    add-int/lit8 v1, v1, -0x1

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_6
    :goto_3
    add-int/2addr v1, v2

    .line 83
    invoke-interface {v0, v4, v1}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    :cond_7
    return-object v0
.end method

.method public final h()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LZ8/c;->j:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, LZ8/c;->e:Ljava/lang/String;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const-string v0, ""

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    :cond_1
    return-object v0
.end method

.method public final i()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LZ8/c;->l:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, LZ8/c;->e:Ljava/lang/String;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const-string v0, ""

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    :cond_1
    return-object v0
.end method

.method public final k()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LZ8/c;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final m(Ljava/util/List;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LZ8/c;->z:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method

.method public final n(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ8/c;->r:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final o(Ljava/util/List;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LZ8/c;->v:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method

.method public final p(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ8/c;->s:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final q(Ljava/util/List;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LZ8/c;->w:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method

.method public final r(Ljava/util/List;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LZ8/c;->C:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method

.method public final s(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LZ8/c;->D:Z

    .line 2
    .line 3
    return-void
.end method

.method public final t(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ8/c;->j:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final u(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LZ8/c;->f:Z

    .line 2
    .line 3
    return-void
.end method

.method public final v(Ljava/util/List;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LZ8/c;->x:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method

.method public final w(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ8/c;->t:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final x(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ8/c;->l:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final y(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ8/c;->k:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final z(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ8/c;->u:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
