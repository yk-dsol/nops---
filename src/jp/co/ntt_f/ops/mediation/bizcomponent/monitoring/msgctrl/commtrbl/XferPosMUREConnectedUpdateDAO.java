package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.commtrbl;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.MureTushinCdConstants;
import jp.co.ntt_f.ops.common.constants.ReTushinCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 情報転送装置状態テーブル更新（要求中）処理です。</p>
 * <p>[詳 細] 対象となるセンタ接続装置のMURE通信状態判定CDを要求中から接続済みに更新します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 */

public class XferPosMUREConnectedUpdateDAO extends AbstractUpdateDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: XferPosMUREConnectedUpdateDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "情報転送装置状態テーブル更新（要求中）";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createUpdHint("", "XferPosMUREConnectedUpdateDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public XferPosMUREConnectedUpdateDAO() {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
    public XferPosMUREConnectedUpdateDAO(String newFunctionName,
            String newUserId) {
        super(newFunctionName, newUserId);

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
        sb.append("UPDATE ").append(HINT)
          .append    (" E_XFER_POS")
          .append(" SET")
          .append    (" A_MURE_TUSHIN_CD = ").append(MureTushinCdConstants.CONNECTED).append(",")
          .append    (" A_RE_TUSHIN_CD = ").append(ReTushinCdConstants.REQUEST).append(",")
          .append    (" A_REC_TIMESTAMP = SYSDATE,")
          .append    (" A_REC_UPDATE_ID = '").append(FunctionConstants.COMM_TRBL_ID).append("'")
          .append(" WHERE")
          .append    (" A_MURE_TUSHIN_CD = ").append(MureTushinCdConstants.REQUEST)
          .append    (" AND")
          .append    (" A_XFER_ID IN (")
          .append        (" SELECT")
          .append            (" A_XFER_ID")
          .append        (" FROM")
          .append            (" E_XFER")
          .append        (" WHERE")
          .append            (" A_CENTER_DIV_ID = ?")
          .append            (" AND")
          .append            (" A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON)
          .append    (" )");
        return sb.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo パラメタ設定用のビジネスオブジェクト
     * @return パラメタ設定済みのプリペアドステートメント
     * @throws SQLException DBアクセスエラー
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject bo) throws SQLException {
        CenterDivId cent = (CenterDivId)bo;
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        psWrap.setString(1, cent.getValue());   // 1 センタ接続装置ID

        return ps;
    }

}

/*
 * $Log: XferPosMUREConnectedUpdateDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
