package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.YokusiSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 停電待ち中警報(発生中/復旧済)の情報を発生中警報E/警報履歴Eから取得します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2010/09/17 故障管理ID:0001112　新規。</p>
 * <p>Copyright(c) 2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2010/09/17 方 頴慧 初版
 */
final class PowerfailWaitingAlarmCancelGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailWaitingAlarmCancelGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "停電待ち中警報解除取得クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("INDEX(E_MATI_TIMER E_MATI_TIMER_N1) "
                + "INDEX(E_KEIHOR E_KEIHOR_P) INDEX(E_KEIHO E_KEIHO_P)", "PowerfailWaitingAlarmCancelGetDAO");

    /**
     * ヒント句です。
     */
    private static final String HINT1
        = DBUtil.createSelHint("INDEX(E_MATI_TIMER E_MATI_TIMER_N1) INDEX(E_KEIHOR E_KEIHOR_P) "
                , "PowerfailWaitingAlarmCancelGetDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailWaitingAlarmCancelGetDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public PowerfailWaitingAlarmCancelGetDAO(String newFunctionName, String newUserId) {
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

        // 待ち種別CDの定数です。
        final int tiden = YokusiSbtCdConstants.TIDEN_MATI;  // "停電待ち警報"

        // BOから処理対象となるビルIDの件数を取得します。
        int billIdNum = ((SrchKeyListBO)bo).getKeyList().size();


        StringBuffer selectSQL = new StringBuffer();
        
        selectSQL.append("SELECT ").append(HINT);
        selectSQL.append(      " E_MATI_TIMER.A_GEN_ID,");       //  1 発生警報ID
        selectSQL.append(      " NULL AS A_RECV_ID, ");          //  2 復旧警報ID(=NULL)
        selectSQL.append(        HeHuFlgConstants.GENERATING).append(" AS HEHU_FLG,");  // 3 "発生"
        selectSQL.append(      " E_KEIHO.A_SOTI_ID,");          //  4 監視装置ID
        selectSQL.append(      " E_KEIHOR.A_SISNKAI_SO_CD,");    //  5 資産管理会社CD(装置)
        selectSQL.append(      " E_KEIHO.A_KEIHOU_CD,");        //  6 警報内容CD
        selectSQL.append(      " E_KEIHO.A_KEIHOUSBT_CD,");     //  7 警報種別CD
        selectSQL.append(      " E_KEIHO.A_KEIHO_SIBT_CD,");    //  8 警報識別CD
        selectSQL.append(      " E_KEIHO.A_KEIHO_SIST_CD,");    //  9 警報識別詳細CD
        selectSQL.append(      " E_KEIHO.A_TIKITANSISBT_CD,");  // 10 地気端子種別CD
        selectSQL.append(      " E_KEIHO.A_ENSIKEN_FLG,");      // 11 遠隔試験中フラグ
        selectSQL.append(      " E_KEIHO.A_HOUDEN_FLG,");       // 12 放電マスク中フラグ
        selectSQL.append(      " E_KEIHO.A_TIDENMSKC_FLG,");    // 13 停電マスク中フラグ
        selectSQL.append(      " E_KEIHO.A_KEIHO_MSKC_FLG,");   // 14 警報マスク中フラグ
        selectSQL.append(      " E_KEIHO.A_SINSETU_FLG,");      // 15 新設試験中モードフラグ
        selectSQL.append(      " E_KEIHO.A_SITEN_CD,");         // 16 ブロック支店CD
        selectSQL.append(      " E_KEIHO.A_EIGYO_CD,");         // 17 県域支店CD
        selectSQL.append(      " E_KEIHO.A_SC_CD,");            // 18 サービスセンタCD
        selectSQL.append(      " E_KEIHO.A_BILL_ID");           // 19 ビルID
        selectSQL.append( " FROM E_KEIHOR,");
        selectSQL.append(      " E_KEIHO,");
        selectSQL.append(      " E_MATI_TIMER");
        selectSQL.append(" WHERE E_KEIHOR.A_KEIHO_ID = E_MATI_TIMER.A_GEN_ID");   // 結合キー: 発生警報ID
        selectSQL.append(  " AND E_KEIHO.A_KEIHO_ID = E_MATI_TIMER.A_GEN_ID");    // 結合キー: 発生警報ID
        selectSQL.append(  " AND E_MATI_TIMER.A_RECV_ID IS  NULL ");              // 復旧IDNULL
        selectSQL.append(  " AND E_MATI_TIMER.A_YOKUSISBT_CD = ").append(tiden);  // "停電待ち警報"
        selectSQL.append(  " AND (");
        // 検索キー(ビルID)を追加していきます。
        for (int i = 0; i < billIdNum; i++) {
            if (i == 0) {
                selectSQL.append("E_MATI_TIMER.A_BILL_ID = ?");       // 1件目
            } else {
                selectSQL.append(" OR E_MATI_TIMER.A_BILL_ID = ?");   // 2件目以降
            }
        }
        selectSQL.append(       ")");

        selectSQL.append(" UNION ALL");
        selectSQL.append(" SELECT ").append(HINT1);
        selectSQL.append(      " E_MATI_TIMER.A_GEN_ID,");       //  1 発生警報ID
        selectSQL.append(      " NULL AS A_RECV_ID, ");          //  2 復旧警報ID(=NULL)
        selectSQL.append(        HeHuFlgConstants.GENERATING).append(" AS HEHU_FLG,");  // 3 "発生"
        selectSQL.append(      " E_KEIHOR.A_SOTI_ID,");          //  4 監視装置ID
        selectSQL.append(      " E_KEIHOR.A_SISNKAI_SO_CD,");    //  5 資産管理会社CD(装置)
        selectSQL.append(      " E_KEIHOR.A_KEIHOU_CD,");        //  6 警報内容CD
        selectSQL.append(      " E_KEIHOR.A_KEIHOUSBT_CD,");     //  7 警報種別CD
        selectSQL.append(      " E_KEIHOR.A_KEIHO_SIBT_CD,");    //  8 警報識別CD
        selectSQL.append(      " E_KEIHOR.A_KEIHO_SIST_CD,");    //  9 警報識別詳細CD
        selectSQL.append(      " E_KEIHOR.A_TIKITANSISBT_CD,");  // 10 地気端子種別CD
        selectSQL.append(      " E_KEIHOR.A_ENSIKEN_FLG,");      // 11 遠隔試験中フラグ
        selectSQL.append(      " E_KEIHOR.A_HOUDEN_FLG,");       // 12 放電マスク中フラグ
        selectSQL.append(      " E_KEIHOR.A_TIDENMSKC_FLG,");    // 13 停電マスク中フラグ
        selectSQL.append(      " E_KEIHOR.A_KEIHO_MSKC_FLG,");   // 14 警報マスク中フラグ
        selectSQL.append(      " E_KEIHOR.A_SINSETU_FLG,");      // 15 新設試験中モードフラグ
        selectSQL.append(      " E_KEIHOR.A_SITEN_CD,");         // 16 ブロック支店CD
        selectSQL.append(      " E_KEIHOR.A_EIGYO_CD,");         // 17 県域支店CD
        selectSQL.append(      " E_KEIHOR.A_SC_CD,");            // 18 サービスセンタCD
        selectSQL.append(      " E_KEIHOR.A_BILL_ID");           // 19 ビルID
        selectSQL.append( " FROM E_KEIHOR,");
        selectSQL.append(      " E_MATI_TIMER");
        selectSQL.append(" WHERE E_KEIHOR.A_KEIHO_ID = E_MATI_TIMER.A_RECV_ID");   // 結合キー: 復旧警報ID
        selectSQL.append(  " AND E_MATI_TIMER.A_RECV_ID IS NOT NULL ");            // 復旧ID:NOT NULL
        selectSQL.append(  " AND E_MATI_TIMER.A_YOKUSISBT_CD = ").append(tiden);   // "停電待ち警報"
        selectSQL.append(  " AND (");
        // 検索キー(ビルID)を追加していきます。
        for (int i = 0; i < billIdNum; i++) {
            if (i == 0) {
                selectSQL.append("E_MATI_TIMER.A_BILL_ID = ?");       // 1件目
            } else {
                selectSQL.append(" OR E_MATI_TIMER.A_BILL_ID = ?");   // 2件目以降
            }
        }
        selectSQL.append(       ")");

        selectSQL.append(" UNION ALL");
        selectSQL.append(" SELECT ").append(HINT1);
        selectSQL.append(       " E_MATI_TIMER.A_GEN_ID,");       //  1 発生警報ID
        selectSQL.append(       " E_MATI_TIMER.A_RECV_ID, ");     //  2 復旧警報ID
        selectSQL.append(         HeHuFlgConstants.RESTORATION).append(" AS HEHU_FLG,");  // 3 "復旧"
        selectSQL.append(       " E_KEIHOR.A_SOTI_ID,");          //  4 監視装置ID
        selectSQL.append(       " E_KEIHOR.A_SISNKAI_SO_CD,");    //  5 資産管理会社CD(装置)
        selectSQL.append(       " E_KEIHOR.A_KEIHOU_CD,");        //  6 警報内容CD
        selectSQL.append(       " E_KEIHOR.A_KEIHOUSBT_CD,");     //  7 警報種別CD
        selectSQL.append(       " E_KEIHOR.A_KEIHO_SIBT_CD,");    //  8 警報識別CD
        selectSQL.append(       " E_KEIHOR.A_KEIHO_SIST_CD,");    //  9 警報識別詳細CD
        selectSQL.append(       " E_KEIHOR.A_TIKITANSISBT_CD,");  // 10 地気端子種別CD
        selectSQL.append(       " E_KEIHOR.A_ENSIKEN_FLG,");      // 11 遠隔試験中フラグ
        selectSQL.append(       " E_KEIHOR.A_HOUDEN_FLG,");       // 12 放電マスク中フラグ
        selectSQL.append(       " E_KEIHOR.A_TIDENMSKC_FLG,");    // 13 停電マスク中フラグ
        selectSQL.append(       " E_KEIHOR.A_KEIHO_MSKC_FLG,");   // 14 警報マスク中フラグ
        selectSQL.append(       " E_KEIHOR.A_SINSETU_FLG,");      // 15 新設試験中モードフラグ
        selectSQL.append(       " E_KEIHOR.A_SITEN_CD,");         // 16 ブロック支店CD
        selectSQL.append(       " E_KEIHOR.A_EIGYO_CD,");         // 17 県域支店CD
        selectSQL.append(       " E_KEIHOR.A_SC_CD,");            // 18 サービスセンタCD
        selectSQL.append(       " E_KEIHOR.A_BILL_ID");           // 19 ビルID
        selectSQL.append(  " FROM E_KEIHOR,");
        selectSQL.append(       " E_MATI_TIMER");
        selectSQL.append( " WHERE E_KEIHOR.A_KEIHO_ID = E_MATI_TIMER.A_RECV_ID");  // 結合キー: 復旧警報ID
        selectSQL.append(   " AND E_MATI_TIMER.A_RECV_ID IS NOT NULL ");            // 復旧ID:NOT NULL
        selectSQL.append(   " AND E_MATI_TIMER.A_YOKUSISBT_CD = ").append(tiden);  // "停電待ち警報"
        selectSQL.append(   " AND (");
        // 検索キー(ビルID)を追加していきます。
        for (int i = 0; i < billIdNum; i++) {
            if (i == 0) {
                selectSQL.append( "E_MATI_TIMER.A_BILL_ID = ?");       // 1件目
            } else {
                selectSQL.append( " OR E_MATI_TIMER.A_BILL_ID = ?");   // 2件目以降
            }
        }
        selectSQL.append(       ")");

        return selectSQL.toString();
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

        // BOからビルIDのリストを取得します。
        ArrayList bilIdList = ((SrchKeyListBO)bo).getKeyList();
        PreparedStatementWrap psWrap = new PreparedStatementWrap(ps);

        // パラメータをセットする際のインデックスです。
        int paramIndex = 1;
        // リストからビルIDを取り出す際のインデックスです。
        int bilIdIndex = 0;

        // 発生側のビルIDをセットします。
        while (bilIdIndex < bilIdList.size()) {
            psWrap.setString(paramIndex, (String)bilIdList.get(bilIdIndex));
            paramIndex++;
            bilIdIndex++;
        }

        // 復旧側のビルIDをセットします。
        bilIdIndex = 0;
        while (bilIdIndex < bilIdList.size()) {
            psWrap.setString(paramIndex, (String)bilIdList.get(bilIdIndex));
            paramIndex++;
            bilIdIndex++;
        }

        // 復旧側のビルIDをセットします。
        bilIdIndex = 0;
        while (bilIdIndex < bilIdList.size()) {
            psWrap.setString(paramIndex, (String)bilIdList.get(bilIdIndex));
            paramIndex++;
            bilIdIndex++;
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
        ResultSetWrap rsWrap = new ResultSetWrap(rs);

        while (rsWrap.next()) {
            UdgenAlarmInfoBO row = new UdgenAlarmInfoBO();

            row.setGenId(rsWrap.getLongNull("A_GEN_ID"));                   //  1 発生警報ID
            row.setRecvId(rsWrap.getLongNull("A_RECV_ID"));                 //  2 復旧警報ID
            row.setHehuFlg(rsWrap.getIntNull("HEHU_FLG"));                  //  3 発生・復旧フラグ
            row.setSotiId(rsWrap.getString("A_SOTI_ID"));                   //  4 監視装置ID
            row.setSisnkaiCd(rsWrap.getIntNull("A_SISNKAI_SO_CD"));         //  5 監視設備資産管理会社CD
            row.setKeihouCd(rsWrap.getIntNull("A_KEIHOU_CD"));              //  6 警報内容CD
            row.setKeihouSbtCd(rsWrap.getIntNull("A_KEIHOUSBT_CD"));        //  7 警報種別CD
            row.setKeihoSibtCd(rsWrap.getIntNull("A_KEIHO_SIBT_CD"));       //  8 警報識別CD
            row.setKeihoSistCd(rsWrap.getIntNull("A_KEIHO_SIST_CD"));       //  9 警報識別詳細CD
            row.setTikitansiSbtCd(rsWrap.getIntNull("A_TIKITANSISBT_CD"));  // 10 地気端子種別CD
            row.setEnsikenFlg(rsWrap.getIntNull("A_ENSIKEN_FLG"));          // 11 遠隔試験中フラグ
            row.setHoudenFlg(rsWrap.getIntNull("A_HOUDEN_FLG"));            // 12 放電マスク中フラグ
            row.setTidenMskcFlg(rsWrap.getIntNull("A_TIDENMSKC_FLG"));      // 13 停電マスク中フラグ
            row.setKeihoMskcFlg(rsWrap.getIntNull("A_KEIHO_MSKC_FLG"));     // 14 警報マスク中フラグ
            row.setSinsetuFlg(rsWrap.getIntNull("A_SINSETU_FLG"));          // 15 新設試験中モードフラグ
            row.setSitenCd(rsWrap.getIntNull("A_SITEN_CD"));                // 16 ブロック支店CD
            row.setEigyoCd(rsWrap.getIntNull("A_EIGYO_CD"));                // 17 県域支店CD
            row.setScCd(rsWrap.getIntNull("A_SC_CD"));                      // 18 サービスセンタCD
            row.setBillId(rsWrap.getString("A_BILL_ID"));                   // 19 ビルID

            list.add(row);
        }

        return list;
    }

}

/*
 * $Log: PowerfailWaitingAlarmCancelGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
