package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.dispmonitorsttnmonitorterm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouKbnConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.dispmonitorsttnmonitorterm.DispMonitorSttnMonitorTermBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視状況表示初期表示情報取得DAOクラスです。</p>
 * <p>[詳 細] 監視状況表示テーブル検索クラスです。
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 八木橋 学
 * @see AbstractSelectDAO
 */
public final class SelectDispMonitorSttnMonitorTermInitInfoDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectDispMonitorSttnMonitorTermInitInfoDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectDispMonitorSttnMonitorTermInitInfoDAO.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_DISP_MONITOR_STTN_MONITOR_TERM_INIT_INFO_DAO";

    /**
     * ヒント句です。
     */
    private static final String HINT =
                    DBUtil.createSelHint("", "SelectDispMonitorSttnMonitorTermInitInfoDAO");

    /**
     * OPCソート項目です。
     */
    private static final String[] KEY = {"TERM_GNM", "TERM_NM", "KTERM_SBT", "TERM_ID"};

    /**
     * 電文オブジェクトです。
     */
    private static DispMonitorSttnMonitorTermBO bo = null;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     * @param newBo 電文オブジェクト
     */
    public SelectDispMonitorSttnMonitorTermInitInfoDAO(String userId, DispMonitorSttnMonitorTermBO newBo) {
        super(FUNCTION_NAME, userId);
        bo = newBo;
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ibo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject ibo) {
        StringBuffer sb = new StringBuffer();
        sb.append("SELECT ");
        sb.append(HINT); //ヒント句
        sb.append("    EKSB.A_KTERM_SBT KTERM_SBT");                                    //監視端末種別
        sb.append("   ,EKSB.A_KTERM_SBT_NM KTERM_SBT_NM");                              //監視端末種別名称
        sb.append("   ,DECODE(ETM.A_USERKBN_CD, ?, '○', '') USERKBN_CD");              //ユーザ区分CD
        sb.append("   ,ETG.A_TERM_GNM TERM_GNM");                                       //端末グループ名称
        sb.append("   ,ETM.A_TERM_ID TERM_ID");                                         //端末管理ID
        sb.append("   ,ETM.A_TERM_NM TERM_NM");                                         //端末名称
        sb.append("   ,DECODE(EKKK1.A_KEIHO_KAKUNIN_FLG, ?, '○', '')TROUBLE_FLG");     //故障
        sb.append("   ,DECODE(EKKK2.A_KEIHO_KAKUNIN_FLG, ?, '○', '')POWERFAIL_FLG");   //停電
        sb.append("   ,DECODE(EKKK3.A_KEIHO_KAKUNIN_FLG, ?, '○', '')COM_TROUBLE_FLG"); //通信異常
        sb.append("   ,ETP.A_TERM_POS_NM TERM_POS_NM");                                 //端末状態名称
        sb.append("   ,EYTS.A_YOBI_TERM_SW_NM YOBI_TERM_SW_NM");                        //予備端末切替状況名称
        sb.append("   ,EKU.A_KOJIN_USER_NM KOJIN_USER_NM");                             //個人ユーザ名称
        sb.append("   ,EDT.A_TERM_ID DELY_TERM_ID");                                    //配信サーバ接続端末管理ID
        sb.append(" FROM");

        //端末管理En
        sb.append("   (");
        sb.append("    SELECT ");
        sb.append("      A_TERM_ID");
        sb.append("     ,A_TERM_NM");
        sb.append("     ,A_USERKBN_CD");
        sb.append("     ,A_KTERM_SBT");
        sb.append("     ,A_YOBI_TERM_SW_CD");
        sb.append("     ,A_TERM_POS_CD");
        sb.append("    FROM");
        sb.append("      E_TERM");
        sb.append("    WHERE");
        sb.append("      A_USERKBN_CD = ?");
        sb.append("      OR A_USERKBN_CD = ?");
        sb.append("   ) ETM");

        //監視警報区分En(故障)
        sb.append(" LEFT JOIN (SELECT A_TERM_ID,A_TERM_GID,A_KEIHO_KAKUNIN_FLG FROM E_KNS_KEI_KBN");
        sb.append(" WHERE A_KEIHOU_KBN = ? AND A_KANSIP_CD = ?) EKKK1");
        sb.append(" ON ETM.A_TERM_ID = EKKK1.A_TERM_ID");

        //監視警報区分En(停電)
        sb.append(" LEFT JOIN (SELECT A_TERM_ID,A_KEIHO_KAKUNIN_FLG FROM E_KNS_KEI_KBN");
        sb.append(" WHERE A_KEIHOU_KBN = ? AND A_KANSIP_CD = ?) EKKK2");
        sb.append(" ON ETM.A_TERM_ID = EKKK2.A_TERM_ID");

        //監視警報区分En(通信異常)
        sb.append(" LEFT JOIN (SELECT A_TERM_ID,A_KEIHO_KAKUNIN_FLG FROM E_KNS_KEI_KBN");
        sb.append(" WHERE A_KEIHOU_KBN = ? AND A_KANSIP_CD = ?) EKKK3");
        sb.append(" ON ETM.A_TERM_ID = EKKK3.A_TERM_ID");

        //端末グループEn
        sb.append(" LEFT JOIN E_TERM_GRP ETG");
        sb.append(" ON EKKK1.A_TERM_GID = ETG.A_TERM_GID");

        //監視端末種別En
        sb.append(" INNER JOIN E_KTERMSBT EKSB");
        sb.append(" ON ETM.A_KTERM_SBT = EKSB.A_KTERM_SBT");

        //端末状態En
        sb.append(" INNER JOIN E_TERM_POS ETP");
        sb.append(" ON ETM.A_TERM_POS_CD = ETP.A_TERM_POS_CD");

        //予備端末切替状況En
        sb.append(" LEFT JOIN E_YOBI_TERM_SW EYTS");
        sb.append(" ON ETM.A_YOBI_TERM_SW_CD = EYTS.A_YOBI_TERM_SW_CD");

        //個人ユーザEn
        sb.append(" LEFT JOIN E_KOJIN_USER EKU");
        sb.append(" ON ETM.A_TERM_ID = EKU.A_TERM_ID");

        //配信サーバ・接続端末管理En
        sb.append(" LEFT JOIN E_DELY_TERM EDT");
        sb.append(" ON ETM.A_TERM_ID = EDT.A_TERM_ID");

        //sb.append(" ORDER BY ETM.A_TERM_ID");
        if (bo.getOpcKey() != null) {
            sb.append(" ORDER BY ");
            String[] key = bo.getOpcKey();
            boolean[] order = bo.getOpcOrder();
            boolean[] isAsc = {true, true, true, true};
            int[] no = {0, 0, 0, 0};
            for (int i = 0; i < key.length; i++) {
                no[i] = Integer.parseInt(key[i]) - 1;
                isAsc[i] = order[i];
            }

            sb.append(KEY[no[0]]);
            if (isAsc[no[0]]) {
                sb.append(" ASC,");
            } else {
                sb.append(" DESC,");
            }
            sb.append(KEY[no[1]]);
            if (isAsc[no[1]]) {
                sb.append(" ASC,");
            } else {
                sb.append(" DESC,");
            }
            sb.append(KEY[no[2]]);
            if (isAsc[no[2]]) {
                sb.append(" ASC,");
            } else {
                sb.append(" DESC,");
            }
            sb.append(KEY[no[3]]);
            if (isAsc[no[3]]) {
                sb.append(" ASC");
            } else {
                sb.append(" DESC");
            }

            if (MHH.isDebug()) {
                MHH.debug("DAO: createSql");
            }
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
        int index = 1;

        ps.setInt(index++, UserDivCdConstants.REGULATION_TERMINAL_USER);
        ps.setInt(index++, KeihoKakuninFlgConstants.FLAG_ON);
        ps.setInt(index++, KeihoKakuninFlgConstants.FLAG_ON);
        ps.setInt(index++, KeihoKakuninFlgConstants.FLAG_ON);
        ps.setInt(index++, UserDivCdConstants.MONITORING_TERMINAL_USER);
        ps.setInt(index++, UserDivCdConstants.REGULATION_TERMINAL_USER);
        ps.setInt(index++, KeihouKbnConstants.TROUBLE);
        ps.setString(index++, KansipCdConstants.USINGPATTERN);
        ps.setInt(index++, KeihouKbnConstants.POWER_FAILURE);
        ps.setString(index++, KansipCdConstants.USINGPATTERN);
        ps.setInt(index++, KeihouKbnConstants.COMM_TROUBLE);
        ps.setString(index++, KansipCdConstants.USINGPATTERN);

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
            DispMonitorSttnMonitorTermBO row = new DispMonitorSttnMonitorTermBO();
            row.setMonitorTermKind(newRs.getString("KTERM_SBT_NM"));            //監視端末種別のセット
            row.setControl(newRs.getString("USERKBN_CD"));                      //統制のセット
            row.setTermGroup(newRs.getString("TERM_GNM"));                      //端末グループのセット
            row.setTermID(newRs.getString("TERM_ID"));                          //端末管理IDのセット
            row.setTermName(newRs.getString("TERM_NM"));                        //端末名のセット
            row.setTrouble(newRs.getString("TROUBLE_FLG"));                     //故障のセット
            row.setPowerFailure(newRs.getString("POWERFAIL_FLG"));              //停電のセット
            row.setComTrouble(newRs.getString("COM_TROUBLE_FLG"));              //通信異常のセット
            row.setTermStatus(newRs.getString("TERM_POS_NM"));                  //端末状態のセット
            row.setSpareTermChangeStatus(newRs.getString("YOBI_TERM_SW_NM"));   //予備端末切替状況のセット
            row.setOperater(newRs.getString("KOJIN_USER_NM"));                  //オペレータのセット
            row.setDelyTermID(newRs.getString("DELY_TERM_ID"));                 //配信サーバ・接続端末管理の端末管理IDのセット
            list.add(row);
        }
        if (MHH.isDebug()) {
            MHH.debug("getResult end");
        }
        return list;
    }

}

/*
 * $Log: SelectDispMonitorSttnMonitorTermInitInfoDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */