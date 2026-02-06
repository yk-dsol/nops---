package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// III-V1-5-1 変更行
//import jp.co.ntt_f.ops.common.util.db.AbstractDisableStatementCacheInsertDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractWKDisableStatementCacheInsertDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.constants.DataCreateConstants;

/**
 * <p>[概 要] 設備が追加及び削除された場合の更新処理対象の確認区域更新対象設定端末を検索し、一時表に登録する。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2012/03/21 II-V1-5(mantis530,1099) 新規<br>
 *            2017/06/14 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2012,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 2012/03/21 京谷 和浩 初版
 * @author 2017/06/14 陳 ろ III-V1-5-1 変更
 * @see AbstractWKDisableStatementCacheInsertDAO
 */
// III-V1-5-1 変更行
//public final class InsertTsTermKakuAddDelEquipDAO extends AbstractDisableStatementCacheInsertDAO {
public final class InsertTsTermKakuAddDelEquipDAO
        extends AbstractWKDisableStatementCacheInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InsertTsTermKakuAddDelEquipDAO.java,v 1.4 2017/06/23 06:22:34 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設備追加・削除確認区域更新対象設定端末一時表登録処理";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "InsertTsTermKakuAddDelEquipDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT_HEAD =
        DBUtil.createInsHint("", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT_UPDATE_TERM_SISN =
        DBUtil.createInsHint("LEADING(UPDATE_TERM) USE_NL(SISN)"
                             + " INDEX(SISN E_TS_KAKU_SISN_U2)", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT_AREA_BILL =
        DBUtil.createInsHint("LEADING(BILL) USE_NL(AREA) INDEX(BILL E_KIKIBILL_N5)"
                             + " INDEX(AREA E_TS_KAKU_AREA_N2)", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT_KAN_BILL =
        DBUtil.createInsHint("INDEX(KAN_BILL E_TS_KAKU_BILL_N2)", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT_KOAREA =
        DBUtil.createInsHint("INDEX(KOAREA E_TS_KAAREA_N2)", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT_KOAREA2 =
        DBUtil.createInsHint("INDEX(KOAREA E_TS_KOAREA_U2)", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT_KOAREA_SISN =
        DBUtil.createInsHint("LEADING(KOAREA) USE_NL(SISN) INDEX(KOAREA E_TS_KAAREA_N2)"
                             + " INDEX(SISN E_TS_KAKU_SISN_U2)", CLASS_NAME);

    /**
     * ヒント句です。
     */
    private static final String HINT_S =
        DBUtil.createInsHint("INDEX(S TEMP_E_TS_KAAREA_TERM_LIST_P)", CLASS_NAME);

    /**
     * 設備フラグ（OFF）です。
     */
    private static final int EQUIP_FLG_OFF = 0;

    /**
     * 設備フラグ（ON）です。
     */
    private static final int EQUIP_FLG_ON = 1;

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(InsertTsTermKakuAddDelEquipDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public InsertTsTermKakuAddDelEquipDAO(String newFunctionName, String newUserId) {
         super(newFunctionName, newUserId);
     }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/14 III-V1-5-1 変更。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        UpdateBillDetailBO param = (UpdateBillDetailBO)bo;

        StringBuffer sb = new StringBuffer();

        sb.append("INSERT");
        sb.append("  " + HINT_HEAD);
        sb.append("  INTO");
        // III-V1-5-1 変更行
        //sb.append("    " + DataCreateConstants.WK_SCHEMA_NM
                       //+ ".TEMP_E_TS_KAAREA_TERM_LIST(");
        sb.append("    " + wkSchemaNm + ".TEMP_E_TS_KAAREA_TERM_LIST(");
        sb.append("        SELECT");
        sb.append("            M.A_TERM_ID");
        sb.append("            ,M.A_USERKBN_CD");
        sb.append("            ,M.A_SISNKAI_SBT");
        sb.append("            ,M.A_SETTEI_CD");
        sb.append("          FROM");
        sb.append("            (");
        // 設備が追加された場合の更新処理対象を検索
        sb.append("              SELECT");
        sb.append("                  " + HINT_UPDATE_TERM_SISN);
        sb.append("                  DISTINCT UPDATE_TERM.A_USERKBN_CD");
        sb.append("                  ,UPDATE_TERM.A_TERM_ID");
        sb.append("                  ,SISN.A_SISNKAI_SBT");
        sb.append("                  ,SISN.A_SETTEI_CD");
        sb.append("                FROM");
        sb.append("                  (");
        sb.append("                    SELECT");
        sb.append("                        " + HINT_AREA_BILL);
        sb.append("                        AREA.A_USERKBN_CD");
        sb.append("                        ,AREA.A_TERM_ID");
        sb.append("                      FROM");
        sb.append("                        E_TS_KAKU_AREA AREA");
        sb.append("                        ,E_KIKIBILL BILL");
        sb.append("                      WHERE");
        sb.append("                        BILL.A_BILL_ID = ?");    // ビルＩＤ
        sb.append("                        AND BILL.A_GENYOU_FLG = 1");
        sb.append("                        AND (");
        sb.append("                          (");
        // 監視エリア設定をブロック支店まで指定した場合
        sb.append("                            AREA.A_SITEN_CD = BILL.A_SITEN_CD");
        sb.append("                            AND AREA.A_EIGYO_CD = 0");
        sb.append("                            AND AREA.A_SC_CD = 0");
        sb.append("                            AND AREA.A_SETTEI_CD = 1");
        sb.append("                          )");
        sb.append("                          OR (");
        // 監視エリア設定を県域支店まで指定した場合
        sb.append("                            AREA.A_SITEN_CD = BILL.A_SITEN_CD");
        sb.append("                            AND AREA.A_EIGYO_CD = BILL.A_EIGYO_CD");
        sb.append("                            AND AREA.A_SC_CD = 0");
        sb.append("                            AND AREA.A_SETTEI_CD = 2");
        sb.append("                          )");
        sb.append("                          OR (");
        // 監視エリア設定をサービスセンタまで指定した場合
        sb.append("                            AREA.A_SITEN_CD = BILL.A_SITEN_CD");
        sb.append("                            AND AREA.A_EIGYO_CD = BILL.A_EIGYO_CD");
        sb.append("                            AND AREA.A_SC_CD = BILL.A_SC_CD");
        sb.append("                            AND AREA.A_SETTEI_CD = 3");
        sb.append("                          )");
        sb.append("                        )");
        sb.append("                    UNION");
        sb.append("                    SELECT");
        sb.append("                        " + HINT_KAN_BILL);
        sb.append("                        KAN_BILL.A_USERKBN_CD");
        sb.append("                        ,KAN_BILL.A_TERM_ID");
        sb.append("                      FROM");
        sb.append("                        E_TS_KAKU_BILL KAN_BILL");
        sb.append("                      WHERE");
        sb.append("                        KAN_BILL.A_BILL_ID = ?");    // ビルＩＤ
        sb.append("                  ) UPDATE_TERM");
        sb.append("                  ,E_TS_KAKU_SISN SISN");
        sb.append("                WHERE");
        sb.append("                  UPDATE_TERM.A_TERM_ID = SISN.A_TERM_ID(+)");
        sb.append("                  AND UPDATE_TERM.A_USERKBN_CD = SISN.A_USERKBN_CD(+)");
        sb.append("                  AND 0 = (");
        // 対象設定用個別確認区域に存在しない
        sb.append("                    SELECT");
        sb.append("                        " + HINT_KOAREA);
        sb.append("                        COUNT(A_TS_KAAREA_ID)");
        sb.append("                      FROM");
        sb.append("                        E_TS_KAAREA KOAREA");
        sb.append("                      WHERE");
        sb.append("                        KOAREA.A_BILL_ID = ?");    // ビルＩＤ
        sb.append("                        AND KOAREA.A_TERM_ID = UPDATE_TERM.A_TERM_ID");
        sb.append("                        AND KOAREA.A_USERKBN_CD = UPDATE_TERM.A_USERKBN_CD");
        sb.append("                  )");
        sb.append("                  AND 0 <> (");
        // 対象設定用個別区域に存在しない
        sb.append("                    SELECT");
        sb.append("                        " + HINT_KOAREA2);
        sb.append("                        COUNT(A_TS_KOAREA_ID)");
        sb.append("                      FROM");
        sb.append("                        E_TS_KOAREA KOAREA");
        sb.append("                      WHERE");
        sb.append("                        KOAREA.A_BILL_ID = ?");    // ビルＩＤ
        sb.append("                        AND KOAREA.A_TERM_ID = UPDATE_TERM.A_TERM_ID");
        sb.append("                        AND KOAREA.A_USERKBN_CD = UPDATE_TERM.A_USERKBN_CD");
        sb.append("                  )");
        sb.append("                  AND 1 = ?");    // 設備追加フラグ
        sb.append("              UNION");
        // 設備が追加された場合の更新処理対象を検索
        sb.append("              SELECT");
        sb.append("                  " + HINT_KOAREA_SISN);
        sb.append("                  DISTINCT KOAREA.A_USERKBN_CD");
        sb.append("                  ,KOAREA.A_TERM_ID");
        sb.append("                  ,SISN.A_SISNKAI_SBT");
        sb.append("                  ,SISN.A_SETTEI_CD");
        sb.append("                FROM");
        sb.append("                  E_TS_KAAREA KOAREA");
        sb.append("                  ,E_TS_KAKU_SISN SISN");
        sb.append("                WHERE");
        sb.append("                  KOAREA.A_BILL_ID = ?");    // ビルＩＤ
        sb.append("                  AND KOAREA.A_TERM_ID = SISN.A_TERM_ID(+)");
        sb.append("                  AND KOAREA.A_USERKBN_CD = SISN.A_USERKBN_CD(+)");
        sb.append("                  AND 1 = ?");    // 設備削除フラグ
        sb.append("            ) M");
        // 上記で取得した更新処理対象が登録先に存在しない場合のみ登録するための部分
        sb.append("          WHERE");
        sb.append("            NOT EXISTS (");
        sb.append("              SELECT");
        sb.append("                  " + HINT_S);
        sb.append("                  'X'");
        sb.append("                FROM");
        // III-V1-5-1 変更行
        //sb.append("                  " + DataCreateConstants.WK_SCHEMA_NM
                                     //+ ".TEMP_E_TS_KAAREA_TERM_LIST S");
        sb.append("                  " + wkSchemaNm + ".TEMP_E_TS_KAAREA_TERM_LIST S");
        sb.append("                WHERE");
        sb.append("                  M.A_TERM_ID = S.A_TERM_ID");
        sb.append("                  AND M.A_USERKBN_CD = S.A_USERKBN_CD");
        sb.append("            )");
        sb.append("    )");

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

        UpdateBillDetailBO param = (UpdateBillDetailBO)ibo;
        int index = 1;

        // 設備追加フラグをOFF(:0)で初期化する。
        int equipAddFlg = EQUIP_FLG_OFF;
        // 設備追加フラグがtrueの場合、ON(:1)で上書きする
        if (param.getEquipAddFlg()) {
            equipAddFlg = EQUIP_FLG_ON;
        }

        // 設備削除フラグをOFF(:0)で初期化する。
        int equipDelFlg = EQUIP_FLG_OFF;
        // 設備削除フラグがtrueの場合、ON(:1)で上書きする
        if (param.getEquipDelFlg()) {
            equipDelFlg = EQUIP_FLG_ON;
        }

        // パラメータを設定する。
        ps.setString(index++, param.getUpdateBillId());    // ビルＩＤ
        ps.setString(index++, param.getUpdateBillId());    // ビルＩＤ
        ps.setString(index++, param.getUpdateBillId());    // ビルＩＤ
        ps.setString(index++, param.getUpdateBillId());    // ビルＩＤ
        ps.setInt(index++, equipAddFlg);                // 設備追加フラグ
        ps.setString(index++, param.getUpdateBillId());    // ビルＩＤ
        ps.setInt(index++, equipDelFlg);                // 設備削除フラグ

        return ps;
    }
}

/*
 * $Log: InsertTsTermKakuAddDelEquipDAO.java,v $
 * Revision 1.4  2017/06/23 06:22:34  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */