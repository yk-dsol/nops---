package jp.co.ntt_f.ops.base.util.db;

/**
 * <p>[概 要] HINT 節格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
public final class HintClause {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: HintClause.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * アクセスパス格納変数です。
     */
    private String accessPath = "";

    /**
     * コメント格納変数です。
     */
    private String comment = "";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public HintClause() {
    }

    /**
     * <p>[概 要] ヒント句を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ヒント句です。
     */
    public String getHint() {
        if (accessPath == null || accessPath.equals("")) {
            if (comment == null || comment.equals("")) {
                return "";
            } else {
                return "/*+ " + comment + " */";
            }
        }
        return "/*+ " + accessPath + " " + comment + " */";
    }

    /**
     * <p>[概 要] アクセスパスを設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAccessPath アクセスパス
     */
    public void setAccessPath(String newAccessPath) {
        this.accessPath = newAccessPath;
    }

    /**
     * <p>[概 要] コメントを設定します。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComment コメント
     */
    public void setComment(String newComment) {
        this.comment = newComment;
    }

    /**
     * <p>[概 要] 格納情報をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void clear() {
        accessPath = "";
        comment = "";
    }
}

/*
 * $Log: HintClause.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
