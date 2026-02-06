package jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.UpdatePublishingParameterBO;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.ChatteringCancelInfoBO;

/**
 * <p>[概 要] 統制措置者端末の多発警報設定解除情報を検索します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/08 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 上田 直樹
 * @author 2017/06/08 陳 ろ III-V1-5-1 変更
 * @see AbstractSelectDAO
 */
public final class SelectChatteringCancelCtrltermDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectChatteringCancelCtrltermDAO.java,v 1.2 2017/06/08 07:24:47 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "統制措置者端末多発警報解除対象検索処理";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectChatteringCancelCtrltermDAO.class);

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "SelectChatteringCancelCtrltermDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public SelectChatteringCancelCtrltermDAO(String newFunctionName, String newUserId) {
         super(newFunctionName, newUserId);
     }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/08 III-V1-5-1 変更。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        // III-V1-5-1 削除行
        //UpdatePublishingParameterBO param = (UpdatePublishingParameterBO)bo;

        StringBuffer sb = new StringBuffer();

        sb.append("SELECT ");
        sb.append(HINT + " ");
        sb.append("  CHAT.A_CHATTERING_ID ");
        sb.append(" ,CHAT.A_CHATT_SET_MDT ");
        sb.append(" ,CHAT.A_KEIHOU_CD ");
        sb.append(" ,CHAT.A_KEIHOU_NM ");
        sb.append(" ,CHAT.A_KEIHOUSBT_CD ");
        sb.append(" ,CHAT.A_KEIHO_SIBT_CD ");
        sb.append(" ,CHAT.A_KEIHO_SIST_CD ");
        sb.append(" ,CHAT.A_SOTI_ID ");
        sb.append(" ,CHAT.A_GEN_ID ");
        sb.append(" ,CHAT.A_TERM_ID ");
        sb.append(" ,CHAT.A_SETTEI_COMP_NM ");
        sb.append(" ,CHAT.A_SETTEI_BUMN_NM ");
        sb.append(" ,CHAT.A_SETTEI_NM ");
        sb.append(" ,RUSER.A_SITEN_CD ");
        sb.append(" ,RUSER.A_USERKBN_CD ");
        sb.append(" ,NVL(KOJINUSER.A_KOJIN_USER_ID, RUSER.A_USER_ID) A_USER_ID");
        sb.append(" ,KEIR.A_BILL_ID ");
        sb.append("FROM ");
        sb.append("  E_CHATTERING CHAT ");
        sb.append("  INNER JOIN E_TERM TERM ");
        sb.append("  ON  CHAT.A_TERM_ID = TERM.A_TERM_ID ");
        sb.append("  AND TERM.A_TERM_ID = ? ");
        sb.append("  AND TERM.A_TERM_POS_CD = " + TermPosCdConstants.BASIC + " ");
        sb.append("  AND TERM.A_USERKBN_CD = " + UserDivCdConstants.REGULATION_TERMINAL_USER + " ");
        // III-V1-5-1 変更行
        //sb.append("  INNER JOIN " + param.getUseSchemaName() + "E_KEIHOR KEIR ");
        sb.append("  INNER JOIN E_KEIHOR KEIR ");
        sb.append("  ON CHAT.A_GEN_ID = KEIR.A_KEIHO_ID ");

        // ユーザEn
        sb.append("LEFT JOIN ( ");
        sb.append("  SELECT DISTINCT ");
        sb.append("    A_SITEN_CD ");
        sb.append("   ,A_USER_ID ");
        sb.append("   ,A_TERM_ID ");
        sb.append("   ,A_USERKBN_CD ");
        sb.append("  FROM E_USER ");
        sb.append("  WHERE A_TERM_ID = ? ");
        sb.append("  AND   A_USERKBN_CD = " + UserDivCdConstants.REGULATION_TERMINAL_USER + ") RUSER ");
        sb.append("ON CHAT.A_TERM_ID = RUSER.A_TERM_ID ");
        sb.append("AND TERM.A_USERKBN_CD =RUSER.A_USERKBN_CD ");

        // 個人ユーザEn
        sb.append("LEFT JOIN  ( ");
        sb.append("  SELECT DISTINCT ");
        sb.append("    A_TERM_ID ");
        sb.append("   ,A_KOJIN_USER_ID ");
        sb.append("  FROM E_KOJIN_USER ");
        sb.append("  WHERE A_TERM_ID = ?) KOJINUSER ");
        sb.append("ON CHAT.A_TERM_ID = KOJINUSER.A_TERM_ID ");

        // 警報区分からの抽出条件
        sb.append("WHERE 1 > ( ");
        sb.append("  SELECT ");
        sb.append("    COUNT(*) ");
        sb.append("  FROM ( ");
        sb.append("    SELECT ");
        sb.append("      KKEI.A_KEIHOUSBT_CD ");
        sb.append("     ,KTIKI.A_TIKITANSISBT_CD ");
        sb.append("    FROM ( ");
        sb.append("      SELECT ");
        sb.append("        * ");
        sb.append("      FROM E_KANSI_KEIHOSBT ");
        sb.append("      WHERE A_TERM_ID = ? ");
        sb.append("      AND   A_USERKBN_CD = " + UserDivCdConstants.REGULATION_TERMINAL_USER + ") KKEI ");
        sb.append("    FULL OUTER JOIN ( ");
        sb.append("      SELECT ");
        sb.append("        * ");
        sb.append("      FROM E_KANSI_TIKISBT ");
        sb.append("      WHERE A_TERM_ID = ? ");
        sb.append("      AND   A_USERKBN_CD = " + UserDivCdConstants.REGULATION_TERMINAL_USER + ") KTIKI ");
        sb.append("    ON KKEI.A_TERM_ID = KTIKI.A_TERM_ID) SBT ");
        sb.append("    WHERE CHAT.A_KEIHOUSBT_CD = SBT.A_KEIHOUSBT_CD ");
        sb.append("    OR    KEIR.A_TIKITANSISBT_CD = SBT.A_TIKITANSISBT_CD)");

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

        UpdatePublishingParameterBO bo = (UpdatePublishingParameterBO)ibo;
        String termId = bo.getTermId();
        int index = 1;

        ps.setString(index++, termId);
        ps.setString(index++, termId);
        ps.setString(index++, termId);
        ps.setString(index++, termId);
        ps.setString(index++, termId);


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

            ChatteringCancelInfoBO row = new ChatteringCancelInfoBO();

            row.setChatteringId(rs.getLong("A_CHATTERING_ID"));
            row.setSetMdt(rs.getTimestamp("A_CHATT_SET_MDT"));
            row.setKeihouCd(rs.getInt("A_KEIHOU_CD"));
            row.setKeihouNm(rs.getString("A_KEIHOU_NM"));
            row.setKeihouSbtCd(rs.getInt("A_KEIHOUSBT_CD"));
            row.setKeihoSibtCd(rs.getInt("A_KEIHO_SIBT_CD"));
            row.setKeihoSistCd(rs.getInt("A_KEIHO_SIST_CD"));
            row.setSotiId(rs.getString("A_SOTI_ID"));
            row.setHaKeihoId(rs.getLong("A_GEN_ID"));
            row.setTermId(rs.getString("A_TERM_ID"));
            row.setSetteiCompNm(rs.getString("A_SETTEI_COMP_NM"));
            row.setSetteiBumnNm(rs.getString("A_SETTEI_BUMN_NM"));
            row.setSetteiNm(rs.getString("A_SETTEI_NM"));
            row.setSetKaiFlg(0);

            row.setHaSitenCd(rs.getInt("A_SITEN_CD"));
            row.setUserKbnCd(rs.getInt("A_USERKBN_CD"));
            row.setUserId(rs.getString("A_USER_ID"));
            row.setBillId(rs.getString("A_BILL_ID"));

            if (MHH.isDebug()) {
                MHH.debug(row.toString());
            }
            list.add(row);
        }
        return list;
    }
}

/*
 * $Log: SelectChatteringCancelCtrltermDAO.java,v $
 * Revision 1.2  2017/06/08 07:24:47  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */