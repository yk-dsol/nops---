package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.setuptarget.setupalarmconfirmmesrinfocustterm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.setuptarget.setupalarmconfirmmesrinfocustterm.SetupAlarmConfirmMesrInfoCustTermBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 監視端子種別Enより情報を取得するDAOクラスです。</p>
 * <p>[詳 細] 特にありません。
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 */
public final class SelectSetupAlarmConfirmMesrInfoCustTermKnstsDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSetupAlarmConfirmMesrInfoCustTermKnstsDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能名です。
     */
    private static final String FUNCTION_NAME = "SELECT_SETUP_ALARM_CONFIRM_MESR_INFO_CUST_TERM_KNSTS";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SelectSetupAlarmConfirmMesrInfoCustTermKnstsDAO.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     */
     public SelectSetupAlarmConfirmMesrInfoCustTermKnstsDAO(String userId) {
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
        sb.append(DBUtil.createSelHint("", "SelectSetupAlarmConfirmMesrInfoCustTermKnstsDAO"));
        sb.append("      KTS.A_TIKITANSISBT_CD    A_TIKITANSISBT_CD  "); //地気端子種別CD
        sb.append("FROM  E_KANSI_TIKISBT     KTS                     "); //監視端子種別
        sb.append("WHERE KTS.A_TERM_ID = ?                           "); //端末管理ID
        sb.append("  AND KTS.A_USERKBN_CD = ?                        "); //ユーザ区分ＣＤ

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
        ps.setString(i++, bo.getTermId());   //端末管理ID
        ps.setInt(i++, bo.getUserKbnCd());   //ユーザ区分CD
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
            list.add(Integer.toString(rs.getInt("A_TIKITANSISBT_CD")));
        }

        return list;
    }
}

/*
 * $Log: SelectSetupAlarmConfirmMesrInfoCustTermKnstsDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
