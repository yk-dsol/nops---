package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.dispmonitorsetupsttncustterm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.common.constants.TidenEngSbtConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
// CWIII-0657 行修正
//import jp.co.ntt_f.ops.publishing.common.services.db.AbstractDblinkSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractDblinkSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.dispmonitorsetupsttncustterm.DispMonitorSetupSttnCustTermBO;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視設定状況表示 初期表示情報取得DAOクラスです。</p>
 * <p>[詳 細] 監視状況表示テーブル検索クラスです。
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/01/23 CWIII-0657 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 八木橋 学
 * @author 2017/01/23 飯島 健一 CWIII-0657 変更
 * @see AbstractDblinkSelectDAO
 */
public final class SelectDispMonitorSetupSttnCustTermInitInfoDAO
        extends AbstractDblinkSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_DISP_MONITOR_SETUP_STTN_CUST_TERM_INIT_INFO_DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "SelectDispMonitorSetupSttnCustTermInitInfoDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectDispMonitorSetupSttnCustTermInitInfoDAO.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
    public SelectDispMonitorSetupSttnCustTermInitInfoDAO(String userId) {
        super(FUNCTION_NAME, userId);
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
        sb.append(HINT); //ヒント句

        sb.append("DISTINCT ");
        sb.append("TERM_P.A_TERM_ID TERM_ID ");
        sb.append(", TERM_P.A_REC_TIMESTAMP UPD_TIME ");
        sb.append(", TERM_P.A_TERM_NM TERM_NAME ");
        sb.append(", NVL2(E_OK_KAN_AREA.A_TERM_ID, '〇',' ') AREA_FLG ");
        sb.append(", NVL2(TEIDEN.A_TERM_ID, '〇', ' ') TEIDEN_FLG ");
        sb.append(", NVL2(ENJINE.A_TERM_ID, '〇', ' ') ENJINE_FLG ");

        // 通常
        if (!PublishingUtil.isSvreOpretion()) {

            // 自サイトの端末状態 <> 対向サイトの端末状態の場合、異常を表示
            sb.append(", CASE  ");
            sb.append("   WHEN ");
            sb.append("    TERM_P.A_TERM_POS_CD IS NOT NULL ");
            sb.append("    AND TERM_S.A_TERM_POS_CD IS NOT NULL ");
            sb.append("    AND TERM_P.A_TERM_POS_CD = TERM_S.A_TERM_POS_CD ");
            sb.append("    THEN NVL(TERM_POS_P.A_TERM_POS_NM, '？？？？') ");
            sb.append("    ELSE NVL(TERM_POS_TRBL.A_TERM_POS_NM, '？？？？') ");
            sb.append("   END STATUS_NAME ");

        // 激甚運用中
        } else {

            sb.append(", NVL(TERM_POS_P.A_TERM_POS_NM, '？？？？') STATUS_NAME ");
        }

        sb.append("FROM  ");
        sb.append("( ");
        sb.append("    SELECT ");
        sb.append("    DISTINCT  ");
        sb.append("    E_TERM.A_TERM_ID ");
        sb.append("    , E_TERM.A_REC_TIMESTAMP ");
        sb.append("    , E_TERM.A_TERM_NM ");
        sb.append("    , E_TERM.A_TERM_POS_CD ");
        sb.append("    FROM E_TERM  ");
        sb.append("    WHERE E_TERM.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_USER + ")TERM_P ");

        sb.append("LEFT JOIN ( ");
        sb.append("    SELECT ");
        sb.append("     DISTINCT E_TAS_SIS.A_TERM_ID ");
        sb.append("    FROM E_TAS_SIS ");
        sb.append("    WHERE E_TAS_SIS.A_TIDEN_ENG_SBT = " + TidenEngSbtConstants.POWER_FAILURE + ")TEIDEN ");
        sb.append("  ON TERM_P.A_TERM_ID = TEIDEN.A_TERM_ID ");

        sb.append("LEFT JOIN ( ");
        sb.append("    SELECT ");
        sb.append("     DISTINCT E_TAS_SIS.A_TERM_ID ");
        sb.append("    FROM E_TAS_SIS ");
        sb.append("    WHERE E_TAS_SIS.A_TIDEN_ENG_SBT = " + TidenEngSbtConstants.ENGINE + ")ENJINE ");
        sb.append("  ON TERM_P.A_TERM_ID = ENJINE.A_TERM_ID ");

        sb.append("LEFT JOIN E_OK_KAN_AREA ");
        sb.append("  ON TERM_P.A_TERM_ID = E_OK_KAN_AREA.A_TERM_ID ");

        sb.append("LEFT JOIN E_TERM_POS TERM_POS_P ");
        sb.append("  ON TERM_P.A_TERM_POS_CD = TERM_POS_P.A_TERM_POS_CD ");

        // 通常
        if (!PublishingUtil.isSvreOpretion()) {

            sb.append("LEFT JOIN ( ");
            sb.append("    SELECT ");
            sb.append("    DISTINCT  ");
            sb.append("    E_TERM.A_TERM_ID ");
            sb.append("    , E_TERM.A_TERM_POS_CD ");
            sb.append("    FROM E_TERM" + getDblinkName() + " ");
            sb.append("    WHERE E_TERM.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_USER + ")TERM_S ");
            sb.append("  ON TERM_P.A_TERM_ID = TERM_S.A_TERM_ID ");

            sb.append(", ( ");
            sb.append("    SELECT ");
            sb.append("     A_TERM_POS_NM ");
            sb.append("    FROM ");
            sb.append("     E_TERM_POS ");
            sb.append("    WHERE ");
            sb.append("     E_TERM_POS.A_TERM_POS_CD = " + TermPosCdConstants.TROUBLE + ")TERM_POS_TRBL ");

        }

        sb.append("ORDER BY TERM_P.A_TERM_ID ");

        if (MHH.isDebug()) {
            MHH.debug("DAO: createSql");
        }

        return sb.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param newBo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject newBo) throws SQLException {

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet newRs) throws SQLException {
        List list = new ArrayList();
        if (MHH.isDebug()) {
            MHH.debug("getResult start");
        }

        while (newRs.next()) {
            DispMonitorSetupSttnCustTermBO row = new DispMonitorSetupSttnCustTermBO();
            row.setTermName(newRs.getString("TERM_NAME"));                      //端末名のセット
            row.setAreaFlg(newRs.getString("AREA_FLG"));                        //監視区域設定フラグのセット
            row.setOcPowerFailureFlg(newRs.getString("TEIDEN_FLG"));            //停電フラグのセット
            row.setOcEngineFlg(newRs.getString("ENJINE_FLG"));                  //エンジンフラグのセット
            row.setTermStatus(newRs.getString("STATUS_NAME"));                  //端末状態名称のセット
            row.setTermId(newRs.getString("TERM_ID"));                          //端末管理IDのセット
            row.setUpdTime(newRs.getTimestamp("UPD_TIME"));                     //更新日時のセット
            list.add(row);
        }
        if (MHH.isDebug()) {
            MHH.debug("getResult end");
        }
        return list;
    }
}

/*
 * $Log$
 */