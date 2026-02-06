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
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 設備情報取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
final class EquipInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設備情報取得処理";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージ ID です。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "EquipInfoGetDAO");

    /**
     * イベントフラグです。
     */
    private int eventFlg = 0;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public EquipInfoGetDAO(String userId) {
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

        eventFlg = equipInfoSrchBO.getEventFlg();

        String strSql = "";
        // SELECT句
        strSql += "SELECT " + HINT + " A.A_SOTI_ID ";
        if (eventFlg == EquipInfoSrchBO.EVENTFGL_BARCODEINFOGET) {
            strSql += ",A.A_BILL_ID ";
        }
        strSql += ",A.A_KIKI_CD ";
        strSql += ",A.A_SOTI_IF_CD ";
        strSql += ",A.A_SOTIGN_CD ";
        strSql += ",NVL(B.A_SOTIGN_NM,'？？？？？？？？？？？？')  A_SOTIGN_NM ";
        strSql += ",A.A_FLOOR_CD ";
        strSql += ",NVL(C.A_FLOOR_NM ,'？？？？？') A_FLOOR_NM ";
        strSql += ",A.A_SOT_NM1 ";
        strSql += ",A.A_SOT_NM2 ";
        strSql += ",A.A_GOKI ";
        strSql += ",A.A_SISNKAI_CD ";
        strSql += ",NVL(D.A_SISNKAI_NM ,'？？？？？？？？？？？？？？？？？？？？') A_SISNKAI_NM ";

        // FROM句
        strSql += "FROM E_SOTI A ";
        strSql += ",E_SOTIGN B ";
        strSql += ",E_STFOOR C ";
        strSql += ",E_SISNKAI D ";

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
            strSql += "SELECT DISTINCT E.A_SISNKAI_CD ";
            strSql += "FROM E_OK_KAN_SET_SISN E ";
            strSql += "WHERE E.A_TERM_ID = ? ";
            strSql += "AND   E.A_SETTEI_CD <> ? ";
            strSql += " ) ";
        }
        strSql += "AND A.A_GENYOU_FLG    = ? ";
        strSql += "AND ( ";
        strSql += "     EXISTS ( ";
        strSql += "     SELECT 1 ";
        strSql += "     FROM E_SIKENKOMOKU F ";
        strSql += "     WHERE F.A_US_KBN     = ? ";
        strSql += "     AND F.A_SIKENGRP_CD  = A.A_SIKENGRP_CD) ";
        strSql += "    OR ";
        strSql += "     A.A_SOTI_IF_CD = ? ";
        strSql += "    ) ";
        strSql += "AND B.A_SOTIGN_CD(+)  = A.A_SOTIGN_CD ";
        strSql += "AND C.A_FLOOR_CD(+)   = A.A_FLOOR_CD ";
        strSql += "AND D.A_SISNKAI_CD(+) = A.A_SISNKAI_CD ";
        strSql += "AND D.A_GENYOU_FLG(+) = ? ";

        // ORDER BY句
        strSql += "ORDER BY A.A_FLOOR_CD ";
        strSql += ",A.A_KIKI_CD ";
        strSql += ",A.A_GOKI ";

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

        eventFlg = equipInfoSrchBO.getEventFlg();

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
        ps.setInt(index++, equipInfoSrchBO.getGenyouFlg());      // 現用フラグ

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
            ResultSetWrap wrap = new ResultSetWrap(rs);

            record.add(rs.getString("A_SOTI_ID"));   // 監視装置ID

            record.add(new Long(wrap.getLongNull("A_KIKI_CD"))); // 機器品名ＣＤ
            record.add(new Integer(wrap.getIntNull("A_SOTI_IF_CD"))); // 設備ＩＦ種別
            record.add(rs.getString("A_SOT_NM1"));               // 監視装置名称（共有）
            record.add(rs.getString("A_SOT_NM2"));               // 監視装置名称（個別）
            record.add(new Integer(rs.getInt("A_GOKI")));       // 監視装置（号器）
            record.add(new Integer(wrap.getIntNull("A_SOTIGN_CD")));  // 装置群ＣＤ
            record.add(rs.getString("A_SOTIGN_NM"));             // 装置群名称
            record.add(new Integer(rs.getInt("A_FLOOR_CD")));   // 設置フロアＣＤ
            record.add(rs.getString("A_FLOOR_NM"));              // 設置フロア名称
            record.add(new Integer(rs.getInt("A_SISNKAI_CD"))); // 資産管理会社ＣＤ
            record.add(rs.getString("A_SISNKAI_NM"));            // 資産管理会社名称

            // イベントIDが２の場合（バーコード検索）
            if (eventFlg == EquipInfoSrchBO.EVENTFGL_BARCODEINFOGET) {
                record.add(rs.getString("A_BILL_ID"));
            }

            list.add(record);
        }

        return list;
    }
}

/*
 * $Log: EquipInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
