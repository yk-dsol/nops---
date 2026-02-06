package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfosetup;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.misc.UserInfoUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 装置群リスト情報取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/3/30 CWK2-0225 SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 * @author 2006/3/30 梅崎 聡 CWK2-0225 SI3 SQL改善
 */
final class EquipListInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipListInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "装置群リスト情報取得処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    // CWK2-0225 SI3 修正開始
//  /**
//   * ヒント句です。
//   */
//  private static final String HINT = DBUtil.createSelHint("", "EquipListInfoGetDAO");
    /**
    * ヒント句1です。
    */
    private static final String HINT1 = DBUtil.createSelHint(
                    "PUSH_SUBQ INDEX(B E_SOTI_N2) INDEX(A E_SOTIGN_P) USE_NL(A B)",
                    "EquipListInfoGetDAO");

    /**
     * ヒント句2です。
     */
     private static final String HINT2 = DBUtil.createSelHint(
                    "PUSH_SUBQ INDEX(B E_SOTI_N1) INDEX(A E_SOTIGN_P) USE_NL(A B)",
                    "EquipListInfoGetDAO");
    // CWK2-0225 SI3 修正修正


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public EquipListInfoGetDAO(String userId) {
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

        int eventFlg = equipInfoSrchBO.getEventFlg();

        String strSql = "";

        // SELECT句
        // CWK2-0225 SI3 修正開始
//      strSql += "SELECT " + HINT + " DISTINCT A.A_SOTIGN_CD ";
        strSql += "SELECT ";
        if (eventFlg == EquipInfoSrchBO.EVENTFGL_BILLINFOGET) {
            strSql += HINT1;
        } else if (eventFlg == EquipInfoSrchBO.EVENTFGL_BARCODEINFOGET) {
            strSql += HINT2;
        }
        strSql += " DISTINCT A.A_SOTIGN_CD ";
        // CWK2-0225 SI3 修正終了
        strSql += ",A.A_SOTIGN_NM ";

        // FROM句
        strSql += "FROM E_SOTIGN A ";
        strSql += ",E_SOTI B ";

        // WHERE句
        strSql += "WHERE ";
        if (eventFlg == EquipInfoSrchBO.EVENTFGL_BILLINFOGET) {
            strSql += "B.A_BILL_ID = ? ";
        } else if (eventFlg == EquipInfoSrchBO.EVENTFGL_BARCODEINFOGET) {
            strSql += "B.A_SOTI_ID IN ( ? ";
            for (int i = 1; i < equipInfoSrchBO.getSotiIdCnt(); i++) {
                strSql += ", ? ";
            }
            strSql += ") ";
        }

        // 端末がお客様で、かつお客様に見せる必要のない監視装置がある場合
        if (UserInfoUtil.isCustomerUser(equipInfoSrchBO.getUserKbnCd())
            && equipInfoSrchBO.getAssetsManageCoCond() == EquipInfoSrchBO.ASSETSMANAGECO_CONDFLG_ON) {

            strSql += "AND B.A_SISNKAI_CD IN ( ";
            // 副問い合わせ句
            strSql += "SELECT DISTINCT C.A_SISNKAI_CD ";
            strSql += "FROM E_OK_KAN_SET_SISN C ";
            strSql += "WHERE C.A_TERM_ID = ? ";
            strSql += "AND   C.A_SETTEI_CD <> ? ";
            strSql += " ) ";
        }

        strSql += "AND B.A_GENYOU_FLG   = ? ";
        strSql += "AND ( ";
        strSql += "     EXISTS ( ";
        // CWK2-0225 SI3 修正開始
//      strSql += "     SELECT 1 ";
        strSql += "     SELECT /*+ INDEX(D E_SIKENKOMOKU_P) USE_NL(B D) */ 1 ";
        // CWK2-0225 SI3 修正終了
        strSql += "     FROM E_SIKENKOMOKU D ";
        strSql += "     WHERE D.A_US_KBN     = ? ";
        strSql += "     AND D.A_SIKENGRP_CD  = B.A_SIKENGRP_CD) ";
        strSql += "    OR ";
        strSql += "     B.A_SOTI_IF_CD = ? ";
        strSql += "    ) ";
        strSql += "AND A.A_SOTIGN_CD    = B.A_SOTIGN_CD ";

        // ORDER BY句
        strSql += "ORDER BY A.A_SOTIGN_NM ";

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
        // 引継ぎ検索条件
        EquipInfoSrchBO equipInfoSrchBO = (EquipInfoSrchBO) bo;

        int eventFlg = equipInfoSrchBO.getEventFlg();

        // SQLのパラメータ設定
        int index = 1;
        if (eventFlg == EquipInfoSrchBO.EVENTFGL_BILLINFOGET) {
            ps.setString(index++, equipInfoSrchBO.getBillId());
        } else if (eventFlg == EquipInfoSrchBO.EVENTFGL_BARCODEINFOGET) {
            for (int i = 0; i < equipInfoSrchBO.getSotiIdCnt(); i++) {
                ps.setString(index++, (equipInfoSrchBO.getSotiId())[i]);
            }
        }

        // 端末がお客様で、かつお客様に見せる必要のない監視装置がある場合
        if (UserInfoUtil.isCustomerUser(equipInfoSrchBO.getUserKbnCd())
            && equipInfoSrchBO.getAssetsManageCoCond() == EquipInfoSrchBO.ASSETSMANAGECO_CONDFLG_ON) {

            ps.setString(index++, equipInfoSrchBO.getTermId());  // 端末管理ＩＤ
            ps.setInt(index++, equipInfoSrchBO.getSetteiCd());   // 設定状況ＣＤ
        }

        ps.setInt(index++, equipInfoSrchBO.getGenyouFlg());      // 現用フラグ
        ps.setInt(index++, equipInfoSrchBO.getUsKbn());          // 試験・運用区分
        ps.setInt(index++, equipInfoSrchBO.getSotiIfCd());       // 設備Ｉ／Ｆ種別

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
        while (rs.next()) {

            ArrayList record = new ArrayList();

            record.add(new Integer(rs.getInt("A_SOTIGN_CD")));   // 装置群ＣＤ
            record.add(rs.getString("A_SOTIGN_NM"));           // 装置群名称

            list.add(record);
        }

        return list;
    }

}

/*
 * $Log: EquipListInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
