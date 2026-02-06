package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IReceptEquipInfoGetBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 収容設備一覧（Ｂ系収容なし）取得永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/17 CWK2-0156PT 対応。
 * <p>        2005/11/30 CWK2-0241PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class ReceptEquipInfoNoBSeriesGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReceptEquipInfoNoBSeriesGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "収容設備一覧（Ｂ系収容なし）取得";

    /**
     * ヒント句1です。
     */
    private static final String HINT1 = DBUtil.createSelHint(
            "USE_NL(KS)", "ReceptEquipInfoNoBSeriesGetDAO");

    /**
     * ヒント句2です。
     */
    private static final String HINT2 = DBUtil.createSelHint(
            "USE_NL(S,X,KS) INDEX(S E_SOTI_N2)", "ReceptEquipInfoNoBSeriesGetDAO");

    /**
     * ヒント句3です。
     */
    private static final String HINT3 = DBUtil.createSelHint(
            "USE_NL(XU,X,KS) INDEX(XU E_XFERUNIT_N2)", "ReceptEquipInfoNoBSeriesGetDAO");

    /**
     * ヒント句4です。
     */
    private static final String HINT4 = DBUtil.createSelHint(
            "USE_NL(S,XU,X,KS)", "ReceptEquipInfoNoBSeriesGetDAO");

    /**
     * ヒント句5です。
     */
    private static final String HINT5 = DBUtil.createSelHint(
            "USE_NL(S,KS)", "ReceptEquipInfoNoBSeriesGetDAO");

    /**
     * お客様用監視設備資産管理会社テーブルから監視対象の設備資産管理会社CDを取得するインラインビューです。
     */
    private static final String CK_VIEW
                = ", (SELECT A_SISNKAI_CD FROM E_OK_KAN_SET_SISN WHERE A_TERM_ID = ?)";

    /**
     * お客様用個別区域テーブルから監視対象のビルIDを取得するインラインビューです。
     */
    private static final String CA_VIEW
                = ", (SELECT A_BILL_ID FROM E_OK_KOAREA WHERE A_TERM_ID = ?)";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public ReceptEquipInfoNoBSeriesGetDAO(String newUserId) {

        super(FUNCTION_NAME, newUserId);

    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    public String createSql(IBusinessObject bo) {

        // 収容設備一覧（Ｂ系収容なし）取得実行パラメータ
        IReceptEquipInfoGetBO paramBO = (IReceptEquipInfoGetBO) bo;

        StringBuffer sql = new StringBuffer();

        // 【パターン 1】ビル配下の現用情報転送装置(→×簡易RE)
        createPattern1(paramBO, sql);
        sql.append(" UNION ");

        // 【パターン 2】ビル配下の現用監視装置(→情報転送装置→×簡易RE)
        createPattern2(paramBO, sql);
        sql.append(" UNION ");

        // 【パターン 3】ビル配下の現用情報転送装置ユニット(→情報転送装置ユニット→情報転送装置→×簡易RE)
        createPattern3(paramBO, sql);
        sql.append(" UNION ");

        // 【パターン 4】ビル配下の現用監視装置(→情報転送装置ユニット→情報転送装置→×簡易RE)
        createPattern4(paramBO, sql);
        sql.append(" UNION ");

        // 【パターン 5】ビル配下の現用SNMP監視装置(→×簡易RE)
        createPattern5(paramBO, sql);

        sql.append(" ORDER BY EQUIP_KIND, SOTI_ID");

        return sql.toString();
    }


    /**
     * <p>[概 要] 【パターン 1】ビル配下の現用情報転送装置(→×簡易RE)のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern1(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT");
        sql.append(HINT1);
        sql.append(" 1 EQUIP_KIND");
        sql.append(" ,X.A_XFER_ID SOTI_ID");
        sql.append(" FROM");
        sql.append(" E_XFER X");
        sql.append(" ,E_KANNI_SYUU KS");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(CK_VIEW);
            sql.append(" CKX");
        }
        sql.append(" WHERE");
        sql.append(" X.A_BILL_ID = ?");
        sql.append(" AND X.A_GENYOU_FLG = 1");
        sql.append(" AND KS.A_XFER_ID(+) = X.A_XFER_ID");
        sql.append(" AND KS.A_XFER_ID IS NULL");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND CKX.A_SISNKAI_CD = X.A_SISNKAI_CD");
        }
    }

    /**
     * <p>[概 要] 【パターン 2】ビル配下の現用監視装置(→情報転送装置→×簡易RE)のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern2(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT");
        sql.append(HINT2);
        sql.append(" 1 EQUIP_KIND");
        sql.append(" ,X.A_XFER_ID SOTI_ID");
        sql.append(" FROM");
        sql.append(" E_SOTI S");
        sql.append(" ,E_XFER X");
        sql.append(" ,E_KANNI_SYUU KS");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(CK_VIEW);
            sql.append(" CKS");
            sql.append(CK_VIEW);
            sql.append(" CKX");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(CA_VIEW);
            sql.append(" CAX");
        }
        sql.append(" WHERE");
        sql.append(" S.A_BILL_ID = ?");
        sql.append(" AND S.A_XFERUNIT_ID IS NULL ");
        sql.append(" AND S.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND X.A_XFER_ID = S.A_XFER_ID");
        sql.append(" AND X.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND KS.A_XFER_ID(+) = X.A_XFER_ID");
        sql.append(" AND KS.A_XFER_ID IS NULL");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND CKS.A_SISNKAI_CD = S.A_SISNKAI_CD");
            sql.append(" AND CKX.A_SISNKAI_CD = X.A_SISNKAI_CD");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(" AND CAX.A_BILL_ID = X.A_BILL_ID");
        }
    }

    /**
     * <p>[概 要] 【パターン 3】ビル配下の現用情報転送装置ユニット(→情報転送装置ユニット→情報転送装置→×簡易RE)のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern3(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT");
        sql.append(HINT3);
        sql.append(" 1 EQUIP_KIND");
        sql.append(",X.A_XFER_ID SOTI_ID");
        sql.append(" FROM");
        sql.append(" E_XFERUNIT XU");
        sql.append(" ,E_XFER X");
        sql.append(" ,E_KANNI_SYUU KS");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(CK_VIEW);
            sql.append(" CKXU");
            sql.append(CK_VIEW);
            sql.append(" CKX");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(CA_VIEW);
            sql.append(" CAX");
        }
        sql.append(" WHERE");
        sql.append(" XU.A_BILL_ID = ?");
        sql.append(" AND XU.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND X.A_XFER_ID = XU.A_XFER_ID");
        sql.append(" AND X.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND KS.A_XFER_ID(+) = X.A_XFER_ID");
        sql.append(" AND KS.A_XFER_ID IS NULL");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND CKXU.A_SISNKAI_CD = XU.A_SISNKAI_CD");
            sql.append(" AND CKX.A_SISNKAI_CD = X.A_SISNKAI_CD");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(" AND CAX.A_BILL_ID = X.A_BILL_ID");
        }
    }

    /**
     * <p>[概 要] 【パターン 4】ビル配下の現用監視装置(→情報転送装置ユニット→情報転送装置→×簡易RE)のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern4(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT");
        sql.append(HINT4);
        sql.append(" 1 EQUIP_KIND");
        sql.append(",X.A_XFER_ID SOTI_ID");
        sql.append(" FROM");
        sql.append(" E_SOTI S");
        sql.append(",E_XFERUNIT XU");
        sql.append(",E_XFER X");
        sql.append(",E_KANNI_SYUU KS");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(CK_VIEW);
            sql.append(" CKS");
            sql.append(CK_VIEW);
            sql.append(" CKXU");
            sql.append(CK_VIEW);
            sql.append(" CKX");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(CA_VIEW);
            sql.append(" CAXU");
            sql.append(CA_VIEW);
            sql.append(" CAX");
        }
        sql.append(" WHERE");
        sql.append(" S.A_BILL_ID = ?");
        sql.append(" AND S.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND XU.A_XFERUNIT_ID = S.A_XFERUNIT_ID");
        sql.append(" AND XU.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND X.A_XFER_ID = XU.A_XFER_ID");
        sql.append(" AND X.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND KS.A_XFER_ID(+) = X.A_XFER_ID");
        sql.append(" AND KS.A_XFER_ID IS NULL");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND CKS.A_SISNKAI_CD = S.A_SISNKAI_CD");
            sql.append(" AND CKXU.A_SISNKAI_CD = XU.A_SISNKAI_CD");
            sql.append(" AND CKX.A_SISNKAI_CD = X.A_SISNKAI_CD");
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(" AND CAXU.A_BILL_ID = XU.A_BILL_ID");
            sql.append(" AND CAX.A_BILL_ID = X.A_BILL_ID");
        }
    }

    /**
     * <p>[概 要] 【パターン 5】ビル配下の現用SNMP監視装置(→×簡易RE)のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern5(IReceptEquipInfoGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT");
        sql.append(HINT5);
        sql.append(" 2 EQUIP_KIND");
        sql.append(" ,S.A_SOTI_ID SOTI_ID");
        sql.append(" FROM");
        sql.append(" E_SOTI S");
        sql.append(" ,E_KANNI_SYUU KS");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(CK_VIEW);
            sql.append(" CKS");
        }
        sql.append(" WHERE");
        sql.append(" S.A_BILL_ID = ?");
        sql.append(" AND S.A_SOTI_IF_CD = " + SotiIfCdConstants.SNMP);
        sql.append(" AND S.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON);
        sql.append(" AND KS.A_SNMP_SOTI_ID(+) = S.A_SOTI_ID");
        sql.append(" AND KS.A_SNMP_SOTI_ID IS NULL");
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            sql.append(" AND CKS.A_SISNKAI_CD = S.A_SISNKAI_CD");
        }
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

        IReceptEquipInfoGetBO paramBO = (IReceptEquipInfoGetBO) bo;

        int index = 1;

        // パターン 1

        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            ps.setString(index++, paramBO.getTermId());
        }
        ps.setString(index++, paramBO.getBillId());

        // パターン 2
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getTermId());
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            ps.setString(index++, paramBO.getTermId());
        }
        ps.setString(index++, paramBO.getBillId());

        // パターン 3
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getTermId());
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            ps.setString(index++, paramBO.getTermId());
        }
        ps.setString(index++, paramBO.getBillId());

        // パターン 4
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getTermId());
        }
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            ps.setString(index++, paramBO.getTermId());
            ps.setString(index++, paramBO.getTermId());
        }
        ps.setString(index++, paramBO.getBillId());

        // パターン 5
        if (paramBO.isNeededSisnkai()) {
            // 資産管理会社条件要の場合
            ps.setString(index++, paramBO.getTermId());
        }
        ps.setString(index++, paramBO.getBillId());

        return ps;
    }


    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 返す java.util.List のエレメントは収容設備情報（Ｂ系収容なし）
     *            (ReceptEquipInfoNoBSeriesGetRsltBO)のみ設定されています。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList list = new ArrayList();
        if (rs != null) {
            ResultSetWrap rsw = new ResultSetWrap(rs);
            while (rsw.next()) {
                // 収容設備情報（Ｂ系収容なし）結果の生成
                ReceptEquipInfoNoBSeriesGetRsltBO rsltBO = new ReceptEquipInfoNoBSeriesGetRsltBO();
                // 設備種類
                rsltBO.setEquipKind(rsw.getIntNull("EQUIP_KIND"));
                // 装置ID
                rsltBO.setDivId(rsw.getString("SOTI_ID"));

                list.add(rsltBO);
            }
        }
        return list;
    }


}

/*
 * $Log: ReceptEquipInfoNoBSeriesGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */