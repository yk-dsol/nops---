package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.MesrTerminalBO;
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
 * <p>[概 要] データ反映にて、対象設定用個別確認区域を対向センタに登録する処理を行います。</p>
 * <p>[詳 細] 通常運用時のみ登録します。</p>
 * <p>[備 考] 文キャッシュを無効とします。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2009/10/05 故障管理ID:0000634 新規</p>
 * <p>[履 歴] 2012/03/21 II-V1-5(mantis530,1099) 変更</p>
 *            2017/06/21 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2009,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 2009/10/05 阿部 雄太 初版
 * @author 2012/03/21 京谷 和浩 II-V1-5(mantis530,1099) 変更
 * @author 2017/06/21 陳 ろ III-V1-5-1 変更
 * @see AbstractWKDisableStatementCacheInsertDAO
 */
// III-V1-5-1 変更行
//public final class InsertDataRefOppositeTsKaareaDAO
    //extends AbstractDisableStatementCacheInsertDAO {
public final class InsertDataRefOppositeTsKaareaDAO
        extends AbstractWKDisableStatementCacheInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InsertDataRefOppositeTsKaareaDAO.java,v 1.2 2017/06/22 01:03:53 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "INSERT_DATAREF_OPPOSITE_TS_KAAREA";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "InsertDataRefOppositeTsKaareaDAO";

    /**
     * ヒント句です。
     */
    private static final String HINT
    // II-V1-5(mantis530,1099) 変更開始
    // = DBUtil.createInsHint(" LEADING(TERM)"
    //                      + " INDEX(AREA E_TS_KAAREA_N1)"
    //                      + " INDEX(TERM E_TERM_U1)"
    //                      + " USE_NL(AREA)"
    //                      , CLASS_NAME);
        = DBUtil.createInsHint("LEADING(TEMP) USE_NL(TERM AREA) INDEX(TEMP TEMP_E_TS_KAAREA_TERM_LIST_P)"
                               + " INDEX(TERM E_TERM_U1) INDEX(AREA E_TS_KAAREA_N1)", CLASS_NAME);
    // II-V1-5(mantis530,1099) 変更終了

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(InsertDataRefOppositeTsKaareaDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public InsertDataRefOppositeTsKaareaDAO(String newFunctionName, String newUserId) {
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

        MesrTerminalBO param = (MesrTerminalBO)bo;

        StringBuffer sb = new StringBuffer();

        // II-V1-5(mantis530,1099) 変更開始
        //sb.append("INSERT ");
        //sb.append(DBUtil.createInsHint("", CLASS_NAME));

        //sb.append("INTO ");
        //sb.append("E_TS_KAAREA " + param.getDbLinkNmInsert() + " ");  //対象設定用個別確認区域

        //sb.append("SELECT " + HINT + " ");
        //sb.append(" (A_TS_KAAREA_ID_SEQ.NEXTVAL " + param.getDbLinkNmInsert() + ") ");
        //sb.append(",AREA.A_SITEN_CD ");
        //sb.append(",AREA.A_EIGYO_CD ");
        //sb.append(",AREA.A_SC_CD ");
        //sb.append(",AREA.A_BILL_ID ");
        //sb.append(",? ");                      //端末ID（TERM_ID）
        //sb.append(",? ");                      //ユーザ区分CD（USERKBN_CD）
        //sb.append(",SYSDATE ");
        //sb.append(",? ");                      //レコード更新者
        //sb.append("FROM E_TS_KAAREA AREA ");
        //sb.append("     ,E_TERM TERM ");
        //sb.append("WHERE ");
        //sb.append("AREA.A_SC_CD =  ? ");
        //sb.append("AND TERM.A_USERKBN_CD = AREA.A_USERKBN_CD ");
        //sb.append("AND TERM.A_TERM_ID = AREA.A_TERM_ID ");
        //sb.append("AND TERM.A_USERKBN_CD = ? ");
        //sb.append("AND TERM.A_TERM_ID = ? ");

        sb.append("INSERT INTO E_TS_KAAREA " + param.getDbLinkNmInsert());
        sb.append(" " + DBUtil.createInsHint("", CLASS_NAME));
        // 自センタに対する対象設定用個別確認区域情報を抽出
        sb.append("  SELECT ");
        sb.append(HINT);
        sb.append("      (A_TS_KAAREA_ID_SEQ.NEXTVAL" + param.getDbLinkNmInsert() + ")");
        sb.append("      ,AREA.A_SITEN_CD");
        sb.append("      ,AREA.A_EIGYO_CD");
        sb.append("      ,AREA.A_SC_CD");
        sb.append("      ,AREA.A_BILL_ID");
        sb.append("      ,TEMP.A_TERM_ID");
        sb.append("      ,TEMP.A_USERKBN_CD");
        sb.append("      ,SYSDATE");
        sb.append("      ,?");
        sb.append("    FROM");
        sb.append("      E_TS_KAAREA AREA");
        sb.append("      ,E_TERM TERM");
        // III-V1-5-1 変更行
        //sb.append("      ," + DataCreateConstants.WK_SCHEMA_NM
                             //+ ".TEMP_E_TS_KAAREA_TERM_LIST TEMP");
        sb.append("      ," + wkSchemaNm + ".TEMP_E_TS_KAAREA_TERM_LIST TEMP");
        sb.append("    WHERE");
        sb.append("      AREA.A_SC_CD = ?");
        sb.append("      AND TERM.A_USERKBN_CD = AREA.A_USERKBN_CD");
        sb.append("      AND TERM.A_TERM_ID = AREA.A_TERM_ID");
        sb.append("      AND TERM.A_USERKBN_CD = TEMP.A_USERKBN_CD");
        sb.append("      AND TERM.A_TERM_ID = TEMP.A_TERM_ID");
        // II-V1-5(mantis530,1099) 変更終了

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

        MesrTerminalBO param = (MesrTerminalBO)ibo;

        int index = 1;

        // 対象設定用個別確認区域への登録情報
        // II-V1-5(mantis530,1099) 削除開始
        //ps.setString(index++, param.getTermId());              //端末管理ID
        //ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分ＣＤ
        // II-V1-5(mantis530,1099) 削除終了
        ps.setString(index++, param.getRecUpdateId());         //レコード更新者

        // 条件
        ps.setInt(index++, param.getScCd());                   //サービスセンタＣＤ
        // II-V1-5(mantis530,1099) 削除開始
        //ps.setInt(index++, param.getUserKbnCd());              //ユーザ区分ＣＤ
        //ps.setString(index++, param.getTermId());              //端末管理ID
        // II-V1-5(mantis530,1099) 削除終了

        return ps;
    }

}

/*
 * $Log: InsertDataRefOppositeTsKaareaDAO.java,v $
 * Revision 1.2  2017/06/22 01:03:53  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */