package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.dispmonitorarea;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
//CWK2-0173SI3 修正開始
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
//CWK2-0173SI3 修正終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.GykknsFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.dispmonitorarea.DispMonitorAreaBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視区域表示機能の監視区域情報取得DAOクラスです。</p>
 * <p>[詳 細] 個別監視の場合の監視区域情報を取得します。監視パターン設定から呼ばれた場合のみ呼ばれます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/03/13 CWK2-0173SI3 対応。 <br>
 *            2017/06/08 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 榎本 只広
 * @author 2006/03/13 上間 祐芳 CWK2-0173SI3 性能改善
 * @author 2017/06/08 陳 ろ III-V1-5-1 変更
 */
public final class DispMonitorAreaInfoPtnIndividualDAO
extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DispMonitorAreaInfoPtnIndividualDAO.java,v 1.2 2017/06/08 07:19:20 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_DISP_MONITOR_AREA_INFO_PTN_INDIVIDUAL_DAO";

    /**
     * ヒント句です。
     */
    //CWK2-0173SI3 修正開始
    //private static final String HINT =
    //                DBUtil.createSelHint("", "DispMonitorAreaInfoPtnIndividualDAO");
    private static final String HINT = DBUtil
            .createSelHint(
                    "LEADING(EKK) INDEX(VKB E_KIKIBILL_N6) INDEX(EKK E_KANSI_AREA_U1) INDEX(ESK E_SISNKAI_N1) "
                  + "INDEX(EE E_EIGYO_N1) INDEX(ESI E_SITEN_N1) INDEX(ES E_SC_N1) USE_NL(EKK ESI EE ES VKB ESK)",
                    "DispMonitorAreaInfoPtnIndividualDAO");
    //CWK2-0173SI3 修正終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DispMonitorAreaInfoPtnIndividualDAO.class);

    /**
     * 激甚フラグです。
     */
    private boolean opcSvreFlg;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     * @param newOpcSvreFlg 激甚フラグ
     */
    public DispMonitorAreaInfoPtnIndividualDAO(String userId, boolean newOpcSvreFlg) {
        super(FUNCTION_NAME, userId);
        opcSvreFlg = newOpcSvreFlg;
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/08 III-V1-5-1 変更。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        StringBuffer sb = new StringBuffer();
        //CWK2-0173SI3 修正開始
        // III-V1-5-1 削除行
        //String primaryschema = DataSourceControllerProxy.getInstance().getPrimarySchema();
        String secondaryschema = DataSourceControllerProxy.getInstance().getSecondarySchema();
        //CWK2-0173SI3 修正終了

        //CWK2-0173SI3 修正開始
        //sb.append(" SELECT ");
        //sb.append(HINT); //ヒント句
        ////取得項目
        //sb.append("   EKK.A_SITEN_CD AS A_SITEN_CD ");
        //sb.append(" , NVL(RTRIM(ESI.A_SITEN_NM), '？？？？？') AS A_SITEN_NM ");
        //sb.append(" , EKK.A_EIGYO_CD AS A_EIGYO_CD ");
        //sb.append(" , NVL(RTRIM(EE.A_EIGYO_NM), '？？？？？') AS A_EIGYO_NM ");
        //sb.append(" , EKK.A_SC_CD AS A_SC_CD ");
        //sb.append(" , NVL(RTRIM(ES.A_SC_NM), '？？？？？？？？？？') AS A_SC_NM ");
        //sb.append(" , RTRIM(VKB.A_BILL_ID) AS A_BILL_ID ");
        //sb.append(" , NVL(RTRIM(VKB.A_BILL_NM), '？？？？？？？？？？？？') AS A_BILL_NM ");
        //sb.append(" , NVL(RTRIM(ESK.A_SISNKAI_NM), '？？？？？？？？？？？？？？？？？？？？') AS A_SISNKAI_NM ");
        //sb.append(" , VKB.A_GYOUKAKU_FLG AS A_GYOUKAKU_FLG ");
        //結合エンティティ
        //sb.append(" FROM E_KANSI_AREA EKK ");
        //sb.append(" LEFT JOIN E_SITEN ESI ");
        //sb.append(" ON EKK.A_SITEN_CD = ESI.A_SITEN_CD ");
        //sb.append(" AND ESI.A_GENYOU_FLG = ? ");
        //sb.append(" LEFT JOIN E_EIGYO EE ");
        //sb.append(" ON EKK.A_EIGYO_CD = EE.A_EIGYO_CD ");
        //sb.append(" AND EE.A_GENYOU_FLG = ? ");
        //sb.append(" LEFT JOIN E_SC ES ");
        //sb.append(" ON EKK.A_SC_CD = ES.A_SC_CD ");
        //sb.append(" AND ES.A_GENYOU_FLG = ? ");
        //sb.append(" LEFT JOIN ( V_KIKIBILL VKB ");
        //sb.append("     LEFT JOIN E_SISNKAI ESK ");
        //sb.append("     ON VKB.A_SISNKAI_CD = ESK.A_SISNKAI_CD ");
        //sb.append("     AND ESK.A_GENYOU_FLG = ?) ");
        //sb.append(" ON EKK.A_SC_CD = VKB.A_SC_CD ");
        ////抽出条件
        //sb.append(" WHERE VKB.A_GENYOU_FLG = ? ");
        //sb.append(" AND ES.A_GYKKNS_FLG = ? ");
        //sb.append(" AND EKK.A_KANSIP_CD = ? ");
        //sb.append(" AND EKK.A_TERM_GID = ? ");
        ////通常運用時
        //if (!opcSvreFlg) {
        //    sb.append("  AND ESI.A_OPSSBT_CD = ?"); //自端末の東西OPC識別CDで絞り込む
        //}
        sb.append(" SELECT ");
        sb.append(HINT); //ヒント句
        sb.append("        EKK.A_SITEN_CD AS A_SITEN_CD, ");
        sb.append("        NVL(RTRIM(ESI.A_SITEN_NM), '？？？？？') AS A_SITEN_NM, ");
        sb.append("        EKK.A_EIGYO_CD AS A_EIGYO_CD, ");
        sb.append("        NVL(RTRIM(EE.A_EIGYO_NM), '？？？？？') AS A_EIGYO_NM, ");
        sb.append("        EKK.A_SC_CD AS A_SC_CD, ");
        sb.append("        NVL(RTRIM(ES.A_SC_NM), '？？？？？？？？？？') AS A_SC_NM, ");
        sb.append("        RTRIM(VKB.A_BILL_ID) AS A_BILL_ID, ");
        sb.append("        NVL(RTRIM(VKB.A_BILL_NM), '？？？？？？？？？？？？') AS A_BILL_NM, ");
        sb.append("        NVL(RTRIM(ESK.A_SISNKAI_NM), '？？？？？？？？？？？？？？？？？？？？') AS A_SISNKAI_NM, ");
        sb.append("        VKB.A_GYOUKAKU_FLG AS A_GYOUKAKU_FLG ");
        sb.append("   FROM E_KANSI_AREA EKK ");
        sb.append("        INNER JOIN E_SITEN ESI ");
        sb.append("                ON EKK.A_SITEN_CD = ESI.A_SITEN_CD ");
        sb.append("               AND ESI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("        INNER JOIN E_EIGYO EE ");
        sb.append("                ON EKK.A_EIGYO_CD = EE.A_EIGYO_CD ");
        sb.append("               AND EE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("        INNER JOIN E_SC ES ");
        sb.append("                ON EKK.A_SC_CD = ES.A_SC_CD ");
        sb.append("               AND ES.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        // III-V1-5-1 変更行
        //sb.append("        INNER JOIN " + primaryschema + ".E_KIKIBILL VKB");
        sb.append("        INNER JOIN E_KIKIBILL VKB");
        sb.append("                ON EKK.A_SC_CD = VKB.A_SC_CD ");
        sb.append("               AND VKB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("        INNER JOIN E_SISNKAI ESK ");
        sb.append("                ON VKB.A_SISNKAI_CD = ESK.A_SISNKAI_CD ");
        sb.append("               AND ESK.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("  WHERE ES.A_GYKKNS_FLG = " + GykknsFlgConstants.FLAG_OFF + " ");
        sb.append("    AND EKK.A_KANSIP_CD = ? ");
        sb.append("    AND EKK.A_TERM_GID = ? ");
        //通常運用時
        if (!opcSvreFlg) {
            sb.append("  AND ESI.A_OPSSBT_CD = ?"); //自端末の東西OPC識別CDで絞り込む
        } else {
            //激甚運用中はセカンダリとUNION結合
            sb.append("  UNION ALL ");
            sb.append(" SELECT ");
            sb.append(HINT); //ヒント句
            sb.append("        EKK.A_SITEN_CD AS A_SITEN_CD, ");
            sb.append("        NVL(RTRIM(ESI.A_SITEN_NM), '？？？？？') AS A_SITEN_NM, ");
            sb.append("        EKK.A_EIGYO_CD AS A_EIGYO_CD, ");
            sb.append("        NVL(RTRIM(EE.A_EIGYO_NM), '？？？？？') AS A_EIGYO_NM, ");
            sb.append("        EKK.A_SC_CD AS A_SC_CD, ");
            sb.append("        NVL(RTRIM(ES.A_SC_NM), '？？？？？？？？？？') AS A_SC_NM, ");
            sb.append("        RTRIM(VKB.A_BILL_ID) AS A_BILL_ID, ");
            sb.append("        NVL(RTRIM(VKB.A_BILL_NM), '？？？？？？？？？？？？') AS A_BILL_NM, ");
            sb.append("        NVL(RTRIM(ESK.A_SISNKAI_NM), '？？？？？？？？？？？？？？？？？？？？') AS A_SISNKAI_NM, ");
            sb.append("        VKB.A_GYOUKAKU_FLG AS A_GYOUKAKU_FLG ");
            sb.append("   FROM E_KANSI_AREA EKK ");
            sb.append("        INNER JOIN E_SITEN ESI ");
            sb.append("                ON EKK.A_SITEN_CD = ESI.A_SITEN_CD ");
            sb.append("               AND ESI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("        INNER JOIN E_EIGYO EE ");
            sb.append("                ON EKK.A_EIGYO_CD = EE.A_EIGYO_CD ");
            sb.append("               AND EE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("        INNER JOIN E_SC ES ");
            sb.append("                ON EKK.A_SC_CD = ES.A_SC_CD ");
            sb.append("               AND ES.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("        INNER JOIN " + secondaryschema + ".E_KIKIBILL VKB");
            sb.append("                ON EKK.A_SC_CD = VKB.A_SC_CD ");
            sb.append("               AND VKB.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("        INNER JOIN E_SISNKAI ESK ");
            sb.append("                ON VKB.A_SISNKAI_CD = ESK.A_SISNKAI_CD ");
            sb.append("               AND ESK.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
            sb.append("  WHERE ES.A_GYKKNS_FLG = " + GykknsFlgConstants.FLAG_OFF + " ");
            sb.append("    AND EKK.A_KANSIP_CD = ? ");
            sb.append("    AND EKK.A_TERM_GID = ? ");
        }
        //CWK2-0173SI3 修正終了

        //ソート条件
        sb.append(" ORDER BY ");
        sb.append("   A_SITEN_CD ");
        sb.append("  ,A_EIGYO_CD ");
        sb.append("  ,A_SC_CD ");
        sb.append("  ,A_BILL_ID ");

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
            DispMonitorAreaBO row = new DispMonitorAreaBO();
            row.setBlockCd(rs.getInt("A_SITEN_CD"));
            row.setBlockName(rs.getString("A_SITEN_NM"));
            row.setPrefCd(rs.getInt("A_EIGYO_CD"));
            row.setPrefName(rs.getString("A_EIGYO_NM"));
            row.setScCd(rs.getInt("A_SC_CD"));
            row.setScName(rs.getString("A_SC_NM"));
            row.setBillId(rs.getString("A_BILL_ID"));
            row.setBillName(rs.getString("A_BILL_NM"));
            row.setSisnkaiName(rs.getString("A_SISNKAI_NM"));
            row.setGykknsFlg(rs.getInt("A_GYOUKAKU_FLG"));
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
        DispMonitorAreaBO param = (DispMonitorAreaBO)ibo;

        //CWK2-0173SI3 修正開始
        //ps.setInt(index++, GenyouFlgConstants.FLAG_ON);
        //ps.setInt(index++, GenyouFlgConstants.FLAG_ON);
        //ps.setInt(index++, GenyouFlgConstants.FLAG_ON);
        //ps.setInt(index++, GenyouFlgConstants.FLAG_ON);
        //ps.setInt(index++, GenyouFlgConstants.FLAG_ON);
        //ps.setInt(index++, GykknsFlgConstants.FLAG_OFF);
        //
        //ps.setString(index++, param.getKansipCd());
        //ps.setLong(index++, param.getTermGid());
        //
        ////通常時は東西OPC識別CDを設定
        //if (!opcSvreFlg) {
        //    ps.setInt(index++, param.getOpcSbtCd());          //通常時は自センタの東西OPC識別CDをセット
        //}
        ps.setString(index++, param.getKansipCd());
        ps.setLong(index++, param.getTermGid());
        if (!opcSvreFlg) {
            //通常時は東西OPC識別CDで絞り込む
            ps.setInt(index++, param.getOpcSbtCd());
        } else {
            ps.setString(index++, param.getKansipCd());
            ps.setLong(index++, param.getTermGid());
        }
        //CWK2-0173SI3 修正終了
        return ps;
    }

}

/*
 * $Log: DispMonitorAreaInfoPtnIndividualDAO.java,v $
 * Revision 1.2  2017/06/08 07:19:20  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */
