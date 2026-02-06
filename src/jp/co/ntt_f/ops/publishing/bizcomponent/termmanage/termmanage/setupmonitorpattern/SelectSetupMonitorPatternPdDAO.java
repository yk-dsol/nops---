package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupmonitorpattern;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternBO;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.constants.KeihouKbnConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;


/**
 * <p>[概 要] 監視パターンの設定状況を取得するDAOクラスです。</p>
 * <p>[詳 細] 特にありません。
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 */
public final class SelectSetupMonitorPatternPdDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSetupMonitorPatternPdDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_SAVE_MONITOR_PATTERN_PD_DAO";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectSetupMonitorPatternPdDAO.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
    public SelectSetupMonitorPatternPdDAO(String userId) {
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

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "DAO:createSql " + "START");
        }

        StringBuffer sb = new StringBuffer();
        sb.append("SELECT ");
        sb.append(DBUtil.createSelHint("", this.getClass().getName()) + " ");
        sb.append("        SBT.A_KTERM_SBT_NM        A_KTERM_SBT_NM        "); //監視端末種別名称
        sb.append("       ,GRP.A_TERM_GNM            A_TERM_GNM            "); //端末グループ名称
        sb.append("       ,TRM.A_TERM_NM             A_TERM_NM             "); //端末名称
        sb.append("       ,TRM.A_USERKBN_CD          A_USERKBN_CD          "); //ユーザ区分
        sb.append("       ,KNS1.A_KEIHO_KAKUNIN_FLG  A_KEIHO_KAKUNIN_FLG1  "); //警報確認FLG(故障)
        sb.append("       ,KNS2.A_KEIHO_KAKUNIN_FLG  A_KEIHO_KAKUNIN_FLG2  "); //警報確認FLG(停電)
        sb.append("       ,KNS3.A_KEIHO_KAKUNIN_FLG  A_KEIHO_KAKUNIN_FLG3  "); //警報確認FLG(通信異常)
        sb.append("       ,KNS1.MNT_ARA_FLG          MNT_ARA_FLG           "); //監視区域ID
        sb.append("       ,KNS1.A_TERM_ID            A_TERM_ID             "); //端末管理ID
        sb.append("       ,GRP.A_TERM_GID            A_TERM_GID            "); //端末管理グループID
        sb.append("FROM   ");
        sb.append("        E_KTERMSBT         SBT ");    //監視端末種別
        sb.append("       ,E_TERM_GRP         GRP ");    //端末グループ
        sb.append("       ,E_TERM             TRM ");    //端末管理
        sb.append("       ,(SELECT  KNS.A_KEIHO_KAKUNIN_FLG  ");
        sb.append("                ,KNS.A_TERM_ID            ");
        sb.append("                ,KNS.A_TERM_GID           ");
        sb.append("                ,KNS.A_KANSIP_CD          ");
        sb.append("                ,(SELECT DISTINCT 1       ");
        sb.append("                    FROM E_KANSI_AREA     ");
        sb.append("                   WHERE KNS.A_KANSIP_CD  = A_KANSIP_CD(+)        ");
        sb.append("                     AND KNS.A_TERM_GID   = A_TERM_GID(+))   MNT_ARA_FLG       "); //監視区域有無フラグ
        sb.append("           FROM  E_KNS_KEI_KBN   KNS      "); //監視警報区分
        sb.append("          WHERE KNS.A_KEIHOU_KBN = ?");
        sb.append("         ) KNS1                           "); //監視警報区分(故障)
        sb.append("       ,(SELECT  A_KEIHO_KAKUNIN_FLG      ");
        sb.append("                ,A_TERM_ID                ");
        sb.append("                ,A_TERM_GID               ");
        sb.append("                ,A_KANSIP_CD              ");
        sb.append("           FROM  E_KNS_KEI_KBN            ");
        sb.append("          WHERE  A_KEIHOU_KBN = ?         ");
        sb.append("        ) KNS2                            "); //監視警報区分(停電)
        sb.append("       ,(SELECT  A_KEIHO_KAKUNIN_FLG      ");
        sb.append("                ,A_TERM_ID                ");
        sb.append("                ,A_TERM_GID               ");
        sb.append("                ,A_KANSIP_CD              ");
        sb.append("           FROM  E_KNS_KEI_KBN            ");
        sb.append("          WHERE  A_KEIHOU_KBN = ?         ");
        sb.append("        ) KNS3                            "); //監視警報区分(通信異常)
        sb.append("WHERE   ");
        sb.append("       TRM.A_KTERM_SBT = SBT.A_KTERM_SBT   "); //監視端末種別CD
        sb.append("  AND  GRP.A_TERM_GID  = KNS1.A_TERM_GID   "); //端末グループID
        sb.append("  AND  GRP.A_TERM_GID  = KNS2.A_TERM_GID   ");
        sb.append("  AND  GRP.A_TERM_GID  = KNS3.A_TERM_GID   ");
        sb.append("  AND  TRM.A_TERM_ID   = KNS1.A_TERM_ID    "); //端末管理ID
        sb.append("  AND  TRM.A_TERM_ID   = KNS2.A_TERM_ID    ");
        sb.append("  AND  TRM.A_TERM_ID   = KNS3.A_TERM_ID    ");
        sb.append("  AND  (  TRM.A_USERKBN_CD    = ?   ");
        sb.append("       OR TRM.A_USERKBN_CD    = ?)  ");
        sb.append("  AND  KNS1.A_KANSIP_CD = ?       ");          //監視パターンCD
        sb.append("  AND  KNS2.A_KANSIP_CD = ?       ");
        sb.append("  AND  KNS3.A_KANSIP_CD = ?       ");

        sb.append("  ORDER BY   GRP.A_TERM_GID         ");
        sb.append("           , KNS1.A_TERM_ID         ");

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "DAO:createSql " + "END");
        }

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
        int i = 1;
        SetupMonitorPatternBO bo = (SetupMonitorPatternBO)ibo;
        ps.setInt(i++, KeihouKbnConstants.TROUBLE);         //監視警報区分(故障)
        ps.setInt(i++, KeihouKbnConstants.POWER_FAILURE);   //監視警報区分(停電)
        ps.setInt(i++, KeihouKbnConstants.COMM_TROUBLE);    //監視警報区分(通信異常)

        ps.setInt(i++, UserDivCdConstants.MONITORING_TERMINAL_USER);  //監視端末ユーザ(11)
        ps.setInt(i++, UserDivCdConstants.REGULATION_TERMINAL_USER);  //統制措置者端末ユーザ(12)

        ps.setString(i++, bo.getKansipCd());    //監視パターンCD(監視警報区分(故障))
        ps.setString(i++, bo.getKansipCd());    //監視パターンCD(監視警報区分(停電))
        ps.setString(i++, bo.getKansipCd());    //監視パターンCD(監視警報区分(通信異常))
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

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "DAO:getResult " + "START");
        }

        while (rs.next()) {
            SetupMonitorPatternBO row = new SetupMonitorPatternBO();
            row.setKtermSbtNm(rs.getString("A_KTERM_SBT_NM"));          //監視端末種別名称
            row.setTermGnm(rs.getString("A_TERM_GNM"));                 //端末グループ名称
            row.setTermName(rs.getString("A_TERM_NM"));                 //端末名称
            row.setUserKbnCd(rs.getInt("A_USERKBN_CD"));                //ユーザ区分CD
            row.setKeihoKakuninFlg1(rs.getInt("A_KEIHO_KAKUNIN_FLG1")); //警報確認FLG(故障)
            row.setKeihoKakuninFlg2(rs.getInt("A_KEIHO_KAKUNIN_FLG2")); //警報確認FLG(停電)
            row.setKeihoKakuninFlg3(rs.getInt("A_KEIHO_KAKUNIN_FLG3")); //警報確認FLG(通信異常)
            row.setMonitorAreaFlag(rs.getInt("MNT_ARA_FLG"));           //監視区域有無フラグ
            row.setTermId(rs.getString("A_TERM_ID"));                   //端末管理ID
            row.setTermGid(rs.getLong("A_TERM_GID"));                    //端末グループID

            list.add(row);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "DAO:getResult " + "END");
        }

        return list;
    }
}

/*
 * $Log: SelectSetupMonitorPatternPdDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
