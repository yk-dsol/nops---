package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.commonalarmnewest;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.JyotaiKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskPosFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MaskStatNewstProcDivConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報マスクの終了を警報マスク履歴Eに登録するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/08/28 CWK2-0114PT2 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 津崎 真一
 */
public class AlarmMaskHistoryEntryProcDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskHistoryEntryProcDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報マスク終了履歴登録処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createInsHint("", "AlarmMaskHistoryEntryProcDAO");

    /**
     * 登録用のSQL文です。
     */
    private static final String INSERT_SQL =
        "INSERT " + HINT + " INTO E_KEIHO_MSKR ("
            + " A_KEIHO_MASK_RID,"      //  1 警報マスク履歴ＩＤ
            + " A_SITEN_CD,"            //  2 ブロック支店ＣＤ
            + " A_SITEN_RID,"           //  3 ブロック支店履歴ＩＤ
            + " A_EIGYO_CD,"            //  4 県域支店ＣＤ
            + " A_EIGYO_RID,"           //  5 県域支店履歴ＩＤ
            + " A_SC_CD,"               //  6 サービスセンタＣＤ
            + " A_SC_RID,"              //  7 サービスセンタ履歴ＩＤ
            + " A_BILL_ID,"             //  8 ビルＩＤ
            + " A_BILL_RID,"            //  9 ビル履歴ＩＤ
            + " A_BLRANK_CD,"           // 10 ビルランクＣＤ
            + " A_FLOOR_CD,"            // 11 設置フロアＣＤ
            + " A_FLOOR_NM,"            // 12 設置フロア名称
            + " A_SOTI_ID,"             // 13 監視装置ＩＤ
            + " A_KSOUCHI_RID,"         // 14 監視装置履歴ＩＤ
            + " A_SISNKAI_BI_CD,"       // 15 資産管理会社ＣＤ（ビル）
            + " A_SISNKAI_BK_RID,"      // 16 資産管理会社履歴ＩＤ（ビル）
            + " A_SISNKAI_SO_CD,"       // 17 資産管理会社ＣＤ（装置）
            + " A_SISNKAI_SO_RID,"      // 18 資産管理会社履歴ＩＤ（装置）
            + " A_JYOTAI_KBN_CD,"       // 19 状態区分ＣＤ
            + " A_SET_KAI_DT,"          // 20 設定／解除日時
            + " A_REC_TIMESTAMP,"       // 21 レコード更新日時
            + " A_REC_UPDATE_ID )"      // 22 レコード更新者
        + " SELECT A_KEIHO_MASK_RID_SEQ.NEXTVAL,"                //  1 シーケンス
               + " SOTI.A_SITEN_CD,"                             //  2 監視装置E.ブロック支店CD
               + " E_SITEN.A_SITEN_RID,"                         //  3 ブロック支店E.ブロック支店履歴ID
               + " SOTI.A_EIGYO_CD,"                             //  4 監視装置E.県域支店CD
               + " E_EIGYO.A_EIGYO_RID,"                         //  5 県域支店E.県域支店履歴ID
               + " SOTI.A_SC_CD,"                                //  6 監視装置E.サービスセンタCD
               + " E_SC.A_SC_RID,"                               //  7 サービスセンタE.サービスセンタ履歴ID
               + " SOTI.A_BILL_ID,"                              //  8 監視装置E.ビルID
               + " E_KIKIBILL.A_BILL_RID,"                       //  9 ビルE.ビル履歴ID
               + " E_KIKIBILL.A_BLRANK_CD,"                      // 10 ビルE.ビルランクCD
               + " SOTI.A_FLOOR_CD,"                             // 11 監視装置E.設置フロアCD
               + " E_STFOOR.A_FLOOR_NM,"                         // 12 設置フロアE.設置フロア名称
               + " SOTI.A_SOTI_ID,"                              // 13 監視装置E.監視装置ID
               + " SOTI.A_KSOUCHI_RID,"                          // 14 監視装置E.監視装置履歴ID
               + " E_SISNKAI_BILL.A_SISNKAI_CD,"                 // 15 ビルE.資産管理会社CD(ビル)
               + " E_SISNKAI_BILL.A_SISNKAI_RID,"                // 16 資産管理会社E.資産管理会社履歴ID(ビル)
               + " SOTI.A_SISNKAI_CD,"                           // 17 監視装置E.資産管理会社CD(装置)
               + " E_SISNKAI.A_SISNKAI_RID,"                     // 18 資産管理会社E.資産管理会社履歴ID(装置)
               + " ?,"                                           // パラメータ1 状態区分ＣＤ
               + " SYSDATE,"                                     // 20 システム日時
               + " SYSDATE,"                                     // 21 システム日時
               + " '" + FunctionConstants.DATA_REFLECT_ID + "'"  // 22 機能ID
        +   " FROM ( SELECT E_SOTI.A_SITEN_CD,"              //  2 監視装置E.ブロック支店CD
                        + " E_SOTI.A_EIGYO_CD,"              //  4 監視装置E.県域支店CD
                        + " E_SOTI.A_SC_CD,"                 //  6 監視装置E.サービスセンタCD
                        + " E_SOTI.A_BILL_ID,"               //  8 監視装置E.ビルID
                        + " E_SOTI.A_FLOOR_CD,"              // 11 監視装置E.設置フロアCD
                        + " E_SOTI.A_SOTI_ID,"               // 13 監視装置E.監視装置ID
                        + " E_SOTI.A_KSOUCHI_RID,"           // 14 監視装置E.監視装置履歴ID
                        + " E_SOTI.A_SISNKAI_CD"             // 17 監視装置E.資産管理会社CD(装置)
                   + " FROM E_SOTI,"              // 監視装置E
                        + " E_SOTI_POS_MNG"       // 監視装置状態管理E
                  + " WHERE"
                    + " E_SOTI.A_SOTI_ID = E_SOTI_POS_MNG.A_SOTI_ID"
                    + " AND E_SOTI.A_BILL_ID = ?"                                              // パラメータ2: ビルID
                    + " AND E_SOTI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON               // "現用データ": 監視装置
                    + " AND E_SOTI_POS_MNG.A_KEIHO_MASK_POS_FLG = ?"        // パラメータ3: 警報マスク状態フラグ
               + " ) SOTI,"             // 監視装置E + 警報マスク管理E
               + " E_SITEN,"            // ブロック支店E
               + " E_EIGYO,"            // 県域支店E
               + " E_SC,"               // サービスセンタE
               + " E_KIKIBILL,"         // ビルE
               + " E_STFOOR,"           // 設置フロアE
               + " E_SISNKAI,"          // 資産管理会社E(装置)
               + " E_SISNKAI E_SISNKAI_BILL"  // 資産管理会社E(ビル)
        + " WHERE SOTI.A_SITEN_CD   = E_SITEN.A_SITEN_CD"            // 結合キー: ブロック支店CD
          + " AND SOTI.A_EIGYO_CD   = E_EIGYO.A_EIGYO_CD"            //        : 県域支店CD
          + " AND SOTI.A_SC_CD      = E_SC.A_SC_CD"                  //        : サービスセンタCD
          + " AND SOTI.A_BILL_ID    = E_KIKIBILL.A_BILL_ID"          //        : ビルID
          + " AND SOTI.A_FLOOR_CD   = E_STFOOR.A_FLOOR_CD"           //        : 設置フロアCD
          + " AND SOTI.A_SISNKAI_CD = E_SISNKAI.A_SISNKAI_CD"        //        : 資産管理会社CD(装置)
          + " AND E_KIKIBILL.A_SISNKAI_CD = E_SISNKAI_BILL.A_SISNKAI_CD"  //   : 資産管理会社CD(ビル)
          + " AND E_SITEN.A_GENYOU_FLG    = " + GenyouFlgConstants.FLAG_ON   // "現用データ": ブロック支店
          + " AND E_EIGYO.A_GENYOU_FLG    = " + GenyouFlgConstants.FLAG_ON   //            : 県域支店
          + " AND E_SC.A_GENYOU_FLG       = " + GenyouFlgConstants.FLAG_ON   //            : サービスセンタ
          + " AND E_KIKIBILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON   //            : ビル
          + " AND E_SISNKAI.A_GENYOU_FLG  = " + GenyouFlgConstants.FLAG_ON   //            : 資産管理会社(装置)
          + " AND E_SISNKAI_BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON;  //        : 資産管理会社(ビル)


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmMaskHistoryEntryProcDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID(null)
     */
    public AlarmMaskHistoryEntryProcDAO(String newFunctionName, String newUserId) {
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
        return INSERT_SQL;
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

        // 受け取るのは通信経路共有ビル格納クラスです。
        MaskStatNewstBO param = (MaskStatNewstBO)bo;
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        if (param.getProcCd() == MaskStatNewstProcDivConstants.MASK_CANCEL_STOP) {
            // マスク状態最新化処理区分が解除・中断の場合
            psWrap.setInt(1, JyotaiKbnCdConstants.CANCEL);       // パラメータ1 状態区分ＣＤ=解除日時
            psWrap.setInt(3, KeihoMskPosFlgConstants.FLG_MSK);   // パラメータ3 警報マスク状態フラグ=マスク中
        } else {
            // マスク状態最新化処理区分が再開の場合
            psWrap.setInt(1, JyotaiKbnCdConstants.SETUP);          // パラメータ1 状態区分ＣＤ=設定日時
            psWrap.setInt(3, KeihoMskPosFlgConstants.FLG_SUSPEND); // パラメータ3 警報マスク状態フラグ=中断中
        }
        psWrap.setString(2, param.getBillId());           // 2 ビルID

        return ps;
    }

}

/*
 * $Log: AlarmMaskHistoryEntryProcDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
