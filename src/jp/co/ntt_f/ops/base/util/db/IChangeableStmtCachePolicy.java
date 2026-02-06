package jp.co.ntt_f.ops.base.util.db;

/**
 * <p>[概 要] 文キャッシュの有効／無効の切り替えをサポートすることを
 *            示すためのインターフェイスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.3.1</p>
 * <p>[履 歴] CWK2-0310PT2 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/07/05 重井 真 初版
 */
public interface IChangeableStmtCachePolicy {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IChangeableStmtCachePolicy.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] 文キャッシュを有効にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void enableStatementCaching();

    /**
     * <p>[概 要] 文キャッシュを無効にします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    void disableStatementCaching();

}

/*
 * $Log: IChangeableStmtCachePolicy.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
