package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.severedestruction;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;

/**
 * <p>[概 要] ビル設備情報配信するためのビル情報を取得します。</p>
 * <p>[詳 細] 監視端末、統制措置者端末で個別監視の場合です。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 後藤 正樹
 * @see AbstractSelectDAO
 */
public final class SelectSevereDestructionBillEquipInfoIndividualDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectSevereDestructionBillEquipInfoIndividualDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ビル情報取得(個別監視)";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SelectSevereDestructionBillEquipInfoIndividualDAO.class);

    /**
     * 端末管理IDです。(検索条件で使用)
     */
    private String clientId = null;

    /**
     * 東西OPC識別CDです。(検索条件で使用)
     */
    private int opcSbtCd = 0;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     * @param clientId  端末管理ID
     * @param opcSbtCd 東西OPC識別CD
     */
     public SelectSevereDestructionBillEquipInfoIndividualDAO(String newUserId,
                                                          String clientId,
                                                          int opcSbtCd) {
         super(FUNCTION_NAME, newUserId);
         this.clientId  = clientId;
         this.opcSbtCd  = opcSbtCd;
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

        sb.append("SELECT  ");
        sb.append(DBUtil.createSelHint("", "SelectSevereDestructionBillEquipInfoIndividualDAO"));
        sb.append(" KO.A_BILL_ID AS A_BILL_ID ");
        sb.append("FROM ");
        sb.append(" E_KTERM_KOAREA KO, ");
        sb.append(" E_TERM      T, ");
        sb.append(" E_SITEN     S ");
        sb.append("WHERE ");
        sb.append("     T.A_TERM_ID     = ? ");
        sb.append(" AND S.A_OPSSBT_CD   = ? ");
        sb.append(" AND KO.A_TERM_ID    = T.A_TERM_ID ");
        sb.append(" AND KO.A_SITEN_CD   = S.A_SITEN_CD ");
        sb.append(" AND T.A_USERKBN_CD    IN(?,?) ");
        sb.append(" AND S.A_GENYOU_FLG = ? ");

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
    protected PreparedStatement setParameter(PreparedStatement ps,
            IBusinessObject ibo) throws SQLException {

        int index = 1;
        ps.setString(index++, clientId);
        ps.setInt(index++, getReverseOpcSbtCd());
        ps.setInt(index++, UserDivCdConstants.MONITORING_TERMINAL_USER);
        ps.setInt(index++, UserDivCdConstants.REGULATION_TERMINAL_USER);
        ps.setInt(index++, GenyouFlgConstants.FLAG_ON);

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
            list.add(rs.getString("A_BILL_ID"));
        }
        return list;
    }

    /**
     * <p>[概 要] 他OPC東西識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return　他OPC東西識別CD
     */
    protected final int getReverseOpcSbtCd() {
        return PublishingUtil.getReverseOpcSbtCd(opcSbtCd);
    }

}

/*
 * $Log: SelectSevereDestructionBillEquipInfoIndividualDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */