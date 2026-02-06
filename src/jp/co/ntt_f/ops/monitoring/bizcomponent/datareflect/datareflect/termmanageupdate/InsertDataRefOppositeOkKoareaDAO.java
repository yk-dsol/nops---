package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.CustTerminalBO;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.util.db.AbstractDisableStatementCacheInsertDAO;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.AbstractWKDisableStatementCacheInsertDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
// III-V1-5-1 削除行
//// II-V1-5(mantis530,1099) 追加行
//import jp.co.ntt_f.ops.common.constants.DataCreateConstants;

/**
 * <p>[概 要] データ反映にて、お客様用個別区域を自センタから、対向センタに登録する処理を行います。</p>
 * <p>[詳 細] 通常運用時のみ登録します。</p>
 * <p>[備 考] 文キャッシュを無効とします。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2009/10/05 故障管理ID:0000634 新規</p>
 * <p>[履 歴] 2012/03/21 II-V1-5(mantis530,1099) 変更</p>
 * <p>[履 歴] 2012/11/22 CWII-1765 SIバグ修正。</p>
 *            2017/06/22 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2009,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 2009/10/05 山田 直樹 初版
 * @author 2012/03/21 京谷 和浩 II-V1-5(mantis530,1099) 変更
 * @author 2012/11/22 水野 陽一 CWII-1765 SIバグ修正
 * @author 2017/06/22 陳 ろ III-V1-5-1 変更
 * @see AbstractWKDisableStatementCacheInsertDAO
 */
// III-V1-5-1 変更行
//public final class InsertDataRefOppositeOkKoareaDAO extends AbstractDisableStatementCacheInsertDAO {
public final class InsertDataRefOppositeOkKoareaDAO extends AbstractWKDisableStatementCacheInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InsertDataRefOppositeOkKoareaDAO.java,v 1.2 2017/06/22 00:57:38 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "INSERT_DATAREF_OPPOSITE_OK_KOAREA";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "InsertDataRefOppositeOkKoareaDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT =
        DBUtil.createInsHint("", CLASS_NAME);

    // CWII-1765 SI 削除開始
    // /**
    //  * ヒント句です。
    //  */
    // private static final String HINT2 =
        // // II-V1-5(mantis530,1099) 変更開始
        // //DBUtil.createInsHint("LEADING(BILL) USE_NL(AREA) INDEX(AREA E_OK_KOAREA_N1) "
        // //        + "INDEX(BILL E_KIKIBILL_N6)", CLASS_NAME);
        // DBUtil.createInsHint("LEADING(TEMP) USE_NL(BILL AREA) INDEX(TEMP TEMP_E_OK_KOAREA_TERM_LIST_P)"
                             // + " INDEX(BILL E_KIKIBILL_N5) INDEX(AREA E_OK_KOAREA_N1)", CLASS_NAME);
        // // II-V1-5(mantis530,1099) 変更開始
    // CWII-1765 SI 削除終了

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(InsertDataRefOppositeOkKoareaDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public InsertDataRefOppositeOkKoareaDAO(String newFunctionName, String newUserId) {
         super(newFunctionName, newUserId);
     }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        CustTerminalBO param = (CustTerminalBO)bo;

        StringBuffer sb = new StringBuffer();

        sb.append("INSERT ");
        sb.append(HINT);

        sb.append("INTO ");
        sb.append("E_OK_KOAREA" + param.getDbLinkNmInsert() + " ");  //お客様用個別区域

        // 自センタに対するお客様用個別区域情報を抽出
        // CWII-1765 SI 修正開始
        // sb.append("SELECT ");
        // sb.append(HINT2);
        sb.append("SELECT");
        // CWII-1765 SI 修正終了
        sb.append(" (A_OK_KOAREA_ID_SEQ.NEXTVAL" + param.getDbLinkNmInsert() + ") ");
        sb.append(",AREA.A_SITEN_CD ");
        sb.append(",AREA.A_EIGYO_CD ");
        sb.append(",AREA.A_SC_CD ");
        sb.append(",AREA.A_BILL_ID ");
        // II-V1-5(mantis530,1099) 変更開始
        //sb.append(",? "); //端末管理ID
        sb.append(",TEMP.A_TERM_ID "); //端末管理ID
        // II-V1-5(mantis530,1099) 変更終了
        sb.append(",SYSDATE ");
        sb.append(",? "); //レコード更新者
        sb.append("FROM ");
        sb.append("E_OK_KOAREA AREA ");
        sb.append(",E_KIKIBILL BILL ");
        // II-V1-5(mantis530,1099) 追加開始
        // III-V1-5-1 変更行
        //sb.append("," + DataCreateConstants.WK_SCHEMA_NM
                  //+ ".TEMP_E_OK_KOAREA_TERM_LIST TEMP ");
        sb.append("," + wkSchemaNm + ".TEMP_E_OK_KOAREA_TERM_LIST TEMP ");
        // II-V1-5(mantis530,1099) 追加終了
        sb.append("WHERE ");
        // II-V1-5(mantis530,1099) 変更開始
        //sb.append("AREA.A_TERM_ID = ? ");
        sb.append("AREA.A_TERM_ID = TEMP.A_TERM_ID ");
        // II-V1-5(mantis530,1099) 変更終了
        sb.append("AND BILL.A_SC_CD = ? ");
        sb.append("AND BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("AND BILL.A_BILL_ID = AREA.A_BILL_ID ");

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

        CustTerminalBO param = (CustTerminalBO)ibo;
        int index = 1;
        // お客様用個別区域への登録情報
        // II-V1-5(mantis530,1099) 削除開始
        //ps.setString(index++, param.getTermId());              //端末管理ID
        // II-V1-5(mantis530,1099) 削除終了
        ps.setString(index++, param.getRecUpdateId());         //レコード更新者

        // 条件
        // II-V1-5(mantis530,1099) 削除開始
        //ps.setString(index++, param.getTermId());              //端末管理ID
        // II-V1-5(mantis530,1099) 削除終了
        ps.setInt(index++, param.getScCd());                   //サービスセンタCD

        return ps;
    }
}

/*
 * $Log: InsertDataRefOppositeOkKoareaDAO.java,v $
 * Revision 1.2  2017/06/22 00:57:38  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */