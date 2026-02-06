package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskcFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 警報マスク中の抑止対象警報を取得するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 */
final class AlarmMaskDeterTargetGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskDeterTargetGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報マスク中抑止対象警報取得クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("", "AlarmMaskDeterTargetGetDAO");

    /**
     * 検索用のSQL文です。
     */
    private StringBuffer selectSQL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AlarmMaskDeterTargetGetDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 実行機能名を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID(null)
     */
    public AlarmMaskDeterTargetGetDAO(String newFunctionName, String newUserId) {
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
        final int genyou = GenyouFlgConstants.FLAG_ON;  // "現用データ"
        // 警報マスク中フラグの定数です。
        final int mskc = KeihoMskcFlgConstants.MASK;    // "マスク中"

        // BOから処理対象となるビルIDの件数を取得します。
        int billIdNum = ((SrchKeyListBO)bo).getKeyList().size();


        selectSQL = new StringBuffer();
        selectSQL.append("SELECT ").append(HINT);
        selectSQL.append(      " E_KEIHO.A_KEIHO_ID,");         //  1 警報ID
        selectSQL.append(      " E_KEIHO.A_SOTI_ID,");          //  2 監視装置ID
        selectSQL.append(      " E_SOTI.A_SISNKAI_CD,");        //  3 監視設備資産管理会社CD
        selectSQL.append(      " E_KEIHO.A_KEIHOU_CD,");        //  4 警報内容CD
        selectSQL.append(      " E_KEIHO.A_KEIHOUSBT_CD,");     //  5 警報種別CD
        selectSQL.append(      " E_KEIHO.A_KEIHO_SIBT_CD,");    //  6 警報識別CD
        selectSQL.append(      " E_KEIHO.A_KEIHO_SIST_CD,");    //  7 警報識別詳細CD
        selectSQL.append(      " E_KEIHO.A_TIKITANSISBT_CD,");  //  8 地気端子種別CD
        selectSQL.append(      " E_KEIHO.A_ENSIKEN_FLG,");      //  9 遠隔試験中フラグ
        selectSQL.append(      " E_KEIHO.A_HOUDEN_FLG,");       // 10 放電マスク中フラグ
        selectSQL.append(      " E_KEIHO.A_TIDENMSKC_FLG,");    // 11 停電マスク中フラグ
        selectSQL.append(      " E_KEIHO.A_SINSETU_FLG,");      // 12 新設試験中モードフラグ
        selectSQL.append(      " E_KEIHO.A_SITEN_CD,");         // 13 ブロック支店CD
        selectSQL.append(      " E_KEIHO.A_EIGYO_CD,");         // 14 県域支店CD
        selectSQL.append(      " E_KEIHO.A_SC_CD,");            // 15 サービスセンタCD
        selectSQL.append(      " E_KEIHO.A_BILL_ID");           // 16 ビルID
        selectSQL.append( " FROM E_KEIHO,");            // 発生中警報E
        selectSQL.append(      " E_SOTI");              // 監視装置E
        selectSQL.append(" WHERE E_KEIHO.A_SOTI_ID = E_SOTI.A_SOTI_ID");      // 結合キー: 監視装置ID
        selectSQL.append(  " AND E_KEIHO.A_KEIHO_MSKC_FLG = ").append(mskc);  // "マスク中"
        selectSQL.append(  " AND E_SOTI.A_GENYOU_FLG = ").append(genyou);     // "現用データ"
        selectSQL.append(  " AND (");

        for (int i = 0; i < billIdNum; i++) {
            if (i == 0) {
                selectSQL.append("E_KEIHO.A_BILL_ID = ?");      // 1件目
            } else {
                selectSQL.append(" OR E_KEIHO.A_BILL_ID = ?");  // 2件目以降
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

            row.setGenId(rsWrap.getLongNull("A_KEIHO_ID"));                 //  1 警報ID
            row.setSotiId(rsWrap.getString("A_SOTI_ID"));                   //  2 監視装置ID
            row.setSisnkaiCd(rsWrap.getIntNull("A_SISNKAI_CD"));            //  3 監視設備資産管理会社CD
            row.setKeihouCd(rsWrap.getIntNull("A_KEIHOU_CD"));              //  4 警報内容CD
            row.setKeihouSbtCd(rsWrap.getIntNull("A_KEIHOUSBT_CD"));        //  5 警報種別CD
            row.setKeihoSibtCd(rsWrap.getIntNull("A_KEIHO_SIBT_CD"));       //  6 警報識別CD
            row.setKeihoSistCd(rsWrap.getIntNull("A_KEIHO_SIST_CD"));       //  7 警報識別詳細CD
            row.setTikitansiSbtCd(rsWrap.getIntNull("A_TIKITANSISBT_CD"));  //  8 地気端子種別CD
            row.setEnsikenFlg(rsWrap.getIntNull("A_ENSIKEN_FLG"));          //  9 遠隔試験中フラグ
            row.setHoudenFlg(rsWrap.getIntNull("A_HOUDEN_FLG"));            // 10 放電マスク中フラグ
            row.setTidenMskcFlg(rsWrap.getIntNull("A_TIDENMSKC_FLG"));      // 11 停電マスク中フラグ
            row.setSinsetuFlg(rsWrap.getIntNull("A_SINSETU_FLG"));          // 12 新設試験中モードフラグ
            row.setSitenCd(rsWrap.getIntNull("A_SITEN_CD"));                // 13 ブロック支店CD
            row.setEigyoCd(rsWrap.getIntNull("A_EIGYO_CD"));                // 14 県域支店CD
            row.setScCd(rsWrap.getIntNull("A_SC_CD"));                      // 15 サービスセンタCD
            row.setBillId(rsWrap.getString("A_BILL_ID"));                   // 16 ビルID

            list.add(row);
        }

        return list;
    }

}

/*
 * $Log: AlarmMaskDeterTargetGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
