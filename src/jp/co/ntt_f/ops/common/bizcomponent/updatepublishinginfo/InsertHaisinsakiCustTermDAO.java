package jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
//CWK2-0312PT2 修正開始
//import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractDisableStatementCacheInsertDAO;
//CWK2-0312PT2 修正終了
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] お客様端末の警報配信先を登録する処理を行います。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/7/13 CWK2-0312PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 木下 章子
 * @author 2006/7/13 戸谷 孝太郎 CWK2-0312PT2 バグ修正
 * @see AbstractDisableStatementCacheInsertDAO
 */
//CWK2-0312PT2 修正開始
//public final class InsertHaisinsakiCustTermDAO extends AbstractInsertDAO {
public final class InsertHaisinsakiCustTermDAO extends AbstractDisableStatementCacheInsertDAO {
//CWK2-0312PT2 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InsertHaisinsakiCustTermDAO.java,v 1.3 2017/06/26 09:34:10 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "INSERT_HAISINSAKI_CUST_TERM_DAO";

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(InsertHaisinsakiCustTermDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
    public InsertHaisinsakiCustTermDAO(String newFunctionName, String newUserId) {
        super(newFunctionName, newUserId);
    }

    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        CustTerminalBO param = (CustTerminalBO)bo;

        StringBuffer sb = new StringBuffer();

        sb.append("INSERT  ");
        sb.append(DBUtil.createInsHint("", "InsertHaisinsakiCustTermDAO"));

        sb.append("INTO         ");
        sb.append("E_HAISINSAKI  ");
        sb.append(" " + param.getDbLinkNmInsert() + " ");

        sb.append("SELECT  (A_HAISINSAKI_ID_SEQ.NEXTVAL ");  //警報配信先ＩＤ
        sb.append(" " + param.getDbLinkNmInsert() + " ");
        sb.append("                                    ) ");  //警報配信先ＩＤ

        sb.append("       ,KO.A_SITEN_CD                 ");  //ブロック支店CD
        sb.append("       ,KO.A_EIGYO_CD                 ");  //県域支店CD
        sb.append("       ,KO.A_SC_CD                    ");  //サービスセンタCD
        sb.append("       ,KO.A_TERM_ID                  ");  //端末管理ID
        sb.append("       ,?                             ");  //ユーザ区分CD
        sb.append("       ,SYSDATE                       ");  //レコード更新日時
        sb.append("       ,?                             ");  //レコード更新者
        sb.append("  FROM  (SELECT DISTINCT  A_SITEN_CD  ");
        sb.append("                         ,A_EIGYO_CD  ");
        sb.append("                         ,A_SC_CD     ");
        sb.append("                         ,A_TERM_ID   ");
        sb.append("           FROM E_OK_KOAREA           ");
        sb.append("        ) KO                          ");  //お客様用個別区域
        sb.append("        ,E_TERM TERM                  ");  //お客様用個別区域
        sb.append(" WHERE  KO.A_TERM_ID = ?              ");
        sb.append("   AND  KO.A_TERM_ID = TERM.A_TERM_ID ");
        sb.append("   AND  TERM.A_USERKBN_CD = ?         ");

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

        CustTerminalBO bo = (CustTerminalBO)ibo;

        int index = 1;

        ps.setInt(index++, UserDivCdConstants.CUSTOMER_USER);     //ユーザ区分CD
        ps.setString(index++, bo.getRecUpdateId());               //レコード更新者
        ps.setString(index++, bo.getTermId());                    //端末管理ID
        ps.setInt(index++, UserDivCdConstants.CUSTOMER_USER);     //ユーザ区分CD

        return ps;
    }
}

/*
 * $Log: InsertHaisinsakiCustTermDAO.java,v $
 * Revision 1.3  2017/06/26 09:34:10  chin
 * III-V1-5-1 変更 コーディング完了(DBLink復元)
 *
 */