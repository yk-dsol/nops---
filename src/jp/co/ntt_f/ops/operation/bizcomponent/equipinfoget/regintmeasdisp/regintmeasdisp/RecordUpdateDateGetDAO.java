package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
//CWK2-0243PT2 追加開始
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
//CWK2-0243PT2 追加終了
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IEquipChangeBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] レコード更新日時取得永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0075SP 対応により追加。
 *            2006/07/04 CWK2-0243PT2 対応。
 *            2006/07/20 CWK2-0032PT3 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕 初版
 * @author 2006/07/04 伊藤 正顕 CWK2-0243PT2 故障改修
 * @author 2006/07/20 伊藤 正顕 CWK2-0032PT3 故障改修
 */
public class RecordUpdateDateGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RecordUpdateDateGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "レコード更新日時取得";

    //CWK2-0243PT2 修正開始
//    /**
//     * ヒント句です。
//     */
//    private static final String HINT = DBUtil.createSelHint(
//            "INDEX(SO E_SOTI_N2) INDEX(BT E_BATT_NM_U1)", "RecordUpdateDateGetDAO");

    /**
     * ヒント句1です。
     */
    private static final String HINT1 = DBUtil.createSelHint(
            "INDEX(CE E_CENTER_DIV_N2)", "RecordUpdateDateGetDAO");

    /**
     * ヒント句2です。
     */
    private static final String HINT2 = DBUtil.createSelHint(
            "INDEX(CE E_CENTER_DIV_N1) INDEX(XF E_XFER_N3)", "RecordUpdateDateGetDAO");

    /**
     * ヒント句3です。
     */
    private static final String HINT3 = DBUtil.createSelHint(
            "INDEX(CE E_CENTER_DIV_N1) INDEX(XFU E_XFERUNIT_N2)", "RecordUpdateDateGetDAO");

    /**
     * ヒント句4です。
     */
    private static final String HINT4 = DBUtil.createSelHint(
            "INDEX(CE E_CENTER_DIV_N1) INDEX(XF E_XFER_N7) INDEX(SO E_SOTI_N2)", "RecordUpdateDateGetDAO");

    /**
     * ヒント句5です。
     */
    private static final String HINT5 = DBUtil.createSelHint(
            "INDEX(XF E_XFER_N3)", "RecordUpdateDateGetDAO");

    /**
     * ヒント句6です。
     */
    private static final String HINT6 = DBUtil.createSelHint(
            "INDEX(XF E_XFER_N7) INDEX(XFU E_XFERUNIT_N2)", "RecordUpdateDateGetDAO");

    /**
     * ヒント句7です。
     */
    private static final String HINT7 = DBUtil.createSelHint(
            "INDEX(XF E_XFER_N7) INDEX(SO E_SOTI_N2)", "RecordUpdateDateGetDAO");

    /**
     * ヒント句8です。
     */
    private static final String HINT8 = DBUtil.createSelHint(
            "INDEX(XFU E_XFERUNIT_N2)", "RecordUpdateDateGetDAO");

    /**
     * ヒント句9です。
     */
    private static final String HINT9 = DBUtil.createSelHint(
            "INDEX(XFU E_XFERUNIT_N1) INDEX(SO E_SOTI_N2)", "RecordUpdateDateGetDAO");

    /**
     * ヒント句10です。
     */
    private static final String HINT10 = DBUtil.createSelHint(
            "INDEX(SO E_SOTI_N2)", "RecordUpdateDateGetDAO");

    /**
     * ヒント句11です。
     */
    private static final String HINT11 = DBUtil.createSelHint(
            "INDEX(RE E_KANNIRE_N2)", "RecordUpdateDateGetDAO");

    /**
     * ヒント句12です。
     */
    private static final String HINT12 = DBUtil.createSelHint(
            "INDEX(RE E_KANNIRE_N1) INDEX(RES E_KANNI_SYUU_N2) INDEX(XF E_XFER_N3)", "RecordUpdateDateGetDAO");

    /**
     * ヒント句13です。
     */
    private static final String HINT13 = DBUtil.createSelHint(
            "INDEX(RE E_KANNIRE_N1) INDEX(RES E_KANNI_SYUU_N2) INDEX(XF E_XFER_N7) INDEX(XFU E_XFERUNIT_N2)"
            , "RecordUpdateDateGetDAO");

    /**
     * ヒント句14です。
     */
    private static final String HINT14 = DBUtil.createSelHint(
            "INDEX(RE E_KANNIRE_N1) INDEX(RES E_KANNI_SYUU_N2) INDEX(XF E_XFER_N7) INDEX(SO E_SOTI_N2)"
            , "RecordUpdateDateGetDAO");

    /**
     * ヒント句15です。
     */
    private static final String HINT15 = DBUtil.createSelHint(
            "INDEX(RE E_KANNIRE_N1) INDEX(RES E_KANNI_SYUU_N3) INDEX(SO E_SOTI_N9)", "RecordUpdateDateGetDAO");

    /**
     * ヒント句16です。
     */
    private static final String HINT16 = DBUtil.createSelHint(
            "INDEX(SO E_SOTI_N2) INDEX(BT E_BATT_NM_U1)", "RecordUpdateDateGetDAO");
    //CWK2-0243PT2 修正終了
    //CWK2-0032PT3 追加開始
    /**
     * ヒント句17です。
     */
    private static final String HINT17 = DBUtil.createSelHint(
            "INDEX(E_KIKIBILL E_KIKIBILL_N1)", "RecordUpdateDateGetDAO");
    //CWK2-0032PT3 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public RecordUpdateDateGetDAO(String newUserId) {

        super(FUNCTION_NAME, newUserId);

    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBo 設備情報取得実行パラメータ
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject newBo) {
        //CWK2-0243PT2 修正開始
//        StringBuffer sql = new StringBuffer();
//
//        sql.append("SELECT ");
//        sql.append(HINT);
//        sql.append(" MAX(BT.A_REC_TIMESTAMP) REC_TIMESTAMP ");
//        sql.append("FROM ");
//        sql.append(" E_BATT_NM BT ");
//        sql.append(" ,E_SOTI SO ");
//        sql.append("WHERE ");
//        sql.append(" BT.A_SOTI_ID = SO.A_SOTI_ID ");
//        sql.append(" AND SO.A_BILL_ID = ? ");
//        sql.append(" AND SO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);

        IEquipChangeBO paramBO = (IEquipChangeBO) newBo;
        StringBuffer sql = new StringBuffer();

        createPattern1(paramBO, sql);
        sql.append(" UNION ");
        createPattern2(paramBO, sql);
        sql.append(" UNION ");
        createPattern3(paramBO, sql);
        sql.append(" UNION ");
        createPattern4(paramBO, sql);
        sql.append(" UNION ");
        createPattern5(paramBO, sql);
        sql.append(" UNION ");
        createPattern6(paramBO, sql);
        //CWK2-0032PT3 追加開始
        sql.append(" UNION ");
        createPattern7(paramBO, sql);
        //CWK2-0032PT3 追加終了

        sql.append(" ORDER BY REC_TIMESTAMP DESC");
        //CWK2-0243PT2 修正終了

        return sql.toString();
    }


    /**
     * <p>[概 要] 【パターン 1】のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0243PT2 故障対応により追加。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern1(IEquipChangeBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(" MAX(X.REC_TIMESTAMP) REC_TIMESTAMP ");
        sql.append("FROM ");
        sql.append("((SELECT ");
        sql.append(HINT1);
        sql.append(" MAX(CE.A_REC_TIMESTAMP) REC_TIMESTAMP ");
        sql.append("FROM ");
        sql.append(" E_CENTER_DIV CE ");
        sql.append("WHERE ");
        sql.append(" CE.A_BILL_ID = ?) ");
        sql.append("UNION ");
        sql.append("(SELECT ");
        sql.append(HINT2);
        sql.append(" MAX(CE.A_REC_TIMESTAMP) REC_TIMESTAMP ");
        sql.append("FROM ");
        sql.append(" E_CENTER_DIV CE ");
        sql.append(" ,E_XFER XF ");
        sql.append("WHERE ");
        sql.append(" CE.A_CENTER_DIV_ID = XF.A_CENTER_DIV_ID ");
        sql.append(" AND CE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND XF.A_BILL_ID = ? ");
        sql.append(" AND XF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ") ");
        sql.append("UNION ");
        sql.append("(SELECT ");
        sql.append(HINT3);
        sql.append(" MAX(CE.A_REC_TIMESTAMP) REC_TIMESTAMP ");
        sql.append("FROM ");
        sql.append(" E_CENTER_DIV CE ");
        sql.append(" ,E_XFERUNIT XFU ");
        sql.append("WHERE ");
        sql.append(" CE.A_CENTER_DIV_ID = XFU.A_CENTER_DIV_ID ");
        sql.append(" AND CE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND XFU.A_BILL_ID = ? ");
        sql.append(" AND XFU.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ") ");
        sql.append("UNION ");
        sql.append("(SELECT ");
        sql.append(HINT4);
        sql.append(" MAX(CE.A_REC_TIMESTAMP) REC_TIMESTAMP ");
        sql.append("FROM ");
        sql.append(" E_CENTER_DIV CE ");
        sql.append(" ,E_XFER XF ");
        sql.append(" ,E_SOTI SO ");
        sql.append("WHERE ");
        sql.append(" CE.A_CENTER_DIV_ID = XF.A_CENTER_DIV_ID ");
        sql.append(" AND CE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND XF.A_XFER_ID = SO.A_XFER_ID ");
        sql.append(" AND XF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SO.A_BILL_ID = ? ");
        sql.append(" AND SO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")) X ");
    }


    /**
     * <p>[概 要] 【パターン 2】のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0243PT2 故障対応により追加。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern2(IEquipChangeBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(" MAX(X.REC_TIMESTAMP) REC_TIMESTAMP ");
        sql.append("FROM ");
        sql.append("((SELECT ");
        sql.append(HINT5);
        sql.append(" MAX(XF.A_REC_TIMESTAMP) REC_TIMESTAMP ");
        sql.append("FROM ");
        sql.append(" E_XFER XF ");
        sql.append("WHERE ");
        sql.append(" XF.A_BILL_ID = ?) ");
        sql.append("UNION ");
        sql.append("(SELECT ");
        sql.append(HINT6);
        sql.append(" MAX(XF.A_REC_TIMESTAMP) REC_TIMESTAMP ");
        sql.append("FROM ");
        sql.append(" E_XFER XF ");
        sql.append(" ,E_XFERUNIT XFU ");
        sql.append("WHERE ");
        sql.append(" XF.A_XFER_ID = XFU.A_XFER_ID ");
        sql.append(" AND XF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND XFU.A_BILL_ID = ? ");
        sql.append(" AND XFU.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ") ");
        sql.append("UNION ");
        sql.append("(SELECT ");
        sql.append(HINT7);
        sql.append(" MAX(XF.A_REC_TIMESTAMP) REC_TIMESTAMP ");
        sql.append("FROM ");
        sql.append(" E_XFER XF ");
        sql.append(" ,E_SOTI SO ");
        sql.append("WHERE ");
        sql.append(" XF.A_XFER_ID = SO.A_XFER_ID ");
        sql.append(" AND XF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SO.A_BILL_ID = ? ");
        sql.append(" AND SO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")) X ");
    }


    /**
     * <p>[概 要] 【パターン 3】のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0243PT2 故障対応により追加。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern3(IEquipChangeBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(" MAX(X.REC_TIMESTAMP) REC_TIMESTAMP ");
        sql.append("FROM ");
        sql.append("((SELECT ");
        sql.append(HINT8);
        sql.append(" MAX(XFU.A_REC_TIMESTAMP) REC_TIMESTAMP ");
        sql.append("FROM ");
        sql.append(" E_XFERUNIT XFU ");
        sql.append("WHERE ");
        sql.append(" XFU.A_BILL_ID = ?) ");
        sql.append("UNION ");
        sql.append("(SELECT ");
        sql.append(HINT9);
        sql.append(" MAX(XFU.A_REC_TIMESTAMP) REC_TIMESTAMP ");
        sql.append("FROM ");
        sql.append(" E_XFERUNIT XFU ");
        sql.append(" ,E_SOTI SO ");
        sql.append("WHERE ");
        sql.append(" XFU.A_XFERUNIT_ID = SO.A_XFERUNIT_ID ");
        sql.append(" AND XFU.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SO.A_BILL_ID = ? ");
        sql.append(" AND SO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")) X ");
    }


    /**
     * <p>[概 要] 【パターン 4】のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0243PT2 故障対応により追加。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern4(IEquipChangeBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(HINT10);
        sql.append(" MAX(A_REC_TIMESTAMP) REC_TIMESTAMP ");
        sql.append("FROM ");
        sql.append(" E_SOTI ");
        sql.append("WHERE ");
        sql.append(" A_BILL_ID = ? ");
    }


    /**
     * <p>[概 要] 【パターン 5】のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0243PT2 故障対応により追加。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern5(IEquipChangeBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(" MAX(X.REC_TIMESTAMP) REC_TIMESTAMP ");
        sql.append("FROM ");
        sql.append("((SELECT ");
        sql.append(HINT11);
        sql.append(" MAX(RE.A_REC_TIMESTAMP) REC_TIMESTAMP ");
        sql.append("FROM ");
        sql.append(" E_KANNIRE RE ");
        sql.append("WHERE ");
        sql.append(" RE.A_BILL_ID = ?) ");
        sql.append("UNION ");
        sql.append("(SELECT ");
        sql.append(HINT12);
        sql.append(" MAX(RE.A_REC_TIMESTAMP) REC_TIMESTAMP ");
        sql.append("FROM ");
        sql.append(" E_KANNIRE RE ");
        sql.append(" ,E_KANNI_SYUU RES ");
        sql.append(" ,E_XFER XF ");
        sql.append("WHERE ");
        sql.append(" RE.A_KANNIRE_ID = RES.A_KANNIRE_ID ");
        sql.append(" AND RE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RES.A_XFER_ID = XF.A_XFER_ID ");
        sql.append(" AND XF.A_BILL_ID = ? ");
        sql.append(" AND XF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ") ");
        sql.append("UNION ");
        sql.append("(SELECT ");
        sql.append(HINT13);
        sql.append(" MAX(RE.A_REC_TIMESTAMP) REC_TIMESTAMP ");
        sql.append("FROM ");
        sql.append(" E_KANNIRE RE ");
        sql.append(" ,E_KANNI_SYUU RES ");
        sql.append(" ,E_XFER XF ");
        sql.append(" ,E_XFERUNIT XFU ");
        sql.append("WHERE ");
        sql.append(" RE.A_KANNIRE_ID = RES.A_KANNIRE_ID ");
        sql.append(" AND RE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RES.A_XFER_ID = XF.A_XFER_ID ");
        sql.append(" AND XF.A_XFER_ID = XFU.A_XFER_ID ");
        sql.append(" AND XF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND XFU.A_BILL_ID = ? ");
        sql.append(" AND XFU.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ") ");
        sql.append("UNION ");
        sql.append("(SELECT ");
        sql.append(HINT14);
        sql.append(" MAX(RE.A_REC_TIMESTAMP) REC_TIMESTAMP ");
        sql.append("FROM ");
        sql.append(" E_KANNIRE RE ");
        sql.append(" ,E_KANNI_SYUU RES ");
        sql.append(" ,E_XFER XF ");
        sql.append(" ,E_SOTI SO ");
        sql.append("WHERE ");
        sql.append(" RE.A_KANNIRE_ID = RES.A_KANNIRE_ID ");
        sql.append(" AND RE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RES.A_XFER_ID = XF.A_XFER_ID ");
        sql.append(" AND XF.A_XFER_ID = SO.A_XFER_ID ");
        sql.append(" AND XF.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND SO.A_BILL_ID = ? ");
        sql.append(" AND SO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ") ");
        sql.append("UNION ");
        sql.append("(SELECT ");
        sql.append(HINT15);
        sql.append(" MAX(RE.A_REC_TIMESTAMP) REC_TIMESTAMP ");
        sql.append("FROM ");
        sql.append(" E_KANNIRE RE ");
        sql.append(" ,E_KANNI_SYUU RES ");
        sql.append(" ,E_SOTI SO ");
        sql.append("WHERE ");
        sql.append(" RE.A_KANNIRE_ID = RES.A_KANNIRE_ID ");
        sql.append(" AND RE.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND RES.A_SNMP_SOTI_ID = SO.A_SOTI_ID ");
        sql.append(" AND SO.A_BILL_ID = ? ");
        sql.append(" AND SO.A_SOTI_IF_CD = " + SotiIfCdConstants.SNMP);
        sql.append(" AND SO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + ")) X ");
    }


    /**
     * <p>[概 要] 【パターン 6】のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0243PT2 故障対応により追加。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern6(IEquipChangeBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(HINT16);
        sql.append(" MAX(BT.A_REC_TIMESTAMP) REC_TIMESTAMP ");
        sql.append("FROM ");
        sql.append(" E_BATT_NM BT ");
        sql.append(" ,E_SOTI SO ");
        sql.append("WHERE ");
        sql.append(" BT.A_SOTI_ID = SO.A_SOTI_ID ");
        sql.append(" AND SO.A_BILL_ID = ? ");
        sql.append(" AND SO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
    }


    /**
     * <p>[概 要] 【パターン 7】のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0032PT3対応により追加。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern7(IEquipChangeBO paramBO, StringBuffer sql) {

        sql.append("SELECT ");
        sql.append(HINT17);
        sql.append(" MAX(A_REC_TIMESTAMP) REC_TIMESTAMP ");
        sql.append("FROM ");
        sql.append(" E_KIKIBILL ");
        sql.append("WHERE ");
        sql.append(" A_BILL_ID = ? ");
    }


    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] static フィールド SQL の "?" を bo から設定します。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps,
        IBusinessObject bo) throws SQLException {

        IEquipChangeBO paramBO = (IEquipChangeBO) bo;

        int index = 1;

        //CWK2-0243PT2 修正開始
        //ps.setString(index++, paramBO.getBillId());

        // パターン 1
        ps.setString(index++, paramBO.getBillId());
        ps.setString(index++, paramBO.getBillId());
        ps.setString(index++, paramBO.getBillId());
        ps.setString(index++, paramBO.getBillId());
        // パターン 2
        ps.setString(index++, paramBO.getBillId());
        ps.setString(index++, paramBO.getBillId());
        ps.setString(index++, paramBO.getBillId());
        // パターン 3
        ps.setString(index++, paramBO.getBillId());
        ps.setString(index++, paramBO.getBillId());
        // パターン 4
        ps.setString(index++, paramBO.getBillId());
        // パターン 5
        ps.setString(index++, paramBO.getBillId());
        ps.setString(index++, paramBO.getBillId());
        ps.setString(index++, paramBO.getBillId());
        ps.setString(index++, paramBO.getBillId());
        ps.setString(index++, paramBO.getBillId());
        // パターン 6
        ps.setString(index++, paramBO.getBillId());
        //CWK2-0243PT2 修正終了
        //CWK2-0032PT3 追加開始
        // パターン 7
        ps.setString(index++, paramBO.getBillId());
        //CWK2-0032PT3 追加終了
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
        //CWK2-0243PT2 修正開始
//        if (rs.next()) {
//            list.add(rs.getTimestamp("REC_TIMESTAMP"));
//        }
        while (rs.next()) {
            if (rs.getTimestamp("REC_TIMESTAMP") != null) {
                list.add(rs.getTimestamp("REC_TIMESTAMP"));
                break;
            }
        }
        //CWK2-0243PT2 修正終了
        return list;
    }
}

/*
 * $Log: RecordUpdateDateGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */