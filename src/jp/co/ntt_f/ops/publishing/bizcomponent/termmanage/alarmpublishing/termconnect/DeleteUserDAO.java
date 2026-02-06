package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termconnect;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
//CWK2-0312PT2 修正開始
//import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
//III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.util.db.AbstractDisableStatementCacheDeleteDAO;
//CWK2-0312PT2 修正終了
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.publishingconnect.PublishingConnectReqBO;
//III-V1-5-1 追加行
import jp.co.ntt_f.ops.publishing.common.services.db.AbstractDblinkDeleteDAO;

/**
 * <p>[概 要] ユーザより、基本監視区域を削除します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/7/13 CWK2-0312PT2 対応。
 *           2017/06/23 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.6 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/7/13 戸谷 孝太郎 CWK2-0312PT2 バグ修正
 * @author 2017/06/23 田頭 翼 III-V1-5-1 変更
 * @see AbstractDblinkDeleteDAO
 */
//CWK2-0312PT2 修正開始
//public final class DeleteUserDAO extends AbstractDeleteDAO {
// III-V1-5-1 修正行
//public final class DeleteUserDAO extends AbstractDisableStatementCacheDeleteDAO {
public final class DeleteUserDAO extends AbstractDblinkDeleteDAO {
//CWK2-0312PT2 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DeleteUserDAO.java,v 1.6 2017/06/28 01:02:13 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ユーザ削除処理";

    /**
     * DBLINK名です。
     */
    // III-V1-5-1 削除行
    //private final String dblinkName;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public DeleteUserDAO(String newFunctionName, String newUserId) {
         super(newFunctionName, newUserId);
         // III-V1-5-1 削除開始
         //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
         //dblinkName = "@" + dscProxy.getEastAndWestDbLinkName();
         // III-V1-5-1 削除終了
     }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        PublishingConnectReqBO param = (PublishingConnectReqBO)bo;


        StringBuffer sb = new StringBuffer();

        sb.append("DELETE ");
        sb.append(DBUtil.createDelHint("", "DeleteUserDAO"));

        sb.append("FROM ");
        sb.append("E_USER");
        if (param.getReverseOpcAccessFlg()) {
            // III-V1-5-1 修正行
            //sb.append(dblinkName);
            sb.append(getDblinkName());
        }

        sb.append(" WHERE ");
        sb.append("A_TERM_ID = ? AND ");

        // 監視端末、もしくは統制端末の場合
        if (param.getUserKbnCd() == UserDivCdConstants.MONITORING_TERMINAL_USER
                || param.getUserKbnCd() == UserDivCdConstants.REGULATION_TERMINAL_USER) {
            sb.append("(A_USERKBN_CD = " + UserDivCdConstants.MONITORING_TERMINAL_USER + " OR ");
            sb.append("A_USERKBN_CD = " + UserDivCdConstants.REGULATION_TERMINAL_USER + ") ");

        } else {
            sb.append("A_USERKBN_CD = " + param.getUserKbnCd());
        }

        return sb.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param ibo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject ibo) throws SQLException {

        PublishingConnectReqBO param = (PublishingConnectReqBO)ibo;

        int index = 1;
        ps.setString(index++, param.getTermId());

        return ps;
    }
}

/*
 * $Log: DeleteUserDAO.java,v $
 * Revision 1.6  2017/06/28 01:02:13  t.tagashira
 * 製造レビュー＿コメント票（様式）V4 - DBLinkを2つにする対応.xls No19-20の対応
 *
 */