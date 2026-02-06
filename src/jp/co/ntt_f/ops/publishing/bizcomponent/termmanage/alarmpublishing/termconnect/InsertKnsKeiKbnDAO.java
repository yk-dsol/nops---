package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termconnect;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.publishingconnect.PublishingConnectReqBO;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouKbnConstants;

/**
 * <p>[概 要] 監視警報区分を初期化します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @see AbstractInsertDAO
 */
public final class InsertKnsKeiKbnDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InsertKnsKeiKbnDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視警報区分初期化処理";

    /**
     * 初期設定パターンのパターンCDです。
     */
    private static final String INIT_KANSIP_CD = "1";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionName 実行機能名
     * @param newUserId ユーザID
     */
     public InsertKnsKeiKbnDAO(String newFunctionName, String newUserId) {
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

        StringBuffer sb = new StringBuffer();

        sb.append("INSERT ");
        sb.append(DBUtil.createInsHint("", "InsertKnsKeiKbnDAO"));

        sb.append("INTO ");
        sb.append("E_KNS_KEI_KBN ");

        sb.append("(");
        sb.append("SELECT ");
        sb.append("(A_K_KEIHO_KBN_ID_SEQ.NEXTVAL), ");
        sb.append("PTN_M.A_KANSIP_CD, ");
        sb.append("PTN_M.A_TERM_GID, ");
        sb.append("?, ");
        sb.append("K_KBN.A_KEIHOU_KBN, ");
        sb.append("?, ");
        sb.append("SYSDATE, ");
        sb.append("? ");

        sb.append("FROM ");
        sb.append("E_KANSI_PTN_M PTN_M, ");
        sb.append("E_KEIHO_KBN K_KBN ");

        sb.append("WHERE ");
        sb.append("( ");
        sb.append("K_KBN.A_KEIHOU_KBN=? OR ");
        sb.append("K_KBN.A_KEIHOU_KBN=? OR ");
        sb.append("K_KBN.A_KEIHOU_KBN=? ");
        sb.append(") AND ");
        sb.append("PTN_M.A_KANSIP_CD IN (" + KansipCdConstants.USINGPATTERN + ", " + INIT_KANSIP_CD + ")");

        sb.append(") ");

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

        PublishingConnectReqBO param = (PublishingConnectReqBO)ibo;

        int index = 1;

        ps.setString(index++, PublishingUtil.getZeroFillIpaddress(param.getSenderIpAddress()));
        ps.setInt(index++, KeihoKakuninFlgConstants.FLAG_ON);
        ps.setString(index++, param.getPersonalUserId());
        ps.setInt(index++, KeihouKbnConstants.TROUBLE);
        ps.setInt(index++, KeihouKbnConstants.POWER_FAILURE);
        ps.setInt(index++, KeihouKbnConstants.COMM_TROUBLE);

        return ps;
    }
}

/*
 * $Log: InsertKnsKeiKbnDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */