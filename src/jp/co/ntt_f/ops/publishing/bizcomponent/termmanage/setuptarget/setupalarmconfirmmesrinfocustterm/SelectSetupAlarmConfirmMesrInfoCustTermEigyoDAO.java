package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.setuptarget.setupalarmconfirmmesrinfocustterm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.setuptarget.setupalarmconfirmmesrinfocustterm.SetupAlarmConfirmMesrInfoCustTermBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 県域支店Enより県域支店情報を取得するDAOクラスです。</p>
 * <p>[詳 細] 特にありません。
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 */
public final class SelectSetupAlarmConfirmMesrInfoCustTermEigyoDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSetupAlarmConfirmMesrInfoCustTermEigyoDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_SETUP_ALARM_CONFIRM_MESR_INFO_CUST_TERM_EIGYO";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectSetupAlarmConfirmMesrInfoCustTermEigyoDAO.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
     public SelectSetupAlarmConfirmMesrInfoCustTermEigyoDAO(String userId) {
         super(FUNCTION_NAME, userId);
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

        sb.append("SELECT ");
        sb.append(DBUtil.createSelHint("", "SelectSetupAlarmConfirmMesrInfoCustTermEigyoDAO"));
        sb.append("DISTINCT EIGYO.A_EIGYO_CD A_EIGYO_CD ");
        sb.append(",NVL(RTRIM(EIGYO.A_EIGYO_NM),'？？？？？') A_EIGYO_NM ");
        sb.append("FROM E_TS_KOAREA KOAREA ");

        sb.append("INNER JOIN E_EIGYO EIGYO ");
        sb.append("ON KOAREA.A_SITEN_CD = EIGYO.A_SITEN_CD ");
        sb.append("AND KOAREA.A_EIGYO_CD = EIGYO.A_EIGYO_CD ");
        sb.append("AND EIGYO.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON + " ");

        sb.append("WHERE ");
        sb.append("KOAREA.A_TERM_ID = ? ");
        sb.append("AND KOAREA.A_USERKBN_CD = ? ");
        sb.append("AND KOAREA.A_SITEN_CD = ? ");

        sb.append("ORDER BY A_EIGYO_CD ");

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
        SetupAlarmConfirmMesrInfoCustTermBO bo = (SetupAlarmConfirmMesrInfoCustTermBO)ibo;
        int i = 1;

        ps.setString(i++, bo.getTermId());             //端末管理ID
        ps.setInt(i++, bo.getUserKbnCd());             //ユーザ区分CD
        ps.setInt(i++, bo.getSitenCd());               //ブロック支店CD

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
            SetupAlarmConfirmMesrInfoCustTermBO row = new SetupAlarmConfirmMesrInfoCustTermBO();
            row.setEigyoCd(rs.getInt("A_EIGYO_CD"));     //県域支店CD
            row.setEigyoNm(rs.getString("A_EIGYO_NM"));  //県域支店名称
            list.add(row);
        }

        return list;
    }
}

/*
 * $Log: SelectSetupAlarmConfirmMesrInfoCustTermEigyoDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
