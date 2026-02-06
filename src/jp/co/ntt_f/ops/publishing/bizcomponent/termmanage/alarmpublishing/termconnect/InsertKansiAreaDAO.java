package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termconnect;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.common.util.db.AbstractInsertDAO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.publishingconnect.PublishingConnectReqBO;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.GykFlgConstants;
import jp.co.ntt_f.ops.common.constants.GykknsFlgConstants;
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;

/**
 * <p>[概 要] 監視区域を初期化します。</p>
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
public final class InsertKansiAreaDAO extends AbstractInsertDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InsertKansiAreaDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視区域初期化処理";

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
     public InsertKansiAreaDAO(String newFunctionName, String newUserId) {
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

        sb.append("INSERT  ");
        sb.append(DBUtil.createInsHint("", "InsertKansiAreaDAO"));

        sb.append("INTO  ");
        sb.append("E_KANSI_AREA ");

        sb.append("(");
        sb.append("SELECT  ");
        sb.append("(A_KANSI_ARE_ID_SEQ.NEXTVAL), ");
        sb.append("P.A_KANSIP_CD, ");
        sb.append("G.A_TERM_GID, ");
        sb.append("S.A_SITEN_CD,  ");
        sb.append("S.A_EIGYO_CD,  ");
        sb.append("S.A_SC_CD,  ");
        sb.append("SYSDATE, ");
        sb.append("?  ");

        sb.append("FROM  ");
        sb.append("E_SC S,  ");
        sb.append("E_KANSI_PTN P,  ");
        sb.append("E_TERM_GRP G  ");
        sb.append("WHERE  ");
        sb.append("S.A_GENYOU_FLG = ? AND ");
        sb.append("S.A_GYKKNS_FLG = ? AND ");
        sb.append("S.A_GYK_FLG = ? AND ");
        sb.append("P.A_KANSIP_CD IN (" + KansipCdConstants.USINGPATTERN + ", " + INIT_KANSIP_CD + ")");
        sb.append(")");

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

        ps.setString(index++, param.getPersonalUserId());
        ps.setInt(index++, GenyouFlgConstants.FLAG_ON);
        ps.setInt(index++, GykknsFlgConstants.FLAG_OFF);
        ps.setInt(index++, GykFlgConstants.FLAG_OFF);

        return ps;
    }
}

/*
 * $Log: InsertKansiAreaDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */