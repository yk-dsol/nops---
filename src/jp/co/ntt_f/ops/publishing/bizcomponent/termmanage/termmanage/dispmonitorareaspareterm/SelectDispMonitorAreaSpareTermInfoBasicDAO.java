package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.dispmonitorareaspareterm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.GykknsFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.dispmonitorareaspareterm.DispMonitorAreaSpareTermBO;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視区域表示(予備端末)機能の基本監視区域情報取得DAOクラスです。</p>
 * <p>[詳 細] 基本監視区域表示のツリー表示情報を取得します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/03/13 CWK2-0169SI3 対応。 </p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 八木橋 学
 * @author 2006/03/13 上間 祐芳 CWK2-0169SI3 性能改善
 */
public final class SelectDispMonitorAreaSpareTermInfoBasicDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectDispMonitorAreaSpareTermInfoBasicDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_DISP_MONITOR_AREA_SPARE_TERM_INFO_BASIC_DAO";

    /**
     * ヒント句です。
     */
    //CWK2-0169SI3 修正開始
    //private static final String HINT =
    //    DBUtil.createSelHint("", "SelectDispMonitorAreaSpareTermInfoBasicDAO");
    private static final String HINT = DBUtil
            .createSelHint(
                    "INDEX(ESK E_SISNKAI_N1) INDEX(EE E_EIGYO_N1) INDEX(ES E_SITEN_N1) INDEX(EC E_SC_N1)",
                    "SelectDispMonitorAreaSpareTermInfoBasicDAO");
    //CWK2-0169SI3 修正終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectDispMonitorAreaSpareTermInfoBasicDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     * @param newBo 電文オブジェクト
     */
    public SelectDispMonitorAreaSpareTermInfoBasicDAO(String userId, DispMonitorAreaSpareTermBO newBo) {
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

        sb.append(" SELECT ");
        sb.append(HINT); //ヒント句
        sb.append("     ES.A_SITEN_CD A_SITEN_CD , ");
        sb.append("     NVL(ES.A_SITEN_NM, '？？？？？') A_SITEN_NM , ");
        sb.append("     EE.A_EIGYO_CD A_EIGYO_CD , ");
        sb.append("     NVL(EE.A_EIGYO_NM, '？？？？？') A_EIGYO_NM , ");
        sb.append("     EC.A_SC_CD A_SC_CD , ");
        sb.append("     NVL(EC.A_SC_NM, '？？？？？？？？？？') A_SC_NM , ");
        sb.append("     VB.A_GYOUKAKU_FLG A_GYOUKAKU_FLG , ");
        sb.append("     VB.A_BILL_ID A_BILL_ID , ");
        sb.append("     NVL(VB.A_BILL_NM, '？？？？？？？？？？？？') A_BILL_NM , ");
        sb.append("     NVL(ESK.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') A_SISNKAI_NM ");
        //CWK2-0169SI3 修正開始
        //sb.append(" FROM  ");
        //sb.append("         (SELECT  ");
        //sb.append("              E_SITEN.A_SITEN_CD ");
        //sb.append("             ,E_SITEN.A_SITEN_NM ");
        //sb.append("             ,E_SITEN.A_OPSSBT_CD ");
        //sb.append("          FROM  ");
        //sb.append("              E_SITEN ");
        //sb.append("          WHERE ");
        //sb.append("              E_SITEN.A_GENYOU_FLG = ? ");
        //sb.append("          ) ES ");
        //sb.append("     LEFT JOIN ");
        //sb.append("         (SELECT ");
        //sb.append("              E_EIGYO.A_SITEN_CD ");
        //sb.append("             ,E_EIGYO.A_EIGYO_CD ");
        //sb.append("             ,E_EIGYO.A_EIGYO_NM ");
        //sb.append("          FROM  ");
        //sb.append("              E_EIGYO ");
        //sb.append("          WHERE ");
        //sb.append("              E_EIGYO.A_GENYOU_FLG = ? ");
        //sb.append("         ) EE ON ES.A_SITEN_CD = EE.A_SITEN_CD ");
        //sb.append("     LEFT JOIN ");
        //sb.append("         (SELECT  ");
        //sb.append("              E_SC.A_EIGYO_CD ");
        //sb.append("             ,E_SC.A_SC_CD ");
        //sb.append("             ,E_SC.A_SC_NM ");
        //sb.append("             ,E_SC.A_GYKKNS_FLG ");
        //sb.append("          FROM  ");
        //sb.append("              E_SC ");
        //sb.append("          WHERE ");
        //sb.append("              E_SC.A_GENYOU_FLG = ? ");
        //sb.append("         ) EC ON EE.A_EIGYO_CD = EC.A_EIGYO_CD ");
        //sb.append("     LEFT JOIN ");
        //sb.append("         (SELECT  ");
        //sb.append("              BILL.A_SC_CD ");
        //sb.append("             ,BILL.A_BILL_ID ");
        //sb.append("             ,BILL.A_BILL_NM ");
        //sb.append("             ,BILL.A_SISNKAI_CD ");
        //sb.append("             ,BILL.A_GYOUKAKU_FLG ");
        //sb.append("          FROM ");
        //sb.append("V_KIKIBILL BILL");
        //sb.append("          WHERE ");
        //sb.append("              BILL.A_GENYOU_FLG = ? ");
        //sb.append("         ) VB ON EC.A_SC_CD = VB.A_SC_CD ");
        //sb.append("     LEFT JOIN ");
        //sb.append("         (SELECT ");
        //sb.append("              SISN.A_SISNKAI_CD ");
        //sb.append("             ,SISN.A_SISNKAI_NM ");
        //sb.append("          FROM ");
        //sb.append("              E_SISNKAI SISN ");
        //sb.append("          WHERE ");
        //sb.append("              SISN.A_GENYOU_FLG = ? ");
        //sb.append("         ) ESK ON VB.A_SISNKAI_CD = ESK.A_SISNKAI_CD ");
        //sb.append(" WHERE ");
        //sb.append("      EC.A_GYKKNS_FLG = ? ");
        sb.append("  FROM V_KIKIBILL VB ");
        sb.append("       INNER JOIN E_SISNKAI ESK ");
        sb.append("               ON VB.A_SISNKAI_CD = ESK.A_SISNKAI_CD ");
        sb.append("              AND ESK.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("       INNER JOIN E_SITEN ES ");
        sb.append("               ON VB.A_SITEN_CD = ES.A_SITEN_CD ");
        sb.append("              AND ES.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("       INNER JOIN E_EIGYO EE ");
        sb.append("               ON VB.A_EIGYO_CD = EE.A_EIGYO_CD ");
        sb.append("              AND EE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("       INNER JOIN E_SC EC ");
        sb.append("               ON VB.A_SC_CD = EC.A_SC_CD ");
        sb.append("              AND EC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append(" WHERE EC.A_GYKKNS_FLG = " + GykknsFlgConstants.FLAG_OFF + " ");
        sb.append("   AND VB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        //CWK2-0169SI3 修正終了

        //通常運用の場合
        if (!PublishingUtil.isSvreOpretion()) {
            sb.append("   AND ES.A_OPSSBT_CD = ?"); //通常時は東西OPC識別CDで絞り込む
        } //　激甚の時は全国を取得する為、東西OPC識別CDで絞り込まない

        sb.append(" ORDER BY ");
        sb.append("      A_SITEN_CD ");
        sb.append("     ,A_EIGYO_CD ");
        sb.append("     ,A_SC_CD ");
        sb.append("     ,A_BILL_ID ");

        return sb.toString();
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

        List result = new ArrayList();

        while (rs.next()) {
            DispMonitorAreaSpareTermBO row = new DispMonitorAreaSpareTermBO();
            row.setBlockCd(rs.getInt("A_SITEN_CD"));
            row.setBlockName(rs.getString("A_SITEN_NM"));
            row.setPrefCd(rs.getInt("A_EIGYO_CD"));
            row.setPrefName(rs.getString("A_EIGYO_NM"));
            row.setScCd(rs.getInt("A_SC_CD"));
            row.setScName(rs.getString("A_SC_NM"));
            row.setBillId(rs.getString("A_BILL_ID"));
            row.setBillName(rs.getString("A_BILL_NM"));
            row.setSisnkaiName(rs.getString("A_SISNKAI_NM"));
            row.setGyokakuFlg(rs.getInt("A_GYOUKAKU_FLG"));
            result.add(row);
        }
        return result;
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject ibo)
        throws SQLException {

        int index = 1;
        DispMonitorAreaSpareTermBO param = (DispMonitorAreaSpareTermBO)ibo;

        //CWK2-0169SI3 修正開始
        //埋め込み文字設定
        //ps.setInt(index++, GenyouFlgConstants.FLAG_ON);
        //ps.setInt(index++, GenyouFlgConstants.FLAG_ON);
        //ps.setInt(index++, GenyouFlgConstants.FLAG_ON);
        //ps.setInt(index++, GenyouFlgConstants.FLAG_ON);
        //ps.setInt(index++, GenyouFlgConstants.FLAG_ON);
        //ps.setInt(index++, GykknsFlgConstants.FLAG_OFF);
        //CWK2-0169SI3 修正終了
        //通常運用時にはパラメータを設定
        if (!PublishingUtil.isSvreOpretion()) {
            ps.setInt(index++, param.getOpcSbtCd());
        }

        return ps;
    }
}

/*
 * $Log: SelectDispMonitorAreaSpareTermInfoBasicDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */