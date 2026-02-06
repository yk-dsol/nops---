package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.NoticeInfoTimerManage.NoticeInfoTimerManage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;
import jp.co.ntt_f.ops.common.constants.OracleDataFormatConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.NoticeInfoPublishGetInfoBO;

/**
 * <p>[概 要] アラーム対象警報を監視している端末グループIDを取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/18 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/18 山田 直樹 初版
 */
public final class SelectTermgroupGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectTermgroupGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "端末グループＩＤ検索処理";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SelectTermgroupGetDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createSelHint("LEADING(TAISYO) INDEX(TAISYO E_ALM_TAISYO_MGT_N1) "
                + " INDEX(KOAREA1 E_KTERM_KOAREA_N3) INDEX(KOAREA2 E_KTERM_KOAREA_N1) "
                + " INDEX(KNS E_KNS_KEI_KBN_N1)  USE_NL(KOAREA1 KOAREA2 KNS) ", CLASS_NAME);

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectTermgroupGetDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
     public SelectTermgroupGetDAO(String newUserId) {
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

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(HINT + " ");
        sb.append(" DISTINCT ");
        sb.append(" KNS.A_TERM_GID ");

        sb.append("FROM ");
        sb.append(" E_ALM_TAISYO_MGT TAISYO, ");
        sb.append(" E_KTERM_KOAREA KOAREA1, ");
        sb.append(" E_KTERM_KOAREA KOAREA2, ");
        sb.append(" E_KNS_KEI_KBN KNS ");

        sb.append("WHERE ");
        sb.append(" TAISYO.A_ALM_ID = ? AND ");
        sb.append(" TAISYO.A_ENT_TIME  <  TO_DATE(? , '"
                + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') AND ");
        sb.append(" TAISYO.A_BILL_ID = ? AND ");
        sb.append(" TAISYO.A_BILL_ID = KOAREA1.A_BILL_ID AND ");
        sb.append(" KOAREA2.A_TERM_ID = KOAREA1.A_TERM_ID AND ");
        sb.append(" KNS.A_TERM_ID =  KOAREA1.A_TERM_ID AND ");
        sb.append(" KNS.A_KANSIP_CD = " + KansipCdConstants.USINGPATTERN + " ");

        return sb.toString();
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
        ps.setString(index++, param.getBillId());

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
        ResultSetWrap wrap = new ResultSetWrap(rs);

        while (wrap.next()) {
            Map rsMap = new HashMap();
            long groupId = wrap.getLongNull("A_TERM_GID");

            rsMap.put("A_TERM_GID", Long.toString(groupId));  // 端末グループＩＤ

            list.add(rsMap);
        }

        return list;
    }
}

/*
 * $Log: SelectTermgroupGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */