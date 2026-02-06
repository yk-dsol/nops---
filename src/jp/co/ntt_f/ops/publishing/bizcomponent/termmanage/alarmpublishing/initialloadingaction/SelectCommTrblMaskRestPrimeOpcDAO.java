package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;

/**
 * <p>[概 要] 自OPC内の警報履歴から通信異常マスク警報(復旧)を取得するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2005/12/6 CWK2-0269PT 対応。
 *            2005/12/13 CWK2-0290PT 対応。
 *            2005/12/26 CWK2-0406PT 対応。
 *            2006/07/06 CWK2-0313PT2 対応。
 *            2006/07/06 CWK2-0048S後 対応。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 笹本 雅也
 * @author 2006/07/06 上間 祐芳 CWK2-0313PT2 バグ修正
 * @author 2007/01/16 上間 祐芳 CWK2-0048S後 抽出項目追加
 * @see AbstractSelectDAO
 */
public final class SelectCommTrblMaskRestPrimeOpcDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectCommTrblMaskRestPrimeOpcDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ログに出力する実行機能名です。
     */
    private static final String FUNCTION_NAME = "自OPC内履歴通信異常マスク警報(復旧)検索処理";

    /**
     * 監視装置検索部のヒント句です。
     */
    private static final String SOTI_HINT =
        DBUtil.createSelHint("INDEX(KEIHOR E_KEIHOR_N9) INDEX(SOTI E_SOTI_P) INDEX(JGSH E_SISNJGSH_P) "
              + "INDEX(KAI E_SISNKAI_P) USE_NL(KEIHOR,SOTI,KAI,JGSH)", "SelectCommTrblMaskRestPrimeOpcDAO");

    /**
     * 情報転送装置検索部のヒント句です。
     */
    private static final String XFER_HINT =
        DBUtil.createSelHint("INDEX(KEIHOR E_KEIHOR_N9) INDEX(XFER E_XFER_P) INDEX(JGSH E_SISNJGSH_P) "
              + "INDEX(KAI E_SISNKAI_P) USE_NL(KEIHOR,XFER,KAI,JGSH)", "SelectCommTrblMaskRestPrimeOpcDAO");

    /**
     * 情報転送装置ユニット検索部のヒント句です。
     */
    private static final String XFERUNIT_HINT =
        DBUtil.createSelHint("INDEX(KEIHOR E_KEIHOR_N9) INDEX(XFERUNIT E_XFERUNIT_P) INDEX(JGSH E_SISNJGSH_P) "
              + "INDEX(KAI E_SISNKAI_P) USE_NL(KEIHOR,XFERUNIT,KAI,JGSH)", "SelectCommTrblMaskRestPrimeOpcDAO");

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SelectCommTrblMaskRestPrimeOpcDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SelectCommTrblMaskRestPrimeOpcDAO(String newUserId) {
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

        PublisherParameterBO bo = (PublisherParameterBO)ibo;

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(SOTI_HINT + " ");
        sb.append("KEIHOR.A_KEIHO_ID, ");
        sb.append("KEIHOR.A_KHAFU_DT, ");
        sb.append("KEIHOR.A_HE_HU_FLG, ");
        sb.append("KEIHOR.A_MB_FLG, ");
        sb.append("KEIHOR.A_SOTI_ID, ");
        sb.append("SOTI.A_SOT_NM1 A_SOT_NM1, ");
        sb.append("SOTI.A_SOT_NM2 A_SOT_NM2, ");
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
        //CWK2-0048S後 修正開始
//        sb.append("KEIHOR.A_YOKUKAISBT_CD ");
        sb.append("KEIHOR.A_YOKUKAISBT_CD, ");
        sb.append("KEIHOR.A_GEN_ID, ");
        sb.append("KEIHOR.A_SITEN_CD, ");
        sb.append("KEIHOR.A_SITEN_RID, ");
        sb.append("KEIHOR.A_EIGYO_CD, ");
        sb.append("KEIHOR.A_EIGYO_RID, ");
        sb.append("KEIHOR.A_SC_CD, ");
        sb.append("KEIHOR.A_SC_RID, ");
        sb.append("KEIHOR.A_BILL_ID, ");
        sb.append("KEIHOR.A_BILL_RID, ");
        sb.append("KEIHOR.A_KSOUCHI_RID, ");
        sb.append("KEIHOR.A_SISNKAI_BK_RID, ");
        sb.append("KEIHOR.A_SISNKAI_SO_RID, ");
        sb.append("KEIHOR.A_SISNJGSH_RID, ");
        sb.append("KEIHOR.A_BKEI_FLG, ");
        sb.append("KEIHOR.A_MIKAKU_FLG ");
        //CWK2-0048S後 修正終了

        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHOR KEIHOR, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_SOTI SOTI, ");
        sb.append("E_SISNKAI KAI, ");
        sb.append("E_SISNJGSH JGSH ");

        sb.append("WHERE ");
        sb.append("KEIHOR.A_BILL_ID = ? AND ");
        sb.append("KEIHOR.A_MIKAKU_FLG = " + MikakuFlgConstants.NOT_CONFIRMED + " AND ");
        sb.append("KEIHOR.A_HE_HU_FLG = " + HeHuFlgConstants.RESTORATION + " AND ");
        sb.append("KEIHOR.A_GEN_ID IS NULL AND ");
        sb.append("((A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.CHANGE_GROUND + " AND ");
        sb.append("(A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MLU_COMM_ERROR + " OR ");
        sb.append("A_KEIHO_SIST_CD = " + KeihoSistCdConstants.SOTI_COMM_ERROR + ")) OR ");
        sb.append("(A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        sb.append("A_KEIHO_SIST_CD = " + KeihoSistCdConstants.SNMP_COMM_ERROR + ")) AND ");
        sb.append("KEIHOR.A_KSOUCHI_RID = SOTI.A_KSOUCHI_RID AND ");
        sb.append("KEIHOR.A_SISNKAI_SO_RID = KAI.A_SISNKAI_RID AND ");
        sb.append("KEIHOR.A_SISNJGSH_RID = JGSH.A_SISNJGSH_RID ");

        sb.append("UNION ALL ");

        sb.append("SELECT ");
        sb.append(XFER_HINT + " ");
        sb.append("KEIHOR.A_KEIHO_ID, ");
        sb.append("KEIHOR.A_KHAFU_DT, ");
        sb.append("KEIHOR.A_HE_HU_FLG, ");
        sb.append("KEIHOR.A_MB_FLG, ");
        sb.append("KEIHOR.A_SOTI_ID, ");
        sb.append("XFER.A_XFER_CNM A_SOT_NM1, ");
        sb.append("XFER.A_XFER_KNM A_SOT_NM2, ");
        sb.append("KEIHOR.A_SISNKAI_SO_CD, ");
        sb.append("KAI.A_SISNKAI_NM, ");
        sb.append("KEIHOR.A_SISNJGSH_CD, ");
        sb.append("JGSH.A_SISNJGSH_NM, ");
        sb.append("XFER.A_KIKI_CD, ");
        sb.append("KEIHOR.A_RESIKEN_FLG, ");
        sb.append("KEIHOR.A_FLOOR_CD, ");
        sb.append("KEIHOR.A_FLOOR_NM, ");
        sb.append(SotiIfCdConstants.METALLIC + " A_SOTI_IF_CD, ");
        sb.append("XFER.A_GOKI, ");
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
        //CWK2-0048S後 修正開始
//        sb.append("KEIHOR.A_YOKUKAISBT_CD ");
        sb.append("KEIHOR.A_YOKUKAISBT_CD, ");
        sb.append("KEIHOR.A_GEN_ID, ");
        sb.append("KEIHOR.A_SITEN_CD, ");
        sb.append("KEIHOR.A_SITEN_RID, ");
        sb.append("KEIHOR.A_EIGYO_CD, ");
        sb.append("KEIHOR.A_EIGYO_RID, ");
        sb.append("KEIHOR.A_SC_CD, ");
        sb.append("KEIHOR.A_SC_RID, ");
        sb.append("KEIHOR.A_BILL_ID, ");
        sb.append("KEIHOR.A_BILL_RID, ");
        sb.append("KEIHOR.A_KSOUCHI_RID, ");
        sb.append("KEIHOR.A_SISNKAI_BK_RID, ");
        sb.append("KEIHOR.A_SISNKAI_SO_RID, ");
        sb.append("KEIHOR.A_SISNJGSH_RID, ");
        sb.append("KEIHOR.A_BKEI_FLG, ");
        sb.append("KEIHOR.A_MIKAKU_FLG ");
        //CWK2-0048S後 修正終了

        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHOR KEIHOR, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_XFER XFER, ");
        sb.append("E_SISNKAI KAI, ");
        sb.append("E_SISNJGSH JGSH ");

        sb.append("WHERE ");
        sb.append("KEIHOR.A_BILL_ID = ? AND ");
        sb.append("KEIHOR.A_MIKAKU_FLG = " + MikakuFlgConstants.NOT_CONFIRMED + " AND ");
        sb.append("KEIHOR.A_HE_HU_FLG = " + HeHuFlgConstants.RESTORATION + " AND ");
        sb.append("KEIHOR.A_GEN_ID IS NULL AND ");
        sb.append("KEIHOR.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.RE_COMM_ERROR + " AND ");
        sb.append("KEIHOR.A_KSOUCHI_RID = XFER.A_XFER_RID AND ");
        sb.append("KEIHOR.A_SISNKAI_SO_RID = KAI.A_SISNKAI_RID AND ");
        sb.append("KEIHOR.A_SISNJGSH_RID = JGSH.A_SISNJGSH_RID ");

        sb.append("UNION ALL ");

        sb.append("SELECT ");
        sb.append(XFERUNIT_HINT + " ");
        sb.append("KEIHOR.A_KEIHO_ID, ");
        sb.append("KEIHOR.A_KHAFU_DT, ");
        sb.append("KEIHOR.A_HE_HU_FLG, ");
        sb.append("KEIHOR.A_MB_FLG, ");
        sb.append("KEIHOR.A_SOTI_ID, ");
        sb.append("XFERUNIT.A_XFERUNIT_CNM A_SOT_NM1, ");
        sb.append("XFERUNIT.A_XFERUNIT_KNM A_SOT_NM2, ");
        sb.append("KEIHOR.A_SISNKAI_SO_CD, ");
        sb.append("KAI.A_SISNKAI_NM, ");
        sb.append("KEIHOR.A_SISNJGSH_CD, ");
        sb.append("JGSH.A_SISNJGSH_NM, ");
        sb.append("XFERUNIT.A_KIKI_CD, ");
        sb.append("KEIHOR.A_RESIKEN_FLG, ");
        sb.append("KEIHOR.A_FLOOR_CD, ");
        sb.append("KEIHOR.A_FLOOR_NM, ");
        sb.append(SotiIfCdConstants.METALLIC + " A_SOTI_IF_CD, ");
        sb.append("XFERUNIT.A_GOKI, ");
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
        //CWK2-0048S後 修正開始
//        sb.append("KEIHOR.A_YOKUKAISBT_CD ");
        sb.append("KEIHOR.A_YOKUKAISBT_CD, ");
        sb.append("KEIHOR.A_GEN_ID, ");
        sb.append("KEIHOR.A_SITEN_CD, ");
        sb.append("KEIHOR.A_SITEN_RID, ");
        sb.append("KEIHOR.A_EIGYO_CD, ");
        sb.append("KEIHOR.A_EIGYO_RID, ");
        sb.append("KEIHOR.A_SC_CD, ");
        sb.append("KEIHOR.A_SC_RID, ");
        sb.append("KEIHOR.A_BILL_ID, ");
        sb.append("KEIHOR.A_BILL_RID, ");
        sb.append("KEIHOR.A_KSOUCHI_RID, ");
        sb.append("KEIHOR.A_SISNKAI_BK_RID, ");
        sb.append("KEIHOR.A_SISNKAI_SO_RID, ");
        sb.append("KEIHOR.A_SISNJGSH_RID, ");
        sb.append("KEIHOR.A_BKEI_FLG, ");
        sb.append("KEIHOR.A_MIKAKU_FLG ");
        //CWK2-0048S後 修正終了

        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KEIHOR KEIHOR, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_XFERUNIT XFERUNIT, ");
        sb.append("E_SISNKAI KAI, ");
        sb.append("E_SISNJGSH JGSH ");

        sb.append("WHERE ");
        sb.append("KEIHOR.A_BILL_ID = ? AND ");
        sb.append("KEIHOR.A_MIKAKU_FLG = " + MikakuFlgConstants.NOT_CONFIRMED + " AND ");
        sb.append("KEIHOR.A_HE_HU_FLG = " + HeHuFlgConstants.RESTORATION + " AND ");
        sb.append("KEIHOR.A_GEN_ID IS NULL AND ");
        sb.append("KEIHOR.A_KEIHO_SIBT_CD = " + KeihoSibtCdConstants.COMM_TROUBLE + " AND ");
        sb.append("(KEIHOR.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.SLU_COMM_ERROR + " OR ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.MLU_COMM_ERROR + " OR ");
        sb.append("KEIHOR.A_KEIHO_SIST_CD = " + KeihoSistCdConstants.FU_COMM_ERROR + " ) AND ");
        sb.append("KEIHOR.A_KSOUCHI_RID = XFERUNIT.A_XFERUNIT_RID AND ");
        sb.append("KEIHOR.A_SISNKAI_SO_RID = KAI.A_SISNKAI_RID AND ");
        sb.append("KEIHOR.A_SISNJGSH_RID = JGSH.A_SISNJGSH_RID ");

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

        PublisherParameterBO bo = (PublisherParameterBO)ibo;

        int index = 1;
        ps.setString(index++, bo.getBillId());
        ps.setString(index++, bo.getBillId());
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

        while (rs.next()) {

            AlarmHistoryBO row = new AlarmHistoryBO();
            ResultSetWrap rsWrap = new ResultSetWrap(rs);

            row.setKeihoId(rs.getLong("A_KEIHO_ID"));
            row.setRecvId(rs.getLong("A_KEIHO_ID"));
            row.setKhafuDt(rs.getTimestamp("A_KHAFU_DT"));
            row.setHeHuFlg(rs.getInt("A_HE_HU_FLG"));
            row.setMbFlg(rs.getInt("A_MB_FLG"));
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
//          row.setTaioubunruiCd(rs.getInt("A_TAIOUBUNRUI_CD"));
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
            //CWK2-0048S後 修正開始
            row.setGenId(rsWrap.getLongNull("A_GEN_ID"));
            row.setSitenCd(rs.getInt("A_SITEN_CD"));
            row.setSitenHistoryId(rs.getLong("A_SITEN_RID"));
            row.setEigyoCd(rs.getInt("A_EIGYO_CD"));
            row.setEigyoHistoryId(rs.getLong("A_EIGYO_RID"));
            row.setScCd(rs.getInt("A_SC_CD"));
            row.setScHistoryId(rs.getLong("A_SC_RID"));
            row.setBillId(rs.getString("A_BILL_ID"));
            row.setBillHistoryId(rs.getLong("A_BILL_RID"));
            row.setSotiHistoryId(rsWrap.getLongNull("A_KSOUCHI_RID"));
            row.setKSisnkaiHistoryId(rsWrap.getLongNull("A_SISNKAI_BK_RID"));
            row.setSSisnkaiHistoryId(rsWrap.getLongNull("A_SISNKAI_SO_RID"));
            row.setSisnjgshHistoryId(rsWrap.getLongNull("A_SISNJGSH_RID"));
            row.setBkeiFlg(rsWrap.getIntNull("A_BKEI_FLG"));
            row.setMikakuFlg(rs.getInt("A_MIKAKU_FLG"));
            //CWK2-0048S後 修正終了

            if (MHH.isDebug()) {
                MHH.debug(row.toString());
            }

            list.add(row);
        }

        return list;
    }
}

/*
 * $Log: SelectCommTrblMaskRestPrimeOpcDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */