package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ComAlarmCommTrblInfoGetRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.IComAlarmBilStatGetBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 共有警報（通信異常）情報取得永続化データアクセスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/1/5 CWK2-0219PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public class ComAlarmCommTrblInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComAlarmCommTrblInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "共有警報（通信異常）情報取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
        "ComAlarmCommTrblInfoGetDAO");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(ComAlarmCommTrblInfoGetDAO.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public ComAlarmCommTrblInfoGetDAO(String newUserId) {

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

        IComAlarmBilStatGetBO paramBO = (IComAlarmBilStatGetBO) bo;

        StringBuffer sql = new StringBuffer();

        // 【パターン 1】自ビルに発生中の通信異常警報
        createPattern1(paramBO, sql);
        sql.append(" UNION ");

        // 【パターン 2】自ビル(子)が影響を受ける親ビルに発生中の通信異常警報
        createPattern2(paramBO, sql);

        sql.append(" ORDER BY SOTI_ID");

        return sql.toString();
    }

    /**
     * <p>[概 要] 【パターン 1】自ビルに発生中の通信異常警報のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern1(IComAlarmBilStatGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT");
        sql.append(HINT);
        sql.append(" K.A_SOTI_ID SOTI_ID");
        sql.append(", K.A_KEIHO_SIBT_CD KEIHO_SIBT_CD");
        sql.append(", K.A_KEIHO_SIST_CD KEIHO_SIST_CD");
        sql.append(", C.A_CODE_PROP2 CODE_PROP2");
        sql.append(", T.A_HE_HU_FLG HE_HU_FLG");
        sql.append(" FROM");
        sql.append(" E_KEIHO K");
        sql.append(", E_TUSHIN_MNG T");
        sql.append(", E_MULTIPURP_CODE C");
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(", E_KANSI_KEIHOSBT KKS");
        }
        sql.append(" WHERE");
        sql.append(" K.A_BILL_ID = ?");
        sql.append(" AND K.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE);
        sql.append(" AND K.A_MB_FLG = " + MbFlgConstants.M);
        sql.append(" AND T.A_KEIHO_ID(+) = K.A_KEIHO_ID");
        sql.append(" AND T.A_HE_HU_FLG(+) = " + HeHuFlgConstants.GENERATING);
        sql.append(" AND C.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.ALARM_SBT_DETAIL + "'");
        sql.append(" AND C.A_CODE_PROP(+) = K.A_KEIHO_SIST_CD");
        sql.append(" AND C.A_YUKO_FROM_DT(+) <= SYSDATE");
        sql.append(" AND C.A_YUKO_END_DT(+) > SYSDATE");
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(" AND KKS.A_TERM_ID = ?");
            sql.append(" AND KKS.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_USER);
            sql.append(" AND KKS.A_KEIHOUSBT_CD = K.A_KEIHOUSBT_CD");
        }

    }

    /**
     * <p>[概 要] 【パターン 2】自ビル(子)が影響を受ける親ビルに発生中の通信異常警報のSQL文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramBO パラメータ
     * @param sql SQL文
     */
    private void createPattern2(IComAlarmBilStatGetBO paramBO, StringBuffer sql) {

        sql.append("SELECT");
        sql.append(HINT);
        sql.append(" KK.A_SOTI_ID SOTI_ID");
        sql.append(", K.A_KEIHO_SIBT_CD KEIHO_SIBT_CD");
        sql.append(", K.A_KEIHO_SIST_CD KEIHO_SIST_CD");
        sql.append(", C.A_CODE_PROP2 CODE_PROP2");
        sql.append(", T.A_HE_HU_FLG HE_HU_FLG");
        sql.append(" FROM");
        sql.append(" E_KEIHO_KANREN KK");
        sql.append(", E_KEIHO K");
        sql.append(", E_TUSHIN_MNG T");
        sql.append(", E_MULTIPURP_CODE C");
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(", E_KANSI_KEIHOSBT KKS");
        }
        sql.append(" WHERE");
        sql.append(" KK.A_BILL_ID = ?");
        sql.append(" AND KK.A_KEIHOUSBT_CD = " + KeihouSbtCdConstants.COMM_TROUBLE);
        sql.append(" AND KK.A_MB_FLG = " + MbFlgConstants.M);
        sql.append(" AND K.A_KEIHO_ID = KK.A_KEIHO_ID");
        sql.append(" AND T.A_KEIHO_ID(+) = KK.A_KEIHO_ID");
        sql.append(" AND T.A_HE_HU_FLG(+) = " + HeHuFlgConstants.GENERATING);
        sql.append(" AND C.A_MULTCODE_ID(+) = '" + MultipurpCodeManager.ALARM_SBT_DETAIL + "'");
        sql.append(" AND C.A_CODE_PROP(+) = K.A_KEIHO_SIST_CD");
        sql.append(" AND C.A_YUKO_FROM_DT(+) <= SYSDATE");
        sql.append(" AND C.A_YUKO_END_DT(+) > SYSDATE");
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            sql.append(" AND KKS.A_TERM_ID = ?");
            sql.append(" AND KKS.A_USERKBN_CD = " + UserDivCdConstants.CUSTOMER_USER);
            sql.append(" AND KKS.A_KEIHOUSBT_CD = KK.A_KEIHOUSBT_CD");
        }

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

        IComAlarmBilStatGetBO paramBO = (IComAlarmBilStatGetBO) bo;

        int index = 1;

        // パターン 1
        ps.setString(index++, paramBO.getBillId());
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
            ps.setString(index++, paramBO.getTermId());
        }

        // パターン 2
        ps.setString(index++, paramBO.getBillId());
        if (paramBO.isCustomerUser()) {
            // お客様ユーザの場合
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

            // 共有警報（通信異常）情報取得結果
            ComAlarmCommTrblInfoGetRsltBO rsltBO = new ComAlarmCommTrblInfoGetRsltBO();

            // 監視装置ID
            rsltBO.setSotiId(rsw.getString("SOTI_ID"));
            // 警報識別CD
            rsltBO.setKeihoSibtCd(rsw.getInt("KEIHO_SIBT_CD"));
            // 警報識別詳細CD
            rsltBO.setKeihoSistCd(rsw.getIntNull("KEIHO_SIST_CD"));
            // コード属性2
            rsltBO.setCodeProp2(rsw.getString("CODE_PROP2"));
            // 発生・復旧フラグ
            rsltBO.setHeHuFlg(rsw.getIntNull("HE_HU_FLG"));

            list.add(rsltBO);

        }

        return list;
    }

}

/*
 * $Log: ComAlarmCommTrblInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */