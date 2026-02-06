package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.UsKbnConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
//CWK2-0075SP 追加開始
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.EquipDetailInfoBO;
//CWK2-0075SP 追加終了
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IEquipInfoGetBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 設備詳細情報取得永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/01/10 CWK2-0416PT 対応。
 *            2006/04/26 伊藤正顕 CWK2-0075SP対応。
 *            2006/06/07 伊藤正顕 CWK2-0105PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/04/26 伊藤正顕 CWK2-0075SP 故障改修
 * @author 2006/06/07 伊藤正顕 CWK2-0105PT2 故障改修
 */
public class EquipDetailInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipDetailInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設備詳細情報取得";

    /**
     * ヒント句1です。
     */
    private static final String HINT1 = DBUtil.createSelHint("INDEX(S E_SOTI_N2)", "EquipDetailInfoGetDAO");

    /**
     * ヒント句2です。
     */
    private static final String HINT2 = DBUtil.createSelHint(
        "USE_MERGE(S1) USE_NL(S SK) INDEX(S1 E_SIKENKOMOKU_P) INDEX(SK E_SIKENKOMOKU_P) INDEX(S E_SOTI_N2)"
        , "EquipDetailInfoGetDAO");

    /**
     * ヒント句3です。
     */
    private static final String HINT3 = DBUtil.createSelHint(
        "USE_NL(A1 ST B1) INDEX(ST E_SOUCI_TREE_U2) INDEX(B1 E_SOTI_N1) INDEX(A1 E_SOTI_N2)"
        , "EquipDetailInfoGetDAO");

    /**
     * ヒント句4です。
     */
    private static final String HINT4 = DBUtil.createSelHint(
        "USE_MERGE(S1) USE_NL(A1 ST B1 SK) INDEX(SK E_SIKENKOMOKU_P) INDEX(ST E_SOUCI_TREE_U2)"
        + " INDEX(B1 E_SOTI_N1) INDEX(A1 E_SOTI_N2)", "EquipDetailInfoGetDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(EquipDetailInfoGetDAO.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public EquipDetailInfoGetDAO(String newUserId) {

        super(FUNCTION_NAME, newUserId);

    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        IEquipInfoGetBO paramBO = (IEquipInfoGetBO) bo;

        StringBuffer sql = new StringBuffer();

        // 【パターン 1】
        createPattern1(paramBO, sql);
        sql.append(" UNION ");

        // 【パターン 2】
        createPattern2(paramBO, sql);
        sql.append(" UNION ");

        // 【パターン 3】
        createPattern3(paramBO, sql);
        sql.append(" UNION ");

        // 【パターン 4】
        createPattern4(paramBO, sql);

        sql.append(" ORDER BY SOTI_ID");

        return sql.toString();
    }

    /**
     * <p>[概 要] 【パターン 1】のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern1(IEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(HINT1);
        sql.append(" S.A_SOTI_ID SOTI_ID");
        //CWK2-0105PT2 削除開始
        //sql.append(" ,S.A_SINSETU_FLG SINSTU_FLG");
        //CWK2-0105PT2 削除終了
        sql.append(" ,S.A_SOTIKBN_CD SOTI_KBN_CD");
        sql.append(" ,S.A_SOTI_ID OYA_SOTI_ID");
        sql.append(" ,null KO_SOTI_ID");
        sql.append(" ,null SHORINO_MIN");
        sql.append(" ,null SHORINO_MAX");
        sql.append(" ,null SKNKOMOKU_NM");
        sql.append(" FROM");
        sql.append(" E_SOTI S");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" ,E_OK_KAN_SET_SISN CK");
        }
        sql.append(" WHERE");
        sql.append(" S.A_BILL_ID = ?");
        sql.append(" AND S.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        if (paramBO.getDivId() != null && paramBO.getDivId().length > 0) {
            // 監視装置IDが設定されている場合
            sql.append(" AND S.A_SOTI_ID IN (");
            for (int i = 0; i < paramBO.getDivId().length; i++) {
                if (i > 0) {
                    sql.append(", ");
                }
                sql.append("?");
            }
            sql.append(")");
        }
        sql.append(" AND S.A_SIKENGRP_CD IS NULL");
        sql.append(" AND NOT EXISTS");
        sql.append(" (");
        sql.append(" SELECT /*+ INDEX(ST E_SOUCI_TREE_U2) */ 1");
        sql.append(" FROM");
        sql.append(" E_SOUCI_TREE ST");
        sql.append(" WHERE");
        sql.append(" ST.A_KO_SOTI_ID = S.A_SOTI_ID");
        sql.append(" AND ST.A_KO_SOTI_ID != ST.A_SOTI_ID");
        sql.append(" )");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND CK.A_TERM_ID = ?");
            sql.append(" AND CK.A_SISNKAI_CD = S.A_SISNKAI_CD");
        }

    }

    /**
     * <p>[概 要] 【パターン 2】のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern2(IEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append(" SELECT ");
        sql.append(HINT2);
        sql.append(" S.A_SOTI_ID SOTI_ID");
        //CWK2-0105PT2 削除開始
        //sql.append(" ,S.A_SINSETU_FLG SINSTU_FLG");
        //CWK2-0105PT2 削除終了
        sql.append(" ,S.A_SOTIKBN_CD SOTI_KBN_CD");
        sql.append(" ,S.A_SOTI_ID OYA_SOTI_ID");
        sql.append(" ,null KO_SOTI_ID");
        sql.append(" ,S1.SHORINO_MIN SHORINO_MIN");
        sql.append(" ,S1.SHORINO_MAX SHORINO_MAX");
        sql.append(" ,SK.A_SKNKOMOKU_NM SKNKOMOKU_NM");
        sql.append(" FROM");
        sql.append(" E_SOTI S");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" ,E_OK_KAN_SET_SISN CK");
        }
        sql.append(" ,E_SIKENKOMOKU SK");
        sql.append(" ,(");
        sql.append(" SELECT");
        sql.append(" A_SIKENGRP_CD SIKENGRP_CD");
        sql.append(" ,MIN(A_SHORI_NO) SHORINO_MIN");
        sql.append(" ,MAX(A_SHORI_NO) SHORINO_MAX");
        sql.append(" FROM");
        sql.append(" E_SIKENKOMOKU");
        sql.append(" WHERE");
        sql.append(" A_US_KBN = " + UsKbnConstants.STATE_INFO);
        sql.append(" GROUP BY A_SIKENGRP_CD");
        sql.append(" ) S1");
        sql.append(" WHERE");
        sql.append(" S.A_BILL_ID = ?");
        sql.append(" AND S.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        if (paramBO.getDivId() != null && paramBO.getDivId().length > 0) {
            // 監視装置IDが設定されている場合
            sql.append(" AND S.A_SOTI_ID IN (");
            for (int i = 0; i < paramBO.getDivId().length; i++) {
                if (i > 0) {
                    sql.append(", ");
                }
                sql.append("?");
            }
            sql.append(")");
        }
        sql.append(" AND S.A_SIKENGRP_CD = S1.SIKENGRP_CD(+)");
        sql.append(" AND NOT EXISTS");
        sql.append(" (");
        sql.append(" SELECT /*+ INDEX(ST E_SOUCI_TREE_U2) */ 1");
        sql.append(" FROM");
        sql.append(" E_SOUCI_TREE ST");
        sql.append(" WHERE");
        sql.append(" ST.A_KO_SOTI_ID = S.A_SOTI_ID");
        sql.append(" AND ST.A_KO_SOTI_ID != ST.A_SOTI_ID");
        sql.append(" )");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND CK.A_TERM_ID = ?");
            sql.append(" AND CK.A_SISNKAI_CD = S.A_SISNKAI_CD");
        }
        sql.append(" AND SK.A_SIKENGRP_CD(+) = S1.SIKENGRP_CD");
        sql.append(" AND SK.A_SHORI_NO(+) = S1.SHORINO_MIN");

    }

    /**
     * <p>[概 要] 【パターン 3】のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern3(IEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append(" SELECT ");
        sql.append(HINT3);
        sql.append(" A1.A_SOTI_ID SOTI_ID");
        //CWK2-0105PT2 削除開始
        //sql.append(" ,A1.A_SINSETU_FLG SINSTU_FLG");
        //CWK2-0105PT2 削除終了
        sql.append(" ,B1.A_SOTIKBN_CD SOTI_KBN_CD");
        sql.append(" ,ST.A_SOTI_ID OYA_SOTI_ID");
        sql.append(" ,ST.A_KO_SOTI_ID KO_SOTI_ID");
        sql.append(" ,null SHORINO_MIN");
        sql.append(" ,null SHORINO_MAX");
        sql.append(" ,null SKNKOMOKU_NM");
        sql.append(" FROM");
        sql.append(" E_SOTI A1");
        sql.append(" ,E_SOUCI_TREE ST");
        sql.append(" ,E_SOTI B1");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" ,E_OK_KAN_SET_SISN CK");
        }
        sql.append(" WHERE");
        sql.append(" A1.A_BILL_ID = ?");
        sql.append(" AND A1.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        if (paramBO.getDivId() != null && paramBO.getDivId().length > 0) {
            // 監視装置IDが設定されている場合
            sql.append(" AND A1.A_SOTI_ID IN (");
            for (int i = 0; i < paramBO.getDivId().length; i++) {
                if (i > 0) {
                    sql.append(", ");
                }
                sql.append("?");
            }
            sql.append(")");
        }
        sql.append(" AND ST.A_KO_SOTI_ID = A1.A_SOTI_ID");
        sql.append(" AND ST.A_KO_SOTI_ID != ST.A_SOTI_ID");
        sql.append(" AND B1.A_SOTI_ID = ST.A_SOTI_ID");
        sql.append(" AND B1.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND B1.A_SIKENGRP_CD IS NULL");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND CK.A_TERM_ID = ?");
            sql.append(" AND CK.A_SISNKAI_CD = A1.A_SISNKAI_CD");
        }
    }

    /**
     * <p>[概 要] 【パターン 4】のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern4(IEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(HINT4);
        sql.append(" A1.A_SOTI_ID SOTI_ID");
        //CWK2-0105PT2 削除開始
        //sql.append(" ,A1.A_SINSETU_FLG SINSTU_FLG");
        //CWK2-0105PT2 削除終了
        sql.append(" ,B1.A_SOTIKBN_CD SOTI_KBN_CD");
        sql.append(" ,ST.A_SOTI_ID OYA_SOTI_ID");
        sql.append(" ,ST.A_KO_SOTI_ID KO_SOTI_ID");
        sql.append(" ,S1.SHORINO_MIN SHORINO_MIN");
        sql.append(" ,S1.SHORINO_MAX SHORINO_MAX");
        sql.append(" ,SK.A_SKNKOMOKU_NM SKNKOMOKU_NM");
        sql.append(" FROM");
        sql.append(" E_SOTI A1");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" ,E_OK_KAN_SET_SISN A2");
        }
        sql.append(" ,E_SOUCI_TREE ST");
        sql.append(" ,E_SOTI B1");
        sql.append(" ,E_SIKENKOMOKU SK");
        sql.append(" ,(");
        sql.append(" SELECT");
        sql.append(" A_SIKENGRP_CD SIKENGRP_CD");
        sql.append(" ,MIN(A_SHORI_NO) SHORINO_MIN");
        sql.append(" ,MAX(A_SHORI_NO) SHORINO_MAX");
        sql.append(" FROM");
        sql.append(" E_SIKENKOMOKU");
        sql.append(" WHERE");
        sql.append(" A_US_KBN = " + UsKbnConstants.STATE_INFO);
        sql.append(" GROUP BY A_SIKENGRP_CD");
        sql.append(" ) S1");
        sql.append(" WHERE");
        sql.append(" A1.A_BILL_ID = ?");
        sql.append(" AND A1.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        if (paramBO.getDivId() != null && paramBO.getDivId().length > 0) {
            // 監視装置IDが設定されている場合
            sql.append(" AND A1.A_SOTI_ID IN (");
            for (int i = 0; i < paramBO.getDivId().length; i++) {
                if (i > 0) {
                    sql.append(", ");
                }
                sql.append("?");
            }
            sql.append(")");
        }
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND A2.A_TERM_ID = ?");
            sql.append(" AND A2.A_SISNKAI_CD = A1.A_SISNKAI_CD");
        }
        sql.append(" AND ST.A_KO_SOTI_ID = A1.A_SOTI_ID");
        sql.append(" AND ST.A_KO_SOTI_ID != ST.A_SOTI_ID");
        sql.append(" AND B1.A_SOTI_ID = ST.A_SOTI_ID");
        sql.append(" AND B1.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND B1.A_SIKENGRP_CD = S1.SIKENGRP_CD(+)");
        sql.append(" AND SK.A_SIKENGRP_CD(+) = S1.SIKENGRP_CD");
        sql.append(" AND SK.A_SHORI_NO(+) = S1.SHORINO_MIN");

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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        IEquipInfoGetBO paramBO = (IEquipInfoGetBO) bo;

        int index = 1;

        // パターン 1
        ps.setString(index++, paramBO.getBillId());
        if (paramBO.getDivId() != null && paramBO.getDivId().length > 0) {
            // 監視装置IDが設定されている場合
            for (int i = 0; i < paramBO.getDivId().length; i++) {
                ps.setString(index++, paramBO.getDivId()[i]);
            }
        }

        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            ps.setString(index++, paramBO.getTermId());
        }

        // パターン 2
        ps.setString(index++, paramBO.getBillId());
        if (paramBO.getDivId() != null && paramBO.getDivId().length > 0) {
            // 監視装置IDが設定されている場合
            for (int i = 0; i < paramBO.getDivId().length; i++) {
                ps.setString(index++, paramBO.getDivId()[i]);
            }
        }

        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            ps.setString(index++, paramBO.getTermId());
        }

        // パターン 3
        ps.setString(index++, paramBO.getBillId());
        if (paramBO.getDivId() != null && paramBO.getDivId().length > 0) {
            // 監視装置IDが設定されている場合
            for (int i = 0; i < paramBO.getDivId().length; i++) {
                ps.setString(index++, paramBO.getDivId()[i]);
            }
        }

        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            ps.setString(index++, paramBO.getTermId());
        }

        // パターン 4
        ps.setString(index++, paramBO.getBillId());
        if (paramBO.getDivId() != null && paramBO.getDivId().length > 0) {
            // 監視装置IDが設定されている場合
            for (int i = 0; i < paramBO.getDivId().length; i++) {
                ps.setString(index++, paramBO.getDivId()[i]);
            }
        }

        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            ps.setString(index++, paramBO.getTermId());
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

        ArrayList list = new ArrayList();
        ResultSetWrap rsw = new ResultSetWrap(rs);

        while (rsw.next()) {
            //CWK2-0075SP 修正開始
            //EquipDetailInfoGetRsltBO equipDetailInfoBO = new EquipDetailInfoGetRsltBO();
            EquipDetailInfoBO equipDetailInfoBO = new EquipDetailInfoBO();
            //CWK2-0075SP 修正終了

            //監視装置ＩＤ
            equipDetailInfoBO.setSotiId(rsw.getString("SOTI_ID"));

            //CWK2-0105PT2 削除開始
            ////新設中試験モードフラグ
            //equipDetailInfoBO.setSinsetuFlg(rsw.getIntNull("SINSTU_FLG"));
            //CWK2-0105PT2 削除終了

            //装置区分ＣＤ
            equipDetailInfoBO.setSotikbnCd(rsw.getIntNull("SOTI_KBN_CD"));
            //親監視装置ＩＤ
            equipDetailInfoBO.setOyaSotiId(rsw.getString("OYA_SOTI_ID"));
            //子監視装置ＩＤ
            equipDetailInfoBO.setKoSotiId(rsw.getString("KO_SOTI_ID"));
            //処理番号（最小）
            equipDetailInfoBO.setShoriNoMin(rsw.getString("SHORINO_MIN"));
            //処理番号（最大）
            equipDetailInfoBO.setShoriNoMax(rsw.getString("SHORINO_MAX"));
            //試験項目名称
            equipDetailInfoBO.setSknkomokuNm(rsw.getString("SKNKOMOKU_NM"));

            list.add(equipDetailInfoBO);
        }
        return list;
    }


}

/*
 * $Log: EquipDetailInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */