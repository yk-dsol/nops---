package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.substrttrbl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.message.eis.AbstractMureMessage;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] センタ接続装置配下のRE情報を取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 */

public class FlwREInfoSelectDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FlwREInfoSelectDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "センタ接続装置配下RE情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "FlwREInfoSelectDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public FlwREInfoSelectDAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);

    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 作成されたSQL
     */
    protected String createSql(IBusinessObject bo) {
        StringBuffer sb = new StringBuffer();
        sb.append ("SELECT ");
        sb.append     ("A_XFERUA_NO ");
        sb.append ("FROM ");
        sb.append     ("E_XFER ");
        sb.append ("WHERE ");
        sb.append     ("A_CENTER_DIV_ID = ? ");
        sb.append     ("AND ");
        sb.append     ("A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sb.append     (" ");
        sb.append ("ORDER BY ");
        sb.append     ("A_XFERUA_NO ");
        return sb.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメータ設定前のプリペアドステートメント
     * @param bo パラメータが格納されているビジネスオブジェクト
     * @return パラメータ設定済みのプリペアドステートメント
     * @throws SQLException DBエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject bo) throws SQLException {
        AbstractMureMessage absMsg = (AbstractMureMessage)bo;
        ps.setString(1, absMsg.getCenterDivId().toString());    // センタ接続装置ID
        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs パラメータを設定したプリペアドステートメント
     * @return 検索結果
     * @throws SQLException DBエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {
        List lst = new ArrayList();
        ResultSetWrap rw = new ResultSetWrap(rs);
        while (rw.next()) {
            lst.add(rw.getShortClass("A_XFERUA_NO"));    // 情報転送装置UA
        }
        return lst;
    }

}
/*
 * $Log: FlwREInfoSelectDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
