package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.common.itemname;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.common.SComContactHeaderGetResBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] NOPS接続の連絡先ヘッダ情報名称検索クラスです。</p>
 * <p>[詳 細] 対応する連絡先ヘッダ情報名称が存在する場合、その名称を返します</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 崇夫
 */
public final class ItemNameGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ItemNameGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "連絡先ヘッダ情報名称検索（NOPS接続）";

    /**
     * ビルランク（一般）です。
     */
    private static final int BLRANK_NORMAL = 2;

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "ItemNameGetDAO");
    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(ItemNameGetDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public ItemNameGetDAO(String userId) {

        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] SQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL文
     */
    protected String createSql(IBusinessObject bo) {

        // 引継ぎ検索条件
        ItemNameGetBO ibo = (ItemNameGetBO) bo;

        // SQLの作成
        StringBuffer sql = new StringBuffer();

        sql.append("SELECT " + HINT + " ");
            sql.append("B_TBL.A_BILL_NM BILL_TA_NM, ");                            // ビル名称
            sql.append("B_TBL.A_BILL_KNM BILL_KNM, ");                             // ビル読み仮名称
            sql.append("B_TBL.A_BILL_RID A_BILL_RID, ");                           // ビル履歴ID
            sql.append("B_TBL.A_BLRANK_CD BLRANK_CD, ");                           // ビルランクCD
            sql.append("C_TBL.A_SITEN_NM SITEN_NM, ");                             // ブロック支店名称
            sql.append("C_TBL.A_SITEN_RID A_SITEN_RID, ");                         // ブロック支店履歴ID
            sql.append("D_TBL.A_EIGYO_NM EIGYO_NM, ");                             // 県域支店名称
            sql.append("D_TBL.A_EIGYO_RID A_EIGYO_RID, ");                         // 県域支店履歴ID
            sql.append("E_TBL.A_SC_NM SC_NM, ");                                   // サービスセンタ名称
            sql.append("E_TBL.A_SC_RID A_SC_RID, ");                               // サービスセンタ履歴ID
            sql.append("F_TBL.A_SISNKAI_NM SISNKAI_NM, ");                         // 資産管理会社名称（ビル）
            sql.append("F_TBL.A_SISNKAI_RID A_SISNKAI_BK_RID, ");                  // 資産管理会社履歴ID（ビル）
            sql.append("F_TBL.A_SISNKAI_CD A_SISNKAI_CD, ");                       // 資産管理会社CD（ビル）
            sql.append("BR.A_BLRANK_NM BLRANK_NM ");                               // ビルランク名称
        sql.append("FROM ");
            sql.append("(SELECT " + HINT + " ");
                sql.append("? AS BILL_ID, ");                                      // ビルID
                sql.append("? AS SITEN_CD, ");                                     // ブロック支店CD
                sql.append("? AS EIGYO_CD, ");                                     // 県域支店CD
                sql.append("? AS SC_CD ");                                         // サービスセンタCD
            sql.append("FROM ");
                sql.append("DUAL) SRC_TBL, ");
            sql.append("E_KIKIBILL B_TBL, ");                                      // ビルテーブル
            sql.append("E_SITEN C_TBL, ");                                         // ブロック支店テーブル
            sql.append("E_EIGYO D_TBL, ");                                         // 県域支店テーブル
            sql.append("E_SC E_TBL, ");                                            // サービスセンタテーブル
            sql.append("E_SISNKAI F_TBL, ");                                       // 資産管理会社テーブル
            sql.append("(SELECT TO_NUMBER(A_CODE_PROP) As A_BLRANK_CD, A_CODE_PROP_NM As A_BLRANK_NM ");
            sql.append("FROM E_MULTIPURP_CODE WHERE A_MULTCODE_ID = '" + MultipurpCodeManager.BILL_RANK + "' ");
            sql.append("AND A_YUKO_FROM_DT <= SYSDATE  AND A_YUKO_END_DT > SYSDATE) BR ");

        sql.append("WHERE ");
            sql.append("B_TBL.A_BILL_ID (+) = SRC_TBL.BILL_ID AND ");
            sql.append("B_TBL.A_GENYOU_FLG (+) = " + GenyouFlgConstants.FLAG_ON + " AND ");
            sql.append("B_TBL.A_BLRANK_CD = BR.A_BLRANK_CD(+) AND ");
            sql.append("C_TBL.A_SITEN_CD (+) = SRC_TBL.SITEN_CD AND ");
            sql.append("C_TBL.A_GENYOU_FLG (+) = " + GenyouFlgConstants.FLAG_ON + " AND ");
            sql.append("D_TBL.A_EIGYO_CD (+) = SRC_TBL.EIGYO_CD AND ");
            sql.append("D_TBL.A_GENYOU_FLG (+) = " + GenyouFlgConstants.FLAG_ON + " AND ");
            sql.append("E_TBL.A_SC_CD (+) = SRC_TBL.SC_CD AND ");
            sql.append("E_TBL.A_GENYOU_FLG (+) = " + GenyouFlgConstants.FLAG_ON + " AND ");
            sql.append("F_TBL.A_SISNKAI_CD (+) = B_TBL.A_SISNKAI_CD AND ");
            sql.append("F_TBL.A_GENYOU_FLG (+) = " + GenyouFlgConstants.FLAG_ON);

        return sql.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps PreparedStatementオブジェクト
     * @param bo ビジネスオブジェクト
     * @return PreparedStatementオブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo)
                    throws SQLException {
        // カウント
        int index = 0;
        // 引継ぎ検索条件
        ItemNameGetBO ibo = (ItemNameGetBO) bo;

        ps.setString(++index, ibo.getBillId()); // ビルＩＤ
        ps.setShort(++index, ibo.getSitenCd()); // ブロック支店ＣＤ
        ps.setShort(++index, ibo.getEigyoCd()); // 県域支店ＣＤ
        ps.setShort(++index, ibo.getSCCd());    // サービスセンターＣＤ

        return ps;
    }

    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs ResultSetオブジェクト
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList list = new ArrayList();
        Map record = null;

        if (rs.next()) {
            record = new HashMap();
            if (rs.getString(ItemNameGetBO.SQL_BLRANK_CD) != null
              && rs.getInt(ItemNameGetBO.SQL_BLRANK_CD) != BLRANK_NORMAL
              && rs.getString(ItemNameGetBO.SQL_BLRANK_NM) != null) {
                record.put(ItemNameGetBO.SQL_BILL_NM,
                        (rs.getString(ItemNameGetBO.SQL_BLRANK_NM) + rs.getString(ItemNameGetBO.SQL_BILL_NM)));

            } else {
                record.put(ItemNameGetBO.SQL_BILL_NM,
                        (rs.getString(ItemNameGetBO.SQL_BILL_NM)));
            }
            record.put(ItemNameGetBO.SQL_BILL_KNM,
                rs.getString(ItemNameGetBO.SQL_BILL_KNM));           // ビル読み仮名称
            record.put(ItemNameGetBO.SQL_SITEN_NM,
                rs.getString(ItemNameGetBO.SQL_SITEN_NM));           // ブロック支店名称
            record.put(ItemNameGetBO.SQL_EIGYO_NM,
                rs.getString(ItemNameGetBO.SQL_EIGYO_NM));           // 県域支店名称
            record.put(ItemNameGetBO.SQL_SC_NM,
                rs.getString(ItemNameGetBO.SQL_SC_NM));              // サービスセンター名称
            record.put(ItemNameGetBO.SQL_SISNKAI_NM,
                rs.getString(ItemNameGetBO.SQL_SISNKAI_NM));         // 資産管理会社名称
            record.put(ItemNameGetBO.SQL_SITEN_RID,
                rs.getString(ItemNameGetBO.SQL_SITEN_RID));          // ブロック支店履歴ID
            record.put(ItemNameGetBO.SQL_EIGYO_RID,
                rs.getString(ItemNameGetBO.SQL_EIGYO_RID));          // 県域支店CD
            record.put(ItemNameGetBO.SQL_SC_RID,
                rs.getString(ItemNameGetBO.SQL_SC_RID));             // サービスセンタ履歴ID
            record.put(ItemNameGetBO.SQL_BILL_RID,
                rs.getString(ItemNameGetBO.SQL_BILL_RID));           // ビル履歴ID
            record.put(ItemNameGetBO.SQL_SISNKAI_BK_RID,
                rs.getString(ItemNameGetBO.SQL_SISNKAI_BK_RID));     // 資産管理会社履歴ID（ビル）
            record.put(ItemNameGetBO.SQL_SISNKAI_CD,
                rs.getString(ItemNameGetBO.SQL_SISNKAI_CD));         // 資産管理会社CD（ビル）

            //リストに検索結果を1件追加します。
            list.add(record);
        }

        return list;
    }
}

/*
 * $Log: ItemNameGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
