package jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.GyoukakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdAllValConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 激甚運用時のお客様用個別区域を登録する処理を行います。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @see AbstractInsertDAO
 * @author 上田 直樹
 */
public final class InsertSetupMonitorAreaCustTermOkkoGkjDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InsertSetupMonitorAreaCustTermOkkoGkjDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "INSERT_SETUP_MONITOR_AREA_CUST_TERM_OKKO_GKJ_DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "InsertSetupMonitorAreaCustTermOkkoGkjDAO");

    /**
     * 参照テーブル数（監視装置、情報転送装置、センタ接続装置、情報転送装置ユニット装置、簡易ＲＥ装置）を表す
     */
    private static final int SOTI_TABLE_NUM = 5;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(InsertSetupMonitorAreaCustTermOkkoGkjDAO.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
    public InsertSetupMonitorAreaCustTermOkkoGkjDAO(String newFunctionName, String newUserId) {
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

        StringBuffer sb = new StringBuffer();

        sb.append("INSERT ");
        sb.append(HINT);
        sb.append("INTO ");
        sb.append("E_OK_KOAREA ");  // お客様用個別区域

        sb.append("SELECT ");
        sb.append(" (A_OK_KOAREA_ID_SEQ.NEXTVAL) ");
        sb.append(" ,ALLBILL.A_SITEN_CD ");
        sb.append(" ,ALLBILL.A_EIGYO_CD ");
        sb.append(" ,ALLBILL.A_SC_CD ");
        sb.append(" ,ALLBILL.A_BILL_ID ");
        sb.append(" ,? ");        //端末管理ID
        sb.append(" ,SYSDATE ");  //レコード更新日時
        sb.append(" ,? ");        //レコード更新者
        sb.append("FROM ");
        // ↓ ビル、エリア情報（自センタ、対向センタ含む）
        sb.append("( ");
        // ↓ お客様用監視設定 -----------------------------------------------
        sb.append("  SELECT ");
        sb.append("  BILL.A_SITEN_CD ");
        sb.append("  ,BILL.A_EIGYO_CD ");
        sb.append("  ,BILL.A_SC_CD ");
        sb.append("  ,BILL.A_BILL_ID ");
        sb.append("  FROM  ");
        sb.append("  ( ");
        sb.append("    SELECT ");
        sb.append("    BILL.A_SITEN_CD ");
        sb.append("    ,BILL.A_EIGYO_CD ");
        sb.append("    ,BILL.A_SC_CD ");
        sb.append("    ,BILL.A_BILL_ID ");
        sb.append("    FROM ");
        sb.append("    ( ");
        sb.append("      SELECT ");
        sb.append("      BILL.A_SITEN_CD ");
        sb.append("      ,BILL.A_EIGYO_CD ");
        sb.append("      ,BILL.A_SC_CD ");
        sb.append("      ,BILL.A_BILL_ID ");
        sb.append("      ,BILL.A_SISNKAI_CD ");
        sb.append("      ,BILL.A_GYOUKAKU_FLG ");
        sb.append("      FROM ");
        sb.append("      V_KIKIBILL BILL ");
        sb.append("      WHERE ");
        sb.append("      BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("    ) BILL ");
        sb.append("    ,E_OK_BILL_SISN BILSISN ");
        sb.append("    WHERE ");
        sb.append("    ( ");
        sb.append("      BILSISN.A_TERM_ID =  ? ");
        sb.append("      AND BILSISN.A_SETTEI_CD = " + SetteiCdConstants.ALL + " ");
        sb.append("      AND BILSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + " ");
        sb.append("    ) OR ( ");
        sb.append("      BILSISN.A_TERM_ID =  ? ");
        sb.append("      AND BILSISN.A_SETTEI_CD = " + SetteiCdConstants.INDIVIDUAL + " ");
        sb.append("      AND BILSISN.A_SISNKAI_CD = BILL.A_SISNKAI_CD ");
        sb.append("    ) OR ( ");
        sb.append("      BILSISN.A_TERM_ID =  ? ");
        sb.append("      AND BILSISN.A_SETTEI_CD = " + SetteiCdConstants.EXBIZ_EQUIP_ON + " ");
        sb.append("      AND BILSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + " ");
        sb.append("      AND BILL.A_GYOUKAKU_FLG = " + GyoukakuFlgConstants.FLAG_ON + " ");
        sb.append("    ) ");
        sb.append("  ) BILL ");
        sb.append("  , E_OK_KAN_AREA AREA ");
        sb.append("  WHERE ");
        sb.append("  ( ");
        sb.append("    AREA.A_TERM_ID = ? ");
        sb.append("    AND AREA.A_SITEN_CD = BILL.A_SITEN_CD ");
        sb.append("    AND AREA.A_EIGYO_CD = BILL.A_EIGYO_CD ");
        sb.append("    AND AREA.A_SC_CD = BILL.A_SC_CD ");
        sb.append("    AND AREA.A_BILL_ID = BILL.A_BILL_ID ");
        sb.append("    AND AREA.A_SETTEI_CD = " + SetteiCdConstants.BUILDING + " ");
        sb.append("  ) OR ( ");
        sb.append("    AREA.A_TERM_ID = ? ");
        sb.append("    AND AREA.A_SITEN_CD = BILL.A_SITEN_CD ");
        sb.append("    AND AREA.A_EIGYO_CD = BILL.A_EIGYO_CD ");
        sb.append("    AND AREA.A_SC_CD = BILL.A_SC_CD ");
        sb.append("    AND AREA.A_BILL_ID = '" + SetteiCdAllValConstants.ALL_VAL + "' ");
        sb.append("    AND AREA.A_SETTEI_CD = " + SetteiCdConstants.SC + " ");
        sb.append("  ) OR ( ");
        sb.append("    AREA.A_TERM_ID = ? ");
        sb.append("    AND AREA.A_SITEN_CD = BILL.A_SITEN_CD ");
        sb.append("    AND AREA.A_EIGYO_CD = BILL.A_EIGYO_CD ");
        sb.append("    AND AREA.A_SC_CD = " + SetteiCdAllValConstants.ALL_VAL + " ");
        sb.append("    AND AREA.A_BILL_ID = '" + SetteiCdAllValConstants.ALL_VAL + "' ");
        sb.append("    AND AREA.A_SETTEI_CD = " + SetteiCdConstants.REGION + " ");
        sb.append("  ) OR ( ");
        sb.append("    AREA.A_TERM_ID = ? ");
        sb.append("    AND AREA.A_SITEN_CD = BILL.A_SITEN_CD ");
        sb.append("    AND AREA.A_EIGYO_CD = " + SetteiCdAllValConstants.ALL_VAL + " ");
        sb.append("    AND AREA.A_SC_CD = " + SetteiCdAllValConstants.ALL_VAL + " ");
        sb.append("    AND AREA.A_BILL_ID = '" + SetteiCdAllValConstants.ALL_VAL + "' ");
        sb.append("    AND AREA.A_SETTEI_CD = " + SetteiCdConstants.BLOC + " ");
        sb.append("  )  ");
        // ↑ お客様用監視設定 -----------------------------------------------
        sb.append(")ALLBILL ");
        // ↑ ビル、エリア情報（自センタ、対向センタ含む）
        // ↓ 設備資産管理会社判定
        sb.append("WHERE ");
        // 監視装置
        sb.append("EXISTS ( ");
        sb.append("  SELECT ");
        sb.append("  A_BILL_ID ");
        sb.append("  FROM ");
        sb.append("  E_OK_KAN_SET_SISN SETSISN ");
        sb.append("  ,V_SOTI SOTI ");
        sb.append("  WHERE ");
        sb.append("  (SETSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
        sb.append("  OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
        sb.append("  AND SETSISN.A_TERM_ID = ? ");
        sb.append("  AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
        sb.append("  AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        // 情報転送装置
        sb.append(") OR EXISTS ( ");
        sb.append("  SELECT ");
        sb.append("   A_BILL_ID ");
        sb.append("  FROM ");
        sb.append("  E_OK_KAN_SET_SISN SETSISN ");
        sb.append("  ,V_XFER SOTI ");
        sb.append("  WHERE ");
        sb.append("  (SETSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
        sb.append("  OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
        sb.append("  AND SETSISN.A_TERM_ID = ? ");
        sb.append("  AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
        sb.append("  AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        // センタ接続装置
        sb.append(") OR EXISTS ( ");
        sb.append("  SELECT ");
        sb.append("   A_BILL_ID ");
        sb.append("  FROM ");
        sb.append("  E_OK_KAN_SET_SISN SETSISN ");
        sb.append("  ,V_CENTER_DIV SOTI ");
        sb.append("  WHERE ");
        sb.append("  (SETSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
        sb.append("  OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
        sb.append("  AND SETSISN.A_TERM_ID = ? ");
        sb.append("  AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
        sb.append("  AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        // 情報転送装置ユニット
        sb.append(") OR EXISTS ( ");
        sb.append("  SELECT ");
        sb.append("   A_BILL_ID ");
        sb.append("  FROM ");
        sb.append("  E_OK_KAN_SET_SISN SETSISN ");
        sb.append("  ,V_XFERUNIT SOTI ");
        sb.append("  WHERE ");
        sb.append("  (SETSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
        sb.append("  OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
        sb.append("  AND SETSISN.A_TERM_ID = ? ");
        sb.append("  AND SOTI.A_BILL_ID = ALLBILL.A_BILL_ID ");
        sb.append("  AND SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        // 簡易ＲＥ
        sb.append(") OR EXISTS ( ");
        sb.append("  SELECT ");
        sb.append("   A_BILL_ID ");
        sb.append("  FROM ");
        sb.append("  E_OK_KAN_SET_SISN SETSISN ");
        sb.append("  ,V_KANNIRE SOTI ");
        sb.append("  WHERE ");
        sb.append("  (SETSISN.A_SISNKAI_CD = SOTI.A_SISNKAI_CD ");
        sb.append("  OR SETSISN.A_SISNKAI_CD = " + SetteiCdAllValConstants.ALL_VAL + ") ");
        sb.append("  AND SETSISN.A_TERM_ID = ? ");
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject ibo) throws SQLException {

        CustTerminalBO param = (CustTerminalBO)ibo;
        int index = 1;

        // お客様個別区域への登録情報
        ps.setString(index++, param.getTermId());
        ps.setString(index++, param.getRecUpdateId());

        // お客様用ビル資産管理会社
        ps.setString(index++, param.getTermId());
        ps.setString(index++, param.getTermId());
        ps.setString(index++, param.getTermId());
        // お客様用監視区域設定
        ps.setString(index++, param.getTermId());
        ps.setString(index++, param.getTermId());
        ps.setString(index++, param.getTermId());
        ps.setString(index++, param.getTermId());
        // お客様用監視設備資産管理会社
        for (int i = 0; i < SOTI_TABLE_NUM; i++) {
            ps.setString(index++, param.getTermId());
        }

        return ps;
    }

}

/*
 * $Log: InsertSetupMonitorAreaCustTermOkkoGkjDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
