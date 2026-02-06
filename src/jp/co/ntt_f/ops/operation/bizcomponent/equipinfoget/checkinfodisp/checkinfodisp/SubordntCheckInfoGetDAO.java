package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.checkinfodisp.checkinfodisp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.ntt_f.ops.common.constants.SikibetuFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.equipinfoget.checkinfodisp.checkinfodisp.AbstractCheckInfoDispRequestMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 従属診断情報取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/29 CWK2-0309 SI4 対応</p>
 * <p>[履 歴] 2006/08/30 CWK2-0013 MA 対応</p>
 * <p>[履 歴] 2006/09/22 CWK2-0175 MA 対応</p>
 * <p>[履 歴] 2007/01/22 v2_2-22 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆 初版
 * @author 2006/05/29 伊藤 正顕 CWK2-0309 SI4 故障改修
 * @author 2006/08/29 野崎 啓史 CWK2-0013 MA 故障改修
 * @author 2006/09/22 野崎 啓史 CWK2-0175 MA 故障対応
 * @author 2007/01/22 野崎 啓史 v2_2-22 変更
 */
public class SubordntCheckInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SubordntCheckInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "従属診断情報取得";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(SubordntCheckInfoGetDAO.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SubordntCheckInfoGetDAO(String newUserId) {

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

        StringBuffer sb = new StringBuffer();
        AbstractCheckInfoDispRequestMsgBO paramBO = (AbstractCheckInfoDispRequestMsgBO)bo;

        sb.append("SELECT ");
        if (paramBO.isCustomerUser()) {
            sb.append(DBUtil.createSelHint(
                    "LEADING(A) INDEX(A E_SINDAN_N2) INDEX(B E_SOTI_P) INDEX(C E_SISNKAI_P) INDEX(D E_SISNJGSH_P)"
                    + " INDEX(E E_ERROR_P) INDEX(K E_OK_KOAREA_N1) USE_NL(B C D E K)",
                    "SubordntCheckInfoGetDAO"));
        } else {
            sb.append(DBUtil.createSelHint(
                    "LEADING(A) INDEX(A E_SINDAN_N2) INDEX(B E_SOTI_P) INDEX(C E_SISNKAI_P) INDEX(D E_SISNJGSH_P)"
                    + " INDEX(E E_ERROR_P) USE_NL(B C D E)",
                    "SubordntCheckInfoGetDAO"));
        }
        sb.append    (" A.A_SINDAN_ID");
        sb.append    (", A.A_TIME");
        sb.append    (", A.A_SINDAN_SYU_MDT");
        sb.append    (", A.A_KIZOKU_FLG");
        sb.append    (", A.A_SOTI_ID");
        sb.append    (", A.A_KO_SOTI_ID");
        sb.append    (", A.A_SOUCHI_NO");
        sb.append    (", A.A_SHINDAN_G");
        sb.append    (", A.A_KSOUCHI_RID");
        sb.append    (", A.A_KO_SOTI_RID");
        sb.append    (", A.A_FLOOR_CD");
        sb.append    (", A.A_FLOOR_NM");
        sb.append    (", A.A_SINDAN1");
        sb.append    (", A.A_SINDAN2");
        sb.append    (", A.A_ERROR_CD");
        sb.append    (", B.A_SOT_NM1");
        sb.append    (", B.A_SOT_NM2");
        sb.append    (", B.A_GOKI");
        sb.append    (", C.A_SISNKAI_CD");
        sb.append    (", NVL(C.A_SISNKAI_NM, '？？？？？？？？？？？？？？？？？？？？') SISNKAI_NM");
        sb.append    (", D.A_SISNJGSH_CD");
        sb.append    (", NVL(D.A_SISNJGSH_NM, '？？？？？？？？？？？？？？？？？？？？') SISNJGSH_NM");
        sb.append    (", NVL(E.A_MESSAGE_NYU, '？') MESSAGE_NYU");
        if (paramBO.isCustomerUser()) {
            sb.append(", K.A_BILL_ID MON_BILL_ID");
            sb.append(", X.A_SISNKAI_CD MON_SISNKAI_CD");
        } else {
            sb.append(", A.A_BILL_ID MON_BILL_ID");
            sb.append(", 0 MON_SISNKAI_CD");
        }
        sb.append(" FROM");
        sb.append    (" E_SINDAN A");
        sb.append    (", E_SOTI B");
        sb.append    (", E_SISNKAI C");
        sb.append    (", E_SISNJGSH D");
        sb.append    (", E_ERROR E");
        if (paramBO.isCustomerUser()) {
            sb.append(", E_OK_KOAREA K");
            sb.append(", (");
            sb.append(" SELECT");
            sb.append    (" /*+ INDEX(L E_OK_KAN_SET_SISN_N1) INDEX(J E_SISNKAI_N1) */");
            sb.append    (" J.A_SISNKAI_RID");
            sb.append    (", J.A_SISNKAI_CD");
            sb.append(" FROM");
            sb.append    (" E_SISNKAI J");
            sb.append    (", E_OK_KAN_SET_SISN L");
            sb.append(" WHERE");
            sb.append    (" L.A_TERM_ID = ?");
            sb.append    (" AND");
            sb.append    (" L.A_SETTEI_CD <> ").append(SetteiCdConstants.ALL);
            sb.append    (" AND");
            sb.append    (" J.A_SISNKAI_CD = L.A_SISNKAI_CD");
            sb.append    (" AND");
            sb.append    (" J.A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON);
            sb.append(" UNION ALL");
            sb.append(" SELECT");
            sb.append    (" /*+ INDEX(J E_SISNKAI_N2) */");
            sb.append    (" J.A_SISNKAI_RID");
            sb.append    (", J.A_SISNKAI_CD");
            sb.append(" FROM");
            sb.append    (" E_SISNKAI J");
            sb.append(" WHERE");
            sb.append    (" EXISTS (");
            sb.append    (" SELECT");
            sb.append        (" /*+ INDEX(L E_OK_KAN_SET_SISN_N1) */");
            sb.append        (" 1");
            sb.append    (" FROM");
            sb.append        (" E_OK_KAN_SET_SISN L");
            sb.append    (" WHERE");
            sb.append        (" L.A_TERM_ID = ?");
            sb.append        (" AND");
            sb.append        (" L.A_SETTEI_CD = ").append(SetteiCdConstants.ALL);
            sb.append    (")");
            sb.append    (" AND");
            sb.append    (" J.A_GENYOU_FLG = ").append(GenyouFlgConstants.FLAG_ON);
            sb.append    (") X");
        }
        sb.append(" WHERE");
        sb.append    (" A.A_SHINDAN_G = ?");
        sb.append    (" AND");
        sb.append    (" A.A_SIKIBETU_FLG = ").append(SikibetuFlgConstants.TROUBLE_CHECK);
        sb.append    (" AND");
        sb.append    (" A.A_KO_SOTI_RID = B.A_KSOUCHI_RID(+)");
        sb.append    (" AND");
        sb.append    (" A.A_SISNKAI_SO_RID = C.A_SISNKAI_RID(+)");
        sb.append    (" AND");
        sb.append    (" A.A_SISNJGSH_RID = D.A_SISNJGSH_RID(+)");
        sb.append    (" AND");
        sb.append    (" A.A_ERROR_CD = E.A_ERROR_CD(+)");
        if (paramBO.isCustomerUser()) {
            sb.append(" AND");
            sb.append(" K.A_TERM_ID(+) = ?");
            sb.append(" AND");
            sb.append(" A.A_BILL_ID = K.A_BILL_ID(+)");
            sb.append(" AND");
            sb.append(" A.A_SISNKAI_SO_RID = X.A_SISNKAI_RID(+)");
        }
        sb.append    (" AND");
        sb.append    (" ((A.A_ERROR_CD = '").append(ErrorCdConstants.NORMAL).append("'");
        sb.append    (" AND");
        sb.append    (" A.A_SINDAN2 IS NOT NULL)");
        sb.append    (" OR A.A_ERROR_CD <> '").append(ErrorCdConstants.NORMAL).append("'");
        sb.append    (")");
        sb.append(" ORDER BY A.A_SINDAN_ID");

        return sb.toString();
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

        if (rs != null) {
            ResultSetWrap resultSetWrap = new ResultSetWrap(rs);

            while (resultSetWrap.next()) {

                SubordntCheckInfoGetBO rec = new SubordntCheckInfoGetBO();

                // 診断ＩＤを設定
                rec.setSindanId(resultSetWrap.getLongNull("A_SINDAN_ID"));

                // 時計情報を設定
                rec.setTime(resultSetWrap.getTimestamp("A_TIME"));

                // 診断情報取得日時を設定
                rec.setSindanSyuMdt(resultSetWrap.getTimestamp("A_SINDAN_SYU_MDT"));

                // 継続フラグを設定
                rec.setKizokuFlg(resultSetWrap.getIntNull("A_KIZOKU_FLG"));

                // 監視装置ＩＤを設定
                rec.setSotiId(resultSetWrap.getString("A_SOTI_ID"));

                // 子監視装置ＩＤを設定
                rec.setKoSotiId(resultSetWrap.getString("A_KO_SOTI_ID"));

                // 装置番号を設定
                rec.setSouchiNo(resultSetWrap.getString("A_SOUCHI_NO"));

                // 診断グループ識別を設定
                rec.setShindanG(resultSetWrap.getString("A_SHINDAN_G"));

                // 監視装置履歴ID
                rec.setKsouchiRid(resultSetWrap.getLongNull("A_KSOUCHI_RID"));

                // 子監視装置履歴ID
                rec.setKoSotiRid(resultSetWrap.getLongNull("A_KO_SOTI_RID"));

                // 設置フロアCDを設定
                rec.setFloorCd(resultSetWrap.getIntNull("A_FLOOR_CD"));

                // 設置フロア名称を設定
                rec.setFloorNm(resultSetWrap.getString("A_FLOOR_NM"));

                // 診断情報２を設定
                rec.setSindan2(resultSetWrap.getString("A_SINDAN2"));

                // エラーＣＤを設定
                rec.setErrorCd(resultSetWrap.getString("A_ERROR_CD"));

                // 監視装置名称(共有)
                rec.setSotNm1(resultSetWrap.getString("A_SOT_NM1"));

                // 監視装置名称(個別)
                rec.setSotNm2(resultSetWrap.getString("A_SOT_NM2"));

                // 号器
                rec.setGoki(resultSetWrap.getIntNull("A_GOKI"));

                // 資産管理会社CD
                rec.setSisnkaiCd(resultSetWrap.getIntNull("A_SISNKAI_CD"));

                // 資産管理会社名称
                rec.setSisnkaiNm(resultSetWrap.getString("SISNKAI_NM"));

                // 資産管理事業所CD
                rec.setSisnjgshCd(resultSetWrap.getIntNull("A_SISNJGSH_CD"));

                // 資産管理事業所名称
                rec.setSisnjgshNm(resultSetWrap.getString("SISNJGSH_NM"));

                // メッセージ内容を設定
                rec.setMessageNyu(resultSetWrap.getString("MESSAGE_NYU"));

                // 監視対象ビルID
                rec.setMonitorBillId(resultSetWrap.getString("MON_BILL_ID"));

                // 監視対象資産管理会社CD
                rec.setMonitorSisnkaiCd(resultSetWrap.getIntNull("MON_SISNKAI_CD"));

                list.add(rec);
            }
        }
        return list;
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

        AbstractCheckInfoDispRequestMsgBO paramBO = (AbstractCheckInfoDispRequestMsgBO) bo;
        int index = 0;
        if (paramBO.isCustomerUser()) {
            ps.setString(++index, paramBO.getTermId());
            ps.setString(++index, paramBO.getTermId());
        }
        ps.setString(++index, paramBO.getShindanG());
        if (paramBO.isCustomerUser()) {
            ps.setString(++index, paramBO.getTermId());
        }

        return ps;
    }
}

/*
 * $Log: SubordntCheckInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */