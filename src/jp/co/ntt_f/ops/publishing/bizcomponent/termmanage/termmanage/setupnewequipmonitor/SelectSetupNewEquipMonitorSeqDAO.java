package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupnewequipmonitor;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0312PT2 修正開始
//import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.util.db.AbstractDisableStatementCacheSelectDAO;
//CWIII-0657 行修正
//import jp.co.ntt_f.ops.publishing.common.services.db.AbstractDblinkSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractDblinkSelectDAO;
//CWK2-0312PT2 修正終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] シーケンスのNEXTVALを取得するDAOクラスです。</p>
 * <p>[詳 細] 特にありません。
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/7/13 CWK2-0312PT2 対応。<br>
 *            2017/06/23 III-V1-5-1 変更<br>
 *            2017/01/23 CWIII-0657 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 後藤 正樹
 * @author 2006/7/13 戸谷 孝太郎 CWK2-0312PT2 バグ修正
 * @author 2017/06/23 田頭 翼 III-V1-5-1 変更
 * @author 2017/01/23 飯島 健一 CWIII-0657 変更
 * @see AbstractDblinkSelectDAO
 */
//CWK2-0312PT2 修正開始
//public final class SelectSetupNewEquipMonitorSeqDAO extends AbstractSelectDAO {
// III-V1-5-1 修正行
//public final class SelectSetupNewEquipMonitorSeqDAO extends AbstractDisableStatementCacheSelectDAO {
public final class SelectSetupNewEquipMonitorSeqDAO extends AbstractDblinkSelectDAO {
//CWK2-0312PT2 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_SETUP_NEW_EQUIP_MONITOR_SEQ";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "SelectSetupNewEquipMonitorSeqDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectSetupNewEquipMonitorSeqDAO.class);

    /**
     * 激甚判定フラグです。(シーケンスの取得先を判別するために使用します)
     */
    private boolean svreFlg = false;

    /**
     * 取得するシーケンス名です。
     */
    private String seqName = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     * @param seqName 取得するシーケンス名
     * @param svreFlg 激甚判定フラグ(true:激甚 false:通常)
     */
    public SelectSetupNewEquipMonitorSeqDAO(String userId, String seqName, boolean svreFlg) {
        super(FUNCTION_NAME, userId);
        this.seqName = seqName;
        this.svreFlg = svreFlg;
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        StringBuffer sb = new StringBuffer();
        sb.append("SELECT ");
        sb.append(HINT);
        sb.append(seqName); //シーケンス.NEXTVAL
        sb.append(".NEXTVAL");
        if (!svreFlg) {
            // III-V1-5-1 修正行
            //sb.append("@" + getDBLinkName() + " NEXTVAL "); //DBリンク名
            sb.append(getDblinkName() + " NEXTVAL "); //DBリンク名
        } else {
            sb.append("  NEXTVAL ");
        }
        sb.append("FROM    DUAL             ");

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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject ibo) throws SQLException {
        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List list = new ArrayList();

        while (rs.next()) {
            list.add(rs.getString("NEXTVAL"));
        }

        return list;
    }

    // III-V1-5-1 削除開始
    ///**
    // * <p>[概 要] DBLink名を取得します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return DBLink名
    // */
    //private String getDBLinkName() {
    //    DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
    //    String dblinkName = dscProxy.getEastAndWestDbLinkName();
    //
    //    return dblinkName;
    //}
    // III-V1-5-1 削除終了
}

/*
 * $Log$
 */