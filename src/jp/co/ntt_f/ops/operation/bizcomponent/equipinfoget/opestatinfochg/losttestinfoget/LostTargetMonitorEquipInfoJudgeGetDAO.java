package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.losttestinfoget;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
// CWK2-0109MA 追加行
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.PathFlgConstants;
import jp.co.ntt_f.ops.common.constants.RekkaFlgConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.UnitSuSyutkFlgConstants;
import jp.co.ntt_f.ops.common.constants.UsKbnConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 劣化対象監視装置情報判定取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/20 CWK2-0381 PT 対応。
 *            2006/08/15 CWK2-0109 MA 対応。
 *            2006/08/22 CWK2-0104 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 * @author 2006/08/15 野崎 啓史 CWK2-0109 MA 故障対応
 * @author 2006/08/22 野崎 啓史 CWK2-0104 MA 故障対応
 */
final class LostTargetMonitorEquipInfoJudgeGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数。
     */
    private static final String rcsid = "$Id: LostTargetMonitorEquipInfoJudgeGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "劣化対象監視装置情報判定取得";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(LostTargetMonitorEquipInfoJudgeGetDAO.class);

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint
        ("INDEX(X E_XFER_N1) INDEX(C E_CENT_TUSIN_N2)", "LostTargetMonitorEquipInfoJudgeGetDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL = "SELECT "
                    + HINT
                    + " AA.A_SOTI_ID, AA.A_KSOUCHI_RID, AA.A_SHORI_NO"
                    + " FROM ("
                    + "SELECT"
                    + " /*+ ORDERED USE_NL(A,B,C) INDEX(A E_KEIHOR_N1) INDEX(B E_SOTI_N1) INDEX(C E_SIKENKOMOKU_P) */"
                    + " A.A_SOTI_ID, A.A_KSOUCHI_RID, B.A_XFER_ID, C.A_SHORI_NO"
                    // CWK2-0104MA 追加開始
                    + ", B.A_SIKENGRP_CD"
                    // CWK2-0104MA 追加終了
                    + " FROM E_KEIHOR A, E_SOTI B, E_SIKENKOMOKU C"
                    // CWK2-0109MA 修正開始
                    // + " WHERE A.A_KHAFU_DT <= TRUNC(SYSDATE)"
                    // + " AND A.A_KHAFU_DT > TRUNC(SYSDATE - 1)"
                    + " WHERE A.A_KHAFU_DT <= TO_DATE(?, 'YYYY-MM-DD HH24:MI:SS')"
                    + " AND A.A_KHAFU_DT > TO_DATE(?, 'YYYY-MM-DD HH24:MI:SS') - 1"
                    // CWK2-0109MA 修正終了
                    + " AND A.A_HE_HU_FLG = ?"
                    + " AND A.A_TIKITANSISBT_CD = ?"
                    + " AND B.A_SOTI_ID = A.A_SOTI_ID"
                    + " AND B.A_GENYOU_FLG = ?"
                    + " AND C.A_SIKENGRP_CD = B.A_SIKENGRP_CD"
                    + " AND C.A_US_KBN = ?"
                    + " AND C.A_REKKA_FLG = ?"
                    + " UNION"
                    + " SELECT"
                    + " /*+ ORDERED USE_NL(B,A) INDEX(A E_SOTI_N8) INDEX(B E_SIKENKOMOKU_P) */"
                    + " A.A_SOTI_ID, A.A_KSOUCHI_RID, A.A_XFER_ID, B.A_SHORI_NO"
                    // CWK2-0104MA 追加開始
                    + ", B.A_SIKENGRP_CD"
                    // CWK2-0104MA 追加終了
                    + " FROM E_SIKENKOMOKU B, E_SOTI A"
                    + " WHERE B.A_REKKA_FLG = ?"
                    + " AND B.A_UNIT_SYUTK_FLG = ?"
                    + " AND A.A_SIKENGRP_CD = B.A_SIKENGRP_CD"
                    + " AND A.A_GENYOU_FLG = ?"
                    + " AND B.A_US_KBN = ?"
                    + " AND NOT EXISTS"
                    + " (SELECT /*+ INDEX(B E_AUTO_OPE_N1) */"
                    + " 'x'"
                    + " FROM"
                    + " E_AUTO_OPE B"
                    + " WHERE"
                    + " A_SIKEN_NEXT_MDT > SYSDATE"
                    + " AND A.A_SOTI_ID=B.A_SOTI_ID)"
                    + ") AA,"
                    + " E_XFER X,"
                    + " E_CENT_TUSIN C"
                    // CWK2-0104MA 追加開始
                    + ", E_SIKENGROUP G"
                    // CWK2-0104MA 追加終了
                    + " WHERE X.A_XFER_ID = AA.A_XFER_ID"
                    + " AND X.A_GENYOU_FLG = ?"
                    + " AND C.A_CENTER_DIV_ID = X.A_CENTER_DIV_ID"
                    // CWK2-0104MA 修正開始
                    //+ " AND C.A_PATH_FLG = ?";
                    + " AND C.A_PATH_FLG = ?"
                    + " AND G.A_SIKENGRP_CD = AA.A_SIKENGRP_CD"
                    + " ORDER BY G.A_EXCL_FLG DESC";
                    // CWK2-0104MA 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public LostTargetMonitorEquipInfoJudgeGetDAO(String newUserId) {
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
        int index = 0;
        // CWK2-0109MA 追加開始
        LostTargetMonitorEquipInfoJudgeGetBO reqBo = (LostTargetMonitorEquipInfoJudgeGetBO)bo;

        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String lostStartTime = dateFormat.format(reqBo.getLostStartTime());
        ps.setString(++index, lostStartTime);
        ps.setString(++index, lostStartTime);
        // CWK2-0109MA 追加終了
        ps.setInt(++index, HeHuFlgConstants.RESTORATION);
        ps.setInt(++index, TikiTansiSbtCdConstants.REKKA_TEST);
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setInt(++index, UsKbnConstants.STATE_INFO);
        ps.setInt(++index, RekkaFlgConstants.FLAG_ON);
        ps.setInt(++index, RekkaFlgConstants.FLAG_ON);
        ps.setInt(++index, UnitSuSyutkFlgConstants.FLAG_OFF);
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setInt(++index, UsKbnConstants.STATE_INFO);
        ps.setInt(++index, GenyouFlgConstants.FLAG_ON);
        ps.setInt(++index, PathFlgConstants.CONNECT);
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
            LostTargetMonitorEquipInfoJudgeGetBO row = new LostTargetMonitorEquipInfoJudgeGetBO();
            ResultSetWrap wrap = new ResultSetWrap(rs);
            row.setSotiId(rs.getString("A_SOTI_ID"));
            row.setKsouchiRid(wrap.getLongNull("A_KSOUCHI_RID"));
            row.setShoriNo(rs.getString("A_SHORI_NO"));
            list.add(row);
        }
        return list;
    }
}
/*
 * $Log: LostTargetMonitorEquipInfoJudgeGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
