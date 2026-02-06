package jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.NoticeInfoTimerManage.NoticeInfoTimerManage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.operatorfirstactionsupport.common.ResultNoticeInfoSetupCondBO;

/**
 * <p>[概 要] アラーム設定条件を取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/09 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/09 山田 直樹 初版
 */
public final class SelectNoticeInfoSetupCondDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectNoticeInfoSetupCondDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラーム設定条件検索処理";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SelectNoticeInfoSetupCondDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("INDEX(SETJO E_SYALM_SET_JO_U2) ", CLASS_NAME);

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectNoticeInfoSetupCondDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
     public SelectNoticeInfoSetupCondDAO(String newUserId) {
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
        sb.append("  SETJO.A_JOKEN_KBN, ");
        sb.append("  SETJO.A_SISNKAI_BILL_CDW, ");
        sb.append("  SETJO.A_SISNKAI_SOT_CDW, ");
        sb.append("  SETJO.A_SOTIGN_CDW, ");
        sb.append("  SETJO.A_SOTISBT_CDW, ");
        sb.append("  SETJO.A_BILL_IDW, ");
        sb.append("  SETJO.A_SOTI_IDW, ");
        sb.append("  SETJO.A_KEIHOUSBT_CDW, ");
        sb.append("  SETJO.A_KEIHOU_CDW, ");
        sb.append("  SETJO.A_KEIHO_SIBT_CDW, ");
        sb.append("  SETJO.A_KEIHO_SIST_CDW, ");
        sb.append("  SETJO.A_TAIOUBUNRUI_CDW ");

        sb.append("FROM ");
        sb.append("  E_SYALM_SET_JO SETJO ");

        sb.append("WHERE ");
        sb.append("  SETJO.A_ALM_ID = ? ");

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
            ResultNoticeInfoSetupCondBO row = new ResultNoticeInfoSetupCondBO();

            // 条件区分
            row.setJokenKbn(wrap.getIntNull("A_JOKEN_KBN"));
            // ビル資産管理会社ＣＤ（ウィザード条件設定）
            row.setBSisnkaiCd(wrap.getIntNull("A_SISNKAI_BILL_CDW"));
            // 装置資産管理会社ＣＤ（ウィザード条件設定）
            row.setSSisnkaiCd(wrap.getIntNull("A_SISNKAI_SOT_CDW"));
            // 装置群ＣＤ（ウィザード条件設定）
            row.setSotignCd(wrap.getBigDecimal("A_SOTIGN_CDW"));
            // 装置種別群ＣＤ（ウィザード条件設定）
            row.setSotisbtCd(wrap.getBigDecimal("A_SOTISBT_CDW"));
            // ビルＩＤ（ウィザード条件設定）
            row.setBillId(wrap.getString("A_BILL_IDW"));
            // 監視装置ＩＤ（ウィザード条件設定）
            row.setSotiId(wrap.getString("A_SOTI_IDW"));
            // 警報種別ＣＤ（ウィザード条件設定）
            row.setKeihousbtCd(wrap.getIntNull("A_KEIHOUSBT_CDW"));
            // 警報内容ＣＤ（ウィザード条件設定）
            row.setKeihouCd(wrap.getIntNull("A_KEIHOU_CDW"));
            // 警報識別ＣＤ（ウィザード条件設定）
            row.setKeihoSibtCd(wrap.getIntNull("A_KEIHO_SIBT_CDW"));
            // 警報識別詳細ＣＤ（ウィザード条件設定）
            row.setKeihoSistCd(wrap.getIntNull("A_KEIHO_SIST_CDW"));
            // 対応分類ＣＤ（ウィザード条件設定）
            row.setTaioubunruiCd(wrap.getIntNull("A_TAIOUBUNRUI_CDW"));

            if (MHH.isDebug()) {
                MHH.debug(row.toString());
            }

            list.add(row);
        }

        return list;
    }
}

/*
 * $Log: SelectNoticeInfoSetupCondDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */