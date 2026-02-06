package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.severedestruction;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
import jp.co.ntt_f.ops.publishing.common.services.db.AbstractDblinkDeleteDAO;

/**
 * <p>[概 要] 新設中設備監視設定スナップ削除処理を行います。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2007/02/02 v2_2-20 変更 </P>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 後藤 正樹
 * @author 2007/02/02 山田 直樹 v2_2-20 変更
 * @see AbstractDblinkDeleteDAO
 */
public final class DeleteSevereDestructionSinsetuSnapDAO extends AbstractDblinkDeleteDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DeleteSevereDestructionSinsetuSnapDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "新設中設備監視設定スナップ削除";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createDelHint("", "DeleteSevereDestructionSinsetuSnapDAO");

    /**
     * 更新用ユーザIDです。
     */
    private String insertUserId = null;

    /**
     * メッセージ出力ハンドラーです。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(DeleteSevereDestructionSinsetuSnapDAO.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
     public DeleteSevereDestructionSinsetuSnapDAO(String newUserId) {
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

        sb.append(" DELETE ");
        sb.append(" FROM  ");
        // v2_2-20 変更行
        //sb.append("   E_SINSETU_KANSI_SNAP ");
        sb.append("   E_SINSETU_KANSI_SNAPS22 ");
        sb.append(" WHERE ");
        sb.append("   A_BILL_ID IN(SELECT  ");
        sb.append("                  A_BILL_ID ");
        sb.append("                FROM ");
        sb.append("                  E_SITEN SITEN, ");
        sb.append("                  V_KIKIBILL BILL");
        sb.append("                WHERE ");
        sb.append("                      SITEN.A_OPSSBT_CD  = ? ");
        sb.append("                  AND SITEN.A_SITEN_CD   = BILL.A_SITEN_CD ");
        sb.append("                  AND SITEN.A_GENYOU_FLG = ? ");
        sb.append("                  AND BILL.A_GENYOU_FLG  = ? ");
        sb.append("               ) ");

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
        ps.setInt(index++, getReverseOpcSbtCd());
        ps.setInt(index++, GenyouFlgConstants.FLAG_ON);
        ps.setInt(index++, GenyouFlgConstants.FLAG_ON);

        return ps;
    }

}

/*
 * $Log: DeleteSevereDestructionSinsetuSnapDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */