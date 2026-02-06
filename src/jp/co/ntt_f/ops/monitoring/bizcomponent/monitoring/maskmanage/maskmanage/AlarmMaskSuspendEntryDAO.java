package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.JyotaiKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskPosFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報マスクの中断発生を警報マスク履歴Eに登録するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class AlarmMaskSuspendEntryDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskSuspendEntryDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報マスク中断発生登録クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createInsHint("", "AlarmMaskSuspendEntryDAO");

    /**
     * 登録用のSQL文です。
     */
    private StringBuffer insertSQL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmMaskSuspendEntryDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID(null)
     */
    public AlarmMaskSuspendEntryDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }


    /**
     * <p>[概 要] 実行するSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        // 現用フラグの定数です。
        final int genyou = GenyouFlgConstants.FLAG_ON;     // "現用データ"
        // 警報マスク状態フラグの定数です。
        final int mask = KeihoMskPosFlgConstants.FLG_MSK;  // "マスク中"

        // BOから処理対象となるビルIDの件数を取得します。
        int billIdNum = ((SrchKeyListBO)bo).getKeyList().size();


        insertSQL = new StringBuffer();
        insertSQL.append("INSERT ").append(HINT).append(" INTO E_KEIHO_MSKR (");
        insertSQL.append(       " A_KEIHO_MASK_RID,");      //  1 警報マスク履歴ＩＤ
        insertSQL.append(       " A_SITEN_CD,");            //  2 ブロック支店ＣＤ
        insertSQL.append(       " A_SITEN_RID,");           //  3 ブロック支店履歴ＩＤ
        insertSQL.append(       " A_EIGYO_CD,");            //  4 県域支店ＣＤ
        insertSQL.append(       " A_EIGYO_RID,");           //  5 県域支店履歴ＩＤ
        insertSQL.append(       " A_SC_CD,");               //  6 サービスセンタＣＤ
        insertSQL.append(       " A_SC_RID,");              //  7 サービスセンタ履歴ＩＤ
        insertSQL.append(       " A_BILL_ID,");             //  8 ビルＩＤ
        insertSQL.append(       " A_BILL_RID,");            //  9 ビル履歴ＩＤ
        insertSQL.append(       " A_BLRANK_CD,");           // 10 ビルランクＣＤ
        insertSQL.append(       " A_FLOOR_CD,");            // 11 設置フロアＣＤ
        insertSQL.append(       " A_FLOOR_NM,");            // 12 設置フロア名称
        insertSQL.append(       " A_SOTI_ID,");             // 13 監視装置ＩＤ
        insertSQL.append(       " A_KSOUCHI_RID,");         // 14 監視装置履歴ＩＤ
        insertSQL.append(       " A_SISNKAI_BI_CD,");       // 15 資産管理会社ＣＤ（ビル）
        insertSQL.append(       " A_SISNKAI_BK_RID,");      // 16 資産管理会社履歴ＩＤ（ビル）
        insertSQL.append(       " A_SISNKAI_SO_CD,");       // 17 資産管理会社ＣＤ（装置）
        insertSQL.append(       " A_SISNKAI_SO_RID,");      // 18 資産管理会社履歴ＩＤ（装置）
        insertSQL.append(       " A_JYOTAI_KBN_CD,");       // 19 状態区分ＣＤ
        insertSQL.append(       " A_SET_KAI_DT,");          // 20 設定／解除日時
        insertSQL.append(       " A_REC_TIMESTAMP,");       // 21 レコード更新日時
        insertSQL.append(       " A_REC_UPDATE_ID )");      // 22 レコード更新者
        insertSQL.append(" SELECT A_KEIHO_MASK_RID_SEQ.NEXTVAL,");    //  1 シーケンス
        insertSQL.append(       " E_SOTI.A_SITEN_CD,");               //  2 監視装置E.ブロック支店CD
        insertSQL.append(       " E_SITEN.A_SITEN_RID,");             //  3 ブロック支店E.ブロック支店履歴ID
        insertSQL.append(       " E_SOTI.A_EIGYO_CD,");               //  4 監視装置E.県域支店CD
        insertSQL.append(       " E_EIGYO.A_EIGYO_RID,");             //  5 県域支店E.県域支店履歴ID
        insertSQL.append(       " E_SOTI.A_SC_CD,");                  //  6 監視装置E.サービスセンタCD
        insertSQL.append(       " E_SC.A_SC_RID,");                   //  7 サービスセンタE.サービスセンタ履歴ID
        insertSQL.append(       " E_SOTI.A_BILL_ID,");                //  8 監視装置E.ビルID
        insertSQL.append(       " E_KIKIBILL.A_BILL_RID,");           //  9 ビルE.ビル履歴ID
        insertSQL.append(       " E_KIKIBILL.A_BLRANK_CD,");          // 10 ビルE.ビルランクCD
        insertSQL.append(       " E_SOTI.A_FLOOR_CD,");               // 11 監視装置E.設置フロアCD
        insertSQL.append(       " E_STFOOR.A_FLOOR_NM,");             // 12 設置フロアE.設置フロア名称
        insertSQL.append(       " E_SOTI.A_SOTI_ID,");                // 13 監視装置E.監視装置ID
        insertSQL.append(       " E_SOTI.A_KSOUCHI_RID,");            // 14 監視装置E.監視装置履歴ID
        insertSQL.append(       " E_SISNKAI_BILL.A_SISNKAI_CD,");     // 15 ビルE.資産管理会社CD(ビル)
        insertSQL.append(       " E_SISNKAI_BILL.A_SISNKAI_RID,");    // 16 資産管理会社E.資産管理会社履歴ID(ビル)
        insertSQL.append(       " E_SOTI.A_SISNKAI_CD,");             // 17 監視装置E.資産管理会社CD(装置)
        insertSQL.append(       " E_SISNKAI.A_SISNKAI_RID,");         // 18 資産管理会社E.資産管理会社履歴ID(装置)
        insertSQL.append(       " ").append(JyotaiKbnCdConstants.CANCEL).append(",");  // 19 "解除日時"
        insertSQL.append(       " SYSDATE,");                         // 20 システム日時
        insertSQL.append(       " SYSDATE,");                         // 21 システム日時
        insertSQL.append(       " '").append(FunctionConstants.MSK_MANAGE_ID).append("'"); // 22 機能ID
        insertSQL.append(  " FROM E_SOTI,");                    // 監視装置E
        insertSQL.append(       " E_SITEN,");                   // ブロック支店E
        insertSQL.append(       " E_EIGYO,");                   // 県域支店E
        insertSQL.append(       " E_SC,");                      // サービスセンタE
        insertSQL.append(       " E_KIKIBILL,");                // ビルE
        insertSQL.append(       " E_STFOOR,");                  // 設置フロアE
        insertSQL.append(       " E_SISNKAI,");                 // 資産管理会社E(装置)
        insertSQL.append(       " E_SISNKAI E_SISNKAI_BILL,");  // 資産管理会社E(ビル)
        insertSQL.append(       " E_SOTI_POS_MNG");             // 監視装置状態管理E
        insertSQL.append( " WHERE E_SOTI.A_SOTI_ID    = E_SOTI_POS_MNG.A_SOTI_ID");      // 結合キー: 監視装置ID
        insertSQL.append(   " AND E_SOTI.A_SITEN_CD   = E_SITEN.A_SITEN_CD");            //        : ブロック支店CD
        insertSQL.append(   " AND E_SOTI.A_EIGYO_CD   = E_EIGYO.A_EIGYO_CD");            //        : 県域支店CD
        insertSQL.append(   " AND E_SOTI.A_SC_CD      = E_SC.A_SC_CD");                  //        : サービスセンタCD
        insertSQL.append(   " AND E_SOTI.A_BILL_ID    = E_KIKIBILL.A_BILL_ID");          //        : ビルID
        insertSQL.append(   " AND E_SOTI.A_FLOOR_CD   = E_STFOOR.A_FLOOR_CD");           //        : 設置フロアCD
        insertSQL.append(   " AND E_SOTI.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD");        //        : 資産管理会社CD(装置)
        insertSQL.append(   " AND E_KIKIBILL.A_SISNKAI_CD = E_SISNKAI_BILL.A_SISNKAI_CD"); //      : 資産管理会社CD(ビル)
        insertSQL.append(   " AND E_SOTI_POS_MNG.A_KEIHO_MASK_POS_FLG = ").append(mask);   // "マスク中"
        insertSQL.append(   " AND E_SOTI.A_GENYOU_FLG     = ").append(genyou);   // "現用データ": 監視装置
        insertSQL.append(   " AND E_SITEN.A_GENYOU_FLG    = ").append(genyou);   //            : ブロック支店
        insertSQL.append(   " AND E_EIGYO.A_GENYOU_FLG    = ").append(genyou);   //            : 県域支店
        insertSQL.append(   " AND E_SC.A_GENYOU_FLG       = ").append(genyou);   //            : サービスセンタ
        insertSQL.append(   " AND E_KIKIBILL.A_GENYOU_FLG = ").append(genyou);   //            : ビル
        insertSQL.append(   " AND E_SISNKAI.A_GENYOU_FLG  = ").append(genyou);   //            : 資産管理会社(装置)
        insertSQL.append(   " AND E_SISNKAI_BILL.A_GENYOU_FLG = ").append(genyou);   //        : 資産管理会社(ビル)
        insertSQL.append(   " AND (");

        for (int i = 0; i < billIdNum; i++) {
            if (i == 0) {
                insertSQL.append( "E_SOTI_POS_MNG.A_BILL_ID = ?");      // 1件目
            } else {
                insertSQL.append( " OR E_SOTI_POS_MNG.A_BILL_ID = ?");  // 2件目以降
            }
        }
        insertSQL.append(        ")");


        return insertSQL.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(
            PreparedStatement ps,
            IBusinessObject bo
    ) throws SQLException {

        // 受け取るのはキーリスト情報です。
        ArrayList paramList = ((SrchKeyListBO)bo).getKeyList();
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        // ビルIDを取得する際のインデックスです。
        int paramIndex = 0;

        while (paramIndex < paramList.size()) {
            // リストからビルIDを取得してセットしていきます。
            psWrap.setString(paramIndex + 1, (String)paramList.get(paramIndex));
            paramIndex++;
        }

        return ps;
    }

}

/*
 * $Log: AlarmMaskSuspendEntryDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
