package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.EngStrgbatInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
//CWK2-0120PT2 修正開始
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
//CWK2-0120PT2 修正終了

/**
 * <p>[概 要] 自OPC設備運転情報情報を検索するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2, Oracle JDBC Driver 23.8.0</p>
 * <p>[履 歴] 2005/12/6 CWK2-0274PT 対応。
 *            2005/12/13 CWK2-0290PT 対応。
 *            2006/6/6 CWK2-0120PT2 対応。
 *            2026/2/9  IV-V1-2-3 変更</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 笹本 雅也
 * @author 2006/6/6 戸谷 孝太郎 CWK2-0120PT2 バグ修正
 * @author 2026/2/9 石井 大樹 IV-V1-2-3 変更
 * @see AbstractSelectDAO
 */
public final class SelectPrimeUntenTmDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectPrimeUntenTmDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ログに出力する実行機能名です。
     */
    private static final String FUNCTION_NAME = "自OPC設備運転情報検索処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("RULE INDEX(SOTI E_SOTI_N1)", "SelectPrimeUntenTmDAO");

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SelectPrimeUntenTmDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SelectPrimeUntenTmDAO(String newUserId) {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ibo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject ibo) {

        EngStrgbatInfoCollectBO bo = (EngStrgbatInfoCollectBO)ibo;

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(HINT + " ");
        sb.append("UNTEN.A_SOTI_ID, ");
        sb.append("SOTI.A_SISNKAI_CD, ");
        sb.append("SOTI.A_SINSETU_FLG, ");
        sb.append("SISNKAI.A_GYK_FLG, ");
        // IV-V1-2-3 追加開始
        sb.append("SISNKAI.A_SISNKAI_NM, ");
        // IV-V1-2-3 追加終了
        sb.append("UNTEN.A_ENGBATSBT_CD, ");
        sb.append("UNTEN.A_SOUCHI_COND, ");
        sb.append("UNTEN.A_UNTEN_DT, ");
        sb.append("UNTEN.A_UNTEN_IM_TM ");

        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_UNTEN_TM UNTEN, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_SOTI SOTI, ");
        sb.append("E_SISNKAI SISNKAI ");

        sb.append("WHERE ");
        sb.append("UNTEN.A_BILL_ID = ? AND ");
        sb.append("UNTEN.A_SOTI_ID = SOTI.A_SOTI_ID AND ");
        sb.append("SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("SOTI.A_SISNKAI_CD = SISNKAI.A_SISNKAI_CD AND ");
        sb.append("SISNKAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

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

        EngStrgbatInfoCollectBO bo = (EngStrgbatInfoCollectBO)ibo;

        int index = 1;
        ps.setString(index++, bo.getBillId());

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
        //CWK2-0120PT2 修正開始
        ResultSetWrap rsWrap = new ResultSetWrap(rs);
        //CWK2-0120PT2 修正終了

        while (rs.next()) {

            EngStrgbatInfoBO row = new EngStrgbatInfoBO();

            row.setSotiId(rs.getString("A_SOTI_ID"));
            row.setSSisnkaiCd(rs.getInt("A_SISNKAI_CD"));
            row.setSinsetuFlg(rs.getInt("A_SINSETU_FLG"));
            row.setGykFlg(rs.getInt("A_GYK_FLG"));
            row.setEngbatsbtCd(rs.getString("A_ENGBATSBT_CD"));
            row.setSouchiCond(rs.getInt("A_SOUCHI_COND"));
            row.setUntenDt(rs.getTimestamp("A_UNTEN_DT"));
            //CWK2-0120PT2 修正開始
            //row.setUntenImTm(rs.getInt("A_UNTEN_IM_TM"));
            row.setUntenImTm(rsWrap.getIntNull("A_UNTEN_IM_TM"));
            //CWK2-0120PT2 修正終了
            //IV-V1-2-3 追加開始
            row.setSisnkaiNm(rs.getString("A_SISNKAI_NM"));
            //IV-V1-2-3 追加終了

            if (MHH.isDebug()) {
                //CWK2-0120PT2 修正開始
//                MHH.debug("A_SOTI_ID = " + rs.getString("A_SOTI_ID")
//                + ", A_SISNKAI_CD = " + rs.getInt("A_SISNKAI_CD")
//                + ", A_SINSETU_FLG = " + rs.getInt("A_SINSETU_FLG")
//                + ", A_GYK_FLG = " + rs.getInt("A_GYK_FLG")
//                + ", A_ENGBATSBT_CD = " + rs.getString("A_ENGBATSBT_CD")
//                + ", A_SOUCHI_COND = " + rs.getInt("A_SOUCHI_COND")
//                + ", A_UNTEN_DT = " + rs.getTimestamp("A_UNTEN_DT")
//                + ", A_UNTEN_IM_TM = " + rs.getInt("A_UNTEN_IM_TM")
                MHH.debug(row.toString());
                //CWK2-0120PT2 修正終了
            }

            list.add(row);
        }

        return list;
    }
}

/*
 * $Log: SelectPrimeUntenTmDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */