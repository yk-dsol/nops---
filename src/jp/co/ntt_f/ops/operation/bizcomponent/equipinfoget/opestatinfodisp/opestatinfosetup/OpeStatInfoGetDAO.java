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
 * <p>[概 要] 運転状態情報項目取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
final class OpeStatInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "運転状態情報項目取得処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "OpeStatInfoGetDAO");


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public OpeStatInfoGetDAO(String userId) {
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
        strSql += "SELECT " + HINT + " A.A_SOTI_ID ";
        strSql += ",B.A_SKNKOMOKU_NM ";
        strSql += ",B.A_SHORI_NO ";

        // FROM句
        strSql += "FROM E_SOTI A ";
        strSql += ",E_SIKENKOMOKU B ";

        // WHERE句
        strSql += "WHERE ";
        if (eventFlg == EquipInfoSrchBO.EVENTFGL_BILLINFOGET) {
            strSql += "A.A_BILL_ID = ? ";
        } else if (eventFlg == EquipInfoSrchBO.EVENTFGL_BARCODEINFOGET) {
            strSql += "A.A_SOTI_ID IN ( ? ";
            for (int i = 1; i < equipInfoSrchBO.getSotiIdCnt(); i++) {
                strSql += ", ? ";
            }
            strSql += ") ";
        }
        // 端末がお客様で、かつお客様に見せる必要のない監視装置がある場合
        if (UserInfoUtil.isCustomerUser(equipInfoSrchBO.getUserKbnCd())
            && equipInfoSrchBO.getAssetsManageCoCond() == EquipInfoSrchBO.ASSETSMANAGECO_CONDFLG_ON) {

            strSql += "AND A.A_SISNKAI_CD IN ( ";
            // 副問い合わせ句
            strSql += "SELECT DISTINCT C.A_SISNKAI_CD ";
            strSql += "FROM E_OK_KAN_SET_SISN C ";
            strSql += "WHERE C.A_TERM_ID = ? ";
            strSql += "AND   C.A_SETTEI_CD <> ? ";
            strSql += " ) ";
        }

        strSql += "AND A.A_GENYOU_FLG  = ? ";
        strSql += "AND B.A_US_KBN      = ? ";
        strSql += "AND B.A_SIKENGRP_CD = A.A_SIKENGRP_CD ";

        // ORDER BY句
        strSql += "ORDER BY A.A_SOTI_ID ";
        strSql += ",B.A_SHORI_NO ";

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

        // SQLのパラメータ設定
        // 格納オブジェクトを取得
        EquipInfoSrchBO equipInfoSrchBO = (EquipInfoSrchBO)bo;
        int eventFlg = equipInfoSrchBO.getEventFlg();
        int index = 1;
        if (eventFlg  == EquipInfoSrchBO.EVENTFGL_BILLINFOGET) {
            ps.setString(index++, equipInfoSrchBO.getBillId());
        } else if (eventFlg  == EquipInfoSrchBO.EVENTFGL_BARCODEINFOGET) {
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

        while (rs.next()) {

            ArrayList record = new ArrayList();

            record.add(rs.getString("A_SOTI_ID"));      // 監視装置ＩＤ
            record.add(rs.getString("A_SKNKOMOKU_NM")); // 試験項目名称
            record.add(rs.getString("A_SHORI_NO"));     // 処理番号

            list.add(record);
        }

        return list;
    }

}

/*
 * $Log: OpeStatInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */