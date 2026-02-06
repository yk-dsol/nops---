package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfosetup;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.misc.UserInfoUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfosetup.EquipInfoRsltMsgBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] ビル情報取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
final class BillInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BillInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル情報取得処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "BillInfoGetDAO");

    /**
     * ビルランクＣＤです。
     */
    private static final String BILLRANK_CD = "002013";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public BillInfoGetDAO(String userId) {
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
        EquipInfoSrchBO equipInfoSrchBO = (EquipInfoSrchBO) bo;

        String strSql = "";
        // SELECT句
        strSql += "SELECT " + HINT + " E.A_SITEN_CD ";     // ビル・ブロック支店コード
        strSql += ",NVL( A.A_SITEN_NM,'？？？？？')  A_SITEN_NM ";     // ブロック支店・ブロック支店名称
        strSql += ",A.A_OPSSBT_CD ";                       // ブロック支店・東西ＯＰＣ識別ＣＤ
        strSql += ",E.A_EIGYO_CD ";                        // ビル・県域支店ＣＤ
        strSql += ",NVL( B.A_EIGYO_NM,'？？？？？')  A_EIGYO_NM ";     // 県域支店・県域支店名称
        strSql += ",E.A_SC_CD ";        // ビル・サービスセンタＣＤ
        strSql += ",NVL( C.A_SC_NM ,'？？？？？？？？？？')  A_SC_NM "; // サービスセンタ・サービスセンタ名称
        strSql += ",E.A_SISNKAI_CD ";   // ビル・資産管理会社ＣＤ
        strSql += ",NVL( D.A_SISNKAI_NM ,'？？？？？？？？？？？？？？？？？？？？')  A_SISNKAI_NM ";
                                                           // 資産管理会社・資産管理会社名称
        strSql += ",E.A_BILL_ID ";      // ビル・ビルＩＤ
        strSql += ",E.A_BILL_NM ";      // ビル・ビル名称
        strSql += ",E.A_BILL_KNM ";     // ビル・ビル読み仮名
        strSql += ",E.A_BLRANK_CD ";    // ビル・ビルランクＣＤ
        strSql += ",F.A_CODE_PROP_NM "; // 汎用コードマスタ・コード名称

        // FROM句
        strSql += "FROM E_SITEN A ";
        strSql += ",E_EIGYO B ";
        strSql += ",E_SC C ";
        strSql += ",E_SISNKAI D ";
        strSql += ",E_KIKIBILL E ";
        strSql += ",E_MULTIPURP_CODE F ";
        // ユーザー区分コードが”お客様端末”の場合に有効。
        if (UserInfoUtil.isCustomerUser (equipInfoSrchBO.getUserKbnCd())) {
            strSql += ",E_OK_KOAREA G ";
        }

        // WHERE句
        strSql += "WHERE ";
        strSql += "E.A_BILL_ID = ? ";
        strSql += "AND ";
        if (equipInfoSrchBO.getSitenCd() != null) {
            strSql += "E.A_SITEN_CD = ? ";
            strSql += "AND ";
        }
        if (equipInfoSrchBO.getEigyoCd() != null) {
            strSql += "E.A_EIGYO_CD = ? ";
            strSql += "AND ";
        }
        if (equipInfoSrchBO.getScCd() != null) {
            strSql += "E.A_SC_CD IN ( ? ";
            for (int i = 0; i < (equipInfoSrchBO.getScCd()).length - 1; i++) {
                strSql += ", ? ";
            }
            strSql += ") ";
            strSql += "AND ";
        }
        strSql += "E.A_GENYOU_FLG           = ? ";
        // ユーザー区分コードが”お客様端末”の場合に有効。
        if (UserInfoUtil.isCustomerUser (equipInfoSrchBO.getUserKbnCd())) {
            strSql += "AND   G.A_TERM_ID        = ? ";
            strSql += "AND   G.A_BILL_ID        = E.A_BILL_ID ";
        }
        strSql += "AND   A.A_SITEN_CD(+)    = E.A_SITEN_CD ";
        strSql += "AND   A.A_GENYOU_FLG(+)  = ? ";
        strSql += "AND   B.A_EIGYO_CD(+)    = E.A_EIGYO_CD ";
        strSql += "AND   B.A_GENYOU_FLG(+)  = ? ";
        strSql += "AND   C.A_SC_CD(+)       = E.A_SC_CD ";
        strSql += "AND   C.A_GENYOU_FLG(+)  = ? ";
        strSql += "AND   D.A_SISNKAI_CD(+)  = E.A_SISNKAI_CD ";
        strSql += "AND   D.A_GENYOU_FLG(+)  = ? ";
        strSql += "AND   F.A_MULTCODE_ID(+) = '" + BILLRANK_CD + "' ";
        strSql += "AND   F.A_CODE_PROP(+)   = E.A_BLRANK_CD ";
        strSql += "AND   F.A_YUKO_FROM_DT(+) <= SYSDATE ";
        strSql += "AND   F.A_YUKO_END_DT(+) > SYSDATE ";

        return strSql;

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

        // 格納オブジェクトを取得
        EquipInfoSrchBO equipInfoSrchBO = (EquipInfoSrchBO)bo;
        // SQLのパラメータ設定
        int index = 1;

        ps.setString(index++, equipInfoSrchBO.getBillId()); // ビルＩＤ

        if (equipInfoSrchBO.getSitenCd() != null) {
            ps.setInt(index++, equipInfoSrchBO.getSitenCd()[0]); // ブロック支店ＣＤ
        }
        if (equipInfoSrchBO.getEigyoCd() != null) {
            ps.setInt(index++, equipInfoSrchBO.getEigyoCd()[0]); // 県域支店ＣＤ
        }
        if (equipInfoSrchBO.getScCd() != null) {
            for (int i = 0; i < (equipInfoSrchBO.getScCd()).length; i++) {
                ps.setInt(index++, (equipInfoSrchBO.getScCd())[i]); // サービスセンタＣＤ
            }
        }

        ps.setInt(index++, equipInfoSrchBO.getGenyouFlg());  // 現用フラグ
        // ユーザ区分コードが”お客様端末”の場合のみ有効とする。
        if (UserInfoUtil.isCustomerUser(equipInfoSrchBO.getUserKbnCd())) {
            ps.setString(index++, equipInfoSrchBO.getTermId());  // 端末管理ＩＤ
        }
        ps.setInt(index++, equipInfoSrchBO.getGenyouFlg());
        ps.setInt(index++, equipInfoSrchBO.getGenyouFlg());
        ps.setInt(index++, equipInfoSrchBO.getGenyouFlg());
        ps.setInt(index++, equipInfoSrchBO.getGenyouFlg());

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

        List list = new ArrayList();

        if (rs.next()) {

            EquipInfoRsltMsgBO row = new EquipInfoRsltMsgBO();
            row.setSitenCd((rs.getInt("A_SITEN_CD")));                // ブロック支店ＣＤ
            row.setSitenNm(rs.getString("A_SITEN_NM"));               // ブロック支店名称
            row.setOpcSbtCd(rs.getInt("A_OPSSBT_CD"));                // 東西ＯＰＣ識別ＣＤ
            row.setEigyoCd(rs.getInt("A_EIGYO_CD"));                  // 県域支店ＣＤ
            row.setEigyoNm(rs.getString("A_EIGYO_NM"));               // 県域支店名称
            row.setScCd(rs.getInt("A_SC_CD"));                        // サービスセンタＣＤ
            row.setScNm(rs.getString("A_SC_NM"));                     // サービスセンタ名称
            row.setSisnkaiCd(rs.getInt("A_SISNKAI_CD"));              // 資産管理会社ＣＤ
            row.setSisnkaiNm(rs.getString("A_SISNKAI_NM"));           // 資産管理会社名称
            row.setBillId(rs.getString("A_BILL_ID"));                 // ビルＩＤ
            row.setBillNm(rs.getString("A_BILL_NM"));                 // ビル名称
            row.setBillKNm(rs.getString("A_BILL_KNM"));               // ビル読み仮名
            ResultSetWrap wrap = new ResultSetWrap(rs);
            row.setBillRankCd(wrap.getIntNull("A_BLRANK_CD"));        // ビルランクＣＤ
            row.setBillRankNm(rs.getString("A_CODE_PROP_NM")); // コード名称
            list.add(row);
        }

        return list;
    }


}

/*
 * $Log: BillInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
