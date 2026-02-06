package jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.GyoukakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdAllValConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.ntt_f.ops.common.constants.SisnkaiSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対象設定用個別確認区域を登録する処理を行います。</p>
 * <p>[詳 細] 全国の場合に、自センタのVIEWより情報を収集し、対象設定用個別確認区域に登録します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 * @see AbstractInsertDAO
 */
public final class InsertSetupAlarmConfirmMesrInfoCustTermBilViewDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InsertSetupAlarmConfirmMesrInfoCustTermBilViewDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "INSERT_SETUP_ALARM_CONFIRM_MESR_INFO_CUST_TERM_BIL_VIEW_DAO";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(InsertSetupAlarmConfirmMesrInfoCustTermBilViewDAO.class);

    /**
     * 参照テーブル数（監視装置、情報転送装置、センタ接続装置、情報転送装置ユニット装置、簡易ＲＥ装置）を表す
     */
    private static final int SOTI_TABLE_NUM = 5;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public InsertSetupAlarmConfirmMesrInfoCustTermBilViewDAO(String newFunctionName, String newUserId) {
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

        MesrTerminalBO param = (MesrTerminalBO)bo;

        StringBuffer sb = new StringBuffer();

        sb.append("INSERT ");
        sb.append(DBUtil.createInsHint("", "InsertSetupAlarmConfirmMesrInfoCustTermBilViewDAO"));

        sb.append("INTO ");
        sb.append("E_TS_KAAREA ");  //対象設定用個別確認区域

        sb.append("SELECT ");
        sb.append(" (A_TS_KAAREA_ID_SEQ.NEXTVAL) ");
        sb.append(",ALLBILL.A_SITEN_CD ");
        sb.append(",ALLBILL.A_EIGYO_CD ");
        sb.append(",ALLBILL.A_SC_CD ");
        sb.append(",ALLBILL.A_BILL_ID ");
        sb.append(",? ");
        sb.append(",? ");
        sb.append(",SYSDATE ");
        sb.append(",? ");
        sb.append("FROM ");
        // ↓ ビル、エリア情報（自センタ、対向センタ含む）
        sb.append("( ");
        // ↓ 対象設定用監視設定 -----------------------------------------------
        sb.append("  SELECT ");
        sb.append("  AREABILL.A_SITEN_CD ");
        sb.append("  ,AREABILL.A_EIGYO_CD ");
        sb.append("  ,AREABILL.A_SC_CD ");
        sb.append("  ,AREABILL.A_BILL_ID ");
        sb.append("  FROM ");
        sb.append("  ( ");
        sb.append("    SELECT ");
        sb.append("    BILL.A_SITEN_CD ");
        sb.append("    ,BILL.A_EIGYO_CD ");
        sb.append("    ,BILL.A_SC_CD ");
        sb.append("    ,BILL.A_BILL_ID ");
        sb.append("    FROM  ");
        sb.append("    ( ");
        sb.append("      SELECT ");
        sb.append("      KOAREA.A_SITEN_CD ");
        sb.append("      ,KOAREA.A_EIGYO_CD ");
        sb.append("      ,KOAREA.A_SC_CD ");
        sb.append("      ,KOAREA.A_BILL_ID ");
        sb.append("      FROM ");
        sb.append("      E_TS_KOAREA KOAREA ");
        sb.append("      WHERE ");
        sb.append("      KOAREA.A_TERM_ID =  ? ");
        sb.append("      AND KOAREA.A_USERKBN_CD = ? ");
        sb.append("      AND ( ");
        sb.append("        EXISTS ( ");
        sb.append("          SELECT ");
        sb.append("          BILL.A_SITEN_CD ");
        sb.append("          ,BILL.A_EIGYO_CD ");
        sb.append("          ,BILL.A_SC_CD ");
        sb.append("          ,BILL.A_BILL_ID ");
        sb.append("          FROM ");
        sb.append("          V_KIKIBILL BILL ");
        // ▼資産管理会社識別がビル資産の場合
        if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_BILL) {
            sb.append("          ,E_TS_KAKU_SISN BILSISN ");
        }
        sb.append("          WHERE ");
        sb.append("          KOAREA.A_SITEN_CD = BILL.A_SITEN_CD ");
        sb.append("          AND KOAREA.A_EIGYO_CD = BILL.A_EIGYO_CD ");
        sb.append("          AND KOAREA.A_SC_CD = BILL.A_SC_CD ");
        sb.append("          AND KOAREA.A_BILL_ID = BILL.A_BILL_ID ");
        sb.append("          AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        // ▼資産管理会社識別がビル資産の場合
        if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_BILL) {
            sb.append("          AND BILSISN.A_TERM_ID =  ? ");
            sb.append("          AND BILSISN.A_USERKBN_CD = ? ");
            sb.append("          AND BILL.A_SISNKAI_CD = BILSISN.A_SISNKAI_CD ");
        // ▼設定状況ＣＤが業拡有の場合
        } else if (param.getSetteiCd() == SetteiCdConstants.EXBIZ_EQUIP_ON) {
            sb.append("          AND BILL.A_GYOUKAKU_FLG = " + GyoukakuFlgConstants.FLAG_ON + " ");
        }

        sb.append("        )    ");
        sb.append("      )    ");
        sb.append("    ) BILL ");
        sb.append("    , E_TS_KAKU_AREA TSAREA ");
        sb.append("    WHERE ");
        sb.append("    ( ");
        sb.append("      TSAREA.A_TERM_ID = ? ");
        sb.append("      AND TSAREA.A_USERKBN_CD = ? ");
        sb.append("      AND TSAREA.A_SITEN_CD = BILL.A_SITEN_CD ");
        sb.append("      AND TSAREA.A_EIGYO_CD = BILL.A_EIGYO_CD ");
        sb.append("      AND TSAREA.A_SC_CD = BILL.A_SC_CD ");
        sb.append("      AND TSAREA.A_SETTEI_CD = " + SetteiCdConstants.SC + " ");
        sb.append("    ) OR ( ");
        sb.append("      TSAREA.A_TERM_ID = ? ");
        sb.append("      AND TSAREA.A_USERKBN_CD = ? ");
        sb.append("      AND TSAREA.A_SITEN_CD = BILL.A_SITEN_CD ");
        sb.append("      AND TSAREA.A_EIGYO_CD = BILL.A_EIGYO_CD ");
        sb.append("      AND TSAREA.A_SC_CD = " + SetteiCdAllValConstants.ALL_VAL + " ");
        sb.append("      AND TSAREA.A_SETTEI_CD = " + SetteiCdConstants.REGION + " ");
        sb.append("    ) OR ( ");
        sb.append("      TSAREA.A_TERM_ID = ? ");
        sb.append("      AND TSAREA.A_USERKBN_CD = ? ");
        sb.append("      AND TSAREA.A_SITEN_CD = BILL.A_SITEN_CD ");
        sb.append("      AND TSAREA.A_EIGYO_CD = " + SetteiCdAllValConstants.ALL_VAL + " ");
        sb.append("      AND TSAREA.A_SC_CD = " + SetteiCdAllValConstants.ALL_VAL + " ");
        sb.append("      AND TSAREA.A_SETTEI_CD = " + SetteiCdConstants.BLOC + " ");
        sb.append("    )  ");
        sb.append("  ) AREABILL ");
        //▼資産管理会社識別が設備資産の場合
        if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_SOTI) {
            sb.append("  WHERE ");
            // 監視装置
            sb.append("  EXISTS ( ");
            sb.append("    SELECT ");
            sb.append("    SOTI.A_BILL_ID ");
            sb.append("    FROM ");
            sb.append("    V_SOTI SOTI ");
            sb.append("    ,E_TS_KAKU_SISN BILSISN ");
            sb.append("    WHERE ");
            sb.append("    SOTI.A_BILL_ID = AREABILL.A_BILL_ID ");
            sb.append("    AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("    AND BILSISN.A_TERM_ID =  ? ");
            sb.append("    AND BILSISN.A_USERKBN_CD = ? ");
            sb.append("    AND SOTI.A_SISNKAI_CD = BILSISN.A_SISNKAI_CD ");
            // 情報転送装置
            sb.append("  ) OR EXISTS ( ");
            sb.append("    SELECT ");
            sb.append("    SOTI.A_BILL_ID ");
            sb.append("    FROM ");
            sb.append("    V_XFER SOTI ");
            sb.append("    ,E_TS_KAKU_SISN BILSISN ");
            sb.append("    WHERE ");
            sb.append("    SOTI.A_BILL_ID = AREABILL.A_BILL_ID ");
            sb.append("    AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("    AND BILSISN.A_TERM_ID =  ? ");
            sb.append("    AND BILSISN.A_USERKBN_CD = ? ");
            sb.append("    AND SOTI.A_SISNKAI_CD = BILSISN.A_SISNKAI_CD ");
            // センタ接続装置
            sb.append("  ) OR EXISTS ( ");
            sb.append("    SELECT ");
            sb.append("    SOTI.A_BILL_ID ");
            sb.append("    FROM ");
            sb.append("    V_CENTER_DIV SOTI ");
            sb.append("    ,E_TS_KAKU_SISN BILSISN ");
            sb.append("    WHERE ");
            sb.append("    SOTI.A_BILL_ID = AREABILL.A_BILL_ID ");
            sb.append("    AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("    AND BILSISN.A_TERM_ID =  ? ");
            sb.append("    AND BILSISN.A_USERKBN_CD = ? ");
            sb.append("    AND SOTI.A_SISNKAI_CD = BILSISN.A_SISNKAI_CD ");
            // 情報転送装置ユニット
            sb.append("  ) OR EXISTS ( ");
            sb.append("    SELECT ");
            sb.append("    SOTI.A_BILL_ID ");
            sb.append("    FROM ");
            sb.append("    V_XFERUNIT SOTI ");
            sb.append("    ,E_TS_KAKU_SISN BILSISN ");
            sb.append("    WHERE ");
            sb.append("    SOTI.A_BILL_ID = AREABILL.A_BILL_ID ");
            sb.append("    AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("    AND BILSISN.A_TERM_ID =  ? ");
            sb.append("    AND BILSISN.A_USERKBN_CD = ? ");
            sb.append("    AND SOTI.A_SISNKAI_CD = BILSISN.A_SISNKAI_CD ");
            // 簡易ＲＥ
            sb.append("  ) OR EXISTS ( ");
            sb.append("    SELECT ");
            sb.append("    SOTI.A_BILL_ID ");
            sb.append("    FROM ");
            sb.append("    V_KANNIRE SOTI ");
            sb.append("    ,E_TS_KAKU_SISN BILSISN ");
            sb.append("    WHERE ");
            sb.append("    SOTI.A_BILL_ID = AREABILL.A_BILL_ID ");
            sb.append("    AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("    AND BILSISN.A_TERM_ID =  ? ");
            sb.append("    AND BILSISN.A_USERKBN_CD = ? ");
            sb.append("    AND SOTI.A_SISNKAI_CD = BILSISN.A_SISNKAI_CD ");
            sb.append("  ) ");
        }
        // ↑ 対象設定用監視設定 -----------------------------------------------
        sb.append("  UNION ");
        // ↓ 対象設定用ビル設定 -----------------------------------------------
        sb.append("  SELECT ");
        sb.append("  KANBILL.A_SITEN_CD ");
        sb.append("  ,KANBILL.A_EIGYO_CD ");
        sb.append("  ,KANBILL.A_SC_CD ");
        sb.append("  ,KANBILL.A_BILL_ID ");
        sb.append("  FROM  ");
        sb.append("  ( ");
        sb.append("    SELECT ");
        sb.append("    KANBILL.A_SITEN_CD ");
        sb.append("    ,KANBILL.A_EIGYO_CD ");
        sb.append("    ,KANBILL.A_SC_CD ");
        sb.append("    ,KANBILL.A_BILL_ID ");
        sb.append("    FROM  ");
        sb.append("    E_TS_KAKU_BILL KANBILL ");
        sb.append("    ,E_TS_KOAREA KOAREA ");
        sb.append("    WHERE ");
        sb.append("    KANBILL.A_TERM_ID =  ? ");
        sb.append("    AND KANBILL.A_USERKBN_CD = ? ");
        sb.append("    AND KOAREA.A_TERM_ID =  KANBILL.A_TERM_ID ");
        sb.append("    AND KOAREA.A_USERKBN_CD = KANBILL.A_USERKBN_CD ");
        sb.append("    AND KOAREA.A_SITEN_CD = KANBILL.A_SITEN_CD ");
        sb.append("    AND KOAREA.A_EIGYO_CD = KANBILL.A_EIGYO_CD ");
        sb.append("    AND KOAREA.A_SC_CD = KANBILL.A_SC_CD ");
        sb.append("    AND KOAREA.A_BILL_ID = KANBILL.A_BILL_ID ");
        sb.append("  ) KANBILL ");
        sb.append("  WHERE ");
        sb.append("  EXISTS ( ");
        sb.append("    SELECT ");
        sb.append("    BILL.A_BILL_ID ");
        sb.append("    FROM ");
        sb.append("    V_KIKIBILL BILL ");
        sb.append("    WHERE ");
        sb.append("    BILL.A_SITEN_CD = KANBILL.A_SITEN_CD ");
        sb.append("    AND BILL.A_EIGYO_CD = KANBILL.A_EIGYO_CD ");
        sb.append("    AND BILL.A_SC_CD = KANBILL.A_SC_CD ");
        sb.append("    AND BILL.A_BILL_ID = KANBILL.A_BILL_ID ");
        sb.append("    AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("  ) ");
        // ↑ 対象設定用ビル設定 -----------------------------------------------
        sb.append(")ALLBILL ");
        // ↑ ビル、エリア情報（自センタ、対向センタ含む）
        // ↓ 設備資産管理会社判定
        sb.append("WHERE ");
        // 監視装置
        sb.append("EXISTS ( ");
        sb.append("  SELECT ");
        sb.append("  A_BILL_ID ");
        sb.append("  FROM ");
        sb.append("  E_TS_KAKU_SET_SISN SETSISN ");
        sb.append("  ,V_SOTI SOTI ");
        sb.append("  WHERE ");
        sb.append("  (SETSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
        sb.append("  OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
        sb.append("  AND SETSISN.A_TERM_ID = ? ");
        sb.append("  AND SETSISN.A_USERKBN_CD = ? ");
        sb.append("  AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
        sb.append("  AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        // 情報転送装置
        sb.append(") OR EXISTS ( ");
        sb.append("  SELECT ");
        sb.append("   A_BILL_ID ");
        sb.append("  FROM ");
        sb.append("  E_TS_KAKU_SET_SISN SETSISN ");
        sb.append("  ,V_XFER SOTI ");
        sb.append("  WHERE ");
        sb.append("  (SETSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
        sb.append("  OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
        sb.append("  AND SETSISN.A_TERM_ID = ? ");
        sb.append("  AND SETSISN.A_USERKBN_CD = ? ");
        sb.append("  AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
        sb.append("  AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        // センタ接続装置
        sb.append(") OR EXISTS ( ");
        sb.append("  SELECT ");
        sb.append("   A_BILL_ID ");
        sb.append("  FROM ");
        sb.append("  E_TS_KAKU_SET_SISN SETSISN ");
        sb.append("  ,V_CENTER_DIV SOTI ");
        sb.append("  WHERE ");
        sb.append("  (SETSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
        sb.append("  OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
        sb.append("  AND SETSISN.A_TERM_ID = ? ");
        sb.append("  AND SETSISN.A_USERKBN_CD = ? ");
        sb.append("  AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
        sb.append("  AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        // 情報転送装置ユニット
        sb.append(") OR EXISTS ( ");
        sb.append("  SELECT ");
        sb.append("   A_BILL_ID ");
        sb.append("  FROM ");
        sb.append("  E_TS_KAKU_SET_SISN SETSISN ");
        sb.append("  ,V_XFERUNIT SOTI ");
        sb.append("  WHERE ");
        sb.append("  (SETSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
        sb.append("  OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
        sb.append("  AND SETSISN.A_TERM_ID = ? ");
        sb.append("  AND SETSISN.A_USERKBN_CD = ? ");
        sb.append("  AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
        sb.append("  AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        // 簡易ＲＥ
        sb.append(") OR EXISTS ( ");
        sb.append("  SELECT ");
        sb.append("   A_BILL_ID ");
        sb.append("  FROM ");
        sb.append("  E_TS_KAKU_SET_SISN SETSISN ");
        sb.append("  ,V_KANNIRE SOTI ");
        sb.append("  WHERE ");
        sb.append("  (SETSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
        sb.append("  OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
        sb.append("  AND SETSISN.A_TERM_ID = ? ");
        sb.append("  AND SETSISN.A_USERKBN_CD = ? ");
        sb.append("  AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
        sb.append("  AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append(") ");
        // ↑ 設備資産管理会社判定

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

        MesrTerminalBO param = (MesrTerminalBO)ibo;
        int index = 1;
        // 対象個別確認区域への登録情報
        ps.setString(index++, param.getTermId());              //端末管理ID
        ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD
        ps.setString(index++, param.getRecUpdateId());         //レコード更新者

        // 対象個別区域
        ps.setString(index++, param.getTermId());              //端末管理ID
        ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD

        // 対象設定用監視設定
        // ▼資産管理会社識別がビル資産の場合
        if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_BILL) {
            // 自センタ 対象設定用監視資産管理会社 へのパラメータ
            ps.setString(index++, param.getTermId());              //端末管理ID
            ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD
        }

        // 対象設定用監視設定 端末管理ＩＤ、ユーザ区分ＣＤ
        ps.setString(index++, param.getTermId());              //端末管理ID
        ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD
        ps.setString(index++, param.getTermId());              //端末管理ID
        ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD
        ps.setString(index++, param.getTermId());              //端末管理ID
        ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD

        //▼資産管理会社識別が設備資産の場合
        if (param.getSisnkaiSbt() == SisnkaiSbtConstants.SISNKAI_SOTI) {

            // 対象設定用監視資産管理会社 へのパラメータ
            for (int i = 0; i < SOTI_TABLE_NUM; i++) {
                ps.setString(index++, param.getTermId());              //端末管理ID
                ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD
            }
        }

        // 対象設定用ビル設定  端末管理ＩＤ、ユーザ区分ＣＤ
        ps.setString(index++, param.getTermId());              //端末管理ID
        ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD


        // 対象設定用監視設備資産管理会社 へのパラメータ
        for (int i = 0; i < SOTI_TABLE_NUM; i++) {
            ps.setString(index++, param.getTermId());              //端末管理ID
            ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分CD
        }

        return ps;
    }
}

/*
 * $Log: InsertSetupAlarmConfirmMesrInfoCustTermBilViewDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */