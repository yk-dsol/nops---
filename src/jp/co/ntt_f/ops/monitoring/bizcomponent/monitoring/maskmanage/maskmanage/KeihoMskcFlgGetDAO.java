package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSistCd;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 発生中警報Eから警報マスク中フラグを取得するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class KeihoMskcFlgGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KeihoMskcFlgGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報マスク中フラグ取得クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "KeihoMskcFlgGetDAO");

    /**
     * 検索用のSQL文です。
     */
    private StringBuffer selectSQL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public KeihoMskcFlgGetDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public KeihoMskcFlgGetDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }

    /**
     * <p>[概 要] 実行するSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        // BOから警報識別詳細CDを取得します。
        AbstractEditAlarmInfoGroup param = (AbstractEditAlarmInfoGroup)bo;
        KeihoSistCd keihoSist = param.getAlarmInfoGroup().getKeihoSistCd();

        selectSQL = new StringBuffer();
        selectSQL.append("SELECT ").append(HINT);
        selectSQL.append(      " A_KEIHO_MSKC_FLG");
        selectSQL.append( " FROM E_KEIHO");
        selectSQL.append(" WHERE A_SOTI_ID = ?");             // 1 監視装置ID
        selectSQL.append(  " AND A_KEIHOUSBT_CD = ?");        // 2 警報種別CD
        selectSQL.append(  " AND A_KEIHOU_CD = ?");           // 3 警報内容CD
        selectSQL.append(  " AND A_KEIHO_SIBT_CD = ?");       // 4 警報識別CD

        if (keihoSist.isNull()) {
            selectSQL.append(" AND A_KEIHO_SIST_CD IS NULL"); //   警報識別詳細CD
        } else {
            selectSQL.append(" AND A_KEIHO_SIST_CD = ?");     // 5 警報識別詳細CD
        }

        return selectSQL.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(
            PreparedStatement ps,
            IBusinessObject bo
    ) throws SQLException {

        // 受け取るのは警報情報です。
        AbstractAlarmInfoGroup param
            = ((AbstractEditAlarmInfoGroup)bo).getAlarmInfoGroup();
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        psWrap.setString(1, param.getSotiId().getValue());        // 1 監視装置ID
        psWrap.setIntNull(2, param.getKeihouSbtCd().getValue());  // 2 警報種別CD
        psWrap.setIntNull(3, param.getKeihouCd().getValue());     // 3 警報内容CD
        psWrap.setIntNull(4, param.getKeihoSibtCd().getValue());  // 4 警報識別CD

        if (!param.getKeihoSistCd().isNull()) {
            psWrap.setIntNull(5, param.getKeihoSistCd().getValue());  // 5 警報識別詳細CD
        }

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
        ResultSetWrap rsWrap = new ResultSetWrap(rs);

        while (rsWrap.next()) {

            list.add(rsWrap.getIntegerClass("A_KEIHO_MSKC_FLG"));
        }

        return list;
    }

}

/*
 * $Log: KeihoMskcFlgGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
