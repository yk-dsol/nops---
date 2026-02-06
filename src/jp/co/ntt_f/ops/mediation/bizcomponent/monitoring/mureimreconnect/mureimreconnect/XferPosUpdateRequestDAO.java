package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.mureimreconnect;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.MureTushinCdConstants;
import jp.co.ntt_f.ops.common.constants.ReTushinCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.xferpos.XferPosUpdateInfoBO;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 情報転送装置状態管理テーブル更新（要求中）処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/30 CWK2-0073 PT2 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 * @author 2006/06/30 野崎 啓史 CWK2-0073 PT2 故障対応
 */

public class XferPosUpdateRequestDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: XferPosUpdateRequestDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "情報転送装置状態管理テーブル更新（要求中）処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "XferPosUpdateRequestDAO");

    /**
     * 更新用のSQL文です。
     */
    private StringBuffer updateSQL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public XferPosUpdateRequestDAO(String userId) {
        super(FUNCTION_NAME, userId);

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
        sb.append ("UPDATE ").append(HINT).append(" E_XFER_POS ")
          .append     ("SET A_MURE_TUSHIN_CD = ").append(MureTushinCdConstants.REQUEST).append(", ")
          .append           ("A_RE_TUSHIN_CD = ").append(ReTushinCdConstants.WAIT_FOR_REQUEST).append(", ")
          .append          ("A_REC_TIMESTAMP = SYSDATE, ")
          .append          ("A_REC_UPDATE_ID = '").append(FunctionConstants.MURE_CONNECT_ID).append("' ")
          .append ("WHERE ")
          .append     ("A_XFER_ID IN ")
          .append         ("( SELECT A_XFER_ID FROM E_XFER ")
          .append            ("WHERE ")
          .append                ("A_CENTER_DIV_ID = ?")
          .append                (" AND ")
          .append                ("A_XFERUA_NO = ?")
          .append                (" AND ")
          .append                ("A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON).append(")")
          .append     (" AND ")
          .append         ("(")
          .append             ("A_MURE_TUSHIN_CD = ").append(MureTushinCdConstants.REGULATION)
          .append             (" AND (A_RE_TUSHIN_CD   = ").append(ReTushinCdConstants.REGULATION)
          .append                    (" OR ")
          .append                    ("A_RE_TUSHIN_CD   = ").append(ReTushinCdConstants.WAIT_FOR_REQUEST).append(")")
          .append             (" OR ")
          .append             ("A_MURE_TUSHIN_CD =").append(MureTushinCdConstants.MURE_CONNECT)
          .append             (" AND ")
          .append             ("A_RE_TUSHIN_CD = ").append(ReTushinCdConstants.MURE_CONNECT)
          // CWK2-0073PT2 追加開始
          .append             (" OR ")
          .append             ("A_MURE_TUSHIN_CD =").append(MureTushinCdConstants.NOT_INSTALLED)
          .append             (" AND ")
          .append             ("A_RE_TUSHIN_CD = ").append(ReTushinCdConstants.NOT_INSTALLED)
          // CWK2-0073PT2 追加終了
          .append         (")");
        return sb.toString();
    }

    /**
     * <p>[概 要] SQLに値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps 値を設定するプリペアドステートメント
     * @param bo 値が格納されているビジネスオブジェクト
     * @return 値を設定したプリペアドステートメント
     * @throws SQLException DBアクセスエラー
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject bo) throws SQLException {
        // 情報転送装置状態更新情報を受け取ります
        XferPosUpdateInfoBO reqBo = (XferPosUpdateInfoBO)bo;

        ps.setString(1, reqBo.getCenterDivId()); // センタ接続装置ID
        ps.setInt(2, reqBo.getXferuaNo());       // REUA番号
        return ps;
    }

}

/*
 * $Log: XferPosUpdateRequestDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
