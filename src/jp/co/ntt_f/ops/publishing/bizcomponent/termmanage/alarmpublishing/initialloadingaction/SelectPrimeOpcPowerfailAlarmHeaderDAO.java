package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.ntt_f.ops.message.cs.common.PowerfailBO;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 自OPC内の停電警報電文ヘッダ情報を取得するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2007/01/31 v2_2-18新規
 *            2007/03/10 CW22-0159 SIバグ修正</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/1/31 山田 直樹 v2_2-18 初版
 * @author 2007/3/10 山田 直樹 CW22-0159 SIバグ修正
 * @see AbstractSelectDAO
 */
public final class SelectPrimeOpcPowerfailAlarmHeaderDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectPrimeOpcPowerfailAlarmHeaderDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ログに出力する実行機能名です。
     */
    private static final String FUNCTION_NAME = "自OPC内停電警報電文ヘッダ情報検索処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("LEADING(BILL) USE_NL(BILL SITEN EIGYO SC KAI CODE) "
            + "INDEX(TEIDEN E_BILTEIDEN_MNG_U1) INDEX(BILL E_KIKIBILL_N1) INDEX(EIGYO E_EIGYO_N1) "
            + "INDEX(KAI E_SISNKAI_N1) INDEX(SC E_SC_N1) INDEX(CODE E_MULTIPURP_CODE_N1) " , "SelectPrimeOpcPowerfailAlarmHeaderDAO");

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SelectPrimeOpcPowerfailAlarmHeaderDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SelectPrimeOpcPowerfailAlarmHeaderDAO(String newUserId) {
        super(FUNCTION_NAME, null);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ibo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject ibo) {

        PublisherParameterBO bo = (PublisherParameterBO)ibo;

        StringBuffer sb = new StringBuffer();
        sb.append("SELECT ");
        sb.append(HINT + " ");
        sb.append("SITEN.A_SITEN_CD, ");
        sb.append("SITEN.A_SITEN_NM, ");
        sb.append("EIGYO.A_EIGYO_CD, ");
        sb.append("EIGYO.A_EIGYO_NM, ");
        sb.append("SC.A_SC_CD, ");
        sb.append("SC.A_SC_NM, ");
        sb.append("BILL.A_BILL_ID, ");
        sb.append("BILL.A_BILL_NM, ");
        sb.append("BILL.A_BILL_KNM, ");
        sb.append("BILL.A_BLRANK_CD, ");
        sb.append("BILL.A_TOKUTEI_ON_FLG, ");
        sb.append("CODE.A_CODE_PROP_NM BILL_RANK, ");
        sb.append("KAI.A_SISNKAI_CD, ");
        sb.append("KAI.A_SISNKAI_NM, ");
        // CW22-0159 SI 変更行
        //sb.append("KAI.A_GYK_FLG ");
        sb.append("BILL.A_GYOUKAKU_FLG ");

        sb.append("FROM ");
        sb.append("E_SITEN SITEN, ");
        sb.append("E_EIGYO EIGYO, ");
        sb.append("E_SC SC, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KIKIBILL BILL, ");
        sb.append("E_MULTIPURP_CODE CODE, ");
        sb.append("E_SISNKAI KAI, ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_BILTEIDEN_MNG TEIDEN ");

        sb.append("WHERE ");
        sb.append("BILL.A_BILL_ID = ? ");
        sb.append("AND ");
        sb.append("BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("AND ");
        sb.append("SITEN.A_SITEN_CD = BILL.A_SITEN_CD ");
        sb.append("AND ");
        sb.append("SITEN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("AND ");
        sb.append("EIGYO.A_EIGYO_CD = BILL.A_EIGYO_CD ");
        sb.append("AND ");
        sb.append("EIGYO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("AND ");
        sb.append("SC.A_SC_CD = BILL.A_SC_CD ");
        sb.append("AND ");
        sb.append("SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("AND ");
        sb.append("KAI.A_SISNKAI_CD = BILL.A_SISNKAI_CD ");
        sb.append("AND ");
        sb.append("KAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("AND ");
        sb.append("CODE.A_MULTCODE_ID(+) = " + MultipurpCodeManager.BILL_RANK + " ");
        sb.append("AND ");
        sb.append("CODE.A_CODE_PROP(+) = TO_CHAR(BILL.A_BLRANK_CD) ");
        sb.append("AND ");
        sb.append("TEIDEN.A_BILL_ID = BILL.A_BILL_ID ");

        return sb.toString();
    }

    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param ibo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject ibo) throws SQLException {

        PublisherParameterBO bo = (PublisherParameterBO)ibo;

        int index = 1;
        ps.setString(index++, bo.getBillId());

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

        List list = new ArrayList();
        
        ResultSetWrap rsw = new ResultSetWrap(rs);

        while (rsw.next()) {

            PowerfailBO row = new PowerfailBO();

            row.setSitenCd(rsw.getIntNull("A_SITEN_CD"));
            row.setSitenNm(rsw.getString("A_SITEN_NM"));
            row.setEigyoCd(rsw.getIntNull("A_EIGYO_CD"));
            row.setEigyoNm(rsw.getString("A_EIGYO_NM"));
            row.setScCd(rsw.getIntNull("A_SC_CD"));
            row.setScNm(rsw.getString("A_SC_NM"));
            row.setBillId(rsw.getString("A_BILL_ID"));
            row.setBillNm(rsw.getString("A_BILL_NM"));
            row.setBillKnm(rsw.getString("A_BILL_KNM"));
            row.setBlrankCd(rsw.getIntNull("A_BLRANK_CD"));
            row.setTokuteiOnFlg(rsw.getIntNull("A_TOKUTEI_ON_FLG"));
            row.setBillRk(rsw.getString("BILL_RANK"));
            row.setKSisnkaiCd(rsw.getIntNull("A_SISNKAI_CD"));
            row.setKSisnkaiNm(rsw.getString("A_SISNKAI_NM"));
            // CW22-0159 SI 変更行
            //row.setGyokakuFlg(rsw.getIntNull("A_GYK_FLG"));
            row.setGyokakuFlg(rsw.getIntNull("A_GYOUKAKU_FLG"));


            if (MHH.isDebug()) {
                MHH.debug("A_SITEN_CD = " + rsw.getIntNull("A_SITEN_CD")
                + ", A_SITEN_NM = " + rsw.getString("A_SITEN_NM")
                + ", A_EIGYO_CD = " + rsw.getIntNull("A_EIGYO_CD")
                + ", A_EIGYO_NM = " + rsw.getString("A_EIGYO_NM")
                + ", A_SC_CD = " + rsw.getIntNull("A_SC_CD")
                + ", A_SC_NM = " + rsw.getString("A_SC_NM")
                + ", A_BILL_ID = " + rsw.getString("A_BILL_ID")
                + ", A_BILL_NM = " + rsw.getString("A_BILL_NM")
                + ", A_BILL_KNM = " + rsw.getString("A_BILL_KNM")
                + ", A_BLRANK_CD = " + rsw.getIntNull("A_BLRANK_CD")
                + ", A_TOKUTEI_ON_FLG = " + rsw.getIntNull("A_TOKUTEI_ON_FLG")
                + ", BILL_RANK = " + rsw.getString("BILL_RANK")
                + ", A_SISNKAI_CD = " + rsw.getIntNull("A_SISNKAI_CD")
                + ", A_SISNKAI_NM = " + rsw.getString("A_SISNKAI_NM")
				// CW22-0159 SI 変更行
                //+ ", A_GYK_FLG = " + rsw.getIntNull("A_GYK_FLG"));
                + ", A_GYOUKAKU_FLG = " + rsw.getIntNull("A_GYOUKAKU_FLG"));
            }

            list.add(row);
        }

        return list;
    }

}

/*
 * $Log: SelectPrimeOpcPowerfailAlarmHeaderDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.5  2007/03/10 08:14:26  n-yamada
 * SI修正(CW22-0159 SI)
 *
 * Revision 1.4  2007/03/08 12:07:30  n-yamada
 * SI修正(CW22-0147 SI)
 *
 * Revision 1.3  2007/03/02 04:38:19  n-yamada
 * UT Complete(停電 SQL修正)
 *
 * Revision 1.2  2007/02/24 11:04:06  n-yamada
 * UT Complete(停電SQL修正)
 *
 * Revision 1.1  2007/02/23 02:33:21  n-yamada
 * UT Complete
 *
 */