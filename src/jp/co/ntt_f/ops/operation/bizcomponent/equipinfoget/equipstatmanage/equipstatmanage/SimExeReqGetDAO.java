package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
// v3_2-35 追加行
import jp.co.ntt_f.ops.common.constants.GamenIdConstants;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 要求数を取得します。</p>
 * <p>[詳 細] 要求管理Enより、定間隔計測又は運転状態情報収集をしている要求数を取得します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/11 CWK2-0011 SP 新規。</p>
 * <p>[履 歴] 2006/05/02 CWK2-0023 SP 対応。</p>
 * <p>[履 歴] 2006/05/30 CWK2-0097 PT2 対応。</p>
 * <p>[履 歴] 2007/11/22 v3_2-35 変更。</p>
 * <p>Copyright(c) 2006,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史 初版
 * @author 2006/05/02 野崎 啓史 CWK2-0023 SP 故障対応
 * @author 2006/05/30 野崎 啓史 CWK2-0097 PT2 バグ修正
 * @author 2007/11/22 野崎 啓史 v3_2-35 変更
 */

public class SimExeReqGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SimExeReqGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    // v3_2-35 変更行
    //private static final String HINT = DBUtil.createSelHint("", "SimExeReqGetDAO");
    private static final String HINT = DBUtil.createSelHint("INDEX(E_REQUEST E_REQUEST_N1)", "SimExeReqGetDAO");

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "要求数取得";

    // v3_2-35 削除開始
    ///**
    // * ユニット集計の画面IDです。
    // */
    //private static final String GAMEN_ID_UNIT = "C050200000000";

    ///**
    // * 劣化試験情報取得の画面IDです。
    // */
    //private static final String GAMEN_ID_LOST = "C050300000000";
    // v3_2-35 削除終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SimExeReqGetDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);

    }

    /**
     * <p>[概 要] 実行するSQLを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 生成されたSQL
     */
    protected String createSql(IBusinessObject bo) {

        SimExeReqCheckBO reqBo = (SimExeReqCheckBO)bo;

        StringBuffer sb = new StringBuffer();
        sb.append("SELECT ").append(HINT);
        if (reqBo.getYoukyuSbt() == YoukyuSbtConstants.REG_INT_MEASUREMENT) {
            sb.append(" COUNT(DISTINCT A_BILL_ID) CNT");
        } else if (reqBo.getYoukyuSbt() == YoukyuSbtConstants.OPE_STATE_INFO_COLLECT) {
            sb.append(" COUNT(DISTINCT A_SOTI_ID) CNT");
        }

        sb.append(" FROM");
        if (reqBo.getGekijinFlg() != GekijinFlgConstants.USUALLY_OPERATION) {
            sb.append(" V_REQUEST");
        } else {
            sb.append(" E_REQUEST");
        }

        sb.append(" WHERE");
        sb.append    (" A_YOUKYU_SBT = ?");
        // v3_2-35 削除行
        //if (reqBo.getYoukyuSbt() == YoukyuSbtConstants.REG_INT_MEASUREMENT) {
            sb.append    (" AND");
            if (reqBo.getYoukyupId() == NullValueConstants.LONG_NULL) {
                sb.append    (" A_YOKYUP_ID IS NULL");
            } else {
                sb.append    (" A_YOKYUP_ID IS NOT NULL");
            }
        // v3_2-35 削除行
        //}

        if (reqBo.getYoukyuSbt() == YoukyuSbtConstants.REG_INT_MEASUREMENT) {
            sb.append(" AND");
            sb.append(" A_TEIKAN_KID IS NOT NULL");
            sb.append(" AND");
            sb.append(" A_BILL_ID <> ?");
        }

        if (reqBo.getYoukyuSbt() == YoukyuSbtConstants.OPE_STATE_INFO_COLLECT) {
            sb.append(" AND");
            sb.append(" A_SOTI_ID <> ?");
            sb.append(" AND");
            // v3_2-35 変更開始
            //sb.append(" A_GAMEN_ID NOT IN ('").append(GAMEN_ID_UNIT)
            //  .append("','").append(GAMEN_ID_LOST).append("')");
            sb.append(" A_GAMEN_ID NOT IN ('")
              .append(GamenIdConstants.UNIT_GAMEN)
              .append("', '")
              .append(GamenIdConstants.LOST_GAMEN)
              .append("', '")
              .append(GamenIdConstants.BATT_GAMEN)
              .append("')");
            // v3_2-35 変更終了
        }

        return sb.toString();
    }

    /**
     * <p>[概 要] SQLにパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps 値を設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return 値が設定されたプリペアドステートメント
     * @throws SQLException DBアクセスエラーの場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject bo) throws SQLException {

        SimExeReqCheckBO reqBo = (SimExeReqCheckBO)bo;

        ps.setInt(1, reqBo.getYoukyuSbt()); // 要求種別CD
        if (reqBo.getYoukyuSbt() == YoukyuSbtConstants.REG_INT_MEASUREMENT) {
            ps.setString(2, reqBo.getBillId()); // ビルID
        }
        if (reqBo.getYoukyuSbt() == YoukyuSbtConstants.OPE_STATE_INFO_COLLECT) {
            ps.setString(2, reqBo.getSotiId()); // 監視装置ID
        }
        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException DBアクセスエラーの場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList list = new ArrayList();
        if (rs.next()) {
            list.add(new Integer(rs.getInt("CNT")));
        }

        return list;
    }

}

/*
 * $Log: SimExeReqGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */