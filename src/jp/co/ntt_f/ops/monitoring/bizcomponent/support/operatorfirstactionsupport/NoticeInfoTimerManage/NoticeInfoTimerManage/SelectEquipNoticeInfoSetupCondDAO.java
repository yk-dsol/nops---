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
import jp.co.ntt_f.ops.common.constants.OracleDataFormatConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.ResultNoticeInfoSetupCondBO;

/**
 * <p>[概 要] アラーム設定条件（条件区分が装置別）に一致するアラーム対象警報を取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/11 v3_2-35 新規
 *            2008/04/05 CW32-0438 SIバグ修正。</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/11 山田 直樹 初版
 * @author 2008/04/05 山田 直樹 CW32-0438 SIバグ修正
 */
public final class SelectEquipNoticeInfoSetupCondDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectEquipNoticeInfoSetupCondDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラーム対象警報（装置別）検索処理";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SelectEquipNoticeInfoSetupCondDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("LEADING(TAISYO) INDEX(TAISYO E_ALM_TAISYO_MGT_N1) "
            + " INDEX(TAISYO E_KEIHOR_P) USE_NL(TAISYO KEIHOR) ", CLASS_NAME);

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectEquipNoticeInfoSetupCondDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
     public SelectEquipNoticeInfoSetupCondDAO(String newUserId) {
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

        ResultNoticeInfoSetupCondBO setupCondBO = (ResultNoticeInfoSetupCondBO)bo;

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(HINT + " ");
        sb.append("  KEIHOR.A_KEIHO_ID ");

        sb.append("FROM ");
        sb.append("  E_KEIHOR KEIHOR, ");
        sb.append("  E_ALM_TAISYO_MGT TAISYO ");

        sb.append("WHERE ");
        sb.append("  TAISYO.A_ALM_ID = ? AND ");
        sb.append("  KEIHOR.A_KEIHO_ID = TAISYO.A_KEIHO_ID AND ");
        sb.append("  KEIHOR.A_BILL_ID = ? AND ");
        sb.append("  KEIHOR.A_SOTI_ID = ? AND ");
        // 処理対象区分がアラームタイマタイムアウト警報の場合
        if (setupCondBO.getProcKbnFlg() == ResultNoticeInfoSetupCondBO.TIMEOUT_NOTICE_INFO) {
            // CW32-0438 SI修正開始
            //sb.append("  TAISYO.A_ALM_THCHI_TIME  <  TO_DATE(? , '"
            //        + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') ");
            sb.append("  TAISYO.A_ALM_THCHI_TIME  <=  TO_DATE(? , '"
                    + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') ");
            // CW32-0438 SI修正終了
        // 処理対象区分が配信先アラームまとめ警報の場合
        } else {
            sb.append("  TAISYO.A_ENT_TIME  <  TO_DATE(? , '"
                    + OracleDataFormatConstants.ORACLE_DATE_FORMAT_FOR_TIMESTAMP + "') ");
        }

        // 警報種別ＣＤが条件として指定されている場合
        if (setupCondBO.isKeihousbtCd()) {
            sb.append(" AND KEIHOR.A_KEIHOUSBT_CD = ? ");
        }

        // 警報内容ＣＤが条件として指定されている場合
        if (setupCondBO.isKeihouCd()) {
            sb.append(" AND KEIHOR.A_KEIHOU_CD = ? ");
        }

        // 警報識別ＣＤが条件として指定されている場合
        if (setupCondBO.isKeihoSibtCd()) {
            sb.append(" AND KEIHOR.A_KEIHO_SIBT_CD = ? ");
        }

        // 警報識別詳細ＣＤが条件として指定されている場合
        if (setupCondBO.isKeihoSistCd()) {
            sb.append(" AND KEIHOR.A_KEIHO_SIST_CD = ? ");
        }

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

        ResultNoticeInfoSetupCondBO param = (ResultNoticeInfoSetupCondBO)ibo;

        int index = 1;
        ps.setLong(index++, param.getNoticeInfoId());
        ps.setString(index++, param.getBillId());
        ps.setString(index++, param.getSotiId());
        ps.setString(index++, new SimpleDateFormat("yyyyMMddHHmmss").format(param.getStartDt()));

        // 警報種別ＣＤが条件として指定されている場合
        if (param.isKeihousbtCd()) {
            ps.setInt(index++, param.getKeihousbtCd());
        }

        // 警報内容ＣＤが条件として指定されている場合
        if (param.isKeihouCd()) {
            ps.setInt(index++, param.getKeihouCd());
        }

        // 警報識別ＣＤが条件として指定されている場合
        if (param.isKeihoSibtCd()) {
            ps.setInt(index++, param.getKeihoSibtCd());
        }

        // 警報識別詳細ＣＤが条件として指定されている場合
        if (param.isKeihoSistCd()) {
            ps.setInt(index++, param.getKeihoSistCd());
        }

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
            String keihoId = String.valueOf(wrap.getLongClass("A_KEIHO_ID"));
            rsMap.put(keihoId, wrap.getLongClass("A_KEIHO_ID"));  // 警報ＩＤ
            list.add(rsMap);
        }
        return list;
    }
}

/*
 * $Log: SelectEquipNoticeInfoSetupCondDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */