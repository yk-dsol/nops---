package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.mureimreconnect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.xferpos.XferPosUpdateInfoBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 情報転送装置状態検索処理です。</p>
 * <p>[詳 細] 指定したセンタ接続装置、MURE通信状態判定CDのREUA番号を取得します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 */

public class XferPosSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: XferPosSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "情報転送装置状態検索処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "XferPosSelectDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public XferPosSelectDAO(String userId) {
        super(FUNCTION_NAME, userId);

    }

    /**
     * <p>[概 要] 実行するSQLを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {
        StringBuffer sb = new StringBuffer();
        sb.append ("SELECT ").append(HINT)
          .append     (" XFER.A_XFERUA_NO A_XFERUA_NO ")
          .append ("FROM ")
          .append     ("E_XFER XFER, ")
          .append     ("E_XFER_POS XPOS ")
          .append ("WHERE ")
          .append     ("XFER.A_CENTER_DIV_ID = ? ")
          .append     ("AND ")
          .append     ("XFER.A_XFER_ID = XPOS.A_XFER_ID ")
          .append     ("AND ")
          .append     ("XPOS.A_MURE_TUSHIN_CD = ? ")
          .append     ("AND ")
          .append     ("XFER.A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON);
        return sb.toString();
    }

    /**
     * <p>[概 要] SQLに値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps 値を設定するプリペアドステートメント
     * @param bo 値を保持しているビジネスオブジェクト
     * @return 値が設定されたプリペアドステートメント
     * @throws SQLException DBアクセスエラー
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject bo) throws SQLException {
        // 情報転送装置状態更新情報を受け取ります
        XferPosUpdateInfoBO reqBo = (XferPosUpdateInfoBO)bo;

        ps.setString(1, reqBo.getCenterDivId());         // センタ接続装置ID
        ps.setInt(2, reqBo.getMureTushinCondition());    // MURE通信状態判定CD
        return ps;
    }

    /**
     * <p>[概 要] SQL検索結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException DBアクセスエラー
     */
    protected List getResult(ResultSet rs) throws SQLException {
        ResultSetWrap rw = new ResultSetWrap(rs);
        List lst = new ArrayList();
        while (rs.next()) {
            lst.add(rw.getIntegerClass("A_XFERUA_NO"));
        }
        return lst;
    }

}
