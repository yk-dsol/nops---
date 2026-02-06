package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setuptermcompose;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setuptermcompose.SetupTermComposeBO;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.constants.KeihouKbnConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;

/**
 * <p>[概 要] 端末構成設定テーブル情報取得DAOクラスです。</p>
 * <p>[詳 細] 特にありません。
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 */
public final class SelectSetupTermComposeTblDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSetupTermComposeTblDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_SETUP_TERM_COMPOSE_TBL_DAO";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectSetupTermComposeTblDAO.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
     public SelectSetupTermComposeTblDAO(String userId) {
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
        sb.append(DBUtil.createSelHint("", this.getClass().getName()) + " ");
        sb.append(" RTRIM(A.A_TERM_NM)     A_TERM_NM ");
        sb.append(",RTRIM(A.A_TERM_ID)     A_TERM_ID ");
        sb.append(",RTRIM(B_1.A_KEIHO_KAKUNIN_FLG) KEIHO_KAKUNIN_FLG1 ");     //警報確認画面表示FLAGを取得する。
        sb.append(",RTRIM(B_2.A_KEIHO_KAKUNIN_FLG) KEIHO_KAKUNIN_FLG2 ");
        sb.append(",RTRIM(B_3.A_KEIHO_KAKUNIN_FLG) KEIHO_KAKUNIN_FLG3 ");
        sb.append("FROM ");
        sb.append("    E_TERM             A, ");
        sb.append("    (SELECT A_KEIHO_KAKUNIN_FLG ,A_TERM_ID ");
        sb.append("     FROM   E_KNS_KEI_KBN    ");
        sb.append("     WHERE  A_TERM_GID = ?   ");
        sb.append("     AND    A_KANSIP_CD = ?  ");
        sb.append("     AND    A_KEIHOU_KBN = ? ");                //監視警報区分(故障)
        sb.append("     ) B_1,");
        sb.append("    (SELECT A_KEIHO_KAKUNIN_FLG ,A_TERM_ID ");
        sb.append("     FROM   E_KNS_KEI_KBN    ");
        sb.append("     WHERE  A_TERM_GID = ?   ");
        sb.append("     AND    A_KANSIP_CD = ?  ");
        sb.append("     AND    A_KEIHOU_KBN = ? ");                //監視警報区分(停電)
        sb.append("     ) B_2,");
        sb.append("    (SELECT A_KEIHO_KAKUNIN_FLG ,A_TERM_ID ");
        sb.append("     FROM   E_KNS_KEI_KBN    ");
        sb.append("     WHERE  A_TERM_GID = ?   ");
        sb.append("     AND    A_KANSIP_CD = ?  ");
        sb.append("     AND    A_KEIHOU_KBN = ? ");                //監視警報区分(通信異常)
        sb.append("     ) B_3 ");
        sb.append("WHERE   A.A_TERM_ID = B_1.A_TERM_ID ");
        sb.append("AND     A.A_TERM_ID = B_2.A_TERM_ID ");
        sb.append("AND     A.A_TERM_ID = B_3.A_TERM_ID ");
        sb.append("AND   ( A.A_USERKBN_CD    = ?   ");
        sb.append("        OR A.A_USERKBN_CD = ?)  ");
        sb.append("ORDER BY A.A_TERM_ID ");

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
        SetupTermComposeBO bo = (SetupTermComposeBO)ibo;

        ps.setLong(i++, bo.getTermGroupId());               //端末グループID(監視警報区分(故障))
        ps.setString(i++, bo.getMonitorPatternCd());       //監視パターンCD
        ps.setInt(i++, KeihouKbnConstants.TROUBLE);        //監視警報区分(故障)

        ps.setLong(i++, bo.getTermGroupId());               //端末グループID(監視警報区分(停電))
        ps.setString(i++, bo.getMonitorPatternCd());       //監視パターンCD
        ps.setInt(i++, KeihouKbnConstants.POWER_FAILURE);  //監視警報区分(停電)

        ps.setLong(i++, bo.getTermGroupId());               //端末グループID(監視警報区分(通信異常))
        ps.setString(i++, bo.getMonitorPatternCd());       //監視パターンCD
        ps.setInt(i++, KeihouKbnConstants.COMM_TROUBLE);   //監視警報区分(通信異常)

        ps.setInt(i++, UserDivCdConstants.MONITORING_TERMINAL_USER);  //監視端末ユーザ(11)
        ps.setInt(i++, UserDivCdConstants.REGULATION_TERMINAL_USER);  //統制措置者端末ユーザ(12)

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
            SetupTermComposeBO row = new SetupTermComposeBO();
            //端末名称をセット
            row.setTermName(rs.getString("A_TERM_NM"));
            //故障を設定
            row.setAlarmKindCdTrbl(rs.getInt("KEIHO_KAKUNIN_FLG1"));
            //停電を設定
            row.setAlarmKindCdPowerfail(rs.getInt("KEIHO_KAKUNIN_FLG2"));
            //通信異常を設定
            row.setAlarmKindCdCommTrbl(rs.getInt("KEIHO_KAKUNIN_FLG3"));
            //端末IDをセット
            row.setTermManageId(rs.getString("A_TERM_ID"));
            //詳細行を追加
            list.add(row);
        }
        return list;
    }
}

/*
 * $Log: SelectSetupTermComposeTblDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
