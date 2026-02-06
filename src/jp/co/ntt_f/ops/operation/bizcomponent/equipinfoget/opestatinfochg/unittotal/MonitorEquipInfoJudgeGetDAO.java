package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.unittotal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
// CWK2-0110MA 追加行
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.PathFlgConstants;
import jp.co.ntt_f.ops.common.constants.ReSikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.UnitSuSyutkFlgConstants;
import jp.co.ntt_f.ops.common.constants.UnitSyutkFlgConstants;
import jp.co.ntt_f.ops.common.constants.UsKbnConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 監視装置情報判定取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/09 CWK2-0108 PT 対応。
 *            2005/12/20 CWK2-0382 PT 対応。
 *            2006/04/26 CWK2-0024 SP 対応。
 *            2006/07/11 CWK2-0004 PT3 対応。
 *            2006/08/15 CWK2-0110 MA 対応。
 *            2006/08/22 CWK2-0104 MA 対応。
 *            2012/11/22 CWII-1765 SIバグ修正。</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 * @author 2006/04/26 野崎 啓史 CWK2-0024 SP 故障対応
 * @author 2006/07/11 野崎 啓史 CWK2-0004 PT3 故障対応
 * @author 2006/08/15 野崎 啓史 CWK2-0110 MA 故障対応
 * @author 2006/08/22 野崎 啓史 CWK2-0104 MA 故障対応
 * @author 2012/11/22 水野 陽一 CWII-1765 SIバグ修正
 */
public class MonitorEquipInfoJudgeGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: MonitorEquipInfoJudgeGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MonitorEquipInfoJudgeGetDAO.class);

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "監視装置情報判定取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint
        // CWK2-0104MA 修正開始
        // // CWK2-0004PT3 修正開始
        // // ("ORDERED INDEX(K E_SIKENKOMOKU_P) INDEX(C E_CENT_TUSIN_N2) INDEX(X E_XFER_N1) INDEX(S E_SOTI_N8)",
        // ("ROWID(K) INDEX(C E_CENT_TUSIN_N2) INDEX(S E_SOTI_N14) INDEX(X E_XFER_N4) USE_NL(C S X )",
        // // CWK2-0004PT3 修正終了
        // "MonitorEquipInfoJudgeGetDAO");
        // CWII-1765 SI 修正行
        // ("INDEX(G E_SIKENGROUP_P)", "MonitorEquipInfoJudgeGetDAO");
        ("", "MonitorEquipInfoJudgeGetDAO");
        // CWK2-0104MA 修正終了

    // CWK2-0004PT3 追加開始
    /**
     * ＲＦ・Ｕ手動ＣＢ断の警報内容ＣＤです。
     */
    private static final int KEIHOUCD_RFU = 82;

    /**
     * ユニットＭＣＣＢ断の警報内容ＣＤです。
     */
    private static final int KEIHOUCD_UNIT = 111;


    /**
     * ＩＮＶ・Ｕ手動ＣＢ断の警報内容ＣＤです。
     */
    private static final int KEIHOUCD_INVU = 208;

    /**
     * ＶＣ・Ｕ手動ＣＢ断の警報内容ＣＤです。
     */
    private static final int KEIHOUCD_VCU = 308;


    /**
     * 手動ＭＣＣＢ断の警報内容ＣＤです。
     */
    private static final int KEIHOUCD_OPE = 320;
    // CWK2-0004PT3 追加終了

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL = "SELECT "
                    + HINT
                    // CWK2-0104MA 修正開始
                    // + " S.A_SOTI_ID, K.A_SHORI_NO"
                    + " AA.A_SOTI_ID, AA.A_SHORI_NO"
                    + " FROM ("
                    // CWII-1765 SI 修正開始
                    // + " SELECT /*+ ROWID(K) INDEX(C E_CENT_TUSIN_N2) INDEX(S E_SOTI_N14) INDEX(X E_XFER_N4)"
                    // + " USE_NL(C S X ) <ks:MonitorEquipInfoJudgeGetDAO.java:sel> */"
                    + " SELECT"
                    // CWII-1765 SI 修正終了
                    + " S.A_SOTI_ID, K.A_SHORI_NO, S.A_SIKENGRP_CD"
                    // CWK2-0104MA 修正終了
                    + " FROM E_SIKENKOMOKU K, E_SOTI S,"
                    + " E_XFER X, E_CENT_TUSIN C"
                    + " WHERE K.A_UNIT_SYUTK_FLG = ?"
                    + " AND K.A_US_KBN = ?"
                    + " AND S.A_GENYOU_FLG = ?"
                    + " AND S.A_SIKENGRP_CD = K.A_SIKENGRP_CD"
                    // CWK2-0024 SP 修正開始
                    // + " AND (S.A_UNIT_SYU_MDT < SYSDATE OR S.A_UNIT_SYU_MDT IS NULL)"
                    + " AND S.A_UNIT_SYU_MDT IS NULL"
                    // CWK2-0024 SP 修正終了
                    + " AND X.A_XFER_ID = S.A_XFER_ID"
                    + " AND X.A_GENYOU_FLG = ?"
                    + " AND C.A_CENTER_DIV_ID = X.A_CENTER_DIV_ID"
                    + " AND C.A_PATH_FLG = ?"
                    // CWK2-0024 SP 追加開始
                    + " UNION"
                    + " SELECT"
                    // CWK2-0004PT3 修正開始
                    // + " /*+ ORDERED INDEX(K E_SIKENKOMOKU_P) INDEX(R E_KEIHOR_N1) INDEX(S E_SOTI_N1)"
                    // + " INDEX(X E_XFER_N1) INDEX(C E_CENT_TUSIN_N2) <ks:MonitorEquipInfoJudgeGetDAO.java:sel> */"
                    // CWII-1765 SI 削除開始
                    //+ " /*+ INDEX(R E_KEIHOR_N1) INDEX(S E_SOTI_N1) INDEX(K E_SIKENKOMOKU_P)"
                    //+ " INDEX(X E_XFER_N2) INDEX(C E_CENT_TUSIN_U1) <ks:MonitorEquipInfoJudgeGetDAO.java:sel> */"
                    // CWII-1765 SI 削除終了
                    // CWK2-0004PT3 修正終了
                    + " S.A_SOTI_ID, K.A_SHORI_NO"
                    // CWK2-0104MA 追加開始
                    + ", S.A_SIKENGRP_CD"
                    // CWK2-0104MA 追加終了
                    + " FROM"
                    + " E_KEIHOR R,"
                    + " E_SIKENKOMOKU K, E_SOTI S,"
                    + " E_XFER X, E_CENT_TUSIN C"
                    + " WHERE R.A_HE_HU_FLG = ?"
                    // CWK2-0110MA 修正開始
                    // + " AND R.A_KHAFU_DT >= SYSDATE - 1"
                    + " AND R.A_KHAFU_DT >= TO_DATE(?, 'YYYY-MM-DD HH24:MI:SS') - 1"
                    // CWK2-0110MA 修正終了
                    // CWK2-0004PT3 修正開始
                    // + " AND R.A_KEIHO_SIST_CD = ?"
                    + " AND (R.A_KEIHO_SIST_CD = ? OR"
                    +      " R.A_KEIHOU_CD IN (" + KEIHOUCD_RFU + ", " + KEIHOUCD_UNIT + ", "
                                                 + KEIHOUCD_INVU + ", " + KEIHOUCD_VCU + ", " + KEIHOUCD_OPE + "))"
                    // CWK2-0004PT3 修正終了
                    + " AND R.A_RESIKEN_FLG = ?"
                    + " AND S.A_SOTI_ID = R.A_SOTI_ID"
                    + " AND S.A_GENYOU_FLG = ?"
                    + " AND K.A_SIKENGRP_CD = S.A_SIKENGRP_CD"
                    + " AND K.A_UNIT_SYUTK_FLG = ?"
                    + " AND K.A_US_KBN = ?"
                    + " AND X.A_XFER_ID = S.A_XFER_ID"
                    + " AND X.A_GENYOU_FLG = ?"
                    + " AND C.A_CENTER_DIV_ID = X.A_CENTER_DIV_ID"
                    // CWK2-0104MA 削除開始
                    // + " AND C.A_PATH_FLG = ?";
                    // CWK2-0104MA 削除終了
                    // CWK2-0024 SP 追加終了
                    // CWK2-0104MA 追加開始
                    + " AND C.A_PATH_FLG = ?"
                    + ") AA,"
                    + " E_SIKENGROUP G"
                    + " WHERE"
                    + " G.A_SIKENGRP_CD = AA.A_SIKENGRP_CD"
                    + " ORDER BY G.A_EXCL_FLG DESC";
                    // CWK2-0104MA 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public MonitorEquipInfoJudgeGetDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
    }

    /**
     * <p>[概 要] 運転状態情報1を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 検索条件オブジェクト
     * @return 検索結果
     */
    public String createSql(IBusinessObject bo) {
        return SELECT_SQL;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                    throws SQLException {
        // CWK2-0110MA 追加開始
        MonitorEquipInfoJudgeGetBO reqBo = (MonitorEquipInfoJudgeGetBO)bo;
        // CWK2-0110MA 追加終了
        int index = 0;
        ps.setInt(++index, UnitSuSyutkFlgConstants.FLAG_ON);
        ps.setInt(++index, UsKbnConstants.STATE_INFO);
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setInt(++index, PathFlgConstants.CONNECT);

        // CWK2-0024 SP 追加開始
        ps.setInt(++index, HeHuFlgConstants.RESTORATION);
        // CWK2-0110MA 追加開始
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        ps.setString(++index, dateFormat.format(reqBo.getUnitStartTime()));
        // CWK2-0110MA 追加終了
        ps.setInt(++index, KeihoSistCdConstants.SOTI_COMM_ERROR);
        ps.setInt(++index, ReSikenFlgConstants.FLAG_ON);
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setInt(++index, UnitSyutkFlgConstants.FLAG_ON);
        ps.setInt(++index, UsKbnConstants.STATE_INFO);
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setInt(++index, PathFlgConstants.CONNECT);
        // CWK2-0024 SP 追加終了
        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSetオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {
        List list = new ArrayList();
        while (rs.next()) {
            MonitorEquipInfoJudgeGetBO row = new MonitorEquipInfoJudgeGetBO();
            row.setSotiId(rs.getString("A_SOTI_ID"));
            row.setShoriNo(rs.getString("A_SHORI_NO"));
            list.add(row);
        }
        return list;
    }
}

/*
 * $Log: MonitorEquipInfoJudgeGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
