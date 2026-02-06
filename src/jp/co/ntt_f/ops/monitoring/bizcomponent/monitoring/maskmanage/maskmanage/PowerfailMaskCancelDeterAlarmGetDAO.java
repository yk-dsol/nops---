package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 判断前停電マスク中抑止対象警報取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2007/01/11 v2_2-01 新規</p>
 * <p>[履 歴] 2007/03/06 CW22-0075SI 修正 </p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/01/19 小分校光浩 初版
 * @author 2007/03/06 小西仁志 CW22-0075SI修正
 */
final class PowerfailMaskCancelDeterAlarmGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMaskCancelDeterAlarmGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "判断前停電マスク中抑止対象警報取得クラス";

    /**
     * ヒント句です。
     */
    private static final String HINT
        = DBUtil.createSelHint("", "PowerfailMaskCancelDeterAlarmGetDAO");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailMaskCancelDeterAlarmGetDAO() {
        this(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザＩＤ（null）
     */
    public PowerfailMaskCancelDeterAlarmGetDAO(String newFunctionName, String newUserId) {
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

        // BOから処理対象となるビルIDの件数を取得します。
        int billIdNum = ((SrchKeyListBO)bo).getKeyList().size();

        final int flagMask = TidenMskcFlgConstants.BEFORE_JUDGE;  // 停電マスク中フラグ = "判断前"

        StringBuffer selectSQL = new StringBuffer();
        selectSQL.append("SELECT ").append(HINT);
        selectSQL.append(" E_KEIHO.A_KEIHO_ID,");         //  1 警報ID
        selectSQL.append(" E_KEIHO.A_SOTI_ID,");          //  2 監視装置ID
        //selectSQL.append(      " E_SOTI.A_SISNKAI_CD,");        //  3 監視設備資産管理会社CD
        selectSQL.append(" E_KEIHO.A_KEIHOU_CD,");        //  4 警報内容CD
        selectSQL.append(" E_KEIHO.A_KEIHOUSBT_CD,");     //  5 警報種別CD
        selectSQL.append(" E_KEIHO.A_KEIHO_SIBT_CD,");    //  6 警報識別CD
        selectSQL.append(" E_KEIHO.A_KEIHO_SIST_CD,");    //  7 警報識別詳細CD
        selectSQL.append(" E_KEIHO.A_TIKITANSISBT_CD,");  //  8 地気端子種別CD
        selectSQL.append(" E_KEIHO.A_ENSIKEN_FLG,");      //  9 遠隔試験中フラグ
        selectSQL.append(" E_KEIHO.A_HOUDEN_FLG,");       // 10 放電マスク中フラグ
        selectSQL.append(" E_KEIHO.A_KEIHO_MSKC_FLG,");   // 11 警報マスク中フラグ
        selectSQL.append(" E_KEIHO.A_SINSETU_FLG,");      // 12 新設試験中モードフラグ
        selectSQL.append(" E_KEIHO.A_SITEN_CD,");         // 13 ブロック支店CD
        selectSQL.append(" E_KEIHO.A_EIGYO_CD,");         // 14 県域支店CD
        selectSQL.append(" E_KEIHO.A_SC_CD,");            // 15 サービスセンタCD
        selectSQL.append(" E_KEIHO.A_BILL_ID");           // 16 ビルID
        //CW22-0075SI追加行
        selectSQL.append(", E_SOTI.A_SISNKAI_CD");           // 17 資産管理会社ＣＤ
        //CW22-0075SI変更開始
        //selectSQL.append( " FROM E_KEIHO");
        //selectSQL.append(" WHERE E_KEIHO.A_TIDENMSKC_FLG = ").append(flagMask);   // "判断前"
        selectSQL.append(" FROM E_KEIHO,");
        selectSQL.append(" E_SOTI");
        selectSQL.append(" WHERE E_KEIHO.A_SOTI_ID = E_SOTI.A_SOTI_ID");
        selectSQL.append(" AND E_KEIHO.A_TIDENMSKC_FLG = ").append(flagMask);   // "判断前"
        selectSQL.append(" AND E_SOTI.A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON);  // "現用データ"
        //CW22-0075SI変更終了
        selectSQL.append(" AND (");
        // 検索キー(ビルID)を追加していきます。
        for (int i = 0; i < billIdNum; i++) {
            if (i == 0) {
                selectSQL.append("E_KEIHO.A_BILL_ID = ?");       // 1件目
            } else {
                selectSQL.append(" OR E_KEIHO.A_BILL_ID = ?");   // 2件目以降
            }
        }
        selectSQL.append(")");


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
        int paramIndex = 0;

        while (paramIndex < bilIdList.size()) {
            // リストからビルIDを取得してセットします。
            psWrap.setString(paramIndex + 1, (String)bilIdList.get(paramIndex));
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

            row.setGenId(rsWrap.getLongNull("A_KEIHO_ID"));                //  1 警報ID
            row.setSotiId(rsWrap.getString("A_SOTI_ID"));                  //  2 監視装置ID
            //row.setSisnkaiCd(rsWrap.getIntNull("A_SISNKAI_CD"));           //  3 監視設備資産管理会社CD
            row.setKeihouCd(rsWrap.getIntNull("A_KEIHOU_CD"));             //  4 警報内容CD
            row.setKeihouSbtCd(rsWrap.getIntNull("A_KEIHOUSBT_CD"));       //  5 警報種別CD
            row.setKeihoSibtCd(rsWrap.getIntNull("A_KEIHO_SIBT_CD"));      //  6 警報識別CD
            row.setKeihoSistCd(rsWrap.getIntNull("A_KEIHO_SIST_CD"));      //  7 警報識別詳細CD
            row.setTikitansiSbtCd(rsWrap.getIntNull("A_TIKITANSISBT_CD")); //  8 地気端子種別CD
            row.setEnsikenFlg(rsWrap.getIntNull("A_ENSIKEN_FLG"));         //  9 遠隔試験中フラグ
            row.setHoudenFlg(rsWrap.getIntNull("A_HOUDEN_FLG"));           // 10 放電マスク中フラグ
            row.setKeihoMskcFlg(rsWrap.getIntNull("A_KEIHO_MSKC_FLG"));    // 11 警報マスク中フラグ
            row.setSinsetuFlg(rsWrap.getIntNull("A_SINSETU_FLG"));         // 12 新設試験中モードフラグ
            row.setSitenCd(rsWrap.getIntNull("A_SITEN_CD"));               // 13 ブロック支店CD
            row.setEigyoCd(rsWrap.getIntNull("A_EIGYO_CD"));               // 14 県域支店CD
            row.setScCd(rsWrap.getIntNull("A_SC_CD"));                     // 15 サービスセンタCD
            row.setBillId(rsWrap.getString("A_BILL_ID"));                  // 16 ビルID
            //CW22-0075SI追加行
            row.setSisnkaiCd(rsWrap.getIntNull("A_SISNKAI_CD"));                  // 17 資産管理会社ＣＤ

            list.add(row);
        }

        return list;
    }

}

/*
 * $Log: PowerfailMaskCancelDeterAlarmGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
