package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.commonalarmnewest;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 初期ロード対象ビル情報取得処理です。</p>
 * <p>[詳 細] B系共有警報の削除処理で実行されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 梅崎 聡
 */

public class InitLoadBillSelect2DAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitLoadBillSelect2DAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "初期ロード対象ビル情報取得処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "InitLoadBillSelect2DAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public InitLoadBillSelect2DAO(String newUserId) {
        super(FUNCTION_NAME, newUserId);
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
          .append     ("KANNI_SYUU.A_KANNIRE_ID A_KANNIRE_ID, ")
          .append     ("KANNIRE.A_BILL_ID A_BILL_ID ")
          .append ("FROM ")
          .append     ("E_KANNI_SYUU KANNI_SYUU, ")
          .append     ("E_KANNIRE KANNIRE ")
          .append ("WHERE ")
          .append     ("KANNI_SYUU.A_XFER_ID = ? AND ")
          .append     ("KANNIRE.A_KANNIRE_ID = KANNI_SYUU.A_KANNIRE_ID AND ")
          .append     ("KANNIRE.A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON);

        return sb.toString();
    }

    /**
     * <p>[概 要] SQLにパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps 設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return 設定されたプリペアドステートメント
     * @throws SQLException DBアクセスエラー
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject bo) throws SQLException {
        DataReflectUpdateEventBO reqBo = (DataReflectUpdateEventBO)bo;

        int index = 0;
        ps.setString(++index, reqBo.getDataSatblId());  // データ作成対象ID
        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSetオブジェクト
     * @return 検索結果
     * @throws SQLException DBアクセスエラー
     */
    protected List getResult(ResultSet rs) throws SQLException {

        Map resultMap = null;

        ResultSetWrap rsw = new ResultSetWrap(rs);

        List lst = new ArrayList();
        while (rsw.next()) {

            resultMap = new HashMap();
            // ビルID
            resultMap.put("billId", rsw.getString("A_BILL_ID"));
            // 簡易REID
            resultMap.put("kannireId", rsw.getString("A_KANNIRE_ID"));

            lst.add(resultMap);
        }

        return lst;
    }

}

/*
 * $Log: InitLoadBillSelect2DAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
