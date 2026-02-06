package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 自OPC内多発警報(発生)設定検索クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2005/11/30 CWK2-0180PT 対応。
 *            2005/12/13 CWK2-0290PT 対応。
 *            2006/07/06 CWK2-0313PT2 対応。
 *            2017/12/26 CWIII-0561SI 修正</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 笹本 雅也
 * @author 2006/07/06 上間 祐芳 CWK2-0313PT2 バグ修正
 * @author 2017/12/26 田頭 翼 CWIII-0561SI 修正
 * @see AbstractSelectDAO
 */
public final class SelectChatteringPrimeOpcGenDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectChatteringPrimeOpcGenDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ログに出力する実行機能名です。
     */
    private static final String FUNCTION_NAME = "自OPC内多発警報(発生)設定検索";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SelectChatteringPrimeOpcGenDAO");

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SelectChatteringPrimeOpcGenDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SelectChatteringPrimeOpcGenDAO(String newUserId) {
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

        InitialLoadingBO bo = (InitialLoadingBO)ibo;

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(HINT + " ");
        sb.append("KEIHOR.A_KEIHO_ID, ");
        sb.append("KEIHOR.A_GEN_ID, ");
        sb.append("KEIHOR.A_RECV_ID, ");
        sb.append("KEIHOR.A_KHAFU_DT, ");
        sb.append("KEIHOR.A_HE_HU_FLG, ");
        sb.append("KEIHOR.A_MB_FLG, ");
        sb.append("KEIHOR.A_SITEN_CD, ");
        sb.append("KEIHOR.A_EIGYO_CD, ");
        sb.append("KEIHOR.A_SC_CD, ");
        sb.append("KEIHOR.A_BILL_ID, ");
        sb.append("KEIHOR.A_SOTI_ID, ");
        sb.append("SOTI.A_SOT_NM1, ");
        sb.append("SOTI.A_SOT_NM2, ");
        sb.append("KEIHOR.A_SISNKAI_SO_CD, ");
        sb.append("KAI.A_SISNKAI_NM, ");
        sb.append("KEIHOR.A_SISNJGSH_CD, ");
        sb.append("JGSH.A_SISNJGSH_NM, ");
        sb.append("SOTI.A_KIKI_CD, ");
        sb.append("KEIHOR.A_RESIKEN_FLG, ");
        sb.append("KEIHOR.A_FLOOR_CD, ");
        sb.append("KEIHOR.A_FLOOR_NM, ");
        sb.append("SOTI.A_SOTI_IF_CD, ");
        sb.append("SOTI.A_GOKI, ");
        sb.append("KEIHOR.A_UNIT_SU, ");
        sb.append("KEIHOR.A_KEIHODT_SBT, ");
        sb.append("KEIHOR.A_KEIHO_SIBT_CD, ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD, ");
        sb.append("KEIHOR.A_KEIHOUSBT_CD, ");
        sb.append("KEIHOR.A_KEIHOUSBT_NM, ");
        sb.append("KEIHOR.A_KYOYU_FLG, ");
        sb.append("KEIHOR.A_KEIHOU_CD, ");
        sb.append("KEIHOR.A_KEIHOU_NM, ");
        sb.append("KEIHOR.A_TAIOUBUNRUI_CD, ");
        sb.append("KEIHOR.A_TAIOUBUNRUI_NM, ");
        sb.append("KEIHOR.A_TAIOCYU_FLG, ");
        sb.append("KEIHOR.A_SIKEN_FLG, ");
        sb.append("KEIHOR.A_SINSETU_FLG, ");
        sb.append("KEIHOR.A_KEIHO_MSKC_FLG, ");
        sb.append("KEIHOR.A_TIDENMSKC_FLG, ");
        sb.append("KEIHOR.A_ENSIKEN_FLG, ");
        sb.append("KEIHOR.A_TUSHINC_FLG, ");
        sb.append("KEIHOR.A_HOUDEN_FLG, ");
        sb.append("KAI.A_GYK_FLG, ");
        sb.append("KEIHOR.A_TIKITANSISBT_CD, ");
        sb.append("KEIHOR.A_KEISOKU_GID, ");
        sb.append("KEIHOR.A_SHINDAN_G, ");
        sb.append("KEIHOR.A_YOKUKAISBT_CD ");

        sb.append("FROM ");
        // CWIII-0561 追加行
        sb.append(bo.getUseSchemaName());
        sb.append("E_CHATTERING CHATTERING, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHOR KEIHOR, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_SOTI SOTI, ");
        sb.append("E_SISNKAI KAI, ");
        sb.append("E_SISNJGSH JGSH ");

        sb.append("WHERE ");
        sb.append("CHATTERING.A_TERM_ID = ? AND ");
        sb.append("CHATTERING.A_GEN_ID = KEIHOR.A_KEIHO_ID AND ");
        sb.append("KEIHOR.A_SOTI_ID = SOTI.A_SOTI_ID AND ");
        sb.append("SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("KEIHOR.A_SISNKAI_SO_CD = KAI.A_SISNKAI_CD AND ");
        sb.append("KAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("KEIHOR.A_SISNJGSH_CD = JGSH.A_SISNJGSH_CD AND ");
        sb.append("JGSH.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

        sb.append("UNION ALL ");

        sb.append("SELECT ");
        sb.append("KEIHOR.A_KEIHO_ID, ");
        sb.append("KEIHOR.A_GEN_ID, ");
        sb.append("KEIHOR.A_RECV_ID, ");
        sb.append("KEIHOR.A_KHAFU_DT, ");
        sb.append("KEIHOR.A_HE_HU_FLG, ");
        sb.append("KEIHOR.A_MB_FLG, ");
        sb.append("KEIHOR.A_SITEN_CD, ");
        sb.append("KEIHOR.A_EIGYO_CD, ");
        sb.append("KEIHOR.A_SC_CD, ");
        sb.append("KEIHOR.A_BILL_ID, ");
        sb.append("KEIHOR.A_SOTI_ID, ");
        sb.append("KANNIRE.A_KANNIRE_CNM A_SOT_NM1, ");
        sb.append("KANNIRE.A_KANNIRE_KNM A_SOT_NM2, ");
        sb.append("KEIHOR.A_SISNKAI_SO_CD, ");
        sb.append("KAI.A_SISNKAI_NM, ");
        sb.append("KEIHOR.A_SISNJGSH_CD, ");
        sb.append("JGSH.A_SISNJGSH_NM, ");
        sb.append("KANNIRE.A_KIKI_CD, ");
        sb.append("KEIHOR.A_RESIKEN_FLG, ");
        sb.append("KEIHOR.A_FLOOR_CD, ");
        sb.append("KEIHOR.A_FLOOR_NM, ");
        sb.append(SotiIfCdConstants.METALLIC + " A_SOTI_IF_CD, ");
        sb.append("KANNIRE.A_GOKI, ");
        sb.append("KEIHOR.A_UNIT_SU, ");
        sb.append("KEIHOR.A_KEIHODT_SBT, ");
        sb.append("KEIHOR.A_KEIHO_SIBT_CD, ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD, ");
        sb.append("KEIHOR.A_KEIHOUSBT_CD, ");
        sb.append("KEIHOR.A_KEIHOUSBT_NM, ");
        sb.append("KEIHOR.A_KYOYU_FLG, ");
        sb.append("KEIHOR.A_KEIHOU_CD, ");
        sb.append("KEIHOR.A_KEIHOU_NM, ");
        sb.append("KEIHOR.A_TAIOUBUNRUI_CD, ");
        sb.append("KEIHOR.A_TAIOUBUNRUI_NM, ");
        sb.append("KEIHOR.A_TAIOCYU_FLG, ");
        sb.append("KEIHOR.A_SIKEN_FLG, ");
        sb.append("KEIHOR.A_SINSETU_FLG, ");
        sb.append("KEIHOR.A_KEIHO_MSKC_FLG, ");
        sb.append("KEIHOR.A_TIDENMSKC_FLG, ");
        sb.append("KEIHOR.A_ENSIKEN_FLG, ");
        sb.append("KEIHOR.A_TUSHINC_FLG, ");
        sb.append("KEIHOR.A_HOUDEN_FLG, ");
        sb.append("KAI.A_GYK_FLG, ");
        sb.append("KEIHOR.A_TIKITANSISBT_CD, ");
        sb.append("KEIHOR.A_KEISOKU_GID, ");
        sb.append("KEIHOR.A_SHINDAN_G, ");
        sb.append("KEIHOR.A_YOKUKAISBT_CD ");

        sb.append("FROM ");
        // CWIII-0561 追加行
        sb.append(bo.getUseSchemaName());
        sb.append("E_CHATTERING CHATTERING, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHOR KEIHOR, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KANNIRE KANNIRE, ");
        sb.append("E_SISNKAI KAI, ");
        sb.append("E_SISNJGSH JGSH ");

        sb.append("WHERE ");
        sb.append("CHATTERING.A_TERM_ID = ? AND ");
        sb.append("CHATTERING.A_GEN_ID = KEIHOR.A_KEIHO_ID AND ");
        sb.append("KEIHOR.A_SOTI_ID = KANNIRE.A_KANNIRE_ID AND ");
        sb.append("KANNIRE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("KEIHOR.A_SISNKAI_SO_CD = KAI.A_SISNKAI_CD AND ");
        sb.append("KAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " AND ");
        sb.append("KEIHOR.A_SISNJGSH_CD = JGSH.A_SISNJGSH_CD AND ");
        sb.append("JGSH.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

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

        InitialLoadingBO bo = (InitialLoadingBO)ibo;

        int index = 1;
        ps.setString(index++, bo.getTermId());
        ps.setString(index++, bo.getTermId());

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

        while (rs.next()) {

            AlarmHistoryBO row = new AlarmHistoryBO();

            row.setKeihoId(rs.getLong("A_KEIHO_ID"));
            row.setGenId(rs.getLong("A_GEN_ID"));
            row.setRecvId(rs.getLong("A_RECV_ID"));
            row.setKhafuDt(rs.getTimestamp("A_KHAFU_DT"));
            row.setHeHuFlg(rs.getInt("A_HE_HU_FLG"));
            row.setMbFlg(rs.getInt("A_MB_FLG"));
            row.setSitenCd(rs.getInt("A_SITEN_CD"));
            row.setEigyoCd(rs.getInt("A_EIGYO_CD"));
            row.setScCd(rs.getInt("A_SC_CD"));
            row.setBillId(rs.getString("A_BILL_ID"));
            row.setSotiId(rs.getString("A_SOTI_ID"));
            row.setSotNm1(rs.getString("A_SOT_NM1"));
            row.setSotNm2(rs.getString("A_SOT_NM2"));
            row.setSSisnkaiCd(rs.getInt("A_SISNKAI_SO_CD"));
            row.setSSisnkaiNm(rs.getString("A_SISNKAI_NM"));
            row.setSisnjgshCd(rs.getInt("A_SISNJGSH_CD"));
            row.setSisnjgshNm(rs.getString("A_SISNJGSH_NM"));
            row.setKikiCd(rs.getLong("A_KIKI_CD"));
            row.setResikenFlg(rs.getInt("A_RESIKEN_FLG"));
            row.setFloorCd(rs.getInt("A_FLOOR_CD"));
            row.setFloorNm(rs.getString("A_FLOOR_NM"));
            row.setSotiIfCd(rs.getInt("A_SOTI_IF_CD"));
            row.setGoki(rs.getInt("A_GOKI"));
            row.setUnitSu(rsWrap.getIntNull("A_UNIT_SU"));
            row.setKeihodtSbt(rs.getInt("A_KEIHODT_SBT"));
            row.setKeihoSibtCd(rs.getInt("A_KEIHO_SIBT_CD"));
            row.setKeihoSistCd(rs.getInt("A_KEIHO_SIST_CD"));
            row.setKeihousbtCd(rs.getInt("A_KEIHOUSBT_CD"));
            row.setKeihousbtNm(rs.getString("A_KEIHOUSBT_NM"));
            row.setKyoyuFlg(rs.getInt("A_KYOYU_FLG"));
            row.setKeihouCd(rs.getInt("A_KEIHOU_CD"));
            row.setKeihouNm(rs.getString("A_KEIHOU_NM"));
            //CWK2-0313PT2 修正開始
//            row.setTaioubunruiCd(rs.getInt("A_TAIOUBUNRUI_CD"));
            row.setTaioubunruiCd(rsWrap.getIntNull("A_TAIOUBUNRUI_CD"));
            //CWK2-0313PT2 修正終了
            row.setTaioubunruiNm(rs.getString("A_TAIOUBUNRUI_NM"));
            row.setTaiocyuFlg(rs.getInt("A_TAIOCYU_FLG"));
            row.setSikenFlg(rs.getInt("A_SIKEN_FLG"));
            row.setSinsetuFlg(rs.getInt("A_SINSETU_FLG"));
            row.setKeihoMskcFlg(rs.getInt("A_KEIHO_MSKC_FLG"));
            row.setTidenmskcFlg(rs.getInt("A_TIDENMSKC_FLG"));
            row.setEnsikenFlg(rs.getInt("A_ENSIKEN_FLG"));
            row.setTushincFlg(rs.getInt("A_TUSHINC_FLG"));
            row.setHoudenFlg(rs.getInt("A_HOUDEN_FLG"));
            row.setGykFlg(rs.getInt("A_GYK_FLG"));
            row.setTikitansisbtCd(rs.getInt("A_TIKITANSISBT_CD"));
            row.setKeisokuGid(rs.getLong("A_KEISOKU_GID"));
            row.setShindanG(rs.getString("A_SHINDAN_G"));
            row.setYokukaisbtCd(rs.getInt("A_YOKUKAISBT_CD"));

            if (MHH.isDebug()) {
                MHH.debug(row.toString());
            }

            list.add(row);
        }

        return list;
    }
}

/*
 * $Log: SelectChatteringPrimeOpcGenDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */