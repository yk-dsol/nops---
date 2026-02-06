package jp.co.ntt_f.ops.operation.bizcomponent.support.alarm.alarmsetuplist;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.AlmSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.support.alarm.alarmsetuplist.AlarmSetupListBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] アラーム設定一覧のデータアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 李 昭連
 */
public class AlarmSetupListDAO implements ISelectDataAccessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmSetupListDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
       = MessageHandlerUtil.getMessageHandlingHelper(AlarmSetupListDAO.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "アラーム設定一覧データアクセスオブジェクト";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "AlarmSetupListDAO");

    /**
     * 検索用の SQL 文です。
     */
    private static final String SELECT_SQL = "SELECT" + HINT
        +    "alm.A_ALMS_ID, "
        +    "alm.A_TAIOU_ID, "
        +    "alm.A_ALM_SBT, "
        +    "alm.A_ALM_NM, "
        +    "alm.A_ALM_KIDO_FLG, "
        +    "glv3.A_ALM_KIDO_FLG A_ALM_KIDO_FLG_EX, "
        +    "glv3.A_ALMKIDOUMEI, "
        +    "alm.A_KEIHOU_CD, "
        +    "keisonai.A_KEISOKU_CD A_KEISOKU_CD_EX, "
        +    "keinai.A_KEIHOU_CD A_KEIHOU_CD_EX, "
        +    "DECODE(alm.A_ALM_KIDO_FLG, 2, keisonai.A_KEISOKU_NM, keinai.A_KEIHOU_NM) A_KEIHOU_NM, "
        +    "alm.A_KEIHOUSBT_CD, "
        +    "keishu.A_KEIHOUSBT_CD A_KEIHOUSBT_CD_EX, "
        +    "keishu.A_KEIHOUSBT_NM, "
        +    "alm.A_KEIHO_SIBT_CD, "
        +    "glv1.A_KEIHO_SHIKIBETSU_CD, "
        +    "glv1.A_KEIHO_SHIKIBETSU_NM, "
        +    "alm.A_KEIHO_SIST_CD, "
        +    "glv2.A_KEIHO_SHIKIBETSU_SHOSAI_CD, "
        +    "glv2.A_KEIHO_SHIKIBETSU_SHOSAI_NM, "
        +    "alm.A_SINCYOKU_S_CD, "
        +    "kaisi_shinchoku.A_TAIOUSHINCHOKU_KAISI_CD, "
        +    "kaisi_shinchoku.A_TAIOUSHINCHOKU_KAISI_NM, "
        +    "alm.A_ST_ED_S_FLG, "
        +    "alm.A_SINCYOKU_E_CD, "
        +    "shuryo_shinchoku.A_TAIOUSHINCHOKU_SHURYO_CD A_TAIOUSHINCHOKU_SHURYO_CD, "
        +    "shuryo_shinchoku.A_TAIOUSHINCHOKU_SHURYO_NM, "
        +    "alm.A_ST_ED_E_FLG,  "
        +    "alm.A_KANNI_KIDO_MDT, "
        +    "alm.A_TUCHI_INTVAL, "
        +    "alm.A_TUCHI_MTM, "
        +    "alm.A_ORIKAE_FLG, "
        +    "alm.A_TUCHI_NM "
        +  "FROM "
        +    "E_ALM alm, "
        +    "E_KEIHOU_NAIYO keinai, "
        +    "E_KEISOKUNAIYO keisonai, "
        +    "E_KEIHOUSBT keishu, "
        +    "(SELECT "
        +       "E_MULTIPURP_CODE.A_CODE_PROP A_KEIHO_SHIKIBETSU_CD, "
        +       "E_MULTIPURP_CODE.A_CODE_PROP_NM A_KEIHO_SHIKIBETSU_NM "
        +    "FROM "
        +       "E_MULTIPURP_CODE "
        +    "WHERE "
        +       "E_MULTIPURP_CODE.A_MULTCODE_ID = '001006') glv1, "
        +    "(SELECT "
        +       "E_MULTIPURP_CODE.A_CODE_PROP A_KEIHO_SHIKIBETSU_SHOSAI_CD, "
        +       "E_MULTIPURP_CODE.A_CODE_PROP_NM A_KEIHO_SHIKIBETSU_SHOSAI_NM "
        +    "FROM "
        +       "E_MULTIPURP_CODE "
        +    "WHERE "
        +       "E_MULTIPURP_CODE.A_MULTCODE_ID = '001007') glv2, "
        +    "(SELECT "
        +       "E_SINCYOKU .A_SINCYOKU_CD  A_TAIOUSHINCHOKU_KAISI_CD, "
        +       "E_SINCYOKU .A_SINCYOKU_NM  A_TAIOUSHINCHOKU_KAISI_NM "
        +    "FROM "
        +       "E_SINCYOKU) kaisi_shinchoku , "
        +    "(SELECT "
        +       "E_MULTIPURP_CODE.A_CODE_PROP  A_ALM_KIDO_FLG, "
        +       "E_MULTIPURP_CODE.A_CODE_PROP_NM A_ALMKIDOUMEI "
        +    "FROM "
        +       "E_MULTIPURP_CODE "
        +    "WHERE "
        +       "E_MULTIPURP_CODE.A_MULTCODE_ID = '003002') glv3, "
        +    "(SELECT "
        +       "E_SINCYOKU .A_SINCYOKU_CD  A_TAIOUSHINCHOKU_SHURYO_CD, "
        +       "E_SINCYOKU .A_SINCYOKU_NM  A_TAIOUSHINCHOKU_SHURYO_NM  "
        +    "FROM "
        +       "E_SINCYOKU) shuryo_shinchoku "
        +  "WHERE "
        +    "alm.A_TAIOU_ID  = ? and "
        +    "((alm.A_TERM_ID  = ?  and alm.A_ALM_SBT = " + AlmSbtCdConstants.CD_ALM + ") "
        +    " or (alm.A_ALM_SBT = " + AlmSbtCdConstants.CD_SYSTEM + " )) and "
        +    "alm.A_KEIHOU_CD = keinai.A_KEIHOU_CD(+) and "
        +    "alm.A_KEIHOU_CD = keisonai.A_KEISOKU_CD(+) and "
        +    "alm.A_KEIHOUSBT_CD = keishu.A_KEIHOUSBT_CD(+) and "
        +    "alm.A_KEIHO_SIBT_CD = glv1.A_KEIHO_SHIKIBETSU_CD(+) and "
        +    "alm.A_KEIHO_SIST_CD = glv2.A_KEIHO_SHIKIBETSU_SHOSAI_CD(+) and "
        +    "alm.A_SINCYOKU_S_CD = kaisi_shinchoku.A_TAIOUSHINCHOKU_KAISI_CD(+) and "
        +    "alm.A_ALM_KIDO_FLG  = glv3.A_ALM_KIDO_FLG(+) and "
        +    "alm.A_SINCYOKU_E_CD = shuryo_shinchoku.A_TAIOUSHINCHOKU_SHURYO_CD(+) "
        +    "ORDER BY A_ALM_SBT, A_ALMS_ID ";

    /**
     * <p>[概 要] 検索処理を行うメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection select(DBConnection conn, IBusinessObject bo)
        throws SQLException {

        PreparedStatement pstmt = null;
        ResultSet rs = null;
        ArrayList list = new ArrayList();
        HashMap record  = null;

        // リクエストを取得
        AlarmSetupListBO req = (AlarmSetupListBO)bo;
        try {
            pstmt = conn.prepareStatement(SELECT_SQL);
            pstmt.setLong(1, req.getTaiouId());
            pstmt.setString(2, req.getTermId());
            // 検索を実行
            rs = pstmt.executeQuery();

            // 検索結果をBOに格納
            while (rs.next()) {
                record = new HashMap();

                record.put(AlarmSetupListBO.SETLIST_A_TAIOU_ID, rs.getString("A_TAIOU_ID"));
                record.put(AlarmSetupListBO.SETLIST_A_ALMS_ID, rs.getString("A_ALMS_ID"));
                record.put(AlarmSetupListBO.SETLIST_A_ALM_SBT, rs.getString("A_ALM_SBT"));
                record.put(AlarmSetupListBO.SETLIST_A_ALM_NM, rs.getString("A_ALM_NM"));
                record.put(AlarmSetupListBO.SETLIST_A_ALM_KIDO_FLG, rs.getString("A_ALM_KIDO_FLG"));
                // A_ALMKIDOUMEI
                String almKido1 = rs.getString("A_ALMKIDOUMEI");
                String almKido2 = rs.getString("A_ALM_KIDO_FLG_EX");
                String almKido3 = rs.getString("A_ALM_KIDO_FLG");
                record.put(AlarmSetupListBO.SETLIST_A_ALMKIDOUMEI, this.getFullEscapedString(almKido1, almKido2, almKido3, 1));

                record.put(AlarmSetupListBO.SETLIST_A_KEIHOU_CD, rs.getString("A_KEIHOU_CD"));

                // A_KEIHOU_NM
                String a1 = rs.getString("A_KEIHOU_NM");
                String b1;
                String c1 = rs.getString("A_KEIHOU_CD");

                if ("2".equals(almKido3)) {
                    b1 = rs.getString("A_KEISOKU_CD_EX");
                } else {
                    b1 = rs.getString("A_KEIHOU_CD_EX");
                 }
                record.put(AlarmSetupListBO.SETLIST_A_KEIHOU_NM, this.getFullEscapedString(a1, b1, c1, 1));

                record.put(AlarmSetupListBO.SETLIST_A_KEIHOUSBT_CD, rs.getString("A_KEIHOUSBT_CD"));
                // A_KEIHOUSBT_NM
                String keihousbt1 = rs.getString("A_KEIHOUSBT_NM");
                String keihousbt2 = rs.getString("A_KEIHOUSBT_CD_EX");
                String keihousbt3 = rs.getString("A_KEIHOUSBT_CD");
                record.put(AlarmSetupListBO.SETLIST_A_KEIHOUSBT_NM, this.getFullEscapedString(keihousbt1, keihousbt2, keihousbt3, 1));

                record.put(AlarmSetupListBO.SETLIST_A_KEIHO_SIBT_CD, rs.getString("A_KEIHO_SIBT_CD"));
                // A_KEIHO_SHIKIBETSU_NM
                String keiho1 = rs.getString("A_KEIHO_SHIKIBETSU_NM");
                String keiho2 = rs.getString("A_KEIHO_SHIKIBETSU_CD");
                String keiho3 = rs.getString("A_KEIHO_SIBT_CD");
                record.put(AlarmSetupListBO.SETLIST_A_KEIHO_SIBT_NM, this.getFullEscapedString(keiho1, keiho2, keiho3, 1));

                record.put(AlarmSetupListBO.SETLIST_A_KEIHO_SIST_CD, rs.getString("A_KEIHO_SIST_CD"));
                // A_KEIHO_SHIKIBETSU_SHOSAI_NM
                String keihoShosai1 = rs.getString("A_KEIHO_SHIKIBETSU_SHOSAI_NM");
                String keihoShosai2 = rs.getString("A_KEIHO_SHIKIBETSU_SHOSAI_CD");
                String keihoShosai3 = rs.getString("A_KEIHO_SIST_CD");
                record.put(AlarmSetupListBO.SETLIST_A_KEIHO_SIST_NM, this.getFullEscapedString(keihoShosai1, keihoShosai2, keihoShosai3, 1));

                record.put(AlarmSetupListBO.SETLIST_A_SINCYOKU_S_CD, rs.getString("A_SINCYOKU_S_CD"));
                // A_TAIOUSHINCHOKU_KAISI_NM
                String taiou1 = rs.getString("A_TAIOUSHINCHOKU_KAISI_NM");
                String taiou2 = rs.getString("A_TAIOUSHINCHOKU_KAISI_CD");
                String taiou3 = rs.getString("A_SINCYOKU_S_CD");
                record.put(AlarmSetupListBO.SETLIST_A_SINCYOKU_S_NM, this.getFullEscapedString(taiou1, taiou2, taiou3, 1));

                record.put(AlarmSetupListBO.SETLIST_A_ST_ED_S_FLG, rs.getString("A_ST_ED_S_FLG"));
                record.put(AlarmSetupListBO.SETLIST_A_SINCYOKU_E_CD, rs.getString("A_SINCYOKU_E_CD"));
                // A_TAIOUSHINCHOKU_SHURYO_NM
                String taiouE1 = rs.getString("A_TAIOUSHINCHOKU_SHURYO_NM");
                String taiouE2 = rs.getString("A_TAIOUSHINCHOKU_SHURYO_CD");
                String taiouE3 = rs.getString("A_SINCYOKU_E_CD");
                record.put(AlarmSetupListBO.SETLIST_A_SINCYOKU_E_NM, this.getFullEscapedString(taiouE1, taiouE2, taiouE3, 1));

                record.put(AlarmSetupListBO.SETLIST_A_ST_ED_E_FLG, rs.getString("A_ST_ED_E_FLG"));
                record.put(AlarmSetupListBO.SETLIST_A_KANNI_KIDO_MDT, rs.getString("A_KANNI_KIDO_MDT"));
                record.put(AlarmSetupListBO.SETLIST_A_TUCHI_INTVAL, rs.getString("A_TUCHI_INTVAL"));
                record.put(AlarmSetupListBO.SETLIST_A_TUCHI_MTM, rs.getString("A_TUCHI_MTM"));
                record.put(AlarmSetupListBO.SETLIST_A_ORIKAE_FLG, rs.getString("A_ORIKAE_FLG"));
                record.put(AlarmSetupListBO.SETLIST_A_TUCHI_NM, rs.getString("A_TUCHI_NM"));
                // 東西OPC区分を追加します。(2005/05/18 唐)
                record.put(AlarmSetupListBO.SETLIST_OPSSBT_CD, Integer.toString(req.getOpcSbtCd()));

                // リストに検索結果を1件追加します。
                list.add(record);
            }
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    writeWarningLog(req.getUserId(), e);
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    writeWarningLog(req.getUserId(), e);
                }
            }
        }
        return list;
    }

    /**
     * <p>[概 要] ヌル文字をハテナまたは全角ハイフンに変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param nm 名称
     * @param flgEx アウターテーブルのコード
     * @param flg コード(アウタージョインキー)
     * @param len 複製回数
     * @return String ハテナまたは全角ハイフン
     */
    private String getFullEscapedString(String nm, String flgEx, String flg, int len) {

        if (nm == null) {
            if (flg != null && flgEx == null) {
                nm = this.generateString("？", len); // 外部結合で取得してNULL
            } else {
                nm = "－"; // 結合で取得したがNULLであった
            }
        }
        return nm;
    }

    /**
     * <p>[概 要] 指定した回数文字を複製します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param moji 文字
     * @param len 複製回数
     * @return String mojiをlenの回数繰り返した文字列
     */
    private String generateString(String moji, int len) {
        StringBuffer buf = new StringBuffer();
        for (int i=0; i<len; i++) {
            buf.append(moji);
        }
        return buf.toString();
    }

    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザーＩＤ
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(String userId, Exception e) {
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }
}

/*
 * $Log: AlarmSetupListDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
