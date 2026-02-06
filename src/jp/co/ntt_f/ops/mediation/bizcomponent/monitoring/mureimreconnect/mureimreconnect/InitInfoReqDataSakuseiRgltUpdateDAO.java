package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.mureimreconnect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSaFlgConstants;
import jp.co.ntt_f.ops.common.constants.DataSaStsConstants;
import jp.co.ntt_f.ops.common.constants.DataSasbtCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.GyoKiseiStsConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.xferpos.XferPosUpdateInfoBO;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] データ作成要求管理テーブル更新処理です。</p>
 * <p>[詳 細] 業務規制電文を受信した際に、データ作成要求管理の業務規制状態を規制中に更新します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 */

public class InitInfoReqDataSakuseiRgltUpdateDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitInfoReqDataSakuseiRgltUpdateDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ作成要求管理テーブル更新処理";

    /**
     * SELECT 文のヒント句です。
     */
    private static final String HINT_SEL = DBUtil.createSelHint("", "InitInfoReqDataSakuseiRgltUpdateDAO");

    /**
     * UPDATE 文のヒント句です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHint("", "InitInfoReqDataSakuseiRgltUpdateDAO");


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public InitInfoReqDataSakuseiRgltUpdateDAO(String userId) {
        super(FUNCTION_NAME, userId);

    }

    /**
     * <p>[概 要] ロック用のSQLを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 生成されたSQL
     */
    protected String createLockSql(IBusinessObject bo) {
        StringBuffer sb = new StringBuffer();
        sb.append("SELECT ").append(HINT_SEL).append(" A_DATA_SAKUSEI_ID ")
          .append("FROM ")
          .append    ("E_DATA_SAKUSEI ")
          .append("WHERE ")
          .append    ("A_DATA_SASBT_CD = ").append(DataSasbtCdConstants.RE_EN)
          .append    (" AND ")
          .append    ("A_DATA_SA_FLG = ").append(DataSaFlgConstants.IF_INSERT_UPDATE)
          .append    (" AND ")
          .append    ("A_DATA_SATBL_ID IN (")
          .append        ("SELECT ").append(" A_XFER_ID ")
          .append        ("FROM ")
          .append            ("E_XFER ")
          .append        ("WHERE ")
          .append            ("A_CENTER_DIV_ID = ?")
          .append            (" AND ")
          .append            ("A_XFERUA_NO = ?")
          .append            (" AND ")
          .append            ("A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON)
          .append        (")")
          .append    (" AND ")
          .append    ("(")
          .append        ("A_GYO_KISEI_STS = ").append(GyoKiseiStsConstants.FLAG_NON)
          .append        (" OR ")
          .append        ("A_GYO_KISEI_STS IS NULL")
          .append    (")")
          .append    (" AND ")
          .append    ("A_DATA_SA_STS IN (")
          .append        (DataSaStsConstants.DATA_MAKE_ACCEPT).append(", ")
          .append        (DataSaStsConstants.MONITOR_REQ_ACCEPT).append(", ")
          .append        (DataSaStsConstants.DATA_UPD_DURING).append(")")
          .append(" FOR UPDATE NOWAIT");
        return sb.toString();
    }

    /**
     * <p>[概 要] 実行するSQLを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 生成されたSQL
     */
    protected String createSql(IBusinessObject bo) {
        StringBuffer sb = new StringBuffer();
        sb.append("UPDATE ").append(HINT_UPD).append(" E_DATA_SAKUSEI ")
          .append("SET ")
          .append    ("A_GYO_KISEI_STS = ").append(GyoKiseiStsConstants.FLAG_ON).append(", ")
          .append    ("A_REC_TIMESTAMP = SYSDATE, ")
          .append    ("A_REC_UPDATE_ID = '").append(FunctionConstants.MURE_CONNECT_ID).append("' ")
          .append("WHERE ")
          .append    ("A_DATA_SASBT_CD = ").append(DataSasbtCdConstants.RE_EN)
          .append    (" AND ")
          .append    ("A_DATA_SA_FLG = ").append(DataSaFlgConstants.IF_INSERT_UPDATE)
          .append    (" AND ")
          .append    ("A_DATA_SATBL_ID IN (")
          .append        ("SELECT ").append(" A_XFER_ID ")
          .append        ("FROM ")
          .append            ("E_XFER ")
          .append        ("WHERE ")
          .append            ("A_CENTER_DIV_ID = ?")
          .append            (" AND ")
          .append            ("A_XFERUA_NO = ?")
          .append            (" AND ")
          .append            ("A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON)
          .append        (")")
          .append    (" AND ")
          .append    ("(")
          .append        ("A_GYO_KISEI_STS = ").append(GyoKiseiStsConstants.FLAG_NON)
          .append        (" OR ")
          .append        ("A_GYO_KISEI_STS IS NULL")
          .append    (")")
          .append    (" AND ")
          .append    ("A_DATA_SA_STS IN (")
          .append        (DataSaStsConstants.DATA_MAKE_ACCEPT).append(", ")
          .append        (DataSaStsConstants.MONITOR_REQ_ACCEPT).append(", ")
          .append        (DataSaStsConstants.DATA_UPD_DURING).append(")");
      return sb.toString();
    }

    /**
     * <p>[概 要] テーブルロック用の SQL のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setLockParameter
                    (PreparedStatement ps, IBusinessObject bo) throws SQLException {
        XferPosUpdateInfoBO param = (XferPosUpdateInfoBO)bo;
        ps.setString(1, param.getCenterDivId());
        ps.setInt(2, param.getXferuaNo());
        return ps;
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject bo) throws SQLException {
        // 情報転送装置状態更新情報を受け取ります
        XferPosUpdateInfoBO param = (XferPosUpdateInfoBO)bo;

        ps.setString(1, param.getCenterDivId());
        ps.setInt(2, param.getXferuaNo());
        return ps;
    }

}

/*
 * $Log: InitInfoReqDataSakuseiRgltUpdateDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
