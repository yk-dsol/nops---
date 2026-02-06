package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termconnect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
// CWIII-0657 行修正
//import jp.co.ntt_f.ops.publishing.common.services.db.AbstractDblinkSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractDblinkSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] ユーザより、基本監視区域を検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/01/23 CWIII-0657 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 戸谷 孝太郎
 * @author 2017/01/23 飯島 健一 CWIII-0657 変更
 * @see AbstractDblinkSelectDAO
 */
public final class SelectUserDAO extends AbstractDblinkSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ユーザ検索処理";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectUserDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public SelectUserDAO(String newFunctionName, String newUserId) {
         super(newFunctionName, newUserId);
     }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        TerminalBO param = (TerminalBO)bo;

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(DBUtil.createSelHint("", "SelectUserDAO"));

        sb.append("A_SITEN_CD, ");
        sb.append("A_EIGYO_CD, ");
        sb.append("A_SC_CD, ");
        sb.append("A_USER_ID ");

        sb.append("FROM ");
        sb.append("E_USER");

        if (param.getReverseOpcAccessFlg()) {
            sb.append(getDblinkName());
        }

        sb.append(" WHERE ");
        sb.append("A_TERM_ID = ? AND ");
        // 全国端末で接続された場合のみ、検索される為、監視端末、統制端末の対応はしない
        sb.append("A_USERKBN_CD = ? ");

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

        TerminalBO param = (TerminalBO)ibo;

        int index = 1;
        ps.setString(index++, param.getTermId());
        ps.setInt(index++, param.getTermSbt());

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

        ArrayList sitenCd = new ArrayList();
        ArrayList eigyoCd = new ArrayList();
        ArrayList scCd = new ArrayList();
        ArrayList userId = new ArrayList();

        while (rs.next()) {
            sitenCd.add(new Integer(rs.getInt("A_SITEN_CD")));
            eigyoCd.add(new Integer(rs.getInt("A_EIGYO_CD")));
            scCd.add(new Integer(rs.getInt("A_SC_CD")));
            userId.add(rs.getString("A_USER_ID"));

            if (MHH.isDebug()) {
                MHH.debug("A_SITEN_CD = " + rs.getInt("A_SITEN_CD")
                        + ", A_EIGYO_CD = " + rs.getInt("A_EIGYO_CD")
                        + ", A_SC_CD = " + rs.getInt("A_SC_CD")
                        + ", A_USER_ID = " + rs.getString("A_USER_ID"));
            }
        }

        list.add(sitenCd);
        list.add(eigyoCd);
        list.add(scCd);

        return list;
    }
}

/*
 * $Log$
 */