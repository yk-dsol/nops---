package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.commtrbl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.MureTushinCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] MURE通信状態要求待ち情報転送装置検索処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 */

public class MUREConnReqXferSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MUREConnReqXferSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "MURE通信状態要求待ち情報転送装置検索";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "MUREConnReqXferSelectDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MUREConnReqXferSelectDAO() {
        this(FUNCTION_NAME, null);
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 設定する実行機能名
     * @param newUserId ユーザID
     */
    public MUREConnReqXferSelectDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }

    /**
     * <p>[概 要] 実行するSQL文を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 生成されたSQL
     */
    protected String createSql(IBusinessObject bo) {
        StringBuffer sb = new StringBuffer();
        sb.append ("SELECT ").append(HINT)
          .append     (" COUNT(E_XFER_POS.A_XFER_ID) COUNT")
          .append (" FROM")
          .append     (" E_XFER,")
          .append     (" E_XFER_POS")
          .append (" WHERE")
          .append     (" E_XFER_POS.A_MURE_TUSHIN_CD = ").append(MureTushinCdConstants.WAIT_FOR_REQUEST)
          .append     (" AND")
          .append     (" E_XFER.A_XFER_ID = E_XFER_POS.A_XFER_ID")
          .append     (" AND")
          .append     (" E_XFER.A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON)
          .append     (" AND")
          .append     (" E_XFER.A_CENTER_DIV_ID = ?");
        return sb.toString();
    }

    /**
     * <p>[概 要] SQLにパラメータをセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメータを設定するプリペアドステートメント
     * @param bo パラメータ設定用のビジネスオブジェクト
     * @return パラメータが設定されたプリペアドステートメント
     * @throws SQLException DBアクセスエラー時
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject bo) throws SQLException {
        String cent = ((CenterDivId)bo).getValue();
        ps.setString(1, cent);    // センタ接続装置ID
        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果から取得したリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs SQL実行結果
     * @return 実行結果から取得したリスト
     * @throws SQLException DBアクセスエラー時
     */
    protected List getResult(ResultSet rs) throws SQLException {
        ResultSetWrap rsWrap = new ResultSetWrap(rs);
        List ret = new ArrayList();
        while (rsWrap.next()) {
            ret.add(rsWrap.getIntegerClass("COUNT"));
        }
        return ret;
    }

}

/*
 * $Log: MUREConnReqXferSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
