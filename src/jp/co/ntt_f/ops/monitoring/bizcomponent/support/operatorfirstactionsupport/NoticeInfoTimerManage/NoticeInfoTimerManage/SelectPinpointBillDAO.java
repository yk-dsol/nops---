package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.NoticeInfoTimerManage.NoticeInfoTimerManage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.OracleDataFormatConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;

/**
 * <p>[概 要] アラーム対象警報を監視しているピンポイント端末のビルＩＤ一覧を取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/14 v3_2-35 新規
 *            2008/04/05 CW32-0438 SIバグ修正。</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/14 山田 直樹 初版
 * @author 2008/04/05 山田 直樹 CW32-0438 SIバグ修正
 */
public final class SelectPinpointBillDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectPinpointBillDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビルＩＤ検索処理";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SelectPinpointBillDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createSelHint("LEADING(TAISYO) INDEX(TAISYO E_ALM_TAISYO_MGT_N1) "
                + " INDEX(TERM1 E_PIN_PNT_N2) INDEX(TERM2 E_PIN_PNT_N1) INDEX(KEIHO E_KEIHO_P) "
                + " USE_NL(TERM1 TERM2 KEIHO) ", CLASS_NAME);

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectTermgroupBillDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
     public SelectPinpointBillDAO(String newUserId) {
         super(FUNCTION_NAME, newUserId);
     }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        InputNoticeInfoBO inputBO = (InputNoticeInfoBO)bo;

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(HINT + " ");
        sb.append(" DISTINCT ");
        sb.append(" TERM2.A_BILL_ID ");

        sb.append("FROM ");
        sb.append(" E_ALM_TAISYO_MGT TAISYO, ");
        sb.append(" E_PIN_PNT TERM1, ");
        sb.append(" E_PIN_PNT TERM2, ");
        sb.append(" E_KEIHO KEIHO ");

        sb.append("WHERE ");
        sb.append(" TAISYO.A_ALM_ID = ? AND ");
        sb.append(appendListCondition("TERM1.A_BILL_ID", inputBO.getBilItr()) + " AND ");
        sb.append(" TERM2.A_TERM_ID = TERM1.A_TERM_ID AND ");
        sb.append(" TAISYO.A_BILL_ID = TERM2.A_BILL_ID AND ");
        // CW32-0438 SI修正開始
        //sb.append(" TAISYO.A_ALM_THCHI_TIME  >=  TO_DATE(? , '"
        //        + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
        sb.append(" TAISYO.A_ALM_THCHI_TIME  >  TO_DATE(? , '"
                + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
        // CW32-0438 SI修正終了
        sb.append(" TAISYO.A_ENT_TIME  <  TO_DATE(? , '"
                + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
        sb.append(" KEIHO.A_KEIHO_ID = TAISYO.A_KEIHO_ID ");

        return sb.toString();
    }

    /**
     * <p>[概 要] リストで渡って来た条件をIN句の中に追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param columnName 条件をセットするカラム名
     * @param itr ビルリスト
     * @return リストに追加する条件
     */
    private String appendListCondition(String columnName, Iterator itr) {

        int i = 0;
        if (!(itr.hasNext())) {
            return "";
        }

        StringBuffer buf = new StringBuffer();
        buf.append(columnName + " IN (");

        while (itr.hasNext()) {
            buf.append(" '" + (String)itr.next() + "' ");
            if (!(itr.hasNext())) {
                buf.append(")");
            } else {
                buf.append(", ");
            }
        }

        return buf.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param ibo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject ibo) throws SQLException {

        InputNoticeInfoBO param = (InputNoticeInfoBO)ibo;

        int index = 1;
        ps.setLong(index++, param.getNoticeInfoId());
        ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));
        ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List list = new ArrayList();

        while (rs.next()) {
            Map rsMap = new HashMap();
            rsMap.put("A_BILL_ID", rs.getString("A_BILL_ID"));  // ビルＩＤ
            list.add(rsMap);
        }
        return list;
    }
}

/*
 * $Log: SelectPinpointBillDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */