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
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 自OPC内の警報電文ヘッダ情報を取得するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2005/11/22 CWK2-0215PT 対応。
 *            2005/12/13 CWK2-0290PT 対応。
 *            2006/02/27 CWK2-0136SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @author 2006/2/27 大藪 有理 CWK2-0136SI3 バグ修正
 * @see AbstractSelectDAO
 */
public final class SelectPrimeOpcDuringGenAlarmHeaderDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectPrimeOpcDuringGenAlarmHeaderDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ログに出力する実行機能名です。
     */
    private static final String FUNCTION_NAME = "自OPC内発生中警報電文ヘッダ情報検索処理";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("USE_NL(BILL SITEN EIGYO SC KAI CODE) "
            + "INDEX(BILL E_KIKIBILL_N1) INDEX(SITEN E_SITEN_N1) INDEX(EIGYO E_EIGYO_N1) INDEX(SC E_SC_N1) "
            + "INDEX(KAI E_SISNKAI_N2) INDEX(CODE E_MULTIPURP_CODE_P)", "SelectPrimeOpcDuringGenAlarmHeaderDAO");

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SelectPrimeOpcDuringGenAlarmHeaderDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public SelectPrimeOpcDuringGenAlarmHeaderDAO(String newUserId) {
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
        sb.append("BILL.A_SITEN_CD, ");
        sb.append("SITEN.A_SITEN_NM, ");
        sb.append("BILL.A_EIGYO_CD, ");
        sb.append("EIGYO.A_EIGYO_NM, ");
        sb.append("BILL.A_SC_CD, ");
        sb.append("SC.A_SC_NM, ");
        sb.append("rtrim(BILL.A_BILL_ID) A_BILL_ID, ");
        sb.append("BILL.A_BILL_NM, ");
        sb.append("BILL.A_BILL_KNM, ");
        sb.append("BILL.A_BLRANK_CD, ");
        sb.append("CODE.A_CODE_PROP_NM, ");
        sb.append("BILL.A_SISNKAI_CD, ");
        sb.append("KAI.A_SISNKAI_NM, ");
        sb.append("BILL.A_TOKUTEI_ON_FLG ");
        sb.append("FROM ");
        sb.append(bo.getUseSchemaName());
        sb.append("E_KIKIBILL BILL, ");
        sb.append("E_SITEN SITEN, ");
        sb.append("E_EIGYO EIGYO, ");
        sb.append("E_SC SC, ");
        sb.append("E_SISNKAI KAI, ");
        sb.append("E_MULTIPURP_CODE CODE ");
        sb.append("WHERE ");
        sb.append("BILL.A_BILL_ID = ? ");
        sb.append("AND ");
        sb.append("BILL.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("AND ");
        sb.append("BILL.A_SITEN_CD = SITEN.A_SITEN_CD ");
        sb.append("AND ");
        sb.append("SITEN.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("AND ");
        sb.append("BILL.A_EIGYO_CD = EIGYO.A_EIGYO_CD ");
        sb.append("AND ");
        sb.append("EIGYO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("AND ");
        sb.append("BILL.A_SC_CD = SC.A_SC_CD ");
        sb.append("AND ");
        sb.append("SC.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("AND ");
        sb.append("BILL.A_SISNKAI_CD = KAI.A_SISNKAI_CD ");
        sb.append("AND ");
        sb.append("KAI.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");
        sb.append("AND ");
        //CWK2-0136SI3 修正開始
        //sb.append("CODE.A_MULTCODE_ID = ? ");
        //sb.append("AND ");
        //sb.append("CODE.A_CODE_PROP = BILL.A_BLRANK_CD ");
        sb.append("CODE.A_MULTCODE_ID(+) = ? ");
        sb.append("AND ");
        sb.append("CODE.A_CODE_PROP(+) = BILL.A_BLRANK_CD ");
        //CWK2-0136SI3 修正終了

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
        ps.setString(index++, MultipurpCodeManager.BILL_RANK);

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

        while (rs.next()) {

            AlarmBO row = new AlarmBO();

            row.setSitenCd(rs.getInt("A_SITEN_CD"));
            row.setSitenNm(rs.getString("A_SITEN_NM"));
            row.setEigyoCd(rs.getInt("A_EIGYO_CD"));
            row.setEigyoNm(rs.getString("A_EIGYO_NM"));
            row.setScCd(rs.getInt("A_SC_CD"));
            row.setScNm(rs.getString("A_SC_NM"));
            row.setBillId(rs.getString("A_BILL_ID"));
            row.setBillNm(rs.getString("A_BILL_NM"));
            row.setBillKnm(rs.getString("A_BILL_KNM"));
            row.setBlrankCd(rs.getInt("A_BLRANK_CD"));
            row.setBillRk(rs.getString("A_CODE_PROP_NM"));
            row.setKSisnkaiCd(rs.getInt("A_SISNKAI_CD"));
            row.setKSisnkaiNm(rs.getString("A_SISNKAI_NM"));
            row.setTokuteiOnFlg(rs.getInt("A_TOKUTEI_ON_FLG"));

            if (MHH.isDebug()) {
                MHH.debug("A_SITEN_CD = " + rs.getInt("A_SITEN_CD")
                + ", A_SITEN_NM = " + rs.getString("A_SITEN_NM")
                + ", A_EIGYO_CD = " + rs.getInt("A_EIGYO_CD")
                + ", A_EIGYO_NM = " + rs.getString("A_EIGYO_NM")
                + ", A_SC_CD = " + rs.getInt("A_SC_CD")
                + ", A_SC_NM = " + rs.getString("A_SC_NM")
                + ", A_BILL_ID = " + rs.getString("A_BILL_ID")
                + ", A_BILL_NM = " + rs.getString("A_BILL_NM")
                + ", A_BILL_KNM = " + rs.getString("A_BILL_KNM")
                + ", A_BLRANK_CD = " + rs.getInt("A_BLRANK_CD")
                + ", A_CODE_PROP_NM = " + rs.getString("A_CODE_PROP_NM")
                + ", A_SISNKAI_CD = " + rs.getInt("A_SISNKAI_CD")
                + ", A_SISNKAI_NM = " + rs.getString("A_SISNKAI_NM")
                + ", A_TOKUTEI_ON_FLG = " + rs.getInt("A_TOKUTEI_ON_FLG"));
            }

            list.add(row);
        }

        return list;
    }

}

/*
 * $Log: SelectPrimeOpcDuringGenAlarmHeaderDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */