package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.severedestruction;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractDblinkSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 激甚切替時、切戻時においてビル削除の対象となる情報を取得します。</p>
 * <p>[詳 細] 災対・情報表示・お客様監視端末で基本監視の場合です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/4/24 CWK2-0077SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 後藤 正樹
 * @author 2006/4/24 戸谷 孝太郎 CWK2-0077SP バグ修正
 * @see AbstractDblinkSelectDAO
 */
public final class SelectSevereDestructionDelBillCountryBasicDAO extends AbstractDblinkSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSevereDestructionDelBillCountryBasicDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "削除対象ビル情報検索処理(災対・情報表示・お客様監視端末)";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectSevereDestructionDelBillCountryBasicDAO.class);

    /**
     * 端末管理IDです。(検索条件で使用)
     */
    private String clientId = null;

    /**
     * ユーザ区分CDです。(検索条件で使用)
     */
    private int userKbnCd = 0;

    /**
     * 東西OPC識別CDです。(検索条件で使用)
     */
    private int opcSbtCd = 0;

    /**
     * 激甚更新フラグです。
     */
    private int svreFlg = 0;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     * @param clientId  端末管理ID
     * @param userKbnCd ユーザ区分CD
     * @param opcSbtCd 東西OPC識別CD
     * @param svreFlg 激甚更新フラグ
     */
     public SelectSevereDestructionDelBillCountryBasicDAO(String newUserId,
                                                          String clientId,
                                                          int userKbnCd,
                                                          int opcSbtCd,
                                                          int svreFlg) {
         super(FUNCTION_NAME, newUserId);
         this.clientId  = clientId;
         this.userKbnCd = userKbnCd;
         this.opcSbtCd  = opcSbtCd;
         this.svreFlg   = svreFlg;
     }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        StringBuffer sb = new StringBuffer();

        sb.append(" SELECT  ");
        sb.append(DBUtil.createSelHint("", "SelectSevereDestructionDelBillCountryBasicDAO"));
        sb.append("   DISTINCT K.A_BILL_ID AS A_BILL_ID ");
        sb.append(" FROM ");
        sb.append("   E_USER     U,  ");
        sb.append("   V_KIKIBILL K, ");
        sb.append("   E_SITEN    S ");
        sb.append(" WHERE ");
        sb.append("       U.A_TERM_ID    = ?  ");
        sb.append("   AND U.A_USERkBN_CD = ?  ");
        sb.append("   AND S.A_SITEN_CD   = K.A_SITEN_CD ");
        sb.append("   AND S.A_OPSSBT_CD  = ? ");
        //CWK2-0077SP 修正開始
//        sb.append("   AND ((U.A_SITEN_CD = K.A_SITEN_CD AND ");
//        sb.append("         U.A_EIGYO_CD = K.A_EIGYO_CD AND ");
//        sb.append("         U.A_SC_CD    = K.A_SC_CD ) OR ");
//        sb.append("        (U.A_SITEN_CD = K.A_SITEN_CD AND ");
//        sb.append("         U.A_EIGYO_CD = K.A_EIGYO_CD AND ");
//        sb.append("         U.A_SC_CD    = 0 ) OR ");
//        sb.append("        (U.A_SITEN_CD = K.A_SITEN_CD AND ");
//        sb.append("         U.A_EIGYO_CD = 0 AND ");
//        sb.append("         U.A_SC_CD    = 0 ) OR ");
//        sb.append("        (U.A_SITEN_CD = 0 AND ");
//        sb.append("         U.A_EIGYO_CD = 0 AND ");
//        sb.append("         U.A_SC_CD    = 0 )) ");
        sb.append("    AND (");
        sb.append("        (U.A_SITEN_CD = K.A_SITEN_CD AND ");
        sb.append("         U.A_EIGYO_CD = K.A_EIGYO_CD AND ");
        sb.append("         U.A_SC_CD    = K.A_SC_CD) OR ");
        sb.append("        (U.A_SITEN_CD = K.A_SITEN_CD AND ");
        sb.append("         U.A_EIGYO_CD = K.A_EIGYO_CD AND ");
        sb.append("         U.A_SC_CD    = 0) OR ");
        sb.append("        (U.A_SITEN_CD = K.A_SITEN_CD AND ");
        sb.append("         U.A_EIGYO_CD = 0 AND ");
        sb.append("         U.A_SC_CD    = 0) ");
        sb.append("    )  ");
        //CWK2-0077SP 修正終了

        sb.append("  AND K.A_GENYOU_FLG = ? ");
        sb.append("  AND S.A_GENYOU_FLG = ? ");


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

        int index = 1;
        ps.setString(index++, clientId);
        ps.setInt(index++, userKbnCd);

        // 切り替え・引き取り中の場合
        if (svreFlg == GekijinFlgConstants.CHANGE_RECEIPT) {
            ps.setInt(index++, getReverseOpcSbtCd());
        // 切り戻し・引き取り中の場合
        } else {
            ps.setInt(index++, opcSbtCd);
        }
        ps.setInt(index++, GenyouFlgConstants.FLAG_ON);
        ps.setInt(index++, GenyouFlgConstants.FLAG_ON);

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
            list.add(rs.getString("A_BILL_ID"));
        }
        return list;
    }
}

/*
 * $Log: SelectSevereDestructionDelBillCountryBasicDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */