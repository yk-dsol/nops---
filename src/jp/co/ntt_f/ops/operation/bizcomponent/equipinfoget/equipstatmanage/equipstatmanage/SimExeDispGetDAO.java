package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// v3_2-35 追加行
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 画面表示数を取得します。</p>
 * <p>[詳 細] 要求管理Enより、定間隔計測又は運転状態情報収集をしている画面数を取得します。</p>
 * <p>[備 考] 特にありません。。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/11 CWK2-0011 SP 新規。</p>
 * <p>[履 歴] 2007/11/22 v3_2-35 変更。</p>
 * <p>Copyright(c) 2006,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/04/11 野崎 啓史 初版
 * @author 2007/11/22 野崎 啓史 v3_2-35 変更
 */

public class SimExeDispGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SimExeDispGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    // v3_2-35 変更開始
    ///**
    // * ヒント句です。
    // */
    //private static final String HINT = DBUtil.createSelHint("", "SimExeDispGetDAO");
    /**
     * 定間隔計測の場合のヒント句です。
     */
    private static final String HINT_REG = DBUtil.createSelHint("INDEX(E_REQUEST E_REQUEST_N9)", "SimExeDispGetDAO");

    /**
     * 運転状態情報の場合のヒント句です。
     */
    private static final String HINT_OPE = DBUtil.createSelHint("INDEX(E_REQUEST E_REQUEST_N1) ", "SimExeDispGetDAO");
    // v3_2-35 変更終了

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "画面表示数取得";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SimExeDispGetDAO(String newUserId) {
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
        // v3_2-35 変更開始
        //sb.append("SELECT ").append(HINT);
        sb.append("SELECT ");
        if (reqBo.getYoukyuSbt() == YoukyuSbtConstants.REG_INT_MEASUREMENT) {
            sb.append(HINT_REG);
        } else if (reqBo.getYoukyuSbt() == YoukyuSbtConstants.OPE_STATE_INFO_COLLECT) {
            sb.append(HINT_OPE);
        }
        // v3_2-35 変更終了
        sb.append    (" COUNT(DISTINCT A_TERM_ID || A_GAMEN_ID) CNT");

        sb.append(" FROM");
        if (reqBo.getGekijinFlg() != GekijinFlgConstants.USUALLY_OPERATION) {
            sb.append(" V_REQUEST");
        } else {
            sb.append(" E_REQUEST");
        }

        sb.append(" WHERE");
        sb.append    (" A_YOUKYU_SBT = ?");
        // v3_2-35 変更開始
        //sb.append    (" AND");
        //if (reqBo.getYoukyupId() == NullValueConstants.LONG_NULL) {
        //    sb.append(" A_YOKYUP_ID IS NULL");
        //} else {
        //    sb.append(" A_YOKYUP_ID IS NOT NULL");
        //}
        //sb.append    (" AND");
        //sb.append    (" A_GAMEN_ID IS NOT NULL");
        if (reqBo.getYoukyuSbt() == YoukyuSbtConstants.REG_INT_MEASUREMENT) {
            sb.append(" AND");
            if (reqBo.getYoukyupId() == NullValueConstants.LONG_NULL) {
                sb.append(" A_YOKYUP_ID IS NULL");
                sb.append(" AND");
                sb.append(" A_GAMEN_ID LIKE 'C0801%'");
            } else {
                sb.append(" A_YOKYUP_ID IS NOT NULL");
                sb.append(" AND");
                sb.append(" A_GAMEN_ID LIKE 'D0104%'");
            }
        } else if (reqBo.getYoukyuSbt() == YoukyuSbtConstants.OPE_STATE_INFO_COLLECT) {
            sb.append(" AND");
            if (reqBo.getYoukyupId() == NullValueConstants.LONG_NULL) {
                sb.append(" A_YOKYUP_ID IS NULL");
            } else {
                sb.append(" A_YOKYUP_ID IS NOT NULL");
            }
            sb.append(" AND");
            sb.append(" A_GAMEN_ID IS NOT NULL");
        }
        // v3_2-35 変更終了
        sb.append    (" AND");
        sb.append    (" A_TERM_ID IS NOT NULL");
        sb.append    (" AND");
        sb.append    (" A_HWEB_FLG = ").append(HWebFlgConstants.FLAG_OFF);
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
 * $Log: SimExeDispGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */